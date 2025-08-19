package com.ss.android.ugc.aweme.base.ui.anchor.tools;

import X.C1340460ksT;
import X.C1340480ksV;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ToolsDoubleLineAnchor extends BaseFeedsAnchor {
    public C1340480ksV A;
    public String x;
    public int y;
    public boolean z;

    public boolean LJJI() {
        throw null;
    }

    public C1340460ksT LJJIFFI() {
        throw null;
    }

    public void LJJIII(String str, boolean z) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public void LJ() {
        AnchorInfo anchorInfo;
        super.LJ();
        if (this.z) {
            this.z = false;
            LJJIII("waiting animate leave", false);
        }
        this.x = "";
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setText("");
        }
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        String title = null;
        this.A = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageUnSelected, anchor title:");
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public void LIZLLL() {
        AnchorInfo anchorInfo;
        Video video;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.LIZLLL();
        String title = null;
        if (!LJJI()) {
            String strLJJII = LJJII(this.l);
            if (StringExtKt.isNotNullOrEmpty(strLJJII) && strLJJII != null) {
                this.x = strLJJII;
                DmtTextView dmtTextView = this.h;
                if (dmtTextView != null) {
                    dmtTextView.setText(strLJJII);
                }
            }
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                layoutParams = dmtTextView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                DmtTextView dmtTextView3 = this.h;
                if (dmtTextView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, marginLayoutParams);
                }
            }
            DmtTextView dmtTextView4 = this.h;
            if (dmtTextView4 != null) {
                dmtTextView4.setEllipsize(TextUtils.TruncateAt.END);
                dmtTextView4.setMaxLines(1);
            }
        }
        if (!LJJI() && this.x.length() != 0) {
            if (!(!LJJIFFI().LIZIZ())) {
                DmtTextView dmtTextView5 = this.h;
                if (dmtTextView5 != null) {
                    dmtTextView5.setVisibility(0);
                }
                LJJIII("direct show without animate", true);
            } else if (this.y >= 0) {
                this.z = true;
                Aweme aweme = this.l;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    int duration = video.getDuration();
                    int iMin = Math.min(duration, this.y);
                    LJIL().setHeartBeat(500L);
                    registerTask(duration, new Runnable() { // from class: X.0O89
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate;
                            ViewPropertyAnimator viewPropertyAnimatorAlpha;
                            final ToolsDoubleLineAnchor toolsDoubleLineAnchor = this.a;
                            toolsDoubleLineAnchor.getClass();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 17.0f);
                            valueAnimatorOfFloat.setDuration(350L);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(toolsDoubleLineAnchor, 39));
                            Intrinsics.checkNotNull(valueAnimatorOfFloat);
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0O8A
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
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    ToolsDoubleLineAnchor toolsDoubleLineAnchor2 = toolsDoubleLineAnchor;
                                    toolsDoubleLineAnchor2.z = false;
                                    toolsDoubleLineAnchor2.LJJIII("animate finish show", true);
                                }
                            });
                            valueAnimatorOfFloat.start();
                            DmtTextView dmtTextView6 = toolsDoubleLineAnchor.h;
                            if (dmtTextView6 != null) {
                                dmtTextView6.setAlpha(0.0f);
                            }
                            DmtTextView dmtTextView7 = toolsDoubleLineAnchor.h;
                            if (dmtTextView7 != null && (viewPropertyAnimatorAnimate = dmtTextView7.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null) {
                                viewPropertyAnimatorAlpha.setStartDelay(150L);
                                viewPropertyAnimatorAlpha.setDuration(200L);
                                viewPropertyAnimatorAlpha.start();
                            }
                        }
                    }, Integer.valueOf(iMin), Boolean.FALSE);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageSelected, line2Text:");
        sb.append(this.x);
        sb.append(", anchor title:");
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolsDoubleLineAnchor(ViewGroup parent) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = "";
        new C1340460ksT(false, true, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0176 A[PHI: r1
      0x0176: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v11 java.lang.String) binds: [B:42:0x00de, B:52:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJII(com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor.LJJII(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        AnchorInfo anchorInfo;
        super.LJIILLIIL(jSONObject, aweme);
        this.x = "";
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setText("");
        }
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        String title = null;
        this.A = null;
        this.y = LJJIFFI().LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind , line2Text:");
        sb.append(this.x);
        sb.append(",title:");
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
    }
}
