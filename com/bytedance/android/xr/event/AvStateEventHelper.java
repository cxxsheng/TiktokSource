package com.bytedance.android.xr.event;

import com.bytedance.android.xrsdk.api.host.bus.IXQBus;
import com.bytedance.android.xrtc.host.bus.XQBusImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class AvStateEventHelper {
    public static final AvStateEventHelper LIZ = new AvStateEventHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AvStateEventHelper$xqBus$2) new Function0<IXQBus>() { // from class: com.bytedance.android.xr.event.AvStateEventHelper$xqBus$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IXQBus invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQBus.class, false);
            if (serviceFromMap != null) {
                return (IXQBus) serviceFromMap;
            }
            return XQBusImpl.LIZIZ();
        }
    });
}
