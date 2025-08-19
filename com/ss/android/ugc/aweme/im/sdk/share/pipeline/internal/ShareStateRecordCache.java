package com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal;

import X.C1847620y4T;
import X.C1853710yEI;
import X.C1853840yEV;
import X.C1853850yEW;
import X.C1853860yEX;
import X.C559630LqQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareStateRecordCache extends LinkedHashMap<String, C1853710yEI> {
    public static final C1853860yEX Companion = new Object() { // from class: X.0yEX
    };

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C1853710yEI>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C1853710yEI>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C1853710yEI> getValues() {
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
    public final /* bridge */ Collection<C1853710yEI> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C1853710yEI c1853710yEI) {
        return super.containsValue((Object) c1853710yEI);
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
        if (!(obj instanceof C1853710yEI)) {
            return false;
        }
        return containsValue((C1853710yEI) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public /* bridge */ C1853710yEI remove(String str) {
        return (C1853710yEI) super.remove((Object) str);
    }

    public synchronized C1853710yEI get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (C1853710yEI) super.get((Object) key);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1853710yEI get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1853710yEI remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C1853710yEI> entry) {
        if (size() <= 10 || entry == null) {
            return false;
        }
        String processId = entry.getKey();
        Intrinsics.checkNotNullParameter(processId, "processId");
        C1853840yEV c1853840yEV = C1853850yEW.LIZ.get(processId);
        if (c1853840yEV == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(processId);
            sb.append(" process not found");
            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
        } else {
            synchronized (c1853840yEV) {
                c1853840yEV.LIZJ = true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no sendMessageResponse call for ");
            sb2.append(processId);
            IMLog.LIZJ(StringBuilderCache.release(sb2));
        }
        ObservableEmitter<C1847620y4T> observableEmitter = entry.getValue().LIZIZ;
        if (observableEmitter != null) {
            observableEmitter.onComplete();
        }
        Disposable disposable = entry.getValue().LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        return true;
    }

    public /* bridge */ boolean remove(String str, C1853710yEI c1853710yEI) {
        return super.remove((Object) str, (Object) c1853710yEI);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C1853710yEI) obj2);
    }

    public final /* bridge */ C1853710yEI getOrDefault(Object obj, C1853710yEI c1853710yEI) {
        if (!(obj instanceof String)) {
            return c1853710yEI;
        }
        return getOrDefault((String) obj, c1853710yEI);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized C1853710yEI put(String key, C1853710yEI value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return (C1853710yEI) super.put((ShareStateRecordCache) key, (String) value);
    }

    public synchronized C1853710yEI getOrDefault(String key, C1853710yEI defaultValue) {
        Object orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        orDefault = super.getOrDefault((Object) key, (String) defaultValue);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return (C1853710yEI) orDefault;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C1853710yEI)) {
            return false;
        }
        return remove((String) obj, (C1853710yEI) obj2);
    }
}
