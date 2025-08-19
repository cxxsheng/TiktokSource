package com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape;

import X.C0F5S;
import X.C0FTL;
import X.C1EDX;
import Y.ACListenerS85S0100000_49;
import Y.ADListenerS728S0100000_49;
import Y.AObjectS526S0100000_49;
import Y.AObjectS734S0100000_8;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ComposeView;
import com.GlobalProxyLancet;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base.SideSheetDialog;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base.SideSheetPanelFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class CommonSubscribeLandscapePanel extends SideSheetPanelFragment {
    public static final int $stable = 8;
    public final Function2<C0F5S, Integer, Unit> dialogContent;
    public final C0FTL kmpDuxDialogSpec;

    public final Function2<C0F5S, Integer, Unit> getDialogContent() {
        return this.dialogContent;
    }

    public final C0FTL getKmpDuxDialogSpec() {
        return this.kmpDuxDialogSpec;
    }

    public static final boolean onCreate$lambda$3$lambda$2(Function0 function0) {
        return ((Boolean) function0.invoke()).booleanValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Function0<Boolean> function0LIZ;
        Function0<Unit> function0LIZIZ;
        super.onCreate(bundle);
        C1EDX c1edx = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx != null && (function0LIZIZ = c1edx.LIZIZ()) != null) {
            setOutsideClickListener(new ACListenerS85S0100000_49(function0LIZIZ, 18));
        }
        C1EDX c1edx2 = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx2 != null && (function0LIZ = c1edx2.LIZ()) != null) {
            setOnDialogBackPressCallback(new AObjectS526S0100000_49(function0LIZ, 7));
        }
        setOnDismissListener(new ADListenerS728S0100000_49(this, 3));
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base.SideSheetPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        SideSheetDialog sideSheetDialog;
        FrameLayout sideSheet;
        ViewGroup.LayoutParams layoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if ((dialogOnCreateDialog instanceof SideSheetDialog) && (sideSheetDialog = (SideSheetDialog) dialogOnCreateDialog) != null && (sideSheet = sideSheetDialog.getSideSheet()) != null && (layoutParams = sideSheet.getLayoutParams()) != null && (i = layoutParams.width) > 0 && (layoutParams2 = sideSheet.getLayoutParams()) != null) {
            layoutParams2.width = i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return dialogOnCreateDialog;
    }

    public static final void onCreate$lambda$4(CommonSubscribeLandscapePanel commonSubscribeLandscapePanel, DialogInterface dialogInterface) {
        C1EDX c1edx = commonSubscribeLandscapePanel.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx != null) {
            c1edx.onHide();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonSubscribeLandscapePanel(Function2<? super C0F5S, ? super Integer, Unit> dialogContent, C0FTL kmpDuxDialogSpec) {
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(kmpDuxDialogSpec, "kmpDuxDialogSpec");
        this.dialogContent = dialogContent;
        this.kmpDuxDialogSpec = kmpDuxDialogSpec;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1EDX c1edx = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx != null) {
            c1edx.onShow();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext);
        composeView.setContent(new ComposableLambdaImpl(-1589735247, new AObjectS734S0100000_8(this, 10), true));
        return composeView;
    }
}
