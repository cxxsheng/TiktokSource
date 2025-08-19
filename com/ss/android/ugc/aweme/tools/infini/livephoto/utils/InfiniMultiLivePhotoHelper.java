package com.ss.android.ugc.aweme.tools.infini.livephoto.utils;

import X.C2276561Dwx;
import X.C753000TYx;
import X.C761940Tnx;
import X.C789340Ur3;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMultiLivePhotoHelper extends InfiniSingleLivePhotoHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMultiLivePhotoHelper(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniSingleLivePhotoHelper, X.InterfaceC730000SdX
    public final Pair LIZIZ(InterfaceC741680SwN pack, int i) {
        boolean z;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniPackLivePhotoData livePhotoData2 = pack.getData().getLivePhotoData();
        if (livePhotoData2 != null && livePhotoData2.getMode() == i) {
            z = true;
        } else {
            z = false;
        }
        if (z || (livePhotoData = pack.getData().getLivePhotoData()) == null || !livePhotoData.checkValid()) {
            return null;
        }
        livePhotoData.setMode(i);
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides livephoto changeType infoStickerDuration:");
        sb.append(0L);
        ToolsLogUtil.i(c761940Tnx, StringBuilderCache.release(sb));
        return LIZ(pack, i, LIZJ(0L, null));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniSingleLivePhotoHelper, X.InterfaceC730000SdX
    public final Pair<List<CanvasClip>, List<String>> LIZ(InterfaceC741680SwN pack, int i, Integer num) {
        ClipTransformDecoration clipTransformDecoration;
        ClipCropDecoration clipCropDecoration;
        Object next;
        Pair pair;
        Object next2;
        Pair pair2;
        Integer numValueOf;
        String videoSource;
        int i2;
        boolean z;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniPackLivePhotoData livePhotoData = pack.getData().getLivePhotoData();
        String imageSource = null;
        if (livePhotoData == null || !livePhotoData.checkValid()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pack.getEditor().LJIIJ().LLJ().iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC732090Sgu) it.next()).LJJIJIIJI());
        }
        Map<String, INLEDecoration> mapLJIIL = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ())).LJIIL();
        Object objLIZ = C789340Ur3.LIZ(mapLJIIL, AFLambdaS422S0000000_9.get$arr$(76));
        if (objLIZ instanceof ClipTransformDecoration) {
            clipTransformDecoration = (ClipTransformDecoration) objLIZ;
        } else {
            clipTransformDecoration = null;
        }
        Object objLIZ2 = C789340Ur3.LIZ(mapLJIIL, AFLambdaS431S0000000_18.get$arr$(11));
        if (objLIZ2 instanceof ClipCropDecoration) {
            clipCropDecoration = (ClipCropDecoration) objLIZ2;
        } else {
            clipCropDecoration = null;
        }
        Iterator<T> it2 = pack.getData().getOriginDataList().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
        if (infiniClipOriginalData != null) {
            pair = TuplesKt.to(Integer.valueOf(infiniClipOriginalData.getOriginWidth()), Integer.valueOf(infiniClipOriginalData.getOriginHeight()));
        } else {
            pair = null;
        }
        Iterator<T> it3 = pack.getData().getOriginDataList().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (((InfiniClipOriginalData) next2).getType() == InfiniResourceMode.VIDEO) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) next2;
        if (infiniClipOriginalData2 != null) {
            pair2 = TuplesKt.to(Integer.valueOf(infiniClipOriginalData2.getOriginWidth()), Integer.valueOf(infiniClipOriginalData2.getOriginHeight()));
        } else {
            pair2 = null;
        }
        Pair pairLIZIZ = C2276561Dwx.LIZIZ(LJI());
        ArrayList arrayList2 = new ArrayList();
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = new StringBuilder("livephoto replaceTrack livePhotoModel.mode:");
        InfiniPackLivePhotoData livePhotoData2 = pack.getData().getLivePhotoData();
        if (livePhotoData2 != null) {
            numValueOf = Integer.valueOf(livePhotoData2.getMode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", videoSource:");
        InfiniPackLivePhotoData livePhotoData3 = pack.getData().getLivePhotoData();
        if (livePhotoData3 != null) {
            videoSource = livePhotoData3.getVideoSource();
        } else {
            videoSource = null;
        }
        sb.append(videoSource);
        sb.append(", imageSource:");
        InfiniPackLivePhotoData livePhotoData4 = pack.getData().getLivePhotoData();
        if (livePhotoData4 != null) {
            imageSource = livePhotoData4.getImageSource();
        }
        sb.append(imageSource);
        ToolsLogUtil.i(c761940Tnx, sb.toString());
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    arrayList2.add(InfiniSingleLivePhotoHelper.LIZLLL(this, livePhotoData, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, null, num, false, null, 288));
                }
            } else {
                VEUtils.VEVideoFileInfo vEVideoFileInfo = VEUtils.getVEVideoFileInfo(livePhotoData.getVideoSource());
                ToolsLogUtil.i(c761940Tnx, "slides livephoto replaceTrack LOOP_MODE no music videoInfo:" + vEVideoFileInfo);
                if (vEVideoFileInfo != null) {
                    i4 = vEVideoFileInfo.duration;
                } else {
                    i4 = 0;
                }
                int i5 = i4 / 3;
                if ((i4 * 2) - Math.min(i5, this.e) < C753000TYx.LIZ() && i4 > 0) {
                    int iLIZ = C753000TYx.LIZ();
                    int iMin = Math.min(this.e, i5);
                    int i6 = 0;
                    while (iLIZ > i4) {
                        int i7 = i6 + 1;
                        int i8 = i6 * i4;
                        arrayList2.add(LJ(livePhotoData, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo, Integer.valueOf(i8), true, null));
                        iLIZ = (iLIZ - i4) + iMin;
                        if (iLIZ < i4) {
                            arrayList2.add(LJ(livePhotoData, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo, Integer.valueOf(i8 + i4), false, null));
                        }
                        i6 = i7;
                    }
                    ToolsLogUtil.i(C761940Tnx.LIZIZ, "livephoto replaceTrack LIVE_MODE addTimes:" + i6);
                } else {
                    arrayList2.add(LJ(livePhotoData, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo, null, true, null));
                    arrayList2.add(LJ(livePhotoData, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo, Integer.valueOf(i4), false, null));
                }
            }
        } else {
            VEUtils.VEVideoFileInfo vEVideoFileInfo2 = VEUtils.getVEVideoFileInfo(livePhotoData.getVideoSource());
            if (vEVideoFileInfo2 != null) {
                i2 = vEVideoFileInfo2.duration;
            } else {
                i2 = 0;
            }
            if (i2 < C753000TYx.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            ToolsLogUtil.i(c761940Tnx, "slides livephoto replaceTrack LIVE_MODE videoInfo:" + vEVideoFileInfo2);
            NLECanvasClip nLECanvasClipLJ = LJ(livePhotoData, pairLIZIZ, pair2, clipTransformDecoration, clipCropDecoration, vEVideoFileInfo2, null, z ^ true, null);
            arrayList2.add(nLECanvasClipLJ);
            if (z) {
                if (vEVideoFileInfo2 != null) {
                    i3 = vEVideoFileInfo2.duration;
                } else {
                    i3 = 0;
                }
                arrayList2.add(InfiniSingleLivePhotoHelper.LIZLLL(this, livePhotoData, pairLIZIZ, pair, clipTransformDecoration, clipCropDecoration, Integer.valueOf(i3), null, false, Integer.valueOf((C753000TYx.LIZ() - nLECanvasClipLJ.getDuration()) + Math.min(LivePhotoEditExperiments.getValue(), nLECanvasClipLJ.getDuration() / 3) + CameraPositionSearchWaitTime.DEFAULT), 64));
            }
        }
        return TuplesKt.to(arrayList2, arrayList);
    }
}
