package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.C0YAO;
import X.C1181120gjT;
import Y.AActionS96S0101000_49;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CommodityGridManager implements ILynxCommodityGrid {
    public final CommodityGrid a;
    public final Lazy b;
    public final Lazy c;

    public final CommodityGridData LIZ() {
        return (CommodityGridData) this.b.getValue();
    }

    public final List<Disposable> LIZIZ() {
        return (List) this.c.getValue();
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    public CommodityGridManager(CommodityGrid commodityGrid) {
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        this.a = commodityGrid;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 246));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(973));
    }

    @Override // X.InterfaceC873960YAd
    public final void setSessionId(String str) throws NumberFormatException {
        if (str != null && str.length() != 0) {
            int i = Integer.parseInt(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSessionIdFromLynx(");
            sb.append(i);
            sb.append(')');
            C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
            LIZ().LJII(i);
        }
    }

    public final <T> T LIZLLL(JavaOnlyMap javaOnlyMap, Class<T> cls) {
        C1181120gjT.LIZLLL("SearchListManager", "transFromMap(" + javaOnlyMap + ", " + cls + ')');
        try {
            return (T) GsonUtil.fromJson(GsonUtil.toJson(javaOnlyMap), (Class) cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.com216.com217", "tra5fma", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchListManager", "transFormMap(" + javaOnlyMap + ", " + cls + ')', e);
            return null;
        }
    }

    public final <T> void LIZJ(JavaOnlyMap javaOnlyMap, Class<T> cls, Function1<? super T, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transAsync(");
        sb.append(javaOnlyMap);
        sb.append(", ");
        sb.append(cls);
        sb.append(", ");
        sb.append(function1);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        Disposable disposableLJJIJIIJI = Flowable.LJIL(javaOnlyMap).map(new AFunctionS480S0100000_49(new ALambdaS521S0200000_49(this, (CommodityGridManager) cls, 51), 10)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS136S0100000_49((Function1) new ALambdaS893S0100000_9((Function1) function1, 1029), 86), new AConsumerS136S0100000_49((Function1) AFLambdaS356S0000000_4.get$arr$(620), 86), new AActionS96S0101000_49(LIZIZ().size(), this, 0));
        List<Disposable> listLIZIZ = LIZIZ();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        listLIZIZ.add(disposableLJJIJIIJI);
    }
}
