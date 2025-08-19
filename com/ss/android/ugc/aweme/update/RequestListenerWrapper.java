package com.ss.android.ugc.aweme.update;

import X.C12F1;
import X.C12FB;
import X.C19765312Eu;
import X.InterfaceC19765812Ez;
import X.InterfaceC19768512Ga;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.popviewmanager.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.update.RequestListenerWrapper;
import com.ss.android.ugc.aweme.update.dialog.ui.CommonUpdateDialogKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS115S1000000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class RequestListenerWrapper implements InterfaceC19765812Ez, InterfaceC19768512Ga {
    public final InterfaceC19765812Ez LIZ;
    public final C12F1 LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public Function0<Unit> LJI;
    public Function0<Unit> LJII;
    public Function0<Unit> LJIIIIZZ;
    public final AtomicBoolean LJIIIZ;
    public PopupToast LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    public final void LIZLLL() {
        if (this.LJIIJ == null) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS870S0100000_39(this, 528));
    }

    public final void LIZJ() {
        if (this.LJIIIZ.compareAndSet(false, true)) {
            LIZLLL();
            LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancelRequest ");
            sb.append(this.LIZIZ.getSceneId());
            ALog.i("RequestListenerWrapper", StringBuilderCache.release(sb));
        }
    }

    public final void LJ() {
        if (this.LJFF > 0) {
            QmiHandler.removeCallbacks2((Handler) this.LJIIJJI.getValue(), (Runnable) this.LJIIL.getValue());
        }
        Function0<Unit> function0 = this.LJIIIIZZ;
        if (function0 != null) {
            function0.invoke();
        }
        this.LJIIIIZZ = null;
    }

    @Override // X.InterfaceC19765812Ez
    public final void LIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestError. canceled:");
        sb.append(this.LJIIIZ.get());
        sb.append(' ');
        ALog.i("RequestListenerWrapper", StringBuilderCache.release(sb));
        LIZLLL();
        if (!this.LJIIIZ.get()) {
            CommonUtilsKt.LIZ(new ALambdaS115S1000000_20(this.LIZLLL, 4));
            InterfaceC19765812Ez interfaceC19765812Ez = this.LIZ;
            if (interfaceC19765812Ez != null) {
                interfaceC19765812Ez.LIZ(e);
            }
        }
        LJ();
    }

    @Override // X.InterfaceC19765812Ez
    public final void LIZIZ(C19765312Eu c19765312Eu) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestSuccess. canceled:");
        sb.append(this.LJIIIZ.get());
        ALog.i("RequestListenerWrapper", StringBuilderCache.release(sb));
        LIZLLL();
        if (!this.LJIIIZ.get()) {
            if (c19765312Eu != null && c19765312Eu.LJIILL()) {
                CommonUpdateDialogKt.LIZ(c19765312Eu, this.LIZIZ, new C12FB() { // from class: X.12GY
                    @Override // X.C12FB
                    public final void onProgress(DownloadInfo downloadInfo) {
                    }

                    @Override // X.C12FB
                    public final void LIZ(DownloadInfo downloadInfo) {
                        RequestListenerWrapper requestListenerWrapper = this.LIZ;
                        Function0<Unit> function0 = requestListenerWrapper.LJI;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        requestListenerWrapper.LJI = null;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onStartDownload ");
                        sb2.append(this.LIZ.LIZIZ.getSceneId());
                        ALog.i("RequestListenerWrapper", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C12FB
                    public final void LIZIZ(DownloadInfo downloadInfo) {
                        RequestListenerWrapper requestListenerWrapper = this.LIZ;
                        Function0<Unit> function0 = requestListenerWrapper.LJII;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        requestListenerWrapper.LJII = null;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDownloadFailed ");
                        sb2.append(this.LIZ.LIZIZ.getSceneId());
                        ALog.i("RequestListenerWrapper", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C12FB
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        RequestListenerWrapper requestListenerWrapper = this.LIZ;
                        Function0<Unit> function0 = requestListenerWrapper.LJII;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        requestListenerWrapper.LJII = null;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDownloadSuccessed ");
                        sb2.append(this.LIZ.LIZIZ.getSceneId());
                        ALog.i("RequestListenerWrapper", StringBuilderCache.release(sb2));
                    }
                });
            } else {
                CommonUtilsKt.LIZ(new ALambdaS115S1000000_20(this.LJ, 4));
            }
            InterfaceC19765812Ez interfaceC19765812Ez = this.LIZ;
            if (interfaceC19765812Ez != null) {
                interfaceC19765812Ez.LIZIZ(c19765312Eu);
            }
        }
        LJ();
    }

    public RequestListenerWrapper(InterfaceC19765812Ez interfaceC19765812Ez, C12F1 requestScene, boolean z, String str, String str2, Function0 function0, Function0 function02, Function0 function03) {
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        this.LIZ = interfaceC19765812Ez;
        this.LIZIZ = requestScene;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = 5000L;
        this.LJI = function0;
        this.LJII = function02;
        this.LJIIIIZZ = function03;
        this.LJIIIZ = new AtomicBoolean(false);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.update.RequestListenerWrapper$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RequestListenerWrapper$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 530));
    }
}
