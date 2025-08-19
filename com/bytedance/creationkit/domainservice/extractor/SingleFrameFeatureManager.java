package com.bytedance.creationkit.domainservice.extractor;

import X.C1874860ymP;
import X.C1875180ymv;
import X.InterfaceC1874840ymN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SingleFrameFeatureManager {
    public final C1875180ymv LIZ;
    public final Map<Asset, SingleFrameFeatureExtractor> LIZIZ;

    public SingleFrameFeatureManager(C1875180ymv config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZ(Asset asset, FeatureExtractorConfig featureExtractorConfig, InterfaceC1874840ymN interfaceC1874840ymN) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        List<ILAImageBuffer> decodeImageBuffers = asset.getDecodeImageBuffers();
        Intrinsics.checkNotNullExpressionValue(decodeImageBuffers, "asset.decodeImageBuffers");
        ILAImageBuffer iLAImageBuffer = (ILAImageBuffer) CollectionsKt___CollectionsKt.firstOrNull((List) decodeImageBuffers);
        if (iLAImageBuffer != null && iLAImageBuffer.getData() != null) {
            synchronized (this.LIZIZ) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
                Object singleFrameFeatureExtractor = linkedHashMap.get(asset);
                if (singleFrameFeatureExtractor == null) {
                    singleFrameFeatureExtractor = new SingleFrameFeatureExtractor(this.LIZ, asset, featureExtractorConfig, interfaceC1874840ymN);
                    linkedHashMap.put(asset, singleFrameFeatureExtractor);
                }
                SingleFrameFeatureExtractor singleFrameFeatureExtractor2 = (SingleFrameFeatureExtractor) singleFrameFeatureExtractor;
                C1874860ymP.LIZJ("SingleFrameFeatureManag", Intrinsics.stringPlus("scanSingleFrameFeature[] ", asset));
                try {
                    singleFrameFeatureExtractor2.LIZ(iLAImageBuffer, new ALambdaS311S0300000_37(singleFrameFeatureExtractor2, this, asset, 3));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cre8.dom1.ext10.SingleFrameFeatureManager", "scanSingleFrameFeature", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1874860ymP.LIZIZ("SingleFrameFeatureManag", Intrinsics.stringPlus("scanSingleFrameFeature crash ", thM1869exceptionOrNullimpl));
                    interfaceC1874840ymN.onError(-101, ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                }
            }
            return;
        }
        interfaceC1874840ymN.onError(-100, "frame data null");
    }
}
