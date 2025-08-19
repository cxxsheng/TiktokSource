package com.bytedance.gamecp.cloudgame_impl.helper.performance.precise;

import X.AnonymousClass1272;
import X.C124W;
import X.C197347123a;
import X.C197358123l;
import X.C197388124p;
import X.C19758012Bz;
import X.C445480HSd;
import X.C936210aMS;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PreciseMatchHelper {
    public static final List<AnonymousClass1272> LIZ = Collections.synchronizedList(new ArrayList());
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("rtc_config", "mana_config", "is_wifi", "game_id_list", "channel_list", "package_list", "supplier_list", "supplier_sdk_type_list", "middleware_module", "middleware_extra");
    public static final String[] LIZJ = {"game_id_list", "channel_list"};

    public static boolean LIZIZ(final String str, JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0 && LIZLLL(jSONArray, new Function1<String, Boolean>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseMatchHelper$checkContainValue$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                String e = str2;
                Intrinsics.checkNotNullParameter(e, "e");
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = e.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return Boolean.valueOf(Intrinsics.areEqual(lowerCase, lowerCase2));
            }
        }) == null) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(JSONArray jSONArray, Function1 function1) {
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i, null);
                if (strOptString != null && ((Boolean) function1.invoke(strOptString)).booleanValue()) {
                    return strOptString;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.pe.precise.PreciseMatchHelper", "findFirstMatchString", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZIZ("PreciseMatchUtil", "findFirstMatchString", e);
            return null;
        }
    }

    public static void LIZJ(String core, String sdkType) {
        Intrinsics.checkNotNullParameter(core, "core");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        List<AnonymousClass1272> awaitExposures = LIZ;
        Intrinsics.checkNotNullExpressionValue(awaitExposures, "awaitExposures");
        for (AnonymousClass1272 anonymousClass1272 : awaitExposures) {
            JSONObject jSONObject = anonymousClass1272.LIZJ;
            ClientABTestKey<?> clientABTestKey = anonymousClass1272.LIZIZ;
            String str = anonymousClass1272.LIZ;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("supplier_list");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("supplier_sdk_type_list");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0 || LIZIZ(core, jSONArrayOptJSONArray)) {
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0 || LIZIZ(sdkType, jSONArrayOptJSONArray2)) {
                    C197388124p.LIZ(clientABTestKey, str);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Object] */
    public static boolean LIZ(String gameId, ClientABTestKey abKey, JSONObject abConfig) {
        Object objCreateFailure;
        ?? r0;
        C19758012Bz c19758012Bz;
        C124W c124w;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        if (abConfig.length() == 0) {
            return false;
        }
        for (String str : LIZJ) {
            if (abConfig.has(str)) {
                try {
                    objCreateFailure = Integer.valueOf(JSONObjectProtectorUtils.getInt(abConfig, "is_wifi"));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.h.pe.precise.PreciseMatchHelper", "checkWifi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Map<String, String> mapLJJJJZI = null;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Integer num = (Integer) objCreateFailure;
                if ((num != null && num.intValue() != C445480HSd.LIZJ(C936210aMS.LIZ)) || !LIZIZ(gameId, abConfig.optJSONArray("game_id_list"))) {
                    return false;
                }
                JSONArray jSONArrayOptJSONArray = abConfig.optJSONArray("channel_list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    Map<Pair<CloudGameContext.CloudScene, CloudGameContext.DownLoadPage>, String> map = CloudGameContext.LIZ;
                    final String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(gameId, "###", (String) null, 2, (Object) null);
                    if (strSubstringAfter$default == null) {
                        strSubstringAfter$default = "";
                    }
                    if (LIZLLL(jSONArrayOptJSONArray, new Function1<String, Boolean>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseMatchHelper$checkChannel$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                            String e = str2;
                            Intrinsics.checkNotNullParameter(e, "e");
                            String str3 = strSubstringAfter$default;
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            String lowerCase = str3.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            String lowerCase2 = e.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null));
                        }
                    }) == null) {
                        return false;
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = abConfig.optJSONArray("package_list");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
                    final String strLIZLLL = CloudGameContext.LIZLLL(gameId);
                    if (LIZLLL(jSONArrayOptJSONArray2, new Function1<String, Boolean>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseMatchHelper$checkPkg$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                            String e = str2;
                            Intrinsics.checkNotNullParameter(e, "e");
                            String str3 = strLIZLLL;
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            String lowerCase = e.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) lowerCase, false, 2, (Object) null));
                        }
                    }) == null) {
                        return false;
                    }
                }
                C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(gameId);
                if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (c124w = (C124W) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
                    mapLJJJJZI = c124w.LJJJJZI();
                }
                Iterator<String> itKeys = abConfig.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!LIZIZ.contains(next)) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (mapLJJJJZI == null || (r0 = mapLJJJJZI.get(next)) == 0) {
                            return false;
                        }
                        objectRef.element = r0;
                        JSONArray jSONArrayOptJSONArray3 = abConfig.optJSONArray(next);
                        if (jSONArrayOptJSONArray3 == null) {
                            return false;
                        }
                        if (StringsKt__StringsJVMKt.equals((String) objectRef.element, "true", true)) {
                            objectRef.element = ProfileManager.VERSION;
                        } else if (StringsKt__StringsJVMKt.equals((String) objectRef.element, "false", true)) {
                            objectRef.element = "0";
                        }
                        if (LIZLLL(jSONArrayOptJSONArray3, new Function1<String, Boolean>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseMatchHelper$checkCondition$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                                String e = str2;
                                Intrinsics.checkNotNullParameter(e, "e");
                                return Boolean.valueOf(Intrinsics.areEqual(e, objectRef.element));
                            }
                        }) == null) {
                            return false;
                        }
                    }
                }
                LIZ.add(new AnonymousClass1272(gameId, abKey, abConfig));
                return true;
            }
        }
        return false;
    }
}
