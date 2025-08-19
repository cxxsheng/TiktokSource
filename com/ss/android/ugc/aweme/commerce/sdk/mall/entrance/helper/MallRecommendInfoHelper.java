package com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper;

import X.C028B;
import X.C0ND2;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C595190NFy;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallNeedGrassParams;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallRecommendInfoHelper {
    public static final Map<String, String> LJFF = MapsKt__MapsKt.mapOf(TuplesKt.to(MallNeedGrassParams.TAB_ID.getValue(), "tab_id"), TuplesKt.to(MallNeedGrassParams.PRODUCT_ID.getValue(), "triggers"), TuplesKt.to(MallNeedGrassParams.SAME_ITEMS.getValue(), "wysiwyg_items"), TuplesKt.to(MallNeedGrassParams.VIDEO_ID.getValue(), "video_id"), TuplesKt.to(MallNeedGrassParams.VIDEO_TYPE.getValue(), "video_type"), TuplesKt.to(MallNeedGrassParams.IS_STRONGLY_RECOMMEND.getValue(), "strongly_recommend"), TuplesKt.to(MallNeedGrassParams.SAME_SCENE_ID.getValue(), "wysiwyg_scene_id"), TuplesKt.to(MallNeedGrassParams.SAME_BLOCK_NAME.getValue(), "wysiwyg_block_name"), TuplesKt.to(MallNeedGrassParams.TRAFFIC_FROM.getValue(), "traffic_from"), TuplesKt.to("video_guide_mall", "video_guide_mall"), TuplesKt.to(MallNeedGrassParams.AFTER_VIDEO_OPERATION_WORD.getValue(), "after_video_operation_word"));
    public Map<String, ? extends Object> LIZ;
    public final Lazy LIZIZ;
    public Map<String, String> LIZJ;
    public boolean LIZLLL;
    public String LJ;

    public MallRecommendInfoHelper(Map<String, ? extends Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        this.LIZ = queryMap;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(548));
        this.LJ = "";
    }

    public final Map LIZ(String str, String str2, boolean z) {
        String str3;
        boolean z2;
        String str4;
        Map<String, String> mutableMap;
        boolean z3;
        String string;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        JSONObject jSONObject;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        JSONObject jSONObjectPut;
        boolean z12;
        String value;
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            return null;
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        String str5 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        if (!iCommerceServiceLIZIZ.isMallNeedGetGrassParams(str3) && !Intrinsics.areEqual(str, "product_flow_page_inflow_card")) {
            return null;
        }
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            Object obj = this.LIZ.get("enter_method");
            if (obj != null) {
                str2 = obj.toString();
            } else {
                str2 = null;
            }
        }
        C0ND2.LIZ.getClass();
        if (C0ND2.LIZ() && this.LIZLLL && Intrinsics.areEqual(str2, this.LJ)) {
            mutableMap = this.LIZJ;
        } else {
            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
            C595190NFy.LIZ.getClass();
            String strLIZ = C595190NFy.LIZ(str);
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            mutableMap = MapsKt__MapsKt.toMutableMap(iCommerceServiceLIZIZ2.getGrassParams(strLIZ, str4));
            if (Intrinsics.areEqual(str, "product_flow_page_inflow_card")) {
                String str6 = C1027220cjF.LIZIZ().getVideoGuideMallForInflowFeed().get("video_guide_mall");
                if (str6 != null) {
                    str5 = str6;
                }
                mutableMap.put("video_guide_mall", str5);
            }
            String string2 = mutableMap.get(MallNeedGrassParams.SEARCH_SCHEMA.getValue());
            String str7 = mutableMap.get("video_guide_mall");
            if (str7 != null && str7.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = mutableMap.get("video_guide_mall");
                if (str2 != null && str2.length() != 0) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (!z9) {
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z11) {
                        try {
                            JSONObject jSONObjectLJ = C1027390cjW.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            if (jSONObjectLJ != null && (jSONObjectPut = jSONObjectLJ.put("enter_method", str2)) != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.mal33", "insenmettjstr", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    mutableMap.put("video_guide_mall", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                string2 = C028B.LIZIZ(string2, "video_guide_mall", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            Object obj2 = this.LIZ.get("xtab_toast_info");
            if (obj2 != null) {
                string = obj2.toString();
            } else {
                string = null;
            }
            if (string2 != null && string2.length() != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4) {
                if (string != null && string.length() != 0) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!z6) {
                    try {
                        Uri uri = Uri.parse(string2);
                        Uri.Builder builderBuildUpon = Uri.parse(string2).buildUpon();
                        builderBuildUpon.clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                        for (String str8 : queryParameterNames) {
                            if (!Intrinsics.areEqual("trans_event_extra", str8)) {
                                builderBuildUpon.appendQueryParameter(str8, uri.getQueryParameter(str8));
                            }
                        }
                        String queryParameter = uri.getQueryParameter("trans_event_extra");
                        if (queryParameter != null && queryParameter.length() != 0) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (!z7) {
                            jSONObject = new JSONObject(queryParameter);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.put("xtab_toast_info", string);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2.length() > 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            builderBuildUpon.appendQueryParameter("trans_event_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        }
                        string2 = builderBuildUpon.build().toString();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.SchemaUtilsKt", "appendParameterToMapInSchema", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            if (string2 != null && string2.length() != 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                mutableMap.put(MallNeedGrassParams.SEARCH_SCHEMA.getValue(), string2);
            }
            this.LIZJ = mutableMap;
            this.LIZLLL = true;
            this.LJ = str2;
        }
        if (mutableMap == null) {
            return null;
        }
        if (!z) {
            return mutableMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mutableMap.entrySet()) {
            String str9 = LJFF.get(entry.getKey());
            if (str9 != null && str9.length() != 0) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (!z12) {
                if (Intrinsics.areEqual(str9, "triggers")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("2_");
                    sb.append(entry.getValue());
                    value = StringBuilderCache.release(sb);
                } else {
                    value = entry.getValue();
                }
                linkedHashMap.put(str9, value);
            } else {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            return null;
        }
        return linkedHashMap;
    }
}
