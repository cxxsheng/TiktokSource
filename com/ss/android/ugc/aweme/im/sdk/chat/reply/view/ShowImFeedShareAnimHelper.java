package com.ss.android.ugc.aweme.im.sdk.chat.reply.view;

import X.C1340330ksG;
import X.C1731290v2q;
import X.C1732790v5G;
import X.C1740710vI2;
import X.InterfaceC1732010v40;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.view.ShowImFeedShareAnimHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ShowImFeedShareAnimHelper {
    public static final Set<Integer> LJIILLIIL = SetsKt__SetsJVMKt.setOf(1002);
    public final View LIZ;
    public final ReplyInputManager LIZIZ;
    public final ReplyEditManager LIZJ;
    public final LinearLayout LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final View LJI;
    public final TextView LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public boolean LJIIJ;
    public Runnable LJIIJJI;
    public Animator LJIIL;
    public Runnable LJIILIIL;
    public final Lazy LJIILJJIL;
    public boolean LJIILL;

    public final void LJFF() {
        ImageView imageView;
        View view = this.LJ;
        if (view != null) {
            view.setBackgroundResource(R.drawable.im_bg_aweme_replay_edit);
        }
        View view2 = this.LJ;
        if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kz9)) != null) {
            imageView.setImageResource(R.drawable.im_ic_feed_share_detail_noonline);
        }
        TextView textView = this.LJII;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f0604a8));
        }
    }

    public final void LJI() {
        ImageView imageView;
        View view = this.LJ;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f080e1d);
        }
        View view2 = this.LJ;
        if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kz9)) != null) {
            imageView.setImageResource(R.drawable.im_ic_feed_share_detail_online);
        }
        TextView textView = this.LJII;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f061121));
        }
    }

    public final boolean LIZ() {
        int iIntValue;
        AnchorInfo anchorInfo;
        Integer type;
        Set<Integer> set = LJIILLIIL;
        Aweme awemeLIZ = C1340330ksG.LIZ(this.LIZIZ.LJIIIIZZ());
        String strLIZ = null;
        if ((awemeLIZ instanceof Aweme) && awemeLIZ != null && (anchorInfo = awemeLIZ.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = -1;
        }
        if (!set.contains(Integer.valueOf(iIntValue))) {
            Message messageLJIIL = this.LIZIZ.LJIIL();
            if (messageLJIIL != null) {
                strLIZ = C1731290v2q.LIZ(C1740710vI2.LIZJ(), messageLJIIL, null);
            }
            if (!IMExtensionsKt.isNonNullOrEmpty(strLIZ)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean LIZLLL() {
        String eventType;
        String tabName;
        FeedParam feedParamLIZIZ;
        FeedParam feedParamLIZIZ2;
        InterfaceC1732010v40 interfaceC1732010v40 = this.LIZIZ.e;
        if (interfaceC1732010v40 != null && (feedParamLIZIZ2 = interfaceC1732010v40.LIZIZ()) != null) {
            eventType = feedParamLIZIZ2.getEventType();
        } else {
            eventType = null;
        }
        InterfaceC1732010v40 interfaceC1732010v402 = this.LIZIZ.e;
        if (interfaceC1732010v402 != null && (feedParamLIZIZ = interfaceC1732010v402.LIZIZ()) != null) {
            tabName = feedParamLIZIZ.getTabName();
        } else {
            tabName = null;
        }
        if (JxVideoHolderLeftAdapterExp.LIZ(12, eventType, tabName, null)) {
            return false;
        }
        Aweme awemeLIZ = C1340330ksG.LIZ(this.LIZIZ.LJIIIIZZ());
        if (awemeLIZ != null && awemeLIZ.getAwemeType() != 0 && awemeLIZ.getAwemeType() == 155) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        View view;
        this.LJIIJ = true;
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJIIJJI);
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJIILIIL);
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, null);
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, null);
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, null);
        Animator animator = this.LJIIL;
        if (animator != null) {
            animator.cancel();
        }
        if (this.LJIILL && !LIZ()) {
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Aweme awemeLIZ = C1340330ksG.LIZ(this.LIZIZ.LJIIIIZZ());
            if (!(awemeLIZ instanceof Aweme)) {
                awemeLIZ = null;
            }
            c1732790v5G.getClass();
            if (C1732790v5G.LIZ(awemeLIZ) == 0 && (view = this.LJ) != null) {
                view.getVisibility();
            }
        }
        Runnable runnable = new Runnable() { // from class: X.0v4R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final int i;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                final ShowImFeedShareAnimHelper showImFeedShareAnimHelper = this.a;
                ValueAnimator valueAnimatorOfFloat = null;
                ViewGroup.LayoutParams layoutParams = null;
                valueAnimatorOfFloat = null;
                if (!showImFeedShareAnimHelper.LIZ()) {
                    C1732790v5G c1732790v5G2 = C1732790v5G.LIZ;
                    Aweme awemeLIZ2 = C1340330ksG.LIZ(showImFeedShareAnimHelper.LIZIZ.LJIIIIZZ());
                    if (!(awemeLIZ2 instanceof Aweme)) {
                        awemeLIZ2 = null;
                    }
                    c1732790v5G2.getClass();
                    C1732790v5G.LIZ(awemeLIZ2);
                }
                View view2 = showImFeedShareAnimHelper.LJ;
                if (view2 != null && view2.getVisibility() == 0) {
                    LinearLayout linearLayout = showImFeedShareAnimHelper.LIZLLL;
                    if (linearLayout != null) {
                        layoutParams = linearLayout.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i = marginLayoutParams.width;
                    } else {
                        i = 0;
                    }
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.setInterpolator((InterpolatorC827910WTa) showImFeedShareAnimHelper.LJIILJJIL.getValue());
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0100000_34(showImFeedShareAnimHelper, i, 11));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter(i) { // from class: X.0v4S
                        public DelegateAnimatorListener _d_p;

                        public final void LIZ() {
                            this.a.LIZJ(8);
                            this.a.getClass();
                            if (!this.a.LIZIZ.LJIILL()) {
                                this.a.LIZIZ(0);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.LJII(0.0f);
                            LIZ();
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            LIZ();
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            ImageView imageView;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            View view3 = this.a.LJ;
                            if (view3 != null) {
                                view3.setAlpha(1.0f);
                            }
                            this.a.LIZJ(0);
                            this.a.getClass();
                            LinearLayout linearLayout2 = this.a.LIZLLL;
                            if (linearLayout2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.iaf)) != null) {
                                imageView.setVisibility(0);
                            }
                            ShowImFeedShareAnimHelper showImFeedShareAnimHelper2 = this.a;
                            if (showImFeedShareAnimHelper2.LJIIJ) {
                                showImFeedShareAnimHelper2.LIZIZ(0);
                                LinearLayout linearLayout3 = this.a.LIZLLL;
                                if (linearLayout3 != null) {
                                    linearLayout3.setAlpha(1.0f);
                                }
                            }
                        }
                    });
                    valueAnimatorOfFloat.start();
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                }
                showImFeedShareAnimHelper.LJIILL = false;
                showImFeedShareAnimHelper.LJIIL = valueAnimatorOfFloat;
            }
        };
        this.LJIIJJI = runnable;
        TimonTransmit.android_view_View_post(this.LIZ, runnable);
    }

    public final void LIZJ(int i) {
        if (LIZLLL()) {
            View view = this.LJ;
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            return;
        }
        View view2 = this.LJ;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void LIZIZ(int i) {
        ReplyEditManager replyEditManager = this.LIZJ;
        boolean z = false;
        if (replyEditManager.h) {
            ShowImCameraAnimHelper showImCameraAnimHelperLIZLLL = replyEditManager.LIZLLL();
            if (showImCameraAnimHelperLIZLLL != null && showImCameraAnimHelperLIZLLL.LJ()) {
                z = true;
            }
            z = !z;
        }
        LinearLayout linearLayout = this.LIZLLL;
        if (linearLayout != null) {
            if (i == 0 && !z) {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }

    public final void LJII(float f) {
        int i;
        float f2 = 1.0f - f;
        View view = this.LJ;
        if (view != null) {
            view.setAlpha(f);
        }
        if (LIZLLL()) {
            i = this.LJIIIZ;
        } else {
            i = 0;
        }
        UIUtils.updateLayoutMargin(this.LJFF, -3, -3, ((int) (i * f)) + this.LJIIIIZZ, -3);
        LinearLayout linearLayout = this.LIZLLL;
        if (linearLayout != null) {
            linearLayout.setAlpha(f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ShowImFeedShareAnimHelper(android.view.View r9, com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager r10, com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager r11) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.reply.view.ShowImFeedShareAnimHelper.<init>(android.view.View, com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager, com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager):void");
    }
}
