package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.C0VMD;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.service.VerifyFaceLiveResponse;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class VerifyFaceLiveTransformer implements MaybeOnSubscribe<VerifyFaceLiveResponse> {
    public final C0VMD LIZ;
    public final Gson LIZIZ;

    public VerifyFaceLiveTransformer(C0VMD request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
        this.LIZIZ = GsonHolder.LIZIZ().getGson();
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<VerifyFaceLiveResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        HashMap map = new HashMap();
        map.put("auth_ticket", this.LIZ.LIZIZ);
        map.put(Scene.SCENE_SERVICE, this.LIZ.LIZJ);
        map.put("mode", this.LIZ.LIZLLL);
        if (!TextUtils.isEmpty(this.LIZ.LIZ)) {
            map.put("verify_ticket", this.LIZ.LIZ);
        }
        if (!TextUtils.isEmpty(this.LIZ.LJ)) {
            map.put("flow", this.LIZ.LJ);
        }
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/safe/verify_auth_ticket/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V1M
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    JSONObject jSONObject;
                    if (baseApiResponse == null) {
                        emitter.onError(new NetworkException(-1, "no data", com.ss.android.ugc.aweme.account.business.common.Scene.TWO_STEP_AUTHENTICATION, Step.NONE, null, baseApiResponse));
                    } else if (baseApiResponse.success && (jSONObject = baseApiResponse.result) != null) {
                        emitter.onSuccess(GsonProtectorUtils.fromJson(this.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), VerifyFaceLiveResponse.class));
                    } else {
                        emitter.onError(new NetworkException(baseApiResponse.error, baseApiResponse.errorMsg, com.ss.android.ugc.aweme.account.business.common.Scene.TWO_STEP_AUTHENTICATION, Step.NONE, null, baseApiResponse));
                    }
                }
            });
        } else {
            NetworkProxyAccount.LIZ.getClass();
            NetworkProxyAccount.LJII("/passport/safe/verify_auth_ticket/", map).LJIILL(new AFunctionS452S0100000_19(this, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(emitter, (MaybeEmitter<VerifyFaceLiveResponse>) 164), 53), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(emitter, (MaybeEmitter<VerifyFaceLiveResponse>) 165), 53));
        }
    }
}
