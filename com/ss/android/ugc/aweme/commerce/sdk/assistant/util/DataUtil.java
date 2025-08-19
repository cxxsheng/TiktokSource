package com.ss.android.ugc.aweme.commerce.sdk.assistant.util;

import X.AbstractC2301711EwQ;
import X.C1641606Od;
import X.C20665315my;
import X.C2301701EwP;
import X.C2301721EwR;
import X.C2324781FsX;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2324941Fsn;
import X.C2324991Fss;
import X.C2325001Fst;
import X.C2325021Fsv;
import X.InterfaceC2325031Fsw;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class DataUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(299));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(733));

    public static Gson LIZIZ() {
        return (Gson) LIZ.getValue();
    }

    public static void LJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str2 == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.dat21", "putJson", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public static Map LJFF(boolean z, boolean z2, boolean z3) {
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("bubble_top", Integer.valueOf(z ? 1 : 0)), TuplesKt.to("bubble_bottom", Integer.valueOf(z2 ? 1 : 0)), TuplesKt.to("is_last_new_msg", Integer.valueOf(z3 ? 1 : 0)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toCardUIData: ");
        sb.append(mapMapOf);
        C2324781FsX.LIZ("CardUIData", StringBuilderCache.release(sb));
        return mapMapOf;
    }

    public static C2324921Fsl LJI(String sessionId, String messageId, C2324941Fsn c2324941Fsn) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (c2324941Fsn == null) {
            return null;
        }
        C2324921Fsl c2324921Fsl = new C2324921Fsl(new C2324911Fsk(sessionId, messageId, "history", c2324941Fsn.LJIIIIZZ(), c2324941Fsn.LJIIIZ(), c2324941Fsn.LJIIJ(), c2324941Fsn.LJIIJJI(), c2324941Fsn.LJII(), c2324941Fsn.LJ(), c2324941Fsn.LJI(), c2324941Fsn.LJFF(), c2324941Fsn.LIZLLL(), c2324941Fsn.LIZIZ()));
        c2324921Fsl.LIZIZ = c2324941Fsn.LJIIL();
        c2324921Fsl.LIZLLL = c2324941Fsn.LIZJ();
        return c2324921Fsl;
    }

    public static JSONObject LIZ(ShoppingGuideViewModel shoppingGuideViewModel, Context context, C2324921Fsl c2324921Fsl, String str, int i, long j) throws JSONException {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        C2325001Fst c2325001FstLIZIZ;
        C2324911Fsk c2324911Fsk;
        C2324911Fsk c2324911Fsk2;
        C2324911Fsk c2324911Fsk3;
        C2324911Fsk c2324911Fsk4;
        C2324911Fsk c2324911Fsk5;
        C2324911Fsk c2324911Fsk6;
        C2324911Fsk c2324911Fsk7;
        C2324911Fsk c2324911Fsk8;
        C2324911Fsk c2324911Fsk9;
        C2324911Fsk c2324911Fsk10;
        C2324911Fsk c2324911Fsk11;
        C2325001Fst c2325001FstLIZIZ2;
        JSONObject jSONObject = new JSONObject();
        LJ("card_type", String.valueOf(i), jSONObject);
        String strLIZLLL = C2324991Fss.LIZLLL(i);
        if (strLIZLLL != null) {
            LJ("card_name", strLIZLLL, jSONObject);
        }
        LJ("enter_from", C2325021Fsv.LIZJ(shoppingGuideViewModel), jSONObject);
        LJ("previous_page", C2325021Fsv.LJFF(shoppingGuideViewModel), jSONObject);
        LJ("enter_bot_method", C2325021Fsv.LIZIZ(shoppingGuideViewModel), jSONObject);
        LJ("page_name", C2325021Fsv.LJ(shoppingGuideViewModel), jSONObject);
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(shoppingGuideViewModel);
        String str15 = null;
        if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ2 = interfaceC2325031FswLIZ.LIZIZ()) != null) {
            str2 = c2325001FstLIZIZ2.LJI;
        } else {
            str2 = null;
        }
        LJ("agent_name", str2, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk11 = c2324921Fsl.LIZ) != null) {
            str3 = c2324911Fsk11.LIZ;
        } else {
            str3 = null;
        }
        LJ("session_id", str3, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk10 = c2324921Fsl.LIZ) != null) {
            str4 = c2324911Fsk10.LJII;
        } else {
            str4 = null;
        }
        LJ("raw_query", str4, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk9 = c2324921Fsl.LIZ) != null) {
            str5 = c2324911Fsk9.LJIIIIZZ;
        } else {
            str5 = null;
        }
        LJ("query_text", str5, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk8 = c2324921Fsl.LIZ) != null) {
            str6 = c2324911Fsk8.LJIIIZ;
        } else {
            str6 = null;
        }
        LJ("query_type", str6, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk7 = c2324921Fsl.LIZ) != null) {
            str7 = c2324911Fsk7.LJIIJ;
        } else {
            str7 = null;
        }
        LJ("query_text_id", str7, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk6 = c2324921Fsl.LIZ) != null) {
            str8 = c2324911Fsk6.LJFF;
        } else {
            str8 = null;
        }
        LJ("message_id", str8, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk5 = c2324921Fsl.LIZ) != null) {
            str9 = c2324911Fsk5.LIZIZ;
        } else {
            str9 = null;
        }
        LJ("client_message_id", str9, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk4 = c2324921Fsl.LIZ) != null) {
            str10 = c2324911Fsk4.LIZJ;
        } else {
            str10 = null;
        }
        LJ(PushMessageHelper.MESSAGE_TYPE, str10, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk3 = c2324921Fsl.LIZ) != null) {
            str11 = c2324911Fsk3.LIZLLL;
        } else {
            str11 = null;
        }
        LJ("search_result_form", str11, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk2 = c2324921Fsl.LIZ) != null) {
            str12 = c2324911Fsk2.LJ;
        } else {
            str12 = null;
        }
        LJ("search_result_type", str12, jSONObject);
        if (c2324921Fsl != null && (c2324911Fsk = c2324921Fsl.LIZ) != null) {
            str13 = c2324911Fsk.LJI;
        } else {
            str13 = null;
        }
        LJ("strategy_type", str13, jSONObject);
        LJ("search_id", str, jSONObject);
        InterfaceC2325031Fsw interfaceC2325031FswLIZ2 = C2325021Fsv.LIZ(shoppingGuideViewModel);
        if (interfaceC2325031FswLIZ2 != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ2.LIZIZ()) != null) {
            str14 = c2325001FstLIZIZ.LIZIZ;
        } else {
            str14 = null;
        }
        LJ("tracker", str14, jSONObject);
        LJ("card_id", String.valueOf(j), jSONObject);
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(context);
        if (shoppingGuideActivityViewModelLIZ != null) {
            str15 = shoppingGuideActivityViewModelLIZ.a;
        }
        jSONObject.putOpt("guide_ui_type", str15);
        return jSONObject;
    }

    public static AbstractC2301711EwQ LIZJ(ShoppingGuideViewModel shoppingGuideViewModel, String data, int i, String str, C2324921Fsl c2324921Fsl, Context context, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        return LIZLLL(shoppingGuideViewModel, data, i, str, c2324921Fsl, context, j, null);
    }

    public static AbstractC2301711EwQ LIZLLL(ShoppingGuideViewModel shoppingGuideViewModel, String data, int i, String str, C2324921Fsl c2324921Fsl, Context context, long j, String str2) {
        String strLIZJ;
        Object objLIZJ;
        AbstractC2301711EwQ c2301721EwR;
        JSONObject jSONObjectLIZIZ;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(data, "data");
        C2324991Fss.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(i);
        sb.append(", getTemplateType: ");
        LinkedHashMap linkedHashMap = (LinkedHashMap) C2324991Fss.LIZIZ;
        sb.append((String) linkedHashMap.get(Integer.valueOf(i)));
        C2324781FsX.LIZ("SchemaUtil", StringBuilderCache.release(sb));
        String str3 = (String) linkedHashMap.get(Integer.valueOf(i));
        if (str3 == null) {
            str3 = "lynx";
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str3.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "slice")) {
            String strLIZJ2 = C2324991Fss.LIZJ(i);
            String strLIZLLL = C2324991Fss.LIZLLL(i);
            C2324991Fss.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("type:");
            sb2.append(i);
            sb2.append(", TemplateVersion: ");
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) C2324991Fss.LIZJ;
            sb2.append((String) linkedHashMap2.get(Integer.valueOf(i)));
            C2324781FsX.LIZ("SchemaUtil", StringBuilderCache.release(sb2));
            String str4 = (String) linkedHashMap2.get(Integer.valueOf(i));
            int iLIZIZ = C2324991Fss.LIZIZ(i);
            if (strLIZJ2 != null && strLIZLLL != null && str4 != null && (jSONObjectLIZIZ = C20665315my.LIZIZ(data)) != null && (map = BtmExtKt.toMap(jSONObjectLIZIZ)) != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                JSONObject jSONObjectLIZ = LIZ(shoppingGuideViewModel, context, c2324921Fsl, str, i, j);
                linkedHashMap3.put("card_data", map);
                linkedHashMap3.put("event_data", jSONObjectLIZ);
                c2301721EwR = new C2301701EwP(new SlcCreateViewInfo(strLIZJ2, strLIZLLL, str4), linkedHashMap3, i, iLIZIZ, j);
                c2301721EwR.LJFF = c2324921Fsl;
            } else {
                return null;
            }
        } else if (Intrinsics.areEqual(lowerCase, "lynx") && (strLIZJ = C2324991Fss.LIZJ(i)) != null && (objLIZJ = C20665315my.LIZJ(data)) != null) {
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
            JSONObject jSONObjectLIZ2 = LIZ(shoppingGuideViewModel, context, c2324921Fsl, str, i, j);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_data", objLIZJ);
            jSONObject.put("event_data", jSONObjectLIZ2);
            Uri uri = Uri.parse(strLIZJ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            c2301721EwR = new C2301721EwR(annieXLynxModelBuilder.build(uri, true, TemplateData.fromString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), null, "annieXCard"), i, C2324991Fss.LIZIZ(i), j);
            c2301721EwR.LJFF = c2324921Fsl;
        } else {
            return null;
        }
        c2301721EwR.LJI = str2;
        return c2301721EwR;
    }
}
