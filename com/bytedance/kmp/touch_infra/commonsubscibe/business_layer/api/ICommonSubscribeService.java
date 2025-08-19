package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api;

import X.C389790F9y;
import X.C389870FAg;
import X.InterfaceC389700F9p;
import X.InterfaceC744602oj;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeGetResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import kotlin.Deprecated;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public interface ICommonSubscribeService extends InterfaceC744602oj {
    boolean LIZIZ(boolean z);

    boolean LJII(boolean z);

    void LJJ(C389870FAg c389870FAg);

    void LJJIZ(C389870FAg c389870FAg);

    void LJJL(String str, InterfaceC389700F9p<SubscribeGetResponse> interfaceC389700F9p);

    @Deprecated(message = "use requestSubscribeSet()")
    Deferred LJJLIIIJLLLLLLLZ(SubscribeSetRequest subscribeSetRequest, C389790F9y c389790F9y);
}
