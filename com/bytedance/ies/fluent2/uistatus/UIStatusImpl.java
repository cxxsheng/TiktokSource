package com.bytedance.ies.fluent2.uistatus;

import X.C1AEZ;
import X.C1AFJ;
import X.C1AFQ;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.uistatus.UIStatusImpl;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UIStatusImpl<Item> implements C1AEZ<Item> {
    public final C1AFJ<Unit> LIZ;
    public final C1AFJ<Unit> LIZIZ;
    public final C1AFJ<Unit> LIZJ;

    @Override // X.C1AEZ
    public final C1AFJ<Unit> LJIIJ() {
        return this.LIZ;
    }

    public UIStatusImpl(ListCache<Item> uiListCache) {
        Intrinsics.checkNotNullParameter(uiListCache, "uiListCache");
        uiListCache.LJFF.LIZIZ(new ALambdaS930S0100000_46(this, 7)).LJI(new C1AFQ() { // from class: X.1AES
            @Override // X.C1AFQ
            public final void update(Object obj) {
                UIStatusImpl this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.LIZ.LJ(Unit.INSTANCE);
            }
        });
        uiListCache.LJFF.LIZIZ(AFLambdaS405S0000000_46.get$arr$(11)).LJI(new C1AFQ() { // from class: X.1AET
            @Override // X.C1AFQ
            public final void update(Object obj) {
                UIStatusImpl this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.LIZJ.LJ(Unit.INSTANCE);
            }
        });
        uiListCache.LJFF.LIZIZ(AFLambdaS405S0000000_46.get$arr$(12)).LJI(new C1AFQ() { // from class: X.1AEU
            @Override // X.C1AFQ
            public final void update(Object obj) {
                UIStatusImpl this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.LIZIZ.LJ(Unit.INSTANCE);
            }
        });
        this.LIZ = new C1AFJ<>(false);
        this.LIZIZ = new C1AFJ<>(false);
        this.LIZJ = new C1AFJ<>(false);
        new C1AFJ(false);
    }
}
