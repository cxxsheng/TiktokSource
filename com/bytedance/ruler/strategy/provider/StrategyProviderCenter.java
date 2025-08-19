package com.bytedance.ruler.strategy.provider;

import X.C0HJB;
import X.C721202kx;
import X.C722602lB;
import X.InterfaceC721802l3;
import X.InterfaceC724402lT;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class StrategyProviderCenter {
    public static final TreeSet<InterfaceC724402lT> LIZ = SetsKt__SetsJVMKt.sortedSetOf(new Comparator<InterfaceC724402lT>() { // from class: X.02lU
        @Override // java.util.Comparator
        public final int compare(InterfaceC724402lT interfaceC724402lT, InterfaceC724402lT interfaceC724402lT2) {
            int iPriority;
            InterfaceC724402lT interfaceC724402lT3 = interfaceC724402lT;
            InterfaceC724402lT interfaceC724402lT4 = interfaceC724402lT2;
            int iPriority2 = 0;
            if (interfaceC724402lT3 != null) {
                iPriority = interfaceC724402lT3.priority();
            } else {
                iPriority = 0;
            }
            if (interfaceC724402lT4 != null) {
                iPriority2 = interfaceC724402lT4.priority();
            }
            return iPriority - iPriority2;
        }
    }, new InterfaceC724402lT[0]);

    public static void LIZ() {
        InterfaceC721802l3 interfaceC721802l3;
        final ArrayList arrayList = new ArrayList();
        TreeSet<InterfaceC724402lT> treeSet = LIZ;
        synchronized (treeSet) {
            Iterator<InterfaceC724402lT> it = treeSet.iterator();
            while (it.hasNext()) {
                InterfaceC724402lT next = it.next();
                long jCurrentTimeMillis = System.currentTimeMillis();
                JsonObject jsonObjectStrategies = next.strategies();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C722602lB c722602lB = C721202kx.LIZIZ;
                if (c722602lB != null && (interfaceC721802l3 = c722602lB.LJIIIIZZ) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("time", jCurrentTimeMillis2 - jCurrentTimeMillis);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", next.name());
                    interfaceC721802l3.monitorEvent("ruler_strategy_init_time", jSONObject2, null, jSONObject);
                }
                if (jsonObjectStrategies != null) {
                    arrayList.add(jsonObjectStrategies);
                }
            }
        }
        EventCenter.LIZJ("com.bytedance.ruler.strategy.store.StrategyStore.updateStrategies", new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.provider.StrategyProviderCenter$update$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                List<RuleModel> list = StrategyStore.LIZ;
                StrategyStore.LJII(arrayList);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.Set] */
    public static void LIZIZ(long j) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        TreeSet<InterfaceC724402lT> treeSet = LIZ;
        synchronized (treeSet) {
            Object objClone = treeSet.clone();
            if (objClone != null) {
                objectRef.element = (Set) objClone;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Set<com.bytedance.ruler.strategy.provider.StrategyProvider>");
            }
        }
        EventCenter.LIZJ("com.bytedance.ruler.strategy.store.StrategyStore.updateStrategiesV2", new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.provider.StrategyProviderCenter$updateV2$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                List<RuleModel> list = StrategyStore.LIZ;
                Set set = (Set) objectRef.element;
                if (set == null) {
                    Intrinsics.throwNpe();
                }
                StrategyStore.LJIIIIZZ(set);
                return Unit.INSTANCE;
            }
        });
        TransmitHandler transmitHandler = C0HJB.LIZ;
        C0HJB.LIZ(j, new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.provider.StrategyProviderCenter$updateV2$$inlined$runInBackground$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TreeSet<InterfaceC724402lT> treeSet2 = StrategyProviderCenter.LIZ;
                Iterator<InterfaceC724402lT> it = StrategyProviderCenter.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().update();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
