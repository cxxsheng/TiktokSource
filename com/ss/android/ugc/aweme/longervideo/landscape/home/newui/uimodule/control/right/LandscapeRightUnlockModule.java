package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.right;

import X.C817760Vvn;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LandscapeRightUnlockModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeRightUnlockModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    public LandscapeRightUnlockModule() {
        super(R.id._0ym_res_0x7f0aaf58, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeFragmentBasePresenter(fragment) { // from class: X.08nO
            public DuxImageView u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
                if (landscapeFeedItemLLFZ == null) {
                    return;
                }
                DuxImageView duxImageView = (DuxImageView) view;
                this.u = duxImageView;
                DuxImageView duxImageView2 = null;
                if (duxImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lockButton");
                    duxImageView = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(this, landscapeFeedItemLLFZ, 225));
                ViewOnTouchListenerC2265208nP viewOnTouchListenerC2265208nP = new View.OnTouchListener() { // from class: X.08nP
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (motionEvent.getActionMasked() == 0) {
                            Intrinsics.checkNotNull(view2);
                            C2307808uH.LIZIZ(view2);
                        }
                        return false;
                    }
                };
                DuxImageView duxImageView3 = this.u;
                if (duxImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lockButton");
                } else {
                    duxImageView2 = duxImageView3;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxImageView2, viewOnTouchListenerC2265208nP);
                LLJZIJLIL().H0.observe(getQContext().lifecycleOwner(), new C03LW(new ALambdaS477S0200000_4(landscapeFeedItemLLFZ, this, 63)));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Drawable drawableMutate;
        Drawable drawable;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableMutate2 = null;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16));
        duxImageView.setBackgroundResource(R.drawable.__res_0x7f084478);
        if (LandscapeLayoutUIOpt.LJ()) {
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084478);
            if (drawable2 != null) {
                drawableMutate = drawable2.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) drawableMutate) != null) {
                drawable = layerDrawable.getDrawable(0);
            } else {
                drawable = null;
            }
            if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
                gradientDrawable.setStroke(0, 0);
            }
            duxImageView.setBackground(drawable2);
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        duxImageView.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082f7b);
        if (drawable3 != null) {
            DrawableCompat.wrap(drawable3);
            drawableMutate2 = drawable3.mutate();
            DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        }
        duxImageView.setImageDrawable(drawableMutate2);
        AhaUtil.Companion.getClass();
        duxImageView.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f11555f));
        return duxImageView;
    }
}
