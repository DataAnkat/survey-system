package fi.haagahelia.surveysystem;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import fi.haagahelia.surveysystem.domain.Answer;
import fi.haagahelia.surveysystem.domain.AnswerRepository;
import fi.haagahelia.surveysystem.domain.Question;
import fi.haagahelia.surveysystem.domain.QuestionRepository;
import fi.haagahelia.surveysystem.domain.QuestionType;
import fi.haagahelia.surveysystem.domain.Survey;
import fi.haagahelia.surveysystem.domain.SurveyRepository;

@SpringBootApplication
public class SurveysystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SurveysystemApplication.class, args);
	}

	@Bean 
	public CommandLineRunner initRepository(SurveyRepository surveyRepository, QuestionRepository questionRepository, AnswerRepository answerRepository) {
		return (args) -> {

			// kys 1
			Survey survey1 = new Survey("Testikysely", "Tähän tulee kyselyn kuvaus");

			List<String> possibleAns = new ArrayList<String>();

			possibleAns.add("Kyllä");
			possibleAns.add("Ei");

			Question question1 = new Question("Mikä nimesi on?", survey1, QuestionType.TEXT, null);
			Question question1_2 = new Question("Mikä?", survey1, QuestionType.RADIOHEAD, possibleAns);
			
			Answer answer1 = new Answer(question1, "Tero", question1.getType());
			//Answer answer1_2 = new Answer(question1_2, "Kyl", question1_2.getType());
	

			surveyRepository.save(survey1);

			questionRepository.save(question1);
			questionRepository.save(question1_2);
			
			answerRepository.save(answer1);
			//answerRepository.save(answer1_2);

			List<String> possibleAns2 = new ArrayList<String>();

			possibleAns2.add("Kyllä");
			possibleAns2.add("Ei");
			possibleAns2.add("Ehkä");
		

			// kys 2
			Survey survey2 = new Survey("Lounasravintolan palautekysely", "Tällä kyselyllä selvitetään, että mitkä ruuat ovat erityisesti olleet opiskelijoiden mieleen ja millaisia ruokatoiveita heillä voisi olla.");
			Question question2_1 = new Question("Mikä päivä tänään on?", survey2, QuestionType.TEXT, null);
			Question question2_2 = new Question("Mitä söit tänään?", survey2, QuestionType.TEXT, null);
			Question question2_3 = new Question("Mitä pidit tämän päivän annoksestasi?", survey2, QuestionType.TEXT, null);
			Question question2_4 = new Question("Millaista tai mitä ruokaa toivoisit meidän tarjoavan?", survey2, QuestionType.TEXT,null);
			Question question2_5 = new Question("Söisitko ruokaa uudestaan?", survey2, QuestionType.RADIOHEAD, possibleAns2);
 
			surveyRepository.save(survey2);
			questionRepository.save(question2_1);
			questionRepository.save(question2_2);
			questionRepository.save(question2_3);
			questionRepository.save(question2_4);
			questionRepository.save(question2_5);

			Answer answer2_1 = new Answer(question2_1, "Torstai 19.11.2026", question2_1.getType());
			Answer answer2_2 = new Answer(question2_2, "Makaronilaatikko", question2_2.getType());
			Answer answer2_3 = new Answer(question2_3, "Oli hyvää, mutta hieman mauton. Ketsupin kanssa oli oikein maistuvaa silti.", question2_3.getType());
			Answer answer2_4 = new Answer(question2_4, "Jonain erikoispäivänä toivoisin pizzaa", question2_4.getType());
			Answer answer2_5 = new Answer(question2_5, possibleAns2.get(2), question2_5.getType());

			answerRepository.save(answer2_1);
			answerRepository.save(answer2_2);
			answerRepository.save(answer2_3);
			answerRepository.save(answer2_4);
			answerRepository.save(answer2_5);

			// kys 3
			Survey survey3 = new Survey("Palautekysely", "Tämä kysely on kohdistettu Haaga-Helian opisikelijoille. Palautetta pyydetään opettajien toimintavoista kurssien aikana ja toivotaan, että opiskelijat ilmiantavat epäoikeudenmukaisen käytöksen, mikäli sellaista havaitaan. Palautteet kerätään, jotta voidaan ottaa tarpeenmukaiset toimenpiteet käyttöön opettajan toimintatapojen parantamiseksi.");
			
			Question question3_1 = new Question("Kenestä opettajasta on kyse?", survey3, QuestionType.TEXT, null);
			Question question3_2 = new Question("Mikä kurssitoteutus on kyseessä? (Kirjaa myös kurssikoodi)", survey3, QuestionType.TEXT, null);
			Question question3_3 = new Question("Millaisena koit kurssin?", survey3, QuestionType.TEXT, null);
			Question question3_4 = new Question("Ilmenikö kurssin aikana epäoikeudenmukaista käytöstä opettajan toimesta? Jos kyllä, kirjaa vapaalla sanalla havaitsemastasi käytöksestä.", survey3, QuestionType.TEXT, null);
			Question question3_5 = new Question("Miten haluaisit, että palautteesi kanssa edetään?", survey3, QuestionType.TEXT, null);

			surveyRepository.save(survey3);
			questionRepository.save(question3_1);
			questionRepository.save(question3_2);
			questionRepository.save(question3_3);
			questionRepository.save(question3_4);
			questionRepository.save(question3_5);

			Survey survey4 = new Survey("Joulu Haaga-Heliassa","Tässä kyselyssä kartoitetaan opiskelijoiden joulumieltä ja ajatuksia siitä, miten joulutunnelmaa voidaan tuoda koululle." );

			Question question4_1 = new Question("Pidätkö joulusta?", survey4, QuestionType.RADIOHEAD, possibleAns2);
			Question question4_2 = new Question("Koetko, että joulutunnelmaa on tuotu Haaga-Helian kampukselle?", survey4, QuestionType.RADIOHEAD, possibleAns2);
			Question question4_3 = new Question("Kaipaisitko enemmän jouluista tunnelmaa Haaga-Helian kampukselle?", survey4, QuestionType.RADIOHEAD, possibleAns2);
			Question question4_4 = new Question("Millaista?", survey4, QuestionType.TEXT, null);

			surveyRepository.save(survey4);
			questionRepository.save(question4_1);
			questionRepository.save(question4_2);
			questionRepository.save(question4_3);
			questionRepository.save(question4_4);

			Answer answer4_1 = new Answer(question4_1, possibleAns2.get(0), question4_1.getType());
			Answer answer4_2 = new Answer(question4_2, possibleAns2.get(1), question4_2.getType());
			Answer answer4_3 = new Answer(question4_3, possibleAns2.get(0), question4_3.getType());
			Answer answer4_4 = new Answer(question4_4, "Enemmän jouluvalojoa ja jouluisia tai talvisia koristeita ympäri taloa.", question4_4.getType());

			answerRepository.save(answer4_1);
			answerRepository.save(answer4_2);
			answerRepository.save(answer4_3);
			answerRepository.save(answer4_4);
 		};	
	}

}
