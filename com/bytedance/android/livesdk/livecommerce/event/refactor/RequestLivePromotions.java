package com.bytedance.android.livesdk.livecommerce.event.refactor;

import X.InterfaceC637510Osk;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class RequestLivePromotions implements InterfaceC637510Osk<Integer> {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestLivePromotions[] $VALUES;
    public static final RequestLivePromotions NO;
    public static final RequestLivePromotions YES;
    public final int value;

    public static EnumEntries<RequestLivePromotions> getEntries() {
        return $ENTRIES;
    }

    public static RequestLivePromotions[] values() {
        return (RequestLivePromotions[]) $VALUES.clone();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC637510Osk
    public Integer getValue() {
        return Integer.valueOf(this.value);
    }

    static {
        RequestLivePromotions requestLivePromotions = new RequestLivePromotions("YES", 0, 1);
        YES = requestLivePromotions;
        RequestLivePromotions requestLivePromotions2 = new RequestLivePromotions("NO", 1, 0);
        NO = requestLivePromotions2;
        RequestLivePromotions[] requestLivePromotionsArr = {requestLivePromotions, requestLivePromotions2};
        $VALUES = requestLivePromotionsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestLivePromotionsArr);
    }

    public static RequestLivePromotions valueOf(String str) {
        return (RequestLivePromotions) Enum.valueOf(RequestLivePromotions.class, str);
    }

    public RequestLivePromotions(String str, int i, int i2) {
        this.value = i2;
    }
}
