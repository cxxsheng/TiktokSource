package com.bytedance.creationkit.domainservice.core;

import X.C1874860ymP;
import X.C1875180ymv;
import X.C1875260yn3;
import X.InterfaceC1875160ymt;
import X.InterfaceC1875220ymz;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.recommend.NetRecommend;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetRequestTask implements InterfaceC1875160ymt {
    public final C1875180ymv LIZ;
    public final List<Asset> LIZIZ;
    public final C1875260yn3 LIZJ;
    public final InterfaceC1875220ymz LIZLLL;

    public final void LIZ() {
        C1874860ymP.LIZJ("net_recommend_creator ", "push[] NetRequestTask");
        C1875260yn3 c1875260yn3 = this.LIZJ;
        if (c1875260yn3 == null) {
            c1875260yn3 = new C1875260yn3((FeatureExtractorConfig) null, 3);
        }
        NetRecommend netRecommend = new NetRecommend(this.LIZ, c1875260yn3);
        this.LIZLLL.LIZJ();
        List<Asset> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new MaterialFeatureBean((Asset) it.next(), new VEFeatureInfoWrapper(null, false, false, false, 0, 0L, 0L), new ILAFeatureInfoWrapper(null, false, false, false, 0L, false, false, false, false, false, false), 0L));
        }
        netRecommend.LIZ(arrayList, new ALambdaS974S0100000_37(this, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetRequestTask(C1875180ymv recommendConfig, List<? extends Asset> assets, C1875260yn3 c1875260yn3, InterfaceC1875220ymz templateCallback) {
        Intrinsics.checkNotNullParameter(recommendConfig, "recommendConfig");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(templateCallback, "templateCallback");
        this.LIZ = recommendConfig;
        this.LIZIZ = assets;
        this.LIZJ = c1875260yn3;
        this.LIZLLL = templateCallback;
    }
}
