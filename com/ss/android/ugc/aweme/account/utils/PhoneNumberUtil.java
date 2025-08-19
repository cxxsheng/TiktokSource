package com.ss.android.ugc.aweme.account.utils;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes13.dex */
public final class PhoneNumberUtil {

    public static class PhoneNumber implements Serializable {

        @SerializedName("countryIso_")
        public String countryIso = Locale.CHINA.getCountry();

        @SerializedName("rawInput_")
        public String rawInput = "";

        @SerializedName("countryCode_")
        public int countryCode = 86;

        @SerializedName("nationalNumber_")
        public long nationalNumber = 0;

        public int getCountryCode() {
            return this.countryCode;
        }

        public String getCountryIso() {
            return this.countryIso;
        }

        public long getNationalNumber() {
            return this.nationalNumber;
        }

        public String getRawInput() {
            return this.rawInput;
        }

        public PhoneNumber setCountryCode(int i) {
            this.countryCode = i;
            return this;
        }

        public PhoneNumber setCountryIso(String str) {
            this.countryIso = str;
            return this;
        }

        public PhoneNumber setNationalNumber(long j) {
            this.nationalNumber = j;
            return this;
        }

        public PhoneNumber setRawInput(String str) {
            this.rawInput = str;
            return this;
        }

        public static PhoneNumber clone(PhoneNumber phoneNumber) {
            PhoneNumber phoneNumber2 = new PhoneNumber();
            phoneNumber2.setRawInput(phoneNumber.rawInput);
            phoneNumber2.setNationalNumber(phoneNumber.nationalNumber);
            phoneNumber2.setCountryCode(phoneNumber.countryCode);
            phoneNumber2.setCountryIso(phoneNumber.countryIso);
            return phoneNumber2;
        }

        public static PhoneNumber create(int i, long j) {
            PhoneNumber phoneNumber = new PhoneNumber();
            phoneNumber.setCountryCode(i);
            phoneNumber.setNationalNumber(j);
            return phoneNumber;
        }
    }

    public static String LIZ(StringBuilder sb) {
        if (sb.length() == 11) {
            sb.insert(3, " ");
            sb.insert(8, " ");
        }
        return sb.toString();
    }

    public static String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(" ");
        if (!str.startsWith("+") || iIndexOf <= 0) {
            return "";
        }
        return str.substring(1, iIndexOf);
    }

    public static String LJFF(PhoneNumber phoneNumber) {
        if (phoneNumber == null) {
            return "";
        }
        return String.valueOf(phoneNumber.getNationalNumber()).replaceAll("(?<=.{3})(.)(?=.{4})", "*");
    }

    public static String LIZIZ(PhoneNumber phoneNumber) {
        if (phoneNumber == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("+");
        sb.append(phoneNumber.getCountryCode());
        sb.append(" ");
        sb.append(phoneNumber.getNationalNumber());
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(" ");
        if (str.startsWith("+") && iIndexOf > 0 && (i = iIndexOf + 1) < str.length()) {
            return str.substring(i);
        }
        return str;
    }

    public static boolean LJ(PhoneNumber phoneNumber) {
        if (phoneNumber.getCountryCode() == 86) {
            if (String.valueOf(phoneNumber.getNationalNumber()).length() == 11) {
                return true;
            }
            return false;
        }
        if (phoneNumber.getCountryCode() != 0 && phoneNumber.getNationalNumber() > 0) {
            return true;
        }
        return false;
    }
}
