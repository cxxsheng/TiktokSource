package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS73S0110000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0110000_2 aLambdaS73S0110000_2, Object obj) {
        Function2 function2 = (Function2) aLambdaS73S0110000_2.l0;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(aLambdaS73S0110000_2.z1), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS73S0110000_2 r21, java.lang.Object r22) {
        /*
            r0 = r22
            java.lang.Number r0 = (java.lang.Number) r0
            int r11 = r0.intValue()
            r2 = r21
            boolean r0 = r2.z1
            r15 = 0
            if (r0 == 0) goto L11
            if (r11 <= 0) goto L96
        L11:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            boolean r0 = r0.q2()
            r10 = 1
            if (r0 != 0) goto La7
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            r0.getClass()
            boolean r0 = r0 instanceof X.C560700Ls9
            r0 = r0 ^ 1
            if (r0 == 0) goto La7
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r19 = r0.o2()
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r1 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r1
            android.view.View r6 = r1.k
            boolean r0 = r1.q2()
            if (r0 == 0) goto La4
            android.view.View r5 = r1.c
        L3f:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            android.widget.ImageView r4 = r0.f
            com.bytedance.ies.dmt.ui.widget.DmtTextView r22 = r0.p2()
            r8 = 2
            float[] r1 = new float[r8]
            r1 = {x00e0: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r5, r0, r1)
            float[] r1 = new float[r8]
            r1 = {x00e8: FILL_ARRAY_DATA , data: [1065353216, 1050253722} // fill-array
            java.lang.String r0 = "scaleX"
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r5, r0, r1)
            float[] r1 = new float[r8]
            r1 = {x00f0: FILL_ARRAY_DATA , data: [1065353216, 1050253722} // fill-array
            java.lang.String r0 = "scaleY"
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r5, r0, r1)
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            r0 = 3
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r15] = r9
            r0[r10] = r7
            r0[r8] = r1
            r3.playTogether(r0)
            r0 = 50
            r3.setDuration(r0)
            X.05Wf r0 = new X.05Wf
            r17 = r11
            r20 = r5
            r21 = r4
            r18 = r6
            r16 = r0
            r16.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r3, r0)
            r3.start()
        L96:
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r1 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r1
            r1.l = r15
            boolean r0 = r2.z1
            r1.r2(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La4:
            android.view.View r5 = r1.e
            goto L3f
        La7:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r7 = r0.o2()
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            android.view.View r8 = r0.k
            android.widget.ImageView r9 = r0.f
            com.bytedance.ies.dmt.ui.widget.DmtTextView r10 = r0.p2()
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            r0.getClass()
            boolean r0 = r0 instanceof X.C560700Ls9
            r12 = r0 ^ 1
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            r0.getClass()
            boolean r0 = r0 instanceof X.C560700Ls9
            r13 = r0 ^ 1
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2 r0 = (com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2) r0
            boolean r14 = r0.q2()
            r16 = 256(0x100, float:3.59E-43)
            X.C1407705We.LIZ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS73S0110000_2.invoke$1(kotlin.jvm.internal.ALambdaS73S0110000_2, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S0110000_2(Function2 function2, Function2<? super Boolean, ? super Throwable, Unit> function22, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function2;
        this.z1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0110000_2(boolean z, MediaChooseViewHolder2 mediaChooseViewHolder2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = mediaChooseViewHolder2;
    }
}
