package com.ss.android.ugc.aweme.services;

import X.C05CX;
import X.C0SDQ;
import X.C1893040zFj;
import X.C410370FwG;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.utils.SaveLocalMobUtilKt;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class SaveImageListAndConvertToVideoEntrance extends BasePublishEntrance {
    public final String enterFrom;
    public boolean isCanceled;
    public final View loadingView;
    public final Function1<Boolean, Unit> nextAction;
    public long startTime;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void toMainActivity() {
    }

    private final Observable<List<String>> createSaveImageListObservable() {
        Observable<List<String>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance.createSaveImageListObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<String>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                new SaveImageToLocalPublishEntrance(SaveImageListAndConvertToVideoEntrance.this.getContext(), SaveImageListAndConvertToVideoEntrance.this.getModel(), null, new SaveImageToLocalPublishEntrance.ISaveImageToLocalListener() { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance$createSaveImageListObservable$1$listener$1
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
                        if (imgList.isEmpty()) {
                            if (!it.isDisposed()) {
                                it.onError(new Throwable());
                                return;
                            }
                            return;
                        }
                        ObservableEmitter<List<String>> observableEmitter = it;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imgList, 10));
                        Iterator<T> it2 = imgList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((C0SDQ) it2.next()).LIZ);
                        }
                        observableEmitter.onNext(arrayList);
                        it.onComplete();
                    }
                }).realPublish();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void realPublish() {
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, getContext())) {
            CreativePermissionManager.LJJI(getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance.realPublish.1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        SaveImageListAndConvertToVideoEntrance.this.onPermissionAllowed();
                    } else {
                        SaveImageListAndConvertToVideoEntrance.this.nextAction.invoke(Boolean.FALSE);
                    }
                }
            });
        } else {
            onPermissionAllowed();
        }
    }

    public final void onPermissionAllowed() {
        this.startTime = System.currentTimeMillis();
        if (getModel().getSaveLocalModel().getStartDownloadTime() == null) {
            getModel().getSaveLocalModel().setStartDownloadTime(Long.valueOf(this.startTime));
        }
        if (Intrinsics.areEqual(this.enterFrom, "video_edit_page")) {
            SaveLocalMobUtilKt.mobBeginDownloadImageToVideo(1);
        }
        Observable<List<String>> observableObserveOn = createSaveImageListObservable().observeOn(Schedulers.io());
        final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(this, 766);
        Observable<R> observableFlatMap = observableObserveOn.flatMap(new Function(aLambdaS896S0100000_12) { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance$sam$io_reactivex_functions_Function$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS896S0100000_12, "function");
                this.function = aLambdaS896S0100000_12;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.function.invoke(obj);
            }
        });
        final ALambdaS896S0100000_12 aLambdaS896S0100000_122 = new ALambdaS896S0100000_12(this, 767);
        Observable observableSubscribeOn = observableFlatMap.flatMap(new Function(aLambdaS896S0100000_122) { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance$sam$io_reactivex_functions_Function$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS896S0100000_122, "function");
                this.function = aLambdaS896S0100000_122;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.function.invoke(obj);
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        final ALambdaS896S0100000_12 aLambdaS896S0100000_123 = new ALambdaS896S0100000_12(this, CameraPositionConfigMaxFrameSize.DEFAULT);
        Consumer consumer = new Consumer(aLambdaS896S0100000_123) { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS896S0100000_123, "function");
                this.function = aLambdaS896S0100000_123;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        };
        final ALambdaS896S0100000_12 aLambdaS896S0100000_124 = new ALambdaS896S0100000_12(this, 769);
        Disposable disposableSubscribe = observableSubscribeOn.subscribe(consumer, new Consumer(aLambdaS896S0100000_124) { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS896S0100000_124, "function");
                this.function = aLambdaS896S0100000_124;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        });
        Intrinsics.checkNotNull(disposableSubscribe);
        showDialogCancelBtn(disposableSubscribe);
    }

    public final Observable<String> createCopyVideoObservable(final String str) {
        Observable<String> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance.createCopyVideoObservable.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(SaveImageListAndConvertToVideoEntrance.this.copyToMediaFile(str));
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    private final void showDialogCancelBtn(Disposable disposable) {
        View view = this.loadingView;
        if (view != null && (view instanceof C05CX)) {
            ((C05CX) view).setCancelBtnListener(new ALambdaS537S0200000_12(disposable, this, 74));
        }
    }

    public final String copyToMediaFile(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VIDEO");
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        return C1893040zFj.LJFF(3, str, StringBuilderCache.release(sb), true, false, null);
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

    public final Observable<String> convertImgListToMp4(final List<String> list, final boolean z) {
        Observable<String> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance.convertImgListToMp4.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady();
                FragmentActivity context = SaveImageListAndConvertToVideoEntrance.this.getContext();
                final SaveImageListAndConvertToVideoEntrance saveImageListAndConvertToVideoEntrance = SaveImageListAndConvertToVideoEntrance.this;
                final List<String> list2 = list;
                final boolean z2 = z;
                iExternalService.asyncService(context, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance.convertImgListToMp4.1.1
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

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r16, long r17) {
                        /*
                            r15 = this;
                            java.lang.String r0 = "service"
                            r2 = r16
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                            com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance r1 = r1
                            java.util.List<java.lang.String> r0 = r2
                            boolean r0 = r1.isImageListLegal(r0)
                            if (r0 != 0) goto L24
                            io.reactivex.ObservableEmitter<java.lang.String> r0 = r3
                            boolean r0 = r0.isDisposed()
                            if (r0 != 0) goto L23
                            io.reactivex.ObservableEmitter<java.lang.String> r1 = r3
                            java.lang.Throwable r0 = new java.lang.Throwable
                            r0.<init>()
                            r1.onError(r0)
                        L23:
                            return
                        L24:
                            boolean r0 = X.C503140JhV.LIZ()
                            if (r0 == 0) goto L39
                            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
                            boolean r0 = r1.selfWaterMarkSettingExperimentIsEnabled()
                            if (r0 == 0) goto L73
                            r0 = 0
                            boolean r0 = r1.isWaterMarkChecked(r0)
                            if (r0 == 0) goto L73
                        L39:
                            r8 = 1
                        L3a:
                            com.ss.android.ugc.aweme.services.external.IUIService r0 = r2.uiService()
                            com.ss.android.ugc.aweme.services.external.ui.IStoryService r3 = r0.storyService()
                            com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance r0 = r1
                            androidx.fragment.app.FragmentActivity r4 = r0.getContext()
                            com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance r0 = r1
                            androidx.fragment.app.FragmentActivity r5 = r0.getContext()
                            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
                            java.util.List<java.lang.String> r6 = r2
                            com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance r0 = r1
                            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.getModel()
                            java.lang.String r7 = r0.musicId
                            boolean r9 = r4
                            r10 = 0
                            r11 = 1
                            kotlin.jvm.internal.ALambdaS485S0200000_12 r12 = new kotlin.jvm.internal.ALambdaS485S0200000_12
                            com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance r2 = r1
                            io.reactivex.ObservableEmitter<java.lang.String> r1 = r3
                            r0 = 267(0x10b, float:3.74E-43)
                            r12.<init>(r2, r1, r0)
                            r13 = 64
                            r14 = r10
                            com.ss.android.ugc.aweme.services.external.ui.IStoryService.DefaultImpls.convertImgListToMp4$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                            return
                        L73:
                            r8 = 0
                            goto L3a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.SaveImageListAndConvertToVideoEntrance.AnonymousClass1.C03601.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void mobDownloadStatusIfNeeded(boolean z, String str) {
        if (Intrinsics.areEqual(this.enterFrom, "video_edit_page")) {
            VideoEditPageMobHelper.LJJLIIIJ(z, str, String.valueOf(System.currentTimeMillis() - this.startTime), getModel());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SaveImageListAndConvertToVideoEntrance(FragmentActivity context, VideoPublishEditModel model, View view, String enterFrom, Function1<? super Boolean, Unit> nextAction) {
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        this.loadingView = view;
        this.enterFrom = enterFrom;
        this.nextAction = nextAction;
    }
}
