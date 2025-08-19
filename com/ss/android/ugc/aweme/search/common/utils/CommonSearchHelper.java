package com.ss.android.ugc.aweme.search.common.utils;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CommonSearchHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return Intrinsics.areEqual(enterFrom, "search_live_product");
    }

    public static String LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "search_live_product")) {
            return "live_product_search_down";
        }
        return "";
    }

    public static String LJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "search_live_product")) {
            return "live";
        }
        return "";
    }

    public static int LIZJ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int[] iArr = new int[2];
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        ((StaggeredGridLayoutManager) layoutManager).findFirstCompletelyVisibleItemPositions(iArr);
        Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArr);
        Intrinsics.checkNotNull(numMinOrNull);
        return numMinOrNull.intValue();
    }

    public static int LIZLLL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int[] iArr = new int[2];
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        ((StaggeredGridLayoutManager) layoutManager).findLastCompletelyVisibleItemPositions(iArr);
        Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArr);
        if (numMaxOrNull != null) {
            return numMaxOrNull.intValue();
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0255, code lost:
    
        r7 = com.bytedance.common.profilesdk.ProfileManager.VERSION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0257, code lost:
    
        r8 = null;
        r7 = com.bytedance.common.profilesdk.ProfileManager.VERSION;
        r1 = com.bytedance.common.profilesdk.ProfileManager.VERSION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f9, code lost:
    
        if (r16.equals("click_optimize_live") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0203, code lost:
    
        if (r16.equals("shop_window_live_commodity_card") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0207, code lost:
    
        r9 = new org.json.JSONObject();
        r9.putOpt("search_keyword", r19);
        com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchBusinessService.LIZ.getClass();
        r0 = (com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchBusinessService) com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchBusinessService.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x021e, code lost:
    
        if (r0 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0220, code lost:
    
        r0.LIZ(r21, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0223, code lost:
    
        r8.putOpt("pass_through_log_data", com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r9));
        r14.LIZIZ("ecom_live_params", com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0233, code lost:
    
        if (r22 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0235, code lost:
    
        r0 = r22.getCommodity();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0239, code lost:
    
        if (r0 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x023b, code lost:
    
        r0 = r0.getMarketInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x023f, code lost:
    
        if (r0 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0241, code lost:
    
        r0 = r0.getJumpType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0245, code lost:
    
        if (r0 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0247, code lost:
    
        r1 = r0.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x024b, code lost:
    
        if (r1 == 1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x024e, code lost:
    
        if (r1 != 2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0250, code lost:
    
        r7 = "0";
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0090. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1B0H r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, java.lang.String r19, java.lang.String r20, android.content.Context r21, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r22) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.utils.CommonSearchHelper.LIZ(X.1B0H, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, android.content.Context, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }
}
