package com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action;

import X.AbstractC1344390kyo;
import X.InterfaceC1340650ksm;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MvThemeSchemaAction extends AbstractC1344390kyo {
    @Override // X.AbstractC1344390kyo
    public final void LIZLLL(final ScanResult data, String gradeKey) {
        final InterfaceC1340650ksm reuseMvThemeHelper;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(gradeKey, "gradeKey");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (reuseMvThemeHelper = ShareProxyService.shareService().getReuseMvThemeHelper(currentActivity, 3)) != null) {
            reuseMvThemeHelper.LIZLLL();
            reuseMvThemeHelper.LJI(new ALambdaS912S0100000_28(this, 352));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MvThemeSchemaAction_startRecordAct");
            transmitHandler.post(new Runnable() { // from class: X.0kyk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    reuseMvThemeHelper.LJII(0, null, data.LJI, "scan");
                }
            });
        }
    }
}
