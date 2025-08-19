package com.tt.miniapp.view.webcore;

import com.tt.miniapp.view.webcore.WebPageCache;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class WebPageCache$mWebMap$1 extends LinkedHashMap<String, WebPageCache.PreloadWeb> {
    public WebPageCache$mWebMap$1() {
        super(0, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, WebPageCache.PreloadWeb>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, WebPageCache.PreloadWeb>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<WebPageCache.PreloadWeb> getValues() {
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
    public final /* bridge */ Collection<WebPageCache.PreloadWeb> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(WebPageCache.PreloadWeb preloadWeb) {
        return super.containsValue((Object) preloadWeb);
    }

    public /* bridge */ WebPageCache.PreloadWeb get(String str) {
        return (WebPageCache.PreloadWeb) super.get((Object) str);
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
        if (!(obj instanceof WebPageCache.PreloadWeb)) {
            return false;
        }
        return containsValue((WebPageCache.PreloadWeb) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ WebPageCache.PreloadWeb get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ WebPageCache.PreloadWeb remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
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
    public boolean removeEldestEntry(Map.Entry<String, WebPageCache.PreloadWeb> entry) {
        if (entry != null && size() > WebPageCache.getAllowPreloadWebPageCount()) {
            entry.getValue().launchWeb.destroy();
            NestWebView nestWebView = entry.getValue().subWeb;
            if (nestWebView != null) {
                nestWebView.destroy();
            }
            WebPageCache.INSTANCE.logInfo("#preloadAppWeb removeEldestEntry webId:", entry.getValue().launchWeb);
            return true;
        }
        return super.removeEldestEntry(entry);
    }

    public /* bridge */ WebPageCache.PreloadWeb remove(String str) {
        return (WebPageCache.PreloadWeb) super.remove((Object) str);
    }

    public /* bridge */ WebPageCache.PreloadWeb getOrDefault(String str, WebPageCache.PreloadWeb preloadWeb) {
        return (WebPageCache.PreloadWeb) super.getOrDefault((Object) str, (String) preloadWeb);
    }

    public /* bridge */ boolean remove(String str, WebPageCache.PreloadWeb preloadWeb) {
        return super.remove((Object) str, (Object) preloadWeb);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (WebPageCache.PreloadWeb) obj2);
    }

    public final /* bridge */ WebPageCache.PreloadWeb getOrDefault(Object obj, WebPageCache.PreloadWeb preloadWeb) {
        if (!(obj instanceof String)) {
            return preloadWeb;
        }
        return getOrDefault((String) obj, preloadWeb);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof WebPageCache.PreloadWeb)) {
            return false;
        }
        return remove((String) obj, (WebPageCache.PreloadWeb) obj2);
    }
}
