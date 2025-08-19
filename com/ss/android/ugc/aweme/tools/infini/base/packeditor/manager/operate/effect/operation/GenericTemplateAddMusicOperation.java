package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C1098190eZi;
import X.C712020Rpd;
import X.C712700Rqj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.NPPresetBindingUtil;
import com.bytedance.ies.nle.editor_jni.NLEAudioTrackType;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackBusinessType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GenericTemplateAddMusicOperation extends BaseOperation {
    public final C712700Rqj LIZLLL;
    public final NPPreset LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        String str;
        String str2;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        C712700Rqj c712700Rqj = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateBGM executeNLE ");
        NLETrack nLETrack = null;
        if (c712700Rqj != null) {
            str = c712700Rqj.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        LJFF(StringBuilderCache.release(sb));
        if (c712700Rqj != null && (str2 = c712700Rqj.LIZ) != null && str2.length() != 0) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NLETrack next = it.next();
                NLETrack nLETrack2 = next;
                if (nLETrack2.LJJLJ() == NLETrackType.AUDIO) {
                    Intrinsics.checkNotNull(nLETrack2);
                    if (C712020Rpd.LJIIL(nLETrack2)) {
                        nLETrack = next;
                        break;
                    }
                }
            }
            NLETrack nLETrack3 = nLETrack;
            if (nLETrack3 == null) {
                ToolsLogger toolsLogger = ToolsLogger.LIZ;
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TemplateBGM addTemplateBGMLocal ");
                sb2.append(c712700Rqj.LIZ);
                toolsLogger.LIZ(c1098190eZi, StringBuilderCache.release(sb2));
                NLETrack nLETrack4 = new NLETrack();
                nLETrack4.LJLIIIL(NLETrackBusinessType.TEMPLATE);
                nLETrack4.LJLI(NLEAudioTrackType.BGM_TEMPLATE);
                nLETrack4.LJLIIL(NLETrackType.AUDIO);
                nLETrack4.setExtra("local_added_music_track", ProfileManager.VERSION);
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                long duration = 0;
                while (it2.hasNext()) {
                    duration += it2.next().getDuration();
                }
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
                NLEResourceAV nLEResourceAV = new NLEResourceAV();
                nLEResourceAV.LJIJ(NLEResType.AUDIO);
                nLEResourceAV.LJIILLIIL(c712700Rqj.LIZIZ);
                nLEResourceAV.LJIIJJI(duration);
                nLEResourceAV.LJIILJJIL(c712700Rqj.LIZ);
                nLESegmentAudio.setAVFile(nLEResourceAV);
                nLESegmentAudio.setTimeClipStart(0L);
                nLESegmentAudio.setTimeClipEnd(duration);
                nLESegmentAudio.setKeepTone(true);
                nLESegmentAudio.setInitialVolume(1.0f);
                nLESegmentAudio.setVolume(1.0f);
                nLETrackSlot.LJLIIL(nLESegmentAudio);
                nLETrackSlot.LJJIJLIJ(0L);
                nLETrackSlot.LJJIII(duration);
                nLETrack4.LJJJJ(nLETrackSlot);
                nleModel.LJJJI(nLETrack4);
                NPPreset nPPreset = this.LJ;
                if (nPPreset == null) {
                    ToolsLogger.LIZ.LIZIZ(C1098190eZi.LIZIZ, "TemplateBGM bind error no npPreset");
                } else {
                    NPPresetBindingUtil.bindPreset(nPPreset, nLETrack4);
                }
                ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("TemplateBGM addTemplateBGMLocal done: ");
                sb3.append(nLETrackSlot.getUUID());
                toolsLogger2.LIZ(c1098190eZi2, StringBuilderCache.release(sb3));
                return;
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrack3.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ2);
            if (nLETrackSlot2 != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL())) != null) {
                nLESegmentAudioDynamicCast.getAVFile().LJIILJJIL(c712700Rqj.LIZ);
                nLESegmentAudioDynamicCast.getAVFile().LJIILLIIL(c712700Rqj.LIZIZ);
                ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("TemplateBGM replaceTemplateBGMResource done: ");
                sb4.append(nLETrackSlot2.getUUID());
                sb4.append(' ');
                sb4.append(nLESegmentAudioDynamicCast.getVolume());
                toolsLogger3.LIZ(c1098190eZi3, StringBuilderCache.release(sb4));
            }
        }
    }

    public GenericTemplateAddMusicOperation(C712700Rqj c712700Rqj, NPPreset nPPreset) {
        this.LIZLLL = c712700Rqj;
        this.LJ = nPPreset;
    }
}
