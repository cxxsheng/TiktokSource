package com.bytedance.xbridge.cn.gen;

import X.AbstractC1179170ggK;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes20.dex */
public class xbridge3_Creator_predictSearch {
    public static IDLXBridgeMethod create() {
        return new AbstractC1179170ggK() { // from class: X.0gg0
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r23, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r24, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r25) {
                /*
                    Method dump skipped, instructions count: 367
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1178970gg0.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static com.ss.android.ugc.aweme.search.model.SearchResultParam LIZ(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, org.json.JSONObject r18, java.lang.String r19, java.lang.String r20) throws org.json.JSONException {
                /*
                    r3 = r20
                    java.lang.String r0 = "history"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
                    if (r0 == 0) goto Led
                    java.lang.String r0 = "search_history"
                Lc:
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r2 = new com.ss.android.ugc.aweme.search.model.SearchResultParam
                    r2.<init>()
                    r2.setKeyword(r10)
                    r2.setSearchFrom(r0)
                    r0 = 0
                    r2.setOpenNewSearchContainer(r0)
                    r4 = r17
                    r2.targetTab = r4
                    java.lang.String r0 = "more_history"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
                    if (r0 == 0) goto L3c
                    com.ss.android.ugc.aweme.search.model.SearchEnterParam$Companion r0 = com.ss.android.ugc.aweme.search.model.SearchEnterParam.Companion
                    X.0gg6 r0 = r0.newBuilder()
                    r0.LIZIZ = r13
                    r0.LJFF = r14
                    r1 = r16
                    r0.LJJIJIIJIL = r1
                    com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.LJ()
                    r2.setSearchEnterParam(r0)
                L3c:
                    r7 = 0
                    r6 = r18
                    if (r6 == 0) goto L77
                    com.ss.android.ugc.aweme.search.model.SearchEnterParam r5 = r2.getSearchEnterParam()
                    if (r5 == 0) goto L64
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>()
                    com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r2.getSearchEnterParam()
                    if (r0 == 0) goto L56
                    java.lang.String r7 = r0.getExtra()
                L56:
                    X.C0Z1B.LIZLLL(r7, r1)
                    r0 = 1
                    X.C0Z1B.LJ(r1, r6, r0)
                    java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
                    r5.setExtra(r0)
                L64:
                    org.json.JSONObject r5 = new org.json.JSONObject
                    r5.<init>()
                    java.lang.String r1 = "enter_from_second"
                    java.lang.String r0 = ""
                    java.lang.String r0 = r6.optString(r1, r0)
                    r5.put(r1, r0)
                    r2.setLynxExtra(r5)
                L77:
                    if (r15 == 0) goto L7c
                    r2.setSearchFrom(r15)
                L7c:
                    java.lang.String r6 = "poi"
                    java.lang.String r5 = "click_more_general_list"
                    if (r4 == 0) goto Lea
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
                    if (r0 == 0) goto Lea
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r5)
                    if (r0 != 0) goto L94
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r5)
                    if (r0 == 0) goto Lea
                L94:
                    if (r19 != 0) goto Lea
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r1 = r0.getCurrentActivity()
                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto Lea
                    if (r1 == 0) goto Lea
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = X.C0YWN.LIZ(r1)
                    java.lang.String r0 = r0.getClientEngineExtra()
                Laa:
                    r2.setClientEngineExtra(r0)
                    if (r4 == 0) goto Ld7
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
                    if (r0 == 0) goto Ld7
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r5)
                    if (r0 != 0) goto Lc1
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r5)
                    if (r0 == 0) goto Ld7
                Lc1:
                    if (r19 != 0) goto Ld7
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r1 = r0.getCurrentActivity()
                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto Ld7
                    if (r1 == 0) goto Ld7
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = X.C0YWN.LIZ(r1)
                    java.lang.String r3 = r0.getClientServerExtra()
                Ld7:
                    r2.setClientServerExtra(r3)
                    com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher r0 = com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher.LIZ
                    java.lang.String r0 = com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher.LIZIZ(r8)
                    r2.setUniquePredictId(r0)
                    r2.setPrefetchType(r9)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    return r2
                Lea:
                    r0 = r19
                    goto Laa
                Led:
                    java.lang.String r0 = "suggest"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
                    if (r0 == 0) goto Lf9
                    java.lang.String r0 = "recom_search"
                    goto Lc
                Lf9:
                    r0 = r12
                    goto Lc
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1178970gg0.LIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.search.model.SearchResultParam");
            }
        };
    }
}
