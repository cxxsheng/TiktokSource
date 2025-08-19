package com.bytedance.ies.ugc.nunki.impl.schedule;

import X.C20171013pR;
import X.C800802xn;
import X.C800902xo;
import X.C818850VxY;
import X.InterfaceC1232500i4L;
import X.InterfaceC1295140jhN;
import X.InterfaceC20172013pb;
import X.InterfaceC778140UXp;
import com.ss.android.ugc.aweme.feed.quick.degrade.QUIModuleDegradeProxy;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiScheduleEngine implements InterfaceC1295140jhN, InterfaceC778140UXp {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(82));

    @Override // X.InterfaceC1295140jhN
    public final void init() {
        ((InterfaceC1232500i4L) C818850VxY.LIZ.LJI.getValue()).LIZ(this);
        C800902xo.LIZ.put("aweme_quick_module", new QUIModuleDegradeProxy());
    }

    @Override // X.InterfaceC1295140jhN
    public final void LIZIZ(Function0 originBlock) {
        Intrinsics.checkNotNullParameter(originBlock, "originBlock");
        NunkiScheduleType.DELAY.getNunkiScheduler().LIZIZ("feed_module_bind_new", originBlock, new C20171013pR(0));
    }

    @Override // X.InterfaceC778140UXp
    public void onEvent(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            NunkiScheduleType.DELAY.getNunkiScheduler().LIZJ();
        }
    }

    @Override // X.InterfaceC1295140jhN
    public final <R> void LIZ(String strategyKey, Function0<? extends R> originBlock) {
        Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
        Intrinsics.checkNotNullParameter(originBlock, "originBlock");
        C20171013pR c20171013pR = ((InterfaceC20172013pb) this.LIZ.getValue()).LIZ(strategyKey).LIZIZ;
        NunkiScheduleType type = c20171013pR.LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        type.getNunkiScheduler().LIZIZ(strategyKey, originBlock, c20171013pR);
    }

    @Override // X.InterfaceC1295140jhN
    public final Object LIZLLL(QUIModule t2, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(t2, "t");
        Map<String, Boolean> map = C800802xn.LIZ;
        Boolean boolValueOf = (Boolean) ((LinkedHashMap) map).get(key);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(((InterfaceC20172013pb) this.LIZ.getValue()).LIZ(key).LIZ);
            map.put(key, Boolean.valueOf(boolValueOf.booleanValue()));
        }
        if (boolValueOf.booleanValue() && (obj = ((LinkedHashMap) C800902xo.LIZ).get("aweme_quick_module")) != null) {
            return obj;
        }
        return t2;
    }

    @Override // X.InterfaceC1295140jhN
    public final <R> R LIZJ(String strategyKey, Function0<? extends R> insteadBlock, Function0<? extends R> originBlock) {
        Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
        Intrinsics.checkNotNullParameter(insteadBlock, "insteadBlock");
        Intrinsics.checkNotNullParameter(originBlock, "originBlock");
        C20171013pR c20171013pR = ((InterfaceC20172013pb) this.LIZ.getValue()).LIZ(strategyKey).LIZIZ;
        NunkiScheduleType type = c20171013pR.LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) type.getNunkiScheduler().LIZ(strategyKey, originBlock, insteadBlock, c20171013pR);
    }

    @Override // X.InterfaceC1295140jhN
    public final <R> R LJ(String strategyKey, R r, Function0<? extends R> originBlock) {
        Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
        Intrinsics.checkNotNullParameter(originBlock, "originBlock");
        C20171013pR c20171013pR = ((InterfaceC20172013pb) this.LIZ.getValue()).LIZ(strategyKey).LIZIZ;
        NunkiScheduleType type = c20171013pR.LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) type.getNunkiScheduler().LIZLLL(strategyKey, originBlock, r, c20171013pR);
    }
}
