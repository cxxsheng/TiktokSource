package com.bytedance.libcore.perfcollector;

import X.C1274580jAD;
import X.C1274860jAf;
import X.InterfaceC1260660inl;
import X.InterfaceC1260680inn;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.libcore.datastore.MethodStackType;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.scalpel.protos.BinderInfo;
import com.bytedance.scalpel.protos.MethodStack;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.protos.TimeStampRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ScalpelBinderPerfCollector extends C1274580jAD {
    public static InterfaceC1260680inn LJII;
    public static final ScalpelBinderPerfCollector LIZIZ = new ScalpelBinderPerfCollector();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(148));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(154));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(150));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(151));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(153));
    public static C1274860jAf LJIIIIZZ = new C1274860jAf(AFLambdaS325S0000000_27.get$arr$(149));

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJI.getValue()).init();
    }

    public static void LJII(InterfaceC1260660inl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJII == null) {
            listener.onRefreshEnd();
            return;
        }
        ((CopyOnWriteArrayList) LIZLLL.getValue()).add(listener);
        InterfaceC1260680inn interfaceC1260680inn = LJII;
        if (interfaceC1260680inn != null) {
            interfaceC1260680inn.LIZ();
        }
    }

    @Override // X.C1274580jAD
    public final ScalpelPerfConfigItem LIZIZ(String threadName) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        if (Intrinsics.areEqual(threadName, "main")) {
            return ((ScalpelPerfDataConfig) LJ.getValue()).getMainThreadConfig();
        }
        return ((ScalpelPerfDataConfig) LJ.getValue()).getSubThreadConfig();
    }

    @Override // X.C1274580jAD, X.InterfaceC1273540j8X
    public final void LIZLLL(List<Object> perfInfoList, boolean z) {
        Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
        if (z) {
            return;
        }
        LJII(new InterfaceC1260660inl() { // from class: X.0jAQ
            @Override // X.InterfaceC1260660inl
            public final void onRefreshEnd() {
            }
        });
    }

    public static List LJI(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            BinderInfo binderInfo = (BinderInfo) it.next();
            LongRange longRange = new LongRange(j, j2);
            long first = longRange.getFirst();
            long last = longRange.getLast();
            Long l = binderInfo.timeInfo.startWallTime;
            Intrinsics.checkNotNullExpressionValue(l, "_binderInfo.timeInfo.startWallTime");
            long jLongValue = l.longValue();
            if (first > jLongValue || jLongValue > last) {
                long first2 = longRange.getFirst();
                long last2 = longRange.getLast();
                Long l2 = binderInfo.timeInfo.endWallTime;
                Intrinsics.checkNotNullExpressionValue(l2, "_binderInfo.timeInfo.endWallTime");
                long jLongValue2 = l2.longValue();
                if (first2 > jLongValue2 || jLongValue2 > last2) {
                }
            }
            arrayList.add(binderInfo);
        }
        return arrayList;
    }

    public final void LJFF(final int i, final String interfaceName, final String str, final long j, final long j2) {
        final String str2 = null;
        final String str3 = "main";
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        LIZJ(new Function0<Unit>() { // from class: com.bytedance.libcore.perfcollector.ScalpelBinderPerfCollector$addBinderInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ScalpelBinderPerfCollector scalpelBinderPerfCollector;
                Lazy lazy;
                String strReplace$default;
                List listSplit$default;
                List listReversed;
                long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.uptimeMillis() - j);
                BinderInfo.Builder builder = new BinderInfo.Builder();
                String str4 = interfaceName;
                int i2 = i;
                String str5 = str;
                String str6 = str3;
                String str7 = str2;
                long j3 = j;
                long j4 = j2;
                builder.interface_name = str4;
                builder.transact_code = Integer.valueOf(i2);
                if (str5 == null) {
                    str5 = "";
                }
                builder.transact_name = str5;
                builder.thread_name = str6;
                TimeInfo.Builder builder2 = new TimeInfo.Builder();
                builder2.start_wall_time = Long.valueOf(j3);
                builder2.start_cpu_time = Long.valueOf(j3);
                long j5 = j3 + j4;
                builder2.end_wall_time = Long.valueOf(j5);
                builder2.end_cpu_time = Long.valueOf(j5);
                builder.time_info = builder2.build();
                TimeStampRange.Builder builder3 = new TimeStampRange.Builder();
                builder3.start_timestamp = Long.valueOf(jCurrentTimeMillis);
                builder3.end_timestamp = Long.valueOf(j4 + jCurrentTimeMillis);
                builder.time_stamp_range = builder3.build();
                if (!TextUtils.isEmpty(str7)) {
                    MethodStack.Builder builder4 = new MethodStack.Builder();
                    builder4.stack_type = Integer.valueOf(MethodStackType.PrimitiveType.getValue());
                    builder4.time = Long.valueOf(jCurrentTimeMillis);
                    builder4.thread_name = "main";
                    if (str7 != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str7, " at ", "", false, 4, (Object) null)) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strReplace$default, new String[]{"\n"}, false, 0, 6, (Object) null)) != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listSplit$default)) != null) {
                        Iterator it = listReversed.iterator();
                        while (it.hasNext()) {
                            builder4.methods.add(it.next());
                        }
                    }
                    builder.stack = builder4.build();
                }
                BinderInfo binderInfoBuild = builder.build();
                String str8 = str3;
                long j6 = j2;
                while (true) {
                    scalpelBinderPerfCollector = ScalpelBinderPerfCollector.LIZIZ;
                    scalpelBinderPerfCollector.getClass();
                    lazy = ScalpelBinderPerfCollector.LIZJ;
                    if (((CopyOnWriteArrayList) lazy.getValue()).size() < 100) {
                        break;
                    }
                    CollectionsKt__MutableCollectionsKt.removeFirstOrNull((CopyOnWriteArrayList) lazy.getValue());
                }
                ((CopyOnWriteArrayList) lazy.getValue()).add(binderInfoBuild);
                ScalpelPerfConfigItem scalpelPerfConfigItemLIZIZ = scalpelBinderPerfCollector.LIZIZ(str8);
                if (j6 >= scalpelPerfConfigItemLIZIZ.getMinWallTime() && j6 >= scalpelPerfConfigItemLIZIZ.getMinCpuTime()) {
                    PerfInfoType perfInfoType = PerfInfoType.TypeBinder;
                    Intrinsics.checkNotNullExpressionValue(binderInfoBuild, "this");
                    PerfDataManager.LIZIZ(jCurrentTimeMillis + j6, perfInfoType, binderInfoBuild);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
