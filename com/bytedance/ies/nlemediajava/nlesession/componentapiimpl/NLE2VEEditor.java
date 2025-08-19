package com.bytedance.ies.nlemediajava.nlesession.componentapiimpl;

import X.C0IV0;
import X.C1095370eVA;
import X.C1095860eVx;
import X.C1095870eVy;
import X.C1095890eW0;
import X.C1095900eW1;
import X.C1095910eW2;
import X.C1095950eW6;
import X.C1095970eW8;
import X.C1095980eW9;
import X.C1095990eWA;
import X.C1096010eWC;
import X.C1096030eWE;
import X.C1096040eWF;
import X.C1096650eXE;
import X.C1098040eZT;
import X.C1765120vvP;
import X.C1IBB;
import X.C711920RpT;
import X.C724860SOr;
import X.InterfaceC1756010vgi;
import Y.AComparatorS78S0000000_25;
import android.view.SurfaceView;
import androidx.collection.RenamedSimpleArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEChromaChannel;
import com.bytedance.ies.nle.editor_jni.NLEClassType;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEHSLColorType;
import com.bytedance.ies.nle.editor_jni.NLEMask;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEResTag;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentChromaChannel;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentHDRFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentHSLFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLESegmentMask;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.ies.nle.editor_jni.NLEStyCrop;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLEVideoEffect;
import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.ies.nlemediajava.Scene;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEAudioEffectBean;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEMVParams;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEUserConfig;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.clipparam.VEClipParam;
import com.ss.android.vesdk.clipparam.VEClipSourceParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.filterparam.HslParam;
import com.ss.android.vesdk.filterparam.VEAmazingFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioEffectFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioFadeFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioVolumeFilterParam;
import com.ss.android.vesdk.filterparam.VECanvasFilterParam;
import com.ss.android.vesdk.filterparam.VEColorHslFilterParam;
import com.ss.android.vesdk.filterparam.VEComposerFilterParam;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.filterparam.VELensHdrFilterParam;
import com.ss.android.vesdk.filterparam.VERepeatFilterParam;
import com.ss.android.vesdk.filterparam.VESlowMotionFilterParam;
import com.ss.android.vesdk.filterparam.VETransitionFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoCropFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoLensOneKeyHdrParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NLE2VEEditor {
    public final SurfaceView LIZ;
    public final VEUserConfig LIZIZ;
    public final Lazy LIZJ;
    public VEEditor LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public Scene LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public NLEModel LJIIJ;
    public RenderMode LJIIJJI;
    public final Lazy LJIIL;
    public String LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public NLEModel LJIJJLI;
    public C1096010eWC LJIL;

    public enum RenderMode {
        RENDER_MODE_NULL,
        RENDER_MODE_REFRESH,
        RENDER_MODE_PREPARE
    }

    public final void LJJIJLIJ(VEEditor vEEditor, NLEModel nLEModel) throws Exception {
        Scene scene;
        String strLJ;
        String strLJ2;
        String string;
        int iIntValue;
        int i;
        String strLJ3;
        int iIntValue2;
        int i2;
        String strLJ4;
        String string2;
        NLESegmentMask nLESegmentMaskLIZ;
        String strLJ5;
        String strLJ6;
        NLETrackType nLETrackTypeLJJLJ;
        NLETrackMV nLETrackMVLJLJJLL;
        String strLJ7;
        ArrayList<NLETrack> modelTracks = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(modelTracks, "modelTracks");
        Iterator<NLETrack> it = modelTracks.iterator();
        while (true) {
            long j = 0;
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            NLETrack next = it.next();
            if (next.getEnable() && next.LJJLJ() == NLETrackType.VIDEO) {
                if (next.LJJLIIIJ()) {
                    int size = next.LJJLIIIJLLLLLLLZ().size();
                    int[] iArr = new int[size];
                    VEClipTimelineParam[] vEClipTimelineParamArr = new VEClipTimelineParam[size];
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ = next.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "track.sortedSlots");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                    int i4 = 0;
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NLETrackSlot nLETrackSlot = next2;
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            int iLIZ = C724860SOr.LIZ(nLESegmentVideoDynamicCast.getTimeClipStart() < j ? nLETrackSlot.LJIIJJI() : nLESegmentVideoDynamicCast.getTimeClipStart());
                            int iLIZ2 = C724860SOr.LIZ(nLESegmentVideoDynamicCast.getTimeClipEnd() <= j ? nLETrackSlot.LIZIZ() : nLESegmentVideoDynamicCast.getTimeClipEnd());
                            double absSpeed = nLESegmentVideoDynamicCast.getAbsSpeed();
                            VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
                            vEClipTimelineParam.trimIn = iLIZ;
                            vEClipTimelineParam.trimOut = iLIZ2;
                            if (Intrinsics.areEqual(next.getExtra("business"), "cutsame") && absSpeed != 1.0d) {
                                vEClipTimelineParam.speed = absSpeed;
                            } else {
                                ArrayList<NLEPoint> curveSpeedPoints = nLESegmentVideoDynamicCast.getCurveSpeedPoints();
                                Intrinsics.checkNotNullExpressionValue(curveSpeedPoints, "curveSpeedPoints");
                                if (!curveSpeedPoints.isEmpty()) {
                                    float[] fArr = new float[nLESegmentVideoDynamicCast.getCurveSpeedPoints().size()];
                                    float[] fArr2 = new float[nLESegmentVideoDynamicCast.getCurveSpeedPoints().size()];
                                    ArrayList<NLEPoint> curveSpeedPoints2 = nLESegmentVideoDynamicCast.getCurveSpeedPoints();
                                    Intrinsics.checkNotNullExpressionValue(curveSpeedPoints2, "curveSpeedPoints");
                                    Iterator<NLEPoint> it3 = curveSpeedPoints2.iterator();
                                    int i6 = 0;
                                    while (it3.hasNext()) {
                                        NLEPoint next3 = it3.next();
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        NLEPoint nLEPoint = next3;
                                        fArr[i6] = nLEPoint.LIZIZ();
                                        fArr2[i6] = nLEPoint.LIZJ();
                                        i6 = i7;
                                    }
                                    vEClipTimelineParam.speed = absSpeed;
                                    vEClipTimelineParam.curveSpeedPointX = fArr;
                                    vEClipTimelineParam.curveSpeedPointY = fArr2;
                                } else {
                                    ArrayList<NLEPoint> seqCurveSpeedPoints = nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints();
                                    Intrinsics.checkNotNullExpressionValue(seqCurveSpeedPoints, "seqCurveSpeedPoints");
                                    if (!seqCurveSpeedPoints.isEmpty()) {
                                        float[] fArr3 = new float[nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints().size()];
                                        float[] fArr4 = new float[nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints().size()];
                                        ArrayList<NLEPoint> seqCurveSpeedPoints2 = nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints();
                                        Intrinsics.checkNotNullExpressionValue(seqCurveSpeedPoints2, "seqCurveSpeedPoints");
                                        Iterator<NLEPoint> it4 = seqCurveSpeedPoints2.iterator();
                                        int i8 = 0;
                                        while (it4.hasNext()) {
                                            NLEPoint next4 = it4.next();
                                            int i9 = i8 + 1;
                                            if (i8 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            NLEPoint nLEPoint2 = next4;
                                            fArr3[i8] = nLEPoint2.LIZIZ();
                                            fArr4[i8] = nLEPoint2.LIZJ();
                                            i8 = i9;
                                        }
                                        vEClipTimelineParam.speed = absSpeed * nLESegmentVideoDynamicCast.getCurveAveSpeed();
                                        vEClipTimelineParam.curveSpeedPointX = fArr3;
                                        vEClipTimelineParam.curveSpeedPointY = fArr4;
                                    } else {
                                        vEClipTimelineParam.speed = absSpeed;
                                    }
                                }
                            }
                            iArr[i4] = i4;
                            vEClipTimelineParamArr[i4] = vEClipTimelineParam;
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                            String uuid = next.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid, "track.uuid");
                            defaultNLEIdVEIndexMapperLJJI.LJJI(0, uuid);
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                            String uuid2 = nLETrackSlot.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                            defaultNLEIdVEIndexMapperLJJI2.LJJI(0, uuid2);
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                            String uuid3 = nLETrackSlot.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                            defaultNLEIdVEIndexMapperLJJI3.getClass();
                            defaultNLEIdVEIndexMapperLJJI3.LJIIL().add(uuid3);
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
                            String uuid4 = nLETrackSlot.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
                            Integer numLJIILLIIL = defaultNLEIdVEIndexMapperLJJI4.LJIILLIIL(uuid4);
                            int iIntValue3 = numLJIILLIIL == null ? 0 : numLJIILLIIL.intValue();
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
                            String uuid5 = nLETrackSlot.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
                            Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI5.LJIIJJI(uuid5);
                            vEEditor.setClipReservePitch(0, iIntValue3, numLJIIJJI == null ? 0 : numLJIIJJI.intValue(), nLESegmentVideoDynamicCast.getKeepTone());
                        } else {
                            C1098040eZT.LJFF("NLEMediaJ", "[NLESegmentVideo] illegal in main video track");
                        }
                        i3 = 0;
                        i4 = i5;
                        j = 0;
                    }
                    int iUpdateClipsTimelineParam = vEEditor.updateClipsTimelineParam(i3, iArr, vEClipTimelineParamArr);
                    TransmitHandler transmitHandler = C1098040eZT.a;
                    C1098040eZT.LIZIZ(iUpdateClipsTimelineParam, "NLEMediaJ", Intrinsics.stringPlus("rebuildTrackVideo: updateClipsTimelineParam: ", vEClipTimelineParamArr));
                } else {
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = next.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "track.sortedSlots");
                    Iterator<NLETrackSlot> it5 = arrayListLJJLIIJ2.iterator();
                    while (it5.hasNext()) {
                        NLETrackSlot next5 = it5.next();
                        NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) next5.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast2 != null) {
                            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentVideoDynamicCast2);
                            Intrinsics.checkNotNullExpressionValue(nLESegmentAudioDynamicCast, "dynamicCast(this)");
                            int iAddExternalVideoTrack = vEEditor.addExternalVideoTrack(LJJIFFI(nLESegmentAudioDynamicCast), C724860SOr.LIZ(nLESegmentVideoDynamicCast2.getTimeClipStart()), C724860SOr.LIZ(nLESegmentVideoDynamicCast2.getTimeClipEnd()), C724860SOr.LIZ(next5.LJIIJJI()), C724860SOr.LIZ(next5.LIZLLL()), next5.LIZJ());
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
                            String uuid6 = next5.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
                            defaultNLEIdVEIndexMapperLJJI6.LJJI(Integer.valueOf(iAddExternalVideoTrack), uuid6);
                            TransmitHandler transmitHandler2 = C1098040eZT.a;
                            C1098040eZT.LIZIZ(iAddExternalVideoTrack, "NLEMediaJ", Intrinsics.stringPlus("rebuildExternalVideoTrack, TrackIndex: ", Integer.valueOf(iAddExternalVideoTrack)));
                        } else {
                            C1098040eZT.LJFF("NLEMediaJ", "[NLESegmentVideo] illegal in external video track");
                        }
                    }
                }
            }
        }
        Iterator<NLETrack> it6 = modelTracks.iterator();
        while (true) {
            String str = "";
            if (!it6.hasNext()) {
                break;
            }
            NLETrack next6 = it6.next();
            if (next6.getEnable() && (nLETrackTypeLJJLJ = next6.LJJLJ()) != null) {
                int i10 = C1095950eW6.LIZ[nLETrackTypeLJJLJ.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2 && (nLETrackMVLJLJJLL = NLETrackMV.LJLJJLL(next6)) != null) {
                        NLEResourceNode nLEResourceNodeLJLJL = nLETrackMVLJLJJLL.LJLJL();
                        if (nLEResourceNodeLJLJL != null && (strLJ7 = nLEResourceNodeLJLJL.LJ()) != null) {
                            str = strLJ7;
                        }
                        this.LJIILIIL = str;
                    }
                } else if (!C711920RpT.LIZ(next6)) {
                    LJJIJL(vEEditor, next6);
                } else {
                    ArrayList<NLETrackSlot> audioTrackSortedSlots = next6.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(audioTrackSortedSlots, "audioTrackSortedSlots");
                    Iterator<NLETrackSlot> it7 = audioTrackSortedSlots.iterator();
                    while (it7.hasNext()) {
                        NLETrackSlot next7 = it7.next();
                        if (NLESegmentAudio.dynamicCast((NLENode) next7.LJJLIIIJILLIZJL()) != null) {
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI7 = LJJI();
                            String uuid7 = next7.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid7, "slot.uuid");
                            defaultNLEIdVEIndexMapperLJJI7.LJIJI(0, uuid7);
                        } else {
                            C1098040eZT.LJFF("NLEMediaJ", "[NLESegmentAudio] illegal in karaoke audio track");
                        }
                    }
                }
            }
        }
        Iterator<NLETrack> it8 = modelTracks.iterator();
        while (it8.hasNext()) {
            NLETrack next8 = it8.next();
            if (next8.LJJLJ() == NLETrackType.VIDEO) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = next8.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "track.sortedSlots");
                Iterator<NLETrackSlot> it9 = arrayListLJJLIIJ3.iterator();
                while (it9.hasNext()) {
                    NLETrackSlot it10 = it9.next();
                    Intrinsics.checkNotNullExpressionValue(it10, "it");
                    NLESegmentTransition nLESegmentTransitionLJJJLL = it10.LJJJLL();
                    if (nLESegmentTransitionLJJJLL != null) {
                        VETransitionFilterParam vETransitionFilterParam = new VETransitionFilterParam();
                        NLEResourceNode nLEResourceNodeLIZIZ = nLESegmentTransitionLJJJLL.LIZIZ();
                        if (nLEResourceNodeLIZIZ == null || (strLJ6 = nLEResourceNodeLIZIZ.LJ()) == null) {
                            strLJ6 = "";
                        }
                        vETransitionFilterParam.transName = strLJ6;
                        vETransitionFilterParam.tranDuration = C724860SOr.LIZ(nLESegmentTransitionLJJJLL.LIZLLL());
                        vETransitionFilterParam.tranType = nLESegmentTransitionLJJJLL.LIZJ() ? VETransitionFilterParam.TransitionType.TransitionType_VARIABLE_TIME.ordinal() : VETransitionFilterParam.TransitionType.TransitionType_SINGLE.ordinal();
                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI8 = LJJI();
                        String uuid8 = it10.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid8, "slot.uuid");
                        Integer numLJIIJJI2 = defaultNLEIdVEIndexMapperLJJI8.LJIIJJI(uuid8);
                        int iChangeTransitionAt = vEEditor.changeTransitionAt(numLJIIJJI2 == null ? 0 : numLJIIJJI2.intValue(), vETransitionFilterParam);
                        if (iChangeTransitionAt != 0) {
                            TransmitHandler transmitHandler3 = C1098040eZT.a;
                            C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("rebuildSlotTransition VETransitionFilterParam error from ve : ", Integer.valueOf(iChangeTransitionAt)));
                        }
                    }
                }
            }
        }
        int iPrepare = vEEditor.prepare();
        TransmitHandler transmitHandler4 = C1098040eZT.a;
        C1098040eZT.LIZIZ(iPrepare, "NLEMediaJ", Intrinsics.stringPlus("rebuildTrack: prepare ", Integer.valueOf(iPrepare)));
        for (NLETrack track : CollectionsKt___CollectionsKt.sortedWith(modelTracks, new AComparatorS78S0000000_25(25))) {
            Intrinsics.checkNotNullExpressionValue(track, "track");
            ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = track.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ4, "track.sortedSlots");
            Iterator<NLETrackSlot> it11 = arrayListLJJLIIJ4.iterator();
            while (it11.hasNext()) {
                NLETrackSlot next9 = it11.next();
                NLESegment nLESegmentLJJLIIIJILLIZJL = next9.LJJLIIIJILLIZJL();
                NLESegmentVideo nLESegmentVideoDynamicCast3 = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
                if (nLESegmentVideoDynamicCast3 == null) {
                    NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
                    if (nLESegmentAudioDynamicCast2 == null) {
                        if (NLESegmentSticker.LIZ(nLESegmentLJJLIIIJILLIZJL) == null) {
                            NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(nLESegmentLJJLIIIJILLIZJL);
                            if (nLESegmentTextTemplateLIZJ == null) {
                                NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLESegmentLJJLIIIJILLIZJL);
                                if (nLESegmentEffectLIZLLL == null) {
                                    if (NLESegmentComposerFilter.LJIILL(nLESegmentLJJLIIIJILLIZJL) != null) {
                                        continue;
                                    } else {
                                        NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL = NLESegmentHDRFilter.LJIILIIL(nLESegmentLJJLIIIJILLIZJL);
                                        if (nLESegmentHDRFilterLJIILIIL == null) {
                                            NLESegmentHSLFilter nLESegmentHSLFilterLJIILIIL = NLESegmentHSLFilter.LJIILIIL(nLESegmentLJJLIIIJILLIZJL);
                                            if (nLESegmentHSLFilterLJIILIIL == null) {
                                                NLESegmentFilter nLESegmentFilterLIZ = NLESegmentFilter.LIZ(nLESegmentLJJLIIIJILLIZJL);
                                                if (nLESegmentFilterLIZ == null) {
                                                    NLESegmentTimeEffect nLESegmentTimeEffectLIZ = NLESegmentTimeEffect.LIZ(nLESegmentLJJLIIIJILLIZJL);
                                                    if (nLESegmentTimeEffectLIZ == null) {
                                                        if (NLESegmentMV.LIZ(nLESegmentLJJLIIIJILLIZJL) == null && (nLESegmentMaskLIZ = NLESegmentMask.LIZ(next9.LJJLIIIJILLIZJL())) != null && (strLJ5 = nLESegmentMaskLIZ.LIZLLL().LJ()) != null) {
                                                            String strLJIIIZ = nLESegmentMaskLIZ.LJIIIZ(next9);
                                                            VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                                                            vEAmazingFilterParam.order = next9.LJIILJJIL();
                                                            vEAmazingFilterParam.path = strLJ5;
                                                            vEAmazingFilterParam.param = strLJIIIZ;
                                                            vEAmazingFilterParam.amazingEngineType = 2;
                                                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI9 = LJJI();
                                                            String uuid9 = next9.getUUID();
                                                            Intrinsics.checkNotNullExpressionValue(uuid9, "slot.uuid");
                                                            Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI9.LJIIIZ(uuid9);
                                                            if (numLJIIIZ == null) {
                                                                numLJIIIZ = Integer.valueOf(vEEditor.addTrackFilter(0, 0, vEAmazingFilterParam, C724860SOr.LIZ(next9.LJIIJJI()), C724860SOr.LIZ(next9.LIZIZ())));
                                                                if (numLJIIIZ.intValue() < 0) {
                                                                    String strStringPlus = Intrinsics.stringPlus("addOrUpdateGlobalMask addTrackFilter VEResult: ", numLJIIIZ);
                                                                    strStringPlus.toString();
                                                                    throw new IllegalStateException(strStringPlus);
                                                                }
                                                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI10 = LJJI();
                                                                String uuid10 = next9.getUUID();
                                                                Intrinsics.checkNotNullExpressionValue(uuid10, "slot.uuid");
                                                                defaultNLEIdVEIndexMapperLJJI10.LJIJJ(numLJIIIZ, uuid10);
                                                            }
                                                            int iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(numLJIIIZ.intValue(), vEAmazingFilterParam);
                                                            if (iUpdateTrackFilterParam != 0) {
                                                                String strStringPlus2 = Intrinsics.stringPlus("addOrUpdateGlobalMask updateTrackFilterParam error : ", Integer.valueOf(iUpdateTrackFilterParam));
                                                                strStringPlus2.toString();
                                                                throw new IllegalStateException(strStringPlus2);
                                                            }
                                                        }
                                                    } else {
                                                        LJIILJJIL(vEEditor, next9, nLESegmentTimeEffectLIZ);
                                                    }
                                                } else {
                                                    LIZ(vEEditor, next9, nLESegmentFilterLIZ);
                                                }
                                            } else {
                                                LIZJ(vEEditor, next9, nLESegmentHSLFilterLJIILIIL);
                                            }
                                        } else {
                                            LIZIZ(vEEditor, next9, nLESegmentHDRFilterLJIILIIL);
                                        }
                                    }
                                } else {
                                    LJIIIIZZ(vEEditor, next9, nLESegmentEffectLIZLLL);
                                }
                            } else {
                                LJIIIZ(vEEditor, next9, nLESegmentTextTemplateLIZJ);
                            }
                        } else {
                            LJJII().LIZ(track, next9, null);
                        }
                    } else {
                        LJFF(vEEditor, next9, nLESegmentAudioDynamicCast2, null, null);
                        LJ(vEEditor, next9, nLESegmentAudioDynamicCast2);
                        LIZLLL(vEEditor, next9, nLESegmentAudioDynamicCast2);
                        ArrayList<NLEFilter> arrayListLJJJLZIJ = next9.LJJJLZIJ();
                        if (arrayListLJJJLZIJ != null) {
                            Iterator<NLEFilter> it12 = arrayListLJJJLZIJ.iterator();
                            while (it12.hasNext()) {
                                NLEFilter it13 = it12.next();
                                Intrinsics.checkNotNullExpressionValue(it13, "it");
                                LJII(vEEditor, next9, it13);
                            }
                        }
                    }
                } else {
                    LJIILIIL(vEEditor, track, next9, nLESegmentVideoDynamicCast3);
                    LJIIL(vEEditor, next9, nLESegmentVideoDynamicCast3);
                    if (track.LJJLIIIJ()) {
                        LJIIJJI(vEEditor, next9, nLESegmentVideoDynamicCast3);
                    }
                    LJFF(vEEditor, next9, nLESegmentVideoDynamicCast3, null, null);
                    LJ(vEEditor, next9, nLESegmentVideoDynamicCast3);
                    ArrayList<NLEFilter> arrayListLJJJLZIJ2 = next9.LJJJLZIJ();
                    if (arrayListLJJJLZIJ2 != null) {
                        Iterator<NLEFilter> it14 = arrayListLJJJLZIJ2.iterator();
                        while (it14.hasNext()) {
                            NLEFilter it15 = it14.next();
                            Intrinsics.checkNotNullExpressionValue(it15, "it");
                            LJII(vEEditor, next9, it15);
                        }
                    }
                    LJIIJ(vEEditor, next9, null);
                }
            }
            if (track.LJJLJ() == NLETrackType.VIDEO) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ5 = track.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ5, "track.sortedSlots");
                Iterator<NLETrackSlot> it16 = arrayListLJJLIIJ5.iterator();
                while (it16.hasNext()) {
                    NLETrackSlot it17 = it16.next();
                    Intrinsics.checkNotNullExpressionValue(it17, "it");
                    ArrayList<NLEVideoEffect> arrayListLJJLJ = it17.LJJLJ();
                    if (arrayListLJJLJ != null) {
                        Iterator<NLEVideoEffect> it18 = arrayListLJJLJ.iterator();
                        while (it18.hasNext()) {
                            NLEVideoEffect it19 = it18.next();
                            Intrinsics.checkNotNullExpressionValue(it19, "it");
                            String strLJ8 = it19.LJJJI().LJIIIIZZ().LJ();
                            if (strLJ8 != null && strLJ8.length() != 0) {
                                ArrayList<NLEStringFloatPair> arrayListLJ = it19.LJJJI().LJ();
                                if (arrayListLJ == null || arrayListLJ.isEmpty()) {
                                    string2 = "{\"intensity\":1.0}";
                                } else {
                                    JsonObject jsonObject = new JsonObject();
                                    ArrayList<NLEStringFloatPair> arrayListLJ2 = it19.LJJJI().LJ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJ2, "videoEffect.segment.adjustParamss");
                                    Iterator<NLEStringFloatPair> it20 = arrayListLJ2.iterator();
                                    while (it20.hasNext()) {
                                        NLEStringFloatPair next10 = it20.next();
                                        jsonObject.addProperty(next10.LIZJ(), Float.valueOf(next10.LIZLLL()));
                                    }
                                    string2 = jsonObject.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "{\n            val jsonOb…ject.toString()\n        }");
                                }
                                VEAmazingFilterParam vEAmazingFilterParam2 = new VEAmazingFilterParam();
                                vEAmazingFilterParam2.path = strLJ8;
                                vEAmazingFilterParam2.param = string2;
                                vEAmazingFilterParam2.amazingEngineType = it19.LJJJI().LJFF() == 2 ? 2 : 0;
                                vEAmazingFilterParam2.order = it19.LJIILJJIL();
                                vEAmazingFilterParam2.filterDurationType = 0;
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI11 = LJJI();
                                String uuid11 = it17.getUUID();
                                Intrinsics.checkNotNullExpressionValue(uuid11, "slot.uuid");
                                String strLJII = it19.LJJJI().LJII();
                                Intrinsics.checkNotNullExpressionValue(strLJII, "videoEffect.segment.effectName");
                                if (defaultNLEIdVEIndexMapperLJJI11.LJIILIIL(uuid11, vEAmazingFilterParam2, strLJII) == null) {
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI12 = LJJI();
                                    String uuid12 = it17.getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid12, "slot.uuid");
                                    String strLJII2 = it19.LJJJI().LJII();
                                    Intrinsics.checkNotNullExpressionValue(strLJII2, "videoEffect.segment.effectName");
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI13 = LJJI();
                                    String uuid13 = it17.getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid13, "slot.uuid");
                                    Integer numLJIILLIIL2 = defaultNLEIdVEIndexMapperLJJI13.LJIILLIIL(uuid13);
                                    defaultNLEIdVEIndexMapperLJJI12.LJIL(uuid12, vEAmazingFilterParam2, strLJII2, Integer.valueOf(vEEditor.addTrackFilter(0, numLJIILLIIL2 == null ? 0 : numLJIILLIIL2.intValue(), vEAmazingFilterParam2, C724860SOr.LIZ(it19.LJIIJJI()), C724860SOr.LIZ(it19.LIZIZ()))));
                                }
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI14 = LJJI();
                                String uuid14 = it17.getUUID();
                                Intrinsics.checkNotNullExpressionValue(uuid14, "slot.uuid");
                                String strLJII3 = it19.LJJJI().LJII();
                                Intrinsics.checkNotNullExpressionValue(strLJII3, "videoEffect.segment.effectName");
                                Integer numLJIILIIL = defaultNLEIdVEIndexMapperLJJI14.LJIILIIL(uuid14, vEAmazingFilterParam2, strLJII3);
                                int iUpdateTrackFilterParam2 = vEEditor.updateTrackFilterParam(numLJIILIIL == null ? 0 : numLJIILIIL.intValue(), vEAmazingFilterParam2);
                                TransmitHandler transmitHandler5 = C1098040eZT.a;
                                C1098040eZT.LIZIZ(iUpdateTrackFilterParam2, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotPartlyEffect, Path: ", strLJ8));
                                if (iUpdateTrackFilterParam2 != 0) {
                                    C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotEffect VEAmazingFilterParam error from ve : ", Integer.valueOf(iUpdateTrackFilterParam2)));
                                }
                            }
                        }
                    }
                    C1095980eW9 c1095980eW9 = (C1095980eW9) this.LJIIZILJ.getValue();
                    c1095980eW9.getClass();
                    ArrayList<NLEMask> arrayListLJJLIIIJJI = it17.LJJLIIIJJI();
                    if (arrayListLJJLIIIJJI != null) {
                        Iterator<NLEMask> it21 = arrayListLJJLIIIJJI.iterator();
                        while (it21.hasNext()) {
                            NLEMask next11 = it21.next();
                            NLESegmentMask nLESegmentMaskLIZ2 = NLESegmentMask.LIZ(next11.LJJJI());
                            if (nLESegmentMaskLIZ2 != null && (strLJ4 = nLESegmentMaskLIZ2.LIZLLL().LJ()) != null) {
                                String strLJIIIZ2 = nLESegmentMaskLIZ2.LJIIIZ(it17);
                                String slotId = it17.getUUID();
                                TransmitHandler transmitHandler6 = C1098040eZT.a;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("rebuildSlotMask resourceFile: ");
                                sb.append(strLJ4);
                                sb.append(" param: ");
                                sb.append((Object) strLJIIIZ2);
                                C1098040eZT.LIZJ("NLEMediaJ", StringBuilderCache.release(sb));
                                VEAmazingFilterParam vEAmazingFilterParam3 = new VEAmazingFilterParam();
                                vEAmazingFilterParam3.order = next11.LJIILJJIL();
                                vEAmazingFilterParam3.path = strLJ4;
                                vEAmazingFilterParam3.param = strLJIIIZ2;
                                vEAmazingFilterParam3.filterDurationType = 1;
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = c1095980eW9.LIZ;
                                Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
                                if (defaultNLEIdVEIndexMapper.LJIILIIL(slotId, vEAmazingFilterParam3, "mask_filter") == null) {
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = c1095980eW9.LIZ;
                                    VEEditor vEEditor2 = c1095980eW9.LIZIZ;
                                    if (vEEditor2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                                        vEEditor2 = null;
                                    }
                                    Integer numLJIILLIIL3 = c1095980eW9.LIZ.LJIILLIIL(slotId);
                                    defaultNLEIdVEIndexMapper2.LJIL(slotId, vEAmazingFilterParam3, "mask_filter", Integer.valueOf(vEEditor2.addTrackFilter(0, numLJIILLIIL3 == null ? 0 : numLJIILLIIL3.intValue(), vEAmazingFilterParam3)));
                                }
                                VEEditor vEEditor3 = c1095980eW9.LIZIZ;
                                if (vEEditor3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                                    vEEditor3 = null;
                                }
                                Integer numLJIIJJI3 = c1095980eW9.LIZ.LJIIJJI(slotId);
                                int iIntValue4 = numLJIIJJI3 == null ? 0 : numLJIIJJI3.intValue();
                                Integer numLJIILIIL2 = c1095980eW9.LIZ.LJIILIIL(slotId, vEAmazingFilterParam3, "mask_filter");
                                int iUpdateTrackClipFilter = vEEditor3.updateTrackClipFilter(iIntValue4, numLJIILIIL2 == null ? 0 : numLJIILIIL2.intValue(), vEAmazingFilterParam3);
                                C1098040eZT.LIZIZ(iUpdateTrackClipFilter, "NLEMediaJ", Intrinsics.stringPlus("rebuildSlotMask VEResult: ", Integer.valueOf(iUpdateTrackClipFilter)));
                                if (iUpdateTrackClipFilter != 0) {
                                    C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("rebuildSlotMask VEAmazingFilterParam error from ve, Path: ", strLJ4));
                                }
                            }
                        }
                    }
                    C1095990eWA c1095990eWA = (C1095990eWA) this.LJIJ.getValue();
                    c1095990eWA.getClass();
                    ArrayList<NLEVideoAnimation> arrayListLJJLIL = it17.LJJLIL();
                    if (arrayListLJJLIL != null) {
                        Iterator<NLEVideoAnimation> it22 = arrayListLJJLIL.iterator();
                        while (it22.hasNext()) {
                            NLEVideoAnimation next12 = it22.next();
                            NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL = next12.LJJJIL();
                            long jNLESegmentVideoAnimation_dynamicCast = NLEEditorJniJNI.NLESegmentVideoAnimation_dynamicCast(NLENode.getCPtr(nLESegmentVideoAnimationLJJJIL), nLESegmentVideoAnimationLJJJIL);
                            if (jNLESegmentVideoAnimation_dynamicCast != 0) {
                                NLESegmentVideoAnimation nLESegmentVideoAnimation = new NLESegmentVideoAnimation(jNLESegmentVideoAnimation_dynamicCast, true);
                                String slotId2 = it17.getUUID();
                                NLEResourceNode nLEResourceNodeLIZJ = nLESegmentVideoAnimation.LIZJ();
                                if (nLEResourceNodeLIZJ != null && (strLJ3 = nLEResourceNodeLIZJ.LJ()) != null) {
                                    VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
                                    vEVideoTransformFilterParam.animPath = strLJ3;
                                    vEVideoTransformFilterParam.animStartTime = C724860SOr.LIZ(next12.LJIIJJI());
                                    vEVideoTransformFilterParam.animEndTime = C724860SOr.LIZ(next12.LIZIZ());
                                    vEVideoTransformFilterParam.transformType = VEVideoTransformFilterParam.paramType.UPDATE_VIDEO_ANIMATION.ordinal();
                                    vEVideoTransformFilterParam.animJsonParam = nLESegmentVideoAnimation.LIZ();
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper3 = c1095990eWA.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(slotId2, "slotId");
                                    if (defaultNLEIdVEIndexMapper3.LJIILIIL(slotId2, vEVideoTransformFilterParam, "VideoAnimation") == null) {
                                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper4 = c1095990eWA.LIZ;
                                        VEEditor vEEditor4 = c1095990eWA.LIZIZ;
                                        if (vEEditor4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                                            vEEditor4 = null;
                                        }
                                        Integer numLJIILLIIL4 = c1095990eWA.LIZ.LJIILLIIL(slotId2);
                                        if (numLJIILLIIL4 == null) {
                                            i2 = 0;
                                            iIntValue2 = 0;
                                        } else {
                                            iIntValue2 = numLJIILLIIL4.intValue();
                                            i2 = 0;
                                        }
                                        defaultNLEIdVEIndexMapper4.LJIL(slotId2, vEVideoTransformFilterParam, "VideoAnimation", Integer.valueOf(vEEditor4.addTrackFilter(i2, iIntValue2, vEVideoTransformFilterParam)));
                                    }
                                    VEEditor vEEditor5 = c1095990eWA.LIZIZ;
                                    if (vEEditor5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                                        vEEditor5 = null;
                                    }
                                    Integer numLJIIJJI4 = c1095990eWA.LIZ.LJIIJJI(slotId2);
                                    int iIntValue5 = numLJIIJJI4 == null ? 0 : numLJIIJJI4.intValue();
                                    Integer numLJIILIIL3 = c1095990eWA.LIZ.LJIILIIL(slotId2, vEVideoTransformFilterParam, "VideoAnimation");
                                    int iUpdateTrackClipFilter2 = vEEditor5.updateTrackClipFilter(iIntValue5, numLJIILIIL3 == null ? 0 : numLJIILIIL3.intValue(), vEVideoTransformFilterParam);
                                    TransmitHandler transmitHandler7 = C1098040eZT.a;
                                    C1098040eZT.LIZIZ(iUpdateTrackClipFilter2, "NLEMediaJ", Intrinsics.stringPlus("rebuildSlotVideoAnimation VEResult: ", Integer.valueOf(iUpdateTrackClipFilter2)));
                                    if (iUpdateTrackClipFilter2 != 0) {
                                        C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("rebuildSlotVideoAnimation VEVideoTransformFilterParam error from ve, Path: ", strLJ3));
                                    }
                                }
                            }
                        }
                    }
                    C1095970eW8 c1095970eW8 = (C1095970eW8) this.LJIJI.getValue();
                    c1095970eW8.getClass();
                    ArrayList<NLEChromaChannel> arrayListLJJJLIIL = it17.LJJJLIIL();
                    if (arrayListLJJJLIIL != null) {
                        Iterator<NLEChromaChannel> it23 = arrayListLJJJLIIL.iterator();
                        while (it23.hasNext()) {
                            NLEChromaChannel next13 = it23.next();
                            NLESegmentChromaChannel nLESegmentChromaChannelLJJJI = next13.LJJJI();
                            long jNLESegmentChromaChannel_dynamicCast = NLEEditorJniJNI.NLESegmentChromaChannel_dynamicCast(NLENode.getCPtr(nLESegmentChromaChannelLJJJI), nLESegmentChromaChannelLJJJI);
                            if (jNLESegmentChromaChannel_dynamicCast != 0) {
                                NLESegmentChromaChannel nLESegmentChromaChannel = new NLESegmentChromaChannel(jNLESegmentChromaChannel_dynamicCast, true);
                                String strLJ9 = nLESegmentChromaChannel.LIZIZ().LJ();
                                if (strLJ9 != null) {
                                    String slotId3 = it17.getUUID();
                                    TransmitHandler transmitHandler8 = C1098040eZT.a;
                                    C1098040eZT.LIZJ("NLEMediaJ", Intrinsics.stringPlus("rebuildSlotChromaChannel resourceFile: ", strLJ9));
                                    VEAmazingFilterParam vEAmazingFilterParam4 = new VEAmazingFilterParam();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("{\"color\":");
                                    sb2.append(NLEEditorJniJNI.NLEStyText_ARGB2RGBA(nLESegmentChromaChannel.LIZ()));
                                    sb2.append(",\"intensity\":");
                                    sb2.append(nLESegmentChromaChannel.LIZJ());
                                    sb2.append(",\"shadow\":");
                                    sb2.append(nLESegmentChromaChannel.LIZLLL());
                                    sb2.append('}');
                                    String strRelease = StringBuilderCache.release(sb2);
                                    vEAmazingFilterParam4.path = strLJ9;
                                    vEAmazingFilterParam4.param = strRelease;
                                    vEAmazingFilterParam4.order = next13.LJIILJJIL();
                                    vEAmazingFilterParam4.filterDurationType = 1;
                                    C1098040eZT.LIZJ("NLEMediaJ", Intrinsics.stringPlus("rebuildSlotChromaChannel param: ", strRelease));
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper5 = c1095970eW8.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(slotId3, "slotId");
                                    if (defaultNLEIdVEIndexMapper5.LJIILIIL(slotId3, vEAmazingFilterParam4, "chroma") == null) {
                                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper6 = c1095970eW8.LIZ;
                                        VEEditor vEEditor6 = c1095970eW8.LIZIZ;
                                        if (vEEditor6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                                            vEEditor6 = null;
                                        }
                                        Integer numLJIILLIIL5 = c1095970eW8.LIZ.LJIILLIIL(slotId3);
                                        if (numLJIILLIIL5 == null) {
                                            i = 0;
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = numLJIILLIIL5.intValue();
                                            i = 0;
                                        }
                                        defaultNLEIdVEIndexMapper6.LJIL(slotId3, vEAmazingFilterParam4, "chroma", Integer.valueOf(vEEditor6.addTrackFilter(i, iIntValue, vEAmazingFilterParam4)));
                                    }
                                    VEEditor vEEditor7 = c1095970eW8.LIZIZ;
                                    if (vEEditor7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                                        vEEditor7 = null;
                                    }
                                    Integer numLJIIJJI5 = c1095970eW8.LIZ.LJIIJJI(slotId3);
                                    int iIntValue6 = numLJIIJJI5 == null ? 0 : numLJIIJJI5.intValue();
                                    Integer numLJIILIIL4 = c1095970eW8.LIZ.LJIILIIL(slotId3, vEAmazingFilterParam4, "chroma");
                                    int iUpdateTrackClipFilter3 = vEEditor7.updateTrackClipFilter(iIntValue6, numLJIILIIL4 == null ? 0 : numLJIILIIL4.intValue(), vEAmazingFilterParam4);
                                    C1098040eZT.LIZIZ(iUpdateTrackClipFilter3, "NLEMediaJ", Intrinsics.stringPlus("rebuildSlotChromaChannel VEResult: ", Integer.valueOf(iUpdateTrackClipFilter3)));
                                    if (iUpdateTrackClipFilter3 != 0) {
                                        C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("rebuildSlotChromaChannel VEAmazingFilterParam error from ve, Path: ", strLJ9));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList<NLETrackSlot> arrayListLJJLJLI = track.LJJLJLI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLJLI, "track.videoEffects");
            Iterator<NLETrackSlot> it24 = arrayListLJJLJLI.iterator();
            while (it24.hasNext()) {
                NLETrackSlot next14 = it24.next();
                NLESegmentEffect nLESegmentEffectLIZLLL2 = NLESegmentEffect.LIZLLL(next14.LJJLIIIJILLIZJL());
                if (nLESegmentEffectLIZLLL2 != null && (strLJ2 = nLESegmentEffectLIZLLL2.LJIIIIZZ().LJ()) != null && strLJ2.length() != 0) {
                    ArrayList<NLEStringFloatPair> arrayListLJ3 = nLESegmentEffectLIZLLL2.LJ();
                    if (arrayListLJ3 == null || arrayListLJ3.isEmpty()) {
                        string = "{\"intensity\":1.0}";
                    } else {
                        JsonObject jsonObject2 = new JsonObject();
                        ArrayList<NLEStringFloatPair> arrayListLJ4 = nLESegmentEffectLIZLLL2.LJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJ4, "videoEffect.adjustParamss");
                        Iterator<NLEStringFloatPair> it25 = arrayListLJ4.iterator();
                        while (it25.hasNext()) {
                            NLEStringFloatPair next15 = it25.next();
                            jsonObject2.addProperty(next15.LIZJ(), Float.valueOf(next15.LIZLLL()));
                        }
                        string = jsonObject2.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "{\n            val jsonOb…ject.toString()\n        }");
                    }
                    VEAmazingFilterParam vEAmazingFilterParam5 = new VEAmazingFilterParam();
                    vEAmazingFilterParam5.path = strLJ2;
                    vEAmazingFilterParam5.param = string;
                    vEAmazingFilterParam5.amazingEngineType = nLESegmentEffectLIZLLL2.LJFF() == 2 ? 2 : 0;
                    vEAmazingFilterParam5.order = next14.LJIILJJIL();
                    vEAmazingFilterParam5.filterDurationType = 0;
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI15 = LJJI();
                    String uuid15 = track.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid15, "track.uuid");
                    String strLJII4 = nLESegmentEffectLIZLLL2.LJII();
                    Intrinsics.checkNotNullExpressionValue(strLJII4, "videoEffect.effectName");
                    if (defaultNLEIdVEIndexMapperLJJI15.LJIILIIL(uuid15, vEAmazingFilterParam5, strLJII4) == null) {
                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI16 = LJJI();
                        String uuid16 = track.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid16, "track.uuid");
                        Integer numLJIILLIIL6 = defaultNLEIdVEIndexMapperLJJI16.LJIILLIIL(uuid16);
                        int iAddTrackFilter = vEEditor.addTrackFilter(0, numLJIILLIIL6 == null ? 0 : numLJIILLIIL6.intValue(), vEAmazingFilterParam5, C724860SOr.LIZ(next14.LJIIJJI()), C724860SOr.LIZ(next14.LIZIZ()));
                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI17 = LJJI();
                        String uuid17 = track.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid17, "track.uuid");
                        String strLJII5 = nLESegmentEffectLIZLLL2.LJII();
                        Intrinsics.checkNotNullExpressionValue(strLJII5, "videoEffect.effectName");
                        defaultNLEIdVEIndexMapperLJJI17.LJIL(uuid17, vEAmazingFilterParam5, strLJII5, Integer.valueOf(iAddTrackFilter));
                    }
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI18 = LJJI();
                    String uuid18 = track.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid18, "track.uuid");
                    String strLJII6 = nLESegmentEffectLIZLLL2.LJII();
                    Intrinsics.checkNotNullExpressionValue(strLJII6, "videoEffect.effectName");
                    Integer numLJIILIIL5 = defaultNLEIdVEIndexMapperLJJI18.LJIILIIL(uuid18, vEAmazingFilterParam5, strLJII6);
                    int iUpdateTrackFilterParam3 = vEEditor.updateTrackFilterParam(numLJIILIIL5 == null ? 0 : numLJIILIIL5.intValue(), vEAmazingFilterParam5);
                    TransmitHandler transmitHandler9 = C1098040eZT.a;
                    C1098040eZT.LIZIZ(iUpdateTrackFilterParam3, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotPartlyEffect, Path: ", strLJ2));
                    if (iUpdateTrackFilterParam3 != 0) {
                        C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotEffect VEAmazingFilterParam error from ve : ", Integer.valueOf(iUpdateTrackFilterParam3)));
                    }
                }
            }
            if (track.LJJLIIIJ() && track.getEnable() && ((scene = this.LJI) == Scene.DEFAULT || scene == Scene.ALGORITHM)) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ6 = track.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ6, "track.sortedSlots");
                if (this.LJI != Scene.CANVAS) {
                    int size2 = arrayListLJJLIIJ6.size();
                    String[] strArr = new String[size2];
                    int[] iArr2 = new int[size2];
                    int[] iArr3 = new int[size2];
                    double[] dArr = new double[size2];
                    ROTATE_DEGREE[] rotate_degreeArr = new ROTATE_DEGREE[size2];
                    boolean[] zArr = new boolean[size2];
                    Iterator<NLETrackSlot> it26 = arrayListLJJLIIJ6.iterator();
                    int i11 = 0;
                    boolean z = false;
                    while (it26.hasNext()) {
                        NLETrackSlot next16 = it26.next();
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NLETrackSlot nLETrackSlot2 = next16;
                        NLESegmentVideo nLESegmentVideoDynamicCast4 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
                        boolean enable = nLETrackSlot2.getEnable();
                        zArr[i11] = enable;
                        if (!enable) {
                            z = true;
                        }
                        NLEResourceNode resource = nLESegmentVideoDynamicCast4.getResource();
                        if (resource == null || (strLJ = resource.LJ()) == null) {
                            strLJ = "";
                        }
                        strArr[i11] = strLJ;
                        iArr2[i11] = C724860SOr.LIZ(nLESegmentVideoDynamicCast4.getTimeClipStart());
                        iArr3[i11] = C724860SOr.LIZ(nLESegmentVideoDynamicCast4.getTimeClipEnd());
                        double absSpeed2 = nLESegmentVideoDynamicCast4.getAbsSpeed();
                        dArr[i11] = absSpeed2;
                        if (absSpeed2 != 1.0d) {
                            z = true;
                        }
                        ROTATE_DEGREE rotate_degreeLJII = C1IBB.LJII(nLETrackSlot2.LJIIIZ());
                        rotate_degreeArr[i11] = rotate_degreeLJII;
                        if (rotate_degreeLJII != ROTATE_DEGREE.ROTATE_NONE) {
                            z = true;
                        }
                        i11 = i12;
                    }
                    if (z) {
                        VETimelineParams vETimelineParams = new VETimelineParams(strArr);
                        vETimelineParams.vTrimIn = iArr2;
                        vETimelineParams.vTrimOut = iArr3;
                        vETimelineParams.speed = dArr;
                        vETimelineParams.rotate = rotate_degreeArr;
                        vETimelineParams.enable = zArr;
                        vEEditor.updateSceneTime(vETimelineParams);
                        Iterator<NLETrackSlot> it27 = arrayListLJJLIIJ6.iterator();
                        while (it27.hasNext()) {
                            NLETrackSlot next17 = it27.next();
                            NLESegmentVideo nLESegmentVideoDynamicCast5 = NLESegmentVideo.dynamicCast((NLENode) next17.LJJLIIIJILLIZJL());
                            Intrinsics.checkNotNullExpressionValue(nLESegmentVideoDynamicCast5, "dynamicCast(it.mainSegment)");
                            LJFF(vEEditor, next17, nLESegmentVideoDynamicCast5, null, null);
                        }
                    }
                }
            }
            ((C1095890eW0) this.LJIILLIIL.getValue()).LIZIZ(track);
            NLETrackType nLETrackTypeLJJLJ2 = track.LJJLJ();
            if (nLETrackTypeLJJLJ2 == NLETrackType.VIDEO || nLETrackTypeLJJLJ2 == NLETrackType.AUDIO) {
                LJIJJ().LJIIIZ(null, track);
                LJIJJ().LJFF(null, track);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it28 = modelTracks.iterator();
        while (it28.hasNext()) {
            NLETrack next18 = it28.next();
            if (next18.LJJLJ() == NLETrackType.AUDIO) {
                arrayList.add(next18);
            }
        }
        Iterator it29 = arrayList.iterator();
        while (it29.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ7 = ((NLETrack) it29.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ7, "track.sortedSlots");
            Iterator<NLETrackSlot> it30 = arrayListLJJLIIJ7.iterator();
            while (it30.hasNext()) {
                NLETrackSlot next19 = it30.next();
                if (((int) next19.LIZIZ()) == -2) {
                    NLESegmentAudio nLESegmentAudioDynamicCast3 = NLESegmentAudio.dynamicCast((NLENode) next19.LJJLIIIJILLIZJL());
                    Intrinsics.checkNotNullExpressionValue(nLESegmentAudioDynamicCast3, "dynamicCast(slot.mainSegment)");
                    LJJJ(vEEditor, next19, nLESegmentAudioDynamicCast3);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bb A[EDGE_INSN: B:495:0x01bb->B:130:0x01bb BREAK  A[LOOP:5: B:94:0x0157->B:97:0x0169], EDGE_INSN: B:498:0x01bb->B:130:0x01bb BREAK  A[LOOP:6: B:109:0x0180->B:112:0x018e], EDGE_INSN: B:130:0x01bb->B:132:0x01be BREAK  A[LOOP:7: B:124:0x01a5->B:127:0x01b5]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bb A[EDGE_INSN: B:495:0x01bb->B:130:0x01bb BREAK  A[LOOP:5: B:94:0x0157->B:97:0x0169], EDGE_INSN: B:498:0x01bb->B:130:0x01bb BREAK  A[LOOP:6: B:109:0x0180->B:112:0x018e]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bb A[EDGE_INSN: B:495:0x01bb->B:130:0x01bb BREAK  A[LOOP:5: B:94:0x0157->B:97:0x0169]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0a68  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x08af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0a64 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130 A[EDGE_INSN: B:489:0x0130->B:79:0x0130 BREAK  A[LOOP:2: B:36:0x00a7->B:39:0x00b9], EDGE_INSN: B:491:0x0130->B:79:0x0130 BREAK  A[LOOP:3: B:51:0x00d0->B:54:0x00e2], EDGE_INSN: B:79:0x0130->B:81:0x0133 BREAK  A[LOOP:4: B:67:0x00fd->B:76:0x0124]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130 A[EDGE_INSN: B:489:0x0130->B:79:0x0130 BREAK  A[LOOP:2: B:36:0x00a7->B:39:0x00b9], EDGE_INSN: B:491:0x0130->B:79:0x0130 BREAK  A[LOOP:3: B:51:0x00d0->B:54:0x00e2]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130 A[EDGE_INSN: B:489:0x0130->B:79:0x0130 BREAK  A[LOOP:2: B:36:0x00a7->B:39:0x00b9]] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJ(com.ss.android.vesdk.VEEditor r32, com.bytedance.ies.nle.editor_jni.NLETrack r33, com.bytedance.ies.nle.editor_jni.NLETrack r34) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor.LJJIJ(com.ss.android.vesdk.VEEditor, com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETrack):int");
    }

    public final C1095910eW2 LJIJJ() {
        return (C1095910eW2) this.LJIILJJIL.getValue();
    }

    public final DefaultNLEIdVEIndexMapper LJJI() {
        return (DefaultNLEIdVEIndexMapper) this.LJFF.getValue();
    }

    public final C1095870eVy LJJII() {
        return (C1095870eVy) this.LJIILL.getValue();
    }

    public final C1096650eXE LJJIII() {
        return (C1096650eXE) this.LJ.getValue();
    }

    public final int LJJ() {
        if (this.LJI == Scene.CANVAS && !this.LJII && !this.LJIIIIZZ) {
            return 2;
        }
        return 0;
    }

    public final void LJIJI() {
        C1098040eZT.LIZLLL("NLEMediaJ", "destroy");
        C0IV0.LIZ();
        C1096650eXE c1096650eXELJJIII = LJJIII();
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.destroy();
        }
        c1096650eXELJJIII.LIZLLL = null;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c1096650eXELJJIII.LIZJ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
        c1096650eXELJJIII.LIZJ = null;
        LJIILLIIL();
    }

    public final void LJIILLIIL() {
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        defaultNLEIdVEIndexMapperLJJI.LJIIL().clear();
        ((LinkedList) defaultNLEIdVEIndexMapperLJJI.LIZIZ.getValue()).clear();
        ((ConcurrentHashMap) defaultNLEIdVEIndexMapperLJJI.LIZJ.getValue()).clear();
        ((RenamedSimpleArrayMap) defaultNLEIdVEIndexMapperLJJI.LIZLLL.getValue()).clear();
        ((RenamedSimpleArrayMap) defaultNLEIdVEIndexMapperLJJI.LJ.getValue()).clear();
        defaultNLEIdVEIndexMapperLJJI.LJIILJJIL().clear();
        defaultNLEIdVEIndexMapperLJJI.LJIILL().clear();
        defaultNLEIdVEIndexMapperLJJI.LJ().clear();
        defaultNLEIdVEIndexMapperLJJI.LJI().clear();
        ((ConcurrentHashMap) defaultNLEIdVEIndexMapperLJJI.LJIIIZ.getValue()).clear();
        defaultNLEIdVEIndexMapperLJJI.LJIIJ.clear();
        this.LJIIJJI = RenderMode.RENDER_MODE_PREPARE;
        C1095910eW2 c1095910eW2LJIJJ = LJIJJ();
        c1095910eW2LJIJJ.LIZLLL.LIZ.trimToSize(-1);
        c1095910eW2LJIJJ.LIZJ.clear();
        c1095910eW2LJIJJ.LJ.clear();
    }

    public static String LJJIFFI(NLESegmentAudio nLESegmentAudio) {
        if (nLESegmentAudio.getRewind()) {
            NLEResourceAV reversedAVFile = nLESegmentAudio.getReversedAVFile();
            if (reversedAVFile != null) {
                return reversedAVFile.LJ();
            }
            return null;
        }
        NLEResourceAV aVFile = nLESegmentAudio.getAVFile();
        if (aVFile != null) {
            return aVFile.LJ();
        }
        return null;
    }

    public final NLEMatrix LJJIJIL(NLETrackSlot nLETrackSlot) {
        NLENode stage;
        NLEModel nLEModel = this.LJIJJLI;
        if (nLEModel == null) {
            stage = null;
        } else {
            stage = nLEModel.getStage();
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(stage);
        if (nLEModelLJJJJ == null) {
            return null;
        }
        return nLEModelLJJJJ.LJJL(nLETrackSlot);
    }

    public static String LJIL(NLESegmentFilter nLESegmentFilter) {
        String path = nLESegmentFilter.LIZJ().LJ();
        if (Intrinsics.areEqual(nLESegmentFilter.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getLUT())) {
            Intrinsics.checkNotNullExpressionValue(path, "path");
            int i = -1;
            int length = path.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i2 = length - 1;
                    if (path.charAt(length) == '/') {
                        i = length;
                        break;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length = i2;
                }
            }
            String strSubstring = path.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        Intrinsics.checkNotNullExpressionValue(path, "path");
        return path;
    }

    public final void LJJIL(NLETrackSlot nLETrackSlot) {
        String strLJ;
        int iLIZ = C724860SOr.LIZ(nLETrackSlot.LJIIJJI());
        int iLIZ2 = C724860SOr.LIZ(nLETrackSlot.LIZIZ());
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast != null) {
            NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
            String str = "";
            if (aVFile != null && (strLJ = aVFile.LJ()) != null) {
                str = strLJ;
            }
            int iLIZ3 = C724860SOr.LIZ(nLESegmentAudioDynamicCast.getTimeClipStart());
            int iLIZ4 = C724860SOr.LIZ(nLESegmentAudioDynamicCast.getTimeClipEnd());
            String modelPath = this.LJIILIIL;
            Intrinsics.checkNotNull(modelPath);
            int i = iLIZ2 - iLIZ;
            Intrinsics.checkNotNullParameter(modelPath, "modelPath");
            if (new File(modelPath).exists() && new File(str).exists()) {
                VEUtils.getAudioBeatAlgorithmResult(str, modelPath, iLIZ3, iLIZ4, i);
            }
        }
    }

    public NLE2VEEditor(String workSpace) {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(102));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS201S1100000_25(workSpace, this, 1));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(104));
        this.LJIIJJI = RenderMode.RENDER_MODE_PREPARE;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(103));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 68));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 73));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 71));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 72));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 74));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 69));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 70));
    }

    public static String LJIJJLI(NLESegmentFilter nLESegmentFilter) {
        float fLJFF = nLESegmentFilter.LJFF();
        String strLIZLLL = nLESegmentFilter.LIZLLL();
        if (Intrinsics.areEqual(strLIZLLL, NLEEditorJniJNI.NLEFilterName_getLUT())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"intensity\":");
            sb.append(fLJFF);
            sb.append(", \"feature_enable_alg\":false, \"feature_outer_lut_path\":");
            sb.append((Object) nLESegmentFilter.LIZJ().LJ());
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(strLIZLLL, NLEEditorJniJNI.NLEFilterName_getBEAUTY())) {
            float f = 0.0f;
            if (fLJFF > 0.0f) {
                f = 0.35f;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{\"intensity\":");
            sb2.append(fLJFF * 0.7f);
            sb2.append(", \"Internal_Whiten\":0, \"Internal_Sharpen\":");
            sb2.append(f);
            sb2.append('}');
            return StringBuilderCache.release(sb2);
        }
        if (Intrinsics.areEqual(strLIZLLL, NLEEditorJniJNI.NLEFilterName_getRESHAPE())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("{\"intensity\":");
            sb3.append(fLJFF);
            sb3.append(", \"eyeIntensity\":");
            sb3.append(0.7f * fLJFF);
            sb3.append(", \"cheekIntensity\":");
            sb3.append(fLJFF);
            sb3.append('}');
            return StringBuilderCache.release(sb3);
        }
        if (Intrinsics.areEqual(strLIZLLL, NLEEditorJniJNI.NLEFilterName_getVIDEO_EFFECT())) {
            return "{\"intensity\":1.0}";
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("{\"intensity\":");
        sb4.append(fLJFF);
        sb4.append('}');
        return StringBuilderCache.release(sb4);
    }

    public final void LJJIZ(NLEModel nLEModel) {
        NLETrack nLETrack;
        NLETrack next;
        String strLJ;
        String strLJ2;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            nLETrack = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack2 = next;
                if (nLETrack2.LJJLIIIJ() && nLETrack2.getEnable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final NLETrackMV nLETrackMVLJLJJLL = NLETrackMV.LJLJJLL(next);
        if (nLETrackMVLJLJJLL == null) {
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "nleModel.tracks");
        Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            NLETrack next2 = it2.next();
            if (next2.LJJLJ() == NLETrackType.AUDIO) {
                nLETrack = next2;
                break;
            }
        }
        NLETrack nLETrack3 = nLETrack;
        NLEResourceNode nLEResourceNodeLJLJL = nLETrackMVLJLJJLL.LJLJL();
        if (nLEResourceNodeLJLJL != null && (strLJ = nLEResourceNodeLJLJL.LJ()) != null && (!StringsKt__StringsKt.isBlank(strLJ)) && nLETrack3 != null) {
            NLEResourceNode nLEResourceNodeLJLJL2 = nLETrackMVLJLJJLL.LJLJL();
            if (nLEResourceNodeLJLJL2 == null || (strLJ2 = nLEResourceNodeLJLJL2.LJ()) == null) {
                strLJ2 = "";
            }
            this.LJIILIIL = strLJ2;
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack3.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "bgmTrack.sortedSlots");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot it4 = it3.next();
                Intrinsics.checkNotNullExpressionValue(it4, "it");
                LJJIL(it4);
            }
        }
        C1096650eXE c1096650eXELJJIII = LJJIII();
        InterfaceC1756010vgi interfaceC1756010vgi = new InterfaceC1756010vgi() { // from class: X.0eWB
        };
        c1096650eXELJJIII.getClass();
        c1096650eXELJJIII.LJIIIZ = interfaceC1756010vgi;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.setListenerForMV(c1096650eXELJJIII.LJIIIZ);
        }
    }

    public final void LJIJ(VEEditor vEEditor, NLETrackSlot nLETrackSlot) {
        int iIntValue;
        String slotId = nLETrackSlot.getUUID();
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI.LJIIIZ(slotId);
        if (numLJIIIZ == null) {
            iIntValue = 0;
        } else {
            iIntValue = numLJIIIZ.intValue();
        }
        int iDeleteTimeEffect = vEEditor.deleteTimeEffect(iIntValue);
        TransmitHandler transmitHandler = C1098040eZT.a;
        C1098040eZT.LIZIZ(iDeleteTimeEffect, "NLEMediaJ", Intrinsics.stringPlus("incrementDeleteTimeEffect, ret=", Integer.valueOf(iDeleteTimeEffect)));
        if (iDeleteTimeEffect >= 0) {
            LJJI().LJIJJ(null, slotId);
        }
    }

    public final int LJJIIZI(VEEditor vEEditor, NLETrack nLETrack) {
        if (nLETrack.LJJLJ() == NLETrackType.VIDEO) {
            return -202;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "track.sortedSlots");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        int i = 1;
        while (it.hasNext()) {
            NLETrackSlot nleTrackSlot = it.next();
            Intrinsics.checkNotNullExpressionValue(nleTrackSlot, "nleTrackSlot");
            int iLJJIIJZLJL = LJJIIJZLJL(vEEditor, nLETrack, nleTrackSlot);
            if (iLJJIIJZLJL < 0) {
                return iLJJIIJZLJL;
            }
            i |= iLJJIIJZLJL;
        }
        return i;
    }

    public final void LJIIZILJ(VEEditor vEEditor, NLETrackSlot nLETrackSlot) {
        String slotId = nLETrackSlot.getUUID();
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI.LJIIIZ(slotId);
        if (numLJIIIZ == null) {
            C1098040eZT.LJI("deleteGlobalEffect: filterIndex not found!");
            return;
        }
        int iDeleteFilterEffects = vEEditor.deleteFilterEffects(new int[]{numLJIIIZ.intValue()});
        TransmitHandler transmitHandler = C1098040eZT.a;
        C1098040eZT.LIZIZ(iDeleteFilterEffects, "NLEMediaJ", Intrinsics.stringPlus("incrementDeleteEffects, ret=", Integer.valueOf(iDeleteFilterEffects)));
        if (iDeleteFilterEffects >= 0) {
            LJJI().LJIJJ(null, slotId);
        }
    }

    public final int LJJIIZ(VEEditor vEEditor, NLETrack nLETrack) throws Exception {
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        if (nLETrackTypeLJJLJ == NLETrackType.VIDEO) {
            return -201;
        }
        int iLJJIJL = 1;
        if (nLETrackTypeLJJLJ == NLETrackType.AUDIO) {
            iLJJIJL = 1 | LJJIJL(vEEditor, nLETrack);
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "track.sortedSlots");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nleTrackSlot = next;
            Intrinsics.checkNotNullExpressionValue(nleTrackSlot, "nleTrackSlot");
            int iLJJIIJ = LJJIIJ(vEEditor, nLETrack, nleTrackSlot, Integer.valueOf(i), null);
            if (iLJJIIJ < 0) {
                return iLJJIIJ;
            }
            iLJJIJL |= iLJJIIJ;
            i = i2;
        }
        if (nLETrackTypeLJJLJ == NLETrackType.VIDEO || nLETrackTypeLJJLJ == NLETrackType.AUDIO) {
            LJIJJ().LJIIIZ(null, nLETrack);
            LJIJJ().LJFF(null, nLETrack);
        }
        return iLJJIJL;
    }

    public final int LJJIJL(VEEditor vEEditor, NLETrack nLETrack) {
        NLEResType nLEResTypeLJIIIIZZ;
        boolean z;
        int iIntValue;
        ArrayList<NLETrackSlot> audioTrackSortedSlots = nLETrack.LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(audioTrackSortedSlots, "audioTrackSortedSlots");
        Iterator<NLETrackSlot> it = audioTrackSortedSlots.iterator();
        int i = 1;
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
            NLEResType nLEResTypeLJIIIIZZ2 = null;
            if (nLESegmentAudioDynamicCast == null) {
                C1098040eZT.LJFF("NLEMediaJ", "[NLESegmentAudio] illegal in audio track");
            } else {
                String strLJJIFFI = LJJIFFI(nLESegmentAudioDynamicCast);
                int iIntValue2 = 0;
                if (strLJJIFFI != null && strLJJIFFI.length() != 0) {
                    NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
                    if (aVFile == null) {
                        nLEResTypeLJIIIIZZ = null;
                    } else {
                        nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
                    }
                    if (nLEResTypeLJIIIIZZ != NLEResType.MUSIC_MV_AUDIO) {
                        NLEResourceAV aVFile2 = nLESegmentAudioDynamicCast.getAVFile();
                        if (aVFile2 != null) {
                            nLEResTypeLJIIIIZZ2 = aVFile2.LJIIIIZZ();
                        }
                        if (nLEResTypeLJIIIIZZ2 != NLEResType.ALGORITHM_MV_AUDIO) {
                            i |= 4;
                            List<Integer> listLJIILL = LJIILL(vEEditor, next, nLESegmentAudioDynamicCast);
                            int iIntValue3 = listLJIILL.get(0).intValue();
                            int iIntValue4 = listLJIILL.get(1).intValue();
                            int iIntValue5 = listLJIILL.get(2).intValue();
                            int iIntValue6 = listLJIILL.get(3).intValue();
                            if (nLESegmentAudioDynamicCast.getRepeatCount() == NLESegmentAudio.getREPEAT_INFINITE()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int iAddAudioTrack = vEEditor.addAudioTrack(strLJJIFFI, iIntValue3, iIntValue4, iIntValue5, iIntValue6, z, true);
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                            String uuid = next.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                            Integer numLJIILLIIL = defaultNLEIdVEIndexMapperLJJI.LJIILLIIL(uuid);
                            if (numLJIILLIIL == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = numLJIILLIIL.intValue();
                            }
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                            String uuid2 = next.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                            Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI2.LJIIJJI(uuid2);
                            if (numLJIIJJI != null) {
                                iIntValue2 = numLJIIJJI.intValue();
                            }
                            vEEditor.setClipReservePitch(1, iIntValue, iIntValue2, nLESegmentAudioDynamicCast.getKeepTone());
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                            String uuid3 = next.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                            defaultNLEIdVEIndexMapperLJJI3.LJIJI(Integer.valueOf(iAddAudioTrack), uuid3);
                            TransmitHandler transmitHandler = C1098040eZT.a;
                            C1098040eZT.LIZIZ(iAddAudioTrack, "NLEMediaJ", Intrinsics.stringPlus("rebuildAudioTrack, TrackIndex:", Integer.valueOf(iAddAudioTrack)));
                        }
                    }
                }
            }
        }
        return i;
    }

    public final int LJJIJIIJI(NLEModel nLEModel, NLEModel nLEModel2) throws Exception {
        boolean z;
        NLETrackMV nLETrackMV;
        int i;
        NLETrack next;
        NLETrack nLETrackLJJJJLI;
        int iLJJIIZ;
        VEEditor vEEditor = this.LIZLLL;
        if (vEEditor != null && this.LJIIIZ >= 0) {
            if (nLEModel.getId() == nLEModel2.getId()) {
                C1098040eZT.LIZLLL("NLEMediaJ", "model is not change");
                return 1;
            }
            if (nLEModel.LJJJJLI() == nLEModel2.LJJJJLI()) {
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "currentStageModel.tracks");
                ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModel2.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "lastStageModel.tracks");
                List oriInfo = C1096030eWE.LIZ(arrayListLJJLIIIJL, arrayListLJJLIIIJL2);
                Intrinsics.checkNotNullParameter(oriInfo, "oriInfo");
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) oriInfo).iterator();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    C1096040eWF c1096040eWF = (C1096040eWF) next2;
                    NLETrackType nLETrackTypeLJJLJ = NLETrack.LJJJJLI(c1096040eWF.LIZIZ).LJJLJ();
                    NLETrackType nLETrackType = NLETrackType.AUDIO;
                    if (nLETrackTypeLJJLJ == nLETrackType || NLETrack.LJJJJLI(c1096040eWF.LIZJ).LJJLJ() == nLETrackType) {
                        arrayList.add(next2);
                    }
                }
                int i2 = 1;
                for (C1096040eWF c1096040eWF2 : CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.minus((Iterable) oriInfo, (Iterable) arrayList), new AComparatorS78S0000000_25(28)), (Iterable) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(27))), new AComparatorS78S0000000_25(29))) {
                    TransmitHandler transmitHandler = C1098040eZT.a;
                    C1098040eZT.LIZJ("NLEMediaJ", Intrinsics.stringPlus("NLETrack ChangeType: ", c1096040eWF2.LIZ));
                    NLETrack nLETrackLJJJJLI2 = NLETrack.LJJJJLI(c1096040eWF2.LIZIZ);
                    if (nLETrackLJJJJLI2 != null && (nLETrackLJJJJLI = NLETrack.LJJJJLI(c1096040eWF2.LIZJ)) != null) {
                        boolean enable = nLETrackLJJJJLI2.getEnable();
                        boolean enable2 = nLETrackLJJJJLI.getEnable();
                        int i3 = C1095950eW6.LIZLLL[c1096040eWF2.LIZ.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    C1098040eZT.LIZJ("NLEMediaJ", "update NLETrack");
                                    if (enable) {
                                        if (enable2) {
                                            iLJJIIZ = LJJIJ(vEEditor, nLETrackLJJJJLI2, nLETrackLJJJJLI);
                                        } else {
                                            iLJJIIZ = LJJIIZI(vEEditor, nLETrackLJJJJLI2);
                                        }
                                    } else if (enable2) {
                                        iLJJIIZ = LJJIIZ(vEEditor, nLETrackLJJJJLI);
                                    } else {
                                        iLJJIIZ = 1;
                                    }
                                    if (iLJJIIZ < 0) {
                                        return iLJJIIZ;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                C1098040eZT.LIZJ("NLEMediaJ", "delete NLETrack");
                                if (enable) {
                                    iLJJIIZ = LJJIIZI(vEEditor, nLETrackLJJJJLI2);
                                    if (iLJJIIZ < 0) {
                                        return iLJJIIZ;
                                    }
                                } else {
                                    iLJJIIZ = 1;
                                }
                            }
                        } else {
                            C1098040eZT.LIZJ("NLEMediaJ", "add NLETrack");
                            if (enable2) {
                                iLJJIIZ = LJJIIZ(vEEditor, nLETrackLJJJJLI);
                                if (iLJJIIZ < 0) {
                                    return iLJJIIZ;
                                }
                            } else {
                                iLJJIIZ = 1;
                            }
                        }
                        i2 |= iLJJIIZ;
                    }
                }
                if (C1095370eVA.LIZLLL == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL3 = nLEModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "currentStageModel.tracks");
                    Iterator<NLETrack> it2 = arrayListLJJLIIIJL3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            NLETrack it3 = next;
                            Intrinsics.checkNotNullExpressionValue(it3, "it");
                            if (C711920RpT.LIZ(it3)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1095370eVA.LIZLLL = next;
                }
                if ((C1095370eVA.LIZ || C1095370eVA.LIZJ) && (nLETrackMV = C1095370eVA.LIZIZ) != null) {
                    Intrinsics.checkNotNull(nLETrackMV);
                    VEMVParams vEMVParamsLIZJ = C1095370eVA.LIZJ(nLETrackMV, null, C1095370eVA.LIZLLL);
                    if (C1095370eVA.LIZLLL != null) {
                        vEEditor.updateMVResourcesRecreateEngine(vEMVParamsLIZJ);
                        i = -207;
                    } else {
                        vEEditor.updateMVResources(vEMVParamsLIZJ);
                        i = 1;
                    }
                } else {
                    i = 1;
                }
                C1095370eVA.LIZIZ = null;
                C1095370eVA.LIZ = false;
                C1095370eVA.LIZLLL = null;
                C1095370eVA.LIZJ = false;
                int i4 = i | i2;
                if (i4 >= 4) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL4 = nLEModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL4, "currentStageModel.tracks");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<NLETrack> it4 = arrayListLJJLIIIJL4.iterator();
                    while (it4.hasNext()) {
                        NLETrack next3 = it4.next();
                        if (next3.LJJLJ() == NLETrackType.AUDIO) {
                            arrayList2.add(next3);
                        }
                    }
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it5.next()).LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "track.sortedSlots");
                        Iterator<NLETrackSlot> it6 = arrayListLJJLIIJ.iterator();
                        while (it6.hasNext()) {
                            NLETrackSlot next4 = it6.next();
                            if (((int) next4.LIZIZ()) == -2) {
                                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next4.LJJLIIIJILLIZJL());
                                Intrinsics.checkNotNullExpressionValue(nLESegmentAudioDynamicCast, "dynamicCast(slot.mainSegment)");
                                LJJJ(vEEditor, next4, nLESegmentAudioDynamicCast);
                            }
                        }
                    }
                }
                return i4;
            }
            return -206;
        }
        TransmitHandler transmitHandler2 = C1098040eZT.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incrementVESequence, ve state invalid ");
        sb.append(this.LJIIIZ);
        sb.append(' ');
        sb.append(nLEModel);
        C1098040eZT.LJFF("NLEMediaJ", StringBuilderCache.release(sb));
        return -301;
    }

    public final boolean LJJIJIIJIL(NLEModel nLEModel, NLEModel nLEModel2) {
        int iIntValue;
        String transientExtra;
        int iIntValue2;
        String transientExtra2;
        if (nLEModel2 == null) {
            return false;
        }
        String strNLEInstantMode_Key_get = NLEEditorJniJNI.NLEInstantMode_Key_get();
        if (nLEModel.hasTransientExtra(strNLEInstantMode_Key_get)) {
            String transientExtra3 = nLEModel.getTransientExtra(strNLEInstantMode_Key_get);
            boolean z = true;
            if (Intrinsics.areEqual(transientExtra3, NLEEditorJniJNI.NLEInstantMode_InstantStickerTransform_get())) {
                C1095870eVy c1095870eVyLJJII = LJJII();
                c1095870eVyLJJII.getClass();
                if (c1095870eVyLJJII.LIZIZ != null) {
                    String strNLEInstantMode_Key_get2 = NLEEditorJniJNI.NLEInstantMode_Key_get();
                    String strNLEInstantMode_InstantStickerTransform_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerTransform_get();
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
                    if (arrayListLJJLIIIJL != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                        while (it.hasNext()) {
                            NLETrack next = it.next();
                            if (next.LJJLJ() == NLETrackType.STICKER) {
                                arrayList.add(next);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        boolean z2 = false;
                        boolean z3 = false;
                        boolean z4 = true;
                        while (it2.hasNext()) {
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                            if (arrayListLJJLIIIJLLLLLLLZ != null) {
                                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                                while (it3.hasNext()) {
                                    NLETrackSlot next2 = it3.next();
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = c1095870eVyLJJII.LIZ;
                                    String uuid = next2.getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                                    Integer numLJIIJ = defaultNLEIdVEIndexMapper.LJIIJ(uuid);
                                    if (numLJIIJ != null && (iIntValue2 = numLJIIJ.intValue()) >= 0 && (transientExtra2 = next2.getTransientExtra(strNLEInstantMode_Key_get2)) != null && transientExtra2.equals(strNLEInstantMode_InstantStickerTransform_get) == z) {
                                        if (!z2) {
                                            Iterator<NLETrack> it4 = nLEModel2.LJJLIIIJL().iterator();
                                            while (it4.hasNext()) {
                                                NLETrack next3 = it4.next();
                                                if (z2) {
                                                    break;
                                                }
                                                if (next3.LJJLJ() == NLETrackType.STICKER) {
                                                    Iterator<NLETrackSlot> it5 = next3.LJJLIIIJLLLLLLLZ().iterator();
                                                    while (true) {
                                                        if (it5.hasNext()) {
                                                            NLETrackSlot next4 = it5.next();
                                                            if (next4.getUUID().equals(next2.getUUID())) {
                                                                if (next4.LJIIL() == next2.LJIIL() && next4.LJIILIIL() == next2.LJIILIIL()) {
                                                                    z4 = false;
                                                                }
                                                                z2 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z2 = true;
                                        }
                                        if (z4) {
                                            if (!z3) {
                                                NLEMatrix nLEMatrixLJJL = nLEModel.LJJL(next2);
                                                if (nLEMatrixLJJL != null) {
                                                    if (nLEMatrixLJJL.LIZJ() == next2.LJIIL() && nLEMatrixLJJL.LIZLLL() == next2.LJIILIIL()) {
                                                        z3 = true;
                                                    }
                                                    c1095870eVyLJJII.LIZLLL().setInfoStickerPosition(iIntValue2, nLEMatrixLJJL.LIZJ(), nLEMatrixLJJL.LIZLLL());
                                                }
                                            } else {
                                                c1095870eVyLJJII.LIZLLL().setInfoStickerPosition(iIntValue2, next2.LJIIL(), next2.LJIILIIL());
                                            }
                                        }
                                        next2.removeTransientExtraWithKey(strNLEInstantMode_Key_get2);
                                    }
                                    z = true;
                                }
                            }
                        }
                    }
                }
                nLEModel.removeTransientExtraWithKey(strNLEInstantMode_Key_get);
                return true;
            }
            if (Intrinsics.areEqual(transientExtra3, NLEEditorJniJNI.NLEInstantMode_InstantStickerScale_get())) {
                C1095870eVy c1095870eVyLJJII2 = LJJII();
                c1095870eVyLJJII2.getClass();
                if (c1095870eVyLJJII2.LIZIZ != null) {
                    String strNLEInstantMode_Key_get3 = NLEEditorJniJNI.NLEInstantMode_Key_get();
                    String strNLEInstantMode_InstantStickerScale_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerScale_get();
                    ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModel.LJJLIIIJL();
                    if (arrayListLJJLIIIJL2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<NLETrack> it6 = arrayListLJJLIIIJL2.iterator();
                        while (it6.hasNext()) {
                            NLETrack next5 = it6.next();
                            if (next5.LJJLJ() == NLETrackType.STICKER) {
                                arrayList2.add(next5);
                            }
                        }
                        Iterator it7 = arrayList2.iterator();
                        float fLJIIJ = -1.0f;
                        boolean z5 = false;
                        boolean z6 = true;
                        while (it7.hasNext()) {
                            NLETrack track = (NLETrack) it7.next();
                            Intrinsics.checkNotNullExpressionValue(track, "track");
                            float fLIZJ = c1095870eVyLJJII2.LIZJ(track);
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = track.LJJLIIIJLLLLLLLZ();
                            if (arrayListLJJLIIIJLLLLLLLZ2 != null) {
                                Iterator<NLETrackSlot> it8 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                                while (it8.hasNext()) {
                                    NLETrackSlot next6 = it8.next();
                                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = c1095870eVyLJJII2.LIZ;
                                    String uuid2 = next6.getUUID();
                                    Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                                    Integer numLJIIJ2 = defaultNLEIdVEIndexMapper2.LJIIJ(uuid2);
                                    if (numLJIIJ2 != null && (iIntValue = numLJIIJ2.intValue()) >= 0 && (transientExtra = next6.getTransientExtra(strNLEInstantMode_Key_get3)) != null && transientExtra.equals(strNLEInstantMode_InstantStickerScale_get)) {
                                        if (!z5) {
                                            Iterator<NLETrack> it9 = nLEModel2.LJJLIIIJL().iterator();
                                            while (it9.hasNext()) {
                                                NLETrack next7 = it9.next();
                                                if (z5) {
                                                    break;
                                                }
                                                if (next7.LJJLJ() == NLETrackType.STICKER) {
                                                    Iterator<NLETrackSlot> it10 = next7.LJJLIIIJLLLLLLLZ().iterator();
                                                    while (true) {
                                                        if (it10.hasNext()) {
                                                            NLETrackSlot next8 = it10.next();
                                                            if (next8.getUUID().equals(next6.getUUID())) {
                                                                if (next8.LJIIJ() == next6.LJIIJ()) {
                                                                    z6 = false;
                                                                } else {
                                                                    fLJIIJ = next6.LJIIJ() / next8.LJIIJ();
                                                                }
                                                                z5 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z5 = true;
                                        }
                                        if (z6 && fLJIIJ > 0.0f) {
                                            c1095870eVyLJJII2.LIZLLL().setInfoStickerScale(iIntValue, fLJIIJ * fLIZJ);
                                        }
                                        next6.removeTransientExtraWithKey(strNLEInstantMode_Key_get3);
                                    }
                                }
                            }
                        }
                    }
                }
                nLEModel.removeTransientExtraWithKey(strNLEInstantMode_Key_get);
                return true;
            }
            if (Intrinsics.areEqual(transientExtra3, NLEEditorJniJNI.NLEInstantMode_InstantStickerRemove_get())) {
                nLEModel.removeTransientExtraWithKey(NLEEditorJniJNI.NLEInstantMode_PivotalStickerUUID_get());
                nLEModel.removeTransientExtraWithKey(strNLEInstantMode_Key_get);
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LIZJ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentHSLFilter nLESegmentHSLFilter) {
        int i;
        int i2;
        HslParam hslParam = new HslParam();
        NLEHSLColorType nLEHSLColorTypeLJIILJJIL = nLESegmentHSLFilter.LJIILJJIL();
        if (nLEHSLColorTypeLJIILJJIL == null) {
            i = -1;
        } else {
            i = C1095950eW6.LIZJ[nLEHSLColorTypeLJIILJJIL.ordinal()];
        }
        int iIntValue = 0;
        switch (i) {
            case 2:
                i2 = 1;
                break;
            case 3:
                i2 = 2;
                break;
            case 4:
                i2 = 3;
                break;
            case 5:
                i2 = 4;
                break;
            case 6:
                i2 = 5;
                break;
            case 7:
                i2 = 6;
                break;
            case 8:
                i2 = 7;
                break;
            default:
                i2 = 0;
                break;
        }
        hslParam.colorType = i2;
        double d = 100;
        hslParam.hslValue = new int[]{(int) (nLESegmentHSLFilter.LJIILL() * d), (int) (nLESegmentHSLFilter.LJIIZILJ() * d), (int) (nLESegmentHSLFilter.LJIILLIIL() * d)};
        VEColorHslFilterParam vEColorHslFilterParam = new VEColorHslFilterParam();
        vEColorHslFilterParam.hslParamArrayList.add(hslParam);
        vEColorHslFilterParam.version = 1;
        vEColorHslFilterParam.type = 2;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
        if (defaultNLEIdVEIndexMapperLJJI.LJIIIZ(uuid) == null) {
            int iAddTrackFilter = vEEditor.addTrackFilter(LJJ(), 0, vEColorHslFilterParam);
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
            String uuid2 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
            defaultNLEIdVEIndexMapperLJJI2.LJIJJ(Integer.valueOf(iAddTrackFilter), uuid2);
        }
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
        String uuid3 = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
        Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI3.LJIIIZ(uuid3);
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        }
        int iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(iIntValue, vEColorHslFilterParam);
        if (iUpdateTrackFilterParam != 0) {
            TransmitHandler transmitHandler = C1098040eZT.a;
            C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateHSLFilter  error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
        }
    }

    public final void LIZLLL(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentAudio nLESegmentAudio) {
        int iIntValue;
        int iIntValue2;
        if (nLESegmentAudio.getFadeInLength() >= 0 && nLESegmentAudio.getFadeOutLength() > 0) {
            VEAudioFadeFilterParam vEAudioFadeFilterParam = new VEAudioFadeFilterParam();
            vEAudioFadeFilterParam.fadeInLength = C724860SOr.LIZ(nLESegmentAudio.getFadeInLength());
            vEAudioFadeFilterParam.fadeOutLength = C724860SOr.LIZ(nLESegmentAudio.getFadeOutLength());
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI.LIZLLL(vEAudioFadeFilterParam, uuid) == null) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                String uuid2 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                String uuid3 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                Integer numLJII = defaultNLEIdVEIndexMapperLJJI3.LJII(uuid3);
                if (numLJII == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = numLJII.intValue();
                }
                defaultNLEIdVEIndexMapperLJJI2.LJIIZILJ(uuid2, vEAudioFadeFilterParam, Integer.valueOf(vEEditor.addTrackFilter(1, iIntValue2, vEAudioFadeFilterParam)));
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
            String uuid4 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
            Integer numLIZLLL = defaultNLEIdVEIndexMapperLJJI4.LIZLLL(vEAudioFadeFilterParam, uuid4);
            if (numLIZLLL == null) {
                iIntValue = 0;
            } else {
                iIntValue = numLIZLLL.intValue();
            }
            int iUpdateTrackClipFilter = vEEditor.updateTrackClipFilter(0, iIntValue, vEAudioFadeFilterParam);
            if (iUpdateTrackClipFilter != 0) {
                TransmitHandler transmitHandler = C1098040eZT.a;
                C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotAudioFadeLength error from ve : ", Integer.valueOf(iUpdateTrackClipFilter)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILJJIL(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentTimeEffect nLESegmentTimeEffect) throws Exception {
        VERepeatFilterParam vERepeatFilterParam;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
        if (defaultNLEIdVEIndexMapperLJJI.LJIIIZ(uuid) == null) {
            int iLIZJ = (int) nLESegmentTimeEffect.LIZJ();
            if (iLIZJ != 2) {
                if (iLIZJ != 3) {
                    throw new Exception("NLEMediaJ, addTimeEffect, add invalid type");
                }
                VESlowMotionFilterParam vESlowMotionFilterParam = new VESlowMotionFilterParam();
                vESlowMotionFilterParam.seqIn = C724860SOr.LIZ(nLETrackSlot.LJIIJJI());
                vESlowMotionFilterParam.slowMotionSpeed = 0.5f;
                vESlowMotionFilterParam.slowMotionDuration = (int) TimeUnit.MICROSECONDS.toMillis((int) (nLETrackSlot.getDuration() * vESlowMotionFilterParam.slowMotionSpeed));
                vESlowMotionFilterParam.timeMode = VEEditor.TIME_MODE.EDITOR_SLOMO_MODE.ordinal();
                vERepeatFilterParam = vESlowMotionFilterParam;
            } else {
                VERepeatFilterParam vERepeatFilterParam2 = new VERepeatFilterParam();
                vERepeatFilterParam2.seqIn = C724860SOr.LIZ(nLETrackSlot.LJIIJJI());
                vERepeatFilterParam2.repeatTime = 3;
                vERepeatFilterParam2.repeatDuration = C724860SOr.LIZ(nLETrackSlot.getDuration() / vERepeatFilterParam2.repeatTime);
                vERepeatFilterParam2.timeMode = VEEditor.TIME_MODE.EDITOR_SLOMO_MODE.ordinal();
                vERepeatFilterParam = vERepeatFilterParam2;
            }
            int iAddTimeEffect = vEEditor.addTimeEffect(0, 0, vERepeatFilterParam);
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
            String uuid2 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
            defaultNLEIdVEIndexMapperLJJI2.LJIJJ(Integer.valueOf(iAddTimeEffect), uuid2);
            return;
        }
        LJIJ(vEEditor, nLETrackSlot);
        LJIILJJIL(vEEditor, nLETrackSlot, nLESegmentTimeEffect);
    }

    public final List<Integer> LJIILL(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentAudio nLESegmentAudio) {
        long jLIZLLL;
        long timeClipEnd = nLESegmentAudio.getTimeClipEnd() - nLESegmentAudio.getTimeClipStart();
        if (this.LJI == Scene.MV && nLETrackSlot.LIZIZ() <= 0) {
            jLIZLLL = C724860SOr.LIZIZ(vEEditor.getDuration());
        } else {
            jLIZLLL = nLETrackSlot.LIZLLL();
        }
        long jLJ = (long) ((jLIZLLL - nLETrackSlot.LJ()) * nLESegmentAudio.getAbsSpeed());
        if (timeClipEnd >= jLJ) {
            timeClipEnd = jLJ;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C724860SOr.LIZ(nLESegmentAudio.getTimeClipStart())), Integer.valueOf(C724860SOr.LIZ(nLESegmentAudio.getTimeClipStart() + timeClipEnd)), Integer.valueOf(C724860SOr.LIZ(nLETrackSlot.LJ())), Integer.valueOf(C724860SOr.LIZ((long) (nLETrackSlot.LJ() + (timeClipEnd / nLESegmentAudio.getAbsSpeed()))))});
    }

    public final void LJJJ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentAudio nLESegmentAudio) {
        boolean z;
        int iUpdateAudioTrack;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
        Integer numLJII = defaultNLEIdVEIndexMapperLJJI.LJII(uuid);
        if (numLJII == null) {
            TransmitHandler transmitHandler = C1098040eZT.a;
            C1098040eZT.LJI(Intrinsics.stringPlus("updateSlotAudio FAIL, not found ", nLETrackSlot.getUUID()));
            return;
        }
        boolean z2 = true;
        if (this.LJI == Scene.MV) {
            int iIntValue = numLJII.intValue();
            int iLIZ = C724860SOr.LIZ(nLESegmentAudio.getTimeClipStart());
            int iLIZ2 = C724860SOr.LIZ(nLESegmentAudio.getTimeClipEnd());
            if (nLESegmentAudio.getRepeatCount() != NLESegmentAudio.getREPEAT_INFINITE()) {
                z2 = false;
            }
            iUpdateAudioTrack = vEEditor.updateAudioTrack(iIntValue, iLIZ, iLIZ2, z2);
        } else {
            List<Integer> listLJIILL = LJIILL(vEEditor, nLETrackSlot, nLESegmentAudio);
            int iIntValue2 = numLJII.intValue();
            int iIntValue3 = listLJIILL.get(0).intValue();
            int iIntValue4 = listLJIILL.get(1).intValue();
            int iIntValue5 = listLJIILL.get(2).intValue();
            int iIntValue6 = listLJIILL.get(3).intValue();
            if (nLESegmentAudio.getRepeatCount() == NLESegmentAudio.getREPEAT_INFINITE()) {
                z = true;
            } else {
                z = false;
            }
            iUpdateAudioTrack = vEEditor.updateAudioTrack(iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, z);
        }
        Unit unit = Unit.INSTANCE;
        TransmitHandler transmitHandler2 = C1098040eZT.a;
        C1098040eZT.LIZIZ(iUpdateAudioTrack, "NLEMediaJ", Intrinsics.stringPlus("updateAudioTrack, TrackIndex:", unit));
    }

    public final void LIZ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentFilter nLESegmentFilter) {
        boolean z;
        String strLJ;
        int iIntValue;
        ArrayList<NLEFilter> arrayListLJJJLZIJ = nLETrackSlot.LJJJLZIJ();
        int iIntValue2 = 0;
        if (arrayListLJJJLZIJ != null && !arrayListLJJJLZIJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String strLJ2 = nLESegmentFilter.LIZJ().LJ();
            if (strLJ2 != null && strLJ2.length() != 0) {
                String strLJIL = LJIL(nLESegmentFilter);
                String strLJIJJLI = LJIJJLI(nLESegmentFilter);
                boolean zAreEqual = Intrinsics.areEqual(nLESegmentFilter.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getLUT());
                VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                vEAmazingFilterParam.path = strLJIL;
                vEAmazingFilterParam.param = strLJIJJLI;
                vEAmazingFilterParam.flag = zAreEqual ? 1 : 0;
                vEAmazingFilterParam.order = nLETrackSlot.LJIILJJIL();
                vEAmazingFilterParam.filterDurationType = 0;
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                String uuid = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                if (defaultNLEIdVEIndexMapperLJJI.LJIIIZ(uuid) == null) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                    String uuid2 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                    defaultNLEIdVEIndexMapperLJJI2.LJIJJ(Integer.valueOf(vEEditor.addTrackFilter(LJJ(), 0, vEAmazingFilterParam, C724860SOr.LIZ(nLETrackSlot.LJIIJJI()), C724860SOr.LIZ(nLETrackSlot.LIZIZ()))), uuid2);
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                String uuid3 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI3.LJIIIZ(uuid3);
                if (numLJIIIZ != null) {
                    iIntValue2 = numLJIIIZ.intValue();
                }
                int iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(iIntValue2, vEAmazingFilterParam);
                if (iUpdateTrackFilterParam != 0) {
                    TransmitHandler transmitHandler = C1098040eZT.a;
                    C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotFilter VEAmazingFilterParam error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
                    return;
                }
                return;
            }
            return;
        }
        ArrayList<NLEFilter> arrayListLJJJLZIJ2 = nLETrackSlot.LJJJLZIJ();
        if (arrayListLJJJLZIJ2 == null) {
            return;
        }
        Iterator<NLEFilter> it = arrayListLJJJLZIJ2.iterator();
        while (it.hasNext()) {
            NLESegmentFilter nLESegmentFilterLIZ = NLESegmentFilter.LIZ(it.next().LJJJJ());
            if (nLESegmentFilterLIZ != null) {
                NLEResourceNode nLEResourceNodeLIZJ = nLESegmentFilterLIZ.LIZJ();
                if (nLEResourceNodeLIZJ == null || (strLJ = nLEResourceNodeLIZJ.LJ()) == null) {
                    strLJ = "";
                }
                String strLJIJJLI2 = LJIJJLI(nLESegmentFilterLIZ);
                VEAmazingFilterParam vEAmazingFilterParam2 = new VEAmazingFilterParam();
                vEAmazingFilterParam2.path = strLJ;
                vEAmazingFilterParam2.param = strLJIJJLI2;
                vEAmazingFilterParam2.order = nLETrackSlot.LJIILJJIL();
                vEAmazingFilterParam2.amazingEngineType = 2;
                vEAmazingFilterParam2.filterDurationType = 0;
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
                String uuid4 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
                if (defaultNLEIdVEIndexMapperLJJI4.LJIIIZ(uuid4) == null) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
                    String uuid5 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
                    defaultNLEIdVEIndexMapperLJJI5.LJIJJ(Integer.valueOf(vEEditor.addTrackFilter(LJJ(), 0, vEAmazingFilterParam2, C724860SOr.LIZ(nLETrackSlot.LJIIJJI()), C724860SOr.LIZ(nLETrackSlot.LIZIZ()))), uuid5);
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
                String uuid6 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
                Integer numLJIIIZ2 = defaultNLEIdVEIndexMapperLJJI6.LJIIIZ(uuid6);
                if (numLJIIIZ2 == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = numLJIIIZ2.intValue();
                }
                int iUpdateTrackFilterParam2 = vEEditor.updateTrackFilterParam(iIntValue, vEAmazingFilterParam2);
                if (iUpdateTrackFilterParam2 != 0) {
                    TransmitHandler transmitHandler2 = C1098040eZT.a;
                    C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotFilter VEAmazingFilterParam error from ve : ", Integer.valueOf(iUpdateTrackFilterParam2)));
                }
            }
        }
    }

    public final void LIZIZ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentHDRFilter nLESegmentHDRFilter) {
        int iIntValue;
        String strLJ = nLESegmentHDRFilter.LIZJ().LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        int iIntValue2 = 0;
        if (Intrinsics.areEqual(nLESegmentHDRFilter.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getLENS_HDR())) {
            VELensHdrFilterParam vELensHdrFilterParam = new VELensHdrFilterParam();
            vELensHdrFilterParam.filterPath = strLJ;
            vELensHdrFilterParam.intensity = nLESegmentHDRFilter.LJFF();
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI.LJIIIZ(uuid) == null) {
                int iAddTrackFilter = vEEditor.addTrackFilter(LJJ(), 0, vELensHdrFilterParam);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                String uuid2 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                defaultNLEIdVEIndexMapperLJJI2.LJIJJ(Integer.valueOf(iAddTrackFilter), uuid2);
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
            String uuid3 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
            Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI3.LJIIIZ(uuid3);
            if (numLJIIIZ != null) {
                iIntValue2 = numLJIIIZ.intValue();
            }
            int iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(iIntValue2, vELensHdrFilterParam);
            TransmitHandler transmitHandler = C1098040eZT.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addOrUpdateLensHdrFilter, Path: ");
            sb.append(strLJ);
            sb.append(", Ret: ");
            sb.append(iUpdateTrackFilterParam);
            C1098040eZT.LIZIZ(iUpdateTrackFilterParam, "NLEMediaJ", StringBuilderCache.release(sb));
            if (iUpdateTrackFilterParam != 0) {
                C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotHDR VEVideoLensOneKeyHdrParam error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(nLESegmentHDRFilter.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getVIDEO_LENS_HDR())) {
            VEVideoLensOneKeyHdrParam vEVideoLensOneKeyHdrParam = new VEVideoLensOneKeyHdrParam();
            vEVideoLensOneKeyHdrParam.model_path = strLJ;
            vEVideoLensOneKeyHdrParam.kernel_path = nLESegmentHDRFilter.LJIILLIIL();
            vEVideoLensOneKeyHdrParam.disable_denoise = !nLESegmentHDRFilter.LJIILL() ? 1 : 0;
            vEVideoLensOneKeyHdrParam.scene_case = nLESegmentHDRFilter.LJIIZILJ();
            vEVideoLensOneKeyHdrParam.power_level = 3;
            if (nLESegmentHDRFilter.LJIJI()) {
                vEVideoLensOneKeyHdrParam.asf_mode = nLESegmentHDRFilter.LJIILJJIL();
            }
            if (nLESegmentHDRFilter.LJIJJ()) {
                vEVideoLensOneKeyHdrParam.hdr_mode = nLESegmentHDRFilter.LJIJ();
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
            String uuid4 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI4.LJIIIZ(uuid4) == null) {
                int iAddTrackFilter2 = vEEditor.addTrackFilter(0, 0, vEVideoLensOneKeyHdrParam);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
                String uuid5 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
                defaultNLEIdVEIndexMapperLJJI5.LJIJJ(Integer.valueOf(iAddTrackFilter2), uuid5);
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
            String uuid6 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
            Integer numLJIIIZ2 = defaultNLEIdVEIndexMapperLJJI6.LJIIIZ(uuid6);
            if (numLJIIIZ2 == null) {
                iIntValue = 0;
            } else {
                iIntValue = numLJIIIZ2.intValue();
            }
            int iUpdateTrackClipFilter = vEEditor.updateTrackClipFilter(0, iIntValue, vEVideoLensOneKeyHdrParam);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("useDenoise = ");
            sb2.append(vEVideoLensOneKeyHdrParam.disable_denoise);
            sb2.append(", asf_mode = ");
            sb2.append(vEVideoLensOneKeyHdrParam.asf_mode);
            sb2.append(", hdr_mode = ");
            sb2.append(vEVideoLensOneKeyHdrParam.hdr_mode);
            sb2.append(", ret = ");
            sb2.append(iUpdateTrackClipFilter);
            sb2.append(", lensOneKeyHdrFilterId = ");
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI7 = LJJI();
            String uuid7 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid7, "slot.uuid");
            sb2.append(defaultNLEIdVEIndexMapperLJJI7.LJIIIZ(uuid7));
            C1765120vvP.LIZ("SingleVideoHDREnhance", StringBuilderCache.release(sb2));
            TransmitHandler transmitHandler2 = C1098040eZT.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("addOrUpdateVideoLensOneKeyHdrFilter, Path: ");
            sb3.append(strLJ);
            sb3.append(", Ret: ");
            sb3.append(iUpdateTrackClipFilter);
            C1098040eZT.LIZIZ(iUpdateTrackClipFilter, "NLEMediaJ", StringBuilderCache.release(sb3));
            if (iUpdateTrackClipFilter != 0) {
                C1098040eZT.LJFF("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotHDR VEVideoLensOneKeyHdrParam error from ve : ", Integer.valueOf(iUpdateTrackClipFilter)));
            }
        }
    }

    public final void LJ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentAudio nLESegmentAudio) {
        VEAudioEffectBean vEAudioEffectBean;
        int iUpdateTrackFilterParam;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (this.LJI == Scene.MV || !nLESegmentAudio.hasChanger() || (vEAudioEffectBean = (VEAudioEffectBean) GsonProtectorUtils.fromJson((Gson) this.LJIIL.getValue(), nLESegmentAudio.changerToEffectJson(), VEAudioEffectBean.class)) == null) {
            return;
        }
        VEAudioEffectFilterParam vEAudioEffectFilterParam = new VEAudioEffectFilterParam();
        vEAudioEffectFilterParam.audioEffectBean = vEAudioEffectBean;
        int i = !(nLESegmentAudio instanceof NLESegmentVideo) ? 1 : 0;
        int iIntValue4 = 0;
        if (i == 0) {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
            Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI.LJIIJJI(uuid);
            if (numLJIIJJI == null) {
                iIntValue2 = 0;
            } else {
                iIntValue2 = numLJIIJJI.intValue();
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
            String uuid2 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI2.LJIILIIL(uuid2, vEAudioEffectFilterParam, "audio effect") == null) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                String uuid3 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
                String uuid4 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
                Integer numLJIILLIIL = defaultNLEIdVEIndexMapperLJJI4.LJIILLIIL(uuid4);
                if (numLJIILLIIL == null) {
                    iIntValue3 = 0;
                } else {
                    iIntValue3 = numLJIILLIIL.intValue();
                }
                defaultNLEIdVEIndexMapperLJJI3.LJIL(uuid3, vEAudioEffectFilterParam, "audio effect", Integer.valueOf(vEEditor.addTrackFilter(i, iIntValue3, vEAudioEffectFilterParam)));
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
            String uuid5 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
            Integer numLJIILIIL = defaultNLEIdVEIndexMapperLJJI5.LJIILIIL(uuid5, vEAudioEffectFilterParam, "audio effect");
            if (numLJIILIIL != null) {
                iIntValue4 = numLJIILIIL.intValue();
            }
            iUpdateTrackFilterParam = vEEditor.updateTrackClipFilter(iIntValue2, iIntValue4, vEAudioEffectFilterParam);
        } else {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
            String uuid6 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI6.LIZLLL(vEAudioEffectFilterParam, uuid6) == null) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI7 = LJJI();
                String uuid7 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid7, "slot.uuid");
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI8 = LJJI();
                String uuid8 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid8, "slot.uuid");
                Integer numLJII = defaultNLEIdVEIndexMapperLJJI8.LJII(uuid8);
                if (numLJII == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = numLJII.intValue();
                }
                defaultNLEIdVEIndexMapperLJJI7.LJIIZILJ(uuid7, vEAudioEffectFilterParam, Integer.valueOf(vEEditor.addTrackFilter(i, iIntValue, vEAudioEffectFilterParam)));
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI9 = LJJI();
            String uuid9 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid9, "slot.uuid");
            Integer numLIZLLL = defaultNLEIdVEIndexMapperLJJI9.LIZLLL(vEAudioEffectFilterParam, uuid9);
            if (numLIZLLL != null) {
                iIntValue4 = numLIZLLL.intValue();
            }
            iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(iIntValue4, vEAudioEffectFilterParam);
        }
        if (iUpdateTrackFilterParam != 0) {
            TransmitHandler transmitHandler = C1098040eZT.a;
            C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotAudioType error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
        }
    }

    public final void LJIIIIZZ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentEffect nLESegmentEffect) {
        String string;
        int iIntValue;
        String strLJ = nLESegmentEffect.LJIIIIZZ().LJ();
        int iIntValue2 = 0;
        if (strLJ != null && strLJ.length() != 0) {
            ArrayList<NLEStringFloatPair> arrayListLJ = nLESegmentEffect.LJ();
            if (arrayListLJ != null && !arrayListLJ.isEmpty()) {
                JsonObject jsonObject = new JsonObject();
                ArrayList<NLEStringFloatPair> arrayListLJ2 = nLESegmentEffect.LJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJ2, "segment.adjustParamss");
                Iterator<NLEStringFloatPair> it = arrayListLJ2.iterator();
                while (it.hasNext()) {
                    NLEStringFloatPair next = it.next();
                    jsonObject.addProperty(next.LIZJ(), Float.valueOf(next.LIZLLL()));
                }
                string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n            val jsonOb…ject.toString()\n        }");
            } else {
                string = "{\"intensity\":1.0}";
            }
            if (nLESegmentEffect.getResource().LJII() == NLEResTag.AMAZING) {
                VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                vEAmazingFilterParam.path = strLJ;
                vEAmazingFilterParam.param = string;
                int i = 2;
                if (nLESegmentEffect.LJFF() != 2) {
                    i = 0;
                }
                vEAmazingFilterParam.amazingEngineType = i;
                vEAmazingFilterParam.order = nLETrackSlot.LJIILJJIL();
                vEAmazingFilterParam.filterDurationType = 0;
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                String uuid = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                if (defaultNLEIdVEIndexMapperLJJI.LJIIIZ(uuid) == null) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                    String uuid2 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                    defaultNLEIdVEIndexMapperLJJI2.LJIJJ(Integer.valueOf(vEEditor.addTrackFilter(0, 0, vEAmazingFilterParam, C724860SOr.LIZ(nLETrackSlot.LJIIJJI()), C724860SOr.LIZ(nLETrackSlot.LIZIZ()))), uuid2);
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                String uuid3 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI3.LJIIIZ(uuid3);
                if (numLJIIIZ != null) {
                    iIntValue2 = numLJIIIZ.intValue();
                }
                int iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(iIntValue2, vEAmazingFilterParam);
                if (iUpdateTrackFilterParam != 0) {
                    TransmitHandler transmitHandler = C1098040eZT.a;
                    C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotEffect VEEffectFilterParam error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
                    return;
                }
                return;
            }
            if (nLETrackSlot.LJIIJJI() == nLETrackSlot.LIZIZ()) {
                LJIIZILJ(vEEditor, nLETrackSlot);
                return;
            }
            VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
            vEEffectFilterParam.effectPath = strLJ;
            String strLJIIIZ = nLESegmentEffect.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "segment.effectTag");
            if (strLJIIIZ.length() > 0) {
                vEEffectFilterParam.composerTags = new String[]{nLESegmentEffect.LJIIIZ()};
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
            String uuid4 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI4.LJIIIZ(uuid4) == null) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
                String uuid5 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
                defaultNLEIdVEIndexMapperLJJI5.LJIJJ(Integer.valueOf(vEEditor.addTrackFilter(LJJ(), 0, vEEffectFilterParam)), uuid5);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
                String uuid6 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
                Integer numLJIIIZ2 = defaultNLEIdVEIndexMapperLJJI6.LJIIIZ(uuid6);
                if (numLJIIIZ2 != null) {
                    iIntValue2 = numLJIIIZ2.intValue();
                }
                int iUpdateTrackFilterParam2 = vEEditor.updateTrackFilterParam(iIntValue2, vEEffectFilterParam);
                TransmitHandler transmitHandler2 = C1098040eZT.a;
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI7 = LJJI();
                String uuid7 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid7, "slot.uuid");
                C1098040eZT.LIZIZ(iUpdateTrackFilterParam2, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateGlobalEffect effectIndex: ", defaultNLEIdVEIndexMapperLJJI7.LJIIIZ(uuid7)));
            }
            int iLIZ = C724860SOr.LIZ(nLETrackSlot.LJIIJJI());
            int iLIZ2 = C724860SOr.LIZ(nLETrackSlot.LIZIZ());
            if (iLIZ2 == 0 || iLIZ < 0 || iLIZ2 < 0 || iLIZ2 < iLIZ) {
                return;
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI8 = LJJI();
            String uuid8 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid8, "slot.uuid");
            Integer numLJIIIZ3 = defaultNLEIdVEIndexMapperLJJI8.LJIIIZ(uuid8);
            if (numLJIIIZ3 == null) {
                iIntValue = -1;
            } else {
                iIntValue = numLJIIIZ3.intValue();
            }
            int iUpdateTrackFilterTime = vEEditor.updateTrackFilterTime(iIntValue, iLIZ, iLIZ2);
            if (iUpdateTrackFilterTime == 0) {
                return;
            }
            TransmitHandler transmitHandler3 = C1098040eZT.a;
            C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotEffect VEEffectFilterParam error from ve : ", Integer.valueOf(iUpdateTrackFilterTime)));
        }
    }

    public final void LJIIIZ(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentTextTemplate nLESegmentTextTemplate) throws JSONException {
        float fLIZJ;
        int iAddInfoStickerTemplate;
        String strLJ = nLESegmentTextTemplate.LIZLLL().LJ();
        if (strLJ == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList<NLETextTemplateClip> arrayListLJFF = nLESegmentTextTemplate.LJFF();
        Intrinsics.checkNotNullExpressionValue(arrayListLJFF, "segment.textClips");
        Iterator<NLETextTemplateClip> it = arrayListLJFF.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETextTemplateClip next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("index", i);
            jSONObject.put("value", next.LIZIZ());
            jSONArray.put(jSONObject);
            i = i2;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("order_in_layer", nLETrackSlot.LIZJ());
        float f = 1000000;
        jSONObject2.put("duration", Float.valueOf(nLETrackSlot.getDuration() / f));
        JSONArray jSONArray2 = new JSONArray();
        NLEMatrix nLEMatrixLJJIJIL = LJJIJIL(nLETrackSlot);
        float fLIZLLL = 0.0f;
        if (nLEMatrixLJJIJIL == null) {
            fLIZJ = 0.0f;
        } else {
            fLIZJ = nLEMatrixLJJIJIL.LIZJ();
        }
        jSONArray2.put(Float.valueOf(fLIZJ));
        NLEMatrix nLEMatrixLJJIJIL2 = LJJIJIL(nLETrackSlot);
        if (nLEMatrixLJJIJIL2 != null) {
            fLIZLLL = nLEMatrixLJJIJIL2.LIZLLL();
        }
        jSONArray2.put(Float.valueOf(fLIZLLL));
        jSONObject2.put("position", jSONArray2);
        jSONObject2.put("rotation", Float.valueOf(nLETrackSlot.LJIIIZ()));
        JSONArray jSONArray3 = new JSONArray();
        jSONArray3.put(Float.valueOf(nLETrackSlot.LJIIJ()));
        jSONArray3.put(Float.valueOf(nLETrackSlot.LJIIJ()));
        jSONObject2.put("scale", jSONArray3);
        jSONObject2.put("start_time", Float.valueOf(nLETrackSlot.LJIIJJI() / f));
        jSONObject2.put("text_list", jSONArray);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "textTemplateInitInfoParam.toString()");
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
        Integer numLJIIJ = defaultNLEIdVEIndexMapperLJJI.LJIIJ(uuid);
        if (numLJIIJ != null && (iAddInfoStickerTemplate = numLJIIJ.intValue()) >= 0) {
            vEEditor.setInfoStickerTemplateParams(iAddInfoStickerTemplate, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            vEEditor.refreshCurrentFrame();
        } else {
            JSONArray jSONArray4 = new JSONArray();
            ArrayList<NLEResourceNode> arrayListLJ = nLESegmentTextTemplate.LJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJ, "segment.fonts");
            Iterator<NLEResourceNode> it2 = arrayListLJ.iterator();
            while (it2.hasNext()) {
                NLEResourceNode next2 = it2.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("resource_id", next2.LJFF());
                jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, next2.LJ());
                jSONArray4.put(jSONObject3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"depend_resource_list\":");
            sb.append(jSONArray4);
            sb.append('}');
            iAddInfoStickerTemplate = vEEditor.addInfoStickerTemplate(strLJ, StringBuilderCache.release(sb));
            vEEditor.setInfoStickerTemplateParams(iAddInfoStickerTemplate, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            vEEditor.refreshCurrentFrame();
            if (iAddInfoStickerTemplate < 0) {
                return;
            }
        }
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
        String uuid2 = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
        defaultNLEIdVEIndexMapperLJJI2.LJIJJLI(Integer.valueOf(iAddInfoStickerTemplate), uuid2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.vesdk.VEEditor r18, com.bytedance.ies.nle.editor_jni.NLETrackSlot r19, com.bytedance.ies.nle.editor_jni.NLETrackSlot r20) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor.LJIIJ(com.ss.android.vesdk.VEEditor, com.bytedance.ies.nle.editor_jni.NLETrackSlot, com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }

    public final void LJIIJJI(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentVideo nLESegmentVideo) throws Exception {
        String str;
        int iIntValue;
        int iIntValue2;
        NLEStyCanvas canvasStyle = nLESegmentVideo.getCanvasStyle();
        if (canvasStyle == null) {
            return;
        }
        VECanvasFilterParam vECanvasFilterParam = new VECanvasFilterParam();
        vECanvasFilterParam.filterDurationType = 1;
        NLECanvasType nLECanvasTypeLJIIJ = canvasStyle.LJIIJ();
        if (nLECanvasTypeLJIIJ != null) {
            int i = C1095950eW6.LIZIZ[nLECanvasTypeLJIIJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.VIDEOFRAME.ordinal();
                            vECanvasFilterParam.radius = (int) canvasStyle.LIZJ();
                        }
                    } else {
                        vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.IMAGE.ordinal();
                        vECanvasFilterParam.imagePath = canvasStyle.LJIIIIZZ().LJ();
                    }
                } else {
                    vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.GRADIENT_COLOR.ordinal();
                    vECanvasFilterParam.gradientTopColor = (int) canvasStyle.LJIIIZ();
                    vECanvasFilterParam.gradientBottomColor = (int) canvasStyle.LJII();
                }
                str = "canvas blend";
            } else {
                vECanvasFilterParam.sourceType = VECanvasFilterParam.SourceType.COLOR.ordinal();
                vECanvasFilterParam.color = (int) canvasStyle.LJI();
                str = "color_canvas";
            }
            vECanvasFilterParam.enableAntialiasing = canvasStyle.LIZIZ();
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
            int iIntValue3 = 0;
            if (defaultNLEIdVEIndexMapperLJJI.LJIILIIL(uuid, vECanvasFilterParam, str) == null) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                String uuid2 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                String uuid3 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                Integer numLJIILLIIL = defaultNLEIdVEIndexMapperLJJI3.LJIILLIIL(uuid3);
                if (numLJIILLIIL == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = numLJIILLIIL.intValue();
                }
                defaultNLEIdVEIndexMapperLJJI2.LJIL(uuid2, vECanvasFilterParam, str, Integer.valueOf(vEEditor.addTrackFilter(0, iIntValue2, vECanvasFilterParam)));
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
            String uuid4 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
            Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI4.LJIIJJI(uuid4);
            if (numLJIIJJI == null) {
                iIntValue = 0;
            } else {
                iIntValue = numLJIIJJI.intValue();
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
            String uuid5 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
            Integer numLJIILIIL = defaultNLEIdVEIndexMapperLJJI5.LJIILIIL(uuid5, vECanvasFilterParam, str);
            if (numLJIILIIL != null) {
                iIntValue3 = numLJIILIIL.intValue();
            }
            int iUpdateTrackClipFilter = vEEditor.updateTrackClipFilter(iIntValue, iIntValue3, vECanvasFilterParam);
            if (iUpdateTrackClipFilter != 0) {
                TransmitHandler transmitHandler = C1098040eZT.a;
                C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotVideoCanvas error from ve : ", Integer.valueOf(iUpdateTrackClipFilter)));
                return;
            }
            return;
        }
        throw new Exception("not support this canvas type");
    }

    public final void LJIIL(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentVideo nLESegmentVideo) {
        float[] fArr;
        int iIntValue;
        int iIntValue2;
        NLEStyClip clip = nLESegmentVideo.getClip();
        int iIntValue3 = 0;
        if (clip == null) {
            NLEStyCrop crop = nLESegmentVideo.getCrop();
            if (crop == null) {
                return;
            } else {
                fArr = new float[]{crop.LIZJ(), crop.LJI(), crop.LJ(), crop.LJIIIIZZ(), crop.LIZIZ(), crop.LJFF(), crop.LIZLLL(), crop.LJII()};
            }
        } else {
            fArr = new float[]{(clip.LIZJ().LIZIZ() * 0.5f) + 0.5f, ((-clip.LIZJ().LIZJ()) * 0.5f) + 0.5f, (clip.LJ().LIZIZ() * 0.5f) + 0.5f, ((-clip.LJ().LIZJ()) * 0.5f) + 0.5f, (clip.LIZIZ().LIZIZ() * 0.5f) + 0.5f, ((-clip.LIZIZ().LIZJ()) * 0.5f) + 0.5f, (clip.LIZLLL().LIZIZ() * 0.5f) + 0.5f, ((-clip.LIZLLL().LIZJ()) * 0.5f) + 0.5f};
        }
        VEVideoCropFilterParam vEVideoCropFilterParam = new VEVideoCropFilterParam();
        vEVideoCropFilterParam.cropNodesCoord = fArr;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
        if (defaultNLEIdVEIndexMapperLJJI.LJIILIIL(uuid, vEVideoCropFilterParam, "crop filter") == null) {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
            String uuid2 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
            String uuid3 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
            Integer numLJIILLIIL = defaultNLEIdVEIndexMapperLJJI3.LJIILLIIL(uuid3);
            if (numLJIILLIIL == null) {
                iIntValue2 = 0;
            } else {
                iIntValue2 = numLJIILLIIL.intValue();
            }
            defaultNLEIdVEIndexMapperLJJI2.LJIL(uuid2, vEVideoCropFilterParam, "crop filter", Integer.valueOf(vEEditor.addTrackFilter(0, iIntValue2, vEVideoCropFilterParam)));
        }
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
        String uuid4 = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
        Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI4.LJIIJJI(uuid4);
        if (numLJIIJJI == null) {
            iIntValue = 0;
        } else {
            iIntValue = numLJIIJJI.intValue();
        }
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
        String uuid5 = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
        Integer numLJIILIIL = defaultNLEIdVEIndexMapperLJJI5.LJIILIIL(uuid5, vEVideoCropFilterParam, "crop filter");
        if (numLJIILIIL != null) {
            iIntValue3 = numLJIILIIL.intValue();
        }
        int iUpdateTrackClipFilter = vEEditor.updateTrackClipFilter(iIntValue, iIntValue3, vEVideoCropFilterParam);
        TransmitHandler transmitHandler = C1098040eZT.a;
        float[] fArr2 = vEVideoCropFilterParam.cropNodesCoord;
        Intrinsics.checkNotNullExpressionValue(fArr2, "cropFilterParam.cropNodesCoord");
        C1098040eZT.LIZIZ(iUpdateTrackClipFilter, "NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotVideoCrop: ", ArraysKt___ArraysKt.toList(fArr2)));
        if (iUpdateTrackClipFilter != 0) {
            C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotVideoCrop error from ve : ", Integer.valueOf(iUpdateTrackClipFilter)));
        }
    }

    public final void LJII(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLEFilter nLEFilter) {
        String strLIZLLL;
        NLEResourceNode nLEResourceNodeLIZJ;
        String strLJ;
        int iIntValue;
        int i;
        int i2;
        int iIntValue2;
        NLESegmentFilter nLESegmentFilterLJJJJ = nLEFilter.LJJJJ();
        if (nLESegmentFilterLJJJJ == null || (strLIZLLL = nLESegmentFilterLJJJJ.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        int iIntValue3 = -1;
        int iUpdateTrackClipFilter = 0;
        if (Intrinsics.areEqual(strLIZLLL, NLEEditorJniJNI.NLEFilterName_getHSL())) {
            NLESegmentHSLFilter nLESegmentHSLFilterLJIILIIL = NLESegmentHSLFilter.LJIILIIL(nLEFilter.LJJJJ());
            if (nLESegmentHSLFilterLJIILIIL != null) {
                HslParam hslParam = new HslParam();
                NLEHSLColorType nLEHSLColorTypeLJIILJJIL = nLESegmentHSLFilterLJIILIIL.LJIILJJIL();
                if (nLEHSLColorTypeLJIILJJIL == null) {
                    i = -1;
                } else {
                    i = C1095950eW6.LIZJ[nLEHSLColorTypeLJIILJJIL.ordinal()];
                }
                switch (i) {
                    case 2:
                        i2 = 1;
                        break;
                    case 3:
                        i2 = 2;
                        break;
                    case 4:
                        i2 = 3;
                        break;
                    case 5:
                        i2 = 4;
                        break;
                    case 6:
                        i2 = 5;
                        break;
                    case 7:
                        i2 = 6;
                        break;
                    case 8:
                        i2 = 7;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                hslParam.colorType = i2;
                double d = 100;
                hslParam.hslValue = new int[]{(int) (nLESegmentHSLFilterLJIILIIL.LJIILL() * d), (int) (nLESegmentHSLFilterLJIILIIL.LJIIZILJ() * d), (int) (nLESegmentHSLFilterLJIILIIL.LJIILLIIL() * d)};
                VEColorHslFilterParam vEColorHslFilterParam = new VEColorHslFilterParam();
                vEColorHslFilterParam.hslParamArrayList.add(hslParam);
                vEColorHslFilterParam.version = 1;
                vEColorHslFilterParam.type = 0;
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                String uuid = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                String strLIZLLL2 = nLESegmentHSLFilterLJIILIIL.LIZLLL();
                Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "segment.filterName");
                if (defaultNLEIdVEIndexMapperLJJI.LJIILIIL(uuid, vEColorHslFilterParam, strLIZLLL2) == null) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
                    String uuid2 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
                    String strLIZLLL3 = nLESegmentHSLFilterLJIILIIL.LIZLLL();
                    Intrinsics.checkNotNullExpressionValue(strLIZLLL3, "segment.filterName");
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                    String uuid3 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                    Integer numLJIILLIIL = defaultNLEIdVEIndexMapperLJJI3.LJIILLIIL(uuid3);
                    if (numLJIILLIIL == null) {
                        iIntValue2 = 0;
                    } else {
                        iIntValue2 = numLJIILLIIL.intValue();
                    }
                    defaultNLEIdVEIndexMapperLJJI2.LJIL(uuid2, vEColorHslFilterParam, strLIZLLL3, Integer.valueOf(vEEditor.addTrackFilter(0, iIntValue2, vEColorHslFilterParam)));
                }
                if (nLETrackSlot.LJJLIIIJILLIZJL().getClassType() == NLEClassType.VIDEO) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
                    String uuid4 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
                    Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI4.LJIIJJI(uuid4);
                    if (numLJIIJJI != null) {
                        iIntValue3 = numLJIIJJI.intValue();
                    }
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
                String uuid5 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
                String strLIZLLL4 = nLEFilter.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(strLIZLLL4, "filter.segment.filterName");
                Integer numLJIILIIL = defaultNLEIdVEIndexMapperLJJI5.LJIILIIL(uuid5, vEColorHslFilterParam, strLIZLLL4);
                if (numLJIILIIL != null) {
                    iUpdateTrackClipFilter = numLJIILIIL.intValue();
                }
                iUpdateTrackClipFilter = vEEditor.updateTrackClipFilter(iIntValue3, iUpdateTrackClipFilter, vEColorHslFilterParam);
            }
        } else {
            NLESegmentFilter nLESegmentFilterLJJJJ2 = nLEFilter.LJJJJ();
            if (nLESegmentFilterLJJJJ2 != null && (nLEResourceNodeLIZJ = nLESegmentFilterLJJJJ2.LIZJ()) != null && (strLJ = nLEResourceNodeLIZJ.LJ()) != null && strLJ.length() != 0) {
                VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                NLESegmentFilter nLESegmentFilterLJJJJ3 = nLEFilter.LJJJJ();
                Intrinsics.checkNotNullExpressionValue(nLESegmentFilterLJJJJ3, "filter.segment");
                vEAmazingFilterParam.path = LJIL(nLESegmentFilterLJJJJ3);
                NLESegmentFilter nLESegmentFilterLJJJJ4 = nLEFilter.LJJJJ();
                Intrinsics.checkNotNullExpressionValue(nLESegmentFilterLJJJJ4, "filter.segment");
                vEAmazingFilterParam.param = LJIJJLI(nLESegmentFilterLJJJJ4);
                NLESegmentFilter nLESegmentFilterLJJJJ5 = nLEFilter.LJJJJ();
                Intrinsics.checkNotNullExpressionValue(nLESegmentFilterLJJJJ5, "filter.segment");
                vEAmazingFilterParam.flag = Intrinsics.areEqual(nLESegmentFilterLJJJJ5.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getLUT()) ? 1 : 0;
                vEAmazingFilterParam.order = nLEFilter.LJIILJJIL();
                vEAmazingFilterParam.filterDurationType = 1;
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
                String uuid6 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
                String strLIZLLL5 = nLEFilter.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(strLIZLLL5, "filter.segment.filterName");
                if (defaultNLEIdVEIndexMapperLJJI6.LJIILIIL(uuid6, vEAmazingFilterParam, strLIZLLL5) == null) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI7 = LJJI();
                    String uuid7 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid7, "slot.uuid");
                    String strLIZLLL6 = nLEFilter.LJJJJ().LIZLLL();
                    Intrinsics.checkNotNullExpressionValue(strLIZLLL6, "filter.segment.filterName");
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI8 = LJJI();
                    String uuid8 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid8, "slot.uuid");
                    Integer numLJIILLIIL2 = defaultNLEIdVEIndexMapperLJJI8.LJIILLIIL(uuid8);
                    if (numLJIILLIIL2 == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = numLJIILLIIL2.intValue();
                    }
                    defaultNLEIdVEIndexMapperLJJI7.LJIL(uuid7, vEAmazingFilterParam, strLIZLLL6, Integer.valueOf(vEEditor.addTrackFilter(0, iIntValue, vEAmazingFilterParam)));
                }
                if (nLETrackSlot.LJJLIIIJILLIZJL().getClassType() == NLEClassType.VIDEO) {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI9 = LJJI();
                    String uuid9 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid9, "slot.uuid");
                    Integer numLJIIJJI2 = defaultNLEIdVEIndexMapperLJJI9.LJIIJJI(uuid9);
                    if (numLJIIJJI2 != null) {
                        iIntValue3 = numLJIIJJI2.intValue();
                    }
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI10 = LJJI();
                String uuid10 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid10, "slot.uuid");
                String strLIZLLL7 = nLEFilter.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(strLIZLLL7, "filter.segment.filterName");
                Integer numLJIILIIL2 = defaultNLEIdVEIndexMapperLJJI10.LJIILIIL(uuid10, vEAmazingFilterParam, strLIZLLL7);
                if (numLJIILIIL2 != null) {
                    iUpdateTrackClipFilter = numLJIILIIL2.intValue();
                }
                iUpdateTrackClipFilter = vEEditor.updateTrackClipFilter(iIntValue3, iUpdateTrackClipFilter, vEAmazingFilterParam);
            }
        }
        TransmitHandler transmitHandler = C1098040eZT.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrUpdateSlotFilter ret: ");
        sb.append(iUpdateTrackClipFilter);
        sb.append(", filterName: ");
        sb.append(strLIZLLL);
        C1098040eZT.LIZIZ(iUpdateTrackClipFilter, "NLEMediaJ", StringBuilderCache.release(sb));
        if (iUpdateTrackClipFilter != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addOrUpdateSlotFilter  error from ve, ret: ");
            sb2.append(iUpdateTrackClipFilter);
            sb2.append(", filterName: ");
            sb2.append(strLIZLLL);
            C1098040eZT.LIZLLL("NLEMediaJ", StringBuilderCache.release(sb2));
        }
    }

    public final int LJJIIJZLJL(VEEditor vEEditor, NLETrack nLETrack, NLETrackSlot nLETrackSlot) {
        int iIntValue;
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResType nLEResTypeLJIIIIZZ2;
        String strLJ;
        int iIntValue2;
        int iIntValue3 = 0;
        String strLJ2 = null;
        if (NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast == null) {
                if (NLESegmentSticker.LIZ(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                    if (NLESegmentTextTemplate.LIZJ(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                        if (NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                            NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(nLETrackSlot.LJJLIIIJILLIZJL());
                            if (nLESegmentComposerFilterLJIILL == null) {
                                NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL = NLESegmentHDRFilter.LJIILIIL(nLETrackSlot.LJJLIIIJILLIZJL());
                                if (nLESegmentHDRFilterLJIILIIL == null) {
                                    if (NLESegmentTimeEffect.LIZ(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                                        return -204;
                                    }
                                    LJIJ(vEEditor, nLETrackSlot);
                                    return 4;
                                }
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                                String uuid = nLETrackSlot.getUUID();
                                Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                                Integer numLJIIIZ = defaultNLEIdVEIndexMapperLJJI.LJIIIZ(uuid);
                                if (numLJIIIZ == null) {
                                    iIntValue2 = 0;
                                } else {
                                    iIntValue2 = numLJIIIZ.intValue();
                                }
                                if (Intrinsics.areEqual(nLESegmentHDRFilterLJIILIIL.LIZLLL(), NLEEditorJniJNI.NLEFilterName_getLENS_HDR())) {
                                    VELensHdrFilterParam vELensHdrFilterParam = new VELensHdrFilterParam();
                                    vELensHdrFilterParam.filterPath = "";
                                    vELensHdrFilterParam.intensity = nLESegmentHDRFilterLJIILIIL.LJFF();
                                    vEEditor.updateTrackFilterParam(iIntValue2, vELensHdrFilterParam);
                                    return 2;
                                }
                                int iDeleteFilters = vEEditor.deleteFilters(new int[]{iIntValue2});
                                TransmitHandler transmitHandler = C1098040eZT.a;
                                C1098040eZT.LIZIZ(iDeleteFilters, "NLEMediaJ", Intrinsics.stringPlus("incrementDeleteHDRFilter, ret=", Integer.valueOf(iDeleteFilters)));
                                return 2;
                            }
                            C1095860eVx c1095860eVx = (C1095860eVx) this.LJIJJ.getValue();
                            c1095860eVx.getClass();
                            NLEResourceNode nLEResourceNodeLIZJ = nLESegmentComposerFilterLJIILL.LIZJ();
                            if (nLEResourceNodeLIZJ != null && (strLJ = nLEResourceNodeLIZJ.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                                VEComposerFilterParam vEComposerFilterParam = new VEComposerFilterParam();
                                vEComposerFilterParam.autoDump = true;
                                String[] strArr = new String[1];
                                NLEResourceNode nLEResourceNodeLIZJ2 = nLESegmentComposerFilterLJIILL.LIZJ();
                                if (nLEResourceNodeLIZJ2 != null) {
                                    strLJ2 = nLEResourceNodeLIZJ2.LJ();
                                }
                                strArr[0] = strLJ2;
                                vEComposerFilterParam.removeComposerNodes(strArr);
                                Integer numLJIIIIZZ = c1095860eVx.LIZ.LJIIIIZZ(C1095860eVx.LIZ(nLESegmentComposerFilterLJIILL));
                                VEEditor vEEditorLIZIZ = c1095860eVx.LIZIZ();
                                if (numLJIIIIZZ != null) {
                                    iIntValue3 = numLJIIIIZZ.intValue();
                                }
                                int iUpdateTrackFilterParam = vEEditorLIZIZ.updateTrackFilterParam(iIntValue3, vEComposerFilterParam);
                                if (iUpdateTrackFilterParam != 0) {
                                    TransmitHandler transmitHandler2 = C1098040eZT.a;
                                    C1098040eZT.LJFF("NLEDebugUtils", Intrinsics.stringPlus("replaceGlobalComposerFilter error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
                                }
                            }
                            return 2;
                        }
                        LJIIZILJ(vEEditor, nLETrackSlot);
                        return 2;
                    }
                    LJJII().LIZIZ(nLETrackSlot);
                    return 2;
                }
                LJJII().LIZIZ(nLETrackSlot);
                return 2;
            }
            String slotId = nLETrackSlot.getUUID();
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
            Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
            Integer numLJII = defaultNLEIdVEIndexMapperLJJI2.LJII(slotId);
            if (numLJII != null) {
                iIntValue3 = numLJII.intValue();
            }
            NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
            if (aVFile == null) {
                nLEResTypeLJIIIIZZ = null;
            } else {
                nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
            }
            if (nLEResTypeLJIIIIZZ == NLEResType.ALGORITHM_MV_AUDIO) {
                if (iIntValue3 != vEEditor.getMVBackgroundAudioTrackIndex()) {
                    int iDeleteAudioTrack = vEEditor.deleteAudioTrack(iIntValue3);
                    LJJI().LIZIZ(iIntValue3, NLETrackType.AUDIO);
                    LJJI().LJIJI(null, slotId);
                    TransmitHandler transmitHandler3 = C1098040eZT.a;
                    C1098040eZT.LIZIZ(iDeleteAudioTrack, "NLEMediaJ", Intrinsics.stringPlus("incrementDeleteAudioTrack, ret=", Integer.valueOf(iDeleteAudioTrack)));
                }
                return 1;
            }
            NLEResourceAV aVFile2 = nLESegmentAudioDynamicCast.getAVFile();
            if (aVFile2 == null) {
                nLEResTypeLJIIIIZZ2 = null;
            } else {
                nLEResTypeLJIIIIZZ2 = aVFile2.LJIIIIZZ();
            }
            if (nLEResTypeLJIIIIZZ2 == NLEResType.MUSIC_MV_AUDIO) {
                return 1;
            }
            if (iIntValue3 == vEEditor.getMVBackgroundAudioTrackIndex()) {
                LJJI().LJIJI(null, slotId);
                vEEditor.setVolume(vEEditor.getMVBackgroundAudioTrackIndex(), 1, 0.0f);
                return 1;
            }
            int iDeleteAudioTrack2 = vEEditor.deleteAudioTrack(iIntValue3, true);
            TransmitHandler transmitHandler4 = C1098040eZT.a;
            C1098040eZT.LIZIZ(iDeleteAudioTrack2, "NLEMediaJ", Intrinsics.stringPlus("incrementDeleteAudioTrack, ret=", Integer.valueOf(iDeleteAudioTrack2)));
            if (iDeleteAudioTrack2 >= 0) {
                LJJI().LIZ(slotId);
                LJJI().LIZIZ(iIntValue3, NLETrackType.AUDIO);
                LJJI().LJIJI(null, slotId);
            }
            return 4;
        }
        if (!nLETrack.LJJLIIIJ()) {
            return -204;
        }
        String slotId2 = nLETrackSlot.getUUID();
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
        Intrinsics.checkNotNullExpressionValue(slotId2, "slotId");
        Integer numLJIIJJI = defaultNLEIdVEIndexMapperLJJI3.LJIIJJI(slotId2);
        if (numLJIIJJI == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIJJI.intValue();
        }
        int iDeleteClip = vEEditor.deleteClip(0, iIntValue);
        TransmitHandler transmitHandler5 = C1098040eZT.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incrementSlotDelete, deleteClip, index = ");
        sb.append(iIntValue);
        sb.append(", ret = ");
        sb.append(iDeleteClip);
        C1098040eZT.LIZIZ(iDeleteClip, "NLEMediaJ", StringBuilderCache.release(sb));
        if (iDeleteClip < 0) {
            C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("incrementSlotDelete, deleteClip error from ve : ", Integer.valueOf(iDeleteClip)));
        }
        LJJI().LJJI(null, slotId2);
        LJJI().LJIIL().remove(iIntValue);
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
        String uuid2 = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
        defaultNLEIdVEIndexMapperLJJI4.getClass();
        defaultNLEIdVEIndexMapperLJJI4.LJIILL().remove(uuid2);
        List<VEClipParam> allClips = vEEditor.getAllClips(0, 0);
        if (allClips != null && allClips.isEmpty()) {
            LJJI().LIZIZ(0, NLETrackType.VIDEO);
        }
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.android.vesdk.VEEditor r20, com.bytedance.ies.nle.editor_jni.NLETrack r21, com.bytedance.ies.nle.editor_jni.NLETrackSlot r22, com.bytedance.ies.nle.editor_jni.NLESegmentVideo r23) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor.LJIILIIL(com.ss.android.vesdk.VEEditor, com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETrackSlot, com.bytedance.ies.nle.editor_jni.NLESegmentVideo):void");
    }

    public final int LJJIIJ(VEEditor vEEditor, NLETrack nLETrack, NLETrackSlot nLETrackSlot, Integer num, List<? extends NLETrackSlot> list) throws Exception {
        String strLJ;
        int iLJIIIZ;
        int iLIZJ;
        int size;
        NLETrackSlot next;
        long jLJIIJJI;
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResType nLEResTypeLJIIIIZZ2;
        String strLJ2;
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        String strLJ3 = null;
        if (nLESegmentVideoDynamicCast == null) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast == null) {
                if (NLESegmentSticker.LIZ(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
                    NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(nLETrackSlot.LJJLIIIJILLIZJL());
                    if (nLESegmentTextTemplateLIZJ == null) {
                        NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentEffectLIZLLL == null) {
                            NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(nLETrackSlot.LJJLIIIJILLIZJL());
                            if (nLESegmentComposerFilterLJIILL == null) {
                                NLESegmentHDRFilter nLESegmentHDRFilterLJIILIIL = NLESegmentHDRFilter.LJIILIIL(nLETrackSlot.LJJLIIIJILLIZJL());
                                if (nLESegmentHDRFilterLJIILIIL == null) {
                                    NLESegmentHSLFilter nLESegmentHSLFilterLJIILIIL = NLESegmentHSLFilter.LJIILIIL(nLETrackSlot.LJJLIIIJILLIZJL());
                                    if (nLESegmentHSLFilterLJIILIIL == null) {
                                        NLESegmentFilter nLESegmentFilterLIZ = NLESegmentFilter.LIZ(nLETrackSlot.LJJLIIIJILLIZJL());
                                        if (nLESegmentFilterLIZ == null) {
                                            return -203;
                                        }
                                        LIZ(vEEditor, nLETrackSlot, nLESegmentFilterLIZ);
                                        return 2;
                                    }
                                    LIZJ(vEEditor, nLETrackSlot, nLESegmentHSLFilterLJIILIIL);
                                    return 2;
                                }
                                LIZIZ(vEEditor, nLETrackSlot, nLESegmentHDRFilterLJIILIIL);
                                return 2;
                            }
                            C1095860eVx c1095860eVx = (C1095860eVx) this.LJIJJ.getValue();
                            c1095860eVx.getClass();
                            VEComposerFilterParam vEComposerFilterParam = new VEComposerFilterParam();
                            vEComposerFilterParam.autoDump = true;
                            int iLIZ = C1095860eVx.LIZ(nLESegmentComposerFilterLJIILL);
                            Integer numLJIIIIZZ = c1095860eVx.LIZ.LJIIIIZZ(iLIZ);
                            if (numLJIIIIZZ == null) {
                                numLJIIIIZZ = Integer.valueOf(c1095860eVx.LIZIZ().addTrackFilter(0, 0, vEComposerFilterParam));
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = c1095860eVx.LIZ;
                                if (numLJIIIIZZ == null) {
                                    defaultNLEIdVEIndexMapper.LJIIJ.remove(Integer.valueOf(iLIZ));
                                } else {
                                    defaultNLEIdVEIndexMapper.LJIIJ.put(Integer.valueOf(iLIZ), numLJIIIIZZ);
                                }
                                vEComposerFilterParam.setComposerMode(1, 0);
                                c1095860eVx.LIZIZ().updateTrackFilterParam(numLJIIIIZZ.intValue(), vEComposerFilterParam);
                            }
                            c1095860eVx.LIZJ(nLESegmentComposerFilterLJIILL, vEComposerFilterParam, numLJIIIIZZ.intValue());
                            return 2;
                        }
                        LJIIIIZZ(vEEditor, nLETrackSlot, nLESegmentEffectLIZLLL);
                        return 2;
                    }
                    LJIIIZ(vEEditor, nLETrackSlot, nLESegmentTextTemplateLIZJ);
                    return 2;
                }
                LJJII().LIZ(nLETrack, nLETrackSlot, null);
                return 2;
            }
            NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
            if (aVFile == null) {
                nLEResTypeLJIIIIZZ = null;
            } else {
                nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
            }
            if (nLEResTypeLJIIIIZZ == NLEResType.ALGORITHM_MV_AUDIO) {
                LJJIL(nLETrackSlot);
                NLEResourceAV aVFile2 = nLESegmentAudioDynamicCast.getAVFile();
                if (aVFile2 == null) {
                    strLJ2 = null;
                } else {
                    strLJ2 = aVFile2.LJ();
                }
                int iUpdateMVBackgroundAudioTrack2 = vEEditor.updateMVBackgroundAudioTrack2(strLJ2, C724860SOr.LIZ(nLESegmentAudioDynamicCast.getTimeClipStart()), C724860SOr.LIZ(nLESegmentAudioDynamicCast.getTimeClipEnd()));
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
                String uuid = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
                defaultNLEIdVEIndexMapperLJJI.LJIJI(Integer.valueOf(iUpdateMVBackgroundAudioTrack2), uuid);
            }
            NLEResourceAV aVFile3 = nLESegmentAudioDynamicCast.getAVFile();
            if (aVFile3 == null) {
                nLEResTypeLJIIIIZZ2 = null;
            } else {
                nLEResTypeLJIIIIZZ2 = aVFile3.LJIIIIZZ();
            }
            if (nLEResTypeLJIIIIZZ2 == NLEResType.MUSIC_MV_AUDIO) {
                NLEResourceAV aVFile4 = nLESegmentAudioDynamicCast.getAVFile();
                if (aVFile4 != null) {
                    strLJ3 = aVFile4.LJ();
                }
                vEEditor.updateMVBackgroundAudioTrack(strLJ3, C724860SOr.LIZ(nLESegmentAudioDynamicCast.getTimeClipStart()), C724860SOr.LIZ(nLESegmentAudioDynamicCast.getTimeClipEnd()));
            }
            LJFF(vEEditor, nLETrackSlot, nLESegmentAudioDynamicCast, null, null);
            LJ(vEEditor, nLETrackSlot, nLESegmentAudioDynamicCast);
            LIZLLL(vEEditor, nLETrackSlot, nLESegmentAudioDynamicCast);
            ArrayList<NLEFilter> arrayListLJJJLZIJ = nLETrackSlot.LJJJLZIJ();
            if (arrayListLJJJLZIJ != null) {
                Iterator<NLEFilter> it = arrayListLJJJLZIJ.iterator();
                while (it.hasNext()) {
                    NLEFilter it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    LJII(vEEditor, nLETrackSlot, it2);
                }
            }
            return 1;
        }
        if (!nLETrack.LJJLIIIJ()) {
            return -203;
        }
        NLEResourceAV aVFile5 = nLESegmentVideoDynamicCast.getAVFile();
        VEClipSourceParam vEClipSourceParam = new VEClipSourceParam();
        if (aVFile5 == null || (strLJ = aVFile5.LJ()) == null) {
            strLJ = "";
        }
        vEClipSourceParam.clipFilePath = strLJ;
        if (aVFile5 == null) {
            iLJIIIZ = -1;
        } else {
            iLJIIIZ = (int) aVFile5.LJIIIZ();
        }
        vEClipSourceParam.clipWidth = iLJIIIZ;
        if (aVFile5 == null) {
            iLIZJ = -1;
        } else {
            iLIZJ = (int) aVFile5.LIZJ();
        }
        vEClipSourceParam.clipHeight = iLIZJ;
        VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
        vEClipTimelineParam.trimIn = C724860SOr.LIZ(nLESegmentVideoDynamicCast.getTimeClipStart());
        vEClipTimelineParam.trimOut = C724860SOr.LIZ(nLESegmentVideoDynamicCast.getTimeClipEnd());
        double absSpeed = nLESegmentVideoDynamicCast.getAbsSpeed();
        Intrinsics.checkNotNullExpressionValue(nLESegmentVideoDynamicCast.getCurveSpeedPoints(), "nleSegmentVideo.curveSpeedPoints");
        if (!r0.isEmpty()) {
            float[] fArr = new float[nLESegmentVideoDynamicCast.getCurveSpeedPoints().size()];
            float[] fArr2 = new float[nLESegmentVideoDynamicCast.getCurveSpeedPoints().size()];
            ArrayList<NLEPoint> curveSpeedPoints = nLESegmentVideoDynamicCast.getCurveSpeedPoints();
            Intrinsics.checkNotNullExpressionValue(curveSpeedPoints, "nleSegmentVideo.curveSpeedPoints");
            Iterator<NLEPoint> it3 = curveSpeedPoints.iterator();
            int i = 0;
            while (it3.hasNext()) {
                NLEPoint next2 = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLEPoint nLEPoint = next2;
                fArr[i] = nLEPoint.LIZIZ();
                fArr2[i] = nLEPoint.LIZJ();
                i = i2;
            }
            vEClipTimelineParam.speed = absSpeed;
            vEClipTimelineParam.curveSpeedPointX = fArr;
            vEClipTimelineParam.curveSpeedPointY = fArr2;
        } else {
            Intrinsics.checkNotNullExpressionValue(nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints(), "nleSegmentVideo.seqCurveSpeedPoints");
            if (!r0.isEmpty()) {
                float[] fArr3 = new float[nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints().size()];
                float[] fArr4 = new float[nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints().size()];
                ArrayList<NLEPoint> seqCurveSpeedPoints = nLESegmentVideoDynamicCast.getSeqCurveSpeedPoints();
                Intrinsics.checkNotNullExpressionValue(seqCurveSpeedPoints, "nleSegmentVideo.seqCurveSpeedPoints");
                Iterator<NLEPoint> it4 = seqCurveSpeedPoints.iterator();
                int i3 = 0;
                while (it4.hasNext()) {
                    NLEPoint next3 = it4.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NLEPoint nLEPoint2 = next3;
                    fArr3[i3] = nLEPoint2.LIZIZ();
                    fArr4[i3] = nLEPoint2.LIZJ();
                    i3 = i4;
                }
                vEClipTimelineParam.speed = absSpeed * nLESegmentVideoDynamicCast.getCurveAveSpeed();
                vEClipTimelineParam.curveSpeedPointX = fArr3;
                vEClipTimelineParam.curveSpeedPointY = fArr4;
            } else {
                vEClipTimelineParam.speed = absSpeed;
            }
        }
        if (num != null) {
            size = num.intValue();
        } else if (list != null) {
            if (LJJI().LJIIL().isEmpty()) {
                size = 0;
            } else {
                size = LJJI().LJIIL().size();
                Iterator<String> it5 = LJJI().LJIIL().iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    String next4 = it5.next();
                    Iterator<? extends NLETrackSlot> it6 = list.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            next = it6.next();
                            if (Intrinsics.areEqual(next.getUUID(), next4)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrackSlot nLETrackSlot2 = next;
                    long jLIZIZ = nLETrackSlot.LIZIZ();
                    if (nLETrackSlot2 == null) {
                        jLJIIJJI = -1;
                    } else {
                        jLJIIJJI = nLETrackSlot2.LJIIJJI();
                    }
                    if (jLIZIZ <= jLJIIJJI && nLETrackSlot.LIZIZ() >= 0) {
                        size = i5;
                        break;
                    }
                    if (i5 == size - 1) {
                        break;
                    }
                    i5++;
                }
                size = -1;
            }
        } else {
            size = -1;
        }
        int iInsertClip = vEEditor.insertClip(0, size, vEClipSourceParam, vEClipTimelineParam);
        if (iInsertClip < 0) {
            TransmitHandler transmitHandler = C1098040eZT.a;
            C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("incrementSlotAdd, insertClip error from ve : ", Integer.valueOf(iInsertClip)));
        }
        String slotId = nLETrackSlot.getUUID();
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        defaultNLEIdVEIndexMapperLJJI2.LJJI(0, slotId);
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
        defaultNLEIdVEIndexMapperLJJI3.getClass();
        defaultNLEIdVEIndexMapperLJJI3.LJIIL().add(size, slotId);
        LJIIJJI(vEEditor, nLETrackSlot, nLESegmentVideoDynamicCast);
        LJIILIIL(vEEditor, nLETrack, nLETrackSlot, nLESegmentVideoDynamicCast);
        LJIIL(vEEditor, nLETrackSlot, nLESegmentVideoDynamicCast);
        LJFF(vEEditor, nLETrackSlot, nLESegmentVideoDynamicCast, null, null);
        LJ(vEEditor, nLETrackSlot, nLESegmentVideoDynamicCast);
        ArrayList<NLEFilter> arrayListLJJJLZIJ2 = nLETrackSlot.LJJJLZIJ();
        if (arrayListLJJJLZIJ2 != null) {
            Iterator<NLEFilter> it7 = arrayListLJJJLZIJ2.iterator();
            while (it7.hasNext()) {
                NLEFilter it8 = it7.next();
                Intrinsics.checkNotNullExpressionValue(it8, "it");
                LJII(vEEditor, nLETrackSlot, it8);
            }
        }
        LJIIJ(vEEditor, nLETrackSlot, null);
        return 4;
    }

    public final void LJFF(VEEditor vEEditor, NLETrackSlot nLETrackSlot, NLESegmentAudio nLESegmentAudio, NLETrackSlot nLETrackSlot2, NLESegmentAudio nLESegmentAudio2) {
        int iIntValue;
        NLEResType nLEResTypeLJIIIIZZ;
        int iUpdateTrackFilterParam;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        NLESegmentMask nLESegmentMaskLJJJI;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        boolean z;
        float volume = nLESegmentAudio.getVolume();
        if (this.LJI != Scene.MV) {
            if (nLETrackSlot2 != null && nLESegmentAudio2 != null) {
                if (volume == nLESegmentAudio2.getVolume()) {
                    return;
                }
            } else if (volume == 1.0f) {
                return;
            }
        }
        ArrayList<NLETrackSlot> arrayListLJJL = nLETrackSlot.LJJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJL, "slot.keyframes");
        Iterator<NLETrackSlot> it = arrayListLJJL.iterator();
        while (it.hasNext()) {
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast != null) {
                nLESegmentVideoDynamicCast.setVolume(volume);
                if (volume == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                nLESegmentVideoDynamicCast.setEnableAudio(!z);
            }
        }
        C1095890eW0 c1095890eW0 = (C1095890eW0) this.LJIILLIIL.getValue();
        c1095890eW0.getClass();
        ArrayList<NLETrackSlot> arrayListLJJL2 = nLETrackSlot.LJJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJL2, "slot.keyframes");
        Iterator<NLETrackSlot> it2 = arrayListLJJL2.iterator();
        while (it2.hasNext()) {
            NLETrackSlot it3 = it2.next();
            Intrinsics.checkNotNullExpressionValue(it3, "it");
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = c1095890eW0.LIZ;
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "slot.uuid");
            Integer numLJIIJJI = defaultNLEIdVEIndexMapper.LJIIJJI(uuid);
            if (numLJIIJJI == null) {
                iIntValue6 = -1;
            } else {
                iIntValue6 = numLJIIJJI.intValue();
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = c1095890eW0.LIZ;
            String uuid2 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "slot.uuid");
            Integer numLJIILLIIL = defaultNLEIdVEIndexMapper2.LJIILLIIL(uuid2);
            if (numLJIILLIIL == null) {
                iIntValue7 = -1;
            } else {
                iIntValue7 = numLJIILLIIL.intValue();
            }
            int iLIZ = C724860SOr.LIZ(it3.LJIIJJI() + nLETrackSlot.LJIIJJI());
            NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) it3.LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast2 == null) {
                nLESegmentVideoDynamicCast2 = null;
            } else {
                String strLIZ = C1095900eW1.LIZ(nLESegmentVideoDynamicCast2, it3, "canvas blend", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper3 = c1095890eW0.LIZ;
                String uuid3 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid3, "slot.uuid");
                Integer numLJIILIIL = defaultNLEIdVEIndexMapper3.LJIILIIL(uuid3, new VEVideoTransformFilterParam(), "canvas blend");
                if (numLJIILIIL != null) {
                    int iIntValue10 = numLJIILIIL.intValue();
                    int keyFrameParam = c1095890eW0.LIZ().setKeyFrameParam(iIntValue10, iIntValue6, iLIZ, strLIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setKeyFrameParam video trackInd=");
                    sb.append(iIntValue7);
                    sb.append(", filter=");
                    sb.append(iIntValue10);
                    sb.append(", clipIndex=");
                    sb.append(iIntValue6);
                    sb.append(", keyTime=");
                    sb.append(iLIZ);
                    sb.append(", json=");
                    sb.append(strLIZ);
                    sb.append(", res=");
                    sb.append(keyFrameParam);
                    StringBuilderCache.release(sb);
                }
                String strLIZ2 = C1095900eW1.LIZ(nLESegmentVideoDynamicCast2, it3, "audio volume filter", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper4 = c1095890eW0.LIZ;
                String uuid4 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid4, "slot.uuid");
                Integer numLJIILIIL2 = defaultNLEIdVEIndexMapper4.LJIILIIL(uuid4, new VEAudioVolumeFilterParam(), "audio volume filter");
                if (numLJIILIIL2 != null) {
                    c1095890eW0.LIZ().setKeyFrameParam(numLJIILIIL2.intValue(), iIntValue6, iLIZ, strLIZ2);
                }
            }
            if (nLESegmentVideoDynamicCast2 == null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) it3.LJJLIIIJILLIZJL())) != null) {
                String strLIZ3 = C1095900eW1.LIZ(nLESegmentAudioDynamicCast, it3, "audio volume filter", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper5 = c1095890eW0.LIZ;
                String uuid5 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid5, "slot.uuid");
                Integer numLJIILIIL3 = defaultNLEIdVEIndexMapper5.LJIILIIL(uuid5, new VEAudioVolumeFilterParam(), "audio volume filter");
                if (numLJIILIIL3 != null) {
                    int keyFrameParam2 = c1095890eW0.LIZ().setKeyFrameParam(numLJIILIIL3.intValue(), -1, iLIZ, strLIZ3);
                    if (keyFrameParam2 != 0) {
                        TransmitHandler transmitHandler = C1098040eZT.a;
                        C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setAudioKeyFrame NLESegmentAudio error from ve : ", Integer.valueOf(keyFrameParam2)));
                    }
                }
            }
            ArrayList<NLEMask> arrayListLJJLIIIJJI = it3.LJJLIIIJJI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJJI, "keyframe.masks");
            NLEMask nLEMask = (NLEMask) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJJI);
            if (nLEMask != null && (nLESegmentMaskLJJJI = nLEMask.LJJJI()) != null) {
                String strLIZ4 = C1095900eW1.LIZ(nLESegmentMaskLJJJI, it3, "mask_filter", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper6 = c1095890eW0.LIZ;
                String uuid6 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid6, "slot.uuid");
                Integer numLJIILIIL4 = defaultNLEIdVEIndexMapper6.LJIILIIL(uuid6, new VEAmazingFilterParam(), "mask_filter");
                if (numLJIILIIL4 != null) {
                    c1095890eW0.LIZ().setKeyFrameParam(numLJIILIIL4.intValue(), iIntValue6, iLIZ, strLIZ4);
                }
            }
            NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(it3.LJJLIIIJILLIZJL());
            if (nLESegmentTextStickerLJIIIZ != null) {
                String strLIZ5 = C1095900eW1.LIZ(nLESegmentTextStickerLJIIIZ, it3, "sticker_text", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper7 = c1095890eW0.LIZ;
                String uuid7 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid7, "slot.uuid");
                Integer numLJIIJ = defaultNLEIdVEIndexMapper7.LJIIJ(uuid7);
                if (numLJIIJ == null) {
                    iIntValue9 = -1;
                } else {
                    iIntValue9 = numLJIIJ.intValue();
                }
                c1095890eW0.LIZ().setKeyFrameParam(iIntValue9, -1, iLIZ, strLIZ5);
                nLESegmentTextStickerLJIIIZ.toString();
            }
            NLESegment nLESegmentLIZ = NLESegmentSticker.LIZ(it3.LJJLIIIJILLIZJL());
            if (nLESegmentLIZ != null || (nLESegmentLIZ = NLESegmentTextTemplate.LIZJ(it3.LJJLIIIJILLIZJL())) != null) {
                String strLIZ6 = C1095900eW1.LIZ(nLESegmentLIZ, it3, "sticker_info", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper8 = c1095890eW0.LIZ;
                String uuid8 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid8, "slot.uuid");
                Integer numLJIIJ2 = defaultNLEIdVEIndexMapper8.LJIIJ(uuid8);
                if (numLJIIJ2 == null) {
                    iIntValue8 = -1;
                } else {
                    iIntValue8 = numLJIIJ2.intValue();
                }
                c1095890eW0.LIZ().setKeyFrameParam(iIntValue8, -1, iLIZ, strLIZ6);
                nLESegmentLIZ.toString();
            }
            if (NLESegmentFilter.LIZ(it3.LJJLIIIJILLIZJL()) != null) {
                ArrayList<NLEFilter> arrayListLJJJLZIJ = it3.LJJJLZIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJJLZIJ, "keyframe.filters");
                Iterator<NLEFilter> it4 = arrayListLJJJLZIJ.iterator();
                while (it4.hasNext()) {
                    NLESegmentFilter segment = it4.next().LJJJJ();
                    Intrinsics.checkNotNullExpressionValue(segment, "segment");
                    String strLIZ7 = C1095900eW1.LIZ(segment, it3, "filter", c1095890eW0.LIZLLL, null, true);
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper9 = c1095890eW0.LIZ;
                    String uuid9 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid9, "slot.uuid");
                    Integer numLJIIIZ = defaultNLEIdVEIndexMapper9.LJIIIZ(uuid9);
                    if (numLJIIIZ != null) {
                        c1095890eW0.LIZ().setKeyFrameParam(numLJIIIZ.intValue(), -1, iLIZ, strLIZ7);
                    }
                }
                if (Unit.INSTANCE == null) {
                }
            }
            ArrayList<NLEFilter> arrayListLJJJLZIJ2 = it3.LJJJLZIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJJLZIJ2, "keyframe.filters");
            Iterator<NLEFilter> it5 = arrayListLJJJLZIJ2.iterator();
            while (it5.hasNext()) {
                NLEFilter next = it5.next();
                NLESegmentFilter segment2 = next.LJJJJ();
                Intrinsics.checkNotNullExpressionValue(segment2, "segment");
                String strLIZ8 = C1095900eW1.LIZ(segment2, it3, "filter", c1095890eW0.LIZLLL, null, true);
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper10 = c1095890eW0.LIZ;
                String uuid10 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid10, "slot.uuid");
                VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                String strLIZLLL = next.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(strLIZLLL, "it.segment.filterName");
                Integer numLJIILIIL5 = defaultNLEIdVEIndexMapper10.LJIILIIL(uuid10, vEAmazingFilterParam, strLIZLLL);
                if (numLJIILIIL5 != null) {
                    int iIntValue11 = numLJIILIIL5.intValue();
                    TransmitHandler transmitHandler2 = C1098040eZT.a;
                    C1098040eZT.LIZJ("NLEKeyframe", "setFilterKeyFrame, filterIndex = " + iIntValue11 + ", filterJson = " + strLIZ8);
                    c1095890eW0.LIZ().setKeyFrameParam(iIntValue11, iIntValue6, iLIZ, strLIZ8);
                }
            }
        }
        VEAudioVolumeFilterParam vEAudioVolumeFilterParam = new VEAudioVolumeFilterParam();
        vEAudioVolumeFilterParam.volume = volume;
        int i = !(nLESegmentAudio instanceof NLESegmentVideo) ? 1 : 0;
        if (i == 0) {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI = LJJI();
            String uuid11 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid11, "slot.uuid");
            Integer numLJIIJJI2 = defaultNLEIdVEIndexMapperLJJI.LJIIJJI(uuid11);
            if (numLJIIJJI2 == null) {
                iIntValue3 = 0;
            } else {
                iIntValue3 = numLJIIJJI2.intValue();
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI2 = LJJI();
            String uuid12 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid12, "slot.uuid");
            if (defaultNLEIdVEIndexMapperLJJI2.LJIILIIL(uuid12, vEAudioVolumeFilterParam, "audio volume filter") == null) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI3 = LJJI();
                String uuid13 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid13, "slot.uuid");
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI4 = LJJI();
                String uuid14 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid14, "slot.uuid");
                Integer numLJIILLIIL2 = defaultNLEIdVEIndexMapperLJJI4.LJIILLIIL(uuid14);
                if (numLJIILLIIL2 == null) {
                    iIntValue5 = 0;
                } else {
                    iIntValue5 = numLJIILLIIL2.intValue();
                }
                defaultNLEIdVEIndexMapperLJJI3.LJIL(uuid13, vEAudioVolumeFilterParam, "audio volume filter", Integer.valueOf(vEEditor.addTrackFilter(i, iIntValue5, vEAudioVolumeFilterParam)));
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI5 = LJJI();
            String uuid15 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid15, "slot.uuid");
            Integer numLJIILIIL6 = defaultNLEIdVEIndexMapperLJJI5.LJIILIIL(uuid15, vEAudioVolumeFilterParam, "audio volume filter");
            if (numLJIILIIL6 == null) {
                iIntValue4 = 0;
            } else {
                iIntValue4 = numLJIILIIL6.intValue();
            }
            iUpdateTrackFilterParam = vEEditor.updateTrackClipFilter(iIntValue3, iIntValue4, vEAudioVolumeFilterParam);
        } else {
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI6 = LJJI();
            String uuid16 = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid16, "slot.uuid");
            Integer numLJII = defaultNLEIdVEIndexMapperLJJI6.LJII(uuid16);
            if (numLJII == null) {
                iIntValue = 0;
            } else {
                iIntValue = numLJII.intValue();
            }
            NLEResourceAV aVFile = nLESegmentAudio.getAVFile();
            if (aVFile == null) {
                nLEResTypeLJIIIIZZ = null;
            } else {
                nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
            }
            if (nLEResTypeLJIIIIZZ != NLEResType.ALGORITHM_MV_AUDIO && nLEResTypeLJIIIIZZ != NLEResType.MUSIC_MV_AUDIO && iIntValue != vEEditor.getMVBackgroundAudioTrackIndex()) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI7 = LJJI();
                String uuid17 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid17, "slot.uuid");
                if (defaultNLEIdVEIndexMapperLJJI7.LIZLLL(vEAudioVolumeFilterParam, uuid17) == null) {
                    int iAddTrackFilter = vEEditor.addTrackFilter(i, iIntValue, vEAudioVolumeFilterParam);
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI8 = LJJI();
                    String uuid18 = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid18, "slot.uuid");
                    defaultNLEIdVEIndexMapperLJJI8.LJIIZILJ(uuid18, vEAudioVolumeFilterParam, Integer.valueOf(iAddTrackFilter));
                }
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapperLJJI9 = LJJI();
                String uuid19 = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid19, "slot.uuid");
                Integer numLIZLLL = defaultNLEIdVEIndexMapperLJJI9.LIZLLL(vEAudioVolumeFilterParam, uuid19);
                if (numLIZLLL == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = numLIZLLL.intValue();
                }
                iUpdateTrackFilterParam = vEEditor.updateTrackFilterParam(iIntValue2, vEAudioVolumeFilterParam);
            } else {
                if (vEEditor.setVolume(iIntValue, 1, volume)) {
                    return;
                }
                iUpdateTrackFilterParam = -1;
                TransmitHandler transmitHandler3 = C1098040eZT.a;
                C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotAudioVolume error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
            }
        }
        if (iUpdateTrackFilterParam == 0) {
            return;
        }
        TransmitHandler transmitHandler32 = C1098040eZT.a;
        C1098040eZT.LIZLLL("NLEMediaJ", Intrinsics.stringPlus("addOrUpdateSlotAudioVolume error from ve : ", Integer.valueOf(iUpdateTrackFilterParam)));
    }
}
