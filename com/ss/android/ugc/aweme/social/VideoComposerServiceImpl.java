package com.ss.android.ugc.aweme.social;

import X.C03FR;
import X.C0L7E;
import X.C0L7N;
import X.C0L7O;
import X.C0L7P;
import X.C0LKW;
import X.C0TDB;
import X.C0TSO;
import X.C1339120kqJ;
import X.C1776250wDM;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3171014s;
import X.C530470KkU;
import X.C530480KkV;
import X.C542480L9f;
import X.C747830TFa;
import X.C748930TJg;
import X.InterfaceC2311281FSh;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.endlive.FOLLOW_ANIMATION;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.CreationTmpResource;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.setting.EditServiceEnterInfiniBlockConfig;
import com.ss.android.ugc.aweme.setting.performance.RemoveRedundantPermissionAssignmentsFromStory;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.NLEDraftBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser;
import com.ss.android.ugc.aweme.social.util.ComposerTarget;
import com.ss.android.ugc.aweme.social.util.PermissionCheckerUtilKt;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.io.File;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S1700000_12;
import kotlin.jvm.internal.ALambdaS17S1400000_12;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS5S1410000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class VideoComposerServiceImpl implements IVideoComposerService {
    public static volatile VideoComposerServiceImpl LIZ;

    public static VideoComposerServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (VideoComposerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new VideoComposerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static void LIZJ() {
        DMTEditStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZIZ();
    }

    public static IVideoComposerService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoComposerService.class, false);
        if (serviceFromMap != null) {
            return (IVideoComposerService) serviceFromMap;
        }
        return LIZIZ();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$preview$2", f = "VideoComposerServiceImpl.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$preview$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2433932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Function1<Boolean, Unit> $endAction;
        public final /* synthetic */ Function1<Intent, Unit> $onComposeDone;
        public final /* synthetic */ VideoComposer $videoComposer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433932(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super C2433932> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$videoComposer = videoComposer;
            this.$onComposeDone = function1;
            this.$endAction = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoComposerServiceImpl.this.new C2433932(this.$activity, this.$videoComposer, this.$onComposeDone, this.$endAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$preview$2$1", f = "VideoComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$preview$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ VideoComposerServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoComposerServiceImpl videoComposerServiceImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = videoComposerServiceImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    VideoComposerServiceImpl.LIZJ();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objLIZ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLIZ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLIZ);
                IExternalService.Companion companion = IExternalService.Companion;
                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "share_video_to_story", "begin preview");
                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(2, "stream-edit", "composeData");
                if (!StoryOptimizeSwitch.LJFF()) {
                    VideoComposerServiceImpl.this.getClass();
                    VideoComposerServiceImpl.LIZJ();
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(VideoComposerServiceImpl.this, null), 3, null);
                }
                Activity activity = this.$activity;
                C0L7O c0l7oLIZ = C0L7N.LIZ(this.$videoComposer);
                VideoComposerServiceImpl videoComposerServiceImpl = VideoComposerServiceImpl.this;
                VideoComposer videoComposer = this.$videoComposer;
                ComposerTarget composerTarget = ComposerTarget.EDIT_PAGE;
                videoComposerServiceImpl.getClass();
                EditComposerModelParser editComposerModelParser = new EditComposerModelParser(activity, c0l7oLIZ, C0L7E.LIZ(videoComposer, composerTarget), 4);
                this.label = 1;
                objLIZ = editComposerModelParser.LIZ(this);
                if (objLIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C03772(this.$onComposeDone, (Intent) objLIZ, this.$activity, this.$videoComposer, this.$endAction, null), 3, null);
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$preview$2$2", f = "VideoComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$preview$2$2, reason: invalid class name and collision with other inner class name */
        public static final class C03772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ Function1<Boolean, Unit> $endAction;
            public final /* synthetic */ Intent $intent;
            public final /* synthetic */ Function1<Intent, Unit> $onComposeDone;
            public final /* synthetic */ VideoComposer $videoComposer;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03772(Function1<? super Intent, Unit> function1, Intent intent, Activity activity, VideoComposer videoComposer, Function1<? super Boolean, Unit> function12, Continuation<? super C03772> continuation) {
                super(2, continuation);
                this.$onComposeDone = function1;
                this.$intent = intent;
                this.$activity = activity;
                this.$videoComposer = videoComposer;
                this.$endAction = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03772(this.$onComposeDone, this.$intent, this.$activity, this.$videoComposer, this.$endAction, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                InfiniComposer infiniComposer;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IExternalService.Companion companion = IExternalService.Companion;
                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "composeDataEnd");
                    Function1<Intent, Unit> function1 = this.$onComposeDone;
                    if (function1 != null) {
                        function1.invoke(this.$intent);
                    }
                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(2, "share_video_to_story", "end preview");
                    Activity activity = this.$activity;
                    Intent intent = this.$intent;
                    VideoComposer videoComposer = this.$videoComposer;
                    Function1<Boolean, Unit> function12 = this.$endAction;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
                    if (intent.getBooleanExtra("need_intercept_launch", false)) {
                        if (function12 != null) {
                            function12.invoke(Boolean.FALSE);
                        }
                    } else {
                        intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
                        Serializable serializableExtra = intent.getSerializableExtra("infini_composer");
                        if ((serializableExtra instanceof InfiniComposer) && (infiniComposer = (InfiniComposer) serializableExtra) != null) {
                            CreationData creationDataLIZ = C0LKW.LIZ(intent, infiniComposer);
                            CreationReviewerExtKt.b0(creationDataLIZ);
                            creationDataLIZ.setCreation(new Creation(videoComposer, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null));
                            if (!TextUtils.isEmpty(videoComposer.getCreationId())) {
                                creationDataLIZ.getEditContextModel().setCreationId(videoComposer.getCreationId());
                            }
                            C2268221DjV.LIZ().LJJIIJ().LJIILL(activity, infiniComposer, creationDataLIZ, null);
                        } else if (videoComposer.getImages() != null) {
                            C2268221DjV.LIZ().LJJLI().LJIJJ(activity, intent);
                        } else {
                            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "startEditActivity");
                            Lazy lazy = EnterOldEditPageMarker.LIZ;
                            EnterOldEditPageMarker.LIZJ("VideoComposerServiceExtKt#videoComposerNavToEdit", new IllegalAccessException("videoComposerNavToEdit"));
                            VEVideoPublishEditActivity.g5(activity, intent);
                            activity.overridePendingTransition(R.anim.__res_0x7f01001f, R.anim.__res_0x7f01001f);
                        }
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$composeVideoModel$2", f = "VideoComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$composeVideoModel$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Intent, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Intent intent, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$downloadVideo$1", f = "VideoComposerServiceImpl.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$downloadVideo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ String $imageBeatRaw;
        public final /* synthetic */ boolean $needWaterMark;
        public final /* synthetic */ Function1<Intent, Unit> $onComposeDone;
        public final /* synthetic */ Function1<File, Unit> $onDownloadDone;
        public final /* synthetic */ VideoComposer $videoComposer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433911(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Unit> function1, String str, Function1<? super File, Unit> function12, boolean z, Continuation<? super C2433911> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$videoComposer = videoComposer;
            this.$onComposeDone = function1;
            this.$imageBeatRaw = str;
            this.$onDownloadDone = function12;
            this.$needWaterMark = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoComposerServiceImpl.this.new C2433911(this.$activity, this.$videoComposer, this.$onComposeDone, this.$imageBeatRaw, this.$onDownloadDone, this.$needWaterMark, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objLIZIZ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLIZIZ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLIZIZ);
                VideoComposerServiceImpl.this.getClass();
                VideoComposerServiceImpl.LIZJ();
                EditComposerModelParser editComposerModelParser = new EditComposerModelParser(this.$activity, C0L7N.LIZ(this.$videoComposer), false, 8);
                VideoComposerServiceImpl$downloadVideo$1$editPublishModel$1 videoComposerServiceImpl$downloadVideo$1$editPublishModel$1 = new VideoComposerServiceImpl$downloadVideo$1$editPublishModel$1(this.$onComposeDone, null);
                this.label = 1;
                objLIZIZ = editComposerModelParser.LIZIZ(videoComposerServiceImpl$downloadVideo$1$editPublishModel$1, this);
                if (objLIZIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Activity activity = this.$activity;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            PermissionCheckerUtilKt.LIZ((FragmentActivity) activity, new ALambdaS5S1410000_12((VideoPublishEditModel) objLIZIZ, (VideoPublishEditModel) this.$videoComposer, (VideoComposer) this.$imageBeatRaw, (String) this.$activity, (Activity) this.$onDownloadDone, (Function1<? super File, Unit>) this.$needWaterMark, true), new ALambdaS843S0100000_12(this.$onDownloadDone, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 317));
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$generateCover$1", f = "VideoComposerServiceImpl.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$generateCover$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Function1<Intent, Boolean> $onComposeDone;
        public final /* synthetic */ Function1<String, Unit> $onGenerateDone;
        public final /* synthetic */ VideoComposer $videoComposer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433921(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Boolean> function1, Function1<? super String, Unit> function12, Continuation<? super C2433921> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$videoComposer = videoComposer;
            this.$onComposeDone = function1;
            this.$onGenerateDone = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoComposerServiceImpl.this.new C2433921(this.$activity, this.$videoComposer, this.$onComposeDone, this.$onGenerateDone, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String strLJIIZILJ = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2317371Fga.LJ();
                VideoComposerServiceImpl.this.getClass();
                VideoComposerServiceImpl.LIZJ();
                EditComposerModelParser editComposerModelParser = new EditComposerModelParser(this.$activity, C0L7N.LIZ(this.$videoComposer), false, 8);
                VideoComposerServiceImpl$generateCover$1$editPublishModel$1 videoComposerServiceImpl$generateCover$1$editPublishModel$1 = new VideoComposerServiceImpl$generateCover$1$editPublishModel$1(this.$onComposeDone, null);
                this.label = 1;
                obj = editComposerModelParser.LIZIZ(videoComposerServiceImpl$generateCover$1$editPublishModel$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
            NLEEditor nLEEditorLIZ = NLEDraftBuilder.LIZ(videoPublishEditModel);
            if (nLEEditorLIZ != null) {
                strLJIIZILJ = nLEEditorLIZ.LJIIZILJ();
            }
            videoPublishEditModel.setNleData(strLJIIZILJ);
            RunOnThreadKt.LIZ(new ALambdaS286S0300000_12(this.$activity, videoPublishEditModel, new C530470KkU(this.$onGenerateDone), 30));
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$silentPublish$1", f = "VideoComposerServiceImpl.kt", i = {0, 0, 0}, l = {146}, m = "invokeSuspend", n = {"intent", "notInterceptPublish", "composerWrapper"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$silentPublish$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Function2<Intent, Continuation<? super Boolean>, Object> $onComposeDone;
        public final /* synthetic */ Function2<String, String, Unit> $onStartPublish;
        public final /* synthetic */ VideoComposer $videoComposer;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433941(VideoComposer videoComposer, Activity activity, Function2<? super String, ? super String, Unit> function2, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function22, Continuation<? super C2433941> continuation) {
            super(2, continuation);
            this.$videoComposer = videoComposer;
            this.$activity = activity;
            this.$onStartPublish = function2;
            this.$onComposeDone = function22;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoComposerServiceImpl.this.new C2433941(this.$videoComposer, this.$activity, this.$onStartPublish, this.$onComposeDone, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, android.content.Intent] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws NumberFormatException {
            Ref.ObjectRef objectRef;
            Ref.BooleanRef booleanRef;
            C0L7O c0l7oLIZ;
            BizData bizDataLIZ;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    c0l7oLIZ = (C0L7O) this.L$2;
                    booleanRef = (Ref.BooleanRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoComposerServiceImpl.this.getClass();
                VideoComposerServiceImpl.LIZJ();
                objectRef = new Ref.ObjectRef();
                objectRef.element = new Intent();
                booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                c0l7oLIZ = C0L7N.LIZ(this.$videoComposer);
                EditComposerModelParser editComposerModelParser = new EditComposerModelParser(this.$activity, c0l7oLIZ, false, 8);
                VideoComposerServiceImpl$silentPublish$1$editPublishModel$1 videoComposerServiceImpl$silentPublish$1$editPublishModel$1 = new VideoComposerServiceImpl$silentPublish$1$editPublishModel$1(booleanRef, this.$onComposeDone, objectRef, null);
                this.L$0 = objectRef;
                this.L$1 = booleanRef;
                this.L$2 = c0l7oLIZ;
                this.label = 1;
                obj = editComposerModelParser.LIZIZ(videoComposerServiceImpl$silentPublish$1$editPublishModel$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
            C0L7P c0l7p = c0l7oLIZ.LJIIIZ;
            if (c0l7p != null && (bizDataLIZ = c0l7p.LIZ()) != null) {
                ComposerExt.LJIIIZ(bizDataLIZ, videoPublishEditModel);
            }
            if (booleanRef.element) {
                VideoComposerServiceImpl videoComposerServiceImpl = VideoComposerServiceImpl.this;
                Intent intent = (Intent) objectRef.element;
                VideoComposer videoComposer = this.$videoComposer;
                Activity activity = this.$activity;
                Function2<String, String, Unit> function2 = this.$onStartPublish;
                videoComposerServiceImpl.getClass();
                VideoComposerServiceImpl.LIZLLL(videoPublishEditModel, intent, videoComposer, activity, function2);
            } else {
                Function2<String, String, Unit> function22 = this.$onStartPublish;
                if (function22 != null) {
                    function22.invoke("-1111", "-1111");
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1", f = "VideoComposerServiceImpl.kt", i = {0, 0, 0}, l = {242}, m = "invokeSuspend", n = {"intent", "notInterceptCompiler", "composerWrapper"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Function2<Intent, Continuation<? super Boolean>, Object> $onComposeDone;
        public final /* synthetic */ Function2<String, String, Unit> $onStartCompiler;
        public final /* synthetic */ VideoComposer $videoComposer;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(VideoComposer videoComposer, Activity activity, Function2<? super String, ? super String, Unit> function2, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function22, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$videoComposer = videoComposer;
            this.$activity = activity;
            this.$onStartCompiler = function2;
            this.$onComposeDone = function22;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoComposerServiceImpl.this.new AnonymousClass1(this.$videoComposer, this.$activity, this.$onStartCompiler, this.$onComposeDone, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, android.content.Intent] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws NumberFormatException {
            final Ref.ObjectRef objectRef;
            Ref.BooleanRef booleanRef;
            C0L7O c0l7oLIZ;
            final String strFirstPath;
            NLEModel nLEModelLJIIIZ;
            BizData bizDataLIZ;
            Object objLIZIZ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    c0l7oLIZ = (C0L7O) this.L$2;
                    booleanRef = (Ref.BooleanRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(objLIZIZ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLIZIZ);
                VideoComposerServiceImpl.this.getClass();
                VideoComposerServiceImpl.LIZJ();
                objectRef = new Ref.ObjectRef();
                objectRef.element = new Intent();
                booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                c0l7oLIZ = C0L7N.LIZ(this.$videoComposer);
                EditComposerModelParser editComposerModelParser = new EditComposerModelParser(this.$activity, c0l7oLIZ, false, 8);
                VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1 videoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1 = new VideoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1(booleanRef, this.$onComposeDone, objectRef, null);
                this.L$0 = objectRef;
                this.L$1 = booleanRef;
                this.L$2 = c0l7oLIZ;
                this.label = 1;
                objLIZIZ = editComposerModelParser.LIZIZ(videoComposerServiceImpl$doCloudCompilerAndSilentPublish$1$editPublishModel$1, this);
                if (objLIZIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) objLIZIZ;
            C0L7P c0l7p = c0l7oLIZ.LJIIIZ;
            if (c0l7p != null && (bizDataLIZ = c0l7p.LIZ()) != null) {
                ComposerExt.LJIIIZ(bizDataLIZ, videoPublishEditModel);
            }
            if (booleanRef.element) {
                if (C3171014s.LIZ()) {
                    C2317371Fga.LJ();
                    NLEEditor nLEEditorLIZ = NLEDraftBuilder.LIZ(videoPublishEditModel);
                    if (nLEEditorLIZ != null && (nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ()) != null && VideoPublishEditModelExtKt.LJLJJL(videoPublishEditModel)) {
                        String strLJJII = VideoPublishEditModelExtKt.LJJII(videoPublishEditModel);
                        Lazy<NLECloudCompilerHelper> lazy = NLECloudCompilerHelper.LJ;
                        C530480KkV.LIZ().LJI(nLEModelLJIIIZ, videoPublishEditModel.getOriginVideoResourceId(), strLJJII, new InterfaceC2311281FSh() { // from class: X.0KkW
                            @Override // X.InterfaceC2311281FSh
                            public final String LJI() {
                                return "edit_page";
                            }

                            @Override // X.InterfaceC2311281FSh
                            public final void LIZIZ(String str) {
                                if (!TextUtils.isEmpty(videoPublishEditModel.getOriginVideoResourceId())) {
                                    Lazy<NLECloudCompilerHelper> lazy2 = NLECloudCompilerHelper.LJ;
                                    NLECloudCompilerHelper nLECloudCompilerHelperLIZ = C530480KkV.LIZ();
                                    String originVideoResourceId = videoPublishEditModel.getOriginVideoResourceId();
                                    Intrinsics.checkNotNullExpressionValue(originVideoResourceId, "getOriginVideoResourceId(...)");
                                    nLECloudCompilerHelperLIZ.LIZ(originVideoResourceId);
                                }
                            }

                            @Override // X.InterfaceC2311281FSh
                            public final void LIZ(int i2, String str) {
                                if (!TextUtils.isEmpty(videoPublishEditModel.getOriginVideoResourceId())) {
                                    Lazy<NLECloudCompilerHelper> lazy2 = NLECloudCompilerHelper.LJ;
                                    NLECloudCompilerHelper nLECloudCompilerHelperLIZ = C530480KkV.LIZ();
                                    String originVideoResourceId = videoPublishEditModel.getOriginVideoResourceId();
                                    Intrinsics.checkNotNullExpressionValue(originVideoResourceId, "getOriginVideoResourceId(...)");
                                    nLECloudCompilerHelperLIZ.LIZ(originVideoResourceId);
                                }
                            }
                        });
                    }
                }
                if (ABManager.getInstance().getBooleanValue(true, "quick_share_to_story_fix_publish_error", 31744, false)) {
                    CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
                    if (canvasVideoData == null || (strFirstPath = canvasVideoData.firstPath()) == null) {
                        strFirstPath = "";
                    }
                    final VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = C542480L9f.LIZ.get(strFirstPath);
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("has downloadListenerWrapper: ");
                    if (vEFileDownloadListenerWrapper != null) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(" videoPath:");
                    sb.append(strFirstPath);
                    C1G59.LJIILJJIL(c1776250wDM, "doCloudCompilerAndSilentPublish", StringBuilderCache.release(sb));
                    if (vEFileDownloadListenerWrapper != null && !TextUtils.isEmpty(strFirstPath)) {
                        final Activity activity = this.$activity;
                        final Function2<String, String, Unit> function2 = this.$onStartCompiler;
                        final VideoComposerServiceImpl videoComposerServiceImpl = VideoComposerServiceImpl.this;
                        final VideoComposer videoComposer = this.$videoComposer;
                        RunOnThreadKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl.doCloudCompilerAndSilentPublish.1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = vEFileDownloadListenerWrapper;
                                Intrinsics.checkNotNull(vEFileDownloadListenerWrapper2);
                                MutableLiveData<Integer> mutableLiveData = vEFileDownloadListenerWrapper2.LJI;
                                ComponentCallbacks2 componentCallbacks2 = activity;
                                Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                mutableLiveData.observe((LifecycleOwner) componentCallbacks2, new C03FR(new ALambdaS17S1400000_12(vEFileDownloadListenerWrapper, (VEFileDownloadListenerWrapper) function2, (Function2<? super String, ? super String, Unit>) activity, (Activity) strFirstPath, (String) videoComposerServiceImpl, (VideoComposerServiceImpl) 5)));
                                VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper3 = vEFileDownloadListenerWrapper;
                                Intrinsics.checkNotNull(vEFileDownloadListenerWrapper3);
                                MutableLiveData<Integer> mutableLiveData2 = vEFileDownloadListenerWrapper3.LJFF;
                                ComponentCallbacks2 componentCallbacks22 = activity;
                                Intrinsics.checkNotNull(componentCallbacks22, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                mutableLiveData2.observe((LifecycleOwner) componentCallbacks22, new C03FR(new ALambdaS0S1700000_12((Function2) function2, (Function2<? super String, ? super String, Unit>) vEFileDownloadListenerWrapper, (VEFileDownloadListenerWrapper) activity, (Activity) strFirstPath, (String) videoComposerServiceImpl, (VideoComposerServiceImpl) videoPublishEditModel, (VideoPublishEditModel) objectRef, (Ref.ObjectRef<Intent>) videoComposer, (VideoComposer) 3)));
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }
                VideoComposerServiceImpl videoComposerServiceImpl2 = VideoComposerServiceImpl.this;
                Intent intent = (Intent) objectRef.element;
                VideoComposer videoComposer2 = this.$videoComposer;
                Activity activity2 = this.$activity;
                Function2<String, String, Unit> function22 = this.$onStartCompiler;
                videoComposerServiceImpl2.getClass();
                VideoComposerServiceImpl.LIZLLL(videoPublishEditModel, intent, videoComposer2, activity2, function22);
            } else {
                Function2<String, String, Unit> function23 = this.$onStartCompiler;
                if (function23 != null) {
                    function23.invoke("-1111", "-1111");
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$silentPublish$3", f = "VideoComposerServiceImpl.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl$silentPublish$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ VideoPublishEditModel $editPublishModel;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ Function2<String, String, Unit> $onStartCompiler;
        public final /* synthetic */ VideoComposer $videoComposer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Activity activity, VideoPublishEditModel videoPublishEditModel, Intent intent, VideoComposer videoComposer, Function2<? super String, ? super String, Unit> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$editPublishModel = videoPublishEditModel;
            this.$intent = intent;
            this.$videoComposer = videoComposer;
            this.$onStartCompiler = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$activity, this.$editPublishModel, this.$intent, this.$videoComposer, this.$onStartCompiler, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00af, code lost:
        
            if (r4.equals("thirdShareGestureWithUrl") == false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
        
            if (r4.equals("thirdShareWithoutLink") == false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
        
            r6 = new X.C542710LAc(r2, r1);
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0108 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.VideoComposerServiceImpl.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public final Object composeVideoModel(Context context, VideoComposer videoComposer, Continuation<? super BaseShortVideoContext> continuation) {
        LIZJ();
        return new EditComposerModelParser(context, C0L7N.LIZ(videoComposer), false, 8).LIZIZ(new AnonymousClass2(null), continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public final void doCloudCompilerAndSilentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(videoComposer, activity, function22, function2, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public final void generateCover(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Boolean> function1, Function1<? super String, Unit> onGenerateDone) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(onGenerateDone, "onGenerateDone");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433921(activity, videoComposer, function1, onGenerateDone, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public final void silentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22) {
        String shootWay;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Mob mob = videoComposer.getMob();
        if (mob != null) {
            shootWay = mob.getShootWay();
        } else {
            shootWay = null;
        }
        if (!CreativeRouterBlockManager.LIZ("silentPublish", shootWay)) {
            if (function22 != null) {
                function22.invoke("-1111", "-1111");
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433941(videoComposer, activity, function22, function2, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public final void preview(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Unit> function1, Function1<? super Boolean, Unit> function12) throws IllegalAccessException, IllegalArgumentException {
        String shootWay;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        if (!C0L7E.LIZ(videoComposer, ComposerTarget.EDIT_PAGE)) {
            EditServiceEnterInfiniBlockConfig editServiceEnterInfiniBlockConfig = EditServiceEnterInfiniBlockConfig.INSTANCE;
            Mob mob = videoComposer.getMob();
            if (mob != null) {
                shootWay = mob.getShootWay();
            } else {
                shootWay = null;
            }
            if (editServiceEnterInfiniBlockConfig.canEnterInfini(shootWay)) {
                Creation creation = new Creation(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null);
                CallbackDsl callbackDsl = new CallbackDsl();
                callbackDsl.editCallback(new ALambdaS485S0200000_12((Function1) function1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) function12, (Function1<? super Function1<? super FOLLOW_ANIMATION, ? extends FOLLOW_ANIMATION>, Unit>) 291));
                creation.setCallback(callbackDsl);
                C0L7E.LIZIZ(creation, videoComposer);
                IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), null, creation.getFlowConfig(), creation.getCallback(), null, 288, null);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433932(activity, videoComposer, function1, function12, null), 3, null);
    }

    public static void LIZLLL(VideoPublishEditModel videoPublishEditModel, Intent intent, VideoComposer videoComposer, Activity activity, Function2 function2) throws NumberFormatException {
        if (!CreativeRouterBlockManager.LIZ("silentPublish", videoPublishEditModel.getEditReportModel().getShootWay())) {
            if (function2 != null) {
                function2.invoke("-1111", "-1111");
                return;
            }
            return;
        }
        videoPublishEditModel.setCreation(new Creation(videoComposer, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null));
        Intrinsics.checkNotNullParameter(intent, "intent");
        int intExtra = intent.getIntExtra("extra_video_canvas_width", 0);
        int intExtra2 = intent.getIntExtra("extra_video_canvas_height", 0);
        if (videoPublishEditModel.mVideoCanvasWidth == 0) {
            videoPublishEditModel.mVideoCanvasWidth = intExtra;
        }
        if (videoPublishEditModel.mVideoCanvasHeight == 0) {
            videoPublishEditModel.mVideoCanvasHeight = intExtra2;
        }
        videoPublishEditModel.getPublishModel().setFromShortCutPublish(videoComposer.isStory());
        if (RemoveRedundantPermissionAssignmentsFromStory.LIZ() && videoComposer.isStory()) {
            C1G59.LJI(C1339120kqJ.LIZIZ, "story silentPublish, remove redundant permission assignments");
            videoPublishEditModel.getQuickStoryModel().set24Story(Boolean.TRUE);
            QuickStoryModel quickStoryModel = videoPublishEditModel.getQuickStoryModel();
            if (quickStoryModel != null) {
                quickStoryModel.setFriendPanel(1);
            }
        } else if (videoComposer.isStory()) {
            C747830TFa.LIZ(C0TSO.LIZ(true));
            EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
            if (editPermissionModel != null) {
                C748930TJg.LJIIJ(C0TSO.LIZ(true), new C1FTD(AwemePermissionModifierTag.OLD_SILENT_PUBLISH, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
            }
            EditPermissionModel editPermissionModel2 = videoPublishEditModel.getEditPermissionModel();
            if (editPermissionModel2 != null) {
                editPermissionModel2.setDownloadType("3");
            }
            EditPermissionModel editPermissionModel3 = videoPublishEditModel.getEditPermissionModel();
            if (editPermissionModel3 != null) {
                editPermissionModel3.setShareToDailyType(ProfileManager.VERSION);
            }
            EditPermissionModel editPermissionModel4 = videoPublishEditModel.getEditPermissionModel();
            if (editPermissionModel4 != null) {
                editPermissionModel4.setDuetType(ProfileManager.VERSION);
            }
            QuickStoryModel quickStoryModel2 = videoPublishEditModel.getQuickStoryModel();
            if (quickStoryModel2 != null) {
                quickStoryModel2.setFriendPanel(1);
            }
            videoPublishEditModel.getQuickStoryModel().set24Story(Boolean.TRUE);
        }
        videoPublishEditModel.getEditReportModel().setSilentPublish(true);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass3(activity, videoPublishEditModel, intent, videoComposer, function2, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public final void downloadVideo(Activity activity, VideoComposer videoComposer, boolean z, String str, Function1<? super Intent, Unit> function1, Function1<? super File, Unit> function12) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433911(activity, videoComposer, function1, str, function12, z, null), 3, null);
    }
}
