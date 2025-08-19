package com.ss.android.ugc.aweme.album.ilasdk;

import X.C676440QYl;
import com.bytedance.ilasdk.jni.Asset;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class ILAScanLogicComponent$assetProvider$1 extends FunctionReferenceImpl implements Function1<Long, Asset> {
    public ILAScanLogicComponent$assetProvider$1(Object obj) {
        super(1, obj, C676440QYl.class, "obtainAsset", "obtainAsset(J)Lcom/bytedance/ilasdk/jni/Asset;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Asset invoke(Long l) {
        return invoke(l.longValue());
    }

    public final Asset invoke(long j) {
        Asset asset;
        C676440QYl c676440QYl = (C676440QYl) this.receiver;
        c676440QYl.getClass();
        if (c676440QYl.LIZ.containsKey(Long.valueOf(j))) {
            asset = (Asset) ((LinkedHashMap) c676440QYl.LIZ).get(Long.valueOf(j));
            if (asset == null) {
                return new Asset();
            }
        } else {
            try {
                c676440QYl.LIZIZ.writeLock().lock();
                asset = new Asset();
                asset.setAsset_id_(String.valueOf(j));
                c676440QYl.LIZ.put(Long.valueOf(j), asset);
            } finally {
                c676440QYl.LIZIZ.writeLock().unlock();
            }
        }
        return asset;
    }
}
