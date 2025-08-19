package com.ss.android.ugc.aweme.homepage.land.router;

import android.os.Bundle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes42.dex */
public interface IRouteListener {
    void Lx(Bundle bundle, String str, String str2);

    void onFailed(String str, String str2, FailType failType);

    void onSuccess(String str, SuccessType successType);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FailType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailType[] $VALUES;
        public static final FailType OTHER;
        public static final FailType PARAM_ISSUES;
        public static final FailType TAB_NOT_FIND;
        public static final FailType URL_CONFLICT_SPLASH;
        public static final FailType URL_NOT_VALID;
        public static final FailType USER_NOT_LOGIN;
        public final String value;

        public static EnumEntries<FailType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static FailType[] values() {
            return (FailType[]) $VALUES.clone();
        }

        static {
            FailType failType = new FailType("PARAM_ISSUES", 0, "params_error");
            PARAM_ISSUES = failType;
            FailType failType2 = new FailType("TAB_NOT_FIND", 1, "tab_not_find");
            TAB_NOT_FIND = failType2;
            FailType failType3 = new FailType("USER_NOT_LOGIN", 2, "user_not_login");
            USER_NOT_LOGIN = failType3;
            FailType failType4 = new FailType("URL_CONFLICT_SPLASH", 3, "url_conflict_splash");
            URL_CONFLICT_SPLASH = failType4;
            FailType failType5 = new FailType("URL_NOT_VALID", 4, "url_not_valid");
            URL_NOT_VALID = failType5;
            FailType failType6 = new FailType("OTHER", 5, "other");
            OTHER = failType6;
            FailType[] failTypeArr = {failType, failType2, failType3, failType4, failType5, failType6};
            $VALUES = failTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(failTypeArr);
        }

        public static FailType valueOf(String str) {
            return (FailType) Enum.valueOf(FailType.class, str);
        }

        public FailType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SuccessType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SuccessType[] $VALUES;
        public static final SuccessType TAB_ID;
        public static final SuccessType URL;

        public static EnumEntries<SuccessType> getEntries() {
            return $ENTRIES;
        }

        public static SuccessType[] values() {
            return (SuccessType[]) $VALUES.clone();
        }

        static {
            SuccessType successType = new SuccessType("TAB_ID", 0);
            TAB_ID = successType;
            SuccessType successType2 = new SuccessType("URL", 1);
            URL = successType2;
            SuccessType[] successTypeArr = {successType, successType2};
            $VALUES = successTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(successTypeArr);
        }

        public static SuccessType valueOf(String str) {
            return (SuccessType) Enum.valueOf(SuccessType.class, str);
        }

        public SuccessType(String str, int i) {
        }
    }
}
