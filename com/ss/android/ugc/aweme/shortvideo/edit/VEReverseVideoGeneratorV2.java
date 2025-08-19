package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C0S1H;
import X.C715310Ruw;
import X.InterfaceC752300TWf;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEReverseVideoGeneratorV2 implements InterfaceC752300TWf {
    public final C0S1H LIZ;
    public final EditPreviewInfo LIZIZ;
    public ASVEEditor LIZJ;
    public final TaskCompletionSource<Boolean> LIZLLL;
    public VEEditorResManager LJ;

    @Override // X.InterfaceC752300TWf
    public final String[] LIZ() {
        VEEditorResManager vEEditorResManager = this.LJ;
        if (vEEditorResManager != null) {
            return vEEditorResManager.mReverseVideoPath;
        }
        return null;
    }

    @Override // X.InterfaceC752300TWf
    public final boolean LIZIZ() {
        if (LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC752300TWf
    public final String[] LIZJ() {
        VEEditorResManager vEEditorResManager = this.LJ;
        if (vEEditorResManager != null) {
            return vEEditorResManager.mVideoPaths;
        }
        return null;
    }

    @Override // X.InterfaceC752300TWf
    public final String[] LIZLLL() {
        VEEditorResManager vEEditorResManager = this.LJ;
        if (vEEditorResManager != null) {
            return vEEditorResManager.mReverseAudioPaths;
        }
        return null;
    }

    @Override // X.InterfaceC752300TWf
    public final Task<Boolean> prepare() {
        if (LIZ() != null) {
            this.LIZLLL.trySetResult(Boolean.TRUE);
        } else if (this.LIZJ == null) {
            C715310Ruw.LIZLLL("VEReverseVideoGeneratorV2#prepare", this.LIZ, new ALambdaS901S0100000_17(this, 120));
        }
        Task<Boolean> task = this.LIZLLL.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    public VEReverseVideoGeneratorV2(C0S1H srcVEEditor, EditPreviewInfo editPreviewInfo) {
        Intrinsics.checkNotNullParameter(srcVEEditor, "srcVEEditor");
        Intrinsics.checkNotNullParameter(editPreviewInfo, "editPreviewInfo");
        this.LIZ = srcVEEditor;
        this.LIZIZ = editPreviewInfo;
        this.LIZLLL = new TaskCompletionSource<>();
    }
}
