package com.bytedance.android.xr.utils;

import com.bytedance.android.xferrari.toast.IXQToastApi;
import com.bytedance.android.xr.impl.toast.XQToastImpl;
import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.bytedance.android.xrtc.host.applog.XrAppLogImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class XrApiUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((XrApiUtilsKt$xrApplog$2) new Function0<IXQAppLogApi>() { // from class: com.bytedance.android.xr.utils.XrApiUtilsKt$xrApplog$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IXQAppLogApi invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQAppLogApi.class, false);
            if (serviceFromMap != null) {
                return (IXQAppLogApi) serviceFromMap;
            }
            return XrAppLogImpl.LIZ();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((XrApiUtilsKt$xrToastUtils$2) new Function0<IXQToastApi>() { // from class: com.bytedance.android.xr.utils.XrApiUtilsKt$xrToastUtils$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IXQToastApi invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQToastApi.class, false);
            if (serviceFromMap != null) {
                return (IXQToastApi) serviceFromMap;
            }
            return XQToastImpl.LIZJ();
        }
    });

    public static final IXQAppLogApi LIZ() {
        return (IXQAppLogApi) LIZ.getValue();
    }
}
