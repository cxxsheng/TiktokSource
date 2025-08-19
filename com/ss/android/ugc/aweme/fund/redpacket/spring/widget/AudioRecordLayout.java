package com.ss.android.ugc.aweme.fund.redpacket.spring.widget;

import X.C1751630vZe;
import X.C23435090c;
import X.InterfaceC1751910va6;
import X.InterfaceC2268008nr;
import X.InterfaceC2268308nu;
import Y.AUListenerS22S0101000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.spring.widget.RedPacketAudioAnimView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class AudioRecordLayout implements InterfaceC1751910va6 {
    public static final /* synthetic */ int LJI = 0;
    public final View LIZ;
    public final InterfaceC2268308nu LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final DuxTextView LIZIZ() {
        return (DuxTextView) this.LJ.getValue();
    }

    public final RedPacketAudioAnimView LIZJ() {
        return (RedPacketAudioAnimView) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1751910va6
    public final void LJ() {
        LJIIIIZZ(new ALambdaS835S0100000_4(this, 306));
    }

    public final AudioRecordBarNew LJII() {
        return (AudioRecordBarNew) this.LJFF.getValue();
    }

    @Override // X.InterfaceC1751910va6
    public final void LJFF() {
        RedPacketAudioAnimView redPacketAudioAnimViewLIZJ = LIZJ();
        if (redPacketAudioAnimViewLIZJ.x) {
            redPacketAudioAnimViewLIZJ.clearAnimation();
            redPacketAudioAnimViewLIZJ.x = false;
            redPacketAudioAnimViewLIZJ.w = true;
            redPacketAudioAnimViewLIZJ.setVisibility(8);
            redPacketAudioAnimViewLIZJ.invalidate();
        }
    }

    @Override // X.InterfaceC1751910va6
    public final void onRecordStart() {
        LIZIZ().setText(C23435090c.LIZJ(R.string.__res_0x7f114768));
        LIZIZ().setVisibility(0);
        ((ImageView) this.LIZLLL.getValue()).setVisibility(0);
        LJII().setVisibility(4);
        LIZJ().LIZ();
        this.LIZIZ.onRecordStart();
    }

    @Override // X.InterfaceC1751910va6
    public final void setVolumeLevel(float f) {
        LIZJ().setVolumeLevel(f);
    }

    @Override // X.InterfaceC1751910va6
    public final void LIZLLL(C1751630vZe c1751630vZe) {
        LJIIIIZZ(new ALambdaS529S0200000_4(this, c1751630vZe, 65));
    }

    public final void LJIIIIZZ(Function0<Unit> function0) {
        LIZIZ().setVisibility(8);
        ((ImageView) this.LIZLLL.getValue()).setVisibility(8);
        final RedPacketAudioAnimView redPacketAudioAnimViewLIZJ = LIZJ();
        final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(this, (AudioRecordLayout) function0, (Function0<Unit>) 66);
        redPacketAudioAnimViewLIZJ.getClass();
        if (redPacketAudioAnimViewLIZJ.x) {
            Runnable runnable = new Runnable() { // from class: X.08JQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = redPacketAudioAnimViewLIZJ.q;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    final RedPacketAudioAnimView redPacketAudioAnimView = redPacketAudioAnimViewLIZJ;
                    final Function0<Unit> function02 = aLambdaS529S0200000_4;
                    valueAnimatorOfFloat.setDuration(240L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(i, redPacketAudioAnimView, 7));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08JR
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            redPacketAudioAnimView.setCurRunningAnim(2);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            redPacketAudioAnimView.setVisibility(8);
                            redPacketAudioAnimView.setCurRunningAnim(0);
                            function02.invoke();
                        }
                    });
                    valueAnimatorOfFloat.start();
                }
            };
            if (redPacketAudioAnimViewLIZJ.B == 0) {
                runnable.run();
            } else {
                ((ArrayList) redPacketAudioAnimViewLIZJ.z).add(runnable);
            }
            redPacketAudioAnimViewLIZJ.x = false;
            redPacketAudioAnimViewLIZJ.w = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // X.InterfaceC1751910va6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r9) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.fund.redpacket.spring.widget.RedPacketAudioAnimView r6 = r8.LIZJ()
            r3 = 0
            r5 = 1
            r1 = 120(0x78, double:5.93E-322)
            r4 = 2
            if (r9 == 0) goto L65
            boolean r0 = r6.w
            if (r0 != 0) goto L8d
            r6.w = r5
            float[] r0 = new float[r4]
            r0 = {x00d8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r0)
            r4.setDuration(r1)
            Y.AUListenerS192S0100000_4 r1 = new Y.AUListenerS192S0100000_4
            r0 = 99
            r1.<init>(r6, r0)
            r4.addUpdateListener(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            X.08JS r0 = new X.08JS
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r4, r0)
        L32:
            int r0 = r6.B
            if (r0 != 0) goto L58
            r4.start()
        L39:
            if (r9 == 0) goto L91
            kotlin.Lazy r0 = r8.LIZLLL
            java.lang.Object r1 = r0.getValue()
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            r0 = 2131241060(0x7f082864, float:1.8098473E38)
            r1.setBackgroundResource(r0)
            com.bytedance.dux.text.DuxTextView r1 = r8.LIZIZ()
            r0 = 2131838823(0x7f114767, float:1.931088E38)
            java.lang.String r0 = X.C23435090c.LIZJ(r0)
            r1.setText(r0)
            return
        L58:
            java.util.List<java.lang.Runnable> r1 = r6.z
            X.08nt r0 = new X.08nt
            r0.<init>()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            goto L39
        L65:
            boolean r0 = r6.w
            if (r0 == 0) goto L8d
            r6.w = r3
            float[] r0 = new float[r4]
            r0 = {x00e0: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r0)
            r4.setDuration(r1)
            Y.AUListenerS192S0100000_4 r1 = new Y.AUListenerS192S0100000_4
            r0 = 100
            r1.<init>(r6, r0)
            r4.addUpdateListener(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            X.08JT r0 = new X.08JT
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r4, r0)
            goto L32
        L8d:
            r6.getClass()
            goto L39
        L91:
            kotlin.Lazy r0 = r8.LIZLLL
            java.lang.Object r1 = r0.getValue()
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            r0 = 2131241061(0x7f082865, float:1.8098475E38)
            r1.setBackgroundResource(r0)
            com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordBarNew r0 = r8.LJII()
            long r6 = r0.getRecordingTime()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r6 = r6 / r0
            int r0 = (int) r6
            int r4 = 15 - r0
            r0 = 3
            if (r4 > r0) goto Lc8
            com.bytedance.dux.text.DuxTextView r2 = r8.LIZIZ()
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r3] = r0
            r0 = 2131838821(0x7f114765, float:1.9310876E38)
            java.lang.String r0 = X.C23435090c.LIZLLL(r0, r1)
            r2.setText(r0)
            return
        Lc8:
            com.bytedance.dux.text.DuxTextView r1 = r8.LIZIZ()
            r0 = 2131838824(0x7f114768, float:1.9310882E38)
            java.lang.String r0 = X.C23435090c.LIZJ(r0)
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordLayout.LJI(boolean):void");
    }

    @Override // X.InterfaceC1751910va6
    public final void LIZ(final int i, final String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordLayout$onRecordFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZIZ.LIZ(i, errorMsg);
                return Unit.INSTANCE;
            }
        });
    }

    public AudioRecordLayout(View rootView, InterfaceC2268308nu callBack) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = rootView;
        this.LIZIZ = callBack;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 307));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 309));
        this.LIZLLL = lazy;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 305));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 308));
        rootView.getContext();
        LIZJ().setVisibility(8);
        ((ImageView) lazy.getValue()).setVisibility(8);
        LIZIZ().setVisibility(8);
        LJII().setVisibility(0);
        LIZJ().setListener(new InterfaceC2268008nr() { // from class: X.08ns
            @Override // X.InterfaceC2268008nr
            public final Long LIZ() {
                return Long.valueOf(this.LIZ.LJII().getRecordingTime());
            }
        });
        LJII().setRecordCallBack(this);
    }
}
