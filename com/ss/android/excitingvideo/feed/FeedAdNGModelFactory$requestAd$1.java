package com.ss.android.excitingvideo.feed;

import X.C0LTT;
import X.C21465218sh;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.tt.miniapphost.ad.flow.host.FlowAdService$requestAd$1$1;
import java.util.List;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class FeedAdNGModelFactory$requestAd$1 implements IAdRequestListener {
    public final /* synthetic */ C0LTT LIZ;
    public final /* synthetic */ C21465218sh LIZIZ;
    public final /* synthetic */ ExcitingAdParamsModel LIZJ;

    @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
    public final void success(List<BaseAd> list, Response response) {
        if (list == null || !(!list.isEmpty())) {
            error(4, "服务端没有返回广告", null, response);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedAdNGModelFactory$requestAd$1$success$1(list, this, response, this.LIZ, this.LIZIZ, this.LIZJ, null), 2, null);
        }
    }

    public FeedAdNGModelFactory$requestAd$1(FlowAdService$requestAd$1$1 flowAdService$requestAd$1$1, C21465218sh c21465218sh, ExcitingAdParamsModel excitingAdParamsModel) {
        this.LIZ = flowAdService$requestAd$1$1;
        this.LIZIZ = c21465218sh;
        this.LIZJ = excitingAdParamsModel;
    }

    @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
    public final void error(int i, String str, JSONObject jSONObject, Response response) {
        this.LIZ.onError(Integer.valueOf(i), str);
        ExcitingSdkMonitorUtils.monitorAdRequestError(this.LIZIZ, i, str, jSONObject, 5, this.LIZJ.isPreload());
    }
}
