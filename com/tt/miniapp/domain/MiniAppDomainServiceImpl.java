package com.tt.miniapp.domain;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
    public volatile Map<String, ? extends List<String>> domainMap;
    public String mCacheDomains;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.domains.DomainService
    public Map<String, List<String>> getDomainMap() {
        ConcurrentHashMap<String, ArrayList<String>> allWhiteDomains;
        String strDomains;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && (strDomains = metaInfo.domains()) != null && !Intrinsics.areEqual(this.mCacheDomains, strDomains)) {
            this.domainMap = parseDomainMap(strDomains);
            this.mCacheDomains = strDomains;
        }
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null && (allWhiteDomains = appConfigCache.getAllWhiteDomains()) != null) {
            return mergeDomains(this.domainMap, allWhiteDomains);
        }
        return this.domainMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppDomainServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    private final Map<String, List<String>> parseDomainMap(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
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
            CatcherTrace.reportThrowable(e, "c.tt.m.dom.min128", "padomma", "org/json/JSONException", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, List<String>> mergeDomains(Map<String, ? extends List<String>> map, Map<String, ? extends List<String>> map2) {
        Set<Map.Entry> setEntrySet;
        if (map == null) {
            return map2;
        }
        HashMap map3 = new HashMap(map);
        if (map2 != 0 && (setEntrySet = map2.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                List list = (List) map3.get(entry.getKey());
                if (list == null) {
                    map3.put(entry.getKey(), entry.getValue());
                } else {
                    map3.put(entry.getKey(), CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) entry.getValue()));
                }
            }
        }
        return map3;
    }
}
