package com.bytedance.bdp.app.interactgame.biz.api;

import X.AbstractC472900IZp;
import X.C472940IZt;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS78S0301000_11;
import kotlin.jvm.internal.ALambdaS82S0301000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CreateLoadSubPkgTaskHandler extends AbstractC472900IZp {
    public static final Object LIZIZ = new Object();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateLoadSubPkgTaskHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC472900IZp
    public final void LIZIZ(C472940IZt paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (TextUtils.isEmpty(paramParser.LIZIZ)) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "params 'name' is required", 20000, 99, "D").build());
            return;
        }
        Application applicationContext = this.LIZ.getApplicationContext();
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            LIZ();
            return;
        }
        int andIncrement = LIZJ.getAndIncrement();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(LIZIZ, 5);
        chainCreate.join(new ALambdaS587S0200000_11(applicationContext, schemeInfo, 5)).join(new ALambdaS78S0301000_11(paramParser, andIncrement, apiInvokeInfo, this, 1)).join(AFLambdaS424S0000000_11.get$arr$(1)).certain(new ALambdaS82S0301000_11(paramParser, andIncrement, apiInvokeInfo, this, 0)).start();
    }
}
