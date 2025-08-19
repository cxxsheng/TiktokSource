package com.ss.android.ugc.aweme.servicimpl;

import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecorationApplyHooker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class ClipTrimDecorationApplyHookerImpl implements ClipTrimDecorationApplyHooker {
    public static volatile ClipTrimDecorationApplyHookerImpl LIZ;

    public static ClipTrimDecorationApplyHookerImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ClipTrimDecorationApplyHookerImpl.class) {
                if (LIZ == null) {
                    LIZ = new ClipTrimDecorationApplyHookerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecorationApplyHooker
    public final void LIZ(NLETrackSlot clip, ClipTrimDecoration decoration) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResType nLEResTypeLJIIIIZZ;
        long duration;
        Intrinsics.checkNotNullParameter(clip, "clip");
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().trimVideoNeedVerify() && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) clip.LJJLIIIJILLIZJL())) != null) {
            NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
            if (aVFile != null) {
                nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
            } else {
                nLEResTypeLJIIIIZZ = null;
            }
            if (nLEResTypeLJIIIIZZ == NLEResType.VIDEO) {
                NLEResourceAV aVFile2 = nLESegmentVideoDynamicCast.getAVFile();
                if (aVFile2 != null) {
                    duration = aVFile2.getDuration();
                } else {
                    duration = -1;
                }
                if (duration <= (decoration.getEndTimeInTrack() - decoration.getStartTimeInTrack()) * 1000 || (decoration.getEndTimeInTrack() - decoration.getStartTimeInTrack()) * 1000 >= IExternalService.Companion.getOrDefault$default(r10, null, 1, null).abTestService().getTrimVideoMinDurationUs()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ClipTrimDecorationApplyHookerImpl$applyToClip$1$1(decoration, nLESegmentVideoDynamicCast, null), 2, null);
            }
        }
    }
}
