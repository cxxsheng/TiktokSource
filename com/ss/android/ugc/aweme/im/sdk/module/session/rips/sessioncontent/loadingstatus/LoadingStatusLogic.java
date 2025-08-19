package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus;

import X.C1866990yZi;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS59S0001000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LoadingStatusLogic extends BasicRipsLogic<C1866990yZi> implements LoadingStatusApi {
    public final Handler mHandler;
    public boolean mWaitShowLoading;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusApi
    public void showEmpty() {
        setState(AFLambdaS408S0000000_49.get$arr$(40));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusApi
    public void showError() {
        setState(AFLambdaS408S0000000_49.get$arr$(41));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusApi
    public void reset() {
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mWaitShowLoading = false;
        setState(AFLambdaS408S0000000_49.get$arr$(39));
    }

    private final void updateFilterType(int i) {
        setState(new ALambdaS59S0001000_49(i, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingStatusLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoadingStatusLogic_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusApi
    public void showLoading(long j) {
        if (this.mWaitShowLoading) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showLoading delayInMillis:");
            sb.append(j);
            sb.append(" ignore");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showLoading delayInMillis:");
        sb2.append(j);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        if (j <= 0) {
            setState(AFLambdaS408S0000000_49.get$arr$(42));
        } else {
            this.mWaitShowLoading = true;
            this.mHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusLogic.showLoading.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LoadingStatusLogic.this.setState(AFLambdaS408S0000000_49.get$arr$(43));
                }
            }, j);
        }
    }
}
