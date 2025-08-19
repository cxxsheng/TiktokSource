package com.ss.android.ugc.aweme.services;

import X.C091V;
import X.C0GFA;
import X.C0GGG;
import X.C0GHO;
import X.C0GIK;
import X.C0GM5;
import X.C0GMD;
import X.C0GMO;
import X.C0GMP;
import X.C0MHG;
import X.C1G59;
import X.InterfaceC679930Qey;
import android.content.Context;
import android.os.Parcelable;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiGenerationTaskQueryScene;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AIGCLoraServiceImpl implements IAIGCLoraService {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IAIGCLoraService.Business.values().length];
            try {
                iArr[IAIGCLoraService.Business.IM_GROUP_CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.AIGCLoraServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[IAIGCLoraService.Business.IM_EXTERNAL_SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.AIGCLoraServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl", f = "AIGCLoraServiceImpl.kt", i = {0, 0}, l = {262}, m = "createMultiPortraitTask", n = {"this", "modelInfo"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$createMultiPortraitTask$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIGCLoraServiceImpl.this.createMultiPortraitTask(null, null, 0, null, null, null, null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl", f = "AIGCLoraServiceImpl.kt", i = {0, 0}, l = {352}, m = "joinMultiPortraitTask", n = {"this", "modelInfo"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$joinMultiPortraitTask$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433161 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2433161(Continuation<? super C2433161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIGCLoraServiceImpl.this.joinMultiPortraitTask(null, null, null, null, null, null, null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public void destroyCallback(String callbackKey) {
        Intrinsics.checkNotNullParameter(callbackKey, "callbackKey");
        C091V.LIZJ(callbackKey);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1", f = "AIGCLoraServiceImpl.kt", i = {0, 0, 0}, l = {586, 593}, m = "invokeSuspend", n = {"loadingDialog", "dialogJob", "modelList"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IAIGCLoraService.Business $business;
        public final /* synthetic */ AiPortraitModelListResponse $cacheModelList;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $effectId;
        public final /* synthetic */ String $effectName;
        public final /* synthetic */ String $extra;
        public final /* synthetic */ boolean $forceDark;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ IAIGCLoraService.MultiPortraitMobParam $mob;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public final /* synthetic */ AIGCLoraServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433171(AiPortraitModelListResponse aiPortraitModelListResponse, AIGCLoraServiceImpl aIGCLoraServiceImpl, IAIGCLoraService.Business business, Context context, Ref.ObjectRef<Job> objectRef, boolean z, IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam, String str, String str2, String str3, Continuation<? super C2433171> continuation) {
            super(2, continuation);
            this.$cacheModelList = aiPortraitModelListResponse;
            this.this$0 = aIGCLoraServiceImpl;
            this.$business = business;
            this.$context = context;
            this.$job = objectRef;
            this.$forceDark = z;
            this.$mob = multiPortraitMobParam;
            this.$effectId = str;
            this.$extra = str2;
            this.$effectName = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2433171 c2433171 = new C2433171(this.$cacheModelList, this.this$0, this.$business, this.$context, this.$job, this.$forceDark, this.$mob, this.$effectId, this.$extra, this.$effectName, continuation);
            c2433171.L$0 = obj;
            return c2433171;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00a9 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl.C2433171.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$1", f = "AIGCLoraServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$shootMultiPortraitWithFriends$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IAIGCLoraService.Business $business;
            public final /* synthetic */ AiPortraitModelListResponse $cacheModelList;
            public final /* synthetic */ Context $context;
            public final /* synthetic */ AiPortraitModelStruct $default;
            public final /* synthetic */ Job $dialogJob;
            public final /* synthetic */ String $effectId;
            public final /* synthetic */ String $effectName;
            public final /* synthetic */ String $extra;
            public final /* synthetic */ boolean $forceDark;
            public final /* synthetic */ Ref.ObjectRef<Job> $job;
            public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
            public final /* synthetic */ IAIGCLoraService.MultiPortraitMobParam $mob;
            public final /* synthetic */ Ref.ObjectRef<Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> $modelList;
            public int label;
            public final /* synthetic */ AIGCLoraServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03551(Job job, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Ref.ObjectRef<Job> objectRef2, AiPortraitModelStruct aiPortraitModelStruct, AiPortraitModelListResponse aiPortraitModelListResponse, Ref.ObjectRef<Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> objectRef3, Context context, AIGCLoraServiceImpl aIGCLoraServiceImpl, IAIGCLoraService.Business business, boolean z, IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam, String str, String str2, String str3, Continuation<? super C03551> continuation) {
                super(2, continuation);
                this.$dialogJob = job;
                this.$loadingDialog = objectRef;
                this.$job = objectRef2;
                this.$default = aiPortraitModelStruct;
                this.$cacheModelList = aiPortraitModelListResponse;
                this.$modelList = objectRef3;
                this.$context = context;
                this.this$0 = aIGCLoraServiceImpl;
                this.$business = business;
                this.$forceDark = z;
                this.$mob = multiPortraitMobParam;
                this.$effectId = str;
                this.$extra = str2;
                this.$effectName = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03551(this.$dialogJob, this.$loadingDialog, this.$job, this.$default, this.$cacheModelList, this.$modelList, this.$context, this.this$0, this.$business, this.$forceDark, this.$mob, this.$effectId, this.$extra, this.$effectName, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl.C2433171.C03551.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    private final String makeUpStatusMsg(Integer num, String str) {
        if (num == null || num.intValue() != 0) {
            if (str == null || str.length() == 0) {
                return "遇到问题，请稍后重试";
            }
            return str;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object getDefaultModel(IAIGCLoraService.Business business, Continuation<? super AiPortraitModelStruct> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationService().loadLoraMultiPortraitDataList(FetchPortraitScene.MultiPortrait.getScene(), new C0GFA() { // from class: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$getDefaultModel$2$1
            @Override // X.C0GFA
            public void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
            }

            @Override // X.C0GFA
            public void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.C0GFA
            public void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
            }

            @Override // X.C0GFA
            public void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                AiPortraitModelStruct model;
                Continuation<AiPortraitModelStruct> continuation2 = safeContinuation;
                if (aiProfileModelResponse != null) {
                    model = aiProfileModelResponse.getModel();
                } else {
                    model = null;
                }
                Result.m1866constructorimpl(model);
                continuation2.resumeWith(model);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object getModelList(IAIGCLoraService.Business business, Continuation<? super Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationService().loadLoraMultiPortraitDataList(FetchPortraitScene.MultiPortrait.getScene(), new C0GFA() { // from class: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$getModelList$2$1
            @Override // X.C0GFA
            public void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
            }

            @Override // X.C0GFA
            public void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
            }

            @Override // X.C0GFA
            public void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                Continuation<Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> continuation2 = safeContinuation;
                Triple triple = new Triple(null, null, null);
                Result.m1866constructorimpl(triple);
                continuation2.resumeWith(triple);
            }

            @Override // X.C0GFA
            public void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Continuation<Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> continuation2 = safeContinuation;
                Triple triple = new Triple(C0GHO.LIZIZ(data), null, data);
                Result.m1866constructorimpl(triple);
                continuation2.resumeWith(triple);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Integer getRunningPortraitResId(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i != 0) {
            if (i != 1) {
                return Integer.valueOf(R.drawable.__res_0x7f08036c);
            }
            return Integer.valueOf(R.drawable.__res_0x7f08036a);
        }
        return Integer.valueOf(R.drawable.__res_0x7f08036b);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public void publishMultiPortraitWithoutDraft(IAIGCLoraService.Business business, Context context, String schema, IAIGCLoraService.MultiPortraitMobParam mob) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mob, "mob");
        C1G59.LJIILIIL(C0GIK.LIZIZ, "publishMultiPortraitWithoutDraft");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
        smartRouteBuildRoute.withParam("shoot_way", mob.getShootWay());
        smartRouteBuildRoute.withParam("shoot_enter_from", mob.getEnterFrom());
        smartRouteBuildRoute.withParam("action_type", 6);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object getMultiPortraitTask(IAIGCLoraService.Business business, String str, String str2, String str3, Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail> continuation) {
        if (AigcRefactorMultiModeEnable.LIZ()) {
            return queryMultiPortraitTaskByOldQuery(business, str, str2, str3, continuation);
        }
        return queryMultiPortraitTaskByNewQuery(business, str, str2, str3, continuation);
    }

    public final Object queryMultiPortraitTaskByNewQuery(IAIGCLoraService.Business business, String str, String str2, String str3, Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail> continuation) throws JSONException {
        String value;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ArrayList arrayList = new ArrayList();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("conversation_short_id", str2);
        jSONObject.put("server_msg_id", str3);
        jSONObject.put("need_multi_portrait_data", true);
        arrayList.add(new C0GGG(4, str, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        int i = WhenMappings.$EnumSwitchMapping$0[business.ordinal()];
        if (i != 1 && i != 2) {
            value = AigcQuerySource.DEFAULT.getValue();
        } else {
            value = AigcQuerySource.IM_DETAIL.getValue();
        }
        AigcGenerationQueryServerImpl.LIZIZ(arrayList, value, new ALambdaS38S0100100_9(jCurrentTimeMillis, (long) safeContinuation, (Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail>) 0), new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$queryMultiPortraitTaskByNewQuery$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable e = th;
                Intrinsics.checkNotNullParameter(e, "e");
                AICreationQueueMobHelper.LJFF(false, 1, jCurrentTimeMillis, 6, "3", -100000, e.getMessage());
                Continuation<IAIGCLoraService.MultiPortraitTaskDetail> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
                return Unit.INSTANCE;
            }
        }, true);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object queryMultiPortraitTaskByOldQuery(IAIGCLoraService.Business business, String str, String str2, String str3, Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail> continuation) {
        String value;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ArrayList arrayList = new ArrayList();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        arrayList.add(new C0GGG(4, str, 0, null));
        AiGenerationTaskQueryScene aiGenerationTaskQueryScene = AiGenerationTaskQueryScene.AiGenerationTaskQuerySceneMultiPerson;
        int i = WhenMappings.$EnumSwitchMapping$0[business.ordinal()];
        if (i != 1 && i != 2) {
            value = AigcQuerySource.DEFAULT.getValue();
        } else {
            value = AigcQuerySource.IM_DETAIL.getValue();
        }
        AigcGenerationQueryServerImpl.LIZ(arrayList, aiGenerationTaskQueryScene, value, str2, str3, new ALambdaS38S0100100_9(jCurrentTimeMillis, (long) safeContinuation, (Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail>) 1), new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl$queryMultiPortraitTaskByOldQuery$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable e = th;
                Intrinsics.checkNotNullParameter(e, "e");
                AICreationQueueMobHelper.LJFF(false, 1, jCurrentTimeMillis, 6, "3", -100000, e.getMessage());
                Continuation<IAIGCLoraService.MultiPortraitTaskDetail> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
                return Unit.INSTANCE;
            }
        }, 128);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public String chooseModel(Context context, IAIGCLoraService.Business business, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, IAIGCLoraService.MultiPortraitMobParam mob, AiPortraitModelListResponse aiPortraitModelListResponse) {
        String strLIZIZ;
        ComponentActivity componentActivity;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(mob, "mob");
        if (iCreateModelCallback != null) {
            if (context instanceof FragmentActivity) {
                componentActivity = (ComponentActivity) context;
            } else {
                componentActivity = null;
            }
            strLIZIZ = C091V.LIZIZ(componentActivity, iCreateModelCallback);
        } else {
            strLIZIZ = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/lora/multi/portrait/switch");
        smartRouteBuildRoute.withParam("create_portrait_only_data", new AICreationLoraCreatePortraitOnly(false, "chooseModel", mob.getEnterFrom(), str, strLIZIZ, (IAIGCLoraService.Business) null, 96));
        smartRouteBuildRoute.withParam("ai_lora_multi_portrait_mob", mob);
        if (!(aiPortraitModelListResponse2 instanceof Parcelable)) {
            aiPortraitModelListResponse2 = null;
        }
        smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse2);
        smartRouteBuildRoute.open();
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public String createModel(Context context, IAIGCLoraService.Business business, boolean z, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, IAIGCLoraService.MultiPortraitMobParam mob, String str2) {
        String str3 = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(mob, "mob");
        String strLIZIZ = null;
        ComponentActivity componentActivity = null;
        if (iCreateModelCallback != null) {
            if (context instanceof FragmentActivity) {
                componentActivity = (ComponentActivity) context;
            }
            strLIZIZ = C091V.LIZIZ(componentActivity, iCreateModelCallback);
        }
        if (str3 == null) {
            str3 = "";
        }
        new C0GMO(C0GMD.LIZ(context, null, str3, null, mob.getAiEntrance(), mob.getEnterFrom(), 54), new C0GMP(new AICreationLoraCreatePortraitOnly(false, mob.getShootWay(), mob.getEnterFrom(), str, strLIZIZ, business, 64), mob.getLoraAIMaterialType(), mob.getAiRoleEnterMethod(), null, z, 8)).LIZ();
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public String retryFailedModel(Context context, String retryFromModelId, IAIGCLoraService.Business business, boolean z, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, IAIGCLoraService.MultiPortraitMobParam mob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(retryFromModelId, "retryFromModelId");
        Intrinsics.checkNotNullParameter(mob, "mob");
        String strLIZIZ = null;
        ComponentActivity componentActivity = null;
        if (iCreateModelCallback != null) {
            if (context instanceof FragmentActivity) {
                componentActivity = (ComponentActivity) context;
            }
            strLIZIZ = C091V.LIZIZ(componentActivity, iCreateModelCallback);
        }
        new C0GMO(C0GMD.LIZ(context, null, null, null, mob.getAiEntrance(), mob.getEnterFrom(), 62), new C0GMP(new AICreationLoraCreatePortraitOnly(false, mob.getShootWay(), mob.getEnterFrom(), str, strLIZIZ, business, retryFromModelId), mob.getLoraAIMaterialType(), mob.getAiRoleEnterMethod(), null, z, 8)).LIZ();
        return strLIZIZ;
    }

    private final void openDuetPanel(Context context, String str, String str2, String str3, boolean z, String str4, AiProfileModelResponse aiProfileModelResponse, IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/multi/lora/duet");
        if (z) {
            smartRouteBuildRoute.withParam("force_dark", true);
        }
        smartRouteBuildRoute.withParam("extra_aigc_lora_multi_portrait_share_params", new AIMultiPortraitShareParam(str, str2, str4, multiPortraitMobParam));
        if (aiProfileModelResponse != null) {
            smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) aiProfileModelResponse);
        }
        smartRouteBuildRoute.withParam("ai_creation_queue_sticker_id", str2);
        smartRouteBuildRoute.withParam("lora_ai_multi_person_template", str3);
        smartRouteBuildRoute.withParam("ai_creation_queue_style_id", new JSONObject(str3).optString("lora_style_id"));
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlinx.coroutines.Job] */
    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public void shootMultiPortraitWithFriends(IAIGCLoraService.Business business, Context context, String effectId, String extra, boolean z, String effectName, IAIGCLoraService.MultiPortraitMobParam mob, AiPortraitModelListResponse aiPortraitModelListResponse) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(mob, "mob");
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433171(aiPortraitModelListResponse, this, business, context, objectRef, z, mob, effectId, extra, effectName, null), 3, null);
        }
    }

    public final void checkTemplateInfoPersonNum(Context context, String str, String str2, String str3, boolean z, String str4, AiProfileModelResponse aiProfileModelResponse, IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam) {
        MultiLoraTemplateItem multiLoraTemplateItem;
        FragmentActivity fragmentActivity;
        Object next;
        String str5;
        AiPortraitModelStruct model;
        MultiLoraTemplateList multiLoraTemplateListLIZJ = C0GM5.LIZJ(str3);
        if (multiLoraTemplateListLIZJ == null) {
            return;
        }
        List<MultiLoraTemplateItem> list = multiLoraTemplateListLIZJ.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MultiLoraTemplateItem) obj).a > 1) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size > 1) {
            openDuetPanel(context, str, str2, str3, z, str4, aiProfileModelResponse, multiPortraitMobParam);
            return;
        }
        if (size != 1 || (multiLoraTemplateItem = (MultiLoraTemplateItem) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) == null) {
            return;
        }
        int i = multiLoraTemplateItem.a;
        String strOptString = new JSONObject(str3).optString("lora_style_id");
        String modeIdImpl = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            IExternalSTService aIGroupPhotoService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getAIGroupPhotoService();
            String enterFrom = multiPortraitMobParam.getEnterFrom();
            String enterMethod = multiPortraitMobParam.getEnterMethod();
            IExternalSTService.ShareSource shareSource = IExternalSTService.ShareSource.CAMERA;
            Iterator<T> it = multiLoraTemplateListLIZJ.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((MultiLoraTemplateItem) next).a == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MultiLoraTemplateItem multiLoraTemplateItem2 = (MultiLoraTemplateItem) next;
            if (multiLoraTemplateItem2 == null || (str5 = multiLoraTemplateItem2.b) == null) {
                str5 = "";
            }
            IExternalSTService.AIPhotoEffectModel aIPhotoEffectModel = new IExternalSTService.AIPhotoEffectModel(str2, str4, i, str5, 1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lora_style_id", strOptString)));
            if (aiProfileModelResponse != null && (model = aiProfileModelResponse.getModel()) != null) {
                modeIdImpl = model.getModeIdImpl();
            }
            ((C0MHG) aIGroupPhotoService).LIZ(fragmentActivity, new IExternalSTService.AIGroupPhotoStartParams(enterFrom, enterMethod, shareSource, null, aIPhotoEffectModel, modeIdImpl, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b0  */
    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createMultiPortraitTask(com.ss.android.ugc.aweme.services.external.IAIGCLoraService.Business r35, java.lang.String r36, int r37, java.util.List<com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitModelInfo> r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitTaskInfo> r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl.createMultiPortraitTask(com.ss.android.ugc.aweme.services.external.IAIGCLoraService$Business, java.lang.String, int, java.util.List, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ac  */
    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object joinMultiPortraitTask(com.ss.android.ugc.aweme.services.external.IAIGCLoraService.Business r36, java.lang.String r37, java.lang.String r38, java.util.List<com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitModelInfo> r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitTaskInfo> r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl.joinMultiPortraitTask(com.ss.android.ugc.aweme.services.external.IAIGCLoraService$Business, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
