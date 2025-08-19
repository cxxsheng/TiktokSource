package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import X.C1A9W;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class LiveStatusCellUI extends AbsCellUI<LiveStatusState> {
    public DuxTextView normalLiveTv;
    public DuxTextView paidLiveTv;
    public View textDivider;
    public LinearLayout topLiveLabelLayout;
    public LottieAnimationView topLottieView;
    public DuxTextView tvGroupVisible;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._0za_res_0x7f0aaf76;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LottieAnimationView lottieAnimationView = this.topLottieView;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
            lottieAnimationView = null;
        }
        lottieAnimationView.clearAnimation();
    }

    private final void startTopLottie() {
        LinearLayout linearLayout = this.topLiveLabelLayout;
        LottieAnimationView lottieAnimationView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLiveLabelLayout");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(R.drawable.im_share_live_top_run_bg_gray);
        LottieAnimationView lottieAnimationView2 = this.topLottieView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.setBackgroundResource(R.drawable.im_share_live_top_lottie_run_bg);
        LottieAnimationView lottieAnimationView3 = this.topLottieView;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
        } else {
            lottieAnimationView = lottieAnimationView3;
        }
        TimonTransmit.android_view_View_post(lottieAnimationView, new Runnable() { // from class: X.1Cu5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LottieAnimationView lottieAnimationView4 = this.a.topLottieView;
                if (lottieAnimationView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
                    lottieAnimationView4 = null;
                }
                lottieAnimationView4.playAnimation();
            }
        });
    }

    private final void stopTopLottie() {
        LottieAnimationView lottieAnimationView = this.topLottieView;
        LinearLayout linearLayout = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
            lottieAnimationView = null;
        }
        lottieAnimationView.pauseAnimation();
        LottieAnimationView lottieAnimationView2 = this.topLottieView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.setBackground(null);
        LottieAnimationView lottieAnimationView3 = this.topLottieView;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
            lottieAnimationView3 = null;
        }
        lottieAnimationView3.setImageDrawable(ContextCompat.getDrawable(getMMyView().getContext(), R.drawable.im_share_live_un_live_icon));
        LinearLayout linearLayout2 = this.topLiveLabelLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLiveLabelLayout");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundResource(R.drawable.im_share_live_top_run_bg_gray);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pue);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.topLiveLabelLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._0zb_res_0x7f0aaf77);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.topLottieView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._01v_res_0x7f0aafdb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.normalLiveTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k_w_res_0x7f0a4ccd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.paidLiveTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._0bf_res_0x7f0aab9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.textDivider = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._2d0_res_0x7f0ab8a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.tvGroupVisible = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16cb, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LiveStatusState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LiveStatusState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int i2 = C1A9W.LIZ[state.getLiveStatus().ordinal()];
        DuxTextView duxTextView = null;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        LottieAnimationView lottieAnimationView = this.topLottieView;
                        if (lottieAnimationView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topLottieView");
                            lottieAnimationView = null;
                        }
                        lottieAnimationView.clearAnimation();
                        DuxTextView duxTextView2 = this.paidLiveTv;
                        if (duxTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paidLiveTv");
                            duxTextView2 = null;
                        }
                        ViewExtensionKt.LJI(duxTextView2);
                        LinearLayout linearLayout = this.topLiveLabelLayout;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topLiveLabelLayout");
                            linearLayout = null;
                        }
                        ViewExtensionKt.LJFF(linearLayout);
                        View view = this.textDivider;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textDivider");
                            view = null;
                        }
                        ViewExtensionKt.LJFF(view);
                        DuxTextView duxTextView3 = this.tvGroupVisible;
                        if (duxTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvGroupVisible");
                            duxTextView3 = null;
                        }
                        ViewExtensionKt.LJFF(duxTextView3);
                        DuxTextView duxTextView4 = this.paidLiveTv;
                        if (duxTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paidLiveTv");
                        } else {
                            duxTextView = duxTextView4;
                        }
                        duxTextView.setText(state.getPaidLiveText());
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                DuxTextView duxTextView5 = this.paidLiveTv;
                if (duxTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paidLiveTv");
                    duxTextView5 = null;
                }
                ViewExtensionKt.LJFF(duxTextView5);
                LinearLayout linearLayout2 = this.topLiveLabelLayout;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topLiveLabelLayout");
                    linearLayout2 = null;
                }
                ViewExtensionKt.LJI(linearLayout2);
                DuxTextView duxTextView6 = this.normalLiveTv;
                if (duxTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("normalLiveTv");
                    duxTextView6 = null;
                }
                duxTextView6.setText(state.getNormalLiveText());
                DuxTextView duxTextView7 = this.normalLiveTv;
                if (duxTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("normalLiveTv");
                    duxTextView7 = null;
                }
                IMViewExtKt.LIZJ(duxTextView7, 0);
                View view2 = this.textDivider;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textDivider");
                    view2 = null;
                }
                ViewExtensionKt.LJFF(view2);
                DuxTextView duxTextView8 = this.tvGroupVisible;
                if (duxTextView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvGroupVisible");
                } else {
                    duxTextView = duxTextView8;
                }
                ViewExtensionKt.LJFF(duxTextView);
                stopTopLottie();
                return;
            }
            DuxTextView duxTextView9 = this.paidLiveTv;
            if (duxTextView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paidLiveTv");
                duxTextView9 = null;
            }
            ViewExtensionKt.LJFF(duxTextView9);
            LinearLayout linearLayout3 = this.topLiveLabelLayout;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLiveLabelLayout");
                linearLayout3 = null;
            }
            ViewExtensionKt.LJI(linearLayout3);
            DuxTextView duxTextView10 = this.normalLiveTv;
            if (duxTextView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalLiveTv");
                duxTextView10 = null;
            }
            duxTextView10.setText(state.getNormalLiveText());
            DuxTextView duxTextView11 = this.normalLiveTv;
            if (duxTextView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalLiveTv");
                duxTextView11 = null;
            }
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IMViewExtKt.LIZJ(duxTextView11, ZoomUtils.LJI(context, 4));
            View view3 = this.textDivider;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textDivider");
                view3 = null;
            }
            ViewExtensionKt.LJFF(view3);
            DuxTextView duxTextView12 = this.tvGroupVisible;
            if (duxTextView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGroupVisible");
            } else {
                duxTextView = duxTextView12;
            }
            ViewExtensionKt.LJFF(duxTextView);
            startTopLottie();
            return;
        }
        DuxTextView duxTextView13 = this.paidLiveTv;
        if (duxTextView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paidLiveTv");
            duxTextView13 = null;
        }
        ViewExtensionKt.LJFF(duxTextView13);
        LinearLayout linearLayout4 = this.topLiveLabelLayout;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLiveLabelLayout");
            linearLayout4 = null;
        }
        ViewExtensionKt.LJI(linearLayout4);
        DuxTextView duxTextView14 = this.normalLiveTv;
        if (duxTextView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalLiveTv");
            duxTextView14 = null;
        }
        duxTextView14.setText(state.getNormalLiveText());
        DuxTextView duxTextView15 = this.normalLiveTv;
        if (duxTextView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalLiveTv");
            duxTextView15 = null;
        }
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        IMViewExtKt.LIZJ(duxTextView15, ZoomUtils.LJI(context2, 4));
        View view4 = this.textDivider;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textDivider");
            view4 = null;
        }
        ViewExtensionKt.LJI(view4);
        DuxTextView duxTextView16 = this.tvGroupVisible;
        if (duxTextView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGroupVisible");
        } else {
            duxTextView = duxTextView16;
        }
        ViewExtensionKt.LJI(duxTextView);
        startTopLottie();
    }
}
