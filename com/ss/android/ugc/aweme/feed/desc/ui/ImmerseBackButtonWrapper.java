package com.ss.android.ugc.aweme.feed.desc.ui;

import X.C1965907gE;
import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class ImmerseBackButtonWrapper implements OnShowHeightChangeListener {
    public ImageView a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void ps(float f, float f2, float f3) {
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void XH(boolean z) {
        OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
    }

    public final void LIZIZ(FragmentActivity fragmentActivity) {
        ViewGroup viewGroup;
        ImageView imageView;
        if (fragmentActivity == null) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentListPageFragment commentListPageFragmentLJLLL = CommentServiceImpl.LLLL().LJLLL(fragmentActivity);
        View view = null;
        if (commentListPageFragmentLJLLL != null) {
            view = commentListPageFragmentLJLLL.getView();
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.el4)) != null) {
            this.b = false;
            imageView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, imageView);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
    public final void onShowHeightChange(float f, float f2) {
        ImageView imageView = this.a;
        if (imageView != null && this.b) {
            imageView.setAlpha(f / f2);
            if (imageView.getAlpha() <= 0.01d) {
                ImageView imageView2 = this.a;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.a;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
        }
    }

    public static void LIZJ(CommentListState commentState, QContext qContext, Function0 mobFun) {
        Intrinsics.checkNotNullParameter(commentState, "commentState");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(mobFun, "mobFun");
        if (commentState.LJ == 100 && Intrinsics.areEqual(commentState.LJFF, "swipe_right") && C1965907gE.LIZIZ) {
            qContext.activity().finish();
            mobFun.invoke();
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity, QContext qContext, Function0<Unit> mobFun) {
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(mobFun, "mobFun");
        if (fragmentActivity == null) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentListPageFragment commentListPageFragmentLJLLL = CommentServiceImpl.LLLL().LJLLL(fragmentActivity);
        View view = null;
        if (commentListPageFragmentLJLLL != null) {
            view = commentListPageFragmentLJLLL.getView();
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(qContext, (QContext) mobFun, (Function0<Unit>) 157);
            if (C1965907gE.LIZ) {
                if (this.a == null) {
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    this.a = imageView;
                    imageView.setId(R.id.el4);
                    SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.ugc.aweme.feed.desc.ui.ImmerseBackButtonWrapper.init()");
                    ImageView imageView2 = this.a;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f081383);
                    }
                    ImageView imageView3 = this.a;
                    if (imageView3 != null) {
                        imageView3.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    }
                }
                ImageView imageView4 = this.a;
                if (imageView4 != null) {
                    ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + UIUtils.getStatusBarHeight(viewGroup.getContext());
                        marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        float f = 32;
                        marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(aLambdaS539S0200000_14, 2068));
                }
            }
            ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.el4);
            if (imageView5 != null) {
                this.b = true;
                imageView5.setVisibility(0);
                return;
            }
            ImageView imageView6 = this.a;
            if (imageView6 == null) {
                return;
            }
            viewGroup.addView(imageView6);
            this.b = true;
            imageView6.setVisibility(0);
        }
    }
}
