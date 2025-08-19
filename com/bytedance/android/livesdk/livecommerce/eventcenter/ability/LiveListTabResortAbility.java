package com.bytedance.android.livesdk.livecommerce.eventcenter.ability;

import X.AbstractC624930OWi;
import X.C1H0X;
import X.C2346001Glf;
import X.InterfaceC2346711Gmo;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveListTabResortAbility extends AbstractC624930OWi<Bundle> {
    public String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(250));
    public volatile String LIZJ;
    public volatile long LIZLLL;

    public final C2346001Glf LIZLLL() {
        return (C2346001Glf) this.LIZIZ.getValue();
    }

    public final void LJI() {
        if (LIZLLL().LJFF() != 2) {
            ECLogService.INSTANCE.tag("LiveListTabResortAbility").i("updateRequestCategoryName: enable_ecom_tab_sort != 2 so return");
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new LiveListTabResortAbility$updateRequestCategoryName$1(this, null), 3, null);
        }
    }

    public final Map<String, String> LIZJ() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Map<String, String> map = null;
        try {
            C1H0X c1h0x = (C1H0X) ECSdk.INSTANCE.getService(C1H0X.class);
            if (c1h0x == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("category_level", 32);
            jSONObject.put("click_score", Float.valueOf(LIZLLL().LIZLLL()));
            jSONObject.put("consecutive_click_score", Float.valueOf(LIZLLL().LJ()));
            jSONObject.put("add_to_cart_score", Float.valueOf(LIZLLL().LIZJ()));
            jSONObject.put("seq_length", LIZLLL().LJI());
            JSONObject singleDictFeatureSync = c1h0x.getSingleDictFeatureSync("intention_category", "ecom_feature_infra", jSONObject);
            if (singleDictFeatureSync == null || (jSONObjectOptJSONObject = singleDictFeatureSync.optJSONObject("live_foreground_category")) == null) {
                return null;
            }
            map = StringExtensionsKt.toMap(jSONObjectOptJSONObject);
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv226", "gint21catma", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return map;
        }
    }

    public static boolean LJ(PromotionCategory promotionCategory) {
        if (!promotionCategory.isAllTab()) {
            if (Intrinsics.areEqual(promotionCategory.getCategoryType(), "21") || Intrinsics.areEqual(promotionCategory.getCategoryType(), ProfileManager.VERSION) || Intrinsics.areEqual(promotionCategory.getCategoryType(), "2")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x026d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory> LJFF(java.util.List<com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory> r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility.LJFF(java.util.List, boolean):java.util.List");
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, Bundle bundle, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        String string;
        String strTakeIfNotEmpty;
        Bundle bundle2 = bundle;
        String string2 = null;
        if (bundle2 != null) {
            string = bundle2.getString("function");
            string2 = bundle2.getString("intention");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "sync_intention_and_enable_resort")) {
            if (string2 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(string2)) != null) {
                this.LIZ = strTakeIfNotEmpty;
            }
        } else if (Intrinsics.areEqual(string, "sync_nullable_intention_and_resort")) {
            this.LIZ = string2;
        }
        ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.1Gmr
        };
        eCEventV3.LIZLLL("biz_name", "live_feature");
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        eCEventV3.LIZJ.LIZJ("param", str);
        eCEventV3.LJII();
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onSuccess();
        }
    }
}
