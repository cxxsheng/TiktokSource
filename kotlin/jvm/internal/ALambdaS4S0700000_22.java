package kotlin.jvm.internal;

import X.AbstractC912750Zkc;
import X.C435340GvR;
import X.C912690ZkW;
import X.C912700ZkX;
import X.C912740Zkb;
import X.C948300afx;
import X.C948390ag6;
import X.C948600agR;
import X.C948920agx;
import X.C949110ahG;
import X.C950360ajH;
import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ScheduleServiceManager;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceError;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceState;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.relaxframework.ViewPagerEventOffsetChange;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS4S0700000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0700000_22 aLambdaS4S0700000_22, Object obj) throws NumberFormatException {
        ViewPagerEventOffsetChange e = (ViewPagerEventOffsetChange) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        String str = e.getDetail().getOffset();
        Intrinsics.checkNotNullParameter(str, "str");
        double d = Double.parseDouble(str);
        int i = C949110ahG.LIZ;
        int iRint = (int) Math.rint(d);
        if (!((Boolean) ((Function0) aLambdaS4S0700000_22.l2).invoke()).booleanValue() || iRint == ((Number) ((Function0) aLambdaS4S0700000_22.l0).invoke()).intValue()) {
            C948390ag6 c948390ag6 = ((C948600agR) aLambdaS4S0700000_22.l3).LIZ.invoke().get(iRint);
            Intrinsics.checkNotNullExpressionValue(c948390ag6, "get(...)");
            C948390ag6 c948390ag62 = c948390ag6;
            int iLIZLLL = C948920agx.LIZLLL(((C948600agR) aLambdaS4S0700000_22.l3).LIZ.invoke(), new ALambdaS906S0100000_22(c948390ag62, 43));
            if (c948390ag62.LIZ != ((Function0) aLambdaS4S0700000_22.l4).invoke()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = c948390ag62.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("tab_name", str2);
                linkedHashMap.put("tab_order", Integer.valueOf(iLIZLLL + 1));
                linkedHashMap.put("switch_type", "slide");
                UtilsReportKt.LIZIZ("livesdk_live_trend_page_switch_tab_page", linkedHashMap, (InterfaceC948580agP) aLambdaS4S0700000_22.l1);
            }
            ((Function1) aLambdaS4S0700000_22.l5).invoke(AFLambdaS377S0000000_19.get$arr$(24));
            ((Function1) aLambdaS4S0700000_22.l6).invoke(new ALambdaS906S0100000_22(c948390ag62, 42));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0700000_22 aLambdaS4S0700000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((Ref.IntRef) aLambdaS4S0700000_22.l1).element++;
        if (result instanceof C912690ZkW) {
            ((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element = true;
            List list = (List) aLambdaS4S0700000_22.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((C435340GvR) aLambdaS4S0700000_22.l4);
            sb.append(": ");
            sb.append(((C912690ZkW) result).LIZ);
            list.add(StringBuilderCache.release(sb));
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.ERROR);
        } else {
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.ACTIVE);
        }
        if (((Ref.IntRef) aLambdaS4S0700000_22.l1).element == ((List) aLambdaS4S0700000_22.l5).size()) {
            if (((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element) {
                Function1 function1 = (Function1) aLambdaS4S0700000_22.l0;
                ServiceError serviceError = ServiceError.ACTIVATION_FAILED;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Some services failed to activate: ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS4S0700000_22.l2, ", ", null, null, 0, null, null, 62, null));
                function1.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb2), null));
            } else {
                ((Function1) aLambdaS4S0700000_22.l0).invoke(new C912740Zkb("All services activated successfully", 2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0700000_22 aLambdaS4S0700000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((Ref.IntRef) aLambdaS4S0700000_22.l1).element++;
        if (result instanceof C912690ZkW) {
            ((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element = true;
            List list = (List) aLambdaS4S0700000_22.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((C435340GvR) aLambdaS4S0700000_22.l4);
            sb.append(": ");
            sb.append(((C912690ZkW) result).LIZ);
            list.add(StringBuilderCache.release(sb));
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.ERROR);
        } else {
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.DEACTIVATED);
        }
        if (((Ref.IntRef) aLambdaS4S0700000_22.l1).element == ((List) aLambdaS4S0700000_22.l5).size()) {
            if (((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element) {
                Function1 function1 = (Function1) aLambdaS4S0700000_22.l0;
                ServiceError serviceError = ServiceError.UNKNOWN;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Some services failed to deactivate: ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS4S0700000_22.l2, ", ", null, null, 0, null, null, 62, null));
                function1.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb2), null));
            } else {
                ((Function1) aLambdaS4S0700000_22.l0).invoke(new C912740Zkb("All services deactivated successfully", 2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S0700000_22 aLambdaS4S0700000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((Ref.IntRef) aLambdaS4S0700000_22.l1).element++;
        if (result instanceof C912690ZkW) {
            ((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element = true;
            List list = (List) aLambdaS4S0700000_22.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((C435340GvR) aLambdaS4S0700000_22.l4);
            sb.append(": ");
            sb.append(((C912690ZkW) result).LIZ);
            list.add(StringBuilderCache.release(sb));
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.ERROR);
        } else {
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.DESTROYED);
        }
        if (((Ref.IntRef) aLambdaS4S0700000_22.l1).element == ((List) aLambdaS4S0700000_22.l5).size()) {
            if (((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element) {
                Function1 function1 = (Function1) aLambdaS4S0700000_22.l0;
                ServiceError serviceError = ServiceError.UNKNOWN;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Some services failed to destroy: ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS4S0700000_22.l2, ", ", null, null, 0, null, null, 62, null));
                function1.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb2), null));
            } else {
                ((Function1) aLambdaS4S0700000_22.l0).invoke(new C912740Zkb("All services destroyed successfully", 2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S0700000_22 aLambdaS4S0700000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((Ref.IntRef) aLambdaS4S0700000_22.l1).element++;
        if (result instanceof C912690ZkW) {
            ((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element = true;
            List list = (List) aLambdaS4S0700000_22.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((C435340GvR) aLambdaS4S0700000_22.l4);
            sb.append(": ");
            sb.append(((C912690ZkW) result).LIZ);
            list.add(StringBuilderCache.release(sb));
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.ERROR);
        } else {
            ((ScheduleServiceManager) aLambdaS4S0700000_22.l6).LJI((C435340GvR) aLambdaS4S0700000_22.l4, ServiceState.INITIALIZED);
        }
        if (((Ref.IntRef) aLambdaS4S0700000_22.l1).element == ((List) aLambdaS4S0700000_22.l5).size()) {
            if (((Ref.BooleanRef) aLambdaS4S0700000_22.l3).element) {
                Function1 function1 = (Function1) aLambdaS4S0700000_22.l0;
                ServiceError serviceError = ServiceError.INITIALIZATION_FAILED;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Some services failed to initialize: ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS4S0700000_22.l2, ", ", null, null, 0, null, null, 62, null));
                function1.invoke(new C912690ZkW(serviceError, StringBuilderCache.release(sb2), null));
            } else {
                ((Function1) aLambdaS4S0700000_22.l0).invoke(new C912740Zkb("All services initialized successfully", 2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S0700000_22 aLambdaS4S0700000_22, Object obj) {
        int iIntValue;
        ?? items = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        if (!Intrinsics.areEqual((Object) items, ((Ref.ObjectRef) aLambdaS4S0700000_22.l4).element)) {
            ?? linkedHashMap = new LinkedHashMap();
            ?? LJIIJJI = C948920agx.LJIIJJI(new Integer[0]);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS4S0700000_22.l3;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS4S0700000_22.l2;
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS4S0700000_22.l1;
            int i = 0;
            int i2 = 0;
            while (true) {
                IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                int size = items.size();
                Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
                if (i >= size) {
                    break;
                }
                Object obj2 = items.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "items[Int32.toInt(i)]");
                Object[] objArr = (Object[]) obj2;
                Object obj3 = objArr[1];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                ((Integer) obj3).intValue();
                Object obj4 = objArr[2];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.relax.relaxframework.ListItemProps");
                C948300afx c948300afx = (C948300afx) obj4;
                linkedHashMap.put(c948300afx.LIZ, Integer.valueOf(i));
                if (C950360ajH.LIZJ(c948300afx.LIZ, (Map) objectRef.element)) {
                    ArrayList arrayList = (ArrayList) objectRef2.element;
                    Object obj5 = ((Map) objectRef.element).get(c948300afx.LIZ);
                    Intrinsics.checkNotNull(obj5);
                    Object obj6 = arrayList.get(((Integer) obj5).intValue());
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj6).intValue();
                } else {
                    iIntValue = intRef.element;
                }
                C948920agx.LJIIJ(Integer.valueOf(iIntValue), LJIIJJI);
                i2 += iIntValue;
                i++;
            }
            ((Ref.ObjectRef) aLambdaS4S0700000_22.l3).element = linkedHashMap;
            ((Ref.ObjectRef) aLambdaS4S0700000_22.l4).element = items;
            ((Ref.ObjectRef) aLambdaS4S0700000_22.l2).element = LJIIJJI;
            ((Ref.IntRef) aLambdaS4S0700000_22.l0).element = i2;
            ((Function1) aLambdaS4S0700000_22.l6).invoke(AFLambdaS353S0000000_1.get$arr$(52));
            ((Function1) aLambdaS4S0700000_22.l5).invoke(AFLambdaS353S0000000_1.get$arr$(53));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0700000_22(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, List<String> list, C435340GvR c435340GvR, ScheduleServiceManager scheduleServiceManager, List<C912700ZkX> list2, Function1<? super AbstractC912750Zkc, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = intRef;
        this.l3 = intRef2;
        this.l2 = booleanRef;
        this.l4 = list;
        this.l6 = c435340GvR;
        this.l5 = scheduleServiceManager;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0700000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<ArrayList<Object[]>> objectRef2, Ref.ObjectRef<Map<String, Integer>> objectRef3, Ref.ObjectRef<ArrayList<Integer>> objectRef4, Ref.IntRef intRef, Function1<? super Function1<? super Integer, Integer>, Unit> function1, Function1<? super Function1<? super Integer, Integer>, Unit> function12, Ref.IntRef intRef2) {
        super(1);
        this.$t = intRef2;
        this.l4 = objectRef;
        this.l3 = objectRef2;
        this.l2 = objectRef3;
        this.l0 = objectRef4;
        this.l6 = intRef;
        this.l5 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0700000_22(Function0 function0, Function0<Boolean> function02, Function0<Integer> function03, C948600agR c948600agR, Function0<? extends TabItemKey> function04, InterfaceC948580agP interfaceC948580agP, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super TabItemKey, ? extends TabItemKey>, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = function0;
        this.l0 = function02;
        this.l3 = function03;
        this.l4 = c948600agR;
        this.l1 = function04;
        this.l5 = interfaceC948580agP;
        this.l6 = function1;
    }
}
