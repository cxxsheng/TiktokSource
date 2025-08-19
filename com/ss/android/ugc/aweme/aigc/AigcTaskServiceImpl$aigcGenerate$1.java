package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GFD;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.property.ToolsAigcEffectTaskTimeout;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$aigcGenerate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcRequestMeta $aigcRequestMeta;
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ String $downloadDir;
    public final /* synthetic */ boolean $enableFileNamePrefix;
    public final /* synthetic */ boolean $forceDisableUnifyLoading;
    public final /* synthetic */ SceneParam $forceProcessSceneParam;
    public final /* synthetic */ Long $fullProcessTimeOut;
    public final /* synthetic */ String $id;
    public final /* synthetic */ Boolean $isAsync;
    public final /* synthetic */ C0GF6 $listener;
    public final /* synthetic */ Map<String, Object> $mobMap;
    public final /* synthetic */ Boolean $needClientReview;
    public final /* synthetic */ Function2<String, List<AigcResource>, String> $processReqJson;
    public final /* synthetic */ List<AigcResource> $remoteResourceList;
    public final /* synthetic */ String $reqJson;
    public final /* synthetic */ AigcRequestOptions $requestOptions;
    public final /* synthetic */ List<LocalAigcResource> $resourceList;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ String $subAigcType;
    public final /* synthetic */ Ref.ObjectRef<Job> $taskJob;
    public int label;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcTaskServiceImpl$aigcGenerate$1(Long l, AigcTaskServiceImpl aigcTaskServiceImpl, Ref.ObjectRef<Job> objectRef, C0GF6 c0gf6, C0GFD c0gfd, long j, Map<String, Object> map, Boolean bool, String str, SceneParam sceneParam, String str2, String str3, List<LocalAigcResource> list, AigcRequestOptions aigcRequestOptions, List<AigcResource> list2, Function2<? super String, ? super List<AigcResource>, String> function2, AigcRequestMeta aigcRequestMeta, String str4, boolean z, Boolean bool2, String str5, boolean z2, Continuation<? super AigcTaskServiceImpl$aigcGenerate$1> continuation) {
        super(2, continuation);
        this.$fullProcessTimeOut = l;
        this.this$0 = aigcTaskServiceImpl;
        this.$taskJob = objectRef;
        this.$listener = c0gf6;
        this.$commonConfig = c0gfd;
        this.$startTime = j;
        this.$mobMap = map;
        this.$isAsync = bool;
        this.$reqJson = str;
        this.$forceProcessSceneParam = sceneParam;
        this.$aigcType = str2;
        this.$subAigcType = str3;
        this.$resourceList = list;
        this.$requestOptions = aigcRequestOptions;
        this.$remoteResourceList = list2;
        this.$processReqJson = function2;
        this.$aigcRequestMeta = aigcRequestMeta;
        this.$id = str4;
        this.$forceDisableUnifyLoading = z;
        this.$needClientReview = bool2;
        this.$downloadDir = str5;
        this.$enableFileNamePrefix = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTaskServiceImpl$aigcGenerate$1(this.$fullProcessTimeOut, this.this$0, this.$taskJob, this.$listener, this.$commonConfig, this.$startTime, this.$mobMap, this.$isAsync, this.$reqJson, this.$forceProcessSceneParam, this.$aigcType, this.$subAigcType, this.$resourceList, this.$requestOptions, this.$remoteResourceList, this.$processReqJson, this.$aigcRequestMeta, this.$id, this.$forceDisableUnifyLoading, this.$needClientReview, this.$downloadDir, this.$enableFileNamePrefix, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1", f = "AigcTaskServiceImpl.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4, 4, 6, 6, 7, 7}, l = {149, BalanceExecutionNormalLow.ID, 174, 179, 182, 199, 242, 244, 260}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "$this$withTimeoutOrNull", Scene.SCENE_SERVICE, "abilityService", "needToUploadResources", "preUploadedResources", "$this$withTimeoutOrNull", "abilityService", "aigcProcessRequest", "$this$withTimeoutOrNull", "abilityService", "$this$withTimeoutOrNull", "abilityService", "serverResponse", "serverResponse", "clientReviewTask", "serverResponse", "downloadResources"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AigcRequestMeta $aigcRequestMeta;
        public final /* synthetic */ String $aigcType;
        public final /* synthetic */ C0GFD $commonConfig;
        public final /* synthetic */ String $downloadDir;
        public final /* synthetic */ boolean $enableFileNamePrefix;
        public final /* synthetic */ boolean $forceDisableUnifyLoading;
        public final /* synthetic */ SceneParam $forceProcessSceneParam;
        public final /* synthetic */ String $id;
        public final /* synthetic */ Boolean $isAsync;
        public final /* synthetic */ C0GF6 $listener;
        public final /* synthetic */ Map<String, Object> $mobMap;
        public final /* synthetic */ Boolean $needClientReview;
        public final /* synthetic */ Function2<String, List<AigcResource>, String> $processReqJson;
        public final /* synthetic */ List<AigcResource> $remoteResourceList;
        public final /* synthetic */ String $reqJson;
        public final /* synthetic */ AigcRequestOptions $requestOptions;
        public final /* synthetic */ List<LocalAigcResource> $resourceList;
        public final /* synthetic */ long $startTime;
        public final /* synthetic */ String $subAigcType;
        public final /* synthetic */ Ref.ObjectRef<Job> $taskJob;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public final /* synthetic */ AigcTaskServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Boolean bool, String str, SceneParam sceneParam, String str2, String str3, List<LocalAigcResource> list, AigcTaskServiceImpl aigcTaskServiceImpl, C0GFD c0gfd, AigcRequestOptions aigcRequestOptions, List<AigcResource> list2, Function2<? super String, ? super List<AigcResource>, String> function2, AigcRequestMeta aigcRequestMeta, String str4, boolean z, long j, Boolean bool2, Ref.ObjectRef<Job> objectRef, C0GF6 c0gf6, Map<String, Object> map, String str5, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isAsync = bool;
            this.$reqJson = str;
            this.$forceProcessSceneParam = sceneParam;
            this.$aigcType = str2;
            this.$subAigcType = str3;
            this.$resourceList = list;
            this.this$0 = aigcTaskServiceImpl;
            this.$commonConfig = c0gfd;
            this.$requestOptions = aigcRequestOptions;
            this.$remoteResourceList = list2;
            this.$processReqJson = function2;
            this.$aigcRequestMeta = aigcRequestMeta;
            this.$id = str4;
            this.$forceDisableUnifyLoading = z;
            this.$startTime = j;
            this.$needClientReview = bool2;
            this.$taskJob = objectRef;
            this.$listener = c0gf6;
            this.$mobMap = map;
            this.$downloadDir = str5;
            this.$enableFileNamePrefix = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isAsync, this.$reqJson, this.$forceProcessSceneParam, this.$aigcType, this.$subAigcType, this.$resourceList, this.this$0, this.$commonConfig, this.$requestOptions, this.$remoteResourceList, this.$processReqJson, this.$aigcRequestMeta, this.$id, this.$forceDisableUnifyLoading, this.$startTime, this.$needClientReview, this.$taskJob, this.$listener, this.$mobMap, this.$downloadDir, this.$enableFileNamePrefix, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C0GF6 $listener;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02161(C0GF6 c0gf6, Continuation<? super C02161> continuation) {
                super(2, continuation);
                this.$listener = c0gf6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02161(this.$listener, continuation);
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
                    this.$listener.LJFF();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$5", f = "AigcTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C0GF6 $listener;
            public final /* synthetic */ LocalAigcProcessResponse $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(C0GF6 c0gf6, LocalAigcProcessResponse localAigcProcessResponse, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$listener = c0gf6;
                this.$result = localAigcProcessResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.$listener, this.$result, continuation);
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
                    this.$listener.LIZLLL(0, this.$result, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$2", f = "AigcTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AigcProcessRequest $aigcProcessRequest;
            public final /* synthetic */ C0GF6 $listener;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C0GF6 c0gf6, AigcProcessRequest aigcProcessRequest, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$listener = c0gf6;
                this.$aigcProcessRequest = aigcProcessRequest;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$listener, this.$aigcProcessRequest, continuation);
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
                    this.$listener.LIZ();
                    AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                    AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "request", null, null);
                    this.$listener.LIZJ(this.$aigcProcessRequest);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$3", f = "AigcTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C0GF6 $listener;
            public final /* synthetic */ AigcRequestOptions $requestOptions;
            public final /* synthetic */ AigcProcessResponse $serverResponse;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(C0GF6 c0gf6, AigcProcessResponse aigcProcessResponse, AigcRequestOptions aigcRequestOptions, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$listener = c0gf6;
                this.$serverResponse = aigcProcessResponse;
                this.$requestOptions = aigcRequestOptions;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$listener, this.$serverResponse, this.$requestOptions, continuation);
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
                    this.$listener.LJ(this.$serverResponse);
                    AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                    AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "request", null, new ALambdaS482S0200000_9(this.$serverResponse, this.$requestOptions, 4));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$4", f = "AigcTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C0GF6 $listener;
            public final /* synthetic */ LocalAigcProcessResponse $result;
            public final /* synthetic */ AigcProcessResponse $serverResponse;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(C0GF6 c0gf6, AigcProcessResponse aigcProcessResponse, LocalAigcProcessResponse localAigcProcessResponse, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$listener = c0gf6;
                this.$serverResponse = aigcProcessResponse;
                this.$result = localAigcProcessResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$listener, this.$serverResponse, this.$result, continuation);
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
                    C0GF6 c0gf6 = this.$listener;
                    AigcProcessResponse aigcProcessResponse = this.$serverResponse;
                    int i = 0;
                    if (aigcProcessResponse == null || aigcProcessResponse.getStatusCodeImpl() != 0) {
                        i = -1;
                    }
                    c0gf6.LIZLLL(i, this.$result, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:115:0x03f3  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x03fb  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x0431  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0116 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0195 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0196  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01c5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0200 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0201  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x021f  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0271 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x027d  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0288  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x033f  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0365 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x037c  */
        /* JADX WARN: Type inference failed for: r5v27, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v29, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instructions count: 1230
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLIZ;
        Job job;
        Object objWithTimeoutOrNull = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            Long l = this.$fullProcessTimeOut;
            if (l != null) {
                jLIZ = l.longValue();
            } else {
                jLIZ = ToolsAigcEffectTaskTimeout.LIZ() * 1000 * 2;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isAsync, this.$reqJson, this.$forceProcessSceneParam, this.$aigcType, this.$subAigcType, this.$resourceList, this.this$0, this.$commonConfig, this.$requestOptions, this.$remoteResourceList, this.$processReqJson, this.$aigcRequestMeta, this.$id, this.$forceDisableUnifyLoading, this.$startTime, this.$needClientReview, this.$taskJob, this.$listener, this.$mobMap, this.$downloadDir, this.$enableFileNamePrefix, null);
            this.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jLIZ, anonymousClass1, this);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (objWithTimeoutOrNull == null) {
            AigcTaskServiceImpl aigcTaskServiceImpl = this.this$0;
            Job job2 = this.$taskJob.element;
            if (job2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taskJob");
                job = null;
            } else {
                job = job2;
            }
            UploadTaskException.TimeoutException timeoutException = UploadTaskException.TimeoutException.INSTANCE;
            C0GF6 c0gf6 = this.$listener;
            C0GFD c0gfd = this.$commonConfig;
            long j = this.$startTime;
            aigcTaskServiceImpl.getClass();
            AigcTaskServiceImpl.LJIIIZ(job, timeoutException, c0gf6, c0gfd, j);
        }
        return Unit.INSTANCE;
    }
}
