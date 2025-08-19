package com.ss.android.ugc.aweme.servicimpl;

import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public final class TabConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabConfig[] $VALUES;
    public static final TabConfig AI_CREATION;
    public static final TabConfig CREATION_ALBUM;
    public static final TabConfig PHOTO_COMPLEX_SHOT;
    public static final TabConfig PHOTO_COMPLEX_SHOT_M;
    public static final TabConfig PHOTO_SHORT;
    public static final TabConfig RECORD_ALBUM;
    public static final TabConfig RECORD_CAMERA;
    public static final TabConfig RECORD_COMBINE;
    public static final TabConfig RECORD_COMBINE_15;
    public static final TabConfig RECORD_COMBINE_180;
    public static final TabConfig RECORD_COMBINE_60;
    public static final TabConfig RECORD_COMPLEX_QUICK;
    public static final TabConfig RECORD_DUET_SING;
    public static final TabConfig RECORD_GREEN_SCREEN;
    public static final TabConfig RECORD_LIVE_PHOTO;
    public static final TabConfig RECORD_MV;
    public static final TabConfig RECORD_NOW;
    public static final TabConfig RECORD_QUICK;
    public static final TabConfig RECORD_SPLIT;
    public static final TabConfig RECORD_STATUS;
    public static final TabConfig RECORD_TEEN_SCAN;
    public static final TabConfig RECORD_TEXT;
    public static final TabConfig RECORD_THEME;
    public static final TabConfig SOCIAL_TEXT;
    public final int nameResId;
    public final int tagResId;

    public static EnumEntries<TabConfig> getEntries() {
        return $ENTRIES;
    }

    public final int getNameResId() {
        return this.nameResId;
    }

    public final int getTagResId() {
        return this.tagResId;
    }

    public static TabConfig[] values() {
        return (TabConfig[]) $VALUES.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v62, types: [T, java.lang.Integer] */
    static {
        TabConfig tabConfig = new TabConfig("RECORD_TEXT", 0, R.string.__res_0x7f11744e, R.string.__res_0x7f11744f);
        RECORD_TEXT = tabConfig;
        TabConfig tabConfig2 = new TabConfig("PHOTO_SHORT", 1, R.string.__res_0x7f1160d0, R.string.__res_0x7f117445);
        PHOTO_SHORT = tabConfig2;
        TabConfig tabConfig3 = new TabConfig("RECORD_COMBINE", 2, R.string.__res_0x7f11742c, R.string.__res_0x7f11742b);
        RECORD_COMBINE = tabConfig3;
        TabConfig tabConfig4 = new TabConfig("RECORD_THEME", 3, R.string.__res_0x7f117450, R.string.__res_0x7f117451);
        RECORD_THEME = tabConfig4;
        TabConfig tabConfig5 = new TabConfig("RECORD_COMBINE_60", 4, R.string.__res_0x7f1173e4, R.string.__res_0x7f11742a);
        RECORD_COMBINE_60 = tabConfig5;
        TabConfig tabConfig6 = new TabConfig("RECORD_COMBINE_15", 5, R.string.__res_0x7f1173e3, R.string.__res_0x7f117428);
        RECORD_COMBINE_15 = tabConfig6;
        TabConfig tabConfig7 = new TabConfig("RECORD_COMBINE_180", 6, R.string.__res_0x7f11821d, R.string.__res_0x7f117429);
        RECORD_COMBINE_180 = tabConfig7;
        TabConfig tabConfig8 = new TabConfig("RECORD_STATUS", 7, R.string.__res_0x7f1121ff, R.string.__res_0x7f11744b);
        RECORD_STATUS = tabConfig8;
        TabConfig tabConfig9 = new TabConfig("RECORD_QUICK", 8, R.string.__res_0x7f117442, R.string.__res_0x7f117443);
        RECORD_QUICK = tabConfig9;
        TabConfig tabConfig10 = new TabConfig("RECORD_CAMERA", 9, R.string.__res_0x7f117424, R.string.__res_0x7f117441);
        RECORD_CAMERA = tabConfig10;
        TabConfig tabConfig11 = new TabConfig("RECORD_GREEN_SCREEN", 10, R.string.__res_0x7f11878f, R.string.__res_0x7f117436);
        RECORD_GREEN_SCREEN = tabConfig11;
        TabConfig tabConfig12 = new TabConfig("RECORD_COMPLEX_QUICK", 11, R.string.__res_0x7f11742e, R.string.__res_0x7f11742f);
        RECORD_COMPLEX_QUICK = tabConfig12;
        TabConfig tabConfig13 = new TabConfig("PHOTO_COMPLEX_SHOT", 12, R.string.__res_0x7f117430, R.string.__res_0x7f117445);
        PHOTO_COMPLEX_SHOT = tabConfig13;
        TabConfig tabConfig14 = new TabConfig("RECORD_MV", 13, R.string.__res_0x7f11743c, R.string.__res_0x7f11743c);
        RECORD_MV = tabConfig14;
        TabConfig tabConfig15 = new TabConfig("RECORD_LIVE_PHOTO", 14, R.string.__res_0x7f117438, R.string.__res_0x7f117439);
        RECORD_LIVE_PHOTO = tabConfig15;
        TabConfig tabConfig16 = new TabConfig("RECORD_DUET_SING", 15, R.string.__res_0x7f112dbd, R.string.__res_0x7f112dbe);
        RECORD_DUET_SING = tabConfig16;
        TabConfig tabConfig17 = new TabConfig("RECORD_SPLIT", 16, R.string.__res_0x7f117449, R.string.__res_0x7f11744a);
        RECORD_SPLIT = tabConfig17;
        TabConfig tabConfig18 = new TabConfig("RECORD_ALBUM", 17, R.string.__res_0x7f110e53, R.string.__res_0x7f110e56);
        RECORD_ALBUM = tabConfig18;
        TabConfig tabConfig19 = new TabConfig("RECORD_NOW", 18, R.string.__res_0x7f117440, R.string.__res_0x7f11743f);
        RECORD_NOW = tabConfig19;
        TabConfig tabConfig20 = new TabConfig("RECORD_TEEN_SCAN", 19, R.string.__res_0x7f11744c, R.string.__res_0x7f11744d);
        RECORD_TEEN_SCAN = tabConfig20;
        TabConfig tabConfig21 = new TabConfig("PHOTO_COMPLEX_SHOT_M", 20, R.string.__res_0x7f117431, R.string.__res_0x7f117446);
        PHOTO_COMPLEX_SHOT_M = tabConfig21;
        TabConfig tabConfig22 = new TabConfig("AI_CREATION", 21, R.string.__res_0x7f117422, R.string.__res_0x7f117423);
        AI_CREATION = tabConfig22;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f117432);
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Integer.valueOf(R.string.__res_0x7f117433);
        }
        TabConfig tabConfig23 = new TabConfig("CREATION_ALBUM", 22, iIntValue, ((Number) callScope2.getCallResult().value).intValue());
        CREATION_ALBUM = tabConfig23;
        TabConfig tabConfig24 = new TabConfig("SOCIAL_TEXT", 23, R.string.__res_0x7f117447, R.string.__res_0x7f117448);
        SOCIAL_TEXT = tabConfig24;
        TabConfig[] tabConfigArr = {tabConfig, tabConfig2, tabConfig3, tabConfig4, tabConfig5, tabConfig6, tabConfig7, tabConfig8, tabConfig9, tabConfig10, tabConfig11, tabConfig12, tabConfig13, tabConfig14, tabConfig15, tabConfig16, tabConfig17, tabConfig18, tabConfig19, tabConfig20, tabConfig21, tabConfig22, tabConfig23, tabConfig24};
        $VALUES = tabConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabConfigArr);
    }

    public static TabConfig valueOf(String str) {
        return (TabConfig) Enum.valueOf(TabConfig.class, str);
    }

    public TabConfig(String str, int i, int i2, int i3) {
        this.nameResId = i2;
        this.tagResId = i3;
    }
}
