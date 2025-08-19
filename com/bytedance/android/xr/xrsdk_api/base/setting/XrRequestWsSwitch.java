package com.bytedance.android.xr.xrsdk_api.base.setting;

import com.bytedance.android.xrtc.host.XrWsAbilityServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class XrRequestWsSwitch {
    public static final XrRequestWsSwitch LIZ = new XrRequestWsSwitch();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((XrRequestWsSwitch$WS_REQUEST_MAX_TIMES$2) new Function0<Integer>() { // from class: com.bytedance.android.xr.xrsdk_api.base.setting.XrRequestWsSwitch$WS_REQUEST_MAX_TIMES$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(XrWsAbilityServiceImpl.LJII().LIZLLL());
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((XrRequestWsSwitch$HTTP_REQUEST_MAX_TIMES$2) new Function0<Integer>() { // from class: com.bytedance.android.xr.xrsdk_api.base.setting.XrRequestWsSwitch$HTTP_REQUEST_MAX_TIMES$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(XrWsAbilityServiceImpl.LJII().LIZIZ());
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((XrRequestWsSwitch$WS_REQUEST_TIMEOUT_MILLIS$2) new Function0<Long>() { // from class: com.bytedance.android.xr.xrsdk_api.base.setting.XrRequestWsSwitch$WS_REQUEST_TIMEOUT_MILLIS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(XrWsAbilityServiceImpl.LJII().LIZJ());
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((XrRequestWsSwitch$HTTP_REQUEST_TIMEOUT_MILLIS$2) new Function0<Long>() { // from class: com.bytedance.android.xr.xrsdk_api.base.setting.XrRequestWsSwitch$HTTP_REQUEST_TIMEOUT_MILLIS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(XrWsAbilityServiceImpl.LJII().LJI());
        }
    });
}
