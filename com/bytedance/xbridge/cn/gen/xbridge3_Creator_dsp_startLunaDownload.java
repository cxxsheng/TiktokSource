package com.bytedance.xbridge.cn.gen;

import X.C12PY;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes35.dex */
public class xbridge3_Creator_dsp_startLunaDownload {
    public static IDLXBridgeMethod create() {
        return new C12PY() { // from class: X.12PX
            /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r17, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r18, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r19) {
                /*
                    r16 = this;
                    r1 = r18
                    X.12PZ r1 = (X.C12PZ) r1
                    java.lang.String r0 = "bridgeContext"
                    r2 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "callback"
                    r10 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = X.C12P2.LIZ
                    com.ss.android.socialbase.downloader.model.DownloadInfo r0 = X.C12P2.LIZLLL()
                    if (r0 == 0) goto L2f
                    int r0 = r0.getStatus()
                    r11 = -3
                    if (r0 == r11) goto L2f
                    java.lang.String r12 = "exist download task"
                    r13 = 0
                    r14 = 4
                    r15 = r13
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r10, r11, r12, r13, r14, r15)
                    return
                L2f:
                    com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils r0 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LIZ
                    com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo r3 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJIIIZ
                    if (r3 != 0) goto L39
                    com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo r3 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJI()
                L39:
                    java.util.Map r0 = r1.getComplianceInfo()
                    java.lang.String r2 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
                    java.lang.Class<com.ss.android.ugc.aweme.apibean.LunaComplianceInfo> r0 = com.ss.android.ugc.aweme.apibean.LunaComplianceInfo.class
                    java.lang.Object r4 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r2, r0)
                    com.ss.android.ugc.aweme.apibean.LunaComplianceInfo r4 = (com.ss.android.ugc.aweme.apibean.LunaComplianceInfo) r4
                    r7 = 0
                    if (r3 == 0) goto L7f
                    if (r4 == 0) goto L7d
                    java.lang.String r2 = r4.LJIILIIL()
                L52:
                    com.ss.android.ugc.aweme.apibean.LunaComplianceInfo r0 = r3.a
                    if (r0 == 0) goto L7b
                    java.lang.String r0 = r0.LJIILIIL()
                L5a:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L7f
                L60:
                    com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJIILLIIL()
                    com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJIJ(r3)
                    kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                    kotlinx.coroutines.CoroutineScope r2 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                    com.ss.android.ugc.aweme.dsp.bridge.download.DspStartLunaDownloadMethod$handle$1 r5 = new com.ss.android.ugc.aweme.dsp.bridge.download.DspStartLunaDownloadMethod$handle$1
                    r5.<init>(r1, r10, r3, r7)
                    r6 = 3
                    r3 = r7
                    r4 = r7
                    r7 = r7
                    kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
                    return
                L7b:
                    r0 = r7
                    goto L5a
                L7d:
                    r2 = r7
                    goto L52
                L7f:
                    com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo r3 = new com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo
                    java.lang.String r5 = r1.getUrl()
                    java.util.List r6 = r1.getBackupUrls()
                    java.lang.String r8 = r1.getMonitorScene()
                    r9 = 104(0x68, float:1.46E-43)
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    goto L60
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C12PX.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
