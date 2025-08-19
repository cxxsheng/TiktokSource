package com.bytedance.android.shopping.store.home.presenter.white;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ShopInteraction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopInteraction[] $VALUES;
    public static final ShopInteraction INIT;
    public static final ShopInteraction MEDIA_COLLAPSED;
    public static final ShopInteraction MEDIA_COLLAPSING;
    public static final ShopInteraction MEDIA_EXPANDING;
    public static final ShopInteraction MEDIA_EXPENDED;
    public static final ShopInteraction MEDIA_PLAYING;

    public static EnumEntries<ShopInteraction> getEntries() {
        return $ENTRIES;
    }

    public static ShopInteraction[] values() {
        return (ShopInteraction[]) $VALUES.clone();
    }

    static {
        ShopInteraction shopInteraction = new ShopInteraction("INIT", 0);
        INIT = shopInteraction;
        ShopInteraction shopInteraction2 = new ShopInteraction("MEDIA_PLAYING", 1);
        MEDIA_PLAYING = shopInteraction2;
        ShopInteraction shopInteraction3 = new ShopInteraction("MEDIA_COLLAPSING", 2);
        MEDIA_COLLAPSING = shopInteraction3;
        ShopInteraction shopInteraction4 = new ShopInteraction("MEDIA_COLLAPSED", 3);
        MEDIA_COLLAPSED = shopInteraction4;
        ShopInteraction shopInteraction5 = new ShopInteraction("MEDIA_EXPANDING", 4);
        MEDIA_EXPANDING = shopInteraction5;
        ShopInteraction shopInteraction6 = new ShopInteraction("MEDIA_EXPENDED", 5);
        MEDIA_EXPENDED = shopInteraction6;
        ShopInteraction[] shopInteractionArr = {shopInteraction, shopInteraction2, shopInteraction3, shopInteraction4, shopInteraction5, shopInteraction6};
        $VALUES = shopInteractionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopInteractionArr);
    }

    public static ShopInteraction valueOf(String str) {
        return (ShopInteraction) Enum.valueOf(ShopInteraction.class, str);
    }

    public ShopInteraction(String str, int i) {
    }
}
