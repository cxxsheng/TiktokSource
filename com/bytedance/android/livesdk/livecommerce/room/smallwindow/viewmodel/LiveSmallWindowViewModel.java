package com.bytedance.android.livesdk.livecommerce.room.smallwindow.viewmodel;

import X.InterfaceC1902390zUo;
import X.RunnableC1902380zUn;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.viewmodel.LiveSmallWindowViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public final class LiveSmallWindowViewModel {
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((LiveSmallWindowViewModel$countDownHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.livecommerce.room.smallwindow.viewmodel.LiveSmallWindowViewModel$countDownHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveSmallWindowViewModel$countDownHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final RunnableC1902380zUn LIZLLL = new Runnable() { // from class: X.0zUn
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            LiveSmallWindowViewModel liveSmallWindowViewModel = this.a;
            liveSmallWindowViewModel.getClass();
            liveSmallWindowViewModel.LJFF = CoreRequests.LJIIIZ(liveSmallWindowViewModel.LIZ, liveSmallWindowViewModel.LIZIZ, new C1902370zUm(liveSmallWindowViewModel));
        }
    };
    public InterfaceC1902390zUo LJ;
    public Disposable LJFF;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zUn] */
    public LiveSmallWindowViewModel(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
