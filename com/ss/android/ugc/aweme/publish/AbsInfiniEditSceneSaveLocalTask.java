package com.ss.android.ugc.aweme.publish;

import X.C0KP2;
import X.C0KP3;
import X.C0KP4;
import X.C0KP5;
import X.C0KP7;
import X.C0T4T;
import X.C0T5T;
import X.C0TA3;
import X.C0TEQ;
import X.C0TMS;
import X.C0TXV;
import X.C0TYY;
import X.C1893040zFj;
import X.C19865312hE;
import X.C1G59;
import X.C20726415wp;
import X.C2268221DjV;
import X.C520970KOm;
import X.C521100KOz;
import X.C526560KeB;
import X.C531260Kll;
import X.C531930Kmq;
import X.C745420T5t;
import X.C749400TLb;
import X.C754360Tbj;
import X.C756590TfK;
import X.InterfaceC756350Tew;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionForceEditWaterMark;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.property.ToolsVqMobUpdate;
import com.ss.android.ugc.aweme.property.VideoQualityScoreVideoEnable;
import com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.MediaLocalDetectProcessor;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcException;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.videoquality.watch.VQReportStage;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS40S0310000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class AbsInfiniEditSceneSaveLocalTask extends AbsTask<CreationData, String> {
    public static final /* synthetic */ int u = 0;
    public CallbackRunnable _d_p;
    public final Context p;
    public final List<Object> q;
    public NLEVideoEncodeSettings r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C745420T5t f11929t;

    public abstract Object LJIILL(CreationData creationData, Continuation<? super String> continuation);

    @Override // com.ss.android.ugc.aweme.publish.AbsTask, com.ss.android.ugc.aweme.port.internal.Task
    public final boolean cancel() {
        this.s = true;
        return super.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final C0KP4<String> LIZLLL() {
        CreationData creationData = (CreationData) this.c;
        if (creationData == null) {
            C745420T5t c745420T5t = this.f11929t;
            c745420T5t.LJFF = false;
            c745420T5t.LJI = "null_data";
            C745420T5t tracker = this.f11929t;
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            CreativeMonitorExperiment.LJII("download_success_with_publish", new ALambdaS491S0200000_18(tracker, (CreationData) null, 20));
            C521100KOz c521100KOz = AbsTask.n;
            C0KP5 c0kp5 = C0KP4.LIZ;
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("CreationData is null");
            c521100KOz.getClass();
            return C521100KOz.LIZ(c0kp5, null, illegalArgumentException);
        }
        C0KP4<String> c0kp4 = (C0KP4) BuildersKt__BuildersKt.runBlocking$default(null, new AbsInfiniEditSceneSaveLocalTask$onExecute$1$2(this, creationData, null), 1, null);
        C745420T5t tracker2 = this.f11929t;
        Intrinsics.checkNotNullParameter(tracker2, "tracker");
        CreativeMonitorExperiment.LJII("download_success_with_publish", new ALambdaS491S0200000_18(tracker2, creationData, 20));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("infini save local task onExecute runBlocking finished with ");
        sb.append(c0kp4);
        AbsTask.LIZJ(StringBuilderCache.release(sb));
        return c0kp4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final void LJ() {
        Integer numValueOf;
        String editMusicFrom;
        InfiniProjectData editorData;
        InfiniAudioModel audioData;
        EditMusicModel musicModel;
        InfiniProjectData editorData2;
        InfiniAudioModel audioData2;
        AVMusic music;
        Integer numValueOf2;
        String editMusicFrom2;
        InfiniProjectData editorData3;
        InfiniAudioModel audioData3;
        EditMusicModel musicModel2;
        InfiniProjectData editorData4;
        InfiniAudioModel audioData4;
        AVMusic music2;
        Integer numValueOf3;
        String editMusicFrom3;
        InfiniProjectData editorData5;
        InfiniAudioModel audioData5;
        EditMusicModel musicModel3;
        InfiniProjectData editorData6;
        InfiniAudioModel audioData6;
        AVMusic music3;
        Integer numValueOf4;
        String editMusicFrom4;
        P p;
        InfiniProjectData editorData7;
        InfiniAudioModel audioData7;
        EditMusicModel musicModel4;
        InfiniProjectData editorData8;
        InfiniAudioModel audioData8;
        AVMusic music4;
        super.LJ();
        Task.Status status = this.e;
        if (status == Task.Status.RUNNING) {
            CreationData creationData = (CreationData) this.c;
            if (creationData != null) {
                C526560KeB.LIZLLL(68, creationData.getEditorData().getPackData().size(), "multi_photo", "local", "infini_edit_page");
                return;
            }
            return;
        }
        if (status != Task.Status.FINISHED) {
            return;
        }
        C520970KOm c520970KOm = this.f11930m;
        String strValueOf = String.valueOf(c520970KOm.LIZJ - c520970KOm.LIZIZ);
        Object obj = this.d;
        C0T4T c0t4tLIZ = null;
        if (obj instanceof C0KP3) {
            if (Intrinsics.areEqual(((C0KP3) obj).LIZIZ, "CloudSaveSuccess")) {
                return;
            }
            P p2 = this.c;
            Intrinsics.checkNotNull(p2);
            SaveLocalModel saveLocalModel = ((CreationData) p2).getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel);
            CreationData creationData2 = (CreationData) this.c;
            if (creationData2 != null && (editorData8 = creationData2.getEditorData()) != null && (audioData8 = editorData8.getAudioData()) != null && (music4 = audioData8.getMusic()) != null) {
                numValueOf4 = Integer.valueOf(music4.getPresenterDuration());
            } else {
                numValueOf4 = null;
            }
            CreationData creationData3 = (CreationData) this.c;
            if (creationData3 != null && (editorData7 = creationData3.getEditorData()) != null && (audioData7 = editorData7.getAudioData()) != null && (musicModel4 = audioData7.getMusicModel()) != null) {
                editMusicFrom4 = musicModel4.getEditMusicFrom();
            } else {
                editMusicFrom4 = null;
            }
            P p3 = this.c;
            Intrinsics.checkNotNull(p3);
            SaveLocalModel saveLocalModel2 = ((CreationData) p3).getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel2);
            boolean zAreEqual = Intrinsics.areEqual(saveLocalModel2.getSaveLocalCreationType(), UGCMonitor.TYPE_VIDEO);
            if (ToolsVqMobUpdate.LIZ() && (p = this.c) != 0) {
                Intrinsics.checkNotNull(p, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
                CreationData creationData4 = (CreationData) p;
                VideoQualityParams videoQualityParams = creationData4.getEditReportModel().getVideoQualityParams();
                if (videoQualityParams != null) {
                    c0t4tLIZ = C754360Tbj.LIZ(VQReportStage.SAVE_LOCAL, C0T5T.LIZ(creationData4, false, zAreEqual), videoQualityParams, creationData4.getEditorData().getPackData());
                }
            }
            C526560KeB.LIZIZ("", true, strValueOf, "infini_edit_page", saveLocalModel, numValueOf4, editMusicFrom4, c0t4tLIZ);
            return;
        }
        if (obj instanceof C0KP2) {
            C0KP2 c0kp2 = (C0KP2) obj;
            Throwable th = c0kp2.LIZJ;
            if (th instanceof FileNotFoundException) {
                P p4 = this.c;
                Intrinsics.checkNotNull(p4);
                SaveLocalModel saveLocalModel3 = ((CreationData) p4).getSaveLocalModel();
                Intrinsics.checkNotNull(saveLocalModel3);
                CreationData creationData5 = (CreationData) this.c;
                if (creationData5 != null && (editorData6 = creationData5.getEditorData()) != null && (audioData6 = editorData6.getAudioData()) != null && (music3 = audioData6.getMusic()) != null) {
                    numValueOf3 = Integer.valueOf(music3.getPresenterDuration());
                } else {
                    numValueOf3 = null;
                }
                CreationData creationData6 = (CreationData) this.c;
                if (creationData6 != null && (editorData5 = creationData6.getEditorData()) != null && (audioData5 = editorData5.getAudioData()) != null && (musicModel3 = audioData5.getMusicModel()) != null) {
                    editMusicFrom3 = musicModel3.getEditMusicFrom();
                } else {
                    editMusicFrom3 = null;
                }
                C526560KeB.LIZIZ("local_save_failed", false, strValueOf, "infini_edit_page", saveLocalModel3, numValueOf3, editMusicFrom3, null);
                return;
            }
            if (th instanceof EcException) {
                return;
            }
            String str = c0kp2.LIZIZ;
            if (str == null) {
                str = "merge_failed";
            }
            P p5 = this.c;
            Intrinsics.checkNotNull(p5);
            SaveLocalModel saveLocalModel4 = ((CreationData) p5).getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel4);
            CreationData creationData7 = (CreationData) this.c;
            if (creationData7 != null && (editorData4 = creationData7.getEditorData()) != null && (audioData4 = editorData4.getAudioData()) != null && (music2 = audioData4.getMusic()) != null) {
                numValueOf2 = Integer.valueOf(music2.getPresenterDuration());
            } else {
                numValueOf2 = null;
            }
            CreationData creationData8 = (CreationData) this.c;
            if (creationData8 != null && (editorData3 = creationData8.getEditorData()) != null && (audioData3 = editorData3.getAudioData()) != null && (musicModel2 = audioData3.getMusicModel()) != null) {
                editMusicFrom2 = musicModel2.getEditMusicFrom();
            } else {
                editMusicFrom2 = null;
            }
            C526560KeB.LIZIZ(str, false, strValueOf, "infini_edit_page", saveLocalModel4, numValueOf2, editMusicFrom2, null);
            return;
        }
        if (!(obj instanceof C0KP7)) {
            return;
        }
        P p6 = this.c;
        Intrinsics.checkNotNull(p6);
        SaveLocalModel saveLocalModel5 = ((CreationData) p6).getSaveLocalModel();
        Intrinsics.checkNotNull(saveLocalModel5);
        CreationData creationData9 = (CreationData) this.c;
        if (creationData9 != null && (editorData2 = creationData9.getEditorData()) != null && (audioData2 = editorData2.getAudioData()) != null && (music = audioData2.getMusic()) != null) {
            numValueOf = Integer.valueOf(music.getPresenterDuration());
        } else {
            numValueOf = null;
        }
        CreationData creationData10 = (CreationData) this.c;
        if (creationData10 != null && (editorData = creationData10.getEditorData()) != null && (audioData = editorData.getAudioData()) != null && (musicModel = audioData.getMusicModel()) != null) {
            editMusicFrom = musicModel.getEditMusicFrom();
        } else {
            editMusicFrom = null;
        }
        C526560KeB.LIZIZ("user_cancel", false, strValueOf, "infini_edit_page", saveLocalModel5, numValueOf, editMusicFrom, null);
    }

    public final void LJIIJ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        ((ArrayList) this.q).add(obj);
    }

    public final void LJIIL(final InfiniBaseNLECompiler compiler) {
        Intrinsics.checkNotNullParameter(compiler, "compiler");
        ((ArrayList) this.q).remove(compiler);
        ExecutorService executorService = C531930Kmq.LIZ;
        C531930Kmq.LIZ.execute(new Runnable() { // from class: X.0TXX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                compiler.destroy();
            }
        });
    }

    public String LJIILJJIL(CreationData param) {
        Intrinsics.checkNotNullParameter(param, "param");
        PublishModel publishModel = param.getPublishModel();
        UploadSaveModel uploadSaveModelLIZJ = C749400TLb.LIZJ();
        if (C0TA3.LIZ() && CreationReviewerExtKt.x0(param)) {
            uploadSaveModelLIZJ.setWatermarkStrategy(2);
        }
        if (((Boolean) AigcUgcFusionForceEditWaterMark.LIZ.getValue()).booleanValue() && CreationReviewerExtKt.w(param)) {
            uploadSaveModelLIZJ.setWaterMark(true);
        }
        publishModel.setSaveModel(uploadSaveModelLIZJ);
        if (param.getPublishModel().getSaveModel() == null) {
            return "CreationData.publishModel.saveModel is null";
        }
        return null;
    }

    public final boolean LJIILIIL(List<C531260Kll> videoPaths) {
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        if (!this.s) {
            if (videoPaths.isEmpty()) {
                return false;
            }
            Iterator<C531260Kll> it = videoPaths.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String str = it.next().LIZ;
                if (!C19865312hE.LIZLLL() || !StringsKt__StringsJVMKt.startsWith$default(str, C1893040zFj.LIZ(), false, 2, null)) {
                    File file = new File(str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
                    sb.append(System.currentTimeMillis());
                    sb.append(".mp4");
                    try {
                        LJIILLIIL(3, str, StringBuilderCache.release(sb), null, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.AbsInfiniEditSceneSaveLocalTask", "hanvisynres", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("copy video error : ");
                        sb2.append(th.getMessage());
                        AbsTask.LIZJ(StringBuilderCache.release(sb2));
                    }
                }
                z = true;
            }
            return z;
        }
        throw new IllegalStateException("user_canceled");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsInfiniEditSceneSaveLocalTask(Context context, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = context;
        this.q = new ArrayList();
        this.f11929t = new C745420T5t(0);
    }

    public final void LJIIJJI(InfiniBaseNLECompiler compiler, String path) {
        Intrinsics.checkNotNullParameter(compiler, "compiler");
        Intrinsics.checkNotNullParameter(path, "path");
        LJIIL(compiler);
        File file = new File(path);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LJIIIZ(C531260Kll imgPath, CreationData creationData) throws IOException {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniPackLivePhotoData livePhotoData = imgPath.LIZIZ.getLivePhotoData();
        if (livePhotoData != null && livePhotoData.getNotSetSaveLocalMetaInfo()) {
            InfiniPackLivePhotoData livePhotoData2 = imgPath.LIZIZ.getLivePhotoData();
            if (livePhotoData2 != null) {
                livePhotoData2.setNotSetSaveLocalMetaInfo(false);
                return;
            }
            return;
        }
        File file = new File(imgPath.LIZ);
        if (!file.exists()) {
            return;
        }
        FileMetaInfoQueryManager.LJIJ(file.getAbsolutePath(), UploadInfoHelper.LIZLLL(imgPath, creationData));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [P, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final void LJII(CreationData creationData, Executor executor) {
        PublishModel publishModel;
        PublishModel publishModel2;
        UploadSaveModel saveModel;
        UploadSaveModel saveModel2;
        CreationData param = creationData;
        Intrinsics.checkNotNullParameter(param, "param");
        String strLJIILJJIL = LJIILJJIL(param);
        C745420T5t c745420T5t = this.f11929t;
        c745420T5t.LJII = System.currentTimeMillis();
        c745420T5t.LJ = Intrinsics.areEqual(param.getEditorData().getEditorPrePage(), "draft_box_save_local");
        if (strLJIILJJIL == null) {
            if (ABManager.getInstance().getBooleanValue(true, "studio_enable_save_local_opt_review", 31744, false) && (((publishModel = param.getPublishModel()) != null && (saveModel2 = publishModel.getSaveModel()) != null && saveModel2.isWaterMark()) || ((publishModel2 = param.getPublishModel()) != null && (saveModel = publishModel2.getSaveModel()) != null && saveModel.getWatermarkStrategy() == 2))) {
                this.c = param;
                this.f11929t.LIZ = true;
                new MediaLocalDetectProcessor(param, this.p).LIZIZ(new ALambdaS241S0300000_18(this, param, (Executor) null, 17));
                return;
            }
            super.LJII(param, null);
            return;
        }
        C745420T5t c745420T5t2 = this.f11929t;
        c745420T5t2.LJFF = false;
        c745420T5t2.LJI = "pre_check_failed";
        C521100KOz c521100KOz = AbsTask.n;
        C0KP5 c0kp5 = C0KP4.LIZ;
        IllegalStateException illegalStateException = new IllegalStateException(strLJIILJJIL);
        c521100KOz.getClass();
        LIZIZ(C521100KOz.LIZ(c0kp5, strLJIILJJIL, illegalStateException));
    }

    public final Object LJIIZILJ(final InfiniPackData infiniPackData, final CreationData creationData, final boolean z, ContinuationImpl continuationImpl) {
        String str;
        String str2;
        String str3;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        if (infiniPackData.getNleString() == null) {
            if (cancellableContinuationImpl.isActive()) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
        } else {
            String creationId = creationData.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId);
            final C0TYY c0tyy = new C0TYY(creationId, infiniPackData, creationData, InfiniPackDataReviewerExtKt.LJJIL(infiniPackData), !z, 32);
            LJIIJ(c0tyy);
            c0tyy.LJIIL(10);
            c0tyy.LJ(new InterfaceC756350Tew() { // from class: X.0TXS
                @Override // X.InterfaceC756350Tew
                public final String LIZ() {
                    return "InfiniAbsSaveTask";
                }

                @Override // X.InterfaceC756350Tew
                public final void LIZIZ(NLEVideoEncodeSettings settings) {
                    String str4;
                    String str5;
                    String str6;
                    JSONObject jSONObject;
                    Intrinsics.checkNotNullParameter(settings, "settings");
                    HashMap<String, String> map = new HashMap<>();
                    Pair<String, JSONObject> pairLJII = C0TMS.LJII(creationData.getMainBusinessContext());
                    if (pairLJII != null && (jSONObject = pairLJII.second) != null) {
                        map.put(pairLJII.first, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    CreationData creationData2 = creationData;
                    if (CreationReviewerExtKt.LJJJZ(creationData2).isFastImportForLog()) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    map.put("te_is_fast_import", str4);
                    map.put("com.apple.quicktime.artwork", UploadInfoHelper.LJ(new C0TEQ(creationData2).LIZIZ(0)));
                    if (CreationReviewerExtKt.LLLLLL(creationData2)) {
                        MultiEditVideoStatusRecordData multiEditVideoRecordData = creationData2.getShootModel().getMultiEditVideoRecordData();
                        if (multiEditVideoRecordData != null) {
                            str5 = multiEditVideoRecordData.videoMetaData;
                        } else {
                            str5 = null;
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData2.getShootModel().getMultiEditVideoRecordData();
                            if (multiEditVideoRecordData2 == null || (str6 = multiEditVideoRecordData2.videoMetaData) == null) {
                                str6 = "";
                            }
                            map.put(MiPushMessage.KEY_DESC, str6);
                        }
                    }
                    settings.LJLJJLL(map);
                }
            });
            Pair<String, JSONObject> pairLJII = C0TMS.LJII(creationData.getMainBusinessContext());
            if (pairLJII != null && pairLJII.second != null) {
                String first = pairLJII.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pairLJII.second);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                c0tyy.LIZJ(first, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            if (CreationReviewerExtKt.LJJJZ(creationData).isFastImportForLog()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c0tyy.LIZJ("te_is_fast_import", str);
            c0tyy.LIZJ("com.apple.quicktime.artwork", UploadInfoHelper.LJ(new C0TEQ(creationData).LIZIZ(0)));
            if (CreationReviewerExtKt.LLLLLL(creationData)) {
                MultiEditVideoStatusRecordData multiEditVideoRecordData = creationData.getShootModel().getMultiEditVideoRecordData();
                if (multiEditVideoRecordData != null) {
                    str2 = multiEditVideoRecordData.videoMetaData;
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData.getShootModel().getMultiEditVideoRecordData();
                    if (multiEditVideoRecordData2 == null || (str3 = multiEditVideoRecordData2.videoMetaData) == null) {
                        str3 = "";
                    }
                    c0tyy.LIZJ(MiPushMessage.KEY_DESC, str3);
                }
            }
            if (C0TXV.LIZ()) {
                c0tyy.LJII();
            }
            c0tyy.LIZLLL(new INLEListenerCommon() { // from class: X.0TXY
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i, long j, float f, String str4) {
                    if (i == 4116) {
                        c0tyy.LJIILJJIL();
                    }
                }
            });
            c0tyy.LJIIIZ = new ALambdaS902S0100000_18(this, 72);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIIJ().LIZJ(creationId));
            sb.append(UUID.randomUUID());
            syntheticData.setSaveLocalOutputPath(StringBuilderCache.release(sb));
            C20726415wp c20726415wp = C20726415wp.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("infini split compile start ===>, pack = ");
            sb2.append(infiniPackData.getUuid());
            C1G59.LIZLLL(c20726415wp, "serialCompilePack", StringBuilderCache.release(sb2));
            if (VideoQualityScoreVideoEnable.LIZ()) {
                c0tyy.LJ(new C756590TfK(infiniPackData.getSyntheticData().getSaveLocalOutputPath()));
                c0tyy.LIZLLL(new VideoVqscoreNLEListener());
            }
            c0tyy.LIZ(infiniPackData.getSyntheticData().getSaveLocalOutputPath(), new INLEListenerCompile() { // from class: com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask$serialCompilePack$2$6
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileDone() {
                    this.LIZ.getClass();
                    C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("infini split compile success, pack = ");
                    sb3.append(infiniPackData.getUuid());
                    sb3.append(", cost = ");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1G59.LIZLLL(c20726415wp2, "serialCompilePack", StringBuilderCache.release(sb3));
                    C0T5T.LJ(new ALambdaS40S0310000_18(infiniPackData, z, creationData, this.LIZ, 1));
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Boolean bool = Boolean.TRUE;
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                    this.LIZ.LJIIL(c0tyy);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileProgress(float f) {
                    C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("split compile pack onProgress, pack = ");
                    sb3.append(infiniPackData.getUuid());
                    sb3.append(", progress = ");
                    sb3.append(f);
                    StringBuilderCache.release(sb3);
                    C1G59.LJFF(c20726415wp2, "serialCompilePack");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileError(int i, int i2, float f, String str4) {
                    AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("infini onCompileError, error: ");
                    sb3.append(i);
                    sb3.append(", ext: ");
                    sb3.append(i2);
                    sb3.append(", f: ");
                    sb3.append(f);
                    sb3.append(", msg: ");
                    sb3.append(str4);
                    String strRelease = StringBuilderCache.release(sb3);
                    absInfiniEditSceneSaveLocalTask.getClass();
                    AbsTask.LIZJ(strRelease);
                    C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("infini split onCompileError, pack = ");
                    sb4.append(infiniPackData.getUuid());
                    sb4.append(", cost = ");
                    sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb4.append(", error: ");
                    sb4.append(i);
                    sb4.append(", ext: ");
                    sb4.append(i2);
                    sb4.append(", f: ");
                    sb4.append(f);
                    sb4.append(", msg: ");
                    sb4.append(str4);
                    C1G59.LJII(c20726415wp2, "serialCompilePack", StringBuilderCache.release(sb4));
                    this.LIZ.LJIIJJI(c0tyy, infiniPackData.getSyntheticData().getSaveLocalOutputPath());
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIILLIIL(int i, String srcPath, String fileName, String str, boolean z) throws FileNotFoundException {
        String creationId;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (FileUtils.LIZJ(srcPath)) {
            String strLJFF = C1893040zFj.LJFF(i, srcPath, fileName, z, true, str);
            C20726415wp c20726415wp = C20726415wp.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file: ");
            sb.append(srcPath);
            sb.append("，album: ");
            sb.append(strLJFF);
            C1G59.LIZLLL(c20726415wp, "saveToAlbum", StringBuilderCache.release(sb));
            boolean zLIZJ = FileUtils.LIZJ(strLJFF);
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService draftMobService = DraftMobService.LIZ;
            BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.c;
            if (baseShortVideoContext != null && (editContextModel = baseShortVideoContext.getEditContextModel()) != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
            draftMobService.LIZLLL(creationId, strLJFF, zLIZJ);
            if (zLIZJ) {
                return strLJFF;
            }
            throw new FileNotFoundException(strLJFF);
        }
        throw new FileNotFoundException(srcPath);
    }
}
