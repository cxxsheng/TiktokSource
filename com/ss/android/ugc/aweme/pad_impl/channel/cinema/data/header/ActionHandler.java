package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header;

import X.C0LSK;
import X.C10A9;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class ActionHandler {
    public DuxImageView LIZ;
    public DuxImageView LIZIZ;
    public DuxTextView LIZJ;
    public DuxButton LIZLLL;
    public volatile boolean LJ;
    public ActionType LJFF = ActionType.NO_MATCH;
    public MobType LJI = MobType.NO_MATCH;
    public String LJII = "";
    public final TransmitHandler LJIIIIZZ;
    public final C10A9 LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.10A9] */
    public ActionHandler() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActionHandler_<init>_handler");
        this.LJIIIIZZ = transmitHandler;
        this.LJIIIZ = new Runnable() { // from class: X.10A9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.hideSectionRefreshLoadingAnimation(null);
            }
        };
    }

    public final void LIZIZ() {
        DuxButton duxButton = this.LIZLLL;
        if (duxButton != null) {
            RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(duxButton.getContext(), R.drawable.__res_0x7f0816c3));
            rotatingDrawable.stop();
            duxButton.setIcon(rotatingDrawable);
            duxButton.setVisibility(8);
        }
        DuxTextView duxTextView = this.LIZJ;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void hideSectionRefreshLoadingAnimation(C0LSK c0lsk) {
        DuxImageView duxImageView = this.LIZ;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        DuxImageView duxImageView2 = this.LIZIZ;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(0);
        }
        DuxTextView duxTextView = this.LIZJ;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        DuxButton duxButton = this.LIZLLL;
        if (duxButton != null) {
            RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(duxButton.getContext(), R.drawable.__res_0x7f0816c3));
            rotatingDrawable.stop();
            duxButton.setIcon(rotatingDrawable);
            duxButton.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r12, androidx.recyclerview.widget.RecyclerView r13, java.util.ArrayList<X.C19244810Ap> r14) {
        /*
            r11 = this;
            long r8 = android.os.SystemClock.elapsedRealtime()
            r7 = r11
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.MobType r0 = r7.LJI
            int[] r1 = X.C19243310Aa.LIZIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r2 = 0
            r3 = 1
            r6 = r14
            r5 = r13
            if (r1 == r3) goto L81
            r0 = 2
            if (r1 != r0) goto La3
            if (r12 == 0) goto La3
            java.util.List r1 = com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository.LIZLLL(r6)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r0 = r12.LIZLLL
            if (r0 != 0) goto L2c
            if (r12 == 0) goto L2c
            kotlin.jvm.internal.ALambdaS42S0300100_38 r4 = new kotlin.jvm.internal.ALambdaS42S0300100_38
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r10)
            r12.LJFF = r4
        L2c:
            if (r1 == 0) goto La3
            r12.LJI(r1)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto La3
        L39:
            com.bytedance.dux.text.DuxTextView r1 = r7.LIZJ
            if (r1 == 0) goto L41
            r0 = 4
            r1.setVisibility(r0)
        L41:
            com.bytedance.dux.button.DuxButton r4 = r7.LIZLLL
            if (r4 == 0) goto L5e
            r4.setVisibility(r2)
            com.bytedance.dux.drawable.RotatingDrawable r2 = new com.bytedance.dux.drawable.RotatingDrawable
            android.content.Context r1 = r4.getContext()
            r0 = 2131236547(0x7f0816c3, float:1.808932E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r2.<init>(r0)
            r2.start()
            r4.setIcon(r2)
        L5e:
            r0 = 3000(0xbb8, double:1.482E-320)
            bolts.Task r2 = bolts.Task.delay(r0)
            Y.AContinuationS683S0100000_38 r1 = new Y.AContinuationS683S0100000_38
            r0 = 1
            r1.<init>(r7, r0)
            r2.continueWith(r1)
        L6d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "appointment all enable: "
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "ActionHandler"
            X.C109X.LIZLLL(r0, r1)
            return
        L81:
            if (r12 == 0) goto La3
            java.util.List r1 = com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository.LJ(r6)
            kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.util.ArrayList<java.lang.Long>, kotlin.Unit> r0 = r12.LJ
            if (r0 != 0) goto L95
            if (r12 == 0) goto L95
            kotlin.jvm.internal.ALambdaS42S0300100_38 r4 = new kotlin.jvm.internal.ALambdaS42S0300100_38
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r10)
            r12.LJ = r4
        L95:
            if (r1 == 0) goto La3
            r12.LIZIZ(r1)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto La3
            goto L39
        La3:
            r3 = 0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionHandler.LIZ(com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository, androidx.recyclerview.widget.RecyclerView, java.util.ArrayList):void");
    }
}
