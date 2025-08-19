package com.ss.android.ugc.aweme.ml.video.channel.newarch.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class IResumeForceInsertInterceptSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IResumeForceInsertInterceptSource[] $VALUES;
    public static final IResumeForceInsertInterceptSource AUTO_REFRESH;
    public static final IResumeForceInsertInterceptSource QUESTIONNAIRE;

    public static EnumEntries<IResumeForceInsertInterceptSource> getEntries() {
        return $ENTRIES;
    }

    public static IResumeForceInsertInterceptSource[] values() {
        return (IResumeForceInsertInterceptSource[]) $VALUES.clone();
    }

    static {
        IResumeForceInsertInterceptSource iResumeForceInsertInterceptSource = new IResumeForceInsertInterceptSource("AUTO_REFRESH", 0);
        AUTO_REFRESH = iResumeForceInsertInterceptSource;
        IResumeForceInsertInterceptSource iResumeForceInsertInterceptSource2 = new IResumeForceInsertInterceptSource("QUESTIONNAIRE", 1);
        QUESTIONNAIRE = iResumeForceInsertInterceptSource2;
        IResumeForceInsertInterceptSource[] iResumeForceInsertInterceptSourceArr = {iResumeForceInsertInterceptSource, iResumeForceInsertInterceptSource2};
        $VALUES = iResumeForceInsertInterceptSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iResumeForceInsertInterceptSourceArr);
    }

    public static IResumeForceInsertInterceptSource valueOf(String str) {
        return (IResumeForceInsertInterceptSource) Enum.valueOf(IResumeForceInsertInterceptSource.class, str);
    }

    public IResumeForceInsertInterceptSource(String str, int i) {
    }
}
