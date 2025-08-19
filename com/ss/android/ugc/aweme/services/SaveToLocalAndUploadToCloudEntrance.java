package com.ss.android.ugc.aweme.services;

import X.C05CX;
import X.C0SDQ;
import X.C1893040zFj;
import X.C410370FwG;
import X.C501180JeL;
import X.C501980Jfd;
import X.C542530L9k;
import X.C748080TFz;
import X.C749400TLb;
import X.C755690Tds;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CheckMediaErr;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.UploadErr;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcMediaModel;
import com.ss.android.ugc.aweme.services.utils.SaveLocalMobUtilKt;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class SaveToLocalAndUploadToCloudEntrance extends BasePublishEntrance {
    public static final Companion Companion = new Companion();
    public final Lazy cloudAlbumService$delegate;
    public final View loadingView;
    public final Function1<Pair<Boolean, Boolean>, Unit> nextAction;
    public final Lazy savePath$delegate;
    public final int saveType;
    public long startTime;
    public int uploadToCloudTaskId;

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void toMainActivity() {
    }

    private final int getSavePath() {
        return ((Number) this.savePath$delegate.getValue()).intValue();
    }

    public final ICloudAlbumService getCloudAlbumService() {
        return (ICloudAlbumService) this.cloudAlbumService$delegate.getValue();
    }

    private final Observable<List<C0SDQ>> createSaveImageListObservable() {
        Observable<List<C0SDQ>> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.createSaveImageListObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<C0SDQ>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                new SaveImageToLocalPublishEntrance(SaveToLocalAndUploadToCloudEntrance.this.getContext(), SaveToLocalAndUploadToCloudEntrance.this.getModel(), null, new SaveImageToLocalPublishEntrance.ISaveImageToLocalListener() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance$createSaveImageListObservable$1$listener$1
                    @Override // com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance.ISaveImageToLocalListener
                    public boolean needConvertToVideo() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance.ISaveImageToLocalListener
                    public boolean needSendDownloadMobEvent() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance.ISaveImageToLocalListener
                    public void onCompileComplete(List<C0SDQ> imgList) {
                        Intrinsics.checkNotNullParameter(imgList, "imgList");
                        C501180JeL.LIZ("UploadToCloudEntrance saveImageAndUploadToCloud --> imgs compile complete");
                        if (imgList.isEmpty()) {
                            if (!it.isDisposed()) {
                                it.onError(new Throwable("merge_failed"));
                            }
                        } else {
                            it.onNext(imgList);
                            it.onComplete();
                        }
                    }
                }).realPublish();
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    private final Observable<C0SDQ> createSaveSingleImageObservable() {
        Observable<C0SDQ> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.createSaveSingleImageObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C0SDQ> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C501180JeL.LIZ("UploadToCloudEntrance saveImageListAndUploadToCloud --> start transfer imgs to video");
                SaveToLocalAndUploadToCloudEntrance.this.getModel().getPublishModel().setSaveModel(C749400TLb.LIZIZ(SaveToLocalAndUploadToCloudEntrance.this.getModel()));
                C755690Tds<SynthetiseResult> c755690TdsCreateSingleImageSynthesisFuture = new C748080TFz().createSingleImageSynthesisFuture(SaveToLocalAndUploadToCloudEntrance.this.getContext(), SaveToLocalAndUploadToCloudEntrance.this.getModel());
                final SaveToLocalAndUploadToCloudEntrance saveToLocalAndUploadToCloudEntrance = SaveToLocalAndUploadToCloudEntrance.this;
                c755690TdsCreateSingleImageSynthesisFuture.LIZLLL(Task.BACKGROUND_EXECUTOR, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance$createSaveSingleImageObservable$1$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (new File(saveToLocalAndUploadToCloudEntrance.getModel().getLocalTempPath()).exists()) {
                                C501980Jfd c501980JfdLIZIZ = C542530L9k.LIZIZ(saveToLocalAndUploadToCloudEntrance.getContext(), saveToLocalAndUploadToCloudEntrance.getModel());
                                int i = c501980JfdLIZIZ.LIZ;
                                int i2 = c501980JfdLIZIZ.LIZIZ;
                                ObservableEmitter<C0SDQ> observableEmitter = emitter;
                                String localTempPath = saveToLocalAndUploadToCloudEntrance.getModel().getLocalTempPath();
                                Intrinsics.checkNotNullExpressionValue(localTempPath, "getLocalTempPath(...)");
                                observableEmitter.onNext(new C0SDQ(localTempPath, i, i2, 0.0f, 0.0f, 56));
                                emitter.onComplete();
                                return;
                            }
                            if (!emitter.isDisposed()) {
                                emitter.onError(new Throwable("merge_failed"));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.SaveToLocalAndUploadToCloudEntrance$createSaveSingleImageObservable$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            if (!emitter.isDisposed()) {
                                emitter.onError(new Throwable("merge_failed"));
                            }
                        }
                    }
                });
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    private final Observable<String> createSaveVideoObservable() {
        Observable<String> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.createSaveVideoObservable.1
            /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(final io.reactivex.ObservableEmitter<java.lang.String> r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    boolean r0 = X.C503140JhV.LIZ()
                    if (r0 == 0) goto L1a
                    com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
                    boolean r0 = r1.selfWaterMarkSettingExperimentIsEnabled()
                    if (r0 == 0) goto L3b
                    r0 = 0
                    boolean r0 = r1.isWaterMarkChecked(r0)
                    if (r0 == 0) goto L3b
                L1a:
                    r0 = 1
                L1b:
                    com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance$createSaveVideoObservable$1$downloadListener$1 r6 = new com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance$createSaveVideoObservable$1$downloadListener$1
                    r6.<init>()
                    com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance r1 = new com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance
                    com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance r0 = com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.this
                    androidx.fragment.app.FragmentActivity r2 = r0.getContext()
                    android.os.Bundle r3 = new android.os.Bundle
                    r3.<init>()
                    com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance r0 = com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.this
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4 = r0.getModel()
                    r5 = 0
                    r1.<init>(r2, r3, r4, r5, r6)
                    r1.realPublish()
                    return
                L3b:
                    r0 = 0
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.C2433371.subscribe(io.reactivex.ObservableEmitter):void");
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public final void handleError() {
        VideoEditPageMobHelper.LJJLIIIJ(false, "merge_failed", String.valueOf(System.currentTimeMillis() - this.startTime), getModel());
        TimonTransmit.android_app_Activity_runOnUiThread(getContext(), new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.handleError.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1114e4, SaveToLocalAndUploadToCloudEntrance.this.getContext());
            }
        });
    }

    public final void hideLoading() {
        if (this.loadingView == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TimonTransmit.android_view_View_post(this.loadingView, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.hideLoading.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SaveToLocalAndUploadToCloudEntrance.this.hideLoading();
                }
            });
        } else {
            this.loadingView.setVisibility(8);
        }
    }

    private final void saveImageAndUploadToCloud() {
        SaveLocalMobUtilKt.mobBeginDownloadImage(getSavePath(), getModel());
        C501180JeL.LIZ("UploadToCloudEntrance saveImageAndUploadToCloud --> start");
        Disposable disposableSubscribe = createSaveImageListObservable().flatMap(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(new ALambdaS896S0100000_12(this, 772))).observeOn(AndroidSchedulers.mainThread()).subscribe(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 773)), new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 774)));
        Intrinsics.checkNotNull(disposableSubscribe);
        showDialogCancelBtn(disposableSubscribe);
    }

    private final void saveImageListAndUploadToCloud() {
        SaveLocalMobUtilKt.mobBeginDownloadImageToVideo(getSavePath());
        C501180JeL.LIZ("UploadToCloudEntrance saveImageListAndUploadToCloud --> start");
        Disposable disposableSubscribe = createSaveImageListObservable().flatMap(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(new ALambdaS896S0100000_12(this, 775))).flatMap(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(new ALambdaS896S0100000_12(this, 776))).observeOn(AndroidSchedulers.mainThread()).subscribe(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 777)), new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 778)));
        Intrinsics.checkNotNull(disposableSubscribe);
        showDialogCancelBtn(disposableSubscribe);
    }

    private final void saveSingleImageAndUploadToCloud() {
        SaveLocalMobUtilKt.mobBeginDownloadImage(getSavePath(), getModel());
        C501180JeL.LIZ("UploadToCloudEntrance saveSingleImageAndUploadToCloud --> start");
        Disposable disposableSubscribe = createSaveSingleImageObservable().flatMap(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(new ALambdaS896S0100000_12(this, 779))).observeOn(AndroidSchedulers.mainThread()).subscribe(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 780)), new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 781)));
        Intrinsics.checkNotNull(disposableSubscribe);
        showDialogCancelBtn(disposableSubscribe);
    }

    private final void saveVideoAndUploadToCloud() {
        SaveLocalMobUtilKt.mobBeginDownloadVideo(getSavePath(), getModel());
        C501180JeL.LIZ("UploadToCloudEntrance saveVideoAndUploadToCloud --> start");
        Disposable disposableSubscribe = createSaveVideoObservable().flatMap(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(new ALambdaS896S0100000_12(this, 782))).observeOn(AndroidSchedulers.mainThread()).subscribe(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 783)), new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Consumer$0(new ALambdaS896S0100000_12(this, 784)));
        Intrinsics.checkNotNull(disposableSubscribe);
        showDialogCancelBtn(disposableSubscribe);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void realPublish() {
        this.startTime = System.currentTimeMillis();
        if (getModel().getSaveLocalModel().getStartDownloadTime() == null) {
            getModel().getSaveLocalModel().setStartDownloadTime(Long.valueOf(this.startTime));
        }
        int i = this.saveType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        saveSingleImageAndUploadToCloud();
                        return;
                    }
                    return;
                }
                saveImageListAndUploadToCloud();
                return;
            }
            saveVideoAndUploadToCloud();
            return;
        }
        saveImageAndUploadToCloud();
    }

    private final Observable<UploadErr> createUploadToCloudAlbumObservable(final List<? extends EcMediaModel> list) {
        Observable<UploadErr> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.createUploadToCloudAlbumObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<UploadErr> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C501180JeL.LIZ("UploadToCloudEntrance createUploadToCloudAlbumObservable --> create");
                if (C410370FwG.LIZ(list)) {
                    C501180JeL.LIZ("UploadToCloudEntrance createUploadToCloudAlbumObservable --> compiled mediaList is empty, upload fail");
                    it.onNext(new UploadErr(8, new CheckMediaErr.FileNotExist()));
                    it.onComplete();
                } else {
                    final SaveToLocalAndUploadToCloudEntrance saveToLocalAndUploadToCloudEntrance = this;
                    this.getCloudAlbumService().uploadMediasForAlbum(list, AlbumFlag.FROM_CAMERA, "video_edit_page", new ICloudAlbumUploadCallback() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance$createUploadToCloudAlbumObservable$1$callback$1
                        @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback
                        public void onCanceled() {
                            C501180JeL.LIZ("UploadToCloudEntrance createUploadToCloudAlbumObservable --> upload cancelled by user");
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback
                        public void onStart(int i) {
                            saveToLocalAndUploadToCloudEntrance.uploadToCloudTaskId = i;
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback
                        public void onFailure(UploadErr uploadErr) {
                            Intrinsics.checkNotNullParameter(uploadErr, "uploadErr");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("UploadToCloudEntrance createUploadToCloudAlbumObservable --> upload failed due to err: code = ");
                            sb.append(uploadErr.getErrCode());
                            sb.append(", emit result");
                            C501180JeL.LIZ(StringBuilderCache.release(sb));
                            it.onNext(uploadErr);
                            it.onComplete();
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback
                        public void onSuccess(String taskId) {
                            Intrinsics.checkNotNullParameter(taskId, "taskId");
                            C501180JeL.LIZ("UploadToCloudEntrance createUploadToCloudAlbumObservable --> upload success, emit result");
                            if (saveToLocalAndUploadToCloudEntrance.getModel().getSaveLocalModel().getStartCopyFileTime() != null) {
                                SaveLocalModel saveLocalModel = saveToLocalAndUploadToCloudEntrance.getModel().getSaveLocalModel();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Long startCopyFileTime = saveToLocalAndUploadToCloudEntrance.getModel().getSaveLocalModel().getStartCopyFileTime();
                                Intrinsics.checkNotNull(startCopyFileTime);
                                saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
                            }
                            it.onNext(new UploadErr(-1, null));
                            it.onComplete();
                        }
                    });
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    private final Observable<Boolean> createCopyImageObservable(final List<String> list) {
        Observable<Boolean> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.createCopyImageObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C501180JeL.LIZ("UploadToCloudEntrance createCopyImageObservable --> create");
                if (C410370FwG.LIZ(list)) {
                    C501180JeL.LIZ("UploadToCloudEntrance copyImageToLocal --> failed due to original list is empty");
                    emitter.onNext(Boolean.FALSE);
                    emitter.onComplete();
                    return;
                }
                List<String> list2 = list;
                SaveToLocalAndUploadToCloudEntrance saveToLocalAndUploadToCloudEntrance = this;
                int i = 0;
                for (String str : list2) {
                    if (emitter.isDisposed()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UploadToCloudEntrance copyImageTocal --> copy interrupted by user cancel, has copied: ");
                        sb.append(i);
                        sb.append(" / ");
                        sb.append(list2.size());
                        sb.append(" (copied/total)");
                        C501180JeL.LIZ(StringBuilderCache.release(sb));
                        return;
                    }
                    if (saveToLocalAndUploadToCloudEntrance.copyImageToLocal(str)) {
                        i++;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UploadToCloudEntrance copyImageToLocal --> complete! result: ");
                sb2.append(i);
                sb2.append(" / ");
                sb2.append(list.size());
                sb2.append(" (copied/total)");
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                if (i > 0) {
                    C501180JeL.LIZ("UploadToCloudEntrance createCopyImageObservable --> save to local success, emit result");
                    if (this.getModel().getSaveLocalModel().getStartCopyFileTime() != null) {
                        SaveLocalModel saveLocalModel = this.getModel().getSaveLocalModel();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long startCopyFileTime = this.getModel().getSaveLocalModel().getStartCopyFileTime();
                        Intrinsics.checkNotNull(startCopyFileTime);
                        saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
                    }
                    emitter.onNext(Boolean.TRUE);
                } else {
                    C501180JeL.LIZ("UploadToCloudEntrance createCopyImageObservable --> save to local fail, emit result");
                    emitter.onNext(Boolean.FALSE);
                }
                emitter.onComplete();
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    private final Observable<Boolean> createCopyVideoObservable(final String str) {
        Observable<Boolean> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.createCopyVideoObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C501180JeL.LIZ("UploadToCloudEntrance createCopyVideoObservable --> create");
                if (SaveToLocalAndUploadToCloudEntrance.this.copyVideoToLocal(str)) {
                    C501180JeL.LIZ("UploadToCloudEntrance createCopyVideoObservable --> copied success, emit result");
                    if (SaveToLocalAndUploadToCloudEntrance.this.getModel().getSaveLocalModel().getStartCopyFileTime() != null) {
                        SaveLocalModel saveLocalModel = SaveToLocalAndUploadToCloudEntrance.this.getModel().getSaveLocalModel();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long startCopyFileTime = SaveToLocalAndUploadToCloudEntrance.this.getModel().getSaveLocalModel().getStartCopyFileTime();
                        Intrinsics.checkNotNull(startCopyFileTime);
                        saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
                    }
                    it.onNext(Boolean.TRUE);
                } else {
                    C501180JeL.LIZ("UploadToCloudEntrance createCopyVideoObservable --> copied fail, emit result");
                    it.onNext(Boolean.FALSE);
                }
                it.onComplete();
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    private final void showDialogCancelBtn(Disposable disposable) {
        View view = this.loadingView;
        if (view != null && (view instanceof C05CX)) {
            ((C05CX) view).setCancelBtnListener(new ALambdaS537S0200000_12(disposable, this, 76));
        }
    }

    public final boolean isImageListLegal(List<String> list) {
        if (C410370FwG.LIZ(list)) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!FileUtils.LIZJ((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    private final List<EcMediaModel> getCloudAlbumMedias(List<C0SDQ> list) {
        ArrayList arrayList = new ArrayList();
        for (C0SDQ c0sdq : list) {
            try {
                EcMediaModel ecMediaModelCreateFromOtherSource = EcMediaModel.createFromOtherSource(c0sdq.LIZ, System.currentTimeMillis(), 0L, FileAdapterUtils.LJIIJJI(c0sdq.LIZ), (int) c0sdq.LIZIZ, (int) c0sdq.LIZJ, 0, FileAdapterUtils.LJFF(c0sdq.LIZ));
                Intrinsics.checkNotNullExpressionValue(ecMediaModelCreateFromOtherSource, "createFromOtherSource(...)");
                arrayList.add(ecMediaModelCreateFromOtherSource);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.sav5", "gclo2albmed1", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UploadToCloudEntrance create CloudAlbumMediaModel error: ");
                sb.append(th.getMessage());
                C501180JeL.LIZ(StringBuilderCache.release(sb));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x009b: INVOKE (r1v1 ?? I:java.lang.StringBuilder), (r7 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:17170587), block:B:15:0x0089 */
    public final boolean copyVideoToLocal(String str) {
        String strAppend;
        try {
            if (!FileUtils.LIZJ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UploadToCloudEntrance copyVideoToLocal path:");
                sb.append(str);
                sb.append(" --> failed due to original file not exist");
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VIDEO");
            sb2.append(System.currentTimeMillis());
            sb2.append(".mp4");
            String strLJFF = C1893040zFj.LJFF(3, str, StringBuilderCache.release(sb2), true, false, null);
            if (FileUtils.LIZJ(strLJFF)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("UploadToCloudEntrance copyVideoToLocal path: ");
                sb3.append(str);
                sb3.append(" to dest: ");
                sb3.append(strLJFF);
                sb3.append(" success");
                C501180JeL.LIZ(StringBuilderCache.release(sb3));
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UploadToCloudEntrance copyVideoTolocal path: ");
            sb4.append(str);
            sb4.append(" to dest: ");
            sb4.append(strLJFF);
            sb4.append(" failed, dest not exists");
            C501180JeL.LIZ(StringBuilderCache.release(sb4));
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.sav5", "copvitloc", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("UploadToCloudEntrance copyVideoToLocal path: ");
            sb5.append(strAppend);
            sb5.append(" failed, unknown err: ");
            sb5.append(th.getMessage());
            C501180JeL.LIZ(StringBuilderCache.release(sb5));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance] */
    public final Observable<Pair<Boolean, UploadErr>> createCopyAndUploadObservableForImgs(List<C0SDQ> list) {
        Observable map;
        if (getSavePath() == 2) {
            C501180JeL.LIZ("UploadToCloudEntrance saveImageAndUploadToCloud --> only upload To Cloud, wait for upload result");
            Observable map2 = createUploadToCloudAlbumObservable(getCloudAlbumMedias(list)).map(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(AFLambdaS365S0000000_12.get$arr$(670)));
            Intrinsics.checkNotNull(map2);
            return map2;
        }
        if (getSavePath() == 3) {
            C501180JeL.LIZ("UploadToCloudEntrance saveImageAndUploadToCloud --> save and upload, wait for 2 results");
            List<EcMediaModel> cloudAlbumMedias = getCloudAlbumMedias(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0SDQ) it.next()).LIZ);
            }
            map = Observable.zip(createCopyImageObservable(arrayList), createUploadToCloudAlbumObservable(cloudAlbumMedias), new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_BiFunction$0(AFLambdaS425S0000000_12.get$arr$(23)));
        } else {
            C501180JeL.LIZ("UploadToCloudEntrance saveImageAndUploadToCloud --> only save to local, wait for save result");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C0SDQ) it2.next()).LIZ);
            }
            map = createCopyImageObservable(arrayList2).map(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(AFLambdaS365S0000000_12.get$arr$(671)));
        }
        Intrinsics.checkNotNull(map);
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Observable<Pair<Boolean, UploadErr>> createCopyAndUploadObservableForVideo(String str) {
        Observable map;
        if (getSavePath() == 2) {
            C501180JeL.LIZ("UploadToCloudEntrance saveVideoAndUploadToCloud --> only upload To Cloud, wait for upload result");
            Observable map2 = createUploadToCloudAlbumObservable(CollectionsKt__CollectionsKt.arrayListOf(EcMediaModel.createFromOtherSource(str, System.currentTimeMillis()))).map(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(AFLambdaS365S0000000_12.get$arr$(672)));
            Intrinsics.checkNotNull(map2);
            return map2;
        }
        if (getSavePath() == 3) {
            C501180JeL.LIZ("UploadToCloudEntrance saveVideoAndUploadToCloud --> save and upload, wait for 2 results");
            map = Observable.zip(createCopyVideoObservable(str), createUploadToCloudAlbumObservable(CollectionsKt__CollectionsKt.arrayListOf(EcMediaModel.createFromOtherSource(str, System.currentTimeMillis()))), new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_BiFunction$0(AFLambdaS425S0000000_12.get$arr$(24)));
        } else {
            C501180JeL.LIZ("UploadToCloudEntrance saveVideoAndUploadToCloud --> only save to local, wait for save result");
            map = createCopyVideoObservable(str).map(new SaveToLocalAndUploadToCloudEntrance$sam$io_reactivex_functions_Function$0(AFLambdaS365S0000000_12.get$arr$(673)));
        }
        Intrinsics.checkNotNull(map);
        return map;
    }

    public final boolean copyImageToLocal(String str) {
        List<ImageEditBean> imageAlbumItems;
        try {
            File file = new File(str);
            if (!file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UploadToCloudEntrance copyImageToLocal path: ");
                sb.append(str);
                sb.append(" --> failed, file not existed");
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                return false;
            }
            JSONObject jSONObjectPut = new JSONObject().put("product", "aweme");
            JSONObject jSONObjectPut2 = new JSONObject().put("data", jSONObjectPut);
            ImageAlbumData imageAlbumData = getModel().getImageAlbumData();
            if ((imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null && imageAlbumItems.size() == 1) || 4 == this.saveType) {
                jSONObjectPut.put("prop_list", getModel().getStickers());
            }
            String absolutePath = file.getAbsolutePath();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            FileMetaInfoQueryManager.LJIJ(absolutePath, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
            sb2.append(System.currentTimeMillis());
            sb2.append(".jpeg");
            String strLJFF = C1893040zFj.LJFF(4, file.getAbsolutePath(), StringBuilderCache.release(sb2), false, false, null);
            if (FileUtils.LIZJ(strLJFF)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("UploadToCloudEntrance copyImageToLocal path: ");
                sb3.append(file.getAbsolutePath());
                sb3.append(" to dest: ");
                sb3.append(strLJFF);
                sb3.append(" success");
                C501180JeL.LIZ(StringBuilderCache.release(sb3));
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UploadToCloudEntrance copyImageTolocal path: ");
            sb4.append(file.getAbsolutePath());
            sb4.append(" to dest: ");
            sb4.append(strLJFF);
            sb4.append(" failed, dest not exists");
            C501180JeL.LIZ(StringBuilderCache.release(sb4));
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.sav5", "copimtloc", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("UploadToCloudEntrance copyImageToLocal path: ");
            sb5.append(str);
            sb5.append(" --> failed, unknown err: ");
            sb5.append(th.getMessage());
            C501180JeL.LIZ(StringBuilderCache.release(sb5));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showResultToast(kotlin.Pair<java.lang.Boolean, com.ss.android.ugc.aweme.services.social.memories.cloudalbum.UploadErr> r16) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.showResultToast(kotlin.Pair):void");
    }

    public final Observable<String> convertImgListToMp4(final List<String> list, final boolean z) {
        Observable<String> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.convertImgListToMp4.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C501180JeL.LIZ("UploadToCloudEntrance saveImageListAndUploadToCloud --> start transfer imgs to video");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady();
                FragmentActivity context = SaveToLocalAndUploadToCloudEntrance.this.getContext();
                final SaveToLocalAndUploadToCloudEntrance saveToLocalAndUploadToCloudEntrance = SaveToLocalAndUploadToCloudEntrance.this;
                final List<String> list2 = list;
                final boolean z2 = z;
                iExternalService.asyncService(context, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.convertImgListToMp4.1.1
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public void onFailed() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public void onOK() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r15, long r16) {
                        /*
                            r14 = this;
                            java.lang.String r0 = "service"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                            com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance r1 = r1
                            java.util.List<java.lang.String> r0 = r2
                            boolean r0 = r1.isImageListLegal(r0)
                            if (r0 != 0) goto L29
                            java.lang.String r0 = "UploadToCloudEntrance saveImageListAndUploadToCloud --> transfer imgs to video failed"
                            X.C501180JeL.LIZ(r0)
                            io.reactivex.ObservableEmitter<java.lang.String> r0 = r3
                            boolean r0 = r0.isDisposed()
                            if (r0 != 0) goto L28
                            io.reactivex.ObservableEmitter<java.lang.String> r2 = r3
                            java.lang.Throwable r1 = new java.lang.Throwable
                            java.lang.String r0 = "merge_failed"
                            r1.<init>(r0)
                            r2.onError(r1)
                        L28:
                            return
                        L29:
                            boolean r0 = X.C503140JhV.LIZ()
                            if (r0 == 0) goto L3e
                            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
                            boolean r0 = r1.selfWaterMarkSettingExperimentIsEnabled()
                            if (r0 == 0) goto L76
                            r0 = 0
                            boolean r0 = r1.isWaterMarkChecked(r0)
                            if (r0 == 0) goto L76
                        L3e:
                            r7 = 1
                        L3f:
                            com.ss.android.ugc.aweme.services.external.IUIService r0 = r15.uiService()
                            com.ss.android.ugc.aweme.services.external.ui.IStoryService r2 = r0.storyService()
                            com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance r0 = r1
                            androidx.fragment.app.FragmentActivity r3 = r0.getContext()
                            com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance r0 = r1
                            androidx.fragment.app.FragmentActivity r4 = r0.getContext()
                            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                            java.util.List<java.lang.String> r5 = r2
                            com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance r0 = r1
                            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.getModel()
                            java.lang.String r6 = r0.musicId
                            boolean r8 = r4
                            r9 = 0
                            r10 = 1
                            kotlin.jvm.internal.ALambdaS896S0100000_12 r11 = new kotlin.jvm.internal.ALambdaS896S0100000_12
                            io.reactivex.ObservableEmitter<java.lang.String> r1 = r3
                            r0 = 771(0x303, float:1.08E-42)
                            r11.<init>(r1, r0)
                            r12 = 64
                            r13 = r9
                            com.ss.android.ugc.aweme.services.external.ui.IStoryService.DefaultImpls.convertImgListToMp4$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                            return
                        L76:
                            r7 = 0
                            goto L3f
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.SaveToLocalAndUploadToCloudEntrance.AnonymousClass1.C03611.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SaveToLocalAndUploadToCloudEntrance(FragmentActivity context, VideoPublishEditModel model, int i, View view, Function1<? super Pair<Boolean, Boolean>, Unit> nextAction) {
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        this.saveType = i;
        this.loadingView = view;
        this.nextAction = nextAction;
        this.uploadToCloudTaskId = -1;
        this.cloudAlbumService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(462));
        this.savePath$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(395));
    }
}
