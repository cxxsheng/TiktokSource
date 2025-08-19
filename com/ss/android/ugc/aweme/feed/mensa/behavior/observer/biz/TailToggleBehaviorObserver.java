package com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz;

import X.C0G0D;
import X.C1241470iIo;
import X.C19RT;
import X.C19SI;
import X.C19SK;
import X.C19TB;
import android.text.Layout;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MarginLayoutParamsCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TailToggleBehaviorObserver;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS68S0001000_19;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class TailToggleBehaviorObserver extends C19TB {
    public static final TailToggleBehaviorObserver LIZ = new TailToggleBehaviorObserver();

    @Override // X.C19TB
    public final void LJIIJ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIIJJI(mContext);
    }

    @Override // X.C19TB
    public final void LJI(MensaContext mContext) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        TextView textView = C19RT.LJFF(mContext).LIZJ;
        if (textView == null || (viewGroup = C19RT.LJFF(mContext).LJIIJ) == null) {
            return;
        }
        LJIILJJIL(textView, viewGroup, true, mContext, false);
    }

    @Override // X.C19TB
    public final void LJII(MensaContext mContext) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        TextView textView = C19RT.LJFF(mContext).LIZJ;
        if (textView == null || (viewGroup = C19RT.LJFF(mContext).LJIIJ) == null) {
            return;
        }
        LJIILJJIL(textView, viewGroup, true, mContext, true);
    }

    @Override // X.C19TB
    public final void LIZLLL(final MensaContext mContext) {
        final TextView textView;
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView == null || (textView = C19RT.LJFF(mContext).LIZJ) == null || (viewGroup = C19RT.LJFF(mContext).LJIIJ) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19Sl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TailToggleBehaviorObserver tailToggleBehaviorObserver = TailToggleBehaviorObserver.LIZ;
                TextView textView2 = textView;
                ViewGroup viewGroup2 = viewGroup;
                MensaContext mensaContext = mContext;
                tailToggleBehaviorObserver.getClass();
                TailToggleBehaviorObserver.LJIILJJIL(textView2, viewGroup2, false, mensaContext, false);
            }
        });
    }

    @Override // X.C19TB
    public final void LJFF(final MensaContext mContext) {
        final TextView textView;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView == null || (textView = C19RT.LJFF(mContext).LIZJ) == null) {
            return;
        }
        try {
            TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19SZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TailToggleBehaviorObserver.LIZ.LJIILL(textView, mContext);
                    ViewGroup viewGroup = C19RT.LJFF(mContext).LIZLLL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.beh.ob.biz.tai1", "oasunb", "java/lang/Exception", ProfileManager.VERSION);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Sa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TailToggleBehaviorObserver.LIZ.LJIILL(textView, mContext);
                    ViewGroup viewGroup = C19RT.LJFF(mContext).LIZLLL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021c A[PHI: r10
      0x021c: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v4 java.lang.String) binds: [B:102:0x01a4, B:109:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C19TB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(final com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r14) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TailToggleBehaviorObserver.LJIIJJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext):void");
    }

    public final void LJIILL(TextView textView, MensaContext mensaContext) {
        if (!mensaContext.getMParams().LJIJJLI) {
            return;
        }
        CharSequence charSequence = mensaContext.getMParams().LJJIIZ;
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        if (mensaContext.getMParams().LJJJLZIJ) {
            textView.setPadding(0, 0, 0, 0);
        }
    }

    public static void LJIILJJIL(TextView textView, final ViewGroup viewGroup, boolean z, MensaContext mensaContext, boolean z2) {
        boolean z3;
        int lineCount;
        FrameLayout.LayoutParams layoutParams;
        int iRoundToInt;
        int iRoundToInt2;
        int marginStart;
        String strLJ = C19RT.LJ(mensaContext);
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ == null) {
            return;
        }
        if (!FeedEnterDetailPageCoverAllExperiment.LIZJ(awemeLIZIZ, strLJ) && !C19SK.LIZ(awemeLIZIZ, strLJ) && !DppAIPanelExp.LIZ(awemeLIZIZ, strLJ)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!mensaContext.getMParams().LJIJJLI && !z3) {
            return;
        }
        if (z) {
            FeedLongDescAnimator.LIZJ(FeedLongDescAnimator.INSTANCE, viewGroup, new ALambdaS875S0100000_44(viewGroup, 315));
        } else {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0UZF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setVisibility(0);
                }
            });
        }
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mensaContext).LIZ;
        if (scrollMentionTextView == null) {
            C1241470iIo.LIZIZ(mensaContext, "adjustTogglePositionIfNeeded but descView is null", false);
            return;
        }
        int iLIZLLL = C19SI.LIZLLL(mensaContext);
        ALambdaS68S0001000_19 aLambdaS68S0001000_19 = new ALambdaS68S0001000_19(iLIZLLL, 2);
        Layout layoutLJ = C19SI.LJ(mensaContext, "adjustTogglePositionIfNeeded", scrollMentionTextView, scrollMentionTextView.getText());
        CharSequence text = scrollMentionTextView.getText();
        if (((text == null || text.length() == 0) && !z3) || (lineCount = layoutLJ.getLineCount() - 1) < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        Integer numValueOf = null;
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setMarginStart(0);
            layoutParams.gravity = 8388693;
            MensaCommonHelper mensaCommonHelper = MensaCommonHelper.LIZ;
            MensaParams mParams = mensaContext.getMParams();
            CharSequence text2 = textView.getText();
            mensaCommonHelper.getClass();
            int iLIZLLL2 = MensaCommonHelper.LIZLLL(mParams, false, text2);
            ViewGroup viewGroup2 = C19RT.LJFF(mensaContext).LIZIZ;
            if (viewGroup2 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams3);
                } else {
                    marginStart = 0;
                }
                numValueOf = Integer.valueOf(marginStart);
            }
            int iLJI = C0G0D.LJI(numValueOf);
            if (!z2) {
                if (mensaContext.getMParams().LJIIIIZZ() && layoutLJ.getLineCount() <= mensaContext.getMParams().LIZJ()) {
                    float fLIZIZ = FeedDescExternalKt.LIZIZ(layoutLJ, lineCount, aLambdaS68S0001000_19);
                    int iLJFF = FeedDescExternalKt.LJFF(iLIZLLL - fLIZIZ);
                    int iLJI2 = MensaCommonHelper.LJI(mensaContext, scrollMentionTextView, false);
                    CharSequence text3 = scrollMentionTextView.getText();
                    if (text3 != null && text3.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                        layoutParams.gravity = 8388691;
                    } else if (iLJFF >= iLJI2 && (iRoundToInt2 = MathKt__MathJVMKt.roundToInt(fLIZIZ) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) > 0) {
                        MensaCommonHelper.LJIIJJI(scrollMentionTextView, layoutParams, iRoundToInt2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    return;
                }
                if (mensaContext.getMParams().LJ() && layoutLJ.getLineCount() <= mensaContext.getMParams().LIZJ()) {
                    float fLIZIZ2 = FeedDescExternalKt.LIZIZ(layoutLJ, lineCount, aLambdaS68S0001000_19);
                    int iLJFF2 = FeedDescExternalKt.LJFF(iLIZLLL - fLIZIZ2);
                    CharSequence text4 = scrollMentionTextView.getText();
                    if (text4 != null && text4.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                        MensaCommonHelper.LJIIJJI(scrollMentionTextView, layoutParams, 0);
                    } else if (iLJFF2 >= iLIZLLL2) {
                        MensaCommonHelper.LJIIJJI(scrollMentionTextView, layoutParams, MathKt__MathJVMKt.roundToInt(fLIZIZ2) + iLJI);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    return;
                }
            }
            CharSequence text5 = scrollMentionTextView.getText();
            if (text5 != null && text5.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                return;
            }
            if (z2 && mensaContext.getMParams().LJIIZILJ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                return;
            }
            float fLIZIZ3 = FeedDescExternalKt.LIZIZ(layoutLJ, lineCount, aLambdaS68S0001000_19);
            if (FeedDescExternalKt.LJFF(iLIZLLL - fLIZIZ3) > iLIZLLL2 && (iRoundToInt = MathKt__MathJVMKt.roundToInt(fLIZIZ3) + iLJI) > 0) {
                MensaCommonHelper.LJIIJJI(scrollMentionTextView, layoutParams, iRoundToInt);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }
}
