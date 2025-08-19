package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar;

import X.C1044620dBJ;
import X.C1052270dNe;
import X.C1052330dNk;
import X.C1053950dQM;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1059410dZA;
import X.C1060270daY;
import X.C901003Xh;
import X.InterfaceC1049520dJD;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1060240daV;
import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.anim.InputAnimViewModel;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class FullPageAnimHelper {
    public final C1055690dTA LIZ;
    public final int LIZIZ;
    public CommentMentionEditText LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public ViewGroup LJFF;
    public ImageView LJI;
    public ImageView LJII;
    public ImageView LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ImageView LJIIJ;
    public ImageView LJIIJJI;
    public ViewGroup LJIIL;
    public View LJIILIIL;
    public View LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;
    public ValueAnimator LJIIZILJ;
    public ValueAnimator LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public boolean LJIL;
    public final int LJJ;
    public final int LJJI;
    public final int LJJIFFI;
    public final int LJJII;
    public final int LJJIII;
    public final int LJJIIJ;
    public boolean LJJIIJZLJL;

    public final void LIZIZ() {
        FragmentActivity fragmentActivity;
        Boolean boolValueOf;
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        InterfaceC1052840dOZ interfaceC1052840dOZ2;
        C1055690dTA c1055690dTA = this.LIZ;
        if (c1055690dTA != null && (interfaceC1052840dOZ2 = c1055690dTA.c) != null) {
            interfaceC1052840dOZ2.LLILLIZIL(new C1053950dQM(c1055690dTA.q, "full_edit_page"));
        }
        C1055690dTA c1055690dTA2 = this.LIZ;
        if (c1055690dTA2 != null && (fragmentActivity = c1055690dTA2.b) != null) {
            C1052330dNk c1052330dNkLIZ = C1052270dNe.LIZ(fragmentActivity);
            C1055690dTA c1055690dTA3 = this.LIZ;
            if (c1055690dTA3 != null && (interfaceC1052840dOZ = c1055690dTA3.c) != null) {
                boolValueOf = Boolean.valueOf(interfaceC1052840dOZ.LLIL());
            } else {
                boolValueOf = null;
            }
            c1052330dNkLIZ.a = boolValueOf;
        }
    }

    public final void LJ() {
        FragmentActivity fragmentActivity;
        C1055690dTA c1055690dTA = this.LIZ;
        if (c1055690dTA != null && c1055690dTA.f2865t && (fragmentActivity = c1055690dTA.b) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow()), R.id.content).getY() == 0.0f) {
            StatusBarUtil.LJ(fragmentActivity, true);
        }
    }

    public final boolean LJFF() {
        InputFunctionConfig inputFunctionConfig;
        C1055690dTA c1055690dTA;
        C1055690dTA c1055690dTA2 = this.LIZ;
        Editable text = null;
        if (c1055690dTA2 != null) {
            inputFunctionConfig = c1055690dTA2.A;
        } else {
            inputFunctionConfig = null;
        }
        if (C1059410dZA.LIZ(inputFunctionConfig)) {
            return false;
        }
        CommentMentionEditText commentMentionEditText = this.LIZJ;
        if (commentMentionEditText != null) {
            text = commentMentionEditText.getText();
        }
        if ((text == null || text.length() == 0) && ((c1055690dTA = this.LIZ) == null || !c1055690dTA.LIZLLL())) {
            return false;
        }
        return true;
    }

    public final void LIZ(float f) {
        FragmentActivity fragmentActivity;
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(C901003Xh.LIZ(f));
            C1055690dTA c1055690dTA = this.LIZ;
            if (c1055690dTA != null && (fragmentActivity = c1055690dTA.b) != null) {
                CommentColorMode commentColorMode = c1055690dTA.g;
                if (commentColorMode == null) {
                    commentColorMode = CommentColorMode.MODE_LIGHT;
                }
                gradientDrawable.setColor(CommentColorUtil.LIZ(fragmentActivity, com.ss.android.ugc.aweme.R.color.__res_0x7f060116, commentColorMode));
            }
            viewGroup.setBackground(gradientDrawable);
        }
    }

    public final void LIZJ(int i) {
        Fragment fragment;
        View viewXi1;
        C1060270daY c1060270daY = InterfaceC1060240daV.LLZZZZ;
        C1055690dTA c1055690dTA = this.LIZ;
        c1060270daY.getClass();
        if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
            Intrinsics.checkNotNull(fragment);
            InterfaceC1060240daV interfaceC1060240daV = (InterfaceC1060240daV) C1056400dUJ.LIZ(InterfaceC1060240daV.class, fragment);
            if (interfaceC1060240daV != null && (viewXi1 = interfaceC1060240daV.xi1()) != null) {
                C1044620dBJ.LJJJJZI(viewXi1, null, null, null, null, Integer.valueOf(i), null);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        FragmentActivity fragmentActivity;
        this.LJIILL = z;
        C1055690dTA c1055690dTA = this.LIZ;
        if (c1055690dTA != null) {
            c1055690dTA.f2865t = z;
            InterfaceC1049520dJD interfaceC1049520dJD = c1055690dTA.B;
            if (interfaceC1049520dJD != null) {
                interfaceC1049520dJD.Dd(Boolean.valueOf(z));
            }
        }
        C1055690dTA c1055690dTA2 = this.LIZ;
        if (c1055690dTA2 != null && (fragmentActivity = c1055690dTA2.b) != null) {
            C1052270dNe.LIZ(fragmentActivity).b = z;
        }
    }

    public FullPageAnimHelper(C1055690dTA inputContext, InputAnimViewModel viewModel) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = inputContext;
        this.LIZIZ = 6;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 324));
        float f = 12;
        this.LJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJJIFFI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJJIII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
