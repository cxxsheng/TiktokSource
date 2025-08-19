package com.ss.android.ugc.aweme.ml.video.annie;

import X.C0WX1;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.ml.video.view.BaseDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AnnieFragmentDialog extends BaseDialogFragment {
    public C0WX1 dialogListener;
    public Uri uri;
    public VideoItemParams videoItemParams;

    public final C0WX1 getDialogListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.view.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/annie/AnnieFragmentDialog";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.view.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnnieFragmentDialog";
    }

    public final void setDialogListener(C0WX1 c0wx1) {
        AnnieBottomSheetDialog annieBottomSheetDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof AnnieBottomSheetDialog) && (annieBottomSheetDialog = (AnnieBottomSheetDialog) dialog) != null) {
            annieBottomSheetDialog.setDialogListener(c0wx1);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Uri uri = this.uri;
        if (uri == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uri");
            uri = null;
        }
        AnnieBottomSheetDialog annieBottomSheetDialog = new AnnieBottomSheetDialog(contextRequireContext, uri);
        annieBottomSheetDialog.setFragmentManager(getChildFragmentManager());
        annieBottomSheetDialog.setDialogListener(null);
        return annieBottomSheetDialog;
    }

    public final boolean show(FragmentManager fragmentManager, Uri uri, VideoItemParams videoItemParams) {
        if (fragmentManager != null && videoItemParams != null && uri != null) {
            this.videoItemParams = videoItemParams;
            this.uri = uri;
            super.show(fragmentManager, "anniex_bottom_dialog");
            return true;
        }
        return false;
    }
}
