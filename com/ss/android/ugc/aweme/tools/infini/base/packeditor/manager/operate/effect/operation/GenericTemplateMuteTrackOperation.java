package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C709960RmJ;
import X.C711680Rp5;
import X.C712020Rpd;
import X.C713920Rsh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GenericTemplateMuteTrackOperation extends BaseOperation {
    public final C711680Rp5 LIZLLL;

    public GenericTemplateMuteTrackOperation(C711680Rp5 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZLLL = status;
    }

    public final NLETrack LJIIIIZZ(NLEModel nLEModel) {
        Integer numValueOf;
        NLETrack next;
        String uuid;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            numValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJLJ() == NLETrackType.AUDIO) {
                    Intrinsics.checkNotNull(nLETrack);
                    if (C712020Rpd.LJIIL(nLETrack)) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MuteTrack findTemplateBgmTrack ");
        if (nLETrack2 != null) {
            uuid = nLETrack2.getUUID();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(' ');
        if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null) {
            numValueOf = Integer.valueOf(arrayListLJJLIIIJLLLLLLLZ.size());
        }
        sb.append(numValueOf);
        LJFF(StringBuilderCache.release(sb));
        return nLETrack2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (!VolumeAdjustmentOpt.LIZ()) {
            return;
        }
        boolean z = this.LIZLLL.LIZ;
        if (LJIIIIZZ(nleModel) == null) {
            LJFF("无模板BGM轨道");
            LJIIIZ(z, nleModel);
            return;
        }
        if (((C713920Rsh) VolumeAdjustmentOpt.LIZIZ.getValue()).LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("有模板BGM轨道-v1 ：静音模板配乐-BGM ");
            sb.append(z);
            sb.append(" 其他:");
            sb.append(this.LIZLLL.LIZIZ);
            LJFF(StringBuilderCache.release(sb));
            LJIIIZ(this.LIZLLL.LIZIZ, nleModel);
            NLETrack nLETrackLJIIIIZZ = LJIIIIZZ(nleModel);
            if (nLETrackLJIIIIZZ != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJIIIIZZ.LJJLIIIJLLLLLLLZ()) != null) {
                Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it.hasNext()) {
                    NLETrackSlot next = it.next();
                    Intrinsics.checkNotNull(next);
                    LJIIJ(next, z);
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("有模板BGM轨道-v2 ：静音模板配乐-ALL ");
        sb2.append(z);
        LJFF(StringBuilderCache.release(sb2));
        LJIIIZ(z, nleModel);
    }

    public final void LJIIIZ(boolean z, NLEModel nLEModel) {
        Iterator<T> it = C709960RmJ.LIZJ().LIZ(nLEModel).iterator();
        while (it.hasNext()) {
            LJIIJ((NLETrackSlot) it.next(), z);
        }
    }

    public final void LJIIJ(NLETrackSlot nLETrackSlot, boolean z) {
        boolean z2;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        float fFloatValue;
        if (C712020Rpd.LJI(nLETrackSlot) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSlotMuteStatus ");
        sb.append(nLETrackSlot.getUUID());
        sb.append(" mute:");
        sb.append(z);
        sb.append(" isMuted:");
        sb.append(z2);
        LJFF(StringBuilderCache.release(sb));
        if (z != z2 && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null) {
            Float fLJIIJJI = C712020Rpd.LJIIJJI(nLETrackSlot);
            if (z) {
                if (fLJIIJJI == null) {
                    C712020Rpd.LJJ(nLETrackSlot, Float.valueOf(nLESegmentAudioDynamicCast.getVolume()));
                }
                nLETrackSlot.setExtra("slot_mute_flag", ProfileManager.VERSION);
                nLESegmentAudioDynamicCast.setVolume(0.0f);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MuteTrack MuteSlot ");
                sb2.append(nLETrackSlot.getUUID());
                LJFF(StringBuilderCache.release(sb2));
                return;
            }
            if (fLJIIJJI != null && fLJIIJJI.floatValue() > 0.0f) {
                fFloatValue = fLJIIJJI.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            nLETrackSlot.setExtra("slot_mute_flag", null);
            C712020Rpd.LJJ(nLETrackSlot, Float.valueOf(fFloatValue));
            nLESegmentAudioDynamicCast.setVolume(nLESegmentAudioDynamicCast.getInitialVolume() * fFloatValue);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MuteTrack UnMuteSlot ");
            sb3.append(nLETrackSlot.getUUID());
            sb3.append(": volumeMultipleFactor:");
            sb3.append(fLJIIJJI);
            sb3.append(" factor:");
            sb3.append(fFloatValue);
            sb3.append(" result:");
            sb3.append(nLESegmentAudioDynamicCast.getVolume());
            LJFF(StringBuilderCache.release(sb3));
        }
    }
}
