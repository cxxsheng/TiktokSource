package com.ss.android.ugc.aweme.player.sdk.api;

/* loaded from: classes.dex */
public interface ItemSettleFilter {
    public static final ItemSettleFilter DEF = new ItemSettleFilter() { // from class: com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter.1
        @Override // com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter
        public final /* synthetic */ boolean isEnable(String str) {
            return CC.$default$isEnable(this, str);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isEnable(ItemSettleFilter itemSettleFilter, String str) {
            return true;
        }
    }

    boolean isEnable(String str);
}
