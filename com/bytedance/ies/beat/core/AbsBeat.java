package com.bytedance.ies.beat.core;

import X.C1D5L;
import X.C1D67;
import X.C1D69;
import X.C1D6J;
import X.C1D6S;
import X.C20466914w4;
import X.InterfaceC2254491D5w;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public abstract class AbsBeat implements InterfaceC2254491D5w {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final C1D6S LIZLLL;

    public abstract C1D69 LIZ();

    @Override // X.InterfaceC2254491D5w
    public final C1D6S getConfig() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2254491D5w
    public String getId() {
        return this.LIZJ;
    }

    public final C1D69 LIZJ() {
        return (C1D69) this.LIZ.getValue();
    }

    public final boolean LIZIZ() {
        Intrinsics.checkNotNullParameter(this, "beat");
        if ((!StringsKt__StringsKt.isBlank(getId())) && LIZJ().isAvailable()) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        Intrinsics.checkNotNullParameter(this, "beat");
        String beatId = getId();
        Intrinsics.checkNotNullParameter(beatId, "beatId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset beat, beatId=");
        sb.append(beatId);
        C1D6J.LIZLLL(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("beat_biz_");
        sb2.append(beatId);
        C20466914w4.LIZ(StringBuilderCache.release(sb2)).clear();
        C1D69 parent = LIZJ();
        Intrinsics.checkNotNullParameter(parent, "parent");
        ArrayList arrayList = new ArrayList();
        C1D67.LIZ(arrayList, parent);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (!arrayList2.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("reset custom rule, count=");
            sb3.append(arrayList2.size());
            C1D6J.LIZLLL(StringBuilderCache.release(sb3));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((C1D5L) it2.next()).reset();
            }
        }
    }

    public AbsBeat(C1D6S config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = config;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 12));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 13));
        this.LIZIZ = lazy;
        this.LIZJ = (String) lazy.getValue();
    }
}
