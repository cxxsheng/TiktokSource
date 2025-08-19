package com.bytedance.android.shopping.anchorv4.perf.preload;

import O.O;
import X.C0D4A;
import X.C328830Co2;
import X.C334970Cxw;
import X.C335070Cy6;
import X.InterfaceC328340CnF;
import android.os.Handler;
import android.view.Choreographer;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadController;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpPreloadController implements InterfaceC328340CnF {
    public static boolean LJ = true;
    public Disposable LIZ;
    public Function1<? super PackParsedDTO, Unit> LIZIZ;
    public PackParsedDTO LIZJ;
    public C334970Cxw LIZLLL;

    @Override // X.InterfaceC328340CnF
    public final void LIZIZ() {
        LIZLLL("onPackLoaded");
    }

    @Override // X.InterfaceC328340CnF
    public final void onDestroy() {
        LIZLLL("onDestroy");
    }

    @Override // X.InterfaceC328340CnF
    public final void LIZ(final AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (!(viewModel instanceof AnchorV4VM)) {
            return;
        }
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0Cnv
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                Lazy lazy = UIUtils.LIZ;
                Handler handlerLIZIZ = UIUtils.LIZIZ();
                final PdpPreloadController pdpPreloadController = this.a;
                final Object obj = viewModel;
                AsyncStackHandler.postAtFrontOfQueue(handlerLIZIZ, new Runnable() { // from class: X.0Cnt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PdpPreloadController pdpPreloadController2 = pdpPreloadController;
                        AnchorV4VM anchorV4VM = (AnchorV4VM) obj;
                        pdpPreloadController2.getClass();
                        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(anchorV4VM, 170);
                        synchronized (pdpPreloadController2) {
                            PackParsedDTO packParsedDTO = pdpPreloadController2.LIZJ;
                            if (packParsedDTO != null) {
                                aLambdaS891S0100000_7.invoke(packParsedDTO);
                            } else {
                                pdpPreloadController2.LIZIZ = aLambdaS891S0100000_7;
                            }
                        }
                    }
                });
            }
        });
    }

    public final void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call cancel from=");
        sb.append(str);
        C328830Co2.LIZ(StringBuilderCache.release(sb));
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C335070Cy6 r8) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadController.LJ(X.0Cy6):void");
    }

    @Override // X.InterfaceC328340CnF
    public final void LIZJ(C334970Cxw c334970Cxw, C335070Cy6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            C328830Co2.LIZ(O.C("call setup promotion_id=", params.LIZIZ, " product_id=", params.LIZ));
            this.LIZLLL = c334970Cxw;
            if (c334970Cxw != null) {
                c334970Cxw.LIZIZ.LJIIL = Long.valueOf(System.currentTimeMillis());
            }
            LJ(params);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.per1.pre1.PdpPreloadController", "set3", "java/lang/Throwable", ProfileManager.VERSION);
            C0D4A.LIZ("preload setup error", th);
        }
    }
}
