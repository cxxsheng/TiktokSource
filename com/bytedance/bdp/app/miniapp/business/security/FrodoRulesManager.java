package com.bytedance.bdp.app.miniapp.business.security;

import X.C475400Idr;
import X.C475420Idt;
import X.C475430Idu;
import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FrodoRulesManager {
    public static final FrodoRulesManager INSTANCE = new FrodoRulesManager();
    public static Application LIZ;
    public static final C475400Idr LIZIZ;

    public static SharedPreferences LIZIZ() {
        if (LIZ == null) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
            LIZ = hostApplication;
        }
        BdpAppKVService bdpAppKVService = (BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class);
        Application application = LIZ;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("application");
            application = null;
        }
        SharedPreferences processSafeSp = bdpAppKVService.getProcessSafeSp(application, "mp_frodo_rules");
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInst().getService(Bdp…eSp(application, SP_NAME)");
        return processSafeSp;
    }

    public final JSONObject LIZ() {
        JSONObject jSONObjectPut;
        synchronized (this) {
            JSONObject jSONObject = new JSONObject();
            C475400Idr c475400Idr = LIZIZ;
            jSONObjectPut = jSONObject.put("scene_id", c475400Idr.LIZ).put("scene_version", c475400Idr.LIZIZ).put("workflow_id", c475400Idr.LIZJ).put("event_id", c475400Idr.LIZLLL);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           … this.localRules.eventId)");
        }
        return jSONObjectPut;
    }

    public final JSONObject LIZJ() {
        boolean z;
        synchronized (this) {
            C475400Idr c475400Idr = LIZIZ;
            String str = c475400Idr.LIZIZ;
            boolean z2 = false;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                HashMap<String, ArrayList<C475430Idu>> map = c475400Idr.LJ;
                if (map == null || map.isEmpty()) {
                    z2 = true;
                }
                if (!z2) {
                    return c475400Idr.LIZ();
                }
            }
            return null;
        }
    }

    static {
        boolean z;
        int i;
        char c;
        String strOptString;
        String strOptString2;
        String strOptString3;
        C475400Idr c475400Idr = null;
        String jsonStr = LIZIZ().getString("rules", null);
        if (jsonStr != null && !StringsKt__StringsKt.isBlank(jsonStr)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
            try {
                JSONObject jSONObject = new JSONObject(jsonStr);
                String strOptString4 = jSONObject.optString("scene_id");
                if (strOptString4 != null && !StringsKt__StringsKt.isBlank(strOptString4) && (strOptString = jSONObject.optString("scene_version")) != null && !StringsKt__StringsKt.isBlank(strOptString) && (strOptString2 = jSONObject.optString("workflow_id")) != null && !StringsKt__StringsKt.isBlank(strOptString2) && (strOptString3 = jSONObject.optString("event_id")) != null && !StringsKt__StringsKt.isBlank(strOptString3)) {
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("forbidden_versions");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            hashSet.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2));
                        }
                    }
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rules");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            JSONArray jSONArray = new JSONArray(jSONObjectOptJSONObject.get(key).toString());
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            ArrayList arrayList = new ArrayList();
                            int length2 = jSONArray.length();
                            for (int i3 = 0; i3 < length2; i3++) {
                                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i3);
                                Intrinsics.checkNotNullExpressionValue(jSONObject2, "tmpArray.getJSONObject(i)");
                                C475430Idu c475430IduLIZ = C475420Idt.LIZ(jSONObject2);
                                if (c475430IduLIZ != null) {
                                    arrayList.add(c475430IduLIZ);
                                }
                            }
                            map.put(key, arrayList);
                        }
                    }
                    c475400Idr = new C475400Idr(strOptString4, strOptString, strOptString2, strOptString3, map, hashSet);
                } else {
                    i = 1;
                    c = 0;
                    if (0 == 0) {
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.fro4", "reafjsonstr", "org/json/JSONException", ProfileManager.VERSION);
                i = 1;
                c = 0;
                BdpLogger.e("FrodoRulesManager", e.getMessage());
            }
            LIZIZ = c475400Idr;
        }
        i = 1;
        c = 0;
        Object[] objArr = new Object[i];
        objArr[c] = "本地无有效的规则，清理一下，防止异常的存储阻碍更新";
        BdpLogger.i("FrodoRulesManager", objArr);
        INSTANCE.getClass();
        LIZIZ().edit().clear().apply();
        c475400Idr = new C475400Idr(null, null, null, null, null, new HashSet());
        LIZIZ = c475400Idr;
    }

    public final boolean isCorpusVersionValid(String versionToCheck) {
        boolean z;
        Intrinsics.checkNotNullParameter(versionToCheck, "versionToCheck");
        synchronized (this) {
            z = !LIZIZ.LJFF.contains(versionToCheck);
        }
        return z;
    }

    public final void LIZLLL(String sceneVersion, String sceneId, String workflowId, String eventId, JSONArray newRules, JSONArray jSONArray) {
        HashMap<String, ArrayList<C475430Idu>> map;
        Intrinsics.checkNotNullParameter(sceneVersion, "sceneVersion");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(workflowId, "workflowId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(newRules, "newRules");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("规则组更新: ");
        sb.append(LIZIZ.LIZIZ);
        sb.append(" -> ");
        sb.append(sceneVersion);
        BdpLogger.i("FrodoRulesManager", StringBuilderCache.release(sb));
        synchronized (this) {
            if (jSONArray != null) {
                HashSet hashSet = new HashSet();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArray.getString(i));
                }
                C475400Idr c475400Idr = LIZIZ;
                if (!Intrinsics.areEqual(hashSet, c475400Idr.LJFF)) {
                    c475400Idr.LJFF.addAll(hashSet);
                    c475400Idr.LJFF.retainAll(hashSet);
                    INSTANCE.getClass();
                    LIZIZ().edit().putString("rules", c475400Idr.toString()).apply();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("禁用版本更新: ");
                    sb2.append(c475400Idr.LJFF);
                    BdpLogger.i("FrodoRulesManager", StringBuilderCache.release(sb2));
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" - local: ");
            C475400Idr c475400Idr2 = LIZIZ;
            sb3.append(c475400Idr2.LJ);
            sb3.append("\n - new: ");
            sb3.append(newRules);
            BdpLogger.d("FrodoRulesManager", StringBuilderCache.release(sb3));
            if (!StringsKt__StringsKt.isBlank(sceneVersion) && !StringsKt__StringsKt.isBlank(sceneId) && !StringsKt__StringsKt.isBlank(workflowId) && !StringsKt__StringsKt.isBlank(eventId)) {
                if (Intrinsics.areEqual(sceneVersion, c475400Idr2.LIZIZ) && (map = c475400Idr2.LJ) != null && !map.isEmpty()) {
                    BdpLogger.i("FrodoRulesManager", "规则组更新: 前后一致保持不变");
                    return;
                }
                HashMap<String, ArrayList<C475430Idu>> map2 = new HashMap<>();
                int length2 = newRules.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObjectOptJSONObject = newRules.optJSONObject(i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "newRules.optJSONObject(i)");
                    C475430Idu c475430IduLIZ = C475420Idt.LIZ(jSONObjectOptJSONObject);
                    if (c475430IduLIZ != null) {
                        String str = c475430IduLIZ.LIZ;
                        C475400Idr c475400Idr3 = LIZIZ;
                        HashMap<String, ArrayList<C475430Idu>> map3 = c475400Idr3.LJ;
                        if (map3 != null && map3.containsKey(str)) {
                            HashMap<String, ArrayList<C475430Idu>> map4 = c475400Idr3.LJ;
                            Intrinsics.checkNotNull(map4);
                            ArrayList<C475430Idu> arrayList = map4.get(str);
                            Intrinsics.checkNotNull(arrayList);
                            ArrayList<C475430Idu> arrayList2 = arrayList;
                            if (!(!arrayList2.isEmpty()) || !Intrinsics.areEqual(arrayList2.get(0).LIZJ, c475430IduLIZ.LIZJ)) {
                                map2.put(str, CollectionsKt__CollectionsKt.arrayListOf(c475430IduLIZ));
                                int i3 = 0;
                                do {
                                    if (i3 < arrayList2.size()) {
                                        ArrayList<C475430Idu> arrayList3 = map2.get(str);
                                        Intrinsics.checkNotNull(arrayList3);
                                        arrayList3.add(arrayList2.get(i3));
                                    }
                                    i3++;
                                } while (i3 < 2);
                            }
                        } else {
                            map2.put(str, CollectionsKt__CollectionsKt.arrayListOf(c475430IduLIZ));
                        }
                    }
                }
                C475400Idr c475400Idr4 = LIZIZ;
                c475400Idr4.LJ = map2;
                c475400Idr4.LIZIZ = sceneVersion;
                c475400Idr4.LIZ = sceneId;
                c475400Idr4.LIZJ = workflowId;
                c475400Idr4.LIZLLL = eventId;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("规则组更新: 完成，新版本为 ");
                sb4.append(c475400Idr4.LIZIZ);
                BdpLogger.i("FrodoRulesManager", StringBuilderCache.release(sb4));
                String string = c475400Idr4.toString();
                INSTANCE.getClass();
                LIZIZ().edit().putString("rules", string).apply();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("规则组存储: ");
                sb5.append(string);
                BdpLogger.d("FrodoRulesManager", StringBuilderCache.release(sb5));
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("规则组更新: 存在空字符串 (");
            sb6.append(sceneVersion);
            sb6.append(", ");
            sb6.append(sceneId);
            sb6.append(", ");
            sb6.append(workflowId);
            sb6.append(", ");
            sb6.append(eventId);
            sb6.append(')');
            BdpLogger.e("FrodoRulesManager", StringBuilderCache.release(sb6));
        }
    }
}
