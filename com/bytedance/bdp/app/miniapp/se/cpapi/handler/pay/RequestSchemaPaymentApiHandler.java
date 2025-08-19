package com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay;

import X.AbstractC2226041Bxf;
import X.C0JTG;
import com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RequestSchemaPaymentApiHandler extends AbstractC2226041Bxf {
    public final PayService LIZIZ;
    public C0JTG LIZJ;
    public final Lazy LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestSchemaPaymentApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = (PayService) this.LIZ.getService(PayService.class);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 64));
        this.LJ = "weixin:";
        this.LJFF = "alipays:";
    }
}
