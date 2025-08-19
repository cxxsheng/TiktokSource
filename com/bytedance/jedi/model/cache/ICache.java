package com.bytedance.jedi.model.cache;

import X.C0CT4;
import X.C0D8K;
import com.bytedance.jedi.model.traceable.ITracePoint;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes53.dex */
public interface ICache<K, V> extends ITracePoint<Pair<? extends K, ? extends V>> {
    public static final C0CT4 Companion = new Object() { // from class: X.0CT4
    };

    void clear();

    Observable<C0D8K<V>> get(K k);

    Observable<List<Pair<K, V>>> getAll();

    void put(K k, V v);
}
