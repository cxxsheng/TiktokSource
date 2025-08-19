package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class SequenceStore {
    public volatile boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 231));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 230));

    public abstract void LIZ(Keva keva);

    public abstract void LIZIZ(Keva keva, Object obj);

    public final synchronized void LIZJ() {
        if (this.LIZ) {
            return;
        }
        try {
            Keva keva = (Keva) this.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(keva, "<get-repo>(...)");
            LIZ(keva);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.pac2.seq1", "syloseq", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LIZ = true;
    }
}
