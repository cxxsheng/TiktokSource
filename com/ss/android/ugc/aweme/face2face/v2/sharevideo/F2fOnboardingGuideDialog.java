package com.ss.android.ugc.aweme.face2face.v2.sharevideo;

import X.C0W6H;
import X.C1355310lGQ;
import X.C1362140lRR;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fOnboardingGuideDialog extends BottomSheetDialogFragment {
    public static final C1362140lRR Companion = new C1362140lRR();
    public final Lazy f2fOnboardingVM$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 304));
    public final Lazy closeView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 303));
    public final Lazy step1Icon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 308));
    public final Lazy step1Container$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 306));
    public final Lazy step1Title$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 309));
    public final Lazy step1Description$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 307));
    public final Lazy step1Btn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 305));
    public final Lazy step2Container$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 311));
    public final Lazy step2Icon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 313));
    public final Lazy step2Title$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 314));
    public final Lazy step2Description$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 312));
    public final Lazy step2Btn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 310));

    private final View getCloseView() {
        return (View) this.closeView$delegate.getValue();
    }

    private final C1355310lGQ getF2fOnboardingVM() {
        return (C1355310lGQ) this.f2fOnboardingVM$delegate.getValue();
    }

    private final View getStep1Btn() {
        return (View) this.step1Btn$delegate.getValue();
    }

    private final View getStep1Container() {
        return (View) this.step1Container$delegate.getValue();
    }

    private final TextView getStep1Description() {
        return (TextView) this.step1Description$delegate.getValue();
    }

    private final SimpleDraweeView getStep1Icon() {
        return (SimpleDraweeView) this.step1Icon$delegate.getValue();
    }

    private final TextView getStep1Title() {
        return (TextView) this.step1Title$delegate.getValue();
    }

    private final View getStep2Btn() {
        return (View) this.step2Btn$delegate.getValue();
    }

    private final View getStep2Container() {
        return (View) this.step2Container$delegate.getValue();
    }

    private final TextView getStep2Description() {
        return (TextView) this.step2Description$delegate.getValue();
    }

    private final SimpleDraweeView getStep2Icon() {
        return (SimpleDraweeView) this.step2Icon$delegate.getValue();
    }

    private final TextView getStep2Title() {
        return (TextView) this.step2Title$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(dialog.findViewById(R.id.ehu))) != null) {
            bottomSheetBehaviorFrom.setHideable(true);
        }
    }

    public final void goStep2() {
        View view = getView();
        if (view != null) {
            float width = view.getWidth();
            final View step1Container = getStep1Container();
            if (step1Container != null) {
                step1Container.animate().translationX(-step1Container.getWidth()).alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0lBf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        step1Container.setVisibility(8);
                    }
                });
            }
            final View step2Container = getStep2Container();
            if (step2Container != null) {
                step2Container.setTranslationX(width);
                step2Container.setAlpha(0.0f);
                step2Container.animate().translationX(0.0f).alpha(1.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0lBg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        step2Container.setVisibility(0);
                    }
                });
            }
            final View step1Btn = getStep1Btn();
            if (step1Btn != null) {
                step1Btn.animate().alpha(0.0f).setDuration(50L).withEndAction(new Runnable() { // from class: X.0lBh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        step1Btn.setVisibility(8);
                    }
                });
            }
            View step2Btn = getStep2Btn();
            if (step2Btn != null) {
                step2Btn.setAlpha(0.0f);
                step2Btn.setVisibility(0);
                step2Btn.animate().alpha(1.0f).setDuration(50L);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207dd);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        getF2fOnboardingVM().a = false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setCancelable(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f1207e0;
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View closeView = getCloseView();
        if (closeView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, closeView, new ALambdaS913S0100000_29(this, 321));
        }
        SimpleDraweeView step1Icon = getStep1Icon();
        if (step1Icon != null) {
            String strLJIIJJI = C0W6H.LIZIZ().LJIIJJI();
            if (strLJIIJJI == null || strLJIIJJI.length() <= 0) {
                strLJIIJJI = "https://p3.douyinpic.com/aweme-server-static-resource/shake_share_aweme_onboarding_step1.png~tplv-obj.image";
            }
            step1Icon.setImageURI(strLJIIJJI);
        }
        TextView step1Title = getStep1Title();
        if (step1Title != null) {
            String strLJIIL = C0W6H.LIZIZ().LJIIL();
            if (strLJIIL == null || strLJIIL.length() <= 0) {
                strLJIIL = "找到朋友";
            }
            step1Title.setText(strLJIIL);
        }
        TextView step1Description = getStep1Description();
        if (step1Description != null) {
            String strLJIIJ = C0W6H.LIZIZ().LJIIJ();
            if (strLJIIJ == null || strLJIIJ.length() <= 0) {
                strLJIIJ = "一起抖一抖，或点击分享面板→面对面分享视频";
            }
            step1Description.setText(strLJIIJ);
        }
        View step1Btn = getStep1Btn();
        if (step1Btn != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, step1Btn, new ALambdaS913S0100000_29(this, 322));
        }
        View step2Container = getStep2Container();
        if (step2Container != null) {
            step2Container.setAlpha(0.0f);
        }
        View step2Btn = getStep2Btn();
        if (step2Btn != null) {
            step2Btn.setVisibility(8);
        }
        SimpleDraweeView step2Icon = getStep2Icon();
        if (step2Icon != null) {
            String strLJIILJJIL = C0W6H.LIZIZ().LJIILJJIL();
            if (strLJIILJJIL == null || strLJIILJJIL.length() <= 0) {
                strLJIILJJIL = "https://p3.douyinpic.com/aweme-server-static-resource/shake_share_aweme_onboarding_step2.png~tplv-obj.image";
            }
            step2Icon.setImageURI(strLJIILJJIL);
        }
        TextView step2Title = getStep2Title();
        if (step2Title != null) {
            String strLJIILL = C0W6H.LIZIZ().LJIILL();
            if (strLJIILL == null || strLJIILL.length() <= 0) {
                strLJIILL = "分享视频";
            }
            step2Title.setText(strLJIILL);
        }
        TextView step2Description = getStep2Description();
        if (step2Description != null) {
            String strLJIILIIL = C0W6H.LIZIZ().LJIILIIL();
            if (strLJIILIIL == null || strLJIILIIL.length() <= 0) {
                strLJIILIIL = "点击视频卡即可快捷分享视频给朋友";
            }
            step2Description.setText(strLJIILIIL);
        }
        View step2Btn2 = getStep2Btn();
        if (step2Btn2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, step2Btn2, new ALambdaS913S0100000_29(this, 323));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b81, viewGroup, false);
    }
}
