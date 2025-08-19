package com.ss.android.ugc.asve.editor.nlepro.operate.audio;

import X.AbstractC712450RqK;
import X.C712030Rpe;
import X.C712660Rqf;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioAddOperation extends AbstractC712450RqK {
    public final AudioParams LIZIZ;
    public final boolean LIZJ;
    public NLEPlayerState LIZLLL;

    @Override // X.AbstractC712450RqK
    public final void LIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIIIZZ().prepare();
        if (this.LIZLLL == NLEPlayerState.STARTED) {
            nleSession.LJIIIIZZ().play();
        }
    }

    @Override // X.AbstractC712450RqK
    public final void LIZIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        NLEPlayerState nLEPlayerStateState = nleSession.LJIIIIZZ().state();
        this.LIZLLL = nLEPlayerStateState;
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            nleSession.LJIIIIZZ().pause();
        }
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        NLETrack nLETrackLJJJJI;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        LJFF(" 2.add track start ");
        AudioParams audioParams = this.LIZIZ;
        ALambdaS954S0100000_17 aLambdaS954S0100000_17 = new ALambdaS954S0100000_17(this, 0);
        boolean z = true;
        if (this.LIZJ) {
            nLETrackLJJJJI = new NLETrack();
            C712030Rpe.LJIL(nLETrackLJJJJI, audioParams.LIZ.name());
            nLETrackLJJJJI.LJJIJLIJ(0L);
            nLETrackLJJJJI.LJJIII(-2L);
        } else {
            nLETrackLJJJJI = nleEditor.LJIIIZ().LJJJJI("AudioTrackType", audioParams.LIZ.name());
            if (nLETrackLJJJJI == null) {
                nLETrackLJJJJI = new NLETrack();
                C712030Rpe.LJIL(nLETrackLJJJJI, audioParams.LIZ.name());
                nLETrackLJJJJI.LJJIJLIJ(0L);
                nLETrackLJJJJI.LJJIII(-2L);
            } else {
                z = false;
            }
        }
        NLETrackSlot nLETrackSlotLJII = LJII(nLETrackLJJJJI, audioParams);
        if (z) {
            nleEditor.LJIIIZ().LJJJI(nLETrackLJJJJI);
        }
        aLambdaS954S0100000_17.invoke(nLETrackLJJJJI, nLETrackSlotLJII);
    }

    public AudioAddOperation(AudioParams params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        this.LIZJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
        if (params.LIZIZ != null) {
        } else {
            throw new IllegalArgumentException("MusicBgmOperation.filePath can not be null");
        }
    }

    public static NLETrackSlot LJII(NLETrack track, AudioParams params) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(params, "params");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIJ(NLEResType.AUDIO);
        nLEResourceAV.LJIILJJIL(params.LIZIZ);
        String str = params.LJIIL;
        if (str != null && str.length() != 0) {
            nLEResourceAV.LJJIII(params.LJIIL);
        }
        nLESegmentAudio.setAVFile(nLEResourceAV);
        nLETrackSlot.LJLIIL(nLESegmentAudio);
        new C712660Rqf(params);
        C712660Rqf.LJII(nLETrackSlot, params);
        track.LJJJJ(nLETrackSlot);
        return nLETrackSlot;
    }
}
