package com.bytedance.android.shopping.mall.homepage.tools;

import X.C591760N2t;
import X.InterfaceC589740Mxt;
import X.InterfaceC590720MzT;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class MallServiceUtil {
    public static final MallServiceUtil LIZ = new MallServiceUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MallServiceUtil$MallPluginCheck$2) new Function0<InterfaceC590720MzT>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallServiceUtil$MallPluginCheck$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC590720MzT invoke() {
            MallServiceUtil.LIZ.getClass();
            return C591760N2t.LIZIZ.getIHybridPluginService();
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MallServiceUtil$mallFrescoService$2) new Function0<InterfaceC589740Mxt>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallServiceUtil$mallFrescoService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC589740Mxt invoke() {
            MallServiceUtil.LIZ.getClass();
            return C591760N2t.LIZIZ.getIHybridHostFrescoService();
        }
    });

    public static InterfaceC590720MzT LIZ() {
        return (InterfaceC590720MzT) LIZIZ.getValue();
    }
}
