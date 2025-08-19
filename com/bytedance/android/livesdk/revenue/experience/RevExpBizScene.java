package com.bytedance.android.livesdk.revenue.experience;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class RevExpBizScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevExpBizScene[] $VALUES;
    public static final RevExpBizScene DEGRADE_BUSINESS_REVENUE_GIFT_TRAY;
    public static final RevExpBizScene DEGRADE_BUSINESS_REVENUE_GIFT_TRAY_ANIMATION;
    public static final RevExpBizScene DEGRADE_BUSINESS_REVENUE_GIFT_VIDEO;
    public static final RevExpBizScene DEGRADE_BUSINESS_REVENUE_RANK;

    public static EnumEntries<RevExpBizScene> getEntries() {
        return $ENTRIES;
    }

    public static RevExpBizScene[] values() {
        return (RevExpBizScene[]) $VALUES.clone();
    }

    static {
        RevExpBizScene revExpBizScene = new RevExpBizScene("DEGRADE_BUSINESS_REVENUE_RANK", 0);
        DEGRADE_BUSINESS_REVENUE_RANK = revExpBizScene;
        RevExpBizScene revExpBizScene2 = new RevExpBizScene("DEGRADE_BUSINESS_REVENUE_GIFT_TRAY", 1);
        DEGRADE_BUSINESS_REVENUE_GIFT_TRAY = revExpBizScene2;
        RevExpBizScene revExpBizScene3 = new RevExpBizScene("DEGRADE_BUSINESS_REVENUE_GIFT_TRAY_ANIMATION", 2);
        DEGRADE_BUSINESS_REVENUE_GIFT_TRAY_ANIMATION = revExpBizScene3;
        RevExpBizScene revExpBizScene4 = new RevExpBizScene("DEGRADE_BUSINESS_REVENUE_GIFT_VIDEO", 3);
        DEGRADE_BUSINESS_REVENUE_GIFT_VIDEO = revExpBizScene4;
        RevExpBizScene[] revExpBizSceneArr = {revExpBizScene, revExpBizScene2, revExpBizScene3, revExpBizScene4};
        $VALUES = revExpBizSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revExpBizSceneArr);
    }

    public static RevExpBizScene valueOf(String str) {
        return (RevExpBizScene) Enum.valueOf(RevExpBizScene.class, str);
    }

    public RevExpBizScene(String str, int i) {
    }
}
