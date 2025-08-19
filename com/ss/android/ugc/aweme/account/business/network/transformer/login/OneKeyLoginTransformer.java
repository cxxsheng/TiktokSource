package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794300Uz3;
import X.AbstractC794720Uzj;
import X.C0V0J;
import X.C0V1C;
import X.C778600UZj;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C794660Uzd;
import X.C795040V0p;
import X.C795230V1i;
import X.C795740V3h;
import X.C797950VBu;
import X.C798360VDj;
import X.C800460VLl;
import X.InterfaceC799770VIu;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyLoginConflictInterceptExp;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyTokenWaitPrefetchOpt;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OneKeyLoginTransformer extends AbstractC794300Uz3<C795040V0p> {
    public final BaseAccountFlowFragment LIZJ;
    public final OneLoginPhoneBean LIZLLL;
    public boolean LJ;
    public String LJFF;
    public boolean LJI;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final String LJI() {
        String from;
        if (!TextUtils.isEmpty(this.LIZLLL.getFrom()) && (from = this.LIZLLL.getFrom()) != null) {
            switch (from.hashCode()) {
                case -1429363305:
                    if (from.equals("telecom")) {
                        return "ChinaTelecom";
                    }
                    break;
                case -1068855134:
                    if (from.equals("mobile")) {
                        return "ChinaMobile";
                    }
                    break;
                case -944421142:
                    if (!from.equals("unicom_v2")) {
                        return "";
                    }
                    return "ChinaUnicom";
                case -840542575:
                    if (!from.equals("unicom")) {
                        return "";
                    }
                    return "ChinaUnicom";
            }
        }
        return "";
    }

    public final Map<String, String> LJII(JSONObject jSONObject) {
        Object obj;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("login_method", "one_click");
        pairArr[1] = TuplesKt.to("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
        pairArr[2] = TuplesKt.to("platform", "carrier_one_click");
        pairArr[3] = TuplesKt.to("carrier", this.LIZLLL.getFromMobLabel());
        boolean z = this.LJ;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("carrier_token_is_cache", obj);
        pairArr[5] = TuplesKt.to("carrier_token_cache_source", this.LJFF);
        if (!this.LJI) {
            str = "0";
        }
        pairArr[6] = TuplesKt.to("carrier_token_cache_is_prefetching", str);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        c793650Uy0.LJ(LIZIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        Object obj;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("login_method", "one_click");
        pairArr[1] = TuplesKt.to("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
        pairArr[2] = TuplesKt.to("platform", "carrier_one_click");
        pairArr[3] = TuplesKt.to("carrier", this.LIZLLL.getFromMobLabel());
        String str = "0";
        pairArr[4] = TuplesKt.to("is_intermediate_process", "0");
        if (!this.LJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("carrier_token_is_cache", obj);
        pairArr[6] = TuplesKt.to("carrier_token_cache_source", this.LJFF);
        if (this.LJI) {
            str = ProfileManager.VERSION;
        }
        pairArr[7] = TuplesKt.to("carrier_token_cache_is_prefetching", str);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0Uze, X.0Uzj] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C795040V0p> emitter) {
        String str;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        System.currentTimeMillis();
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/auth/one_login/");
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        c797950VBu.LIZLLL();
        final OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1 oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1 = new OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1(c795740V3h, this, emitter, this.LIZJ.getContext());
        boolean z = C795230V1i.LIZ;
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
        C795230V1i.LIZIZ(mapLIZ);
        oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1.LIZ = mapLIZ;
        C794660Uzd c794660Uzd = new C794660Uzd(oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1, this);
        InterfaceC799770VIu interfaceC799770VIuLJIIJJI = C800460VLl.LJIIJJI();
        ?? r9 = new AbstractC794720Uzj() { // from class: X.0Uze
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                ((OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1) oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1).LJIIIIZZ((C795040V0p) baseApiResponse);
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException, NumberFormatException {
                AbstractC794690Uzg abstractC794690Uzg = oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1;
                this.LIZLLL.getFrom();
                C0V1B c0v1b = new C0V1B();
                if (baseApiResponse != null) {
                    c0v1b.LIZ = baseApiResponse.logId;
                    c0v1b.LJIIIIZZ = 4;
                    c0v1b.LIZJ = String.valueOf(baseApiResponse.error);
                    c0v1b.LIZLLL = baseApiResponse.errorMsg;
                    JSONObject jSONObject = baseApiResponse.result;
                    if (jSONObject != null) {
                        c0v1b.LJI = jSONObject.optJSONObject("data");
                    }
                }
                ((OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1) abstractC794690Uzg).LJII(c0v1b);
            }
        };
        this.LJ = OneKeyLoginUtils.LJI();
        this.LJI = OneKeyLoginUtils.LJFF();
        String source = OneKeyLoginUtils.LIZJ();
        this.LJFF = source;
        boolean z2 = this.LJ;
        if (c797950VBu.LIZJ) {
            c797950VBu.LJIIJJI = z2;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        boolean z3 = c797950VBu.LIZJ;
        if (z3) {
            c797950VBu.LJIIL = source;
        }
        boolean z4 = this.LJI;
        if (z3) {
            c797950VBu.LJIILIIL = z4;
        }
        if (OneKeyLoginUtils.LJ()) {
            C778600UZj c778600UZjLIZ = OneKeyLoginUtils.LIZ();
            if (AccountOneKeyLoginConflictInterceptExp.LIZ()) {
                String mobile = this.LIZLLL.getMobile();
                if (c778600UZjLIZ != null) {
                    str = c778600UZjLIZ.LJ;
                } else {
                    str = null;
                }
                if (!OneKeyLoginUtils.LIZLLL(mobile, str)) {
                    c794660Uzd.LJ(new C0V1C("invalid mobile"));
                    return;
                }
            }
            if (c778600UZjLIZ == null) {
                return;
            }
            C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.LIZJ.requireContext());
            String str2 = c778600UZjLIZ.LIZ;
            String str3 = c778600UZjLIZ.LIZJ;
            String str4 = c778600UZjLIZ.LIZLLL;
            HashMap<String, String> mapLIZ2 = UserApi.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ2, "buildQueryLiteUserParams(...)");
            C795230V1i.LIZIZ(mapLIZ2);
            c0v0jCreateBDAccountApi.LJJIIZ(str2, str3, str4, mapLIZ2, r9);
            return;
        }
        if (((Number) AccountOneKeyTokenWaitPrefetchOpt.LIZ.getValue()).intValue() <= 0 || !OneKeyLoginUtils.LJFF()) {
            interfaceC799770VIuLJIIJJI.LJ(c794660Uzd);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OneKeyLoginTransformer$oneKeyLogin$2(this, c794660Uzd, r9, oneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1, null), 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoginTransformer(BaseAccountFlowFragment fragment, OneLoginPhoneBean phoneBean) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        this.LIZJ = fragment;
        this.LIZLLL = phoneBean;
        this.LJFF = "";
    }
}
