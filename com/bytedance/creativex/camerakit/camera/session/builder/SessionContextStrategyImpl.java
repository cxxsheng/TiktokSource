package com.bytedance.creativex.camerakit.camera.session.builder;

import X.C0RA8;
import X.C704650Rdk;
import X.C704740Rdt;
import X.InterfaceC699930RQu;
import X.InterfaceC704730Rds;
import X.InterfaceC704930ReC;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import java.lang.Enum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public final class SessionContextStrategyImpl<KEY extends Enum<KEY>> implements InterfaceC704730Rds {
    public final C0RA8<KEY> LIZ;
    public final C704650Rdk<KEY> LIZIZ;
    public final Map<InterfaceC704930ReC, SessionContextBuilderImpl<KEY>> LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC704730Rds
    public final Map<Class<InterfaceC704930ReC>, InterfaceC704930ReC> LIZIZ() {
        return (Map) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC704730Rds
    public final Function1<ICaptureSessionContext, ICaptureSessionContext> LIZJ(List<? extends InterfaceC704930ReC> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        if (keys.isEmpty()) {
            return null;
        }
        if (keys.size() == 1) {
            SessionContextBuilderImpl<KEY> sessionContextBuilderImplLIZLLL = LIZLLL((InterfaceC704930ReC) CollectionsKt___CollectionsKt.first((List) keys));
            if (sessionContextBuilderImplLIZLLL == null) {
                return null;
            }
            return new ALambdaS239S0300000_16(sessionContextBuilderImplLIZLLL, this, keys, (List<? extends InterfaceC704930ReC>) 0);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = keys.iterator();
        while (it.hasNext()) {
            SessionContextBuilderImpl<KEY> sessionContextBuilderImplLIZLLL2 = LIZLLL((InterfaceC704930ReC) it.next());
            if (sessionContextBuilderImplLIZLLL2 != null) {
                arrayList.add(sessionContextBuilderImplLIZLLL2);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return new ALambdaS239S0300000_16(arrayList, this, keys, (List<? extends InterfaceC704930ReC>) 1);
    }

    public final SessionContextBuilderImpl<KEY> LIZLLL(InterfaceC704930ReC interfaceC704930ReC) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZJ;
        Object c704740Rdt = linkedHashMap.get(interfaceC704930ReC);
        if (c704740Rdt == null) {
            Function1 function1 = this.LIZIZ.LIZ().LIZLLL.get(interfaceC704930ReC);
            if (function1 != null) {
                c704740Rdt = new C704740Rdt(false);
                function1.invoke(c704740Rdt);
            } else {
                c704740Rdt = null;
            }
            linkedHashMap.put(interfaceC704930ReC, c704740Rdt);
        }
        SessionContextBuilderImpl<KEY> sessionContextBuilderImpl = (SessionContextBuilderImpl) c704740Rdt;
        if (sessionContextBuilderImpl == null) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("strategy [");
            sb.append(interfaceC704930ReC);
            sb.append("] not found for session [");
            sb.append(this.LIZ);
            sb.append("], reducer won't be applied");
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        }
        return sessionContextBuilderImpl;
    }

    public SessionContextStrategyImpl(C0RA8<KEY> key, C704650Rdk<KEY> contextBuilderHolder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contextBuilderHolder, "contextBuilderHolder");
        this.LIZ = key;
        this.LIZIZ = contextBuilderHolder;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Map<Class<InterfaceC704930ReC>, ? extends InterfaceC704930ReC>>(this) { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextStrategyImpl$defaultStrategies$2
            public final /* synthetic */ SessionContextStrategyImpl<KEY> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Class<InterfaceC704930ReC>, ? extends InterfaceC704930ReC> invoke() {
                Set<InterfaceC704930ReC> setKeySet = this.this$0.LIZIZ.LIZ().LJ.keySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10)), 16));
                for (Object obj : setKeySet) {
                    linkedHashMap.put(obj.getClass(), obj);
                }
                return linkedHashMap;
            }
        });
    }

    @Override // X.InterfaceC704730Rds
    public final ICaptureSessionContext LIZ(C0RA8<?> targetKey, ICaptureSessionContext targetContext, ICaptureSessionContext sourceContext) {
        ICaptureSessionContext iCaptureSessionContextLIZLLL;
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Intrinsics.checkNotNullParameter(targetContext, "targetContext");
        Intrinsics.checkNotNullParameter(sourceContext, "sourceContext");
        C704740Rdt<KEY> c704740RdtLIZ = this.LIZIZ.LIZ();
        Set<? extends KProperty1<ICaptureSessionContext, ? extends Object>> set = (Set) ((LinkedHashMap) c704740RdtLIZ.LJI).get(targetKey);
        if (set != null && !set.isEmpty()) {
            iCaptureSessionContextLIZLLL = c704740RdtLIZ.LIZLLL(targetContext, sourceContext, set);
        } else {
            iCaptureSessionContextLIZLLL = targetContext;
        }
        new ALambdaS281S0300000_7(targetContext, iCaptureSessionContextLIZLLL, sourceContext, 77);
        CukaieManifest.LIZJ();
        return iCaptureSessionContextLIZLLL;
    }
}
