package com.bytedance.creativex.camerakit.camera.session.recorder.impl;

import X.C515460K3h;
import X.InterfaceC1761530vpc;
import X.InterfaceC1764460vuL;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecorderConfig {
    public final LifecycleOwner LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final Context LIZJ;
    public final BasicWideCameraOperation LIZLLL;
    public final InterfaceC1761530vpc LJ;
    public final C515460K3h LJFF;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecorderConfig(LifecycleOwner lifecycleOwner, InterfaceC1764460vuL recorderContext, Context context, BasicWideCameraOperation basicWideCameraOperation) {
        this(lifecycleOwner, recorderContext, context, basicWideCameraOperation, (InterfaceC1761530vpc) null, 48);
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecorderConfig(LifecycleOwner lifecycleOwner, InterfaceC1764460vuL recorderContext, Context context, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1761530vpc interfaceC1761530vpc) {
        this(lifecycleOwner, recorderContext, context, basicWideCameraOperation, interfaceC1761530vpc, 32);
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecorderConfig)) {
            return false;
        }
        RecorderConfig recorderConfig = (RecorderConfig) obj;
        return Intrinsics.areEqual(this.LIZ, recorderConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, recorderConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, recorderConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, recorderConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, recorderConfig.LJ) && Intrinsics.areEqual(this.LJFF, recorderConfig.LJFF);
    }

    public final int hashCode() {
        LifecycleOwner lifecycleOwner = this.LIZ;
        int iHashCode = (((((lifecycleOwner == null ? 0 : lifecycleOwner.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        BasicWideCameraOperation basicWideCameraOperation = this.LIZLLL;
        int iHashCode2 = (iHashCode + (basicWideCameraOperation == null ? 0 : basicWideCameraOperation.hashCode())) * 31;
        InterfaceC1761530vpc interfaceC1761530vpc = this.LJ;
        int iHashCode3 = (iHashCode2 + (interfaceC1761530vpc == null ? 0 : interfaceC1761530vpc.hashCode())) * 31;
        C515460K3h c515460K3h = this.LJFF;
        return iHashCode3 + (c515460K3h != null ? c515460K3h.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderConfig(lifecycleOwner=");
        sb.append(this.LIZ);
        sb.append(", recorderContext=");
        sb.append(this.LIZIZ);
        sb.append(", context=");
        sb.append(this.LIZJ);
        sb.append(", wideCameraOperation=");
        sb.append(this.LIZLLL);
        sb.append(", cameraLatencyTracker=");
        sb.append(this.LJ);
        sb.append(", mobRecorderCommonCallback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ RecorderConfig(LifecycleOwner lifecycleOwner, InterfaceC1764460vuL interfaceC1764460vuL, Context context, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1761530vpc interfaceC1761530vpc, int i) {
        this(lifecycleOwner, interfaceC1764460vuL, (i & 4) != 0 ? CukaieManifest.LIZ() : context, (i & 8) != 0 ? null : basicWideCameraOperation, (i & 16) == 0 ? interfaceC1761530vpc : null, (C515460K3h) null);
    }

    public RecorderConfig(LifecycleOwner lifecycleOwner, InterfaceC1764460vuL recorderContext, Context context, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1761530vpc interfaceC1761530vpc, C515460K3h c515460K3h) {
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = recorderContext;
        this.LIZJ = context;
        this.LIZLLL = basicWideCameraOperation;
        this.LJ = interfaceC1761530vpc;
        this.LJFF = c515460K3h;
    }
}
