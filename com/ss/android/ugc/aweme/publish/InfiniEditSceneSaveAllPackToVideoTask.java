package com.ss.android.ugc.aweme.publish;

import X.AbstractC752550TXe;
import X.C0GU1;
import X.C0SRG;
import X.C0SVV;
import X.C1900290zRQ;
import X.C1G59;
import X.C20726415wp;
import X.C2268221DjV;
import X.C534990Krm;
import X.C721060SAb;
import X.C724860SOr;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public class InfiniEditSceneSaveAllPackToVideoTask extends AbsInfiniEditSceneSaveLocalTask {
    public CallbackRunnable _d_p;
    public final boolean v;
    public NLEVideoEncodeSettings w;
    public C0GU1 x;

    @Override // com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask
    public final Object LJIILL(CreationData creationData, Continuation<? super String> continuation) {
        return LJJIFFI(this, creationData, continuation);
    }

    public boolean LJJI() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask
    public final String LJIILJJIL(CreationData param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strLJIILJJIL = super.LJIILJJIL(param);
        if (strLJIILJJIL == null) {
            Music music = param.getEditorData().getAudioData().getMusicModel().getMusic();
            if (music != null && music.isPreventDownload()) {
                return C534990Krm.LIZ(R.string.__res_0x7f117778);
            }
            Music music2 = param.getEditorData().getAudioData().getMusicModel().getMusic();
            if (music2 != null && music2.getMusicStatus() == 0) {
                return C534990Krm.LIZ(R.string.__res_0x7f116026);
            }
            return null;
        }
        return strLJIILJJIL;
    }

    public final Object LJIL(Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (this.x == null) {
            this.x = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        }
        C0GU1 c0gu1 = this.x;
        Intrinsics.checkNotNull(c0gu1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.effectplatform.IEffectPlatform");
        c0gu1.LIZJ(CollectionsKt__CollectionsKt.mutableListOf("1443842"), true, null, new IFetchEffectListListener() { // from class: X.0GE7
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg = null;
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation.resumeWith(null);
                }
                C20726415wp c20726415wp = C20726415wp.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download failed, cost = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(", error msg = ");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                }
                sb.append(msg);
                C1G59.LJII(c20726415wp, "downloadTranstionEffect", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                C20726415wp c20726415wp = C20726415wp.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download transtion effect success, cost = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C1G59.LIZLLL(c20726415wp, "downloadTranstionEffect", StringBuilderCache.release(sb));
                if (cancellableContinuationImpl.isActive()) {
                    if (list2 != null && !list2.isEmpty() && !TextUtils.isEmpty(list2.get(0).getUnzipPath())) {
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        String unzipPath = list2.get(0).getUnzipPath();
                        Result.m1866constructorimpl(unzipPath);
                        cancellableContinuation.resumeWith(unzipPath);
                        return;
                    }
                    CancellableContinuation<String> cancellableContinuation2 = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation2.resumeWith(null);
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public Object LJJII(CreationData creationData, Continuation<? super AbstractC752550TXe> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1(cancellableContinuationImpl, this, creationData, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public String LJIJJ(CreationData creationData, String str) throws FileNotFoundException {
        String strLIZIZ;
        List listLIZ;
        long start;
        NLEResType nLEResType;
        int iLJ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        AVMusic music = creationData.getEditorData().getAudioData().getMusic();
        Intrinsics.checkNotNull(music);
        String strLIZ = RhythmMusicUtil.LIZ(music.extra);
        if (strLIZ != null && (strLIZIZ = C1900290zRQ.LIZIZ(strLIZ)) != null && (listLIZ = C0SVV.LIZ(strLIZIZ)) != null) {
            AVMusic music2 = creationData.getEditorData().getAudioData().getMusic();
            Intrinsics.checkNotNull(music2);
            String str2 = music2.path;
            int iLIZ = C721060SAb.LIZ(creationData.getEditorData().getAudioData().getMusic(), str2);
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
            List listLJJ = LJJ(iLIZ, creationData.getEditorData().getPackData().size(), listLIZ, arrayList);
            NLEEditor nLEEditorLIZ = C0SRG.LIZ();
            int size = creationData.getEditorData().getPackData().size();
            NLETrack nLETrack = new NLETrack();
            nLETrack.LJLIL(true);
            boolean z = false;
            nLETrack.LJJIIJ(0);
            ArrayList arrayList2 = (ArrayList) listLJJ;
            int size2 = arrayList2.size() / size;
            int i = 0;
            long jLIZIZ = 0;
            while (i < size2) {
                int i2 = 0;
                for (Object obj : creationData.getEditorData().getPackData()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InfiniPackData infiniPackData2 = (InfiniPackData) obj;
                    String saveLocalOutputPath = infiniPackData2.getSyntheticData().getSaveLocalOutputPath();
                    if (FileUtils.LIZJ(saveLocalOutputPath)) {
                        NLETrackSlot nLETrackSlot = new NLETrackSlot();
                        nLETrackSlot.LJJIJLIJ(jLIZIZ);
                        jLIZIZ = C724860SOr.LIZIZ(((Number) arrayList2.get((i * size) + i2)).intValue());
                        nLETrackSlot.LJJII(jLIZIZ - nLETrackSlot.LJIIJJI());
                        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                        NLEResourceAV nLEResourceAV = new NLEResourceAV();
                        if (infiniPackData2.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                            nLEResType = NLEResType.IMAGE;
                        } else {
                            nLEResType = NLEResType.VIDEO;
                        }
                        nLEResourceAV.LJIJ(nLEResType);
                        nLEResourceAV.LJIILJJIL(saveLocalOutputPath);
                        nLESegmentVideo.setAVFile(nLEResourceAV);
                        nLETrackSlot.LJLIIL(nLESegmentVideo);
                        nLETrack.LJJJJ(nLETrackSlot);
                        i2 = i3;
                    } else {
                        throw new FileNotFoundException(saveLocalOutputPath);
                    }
                }
                i++;
                z = false;
            }
            NLETrack nLETrack2 = new NLETrack();
            long jLIZIZ2 = C724860SOr.LIZIZ(iLIZ);
            nLETrack2.LJLIL(z);
            nLETrack2.LJLIIL(NLETrackType.AUDIO);
            NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
            NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
            NLEResourceAV nLEResourceAV2 = new NLEResourceAV();
            nLEResourceAV2.LJIJ(NLEResType.AUDIO);
            nLEResourceAV2.LJIIJJI(jLIZIZ2);
            nLEResourceAV2.LJIILJJIL(str2);
            nLESegmentAudio.setAVFile(nLEResourceAV2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            MusicClipData bgmClipRange = creationData.getEditorData().getAudioData().getMusicModel().getBgmClipRange();
            if (bgmClipRange != null) {
                start = (long) bgmClipRange.getStart();
            } else {
                start = 0;
            }
            nLESegmentAudio.setTimeClipStart(timeUnit.toMicros(start));
            nLESegmentAudio.setTimeClipEnd(jLIZIZ2);
            nLESegmentAudio.setRepeatCount(NLESegmentAudio.getREPEAT_INFINITE());
            nLETrackSlot2.LJLIIL(nLESegmentAudio);
            nLETrack2.LJJJJ(nLETrackSlot2);
            NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
            nLEModelLJIIIZ.LJJJI(nLETrack);
            nLEModelLJIIIZ.LJJJI(nLETrack2);
            nLEEditorLIZ.LIZJ();
            nLEEditorLIZ.LJFF();
            String strLJIIZILJ = nLEEditorLIZ.LJIIZILJ();
            Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
            return strLJIIZILJ;
        }
        C1G59.LJII(C20726415wp.LIZIZ, "buildNLEStringWithMusicBeat", "getBeatsTrackerData failed: content null, use buildNLEString");
        return LJIJI(creationData, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01e4 A[PHI: r2
      0x01e4: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:53:0x01e2, B:51:0x01df] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LJIJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r21, java.lang.String r22) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask.LJIJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String):java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveAllPackToVideoTask(Context context, String str, boolean z) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJJIFFI(com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask r15, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r16, kotlin.coroutines.Continuation<? super java.lang.String> r17) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask.LJJIFFI(com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIII(final com.ss.android.ugc.aweme.shortvideo.infini.CreationData r21, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask.LJJIII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJIJ(long j, NLEModel nleModel, String audioName, String audioPath) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(audioName, "audioName");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(audioPath);
        if (audioFileInfo == null) {
            C1G59.LJII(C20726415wp.LIZIZ, "addAudioTrack", "Invalid audio file path");
            return;
        }
        int i = audioFileInfo.duration;
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(false);
        nLETrack.LJJIIJ(0);
        nLETrack.setExtra("track_type", "audio");
        nLETrack.LJLIIL(NLETrackType.AUDIO);
        nLETrack.setExtra("music_name", audioName);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILLIIL(audioName);
        nLEResourceAV.LJIJ(NLEResType.AUDIO);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j2 = i;
        nLEResourceAV.LJIIJJI(timeUnit.toMicros(j2));
        nLEResourceAV.LJIILJJIL(audioPath);
        nLESegmentAudio.setAVFile(nLEResourceAV);
        nLESegmentAudio.setTimeClipStart(timeUnit.toMicros(j));
        nLESegmentAudio.setTimeClipEnd(timeUnit.toMicros(j2));
        nLESegmentAudio.setVolume(1.0f);
        nLESegmentAudio.setKeepTone(true);
        nLESegmentAudio.setRepeatCount(NLESegmentAudio.getREPEAT_INFINITE());
        nLESegmentAudio.setSpeed(1.0f);
        nLETrackSlot.LJLIIL(nLESegmentAudio);
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(-2L);
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJJ(int r9, int r10, java.util.List r11, java.util.List r12) {
        /*
            java.lang.String r0 = "beatTrackerData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "readText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.out.AVExternalServiceImpl.LIZ()
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            int r5 = r0.getSingleImageMinBeatDuration()
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.out.AVExternalServiceImpl.LIZ()
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            int r4 = r0.getSingleImageMaxBeatDuration()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r8 = 0
            r7 = 0
        L29:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L3e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 9000(0x2328, float:1.2612E-41)
            if (r1 < r0) goto L3e
            return r3
        L3e:
            r2 = 0
        L3f:
            if (r2 >= r10) goto L29
            int r0 = r11.size()
            int r6 = r8 / r0
            int r6 = r6 * r9
            int r0 = r11.size()
            int r0 = r8 % r0
            java.lang.Object r0 = r11.get(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r6 = r6 + r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r12, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L95
            int r1 = r0.intValue()
            r0 = -1
            if (r1 == r0) goto L70
        L68:
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r1)
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r1)
        L70:
            int r0 = r6 - r7
            if (r0 >= r5) goto L77
            int r8 = r8 + 1
            goto L3f
        L77:
            if (r5 > r0) goto L88
            if (r0 > r4) goto L88
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r3.add(r0)
            int r8 = r8 + 1
            int r2 = r2 + 1
            r7 = r6
            goto L3f
        L88:
            if (r0 <= r4) goto L3f
            int r7 = r7 + r4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.add(r0)
            int r2 = r2 + 1
            goto L3f
        L95:
            r1 = 0
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask.LJJ(int, int, java.util.List, java.util.List):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ff  */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0TYZ, com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJLI(final com.ss.android.ugc.aweme.shortvideo.infini.CreationData r22, java.lang.String r23, final long r24, kotlin.coroutines.Continuation<? super X.AbstractC752550TXe> r26) throws java.io.FileNotFoundException {
        /*
            r21 = this;
            kotlinx.coroutines.CancellableContinuationImpl r13 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r26)
            r0 = 1
            r13.<init>(r1, r0)
            r13.initCancellability()
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = "creationData"
            r7 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r7.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel r0 = r0.getMusicBeatModel()
            r2 = 0
            r1 = r23
            r8 = r21
            if (r0 == 0) goto Lff
            boolean r0 = r0.isUseMusicBeat()
            if (r0 == 0) goto Lff
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r7.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel r0 = r0.getAudioData()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.getMusic()
            if (r0 == 0) goto Lfc
            java.lang.String r0 = r0.path
        L41:
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r0)
            if (r0 == 0) goto Lff
            java.lang.String r3 = r8.LJIJJ(r7, r1)
        L4b:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0TZo r1 = r0.LJJIIJ()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r7.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r1.LIZJ(r0)
            r4.append(r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            r4.append(r0)
            java.lang.String r12 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            X.0TYZ r9 = new X.0TYZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r7.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r9.<init>(r7, r0, r3, r12)
            r8.LJIIJ(r9)
            X.0TEQ r0 = new X.0TEQ
            r0.<init>(r7)
            X.0T3x r0 = r0.LIZIZ(r2)
            java.lang.String r1 = com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper.LJ(r0)
            java.lang.String r0 = "com.apple.quicktime.artwork"
            r9.LIZJ(r0, r1)
            r0 = 10
            r9.LJIIL(r0)
            com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$compileToVideo$2$1 r4 = new com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$compileToVideo$2$1
            r15 = r5
            r1 = r9
            r10 = r24
            r4.<init>()
            r9.LIZLLL(r4)
            kotlin.jvm.internal.ALambdaS902S0100000_18 r2 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 73
            r2.<init>(r8, r0)
            r9.LJIIIZ = r2
            boolean r0 = com.ss.android.ugc.aweme.property.VideoQualityScoreVideoEnable.LIZ()
            if (r0 == 0) goto Lde
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r7.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData r0 = r0.getSyntheticData()
            r0.setSaveLocalOutputPath(r12)
            X.0TfK r0 = new X.0TfK
            r0.<init>(r12)
            r9.LJ(r0)
            com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener r0 = new com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener
            r0.<init>()
            r9.LIZLLL(r0)
        Lde:
            X.0TXb r14 = new X.0TXb
            r17 = r8
            r18 = r1
            r19 = r12
            r20 = r13
            r14.<init>()
            r1.LIZ(r12, r14)
            java.lang.Object r1 = r13.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lfb
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r26)
        Lfb:
            return r1
        Lfc:
            r0 = 0
            goto L41
        Lff:
            java.lang.String r3 = r8.LJIJI(r7, r1)
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask.LJIJJLI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
