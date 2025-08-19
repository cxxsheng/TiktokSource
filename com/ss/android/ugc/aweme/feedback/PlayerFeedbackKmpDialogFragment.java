package com.ss.android.ugc.aweme.feedback;

import X.C384570Evk;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentManager;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PlayerFeedbackKmpDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final int $stable = 0;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedback/PlayerFeedbackKmpDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PlayerFeedbackKmpDialogFragment";
    }

    public final void show(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        show(fragmentManager, "PlayerFeedbackKmpDialogFragment");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05Ah
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                View viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
                Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
                BottomSheetBehavior.from(viewFindViewById).setState(3);
                viewFindViewById.setBackgroundColor(0);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
        Intrinsics.checkNotNull(iPlayerFeedbackKmpService, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService");
        PlayerFeedbackKmpService playerFeedbackKmpService = (PlayerFeedbackKmpService) iPlayerFeedbackKmpService;
        ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 133);
        playerFeedbackKmpService.getClass();
        playerFeedbackKmpService.LIZ = aLambdaS839S0100000_8;
        Intrinsics.checkNotNull(iPlayerFeedbackKmpService, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService");
        new ALambdaS839S0100000_8(this, 134);
        playerFeedbackKmpService.getClass();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext);
        composeView.setContent(ComposableSingletons$PlayerFeedbackKmpDialogFragmentKt.LIZIZ);
        return composeView;
    }
}
