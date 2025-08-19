package com.ss.android.ugc.aweme.tools.infini.livephoto.utils;

import X.C0SH7;
import X.C23659098s;
import X.C680150QfK;
import X.C680170QfM;
import X.C723090SHw;
import X.C761940Tnx;
import X.C767030TwA;
import X.C767040TwB;
import X.C767050TwC;
import X.C767060TwD;
import X.InterfaceC680210QfQ;
import X.InterfaceC730000SdX;
import X.InterfaceC741680SwN;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoImageDuration;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.EditorComposer;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class InfiniSingleLivePhotoHelper implements InterfaceC680210QfQ, InterfaceC730000SdX {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;

    public final boolean LJIIIIZZ(int i) {
        return i > 0 && ((((float) i) / 90.0f) + ((float) 1)) % ((float) 2) == 0.0f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LJI() {
        return (CreationData) this.b.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSingleLivePhotoHelper.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSingleLivePhotoHelper.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public InfiniSingleLivePhotoHelper(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = 30000L;
        this.d = 5000;
        this.e = LivePhotoEditExperiments.getValue();
        this.f = AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration();
    }

    public final boolean LJII(InfiniPackLivePhotoData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean zLJIIIIZZ = LJIIIIZZ(data.getVideoRotation());
        RatioUtils ratioUtils = RatioUtils.INSTANCE;
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(zLJIIIIZZ), Float.valueOf(data.getVideoHeight() / data.getVideoWidth()));
        Float fValueOf = Float.valueOf(data.getVideoWidth() / data.getVideoHeight());
        if (objLIZ == null) {
            objLIZ = fValueOf;
        }
        boolean zIs9to16 = ratioUtils.is9to16(((Number) objLIZ).floatValue());
        Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(LJIIIIZZ(data.getImageRotation())), Float.valueOf(data.getImageHeight() / data.getImageWidth()));
        Float fValueOf2 = Float.valueOf(data.getImageWidth() / data.getImageHeight());
        if (objLIZ2 == null) {
            objLIZ2 = fValueOf2;
        }
        boolean zIs9to162 = ratioUtils.is9to16(((Number) objLIZ2).floatValue());
        if (zIs9to16 && zIs9to162) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Pair LIZIZ(InterfaceC741680SwN pack, int i) {
        boolean z;
        InfiniPackLivePhotoData livePhotoData;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniPackLivePhotoData livePhotoData2 = pack.getData().getLivePhotoData();
        if (livePhotoData2 != null && livePhotoData2.getMode() == i) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z || (livePhotoData = pack.getData().getLivePhotoData()) == null || !livePhotoData.checkValid()) {
            return null;
        }
        livePhotoData.setMode(i);
        C0SH7 c0sh7 = (C0SH7) this.a.LJIILIIL(null, C0SH7.class);
        if (c0sh7 != null && (mutableLiveDataDg0 = c0sh7.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (infiniMusicPlayInfo = c723090SHw.LIZJ) != null) {
            lValueOf = Long.valueOf(infiniMusicPlayInfo.LIZIZ);
        }
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto changeType infoStickerDuration:");
        sb.append(0L);
        sb.append(", musicDuration:");
        sb.append(lValueOf);
        ToolsLogUtil.i(c761940Tnx, StringBuilderCache.release(sb));
        return LIZ(pack, i, LIZJ(0L, lValueOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    @Override // X.InterfaceC730000SdX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LIZJ(long r7, java.lang.Long r9) {
        /*
            r6 = this;
            r5 = 0
            if (r9 == 0) goto L58
            long r2 = r9.longValue()
            long r0 = r6.c
            long r0 = java.lang.Math.min(r2, r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            if (r4 == 0) goto L59
            long r0 = r4.longValue()
            long r0 = java.lang.Math.max(r0, r7)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L1f:
            X.0Tnx r2 = X.C761940Tnx.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "livephoto calFinalDuration bgmDuration:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ", infoStickerDuration:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", realMusicDuration:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", realDuration:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
            if (r3 == 0) goto L57
            long r1 = r3.longValue()
            int r0 = (int) r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L57:
            return r5
        L58:
            r4 = r5
        L59:
            r1 = 0
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L64
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            goto L1f
        L64:
            r3 = r5
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniSingleLivePhotoHelper.LIZJ(long, java.lang.Long):java.lang.Integer");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.util.List<com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip>, java.util.List<java.lang.String>> LIZ(X.InterfaceC741680SwN r55, int r56, java.lang.Integer r57) {
        /*
            Method dump skipped, instructions count: 1372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniSingleLivePhotoHelper.LIZ(X.0SwN, int, java.lang.Integer):kotlin.Pair");
    }

    public final NLECanvasClip LJ(InfiniPackLivePhotoData livePhotoData, Pair surfaceSize, Pair pair, ClipTransformDecoration clipTransformDecoration, ClipCropDecoration clipCropDecoration, VEUtils.VEVideoFileInfo vEVideoFileInfo, Integer num, boolean z, Integer num2) {
        int iIntValue;
        Triple triple;
        int i;
        int i2;
        int i3;
        float voiceVolume;
        EditorComposerCompat editorComposerCompat;
        Float livePhotoInitVolume;
        Pair pair2 = pair;
        Intrinsics.checkNotNullParameter(livePhotoData, "livePhotoData");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        int iIntValue2 = 0;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else if (vEVideoFileInfo != null) {
            iIntValue = vEVideoFileInfo.duration;
        } else {
            iIntValue = 0;
        }
        int iMin = Math.min(this.e, iIntValue / 3);
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        int i4 = iIntValue2 + iIntValue;
        EditorComposer infiniEditor = null;
        if (z) {
            triple = new Triple(Long.valueOf(iMin), Boolean.TRUE, livePhotoData.getEffectPath());
        } else {
            triple = null;
        }
        if (vEVideoFileInfo != null) {
            livePhotoData.setVideoRotation(vEVideoFileInfo.rotation);
            livePhotoData.setVideoWidth(vEVideoFileInfo.width);
            livePhotoData.setVideoHeight(vEVideoFileInfo.height);
            livePhotoData.setVideoDuration(vEVideoFileInfo.duration);
        }
        if (LJIIIIZZ(livePhotoData.getVideoRotation()) && pair2 != null) {
            pair2 = TuplesKt.to(pair2.getSecond(), pair2.getFirst());
        }
        String videoSource = livePhotoData.getVideoSource();
        if (pair2 == null) {
            pair2 = surfaceSize;
        }
        if (vEVideoFileInfo != null) {
            i = vEVideoFileInfo.bitrate;
            i2 = vEVideoFileInfo.fps;
            i3 = vEVideoFileInfo.codec;
        } else {
            i = -1;
            i2 = -1;
            i3 = -1;
        }
        String videoSource2 = livePhotoData.getVideoSource();
        boolean zLJII = LJII(livePhotoData);
        Creation creation = LJI().getCreation();
        if (creation != null) {
            infiniEditor = creation.getInfiniEditor();
        }
        if ((infiniEditor instanceof EditorComposerCompat) && (editorComposerCompat = (EditorComposerCompat) infiniEditor) != null && (livePhotoInitVolume = editorComposerCompat.getLivePhotoInitVolume()) != null) {
            voiceVolume = livePhotoInitVolume.floatValue();
        } else {
            voiceVolume = (float) LJI().getEditorData().getAudioData().getMusicModel().getVoiceVolume();
        }
        NLECanvasClip nLECanvasClipLIZ = C767040TwB.LIZ(new C767050TwC(videoSource, iIntValue, 0, iIntValue, pair2, surfaceSize, i, i2, i3, videoSource2, zLJII, null, null, null, null, null, null, null, voiceVolume, null, null, 0, 0, triple, iIntValue2, i4, null, null, null, 955773952));
        if (clipTransformDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipTransformDecoration);
        }
        if (clipCropDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipCropDecoration);
        }
        return nLECanvasClipLIZ;
    }

    public static NLECanvasClip LIZLLL(InfiniSingleLivePhotoHelper infiniSingleLivePhotoHelper, InfiniPackLivePhotoData livePhotoData, Pair surfaceSize, Pair pair, ClipTransformDecoration clipTransformDecoration, ClipCropDecoration clipCropDecoration, Integer num, Integer num2, boolean z, Integer num3, int i) {
        int iIntValue;
        int photoDuration;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Pair pair2 = pair;
        Triple triple = null;
        if ((i & 32) != 0) {
            num = null;
        }
        if ((i & 64) != 0) {
            num2 = null;
        }
        boolean z2 = true;
        if ((i & 128) != 0) {
            z = true;
        }
        if ((i & 256) != 0) {
            num3 = null;
        }
        infiniSingleLivePhotoHelper.getClass();
        Intrinsics.checkNotNullParameter(livePhotoData, "livePhotoData");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        if (infiniSingleLivePhotoHelper.LJIIIIZZ(livePhotoData.getImageRotation()) && pair2 != null) {
            pair2 = TuplesKt.to(pair2.getSecond(), pair2.getFirst());
        }
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = infiniSingleLivePhotoHelper.d;
        }
        if (num != null) {
            z2 = false;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z2), Integer.valueOf(iIntValue));
        if (num3 != null) {
            photoDuration = num3.intValue();
        } else if (CreationReviewerExtKt.LLJILLL(infiniSingleLivePhotoHelper.LJI())) {
            photoDuration = (int) UGCLoraLivePhotoImageDuration.INSTANCE.getConfig().getPhotoDuration();
        } else {
            photoDuration = infiniSingleLivePhotoHelper.f;
        }
        Integer numValueOf = Integer.valueOf(photoDuration);
        if (objLIZ == null) {
            objLIZ = numValueOf;
        }
        int iIntValue5 = ((Number) objLIZ).intValue();
        if (num != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = iIntValue5;
        }
        int i2 = iIntValue2 + iIntValue3;
        if (z) {
            triple = new Triple(Long.valueOf(infiniSingleLivePhotoHelper.e), Boolean.TRUE, livePhotoData.getEffectPath());
        }
        String imageSource = livePhotoData.getImageSource();
        String imageSource2 = livePhotoData.getImageSource();
        if (num3 != null) {
            iIntValue5 = num3.intValue();
            iIntValue4 = num3.intValue();
        } else {
            iIntValue4 = iIntValue5;
        }
        if (pair2 == null) {
            pair2 = surfaceSize;
        }
        NLECanvasClip nLECanvasClipLIZ = C767030TwA.LIZ(new C767060TwD(imageSource, imageSource2, 1, pair2, surfaceSize, iIntValue5, 0, iIntValue4, livePhotoData.getImageSource(), infiniSingleLivePhotoHelper.LJII(livePhotoData), livePhotoData.getImageRotation(), null, null, null, null, null, null, null, null, null, 0, 0, triple, iIntValue2, i2, null, null, null, 478148608));
        if (clipTransformDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipTransformDecoration);
        }
        if (clipCropDecoration != null) {
            nLECanvasClipLIZ.addDecoration(clipCropDecoration);
        }
        return nLECanvasClipLIZ;
    }
}
