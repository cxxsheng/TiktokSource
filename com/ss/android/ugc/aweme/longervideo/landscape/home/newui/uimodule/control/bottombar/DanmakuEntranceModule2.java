package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C1693080u3D;
import X.C1693090u3E;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class DanmakuEntranceModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DanmakuEntranceModule2";
    }

    public DanmakuEntranceModule2() {
        super(R.id.p6t);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (LandscapeLayoutUIOpt.LJ()) {
            final Fragment fragment = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment);
            return new ODanmakuEntrancePresenter2(fragment) { // from class: X.08nK
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2
                public final void LLLIILIL(final boolean z) {
                    final TextView textView = (TextView) getQuery().find(R.id.fm__res_0x7f0a28c9).view();
                    final View view = getQuery().find(R.id.awm).view();
                    ViewExtensionsKt.LJIIJJI(view, true);
                    if (TextUtils.isEmpty(textView.getText())) {
                        return;
                    }
                    final int width = getView().getWidth();
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.element = 30.599998f;
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.element = 7.6499996f;
                    final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    floatRef3.element = 0.75f;
                    final Ref.FloatRef floatRef4 = new Ref.FloatRef();
                    final Ref.IntRef intRef = new Ref.IntRef();
                    if (z) {
                        floatRef.element = 7.6499996f;
                        floatRef2.element = 30.599998f;
                        floatRef3.element = 0.0f;
                        floatRef4.element = 0.75f;
                        intRef.element = width - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08nL
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            float fRoundToInt;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float fFloatValue = ((Float) animatedValue).floatValue();
                            float f = floatRef.element;
                            int i = (int) (f + ((floatRef2.element - f) * fFloatValue));
                            float f2 = floatRef3.element;
                            float f3 = f2 + ((floatRef4.element - f2) * fFloatValue);
                            int iRed = Color.red(-1);
                            int iGreen = Color.green(-1);
                            int iBlue = Color.blue(-1);
                            GradientDrawable gradientDrawable = this.A;
                            if (gradientDrawable != null) {
                                gradientDrawable.setColor(Color.argb(i, iRed, iGreen, iBlue));
                            }
                            textView.setAlpha(f3);
                            if (z) {
                                fRoundToInt = (1.0f - fFloatValue) * (width - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            } else {
                                fRoundToInt = (width - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * fFloatValue;
                            }
                            getView().setPadding(0, 0, (int) fRoundToInt, 0);
                        }
                    });
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08nM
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
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            if (!z) {
                                ViewExtensionsKt.LJIIJJI(view, false);
                                View view2 = getView();
                                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                                layoutParams.width = -2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                                getView().setPadding(0, 0, 0, 0);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            if (z) {
                                ViewExtensionsKt.LJIIJJI(view, true);
                                View view2 = getView();
                                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                                layoutParams.width = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                                getView().setPadding(0, 0, intRef.element, 0);
                            }
                        }
                    });
                    valueAnimatorOfFloat.start();
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2
                public final void LLLILZ(boolean z) {
                    boolean z2 = this.y;
                    this.y = false;
                    if (this.z == z) {
                        return;
                    }
                    this.z = z ? 1 : 0;
                    int iRed = Color.red(-1);
                    int iGreen = Color.green(-1);
                    int iBlue = Color.blue(-1);
                    if (z2) {
                        LLLIILIL(z);
                    } else {
                        View view = getView();
                        if (z) {
                            View view2 = getQuery().find(R.id.awm).view();
                            View view3 = getQuery().find(R.id.fm__res_0x7f0a28c9).view();
                            ViewExtensionsKt.LJIIJJI(view2, true);
                            view3.setAlpha(0.75f);
                            getQuery().find(R.id.awm).visible();
                            GradientDrawable gradientDrawable = this.A;
                            if (gradientDrawable != null) {
                                gradientDrawable.setColor(Color.argb(30, iRed, iGreen, iBlue));
                            }
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            layoutParams.width = -1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        } else {
                            getQuery().find(R.id.awm).gone();
                            GradientDrawable gradientDrawable2 = this.A;
                            if (gradientDrawable2 != null) {
                                gradientDrawable2.setColor(Color.argb(7, iRed, iGreen, iBlue));
                            }
                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                            layoutParams2.width = -2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                        }
                    }
                    if (z) {
                        Query queryFind = getQuery().find(R.id.fnb);
                        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                        queryFind.image(iDanmakuServiceLIZ.o0(true));
                        View view4 = getQuery().find(R.id.fnb).view();
                        AhaUtil.Companion.getClass();
                        C0HHR.LIZ(view4, C817760Vvn.LJFF(R.string.__res_0x7f115522));
                        return;
                    }
                    Query queryFind2 = getQuery().find(R.id.fnb);
                    IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                    queryFind2.image(iDanmakuServiceLIZ2.o0(false));
                    View view5 = getQuery().find(R.id.fnb).view();
                    AhaUtil.Companion.getClass();
                    C0HHR.LIZ(view5, C817760Vvn.LJFF(R.string.__res_0x7f115523));
                }
            };
        }
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        return new ODanmakuEntrancePresenter2(fragment2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeEnterParams enterParams;
        boolean z = qModel instanceof LandscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (z) {
            landscapeFeedItem2 = (LandscapeFeedItem) qModel;
        }
        if (landscapeFeedItem2 == null) {
            return 8;
        }
        if (z && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (enterParams = landscapeFeedItem.getEnterParams()) != null && enterParams.e) {
            return 8;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (!iDanmakuServiceLIZ.v0(landscapeFeedItem2.getAweme())) {
            return 8;
        }
        if (C1693080u3D.LJIIJ(landscapeFeedItem2.getAweme()) && !C1693090u3E.LIZLLL(landscapeFeedItem2.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (LandscapeLayoutUIOpt.LJ()) {
            i = R.layout.__res_0x7f0d22ef;
        } else {
            i = R.layout.__res_0x7f0d22ee;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
