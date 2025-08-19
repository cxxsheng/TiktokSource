package com.bytedance.creationkit.domainservice;

import X.C1874850ymO;
import X.C1874860ymP;
import X.C1875180ymv;
import X.C1875240yn1;
import X.C1875260yn3;
import X.C1875470ynO;
import X.InterfaceC1874870ymQ;
import X.InterfaceC1875150yms;
import X.InterfaceC1875170ymu;
import X.InterfaceC1875210ymy;
import X.InterfaceC281440Atn;
import Y.ARunnableS343S0100000_4;
import Y.ARunnableS373S0100000_37;
import android.content.Context;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.VEFeatureExtractor;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.recommend.NetRecommend;
import com.bytedance.creationkit.domainservice.utils.AppEventUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RecommendImpl {
    public static volatile boolean LJ;
    public final C1875180ymv LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public RecommendImpl(C1875180ymv config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 42));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 43));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 44));
    }

    public final void LIZJ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LJ) {
            synchronized (this) {
                if (!LJ) {
                    C1875180ymv c1875180ymv = this.LIZ;
                    InterfaceC1874870ymQ interfaceC1874870ymQ = c1875180ymv.LIZIZ;
                    if (interfaceC1874870ymQ != null) {
                        C1874860ymP.LIZ = interfaceC1874870ymQ;
                    }
                    InterfaceC281440Atn interfaceC281440Atn = AppEventUtils.LIZ;
                    InterfaceC281440Atn interfaceC281440Atn2 = c1875180ymv.LIZJ;
                    if (interfaceC281440Atn2 != null) {
                        AppEventUtils.LIZ = interfaceC281440Atn2;
                    }
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                    C1874850ymO.LIZ = applicationContext;
                    C1875240yn1.LIZ = this.LIZ.LJFF;
                    if (z) {
                        C1875470ynO.LIZ().scheduleDirect(new ARunnableS343S0100000_4(new ARunnableS373S0100000_37(this, 0), 14));
                    }
                    VEFeatureExtractor.VEFeatureDatabase.LIZ().init();
                }
                LJ = true;
            }
        }
    }

    public final void LIZ(List assets, FeatureExtractorConfig featureExtractorConfig, InterfaceC1875150yms featureExtractorCallback) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        Intrinsics.checkNotNullParameter(featureExtractorCallback, "featureExtractorCallback");
        if (LJ) {
            ((InterfaceC1875170ymu) this.LIZJ.getValue()).LIZ(assets, new C1875260yn3(featureExtractorConfig, 2), featureExtractorCallback);
            return;
        }
        throw new RuntimeException("RecommendImpl have not bean initialized");
    }

    public final void LIZIZ(List<MaterialFeatureBean> materialFeatureBeanList, C1875260yn3 requestModel, InterfaceC1875210ymy callback) {
        Intrinsics.checkNotNullParameter(materialFeatureBeanList, "materialFeatureBeanList");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.LIZJ();
        new NetRecommend(this.LIZ, requestModel).LIZ(materialFeatureBeanList, new ALambdaS974S0100000_37(callback, 2));
    }
}
