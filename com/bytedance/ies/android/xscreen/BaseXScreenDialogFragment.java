package com.bytedance.ies.android.xscreen;

import X.C1555930qU0;
import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.NestedScrollBottomSheetBehavior;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseXScreenDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public HashMap _$_findViewCache;
    public NestedScrollBottomSheetBehavior<View> behavior;
    public final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 151));
    public View containerView;

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final C1555930qU0 getConfig() {
        return (C1555930qU0) this.config$delegate.getValue();
    }

    public String getSceneFullName() {
        return "com/bytedance/ies/android/xscreen/BaseXScreenDialogFragment";
    }

    public String getSceneSimpleName() {
        return "BaseXScreenDialogFragment";
    }

    public abstract C1555930qU0 getXScreenConfig();

    public abstract void onCreativeXScreenView(View view);

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final NestedScrollBottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final View getContainerView() {
        View view = this.containerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
        }
        return view;
    }

    public final void setBehavior(NestedScrollBottomSheetBehavior<View> nestedScrollBottomSheetBehavior) {
        this.behavior = nestedScrollBottomSheetBehavior;
    }

    public final void setStatusBarColor(int i) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(i);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        View containerView = View.inflate(getContext(), getConfig().LIZ, null);
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        this.containerView = containerView;
        dialogOnCreateDialog.setContentView(containerView);
        this.behavior = onCreateBottomSheetBehavior(containerView, dialogOnCreateDialog);
        onCreativeXScreenView(containerView);
        return dialogOnCreateDialog;
    }

    public NestedScrollBottomSheetBehavior<View> onCreateBottomSheetBehavior(View containerView, Dialog dialog) {
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        NestedScrollBottomSheetBehavior<View> nestedScrollBottomSheetBehavior = new NestedScrollBottomSheetBehavior<>();
        Object parent = containerView.getParent();
        if (parent != null) {
            ((View) parent).setBackgroundColor(0);
            Window window = dialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, com.ss.android.ugc.aweme.R.id.ehu)) != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(nestedScrollBottomSheetBehavior);
            }
            nestedScrollBottomSheetBehavior.setHideable(true);
            nestedScrollBottomSheetBehavior.setPeekHeight(getConfig().LIZIZ);
            nestedScrollBottomSheetBehavior.setState(4);
            nestedScrollBottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qU1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.getConfig().LIZJ.onSlide(p0, f);
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.getXScreenConfig().LIZJ.onStateChanged(p0, i);
                }
            });
            return nestedScrollBottomSheetBehavior;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
    }
}
