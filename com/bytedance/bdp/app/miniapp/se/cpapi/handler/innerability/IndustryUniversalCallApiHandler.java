package com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability;

import X.AbstractC2300841Ev1;
import X.C2300831Ev0;
import android.app.Activity;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class IndustryUniversalCallApiHandler extends AbstractC2300841Ev1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndustryUniversalCallApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2300841Ev1
    public final void LIZ(C2300831Ev0 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            callbackInternalError("activity is null");
            return;
        }
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        String str = paramParser.LIZIZ;
        JSONObject jSONObject = paramParser.LIZJ;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        bdpAwemeService.callCJPayMethod(currentActivity, str, jSONObject, new ALambdaS934S0100000_50(this, 53), new ALambdaS948S0100000_11(this, 146));
    }
}
