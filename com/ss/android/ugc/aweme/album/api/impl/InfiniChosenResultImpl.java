package com.ss.android.ugc.aweme.album.api.impl;

import X.C0GIE;
import X.C0QLQ;
import X.C0QN0;
import X.C0TMS;
import X.C0UAS;
import X.C1879630yu6;
import X.C1879640yu7;
import X.C1G59;
import X.C2268221DjV;
import X.C23659098s;
import X.C421990GZu;
import X.C678300QcL;
import X.C701330RWe;
import X.C703430Rbm;
import X.C706770RhA;
import X.C739250SsS;
import X.C739390Ssg;
import X.C743850Szs;
import X.C756150Tec;
import X.C756160Ted;
import X.C772280UBb;
import X.HandlerC285110Azi;
import X.InterfaceC679930Qey;
import X.InterfaceC703360Rbf;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import Y.AOSubscribeS49S1200000_9;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.extra.UploadContentNextEvent;
import com.ss.android.ugc.aweme.album.extra.UploadTrayClickNextEvent;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.infini.InfiniChosenResultMusicProcessor;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteToEditStyle;
import com.ss.android.ugc.aweme.property.LivePhotoStatisticFix;
import com.ss.android.ugc.aweme.publish.PublishProgressOpt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.AlbumData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.launcher.InfiniGoNextLauncher;
import com.ss.android.ugc.aweme.shortvideo.infini.launcher.SkipEditFlashStickerHelper;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.CreativeEffectImageTemplateService;
import com.ss.android.vesdk.VEUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.NoteEditModel;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.ALambdaS9S1500000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public class InfiniChosenResultImpl implements C0QLQ {
    public final Activity a;
    public final LifecycleOwner b;
    public final InterfaceC703360Rbf c;
    public final long d;
    public final long e;
    public InterfaceC679930Qey f;
    public Disposable g;
    public Tarot h;
    public TarotV2 i;
    public long j;
    public HandlerC285110Azi k;

    @Override // X.C0QLQ
    public boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public Activity LJIIL() {
        return this.a;
    }

    public final void LJIIIZ() {
        HandlerC285110Azi handlerC285110Azi = this.k;
        if (handlerC285110Azi != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 163));
    }

    @Override // X.C0QLQ
    public void LIZ(Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        arrayList.addAll(parcelableArrayListExtra);
        ShortVideoContext shortVideoContext = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        if (shortVideoContext != null) {
            AICreationModel aICreationModelLJI = (AICreationModel) data.getParcelableExtra("extra_ai_creation_model");
            if (aICreationModelLJI == null) {
                aICreationModelLJI = C701330RWe.LJI(shortVideoContext);
            }
            LJIILLIIL(this, arrayList, shortVideoContext, aICreationModelLJI, null, data, 8);
        } else {
            shortVideoContext = null;
        }
        Iterator it = arrayList.iterator();
        long j = 0;
        while (it.hasNext()) {
            MediaModel mediaModel = (MediaModel) it.next();
            if (mediaModel.isVideoType()) {
                long duration = mediaModel.getDuration();
                if (duration < this.d) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 164));
                    C678300QcL.LIZ(1);
                    return;
                }
                j += duration;
            }
        }
        if (j > this.e) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 165));
            C678300QcL.LIZ(2);
        } else {
            LJIIJJI(arrayList, shortVideoContext, data, null, null);
        }
    }

    public static ClipComposer LJII(MyMediaModel model) {
        String strLJIIIZ;
        boolean z;
        MediaModel videoModel;
        Intrinsics.checkNotNullParameter(model, "model");
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer.setType(InfiniResourceMode.VIDEO);
        clipComposer.setAlbumId(model.getId());
        C703430Rbm.LIZ(clipComposer, model);
        LivePhotoExportModel livePhotoExportModel = model.x;
        String unzipPath = null;
        if (livePhotoExportModel != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
            strLJIIIZ = videoModel.getFileLocalUriPath();
        } else {
            strLJIIIZ = null;
        }
        clipComposer.setFileUri(model.getFileLocalUriPath());
        if (strLJIIIZ == null) {
            strLJIIIZ = AlbumExtensionKt.LJIIIZ(model);
        }
        clipComposer.setFileUrl(strLJIIIZ);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        Uri uriFromFile = Uri.fromFile(new File(clipComposer.getFileUrl()));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(applicationLIZIZ, uriFromFile, true, null);
        boolean z2 = false;
        if (c756160TedLIZJ != null) {
            clipComposer.setOriginWidth(c756160TedLIZJ.LIZ);
            clipComposer.setOriginHeight(c756160TedLIZJ.LIZIZ);
            clipComposer.setDuration(c756160TedLIZJ.LJFF);
            clipComposer.setStartTime(0);
            clipComposer.setEndTime(c756160TedLIZJ.LJFF);
            clipComposer.setStartTimeInTrack(0);
            clipComposer.setEndTimeInTrack(clipComposer.getDuration());
            clipComposer.setOriginFps(c756160TedLIZJ.LJII);
            clipComposer.setOriginBitrate(c756160TedLIZJ.LJI);
            clipComposer.setOriginCodeId(c756160TedLIZJ.LJIIIIZZ);
            clipComposer.setOriginMimeType(c756160TedLIZJ.LJIILIIL);
            clipComposer.setOriginColorSpace(c756160TedLIZJ.LJIIZILJ);
            clipComposer.setOriginFileSize(c756160TedLIZJ.LIZJ);
            clipComposer.setOriginOrientation(c756160TedLIZJ.LJ);
            clipComposer.setOriginRotation(c756160TedLIZJ.LIZLLL);
            clipComposer.setHDR(c756160TedLIZJ.LJIIJJI);
            clipComposer.setFastImport(c756160TedLIZJ.LIZ());
            clipComposer.setFastImportErrorCode(c756160TedLIZJ.LJIILL);
            if (!clipComposer.isFastImport() && !c756160TedLIZJ.LJIIL) {
                z = true;
            } else {
                z = false;
            }
            clipComposer.setNeedTranscode(z);
        }
        long value = LivePhotoEditExperiments.getValue();
        if (clipComposer.getDuration() > 0) {
            z2 = true;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z2), Long.valueOf(clipComposer.getDuration() / 3));
        Long lValueOf = Long.valueOf(LivePhotoEditExperiments.getValue());
        if (objLIZ == null) {
            objLIZ = lValueOf;
        }
        Long lValueOf2 = Long.valueOf(Math.min(value, ((Number) objLIZ).longValue()));
        Boolean bool = Boolean.TRUE;
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        Effect effect = AlbumLivePhotoRepo.LIZJ;
        if (effect != null) {
            unzipPath = effect.getUnzipPath();
        }
        clipComposer.setEndTransition(new Triple<>(lValueOf2, bool, unzipPath));
        clipComposer.setLivePhoto(true);
        return clipComposer;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InfiniChosenResultImpl(Activity activity, LifecycleOwner lifecycleOwner) {
        this(activity, lifecycleOwner, null, 0L, 3600000L);
        String str = ShortVideoConfig.LJJIIZI;
    }

    public final Observable LJIILIIL(String creationId, List selectMediaModel) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Observable observableDoOnNext = Observable.create(new AOSubscribeS49S1200000_9(this, creationId, selectMediaModel, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(34), 1));
        Intrinsics.checkNotNull(observableDoOnNext);
        return observableDoOnNext;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063 A[PHI: r0
      0x0063: PHI (r0v46 X.0yu6) = (r0v9 X.0yu6), (r0v52 X.0yu6) binds: [B:20:0x0061, B:14:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl.LJIIIIZZ(java.lang.String, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0293 A[LOOP:0: B:66:0x028d->B:68:0x0293, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.services.composer.editor.PackComposer LJI(com.ss.android.ugc.aweme.album.model.MyMediaModel r14, boolean r15, android.content.Intent r16) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl.LJI(com.ss.android.ugc.aweme.album.model.MyMediaModel, boolean, android.content.Intent):com.ss.android.ugc.aweme.services.composer.editor.PackComposer");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public final void LJIILJJIL(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
        String prePage;
        FlashMobInfoStruct flashMobInfoStruct;
        Pair pair;
        AICreationModel aICreationModel;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C0GIE retryController;
        if (AIGCRetryConfig.LIZ() && (aICreationModel = (AICreationModel) intent.getParcelableExtra("extra_ai_creation_model")) != null && aICreationModel.getLoraRetryContext() != null && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (retryController = iAICreationQueueServiceAiCreationQueueService.getRetryController()) != null) {
            retryController.LJ(LJIIL(), AFLambdaS314S0000000_16.get$arr$(70));
        }
        if (intent.getBooleanExtra("extra_from_note_click", false)) {
            if (((Boolean) CreateImageAlbumNoteToEditStyle.LIZ.getValue()).booleanValue()) {
                new InfiniGoNextLauncher(shortVideoContext).LIZIZ(LJIIL(), infiniComposer, intent);
                return;
            }
            Serializable serializableExtra = intent.getSerializableExtra("extra_last_publish_music");
            if (serializableExtra != null && (serializableExtra instanceof AVMusic)) {
                InfiniChosenResultMusicProcessor infiniChosenResultMusicProcessor = new InfiniChosenResultMusicProcessor(shortVideoContext, this.c);
                AVMusic music = (AVMusic) serializableExtra;
                Intrinsics.checkNotNullParameter(music, "music");
                Audio audio = new Audio();
                music.setMusicTrimState(null);
                audio.setPreparedMusic(music);
                audio.setEnableLoop(infiniChosenResultMusicProcessor.LIZ.b.E);
                audio.setImportMusicId(infiniChosenResultMusicProcessor.LIZ.A5);
                audio.setMusicRecType(infiniChosenResultMusicProcessor.LIZ.l);
                audio.setPresetMusicSource(0);
                audio.setSelectedFrom(infiniChosenResultMusicProcessor.LIZ.g);
                infiniComposer.audio(audio);
            }
            InfiniGoNextLauncher infiniGoNextLauncher = new InfiniGoNextLauncher(shortVideoContext);
            Activity activity = LJIIL();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
            RecordPerfData recordPerfData = (RecordPerfData) intent.getParcelableExtra("extra_record_perf_data");
            if (recordPerfData == null || (prePage = recordPerfData.getPrePage()) == null) {
                prePage = "album";
            }
            CreationData creationDataLIZ = infiniGoNextLauncher.LIZ(infiniComposer, intent, prePage, true);
            NoteEditModel noteEditModel = new NoteEditModel(null, null, null, null, null, null, null);
            noteEditModel.setSkipEditToPublish(Boolean.TRUE);
            creationDataLIZ.setNoteEditModel(noteEditModel);
            if (infiniGoNextLauncher.LIZ.getEditReportModel().getFlashMobStruct() != null) {
                InfiniProjectStickerData projectStickerData = creationDataLIZ.getEditorData().getProjectStickerData();
                SkipEditFlashStickerHelper skipEditFlashStickerHelper = SkipEditFlashStickerHelper.LIZ;
                ShortVideoContext shortVideoContext2 = infiniGoNextLauncher.LIZ;
                skipEditFlashStickerHelper.getClass();
                Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
                InteractStickerStruct flashMobStruct = shortVideoContext2.getEditReportModel().getFlashMobStruct();
                if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null) {
                    InteractStickerStruct flashMobStruct2 = shortVideoContext2.getEditReportModel().getFlashMobStruct();
                    Intrinsics.checkNotNull(flashMobStruct2);
                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(flashMobStruct2);
                    if (normalTrackTimeStampLJ == null) {
                        normalTrackTimeStampLJ = new NormalTrackTimeStamp();
                    }
                    if (normalTrackTimeStampLJ.getX() >= 1.0f && normalTrackTimeStampLJ.getY() >= 1.0f) {
                        float rotation = normalTrackTimeStampLJ.getRotation();
                        Float scale = normalTrackTimeStampLJ.getScale();
                        Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                        float f = 2;
                        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(24, rotation, scale.floatValue(), new PointF(normalTrackTimeStampLJ.getX() + (normalTrackTimeStampLJ.getWidth() / f), normalTrackTimeStampLJ.getY() + (normalTrackTimeStampLJ.getHeight() / f)), new PointF(0.0f, 0.0f), 0.0f, 0.0f, null, 24, null, null, null);
                        InteractStickerStruct flashMobStruct3 = shortVideoContext2.getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct3 != null) {
                            flashMobStruct3.setTrackList(interactStickerStructLIZ.getTrackList());
                        }
                    } else {
                        Pair pair2 = TuplesKt.to(Integer.valueOf(C706770RhA.LJIIIZ(C2268221DjV.LIZIZ())), Integer.valueOf(AVScreenAdaptPresenter.LIZ.LIZ()));
                        int iIntValue = ((Number) pair2.getFirst()).intValue();
                        int iIntValue2 = ((Number) pair2.getSecond()).intValue();
                        C743850Szs c743850Szs = C743850Szs.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("canvasWidth:");
                        sb.append(iIntValue);
                        sb.append(" canvasHeight:");
                        sb.append(iIntValue2);
                        c743850Szs.LJIILIIL("PublishFlashmob", "calculateDefaultPosition", StringBuilderCache.release(sb));
                        if (iIntValue > 0 && iIntValue2 > 0) {
                            C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
                            SkipEditFlashStickerHelper.LIZ().D1(flashMobInfoStruct);
                            SkipEditFlashStickerHelper.LIZ().measure(View.MeasureSpec.makeMeasureSpec(iIntValue, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(iIntValue2, Integer.MIN_VALUE));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("measuredWidth: ");
                            sb2.append(SkipEditFlashStickerHelper.LIZ().getMeasuredWidth());
                            sb2.append(" measuredHeight:");
                            sb2.append(SkipEditFlashStickerHelper.LIZ().getMeasuredHeight());
                            c743850Szs.LJIILIIL("PublishFlashmob", "calculateDefaultPosition", StringBuilderCache.release(sb2));
                            int measuredWidth = SkipEditFlashStickerHelper.LIZ().getMeasuredWidth();
                            int measuredHeight = SkipEditFlashStickerHelper.LIZ().getMeasuredHeight();
                            float f2 = measuredWidth;
                            FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
                            float actualDefaultScale = f2 * companion.getActualDefaultScale();
                            float actualDefaultScale2 = measuredHeight * companion.getActualDefaultScale();
                            float fLIZ = ((actualDefaultScale * 0.5f) + C739390Ssg.LIZ(24.0f)) / iIntValue;
                            float fLIZ2 = (((0.5f * actualDefaultScale2) + C739390Ssg.LIZ(86.0f)) + 30.0f) / iIntValue2;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(" stickerWidth:");
                            sb3.append(actualDefaultScale);
                            sb3.append(" stickerHeight:");
                            sb3.append(actualDefaultScale2);
                            sb3.append(" centerX:");
                            sb3.append(fLIZ);
                            sb3.append(" centerY:");
                            sb3.append(fLIZ2);
                            c743850Szs.LJIILIIL("PublishFlashmob", "calculateTargetPosition", StringBuilderCache.release(sb3));
                            pair = TuplesKt.to(Float.valueOf(fLIZ), Float.valueOf(fLIZ2));
                        } else {
                            pair = TuplesKt.to(Float.valueOf(0.29f), Float.valueOf(0.22f));
                        }
                        InteractStickerStruct interactStickerStructLIZ2 = C739250SsS.LIZ(24, 0.0f, 0.8f, new PointF(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue()), new PointF(0.0f, 0.0f), 0.0f, 0.0f, null, 24, null, null, null);
                        InteractStickerStruct flashMobStruct4 = shortVideoContext2.getEditReportModel().getFlashMobStruct();
                        if (flashMobStruct4 != null) {
                            flashMobStruct4.setTrackList(interactStickerStructLIZ2.getTrackList());
                        }
                    }
                }
                projectStickerData.setFlashMobStickerStruct(shortVideoContext2.getEditReportModel().getFlashMobStruct());
            }
            C2268221DjV.LIZ().LJJIIJ().LJIJJ(activity, infiniComposer, creationDataLIZ, StartPublishPageFrom.ALBUM);
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            new InfiniGoNextLauncher(shortVideoContext).LIZIZ(LJIIL(), infiniComposer, intent);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public InfiniChosenResultImpl(Activity activity, LifecycleOwner lifecycleOwner, InterfaceC703360Rbf interfaceC703360Rbf, long j, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = activity;
        this.b = lifecycleOwner;
        this.c = interfaceC703360Rbf;
        this.d = j;
        this.e = j2;
    }

    public InfiniComposer LJ(List<MyMediaModel> selectMediaModel, Audio audio, Integer num, boolean z, Intent intent) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        System.currentTimeMillis();
        return CreationDslKt.infini(new ALambdaS239S0300000_16((List) selectMediaModel, (List<MyMediaModel>) num, (Integer) audio, (Audio) 9));
    }

    public final void LJIIJ(List<? extends MediaModel> selectMediaModel, final ShortVideoContext shortVideoContext, final Intent data, final Function0<Unit> function0, final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        Intrinsics.checkNotNullParameter(data, "data");
        System.currentTimeMillis();
        String str = shortVideoContext.F;
        if (str == null) {
            str = "";
        }
        Observable observableLJIILIIL = LJIILIIL(str, selectMediaModel);
        Intrinsics.checkNotNull(shortVideoContext);
        Observable observableJust = Observable.just(new InfiniChosenResultMusicProcessor(shortVideoContext, this.c).LIZ(true));
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        final ArrayList arrayList = new ArrayList();
        final AFLambdaS425S0000000_12 aFLambdaS425S0000000_12 = AFLambdaS425S0000000_12.get$arr$(6);
        Observable.zip(observableLJIILIIL, observableJust, new BiFunction(aFLambdaS425S0000000_12) { // from class: X.0Rbq
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS425S0000000_12, "function");
                this.LIZ = aFLambdaS425S0000000_12;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).map(new AFunctionS449S0100000_16((Function1) new ALambdaS94S0400000_16(shortVideoContext, (ShortVideoContext) data, (Intent) arrayList, (List<MyMediaModel>) this, (InfiniChosenResultImpl) 0), 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InfiniComposer>() { // from class: X.0RC9
            @Override // io.reactivex.Observer
            public final void onComplete() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.g = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(e.getMessage());
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(InfiniComposer infiniComposer) {
                String stringExtra;
                InfiniComposer infiniComposer2 = infiniComposer;
                Intrinsics.checkNotNullParameter(infiniComposer2, "infiniComposer");
                shortVideoContext.getEditReportModel().setContentSource("upload");
                data.putExtra("content_source", "upload");
                C0T5T.LJ(new ALambdaS541S0200000_16(shortVideoContext, infiniComposer2, 18));
                Intent intent = data;
                if (intent != null && (stringExtra = intent.getStringExtra("image_template_model")) != null && stringExtra.length() != 0) {
                    C2268221DjV.LIZ().LJLLI().LIZIZ();
                    C2268221DjV.LIZ().LJLLI().LIZ(stringExtra, new ALambdaS9S1500000_18(shortVideoContext, (ShortVideoContext) data, (Intent) infiniComposer2, (InfiniComposer) arrayList, (List<MyMediaModel>) stringExtra, (String) this.a, (InfiniChosenResultImpl) 0));
                } else {
                    C0RC2.LIZ(data, infiniComposer2, shortVideoContext, arrayList);
                    this.a.LJIILJJIL(data, infiniComposer2, shortVideoContext);
                }
            }
        });
    }

    public final void LJIIJJI(final List<? extends MediaModel> videosInfo, final ShortVideoContext shortVideoContext, final Intent data, final Function0<Unit> function0, final Function1<? super String, Unit> function1) {
        TarotV2 tarotV2;
        final C0QN0 c0qn0;
        Tarot tarot;
        int i;
        Intrinsics.checkNotNullParameter(videosInfo, "videosInfo");
        Intrinsics.checkNotNullParameter(data, "data");
        this.j = System.currentTimeMillis();
        Iterator<? extends MediaModel> it = videosInfo.iterator();
        boolean zIsVideoType = false;
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                break;
            }
            MediaModel next = it.next();
            if (!zIsVideoType) {
                zIsVideoType = next.isVideoType();
            }
            Tarot tarot2 = this.h;
            if (tarot2 != null) {
                Uri uri = Uri.parse(next.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                if (next.isVideoType()) {
                    i = 2;
                } else {
                    i = 1;
                }
                tarot2.LIZ(i, uri);
            }
            TarotV2 tarotV22 = this.i;
            if (tarotV22 != null) {
                Uri uri2 = Uri.parse(next.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                if (next.isVideoType()) {
                    i2 = 2;
                }
                tarotV22.LIZ(i2, uri2);
            }
        }
        final String stringExtra = data.getStringExtra("image_template_model");
        Tarot tarot3 = this.h;
        if (((tarot3 == null || !tarot3.LJ()) && (((tarotV2 = this.i) == null || !tarotV2.LJ()) && zIsVideoType)) || (stringExtra != null && stringExtra.length() != 0)) {
            if (PublishProgressOpt.LIZ().getImportProgressOpt() && ((tarot = this.h) != null || this.i != null)) {
                c0qn0 = new C0QN0(tarot, this.i, videosInfo, this.b);
            } else {
                c0qn0 = null;
            }
            if (this.k == null && LJIIL() != null) {
                HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this.b);
                QmiHandler.setName2(handlerC285110Azi, "InfiniChosenResultImpl_showLoadingIfNeed$tools_creative_albums_release_safeHandler");
                this.k = handlerC285110Azi;
            }
            HandlerC285110Azi handlerC285110Azi2 = this.k;
            if (handlerC285110Azi2 != null) {
                handlerC285110Azi2.postDelayed(new Runnable() { // from class: X.0Qbf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LJIIL() == null) {
                            return;
                        }
                        InfiniChosenResultImpl infiniChosenResultImpl = this.a;
                        C0QN0 c0qn02 = c0qn0;
                        if (infiniChosenResultImpl.f == null) {
                            Activity activityLJIIL = infiniChosenResultImpl.LJIIL();
                            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                            creativeStyleProgressBuilder.LIZ.LIZJ = infiniChosenResultImpl.LJIIL().getString(R.string.__res_0x7f114e44);
                            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(infiniChosenResultImpl, 1422);
                            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                            c1883160yzn.LJII = aCListenerS40S0100000_2;
                            if (c0qn02 != null) {
                                c1883160yzn.LIZIZ = true;
                            }
                            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJIIL, 1600, creativeStyleProgressBuilder);
                            interfaceC679930QeyLIZ.show();
                            infiniChosenResultImpl.f = interfaceC679930QeyLIZ;
                        }
                        if (c0qn02 != null) {
                            ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(infiniChosenResultImpl, 111);
                            c0qn02.LIZIZ = aLambdaS900S0100000_16;
                            aLambdaS900S0100000_16.invoke(Integer.valueOf(c0qn02.LIZ()));
                        }
                        InterfaceC679930Qey interfaceC679930Qey = infiniChosenResultImpl.f;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.show();
                        }
                    }
                }, 500L);
            }
        }
        C1G59.LJIILIIL(C0UAS.LIZIZ, "start waitForSyncResult. ");
        DefaultSchedules.LIZ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$doTarotChosenResult$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final List<C1879630yu6> arrayList;
                C0UAS c0uas = C0UAS.LIZIZ;
                C1G59.LJIILIIL(c0uas, "execute waitForSyncResult. ");
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InfiniChosenResultImpl infiniChosenResultImpl = this.a;
                    Tarot tarot4 = infiniChosenResultImpl.h;
                    if (tarot4 != null) {
                        arrayList = tarot4.LJII();
                    } else {
                        TarotV2 tarotV23 = infiniChosenResultImpl.i;
                        if (tarotV23 != null) {
                            arrayList = tarotV23.LJIIIZ();
                        } else {
                            arrayList = new ArrayList<>();
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("waitForSyncResult waited ");
                    sb.append(jCurrentTimeMillis2);
                    C1G59.LJIILIIL(c0uas, StringBuilderCache.release(sb));
                    CreativeMonitorExperiment.LJII("tarot_pipeline_duration", new ALambdaS26S0200100_9(jCurrentTimeMillis2, (long) arrayList, (List<? extends C1879630yu6>) videosInfo, (List<? extends MediaModel>) 0));
                    if (arrayList.size() >= videosInfo.size()) {
                        String str = stringExtra;
                        if (str != null && str.length() != 0) {
                            C2268221DjV.LIZ().LJLLI().LIZIZ();
                            CreativeEffectImageTemplateService creativeEffectImageTemplateServiceLJLLI = C2268221DjV.LIZ().LJLLI();
                            final String str2 = stringExtra;
                            final ShortVideoContext shortVideoContext2 = shortVideoContext;
                            final Intent intent = data;
                            final InfiniChosenResultImpl infiniChosenResultImpl2 = this.a;
                            final List<MediaModel> list = videosInfo;
                            final Function0<Unit> function02 = function0;
                            final Function1<String, Unit> function12 = function1;
                            creativeEffectImageTemplateServiceLJLLI.LIZ(str2, new Function1<ResourceInfo, Unit>() { // from class: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$doTarotChosenResult$2.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
                                    SlideImageTemplateModel slideImageTemplateModel;
                                    ResourceInfo resourceInfo2 = resourceInfo;
                                    if (resourceInfo2 != null) {
                                        ShortVideoContext shortVideoContext3 = shortVideoContext2;
                                        Intent intent2 = intent;
                                        InfiniChosenResultImpl infiniChosenResultImpl3 = infiniChosenResultImpl2;
                                        List<MediaModel> list2 = list;
                                        List<C1879630yu6> list3 = arrayList;
                                        Function0<Unit> function03 = function02;
                                        Function1<String, Unit> function13 = function12;
                                        String str3 = str2;
                                        C772280UBb c772280UBb = C772280UBb.LIZLLL;
                                        C772280UBb c772280UBb2 = C772280UBb.LIZLLL;
                                        c772280UBb2.LIZ = resourceInfo2.getResourcePath();
                                        c772280UBb2.LIZIZ = resourceInfo2.getResouceMap();
                                        if (shortVideoContext3 != null) {
                                            SlideImageTemplateModel slideImageTemplateModel2 = new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null);
                                            slideImageTemplateModel2.setTemplateStr(str3);
                                            slideImageTemplateModel2.setModelStr(resourceInfo2.getTemplateModel());
                                            slideImageTemplateModel2.setTempDir(resourceInfo2.getResourcePath());
                                            slideImageTemplateModel2.setResourceMap(resourceInfo2.getResouceMap());
                                            slideImageTemplateModel2.setUseImageTemplate(true);
                                            shortVideoContext3.h = slideImageTemplateModel2;
                                        }
                                        if (intent2.hasExtra("image_template_id") && shortVideoContext3 != null && (slideImageTemplateModel = shortVideoContext3.h) != null) {
                                            slideImageTemplateModel.setTemplateId(intent2.getStringExtra("image_template_id"));
                                        }
                                        Intrinsics.checkNotNull(shortVideoContext3);
                                        infiniChosenResultImpl3.LJIILL(shortVideoContext3, list2, list3, intent2, function03, function13);
                                    } else {
                                        InfiniChosenResultImpl infiniChosenResultImpl4 = infiniChosenResultImpl2;
                                        ShortVideoContext shortVideoContext4 = shortVideoContext2;
                                        List<MediaModel> list4 = list;
                                        List<C1879630yu6> list5 = arrayList;
                                        Intent intent3 = intent;
                                        Function0<Unit> function04 = function02;
                                        Function1<String, Unit> function14 = function12;
                                        Intrinsics.checkNotNull(shortVideoContext4);
                                        infiniChosenResultImpl4.LJIILL(shortVideoContext4, list4, list5, intent3, function04, function14);
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        InfiniChosenResultImpl infiniChosenResultImpl3 = this.a;
                        ShortVideoContext shortVideoContext3 = shortVideoContext;
                        Intrinsics.checkNotNull(shortVideoContext3);
                        infiniChosenResultImpl3.LJIILL(shortVideoContext3, videosInfo, arrayList, data, function0, function1);
                        return;
                    }
                    InfiniChosenResultImpl infiniChosenResultImpl4 = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tarot result size != choose size. choose size:");
                    sb2.append(videosInfo.size());
                    sb2.append(" tarot result size:");
                    sb2.append(arrayList.size());
                    sb2.append(" tarot:");
                    sb2.append(this.a.h);
                    sb2.append(" tarotV2:");
                    sb2.append(this.a.i);
                    final IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb2));
                    infiniChosenResultImpl4.getClass();
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(infiniChosenResultImpl4, 44));
                    CreativeMonitorExperiment.LJII("tarot_enter_infini_failed", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$showNormalError$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            String message;
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            Throwable th = illegalStateException;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            creativeMobEvent.appendParam("error_msg", message);
                            creativeMobEvent.appendParam("error_stack", Log.getStackTraceString(illegalStateException));
                            return Unit.INSTANCE;
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.api.im.InfiniChosenResultImpl$doTarotChosenResult$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    InfiniChosenResultImpl infiniChosenResultImpl5 = "execute waitForSyncResult. ".a;
                    infiniChosenResultImpl5.getClass();
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(infiniChosenResultImpl5, 44));
                    CreativeMonitorExperiment.LJII("tarot_enter_infini_failed", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$showNormalError$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            String message;
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            Throwable th = e;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            creativeMobEvent.appendParam("error_msg", message);
                            creativeMobEvent.appendParam("error_stack", Log.getStackTraceString(e));
                            return Unit.INSTANCE;
                        }
                    });
                    Function1<String, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(e.getMessage());
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(ShortVideoContext shortVideoContext, List<? extends MediaModel> list, List<? extends C1879630yu6> list2, Intent intent, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        TarotV2 tarotV2;
        Integer num;
        boolean zBooleanValue;
        boolean z;
        T tMutableListOf;
        MyMediaModel myMediaModel;
        MyMediaModel myMediaModel2;
        BizDataCompat bizDataCompat;
        Boolean boolIsImageTemplateSticker;
        Integer num2;
        int i;
        C756160Ted c756160Ted;
        C756160Ted c756160Ted2;
        Object next;
        Object next2;
        MyMediaModel myMediaModel3;
        Boolean bool;
        LJIIIZ();
        ArrayList arrayList = new ArrayList();
        for (MediaModel mediaModel : list) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (Intrinsics.areEqual(mediaModel.getFileLocalUriPath(), C421990GZu.LIZ(((C1879630yu6) next2).LIZ.LIZ))) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C1879630yu6 c1879630yu6 = (C1879630yu6) next2;
            if (c1879630yu6 != null) {
                arrayList.add(c1879630yu6);
                c1879630yu6.LIZ.LIZLLL = mediaModel.getId();
                if ((mediaModel instanceof MyMediaModel) && (myMediaModel3 = (MyMediaModel) mediaModel) != null && (bool = myMediaModel3.f8574t) != null) {
                    c1879630yu6.LJIIIZ = new AlbumData(Boolean.valueOf(bool.booleanValue()));
                }
            }
        }
        HashMap map = new HashMap();
        for (MediaModel mediaModel2 : list) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(mediaModel2.getFileLocalUriPath(), C421990GZu.LIZ(((C1879630yu6) next).LIZ.LIZ))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            map.put(mediaModel2, next);
        }
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            C1879630yu6 c1879630yu62 = (C1879630yu6) entry.getValue();
            if (c1879630yu62 != null && (c756160Ted2 = c1879630yu62.LIZIZ) != null) {
                i = c756160Ted2.LJFF;
            } else {
                i = 0;
            }
            C1879630yu6 c1879630yu63 = (C1879630yu6) entry.getValue();
            if (c1879630yu63 != null && (c756160Ted = c1879630yu63.LIZIZ) != null && !c756160Ted.LJIIL && i < this.d) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS541S0200000_16(this, (InfiniChosenResultImpl) function1, (Function1<? super String, Unit>) 19));
                C678300QcL.LIZ(1);
                return;
            }
            i2 += i;
        }
        if (i2 > this.e) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this, (InfiniChosenResultImpl) function1, (Function1<? super String, Unit>) 11));
            C678300QcL.LIZ(2);
            return;
        }
        Tarot tarot = this.h;
        if (((tarot != null && (num2 = tarot.LIZIZ) != null && num2.intValue() == 44) || ((tarotV2 = this.i) != null && (num = tarotV2.LIZJ) != null && num.intValue() == 44)) && !NetworkUtils.isNetworkAvailable(LJIIL())) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new InfiniChosenResultImpl$startGoNext$5(this, function1, null), 2, null);
            return;
        }
        BizData bizData = null;
        shortVideoContext.getEditReportModel().setContentSource("upload");
        intent.putExtra("content_source", "upload");
        boolean booleanExtra = intent.getBooleanExtra("extra_from_note_click", false);
        Creation creation = shortVideoContext.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (boolIsImageTemplateSticker = bizDataCompat.isImageTemplateSticker()) != null) {
            zBooleanValue = boolIsImageTemplateSticker.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!booleanExtra && !zBooleanValue) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (AlbumChangeLivePhotoState.LIZ()) {
            if (StudioLivePhotoCompileSwitch.LIZ().getRefactorLiveComposerBuilder()) {
                Iterator it3 = arrayList.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1879630yu6 c1879630yu64 = (C1879630yu6) next3;
                    MediaModel mediaModel3 = list.get(i3);
                    if ((mediaModel3 instanceof MyMediaModel) && (myMediaModel2 = (MyMediaModel) mediaModel3) != null && Intrinsics.areEqual(myMediaModel2.getFileLocalUriPath(), C421990GZu.LIZ(c1879630yu64.LIZ.LIZ)) && myMediaModel2.isLivePhotoType()) {
                        arrayList2.add(myMediaModel2.y);
                    } else {
                        arrayList2.add(LivePhotoMode.UNKNOWN);
                    }
                    i3 = i4;
                }
            } else {
                Iterator it4 = arrayList.iterator();
                int i5 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1879630yu6 c1879630yu65 = (C1879630yu6) next4;
                    MediaModel mediaModel4 = list.get(i5);
                    if ((mediaModel4 instanceof MyMediaModel) && (myMediaModel = (MyMediaModel) mediaModel4) != null && Intrinsics.areEqual(myMediaModel.getFileLocalUriPath(), C421990GZu.LIZ(c1879630yu65.LIZ.LIZ)) && myMediaModel.isLivePhotoType()) {
                        arrayList.set(i5, new C1879640yu7(c1879630yu65, myMediaModel.y));
                    }
                    i5 = i6;
                }
            }
        }
        if (((Boolean) LivePhotoStatisticFix.LIZ.getValue()).booleanValue()) {
            shortVideoContext.l7 = "";
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                MediaModel mediaModel5 = (MediaModel) obj;
                if (mediaModel5.isLivePhotoType() && (mediaModel5 instanceof MyMediaModel)) {
                    arrayList3.add(obj);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                MediaModel mediaModel6 = (MediaModel) it5.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(shortVideoContext.l7);
                Intrinsics.checkNotNull(mediaModel6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.model.MyMediaModel");
                sb.append(((MyMediaModel) mediaModel6).y.getDesc());
                sb.append(',');
                shortVideoContext.l7 = StringBuilderCache.release(sb);
            }
            String str = shortVideoContext.l7;
            Intrinsics.checkNotNullExpressionValue(str, "getAlbumLiveStatus(...)");
            if (str.length() > 0) {
                String str2 = shortVideoContext.l7;
                Intrinsics.checkNotNullExpressionValue(str2, "getAlbumLiveStatus(...)");
                String strSubstring = str2.substring(0, shortVideoContext.l7.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                shortVideoContext.l7 = strSubstring;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if ((C701330RWe.LJI(shortVideoContext) != null || intent.getParcelableExtra("extra_ai_creation_model") != null) && arrayList.size() > 1) {
            tMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(CollectionsKt___CollectionsKt.first((List) arrayList));
        } else {
            tMutableListOf = arrayList;
        }
        objectRef.element = tMutableListOf;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new InfiniChosenResultImpl$startGoNext$10(this, objectRef, z, intent, shortVideoContext, arrayList2, arrayList, list2, function0, null), 2, null);
    }

    public static void LJIILLIIL(InfiniChosenResultImpl infiniChosenResultImpl, final List selectMediaModels, final ShortVideoContext shortVideoContext, AICreationModel aICreationModel, List list, Intent intent, int i) {
        final List list2 = list;
        final AICreationModel aICreationModel2 = aICreationModel;
        final Intent intent2 = null;
        if ((i & 4) != 0) {
            aICreationModel2 = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        if ((i & 16) == 0) {
            intent2 = intent;
        }
        infiniChosenResultImpl.getClass();
        Intrinsics.checkNotNullParameter(selectMediaModels, "selectMediaModels");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Single.create(new SingleOnSubscribe() { // from class: X.0RJ4
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                int i2;
                int i3;
                T next;
                UploadContentNextEvent uploadContentNextEvent;
                String str;
                String str2;
                int i4;
                int i5;
                Intrinsics.checkNotNullParameter(it, "it");
                List<MediaModel> selectMediaModels2 = selectMediaModels;
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                List<String> list3 = list2;
                Intent intent3 = intent2;
                Intrinsics.checkNotNullParameter(selectMediaModels2, "selectMediaModels");
                Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
                int i6 = 0;
                if (selectMediaModels2.size() > 1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                String str3 = "multiple_content";
                String str4 = "multi_photo";
                if (i2 != 0) {
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : selectMediaModels2) {
                        if (!((MediaModel) t2).isVideoType()) {
                            arrayList.add(t2);
                        }
                    }
                    int size = arrayList.size();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t3 : selectMediaModels2) {
                        if (((MediaModel) t3).isVideoType()) {
                            arrayList2.add(t3);
                        }
                    }
                    uploadContentNextEvent = new UploadContentNextEvent(shortVideoContext2, "multi_photo", "multiple_content", size, arrayList2.size(), i2, C0QM9.LIZ(intent3, shortVideoContext2, selectMediaModels2, list3), null, C0QQO.LIZJ, 128);
                } else {
                    MediaModel mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) selectMediaModels2);
                    if (mediaModel != null && !mediaModel.isVideoType()) {
                        if (!CreateEnableImageDynamic.LIZ() || C701330RWe.LJJIFFI(shortVideoContext2)) {
                            str4 = "slideshow";
                        }
                        uploadContentNextEvent = new UploadContentNextEvent(shortVideoContext2, str4, "single_content", selectMediaModels2.size(), 0, 0, C0QM9.LIZ(intent3, shortVideoContext2, selectMediaModels2, list3), null, C0QQO.LIZJ, 144);
                    } else {
                        boolean z = selectMediaModels2 instanceof Collection;
                        if (z && selectMediaModels2.isEmpty()) {
                            i3 = 0;
                        } else {
                            Iterator<T> it2 = selectMediaModels2.iterator();
                            i3 = 0;
                            while (it2.hasNext()) {
                                if (((MediaModel) it2.next()).isVideoType() && (i3 = i3 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        Iterator<T> it3 = selectMediaModels2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (((MediaModel) next).isVideoType()) {
                                    break;
                                }
                            } else {
                                next = (T) null;
                                break;
                            }
                        }
                        MediaModel mediaModel2 = next;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (mediaModel2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(mediaModel2.getWidth());
                            sb.append('*');
                            sb.append(mediaModel2.getHeight());
                            eventMapBuilderNewBuilder.appendParam("resolution", StringBuilderCache.release(sb));
                            String strLIZIZ = AlbumUtilsKt.LIZIZ(mediaModel2);
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(strLIZIZ);
                            if (videoFileInfo != null) {
                                eventMapBuilderNewBuilder.appendParam("duration_ms", videoFileInfo.duration);
                                eventMapBuilderNewBuilder.appendParam("fps", String.valueOf(videoFileInfo.fps));
                                int size2 = selectMediaModels2.size() - i3;
                                if (z && selectMediaModels2.isEmpty()) {
                                    i4 = 0;
                                } else {
                                    Iterator<T> it4 = selectMediaModels2.iterator();
                                    i4 = 0;
                                    while (it4.hasNext()) {
                                        if (((MediaModel) it4.next()).isLivePhotoType() && (i4 = i4 + 1) < 0) {
                                            CollectionsKt__CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                eventMapBuilderNewBuilder.appendParam("mix_type", C677710QbO.LIZ(i3, size2, i4));
                                eventMapBuilderNewBuilder.appendParam("is_add_more", 0);
                                eventMapBuilderNewBuilder.appendParam("file_bitrate", String.valueOf(videoFileInfo.bitrate));
                                eventMapBuilderNewBuilder.appendParam("source_is_hdr", videoFileInfo.bHDR ? 1 : 0);
                                eventMapBuilderNewBuilder = eventMapBuilderNewBuilder;
                                if (z && selectMediaModels2.isEmpty()) {
                                    i5 = 0;
                                } else {
                                    Iterator<T> it5 = selectMediaModels2.iterator();
                                    i5 = 0;
                                    while (it5.hasNext()) {
                                        if (((MediaModel) it5.next()).isLivePhotoType() && (i5 = i5 + 1) < 0) {
                                            CollectionsKt__CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                eventMapBuilderNewBuilder.appendParam("selected_live_num", i5);
                                if (!z || !selectMediaModels2.isEmpty()) {
                                    Iterator<T> it6 = selectMediaModels2.iterator();
                                    while (it6.hasNext()) {
                                        if (((MediaModel) it6.next()).isLivePhotoType() && (i6 = i6 + 1) < 0) {
                                            CollectionsKt__CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                eventMapBuilderNewBuilder.appendParam("live_cnt", i6);
                            }
                        }
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        if (CommentUtils.LIZJ(shortVideoContext2)) {
                            String commentId = shortVideoContext2.s.getCommentId();
                            String userId = shortVideoContext2.s.getUserId();
                            String strValueOf = String.valueOf(shortVideoContext2.s.getCommentSelf());
                            String strValueOf2 = String.valueOf(shortVideoContext2.s.getCommentRelationTag());
                            String relationToReply = shortVideoContext2.s.getRelationToReply();
                            if (shortVideoContext2.s.getType() != 0) {
                                str = UGCMonitor.TYPE_VIDEO;
                            } else {
                                str = UGCMonitor.EVENT_COMMENT;
                            }
                            if (shortVideoContext2.s.getDeleted()) {
                                str2 = "0";
                            } else {
                                str2 = ProfileManager.VERSION;
                            }
                            eventMapBuilderNewBuilder.appendParam("reply_comment_id", commentId);
                            eventMapBuilderNewBuilder.appendParam("reply_user_id", userId);
                            eventMapBuilderNewBuilder.appendParam("relation_tag", strValueOf2);
                            eventMapBuilderNewBuilder.appendParam("is_author", strValueOf);
                            eventMapBuilderNewBuilder.appendParam("relation_tag_reply", relationToReply);
                            eventMapBuilderNewBuilder.appendParam("reply_object", str);
                            eventMapBuilderNewBuilder.appendParam("is_retain_sticker", str2);
                        }
                        if (selectMediaModels2.size() <= 1) {
                            str3 = "single_content";
                        }
                        uploadContentNextEvent = new UploadContentNextEvent(shortVideoContext2, UGCMonitor.TYPE_VIDEO, str3, selectMediaModels2.size() - i3, i3, 0, eventMapBuilderNewBuilder, null, C0QQO.LIZJ, 128);
                    }
                }
                uploadContentNextEvent.LIZ();
                AICreationModel aICreationModel3 = aICreationModel2;
                if (aICreationModel3 != null) {
                    new UploadTrayClickNextEvent(shortVideoContext, aICreationModel3).LIZ();
                }
                it.onSuccess(Unit.INSTANCE);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }
}
