package com.ss.android.ugc.aweme.publish;

import X.C0KP2;
import X.C0KP3;
import X.C0KP4;
import X.C0KP5;
import X.C0KP7;
import X.C0SDQ;
import X.C0TDB;
import X.C1893040zFj;
import X.C1FTD;
import X.C503140JhV;
import X.C520970KOm;
import X.C521100KOz;
import X.C526560KeB;
import X.C534990Krm;
import X.C747830TFa;
import X.C748080TFz;
import X.C749400TLb;
import X.C755690Tds;
import X.ExecutorC520850KOa;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcException;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS173S0400000_12;
import kotlin.jvm.internal.ALambdaS2S0500100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public abstract class AbsSaveTask extends AbsTask<VideoPublishEditModel, String> {
    public static final ExecutorC520850KOa s = ExecutorC520850KOa.a;
    public CallbackRunnable _d_p;
    public final Context p;
    public final Lazy q;
    public final List<Object> r;

    public abstract void LJIILL();

    public abstract Object LJIIZILJ(VideoPublishEditModel videoPublishEditModel, Continuation<? super String> continuation);

    public final int LJIIL() {
        return ((Number) this.q.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final C0KP4<String> LIZLLL() {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.c;
        if (videoPublishEditModel == null) {
            C521100KOz c521100KOz = AbsTask.n;
            C0KP5 c0kp5 = C0KP4.LIZ;
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("VideoPublishEditModel is null");
            c521100KOz.getClass();
            return C521100KOz.LIZ(c0kp5, null, illegalArgumentException);
        }
        C0KP4<String> c0kp4 = (C0KP4) BuildersKt__BuildersKt.runBlocking$default(null, new AbsSaveTask$onExecute$1$1(this, videoPublishEditModel, null), 1, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExecute runBlocking finished with ");
        sb.append(c0kp4);
        AbsTask.LIZJ(StringBuilderCache.release(sb));
        return c0kp4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final void LJ() {
        Integer numValueOf;
        String editMusicFrom;
        EditMusicModel editMusicModel;
        AVMusic aVMusic;
        Integer numValueOf2;
        String editMusicFrom2;
        EditMusicModel editMusicModel2;
        AVMusic aVMusic2;
        Integer numValueOf3;
        String editMusicFrom3;
        EditMusicModel editMusicModel3;
        AVMusic aVMusic3;
        Integer numValueOf4;
        String editMusicFrom4;
        EditMusicModel editMusicModel4;
        AVMusic aVMusic4;
        super.LJ();
        Task.Status status = this.e;
        if (status == Task.Status.RUNNING) {
            LJIILL();
            return;
        }
        if (status != Task.Status.FINISHED) {
            return;
        }
        C520970KOm c520970KOm = this.f11930m;
        String strValueOf = String.valueOf(c520970KOm.LIZJ - c520970KOm.LIZIZ);
        Object obj = this.d;
        if (obj instanceof C0KP3) {
            if (Intrinsics.areEqual(((C0KP3) obj).LIZIZ, "CloudSaveSuccess")) {
                return;
            }
            P p = this.c;
            Intrinsics.checkNotNull(p);
            SaveLocalModel saveLocalModel = ((VideoPublishEditModel) p).getSaveLocalModel();
            Intrinsics.checkNotNullExpressionValue(saveLocalModel, "getSaveLocalModel(...)");
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.c;
            if (videoPublishEditModel != null && (aVMusic4 = videoPublishEditModel.music) != null) {
                numValueOf4 = Integer.valueOf(aVMusic4.getPresenterDuration());
            } else {
                numValueOf4 = null;
            }
            VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) this.c;
            if (videoPublishEditModel2 != null && (editMusicModel4 = videoPublishEditModel2.getEditMusicModel()) != null) {
                editMusicFrom4 = editMusicModel4.getEditMusicFrom();
            } else {
                editMusicFrom4 = null;
            }
            C526560KeB.LIZIZ("", true, strValueOf, "video_edit_page", saveLocalModel, numValueOf4, editMusicFrom4, null);
            return;
        }
        if (obj instanceof C0KP2) {
            Throwable th = ((C0KP2) obj).LIZJ;
            if (th instanceof FileNotFoundException) {
                P p2 = this.c;
                Intrinsics.checkNotNull(p2);
                SaveLocalModel saveLocalModel2 = ((VideoPublishEditModel) p2).getSaveLocalModel();
                Intrinsics.checkNotNullExpressionValue(saveLocalModel2, "getSaveLocalModel(...)");
                VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) this.c;
                if (videoPublishEditModel3 != null && (aVMusic3 = videoPublishEditModel3.music) != null) {
                    numValueOf3 = Integer.valueOf(aVMusic3.getPresenterDuration());
                } else {
                    numValueOf3 = null;
                }
                VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) this.c;
                if (videoPublishEditModel4 != null && (editMusicModel3 = videoPublishEditModel4.getEditMusicModel()) != null) {
                    editMusicFrom3 = editMusicModel3.getEditMusicFrom();
                } else {
                    editMusicFrom3 = null;
                }
                C526560KeB.LIZIZ("local_save_failed", false, strValueOf, "video_edit_page", saveLocalModel2, numValueOf3, editMusicFrom3, null);
                return;
            }
            if (th instanceof EcException) {
                return;
            }
            P p3 = this.c;
            Intrinsics.checkNotNull(p3);
            SaveLocalModel saveLocalModel3 = ((VideoPublishEditModel) p3).getSaveLocalModel();
            Intrinsics.checkNotNullExpressionValue(saveLocalModel3, "getSaveLocalModel(...)");
            VideoPublishEditModel videoPublishEditModel5 = (VideoPublishEditModel) this.c;
            if (videoPublishEditModel5 != null && (aVMusic2 = videoPublishEditModel5.music) != null) {
                numValueOf2 = Integer.valueOf(aVMusic2.getPresenterDuration());
            } else {
                numValueOf2 = null;
            }
            VideoPublishEditModel videoPublishEditModel6 = (VideoPublishEditModel) this.c;
            if (videoPublishEditModel6 != null && (editMusicModel2 = videoPublishEditModel6.getEditMusicModel()) != null) {
                editMusicFrom2 = editMusicModel2.getEditMusicFrom();
            } else {
                editMusicFrom2 = null;
            }
            C526560KeB.LIZIZ("merge_failed", false, strValueOf, "video_edit_page", saveLocalModel3, numValueOf2, editMusicFrom2, null);
            return;
        }
        if (!(obj instanceof C0KP7)) {
            return;
        }
        P p4 = this.c;
        Intrinsics.checkNotNull(p4);
        SaveLocalModel saveLocalModel4 = ((VideoPublishEditModel) p4).getSaveLocalModel();
        Intrinsics.checkNotNullExpressionValue(saveLocalModel4, "getSaveLocalModel(...)");
        VideoPublishEditModel videoPublishEditModel7 = (VideoPublishEditModel) this.c;
        if (videoPublishEditModel7 != null && (aVMusic = videoPublishEditModel7.music) != null) {
            numValueOf = Integer.valueOf(aVMusic.getPresenterDuration());
        } else {
            numValueOf = null;
        }
        VideoPublishEditModel videoPublishEditModel8 = (VideoPublishEditModel) this.c;
        if (videoPublishEditModel8 != null && (editMusicModel = videoPublishEditModel8.getEditMusicModel()) != null) {
            editMusicFrom = editMusicModel.getEditMusicFrom();
        } else {
            editMusicFrom = null;
        }
        C526560KeB.LIZIZ("user_cancel", false, strValueOf, "video_edit_page", saveLocalModel4, numValueOf, editMusicFrom, null);
    }

    public final <T> T LJIJ(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        ((ArrayList) this.r).remove(t2);
        return t2;
    }

    public static String LJIIIIZZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        model.getPublishModel().setSaveModel(C749400TLb.LIZJ());
        if (model.getPublishModel().getSaveModel() == null) {
            return "VideoPublishEditModel.publishModel.saveModel is null";
        }
        return null;
    }

    public static String LJIIIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EditMusicModel editMusicModel = model.getEditMusicModel();
        Intrinsics.checkNotNullExpressionValue(editMusicModel, "getEditMusicModel(...)");
        Music music = editMusicModel.getMusic();
        if (music != null && music.isPreventDownload()) {
            return C534990Krm.LIZ(R.string.__res_0x7f117778);
        }
        EditMusicModel editMusicModel2 = model.getEditMusicModel();
        Intrinsics.checkNotNullExpressionValue(editMusicModel2, "getEditMusicModel(...)");
        Music music2 = editMusicModel2.getMusic();
        if (music2 != null && music2.getMusicStatus() == 0) {
            return C534990Krm.LIZ(R.string.__res_0x7f116026);
        }
        return null;
    }

    public String LJIILLIIL(VideoPublishEditModel param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (2 != LJIIL() && !CreativePermissionManager.LJFF(9, this.p) && !TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ()) {
            return "Permission WRITE_EXTERNAL_STORAGE is required.";
        }
        return LJIIIIZZ(param);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSaveTask(Context context, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = context;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(381));
        this.r = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.publish.AbsTask
    public final void LJII(VideoPublishEditModel videoPublishEditModel, Executor executor) {
        VideoPublishEditModel param = videoPublishEditModel;
        Intrinsics.checkNotNullParameter(param, "param");
        String strLJIILLIIL = LJIILLIIL(param);
        if (strLJIILLIIL == null) {
            super.LJII(param, null);
            return;
        }
        C521100KOz c521100KOz = AbsTask.n;
        C0KP5 c0kp5 = C0KP4.LIZ;
        IllegalStateException illegalStateException = new IllegalStateException(strLJIILLIIL);
        c521100KOz.getClass();
        LIZIZ(C521100KOz.LIZ(c0kp5, strLJIILLIIL, illegalStateException));
    }

    public static Object LJIILIIL(VideoPublishEditModel videoPublishEditModel, List list) throws FileNotFoundException {
        videoPublishEditModel.getSaveLocalModel().setStartCopyFileTime(Boxing.boxLong(System.currentTimeMillis()));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0SDQ) it.next()).LIZ);
        }
        boolean zLJIJJ = LJIJJ(videoPublishEditModel, arrayList);
        if (videoPublishEditModel.getSaveLocalModel().getStartCopyFileTime() != null) {
            SaveLocalModel saveLocalModel = videoPublishEditModel.getSaveLocalModel();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long startCopyFileTime = videoPublishEditModel.getSaveLocalModel().getStartCopyFileTime();
            Intrinsics.checkNotNull(startCopyFileTime);
            saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
        }
        if (zLJIJJ) {
            return CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS365S0000000_12.get$arr$(617), 31, null);
        }
        throw new FileNotFoundException();
    }

    public final Object LJIIJ(VideoPublishEditModel videoPublishEditModel, ContinuationImpl continuationImpl) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter(null, VideoPublishEditModelExt.LJJLIIIJJI(videoPublishEditModel), false, 12);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ((ArrayList) this.r).add(vEImagePublishEditPresenter);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        vEImagePublishEditPresenter.LIZ(videoPublishEditModel, string, new ALambdaS2S0500100_12(videoPublishEditModel, (VideoPublishEditModel) this, (AbsSaveTask) jCurrentTimeMillis, (long) vEImagePublishEditPresenter, (VEImagePublishEditPresenter) atomicBoolean, (AtomicBoolean) safeContinuation, (Continuation<? super List<C0SDQ>>) 1), new ALambdaS173S0400000_12(this, (AbsSaveTask) vEImagePublishEditPresenter, (VEImagePublishEditPresenter) atomicBoolean, (AtomicBoolean) safeContinuation, (Continuation<? super List<C0SDQ>>) 0));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    public static Object LJIILJJIL(VideoPublishEditModel videoPublishEditModel, String str) throws FileNotFoundException {
        videoPublishEditModel.getSaveLocalModel().setStartCopyFileTime(Boxing.boxLong(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        String localTempPath = videoPublishEditModel.getLocalTempPath();
        Intrinsics.checkNotNullExpressionValue(localTempPath, "getLocalTempPath(...)");
        String localTempPath2 = videoPublishEditModel.getLocalTempPath();
        Intrinsics.checkNotNullExpressionValue(localTempPath2, "getLocalTempPath(...)");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) localTempPath2, "/", 0, false, 6, (Object) null) + 1;
        String localTempPath3 = videoPublishEditModel.getLocalTempPath();
        Intrinsics.checkNotNullExpressionValue(localTempPath3, "getLocalTempPath(...)");
        String strSubstring = localTempPath.substring(iLastIndexOf$default, StringsKt__StringsKt.lastIndexOf$default((CharSequence) localTempPath3, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        try {
            String strLJIJI = LJIJI(3, str, StringBuilderCache.release(sb), true);
            if (videoPublishEditModel.getSaveLocalModel().getStartCopyFileTime() != null) {
                SaveLocalModel saveLocalModel = videoPublishEditModel.getSaveLocalModel();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long startCopyFileTime = videoPublishEditModel.getSaveLocalModel().getStartCopyFileTime();
                Intrinsics.checkNotNull(startCopyFileTime);
                saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
            }
            return strLJIJI;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.abs48", "hanvisynres", "java/lang/Throwable", ProfileManager.VERSION);
            throw new FileNotFoundException();
        }
    }

    public static boolean LJIJJ(VideoPublishEditModel model, List imagePaths) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Iterator it = imagePaths.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                File file = new File(str);
                if (file.exists()) {
                    JSONObject jSONObjectPut = new JSONObject().put("product", "aweme");
                    if (imagePaths.size() == 1) {
                        jSONObjectPut.put("prop_list", model.getStickers());
                    }
                    String absolutePath = file.getAbsolutePath();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", jSONObjectPut))));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    FileMetaInfoQueryManager.LJIJ(absolutePath, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(str, ".", (String) null, 2, (Object) null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
                    sb.append(System.currentTimeMillis());
                    sb.append('.');
                    sb.append(strSubstringAfterLast$default);
                    String strRelease = StringBuilderCache.release(sb);
                    String absolutePath2 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    LJIJI(4, absolutePath2, strRelease, false);
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.abs48", "satalb", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("copy image error : ");
                sb2.append(th.getMessage());
                AbsTask.LIZJ(StringBuilderCache.release(sb2));
            }
        }
        return z;
    }

    public static String LJIJI(int i, String filePath, String fileName, boolean z) throws FileNotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (FileUtils.LIZJ(filePath)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToAlbum, file: ");
            sb.append(filePath);
            AbsTask.LIZJ(StringBuilderCache.release(sb));
            if (!z && StringsKt__StringsJVMKt.endsWith$default(fileName, LiveAudienceAvatarConfig.V2, false, 2, null)) {
                str = "image/webp";
            } else {
                str = "";
            }
            String strLJFF = C1893040zFj.LJFF(i, filePath, fileName, z, true, str);
            if (FileUtils.LIZJ(strLJFF)) {
                return strLJFF;
            }
            throw new FileNotFoundException(strLJFF);
        }
        throw new FileNotFoundException("File path is null");
    }

    public final Object LJIIJJI(final VideoPublishEditModel videoPublishEditModel, Boolean bool, String str, ContinuationImpl continuationImpl) {
        boolean zIsWaterMarkChecked;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        C747830TFa.LIZ(0);
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.OLD_VIDEO_SAVE_LOCAL, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        UploadSaveModel saveModel = videoPublishEditModel.getPublishModel().getSaveModel();
        if (saveModel != null) {
            if (bool != null) {
                zIsWaterMarkChecked = bool.booleanValue();
            } else {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled()) {
                    zIsWaterMarkChecked = privacyPermissionService.isWaterMarkChecked(null);
                } else if (!C503140JhV.LIZ()) {
                    zIsWaterMarkChecked = true;
                } else {
                    zIsWaterMarkChecked = false;
                }
            }
            saveModel.setWaterMark(zIsWaterMarkChecked);
        }
        if (videoPublishEditModel.getSaveLocalModel().getStartDownloadTime() == null) {
            videoPublishEditModel.getSaveLocalModel().setStartDownloadTime(Boxing.boxLong(this.f11930m.LIZIZ));
        }
        if (videoPublishEditModel.canSkipVECompile()) {
            String videoPath = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoPath();
            Result.m1866constructorimpl(videoPath);
            safeContinuation.resumeWith(videoPath);
        } else {
            final C755690Tds<SynthetiseResult> c755690TdsCreateVideoSynthesisFuture = new C748080TFz().createVideoSynthesisFuture(videoPublishEditModel, str);
            Intrinsics.checkNotNullExpressionValue(c755690TdsCreateVideoSynthesisFuture, "createVideoSynthesisFuture(...)");
            ((ArrayList) this.r).add(c755690TdsCreateVideoSynthesisFuture);
            c755690TdsCreateVideoSynthesisFuture.LIZLLL(s, new Runnable() { // from class: X.0KOG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJ(c755690TdsCreateVideoSynthesisFuture);
                    String localTempPath = videoPublishEditModel.getLocalTempPath();
                    if (localTempPath != null && localTempPath.length() != 0) {
                        Continuation<String> continuation = safeContinuation;
                        Result.m1866constructorimpl(localTempPath);
                        continuation.resumeWith(localTempPath);
                    } else {
                        Continuation<String> continuation2 = safeContinuation;
                        Object objCreateFailure = ResultKt.createFailure(new RuntimeException("Video synthetic returns null"));
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation2.resumeWith(objCreateFailure);
                    }
                }
            });
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }
}
