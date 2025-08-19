package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager;

import X.AbstractC1060430dao;
import X.AbstractC1060450daq;
import X.C1049320dIt;
import X.C1054680dRX;
import X.C1055690dTA;
import X.C1065250dia;
import X.C1072340du1;
import Y.ACListenerS42S0100000_4;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes18.dex */
public class BelowPublishBtnManager extends AbstractC1060430dao {
    public static final int LJFF = DuxUnitExtensionKt.dp2px(1);
    public ViewGroup LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BelowPublishBtnManager(final C1055690dTA inputContext) {
        new AbstractC1060450daq(inputContext) { // from class: X.0dao
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inputContext);
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
            }

            @Override // X.AbstractC1060450daq
            public final void LIZIZ(boolean z) {
                String publishBtnText;
                ViewGroup viewGroup;
                TextView textView;
                InputFunctionConfig inputFunctionConfig = this.LIZ.A;
                if (inputFunctionConfig == null || (publishBtnText = inputFunctionConfig.getPublishBtnText()) == null) {
                    publishBtnText = "";
                }
                if (publishBtnText.length() > 0 && (textView = this.LIZIZ) != null) {
                    textView.setText(publishBtnText);
                }
                if (z) {
                    TextView textView2 = this.LIZIZ;
                    if ((textView2 != null && textView2.getVisibility() == 0) || ((viewGroup = this.LIZJ) != null && viewGroup.getVisibility() == 0)) {
                        C1055690dTA c1055690dTA = this.LIZ;
                        C1054680dRX.LJFF(c1055690dTA.d, c1055690dTA.q);
                    }
                }
            }
        };
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
    }

    public TextView LIZLLL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.eb0);
    }

    public ViewGroup LJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebw);
    }

    @Override // X.AbstractC1060450daq
    public final void LIZJ(boolean z, boolean z2) {
        LifecycleCoroutineScope lifecycleScope;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (!this.LIZ.LJIIIZ()) {
            ViewGroup viewGroup = this.LJ;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = C1049320dIt.LIZ(false);
                }
            } else {
                marginLayoutParams = null;
            }
            ViewGroup viewGroup2 = this.LJ;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
            }
        }
        TextView textView = this.LIZIZ;
        if (textView != null) {
            textView.setEnabled(z);
        }
        ViewGroup viewGroup3 = this.LIZJ;
        if (viewGroup3 != null) {
            viewGroup3.setEnabled(z);
        }
        ViewGroup viewGroup4 = this.LIZJ;
        if ((viewGroup4 != null && viewGroup4.getVisibility() == 0) || z) {
            ViewGroup viewGroup5 = this.LIZJ;
            if ((viewGroup5 == null || viewGroup5.getVisibility() != 0) && z) {
                ViewGroup viewGroup6 = this.LIZJ;
                if (viewGroup6 != null) {
                    viewGroup6.setVisibility(0);
                }
                TextView textView2 = this.LIZIZ;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                C1055690dTA c1055690dTA = this.LIZ;
                C1054680dRX.LJFF(c1055690dTA.d, c1055690dTA.q);
            }
        } else {
            ViewGroup viewGroup7 = this.LIZJ;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(0);
            }
            TextView textView3 = this.LIZIZ;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        Fragment fragment = this.LIZ.e;
        if (fragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new BelowPublishBtnManager$updatePublishViewInner$1(this, null), 3, null);
    }

    @Override // X.AbstractC1060450daq
    public final void LIZ(View rootView, StateViewModel<?> viewModel) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        super.LIZ(rootView, viewModel);
        this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ct1);
        this.LIZIZ = LIZLLL(rootView);
        ViewGroup viewGroupLJ = LJ(rootView);
        this.LIZJ = viewGroupLJ;
        if (viewGroupLJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroupLJ, new ACListenerS42S0100000_4(viewModel, 191));
        }
        TextView textView = this.LIZIZ;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        TextView textView2 = this.LIZIZ;
        if (textView2 != null) {
            C1072340du1.LJ(textView2, LJFF);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, ContextCompat.getDrawable(this.LIZ.b, R.drawable.__res_0x7f080803));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1055690dTA c1055690dTA = this.LIZ;
        gradientDrawable.setColor(CommentColorUtil.LIZ(c1055690dTA.b, R.color.__res_0x7f060004, c1055690dTA.g));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1055690dTA c1055690dTA2 = this.LIZ;
        gradientDrawable.setStroke(iRoundToInt, CommentColorUtil.LIZ(c1055690dTA2.b, R.color.__res_0x7f0600f3, c1055690dTA2.g));
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
        TextView textView3 = this.LIZIZ;
        if (textView3 != null) {
            textView3.setBackground(stateListDrawable);
        }
        TextView textView4 = this.LIZIZ;
        if (textView4 != null) {
            C1055690dTA c1055690dTA3 = this.LIZ;
            C1055690dTA c1055690dTA4 = this.LIZ;
            textView4.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}, new int[]{-16842910}}, new int[]{CommentColorUtil.LIZ(c1055690dTA3.b, R.color.ConstTextInverse, c1055690dTA3.g), CommentColorUtil.LIZ(c1055690dTA4.b, R.color.__res_0x7f060187, c1055690dTA4.g)}));
        }
        float f = 2;
        C1065250dia.LIZ(this.LIZJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
