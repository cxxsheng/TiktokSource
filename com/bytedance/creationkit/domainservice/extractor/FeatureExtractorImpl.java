package com.bytedance.creationkit.domainservice.extractor;

import X.C1867700yar;
import X.C1874860ymP;
import X.C1875180ymv;
import X.InterfaceC1874890ymS;
import X.InterfaceC1875050ymi;
import com.bytedance.creationkit.domainservice.extractor.VEFeatureExtractor;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAAfterEffect;
import com.bytedance.creationkit.domainservice.model.ILAC3300;
import com.bytedance.creationkit.domainservice.model.ILAClip128;
import com.bytedance.creationkit.domainservice.model.ILAClip12830M;
import com.bytedance.creationkit.domainservice.model.ILAFace;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.ILAVidaAES;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.model.VEFeatureInfoWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FeatureExtractorImpl implements InterfaceC1875050ymi {
    public final C1875180ymv LIZ;
    public final FeatureExtractorConfig LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public VEFeatureInfoWrapper LJI;
    public ILAFeatureInfoWrapper LJII;

    public final boolean LIZLLL() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    public final boolean LJ() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1875050ymi
    public final void release() {
        if (LJ()) {
            ((VEFeatureExtractor) this.LIZJ.getValue()).release();
        }
        if (LIZLLL()) {
            ((ILAFeatureExtractor) this.LJFF.getValue()).release();
        }
    }

    public final int LJFF(Asset asset) {
        if (LJ()) {
            Object value = this.LIZJ.getValue();
            int videoFrameCount = this.LIZIZ.getVeExtractorConfig().getVideoFrameCount();
            value.getClass();
            return VEFeatureExtractor.LIZLLL(asset, videoFrameCount).length;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
    @Override // X.InterfaceC1875050ymi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.creationkit.domainservice.extractor.FeatureExtractResult LIZ(com.bytedance.creationkit.domainservice.model.Asset r29) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException, java.text.ParseException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creationkit.domainservice.extractor.FeatureExtractorImpl.LIZ(com.bytedance.creationkit.domainservice.model.Asset):com.bytedance.creationkit.domainservice.extractor.FeatureExtractResult");
    }

    public final MaterialFeatureBean LIZIZ(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        if (LJ()) {
            VEFeatureExtractor vEFeatureExtractor = (VEFeatureExtractor) this.LIZJ.getValue();
            vEFeatureExtractor.getClass();
            InterfaceC1874890ymS interfaceC1874890ymSLIZ = VEFeatureExtractor.VEFeatureDatabase.LIZ();
            String localId = asset.getLocalId();
            Intrinsics.checkNotNullExpressionValue(localId, "asset.localId");
            this.LJI = new MaterialFeatureBean(asset, new VEFeatureInfoWrapper(interfaceC1874890ymSLIZ.LIZIZ(localId), true, vEFeatureExtractor.LIZIZ(), true, 0, 0L, 0L), new ILAFeatureInfoWrapper(null, false, false, false, 0L, false, false, false, false, false, false), 0L).getVeFeatureInfoWrapper();
        }
        if (LIZLLL()) {
            ILAFeatureExtractor iLAFeatureExtractor = (ILAFeatureExtractor) this.LJFF.getValue();
            iLAFeatureExtractor.getClass();
            C1874860ymP.LIZJ("ILAFeatureExtractor", Intrinsics.stringPlus("extractFromDB start ", asset));
            List<ILAScanResult> listLJIIIIZZ = C1867700yar.LJIIIIZZ(asset);
            MaterialFeatureBean materialFeatureBean = new MaterialFeatureBean(asset, new VEFeatureInfoWrapper(null, false, false, false, 0, 0L, 0L), new ILAFeatureInfoWrapper(listLJIIIIZZ, iLAFeatureExtractor.LJFF(), iLAFeatureExtractor.LIZLLL(), true, 0L, iLAFeatureExtractor.LJII(), iLAFeatureExtractor.LJI(), iLAFeatureExtractor.LJIIIIZZ(), iLAFeatureExtractor.LIZIZ(), iLAFeatureExtractor.LJ(), iLAFeatureExtractor.LIZJ()), 0L);
            if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                for (ILAScanResult iLAScanResult : listLJIIIIZZ) {
                    ILAClip128 clip128 = iLAScanResult.getClip128();
                    List<ILAC3300> c3300 = iLAScanResult.getC3300();
                    List<ILAFace> face = iLAScanResult.getFace();
                    ILAClip12830M clip12830M = iLAScanResult.getClip12830M();
                    ILAVidaAES vidaAES = iLAScanResult.getVidaAES();
                    ILAAfterEffect afterEffect = iLAScanResult.getAfterEffect();
                    List<ILAC3300> c3300Ext = iLAScanResult.getC3300Ext();
                    List<ILAC3300> c1500 = iLAScanResult.getC1500();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("extractFromDB success ");
                    sb.append((Object) asset.getILAId());
                    sb.append(", clip128: ");
                    sb.append(clip128);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("extractFromDB success ");
                    sb2.append((Object) asset.getILAId());
                    sb2.append(", c300: ");
                    sb2.append(c3300);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("extractFromDB success ");
                    sb3.append((Object) asset.getILAId());
                    sb3.append(", face: ");
                    sb3.append(face);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("extractFromDB success ");
                    sb4.append((Object) asset.getILAId());
                    sb4.append(", clip12830M: ");
                    sb4.append(clip12830M);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("extractFromDB success ");
                    sb5.append((Object) asset.getILAId());
                    sb5.append(", vidaAES: ");
                    sb5.append(vidaAES);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("extractFromDB success ");
                    sb6.append((Object) asset.getILAId());
                    sb6.append(", afterEffect: ");
                    sb6.append(afterEffect);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("extractFromDB success ");
                    sb7.append((Object) asset.getILAId());
                    sb7.append(", c3300Ext: ");
                    sb7.append(c3300Ext);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("extractFromDB success ");
                    sb8.append((Object) asset.getILAId());
                    sb8.append(", c1500: ");
                    sb8.append(c1500);
                    C1874860ymP.LIZ("ILAFeatureExtractor", StringBuilderCache.release(sb8));
                }
            } else {
                C1874860ymP.LIZIZ("ILAFeatureExtractor", Intrinsics.stringPlus("extractFromDB null ", asset.getILAId()));
            }
            this.LJII = materialFeatureBean.getIlaFeatureInfoWrapper();
        }
        return new MaterialFeatureBean(asset, this.LJI, this.LJII, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0280 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(com.bytedance.creationkit.domainservice.model.MaterialFeatureBean r24) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creationkit.domainservice.extractor.FeatureExtractorImpl.LIZJ(com.bytedance.creationkit.domainservice.model.MaterialFeatureBean):boolean");
    }

    public FeatureExtractorImpl(C1875180ymv recommendConfig, FeatureExtractorConfig featureExtractorConfig) {
        Intrinsics.checkNotNullParameter(recommendConfig, "recommendConfig");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        this.LIZ = recommendConfig;
        this.LIZIZ = featureExtractorConfig;
        C1874860ymP.LIZJ("feature_extract_creator ", Intrinsics.stringPlus("init FeatureExtractorImpl, ", featureExtractorConfig));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 48));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 47));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 46));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 45));
        this.LJI = new VEFeatureInfoWrapper(null, false, false, false, 0, 0L, 0L);
        this.LJII = new ILAFeatureInfoWrapper(null, false, false, false, 0L, false, false, false, false, false, false);
    }
}
