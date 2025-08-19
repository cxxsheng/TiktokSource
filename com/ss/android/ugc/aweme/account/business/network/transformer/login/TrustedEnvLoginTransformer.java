package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.AbstractC795020V0n;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C795340V1t;
import X.C795740V3h;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.TrustedEnvLoginTransformer;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TrustedEnvLoginTransformer extends AbstractC794300Uz3<C795340V1t> {
    public static boolean LJIIJ;
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final long LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final Lazy LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0V0m] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795340V1t> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        final C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/device/one_login/");
        BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJIJ(this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII, UserApi.LIZ(), new AbstractC795020V0n() { // from class: X.0V0m
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                c795740V3h.LIZIZ();
                if (c795340V1t != null) {
                    TrustedEnvLoginTransformer trustedEnvLoginTransformer = this.c;
                    trustedEnvLoginTransformer.getClass();
                    JSONObject jSONObjectLIZLLL = AbstractC794300Uz3.LIZLLL(c795340V1t);
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    BaseAccountFlowFragment baseAccountFlowFragment = trustedEnvLoginTransformer.LIZJ;
                    Intrinsics.checkNotNull(c793650Uy0);
                    baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "trustdevice_one_click"), TuplesKt.to("platform", trustedEnvLoginTransformer.LJIIIZ.getValue()), TuplesKt.to("login_last_platform", trustedEnvLoginTransformer.LJIIIZ.getValue()), TuplesKt.to("login_last_time", ProfileManager.VERSION), TuplesKt.to("trust_one_click_is_show", ProfileManager.VERSION)));
                    c793650Uy0.LJ(AccountMobHelper.LIZJ(trustedEnvLoginTransformer.LIZJ));
                    c793650Uy0.LJ(trustedEnvLoginTransformer.LIZIZ(jSONObjectLIZLLL));
                    c793650Uy0.LIZ(TrustedEnvLoginTransformer.LJIIJ ? 1 : 0, "is_push_verify_stage");
                    Map<String, String> map = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                    C0V2E.LIZJ(0, map);
                    emitter.onSuccess(c795340V1t);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.TRUSTED_ENV_LOGIN, null, c795340V1t));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                JSONObject jSONObject;
                JSONObject jSONObject2;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObject3;
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                TrustedEnvLoginTransformer trustedEnvLoginTransformer = this.c;
                trustedEnvLoginTransformer.getClass();
                C0V2E.LIZJ(1, trustedEnvLoginTransformer.LJFF(AbstractC794300Uz3.LIZLLL(c795340V1t)));
                if (c795340V1t == null || (jSONObject3 = c795340V1t.result) == null || (jSONObject = jSONObject3.optJSONObject("data")) == null) {
                    jSONObject = new JSONObject();
                }
                if ((i == 1091 || i == 1093) && c795340V1t != null && (jSONObject2 = c795340V1t.result) != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
                    jSONObject.put("sec_info", jSONObjectOptJSONObject.optString("sec_info"));
                }
                String str = null;
                C0VHR.LIZIZ(i, null, null, null);
                MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                if (c795340V1t != null) {
                    str = c795340V1t.errorMsg;
                }
                maybeEmitter.onError(new NetworkException(i, str, Scene.LOGIN, Step.TRUSTED_ENV_LOGIN, jSONObject, c795340V1t));
                emitter.onComplete();
                Lazy lazy2 = TrustedEnvStrategyExperiment.LIZ;
                TrustedEnvStrategyExperiment.LIZLLL(this.c.LIZLLL);
            }
        });
    }

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "trustdevice_one_click"), TuplesKt.to("platform", this.LJIIIZ.getValue()), TuplesKt.to("login_last_platform", this.LJIIIZ.getValue()), TuplesKt.to("login_last_time", ProfileManager.VERSION), TuplesKt.to("trust_one_click_is_show", ProfileManager.VERSION)));
        c793650Uy0.LJ(LIZ(jSONObject));
        c793650Uy0.LJ(AccountMobHelper.LIZJ(this.LIZJ));
        c793650Uy0.LIZ(LJIIJ ? 1 : 0, "is_push_verify_stage");
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustedEnvLoginTransformer(BaseAccountFlowFragment fragment, String secUid, String dTicket, int i, long j, String lastLoginPlatform, int i2) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(dTicket, "dTicket");
        Intrinsics.checkNotNullParameter(lastLoginPlatform, "lastLoginPlatform");
        this.LIZJ = fragment;
        this.LIZLLL = secUid;
        this.LJ = dTicket;
        this.LJFF = i;
        this.LJI = j;
        this.LJII = lastLoginPlatform;
        this.LJIIIIZZ = i2;
        LJIIJ = false;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, CameraPositionSearchWaitTime.DEFAULT));
    }
}
