package fr.vlik;

import static fr.vlik.BetterVisualGF.console;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Loader {
	
	public static final String ENCODE_TW = "Big5-HKSCS";
	public static final String ENCODE_EU = "Cp1252";
	
	public static final String SAC = "G00003";
	public static final String SACBLEU = "G00002";
	public static final String COFFRE = "G00005";
	public static final String COFFREBOIS = "G00001";
	public static final String COFFREVERT = "G00006";
	public static final String COFFREBLEU = "G00008";
	public static final String COFFREGOLD = "G00007";
	
	public static final Set<String> idIcons = new TreeSet<>();
	
	@SuppressWarnings("serial")
	public static GFFile[] getGFFileData() {
		return new GFFile[] {
			new GFFile("data/Translate/FR/T_Title.ini", ENCODE_EU, new ArrayList<Modification>() {{
				add(new Modification("(Perte de", "2,5 %", "2%"));
			}}),
			new GFFile("data/db/C_Item.ini", ENCODE_TW, new ArrayList<Modification>() {{
				// Livre d'énergie : Coffre gold
				add(new Modification("9989", COFFRE, COFFREGOLD));
				add(new Modification("9990", COFFRE, COFFREGOLD));
				add(new Modification("9991", COFFRE, COFFREGOLD));
				add(new Modification("9992", COFFRE, COFFREGOLD));
				add(new Modification("10827", COFFRE, COFFREGOLD));
				add(new Modification("10828", COFFRE, COFFREGOLD));
				add(new Modification("10829", COFFRE, COFFREGOLD));
				add(new Modification("10830", COFFRE, COFFREGOLD));
				add(new Modification("11407", COFFRE, COFFREGOLD));
				add(new Modification("11408", COFFRE, COFFREGOLD));
				add(new Modification("11409", COFFRE, COFFREGOLD));
				add(new Modification("11410", COFFRE, COFFREGOLD));
				add(new Modification("11469", COFFRE, COFFREGOLD));
				add(new Modification("11470", COFFRE, COFFREGOLD));
				add(new Modification("11471", COFFRE, COFFREGOLD));
				add(new Modification("11486", COFFRE, COFFREGOLD));
				add(new Modification("11487", COFFRE, COFFREGOLD));
				add(new Modification("11488", COFFRE, COFFREGOLD));
				add(new Modification("11489", COFFRE, COFFREGOLD));
				add(new Modification("11512", COFFRE, COFFREGOLD));
				add(new Modification("11513", COFFRE, COFFREGOLD));
				add(new Modification("11514", COFFRE, COFFREGOLD));
				add(new Modification("19980", COFFRE, COFFREGOLD));
				add(new Modification("19981", COFFRE, COFFREGOLD));
				add(new Modification("19982", COFFRE, COFFREGOLD));
				add(new Modification("19983", COFFRE, COFFREGOLD));
				// Composant souvenir
				add(new Modification("11860", SAC, SACBLEU));
				add(new Modification("11861", SAC, SACBLEU));
				add(new Modification("11908", SAC, SACBLEU));
				add(new Modification("11909", SAC, SACBLEU));
				add(new Modification("11911", SAC, SACBLEU));
				// Costume 25 : Formule vert, Compo sac
				add(new Modification("14922", COFFRE, COFFREVERT));
				add(new Modification("14923", COFFRE, SAC));
				add(new Modification("14924", COFFRE, SAC));
				add(new Modification("14925", COFFRE, COFFREVERT));
				add(new Modification("14926", COFFRE, SAC));
				add(new Modification("14927", COFFRE, SAC));
				// Cape orange : Coffre gold
				add(new Modification("14930", COFFREBLEU, COFFREGOLD));
				add(new Modification("14931", COFFREBLEU, COFFREGOLD));
				add(new Modification("14932", COFFREBLEU, COFFREGOLD));
				add(new Modification("14933", COFFREBLEU, COFFREGOLD));
				add(new Modification("14934", COFFREBLEU, COFFREGOLD));
				add(new Modification("14940", COFFREBLEU, COFFREGOLD));
				add(new Modification("14941", COFFREBLEU, COFFREGOLD));
				add(new Modification("14942", COFFREBLEU, COFFREGOLD));
				add(new Modification("14943", COFFREBLEU, COFFREGOLD));
				add(new Modification("14944", COFFREBLEU, COFFREGOLD));
				// Cape bleu : Coffre bleu
				add(new Modification("14935", COFFREVERT, COFFREBLEU));
				add(new Modification("14936", COFFREVERT, COFFREBLEU));
				add(new Modification("14937", COFFREVERT, COFFREBLEU));
				add(new Modification("14938", COFFREVERT, COFFREBLEU));
				add(new Modification("14939", COFFREVERT, COFFREBLEU));
				// Formule cape 25 : Coffre Bois
				add(new Modification("14945", COFFREGOLD, COFFREBOIS));
				add(new Modification("14946", COFFREGOLD, COFFREBOIS));
				add(new Modification("14947", COFFREGOLD, COFFREBOIS));
				add(new Modification("14948", COFFREGOLD, COFFREBOIS));
				add(new Modification("14949", COFFREGOLD, COFFREBOIS));
				// Tonic 20 : Coffre Vert
				add(new Modification("16973", COFFRE, COFFREVERT));
				add(new Modification("16974", COFFRE, COFFREVERT));
				add(new Modification("16975", COFFRE, COFFREVERT));
				add(new Modification("16976", COFFRE, COFFREVERT));
				add(new Modification("16977", COFFRE, COFFREVERT));
				// Formule Anneau 15 : Coffre Bois
				add(new Modification("16904", COFFRE, COFFREBOIS));
				add(new Modification("16905", COFFRE, COFFREBOIS));
				add(new Modification("16906", COFFRE, COFFREBOIS));
				add(new Modification("16907", COFFRE, COFFREBOIS));
				add(new Modification("16908", COFFRE, COFFREBOIS));
				// Anneau orange : Coffre Gold
				add(new Modification("16909", COFFREBLEU, COFFREGOLD));
				add(new Modification("16910", COFFREBLEU, COFFREGOLD));
				add(new Modification("16911", COFFREBLEU, COFFREGOLD));
				add(new Modification("16912", COFFREBLEU, COFFREGOLD));
				add(new Modification("16913", COFFREBLEU, COFFREGOLD));
				// Costume 10 : Formule vert, Compo sac
				add(new Modification("16939", COFFREBLEU, COFFREVERT));
				add(new Modification("16940", COFFREVERT, SAC));
				add(new Modification("16941", COFFREVERT, SAC));
				add(new Modification("16942", COFFREBLEU, COFFREVERT));
				add(new Modification("16943", COFFREVERT, SAC));
				add(new Modification("16944", COFFREVERT, SAC));
				// Formule royale, vindicatrice : Coffre vert, bleu
				add(new Modification("17882", COFFRE, COFFREVERT));
				add(new Modification("17883", COFFRE, COFFREVERT));
				add(new Modification("17884", COFFRE, COFFREVERT));
				add(new Modification("17885", COFFRE, COFFREVERT));
				add(new Modification("17886", COFFRE, COFFREVERT));
				add(new Modification("17887", COFFRE, COFFREVERT));
				add(new Modification("17888", COFFRE, COFFREVERT));
				add(new Modification("17889", COFFRE, COFFREVERT));
				add(new Modification("17890", COFFRE, COFFREBLEU));
				add(new Modification("17891", COFFRE, COFFREBLEU));
				add(new Modification("17892", COFFRE, COFFREBLEU));
				add(new Modification("17893", COFFRE, COFFREBLEU));
				add(new Modification("17894", COFFRE, COFFREBLEU));
				add(new Modification("17895", COFFRE, COFFREBLEU));
				add(new Modification("17896", COFFRE, COFFREBLEU));
				add(new Modification("17897", COFFRE, COFFREBLEU));
				add(new Modification("17898", COFFRE, COFFREBLEU));
				add(new Modification("17899", COFFRE, COFFREBLEU));
				add(new Modification("17900", COFFRE, COFFREBLEU));
				// Costume 15 : Formule vert, Compo sac
				add(new Modification("17904", COFFRE, COFFREVERT));
				add(new Modification("17905", COFFRE, SAC));
				add(new Modification("17906", COFFRE, SAC));
				// Costume 20 : Formule vert, Compo sac
				add(new Modification("17907", COFFREBLEU, COFFREVERT));
				add(new Modification("17908", COFFREVERT, SAC));
				add(new Modification("17909", COFFREVERT, SAC));
				// Coffre cristal 20 : Sac bleu
				add(new Modification("17912", COFFRE, SACBLEU));
				// Bouteille 30 : Coffre Vert
				add(new Modification("18936", COFFRE, COFFREVERT));
				add(new Modification("18937", COFFRE, COFFREVERT));
				add(new Modification("18938", COFFRE, COFFREVERT));
				add(new Modification("18939", COFFRE, COFFREVERT));
				add(new Modification("18940", COFFRE, COFFREVERT));
				// Cape orange 30 : Coffre gold
				add(new Modification("18961", COFFREBLEU, COFFREGOLD));
				add(new Modification("18962", COFFREBLEU, COFFREGOLD));
				add(new Modification("18963", COFFREBLEU, COFFREGOLD));
				add(new Modification("18964", COFFREBLEU, COFFREGOLD));
				add(new Modification("18965", COFFREBLEU, COFFREGOLD));
				add(new Modification("18971", COFFREBLEU, COFFREGOLD));
				add(new Modification("18972", COFFREBLEU, COFFREGOLD));
				add(new Modification("18973", COFFREBLEU, COFFREGOLD));
				add(new Modification("18974", COFFREBLEU, COFFREGOLD));
				add(new Modification("18975", COFFREBLEU, COFFREGOLD));
				// Cape bleu 30 : Coffre bleu
				add(new Modification("18966", COFFREVERT, COFFREBLEU));
				add(new Modification("18967", COFFREVERT, COFFREBLEU));
				add(new Modification("18968", COFFREVERT, COFFREBLEU));
				add(new Modification("18969", COFFREVERT, COFFREBLEU));
				add(new Modification("18970", COFFREVERT, COFFREBLEU));
				// Formule cape 30 : Coffre Bois
				add(new Modification("18976", COFFREGOLD, COFFREBOIS));
				add(new Modification("18977", COFFREGOLD, COFFREBOIS));
				add(new Modification("18978", COFFREGOLD, COFFREBOIS));
				add(new Modification("18979", COFFREGOLD, COFFREBOIS));
				add(new Modification("18980", COFFREGOLD, COFFREBOIS));
				// Formule absolue, prestigieuse
				add(new Modification("19014", COFFRE, COFFREVERT));
				add(new Modification("19015", COFFRE, COFFREVERT));
				add(new Modification("19016", COFFRE, COFFREVERT));
				add(new Modification("19017", COFFRE, COFFREVERT));
				add(new Modification("19018", COFFRE, COFFREVERT));
				add(new Modification("19019", COFFRE, COFFREVERT));
				add(new Modification("19020", COFFRE, COFFREVERT));
				add(new Modification("19021", COFFRE, COFFREVERT));
				add(new Modification("19022", COFFRE, COFFREVERT));
				add(new Modification("19023", COFFRE, COFFREVERT));
				add(new Modification("19024", COFFRE, COFFREVERT));
				add(new Modification("19025", COFFRE, COFFREVERT));
				add(new Modification("19026", COFFRE, COFFREVERT));
				add(new Modification("19027", COFFRE, COFFREVERT));
				add(new Modification("19028", COFFRE, COFFREVERT));
				add(new Modification("19029", COFFRE, COFFREVERT));
				add(new Modification("19030", COFFRE, COFFREVERT));
				add(new Modification("19031", COFFRE, COFFREVERT));
				add(new Modification("19032", COFFRE, COFFREVERT));
				add(new Modification("19033", COFFRE, COFFREVERT));
				add(new Modification("19034", COFFRE, COFFREVERT));
				add(new Modification("19035", COFFRE, COFFREVERT));
				add(new Modification("19041", COFFRE, COFFREVERT));
				add(new Modification("19042", COFFRE, COFFREVERT));
				add(new Modification("19043", COFFRE, COFFREVERT));
				// Ornement ancestral : Sac bleu
				add(new Modification("34502", SAC, SACBLEU));
			}}),
			new GFFile("data/Translate/FR/T_Item.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// Nommage formule, perle
				add(new Modification("17869", "d'Occultisme", "de brutalité"));
				add(new Modification("17882", "royale", "du sceau royal"));
				add(new Modification("17883", "royale", "de cage royale"));
				add(new Modification("17884", "royale", "des limbes royales"));
				add(new Modification("17885", "royale", "de brèche royale"));
				add(new Modification("17886", "royale", "de métamorphose royale"));
				add(new Modification("17887", "royale", "de magie royale"));
				add(new Modification("17888", "royale", "de brutalité royale"));
				add(new Modification("17889", "royale", "de précision royale"));
				add(new Modification("17890", "vindicatrice", "de sceau vindicateur"));
				add(new Modification("17891", "vindicatrice", "de cage vindicatrice"));
				add(new Modification("17892", "vindicatrice", "des limbes vindicatrices"));
				add(new Modification("17893", "vindicatrice", "de brèche vindicatrice"));
				add(new Modification("17894", "vindicatrice", "de métamorphose vindicatrice"));
				add(new Modification("17895", "vindicatrice", "de magie vindicatrice"));
				add(new Modification("17896", "vindicatrice", "de brutalité vindicatrice"));
				add(new Modification("17897", "vindicatrice", "de précision vindicatrice"));
				add(new Modification("17898", "vindicatrice", "rouillée vindicatrice"));
				add(new Modification("17899", "vindicatrice", "corrompue vindicatrice"));
				add(new Modification("17900", "vindicatrice", "d'enchevêtrement vindicatrice"));
				add(new Modification("18997", "dévoreur", "destructeur"));
				add(new Modification("19014", "absolue", "de cruauté absolue"));
				add(new Modification("19015", "absolue", "de restreinte absolue"));
				add(new Modification("19016", "absolue", "du faucon absolu"));
				add(new Modification("19017", "absolue", "de passion absolue"));
				add(new Modification("19018", "absolue", "du dévoreur absolu"));
				add(new Modification("19019", "absolue", "du destructeur absolu"));
				add(new Modification("19020", "absolue", "de renaissance absolue"));
				add(new Modification("19021", "absolue", "de lorica absolue"));
				add(new Modification("19022", "absolue", "de bénédiction absolue"));
				add(new Modification("19023", "absolue", "d'armure absolue"));
				add(new Modification("19024", "absolue", "de frontière absolue"));
				add(new Modification("19025", "prestigieuse", "de cruauté prestigieuse"));
				add(new Modification("19026", "prestigieuse", "de restreinte prestigieuse"));
				add(new Modification("19027", "prestigieuse", "du faucon prestigieux"));
				add(new Modification("19028", "prestigieuse", "de passion prestigieuse"));
				add(new Modification("19029", "prestigieuse", "du dévoreur prestigieux"));
				add(new Modification("19030", "prestigieuse", "de destruction prestigieuse"));
				add(new Modification("19031", "prestigieuse", "de renaissance prestigieuse"));
				add(new Modification("19032", "prestigieuse", "de lorica prestigieuse"));
				add(new Modification("19033", "prestigieuse", "de bénédiction prestigieuse"));
				add(new Modification("19034", "prestigieuse", "d'armure prestigieuse"));
				add(new Modification("19035", "prestigieuse", "de frontière prestigieuse"));
				add(new Modification("19041", "royale", "rouillée royale"));
				add(new Modification("19042", "royale", "corrompue royale"));
				add(new Modification("19043", "royale", "d'enchevêtrement royale"));
			}}),
			new GFFile("data/Translate/FR/T_ItemMall.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// Scorpion doré
				add(new Modification("45816", "pourpre", "doré"));
				add(new Modification("45817", "pourpre", "doré"));
				add(new Modification("45818", "pourpre", "doré"));
			}}),
			new GFFile("data/db/C_ItemMall.ini", ENCODE_TW, new ArrayList<Modification>() {{
				// Pack d'argile
				add(new Modification("49211", "I00436", "I00435"));
				add(new Modification("49213", "I00436", "I01258"));
			}}),
			new GFFile("data/Translate/FR/T_Enchant.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// Scorpion doré
				add(new Modification("49364", "pourpre", "doré"));
				// Nommage formule, perle
				add(new Modification("15735", "dévoreur", "destructeur"));
				add(new Modification("59642", "d'explosion", "de brutalité"));
				add(new Modification("59650", "d'explosion", "de brutalité"));
			}}),
			new GFFile("data/Translate/FR/T_Node.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// Zone
				add(new Modification("47", "Côte de Fer Parallèle", "4D - Côte de Fer"));
				add(new Modification("48", "Vallée des Mines Parallèle", "4D - Vallée des Mines"));
				add(new Modification("49", "Crête Rouge Parallèle", "4D - Crête Rouge"));
				add(new Modification("50", "Forêt des Sprites Parallèle", "4D - Forêt des Sprites"));
				add(new Modification("51", "Forêt de la Peste Parallèle", "4D - Forêt de la Peste"));
				add(new Modification("52", "Plaine de Kaslow Parallèle", "4D - Plaine de Kaslow"));
				add(new Modification("53", "Forêt de Gaïa Parallèle", "4D - Forêt de Gaïa"));
				add(new Modification("54", "Forêt du Clair de Lune Parallèle", "4D - Forêt du Clair de Lune"));
				add(new Modification("55", "Forêt Ancestrale Parallèle", "4D - Forêt Ancestrale"));
				add(new Modification("56", "Quatrième Dimension - Val du Chevalier", "4D - Val du Chevalier"));
				add(new Modification("57", "Quatrième Dimension - Baie de Ballerine", "4D - Baie de Ballerine"));
				add(new Modification("58", "Quatrième Dimension - Royaume polaire antique", "4D - Royaume polaire antique"));
				add(new Modification("59", "Quatrième Dimension.Côte des Naufrages", "4D - Côte des Naufrages"));
				add(new Modification("60", "Quatrième Dimension.Forêt des Flocons", "4D - Forêt des Flocons"));
				add(new Modification("259", "Quatrième Dimension - Baie de Ballerine", "4D - Baie de Ballerine"));
				add(new Modification("262", "Réincarnation?Caverne de la prairie", "Caverne de la prairie Réinca"));
				add(new Modification("263", "Réincarnation?Mine Interdite", "Mine Interdite Réinca"));
				add(new Modification("264", "Réincarnation?Terre du Sceau du Monstre Marin", "Terre du Sceau du Monstre Marin Réinca"));
				add(new Modification("265", "Réincarnation?Siwa d'Antan", "Siwa d'Antan Réinca"));
				add(new Modification("266", "Réincarnation?Echo Cave", "Caverne de l'Écho Réinca"));
				add(new Modification("267", "Réincarnation?Salle des Lamentations", "Salle des Lamentations Réinca"));
				add(new Modification("268", "Réincarnation?Gueule Rugissante", "Gueule Rugissante Réinca"));
				add(new Modification("269", "Réincarnation?Chambre Close du Lion", "Chambre Close du Lion Réinca"));
				add(new Modification("270", "Réincarnation?Chambre Secrète du Mouton d'Or", "Chambre Secrète du Mouton d'Or Réinca"));
				add(new Modification("271", "Réincarnation?Temple abandonné", "Temple abandonné Réinca"));
				add(new Modification("272", "Réincarnation?Zone interdite de la Vierge", "Zone interdite de la Vierge Réinca"));
				add(new Modification("273", "Réincarnation?Tombeau du Roi Saint", "Tombeau du Roi Saint Réinca"));
				add(new Modification("274", "Réincarnation?Terre de la Bête Divine", "Terre de la Bête Divine Réinca"));
				add(new Modification("275", "Réincarnation?Ancienne Cité Vinicole", "Ancienne Cité Vinicole Réinca"));
				add(new Modification("275", "Réincarnation?Forteresse Mécanisée Engloutie B1", "Forteresse Mécanisée Engloutie B1 Réinca"));
				add(new Modification("275", "Réincarnation?Forteresse Mécanisée EngloutieB2", "Forteresse Mécanisée Engloutie B2 Réinca"));
				add(new Modification("275", "Réincarnation?Tour du Phénix", "Tour du Phénix Réinca"));
				add(new Modification("275", "Réincarnation?Flammes Noires infernales", "Flammes Noires infernales Réinca"));
				add(new Modification("275", "Réincarnation?Caverne", "Caverne Réinca"));
			}}),
			new GFFile("data/Translate/FR/T_TextIndex.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// HDV
				add(new Modification("988", "Matières premières gazeuses", "Gaz"));
				add(new Modification("989", "Matières premières de pigmentation", "Pigment"));
				// Tchat
				add(new Modification("9260", "Vous avez obtenu", "Acquis"));
				add(new Modification("9268", "Échec de l'utilisation de la COMP %s1", "[%s1] échoué !"));
				add(new Modification("9269", "Vous avez maintenant la COMP", "[+] :"));
				add(new Modification("9270", "Vous n'avez plus la COMP", "[-] :"));
				add(new Modification("9271", "un total de %s3 DÉG.", ": %s3 dég"));
				add(new Modification("9272", "un total de %s3 points de vie", ": %s3 PV"));
				add(new Modification("9273", "%s3 PM.", ": %s3 PM"));
				add(new Modification("9274", "un total de", ":"));
				add(new Modification("10053", "%s1a initié la bénédiction de ", "%s1 a initié la bénédiction de"));
				add(new Modification("11094", "  Le Donjon %s1, ne peut pas être réinitialisé de suite. Vous devez d'abord sortir du Donjon", "Il faut sortir pour réinitialiser le donjon %s1."));
				add(new Modification("11097", "Le Donjon %s1, ne peut pas être réinitialisé de suite. Vous devez d'abord sortir du Donjon", "Il faut sortir pour réinitialiser le donjon %s1."));
				add(new Modification("11453", "Tout le monde a abandonné le lancement de dés pour %s1", "Abandon général pour [%s1]"));
				add(new Modification("11454", "a abandonné le lancement de dés", "rejette"));
				add(new Modification("11455", "a cliqué sur demander sur %s2 et a obtenu un %s3", "joue pour %s2 : [%s3]"));
				add(new Modification("11456", "a cliqué sur céder sur %s2 et a obtenu un %s3", "cède pour %s2 : [%s3]"));
				add(new Modification("11457", "D'autres objets sont en attente. Attendez que les dés soient lancés. Celui-ci ne peut pas être récupéré pour le moment.", "5 objets sont déjà en attente."));
				add(new Modification("14144", "L'instance fermera dans %s1 secondes. Tous les joueurs seront téléportés vers leur point enregistré.", "Fermeture de l'instance dans %s1s."));
				add(new Modification("15253", "L'instance fermera dans %s1 secondes. Les joueurs qui possèdent encore des points de défi seront téléportés au niveau suivant.", "TDB : Étage suivant dans %s1s."));
				// Boutique
				add(new Modification("9697", "Lim.", "Promo"));
				add(new Modification("9700", "Objet de croissance", "Craft"));
				add(new Modification("9701", "Costume classe", "Optimisation"));
				add(new Modification("9702", "Matériel spécial", "Cosmétique"));
				// Explorateur
				add(new Modification("15510", "Classe d'Explorateur", "Explorateur"));
				// TDB
				add(new Modification("15550", "Marcheur du Vide :", ":"));
				add(new Modification("15551", "Défenseur royal :", ":"));
				// Option
				add(new Modification("15654", "Refuser de s'asseoir ensemble", "Refus trône"));
				add(new Modification("18108", "Refuser de regarder", "Stuff privé"));
				// Interface de mob
				add(new Modification("17346", "Les monstres lâchent des objets.", "Butins"));
				add(new Modification("17347", "Compétences de monstres", "Compétences"));
				// Statistiques détaillées
				add(new Modification("17613", "DÉG", "Dégât"));
				add(new Modification("17615", "Mêlée Attaque-base DÉG", "Deg Std Mêlée"));
				add(new Modification("17617", "Distance Attaque-base DÉG", "Deg Std Distance"));
				add(new Modification("17619", "Mêlée Compétences P. DÉG", "Deg Comp Physique"));
				add(new Modification("17621", "Compétences Magiques DÉG", "Deg Comp Magique"));
				add(new Modification("17631", "Mêlée CRIT P. DÉG", "Deg Crit Physique"));
				add(new Modification("17633", "CRIT M. DÉG", "Deg Crit Magique"));
				add(new Modification("17637", "ATQ Mêlée Vitesse", "Vit Atk Mêlée"));
				add(new Modification("17639", "ATQ Distance Vitesse", "Vit Atk Distance"));
				add(new Modification("17641", "Vitesse de lancement des sorts.", "Vit Incantation"));
				add(new Modification("17643", "PRÉC", "Précision"));
				add(new Modification("17645", "Mêlée PRÉC", "Toucher Mêlée/Magique"));
				add(new Modification("17647", "Distance PRÉC.", "Toucher Distance"));
				add(new Modification("17650", "Boost de chance critique physique en mêlée.", "Taux Crit Physique"));
				add(new Modification("17652", "Boost à distance de la chance de critique physique.", "Taux Crit Distance"));
				add(new Modification("17663", "Non équipé d'un bouclier.", "Bouclier non équipé"));
				add(new Modification("17722", "Physique Critique", "Taux Crit Physique"));
				add(new Modification("17723", "Blessure physique grave", "Deg Crit Physique"));
				add(new Modification("17724", "Magie critique", "Taux Crit Magique"));
				add(new Modification("17725", "Dommages magiques explosifs.", "Deg Crit Magique"));
				add(new Modification("17726", "Valeur de précision", "Toucher"));
				add(new Modification("17729", "Contre les combattants", "Contre les combattants"));
				add(new Modification("17731", "Contre les archère", "Contre les archers"));
				add(new Modification("17733", "Affronter le Prêtre", "Contre les prêtres"));
				add(new Modification("17735", "Affronter la classe de Mage", "Contre les mages"));
				add(new Modification("17737", "Affronter le Mécanicien", "Contre les mécaniciens"));
				add(new Modification("17739", "Affronter l'Explorateur", "Contre les explorateurs"));
				add(new Modification("17757", "Véritable Physique DÉG Sacré", "Deg Sacré Phys"));
				add(new Modification("17758", "Véritable Magie DÉG Sacré", "Deg Sacré Mag"));
				add(new Modification("17759", "Véritable PhysiqueDÉG Ombre", "Deg Ombre Phys"));
				add(new Modification("17760", "Véritable Magie DÉG Ombre", "Deg Ombre Mag"));
				add(new Modification("17761", "Véritable Physique DÉG Nature", "Deg Nature Phys"));
				add(new Modification("17762", "Véritable magie DÉG Nature", "Deg Nature Mag"));
				add(new Modification("17763", "Véritable dégât physique Foudre", "Deg Foudre Phys"));
				add(new Modification("17764", "Véritable magie DÉG Foudre", "Deg Foudre Mag"));
				add(new Modification("17765", "Véritable PhysiqueDÉG Feu", "Deg Feu Phys"));
				add(new Modification("17766", "Véritable magie DÉG Feu", "Deg Feu Mag"));
				add(new Modification("17767", "Véritable Physique DÉG Glace", "Deg Glace Phys"));
				add(new Modification("17768", "Véritable magie Glace DÉG", "Deg Glace Mag"));
				add(new Modification("17771", "Bête Physique spécialisé", "Physique vs Bête"));
				add(new Modification("17772", "Bête magique spécialisé", "Magique vs Bête"));
				add(new Modification("17773", "Plante Physique spécialisé", "Physique vs Plante"));
				add(new Modification("17774", "Plante magique spécialisée dans la lutte", "Magique vs Plante"));
				add(new Modification("17775", "Humanoïde Physique spécialisé", "Physique vs Humanoïde"));
				add(new Modification("17776", "Humanoïde spécialisé dans la magie noire.", "Magique vs Humanoïde"));
				add(new Modification("17777", "Élémentaire Physique spécialisé", "Physique vs Élémentaire"));
				add(new Modification("17778", "Élémentaire magie spécialisée dans la lutte.", "Magique vs Élémentaire"));
				add(new Modification("17779", "Mécanique Physique spécialisé", "Physique vs Mécanique"));
				add(new Modification("17780", "Mécanique contre la magie", "Magique vs Mécanique"));
				add(new Modification("17781", "Mort-VivantPhysique spécialisé", "Physique vs Mort-Vivant"));
				add(new Modification("17782", "Mort-Vivant est spécialisé dans la magie.", "Magique vs Mort-Vivant"));
				add(new Modification("17783", "DémonPhysique spécialisé", "Physique vs Démon"));
				add(new Modification("17784", "Démon magie spécialisée", "Magique vs Démon"));
				add(new Modification("17787", "Attaque de base en mêlée réduisant les dégâts.", "Red Std Mêlée"));
				add(new Modification("17789", "Attaque à distance réduisant les dégâts.", "Red Std Distance"));
				add(new Modification("17791", "Compétence physique réduisant les dégâts.", "Red Comp Physique"));
				add(new Modification("17793", "Réduction des dégâts de compétences magiques.", "Red Comp Magique"));
				add(new Modification("17797", "Résistance physique", "Red Pén Physique"));
				add(new Modification("17799", "Résistance à la pénétration magique", "Red Pén Magique"));
				add(new Modification("17803", "Probabilité de résistance aux coups critiques du corps", "Red Tx Crt Physique"));
				add(new Modification("17805", "Augmentation de la résistance aux dégâts critiques physiques", "Red Dg Crt Physique"));
				add(new Modification("17807", "Probabilité de résistance à l'attaque magique.", "Red Tx Crt Magique"));
				add(new Modification("17809", "Augmentation des dégâts critiques magiques", "Red Dg Crt Magique"));
				add(new Modification("17813", "Probabilité de blocage du bouclier", "Parade"));
				add(new Modification("17815", "Bloquer pour éviter les dégâts.", "Dégât Parés"));
				add(new Modification("17819", "Dégâts physiques renvoyés", "Reflet Physique"));
				add(new Modification("17821", "Dégâts Magiques Rebondissants", "Reflet Magique"));
				add(new Modification("17826", "Résistance aux coups critiques du corps", "Red Tx Crt Physique"));
				add(new Modification("17827", "Résistance aux blessures physiques", "Red Dg Crt Physique"));
				add(new Modification("17828", "Résistance aux coups critiques magiques.", "Red Tx Crt Magique"));
				add(new Modification("17829", "Résistance aux dégâts magiques", "Red Dg Crt Magique"));
				add(new Modification("17830", "Valeur d'évitement", "Esquive"));
				add(new Modification("17831", "Résistance physique", "Réd Pén Physique"));
				add(new Modification("17832", "Résistance à la pénétration magique", "Réd Pén Magique"));
				add(new Modification("17833", "Contre les combattants", "Encaisser les combattants"));
				add(new Modification("17835", "Contre les archère", "Encaisser les archers"));
				add(new Modification("17837", "Affronter le Prêtre", "Encaisser les prêtres"));
				add(new Modification("17839", "Affronter la classe de Mage", "Encaisser les mages"));
				add(new Modification("17841", "Affronter le Mécanicien", "Encaisser les mécaniciens"));
				add(new Modification("17843", "Affronter l'Explorateur", "Encaisser les explorateurs"));
				add(new Modification("17847", "Probabilité de défaillance élevée", "Interruption comp"));
				add(new Modification("17849", "Valeur de haine", "Menace"));
				add(new Modification("17853", "Valeur de Guérison", "Soin donné"));
				add(new Modification("17855", "Valeur de Guérison", "Soin reçu"));
				add(new Modification("17863", "Attaque régénérante", "Regen Standard"));
				add(new Modification("17865", "Compétence physique - vampirisme.", "Regen Comp Physique"));
				add(new Modification("17867", "Compétence magique de vampirisme.", "Regen Comp Magique"));
				add(new Modification("17869", "Attaque d'Absorption PM", "Attaque d'Absorption PM"));
				add(new Modification("17871", "Compétence physique qui absorbe la magie.", "Absorbe PM Comp Phys"));
				add(new Modification("17873", "Compétence magique d'absorption de magie.", "Absorbe PM Comp Mag"));
				add(new Modification("17879", "Dommages de compétence Physique à distance.", "Deg Comp Distance"));
				add(new Modification("17881", "Boost à distance des dégâts critiques physiques", "Deg Crit Distance"));
				// Autre
				add(new Modification("18043", "Réinitialiser la spécialisation.", "Reset spé"));				
			}}),
			new GFFile("data/Translate/FR/T_Npc.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// GangsAP
				add(new Modification("64038", "ChivasRégal", "GangsAP"));
				add(new Modification("64110", "ChivasRégal", "GangsAP"));
			}}),
			new GFFile("data/Translate/FR/T_Dialogue.ini", ENCODE_EU, new ArrayList<Modification>() {{
				// Sephi
				add(new Modification("204", "L'École de Magie d'Ilya est pleine de talents et de livres magiques.", "VLIK est l'arcaniste qui a conçu de nombreux outils, voici son Discord : https://discord.gg/CY8sC5d"));
				add(new Modification("209", "La technologie mécanique de Technopolis est en plein développement !", "L'UI black pack et le datapack BetterGF sont constamment mis à jour !"));
				add(new Modification("214", "Nheroes", "VLIK"));
				add(new Modification("231", "Yegita et Shaenre", "Lokelani et SuperPanda"));
				add(new Modification("234", "PandaBleu", "Dyldi"));
				add(new Modification("245", "Thromatisme", "Sephiroth"));
				add(new Modification("246", "Ilya est une ville splendide qui se fond dans la nature.", "Ilya est la ville préféré de VLIK, vous avez toutes vos chances de le rencontrer ici."));
				add(new Modification("254", "la petite Zomette est la plus puissante Exorciste", "le petit Socri est le plus puissant Shinobi"));
				add(new Modification("307", "Highlander", "Bizette"));
			}}),
			changeEquipIcon(),
		};
	}
	
	public static GFFile changeEquipIcon() {
		List<Modification> cEnchant = new ArrayList<>();
		
		Map<String, String[]> items = loadFile("C_Item");
		Map<String, String[]> itemMalls = loadFile("C_ItemMall");
		
		console.append("Génération d'icones d'arme");
		
		for(String[] valueItem : items.values()) {
			if(!valueItem[10].equals("")) {
				int type = Integer.parseInt(valueItem[10]);
				
				if(!valueItem[69].equals("") && ( (type >= 7 && type <= 18) || (type >= 54 && type <= 56) || (type >= 59 && type <= 60) ) ) {
					for(int i = 1; i <= 9; i++) {
						cEnchant.add(new Modification(valueItem[69], "E600" + i, valueItem[1]));
					}
					cEnchant.add(new Modification(valueItem[69], "E6010", valueItem[1]));
					
					idIcons.add(valueItem[1]);
					console.addCount();
				}
			}
		}
		
		console.append("Génération d'icones de set");
		
		try (
			BufferedReader equipset = new BufferedReader(new InputStreamReader(new FileInputStream(BetterVisualGF.UNPACK_FOLDER + "/data/db/C_EquipSet.ini"), Loader.ENCODE_TW));
		) {
			String line = equipset.readLine();
			
			while (line != null) {
				String[] splitLine = line.split("\\|");
				
				if(splitLine.length > 16) {
					// Set armure
					if(!splitLine[4].equals("") && !splitLine[5].equals("") && !splitLine[6].equals("") && !splitLine[7].equals("") && !splitLine[8].equals("")) {
						String[] idsTete = splitLine[4].split(";");
						String[] idsCorps = splitLine[5].split(";");
						String[] idsJambes = splitLine[6].split(";");
						
						String idTete = idsTete[idsTete.length-1];
						String idCorps = idsCorps[idsCorps.length-1];
						String idJambes = idsJambes[idsJambes.length-1];
						
						String id3P = splitLine[14];
						String id4P = splitLine[15];
						String id5P = splitLine[16];
						
						String[] item3P = items.get(id3P);
						String[] item4P = items.get(id4P);
						String[] item5P = items.get(id5P);
						
						if(item3P != null) {
							if(!id3P.equals("") && !item3P[69].equals("")) {
								cEnchant.add(new Modification(item3P[69], "E6009", items.get(idJambes)[1]));
								cEnchant.add(new Modification(item3P[69], "E9999", items.get(idJambes)[1]));
							}
						} else if(!id3P.equals("")) {
							console.append("ID Item introuvable : " + id3P);
						}
						
						if(item4P != null) {
							if(!id4P.equals("") && !item4P[69].equals("")) {
								cEnchant.add(new Modification(item4P[69], "E6009", items.get(idCorps)[1]));
								cEnchant.add(new Modification(item4P[69], "E9999", items.get(idCorps)[1]));
							}
						} else if(!id4P.equals("")) {
							console.append("ID Item introuvable : " + id4P);
						}
						
						if(item5P != null) {
							if(!id5P.equals("") && !item5P[69].equals("")) {
								cEnchant.add(new Modification(item5P[69], "E6009", items.get(idTete)[1]));
								cEnchant.add(new Modification(item5P[69], "E9999", items.get(idTete)[1]));
							}
						} else if(!id5P.equals("")) {
							console.append("ID Item introuvable : " + id5P);
						}
						
						idIcons.add(items.get(idJambes)[1]);
						idIcons.add(items.get(idCorps)[1]);
						idIcons.add(items.get(idTete)[1]);
						console.addCount();
					}
					// Set anneau cape
					else if(!splitLine[4].equals("") && !splitLine[5].equals("") && !splitLine[6].equals("")) {
						String[] idsAnneau = splitLine[4].split(";");
						String[] idsCape = splitLine[6].split(";");
						
						String idAnneau = idsAnneau[idsAnneau.length-1];
						String idCape = idsCape[idsCape.length-1];
						
						String id2P = splitLine[13];
						String id3P = splitLine[14];
						
						String[] item2P = items.get(id2P);
						String[] item3P = items.get(id3P);
						
						if(item2P != null) {
							if(!id2P.equals("") && !item2P[69].equals("")) {
								cEnchant.add(new Modification(item2P[69], "E6009", items.get(idAnneau)[1]));
								cEnchant.add(new Modification(item2P[69], "E9999", items.get(idAnneau)[1]));
							}
						} else if(!id2P.equals("")) {
							console.append("ID Item introuvable : " + id2P);
						}
						
						if(item3P != null) {
							if(!id3P.equals("") && !item3P[69].equals("")) {
								cEnchant.add(new Modification(item3P[69], "E6009", items.get(idCape)[1]));
								cEnchant.add(new Modification(item3P[69], "E9999", items.get(idCape)[1]));
							}
						} else if(!id3P.equals("")) {
							console.append("ID Item introuvable : " + id3P);
						}
						
						idIcons.add(items.get(idAnneau)[1]);
						idIcons.add(items.get(idCape)[1]);
						console.addCount();
					}
				}
				
				line = equipset.readLine();
			}
		} catch (IOException e) {
			console.append("Fichier non trouvé : C_EquipSet.ini");
		}
		
		console.append("Génération d'icones de costume sprite");
		
		for(String[] valueItem : itemMalls.values()) {
			if(!valueItem[10].equals("")) {
				int type = Integer.parseInt(valueItem[10]);
				
				if(!valueItem[69].equals("") && type == 31) {
					int sousType = Integer.parseInt(valueItem[11]);
					cEnchant.add(new Modification(valueItem[69], sousType == 21 ? "E4050" : "E4051", valueItem[1]));
					
					idIcons.add(valueItem[1]);
					console.addCount();
				}
			}
		}
		
		// Tarot 5P
		cEnchant.add(new Modification("45903", "E6009", "A10454"));
		cEnchant.add(new Modification("45904", "E6009", "A10454"));
		cEnchant.add(new Modification("45908", "E6009", "A10455"));
		cEnchant.add(new Modification("45909", "E6009", "A10455"));
		cEnchant.add(new Modification("45913", "E6009", "A10456"));
		cEnchant.add(new Modification("45914", "E6009", "A10456"));
		// Ezio
		cEnchant.add(new Modification("59744", "E9999", "F0123"));
		cEnchant.add(new Modification("59745", "E9999", "E7168"));
		// Perle
		cEnchant.add(new Modification("45499", "E6003", "E0167"));
		cEnchant.add(new Modification("59639", "E6003", "E0351"));
		cEnchant.add(new Modification("59647", "E6003", "E4393"));
		cEnchant.add(new Modification("45502", "E6007", "E0027"));
		cEnchant.add(new Modification("59642", "E6007", "E0253"));
		cEnchant.add(new Modification("59650", "E6007", "E4436"));
		cEnchant.add(new Modification("45503", "E6003", "E0064"));
		cEnchant.add(new Modification("59643", "E6003", "E0293"));
		cEnchant.add(new Modification("59651", "E6003", "E4309"));
		
		// Yggdrasil
		cEnchant.add(new Modification("50602", "E4565", "E7178"));
		cEnchant.add(new Modification("50603", "E4565", "E7179"));
		cEnchant.add(new Modification("50604", "E4565", "E7180"));
		cEnchant.add(new Modification("50605", "E4565", "E7181"));
		cEnchant.add(new Modification("50606", "E4565", "E7182"));
		cEnchant.add(new Modification("50607", "E4565", "E7183"));
		cEnchant.add(new Modification("50608", "E4565", "E7184"));
		cEnchant.add(new Modification("50609", "E4565", "E7185"));
		cEnchant.add(new Modification("50610", "E4565", "E7186"));
		cEnchant.add(new Modification("50611", "E4565", "E7187"));
		cEnchant.add(new Modification("50612", "E4565", "E7188"));
		cEnchant.add(new Modification("50613", "E4565", "E7189"));
		cEnchant.add(new Modification("100201", "E4565", "E7178"));
		cEnchant.add(new Modification("100202", "E4565", "E7179"));
		cEnchant.add(new Modification("100203", "E4565", "E7180"));
		cEnchant.add(new Modification("100204", "E4565", "E7181"));
		cEnchant.add(new Modification("100205", "E4565", "E7182"));
		cEnchant.add(new Modification("100206", "E4565", "E7183"));
		cEnchant.add(new Modification("100207", "E4565", "E7184"));
		cEnchant.add(new Modification("100208", "E4565", "E7185"));
		cEnchant.add(new Modification("100209", "E4565", "E7186"));
		cEnchant.add(new Modification("100210", "E4565", "E7187"));
		cEnchant.add(new Modification("100211", "E4565", "E7188"));
		cEnchant.add(new Modification("100212", "E4565", "E7189"));
		// Buff Île
		cEnchant.add(new Modification("64807", "E9999", "E3421"));
		cEnchant.add(new Modification("64808", "E9999", "E3113"));
		cEnchant.add(new Modification("64809", "E9999", "E4275"));
		cEnchant.add(new Modification("64816", "E9999", "E3421"));
		cEnchant.add(new Modification("64817", "E9999", "E3113"));
		cEnchant.add(new Modification("64818", "E9999", "E4275"));
		cEnchant.add(new Modification("64825", "E9999", "E3421"));
		cEnchant.add(new Modification("64826", "E9999", "E3113"));
		cEnchant.add(new Modification("64827", "E9999", "E4275"));
		cEnchant.add(new Modification("64834", "E9999", "E3421"));
		cEnchant.add(new Modification("64835", "E9999", "E3113"));
		cEnchant.add(new Modification("64836", "E9999", "E4275"));
		cEnchant.add(new Modification("64843", "E9999", "E3421"));
		cEnchant.add(new Modification("64844", "E9999", "E3113"));
		cEnchant.add(new Modification("64845", "E9999", "E4275"));
		
		cEnchant.add(new Modification("64853", "E9999", "E5155"));
		cEnchant.add(new Modification("64862", "E9999", "E5155"));
		cEnchant.add(new Modification("64871", "E9999", "E5155"));
		cEnchant.add(new Modification("64880", "E9999", "E5155"));
		cEnchant.add(new Modification("64889", "E9999", "E5155"));
		
		return new GFFile("data/db/C_Enchant.ini", Loader.ENCODE_TW, cEnchant);
	}
	
	public static Map<String, String[]> loadFile(String filename) {
		Map<String, String[]> result = new HashMap<>();

		try (BufferedReader file = new BufferedReader(new InputStreamReader(
				new FileInputStream(BetterVisualGF.UNPACK_FOLDER + "/data/db/" + filename + ".ini"),
				Loader.ENCODE_TW));) {
			String line = file.readLine();

			while (line != null) {
				String[] splitLine = line.split("\\|");

				if (splitLine.length > 70) {
					result.put(splitLine[0], splitLine);
				}

				line = file.readLine();
			}
		} catch (IOException e) {
			console.append("Fichier non trouvé : " + filename + ".ini");
		}

		return result;
	}
}
