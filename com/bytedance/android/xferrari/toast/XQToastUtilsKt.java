package com.bytedance.android.xferrari.toast;

import com.bytedance.android.xr.impl.toast.XQToastImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class XQToastUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((XQToastUtilsKt$XQToastUtils$2) new Function0<IXQToastApi>() { // from class: com.bytedance.android.xferrari.toast.XQToastUtilsKt$XQToastUtils$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IXQToastApi invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQToastApi.class, false);
            if (serviceFromMap != null) {
                return (IXQToastApi) serviceFromMap;
            }
            return XQToastImpl.LIZJ();
        }
    });

    public static final IXQToastApi LIZ() {
        return (IXQToastApi) LIZ.getValue();
    }
}
