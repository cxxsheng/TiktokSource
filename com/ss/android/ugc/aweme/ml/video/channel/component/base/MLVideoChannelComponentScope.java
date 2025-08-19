package com.ss.android.ugc.aweme.ml.video.channel.component.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MLVideoChannelComponentScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MLVideoChannelComponentScope[] $VALUES;
    public static final MLVideoChannelComponentScope Default;
    public static final MLVideoChannelComponentScope Douyin;
    public static final MLVideoChannelComponentScope DouyinPad;
    public static final MLVideoChannelComponentScope Jingxuan;

    public static EnumEntries<MLVideoChannelComponentScope> getEntries() {
        return $ENTRIES;
    }

    public static MLVideoChannelComponentScope[] values() {
        return (MLVideoChannelComponentScope[]) $VALUES.clone();
    }

    static {
        MLVideoChannelComponentScope mLVideoChannelComponentScope = new MLVideoChannelComponentScope("Default", 0);
        Default = mLVideoChannelComponentScope;
        MLVideoChannelComponentScope mLVideoChannelComponentScope2 = new MLVideoChannelComponentScope("Douyin", 1);
        Douyin = mLVideoChannelComponentScope2;
        MLVideoChannelComponentScope mLVideoChannelComponentScope3 = new MLVideoChannelComponentScope("Jingxuan", 2);
        Jingxuan = mLVideoChannelComponentScope3;
        MLVideoChannelComponentScope mLVideoChannelComponentScope4 = new MLVideoChannelComponentScope("DouyinPad", 3);
        DouyinPad = mLVideoChannelComponentScope4;
        MLVideoChannelComponentScope[] mLVideoChannelComponentScopeArr = {mLVideoChannelComponentScope, mLVideoChannelComponentScope2, mLVideoChannelComponentScope3, mLVideoChannelComponentScope4};
        $VALUES = mLVideoChannelComponentScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mLVideoChannelComponentScopeArr);
    }

    public static MLVideoChannelComponentScope valueOf(String str) {
        return (MLVideoChannelComponentScope) Enum.valueOf(MLVideoChannelComponentScope.class, str);
    }

    public MLVideoChannelComponentScope(String str, int i) {
    }
}
