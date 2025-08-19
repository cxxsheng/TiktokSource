package com.ss.android.ugc.aweme.feed.mensa.behavior.transform;

import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class MensaTransformParent {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 316));

    public boolean LIZ(MensaContext mContext, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        return false;
    }

    public abstract MensaTransformPhase LIZIZ();

    public abstract MensaTransformPriority LIZJ();

    public boolean LIZLLL() {
        return false;
    }

    public boolean LJ() {
        return false;
    }

    public abstract boolean LJFF(MensaContext mensaContext, Aweme aweme);

    public abstract boolean LJI(MensaContext mensaContext, Aweme aweme);
}
