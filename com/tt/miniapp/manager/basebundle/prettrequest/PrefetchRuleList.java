package com.tt.miniapp.manager.basebundle.prettrequest;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.map.PreLocationFlavor;
import com.tt.miniapp.storage.Storage;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.tt.miniapphost.process.HostProcessBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PrefetchRuleList {
    public static final Companion Companion = new Companion();
    public final String appId;
    public final boolean appendDomainCookie;
    public final Lazy file$delegate;
    public boolean isPrefetching;
    public final Lazy md5$delegate;
    public final String pagePath;
    public final List<PrefetchRule> prefetchRules;
    public long requestTime;
    public final String startPage;
    public final Lazy tempFile$delegate;

    public final void endRequest() {
        this.isPrefetching = false;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getAppendDomainCookie() {
        return this.appendDomainCookie;
    }

    public final String getPagePath() {
        return this.pagePath;
    }

    public final List<PrefetchRule> getPrefetchRules() {
        return this.prefetchRules;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final String getStartPage() {
        return this.startPage;
    }

    public final boolean isPrefetching() {
        return this.isPrefetching;
    }

    public final void beginRequest() {
        this.requestTime = System.currentTimeMillis();
        this.isPrefetching = true;
    }

    public final File getFile() {
        return (File) this.file$delegate.getValue();
    }

    public final String getMd5() {
        Object value = this.md5$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-md5>(...)");
        return (String) value;
    }

    public final File getTempFile() {
        return (File) this.tempFile$delegate.getValue();
    }

    public final boolean clearIfExpiredOrFileNotExists() {
        if (isExpired()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(getFile());
        } else if (this.isPrefetching) {
            return false;
        }
        return !getFile().exists();
    }

    public final boolean isExpired() {
        if (System.currentTimeMillis() - this.requestTime >= PrefetchSettings.INSTANCE.getExpiredTime()) {
            return true;
        }
        return false;
    }

    public final void setAllResponseNull() {
        synchronized (this.prefetchRules) {
            Iterator<T> it = this.prefetchRules.iterator();
            while (it.hasNext()) {
                ((PrefetchRule) it.next()).setRespWarp(null);
            }
        }
    }

    public final void clearNullResponse() {
        synchronized (this.prefetchRules) {
            Iterator<PrefetchRule> it = this.prefetchRules.iterator();
            while (it.hasNext()) {
                if (it.next().getRespWarp() == null) {
                    it.remove();
                }
            }
        }
    }

    public final int getHitCount() {
        int i;
        synchronized (this.prefetchRules) {
            Iterator<T> it = this.prefetchRules.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((PrefetchRule) it.next()).hasHit()) {
                    i++;
                }
            }
        }
        return i;
    }

    public final int getUsableCount() {
        int i;
        synchronized (this.prefetchRules) {
            Iterator<T> it = this.prefetchRules.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((PrefetchRule) it.next()).usable()) {
                    i++;
                }
            }
        }
        return i;
    }

    public final boolean clearIfExpiredOrNotConsumed() {
        if (isExpired()) {
            synchronized (this.prefetchRules) {
                Iterator<PrefetchRule> it = this.prefetchRules.iterator();
                while (it.hasNext()) {
                    PrefetchRule next = it.next();
                    if (next.getRespWarp() == null) {
                        it.remove();
                    } else {
                        PrefetchResponse respWarp = next.getRespWarp();
                        if (respWarp != null && !respWarp.isConsumed()) {
                            it.remove();
                        }
                    }
                }
            }
        } else if (this.isPrefetching) {
            return false;
        }
        return this.prefetchRules.isEmpty();
    }

    public final void setRequestTime(long j) {
        this.requestTime = j;
    }

    /* loaded from: classes4.dex */
    public static final class Companion {

        public interface Parser {
            PrefetchRuleList parse(String str, Map<String, String> map, Set<String> set, boolean z, String str2, PreLocationConfig preLocationConfig);
        }

        public final PrefetchRuleList readFromFile(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return readFromFile(new PrefetchFile(file));
        }

        public final PrefetchRuleList readFromFile(PrefetchFile file) {
            boolean z;
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.exists()) {
                return null;
            }
            try {
                if (!Intrinsics.areEqual(file.readStringOnly(4), "TMAP")) {
                    return null;
                }
                String string = file.readString();
                if (string == null) {
                    return null;
                }
                String string2 = file.readString();
                if (string2 == null) {
                    return null;
                }
                String string3 = file.readString();
                if (string3 == null) {
                    return null;
                }
                if (file.readInt() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                PrefetchRuleList prefetchRuleList = new PrefetchRuleList(string, string2, string3, z);
                int i = file.readInt();
                for (int i2 = 0; i2 < i; i2++) {
                    JSONObject jSONObject = file.readJSONObject();
                    if (jSONObject == null) {
                        return null;
                    }
                    PrefetchRule prefetchRule = new PrefetchRule(jSONObject, (String) null);
                    prefetchRuleList.getPrefetchRules().add(prefetchRule);
                    if (file.readInt() == 1) {
                        prefetchRule.setRespWarp(PrefetchResponse.Companion.readFromFile(file));
                    }
                }
                prefetchRuleList.setRequestTime(file.readLong());
                return prefetchRuleList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre17", "reaffi", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            } finally {
                file.closeInputStream();
            }
        }

        private final Map<String, String> getVariableMap(String str, boolean z, Map<String, String> map) throws JSONException {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AbsKVStorage storage = Storage.getStorage(str);
            Intrinsics.checkNotNullExpressionValue(storage, "getStorage(appId)");
            JSONArray keys = storage.getKeys();
            if (keys != null) {
                int length = keys.length();
                for (int i = 0; i < length; i++) {
                    String key = keys.optString(i);
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    linkedHashMap.put(key, storage.getValue(key));
                }
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            if (z) {
                JSONObject netCommonParams = HostProcessBridge.getNetCommonParams();
                if (netCommonParams == null) {
                    netCommonParams = new JSONObject();
                }
                netCommonParams.put("tma_jssdk_version", MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr());
                Iterator<String> itKeys = netCommonParams.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String key2 = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key2, "key");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    String upperCase = key2.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    linkedHashMap.put(upperCase, netCommonParams.optString(key2));
                }
            }
            return PrefetchVariableUtils.INSTANCE.formatKeys(linkedHashMap);
        }

        private final void create(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, final String str, boolean z, final boolean z2, final ValueCallback<PrefetchRuleList> valueCallback, final Parser parser) throws JSONException {
            String appId = schemaInfo.getAppId();
            final String loginCookie = HostProcessBridge.getLoginCookie();
            if (loginCookie == null) {
                loginCookie = "";
            }
            final Map<String, String> variableMap = getVariableMap(appId, z2, schemaInfo.getStartPageQuery());
            final PreLocationConfig preLocationConfig = PrefetchSettings.INSTANCE.getPreLocationMap().get(appId);
            if (preLocationConfig != null && preLocationConfig.getPaths().contains(str)) {
                PreLocationFlavor.INSTANCE.getVariableMap(bdpAppContext, appId, new ValueCallback() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList$Companion$create$3
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Map<String, String> map) {
                        HashMap map2 = new HashMap(variableMap);
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        if (map != null && (!map.isEmpty())) {
                            map2.putAll(map);
                            linkedHashSet.addAll(PreLocationFlavor.INSTANCE.getFuzzyMatchingKeysFrom(map));
                        }
                        valueCallback.onReceiveValue(parser.parse(str, map2, linkedHashSet, z2, loginCookie, preLocationConfig));
                    }
                });
            } else {
                valueCallback.onReceiveValue(parser.parse(str, variableMap, new LinkedHashSet(), z2, loginCookie, preLocationConfig));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void create(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, final String entryPagePath, final boolean z, JSONObject jSONObject, JSONObject jSONObject2, boolean z2, ValueCallback<PrefetchRuleList> callback) throws JSONException {
            T tOptJSONArray;
            T tOptJSONObject;
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
            Intrinsics.checkNotNullParameter(entryPagePath, "entryPagePath");
            Intrinsics.checkNotNullParameter(callback, "callback");
            final String appId = schemaInfo.getAppId();
            PreTTRequestManager preTTRequestManager = PreTTRequestManager.INSTANCE;
            if (!preTTRequestManager.isNullOrEmpty$miniapp_basic_release(jSONObject2)) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (jSONObject2 != null) {
                    tOptJSONObject = jSONObject2.optJSONObject(entryPagePath);
                } else {
                    tOptJSONObject = 0;
                }
                objectRef.element = tOptJSONObject;
                if (tOptJSONObject == 0) {
                    callback.onReceiveValue(null);
                    return;
                } else {
                    create(bdpAppContext, schemaInfo, entryPagePath, z, z2, callback, new Parser() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList$Companion$create$1
                        @Override // com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList.Companion.Parser
                        public PrefetchRuleList parse(String pagePath, Map<String, String> variableMap, Set<String> fuzzyMatchingVariableKeys, boolean z3, String loginCookie, PreLocationConfig preLocationConfig) {
                            JSONObject jSONObjectOptJSONObject;
                            Intrinsics.checkNotNullParameter(pagePath, "pagePath");
                            Intrinsics.checkNotNullParameter(variableMap, "variableMap");
                            Intrinsics.checkNotNullParameter(fuzzyMatchingVariableKeys, "fuzzyMatchingVariableKeys");
                            Intrinsics.checkNotNullParameter(loginCookie, "loginCookie");
                            ArrayList arrayList = new ArrayList();
                            Iterator<String> itKeys = objectRef.element.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "prefetchRuleListJson.keys()");
                            while (itKeys.hasNext()) {
                                String url = itKeys.next();
                                if (!TextUtils.isEmpty(url) && (jSONObjectOptJSONObject = objectRef.element.optJSONObject(url)) != null && (jSONObjectOptJSONObject.optInt("prelaunchPriority") != 1 || !WorkerPrefetchSetting.isRequestEnable(appId))) {
                                    PrefetchRule prefetchRule = new PrefetchRule(jSONObjectOptJSONObject, url);
                                    String str = appId;
                                    Intrinsics.checkNotNullExpressionValue(url, "url");
                                    prefetchRule.setKey(str, pagePath, url);
                                    prefetchRule.replaceVariable(variableMap, fuzzyMatchingVariableKeys, z3, loginCookie);
                                    if (preLocationConfig != null) {
                                        prefetchRule.setErrorRange(preLocationConfig.getErrorRange());
                                    }
                                    arrayList.add(prefetchRule);
                                }
                            }
                            PrefetchRuleList prefetchRuleList = new PrefetchRuleList(appId, entryPagePath, pagePath, z);
                            prefetchRuleList.getPrefetchRules().addAll(arrayList);
                            return prefetchRuleList;
                        }
                    });
                    return;
                }
            }
            if (!preTTRequestManager.isNullOrEmpty$miniapp_basic_release(jSONObject)) {
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                if (jSONObject != null) {
                    tOptJSONArray = jSONObject.optJSONArray(entryPagePath);
                } else {
                    tOptJSONArray = 0;
                }
                objectRef2.element = tOptJSONArray;
                if (tOptJSONArray == 0) {
                    callback.onReceiveValue(null);
                    return;
                } else {
                    create(bdpAppContext, schemaInfo, entryPagePath, z, z2, callback, new Parser() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList$Companion$create$2
                        @Override // com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList.Companion.Parser
                        public PrefetchRuleList parse(String pagePath, Map<String, String> variableMap, Set<String> fuzzyMatchingVariableKeys, boolean z3, String loginCookie, PreLocationConfig preLocationConfig) {
                            Intrinsics.checkNotNullParameter(pagePath, "pagePath");
                            Intrinsics.checkNotNullParameter(variableMap, "variableMap");
                            Intrinsics.checkNotNullParameter(fuzzyMatchingVariableKeys, "fuzzyMatchingVariableKeys");
                            Intrinsics.checkNotNullParameter(loginCookie, "loginCookie");
                            ArrayList arrayList = new ArrayList();
                            int length = objectRef2.element.length();
                            for (int i = 0; i < length; i++) {
                                String url = objectRef2.element.optString(i);
                                if (!TextUtils.isEmpty(url)) {
                                    Intrinsics.checkNotNullExpressionValue(url, "url");
                                    PrefetchRule prefetchRule = new PrefetchRule(url, "GET");
                                    prefetchRule.setKey(appId, pagePath, url);
                                    prefetchRule.replaceVariable(variableMap, fuzzyMatchingVariableKeys, z3, loginCookie);
                                    arrayList.add(prefetchRule);
                                }
                            }
                            PrefetchRuleList prefetchRuleList = new PrefetchRuleList(appId, entryPagePath, pagePath, z);
                            prefetchRuleList.getPrefetchRules().addAll(arrayList);
                            return prefetchRuleList;
                        }
                    });
                    return;
                }
            }
            callback.onReceiveValue(null);
        }
    }

    public final void writeToFile(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        writeToFile(new PrefetchFile(file));
    }

    public final void writeToFile(PrefetchFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (this.prefetchRules.isEmpty()) {
            return;
        }
        if (file.exists()) {
            file.createNewFile();
        }
        file.writeStringOnly("TMAP");
        file.writeString(this.appId);
        file.writeString(this.startPage);
        file.writeString(this.pagePath);
        file.writeInt(this.appendDomainCookie ? 1 : 0);
        file.writeInt(this.prefetchRules.size());
        for (PrefetchRule prefetchRule : this.prefetchRules) {
            file.writeJSONObject(prefetchRule.toJson());
            PrefetchResponse respWarp = prefetchRule.getRespWarp();
            if (respWarp != null && respWarp.canWrite()) {
                file.writeInt(1);
                respWarp.writeToFile(file);
            } else {
                file.writeInt(0);
            }
        }
        file.writeLong(this.requestTime);
        file.flush();
        file.closeOutputStream();
    }

    public PrefetchRuleList(String appId, String startPage, String pagePath, boolean z) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        this.appId = appId;
        this.startPage = startPage;
        this.pagePath = pagePath;
        this.appendDomainCookie = z;
        List<PrefetchRule> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(ArrayList<PrefetchRule>())");
        this.prefetchRules = listSynchronizedList;
        this.md5$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 311));
        this.tempFile$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 312));
        this.file$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 310));
    }
}
