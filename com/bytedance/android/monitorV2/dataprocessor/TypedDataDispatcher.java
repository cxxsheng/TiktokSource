package com.bytedance.android.monitorV2.dataprocessor;

import X.InterfaceC2214281Beh;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.executor.HybridMonitorSingleExecutor;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TypedDataDispatcher {
    public final String LIZ = "DataProcessorManager";
    public boolean LIZIZ = true;
    public final HashMap<DataType, InterfaceC2214281Beh> LIZJ;
    public final HashMap<DataType, List<Object>> LIZLLL;

    public enum DataType {
        WEB_VIEW,
        LYNX_VIEW,
        REPORT_DATA
    }

    public final void LIZLLL() {
        Lazy lazy = HybridMonitorSingleExecutor.LIZ;
        HybridMonitorSingleExecutor.LIZ(new ALambdaS878S0100000_47(this, 16));
    }

    public TypedDataDispatcher() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "TypedDataDispatcher_<init>_mainHandler");
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
    }

    public final void LIZJ(DataType dataType, Object obj) {
        if (this.LIZJ.containsKey(dataType)) {
            InterfaceC2214281Beh interfaceC2214281Beh = this.LIZJ.get(dataType);
            Intrinsics.checkNotNull(interfaceC2214281Beh);
            interfaceC2214281Beh.LIZ(obj);
            return;
        }
        throw new UnsupportedOperationException("not found processor");
    }

    public final void LIZIZ(DataType dataType, Object obj) {
        if (obj == null) {
            return;
        }
        if (this.LIZIZ) {
            List<Object> list = this.LIZLLL.get(dataType);
            if (list != null) {
                list.add(obj);
            } else {
                this.LIZLLL.put(dataType, CollectionsKt__CollectionsKt.arrayListOf(obj));
            }
            List<Object> list2 = this.LIZLLL.get(dataType);
            if (list2 != null && list2.size() > 1000) {
                LIZLLL();
                MonitorLog.e(this.LIZ, dataType + " pending list is too large! current size has more than 1000");
                return;
            }
            return;
        }
        LIZJ(dataType, obj);
    }

    public final void LIZ(DataType dataType, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        if (z) {
            Lazy lazy = HybridMonitorSingleExecutor.LIZ;
            HybridMonitorSingleExecutor.LIZ(new ALambdaS320S0300000_47(this, dataType, obj, 1));
        } else {
            LIZIZ(dataType, obj);
        }
    }
}
