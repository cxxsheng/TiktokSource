package com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi;

import X.C0SAW;
import X.C1097570eYi;
import X.C1114470ezy;
import X.C1114760f0R;
import X.C2125408Ef;
import X.C724850SOq;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerAsyncOnDone;
import com.bytedance.ies.nle.editor_jni.INLEListenerBeginVideoFrame;
import com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmCallbackWrapper;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmController;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.ies.nle.editor_jni.NLEClipAlgorithmParam;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi.NLERhythmPointRuntimeImplPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.ALambdaS0S1402000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class NLERhythmPointRuntimeImplPublic extends C1097570eYi implements INLERhythmPointRuntime {
    public NLEEditor LJ;
    public C1114470ezy LJFF;

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final int LIZLLL() {
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null) {
            return -1;
        }
        return nLEAlgorithmControllerLLFFF.LJ();
    }

    public final int LLFF() {
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null) {
            return -1;
        }
        return nLEAlgorithmControllerLLFFF.LJFF();
    }

    public final int LLFII() {
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF != null) {
            nLEAlgorithmControllerLLFFF.LJIIIIZZ();
        }
        return LLFZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final ArrayList<NLEClipAlgorithmParam> LJI() {
        ArrayList<NLEClipAlgorithmParam> arrayListLJI;
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null || (arrayListLJI = nLEAlgorithmControllerLLFFF.LJI()) == null) {
            return new ArrayList<>();
        }
        return arrayListLJI;
    }

    public final NLEAlgorithmController LLFFF() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEAlgorithmController) nLEMediaSessionWrapper.LJIIJ.getValue();
        }
        return null;
    }

    public final int LLFZ() {
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic2: removeAllVideoSound");
        }
        return LLI(true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final int LJIIJJI() {
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic2: updateAlgorithmFromNormal");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF != null) {
            nLEAlgorithmControllerLLFFF.LJIIIIZZ();
        }
        int iLLFZ = LLFZ();
        NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
        if (nLELoggerListener2 != null) {
            LogLevel logLevel = LogLevel.LEVEL_DEBUG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEVEPublic2: updateAlgorithmFromNormal, result: ");
            sb.append(iLLFZ);
            sb.append(", cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            nLELoggerListener2.onLog(logLevel, StringBuilderCache.release(sb));
        }
        return iLLFZ;
    }

    public final int LLII() {
        NLEModel nLEModelLJIIIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic2: restoreAllVideoSound");
        }
        NLEEditor nLEEditor = this.LJ;
        if (nLEEditor != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null) {
            NLETrack nLETrackLJJJLIIL = nLEModelLJIIIZ.LJJJLIIL();
            if (nLETrackLJJJLIIL != null) {
                ArrayList<NLETrackSlot> sortedSlots = nLETrackLJJJLIIL.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(sortedSlots, "sortedSlots");
                Iterator<NLETrackSlot> it = sortedSlots.iterator();
                while (it.hasNext()) {
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast != null) {
                        nLESegmentVideoDynamicCast.setEnableAudio(true);
                    }
                }
                NLEEditor nLEEditor2 = this.LJ;
                if (nLEEditor2 != null) {
                    nLEEditor2.LIZJ();
                    return 0;
                }
                return 0;
            }
            return 0;
        }
        NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
        if (nLELoggerListener2 != null) {
            nLELoggerListener2.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: restoreAllVideoSound error, model is null");
        }
        return NLEError.FAILED.swigValue();
    }

    public final int LJZL(int i) {
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null) {
            return -1;
        }
        return nLEAlgorithmControllerLLFFF.LIZIZ(i);
    }

    public final int LL(String str) {
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: checkScoresFile: ", str));
        }
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null) {
            return -1;
        }
        return nLEAlgorithmControllerLLFFF.LIZJ(str);
    }

    public final int LLIIII(String str) {
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: setInterimScoresToFile: ", str));
        }
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null) {
            return -1;
        }
        return nLEAlgorithmControllerLLFFF.LJIIIZ(str);
    }

    public final int LLIFFJFJJ(int i) {
        NLEEditor nLEEditor;
        NLEModel nLEModelLJIIIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: removeMusic: ", Integer.valueOf(i)));
        }
        if (i >= 0 && (nLEEditor = this.LJ) != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null) {
            Iterator it = ((ArrayList) LLF(nLEModelLJIIIZ)).iterator();
            while (it.hasNext()) {
                nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ((NLETrack) it.next());
            }
        }
        return LLII();
    }

    public static List LLF(NLEModel nLEModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.AUDIO && (arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ()) != null && arrayListLJJLIIIJLLLLLLLZ.size() == 1 && (Intrinsics.areEqual(next.getExtra("AudioTrackType"), "BGM") || Intrinsics.areEqual(next.getExtra("AudioTrackType"), "REVERSE_AUDIO"))) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public final int LLI(boolean z) {
        NLEModel nLEModelLJIIIZ;
        NLEEditor nLEEditor;
        NLEEditor nLEEditor2 = this.LJ;
        if (nLEEditor2 != null && (nLEModelLJIIIZ = nLEEditor2.LJIIIZ()) != null) {
            NLETrack nLETrackLJJJLIIL = nLEModelLJIIIZ.LJJJLIIL();
            if (nLETrackLJJJLIIL != null) {
                ArrayList<NLETrackSlot> sortedSlots = nLETrackLJJJLIIL.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(sortedSlots, "sortedSlots");
                Iterator<NLETrackSlot> it = sortedSlots.iterator();
                while (it.hasNext()) {
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast != null) {
                        nLESegmentVideoDynamicCast.setEnableAudio(false);
                    }
                }
                if (z && (nLEEditor = this.LJ) != null) {
                    nLEEditor.LIZJ();
                }
            }
            return 0;
        }
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic2: removeAllVideoSound error, model is null");
        }
        return NLEError.FAILED.swigValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLERhythmPointRuntimeImplPublic(NLEMediaSessionWrapper session, NLEEditor nLEEditor) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        this.LJ = nLEEditor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ezy] */
    public final int LJZI(int i, final C1114760f0R c1114760f0R) {
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == 0) {
            return -1;
        }
        ?? r0 = new NLEAlgorithmCallbackWrapper() { // from class: X.0ezy
            @Override // com.bytedance.ies.nle.editor_jni.NLEAlgorithmCallbackWrapper
            public final void onProgress(float f) {
                INLEListenerBeginVideoFrame iNLEListenerBeginVideoFrame = c1114760f0R;
                if (iNLEListenerBeginVideoFrame != null) {
                    iNLEListenerBeginVideoFrame.onProgress(f);
                }
            }
        };
        this.LJFF = r0;
        return nLEAlgorithmControllerLLFFF.LIZ(i, r0);
    }

    public static NLESegmentAudio LLD(int i, int i2, String str) {
        NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
        nLESegmentAudio.setTimeClipStart(C724850SOq.LIZIZ(i));
        nLESegmentAudio.setTimeClipEnd(C724850SOq.LIZIZ(i2));
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        if (str == null) {
            str = "";
        }
        nLEResourceAV.LJIILJJIL(str);
        nLEResourceAV.LJIJ(NLEResType.ALGORITHM_AUDIO);
        nLEResourceAV.LJIIJJI(nLESegmentAudio.getTimeClipEnd() - nLESegmentAudio.getTimeClipStart());
        nLESegmentAudio.setAVFile(nLEResourceAV);
        return nLESegmentAudio;
    }

    public final int LLIIIILZ(String str, int i, int i2, NLEAlgorithmPath nLEAlgorithmPath) {
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: setMusicAndResultInner: ", str));
        }
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF == null) {
            return -1;
        }
        int iLLIIIJ = LLIIIJ(str, i, i2, true);
        if (nLEAlgorithmControllerLLFFF.LJII(C724850SOq.LIZIZ(i), C724850SOq.LIZIZ(i2), nLEAlgorithmPath) < 0 || iLLIIIJ < 0) {
            return -1;
        }
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final int LJLIIL(String str, int i, int i2, NLEAlgorithmPath nLEAlgorithmPath) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            intRef.element = LLIIIILZ(str, i, i2, nLEAlgorithmPath);
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C2125408Ef.LIZIZ(new ALambdaS0S1402000_25(intRef, this, str, i, i2, nLEAlgorithmPath, countDownLatch, 0));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.nl.med15.nle13.run3.nle14", "semuandres", "java/lang/Exception", ProfileManager.VERSION);
                NLE nle = NLE.LIZ;
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    nLELoggerListener.onLog(LogLevel.LEVEL_WARNING, Intrinsics.stringPlus("NLEVEPublic2: setMusicAndResult: ", e));
                }
            }
        }
        NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
        if (nLELoggerListener2 != null) {
            nLELoggerListener2.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic2: setMusicAndResult: result: " + intRef.element + ", cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return intRef.element;
    }

    public final int LLIIIJ(String str, int i, int i2, boolean z) {
        NLEModel nLEModelLJIIIZ;
        boolean z2;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: setMusicAndResultInnerSetModel: ", str));
        }
        NLEEditor nLEEditor = this.LJ;
        if (nLEEditor != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null) {
            List listLLF = LLF(nLEModelLJIIIZ);
            if (((ArrayList) listLLF).isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    nLELoggerListener2.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: add algorithm audio track: ", str));
                }
                NLETrack nLETrack = new NLETrack();
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                nLETrackSlot.LJLIIL(LLD(i, i2, str));
                nLETrackSlot.LJJIJLIJ(0L);
                nLETrackSlot.LJJIII(C724850SOq.LIZIZ(i2 - i));
                nLETrack.LJJJJ(nLETrackSlot);
                nLEModelLJIIIZ.LJJJI(nLETrack);
            } else {
                Iterator it = ((ArrayList) listLLF).iterator();
                while (it.hasNext()) {
                    NLETrack nLETrack2 = (NLETrack) it.next();
                    NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                    if (nLELoggerListener3 != null) {
                        nLELoggerListener3.onLog(LogLevel.LEVEL_DEBUG, Intrinsics.stringPlus("NLEVEPublic2: replace algorithm audio clip path: ", str));
                    }
                    if (nLETrack2.LJJLIIIJLLLLLLLZ().size() == 0) {
                        NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
                        nLETrackSlot2.LJLIIL(LLD(i, i2, str));
                        nLETrackSlot2.LJJIJLIJ(0L);
                        nLETrackSlot2.LJJIII(C724850SOq.LIZIZ(i2 - i));
                        nLETrack2.LJJJJ(nLETrackSlot2);
                    } else {
                        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrack2.LJJLIIJ().get(0).LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast != null) {
                            NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
                            nLESegmentAudioDynamicCast.setTimeClipStart(C724850SOq.LIZIZ(i));
                            nLESegmentAudioDynamicCast.setTimeClipEnd(C724850SOq.LIZIZ(i2));
                            String str2 = "";
                            if (aVFile != null) {
                                if (str != null) {
                                    str2 = str;
                                }
                                aVFile.LJIILJJIL(str2);
                                aVFile.LJIJ(NLEResType.ALGORITHM_AUDIO);
                            } else {
                                NLEResourceAV nLEResourceAV = new NLEResourceAV();
                                if (str != null) {
                                    str2 = str;
                                }
                                nLEResourceAV.LJIILJJIL(str2);
                                nLEResourceAV.LJIJ(NLEResType.ALGORITHM_AUDIO);
                                nLESegmentAudioDynamicCast.setAVFile(nLEResourceAV);
                            }
                        }
                    }
                }
            }
        }
        return LLI(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLERhythmPointRuntime
    public final void LJJLIIIJJI(String str, final int i, final int i2, final NLEAlgorithmPath nLEAlgorithmPath, final C0SAW c0saw) throws InterruptedException {
        int i3;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = LLIIIJ(str, i, i2, false);
            LJLZ().post(new Runnable() { // from class: X.0ezx
                @Override // java.lang.Runnable
                public final void run() {
                    NLERhythmPointRuntimeImplPublic this$0 = this.a;
                    int i4 = i;
                    int i5 = i2;
                    NLEAlgorithmPath nLEAlgorithmPath2 = nLEAlgorithmPath;
                    Ref.IntRef removeSoundResult = intRef;
                    INLEListenerAsyncOnDone iNLEListenerAsyncOnDone = c0saw;
                    long j = jCurrentTimeMillis;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(removeSoundResult, "$removeSoundResult");
                    NLEEditor nLEEditor = this$0.LJ;
                    if (nLEEditor != null) {
                        nLEEditor.LIZJ();
                    }
                    NLEAlgorithmController nLEAlgorithmControllerLLFFF = this$0.LLFFF();
                    int i6 = -1;
                    if (nLEAlgorithmControllerLLFFF != null && nLEAlgorithmControllerLLFFF.LJII(C724850SOq.LIZIZ(i4), C724850SOq.LIZIZ(i5), nLEAlgorithmPath2) >= 0 && removeSoundResult.element >= 0) {
                        i6 = 0;
                    }
                    if (iNLEListenerAsyncOnDone != null) {
                        iNLEListenerAsyncOnDone.onDone(i6);
                    }
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic2: setMusicAndResultAsync: result: " + i6 + ", cost: " + (System.currentTimeMillis() - j));
                    }
                }
            });
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        C2125408Ef.LIZIZ(new ALambdaS0S1402000_25(intRef2, this, str, i, i2, nLEAlgorithmPath, countDownLatch, 1));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.nl.med15.nle13.run3.nle14", "semuandresas", "java/lang/Exception", ProfileManager.VERSION);
            NLE nle = NLE.LIZ;
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_WARNING, Intrinsics.stringPlus("NLEVEPublic2: setMusicAndResult: ", e));
            }
        }
        NLEEditor nLEEditor = this.LJ;
        if (nLEEditor != null) {
            nLEEditor.LIZJ();
        }
        NLEAlgorithmController nLEAlgorithmControllerLLFFF = LLFFF();
        if (nLEAlgorithmControllerLLFFF != null && nLEAlgorithmControllerLLFFF.LJII(C724850SOq.LIZIZ(i), C724850SOq.LIZIZ(i2), nLEAlgorithmPath) >= 0 && intRef2.element >= 0) {
            i3 = 0;
        } else {
            i3 = -1;
        }
        c0saw.onDone(i3);
        NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
        if (nLELoggerListener2 == null) {
            return;
        }
        nLELoggerListener2.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic2: setMusicAndResultAsync: result: " + i3 + ", cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
