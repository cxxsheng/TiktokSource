package com.bytedance.jedi.model.repository;

import X.C15F9;
import X.InterfaceC351220Dj3;
import com.bytedance.jedi.model.sync.ISyncReceipt;

/* loaded from: classes38.dex */
public interface IRepository {
    <K, V, K1, V1> ISyncReceipt sync(InterfaceC351220Dj3<K, V> interfaceC351220Dj3, InterfaceC351220Dj3<K1, V1> interfaceC351220Dj32, C15F9<K, V, K1, V1> c15f9);
}
