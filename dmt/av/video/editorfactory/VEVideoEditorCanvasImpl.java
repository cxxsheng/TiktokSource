package dmt.av.video.editorfactory;

import X.C0L96;
import X.C0SRG;
import X.C3171014s;
import X.C712030Rpe;
import X.C715310Ruw;
import X.C763060Tpl;
import X.InterfaceC699930RQu;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceGIF;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentGIF;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLEStyCrop;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEAudioVolumeFilterParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoCropFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import dmt.av.video.VEPreviewParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class VEVideoEditorCanvasImpl extends VEVideoEditor {
    public volatile NLETrackSlot LJJIIZI;
    public volatile NLEStyCanvas LJJIJ;

    public VEVideoEditorCanvasImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public NLEEditor LJFF(InterfaceC714950RuM iParams) {
        Intrinsics.checkNotNullParameter(iParams, "iParams");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(iParams, nLEEditorLIZ.LJIIIZ(), this, 35));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJJIII(boolean z) {
        C715310Ruw.LIZJ(this, "", new ALambdaS848S0100000_17(this, 1414));
        if (this.LJIILJJIL == 6) {
            LJIJI().LJJIIJZLJL();
        }
        super.LJJIII(z);
    }

    public static void LJJIZ(PhotoCanvasBackground background, NLEStyCanvas nleStyCanvas) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(nleStyCanvas, "nleStyCanvas");
        int type = background.getType();
        if (type != 2) {
            if (type != 3) {
                nleStyCanvas.LJIJJ(NLECanvasType.COLOR);
                nleStyCanvas.LJIILLIIL(background.getStartColor());
            } else {
                nleStyCanvas.LJIJJ(NLECanvasType.IMAGE);
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(background.getFilePath());
                nleStyCanvas.LJIJ(nLEResourceNode);
            }
        } else {
            nleStyCanvas.LJIJJ(NLECanvasType.GRADIENT_COLOR);
            nleStyCanvas.LJIJI(background.getStartColor());
            nleStyCanvas.LJIIZILJ(background.getEndColor());
        }
        nleStyCanvas.LJIILIIL();
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) throws JSONException {
        CanvasVideoData canvasVideoData;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof VEPreviewParams) {
            VEPreviewParams vEPreviewParams = (VEPreviewParams) params;
            if (vEPreviewParams.singleImageCoverBitmapData != null) {
                vEPreviewParams.setLoadImageOptimizeByVEUserConfig(true);
            }
        }
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        if ((params instanceof VEPreviewParams) && (canvasVideoData = ((VEPreviewParams) params).canvasVideoPreviewData) != null && canvasVideoData.getExtra() != null) {
            VEEditor.setOptConfig(4194432);
        }
        C715310Ruw.LIZJ(this, "", new ALambdaS542S0200000_17(params, this, 141));
        return -1;
    }

    public static void LJJJ(CanvasVideoData canvasVideoData, NLETrackSlot nLETrackSlot, NLEStyCanvas nLEStyCanvas, VEBaseFilterParam vEBaseFilterParam) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        if (vEBaseFilterParam instanceof VEVideoTransformFilterParam) {
            VEVideoTransformFilterParam vEVideoTransformFilterParam = (VEVideoTransformFilterParam) vEBaseFilterParam;
            nLETrackSlot.LJJIJL(vEVideoTransformFilterParam.scaleFactor);
            nLETrackSlot.LJJIL(vEVideoTransformFilterParam.transX);
            nLETrackSlot.LJJIZ(vEVideoTransformFilterParam.transY);
            float f = 360;
            nLETrackSlot.LJJIJIL(f - (vEVideoTransformFilterParam.degree % f));
            int i = vEVideoTransformFilterParam.borderWidth;
            if (i > 0) {
                nLEStyCanvas.LJIILL(i);
                nLEStyCanvas.LJIILJJIL(vEVideoTransformFilterParam.borderColor);
            }
            CanvasExtra extra = canvasVideoData.getExtra();
            if (extra != null && extra.getCanvasNewStyle()) {
                NLESegmentVideoAnimation nLESegmentVideoAnimation = new NLESegmentVideoAnimation();
                nLESegmentVideoAnimation.LJ(vEVideoTransformFilterParam.animJsonParam);
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(vEVideoTransformFilterParam.animPath);
                nLEResourceNode.LJIJ(NLEResType.ANIMATION_VIDEO);
                nLESegmentVideoAnimation.LJI(nLEResourceNode);
                if (C3171014s.LIZ()) {
                    nLESegmentVideoAnimation.LJFF(86400000000000L);
                }
                NLEVideoAnimation nLEVideoAnimation = new NLEVideoAnimation();
                nLEVideoAnimation.LJJJJ(nLESegmentVideoAnimation);
                nLETrackSlot.LJJJJI(nLEVideoAnimation);
                return;
            }
            return;
        }
        if (vEBaseFilterParam instanceof VEVideoCropFilterParam) {
            NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast2 == null) {
                return;
            }
            NLEStyCrop nLEStyCrop = new NLEStyCrop();
            VEVideoCropFilterParam vEVideoCropFilterParam = (VEVideoCropFilterParam) vEBaseFilterParam;
            Pair leftUp = TuplesKt.to(Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[0]), Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[1]));
            Pair rightUp = TuplesKt.to(Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[2]), Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[3]));
            Pair leftLow = TuplesKt.to(Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[4]), Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[5]));
            Pair rightLow = TuplesKt.to(Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[6]), Float.valueOf(vEVideoCropFilterParam.cropNodesCoord[7]));
            Intrinsics.checkNotNullParameter(leftUp, "leftUp");
            Intrinsics.checkNotNullParameter(rightUp, "rightUp");
            Intrinsics.checkNotNullParameter(leftLow, "leftLow");
            Intrinsics.checkNotNullParameter(rightLow, "rightLow");
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEStyCrop -> crop: \n");
            sb.append(leftUp);
            sb.append("---");
            sb.append(rightUp);
            sb.append('\n');
            sb.append(leftLow);
            sb.append("---");
            sb.append(rightLow);
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
            nLEStyCrop.LJIIJ(((Number) leftUp.getFirst()).floatValue());
            nLEStyCrop.LJIILJJIL(((Number) leftUp.getSecond()).floatValue());
            nLEStyCrop.LJIIL(((Number) rightUp.getFirst()).floatValue());
            nLEStyCrop.LJIILLIIL(((Number) rightUp.getSecond()).floatValue());
            nLEStyCrop.LJIIIZ(((Number) leftLow.getFirst()).floatValue());
            nLEStyCrop.LJIILIIL(((Number) leftLow.getSecond()).floatValue());
            nLEStyCrop.LJIIJJI(((Number) rightLow.getFirst()).floatValue());
            nLEStyCrop.LJIILL(((Number) rightLow.getSecond()).floatValue());
            nLESegmentVideoDynamicCast2.setCrop(nLEStyCrop);
            return;
        }
        if (!(vEBaseFilterParam instanceof VEAudioVolumeFilterParam) || (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) == null) {
            return;
        }
        nLESegmentVideoDynamicCast.setEnableAudio(true);
        nLESegmentVideoDynamicCast.setVolume(((VEAudioVolumeFilterParam) vEBaseFilterParam).volume);
    }

    public final void LJJIL(NLEModel nLEModel, CanvasVideoData canvasVideoData, VEPreviewParams vEPreviewParams, int i) {
        boolean z;
        int[] intArray;
        int[] intArray2;
        boolean z2;
        float[] fArr;
        boolean z3;
        NLEResType nLEResType;
        long j;
        long j2;
        float f;
        int size;
        long j3;
        long j4;
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        long width;
        long height;
        CanvasFilterParam canvasFilterParam2;
        List<CanvasSegment> sourceInfo = canvasVideoData.getSourceInfo();
        boolean z4 = true;
        if (sourceInfo != null && !sourceInfo.isEmpty()) {
            NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
            C712030Rpe.LJJIIJ(nLEStyCanvas, true);
            PhotoCanvasBackground background = canvasVideoData.getBackground();
            if (background == null) {
                PhotoCanvasBackground.Companion.getClass();
                background = C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK);
            }
            LJJIZ(background, nLEStyCanvas);
            int size2 = sourceInfo.size();
            CanvasExtra extra = canvasVideoData.getExtra();
            if (extra != null && extra.getFromRecordType() == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceInfo, 10));
                Iterator<T> it = sourceInfo.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) ((CanvasSegment) it.next()).getTimeIn()));
                }
                intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            } else {
                intArray = vEPreviewParams.mVTrimIn;
                if (intArray == null) {
                    intArray = new int[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        intArray[i2] = 0;
                    }
                } else {
                    Intrinsics.checkNotNull(intArray);
                }
            }
            CanvasExtra extra2 = canvasVideoData.getExtra();
            if (extra2 != null && extra2.getFromRecordType() == 3) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceInfo, 10));
                Iterator<T> it2 = sourceInfo.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf((int) ((CanvasSegment) it2.next()).getTimeOut()));
                }
                intArray2 = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
            } else {
                intArray2 = vEPreviewParams.mVTrimOut;
                if (intArray2 == null) {
                    intArray2 = new int[size2];
                    for (int i3 = 0; i3 < size2; i3++) {
                        intArray2[i3] = 0;
                    }
                } else {
                    Intrinsics.checkNotNull(intArray2);
                }
            }
            CanvasExtra extra3 = canvasVideoData.getExtra();
            if (extra3 != null && extra3.getFromRecordType() == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && (fArr = vEPreviewParams.mSpeedArray) != null) {
                Intrinsics.checkNotNull(fArr);
            } else {
                fArr = new float[size2];
                for (int i4 = 0; i4 < size2; i4++) {
                    fArr[i4] = 1.0f;
                }
            }
            NLETrack nLETrack = new NLETrack();
            if (i == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            nLETrack.LJLIL(z3);
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            C712030Rpe.LJJIII(nLETrackSlot);
            nLETrackSlot.LJJIIJ(i);
            CanvasExtra extra4 = canvasVideoData.getExtra();
            if (extra4 == null || extra4.getFromRecordType() != 3) {
                z4 = false;
            }
            if (z4) {
                NLESegmentGIF nLESegmentGIF = new NLESegmentGIF();
                NLEResourceGIF nLEResourceGIF = new NLEResourceGIF();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceInfo, 10));
                Iterator<T> it3 = sourceInfo.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((CanvasSegment) it3.next()).getSourcePath());
                }
                nLEResourceGIF.LJJ(new ArrayList<>(arrayList3));
                nLEResourceGIF.LJIJ(NLEResType.IMAGE_RAW);
                CanvasExtra extra5 = canvasVideoData.getExtra();
                if (extra5 != null) {
                    width = extra5.getWidth();
                } else {
                    width = 720;
                }
                nLEResourceGIF.LJIJI(width);
                CanvasExtra extra6 = canvasVideoData.getExtra();
                if (extra6 != null) {
                    height = extra6.getHeight();
                } else {
                    height = 1280;
                }
                nLEResourceGIF.LJIILIIL(height);
                nLESegmentGIF.LIZ(nLEResourceGIF);
                nLETrackSlot.LJLIIL(nLESegmentGIF);
                List<CanvasFilterParam> transformInfo2 = canvasVideoData.getTransformInfo();
                if (transformInfo2 != null && (canvasFilterParam2 = transformInfo2.get(0)) != null) {
                    Iterator it4 = ((ArrayList) C763060Tpl.LIZ(canvasFilterParam2)).iterator();
                    while (it4.hasNext()) {
                        LJJJ(canvasVideoData, nLETrackSlot, nLEStyCanvas, (VEBaseFilterParam) it4.next());
                    }
                }
                nLETrackSlot.LJJIJLIJ(0L);
                nLETrackSlot.LJJIII(intArray2[0] * 1000 * intArray2.length);
            } else {
                this.LJJIIZI = nLETrackSlot;
                this.LJJIJ = nLEStyCanvas;
                int i5 = 0;
                for (Object obj : sourceInfo) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    CanvasSegment canvasSegment = (CanvasSegment) obj;
                    NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                    NLEResourceAV nLEResourceAV = new NLEResourceAV();
                    nLEResourceAV.LJIILJJIL(canvasSegment.getSourcePath());
                    if (FileUtils.LJIILJJIL(canvasSegment.getSourcePath())) {
                        nLEResType = NLEResType.IMAGE;
                    } else {
                        nLEResType = NLEResType.VIDEO;
                    }
                    nLEResourceAV.LJIJ(nLEResType);
                    nLESegmentVideo.setAVFile(nLEResourceAV);
                    if (i5 < intArray.length) {
                        j = intArray[i5] * 1000;
                    } else {
                        j = 0;
                    }
                    nLESegmentVideo.setTimeClipStart(j);
                    if (i5 < intArray2.length) {
                        j2 = intArray2[i5] * 1000;
                    } else {
                        j2 = -1;
                    }
                    nLESegmentVideo.setTimeClipEnd(j2);
                    if (i5 < fArr.length) {
                        f = fArr[i5];
                    } else {
                        f = 1.0f;
                    }
                    nLESegmentVideo.setAbsSpeed(f);
                    nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
                    nLETrackSlot.LJLIIL(nLESegmentVideo);
                    List<CanvasFilterParam> transformInfo3 = canvasVideoData.getTransformInfo();
                    if (transformInfo3 != null) {
                        size = transformInfo3.size();
                    } else {
                        size = 0;
                    }
                    if (i5 < size && (transformInfo = canvasVideoData.getTransformInfo()) != null && (canvasFilterParam = transformInfo.get(i5)) != null) {
                        Iterator it5 = ((ArrayList) C763060Tpl.LIZ(canvasFilterParam)).iterator();
                        while (it5.hasNext()) {
                            LJJJ(canvasVideoData, nLETrackSlot, nLEStyCanvas, (VEBaseFilterParam) it5.next());
                        }
                    }
                    if (i5 < intArray.length) {
                        j3 = intArray[i5] * 1000;
                    } else {
                        j3 = 0;
                    }
                    nLETrackSlot.LJJIJLIJ(j3);
                    if (i5 < intArray2.length) {
                        j4 = intArray2[i5] * 1000;
                    } else {
                        j4 = -1;
                    }
                    nLETrackSlot.LJJIII(j4);
                    i5 = i6;
                }
            }
            nLETrack.LJJJJ(nLETrackSlot);
            nLEModel.LJJJI(nLETrack);
        }
    }
}
