package com.ss.android.ugc.aweme.shortvideo.record;

import X.InterfaceC1764530vuS;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ASRecorderWorkspaceProvider implements InterfaceC1764530vuS {
    public final Workspace LIZ;
    public final File LIZIZ;
    public final File LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC1764530vuS
    public final File LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1764530vuS
    public final File getWorkspace() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1764530vuS
    public final File LIZIZ() {
        File file = (File) this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(file, "<get-concatAudioFile>(...)");
        return file;
    }

    @Override // X.InterfaceC1764530vuS
    public final File LIZJ() {
        File file = (File) this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(file, "<get-concatVideoFile>(...)");
        return file;
    }

    public ASRecorderWorkspaceProvider(Workspace workspaceIMP) {
        Intrinsics.checkNotNullParameter(workspaceIMP, "workspaceIMP");
        this.LIZ = workspaceIMP;
        File fileCv = workspaceIMP.cv();
        fileCv.mkdirs();
        this.LIZIZ = fileCv;
        this.LIZJ = workspaceIMP.cv();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 535));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 534));
        new File(fileCv, UGCMonitor.TYPE_PHOTO);
    }
}
