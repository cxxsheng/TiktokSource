package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C0S1H;
import X.C715310Ruw;
import X.InterfaceC752300TWf;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class CutVideoReverseVideoGenerator implements InterfaceC752300TWf {
    public final C0S1H LIZ;
    public VERecordData LIZIZ;
    public EditPreviewInfo LIZJ;
    public VEEditorResManager LIZLLL;

    @Override // X.InterfaceC752300TWf
    public final String[] LIZJ() {
        VEEditorResManager vEEditorResManager = this.LIZLLL;
        if (vEEditorResManager != null) {
            return vEEditorResManager.mVideoPaths;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC752300TWf
    public final String[] LIZ() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C715310Ruw.LIZLLL("", this.LIZ, new ALambdaS901S0100000_17(objectRef, (Ref.ObjectRef<String[]>) 116));
        return (String[]) objectRef.element;
    }

    @Override // X.InterfaceC752300TWf
    public final boolean LIZIZ() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C715310Ruw.LIZLLL("", this.LIZ, new ALambdaS901S0100000_17(booleanRef, 117));
        return booleanRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC752300TWf
    public final String[] LIZLLL() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C715310Ruw.LIZLLL("", this.LIZ, new ALambdaS901S0100000_17(objectRef, (Ref.ObjectRef<String[]>) 115));
        return (String[]) objectRef.element;
    }

    @Override // X.InterfaceC752300TWf
    public final Task<Boolean> prepare() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (LIZIZ()) {
            taskCompletionSource.trySetResult(Boolean.TRUE);
        } else {
            C715310Ruw.LIZLLL("ASVEEditorFactory#genReverseVideoNLE(CutVideo)", this.LIZ, new ALambdaS490S0200000_17(this, (CutVideoReverseVideoGenerator) taskCompletionSource, (TaskCompletionSource<Boolean>) 68));
        }
        Task<Boolean> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    public CutVideoReverseVideoGenerator(C0S1H srcVEEditor, VERecordData recordVEData, EditPreviewInfo editPreviewInfo) {
        Intrinsics.checkNotNullParameter(srcVEEditor, "srcVEEditor");
        Intrinsics.checkNotNullParameter(recordVEData, "recordVEData");
        Intrinsics.checkNotNullParameter(editPreviewInfo, "editPreviewInfo");
        this.LIZ = srcVEEditor;
        this.LIZIZ = recordVEData;
        this.LIZJ = editPreviewInfo;
    }
}
