package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794380UzB;
import X.C0V19;
import X.C0V4L;
import X.C0V5I;
import X.C21060086t;
import X.C793650Uy0;
import X.C795070V0s;
import X.C796200V5b;
import X.C796440V5z;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PhoneBindTransformer implements MaybeOnSubscribe<C0V19<C795070V0s>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final HashMap<String, String> LIZLLL;

    public final void LIZ(HashMap<String, String> map) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, this.LIZLLL);
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer$subscribe$1] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C795070V0s>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJIIJ(this.LIZIZ, this.LIZJ, new LinkedHashMap(), new AbstractC794380UzB() { // from class: com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer.subscribe.1
            public final Lazy c;

            /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
            @Override // X.AbstractC795540V2n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(com.bytedance.sdk.account.api.call.BaseApiResponse r11) {
                /*
                    r10 = this;
                    r9 = r11
                    X.0V19 r9 = (X.C0V19) r9
                    if (r9 == 0) goto L45
                    int r3 = r9.error
                    java.lang.String r2 = r9.errorMsg
                    if (r2 != 0) goto Ld
                Lb:
                    java.lang.String r2 = ""
                Ld:
                    r1 = 1
                    java.lang.String r0 = "bindPhone"
                    X.C21060086t.LIZIZ(r1, r3, r0, r2)
                    io.reactivex.MaybeEmitter<X.0V19<X.0V0s>> r2 = r4
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r3 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    if (r9 == 0) goto L42
                    int r4 = r9.error
                L1b:
                    r8 = 0
                    if (r9 == 0) goto L40
                    java.lang.String r5 = r9.errorMsg
                L20:
                    com.ss.android.ugc.aweme.account.business.common.Scene r6 = com.ss.android.ugc.aweme.account.business.common.Scene.BIND_PHONE
                    com.ss.android.ugc.aweme.account.business.common.Step r7 = com.ss.android.ugc.aweme.account.business.common.Step.PHONE_BIND
                    if (r9 == 0) goto L34
                    T extends X.0V1A r0 = r9.LIZ
                    if (r0 == 0) goto L34
                    org.json.JSONObject r1 = r0.LIZLLL
                    if (r1 == 0) goto L34
                    java.lang.String r0 = "data"
                    org.json.JSONObject r8 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)
                L34:
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    r2.onError(r3)
                    io.reactivex.MaybeEmitter<X.0V19<X.0V0s>> r0 = r4
                    r0.onComplete()
                    return
                L40:
                    r5 = r8
                    goto L20
                L42:
                    r4 = -10000(0xffffffffffffd8f0, float:NaN)
                    goto L1b
                L45:
                    r3 = -1
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer.AnonymousClass1.LJ(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C795070V0s> c0v19) {
                if (c0v19 != null) {
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("enter_from", PhoneBindTransformer.this.LIZ.getEnterFrom());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_success", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer$subscribe$1", "onSuccess", "(Lcom/bytedance/sdk/account/api/call/MobileApiResponse;)V", "0");
                    C21060086t.LIZIZ(0, 0, "bindPhone", "");
                    PhoneBindTransformer.this.LIZ.getEnterFrom();
                    TextUtils.equals(C796440V5z.LJIILL, "authentication");
                    PhoneBindTransformer phoneBindTransformer = PhoneBindTransformer.this;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "success");
                    phoneBindTransformer.LIZ(map);
                    C796200V5b.LIZ().LIZJ = true;
                    emitter.onSuccess(c0v19);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.BIND_PHONE, Step.PHONE_BIND, null, c0v19));
                }
                emitter.onComplete();
            }

            {
                this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(PhoneBindTransformer.this, 187));
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C795070V0s> c0v19, int i) {
                int i2;
                String str;
                T t2;
                JSONObject jSONObject;
                String str2;
                if (C796200V5b.LIZ().LIZJ) {
                    FragmentActivity activity = PhoneBindTransformer.this.LIZ.getActivity();
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                String str3 = "";
                if (i != 1057) {
                    PhoneBindTransformer phoneBindTransformer = PhoneBindTransformer.this;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "fail");
                    map.put("error_code", String.valueOf(i));
                    if (c0v19 == null || (str2 = c0v19.errorMsg) == null) {
                        str2 = "";
                    }
                    map.put("fail_info", str2);
                    phoneBindTransformer.LIZ(map);
                } else {
                    BaseAccountFlowFragment baseAccountFlowFragment = PhoneBindTransformer.this.LIZ;
                    HashMap map2 = new HashMap();
                    PhoneBindTransformer phoneBindTransformer2 = PhoneBindTransformer.this;
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    phoneBindTransformer2.LIZ.appendCommonParams(c793650Uy0, phoneBindTransformer2.LIZLLL);
                    C0V5I.LIZIZ(phoneBindTransformer2.LIZ, c793650Uy0);
                    map2.putAll(c793650Uy0.LIZ);
                    C0V5I.LIZ(baseAccountFlowFragment, map2);
                }
                if (c0v19 != null) {
                    i2 = c0v19.error;
                    String str4 = c0v19.errorMsg;
                    if (str4 != null) {
                        str3 = str4;
                    }
                } else {
                    i2 = -1;
                }
                C21060086t.LIZIZ(1, i2, "bindPhone", str3);
                MaybeEmitter<C0V19<C795070V0s>> maybeEmitter = emitter;
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                Scene scene = Scene.BIND_PHONE;
                Step step = Step.PHONE_BIND;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject2, c0v19));
                emitter.onComplete();
            }
        });
    }

    public PhoneBindTransformer(BasePhoneSmsBindFragment fragment, String phoneNumber, String smsCode, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        this.LIZ = fragment;
        this.LIZIZ = phoneNumber;
        this.LIZJ = smsCode;
        this.LIZLLL = map;
    }
}
