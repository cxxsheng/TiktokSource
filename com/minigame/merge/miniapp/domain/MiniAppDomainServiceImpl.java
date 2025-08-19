package com.minigame.merge.miniapp.domain;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.pkg.PkgSources;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppDomainServiceImpl extends DomainService {
    public String a;
    public volatile Map<String, ? extends List<String>> b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map] */
    @Override // com.bytedance.bdp.appbase.service.protocol.domains.DomainService
    public Map<String, List<String>> getDomainMap() {
        ConcurrentHashMap<String, ArrayList<String>> allWhiteDomains;
        String strDomains;
        boolean z;
        ?? linkedHashMap;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && (strDomains = metaInfo.domains()) != null && !Intrinsics.areEqual(this.a, strDomains)) {
            if (strDomains.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap = MapsKt__MapsKt.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                try {
                    JSONObject jSONObject = new JSONObject(strDomains);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
                        if (jSONArrayOptJSONArray != null) {
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "valueList.optString(j)");
                                arrayList.add(strOptString);
                            }
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            linkedHashMap.put(key, arrayList);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.dom.min128", "padomma", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            this.b = linkedHashMap;
            this.a = strDomains;
        }
        AppConfig appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            allWhiteDomains = appConfigCache.getAllWhiteDomains();
        } else {
            allWhiteDomains = null;
        }
        if (allWhiteDomains != null) {
            Map<String, ? extends List<String>> map = this.b;
            if (map != null) {
                HashMap map2 = new HashMap(map);
                Set<Map.Entry<String, ArrayList<String>>> setEntrySet = allWhiteDomains.entrySet();
                if (setEntrySet != null) {
                    Iterator it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        List list = (List) map2.get(entry.getKey());
                        if (list == null) {
                            map2.put(entry.getKey(), entry.getValue());
                        } else {
                            map2.put(entry.getKey(), CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) entry.getValue()));
                        }
                    }
                }
                return map2;
            }
            return allWhiteDomains;
        }
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppDomainServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
