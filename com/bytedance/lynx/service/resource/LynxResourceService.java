package com.bytedance.lynx.service.resource;

import X.C01Y4;
import X.InterfaceC1534310pv8;
import android.net.Uri;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.ILynxResourceServiceRequestOperation;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import com.lynx.tasm.service.LynxResourceServiceCallback;
import com.lynx.tasm.service.LynxResourceServiceRequestParams;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LynxResourceService implements ILynxResourceService {
    public static InterfaceC1534310pv8 adapter;
    public static LynxServiceConfig lynxServiceConfig;
    public static LinkedHashMap<String, String> prefixMap;
    public static final LynxResourceService INSTANCE = new LynxResourceService();
    public static final ReentrantLock lock = new ReentrantLock();

    @Override // com.lynx.tasm.service.ILynxResourceService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxResourceService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public boolean isReady() {
        return isInitial();
    }

    private final boolean isInitial() {
        InterfaceC1534310pv8 interfaceC1534310pv8;
        if (lynxServiceConfig != null && prefixMap != null && (interfaceC1534310pv8 = adapter) != null && interfaceC1534310pv8.isInitial()) {
            return true;
        }
        return false;
    }

    private final String getPrefix(String str) {
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            LinkedHashMap<String, String> linkedHashMap = prefixMap;
            Intrinsics.checkNotNull(linkedHashMap);
            String str2 = linkedHashMap.get(str);
            reentrantLock.unlock();
            return str2;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    private final String getPath(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() != null) {
            String scheme = uri.getScheme();
            Intrinsics.checkNotNull(scheme);
            if (StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
                return uri.getPath();
            }
        }
        return null;
    }

    private final boolean isContainerGeckoResource(String str) {
        String queryParameter;
        Uri uri = Uri.parse(str);
        String queryParameter2 = uri.getQueryParameter("bundle");
        if (queryParameter2 == null || queryParameter2.length() == 0 || (queryParameter = uri.getQueryParameter("channel")) == null || queryParameter.length() == 0) {
            String queryParameter3 = uri.getQueryParameter("prefix");
            if (queryParameter3 == null || queryParameter3.length() == 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final boolean isFrescoLocalResource(String str) {
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "file://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "content://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "asset://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            return false;
        }
        return true;
    }

    private final String prefix2AccessKey(String str) {
        GlobalConfigSettings.ResourceMeta resourceMeta;
        GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
        if (globalSettings != null) {
            resourceMeta = globalSettings.getResourceMeta();
        } else {
            resourceMeta = null;
        }
        if (resourceMeta == null) {
            LLog.e("LynxResourceService", "could not get any valid resource meta");
            return null;
        }
        GlobalConfigSettings.CurrentLevelConfig config = resourceMeta.getConfig();
        if (config == null) {
            LLog.e("LynxResourceService", "could not get any valid config");
            return null;
        }
        Map<String, String> prefix2AccessKey = config.getPrefix2AccessKey();
        if (prefix2AccessKey == null) {
            return null;
        }
        return prefix2AccessKey.get(str);
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public int isLocalResource(String str) {
        String prefixAsGeckoCDN;
        if (!isInitial()) {
            return -1;
        }
        LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
        Intrinsics.checkNotNull(lynxServiceConfig2);
        lynxServiceConfig2.getClass();
        if (str == null || str.length() == 0 || isFrescoLocalResource(str)) {
            return 0;
        }
        InterfaceC1534310pv8 interfaceC1534310pv8 = null;
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return -1;
        }
        String path = getPath(str);
        if (path == null || path.length() == 0) {
            return 0;
        }
        GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
        if (globalSettings != null && globalSettings.getResourceMeta() != null) {
            LinkedHashMap<String, String> linkedHashMap = prefixMap;
            Intrinsics.checkNotNull(linkedHashMap);
            if (!linkedHashMap.containsKey(path) || (prefixAsGeckoCDN = getPrefix(path)) == null) {
                prefixAsGeckoCDN = "";
            }
            if ((prefixAsGeckoCDN.length() == 0 && (prefixAsGeckoCDN = queryPrefixFromUrl(str, path)) == null) || prefixAsGeckoCDN.length() == 0) {
                InterfaceC1534310pv8 interfaceC1534310pv82 = adapter;
                if (interfaceC1534310pv82 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    interfaceC1534310pv8 = interfaceC1534310pv82;
                }
                prefixAsGeckoCDN = interfaceC1534310pv8.getPrefixAsGeckoCDN(path);
            }
            if (prefixAsGeckoCDN.length() == 0) {
                if (isContainerGeckoResource(str)) {
                    return -1;
                }
                return 0;
            }
            setPrefix(path, prefixAsGeckoCDN);
            String strPrefix2AccessKey = prefix2AccessKey(prefixAsGeckoCDN);
            if (strPrefix2AccessKey != null && strPrefix2AccessKey.length() != 0) {
                return 1;
            }
            if (isContainerGeckoResource(str)) {
                return -1;
            }
            return 0;
        }
        LLog.e("LynxResourceService", "could not get any valid resource meta");
        return 0;
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public void cancelPreloadMedia(String preloadKey, String str) {
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        TTVideoEngine.cancelPreloadTask(preloadKey);
        if (str != null) {
            TTVideoEngine.cancelPreloadTaskByVideoId(str);
        }
    }

    private final void setPrefix(String str, String str2) {
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            LinkedHashMap<String, String> linkedHashMap = prefixMap;
            Intrinsics.checkNotNull(linkedHashMap);
            linkedHashMap.put(str, str2);
            reentrantLock.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public void addResourceLoader(Object loader, String templateUrl) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        if (isInitial()) {
            InterfaceC1534310pv8 interfaceC1534310pv8 = adapter;
            if (interfaceC1534310pv8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                interfaceC1534310pv8 = null;
            }
            interfaceC1534310pv8.addResourceLoader(loader, templateUrl);
        }
    }

    public final void initialize(LynxServiceConfig lynxServiceConfig2, InterfaceC1534310pv8 adapter2) {
        Intrinsics.checkNotNullParameter(lynxServiceConfig2, "lynxServiceConfig");
        Intrinsics.checkNotNullParameter(adapter2, "adapter");
        lynxServiceConfig = lynxServiceConfig2;
        adapter = adapter2;
        adapter2.initLynxResourceServiceAdapter(lynxServiceConfig2);
        prefixMap = new LinkedHashMap<String, String>(8) { // from class: com.bytedance.lynx.service.resource.LynxResourceService.initialize.1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<String> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            public /* bridge */ String get(String str) {
                return (String) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsValue((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, String> entry) {
                if (size() > 16) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ String get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ String remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ String remove(String str) {
                return (String) super.remove((Object) str);
            }

            public /* bridge */ String getOrDefault(String str, String str2) {
                return (String) super.getOrDefault((Object) str, str2);
            }

            public /* bridge */ boolean remove(String str, String str2) {
                return super.remove((Object) str, (Object) str2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (String) obj2);
            }

            public final /* bridge */ String getOrDefault(Object obj, String str) {
                if (!(obj instanceof String)) {
                    return str;
                }
                return getOrDefault((String) obj, str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    return false;
                }
                return remove((String) obj, (String) obj2);
            }
        };
    }

    private final String queryPrefixFromUrl(String str, String str2) {
        boolean z;
        String queryParameter = Uri.parse(str).getQueryParameter("prefix");
        if (queryParameter != null && queryParameter.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        Integer numValueOf = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) str2, queryParameter, 0, false, 6, (Object) null));
        if (numValueOf.intValue() == -1) {
            return "";
        }
        String strSubstring = str2.substring(0, numValueOf.intValue() + queryParameter.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public ILynxResourceServiceResponse fetchResourceSync(String str, LynxResourceServiceRequestParams lynxResourceRequestParams) {
        Intrinsics.checkNotNullParameter(lynxResourceRequestParams, "lynxResourceRequestParams");
        if (!isInitial()) {
            LLog.e("LynxResourceService", "Please initialize before call fetchResourceSync.");
            return new C01Y4(-1, "LynxResourceService is Not initialized");
        }
        if (str != null && str.length() != 0) {
            String path = getPath(str);
            if (path != null && path.length() != 0) {
                InterfaceC1534310pv8 interfaceC1534310pv8 = adapter;
                if (interfaceC1534310pv8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    interfaceC1534310pv8 = null;
                }
                return interfaceC1534310pv8.fetchResourceSync(str, lynxResourceRequestParams);
            }
            return new C01Y4(3, "invalid url");
        }
        return new C01Y4(2, "empty url");
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public ILynxResourceServiceRequestOperation fetchResourceAsync(String str, LynxResourceServiceRequestParams lynxResourceRequestParams, LynxResourceServiceCallback callback) {
        Intrinsics.checkNotNullParameter(lynxResourceRequestParams, "lynxResourceRequestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1534310pv8 interfaceC1534310pv8 = null;
        if (!isInitial()) {
            LLog.e("LynxResourceService", "Please initialize before call fetchResourceAsync.");
            callback.onResponse(new C01Y4(-1, "LynxResourceService is Not initialized"));
            return null;
        }
        if (str != null && str.length() != 0) {
            String path = getPath(str);
            if (path != null && path.length() != 0) {
                InterfaceC1534310pv8 interfaceC1534310pv82 = adapter;
                if (interfaceC1534310pv82 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    interfaceC1534310pv8 = interfaceC1534310pv82;
                }
                return interfaceC1534310pv8.fetchResourceAsync(str, lynxResourceRequestParams, callback);
            }
            callback.onResponse(new C01Y4(3, "invalid url"));
            return null;
        }
        callback.onResponse(new C01Y4(2, "empty url"));
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceService
    public void preloadMedia(String url, String preloadKey, String str, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        TTVideoEngine.addTask(new PreloaderURLItem(preloadKey, str, j, new String[]{url}));
    }
}
