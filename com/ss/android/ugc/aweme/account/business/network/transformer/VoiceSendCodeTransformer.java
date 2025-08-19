package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794140Uyn;
import X.C0V19;
import X.C0VFW;
import X.C425701eO;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.VoiceSendCodeTransformer;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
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
public final class VoiceSendCodeTransformer implements MaybeOnSubscribe<C0V19<C0VFW>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final Scene LJ;
    public final Step LJFF;
    public final Map<String, String> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final void onSuccessEvent() {
        String str;
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        String strValueOf = String.valueOf(this.LIZJ);
        if (this.LIZLLL) {
            str = "resend";
        } else {
            str = "user_click";
        }
        AccountMobHelper.LJIJ(baseAccountFlowFragment, strValueOf, str, "voice", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "success"), TuplesKt.to("phone_number_cnt", String.valueOf(((String) this.LJIIIIZZ.getValue()).length())), TuplesKt.to("phone_country", String.valueOf(C425701eO.LIZ(86, (String) this.LJII.getValue())))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Uyo] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C0VFW>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJIIJJI(this.LIZIZ, this.LIZJ, this.LJI, new AbstractC794140Uyn() { // from class: X.0Uyo
            @Override // X.AbstractC795540V2n
            public final void LJ(BaseApiResponse baseApiResponse) {
                int i;
                String str;
                int i2;
                MaybeEmitter<C0V19<C0VFW>> maybeEmitter = emitter;
                if (baseApiResponse != null) {
                    i = baseApiResponse.error;
                } else {
                    i = -10000;
                }
                String str2 = null;
                if (baseApiResponse != null) {
                    str = baseApiResponse.errorMsg;
                } else {
                    str = null;
                }
                VoiceSendCodeTransformer voiceSendCodeTransformer = this;
                maybeEmitter.onError(new NetworkException(i, str, voiceSendCodeTransformer.LJ, voiceSendCodeTransformer.LJFF, null, baseApiResponse));
                emitter.onComplete();
                VoiceSendCodeTransformer voiceSendCodeTransformer2 = this;
                if (baseApiResponse != null) {
                    i2 = baseApiResponse.error;
                    str2 = baseApiResponse.errorMsg;
                } else {
                    i2 = -1;
                }
                voiceSendCodeTransformer2.onFailureEvent(i2, str2);
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C0VFW> c0v19) {
                if (c0v19 != null) {
                    emitter.onSuccess(c0v19);
                    this.onSuccessEvent();
                } else {
                    MaybeEmitter<C0V19<C0VFW>> maybeEmitter = emitter;
                    VoiceSendCodeTransformer voiceSendCodeTransformer = this;
                    maybeEmitter.onError(new NetworkException(-1, "no data", voiceSendCodeTransformer.LJ, voiceSendCodeTransformer.LJFF, null, c0v19));
                    this.onFailureEvent(-1, null);
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C0VFW> c0v19, int i) throws JSONException {
                String str;
                T t2;
                JSONObject jSONObject;
                JSONObject jSONObjectOptJSONObject;
                String str2;
                C0VFW c0vfw;
                JSONObject jSONObject2 = new JSONObject();
                if (c0v19 == null || (c0vfw = (C0VFW) c0v19.LIZ) == null || (str = c0vfw.LJII) == null) {
                    str = "";
                }
                jSONObject2.put("next_url", str);
                if (i == 2030 || i == 2122) {
                    if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                        jSONObject2.put("data", jSONObjectOptJSONObject);
                    }
                    jSONObject2.put("url_path", "/passport/mobile/send_code/v1/");
                }
                jSONObject2.put("from_network_scene", "send_voice_code");
                MaybeEmitter<C0V19<C0VFW>> maybeEmitter = emitter;
                String str3 = null;
                if (c0v19 != null) {
                    str2 = c0v19.errorMsg;
                } else {
                    str2 = null;
                }
                VoiceSendCodeTransformer voiceSendCodeTransformer = this;
                maybeEmitter.onError(new NetworkException(i, str2, voiceSendCodeTransformer.LJ, voiceSendCodeTransformer.LJFF, jSONObject2, c0v19));
                emitter.onComplete();
                VoiceSendCodeTransformer voiceSendCodeTransformer2 = this;
                if (c0v19 != null) {
                    str3 = c0v19.errorMsg;
                }
                voiceSendCodeTransformer2.onFailureEvent(i, str3);
            }
        });
    }

    public final void onFailureEvent(int i, String str) {
        String str2;
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        String strValueOf = String.valueOf(this.LIZJ);
        if (this.LIZLLL) {
            str2 = "resend";
        } else {
            str2 = "user_click";
        }
        AccountMobHelper.LJIJ(baseAccountFlowFragment, strValueOf, str2, "voice", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "fail"), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("fail_info", String.valueOf(str)), TuplesKt.to("phone_number_cnt", String.valueOf(((String) this.LJIIIIZZ.getValue()).length())), TuplesKt.to("phone_country", String.valueOf(C425701eO.LIZ(86, (String) this.LJII.getValue())))));
    }

    public VoiceSendCodeTransformer(BaseAccountFlowFragment fragment, String phoneNumber, int i, boolean z, Scene scene, Step step, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = fragment;
        this.LIZIZ = phoneNumber;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = scene;
        this.LJFF = step;
        this.LJI = map;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 193));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 192));
    }
}
