package com.bytedance.ies.bullet.service.context;

import X.InterfaceC605402Hp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HashTypedMap<K, V> extends HashMap<K, V> implements InterfaceC605402Hp<K, V> {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return (Set<Map.Entry<K, V>>) getEntries();
    }

    public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Object> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return (Set<K>) getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) getValues();
    }

    public V getAny(K k) {
        return get(k);
    }

    public Boolean getBoolean(K k) {
        V v = get(k);
        if (v instanceof Boolean) {
            return (Boolean) v;
        }
        return null;
    }

    public String getString(K k) {
        V v = get(k);
        if (v instanceof String) {
            return (String) v;
        }
        return null;
    }

    public boolean putAnyIfAbsent(K k, V v) {
        if (containsKey(k)) {
            return false;
        }
        put(k, v);
        return true;
    }

    public boolean putBooleanIfAbsent(K k, boolean z) {
        Object objCreateFailure;
        if (containsKey(k)) {
            return false;
        }
        try {
            objCreateFailure = put(k, Boolean.valueOf(z));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.con5.has3", "pubooifabs2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC605402Hp
    public boolean putStringIfAbsent(K k, String v) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(v, "v");
        if (containsKey(k)) {
            return false;
        }
        try {
            objCreateFailure = put(k, v);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.con5.has3", "pustrifabs2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }
}
