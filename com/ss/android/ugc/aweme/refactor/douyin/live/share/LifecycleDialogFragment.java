package com.ss.android.ugc.aweme.refactor.douyin.live.share;

import X.C1088830eKc;
import android.content.DialogInterface;
import android.os.Bundle;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LifecycleDialogFragment extends AbsFragmentInfer {
    public C1088830eKc listener;

    @Override // com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/refactor/douyin/live/share/LifecycleDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LifecycleDialogFragment";
    }

    public final C1088830eKc getListener() {
        return this.listener;
    }

    public final void setListener(C1088830eKc c1088830eKc) {
        this.listener = c1088830eKc;
    }

    public final void setDialogFragmentLifecycleListener(C1088830eKc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C1088830eKc c1088830eKc = this.listener;
        if (c1088830eKc != null) {
            c1088830eKc.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1088830eKc c1088830eKc = this.listener;
        if (c1088830eKc != null) {
            c1088830eKc.LIZIZ(dialog);
        }
        super.onDismiss(dialog);
    }
}
