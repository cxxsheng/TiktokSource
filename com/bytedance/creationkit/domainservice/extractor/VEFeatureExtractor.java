package com.bytedance.creationkit.domainservice.extractor;

import X.C1874860ymP;
import X.C1875180ymv;
import X.InterfaceC1874890ymS;
import X.InterfaceC1875050ymi;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMomentsBimInputVideo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ttve.model.VEMomentsImageInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEMomentsAlgorithm;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VEFeatureExtractor implements InterfaceC1875050ymi {
    public final C1875180ymv LIZ;
    public final FeatureExtractorConfig LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public ExecutorService LJIIIIZZ;
    public VEMomentsBimResult LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public int LJIILIIL;
    public CountDownLatch LJIILJJIL;

    public static final class VEFeatureDatabase {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(94));

        public static InterfaceC1874890ymS LIZ() {
            return (InterfaceC1874890ymS) LIZ.getValue();
        }
    }

    public final boolean LIZIZ() {
        return ((Boolean) this.LJII.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1875050ymi
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEFeatureExtractor release[], ");
        sb.append(this.LJI);
        sb.append(" this:");
        sb.append(hashCode());
        C1874860ymP.LIZIZ("feature_extract_creator ", StringBuilderCache.release(sb));
        this.LJI = true;
        ((VEMomentsAlgorithm) this.LJFF.getValue()).destroyAlgorithm();
        ExecutorService executorService = this.LJIIIIZZ;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIILJJIL = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0297  */
    @Override // X.InterfaceC1875050ymi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.creationkit.domainservice.extractor.FeatureExtractResult LIZ(final com.bytedance.creationkit.domainservice.model.Asset r40) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException, java.text.ParseException {
        /*
            Method dump skipped, instructions count: 1485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creationkit.domainservice.extractor.VEFeatureExtractor.LIZ(com.bytedance.creationkit.domainservice.model.Asset):com.bytedance.creationkit.domainservice.extractor.FeatureExtractResult");
    }

    public static int[] LIZLLL(Asset asset, int i) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        ArrayList arrayList = new ArrayList();
        int videoDuration = asset.getVideoDuration();
        int iMax = Math.max(i - 1, 1);
        int i2 = 1000;
        if (videoDuration > i * 1000) {
            i2 = videoDuration / iMax;
        }
        for (int i3 = 0; i3 <= videoDuration; i3 += i2) {
            arrayList.add(Integer.valueOf(i3));
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    public VEFeatureExtractor(C1875180ymv recommendConfig, FeatureExtractorConfig featureExtractorConfig) {
        Intrinsics.checkNotNullParameter(recommendConfig, "recommendConfig");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        this.LIZ = recommendConfig;
        this.LIZIZ = featureExtractorConfig;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 69));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 70));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(96));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(95));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 71));
        C1874860ymP.LIZJ("feature_extract_creator ", "init VEFeatureExtractor");
    }

    public final void LIZJ(ByteBuffer byteBuffer, int i, int i2, int i3, boolean z, int i4, CountDownLatch countDownLatch) {
        VEMomentsBimInputVideo vEMomentsBimInputVideo = new VEMomentsBimInputVideo();
        VEMomentsImageInfo vEMomentsImageInfo = new VEMomentsImageInfo();
        vEMomentsImageInfo.videoFrame = byteBuffer;
        vEMomentsImageInfo.width = i;
        vEMomentsImageInfo.height = i2;
        vEMomentsImageInfo.rotation = 0;
        vEMomentsBimInputVideo.imageInfo = vEMomentsImageInfo;
        vEMomentsBimInputVideo.timestamps = i3;
        vEMomentsBimInputVideo.isLastFrame = z;
        vEMomentsBimInputVideo.runtimeModelConfig = i4;
        C1874860ymP.LIZJ("feature_extract_creator ", Intrinsics.stringPlus("process input ", vEMomentsBimInputVideo));
        C1874860ymP.LIZ("feature_extract_creator ", "ve feature task begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIIZ = ((VEMomentsAlgorithm) this.LJFF.getValue()).getIntelligentTemplateBimVideoInfo(vEMomentsBimInputVideo, 0, false);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        this.LJIIJJI += jCurrentTimeMillis2;
        this.LJIILIIL++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pts:");
        sb.append(vEMomentsBimInputVideo.timestamps);
        sb.append(" getIntelligentTemplateBimVideoInfo, cost = ");
        sb.append(jCurrentTimeMillis2);
        sb.append(", runtimeModelConfig = ");
        sb.append(vEMomentsBimInputVideo.runtimeModelConfig);
        sb.append(",thread:");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("，videoFeatureCount:");
        sb.append(this.LJIILIIL);
        C1874860ymP.LIZ("feature_extract_creator ", StringBuilderCache.release(sb));
        if (z) {
            C1874860ymP.LIZ("feature_extract_creator ", "getVideoFeature isLastFrame");
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
