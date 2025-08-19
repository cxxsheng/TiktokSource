package com.bytedance.android.livesdk.livecommerce.event;

import X.C0E4L;
import X.C0OTZ;
import X.C0OWG;
import X.C337620D5h;
import X.C338110D7e;
import X.C622130OLo;
import X.C623840OSd;
import android.net.Uri;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.livesdk.livecommerce.utils.EnumEntranceInfoScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECEventUtilsV2 {
    public static final ECEventUtilsV2 LIZ = new ECEventUtilsV2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(145));

    @Deprecated(message = "减少使用单例获取直播间参数, 改为LiveRoomParams.getEntranceInfo()")
    public static String LIZ(String str) {
        HashMap<String, String> mapLJIIIIZZ = C622130OLo.LJIIIIZZ();
        HashMap<String, String> mapLJIIZILJ = C622130OLo.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(mapLJIIZILJ, "getSpecialParams(...)");
        return LIZIZ(str, null, null, null, mapLJIIIIZZ, mapLJIIZILJ);
    }

    @Deprecated(message = "减少使用单例获取直播间参数, 改为LiveRoomParams.getEntranceInfo()")
    public static String LJ(String str) {
        C0OWG c0owgLIZ = C623840OSd.LIZ();
        if (c0owgLIZ != null) {
            ECEventUtilsV2 eCEventUtilsV2 = LIZ;
            String strGS = c0owgLIZ.gS();
            eCEventUtilsV2.getClass();
            String strLIZJ = LIZJ(eCEventUtilsV2, str, strGS, C622130OLo.LIZ);
            if (strLIZJ != null) {
                return strLIZJ;
            }
        }
        return LIZ(str);
    }

    public static JSONObject LIZLLL(Map reportParams) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        JSONObject jSONObject = new JSONObject();
        String str2 = (String) reportParams.get("enter_from_merge");
        String str3 = (String) reportParams.get("is_other_channel");
        try {
            jSONObject.put("room_id", reportParams.get("room_id"));
            jSONObject.put("author_id", reportParams.get("anchor_id"));
            jSONObject.put("chnid", str2);
            jSONObject.put("request_id", reportParams.get("request_id"));
            String str4 = (String) reportParams.get("creative_id");
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("cid", str4);
            LIZ.getClass();
            if (LJI(str2, str3)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_from_ad", str);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece2", "glivgui", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return jSONObject;
        }
    }

    public static boolean LJI(String str, String str2) {
        boolean zMatches;
        try {
            zMatches = ((Pattern) LIZIZ.getValue()).matcher(str).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece2", "isfad", "java/lang/Exception", ProfileManager.VERSION);
            zMatches = false;
        }
        if ((str == null || (!zMatches && !Intrinsics.areEqual(str, "topview"))) && !Intrinsics.areEqual("effective_ad", str2) && !Intrinsics.areEqual("dou_plus", str2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    @kotlin.Deprecated(message = "减少使用单例获取直播间参数, 改为LiveRoomParams.getEntranceInfo()")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJFF(java.lang.String r14, java.lang.String r15, java.lang.String r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2.LJFF(java.lang.String, java.lang.String, java.lang.String):org.json.JSONObject");
    }

    public static String LIZJ(ECEventUtilsV2 eCEventUtilsV2, String str, String str2, String str3) {
        eCEventUtilsV2.getClass();
        HashMap<String, String> mapLJIIIIZZ = C622130OLo.LJIIIIZZ();
        HashMap<String, String> mapLJIIZILJ = C622130OLo.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(mapLJIIZILJ, "getSpecialParams(...)");
        return LIZIZ(str, str2, str3, null, mapLJIIIIZZ, mapLJIIZILJ);
    }

    public static String LIZIZ(String str, String str2, String str3, String str4, final Map map, final Map params) {
        String str5;
        String str6;
        final JSONObject jSONObjectOrNull;
        String entranceInfoString;
        Unit unit;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            IEntranceInfo iEntranceInfoLIZ = C0E4L.LIZ(EnumEntranceInfoScene.ECOM_LIVE_REQUEST, null);
            if (map == null) {
                str5 = "";
                str6 = "";
            } else {
                str5 = (String) map.get("enter_from_merge");
                if (str5 == null) {
                    str5 = "";
                }
                str6 = (String) map.get("enter_method");
                if (str6 == null) {
                    str6 = "";
                }
            }
            if (iEntranceInfoLIZ != null) {
                try {
                    Pair[] pairArr = new Pair[8];
                    pairArr[0] = TuplesKt.to("enter_from_merge", str5);
                    pairArr[1] = TuplesKt.to("enter_method", str6);
                    if (map == null) {
                        str8 = null;
                    } else {
                        str8 = (String) map.get("action_type");
                    }
                    pairArr[2] = TuplesKt.to("action_type", str8);
                    if (map == null) {
                        str9 = null;
                    } else {
                        str9 = (String) map.get("creative_id");
                    }
                    pairArr[3] = TuplesKt.to("creative_id", str9);
                    if (map == null) {
                        str10 = null;
                    } else {
                        str10 = (String) map.get("is_other_channel");
                    }
                    pairArr[4] = TuplesKt.to("is_other_channel", str10);
                    if (map == null) {
                        str11 = null;
                    } else {
                        str11 = (String) map.get("enter_from");
                    }
                    pairArr[5] = TuplesKt.to("enter_from", str11);
                    if (map == null) {
                        str12 = null;
                    } else {
                        str12 = (String) map.get("coupon_category");
                    }
                    pairArr[6] = TuplesKt.to("coupon_category", str12);
                    if (map == null) {
                        str13 = null;
                    } else {
                        str13 = (String) map.get("subsidized_activity");
                    }
                    pairArr[7] = TuplesKt.to("subsidized_activity", str13);
                    C338110D7e.LIZIZ(iEntranceInfoLIZ, pairArr, new Function2<String, String, Boolean>() { // from class: com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2$getEntranceInfo$entranceInfoStr$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Boolean invoke(String str14, String str15) {
                            boolean z;
                            if (map != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    });
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece2", "genti", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    return "";
                }
            }
            if (iEntranceInfoLIZ != null) {
                Pair[] pairArr2 = new Pair[1];
                if (map == null) {
                    str7 = null;
                } else {
                    str7 = (String) map.get("request_id");
                }
                pairArr2[0] = TuplesKt.to("request_id", str7);
                C338110D7e.LIZIZ(iEntranceInfoLIZ, pairArr2, new Function2<String, String, Boolean>() { // from class: com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2$getEntranceInfo$entranceInfoStr$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Boolean invoke(String str14, String str15) {
                        boolean z;
                        String str16 = str15;
                        if (map != null && str16 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                });
            }
            if (str3 != null) {
                try {
                    try {
                        jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ev.ece2", "genti", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece2", "genti", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    return "";
                }
            } else {
                jSONObjectOrNull = null;
            }
            if (iEntranceInfoLIZ != null) {
                Pair[] pairArr3 = new Pair[8];
                if (jSONObjectOrNull != null) {
                    strOptString = jSONObjectOrNull.optString("enter_from_merge");
                } else {
                    strOptString = null;
                }
                pairArr3[0] = TuplesKt.to("enter_from_merge", strOptString);
                if (jSONObjectOrNull == null) {
                    strOptString2 = null;
                } else {
                    strOptString2 = jSONObjectOrNull.optString("enter_method");
                }
                pairArr3[1] = TuplesKt.to("enter_method", strOptString2);
                if (jSONObjectOrNull == null) {
                    strOptString3 = null;
                } else {
                    strOptString3 = jSONObjectOrNull.optString("action_type");
                }
                pairArr3[2] = TuplesKt.to("action_type", strOptString3);
                if (jSONObjectOrNull == null) {
                    strOptString4 = null;
                } else {
                    strOptString4 = jSONObjectOrNull.optString("creative_id");
                }
                pairArr3[3] = TuplesKt.to("creative_id", strOptString4);
                if (jSONObjectOrNull == null) {
                    strOptString5 = null;
                } else {
                    strOptString5 = jSONObjectOrNull.optString("is_other_channel");
                }
                pairArr3[4] = TuplesKt.to("is_other_channel", strOptString5);
                if (jSONObjectOrNull == null) {
                    strOptString6 = null;
                } else {
                    strOptString6 = jSONObjectOrNull.optString("enter_from");
                }
                pairArr3[5] = TuplesKt.to("enter_from", strOptString6);
                if (jSONObjectOrNull == null) {
                    strOptString7 = null;
                } else {
                    strOptString7 = jSONObjectOrNull.optString("coupon_category");
                }
                pairArr3[6] = TuplesKt.to("coupon_category", strOptString7);
                if (jSONObjectOrNull == null) {
                    strOptString8 = null;
                } else {
                    strOptString8 = jSONObjectOrNull.optString("subsidized_activity");
                }
                pairArr3[7] = TuplesKt.to("subsidized_activity", strOptString8);
                C338110D7e.LIZIZ(iEntranceInfoLIZ, pairArr3, new Function2<String, String, Boolean>() { // from class: com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2$getEntranceInfo$entranceInfoStr$1$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Boolean invoke(String str14, String str15) {
                        boolean z;
                        String str16 = str15;
                        if (jSONObjectOrNull != null && C337620D5h.LIZJ(str16)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            if (iEntranceInfoLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str5);
                sb.append("_temai_");
                sb.append(str6);
                iEntranceInfoLIZ.putAll(TuplesKt.to("enter_from", "live"), TuplesKt.to("category_name", StringBuilderCache.release(sb)), TuplesKt.to("carrier_type", str));
            }
            if (iEntranceInfoLIZ != null) {
                C338110D7e.LIZIZ(iEntranceInfoLIZ, new Pair[]{TuplesKt.to("enter_from_merge", params.get("enter_from_merge")), TuplesKt.to("enter_method", params.get("enter_method")), TuplesKt.to("action_type", params.get("action_type")), TuplesKt.to("creative_id", params.get("creative_id")), TuplesKt.to("is_other_channel", params.get("is_other_channel")), TuplesKt.to("enter_from", params.get("enter_from")), TuplesKt.to("coupon_category", params.get("coupon_category")), TuplesKt.to("subsidized_activity", params.get("subsidized_activity"))}, new Function2<String, String, Boolean>() { // from class: com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2$getEntranceInfo$entranceInfoStr$1$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Boolean invoke(String str14, String str15) {
                        String str16 = str15;
                        boolean z = true;
                        if (!(!params.isEmpty()) || !C337620D5h.LIZJ(str16)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                });
            }
            if (iEntranceInfoLIZ != null) {
                C338110D7e.LIZIZ(iEntranceInfoLIZ, new Pair[]{TuplesKt.to("live_list_channel", str2)}, AFLambdaS417S0000000_4.get$arr$(10));
            }
            if (iEntranceInfoLIZ != null) {
                Pair<String, ? extends Object>[] pairArr4 = new Pair[1];
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str4);
                if (strTakeIfNotEmpty == null) {
                    strTakeIfNotEmpty = C0OTZ.LIZIZ();
                }
                pairArr4[0] = TuplesKt.to("ecom_scene_id", strTakeIfNotEmpty);
                iEntranceInfoLIZ.putAll(pairArr4);
            }
            if (iEntranceInfoLIZ != null) {
                entranceInfoString = iEntranceInfoLIZ.getEntranceInfoString();
            } else {
                entranceInfoString = null;
            }
            if (entranceInfoString == null) {
                entranceInfoString = null;
            } else {
                C338110D7e.LIZJ(EnumEntranceInfoScene.ECOM_LIVE_REQUEST, entranceInfoString);
            }
            String strEncode = Uri.encode(entranceInfoString);
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            return strEncode;
        } catch (Exception e3) {
            e = e3;
        }
    }
}
