package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils;

import X.InterfaceC679930Qey;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1", f = "AIProfileMultiPortraitIMJumper.kt", i = {0, 0}, l = {87, 91}, m = "invokeSuspend", n = {"loadingDialog", "dialogJob"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $clickBtnAction;
    public final /* synthetic */ AigcGenerationStruct $data;
    public final /* synthetic */ String $defaultModelId;
    public final /* synthetic */ boolean $hasMultiPortraitWithFriendsEntrance;
    public final /* synthetic */ boolean $isHost;
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ Ref.ObjectRef<String> $nextBtnText;
    public final /* synthetic */ List<String> $validModelList;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1(AigcGenerationStruct aigcGenerationStruct, FragmentActivity fragmentActivity, Ref.ObjectRef<Job> objectRef, boolean z, boolean z2, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<Function0<Unit>> objectRef3, List<String> list, String str, Continuation<? super AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1> continuation) {
        super(2, continuation);
        this.$data = aigcGenerationStruct;
        this.$activity = fragmentActivity;
        this.$job = objectRef;
        this.$isHost = z;
        this.$hasMultiPortraitWithFriendsEntrance = z2;
        this.$nextBtnText = objectRef2;
        this.$clickBtnAction = objectRef3;
        this.$validModelList = list;
        this.$defaultModelId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1 aIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1 = new AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1(this.$data, this.$activity, this.$job, this.$isHost, this.$hasMultiPortraitWithFriendsEntrance, this.$nextBtnText, this.$clickBtnAction, this.$validModelList, this.$defaultModelId, continuation);
        aIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1.L$0 = obj;
        return aIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Job jobLaunch$default;
        Object multiPortraitTask$default = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(multiPortraitTask$default);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jobLaunch$default = (Job) this.L$1;
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(multiPortraitTask$default);
        } else {
            ResultKt.throwOnFailure(multiPortraitTask$default);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            objectRef = new Ref.ObjectRef();
            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1$dialogJob$1(objectRef, this.$activity, this.$job, null), 3, null);
            IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
            IAIGCLoraService.Business business = IAIGCLoraService.Business.Camera;
            String strM807getTaskIdImpl = this.$data.m807getTaskIdImpl();
            Intrinsics.checkNotNull(strM807getTaskIdImpl);
            this.L$0 = objectRef;
            this.L$1 = jobLaunch$default;
            this.label = 1;
            multiPortraitTask$default = IAIGCLoraService.DefaultImpls.getMultiPortraitTask$default(iAIGCLoraServiceAigcLoraService, business, strM807getTaskIdImpl, null, null, this, 12, null);
            if (multiPortraitTask$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        Ref.ObjectRef objectRef2 = objectRef;
        Job job = jobLaunch$default;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(job, objectRef2, this.$job, (IAIGCLoraService.MultiPortraitTaskDetail) multiPortraitTask$default, this.$isHost, this.$hasMultiPortraitWithFriendsEntrance, this.$nextBtnText, this.$clickBtnAction, this.$data, this.$validModelList, this.$defaultModelId, this.$activity, null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1$1", f = "AIProfileMultiPortraitIMJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $activity;
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $clickBtnAction;
        public final /* synthetic */ AigcGenerationStruct $data;
        public final /* synthetic */ String $defaultModelId;
        public final /* synthetic */ Job $dialogJob;
        public final /* synthetic */ boolean $hasMultiPortraitWithFriendsEntrance;
        public final /* synthetic */ boolean $isHost;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public final /* synthetic */ Ref.ObjectRef<String> $nextBtnText;
        public final /* synthetic */ IAIGCLoraService.MultiPortraitTaskDetail $taskDetail;
        public final /* synthetic */ List<String> $validModelList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Job job, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Ref.ObjectRef<Job> objectRef2, IAIGCLoraService.MultiPortraitTaskDetail multiPortraitTaskDetail, boolean z, boolean z2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<Function0<Unit>> objectRef4, AigcGenerationStruct aigcGenerationStruct, List<String> list, String str, FragmentActivity fragmentActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dialogJob = job;
            this.$loadingDialog = objectRef;
            this.$job = objectRef2;
            this.$taskDetail = multiPortraitTaskDetail;
            this.$isHost = z;
            this.$hasMultiPortraitWithFriendsEntrance = z2;
            this.$nextBtnText = objectRef3;
            this.$clickBtnAction = objectRef4;
            this.$data = aigcGenerationStruct;
            this.$validModelList = list;
            this.$defaultModelId = str;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dialogJob, this.$loadingDialog, this.$job, this.$taskDetail, this.$isHost, this.$hasMultiPortraitWithFriendsEntrance, this.$nextBtnText, this.$clickBtnAction, this.$data, this.$validModelList, this.$defaultModelId, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0272  */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v19, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v21, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v26, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v28, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v31, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v77, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v80, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v10, types: [T, kotlin.jvm.internal.ALambdaS138S1200000_9] */
        /* JADX WARN: Type inference failed for: r2v14, types: [T, kotlin.jvm.internal.ALambdaS138S1200000_9] */
        /* JADX WARN: Type inference failed for: r3v15, types: [T, kotlin.jvm.internal.ALambdaS844S0100000_13] */
        /* JADX WARN: Type inference failed for: r3v2, types: [T, kotlin.jvm.internal.ALambdaS840S0100000_9] */
        /* JADX WARN: Type inference failed for: r3v4, types: [T, kotlin.jvm.internal.ALambdaS840S0100000_9] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instructions count: 695
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper$gotoMultiPortraitTaskDetailPage$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
