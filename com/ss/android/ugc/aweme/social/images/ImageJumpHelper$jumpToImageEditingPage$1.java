package com.ss.android.ugc.aweme.social.images;

import X.C1883160yzn;
import X.C432070GqA;
import X.InterfaceC679930Qey;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS698S0100000_4;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS2S2001000_12;
import kotlin.jvm.internal.ALambdaS2S3310000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS6S0120000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.images.ImageJumpHelper$jumpToImageEditingPage$1", f = "ImageJumpHelper.kt", i = {0, 0}, l = {83}, m = "invokeSuspend", n = {"service", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes5.dex */
public final class ImageJumpHelper$jumpToImageEditingPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $activityExtraJson;
    public final /* synthetic */ String $activityMobJson;
    public final /* synthetic */ int $activityVideoType;
    public final /* synthetic */ String $anchorExtra;
    public final /* synthetic */ List<AVChallenge> $challengeList;
    public final /* synthetic */ boolean $disableAddImages;
    public final /* synthetic */ boolean $editingThumbnailOpen;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ List<InputImageResource> $imageResources;
    public final /* synthetic */ String $musicId;
    public final /* synthetic */ boolean $publishNoLanding;
    public final /* synthetic */ String $publishNoLandingSchema;
    public final /* synthetic */ String $publishTitle;
    public final /* synthetic */ String $reactId;
    public final /* synthetic */ String $shootWay;
    public final /* synthetic */ User $user;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ ImageJumpHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageJumpHelper$jumpToImageEditingPage$1(ImageJumpHelper imageJumpHelper, Activity activity, List<InputImageResource> list, String str, String str2, String str3, String str4, int i, String str5, String str6, boolean z, String str7, String str8, User user, List<? extends AVChallenge> list2, String str9, boolean z2, boolean z3, Continuation<? super ImageJumpHelper$jumpToImageEditingPage$1> continuation) {
        super(2, continuation);
        this.this$0 = imageJumpHelper;
        this.$activity = activity;
        this.$imageResources = list;
        this.$reactId = str;
        this.$enterFrom = str2;
        this.$shootWay = str3;
        this.$activityExtraJson = str4;
        this.$activityVideoType = i;
        this.$activityMobJson = str5;
        this.$musicId = str6;
        this.$publishNoLanding = z;
        this.$anchorExtra = str7;
        this.$publishNoLandingSchema = str8;
        this.$user = user;
        this.$challengeList = list2;
        this.$publishTitle = str9;
        this.$editingThumbnailOpen = z2;
        this.$disableAddImages = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageJumpHelper$jumpToImageEditingPage$1(this.this$0, this.$activity, this.$imageResources, this.$reactId, this.$enterFrom, this.$shootWay, this.$activityExtraJson, this.$activityVideoType, this.$activityMobJson, this.$musicId, this.$publishNoLanding, this.$anchorExtra, this.$publishNoLandingSchema, this.$user, this.$challengeList, this.$publishTitle, this.$editingThumbnailOpen, this.$disableAddImages, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        IExternalService iExternalServiceLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                iExternalServiceLIZ = (IExternalService) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ImageJumpHelper imageJumpHelper = this.this$0;
            Activity activity = this.$activity;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            Activity activity2 = this.$activity;
            ImageJumpHelper imageJumpHelper2 = this.this$0;
            String string = activity2.getString(R.string.__res_0x7f11263e);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = string;
            c1883160yzn.LIZIZ = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
            ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(imageJumpHelper2, 528);
            C1883160yzn c1883160yzn2 = creativeStyleProgressBuilder.LIZ;
            c1883160yzn2.LJII = aCListenerS42S0100000_4;
            c1883160yzn2.LJ = new ADListenerS698S0100000_4(activity2, 11);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1109, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            imageJumpHelper.LIZ = interfaceC679930QeyLIZ;
            jCurrentTimeMillis = System.currentTimeMillis();
            iExternalServiceLIZ = AVExternalServiceImpl.LIZ();
            ImageJumpHelper imageJumpHelper3 = this.this$0;
            List<InputImageResource> list = this.$imageResources;
            Intrinsics.checkNotNull(list);
            this.L$0 = iExternalServiceLIZ;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            imageJumpHelper3.getClass();
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new ImageJumpHelper$downloadImagesIfNeed$2(list, imageJumpHelper3, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<InputImageResource> list2 = this.$imageResources;
        Intrinsics.checkNotNull(list2);
        final ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            InputImageResource inputImageResource = (InputImageResource) obj2;
            if (inputImageResource.getType() == 0 && FileUtils.LIZJ(inputImageResource.getUrl())) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            InterfaceC679930Qey interfaceC679930Qey = this.this$0.LIZ;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114ddb, this.$activity);
            ImageJumpHelper imageJumpHelper4 = this.this$0;
            final int i2 = 1;
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            final int size = this.$imageResources.size();
            final int i3 = 0;
            imageJumpHelper4.getClass();
            CreativeMonitorExperiment.LJII("tool_performance_resource_download_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.social.images.ImageJumpHelper$mobResourceDownloadAll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("resource_type", "image_album");
                    creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                    creativeMobEvent.appendParam("status", i2);
                    creativeMobEvent.appendParam("total_count", size);
                    creativeMobEvent.appendParam("succeed_count", i3);
                    return Unit.INSTANCE;
                }
            });
            if (!this.$activity.isFinishing()) {
                this.$activity.finish();
            }
        } else {
            ImageJumpHelper imageJumpHelper5 = this.this$0;
            final int i4 = 0;
            final long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            final int size2 = this.$imageResources.size();
            final int size3 = arrayList.size();
            imageJumpHelper5.getClass();
            CreativeMonitorExperiment.LJII("tool_performance_resource_download_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.social.images.ImageJumpHelper$mobResourceDownloadAll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("resource_type", "image_album");
                    creativeMobEvent.appendParam("duration", jCurrentTimeMillis3);
                    creativeMobEvent.appendParam("status", i4);
                    creativeMobEvent.appendParam("total_count", size2);
                    creativeMobEvent.appendParam("succeed_count", size3);
                    return Unit.INSTANCE;
                }
            });
            if (C432070GqA.LIZ()) {
                final String str = this.$reactId;
                final String str2 = this.$enterFrom;
                final String str3 = this.$shootWay;
                final String str4 = this.$activityExtraJson;
                final int i5 = this.$activityVideoType;
                final String str5 = this.$activityMobJson;
                final String str6 = this.$musicId;
                final boolean z = this.$publishNoLanding;
                final String str7 = this.$anchorExtra;
                final String str8 = this.$publishNoLandingSchema;
                final User user = this.$user;
                final List<AVChallenge> list3 = this.$challengeList;
                final String str9 = this.$publishTitle;
                final ImageJumpHelper imageJumpHelper6 = this.this$0;
                Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.social.images.ImageJumpHelper$jumpToImageEditingPage$1$creation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                        Creation creation3 = creation2;
                        Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                        final String str10 = str;
                        final String str11 = str2;
                        final String str12 = str3;
                        final String str13 = str4;
                        final int i6 = i5;
                        final String str14 = str5;
                        creation3.setBizData(CreationDslKt.bizData(new Function1<BizDataDsl, Unit>() { // from class: com.ss.android.ugc.aweme.social.images.ImageJumpHelper$jumpToImageEditingPage$1$creation$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(BizDataDsl bizDataDsl) {
                                BizDataDsl bizData = bizDataDsl;
                                Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
                                bizData.activity(new ALambdaS2S2001000_12(str13, i6, str14, 2));
                                bizData.setReactId(str10);
                                bizData.setEnterFrom(str11);
                                bizData.setShootWay(str12);
                                return Unit.INSTANCE;
                            }
                        }));
                        creation3.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS137S1100000_12((List) arrayList, (List<String>) str6, (String) 83)));
                        creation3.setPublish(CreationDslKt.publish(new ALambdaS2S3310000_12(z, str7, str8, user, list3, str9, imageJumpHelper6, 1)));
                        return Unit.INSTANCE;
                    }
                });
                IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                Activity activity3 = this.$activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                iComposerServiceComposerService.startEditor(activity3, infiniEditor, creation.getPublish(), creation.getBizData(), (DataConfig) null, (FeatureConfig) null, (FlowConfig) null, CreationDslKt.callback(new ALambdaS41S0210000_12(this.this$0, this.$activity, this.$publishNoLanding, 14)), (ComposerFeature) null);
            } else {
                final boolean z2 = this.$editingThumbnailOpen;
                final boolean z3 = this.$disableAddImages;
                final String str10 = this.$musicId;
                final String str11 = this.$enterFrom;
                final String str12 = this.$shootWay;
                final String str13 = this.$reactId;
                final String str14 = this.$activityExtraJson;
                final int i6 = this.$activityVideoType;
                final String str15 = this.$activityMobJson;
                final boolean z4 = this.$publishNoLanding;
                final String str16 = this.$anchorExtra;
                final String str17 = this.$publishNoLandingSchema;
                final User user2 = this.$user;
                final List<AVChallenge> list4 = this.$challengeList;
                final String str18 = this.$publishTitle;
                final ImageJumpHelper imageJumpHelper7 = this.this$0;
                final IExternalService iExternalService = iExternalServiceLIZ;
                VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new Function1<VideoComposer, Unit>() { // from class: com.ss.android.ugc.aweme.social.images.ImageJumpHelper$jumpToImageEditingPage$1$composer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(VideoComposer videoComposer2) {
                        VideoComposer videoComposer3 = videoComposer2;
                        Intrinsics.checkNotNullParameter(videoComposer3, "$this$videoComposer");
                        videoComposer3.setFrom(ComposerFrom.IMAGE_JUMP_HELPER);
                        if (!iExternalService.abTestService().imagesMvpSupportPublish()) {
                            videoComposer3.mv(new ALambdaS485S0200000_12((List) arrayList, (List<InputImageResource>) iExternalService, (IExternalService) 299));
                        } else {
                            videoComposer3.images(new ALambdaS6S0120000_12((List) arrayList, (List<InputImageResource>) z2, z3, false));
                        }
                        videoComposer3.music(new ALambdaS63S1000000_12(str10, 138));
                        videoComposer3.mob(new ALambdaS22S2000000_12(str11, str12, 21));
                        final String str19 = str13;
                        final String str20 = str14;
                        final int i7 = i6;
                        final String str21 = str15;
                        videoComposer3.bizData(new Function1<BizData, Unit>() { // from class: com.ss.android.ugc.aweme.social.images.ImageJumpHelper$jumpToImageEditingPage$1$composer$1.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(BizData bizData) {
                                BizData bizData2 = bizData;
                                Intrinsics.checkNotNullParameter(bizData2, "$this$bizData");
                                bizData2.activity(new ALambdaS2S2001000_12(str20, i7, str21, 1));
                                bizData2.setReactId(str19);
                                return Unit.INSTANCE;
                            }
                        });
                        videoComposer3.publishConfig(new ALambdaS2S3310000_12(z4, str16, str17, user2, list4, str18, imageJumpHelper7, 0));
                        return Unit.INSTANCE;
                    }
                });
                IVideoComposerService iVideoComposerServiceLIZ = VideoComposerServiceImpl.LIZ();
                Activity activity4 = this.$activity;
                IVideoComposerService.DefaultImpls.preview$default(iVideoComposerServiceLIZ, activity4, videoComposer, new ALambdaS41S0210000_12(this.this$0, activity4, this.$publishNoLanding, 15), null, 8, null);
            }
        }
        return Unit.INSTANCE;
    }
}
