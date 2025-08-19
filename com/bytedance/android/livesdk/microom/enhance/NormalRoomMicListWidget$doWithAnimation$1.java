package com.bytedance.android.livesdk.microom.enhance;

import X.C1610470rty;
import X.C1963307fo;
import Y.AActionS571S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposables;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0210000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class NormalRoomMicListWidget$doWithAnimation$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ NormalRoomMicListWidget b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Runnable d;

    public NormalRoomMicListWidget$doWithAnimation$1(boolean z, NormalRoomMicListWidget normalRoomMicListWidget, boolean z2, Runnable runnable) {
        this.a = z;
        this.b = normalRoomMicListWidget;
        this.c = z2;
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            NormalRoomMicListWidget normalRoomMicListWidget = this.b;
            boolean z = this.c;
            ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this.d, 826);
            normalRoomMicListWidget.getClass();
            ALambdaS35S0210000_3 aLambdaS35S0210000_3 = new ALambdaS35S0210000_3((Function1) aLambdaS887S0100000_3, (Function1<? super Boolean, Unit>) z, (boolean) normalRoomMicListWidget, (NormalRoomMicListWidget) 2);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS35S0210000_3, C1610470rty.LIZ());
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS571S0100000_3(controllerLIZIZ, 16)), normalRoomMicListWidget.g);
            controllerLIZIZ.LIZJ();
            return;
        }
        if (this.c) {
            NormalRoomMicListWidget normalRoomMicListWidget2 = this.b;
            View view = normalRoomMicListWidget2.c;
            if (view != null) {
                LayoutParamExtensionsKt.LJIILL(view, (int) normalRoomMicListWidget2.Jg());
            }
        } else {
            View view2 = this.b.c;
            if (view2 != null) {
                LayoutParamExtensionsKt.LJIILL(view2, 0);
            }
        }
        Runnable runnable = this.d;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }
}
