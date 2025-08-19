package com.bytedance.jedi.model.repository;

import X.C15F9;
import X.C15FA;
import X.C1634040sVz;
import X.InterfaceC351220Dj3;
import com.bytedance.jedi.model.sync.ISyncReceipt;
import com.bytedance.jedi.model.sync.SynckerImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class Repository extends SyncExtensions implements IRepository, ISyncReceipt {
    public final C1634040sVz receipts = new C1634040sVz();

    @Override // com.bytedance.jedi.model.sync.ISyncReceipt
    public final void release() {
        this.receipts.release();
    }

    @Override // com.bytedance.jedi.model.repository.SyncExtensions, com.bytedance.jedi.model.repository.IRepository
    public final <K, V, K1, V1> ISyncReceipt sync(InterfaceC351220Dj3<K, V> from, InterfaceC351220Dj3<K1, V1> to, C15F9<K, V, K1, V1> mergeStrategy) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(mergeStrategy, "mergeStrategy");
        C15FA receipt = new SynckerImpl(from, to, mergeStrategy).LIZ();
        C1634040sVz c1634040sVz = this.receipts;
        c1634040sVz.getClass();
        Intrinsics.checkNotNullParameter(receipt, "receipt");
        c1634040sVz.a.LIZ(receipt);
        return receipt;
    }
}
