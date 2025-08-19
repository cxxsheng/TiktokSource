package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene;

import X.C885903Rm;
import X.InterfaceC886103Ro;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeatureRankedHashMap extends HashMap<String, InterfaceC886103Ro> {
    public final LinkedList<InterfaceC886103Ro> commonList;
    public final SceneStoreConfig config;
    public final LinkedList<InterfaceC886103Ro> featureList;
    public final Lock lock;

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, InterfaceC886103Ro>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, InterfaceC886103Ro>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<InterfaceC886103Ro> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<InterfaceC886103Ro> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(InterfaceC886103Ro interfaceC886103Ro) {
        return super.containsValue((Object) interfaceC886103Ro);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof InterfaceC886103Ro)) {
            return false;
        }
        return containsValue((InterfaceC886103Ro) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ InterfaceC886103Ro remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public FeatureRankedHashMap(SceneStoreConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.featureList = new LinkedList<>();
        this.commonList = new LinkedList<>();
        this.lock = new ReentrantLock();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ InterfaceC886103Ro get(Object obj) {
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

    public InterfaceC886103Ro get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.lock.lock();
            return (InterfaceC886103Ro) super.get((Object) key);
        } finally {
            this.lock.unlock();
        }
    }

    public InterfaceC886103Ro remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.lock.lock();
            InterfaceC886103Ro interfaceC886103Ro = (InterfaceC886103Ro) super.remove((Object) key);
            if (interfaceC886103Ro == null) {
                this.lock.unlock();
                return null;
            }
            this.commonList.remove(interfaceC886103Ro);
            this.featureList.remove(interfaceC886103Ro);
            return interfaceC886103Ro;
        } finally {
            this.lock.unlock();
        }
    }

    public /* bridge */ InterfaceC886103Ro getOrDefault(String str, InterfaceC886103Ro interfaceC886103Ro) {
        return (InterfaceC886103Ro) super.getOrDefault((Object) str, (String) interfaceC886103Ro);
    }

    public /* bridge */ boolean remove(String str, InterfaceC886103Ro interfaceC886103Ro) {
        return super.remove((Object) str, (Object) interfaceC886103Ro);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (InterfaceC886103Ro) obj2);
    }

    public final /* bridge */ InterfaceC886103Ro getOrDefault(Object obj, InterfaceC886103Ro interfaceC886103Ro) {
        if (!(obj instanceof String)) {
            return interfaceC886103Ro;
        }
        return getOrDefault((String) obj, interfaceC886103Ro);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public InterfaceC886103Ro put(String key, InterfaceC886103Ro value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            this.lock.lock();
            this.commonList.addFirst(value);
            return (InterfaceC886103Ro) super.put((FeatureRankedHashMap) key, (String) value);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof InterfaceC886103Ro)) {
            return false;
        }
        return remove((String) obj, (InterfaceC886103Ro) obj2);
    }

    public final void trim(InterfaceC886103Ro scene, C885903Rm<?> feature) {
        InterfaceC886103Ro interfaceC886103RoRemoveLast;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(feature, "feature");
        try {
            this.lock.lock();
            Set<String> rankFeature = this.config.getRankFeature();
            if (rankFeature != null && rankFeature.contains(feature.LIZ)) {
                this.commonList.remove(scene);
                this.featureList.remove(scene);
                this.featureList.addFirst(scene);
            } else if (this.featureList.contains(scene)) {
                this.featureList.remove(scene);
                this.featureList.addFirst(scene);
            } else {
                this.commonList.remove(scene);
                this.commonList.addFirst(scene);
            }
            for (int size = this.commonList.size() + this.featureList.size(); size > this.config.getSize(); size--) {
                if (this.commonList.size() > 0) {
                    interfaceC886103RoRemoveLast = this.commonList.removeLast();
                } else if (this.featureList.size() <= 0 || (interfaceC886103RoRemoveLast = this.featureList.removeLast()) == null) {
                    break;
                }
                super.remove((Object) interfaceC886103RoRemoveLast.LIZ());
            }
        } finally {
            this.lock.unlock();
        }
    }
}
