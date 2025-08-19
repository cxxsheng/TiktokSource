package com.bytedance.creationkit.domainservice.extractor;

import X.AbstractC1867680yap;
import X.AbstractC1867800yb1;
import X.C1867690yaq;
import X.C1867700yar;
import X.C1874860ymP;
import X.C1874910ymU;
import X.InterfaceC1867830yb4;
import X.InterfaceC1875050ymi;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.creationkit.jni.NPRecommendScene;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ScanPriority;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class ILAFeatureExtractor implements InterfaceC1875050ymi {
    public final FeatureExtractorConfig LIZ;
    public final Lazy LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final boolean LIZIZ() {
        return ((Boolean) this.LJIIIIZZ.getValue()).booleanValue();
    }

    public final boolean LIZJ() {
        return ((Boolean) this.LJIIJ.getValue()).booleanValue();
    }

    public final boolean LIZLLL() {
        return ((Boolean) this.LJFF.getValue()).booleanValue();
    }

    public final boolean LJ() {
        return ((Boolean) this.LJIIIZ.getValue()).booleanValue();
    }

    public final boolean LJFF() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    public final boolean LJI() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    public final boolean LJII() {
        return ((Boolean) this.LJI.getValue()).booleanValue();
    }

    public final boolean LJIIIIZZ() {
        return ((Boolean) this.LJII.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1875050ymi
    public final void release() {
        if (this.LIZJ.length() > 0) {
            ((InterfaceC1867830yb4) this.LIZIZ.getValue()).LIZ(this.LIZJ);
        }
    }

    public ILAFeatureExtractor(FeatureExtractorConfig featureExtractorConfig) {
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        this.LIZ = featureExtractorConfig;
        C1874860ymP.LIZJ("ILAFeatureExtractor", "init ILAFeatureExtractor");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(90));
        this.LIZJ = "";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 54));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 55));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 52));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 56));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 57));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 50));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 53));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 51));
    }

    @Override // X.InterfaceC1875050ymi
    public final FeatureExtractResult LIZ(final Asset asset) {
        boolean zLJ;
        Intrinsics.checkNotNullParameter(asset, "asset");
        List<ILAScanResult> listLJIIIIZZ = C1867700yar.LJIIIIZZ(asset);
        final ArrayList arrayList = new ArrayList();
        if (LJFF() && this.LIZ.getIlaClip128ExtractorConfig().getForceExtract() && !C1867700yar.LJ(listLJIIIIZZ)) {
            arrayList.add(ModelType.kNodeHubClip128);
        }
        if (LIZLLL() && this.LIZ.getIlaC3300ExtractorConfig().getForceExtract() && !C1867700yar.LIZJ(listLJIIIIZZ)) {
            arrayList.add(ModelType.kNodeHubC3_300);
        }
        if (LJII() && this.LIZ.getIlaFaceExtractorConfig().getForceExtract() && !C1867700yar.LJI(listLJIIIIZZ)) {
            arrayList.add(ModelType.kTTFace);
        }
        if (LJIIIIZZ() && this.LIZ.getIlaVidaAESExtractorConfig().getForceExtract() && !C1867700yar.LJII(listLJIIIIZZ)) {
            arrayList.add(ModelType.kVidaAES);
        }
        if (LIZIZ() && this.LIZ.getIlaAfterEffectExtractorConfig().getForceExtract() && !C1867700yar.LIZ(listLJIIIIZZ)) {
            arrayList.add(ModelType.kTTAfterEffect);
        }
        if (LJ() && this.LIZ.getIlaC3300ExtExtractorConfig().getForceExtract() && !C1867700yar.LIZLLL(listLJIIIIZZ)) {
            arrayList.add(ModelType.kNodeHubC3_300Ext);
        }
        if (LJI() && this.LIZ.getIlaClip12830MExtractorConfig().getForceExtract() && !C1867700yar.LJFF(listLJIIIIZZ)) {
            arrayList.add(ModelType.kNodeHubClip12830M);
        }
        if (LIZJ() && this.LIZ.getIlaC1500ExtractorConfig().getForceExtract() && !C1867700yar.LIZIZ(listLJIIIIZZ)) {
            arrayList.add(ModelType.kNodeHubC1500);
        }
        if (arrayList.isEmpty()) {
            if (LJFF()) {
                zLJ = C1867700yar.LJ(listLJIIIIZZ);
            } else {
                zLJ = true;
            }
            if (LJI()) {
                if (zLJ && C1867700yar.LJFF(listLJIIIIZZ)) {
                    zLJ = true;
                } else {
                    zLJ = false;
                }
            }
            if (LIZLLL()) {
                if (zLJ && C1867700yar.LIZJ(listLJIIIIZZ)) {
                    zLJ = true;
                } else {
                    zLJ = false;
                }
            }
            if (LJII()) {
                if (zLJ && C1867700yar.LJI(listLJIIIIZZ)) {
                    zLJ = true;
                } else {
                    zLJ = false;
                }
            }
            if (LJIIIIZZ()) {
                if (zLJ && C1867700yar.LJII(listLJIIIIZZ)) {
                    zLJ = true;
                } else {
                    zLJ = false;
                }
            }
            if (LIZIZ()) {
                if (zLJ && C1867700yar.LIZ(listLJIIIIZZ)) {
                    zLJ = true;
                } else {
                    zLJ = false;
                }
            }
            if (LJ()) {
                if (zLJ && C1867700yar.LIZLLL(listLJIIIIZZ)) {
                    zLJ = true;
                } else {
                    zLJ = false;
                }
            }
            if (!LIZJ() ? zLJ : !(!zLJ || !C1867700yar.LIZIZ(listLJIIIIZZ))) {
                NPRecommendScene nPRecommendScene = C1874910ymU.LIZ;
                boolean zIsVideo = asset.isVideo();
                FeatureExtractorConfig featureExtractorConfig = this.LIZ;
                C1874910ymU.LIZIZ(0, "", zIsVideo, 0L, true, featureExtractorConfig, featureExtractorConfig.getCommonMobMap(), false);
            }
            C1874860ymP.LIZJ("ILAFeatureExtractor", " modelTypeList.isEmpty()");
            return new FeatureExtractResult(true, new MaterialFeatureBean(asset, new VEFeatureInfoWrapper(null, false, false, false, 0, 0L, 0L), new ILAFeatureInfoWrapper(listLJIIIIZZ, LJFF(), LIZLLL(), true, 0L, LJII(), LJI(), LJIIIIZZ(), LIZIZ(), LJ(), LIZJ()), 0L), 0L, 0, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extract start ");
        sb.append((Object) asset.getILAId());
        sb.append(",modelType = ");
        sb.append(arrayList);
        C1874860ymP.LIZJ("ILAFeatureExtractor", StringBuilderCache.release(sb));
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        final ArrayList arrayList2 = new ArrayList();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.creationkit.domainservice.extractor.ILAFeatureExtractor$extractTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                AssetVector assetVectorLJIIIZ = C1867700yar.LJIIIZ(CollectionsKt__CollectionsJVMKt.listOf(asset));
                C1867690yaq c1867690yaq = new C1867690yaq(ScanScene.ScanScenePreset);
                List<ModelType> list = arrayList;
                Asset asset2 = asset;
                Object[] array = list.toArray(new ModelType[0]);
                if (array != null) {
                    ModelType[] modelTypeArr = (ModelType[]) array;
                    c1867690yaq.LIZ((ModelType[]) Arrays.copyOf(modelTypeArr, modelTypeArr.length));
                    ScanPriority scanPriority = ScanPriority.kScanPriHeight;
                    Intrinsics.checkNotNullParameter(scanPriority, "scanPriority");
                    c1867690yaq.setPriority_(scanPriority);
                    c1867690yaq.setStrategy_(false);
                    c1867690yaq.LIZIZ(asset2.getIsUploadType());
                    c1867690yaq.setSync_asset_(false);
                    ILAFeatureExtractor iLAFeatureExtractor = this;
                    InterfaceC1867830yb4 interfaceC1867830yb4 = (InterfaceC1867830yb4) iLAFeatureExtractor.LIZIZ.getValue();
                    final List<ILAScanResult> list2 = arrayList2;
                    AbstractC1867680yap abstractC1867680yap = new AbstractC1867680yap() { // from class: X.0yas
                        @Override // X.AbstractC1867680yap
                        public final void LIZ(int i, int i2, int i3, com.bytedance.ilasdk.jni.Asset asset3, ScanResult scanResult, boolean z, boolean z2) {
                            String asset_id_;
                            ILAScanResult iLAScanResultLJIIJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onProgress ");
                            if (asset3 == null) {
                                asset_id_ = null;
                            } else {
                                asset_id_ = asset3.getAsset_id_();
                            }
                            sb2.append((Object) asset_id_);
                            sb2.append(", code:");
                            sb2.append(i3);
                            C1874860ymP.LIZJ("ILAFeatureExtractor", StringBuilderCache.release(sb2));
                            if (scanResult != null && (iLAScanResultLJIIJ = C1867700yar.LJIIJ(scanResult)) != null) {
                                list2.add(iLAScanResultLJIIJ);
                            }
                        }
                    };
                    final Ref.IntRef intRef3 = intRef2;
                    final Asset asset3 = asset;
                    final Ref.IntRef intRef4 = intRef;
                    final CountDownLatch countDownLatch2 = countDownLatch;
                    iLAFeatureExtractor.LIZJ = interfaceC1867830yb4.LIZJ(assetVectorLJIIIZ, c1867690yaq, abstractC1867680yap, new AbstractC1867800yb1() { // from class: X.0yb8
                        @Override // X.AbstractC1867800yb1
                        public final void LIZ(int i, StringVector result, StringIntMap failed) {
                            int iIntValue;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(failed, "failed");
                            Ref.IntRef intRef5 = intRef3;
                            Integer num = (Integer) failed.get((Object) asset3.getILAId());
                            if (num == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = num.intValue();
                            }
                            intRef5.element = iIntValue;
                            intRef4.element = i;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("extract onFinish code：");
                            sb2.append(i);
                            sb2.append(", id:");
                            sb2.append((Object) asset3.getILAId());
                            sb2.append(" extractCode:");
                            sb2.append(intRef3.element);
                            C1874860ymP.LIZJ("ILAFeatureExtractor", StringBuilderCache.release(sb2));
                            countDownLatch2.countDown();
                        }
                    });
                    return Unit.INSTANCE;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        };
        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(countDownLatch, 92);
        ILASDKError iLASDKErrorLIZIZ = ((InterfaceC1867830yb4) this.LIZIZ.getValue()).LIZIZ();
        C1874860ymP.LIZJ("ILAFeatureExtractor", Intrinsics.stringPlus("awaitModelSuccess[], ", iLASDKErrorLIZIZ));
        if (iLASDKErrorLIZIZ == ILASDKError.kILASucc) {
            function0.invoke();
        } else {
            ((InterfaceC1867830yb4) this.LIZIZ.getValue()).LIZLLL(new ALambdaS868S0100000_37(function0, (Function0<Unit>) 49), new ALambdaS921S0100000_37(aLambdaS921S0100000_37, (Function1<? super Exception, Unit>) 91));
        }
        boolean zAwait = countDownLatch.await(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        MaterialFeatureBean materialFeatureBean = new MaterialFeatureBean(asset, new VEFeatureInfoWrapper(null, false, false, false, 0, 0L, 0L), new ILAFeatureInfoWrapper(arrayList2, LJFF(), LIZLLL(), false, jCurrentTimeMillis2, LJII(), LJI(), LJIIIIZZ(), LIZIZ(), LJ(), LIZJ()), jCurrentTimeMillis2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("completed:");
        sb2.append(zAwait);
        sb2.append(", taskCode:");
        sb2.append(intRef.element);
        sb2.append(", errorCode:");
        sb2.append(intRef2.element);
        sb2.append(", size:");
        sb2.append(Integer.valueOf(arrayList2.size()));
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("extract end ");
        sb3.append((Object) asset.getILAId());
        sb3.append(", ");
        sb3.append(strRelease);
        sb3.append(", cost:");
        sb3.append(jCurrentTimeMillis2);
        sb3.append("ms");
        C1874860ymP.LIZJ("ILAFeatureExtractor", StringBuilderCache.release(sb3));
        C1874860ymP.LIZJ("ILAFeatureExtractor", Intrinsics.stringPlus("ila extra result ", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
        if (zAwait && intRef.element == 0 && intRef2.element == 0 && !arrayList2.isEmpty()) {
            NPRecommendScene nPRecommendScene2 = C1874910ymU.LIZ;
            boolean zIsVideo2 = materialFeatureBean.getAsset().isVideo();
            FeatureExtractorConfig featureExtractorConfig2 = this.LIZ;
            C1874910ymU.LIZIZ(0, "", zIsVideo2, jCurrentTimeMillis2, false, featureExtractorConfig2, featureExtractorConfig2.getCommonMobMap(), false);
            C1874860ymP.LIZJ("ILAFeatureExtractor", Intrinsics.stringPlus("extract success cost:", Long.valueOf(jCurrentTimeMillis2)));
            return new FeatureExtractResult(true, materialFeatureBean, jCurrentTimeMillis2, 0, null);
        }
        C1874860ymP.LIZIZ("ILAFeatureExtractor", "extract fail");
        if (intRef2.element == 0) {
            intRef2.element = -3;
        }
        NPRecommendScene nPRecommendScene3 = C1874910ymU.LIZ;
        int i = intRef2.element;
        boolean zIsVideo3 = materialFeatureBean.getAsset().isVideo();
        FeatureExtractorConfig featureExtractorConfig3 = this.LIZ;
        C1874910ymU.LIZIZ(i, strRelease, zIsVideo3, jCurrentTimeMillis2, false, featureExtractorConfig3, featureExtractorConfig3.getCommonMobMap(), false);
        return new FeatureExtractResult(false, materialFeatureBean, jCurrentTimeMillis2, intRef2.element, strRelease);
    }
}
