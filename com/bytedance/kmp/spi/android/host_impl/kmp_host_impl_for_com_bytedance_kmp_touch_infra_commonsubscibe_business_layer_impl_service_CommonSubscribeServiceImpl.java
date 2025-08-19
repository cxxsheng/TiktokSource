package com.bytedance.kmp.spi.android.host_impl;

import X.C0F9T;
import X.C0F9W;
import X.C389790F9y;
import X.C389870FAg;
import X.InterfaceC389700F9p;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeGetResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public final class kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribeServiceImpl implements ICommonSubscribeService {
    public static volatile kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribeServiceImpl LIZIZ;
    public final /* synthetic */ C0F9W LIZ = new C0F9W();

    public static kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribeServiceImpl LJJLIIJ() {
        if (LIZIZ == null) {
            synchronized (kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final boolean LIZIZ(boolean z) {
        return this.LIZ.LIZIZ(z);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final boolean LJII(boolean z) {
        return this.LIZ.LJII(z);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final void LJJ(C389870FAg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJJ(listener);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final void LJJIZ(C389870FAg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJJIZ(listener);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final void LJJL(String str, InterfaceC389700F9p<SubscribeGetResponse> interfaceC389700F9p) {
        this.LIZ.LJJL(str, interfaceC389700F9p);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    @Deprecated(message = "use requestSubscribeSet()")
    public final Deferred LJJLIIIJLLLLLLLZ(SubscribeSetRequest request, C389790F9y c389790F9y) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ.getClass();
        return C0F9T.LIZ(request, c389790F9y);
    }
}
