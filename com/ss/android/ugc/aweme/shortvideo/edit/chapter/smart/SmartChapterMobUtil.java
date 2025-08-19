package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.AbstractActivityC763900Tr7;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SmartChapterMobUtil {
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIILIIL;
    public static boolean LJIILJJIL;
    public static final SmartChapterMobUtil LIZ = new SmartChapterMobUtil();
    public static RetryType LJIIJJI = RetryType.TOTAL;
    public static ResultType LJIIL = ResultType.UNKNOWN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType FAIL;
        public static final ResultType FAIL_ASYNC;
        public static final ResultType FAIL_CANCEL;
        public static final ResultType FAIL_NOT_SUPPORT;
        public static final ResultType SUCCESS;
        public static final ResultType TIME_OUT;
        public static final ResultType UNKNOWN;
        public final int value;

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType resultType = new ResultType("UNKNOWN", 0, -1);
            UNKNOWN = resultType;
            ResultType resultType2 = new ResultType("SUCCESS", 1, 0);
            SUCCESS = resultType2;
            ResultType resultType3 = new ResultType("FAIL", 2, 1);
            FAIL = resultType3;
            ResultType resultType4 = new ResultType("FAIL_CANCEL", 3, 2);
            FAIL_CANCEL = resultType4;
            ResultType resultType5 = new ResultType("FAIL_NOT_SUPPORT", 4, 3);
            FAIL_NOT_SUPPORT = resultType5;
            ResultType resultType6 = new ResultType("TIME_OUT", 5, 4);
            TIME_OUT = resultType6;
            ResultType resultType7 = new ResultType("FAIL_ASYNC", 6, 5);
            FAIL_ASYNC = resultType7;
            ResultType[] resultTypeArr = {resultType, resultType2, resultType3, resultType4, resultType5, resultType6, resultType7};
            $VALUES = resultTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public ResultType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RetryType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RetryType[] $VALUES;
        public static final RetryType HAS_FILE;
        public static final RetryType HAS_TOKEN;
        public static final RetryType HAS_TOS_URI;
        public static final RetryType TOTAL;
        public final int value;

        public static EnumEntries<RetryType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static RetryType[] values() {
            return (RetryType[]) $VALUES.clone();
        }

        static {
            RetryType retryType = new RetryType("TOTAL", 0, 0);
            TOTAL = retryType;
            RetryType retryType2 = new RetryType("HAS_TOS_URI", 1, 1);
            HAS_TOS_URI = retryType2;
            RetryType retryType3 = new RetryType("HAS_FILE", 2, 2);
            HAS_FILE = retryType3;
            RetryType retryType4 = new RetryType("HAS_TOKEN", 3, 3);
            HAS_TOKEN = retryType4;
            RetryType[] retryTypeArr = {retryType, retryType2, retryType3, retryType4};
            $VALUES = retryTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(retryTypeArr);
        }

        public static RetryType valueOf(String str) {
            return (RetryType) Enum.valueOf(RetryType.class, str);
        }

        public RetryType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final void LIZ() {
        String str;
        if (ActivityStack.getTopActivity() instanceof AbstractActivityC763900Tr7) {
            str = "chapter_edit";
        } else {
            str = "publish";
        }
        synchronized (this) {
            if (!LJIILJJIL) {
                LJIILJJIL = true;
                CreativeMonitorExperiment.LJII("smart_chapter_generate_finish", new ALambdaS64S1000000_13(str, 16));
            }
        }
    }

    public static void LIZIZ(ResultType resultType) {
        Intrinsics.checkNotNullParameter(resultType, "<set-?>");
        LJIIL = resultType;
    }
}
