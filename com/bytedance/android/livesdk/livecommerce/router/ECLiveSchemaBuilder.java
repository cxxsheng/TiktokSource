package com.bytedance.android.livesdk.livecommerce.router;

import O.O;
import X.C0OP7;
import X.C280700Asb;
import X.C337620D5h;
import X.C621800OKh;
import X.C622130OLo;
import X.C625110OXa;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLiveSchemaBuilder implements IECLiveSchemaBuilder {
    public static final Map<String, String> LJIIJJI = new LinkedHashMap();
    public Uri LIZ;
    public String LIZIZ;
    public Map<String, String> LIZJ;
    public Map<String, String> LIZLLL;
    public final ECLogService.ECLogger LJ = ECLogService.INSTANCE.tag("ECLiveSchemaBuilder");
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(196));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(197));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(55));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(56));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(58));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(57));

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final String build() {
        String strLJ = LJ(false);
        LIZLLL(false);
        return strLJ;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final IECLiveSchemaBuilder addBaseSchema(String baseSchema) {
        Intrinsics.checkNotNullParameter(baseSchema, "baseSchema");
        this.LIZIZ = baseSchema;
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final IECLiveSchemaBuilder addBaseSchema(Uri baseSchema) {
        Intrinsics.checkNotNullParameter(baseSchema, "baseSchema");
        this.LIZIZ = baseSchema.toString();
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final IECLiveSchemaBuilder addECOMLiveParams(Map<String, String> ecomLiveParams) {
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        if (!ecomLiveParams.isEmpty()) {
            this.LIZLLL = ecomLiveParams;
        }
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final IECLiveSchemaBuilder addQuery(Map<String, String> query) {
        Intrinsics.checkNotNullParameter(query, "query");
        if (!query.isEmpty()) {
            this.LIZJ = query;
        }
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final JSONObject buildECOMLiveParams(JSONObject ecomLiveParams) {
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        return LJFF(null, ecomLiveParams, false);
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final String open(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJ = LJ(true);
        if ((!StringsKt__StringsKt.isBlank(strLJ)) && strLJ != null) {
            LIZLLL(true);
            TransmitHandler transmitHandler = C0OP7.LIZ;
            C625110OXa.LIZIZ(context, strLJ);
            return strLJ;
        }
        return "";
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final IECLiveSchemaBuilder addECOMLiveParams(JSONObject ecomLiveParams) {
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = ecomLiveParams.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, ecomLiveParams.optString(next));
        }
        addECOMLiveParams(linkedHashMap);
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final IECLiveSchemaBuilder addQuery(JSONObject query) {
        Intrinsics.checkNotNullParameter(query, "query");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = query.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, query.optString(next));
        }
        addQuery(linkedHashMap);
        return this;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final Map<String, String> buildECOMLiveParams(Map<String, String> ecomLiveParams) throws JSONException {
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        JSONObject jSONObjectLJFF = LJFF(null, BtmExtKt.toJSONObject(ecomLiveParams), false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectLJFF.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObjectLJFF.optString(next));
        }
        return linkedHashMap;
    }

    public final boolean LIZJ(String str) {
        JSONObject jSONObject = (JSONObject) this.LJFF.getValue();
        if (jSONObject == null) {
            return true;
        }
        String strOptString = jSONObject.optString(str);
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1034364087) {
                if (iHashCode != -891985903) {
                    if (iHashCode == 107868 && strOptString.equals("map")) {
                        return true;
                    }
                } else if (strOptString.equals("string")) {
                    return true;
                }
            } else if (strOptString.equals("number")) {
                return true;
            }
        }
        ((List) this.LJII.getValue()).add(str);
        return false;
    }

    public final void LIZLLL(boolean z) {
        Uri uri = this.LIZ;
        if (uri != null) {
            C621800OKh c621800OKh = new C621800OKh();
            if (z) {
                c621800OKh.LIZLLL("is_ec_open", ProfileManager.VERSION);
            } else {
                c621800OKh.LIZLLL("is_ec_open", "0");
            }
            c621800OKh.LIZLLL("room_id", uri.getQueryParameter("room_id"));
            c621800OKh.LIZLLL("anchor_id", uri.getQueryParameter("anchor_id"));
            c621800OKh.LIZLLL("enter_from_merge", uri.getQueryParameter("enter_from_merge"));
            c621800OKh.LIZLLL("enter_method", uri.getQueryParameter("enter_method"));
            c621800OKh.LIZLLL("ecom_live_params", uri.getQueryParameter("ecom_live_params"));
            c621800OKh.LIZLLL("host", uri.getHost());
            c621800OKh.LJII();
        }
    }

    public final String LJ(boolean z) throws JSONException {
        Uri uri;
        Uri uri2;
        String string;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOrNull2;
        String str = this.LIZIZ;
        if (str != null) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ro.ecl", "rea1abassc", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                uri = null;
            }
            this.LIZ = uri;
        }
        Uri uri3 = this.LIZ;
        if (uri3 != null) {
            try {
                this.LIZ = C622130OLo.LJIL(this.LIZ, "ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF(this.LIZLLL, StringExtensionsKt.toJSONObject(uri3.getQueryParameter("ecom_live_params")), z)));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ro.ecl", "rea1aecomlivp", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e2);
            }
        }
        UtilityKotlinExtentionsKt.LIZLLL(this.LIZ, this.LIZJ, new Function2<Uri, Map<String, ? extends String>, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.router.ECLiveSchemaBuilder$realAddQuery$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Uri uri4, Map<String, ? extends String> map) {
                Uri originSchema = uri4;
                Map<String, ? extends String> query = map;
                Intrinsics.checkNotNullParameter(originSchema, "originSchema");
                Intrinsics.checkNotNullParameter(query, "query");
                ECLiveSchemaBuilder eCLiveSchemaBuilder = this.this$0;
                if (!query.isEmpty()) {
                    HashMap map2 = new HashMap(query);
                    Uri.Builder builderBuildUpon = originSchema.buildUpon();
                    builderBuildUpon.clearQuery();
                    for (String str2 : originSchema.getQueryParameterNames()) {
                        if (!query.containsKey(str2)) {
                            Iterator<String> it = originSchema.getQueryParameters(str2).iterator();
                            while (it.hasNext()) {
                                builderBuildUpon.appendQueryParameter(str2, it.next());
                            }
                        } else {
                            builderBuildUpon.appendQueryParameter(str2, query.get(str2));
                            map2.remove(str2);
                        }
                    }
                    for (Map.Entry entry : map2.entrySet()) {
                        builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    originSchema = builderBuildUpon.build();
                }
                eCLiveSchemaBuilder.LIZ = originSchema;
                return Unit.INSTANCE;
            }
        });
        Uri uri4 = this.LIZ;
        if (uri4 != null) {
            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(uri4);
            String query = urlBuilderV2.getQuery("enter_from_merge");
            String query2 = urlBuilderV2.getQuery("enter_method");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(query);
            sb.append("_temai_");
            sb.append(query2);
            if (!EComABUtils.liveFixExtraBusinessParamsSourceList().contains(StringBuilderCache.release(sb)) && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV2.getQuery("ecom_live_params"))) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(jSONObjectOrNull.optString("pass_through_log_data"))) != null) {
                String strOptString = jSONObjectOrNull2.optString("creative_id");
                String strOptString2 = jSONObjectOrNull2.optString("log_extra");
                String strOptString3 = jSONObjectOrNull2.optString("search_params");
                String strOptString4 = jSONObjectOrNull2.optString("request_id");
                String strOptString5 = jSONObjectOrNull2.optString("live_recommend_info");
                JSONObject jSONObject = new JSONObject();
                jSONObjectOrNull2.remove("creative_id");
                if (C337620D5h.LIZJ(strOptString)) {
                    if (C337620D5h.LIZJ(urlBuilderV2.getQuery("creative_id"))) {
                        ((List) this.LJIIIZ.getValue()).add("creative_id");
                    } else {
                        try {
                            jSONObject.put("creative_id", strOptString);
                        } catch (JSONException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.ro.ecl", "chandfixpasthrld", "org/json/JSONException", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e3);
                        }
                        ((List) this.LJIIJ.getValue()).add("creative_id");
                    }
                }
                jSONObjectOrNull2.remove("log_extra");
                if (C337620D5h.LIZJ(strOptString2)) {
                    if (C337620D5h.LIZJ(urlBuilderV2.getQuery("log_extra"))) {
                        ((List) this.LJIIIZ.getValue()).add("log_extra");
                    } else {
                        try {
                            jSONObject.put("log_extra", strOptString2);
                        } catch (JSONException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.li.liv.ro.ecl", "chandfixpasthrld", "org/json/JSONException", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e4);
                        }
                        ((List) this.LJIIJ.getValue()).add("log_extra");
                    }
                }
                jSONObjectOrNull2.remove("search_params");
                if (C337620D5h.LIZJ(strOptString3)) {
                    if (C337620D5h.LIZJ(urlBuilderV2.getQuery("live_recommend_info"))) {
                        ((List) this.LJIIIZ.getValue()).add("search_params");
                    } else {
                        Intrinsics.checkNotNull(strOptString3);
                        urlBuilderV2.addOrReplaceParam("search_params", strOptString3);
                        ((List) this.LJIIJ.getValue()).add("search_params");
                    }
                }
                jSONObjectOrNull2.remove("request_id");
                if (C337620D5h.LIZJ(strOptString4)) {
                    if (C337620D5h.LIZJ(urlBuilderV2.getQuery("request_id"))) {
                        ((List) this.LJIIIZ.getValue()).add("request_id");
                    } else {
                        Intrinsics.checkNotNull(strOptString4);
                        urlBuilderV2.addOrReplaceParam("request_id", strOptString4);
                        ((List) this.LJIIJ.getValue()).add("request_id");
                    }
                }
                jSONObjectOrNull2.remove("live_recommend_info");
                if (C337620D5h.LIZJ(strOptString5)) {
                    if (C337620D5h.LIZJ(urlBuilderV2.getQuery("live_recommend_info"))) {
                        ((List) this.LJIIIZ.getValue()).add("live_recommend_info");
                    } else {
                        Intrinsics.checkNotNull(strOptString5);
                        urlBuilderV2.addOrReplaceParam("live_recommend_info", strOptString5);
                        ((List) this.LJIIJ.getValue()).add("live_recommend_info");
                    }
                }
                try {
                    try {
                        jSONObjectOrNull.put("pass_through_log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2));
                        if (jSONObject.length() > 0) {
                            jSONObjectOrNull.put("tmp_log_extra_for_inner", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    } catch (JSONException e5) {
                        e = e5;
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ro.ecl", "chandfixpasthrld", "org/json/JSONException", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        urlBuilderV2.addOrReplaceParam("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        Uri uriBuildUri = urlBuilderV2.buildUri();
                        ECLogService.ECLogger eCLogger = this.LJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ec enter room checkAndFixPassThroughLogDataParams origin:");
                        sb2.append(uri4);
                        sb2.append(" result:");
                        sb2.append(uriBuildUri);
                        eCLogger.d(StringBuilderCache.release(sb2));
                        this.LIZ = uriBuildUri;
                        uri2 = this.LIZ;
                        if (uri2 != null) {
                        }
                        return "";
                    }
                } catch (JSONException e6) {
                    e = e6;
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                urlBuilderV2.addOrReplaceParam("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                Uri uriBuildUri2 = urlBuilderV2.buildUri();
                ECLogService.ECLogger eCLogger2 = this.LJ;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("ec enter room checkAndFixPassThroughLogDataParams origin:");
                sb22.append(uri4);
                sb22.append(" result:");
                sb22.append(uriBuildUri2);
                eCLogger2.d(StringBuilderCache.release(sb22));
                this.LIZ = uriBuildUri2;
            }
        }
        uri2 = this.LIZ;
        if (uri2 != null || (string = uri2.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder
    public final void hookECOMLiveParams(String ecomLiveParams, Bundle bundle) {
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        ECLocalServiceKt.runLocal(new ALambdaS190S1100000_14(ecomLiveParams, bundle, 13));
        if (!TextUtils.isEmpty(ecomLiveParams) && EComABUtils.getEnterRoomParamsHook()) {
            try {
                JSONObject jSONObject = new JSONObject(ecomLiveParams);
                if (Intrinsics.areEqual(jSONObject.optString("is_ec_open"), ProfileManager.VERSION)) {
                    LIZ(jSONObject, true);
                } else {
                    jSONObject = LJFF(null, jSONObject, true);
                }
                ecomLiveParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ(bundle, jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ro.ecl", "hoecomlivp", "java/lang/Exception", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(ecomLiveParams);
            bundle.putString("ecom_live_params", ecomLiveParams);
            C621800OKh c621800OKh = new C621800OKh();
            c621800OKh.LIZLLL("is_ec_open", ProfileManager.VERSION);
            c621800OKh.LIZLLL("enter_from_merge", bundle.getString("enter_from_merge"));
            c621800OKh.LIZLLL("enter_method", bundle.getString("enter_method"));
            c621800OKh.LIZLLL("ecom_live_params", ecomLiveParams);
            c621800OKh.LJII();
        }
    }

    public final JSONObject LIZIZ(Bundle bundle, JSONObject jSONObject) throws JSONException {
        String string = bundle.getString("enter_from_merge");
        String string2 = bundle.getString("enter_method");
        new StringBuilder();
        if (EComABUtils.liveRemoveSesitiveParamsDisableSourcePageList().contains(O.C(string, "_temai_", string2))) {
            return jSONObject;
        }
        String strOptString = jSONObject.optString("pass_through_log_data");
        this.LJ.d(O.C("ec hook enter room remove pass_through_log_data origin: ", strOptString));
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strOptString);
        if (jSONObjectOrNull != null) {
            List<String> listLiveRemoveSesitiveParamsList = EComABUtils.liveRemoveSesitiveParamsList();
            Intrinsics.checkNotNullExpressionValue(listLiveRemoveSesitiveParamsList, "liveRemoveSesitiveParamsList(...)");
            Iterator<T> it = listLiveRemoveSesitiveParamsList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (jSONObjectOrNull.remove((String) it.next()) != null) {
                    z = true;
                }
            }
            if (z) {
                jSONObject = C280700Asb.LIZ(jSONObject);
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
                    ECLogService.ECLogger eCLogger = this.LJ;
                    new StringBuilder();
                    eCLogger.d(O.C("ec hook enter room remove pass_through_log_data ec params result: ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    jSONObject.put("pass_through_log_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    return jSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ro.ecl", "chandremser11p", "org/json/JSONException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return jSONObject;
    }

    public final void LIZ(JSONObject jSONObject, boolean z) throws JSONException {
        if (z) {
            jSONObject.put("is_ec_open", ProfileManager.VERSION);
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("ec_room_enter_start_time", jCurrentTimeMillis);
            LJIIJJI.put(String.valueOf(jCurrentTimeMillis), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            jSONObject.put("is_ec_open", "0");
        }
        jSONObject.put("ec_room_enter", ProfileManager.VERSION);
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = new StringBuilder();
            if (!((List) this.LJII.getValue()).isEmpty()) {
                sb.append("ecom_live_params中有错误的参数：");
                int i = 0;
                for (Object obj : (List) this.LJII.getValue()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append((String) obj);
                    if (i != ((List) this.LJII.getValue()).size() - 1) {
                        sb.append("、");
                    } else {
                        sb.append("\n");
                    }
                    i = i2;
                }
                ((List) this.LJII.getValue()).clear();
            }
            if (!((List) this.LJIIIIZZ.getValue()).isEmpty()) {
                sb.append("pass_through_log_data中有错误的参数：");
                int i3 = 0;
                for (Object obj2 : (List) this.LJIIIIZZ.getValue()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append((String) obj2);
                    if (i3 != ((List) this.LJIIIIZZ.getValue()).size() - 1) {
                        sb.append("、");
                    } else {
                        sb.append("\n");
                    }
                    i3 = i4;
                }
                ((List) this.LJIIIIZZ.getValue()).clear();
            }
            if (sb.length() > 0) {
                sb.append("这些参数不应该存在，问题咨询 seven.zeng");
                jSONObject.put("error_msg", sb.toString());
            }
        }
    }

    public final JSONObject LJFF(Map map, JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOrNull2;
        JSONObject jSONObjectOrNull3;
        JSONObject jSONObjectOrNull4;
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = (String) entry.getValue();
                String str = (String) entry.getKey();
                entry.getValue();
                if (LIZJ(str)) {
                    String strOptString = jSONObject.optString((String) entry.getKey());
                    if ((Intrinsics.areEqual("multi_room_data", entry.getKey()) || Intrinsics.areEqual("pass_through_log_data", entry.getKey())) && (jSONObjectOrNull3 = StringExtensionsKt.toJSONObjectOrNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) != null && (jSONObjectOrNull4 = StringExtensionsKt.toJSONObjectOrNull(strOptString)) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        Iterator<String> itKeys = jSONObjectOrNull3.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject3.put(next, jSONObjectOrNull3.optString(next));
                            jSONObjectOrNull4.remove(next);
                        }
                        Iterator<String> itKeys2 = jSONObjectOrNull4.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            jSONObject3.put(next2, jSONObjectOrNull4.optString(next2));
                        }
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    }
                    jSONObject2.put((String) entry.getKey(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    jSONObject.remove((String) entry.getKey());
                }
            }
        }
        Iterator<String> itKeys3 = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
        while (itKeys3.hasNext()) {
            String next3 = itKeys3.next();
            Object objOptString = jSONObject.optString(next3);
            Intrinsics.checkNotNull(next3);
            Intrinsics.checkNotNull(objOptString);
            if (LIZJ(next3)) {
                jSONObject2.put(next3, objOptString);
            }
        }
        if (EComABUtils.getEnterRoomParamsHook() && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(jSONObject2.optString("multi_room_data"))) != null) {
            JSONObject jSONObject4 = new JSONObject();
            Iterator<String> itKeys4 = jSONObjectOrNull2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys4, "keys(...)");
            while (itKeys4.hasNext()) {
                String next4 = itKeys4.next();
                String strOptString2 = jSONObjectOrNull2.optString(next4);
                Intrinsics.checkNotNull(next4);
                Intrinsics.checkNotNull(strOptString2);
                if (LIZJ(next4)) {
                    jSONObject4.put(next4, strOptString2);
                }
            }
            jSONObject2.put("multi_room_data", jSONObject4);
        }
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((List) this.LJI.getValue()).isEmpty() && EComABUtils.getEnterRoomParamsHook() && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(jSONObject2.optString("pass_through_log_data"))) != null) {
            JSONObject jSONObject5 = new JSONObject();
            Iterator<String> itKeys5 = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys5, "keys(...)");
            while (itKeys5.hasNext()) {
                String next5 = itKeys5.next();
                if (((List) this.LJI.getValue()).contains(next5)) {
                    List list = (List) this.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNull(next5);
                    list.add(next5);
                }
                jSONObject5.put(next5, jSONObjectOrNull.opt(next5));
            }
            jSONObject2.put("pass_through_log_data", jSONObject5);
        }
        LIZ(jSONObject2, z);
        return jSONObject2;
    }
}
