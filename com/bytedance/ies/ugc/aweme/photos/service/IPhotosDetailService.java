package com.bytedance.ies.ugc.aweme.photos.service;

import X.InterfaceC1074520dxX;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* loaded from: classes18.dex */
public interface IPhotosDetailService {
    void LIZ(SlidesStartContext slidesStartContext, IEnterResultHandler iEnterResultHandler);

    boolean LIZIZ(Aweme aweme);

    ISlidesSharePlayerManager LIZJ();

    InterfaceC1074520dxX LIZLLL();

    <IVM> Lazy<IVM> LJ(KClass<IVM> kClass, Function0<? extends ChainLifecycleOwner> function0);

    List<IInterceptor> getRouteInterceptors();
}
