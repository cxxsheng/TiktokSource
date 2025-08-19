package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives;

import X.C1675270taU;
import X.C1675390tag;
import X.C2049007td;
import X.C445801hd;
import X.C501030Je6;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTCustomContentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsAlienCardTemplateHolderFactory implements IAlienCardTemplateHolderFactory {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 281));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 284));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 282));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 285));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 283));

    public C445801hd LIZJ() {
        return null;
    }

    public C1675270taU LIZLLL() {
        return null;
    }

    public C501030Je6 LJFF() {
        return null;
    }

    public AbsACTCustomContentModule LJII() {
        return null;
    }

    public AbsACTCustomContentModule LJIIIIZZ() {
        return null;
    }

    public boolean LJIIJ(Aweme aweme) {
        return true;
    }

    public C2049007td LIZIZ() {
        return new C2049007td((Function1) null, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1675390tag LJ() {
        return new C1675390tag(null, 0 == true ? 1 : 0, 15);
    }

    public final C1675390tag LJIIIZ() {
        return (C1675390tag) this.LIZIZ.getValue();
    }

    public Map LJI(Aweme aweme, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return null;
    }
}
