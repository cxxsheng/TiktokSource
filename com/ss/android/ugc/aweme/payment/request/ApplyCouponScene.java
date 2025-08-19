package com.ss.android.ugc.aweme.payment.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class ApplyCouponScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApplyCouponScene[] $VALUES;
    public static final ApplyCouponScene EntBuyPanel;
    public static final ApplyCouponScene RetentionPopup;
    public static final ApplyCouponScene SeriesAweme;
    public static final ApplyCouponScene SeriesAwemeEnter;
    public static final ApplyCouponScene SeriesAwemeLeave;
    public static final ApplyCouponScene SeriesCenter;
    public static final ApplyCouponScene SeriesCenterEnter;
    public static final ApplyCouponScene SeriesCenterLeave;
    public static final ApplyCouponScene SeriesSearch;
    public static final ApplyCouponScene SeriesTabEnter;
    public static final ApplyCouponScene SeriesTabLeave;
    public final int sceneType;

    public static EnumEntries<ApplyCouponScene> getEntries() {
        return $ENTRIES;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public static ApplyCouponScene[] values() {
        return (ApplyCouponScene[]) $VALUES.clone();
    }

    static {
        ApplyCouponScene applyCouponScene = new ApplyCouponScene("EntBuyPanel", 0, 0);
        EntBuyPanel = applyCouponScene;
        ApplyCouponScene applyCouponScene2 = new ApplyCouponScene("RetentionPopup", 1, 1);
        RetentionPopup = applyCouponScene2;
        ApplyCouponScene applyCouponScene3 = new ApplyCouponScene("SeriesAwemeEnter", 2, 2);
        SeriesAwemeEnter = applyCouponScene3;
        ApplyCouponScene applyCouponScene4 = new ApplyCouponScene("SeriesAwemeLeave", 3, 3);
        SeriesAwemeLeave = applyCouponScene4;
        ApplyCouponScene applyCouponScene5 = new ApplyCouponScene("SeriesTabEnter", 4, 4);
        SeriesTabEnter = applyCouponScene5;
        ApplyCouponScene applyCouponScene6 = new ApplyCouponScene("SeriesTabLeave", 5, 5);
        SeriesTabLeave = applyCouponScene6;
        ApplyCouponScene applyCouponScene7 = new ApplyCouponScene("SeriesSearch", 6, 6);
        SeriesSearch = applyCouponScene7;
        ApplyCouponScene applyCouponScene8 = new ApplyCouponScene("SeriesCenterEnter", 7, 7);
        SeriesCenterEnter = applyCouponScene8;
        ApplyCouponScene applyCouponScene9 = new ApplyCouponScene("SeriesCenterLeave", 8, 8);
        SeriesCenterLeave = applyCouponScene9;
        ApplyCouponScene applyCouponScene10 = new ApplyCouponScene("SeriesAweme", 9, 11);
        SeriesAweme = applyCouponScene10;
        ApplyCouponScene applyCouponScene11 = new ApplyCouponScene("SeriesCenter", 10, 12);
        SeriesCenter = applyCouponScene11;
        ApplyCouponScene[] applyCouponSceneArr = {applyCouponScene, applyCouponScene2, applyCouponScene3, applyCouponScene4, applyCouponScene5, applyCouponScene6, applyCouponScene7, applyCouponScene8, applyCouponScene9, applyCouponScene10, applyCouponScene11};
        $VALUES = applyCouponSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(applyCouponSceneArr);
    }

    public static ApplyCouponScene valueOf(String str) {
        return (ApplyCouponScene) Enum.valueOf(ApplyCouponScene.class, str);
    }

    public ApplyCouponScene(String str, int i, int i2) {
        this.sceneType = i2;
    }
}
