package kotlin.jvm.internal;

import X.C0KNN;
import X.C0L8P;
import X.C1053070dOw;
import X.C1387520m6N;
import X.C15MR;
import X.InterfaceC679930Qey;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.memories.publish.MemoriesGeneratorKt$generateMemoriesOfImages$1$1$1$filePath$1;
import com.ss.android.ugc.aweme.memories.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.comment.IProgressLoading;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentEditFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Image;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.CommentEditOutData;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes5.dex */
public class ALambdaS1S1410000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1410000_12 aLambdaS1S1410000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS1S1410000_12.l1;
        final String str = aLambdaS1S1410000_12.s0;
        final boolean z = aLambdaS1S1410000_12.z5;
        final Creation creation = (Creation) aLambdaS1S1410000_12.l2;
        final Function1 function1 = (Function1) aLambdaS1S1410000_12.l3;
        final Function0 function0 = (Function0) aLambdaS1S1410000_12.l4;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.commentfeed.previewedit.CommentPreviewEditUtils$startEditPage$1$1
            /* JADX WARN: Type inference failed for: r0v13, types: [T, com.ss.android.ugc.aweme.services.comment.IProgressLoading] */
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = execute.composerService();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (z) {
                    objectRef.element = execute.commentInfiniService().createProgressLoading();
                }
                final String str2 = str;
                final Function1<CommentEditOutData, Unit> function12 = function1;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0KK9
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return str2;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str3, FlowPage flowPage, String actionTag, boolean z2, int i, IFlowResult iFlowResult, String mediaSource) {
                        String string;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (z2 && flowPage == FlowPage.EDITOR && (iFlowResult instanceof CommentEditFlowResult)) {
                            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("edit onResult");
                            commentLoggerBuilderLIZIZ.LJ("CommentPreviewEditUtils", "startEditPage");
                            CommentEditFlowResult commentEditFlowResult = (CommentEditFlowResult) iFlowResult;
                            CommentEditOutData commentEditOutData = commentEditFlowResult.getCommentEditOutData();
                            if (commentEditOutData != null) {
                                string = commentEditOutData.toString();
                            } else {
                                string = null;
                            }
                            commentLoggerBuilderLIZIZ.LIZ("outData", string);
                            commentLoggerBuilderLIZIZ.LIZLLL();
                            CommentEditOutData commentEditOutData2 = commentEditFlowResult.getCommentEditOutData();
                            if (commentEditOutData2 != null) {
                                function12.invoke(commentEditOutData2);
                            }
                        }
                    }
                });
                Activity activity2 = activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                PublishComposer publish = creation.getPublish();
                BizData bizData = creation.getBizData();
                DataConfig dataConfig = creation.getDataConfig();
                FeatureConfig featureConfig = creation.getFeatureConfig();
                FlowConfig flowConfig = creation.getFlowConfig();
                Callback callback = new Callback();
                final Function0<Unit> function02 = function0;
                callback.setEditCallback(new EditCallback() { // from class: com.ss.android.ugc.aweme.commentfeed.previewedit.CommentPreviewEditUtils$startEditPage$1$1$onLoad$2$1
                    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                    public boolean isRemainInIntent() {
                        return EditCallback.DefaultImpls.isRemainInIntent(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                    public void onIntentAction(Intent intent) {
                        EditCallback.DefaultImpls.onIntentAction(this, intent);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                    public void onNavEditAction(boolean z2) {
                        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("startEditPage");
                        commentLoggerBuilderLIZIZ.LJ("CommentPreviewEditUtils", "startEditPage");
                        commentLoggerBuilderLIZIZ.LIZLLL();
                        IProgressLoading iProgressLoading = objectRef.element;
                        if (iProgressLoading != null) {
                            iProgressLoading.hide();
                        }
                        function02.invoke();
                    }
                });
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, publish, bizData, dataConfig, featureConfig, flowConfig, callback, null, 256, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S1410000_12 aLambdaS1S1410000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS1S1410000_12.l1;
        final String str = aLambdaS1S1410000_12.s0;
        final Creation creation = (Creation) aLambdaS1S1410000_12.l2;
        final boolean z = aLambdaS1S1410000_12.z5;
        final Function1 function1 = (Function1) aLambdaS1S1410000_12.l3;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S1410000_12.l4;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils$startEditPage$3$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Callback callback;
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = execute.composerService();
                final String str2 = str;
                final Function1<ImEditFlowResult, Object> function12 = function1;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0Jg4
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return str2;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str3, FlowPage flowPage, String actionTag, boolean z2, int i, IFlowResult iFlowResult, String mediaSource) {
                        Function1<ImEditFlowResult, Object> function13;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("imgPath List = ");
                        sb.append(iFlowResult);
                        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
                        if (z2 && flowPage == FlowPage.EDITOR && (iFlowResult instanceof ImEditFlowResult) && (function13 = function12) != null) {
                            function13.invoke(iFlowResult);
                        }
                    }
                });
                Activity activity2 = activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                PublishComposer publish = creation.getPublish();
                BizData bizData = creation.getBizData();
                DataConfig dataConfig = creation.getDataConfig();
                FeatureConfig featureConfig = creation.getFeatureConfig();
                FlowConfig flowConfig = creation.getFlowConfig();
                if (z) {
                    callback = new Callback();
                    final Ref.ObjectRef<InterfaceC679930Qey> objectRef2 = objectRef;
                    callback.setEditCallback(new EditCallback() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils$startEditPage$3$1$onLoad$2$1
                        @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                        public boolean isRemainInIntent() {
                            return EditCallback.DefaultImpls.isRemainInIntent(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                        public void onIntentAction(Intent intent) {
                            EditCallback.DefaultImpls.onIntentAction(this, intent);
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
                        public void onNavEditAction(boolean z2) {
                            InterfaceC679930Qey interfaceC679930Qey = objectRef2.element;
                            if (interfaceC679930Qey != null) {
                                interfaceC679930Qey.dismiss();
                            }
                        }
                    });
                } else {
                    callback = null;
                }
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, publish, bizData, dataConfig, featureConfig, flowConfig, callback, null, 256, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S1410000_12 aLambdaS1S1410000_12, Object obj) {
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setLandingBack(aLambdaS1S1410000_12.z5);
        Mob mob = it.getMob();
        if (mob != null) {
            mob.setEnterFrom(aLambdaS1S1410000_12.s0);
        }
        IVideoComposerService iVideoComposerService = (IVideoComposerService) aLambdaS1S1410000_12.l4;
        Context context = (Context) aLambdaS1S1410000_12.l2;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        iVideoComposerService.silentPublish((Activity) context, it, new PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1((ShareImageToStoryModel) aLambdaS1S1410000_12.l3, aLambdaS1S1410000_12.s0, (Context) aLambdaS1S1410000_12.l2, (VideoShareToDailyListener) aLambdaS1S1410000_12.l1, null), new ALambdaS949S0100000_12((Context) aLambdaS1S1410000_12.l2, 54));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1410000_12 aLambdaS1S1410000_12, Object obj) {
        String str;
        String absolutePath;
        List<String> list;
        Images images = (Images) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        final ArrayList arrayList = (ArrayList) aLambdaS1S1410000_12.l1;
        final boolean z = aLambdaS1S1410000_12.z5;
        final String str2 = aLambdaS1S1410000_12.s0;
        final VideoComposer videoComposer = (VideoComposer) aLambdaS1S1410000_12.l4;
        final LaunchConfig launchConfig = (LaunchConfig) aLambdaS1S1410000_12.l2;
        final MemoriesSource memoriesSource = (MemoriesSource) aLambdaS1S1410000_12.l3;
        Iterator it = arrayList.iterator();
        boolean z2 = false;
        final int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final Memento memento = (Memento) next;
            if (memento.getItemType() == 2) {
                absolutePath = (String) BuildersKt__BuildersKt.runBlocking$default(null, new MemoriesGeneratorKt$generateMemoriesOfImages$1$1$1$filePath$1(memento, null), 1, null);
            } else {
                ImageUrlStruct imageUrlStruct = memento.getImageUrlStruct();
                if (imageUrlStruct == null || (list = imageUrlStruct.urlList) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
                    str = "";
                }
                absolutePath = new File(new URI(str)).getAbsolutePath();
            }
            if (absolutePath != null) {
                final String str3 = absolutePath;
                images.image(new Function1<Image, Unit>() { // from class: com.ss.android.ugc.aweme.memories.publish.MemoriesGeneratorKt$generateMemoriesOfImages$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Image image) {
                        int i3;
                        PublishConfig publishConfig;
                        ArrayList<String> infoStickers;
                        String mainStickerId;
                        Image image2 = image;
                        Intrinsics.checkNotNullParameter(image2, "$this$image");
                        image2.setPath(str3);
                        int i4 = 0;
                        if (i == 0) {
                            if (z) {
                                String strLIZ = CommonUtilsKt.LIZ(str2);
                                if (FileUtils.LJFF(str3, strLIZ)) {
                                    videoComposer.setCover(strLIZ);
                                }
                            }
                            LaunchConfig launchConfig2 = launchConfig;
                            MemoriesSource memoriesSource2 = memoriesSource;
                            Memento memento2 = memento;
                            ArrayList<Memento> mementos = arrayList;
                            Intrinsics.checkNotNullParameter(launchConfig2, "launchConfig");
                            Intrinsics.checkNotNullParameter(memento2, "memento");
                            Intrinsics.checkNotNullParameter(mementos, "mementos");
                            String strLIZ2 = new C0L8P(launchConfig2).LIZ(mementos);
                            UIConfig ui = launchConfig2.getUi();
                            if (ui != null) {
                                ui.getPlayerTitle();
                            }
                            if (strLIZ2 != null && !StringsKt__StringsKt.isBlank(strLIZ2) && !C1387520m6N.LIZ(launchConfig2)) {
                                image2.textSticker(new ALambdaS137S1100000_12(strLIZ2, memento2, 49));
                            }
                            if ((memoriesSource2 != null && (mainStickerId = memoriesSource2.getMainStickerId()) != null) || ((publishConfig = launchConfig2.getPublishConfig()) != null && (infoStickers = publishConfig.getInfoStickers()) != null && (mainStickerId = (String) CollectionsKt___CollectionsKt.randomOrNull(infoStickers, Random.Default)) != null)) {
                                image2.infoSticker(new ALambdaS137S1100000_12(mainStickerId, launchConfig2, 50));
                            }
                        }
                        ImageUrlStruct imageUrlStruct2 = memento.getImageUrlStruct();
                        if (imageUrlStruct2 != null) {
                            i3 = imageUrlStruct2.width;
                        } else {
                            i3 = 0;
                        }
                        ImageUrlStruct imageUrlStruct3 = memento.getImageUrlStruct();
                        if (imageUrlStruct3 != null) {
                            i4 = imageUrlStruct3.height;
                        }
                        image2.setSize(new Pair<>(Integer.valueOf(i3), Integer.valueOf(i4)));
                        return Unit.INSTANCE;
                    }
                });
            }
            i = i2;
        }
        ArrayList arrayList2 = (ArrayList) aLambdaS1S1410000_12.l1;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((Memento) it2.next()).getItemType() == 2) {
                    z2 = true;
                    break;
                }
            }
        }
        images.setDisableAddImages(Boolean.valueOf(z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1410000_12 aLambdaS1S1410000_12, Object obj) {
        Object objCreateFailure;
        C0KNN result = (C0KNN) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (C15MR.LIZ((Double) aLambdaS1S1410000_12.l1, (Double) aLambdaS1S1410000_12.l2)) {
            result.LIZLLL = (Double) aLambdaS1S1410000_12.l1;
            result.LJ = (Double) aLambdaS1S1410000_12.l2;
            PoiImageUploadHelper.LIZ(result, aLambdaS1S1410000_12.s0, (AVPublishInfo) aLambdaS1S1410000_12.l4, aLambdaS1S1410000_12.z5, (Function0) aLambdaS1S1410000_12.l3);
        } else if (!aLambdaS1S1410000_12.z5) {
            PoiImageUploadHelper.LIZ(result, aLambdaS1S1410000_12.s0, (AVPublishInfo) aLambdaS1S1410000_12.l4, false, (Function0) aLambdaS1S1410000_12.l3);
        } else if (System.currentTimeMillis() - PoiImageUploadHelper.LIZ <= 180000 && C15MR.LIZ(PoiImageUploadHelper.LIZIZ, PoiImageUploadHelper.LIZJ)) {
            result.LIZLLL = PoiImageUploadHelper.LIZIZ;
            result.LJ = PoiImageUploadHelper.LIZJ;
            PoiImageUploadHelper.LIZ(result, aLambdaS1S1410000_12.s0, (AVPublishInfo) aLambdaS1S1410000_12.l4, true, (Function0) aLambdaS1S1410000_12.l3);
        } else {
            String str = aLambdaS1S1410000_12.s0;
            AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS1S1410000_12.l4;
            Function0 function0 = (Function0) aLambdaS1S1410000_12.l3;
            try {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                result = result;
                PoiImageUploadHelper.LIZJ(new ALambdaS6S1500000_12(Observable.just("").delay(60L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS17S1400000_12(booleanRef, (Ref.BooleanRef) result, (C0KNN) str, (String) aVPublishInfo, (AVPublishInfo) function0, (Function0<Unit>) 3), 76), new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 76)), (Disposable) booleanRef, (Ref.BooleanRef) result, (C0KNN) str, (String) aVPublishInfo, (AVPublishInfo) function0, (Function0<Unit>) 2));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiImageUploadHelper$uploadImageAndSendEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String str2 = aLambdaS1S1410000_12.s0;
            AVPublishInfo aVPublishInfo2 = (AVPublishInfo) aLambdaS1S1410000_12.l4;
            Function0 function02 = (Function0) aLambdaS1S1410000_12.l3;
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                PoiImageUploadHelper.LIZ(result, str2, aVPublishInfo2, true, function02);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1410000_12(boolean z, String str, IVideoComposerService iVideoComposerService, Context context, ShareImageToStoryModel shareImageToStoryModel, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.z5 = z;
        this.s0 = str;
        this.l4 = iVideoComposerService;
        this.l2 = context;
        this.l3 = shareImageToStoryModel;
        this.l1 = videoShareToDailyListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1410000_12(ArrayList arrayList, ArrayList<Memento> arrayList2, boolean z, String str, VideoComposer videoComposer, LaunchConfig launchConfig, MemoriesSource memoriesSource) {
        super(1);
        this.$t = memoriesSource;
        this.l1 = arrayList;
        this.z5 = arrayList2;
        this.s0 = z;
        this.l4 = str;
        this.l2 = videoComposer;
        this.l3 = launchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1410000_12(Activity activity, Activity activity2, String str, Creation creation, boolean z, Function1<? super ImEditFlowResult, ? extends Object> function1, Ref.ObjectRef<InterfaceC679930Qey> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = activity;
        this.s0 = activity2;
        this.l2 = str;
        this.z5 = creation;
        this.l3 = z;
        this.l4 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1410000_12(Double d, Double d2, Double d3, String str, AVPublishInfo aVPublishInfo, boolean z, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = d;
        this.l2 = d2;
        this.s0 = d3;
        this.l4 = str;
        this.z5 = aVPublishInfo;
        this.l3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1410000_12(Activity activity, Activity activity2, String str, boolean z, Creation creation, Function1<? super CommentEditOutData, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = activity;
        this.s0 = activity2;
        this.z5 = str;
        this.l2 = z;
        this.l3 = creation;
        this.l4 = function1;
    }
}
