package com.ss.android.ugc.aweme.commerce.sdk.scanhandler;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@ScanHandler(desc = "通过 jsb 调起扫码页，电商扫码识别商品二维码，填到提单信息中。", owner = "guishidan@bytedance.com", priority = 1000, uri = {".*"})
/* loaded from: classes16.dex */
public final class ECQRScanHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "e-commerce";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(final ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECQRScanHandler_doHandle");
        transmitHandler.post(new Runnable() { // from class: X.0aWq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Ref.BooleanRef booleanRef2 = booleanRef;
                boolean z = false;
                try {
                    try {
                        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                        if (iEShoppingService != null) {
                            String result = scanResult.getResult();
                            if (result == null) {
                                result = "";
                            }
                            int pageFrom = scanResult.getPageFrom();
                            ScanResult scanResult2 = scanResult;
                            if (iEShoppingService.onGetQrScanResult(result, pageFrom, scanResult2.LIZIZ, scanResult2.LIZJ.getSourceType())) {
                                z = true;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sca1.ECQRScanHandler$doHandle$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.unPark();
                    booleanRef2.element = z;
                } catch (Throwable th) {
                    this.unPark();
                    throw th;
                }
            }
        });
        park();
        return booleanRef.element;
    }
}
