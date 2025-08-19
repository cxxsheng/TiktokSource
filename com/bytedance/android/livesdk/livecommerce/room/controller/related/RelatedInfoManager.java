package com.bytedance.android.livesdk.livecommerce.room.controller.related;

import X.C2179701ACf;
import X.C2345511Gks;
import X.C523401u9;
import X.C620250OEi;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.scene.Scene;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class RelatedInfoManager {
    public static final Lazy<JSONObject> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(3));
    public volatile Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> LIZ;
    public volatile Map<String, JSONObject> LIZIZ;
    public volatile Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> LIZJ;
    public volatile Map<String, JSONObject> LIZLLL;

    public final String LJI(IRelatedInfoManager$Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObjectLJ = LJ(scene);
        if (jSONObjectLJ != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
        }
        return null;
    }

    public static Map LJII(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        HashMap map = null;
        if (jSONArray != null) {
            if (jSONArray.length() > 0) {
                map = new HashMap(jSONArray.length());
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    String strOptString = jSONObject.optString("id");
                    if (C620250OEi.LIZ(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("client_config")) != null) {
                        map.put(strOptString, jSONObjectOptJSONObject);
                    }
                }
            }
        }
        return map;
    }

    public final boolean LIZ(IRelatedInfoManager$FromSource fromSource) {
        IRelatedInfoManager$FromSource first;
        int priority;
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair = this.LIZ;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (first != null) {
            priority = first.getPriority();
        } else {
            priority = 0;
        }
        if (priority >= fromSource.getPriority() && (priority != fromSource.getPriority() || first == fromSource)) {
            return false;
        }
        return true;
    }

    public final JSONObject LJ(IRelatedInfoManager$Scene scene) {
        JSONObject second;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject second2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("RelatedInfoManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRelatedInfoJson scene:");
        sb.append(scene.getValue());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        String str = "";
        if (scene == IRelatedInfoManager$Scene.PROMOTION_LIST && this.LIZJ != null) {
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("RelatedInfoManager");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getRelatedInfoJson scene:");
            sb2.append(scene.getValue());
            sb2.append(" return tempRelatedInfo: ");
            sb2.append(this.LIZJ);
            eCLoggerTag2.i(StringBuilderCache.release(sb2));
            Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair = this.LIZJ;
            if (pair != null) {
                second2 = pair.getSecond();
            } else {
                second2 = null;
            }
            JSONObject jSONObjectLJFF = LJFF(scene, second2, this.LIZLLL);
            if (jSONObjectLJFF != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF)) != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            }
            LJIIJ(str, scene, false);
            if (!LIZIZ(jSONObjectLJFF, scene)) {
                return null;
            }
            return jSONObjectLJFF;
        }
        Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair2 = this.LIZ;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        JSONObject jSONObjectLJFF2 = LJFF(scene, second, this.LIZIZ);
        if (jSONObjectLJFF2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF2)) != null) {
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        LJIIJ(str, scene, false);
        if (!LIZIZ(jSONObjectLJFF2, scene)) {
            return null;
        }
        return jSONObjectLJFF2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[Catch: all -> 0x01dd, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0023, B:9:0x002b, B:12:0x004b, B:14:0x004f, B:17:0x0071, B:19:0x0079, B:21:0x007d, B:23:0x0085, B:28:0x0096, B:29:0x00a5, B:31:0x00ac, B:33:0x00f2, B:34:0x00f6, B:35:0x00fc, B:36:0x0105, B:38:0x010b, B:40:0x0119, B:41:0x0145, B:42:0x0152, B:44:0x0158, B:45:0x0162, B:46:0x0166, B:48:0x016c, B:49:0x0179, B:51:0x0181, B:53:0x0185, B:54:0x0189, B:55:0x018b, B:57:0x01b4, B:24:0x008a, B:26:0x008e), top: B:66:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(boolean r12) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager.LIZJ(boolean):void");
    }

    public final String LIZLLL(String id, IRelatedInfoManager$Scene scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject second = null;
        if (scene == IRelatedInfoManager$Scene.PROMOTION_LIST && this.LIZJ != null) {
            Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair = this.LIZJ;
            if (pair != null) {
                second = pair.getSecond();
            }
            return LJIIIZ(id, scene, second, this.LIZLLL);
        }
        Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair2 = this.LIZ;
        if (pair2 != null) {
            second = pair2.getSecond();
        }
        return LJIIIZ(id, scene, second, this.LIZIZ);
    }

    public static boolean LIZIZ(JSONObject jSONObject, IRelatedInfoManager$Scene iRelatedInfoManager$Scene) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int length;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        int ec_live_related_info_max_length = eCLiveABUtils.getEC_LIVE_RELATED_INFO_MAX_LENGTH();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("RelatedInfoManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("relatedInfoLegalMaxLength is ");
        sb.append(ec_live_related_info_max_length);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (ec_live_related_info_max_length <= 0 || jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null || strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() <= ec_live_related_info_max_length) {
            return true;
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("related_info", String.valueOf(jSONObject));
        pairArr[1] = TuplesKt.to("related_info_max_length", String.valueOf(eCLiveABUtils.getEC_LIVE_RELATED_INFO_MAX_LENGTH()));
        if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
            length = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3.length();
        } else {
            length = 0;
        }
        pairArr[2] = TuplesKt.to("related_info_length", String.valueOf(length));
        pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, iRelatedInfoManager$Scene.getValue());
        ECLocalError.INSTANCE.e("ec_live_related_info", MapsKt__MapsKt.mapOf(pairArr).toString(), null, null);
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        }
        LJIIJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, iRelatedInfoManager$Scene, true);
        return false;
    }

    public final synchronized void LJIIJJI(String relatedInfo, IRelatedInfoManager$FromSource fromSource) {
        IRelatedInfoManager$FromSource first;
        IRelatedInfoManager$FromSource first2;
        Intrinsics.checkNotNullParameter(relatedInfo, "relatedInfo");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("RelatedInfoManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRelatedInfo relatedInfo: ");
        sb.append(relatedInfo);
        sb.append(" fromSource: ");
        sb.append(fromSource.name());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        JSONObject jSONObjectLIZJ = C620250OEi.LIZJ(relatedInfo);
        if (jSONObjectLIZJ != null) {
            JSONObject second = null;
            if (fromSource == IRelatedInfoManager$FromSource.ENTER_ROOM_API) {
                Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair = this.LIZ;
                if (pair != null) {
                    second = pair.getSecond();
                }
                C523401u9.LIZ(jSONObjectLIZJ, second, false);
            }
            int i = C2179701ACf.LIZ[fromSource.ordinal()];
            if (i != 1 && i != 2) {
                Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair2 = this.LIZ;
                if (pair2 == null || (first2 = pair2.getFirst()) == null || fromSource.getPriority() >= first2.getPriority()) {
                    this.LIZIZ = LJII(jSONObjectLIZJ.optJSONArray("related_config"));
                    this.LIZ = TuplesKt.to(fromSource, jSONObjectLIZJ);
                    ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("RelatedInfoManager");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateRelatedInfo save relatedInfo: ");
                    sb2.append(jSONObjectLIZJ);
                    sb2.append(" fromSource: ");
                    sb2.append(fromSource.name());
                    sb2.append(" relatedInfoConfig: ");
                    sb2.append(this.LIZIZ);
                    eCLoggerTag2.i(StringBuilderCache.release(sb2));
                }
            } else {
                Pair<? extends IRelatedInfoManager$FromSource, ? extends JSONObject> pair3 = this.LIZJ;
                if (pair3 == null || (first = pair3.getFirst()) == null || fromSource.getPriority() >= first.getPriority()) {
                    this.LIZLLL = LJII(jSONObjectLIZJ.optJSONArray("related_config"));
                    this.LIZJ = TuplesKt.to(fromSource, jSONObjectLIZJ);
                    ECLogService.ECLogger eCLoggerTag3 = eCLogService.tag("RelatedInfoManager");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateRelatedInfo save tempRelatedInfo: ");
                    sb3.append(jSONObjectLIZJ);
                    eCLoggerTag3.i(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    public static String LJIIIIZZ(String str, IRelatedInfoManager$Scene iRelatedInfoManager$Scene, Map map) {
        JSONObject jSONObject;
        Collection collectionEmptyList;
        if (map != null && (jSONObject = (JSONObject) ((HashMap) map).get(str)) != null && jSONObject.optInt("list_show_count", 0) > 0) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("type");
            if (jSONArrayOptJSONArray != null) {
                collectionEmptyList = StringExtensionsKt.LIZJ(jSONArrayOptJSONArray);
            } else {
                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if ((collectionEmptyList instanceof Collection) && collectionEmptyList.isEmpty()) {
                return null;
            }
            Iterator it = collectionEmptyList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), iRelatedInfoManager$Scene.getValue())) {
                    return jSONObject.optString("ab_type", "");
                }
            }
            return null;
        }
        return null;
    }

    public static void LJIIJ(String str, IRelatedInfoManager$Scene iRelatedInfoManager$Scene, boolean z) {
        Action action;
        int i = C2179701ACf.LIZIZ[iRelatedInfoManager$Scene.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                if (z) {
                    action = Action.ENTER_FROM_RELATED_INFO_FAIL;
                } else {
                    action = Action.ENTER_FROM_RELATED_INFO;
                }
            } else if (z) {
                action = Action.GOODS_CARD_RELATED_INFO_FAIL;
            } else {
                action = Action.GOODS_CARD_RELATED_INFO;
            }
        } else if (z) {
            action = Action.SHOP_LIST_RELATED_INFO_FAIL;
        } else {
            action = Action.SHOP_LIST_RELATED_INFO;
        }
        C2345511Gks.LIZ(null, null, action, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("related_info", str), TuplesKt.to("related_info_length", String.valueOf(str.length())), TuplesKt.to("related_info_scene", iRelatedInfoManager$Scene.getValue())));
    }

    public static JSONObject LJFF(IRelatedInfoManager$Scene iRelatedInfoManager$Scene, JSONObject jSONObject, Map map) throws JSONException {
        Iterable iterableEmptyList;
        if (!ECLiveABUtils.INSTANCE.getEC_LIVE_ENTER_ROOM_RELATED_MATCH() && iRelatedInfoManager$Scene == IRelatedInfoManager$Scene.ENTER_ROOM_API) {
            return jSONObject;
        }
        if (map == null) {
            if (C2179701ACf.LIZIZ[iRelatedInfoManager$Scene.ordinal()] != 1) {
                jSONObject = null;
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("RelatedInfoManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRelatedInfoJson scene:");
            sb.append(iRelatedInfoManager$Scene.getValue());
            sb.append(" return relatedInfo: ");
            sb.append(jSONObject);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            return jSONObject;
        }
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("RelatedInfoManager");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRelatedInfoJson scene:");
        sb2.append(iRelatedInfoManager$Scene.getValue());
        sb2.append(" relatedConfig: ");
        sb2.append(map);
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject value = (JSONObject) ((HashMap) map).get(next);
            if (value == null) {
                value = LJ.getValue();
            }
            JSONArray jSONArrayOptJSONArray = value.optJSONArray("type");
            if (jSONArrayOptJSONArray != null) {
                iterableEmptyList = StringExtensionsKt.LIZJ(jSONArrayOptJSONArray);
            } else {
                iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it = iterableEmptyList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next2 = it.next();
                    if (Intrinsics.areEqual(next2, iRelatedInfoManager$Scene.getValue())) {
                        if (next2 != null) {
                            jSONObject2.put(next, jSONObject.optString(next));
                        }
                    }
                }
            }
        }
        if (jSONObject2.length() == 0) {
            ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("RelatedInfoManager");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getRelatedInfoJson scene:");
            sb3.append(iRelatedInfoManager$Scene.getValue());
            sb3.append(" result is empty");
            eCLoggerTag3.d(StringBuilderCache.release(sb3));
            return null;
        }
        List<String> relatedInfoCommonKey = EComABUtils.getRelatedInfoCommonKey();
        ECLogService.ECLogger eCLoggerTag4 = ECLogService.INSTANCE.tag("RelatedInfoManager");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getRelatedInfoJson scene:");
        sb4.append(iRelatedInfoManager$Scene.getValue());
        sb4.append(" relatedInfoCommonKey: ");
        sb4.append(relatedInfoCommonKey);
        eCLoggerTag4.d(StringBuilderCache.release(sb4));
        Intrinsics.checkNotNull(relatedInfoCommonKey);
        for (String str : relatedInfoCommonKey) {
            Object objOpt = jSONObject.opt(str);
            if (objOpt != null) {
                jSONObject2.put(str, objOpt);
            }
        }
        ECLogService.ECLogger eCLoggerTag5 = ECLogService.INSTANCE.tag("RelatedInfoManager");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getRelatedInfoJson scene:");
        sb5.append(iRelatedInfoManager$Scene.getValue());
        sb5.append(" result: ");
        sb5.append(jSONObject2);
        eCLoggerTag5.i(StringBuilderCache.release(sb5));
        if (jSONObject2.length() <= 0) {
            return null;
        }
        return jSONObject2;
    }

    public static String LJIIIZ(String str, IRelatedInfoManager$Scene iRelatedInfoManager$Scene, JSONObject jSONObject, Map map) {
        JSONObject jSONObject2;
        Collection collectionEmptyList;
        if (map != null && (jSONObject2 = (JSONObject) ((HashMap) map).get(str)) != null && jSONObject2.optInt("list_show_count", 0) > 0) {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("type");
            if (jSONArrayOptJSONArray != null) {
                collectionEmptyList = StringExtensionsKt.LIZJ(jSONArrayOptJSONArray);
            } else {
                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if ((collectionEmptyList instanceof Collection) && collectionEmptyList.isEmpty()) {
                return null;
            }
            Iterator it = collectionEmptyList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), iRelatedInfoManager$Scene.getValue())) {
                    if (jSONObject == null) {
                        return null;
                    }
                    return jSONObject.optString(str, "");
                }
            }
            return null;
        }
        return null;
    }
}
