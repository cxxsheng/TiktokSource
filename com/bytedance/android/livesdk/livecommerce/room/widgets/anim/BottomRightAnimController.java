package com.bytedance.android.livesdk.livecommerce.room.widgets.anim;

import X.AbstractC2347601GoF;
import X.C0IT6;
import X.C0OV6;
import X.C0OXC;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.card.anim.IBottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS626S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public final class BottomRightAnimController implements IBottomRightAnimController {
    public final C0OV6 LIZ;
    public AbstractC2347601GoF LIZIZ;
    public final LinkedList<AbstractC2347601GoF> LIZJ;
    public AbstractC2347601GoF LIZLLL;
    public final TransmitHandler LJ;
    public final Lazy LJFF;
    public final Set<Message> LJI;
    public final Set<Message> LJII;
    public final AtomicBoolean LJIIIIZZ;

    @Override // com.bytedance.android.ec.common.api.card.anim.IBottomRightAnimController
    public final void onDestroy() {
        this.LJIIIIZZ.set(true);
        Set<Message> workMessage = this.LJII;
        Intrinsics.checkNotNullExpressionValue(workMessage, "workMessage");
        Iterator<T> it = workMessage.iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJFF.getValue(), it.next());
        }
        Set<Message> mainMessage = this.LJI;
        Intrinsics.checkNotNullExpressionValue(mainMessage, "mainMessage");
        Iterator<T> it2 = mainMessage.iterator();
        while (it2.hasNext()) {
            QmiHandler.removeCallbacksAndMessages2(this.LJ, it2.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController.LIZ():void");
    }

    public final void LIZIZ(Function0<Unit> function0) {
        if (ECLiveABUtils.INSTANCE.getEnableLiveAnimControllerNotChangeThread() && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread() && C0OXC.LJIILL) {
            C0OXC.LJIILL = false;
        }
        if (C0OXC.LJIILL) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = this.LJ;
        Set<Message> mainMessage = this.LJI;
        Intrinsics.checkNotNullExpressionValue(mainMessage, "mainMessage");
        LIZJ(transmitHandler, mainMessage, function0);
    }

    public final void LIZLLL(AbstractC2347601GoF animRequest) {
        Intrinsics.checkNotNullParameter(animRequest, "animRequest");
        if (animRequest.LIZ.length() == 0) {
            return;
        }
        ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, animRequest, 29);
        if (C0OXC.LJIILL) {
            aLambdaS576S0200000_51.invoke();
            return;
        }
        Handler handler = (Handler) this.LJFF.getValue();
        Set<Message> workMessage = this.LJII;
        Intrinsics.checkNotNullExpressionValue(workMessage, "workMessage");
        LIZJ(handler, workMessage, aLambdaS576S0200000_51);
    }

    public BottomRightAnimController(C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZ = roomContextController;
        this.LIZJ = new LinkedList<>();
        this.LJ = C0IT6.LIZJ;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(12));
        this.LJI = Collections.synchronizedSet(new HashSet());
        this.LJII = Collections.synchronizedSet(new HashSet());
        this.LJIIIIZZ = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.os.Message, java.lang.Object] */
    public final void LIZJ(Handler handler, final Set<Message> set, final Function0<Unit> function0) {
        if (this.LJIIIIZZ.get()) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Obtain = Message.obtain(handler, new Runnable() { // from class: X.18Rc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.LJIIIIZZ.get()) {
                    function0.invoke();
                }
                Message message = objectRef.element;
                if (message != null) {
                    set.remove(message);
                }
            }
        });
        objectRef.element = Obtain;
        if (Obtain != 0) {
            set.add(Obtain);
            handler.sendMessage(Obtain);
        }
    }

    @Override // com.bytedance.android.ec.common.api.card.anim.IBottomRightAnimController
    public final void postHideLinkAnimation(final String id, final View view, Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(view, "view");
        final ALambdaS626S0200000_51 aLambdaS626S0200000_51 = new ALambdaS626S0200000_51((Function0) function0, (Function0<Unit>) this, (BottomRightAnimController) 4);
        LIZLLL(new AbstractC2347601GoF(id, view, aLambdaS626S0200000_51) { // from class: X.1GoG
            @Override // X.AbstractC2347601GoF
            public final void LIZ() {
                Function0<Unit> function05 = function03;
                if (function05 != null) {
                    function05.invoke();
                }
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZIZ() {
                Function0<Unit> function05 = function02;
                if (function05 != null) {
                    function05.invoke();
                }
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZJ() {
                Function0<Unit> function05 = function04;
                if (function05 != null) {
                    function05.invoke();
                }
            }
        });
    }

    @Override // com.bytedance.android.ec.common.api.card.anim.IBottomRightAnimController
    public final void postShowLinkAnimation(final String id, final View view, Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(view, "view");
        final ALambdaS626S0200000_51 aLambdaS626S0200000_51 = new ALambdaS626S0200000_51((Function0) function0, (Function0<Unit>) this, (BottomRightAnimController) 5);
        LIZLLL(new AbstractC2347601GoF(id, view, aLambdaS626S0200000_51) { // from class: X.1GoH
            @Override // X.AbstractC2347601GoF
            public final void LIZ() {
                Function0<Unit> function05 = function03;
                if (function05 != null) {
                    function05.invoke();
                }
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZIZ() {
                Function0<Unit> function05 = function02;
                if (function05 != null) {
                    function05.invoke();
                }
            }

            @Override // X.AbstractC2347601GoF
            public final void LIZJ() {
                Function0<Unit> function05 = function04;
                if (function05 != null) {
                    function05.invoke();
                }
            }
        });
    }
}
