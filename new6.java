/**
 * OOPSBannerApp UC6 - OOPS Banner Application (Use Case 6)
 * * This use case implements a modular approach to generate each letter's pattern 
 * through dedicated methods to enhance reusability and maintainability.
 */
public class OOPSBannerApp {

    public static void main(String[] args) {
        // Step 2: Call methods to get the patterns and store them in String arrays
        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();
      // Step 3: Use a loop to assemble and print each line of "OOPS"
        // We assume all patterns have the same height (length)
        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(oPattern[i] + "  " + oPattern[i] + "  " + pPattern[i] + "  " + sPattern[i]);
        }
    }
 {
            "  *** ",
            " ** ** ",
            "** **",
            "** **",
            "** **",
            " ** ** ",
            "  *** "
        };
    }
 {
            "****** ",
            "** **",
            "** **",
            "****** ",
            "** ",
            "** ",
            "** "
        };
    }
 {
            " ***** ",
            "** ",
            "** ",
            " **** ",
            "    ** ",
            "    ** ",
            "***** "
        };
    }
}