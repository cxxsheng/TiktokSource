package com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action;

import X.AbstractC942680aWt;
import X.C1027220cjF;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public final class ShopSchemaAction extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final void LIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "e-commerce";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(final ScanResult data) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShopSchemaAction_doAction");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.ShopSchemaAction$doAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zHandleScannedSharedShopSchemaUrl;
                Ref.BooleanRef booleanRef2 = booleanRef;
                String result = data.getResult();
                if (result != null) {
                    ScanResult scanResult = data;
                    zHandleScannedSharedShopSchemaUrl = C1027220cjF.LIZIZ().handleScannedSharedShopSchemaUrl(result, Integer.parseInt(scanResult.LJFF), scanResult.LJI, AFLambdaS320S0000000_22.get$arr$(976));
                } else {
                    zHandleScannedSharedShopSchemaUrl = false;
                }
                booleanRef2.element = zHandleScannedSharedShopSchemaUrl;
                LockSupport.unpark(ThreadMethodProxy.getAttachThread(this.LIZIZ));
            }
        });
        LockSupport.park();
        return booleanRef.element;
    }
}
