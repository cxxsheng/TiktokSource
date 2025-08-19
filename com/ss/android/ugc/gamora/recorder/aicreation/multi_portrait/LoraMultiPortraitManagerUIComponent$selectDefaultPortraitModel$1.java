package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C01QH;
import X.C2274291DtI;
import X.C417480GIl;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {187, 188}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1(String str, long j, LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1> continuation) {
        super(2, continuation);
        this.$modelId = str;
        this.$startTime = j;
        this.this$0 = loraMultiPortraitManagerUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1(this.$modelId, this.$startTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLJIIJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLJIIJ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLJIIJ);
        } else {
            ResultKt.throwOnFailure(objLJIIJ);
            String str = this.$modelId;
            this.label = 1;
            objLJIIJ = AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZ.LJIIJ(new C417480GIl(0, str), this);
            if (objLJIIJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((C01QH) objLJIIJ, this.$startTime, this.$modelId, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {196, 204}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ C01QH $response;
        public final /* synthetic */ long $startTime;
        public int label;
        public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C01QH c01qh, long j, String str, LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = c01qh;
            this.$startTime = j;
            this.$modelId = str;
            this.this$0 = loraMultiPortraitManagerUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.$startTime, this.$modelId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            String str;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                AIGCMobUtils aIGCMobUtils = AIGCMobUtils.LIZ;
                C01QH c01qh = this.$response;
                if (c01qh != null) {
                    numBoxInt = Boxing.boxInt(c01qh.LIZ());
                } else {
                    numBoxInt = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                String str2 = this.$modelId;
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = this.this$0.t0();
                if (aICreationLoraPortraitManageParamsT0 != null) {
                    str = aICreationLoraPortraitManageParamsT0.d;
                } else {
                    str = null;
                }
                aIGCMobUtils.LIZJ("switch_default", numBoxInt, jCurrentTimeMillis, str2, str);
                C01QH c01qh2 = this.$response;
                if (c01qh2 != null && c01qh2.LIZ() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Activity activityLJ = C2274291DtI.LJ(this.this$0);
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = "设置成功";
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
                    LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = this.this$0;
                    this.label = 1;
                    loraMultiPortraitManagerUIComponent.getClass();
                    Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LoraMultiPortraitManagerUIComponent$refreshAdapterData$2(loraMultiPortraitManagerUIComponent, "default", true, null), this);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Activity activityLJ2 = C2274291DtI.LJ(this.this$0);
                    C677850Qbc c677850Qbc2 = new C677850Qbc();
                    c677850Qbc2.LIZ.LIZ = "设置失败";
                    c677850Qbc2.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activityLJ2, c677850Qbc2).show();
                    LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent2 = this.this$0;
                    this.label = 2;
                    loraMultiPortraitManagerUIComponent2.getClass();
                    Object objWithContext2 = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LoraMultiPortraitManagerUIComponent$refreshAdapterData$2(loraMultiPortraitManagerUIComponent2, "default", false, null), this);
                    if (objWithContext2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext2 = Unit.INSTANCE;
                    }
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }
}
