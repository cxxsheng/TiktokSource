package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask;

import X.C0F81;
import X.C389590F9e;
import X.C389610F9g;
import X.C808090VgC;
import X.InterfaceC389720F9r;
import X.InterfaceC389730F9s;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeDemotionConfig;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager$cancelTask$1", f = "CommonSubscribePanelTaskManager.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CommonSubscribePanelTaskManager$cancelTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C389590F9e $cancelParams;
    public final /* synthetic */ String $popId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribePanelTaskManager$cancelTask$1(String str, C389590F9e c389590F9e, Continuation<? super CommonSubscribePanelTaskManager$cancelTask$1> continuation) {
        super(2, continuation);
        this.$popId = str;
        this.$cancelParams = c389590F9e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribePanelTaskManager$cancelTask$1(this.$popId, this.$cancelParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$popId, this.$cancelParams, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager$cancelTask$1$1", f = "CommonSubscribePanelTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager$cancelTask$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C389590F9e $cancelParams;
        public final /* synthetic */ String $popId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, C389590F9e c389590F9e, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$popId = str;
            this.$cancelParams = c389590F9e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$popId, this.$cancelParams, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask != null) {
                    numBoxInt = Boxing.boxInt(commonSubscribePanelTask.hashCode());
                } else {
                    numBoxInt = null;
                }
                CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask2 != null) {
                    str = commonSubscribePanelTask2.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(this.$popId, str)) {
                    CommonSubscribePanelTask commonSubscribePanelTask3 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask3 != null && commonSubscribePanelTask3.LIZIZ()) {
                        return Unit.INSTANCE;
                    }
                    CommonSubscribePanelTask commonSubscribePanelTask4 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask4 != null) {
                        C389590F9e cancelParams = this.$cancelParams;
                        Intrinsics.checkNotNullParameter(cancelParams, "cancelParams");
                        if (!commonSubscribePanelTask4.LIZIZ()) {
                            commonSubscribePanelTask4.LIZJ = CommonSubscribePanelTask.Status.CANCELED;
                            commonSubscribePanelTask4.LJI = cancelParams;
                            CommonSubscribeManager.LIZJ(commonSubscribePanelTask4.LIZLLL);
                            Deferred deferred = commonSubscribePanelTask4.LJFF;
                            if (deferred != null) {
                                Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                            }
                            ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                            if (iCommonSubscribePlatformService != null) {
                                iCommonSubscribePlatformService.LJJLI();
                            }
                            Iterator it = ((List) commonSubscribePanelTask4.LJ.getValue()).iterator();
                            while (it.hasNext()) {
                                ((Function1) it.next()).invoke(cancelParams);
                            }
                            ((List) commonSubscribePanelTask4.LJ.getValue()).clear();
                            Integer num = cancelParams.LIZ;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                C389610F9g c389610F9g = commonSubscribePanelTask4.LIZIZ;
                                String str2 = cancelParams.LIZIZ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                c389610F9g.LIZ(iIntValue, str2);
                            }
                            CoroutineScope coroutineScope = C0F81.LIZ;
                            C0F81.LIZ("CommonSubscribePanelTaskManager", "task cancel, popId: " + commonSubscribePanelTask4.LIZ + ", task: " + commonSubscribePanelTask4.hashCode() + ", code: " + cancelParams.LIZ + ", msg: " + cancelParams.LIZIZ, false);
                        }
                    }
                    CommonSubscribePanelTaskManager.LIZ = null;
                    if (((CommonSubscribeDemotionConfig.Config) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZIZ > 0) {
                        Deferred deferred2 = CommonSubscribePanelTaskManager.LIZIZ;
                        if (deferred2 != null) {
                            Job.DefaultImpls.cancel$default((Job) deferred2, (CancellationException) null, 1, (Object) null);
                        }
                        CommonSubscribePanelTaskManager.LIZIZ = null;
                    }
                    String str3 = this.$popId;
                    Iterator it2 = ((ArrayList) CommonSubscribePanelTaskManager.LIZJ.getValue()).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC389720F9r) it2.next()).onCancel(str3);
                    }
                    InterfaceC389730F9s interfaceC389730F9s = this.$cancelParams.LJ;
                    if (interfaceC389730F9s != null) {
                        interfaceC389730F9s.onSuccess();
                    }
                    CoroutineScope coroutineScope2 = C0F81.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelTask success, from popId: ");
                    sb.append(this.$popId);
                    sb.append(", toCancelTask: ");
                    sb.append(this.$cancelParams.LIZJ);
                    sb.append(", popId: ");
                    sb.append(str);
                    sb.append(", task: ");
                    sb.append(numBoxInt);
                    sb.append(", code: ");
                    sb.append(this.$cancelParams.LIZ);
                    sb.append(", msg: ");
                    sb.append(this.$cancelParams.LIZIZ);
                    C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb), false);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("无 popId = ");
                    sb2.append(this.$popId);
                    sb2.append(" 的任务");
                    String strRelease = StringBuilderCache.release(sb2);
                    InterfaceC389730F9s interfaceC389730F9s2 = this.$cancelParams.LJ;
                    if (interfaceC389730F9s2 != null) {
                        interfaceC389730F9s2.onFailure(strRelease);
                    }
                    CoroutineScope coroutineScope3 = C0F81.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cancelTask failure, from popId: ");
                    sb3.append(this.$popId);
                    sb3.append(", toCancelTask: ");
                    sb3.append(this.$cancelParams.LIZJ);
                    sb3.append(", popId: ");
                    sb3.append(str);
                    sb3.append(", task: ");
                    sb3.append(numBoxInt);
                    sb3.append(", code: ");
                    sb3.append(this.$cancelParams.LIZ);
                    sb3.append(", msg: ");
                    sb3.append(this.$cancelParams.LIZIZ);
                    sb3.append(", ");
                    sb3.append(strRelease);
                    C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb3), false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
