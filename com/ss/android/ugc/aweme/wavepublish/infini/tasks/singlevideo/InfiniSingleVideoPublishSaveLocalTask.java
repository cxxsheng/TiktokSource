package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0SRG;
import X.C0T42;
import X.C0T5T;
import X.C0TZ3;
import X.C712030Rpe;
import X.C744950T3y;
import X.C748080TFz;
import X.C749420TLd;
import X.C752790TYc;
import X.C756590TfK;
import Y.ACallableS405S0100000_18;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.property.VideoQualityScoreVideoEnable;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.DebugSimulateWatermarkCompileFail;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public final class InfiniSingleVideoPublishSaveLocalTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int f = 0;
    public C752790TYc a;
    public CreationData b;
    public InfiniPackData c;
    public NLEVideoEncodeSettings d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 928));

    public final String LIZLLL() {
        CreationData creationData = this.b;
        if (creationData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationData");
            creationData = null;
        }
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            return "";
        }
        return creationId;
    }

    public final String LJFF() {
        String localTempPath;
        CreationData creationData = this.b;
        if (creationData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationData");
            creationData = null;
        }
        UploadSaveModel saveModel = creationData.getPublishModel().getSaveModel();
        if (saveModel == null || (localTempPath = saveModel.getLocalTempPath()) == null) {
            return "";
        }
        return localTempPath;
    }

    public final void LJI() {
        C0TZ3.LIZ("Do copy and save local.");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniSingleVideoPublishSaveLocalTask$saveLocalWithoutWatermark$1(this, null), 3, null);
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task.callInBackground(new ACallableS405S0100000_18(this, 19));
        callback.LIZ(null);
        return true;
    }

    public final void LJ(int i, SynthetiseException synthetiseException) {
        AsyncCompileController.LIZ.LJIIJ(i, LIZLLL(), synthetiseException);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed: ");
        sb.append(synthetiseException);
        C0TZ3.LIZ(StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS405S0100000_18(this, 19));
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        int i;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        C0TZ3.LIZ("run");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C744950T3y) {
                if (next != null) {
                    CreationData creationData = ((C744950T3y) next).LIZ;
                    this.b = creationData;
                    if (creationData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationData");
                        creationData = null;
                    }
                    this.c = creationData.getEditorData().getPackData().get(0);
                    CreationData creationData2 = this.b;
                    if (creationData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationData");
                        creationData2 = null;
                    }
                    PublishModel publishModel = creationData2.getPublishModel();
                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                    CreationData creationData3 = this.b;
                    if (creationData3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationData");
                        creationData3 = null;
                    }
                    UploadSaveModel saveModel = creationData3.getPublishModel().getSaveModel();
                    if (saveModel != null && saveModel.getWatermarkStrategy() == 1) {
                        LJI();
                        return;
                    }
                    CreationData creationData4 = this.b;
                    if (creationData4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creationData");
                        creationData4 = null;
                    }
                    if (!C748080TFz.LJIIJJI(creationData4)) {
                        C0TZ3.LIZ("StudioPublishAutoSaveAlbumOpt: Not save local.");
                        AsyncCompileController.LIZ.LJIIJJI(LIZLLL(), true);
                        return;
                    }
                    Intrinsics.checkNotNull(publishModel);
                    if (C749420TLd.LIZIZ(publishModel)) {
                        C0TZ3.LIZ("Do watermark compile and save local.");
                        CreationData creationData5 = this.b;
                        if (creationData5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("creationData");
                            creationData5 = null;
                        }
                        InfiniPackData infiniPackData = this.c;
                        if (infiniPackData == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("packData");
                            infiniPackData = null;
                        }
                        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
                        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
                        NLETrack nLETrack = new NLETrack();
                        nLETrack.LJLIL(true);
                        NLETrackSlot nLETrackSlot = new NLETrackSlot();
                        C712030Rpe.LJJIII(nLETrackSlot);
                        nLETrackSlot.LJJIIJ(0);
                        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo((String) this.e.getValue());
                        if (videoFileInfo != null) {
                            i = videoFileInfo.duration;
                        } else {
                            i = 10000;
                        }
                        long micros = timeUnit.toMicros(i);
                        NLEResourceAV nLEResourceAV = new NLEResourceAV();
                        nLEResourceAV.LJIJ(NLEResType.VIDEO);
                        nLEResourceAV.LJIIJJI(micros);
                        nLEResourceAV.LJIILJJIL((String) this.e.getValue());
                        nLESegmentVideo.setAVFile(nLEResourceAV);
                        nLESegmentVideo.setTimeClipStart(0L);
                        nLESegmentVideo.setTimeClipEnd(micros);
                        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
                        C712030Rpe.LJJIIJ(nLEStyCanvas, true);
                        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
                        nLETrackSlot.LJLIIL(nLESegmentVideo);
                        nLETrackSlot.LJJIJLIJ(0L);
                        nLETrack.LJJJJ(nLETrackSlot);
                        nLEModelLJIIIZ.LJJJIL();
                        nLEModelLJIIIZ.LJJJI(nLETrack);
                        nLETrack.LJLJJI();
                        nLEEditorLIZ.LIZJ();
                        nLEEditorLIZ.LJFF();
                        String strLJIIZILJ = nLEEditorLIZ.LJIIZILJ();
                        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
                        C752790TYc c752790TYc = new C752790TYc(creationData5, infiniPackData, strLJIIZILJ);
                        this.a = c752790TYc;
                        c752790TYc.LJIIIZ = new ALambdaS902S0100000_18(this, 943);
                        C752790TYc c752790TYc2 = this.a;
                        INLEListenerCommon iNLEListenerCommon = new INLEListenerCommon() { // from class: X.0TZ2
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                            public final void LLIIIL(int i2, long j, float f2, String str) {
                                int i3 = (int) j;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Watermark compile failed. type = ");
                                sb.append(i2);
                                sb.append(" ext = ");
                                sb.append(i3);
                                sb.append(" f = ");
                                sb.append(f2);
                                sb.append(" msg = ");
                                sb.append(str);
                                this.a.LJ(i3, new SynthetiseException(StringBuilderCache.release(sb), i3));
                            }
                        };
                        if (c752790TYc2 != null) {
                            c752790TYc2.LJIIJJI(iNLEListenerCommon);
                        }
                        C752790TYc c752790TYc3 = this.a;
                        INLEListenerCommon iNLEListenerCommon2 = new INLEListenerCommon() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoPublishSaveLocalTask$initInfoCallBack$infoCallBack$1
                            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                            public final void LLIIIL(int i2, long j, float f2, String str) {
                                if (i2 == 4103) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Watermark compile done. ext = ");
                                    sb.append((int) j);
                                    sb.append(" videoExt = ");
                                    sb.append(1);
                                    String strRelease = StringBuilderCache.release(sb);
                                    C0T5T.LJ(new ALambdaS849S0100000_18(this.a, 927));
                                    InfiniSingleVideoPublishSaveLocalTask infiniSingleVideoPublishSaveLocalTask = this.a;
                                    infiniSingleVideoPublishSaveLocalTask.getClass();
                                    AsyncCompileController.LIZ.LJIIJJI(infiniSingleVideoPublishSaveLocalTask.LIZLLL(), false);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Success: ");
                                    sb2.append(strRelease);
                                    C0TZ3.LIZ(StringBuilderCache.release(sb2));
                                    Task.callInBackground(new ACallableS405S0100000_18(infiniSingleVideoPublishSaveLocalTask, 19));
                                }
                            }
                        };
                        if (c752790TYc3 != null) {
                            c752790TYc3.LIZLLL(iNLEListenerCommon2);
                        }
                        if (((Boolean) DebugSimulateWatermarkCompileFail.LIZ.getValue()).booleanValue()) {
                            LJ(0, new SynthetiseException("Watermark compile failed. type =  ext =  f =  msg = ", 0));
                            return;
                        }
                        String strLJFF = LJFF();
                        if (VideoQualityScoreVideoEnable.LIZ()) {
                            InfiniPackData infiniPackData2 = this.c;
                            if (infiniPackData2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("packData");
                                infiniPackData2 = null;
                            }
                            infiniPackData2.getSyntheticData().setSaveLocalOutputPath(strLJFF);
                            C752790TYc c752790TYc4 = this.a;
                            if (c752790TYc4 != null) {
                                c752790TYc4.LJ(new C756590TfK(strLJFF));
                            }
                            C752790TYc c752790TYc5 = this.a;
                            if (c752790TYc5 != null) {
                                c752790TYc5.LIZLLL(new VideoVqscoreNLEListener());
                            }
                        }
                        C752790TYc c752790TYc6 = this.a;
                        if (c752790TYc6 == null) {
                            return;
                        }
                        c752790TYc6.LIZ(strLJFF, null);
                        return;
                    }
                    if (C749420TLd.LIZJ(publishModel)) {
                        LJI();
                        return;
                    } else {
                        C0TZ3.LIZ("Not save local.");
                        AsyncCompileController.LIZ.LJIIJJI(LIZLLL(), true);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }
}
