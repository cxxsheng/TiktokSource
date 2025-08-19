package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.C793650Uy0;
import X.C795340V1t;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OneKeyValidateTransformer extends AbstractC794300Uz3<C795340V1t> {
    public final BaseAccountFlowFragment LIZJ;
    public final PhoneNumberUtil.PhoneNumber LIZLLL;
    public final OneLoginPhoneBean LJ;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", "local_mobile"), TuplesKt.to("is_intermediate_process", ProfileManager.VERSION)));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0Uzh, com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyValidateTransformer$createAuthorizeAdapter$1] */
    @Override // io.reactivex.MaybeOnSubscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void subscribe(final io.reactivex.MaybeEmitter<X.C795340V1t> r20) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyValidateTransformer.subscribe(io.reactivex.MaybeEmitter):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyValidateTransformer(BaseAccountFlowFragment fragment, PhoneNumberUtil.PhoneNumber phone, OneLoginPhoneBean phoneBean) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        this.LIZJ = fragment;
        this.LIZLLL = phone;
        this.LJ = phoneBean;
    }
}
