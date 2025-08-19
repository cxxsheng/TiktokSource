package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C676560QYx;
import X.C676990QaE;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.ScanResult;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class ILAAlbumAggregateRepo$startAggregate$2$1$1 extends C676560QYx {
    public volatile double LIZ = Random.Default.nextDouble(0.05d);
    public final /* synthetic */ C676990QaE LIZIZ;

    public ILAAlbumAggregateRepo$startAggregate$2$1$1(C676990QaE c676990QaE) {
        this.LIZIZ = c676990QaE;
    }

    @Override // X.C676560QYx, X.AbstractC1867680yap
    public final void LIZ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        super.LIZ(i, i2, i3, asset, scanResult, z, z2);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new ILAAlbumAggregateRepo$startAggregate$2$1$1$onProgress$1(this.LIZIZ, this, i, i2, null), 2, null);
    }
}
