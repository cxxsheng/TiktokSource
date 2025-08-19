package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C1383460lzp;
import X.C1383570m00;
import X.C1399990mQU;
import Y.AObserverS259S0100000_29;
import Y.AUListenerS1S0100001_2;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.shortvideo.payment.module.PreviewPanelRootModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class PaymentPreviewConfigBottomPanel extends BottomSheetDialogFragment {
    public static final C1383570m00 Companion = new Object() { // from class: X.0m00
    };
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 678));
    public final QUIManager rootUIManager = new QUIManager();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogBehavior();
    }

    public final C1399990mQU getVm() {
        return (C1399990mQU) this.vm$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        this.rootUIManager.unbind(PreviewPanelRootModule.class);
        super.onDestroyView();
    }

    private final void initDialogBehavior() {
        Object parent;
        CoordinatorLayout.LayoutParams layoutParams;
        View view;
        View view2 = getView();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if (!(layoutParams2 instanceof CoordinatorLayout.LayoutParams) || (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) == null || !(layoutParams.getBehavior() instanceof ViewPagerBottomSheetBehavior)) {
            return;
        }
        CoordinatorLayout.Behavior behavior = layoutParams.getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior<android.view.View>");
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = (ViewPagerBottomSheetBehavior) behavior;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewPagerBottomSheetBehavior.setPeekHeight(DuxUnitExtensionKt.LIZIZ(contextRequireContext));
        viewPagerBottomSheetBehavior.setHideable(false);
    }

    public final void closeAnimThenDismiss() {
        float f;
        Window window;
        WindowManager.LayoutParams attributes;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            f = attributes.dimAmount;
        } else {
            f = 1.0f;
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0100001_2(this, f, 3));
        valueAnimatorOfFloat.start();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1204da);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new PaymentPreviewDialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.shortvideo.payment.PaymentPreviewConfigBottomPanel.onCreateDialog.1
            @Override // com.ss.android.ugc.aweme.shortvideo.payment.PaymentPreviewDialog
            public void windowCloseOnTouchOutside() {
                PaymentPreviewConfigBottomPanel.this.getVm().o.postValue(0L);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.payment.PaymentPreviewDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void onCreate(Bundle bundle2) {
                super.onCreate(bundle2);
                Window window = getWindow();
                if (window != null) {
                    window.setStatusBarColor(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                }
                final PaymentPreviewConfigBottomPanel paymentPreviewConfigBottomPanel = PaymentPreviewConfigBottomPanel.this;
                setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0m02
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        if (keyEvent.getKeyCode() == 4) {
                            if (keyEvent.getAction() == 1) {
                                paymentPreviewConfigBottomPanel.getVm().o.postValue(0L);
                            }
                            return true;
                        }
                        return false;
                    }
                });
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.rootUIManager.bind(PreviewPanelRootModule.class, new QModel() { // from class: X.0m01
            @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 0;
            }
        });
        QLiveData<Long> qLiveData = getVm().f3312m;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        qLiveData.observe(viewLifecycleOwner, new AObserverS259S0100000_29(this, 122));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.rootUIManager;
        PreviewPanelRootModule previewPanelRootModule = new PreviewPanelRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(previewPanelRootModule, contextRequireContext, this);
        return this.rootUIManager.rootView();
    }
}
