package com.ss.android.ugc.aweme.album.performance;

import X.C1G59;
import X.C2274461DtZ;
import X.C418110GKw;
import X.InterfaceC1017790cU2;
import android.app.Activity;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class PreCreateViewManager {
    public static final HashMap<Integer, List<View>> LIZ = new HashMap<>(2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(97));

    public static void LIZ(Activity context, final int i) {
        View viewLIZ;
        int size;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            return;
        }
        List<View> list = LIZ.get(Integer.valueOf(R.layout.__res_0x7f0d1d1a));
        if (list != null && (size = list.size()) > 0) {
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PreCreateViewManager:startPreCreateView] has cache size:");
            sb.append(size);
            sb.append(" id:");
            sb.append(R.layout.__res_0x7f0d1d1a);
            C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C2274461DtZ.LIZ(context, new ALambdaS541S0200000_16(objectRef, (Ref.ObjectRef<InterfaceC1017790cU2>) context, (Activity) 27));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i2 = 0; i2 < i; i2++) {
            System.currentTimeMillis();
            InterfaceC1017790cU2 interfaceC1017790cU2 = (InterfaceC1017790cU2) objectRef.element;
            if (interfaceC1017790cU2 != null && (viewLIZ = interfaceC1017790cU2.LIZ(R.layout.__res_0x7f0d1d1a)) != null) {
                HashMap<Integer, List<View>> map = LIZ;
                synchronized (map) {
                    Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d1d1a);
                    List<View> arrayList = map.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(numValueOf, arrayList);
                    }
                    arrayList.add(viewLIZ);
                }
            }
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        CreativeMonitorExperiment.LJII("pre_create_album_item_view", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.performance.PreCreateViewManager$startPreCreateView$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis2 - jCurrentTimeMillis);
                return Unit.INSTANCE;
            }
        });
    }
}
