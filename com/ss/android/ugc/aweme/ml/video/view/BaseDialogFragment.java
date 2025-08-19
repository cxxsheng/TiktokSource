package com.ss.android.ugc.aweme.ml.video.view;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class BaseDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public DialogInterface.OnDismissListener dialogOnDismissListener;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/view/BaseDialogFragment";
    }

    public String getSceneSimpleName() {
        return "BaseDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dialogOnDismissListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.dialogOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }
}
