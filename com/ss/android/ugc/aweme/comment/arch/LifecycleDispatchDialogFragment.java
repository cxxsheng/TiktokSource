package com.ss.android.ugc.aweme.comment.arch;

import X.C1053810dQ8;
import X.C1059650dZY;
import X.C1059670dZa;
import X.InterfaceC1059980da5;
import X.InterfaceC1060040daB;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class LifecycleDispatchDialogFragment extends DialogFragment implements InterfaceC1060040daB, SceneInterface {
    public final C1059650dZY lifeCycleRegistry;
    public final C1059670dZa lifecycleCache;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/arch/LifecycleDispatchDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LifecycleDispatchDialogFragment";
    }

    @Override // X.InterfaceC1060040daB
    public InterfaceC1059980da5 getCmtLifecycle() {
        return this.lifeCycleRegistry;
    }

    @Override // X.InterfaceC1060040daB
    public C1059670dZa getCmtLifecycleCache() {
        return this.lifecycleCache;
    }

    public LifecycleDispatchDialogFragment() {
        C1059650dZY c1059650dZY = new C1059650dZY();
        this.lifeCycleRegistry = c1059650dZY;
        this.lifecycleCache = new C1059670dZa(c1059650dZY);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.lifeCycleRegistry.LJIIJ(new C1053810dQ8("other_type"));
    }
}
