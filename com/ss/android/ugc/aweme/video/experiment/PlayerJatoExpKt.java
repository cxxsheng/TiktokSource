package com.ss.android.ugc.aweme.video.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PlayerJatoExpKt {
    public static final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.pla47", "saf", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final <T> T LIZ(T t2, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            t2 = block.invoke();
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.pla47", "saf", "java/lang/Throwable", ProfileManager.VERSION);
            return t2;
        }
    }

    public static final <T> Lazy<T> LIZJ(final T t2, final Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<T>() { // from class: com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt$safeLazy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                try {
                    return initializer.invoke();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerJatoExpKt$safeLazy$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return t2;
                }
            }
        });
    }
}
