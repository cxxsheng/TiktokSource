package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import android.app.Dialog;
import android.os.Bundle;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* loaded from: classes23.dex */
public class PocketBottomSheetDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/pocket/lynx/PocketBottomSheetDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PocketBottomSheetDialogFragment";
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new PocketBottomSheetDialog(requireContext(), getTheme());
    }
}
