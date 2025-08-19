package com.bytedance.android.shopping.orderlist.common.monitor.business;

import X.C0E0U;
import X.InterfaceC359500DwP;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS25S1110000_7;
import kotlin.jvm.internal.ALambdaS2S1120000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonBusinessMonitor {
    public final WeakReference<InterfaceC359500DwP> LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public long LJFF;
    public final Map<String, Integer> LJI;

    public final void LJ() {
        LIZJ("load_gul_success", new ALambdaS832S0100000_1(this, 36));
    }

    public final void LJI() {
        LIZJ("load_lynx_bridge_success", new ALambdaS832S0100000_1(this, 37));
    }

    public final void LJIIJJI() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-onUpScreenFinishNotFastMode", new ALambdaS838S0100000_7(this, 785));
    }

    public final void LIZLLL(final String str) {
        LIZJ("load_gul_fail", new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor$onGULLoadFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_msg", str));
            }
        });
    }

    public final void LJFF(final String str) {
        LIZJ("load_lynx_bridge_fail", new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor$onLynxBridgeLoadFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_msg", str));
            }
        });
    }

    public OrderCommonBusinessMonitor(WeakReference<InterfaceC359500DwP> reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZ = reporter;
        this.LJI = new LinkedHashMap();
    }

    public final void LIZ(String actionArea) {
        Intrinsics.checkNotNullParameter(actionArea, "actionArea");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-addActionInterceptInfo", new ALambdaS183S1100000_7(this, actionArea, 19));
    }

    public final void LIZIZ(Map map) {
        if (!this.LJI.isEmpty()) {
            map.putAll(this.LJI);
            ((LinkedHashMap) this.LJI).clear();
        }
    }

    public final void LJIIIZ(String requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-onRequestStartNotFastMode", new ALambdaS183S1100000_7(this, requestType, 21));
    }

    public final void LJIIJ(C0E0U silentRequestState) {
        Intrinsics.checkNotNullParameter(silentRequestState, "silentRequestState");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-onSilentRequestAllEnd", new ALambdaS532S0200000_7(this, silentRequestState, 154));
    }

    public final void LJIILIIL(String bridgeName) {
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        this.LIZJ = System.currentTimeMillis();
        LIZJ("use_bridge_start", new ALambdaS102S1000000_1(bridgeName, 4));
    }

    public final void LJIIL(final int i, final String bridgeName) {
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        LIZJ("use_bridge_end", new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor$useBridgeEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("bridge_name", bridgeName), TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.LIZJ)));
            }
        });
    }

    public final void LIZJ(String str, Function0<? extends Map<String, ? extends Object>> function0) {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-logForBusiness", new ALambdaS136S1200000_7(this, (OrderCommonBusinessMonitor) function0, (Function0<? extends Map<String, ? extends Object>>) str, (String) 11));
    }

    public final void LJIIIIZZ(String requestType, boolean z) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-onRequestEndNotFastMode", new ALambdaS25S1110000_7(z, this, requestType, 2));
    }

    public final void LJII(String requestType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.get(), "OrderCommonBusinessMonitor-onPageFinish", new ALambdaS2S1120000_7(this, requestType, z, z2, 2));
    }
}
