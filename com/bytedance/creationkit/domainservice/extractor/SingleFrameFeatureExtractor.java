package com.bytedance.creationkit.domainservice.extractor;

import X.C1874850ymO;
import X.C1874860ymP;
import X.C1874900ymT;
import X.C1874910ymU;
import X.C1875180ymv;
import X.C1875330ynA;
import X.C1876360yop;
import X.InterfaceC1867830yb4;
import X.InterfaceC1874840ymN;
import X.InterfaceC1874870ymQ;
import Y.ARunnableS168S0200000_37;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.domainservice.extractor.VEFeatureExtractor;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.creationkit.jni.NPRecommendScene;
import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMomentsBimInputImage;
import com.ss.android.ttve.model.VEMomentsBimInputVideo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ttve.model.VEMomentsImageInfo;
import com.ss.android.vesdk.VEMomentsAlgorithm;
import com.ss.android.vesdk.utils.BitmapLoader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS39S0300100_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class SingleFrameFeatureExtractor {
    public final C1875180ymv LIZ;
    public final Asset LIZIZ;
    public final FeatureExtractorConfig LIZJ;
    public final InterfaceC1874840ymN LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public VEMomentsBimResult LJI;
    public FeatureInfo LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public ExecutorService LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final long LJJII;
    public long LJJIII;
    public long LJJIIJ;

    public final CountDownLatch LIZLLL() {
        return (CountDownLatch) this.LJIJJ.getValue();
    }

    public final void LIZIZ(ILAImageBuffer iLAImageBuffer) {
        if (this.LJIIJ == 0 && this.LJIIIZ == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            if (((Boolean) this.LJIIL.getValue()).booleanValue()) {
                arrayList.add(ModelType.kNodeHubClip128);
            }
            if (((Boolean) this.LJIILIIL.getValue()).booleanValue()) {
                arrayList.add(ModelType.kNodeHubC3_300);
            }
            if (((Boolean) this.LJIILJJIL.getValue()).booleanValue()) {
                arrayList.add(ModelType.kTTFace);
            }
            if (((Boolean) this.LJIILL.getValue()).booleanValue()) {
                arrayList.add(ModelType.kNodeHubClip12830M);
            }
            if (((Boolean) this.LJIILLIIL.getValue()).booleanValue()) {
                arrayList.add(ModelType.kVidaAES);
            }
            if (((Boolean) this.LJIIZILJ.getValue()).booleanValue()) {
                arrayList.add(ModelType.kTTAfterEffect);
            }
            if (((Boolean) this.LJIJ.getValue()).booleanValue()) {
                arrayList.add(ModelType.kNodeHubC3_300Ext);
            }
            if (((Boolean) this.LJIJI.getValue()).booleanValue()) {
                arrayList.add(ModelType.kNodeHubC1500);
            }
            ALambdaS39S0300100_37 aLambdaS39S0300100_37 = new ALambdaS39S0300100_37(this, (SingleFrameFeatureExtractor) arrayList, (List<ModelType>) iLAImageBuffer, (ILAImageBuffer) jCurrentTimeMillis, 0L);
            ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(this, iLAImageBuffer, 13);
            ILASDKError iLASDKErrorLIZIZ = ((InterfaceC1867830yb4) this.LJJI.getValue()).LIZIZ();
            C1874860ymP.LIZ("SingleFrameFeature", Intrinsics.stringPlus("awaitModelSuccess[], ", iLASDKErrorLIZIZ));
            if (iLASDKErrorLIZIZ == ILASDKError.kILASucc) {
                aLambdaS39S0300100_37.invoke();
                return;
            } else {
                ((InterfaceC1867830yb4) this.LJJI.getValue()).LIZLLL(new ALambdaS844S0100000_13(aLambdaS39S0300100_37, (Function0<Unit>) 17), new ALambdaS921S0100000_37(aLambdaS510S0200000_37, (Function1<? super Exception, Unit>) 93));
                return;
            }
        }
        if (iLAImageBuffer.isLastFrame()) {
            LIZLLL().countDown();
        }
    }

    public final void LIZJ(ILAImageBuffer iLAImageBuffer) throws IOException {
        int i;
        ContentResolver contentResolver;
        BitmapLoader.ImageRotation imageRotation;
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extractVEFeature[] start ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(iLAImageBuffer.getSimpleInfo());
        C1874860ymP.LIZJ("SingleFrameFeature", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iLAImageBuffer.getData() == null) {
            return;
        }
        ((C1875330ynA) this.LJ.getValue()).LIZ();
        if (this.LIZIZ.isVideo()) {
            if (this.LIZJ.getVeExtractorConfig().getNeedC3Extract()) {
                if (iLAImageBuffer.isSpecialFrame()) {
                    i2 = 2349;
                } else {
                    i2 = 2305;
                }
            } else if (iLAImageBuffer.isSpecialFrame()) {
                i2 = 301;
            } else {
                i2 = 257;
            }
            VEMomentsBimInputVideo vEMomentsBimInputVideo = new VEMomentsBimInputVideo();
            VEMomentsImageInfo vEMomentsImageInfo = new VEMomentsImageInfo();
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iLAImageBuffer.getData().length).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(iLAImageBuffer.getData());
            vEMomentsImageInfo.videoFrame = byteBufferOrder;
            vEMomentsImageInfo.width = iLAImageBuffer.getWidth();
            vEMomentsImageInfo.height = iLAImageBuffer.getHeight();
            vEMomentsImageInfo.rotation = 0;
            vEMomentsBimInputVideo.imageInfo = vEMomentsImageInfo;
            vEMomentsBimInputVideo.timestamps = iLAImageBuffer.getFrame();
            vEMomentsBimInputVideo.isLastFrame = iLAImageBuffer.isLastFrame();
            vEMomentsBimInputVideo.runtimeModelConfig = i2;
            this.LJI = ((VEMomentsAlgorithm) this.LJFF.getValue()).getIntelligentTemplateBimVideoInfo(vEMomentsBimInputVideo, 0, false);
        } else {
            if (this.LIZJ.getVeExtractorConfig().getNeedC3Extract()) {
                i = 2093;
            } else {
                i = 45;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLAImageBuffer.getWidth(), iLAImageBuffer.getHeight(), Bitmap.Config.ARGB_8888);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                C1874860ymP.LIZIZ("SingleFrameFeature", "extractVEFeature[],BitmapFactory.decodeByteArray null");
                Context context = C1874850ymO.LIZ;
                if (context == null) {
                    contentResolver = null;
                } else {
                    contentResolver = context.getContentResolver();
                }
                String resourcePath = this.LIZIZ.getResourcePath();
                int width = iLAImageBuffer.getWidth();
                int height = iLAImageBuffer.getHeight();
                int orientation = this.LIZIZ.getOrientation();
                if (orientation != 0) {
                    if (orientation != 90) {
                        if (orientation != 180) {
                            if (orientation != 270) {
                                imageRotation = BitmapLoader.ImageRotation.INVALID;
                            } else {
                                imageRotation = BitmapLoader.ImageRotation.ROTATION_270;
                            }
                        } else {
                            imageRotation = BitmapLoader.ImageRotation.ROTATION_180;
                        }
                    } else {
                        imageRotation = BitmapLoader.ImageRotation.ROTATION_90;
                    }
                } else {
                    imageRotation = BitmapLoader.ImageRotation.ROTATION_0;
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = BitmapLoader.loadBitmapCompat(contentResolver, resourcePath, width, height, imageRotation, false, true);
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(iLAImageBuffer.getData()));
            }
            VEMomentsBimInputImage vEMomentsBimInputImage = new VEMomentsBimInputImage();
            VEMomentsImageInfo vEMomentsImageInfo2 = new VEMomentsImageInfo();
            vEMomentsImageInfo2.imageData = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            vEMomentsImageInfo2.width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
            vEMomentsImageInfo2.height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            vEMomentsImageInfo2.rotation = 0;
            vEMomentsBimInputImage.runtimeModelConfig = i;
            vEMomentsBimInputImage.imageInfo = vEMomentsImageInfo2;
            this.LJI = ((VEMomentsAlgorithm) this.LJFF.getValue()).getIntelligentTemplateBimImageInfo(vEMomentsBimInputImage, 0, false);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        this.LJJIII += jCurrentTimeMillis2;
        C1874860ymP.LIZJ("SingleFrameFeature", "extractVEFeature[], get ve feature finish,pst:" + iLAImageBuffer.getFrame() + ",cost:" + jCurrentTimeMillis2);
        if (iLAImageBuffer.isLastFrame()) {
            C1874860ymP.LIZJ("SingleFrameFeature", "extractVEFeature[], ve feature lastFrame finish");
            VEMomentsBimResult vEMomentsBimResult = this.LJI;
            if (vEMomentsBimResult != null && vEMomentsBimResult.error == null) {
                this.LJII = C1876360yop.LIZ(this.LIZIZ, vEMomentsBimResult);
                if (this.LIZIZ.getIsUploadType()) {
                    VEFeatureExtractor.VEFeatureDatabase.LIZ().LIZ(CollectionsKt__CollectionsJVMKt.listOf(this.LJII));
                }
            } else {
                C1874860ymP.LIZIZ("SingleFrameFeature", "extractVEFeature[] veFeatureInfo == null");
            }
            LIZLLL().countDown();
        }
    }

    public final void LIZ(ILAImageBuffer iLAImageBuffer, Function0<Unit> finishBlock) throws InterruptedException {
        Intrinsics.checkNotNullParameter(finishBlock, "finishBlock");
        C1874860ymP.LIZLLL("SingleFrameFeature", "extract start, input single frame");
        if (iLAImageBuffer != null && iLAImageBuffer.getData() != null) {
            if (((Boolean) this.LJIIJJI.getValue()).booleanValue()) {
                if (this.LJIJJLI == null) {
                    this.LJIJJLI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
                ExecutorService executorService = this.LJIJJLI;
                if (executorService != null) {
                    executorService.execute(new ARunnableS168S0200000_37(this, iLAImageBuffer, 7));
                }
            }
            if (C1874900ymT.LIZ(this.LIZJ)) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SingleFrameFeatureExtractor$extract$2(this, iLAImageBuffer, null), 2, null);
            }
            if (iLAImageBuffer.isLastFrame()) {
                LIZLLL().await(5000L, TimeUnit.MILLISECONDS);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJII;
                if (C1874900ymT.LIZ(this.LIZJ)) {
                    if (((List) this.LJIIIIZZ.getValue()).isEmpty()) {
                        NPRecommendScene nPRecommendScene = C1874910ymU.LIZ;
                        int i = this.LJIIJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("taskCode:");
                        sb.append(this.LJIIIZ);
                        sb.append(",extractCode:");
                        sb.append(this.LJIIJ);
                        String strRelease = StringBuilderCache.release(sb);
                        boolean zIsVideo = this.LIZIZ.isVideo();
                        long j = this.LJJIIJ;
                        boolean z = this.LJJ;
                        FeatureExtractorConfig featureExtractorConfig = this.LIZJ;
                        C1874910ymU.LIZIZ(i, strRelease, zIsVideo, j, z, featureExtractorConfig, featureExtractorConfig.getCommonMobMap(), true);
                    } else {
                        NPRecommendScene nPRecommendScene2 = C1874910ymU.LIZ;
                        boolean zIsVideo2 = this.LIZIZ.isVideo();
                        long j2 = this.LJJIIJ;
                        boolean z2 = this.LJJ;
                        FeatureExtractorConfig featureExtractorConfig2 = this.LIZJ;
                        C1874910ymU.LIZIZ(0, "", zIsVideo2, j2, z2, featureExtractorConfig2, featureExtractorConfig2.getCommonMobMap(), true);
                    }
                }
                if (this.LJII == null && ((List) this.LJIIIIZZ.getValue()).isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ve fail & ila fail, taskCode:");
                    sb2.append(this.LJIIIZ);
                    sb2.append(",extractCode:");
                    sb2.append(this.LJIIJ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    NPRecommendScene nPRecommendScene3 = C1874910ymU.LIZ;
                    boolean zIsVideo3 = this.LIZIZ.isVideo();
                    long j3 = this.LJJIII;
                    boolean z3 = this.LJIL;
                    FeatureExtractorConfig featureExtractorConfig3 = this.LIZJ;
                    C1874910ymU.LIZLLL(-1, strRelease2, zIsVideo3, j3, z3, 0, featureExtractorConfig3, featureExtractorConfig3.getCommonMobMap(), true);
                    InterfaceC1874840ymN interfaceC1874840ymN = this.LIZLLL;
                    if (interfaceC1874840ymN != null) {
                        interfaceC1874840ymN.onError(-1, strRelease2);
                    }
                } else {
                    MaterialFeatureBean materialFeatureBean = new MaterialFeatureBean(this.LIZIZ, new VEFeatureInfoWrapper(this.LJII, ((Boolean) this.LJIIJJI.getValue()).booleanValue(), this.LIZJ.getVeExtractorConfig().getNeedC3Extract(), false, 0, 0L, this.LJJIII), new ILAFeatureInfoWrapper(CollectionsKt___CollectionsKt.toList((List) this.LJIIIIZZ.getValue()), ((Boolean) this.LJIIL.getValue()).booleanValue(), ((Boolean) this.LJIILIIL.getValue()).booleanValue(), false, this.LJJIIJ, ((Boolean) this.LJIILJJIL.getValue()).booleanValue(), ((Boolean) this.LJIILL.getValue()).booleanValue(), ((Boolean) this.LJIILLIIL.getValue()).booleanValue(), ((Boolean) this.LJIIZILJ.getValue()).booleanValue(), ((Boolean) this.LJIJ.getValue()).booleanValue(), ((Boolean) this.LJIJI.getValue()).booleanValue()), jCurrentTimeMillis);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((Object) this.LIZIZ.getResourcePath());
                    sb3.append(", total extract success!!!!,cost:");
                    sb3.append(jCurrentTimeMillis);
                    sb3.append(", veFeatureExtractDuration:");
                    sb3.append(this.LJJIII);
                    sb3.append(",ilaFeatureExtractDuration:");
                    sb3.append(this.LJJIIJ);
                    C1874860ymP.LIZJ("SingleFrameFeature", StringBuilderCache.release(sb3));
                    NPRecommendScene nPRecommendScene4 = C1874910ymU.LIZ;
                    boolean zIsVideo4 = this.LIZIZ.isVideo();
                    long j4 = this.LJJIII;
                    boolean z4 = this.LJIL;
                    FeatureExtractorConfig featureExtractorConfig4 = this.LIZJ;
                    C1874910ymU.LIZLLL(0, "", zIsVideo4, j4, z4, 0, featureExtractorConfig4, featureExtractorConfig4.getCommonMobMap(), true);
                    InterfaceC1874840ymN interfaceC1874840ymN2 = this.LIZLLL;
                    if (interfaceC1874840ymN2 != null) {
                        interfaceC1874840ymN2.LIZ(materialFeatureBean);
                    }
                }
                finishBlock.invoke();
            }
            InterfaceC1874870ymQ interfaceC1874870ymQ = C1874860ymP.LIZ;
            if (interfaceC1874870ymQ != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SingleFrameFeature");
                sb4.append(' ');
                sb4.append((Object) "extract end");
                interfaceC1874870ymQ.d(StringBuilderCache.release(sb4));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("SingleFrameFeature");
            sb5.append(' ');
            sb5.append((Object) "extract end");
            StringBuilderCache.release(sb5);
        }
    }

    public SingleFrameFeatureExtractor(C1875180ymv recommendConfig, Asset asset, FeatureExtractorConfig featureExtractorConfig, InterfaceC1874840ymN interfaceC1874840ymN) {
        Intrinsics.checkNotNullParameter(recommendConfig, "recommendConfig");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        this.LIZ = recommendConfig;
        this.LIZIZ = asset;
        this.LIZJ = featureExtractorConfig;
        this.LIZLLL = interfaceC1874840ymN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleFrameFeatureExtractor create!!, ");
        sb.append((Object) asset.getLocalId());
        sb.append((char) 65292);
        sb.append(featureExtractorConfig);
        C1874860ymP.LIZJ("SingleFrameFeature", StringBuilderCache.release(sb));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 58));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(91));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(92));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 68));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 64));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 62));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 66));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 65));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 67));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 60));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 63));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 61));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 59));
        this.LJIL = true;
        this.LJJ = true;
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(93));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(236));
        this.LJJII = System.currentTimeMillis();
    }
}
