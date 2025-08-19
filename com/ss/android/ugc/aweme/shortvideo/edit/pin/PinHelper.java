package com.ss.android.ugc.aweme.shortvideo.edit.pin;

import X.C0S1H;
import X.C0SVY;
import X.C0SWM;
import X.C0SWT;
import X.C0SWY;
import X.C2200071Aws;
import X.C421590GYg;
import X.C715310Ruw;
import X.C738830Srm;
import X.InterfaceC679930Qey;
import Y.ACallableS404S0100000_17;
import android.app.Activity;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PinHelper {
    public final C2200071Aws LIZ;
    public final C0S1H LIZIZ;
    public final InterfaceC679930Qey LIZJ;
    public String LIZLLL;
    public String LJ;
    public C0SVY LJFF;
    public C0SWY LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public final C0SWM LJIIIZ;

    public final void LIZIZ() {
        LIZJ(new ALambdaS848S0100000_17(this, 182));
    }

    public final void LIZLLL() {
        LIZJ(new ALambdaS848S0100000_17(this, 183));
    }

    public final void LIZ(C0SVY item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C715310Ruw.LIZLLL("cancelPin", this.LIZIZ, new ALambdaS901S0100000_17(item, 152));
    }

    public static void LIZJ(final Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PinHelper_runOnUiThread");
        transmitHandler.post(new Runnable() { // from class: X.0Jc8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0SWM] */
    public PinHelper(C0S1H veEditor, FragmentActivity context, InterfaceC679930Qey loadingDialog, View stickerRootView) {
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingDialog, "loadingDialog");
        Intrinsics.checkNotNullParameter(stickerRootView, "stickerRootView");
        this.LIZ = null;
        this.LIZIZ = veEditor;
        this.LIZJ = loadingDialog;
        this.LIZLLL = "";
        Activity activityLIZ = C421590GYg.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C738830Srm.LIZ((FragmentActivity) activityLIZ, stickerRootView).get(C0SWT.class);
        this.LJIIIZ = new VECommonCallback() { // from class: X.0SWM
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != 4098) {
                    if (i == 4132) {
                        final PinHelper pinHelper = this.LIZ;
                        pinHelper.LJII = false;
                        C715310Ruw.LIZLLL("", pinHelper.LIZIZ, new ALambdaS901S0100000_17(pinHelper, 153));
                        pinHelper.LIZIZ.LLIZLLLIL(pinHelper.LJIIIIZZ, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: X.0SWW
                            @Override // X.InterfaceC730860Sev
                            public final void LIZ(int i3) {
                                pinHelper.LIZIZ.play();
                                C0SWY c0swy = pinHelper.LJI;
                                if (c0swy != null) {
                                    c0swy.onError();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                PinHelper pinHelper2 = this.LIZ;
                if (!pinHelper2.LJII) {
                    return;
                }
                Task.call(new ACallableS404S0100000_17(pinHelper2, 4), Task.UI_THREAD_EXECUTOR);
            }
        };
    }
}
