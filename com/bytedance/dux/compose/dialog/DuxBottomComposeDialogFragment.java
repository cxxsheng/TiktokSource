package com.bytedance.dux.compose.dialog;

import O.O;
import X.C0F5S;
import X.C0FTL;
import X.C1EDX;
import Y.ACListenerS85S0100000_49;
import Y.AObjectS734S0100000_8;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ComposeView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.compose.dialog.DuxBottomComposeDialogFragment;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DuxBottomComposeDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final int $stable = 8;
    public final Function2<C0F5S, Integer, Unit> dialogContent;
    public final C0FTL kmpDuxDialogSpec;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/dux/compose/dialog/DuxBottomComposeDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DuxBottomComposeDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120294;
    }

    public final Function2<C0F5S, Integer, Unit> getDialogContent() {
        return this.dialogContent;
    }

    public final C0FTL getKmpDuxDialogSpec() {
        return this.kmpDuxDialogSpec;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.com28.di.DuxBottomComposeDialogFragment", "dis", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C1EDX c1edx = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx != null) {
            c1edx.onHide();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Function0<Boolean> function0LIZ;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        C1EDX c1edx = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx != null && (function0LIZ = c1edx.LIZ()) != null) {
            dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1EDY
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return DuxBottomComposeDialogFragment.onCreateDialog$lambda$3$lambda$2(function0LIZ, dialogInterface, i, keyEvent);
                }
            });
        }
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DuxBottomComposeDialogFragment(Function2<? super C0F5S, ? super Integer, Unit> dialogContent, C0FTL kmpDuxDialogSpec) {
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(kmpDuxDialogSpec, "kmpDuxDialogSpec");
        this.dialogContent = dialogContent;
        this.kmpDuxDialogSpec = kmpDuxDialogSpec;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Function0<Unit> function0LIZIZ;
        Dialog dialog;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1EDX c1edx = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx != null) {
            c1edx.onShow();
        }
        C1EDX c1edx2 = this.kmpDuxDialogSpec.LJIIJJI;
        if (c1edx2 != null && (function0LIZIZ = c1edx2.LIZIZ()) != null && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS85S0100000_49(function0LIZIZ, 19));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext);
        composeView.setContent(new ComposableLambdaImpl(367792784, new AObjectS734S0100000_8(this, 0), true));
        return composeView;
    }

    public static final boolean onCreateDialog$lambda$3$lambda$2(Function0 function0, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            return ((Boolean) function0.invoke()).booleanValue();
        }
        return false;
    }
}
