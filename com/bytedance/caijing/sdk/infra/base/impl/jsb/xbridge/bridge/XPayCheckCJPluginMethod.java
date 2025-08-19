package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;

/* loaded from: classes26.dex */
public final class XPayCheckCJPluginMethod extends IXPayBaseMethod {
    public final String h = "ttcjpay.checkCJPlugin";

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0086, code lost:
    
        if (r7.equals("prepare_cjplugin") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r7.equals("load_cjplugin") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        r3 = new com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckCJPluginMethod$callNative$loadCallback$1(r13);
        r0 = (com.bytedance.caijing.sdk.infra.base.api.env.CJHostService) com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.INSTANCE.getService(com.bytedance.caijing.sdk.infra.base.api.env.CJHostService.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
    
        if (r0 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
    
        r2 = r0.getEnvController();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00be, code lost:
    
        if (r2 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("load_cjplugin", r7) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        r2.loadCJPlugin("ttcjpay.checkCJPlugin", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cc, code lost:
    
        r2.prepareCJPlugin("ttcjpay.checkCJPlugin", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cf, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        r1 = new org.json.JSONObject();
        com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.safePut(r1, "error_msg", "CJHostService is null or getEnvController is null");
        r13.fail(kotlin.collections.MapsKt__MapsKt.mutableMapOf(kotlin.TuplesKt.to("cj_data", r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        return;
     */
    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r11, org.json.JSONObject r12, final com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod.AnonymousClass2 r13) {
        /*
            r10 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "action"
            java.lang.String r7 = r12.optString(r0)
            java.lang.String r6 = "error_msg"
            java.lang.String r4 = "cj_data"
            r9 = 0
            r5 = 1
            if (r7 == 0) goto L8f
            int r1 = r7.hashCode()
            r0 = -1601163630(0xffffffffa0902e92, float:-2.4425367E-19)
            java.lang.String r8 = "load_cjplugin"
            if (r1 == r0) goto L80
            r0 = -1430593133(0xffffffffaabae193, float:-3.319676E-13)
            if (r1 == r0) goto L89
            r0 = -733034575(0xffffffffd44ec7b1, float:-3.55245412E12)
            if (r1 != r0) goto L8f
            java.lang.String r0 = "check_cjplugin"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L8f
            com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager r1 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.INSTANCE
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.env.CJHostService> r0 = com.bytedance.caijing.sdk.infra.base.api.env.CJHostService.class
            com.bytedance.caijing.sdk.infra.base.core.di.ICJService r0 = r1.getService(r0)
            com.bytedance.caijing.sdk.infra.base.api.env.CJHostService r0 = (com.bytedance.caijing.sdk.infra.base.api.env.CJHostService) r0
            if (r0 == 0) goto L64
            com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController r0 = r0.getEnvController()
            if (r0 == 0) goto L64
            boolean r0 = r0.isCJPluginLoaded()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L64
            boolean r2 = r0.booleanValue()
            java.lang.String r1 = "1"
            java.lang.String r0 = "0"
            java.lang.Object r3 = com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.tf(r2, r1, r0)
            if (r3 != 0) goto L66
        L64:
            java.lang.String r3 = "unknown"
        L66:
            kotlin.Pair[] r2 = new kotlin.Pair[r5]
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "cj_plugin_status"
            com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.safePut(r1, r0, r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r1)
            r2[r9] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            r13.success(r0)
            return
        L80:
            java.lang.String r0 = "prepare_cjplugin"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto La9
            goto L8f
        L89:
            boolean r0 = r7.equals(r8)
            if (r0 != 0) goto La9
        L8f:
            kotlin.Pair[] r2 = new kotlin.Pair[r5]
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "action is invalid"
            com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.safePut(r1, r6, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r1)
            r2[r9] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            r13.fail(r0)
            return
        La9:
            com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckCJPluginMethod$callNative$loadCallback$1 r3 = new com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckCJPluginMethod$callNative$loadCallback$1
            r3.<init>()
            com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager r1 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.INSTANCE
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.env.CJHostService> r0 = com.bytedance.caijing.sdk.infra.base.api.env.CJHostService.class
            com.bytedance.caijing.sdk.infra.base.core.di.ICJService r0 = r1.getService(r0)
            com.bytedance.caijing.sdk.infra.base.api.env.CJHostService r0 = (com.bytedance.caijing.sdk.infra.base.api.env.CJHostService) r0
            if (r0 == 0) goto Ld0
            com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController r2 = r0.getEnvController()
            if (r2 == 0) goto Ld0
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
            java.lang.String r0 = "ttcjpay.checkCJPlugin"
            if (r1 == 0) goto Lcc
            r2.loadCJPlugin(r0, r3)
            return
        Lcc:
            r2.prepareCJPlugin(r0, r3)
            return
        Ld0:
            kotlin.Pair[] r2 = new kotlin.Pair[r5]
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "CJHostService is null or getEnvController is null"
            com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.safePut(r1, r6, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r1)
            r2[r9] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            r13.fail(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckCJPluginMethod.LIZ(android.content.Context, org.json.JSONObject, com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod$handle$2):void");
    }
}
