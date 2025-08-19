package com.ss.android.ugc.aweme.im.sdk.group.entergroup.qr;

import X.C1837490xo8;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

@ScanHandler(desc = "加群弹窗", owner = "mumingkun.27@bytedance.com", priority = 4500, uri = {"https://aweme.snssdk.com/social/page/social_stable/pages/fan_group/index.html?.*"})
/* loaded from: classes31.dex */
public final class JoinGroupHandler extends AbstractScanResultHandler {
    public static final C1837490xo8 Companion = new Object() { // from class: X.0xo8
    };
    public final Handler handler;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "JoinGroupHandler";
    }

    public JoinGroupHandler() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JoinGroupHandler_<init>_handler");
        this.handler = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0120  */
    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean doHandle(com.ss.android.ugc.aweme.qrcode.handler.ScanResult r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.entergroup.qr.JoinGroupHandler.doHandle(com.ss.android.ugc.aweme.qrcode.handler.ScanResult):boolean");
    }
}
