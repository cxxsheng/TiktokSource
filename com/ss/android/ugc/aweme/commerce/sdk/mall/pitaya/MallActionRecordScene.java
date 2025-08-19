package com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MallActionRecordScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallActionRecordScene[] $VALUES;
    public static final MallActionRecordScene ORDER_HOMEPAGE_BACK_REFRESH;
    public static final MallActionRecordScene PIN_TOP;
    public final String value;

    public static EnumEntries<MallActionRecordScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MallActionRecordScene[] values() {
        return (MallActionRecordScene[]) $VALUES.clone();
    }

    static {
        MallActionRecordScene mallActionRecordScene = new MallActionRecordScene("PIN_TOP", 0, "pinTop");
        PIN_TOP = mallActionRecordScene;
        MallActionRecordScene mallActionRecordScene2 = new MallActionRecordScene("ORDER_HOMEPAGE_BACK_REFRESH", 1, "orderHomepageBackRefresh");
        ORDER_HOMEPAGE_BACK_REFRESH = mallActionRecordScene2;
        MallActionRecordScene[] mallActionRecordSceneArr = {mallActionRecordScene, mallActionRecordScene2};
        $VALUES = mallActionRecordSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallActionRecordSceneArr);
    }

    public static MallActionRecordScene valueOf(String str) {
        return (MallActionRecordScene) Enum.valueOf(MallActionRecordScene.class, str);
    }

    public MallActionRecordScene(String str, int i, String str2) {
        this.value = str2;
    }
}
