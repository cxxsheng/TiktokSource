package com.ss.android.ugc.aweme.search.ecommerce.api.srp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class ECSearchBizScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECSearchBizScene[] $VALUES;
    public static final ECSearchBizScene EC_AI_SEARCH;
    public static final ECSearchBizScene EC_SEARCH;
    public static final ECSearchBizScene HYBRID_SEARCH;

    public static EnumEntries<ECSearchBizScene> getEntries() {
        return $ENTRIES;
    }

    public static ECSearchBizScene[] values() {
        return (ECSearchBizScene[]) $VALUES.clone();
    }

    static {
        ECSearchBizScene eCSearchBizScene = new ECSearchBizScene("HYBRID_SEARCH", 0);
        HYBRID_SEARCH = eCSearchBizScene;
        ECSearchBizScene eCSearchBizScene2 = new ECSearchBizScene("EC_SEARCH", 1);
        EC_SEARCH = eCSearchBizScene2;
        ECSearchBizScene eCSearchBizScene3 = new ECSearchBizScene("EC_AI_SEARCH", 2);
        EC_AI_SEARCH = eCSearchBizScene3;
        ECSearchBizScene[] eCSearchBizSceneArr = {eCSearchBizScene, eCSearchBizScene2, eCSearchBizScene3};
        $VALUES = eCSearchBizSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCSearchBizSceneArr);
    }

    public static ECSearchBizScene valueOf(String str) {
        return (ECSearchBizScene) Enum.valueOf(ECSearchBizScene.class, str);
    }

    public ECSearchBizScene(String str, int i) {
    }
}
