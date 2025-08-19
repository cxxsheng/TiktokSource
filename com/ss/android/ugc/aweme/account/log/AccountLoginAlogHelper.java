package com.ss.android.ugc.aweme.account.log;

import X.C0VHZ;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes13.dex */
public final class AccountLoginAlogHelper extends C0VHZ {
    public static final AccountLoginAlogHelper LIZ = new AccountLoginAlogHelper();

    @Override // X.C0VHZ
    public final String LIZ() {
        return "Login";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ALogLoginMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ALogLoginMethod[] $VALUES;
        public static final ALogLoginMethod DEFAULT;
        public static final ALogLoginMethod EMAIL_PASS;
        public static final ALogLoginMethod ONE_LOGIN;
        public static final ALogLoginMethod PHONE_NUMBER_PASS;
        public static final ALogLoginMethod PHONE_SMS;
        public static final ALogLoginMethod THIRD_PARTY;
        public static final ALogLoginMethod USER_NAME_PASS;

        public static EnumEntries<ALogLoginMethod> getEntries() {
            return $ENTRIES;
        }

        public static ALogLoginMethod[] values() {
            return (ALogLoginMethod[]) $VALUES.clone();
        }

        static {
            ALogLoginMethod aLogLoginMethod = new ALogLoginMethod("DEFAULT", 0);
            DEFAULT = aLogLoginMethod;
            ALogLoginMethod aLogLoginMethod2 = new ALogLoginMethod("EMAIL_PASS", 1);
            EMAIL_PASS = aLogLoginMethod2;
            ALogLoginMethod aLogLoginMethod3 = new ALogLoginMethod("USER_NAME_PASS", 2);
            USER_NAME_PASS = aLogLoginMethod3;
            ALogLoginMethod aLogLoginMethod4 = new ALogLoginMethod("PHONE_NUMBER_PASS", 3);
            PHONE_NUMBER_PASS = aLogLoginMethod4;
            ALogLoginMethod aLogLoginMethod5 = new ALogLoginMethod("PHONE_SMS", 4);
            PHONE_SMS = aLogLoginMethod5;
            ALogLoginMethod aLogLoginMethod6 = new ALogLoginMethod("THIRD_PARTY", 5);
            THIRD_PARTY = aLogLoginMethod6;
            ALogLoginMethod aLogLoginMethod7 = new ALogLoginMethod("ONE_LOGIN", 6);
            ONE_LOGIN = aLogLoginMethod7;
            ALogLoginMethod[] aLogLoginMethodArr = {aLogLoginMethod, aLogLoginMethod2, aLogLoginMethod3, aLogLoginMethod4, aLogLoginMethod5, aLogLoginMethod6, aLogLoginMethod7};
            $VALUES = aLogLoginMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aLogLoginMethodArr);
        }

        public static ALogLoginMethod valueOf(String str) {
            return (ALogLoginMethod) Enum.valueOf(ALogLoginMethod.class, str);
        }

        public ALogLoginMethod(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ALogLoginPart {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ALogLoginPart[] $VALUES;
        public static final ALogLoginPart CHECK_PRIVACY_ACCEPT;
        public static final ALogLoginPart GET_THIRD_PARTY_AUTH_INFO;
        public static final ALogLoginPart HIT_NO_TRUST_DEVICE;
        public static final ALogLoginPart HIT_VERIFY_STRATEGY;
        public static final ALogLoginPart LOGIN_BY_PASS;
        public static final ALogLoginPart LOGIN_BY_PHONE_SMS;
        public static final ALogLoginPart NEED_INTERCEPTE;
        public static final ALogLoginPart ONE_LOGIN_BY_TOKEN;
        public static final ALogLoginPart ONE_LOGIN_GET_TOKEN;
        public static final ALogLoginPart PHONE_NUMBER_INVALID;
        public static final ALogLoginPart REFRESH_AWEME_USER;
        public static final ALogLoginPart SSO_WITH_THIRD_PARTY;
        public static final ALogLoginPart THIRD_LOGIN_AGE_GATE;
        public static final ALogLoginPart THIRD_MATCH_SETTING_AFTER_LOGIN;
        public static final ALogLoginPart THIRD_MATCH_SETTING_BEFORE_LOGIN;
        public static final ALogLoginPart THIRD_MATCH_SETTING_CLICK;
        public static final ALogLoginPart USER_OPERATOR_AFTER_LOGIN;

        public static EnumEntries<ALogLoginPart> getEntries() {
            return $ENTRIES;
        }

        public static ALogLoginPart[] values() {
            return (ALogLoginPart[]) $VALUES.clone();
        }

        static {
            ALogLoginPart aLogLoginPart = new ALogLoginPart("GET_THIRD_PARTY_AUTH_INFO", 0);
            GET_THIRD_PARTY_AUTH_INFO = aLogLoginPart;
            ALogLoginPart aLogLoginPart2 = new ALogLoginPart("SSO_WITH_THIRD_PARTY", 1);
            SSO_WITH_THIRD_PARTY = aLogLoginPart2;
            ALogLoginPart aLogLoginPart3 = new ALogLoginPart("HIT_VERIFY_STRATEGY", 2);
            HIT_VERIFY_STRATEGY = aLogLoginPart3;
            ALogLoginPart aLogLoginPart4 = new ALogLoginPart("HIT_NO_TRUST_DEVICE", 3);
            HIT_NO_TRUST_DEVICE = aLogLoginPart4;
            ALogLoginPart aLogLoginPart5 = new ALogLoginPart("REFRESH_AWEME_USER", 4);
            REFRESH_AWEME_USER = aLogLoginPart5;
            ALogLoginPart aLogLoginPart6 = new ALogLoginPart("USER_OPERATOR_AFTER_LOGIN", 5);
            USER_OPERATOR_AFTER_LOGIN = aLogLoginPart6;
            ALogLoginPart aLogLoginPart7 = new ALogLoginPart("CHECK_PRIVACY_ACCEPT", 6);
            CHECK_PRIVACY_ACCEPT = aLogLoginPart7;
            ALogLoginPart aLogLoginPart8 = new ALogLoginPart("ONE_LOGIN_GET_TOKEN", 7);
            ONE_LOGIN_GET_TOKEN = aLogLoginPart8;
            ALogLoginPart aLogLoginPart9 = new ALogLoginPart("ONE_LOGIN_BY_TOKEN", 8);
            ONE_LOGIN_BY_TOKEN = aLogLoginPart9;
            ALogLoginPart aLogLoginPart10 = new ALogLoginPart("LOGIN_BY_PASS", 9);
            LOGIN_BY_PASS = aLogLoginPart10;
            ALogLoginPart aLogLoginPart11 = new ALogLoginPart("LOGIN_BY_PHONE_SMS", 10);
            LOGIN_BY_PHONE_SMS = aLogLoginPart11;
            ALogLoginPart aLogLoginPart12 = new ALogLoginPart("THIRD_MATCH_SETTING_BEFORE_LOGIN", 11);
            THIRD_MATCH_SETTING_BEFORE_LOGIN = aLogLoginPart12;
            ALogLoginPart aLogLoginPart13 = new ALogLoginPart("THIRD_MATCH_SETTING_AFTER_LOGIN", 12);
            THIRD_MATCH_SETTING_AFTER_LOGIN = aLogLoginPart13;
            ALogLoginPart aLogLoginPart14 = new ALogLoginPart("THIRD_MATCH_SETTING_CLICK", 13);
            THIRD_MATCH_SETTING_CLICK = aLogLoginPart14;
            ALogLoginPart aLogLoginPart15 = new ALogLoginPart("THIRD_LOGIN_AGE_GATE", 14);
            THIRD_LOGIN_AGE_GATE = aLogLoginPart15;
            ALogLoginPart aLogLoginPart16 = new ALogLoginPart("PHONE_NUMBER_INVALID", 15);
            PHONE_NUMBER_INVALID = aLogLoginPart16;
            ALogLoginPart aLogLoginPart17 = new ALogLoginPart("NEED_INTERCEPTE", 16);
            NEED_INTERCEPTE = aLogLoginPart17;
            ALogLoginPart[] aLogLoginPartArr = {aLogLoginPart, aLogLoginPart2, aLogLoginPart3, aLogLoginPart4, aLogLoginPart5, aLogLoginPart6, aLogLoginPart7, aLogLoginPart8, aLogLoginPart9, aLogLoginPart10, aLogLoginPart11, aLogLoginPart12, aLogLoginPart13, aLogLoginPart14, aLogLoginPart15, aLogLoginPart16, aLogLoginPart17};
            $VALUES = aLogLoginPartArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aLogLoginPartArr);
        }

        public static ALogLoginPart valueOf(String str) {
            return (ALogLoginPart) Enum.valueOf(ALogLoginPart.class, str);
        }

        public ALogLoginPart(String str, int i) {
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str, ALogLoginPart aLogLoginPart) {
        String strName;
        AccountLoginAlogHelper accountLoginAlogHelper = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login part fail, part: ");
        if (aLogLoginPart != null) {
            strName = aLogLoginPart.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", errorCode: ");
        sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
        sb.append(", errorMsg: ");
        sb.append(str);
        accountLoginAlogHelper.LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(ALogLoginPart aLogLoginPart, ALogLoginMethod aLogLoginMethod, String str) {
        String strName;
        AccountLoginAlogHelper accountLoginAlogHelper = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login part success, part is ");
        String strName2 = null;
        if (aLogLoginPart != null) {
            strName = aLogLoginPart.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", loginMethod: ");
        if (aLogLoginMethod != null) {
            strName2 = aLogLoginMethod.name();
        }
        sb.append(strName2);
        sb.append(", extra: ");
        sb.append(str);
        accountLoginAlogHelper.LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, ALogLoginPart aLogLoginPart, ALogLoginMethod aLogLoginMethod) {
        String strName;
        AccountLoginAlogHelper accountLoginAlogHelper = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login fail, part: ");
        String strName2 = null;
        if (aLogLoginPart != null) {
            strName = aLogLoginPart.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", errorCode: ");
        sb.append(str);
        sb.append(", errorMsg: ");
        sb.append(str2);
        sb.append(", loginMethod: ");
        if (aLogLoginMethod != null) {
            strName2 = aLogLoginMethod.name();
        }
        sb.append(strName2);
        accountLoginAlogHelper.LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJFF(String str, String str2, ALogLoginMethod aLogLoginMethod, String str3) {
        String strName;
        AccountLoginAlogHelper accountLoginAlogHelper = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start login, from ");
        sb.append(str);
        sb.append(", enterMethod: ");
        sb.append(str2);
        sb.append(", loginMethod: ");
        if (aLogLoginMethod != null) {
            strName = aLogLoginMethod.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", extra: ");
        sb.append(str3);
        accountLoginAlogHelper.LIZIZ(StringBuilderCache.release(sb));
    }
}
