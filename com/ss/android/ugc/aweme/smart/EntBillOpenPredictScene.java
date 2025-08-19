package com.ss.android.ugc.aweme.smart;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EntBillOpenPredictScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntBillOpenPredictScene[] $VALUES;
    public static final EntBillOpenPredictScene paymentCard;
    public static final EntBillOpenPredictScene paymentTag;
    public static final EntBillOpenPredictScene unknown;
    public final String value;

    public static EnumEntries<EntBillOpenPredictScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EntBillOpenPredictScene[] values() {
        return (EntBillOpenPredictScene[]) $VALUES.clone();
    }

    static {
        EntBillOpenPredictScene entBillOpenPredictScene = new EntBillOpenPredictScene("unknown", 0, "");
        unknown = entBillOpenPredictScene;
        EntBillOpenPredictScene entBillOpenPredictScene2 = new EntBillOpenPredictScene("paymentTag", 1, "paid_logo_show");
        paymentTag = entBillOpenPredictScene2;
        EntBillOpenPredictScene entBillOpenPredictScene3 = new EntBillOpenPredictScene("paymentCard", 2, "buy_complete_content_show");
        paymentCard = entBillOpenPredictScene3;
        EntBillOpenPredictScene[] entBillOpenPredictSceneArr = {entBillOpenPredictScene, entBillOpenPredictScene2, entBillOpenPredictScene3};
        $VALUES = entBillOpenPredictSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entBillOpenPredictSceneArr);
    }

    public static EntBillOpenPredictScene valueOf(String str) {
        return (EntBillOpenPredictScene) Enum.valueOf(EntBillOpenPredictScene.class, str);
    }

    public EntBillOpenPredictScene(String str, int i, String str2) {
        this.value = str2;
    }
}
