package com.ss.android.ugc.aweme.rank.impl.search.utils;

import X.C13H0;
import X.C1544500qBZ;
import X.C780680Ud5;
import X.C890590Ypy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SearchTraceUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(820));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(821));

    public static String LIZIZ(List list) {
        JSONObject jSONObject;
        StringBuilder sb = new StringBuilder("[");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C890590Ypy c890590Ypy = (C890590Ypy) it.next();
                if (c890590Ypy != null) {
                    jSONObject = c890590Ypy.LIZLLL;
                } else {
                    jSONObject = null;
                }
                sb.append(String.valueOf(jSONObject));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZJ(C13H0 params, String errorMsg) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LIZ(BgAudioManagerClient.API_CALLBACK_EXCEPTION, params, BgAudioManagerClient.API_CALLBACK_EXCEPTION, MapsKt__MapsKt.mapOf(TuplesKt.to("trigger_source", String.valueOf(params.LIZ)), TuplesKt.to("err_code", "0"), TuplesKt.to("err_msg", errorMsg), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - params.LIZJ))));
    }

    public static void LJ(C13H0 params, C780680Ud5 c780680Ud5) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("trigger_source", String.valueOf(params.LIZ));
        pairArr[1] = TuplesKt.to("return_item_list", LIZIZ(params.LJI));
        pairArr[2] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - params.LIZJ));
        if (c780680Ud5 != null) {
            numValueOf = Integer.valueOf(c780680Ud5.LIZ());
        } else {
            numValueOf = null;
        }
        pairArr[3] = TuplesKt.to("operate_type", String.valueOf(numValueOf));
        pairArr[4] = TuplesKt.to("insert_count", String.valueOf(params.LJIILJJIL));
        LIZ("replace_item_success", params, "replace_item_success", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LJFF(C13H0 params, String errorMsg) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LIZ("request_failed", params, "request_failed", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger_source", String.valueOf(params.LIZ)), TuplesKt.to("err_code", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("err_msg", errorMsg), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - params.LIZJ))));
    }

    public static void LIZLLL(C13H0 params, String errorMsg, C780680Ud5 c780680Ud5) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("trigger_source", String.valueOf(params.LIZ));
        pairArr[1] = TuplesKt.to("err_code", ProfileManager.VERSION);
        pairArr[2] = TuplesKt.to("err_msg", errorMsg);
        pairArr[3] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - params.LIZJ));
        if (c780680Ud5 != null) {
            numValueOf = Integer.valueOf(c780680Ud5.LIZ());
        } else {
            numValueOf = null;
        }
        pairArr[4] = TuplesKt.to("operate_type", String.valueOf(numValueOf));
        pairArr[5] = TuplesKt.to("insert_count", String.valueOf(params.LJIILJJIL));
        LIZ("replace_item_failed", params, "replace_itme_failed", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LIZ(String status, C13H0 params, String msg, Map map) {
        int i;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i2 = -1;
        if (params.LIZIZ) {
            double[] dArr = (double[]) ((IRankDepend) LIZ.getValue()).LJJIJ();
            int length = dArr.length;
            i = 0;
            while (i < length) {
                if (dArr[i] != 0.0d) {
                    i++;
                } else {
                    i2 = i;
                    break;
                }
            }
        } else {
            double[] dArr2 = (double[]) ((IRankDepend) LIZIZ.getValue()).LJJIJ();
            int length2 = dArr2.length;
            i = 0;
            while (i < length2) {
                if (dArr2[i] != 0.0d) {
                    i++;
                } else {
                    i2 = i;
                    break;
                }
            }
        }
        int i3 = i2 - 1;
        List<C890590Ypy> list = params.LJFF;
        int iLLLLLLIL = ((IRankDepend) LIZIZ.getValue()).LLLLLLIL();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("status", status);
        pairArr[1] = TuplesKt.to("trigger_source", String.valueOf(params.LIZ));
        pairArr[2] = TuplesKt.to("message", msg);
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        pairArr[3] = TuplesKt.to("item_count", String.valueOf(numValueOf));
        pairArr[4] = TuplesKt.to("cur_item_list", LIZIZ(list));
        pairArr[5] = TuplesKt.to("cur_index", String.valueOf(i3));
        pairArr[6] = TuplesKt.to("is_double_rerank", String.valueOf(iLLLLLLIL));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("search_ad_pitaya_rerank_trace", mapHashMapOf);
        }
    }
}
