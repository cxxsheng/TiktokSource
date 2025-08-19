package com.ss.android.ugc.aweme.publish;

import X.AbstractC752550TXe;
import X.C0IR4;
import X.C0SVV;
import X.C1900290zRQ;
import X.C1G59;
import X.C20726415wp;
import X.C715500RvF;
import X.C724860SOr;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nlemediajava.utils.MediaUtil;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class OptimizedInfiniEditSceneSaveAllPackToVideoTask extends InfiniEditSceneSaveAllPackToVideoTask {
    public CallbackRunnable _d_p;
    public final boolean y;

    @Override // com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask
    public final boolean LJJI() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask
    public final Object LJJII(CreationData creationData, Continuation<? super AbstractC752550TXe> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1(cancellableContinuationImpl, this, creationData, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0188 A[PHI: r2
      0x0188: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:53:0x0186, B:51:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask.LJIJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask
    public final String LJIJJ(CreationData creationData, String str) {
        String strLIZIZ;
        List listLIZ;
        long start;
        int iLJ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        AVMusic music = creationData.getEditorData().getAudioData().getMusic();
        Intrinsics.checkNotNull(music);
        String strLIZ = RhythmMusicUtil.LIZ(music.extra);
        if (strLIZ != null && (strLIZIZ = C1900290zRQ.LIZIZ(strLIZ)) != null && (listLIZ = C0SVV.LIZ(strLIZIZ)) != null) {
            AVMusic music2 = creationData.getEditorData().getAudioData().getMusic();
            Intrinsics.checkNotNull(music2);
            String str2 = music2.path;
            MediaUtil mediaUtil = MediaUtil.LIZ;
            Intrinsics.checkNotNull(str2);
            C0IR4 c0ir4LIZ = MediaUtil.LIZ(str2);
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
            for (InfiniPackData infiniPackData : packData) {
                if (InfiniPackDataReviewerExtKt.LJJI(infiniPackData)) {
                    iLJ = (int) InfiniPackDataReviewerExtKt.LJ(infiniPackData);
                } else {
                    iLJ = -1;
                }
                arrayList.add(Integer.valueOf(iLJ));
            }
            List listLJJ = InfiniEditSceneSaveAllPackToVideoTask.LJJ(c0ir4LIZ.LIZ, creationData.getEditorData().getPackData().size(), listLIZ, arrayList);
            List<InfiniPackData> packData2 = creationData.getEditorData().getPackData();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData2, 10));
            Iterator<T> it = packData2.iterator();
            while (it.hasNext()) {
                String nleString = ((InfiniPackData) it.next()).getNleString();
                Intrinsics.checkNotNull(nleString);
                arrayList2.add(nleString);
            }
            NLEEditor nLEEditorLIZ = C715500RvF.LIZ(arrayList2, listLJJ);
            NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
            NLETrack nLETrack = new NLETrack();
            long jLIZIZ = C724860SOr.LIZIZ(c0ir4LIZ.LIZ);
            nLETrack.LJLIL(false);
            nLETrack.LJLIIL(NLETrackType.AUDIO);
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIJ(NLEResType.AUDIO);
            nLEResourceAV.LJIIJJI(jLIZIZ);
            nLEResourceAV.LJIILJJIL(str2);
            nLESegmentAudio.setAVFile(nLEResourceAV);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            MusicClipData bgmClipRange = creationData.getEditorData().getAudioData().getMusicModel().getBgmClipRange();
            if (bgmClipRange != null) {
                start = (long) bgmClipRange.getStart();
            } else {
                start = 0;
            }
            nLESegmentAudio.setTimeClipStart(timeUnit.toMicros(start));
            nLESegmentAudio.setTimeClipEnd(jLIZIZ);
            nLESegmentAudio.setRepeatCount(NLESegmentAudio.getREPEAT_INFINITE());
            nLETrackSlot.LJLIIL(nLESegmentAudio);
            nLETrack.LJJJJ(nLETrackSlot);
            nLEModelLJIIIZ.LJJJI(nLETrack);
            nLEEditorLIZ.LIZJ();
            nLEEditorLIZ.LJFF();
            String strLJIIZILJ = nLEEditorLIZ.LJIIZILJ();
            Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
            return strLJIIZILJ;
        }
        C1G59.LJII(C20726415wp.LIZIZ, "buildNLEStringWithMusicBeat", "getBeatsTrackerData failed: content null, use buildNLEString");
        return LJIJI(creationData, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizedInfiniEditSceneSaveAllPackToVideoTask(Context context, String str, boolean z) {
        super(context, str, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = z;
    }
}
