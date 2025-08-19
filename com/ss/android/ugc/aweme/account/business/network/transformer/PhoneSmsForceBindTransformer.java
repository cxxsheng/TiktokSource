package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794070Uyg;
import X.C0V19;
import X.C0V4L;
import X.C0V5I;
import X.C793650Uy0;
import X.C794200Uyt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsForceBindFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PhoneSmsForceBindTransformer implements MaybeOnSubscribe<C0V19<C794200Uyt>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final HashMap<String, String> LJ;

    public final void LIZ(HashMap<String, String> map) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, this.LJ);
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map2);
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794200Uyt>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJIFFI(this.LIZJ, this.LIZLLL, this.LIZIZ, UserApi.LIZ(), new AbstractC794070Uyg() { // from class: com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindTransformer.subscribe.1
            public final Lazy c;

            @Override // X.AbstractC795540V2n
            public final void LJ(BaseApiResponse baseApiResponse) {
                int i;
                String str;
                T t2;
                JSONObject jSONObject;
                C0V19 c0v19 = (C0V19) baseApiResponse;
                MaybeEmitter<C0V19<C794200Uyt>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    i = c0v19.error;
                } else {
                    i = -10000;
                }
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.PHONE_FORCE_BIND;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794200Uyt> c0v19) {
                if (c0v19 != null) {
                    PhoneSmsForceBindTransformer phoneSmsForceBindTransformer = PhoneSmsForceBindTransformer.this;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "success");
                    phoneSmsForceBindTransformer.LIZ(map);
                    emitter.onSuccess(c0v19);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.PHONE_FORCE_BIND, null, c0v19));
                }
                emitter.onComplete();
            }

            {
                this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(PhoneSmsForceBindTransformer.this, 188));
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794200Uyt> c0v19, int i) {
                String str;
                T t2;
                JSONObject jSONObject;
                String str2;
                if (i != 1057) {
                    PhoneSmsForceBindTransformer phoneSmsForceBindTransformer = PhoneSmsForceBindTransformer.this;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "fail");
                    map.put("error_code", String.valueOf(i));
                    if (c0v19 == null || (str2 = c0v19.errorMsg) == null) {
                        str2 = "";
                    }
                    map.put("fail_info", str2);
                    phoneSmsForceBindTransformer.LIZ(map);
                } else {
                    BaseAccountFlowFragment baseAccountFlowFragment = PhoneSmsForceBindTransformer.this.LIZ;
                    HashMap map2 = new HashMap();
                    PhoneSmsForceBindTransformer phoneSmsForceBindTransformer2 = PhoneSmsForceBindTransformer.this;
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    phoneSmsForceBindTransformer2.LIZ.appendCommonParams(c793650Uy0, phoneSmsForceBindTransformer2.LJ);
                    C0V5I.LIZIZ(phoneSmsForceBindTransformer2.LIZ, c793650Uy0);
                    map2.putAll(c793650Uy0.LIZ);
                    C0V5I.LIZ(baseAccountFlowFragment, map2);
                }
                MaybeEmitter<C0V19<C794200Uyt>> maybeEmitter = emitter;
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.PHONE_FORCE_BIND;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }
        });
    }

    public PhoneSmsForceBindTransformer(PhoneSmsForceBindFragment fragment, String profileKey, String phoneNumber, String smsCode, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        this.LIZ = fragment;
        this.LIZIZ = profileKey;
        this.LIZJ = phoneNumber;
        this.LIZLLL = smsCode;
        this.LJ = map;
    }
}
