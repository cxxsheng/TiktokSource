package com.ss.android.ugc.aweme.qrcode.handler;

import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@ScanHandler(desc = "文本兜底", owner = "xieweibin@bytedance.com", priority = UserPublishActiveness.INVALID_VALUE, regexFlag = 32, uri = {".*"})
/* loaded from: classes26.dex */
public final class TextViewHandler extends AbstractScanResultHandler {
    public boolean mIsDraftTransQrCode;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "others";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public void afterHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (this.mIsDraftTransQrCode) {
            EventBus.getDefault().post(new HandleSuccessEvent(2, 0, null, 6, null));
        } else {
            super.afterHandle(scanResult);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean doHandle(com.ss.android.ugc.aweme.qrcode.handler.ScanResult r7) {
        /*
            r6 = this;
            java.lang.String r0 = "scanResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.qrcode.ab.ScanDisplayTextEnableSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 1
            if (r0 != 0) goto L1c
            java.lang.String r1 = "TextViewHandler, text disable"
            java.lang.String r0 = "scan_"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r4
        L1c:
            com.bytedance.ies.ugc.appcontext.AppMonitor r5 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r3 = r5.getCurrentActivity()
            if (r3 == 0) goto L60
            java.lang.String r2 = r7.getResult()
            r1 = 0
            if (r2 == 0) goto L3d
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r1, r4, r1)
            com.ss.android.ugc.aweme.services.external.IAVDraftService r0 = r0.draftService()
            boolean r0 = r0.isDraftTransQRCode(r3, r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            r6.mIsDraftTransQrCode = r4
        L47:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.qrcode.ab.TextViewHandlerWeirdToastBlockSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5f
            android.app.Activity r1 = r5.getCurrentActivity()
            r0 = 2131822028(0x7f1105cc, float:1.9276816E38)
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
        L5f:
            return r4
        L60:
            android.app.Activity r3 = r5.getCurrentActivity()
            java.lang.String r2 = r7.getResult()
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.ss.android.ugc.aweme.qrcode.view.TextQRCodeActivity> r0 = com.ss.android.ugc.aweme.qrcode.view.TextQRCodeActivity.class
            r1.<init>(r3, r0)
            java.lang.String r0 = "intent_extra_content"
            r1.putExtra(r0, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r1)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.handler.TextViewHandler.doHandle(com.ss.android.ugc.aweme.qrcode.handler.ScanResult):boolean");
    }
}
