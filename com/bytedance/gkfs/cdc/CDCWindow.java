package com.bytedance.gkfs.cdc;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CDCWindow {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 66));

    private final native void nReset(long j);

    private final native long nSlide8(long j, byte b);

    public final long LIZ() {
        return ((Number) this.LIZ.getValue()).longValue();
    }

    public final native long nCreate();

    public final void LIZIZ() {
        if (LIZ() != 0) {
            nReset(LIZ());
            return;
        }
        throw new IllegalStateException("window not created, maybe libgkfs.so load failed");
    }

    static {
        try {
            Application application = GeckoFileSystem.LIZLLL;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Librarian.LJFF("gkfs", true, application);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.cdc.CDCWindow", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final long LIZJ(byte b) {
        if (LIZ() != 0) {
            return nSlide8(LIZ(), b);
        }
        throw new IllegalStateException("window not created, maybe libgkfs.so load failed");
    }
}
