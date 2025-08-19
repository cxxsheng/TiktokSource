package com.bytedance.android.shopping.mall.homepage.preload;

import X.InterfaceC588380Mvh;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallLynxCardUtil implements InterfaceC588380Mvh {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public MallLynxCardUtil(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 334));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 333));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 335));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 336));
    }

    @Override // X.InterfaceC588380Mvh
    public final ECLynxLoadType LIZ(int i) {
        Set set;
        if (ECLynxAnnieXService.LJ()) {
            Set set2 = (Set) this.LJ.getValue();
            if ((set2 != null && set2.contains(Integer.valueOf(i))) || ((set = (Set) this.LIZIZ.getValue()) != null && set.contains(Integer.valueOf(i)))) {
                return ECLynxLoadType.PRE_LOAD;
            }
        } else {
            Set set3 = (Set) this.LIZIZ.getValue();
            if (set3 != null && set3.contains(Integer.valueOf(i))) {
                return ECLynxLoadType.PRE_LOAD;
            }
        }
        if (ECLynxAnnieXService.LIZLLL()) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.LIZLLL.getValue();
            if (copyOnWriteArraySet != null && copyOnWriteArraySet.contains(Integer.valueOf(i))) {
                return ECLynxLoadType.PRE_CREATE_VIEW;
            }
        } else {
            CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) this.LIZJ.getValue();
            if (copyOnWriteArraySet2 != null && copyOnWriteArraySet2.contains(Integer.valueOf(i))) {
                return ECLynxLoadType.PRE_CREATE_VIEW;
            }
        }
        return ECLynxLoadType.DEFAULT;
    }
}
