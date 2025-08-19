package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.C1066140dk1;
import X.C1066210dk8;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LandPageCommentDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1066210dk8 Companion = new Object() { // from class: X.0dk8
    };
    public View containerView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/comment/fragment/LandPageCommentDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LandPageCommentDialogFragment";
    }

    private final void createDelegate(View view) {
        long j;
        Bundle arguments = getArguments();
        if (arguments != null) {
            j = arguments.getLong("ad_id");
        } else {
            j = 0;
        }
        new C1066140dk1(this, Long.valueOf(j), "landing_ad", null, null, null, null, null, false, BuildConfig.VERSION_CODE).LIZIZ(view);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1eba, null);
        if (viewInflate == null) {
            return dialogOnCreateDialog;
        }
        this.containerView = viewInflate;
        dialogOnCreateDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        createDelegate(viewInflate);
        return dialogOnCreateDialog;
    }
}
