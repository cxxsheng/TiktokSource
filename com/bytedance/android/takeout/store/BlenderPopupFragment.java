package com.bytedance.android.takeout.store;

import X.C1223280hpT;
import X.C1EGD;
import X.C1EGP;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class BlenderPopupFragment extends BottomSheetDialogFragment implements DialogInterface.OnShowListener, SceneInterface {
    public static final C1223280hpT Companion = new Object() { // from class: X.0hpT
    };
    public C1EGP blenderContext;
    public C1EGD ecBlenderInstance;
    public String sessionId = "";
    public final Lazy bottomSheet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 3));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/takeout/store/BlenderPopupFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BlenderPopupFragment";
    }

    public final WeakReference<C1EGP> getBlenderContext() {
        C1EGD c1egd = this.ecBlenderInstance;
        if (c1egd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd = null;
        }
        return c1egd.LIZIZ();
    }

    public final ViewGroup getBottomSheet() {
        return (ViewGroup) this.bottomSheet$delegate.getValue();
    }

    private final void init() {
        Context context = getContext();
        if (context != null) {
            C1EGD c1egd = new C1EGD(context, this.sessionId);
            this.ecBlenderInstance = c1egd;
            C1EGD c1egd2 = null;
            c1egd.LIZJ(null, null);
            C1EGD c1egd3 = this.ecBlenderInstance;
            if (c1egd3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
                c1egd3 = null;
            }
            this.blenderContext = c1egd3.LIZIZ().get();
            ViewGroup bottomSheet = getBottomSheet();
            if (bottomSheet != null) {
                C1EGD c1egd4 = this.ecBlenderInstance;
                if (c1egd4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
                } else {
                    c1egd2 = c1egd4;
                }
                c1egd2.getClass();
                c1egd2.LJIILJJIL = bottomSheet;
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.6f);
        }
        return dialogOnCreateDialog;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("sessionId")) == null) {
            string = "";
        }
        this.sessionId = string;
        init();
        C1EGD c1egd = this.ecBlenderInstance;
        if (c1egd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd = null;
        }
        c1egd.LJ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final int i = (int) (getResources().getDisplayMetrics().heightPixels * 0.73d);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hja
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup bottomSheet = this.a.getBottomSheet();
                if (bottomSheet != null) {
                    bottomSheet.getLayoutParams().height = -1;
                }
                ViewGroup bottomSheet2 = this.a.getBottomSheet();
                Intrinsics.checkNotNull(bottomSheet2);
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(bottomSheet2);
                ViewGroup bottomSheet3 = this.a.getBottomSheet();
                if (bottomSheet3 != null) {
                    bottomSheet3.requestLayout();
                }
                bottomSheetBehaviorFrom.setPeekHeight(i);
                bottomSheetBehaviorFrom.setSkipCollapsed(false);
                bottomSheetBehaviorFrom.setState(4);
                bottomSheetBehaviorFrom.setFitToContents(false);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hjb
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet4, int i2) {
                        Intrinsics.checkNotNullParameter(bottomSheet4, "bottomSheet");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet4, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet4, "bottomSheet");
                        String str = Logger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BottomSheet: ");
                        sb.append(f);
                        Logger.LIZ(StringBuilderCache.release(sb));
                    }
                });
                ViewGroup bottomSheet4 = this.a.getBottomSheet();
                if (bottomSheet4 != null) {
                    bottomSheet4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.requireContext(), R.color.white));
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return PluginResourcesKt.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d05af, viewGroup, false);
        }
        return null;
    }
}
