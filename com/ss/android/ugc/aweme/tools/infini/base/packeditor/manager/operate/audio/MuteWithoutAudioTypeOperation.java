package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712020Rpd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MuteWithoutAudioTypeOperation extends BaseOperation {
    public final int LIZLLL;

    public MuteWithoutAudioTypeOperation(int i) {
        this.LIZLLL = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init mute without type: ");
        sb.append(i);
        sb.append(' ');
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LJFF(" 2.mute start without type: " + this.LIZLLL + ' ');
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            try {
                Intrinsics.checkNotNull(nLETrack);
                String strLIZIZ = C712020Rpd.LIZIZ(nLETrack);
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                objCreateFailure = AudioParams.Type.valueOf(strLIZIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.au.MuteWithoutAudioTypeOperation", "exenle", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Intrinsics.checkNotNull(nLETrack);
            if (!C712020Rpd.LJIILIIL(nLETrack) && !C712020Rpd.LJIIL(nLETrack)) {
                z = false;
            } else {
                z = true;
            }
            int i = this.LIZLLL;
            if (i != 0) {
                if (i == 1) {
                    if (!nLETrack.LJJLIIIJ()) {
                        List<AudioParams.Type> list = AudioParams.LJIJ;
                        if (CollectionsKt___CollectionsKt.contains(AudioParams.LJIJI, objCreateFailure) || z) {
                        }
                    }
                    arrayList.add(next);
                }
            } else if (!nLETrack.LJJLIIIJ()) {
                List<AudioParams.Type> list2 = AudioParams.LJIJ;
                if (!CollectionsKt___CollectionsKt.contains(AudioParams.LJIJ, objCreateFailure) || z) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it3.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                nLESegmentAudioDynamicCast.setVolume(0.0f);
            }
        }
    }
}
