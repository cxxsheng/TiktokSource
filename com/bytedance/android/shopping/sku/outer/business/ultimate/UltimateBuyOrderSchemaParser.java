package com.bytedance.android.shopping.sku.outer.business.ultimate;

import X.C337620D5h;
import X.C347850Ddc;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyOrderExParams;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class UltimateBuyOrderSchemaParser {
    @JvmStatic
    public static final UltimateBuyOrderExParams LIZ(final Uri uri) {
        String str;
        JSONObject jSONObjectLJIJI;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(queryParameterNames), AFLambdaS359S0000000_7.get$arr$(291)), new Function1<String, Pair<? extends String, ? extends String>>() { // from class: com.bytedance.android.shopping.sku.outer.business.ultimate.UltimateBuyOrderSchemaParser$getParams$queryParams$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke(String str2) {
                String str3 = str2;
                return TuplesKt.to(str3, uri.getQueryParameter(str3));
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt.toMap(map, linkedHashMap);
        String str2 = (String) linkedHashMap.get("mega_object_id");
        if (str2 == null) {
            str2 = (String) linkedHashMap.get("rifle_mega_object_id");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if ((str2 != null && (jSONObjectLJIJI = ECMegaUrlDataUtils.INSTANCE.getMegaObjectById(str2)) != null) || ((str = (String) linkedHashMap.get("mega_object")) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(str)) != null)) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        jSONObject.put("is_jailbreak", companion.getInstance().getJailBreak());
        jSONObject.put("cj_sdk", companion.getInstance().getSDKVersion());
        jSONObject.put("bio_type", companion.getInstance().getBioType());
        jSONObject.put("installed_union_pay_app", C347850Ddc.LJ());
        jSONObject.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("buy_now_page_type", "ultimateBuyNow"))));
        return new UltimateBuyOrderExParams(linkedHashMap, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @JvmStatic
    public static final UltimateBuyOrderExParams LIZIZ(IOrderSchema orderSchema) {
        Map mutableMap;
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        orderSchema.markInBuyNowSide();
        Map<String, String> allQueryParams = orderSchema.getAllQueryParams();
        if (allQueryParams != null && (mutableMap = MapsKt__MapsKt.toMutableMap(allQueryParams)) != null) {
            mutableMap.put("use_new_self_event", String.valueOf(ECSettingKeys.getECOM_BUYNOW_SELF_EVENT_REFACTOR()));
        } else {
            mutableMap = null;
        }
        String megaObjectJsonString = orderSchema.getMegaObjectJsonString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        jSONObject.put("is_jailbreak", companion.getInstance().getJailBreak());
        jSONObject.put("cj_sdk", companion.getInstance().getSDKVersion());
        jSONObject.put("bio_type", companion.getInstance().getBioType());
        jSONObject.put("installed_union_pay_app", C347850Ddc.LJ());
        jSONObject.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("buy_now_page_type", "ultimateBuyNow"))));
        return new UltimateBuyOrderExParams(mutableMap, megaObjectJsonString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
