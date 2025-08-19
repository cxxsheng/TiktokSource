package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget;

import X.AbstractC881270Yaw;
import X.C0YHF;
import X.C1181120gjT;
import X.C881100Yaf;
import X.C881280Yax;
import X.C888360YmN;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnInnerReRankExperiment;
import com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartInData;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartOutData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchInnerReRankPitayaManager {
    public static long LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(196));

    public static JSONObject LIZJ(C888360YmN c888360YmN) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (c888360YmN != null) {
            try {
                jSONObject.put("search_result_id", c888360YmN.LIZ);
                jSONObject.put("outside_search_id", c888360YmN.LIZIZ);
                jSONObject.put("inside_search_id", c888360YmN.LIZJ);
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.w.sea25", "buancdoc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:8:0x0021, B:11:0x0047, B:14:0x0053, B:22:0x0063, B:66:0x0114, B:67:0x0117, B:23:0x007e, B:26:0x0084, B:28:0x008c, B:30:0x0092, B:32:0x0098, B:35:0x00a2, B:43:0x00b2, B:44:0x00cc, B:46:0x00d2, B:49:0x00dc, B:57:0x00ec, B:59:0x0101, B:61:0x0107, B:62:0x010b), top: B:71:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2 A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:8:0x0021, B:11:0x0047, B:14:0x0053, B:22:0x0063, B:66:0x0114, B:67:0x0117, B:23:0x007e, B:26:0x0084, B:28:0x008c, B:30:0x0092, B:32:0x0098, B:35:0x00a2, B:43:0x00b2, B:44:0x00cc, B:46:0x00d2, B:49:0x00dc, B:57:0x00ec, B:59:0x0101, B:61:0x0107, B:62:0x010b), top: B:71:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:8:0x0021, B:11:0x0047, B:14:0x0053, B:22:0x0063, B:66:0x0114, B:67:0x0117, B:23:0x007e, B:26:0x0084, B:28:0x008c, B:30:0x0092, B:32:0x0098, B:35:0x00a2, B:43:0x00b2, B:44:0x00cc, B:46:0x00d2, B:49:0x00dc, B:57:0x00ec, B:59:0x0101, B:61:0x0107, B:62:0x010b), top: B:71:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LJ(java.util.List r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.SearchInnerReRankPitayaManager.LJ(java.util.List):org.json.JSONArray");
    }

    @JvmStatic
    public static final String LJFF(C0YHF c0yhf, Map<String, ? extends Object> map) {
        Object valueForKey;
        IKVStore iKVStoreCreateInMemoryKVStore;
        String strLIZ = "";
        try {
            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            if (featureCore != null && (iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("search_inside_stream")) != null) {
                valueForKey = iKVStoreCreateInMemoryKVStore.getValueForKey("doc_send_back");
            } else {
                valueForKey = null;
            }
            strLIZ = LIZ(valueForKey, c0yhf, map);
            return strLIZ;
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.w.sea25", "ginnreran1fea", "java/lang/Error", ProfileManager.VERSION);
            return strLIZ;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.vie.sta6.w.sea25", "ginnreran1fea", "java/lang/Exception", ProfileManager.VERSION);
            return strLIZ;
        }
    }

    public static String LIZ(Object obj, C0YHF c0yhf, Map map) throws JSONException {
        String str;
        Integer num;
        if (obj == null) {
            obj = new JSONObject();
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            JSONObject jSONObject2 = new JSONObject();
            String str2 = null;
            if (c0yhf != null) {
                str = c0yhf.LIZ;
            } else {
                str = null;
            }
            jSONObject2.put("id", str);
            if (c0yhf != null) {
                num = c0yhf.LIZIZ;
            } else {
                num = null;
            }
            jSONObject2.put("doc_type", num);
            if (c0yhf != null) {
                str2 = c0yhf.LIZJ;
            }
            jSONObject2.put("ala_src", str2);
            if (map != null) {
                JSONObject jSONObject3 = new JSONObject(map);
                Iterator<String> itKeys = jSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject3.get(next));
                }
            }
            jSONObject.put("anchor_doc", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return obj.toString();
    }

    public static String LIZIZ(Object obj, C0YHF c0yhf, Map map, Map map2) {
        String str;
        Integer num;
        Set<Map.Entry> setEntrySet;
        if (obj == null) {
            obj = new JSONObject();
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            JSONObject jSONObject2 = new JSONObject();
            String str2 = null;
            if (c0yhf != null) {
                str = c0yhf.LIZ;
            } else {
                str = null;
            }
            jSONObject2.put("id", str);
            if (c0yhf != null) {
                num = c0yhf.LIZIZ;
            } else {
                num = null;
            }
            jSONObject2.put("doc_type", num);
            if (c0yhf != null) {
                str2 = c0yhf.LIZJ;
            }
            jSONObject2.put("ala_src", str2);
            if (map != null) {
                JSONObject jSONObject3 = new JSONObject(map);
                Iterator<String> itKeys = jSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject3.get(next));
                }
            }
            if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("anchor_doc", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return obj.toString();
    }

    public static void LJI(final String runType, final String str, List list, C888360YmN c888360YmN) {
        String str2;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(runType, "runType");
        if (!MultiColumnInnerReRankExperiment.LIZ()) {
            if (!MixSearchReRankExperiment.LIZ()) {
                return;
            }
            AbstractC881270Yaw abstractC881270Yaw = MixSearchReRankExperiment.LIZ;
            if (!Intrinsics.areEqual(abstractC881270Yaw, C881280Yax.LIZ) && !Intrinsics.areEqual(abstractC881270Yaw, new AbstractC881270Yaw() { // from class: X.0Yay
            })) {
                if (Intrinsics.areEqual(abstractC881270Yaw, C881100Yaf.LIZ)) {
                    str2 = "mix_search_new_layout_inner";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str2 = "mix_search_single_column_inner";
            }
        } else {
            str2 = "mix_search_double_column_inner";
        }
        try {
            JSONArray jSONArrayLJ = LJ(list);
            JSONObject jSONObjectLIZJ = LIZJ(c888360YmN);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[pitayaRequest] runType:");
            sb.append(runType);
            sb.append(" currSearchId:");
            sb.append(str);
            sb.append(" searchRequestStartTime:");
            sb.append(LIZ);
            sb.append(" \n anchorDoc:");
            sb.append(c888360YmN);
            sb.append(" \n anchorDocRes:");
            sb.append(jSONObjectLIZJ);
            sb.append(" \n searchResultList:");
            sb.append(jSONArrayLJ);
            C1181120gjT.LIZ("InnerReRankPitaya", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(runType, "search")) {
                lValueOf = Long.valueOf(LIZ);
            } else {
                lValueOf = null;
            }
            JSONObject jSONObjectLIZLLL = LIZLLL(runType, str, lValueOf, jSONArrayLJ, jSONObjectLIZJ, str2);
            if (jSONObjectLIZLLL == null) {
                return;
            }
            Lazy lazy = LIZIZ;
            if (!((ISearchSmartTaskService) lazy.getValue()).isReady()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[pitayaRequest] pitaya Not Ready! runType:");
                sb2.append(runType);
                sb2.append(" currSearchId:");
                sb2.append(str);
                C1181120gjT.LIZJ("InnerReRankPitaya", StringBuilderCache.release(sb2), null);
                return;
            }
            try {
                ((ISearchSmartTaskService) lazy.getValue()).runTask(new SearchSmartInData("general", str2, "search_inside_stream", jSONObjectLIZLLL, 0.0f, false, null, null, null, 464, null), new SearchSmartCallback() { // from class: X.0YmI
                    @Override // com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback
                    public final void onResult(SearchSmartOutData it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[pitayaRequest runTask] runType:");
                        sb3.append(runType);
                        sb3.append(" currSearchId:");
                        sb3.append(str);
                        sb3.append(", ");
                        sb3.append(it.getSuccess());
                        C1181120gjT.LIZ("InnerReRankPitaya", StringBuilderCache.release(sb3));
                    }
                });
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.w.sea25", "pire", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Exception: Pitaya pitayaRequest Exception: ");
                sb3.append(e.getMessage());
                C1181120gjT.LIZJ("InnerReRankPitaya", StringBuilderCache.release(sb3), null);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static JSONObject LIZLLL(String str, String str2, Long l, JSONArray jSONArray, JSONObject jSONObject, String str3) throws JSONException {
        Pair pair = TuplesKt.to("run_type", str);
        boolean z = false;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pair, TuplesKt.to("curr_search_id", str2), TuplesKt.to(Scene.SCENE_SERVICE, str3), TuplesKt.to("search_time", l), TuplesKt.to("search_result_list", jSONArray), TuplesKt.to("is_single_column", 0), TuplesKt.to("anchor_doc", jSONObject));
        if (mapMutableMapOf == null || mapMutableMapOf.isEmpty()) {
            z = true;
        }
        if (z) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                if (entry.getValue() != null) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.w.sea25", "matj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject2;
        }
    }
}
