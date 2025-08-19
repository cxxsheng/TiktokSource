package com.ss.android.ugc.aweme.pixelplastic.aigc;

import X.C0GFD;
import X.C0GHA;
import X.C0GYJ;
import X.C0MDO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS79S1300000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$handleAigcSuccess$1$1", f = "AigcTemplatePrepare.kt", i = {}, l = {276, 281}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTemplatePrepareKt$handleAigcSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Pair<String, String>> $aigcResult;
    public final /* synthetic */ C0GHA $aigcService;
    public final /* synthetic */ Function1<String, Unit> $callbackError;
    public final /* synthetic */ Function0<Unit> $callbackSuccess;
    public final /* synthetic */ String $dir;
    public final /* synthetic */ C0GYJ $input;
    public final /* synthetic */ List<AigcSlotParams> $slots;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcTemplatePrepareKt$handleAigcSuccess$1$1(List<Pair<String, String>> list, C0GHA c0gha, C0GYJ c0gyj, String str, List<AigcSlotParams> list2, Function1<? super String, Unit> function1, Function0<Unit> function0, Continuation<? super AigcTemplatePrepareKt$handleAigcSuccess$1$1> continuation) {
        super(2, continuation);
        this.$aigcResult = list;
        this.$aigcService = c0gha;
        this.$input = c0gyj;
        this.$dir = str;
        this.$slots = list2;
        this.$callbackError = function1;
        this.$callbackSuccess = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTemplatePrepareKt$handleAigcSuccess$1$1(this.$aigcResult, this.$aigcService, this.$input, this.$dir, this.$slots, this.$callbackError, this.$callbackSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$handleAigcSuccess$1$1$2", f = "AigcTemplatePrepare.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$handleAigcSuccess$1$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<String, Unit> $callbackError;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callbackError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callbackError, continuation);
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
                this.$callbackError.invoke("download interrupt");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$handleAigcSuccess$1$1$3", f = "AigcTemplatePrepare.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$handleAigcSuccess$1$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<String, Unit> $callbackError;
        public final /* synthetic */ Function0<Unit> $callbackSuccess;
        public final /* synthetic */ List<AigcSlotParams> $slots;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(List<AigcSlotParams> list, Function0<Unit> function0, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$slots = list;
            this.$callbackSuccess = function0;
            this.$callbackError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$slots, this.$callbackSuccess, this.$callbackError, continuation);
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
                List<AigcSlotParams> list = this.$slots;
                if ((list instanceof Collection) && list.isEmpty()) {
                    ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigcPrepare success " + this.$slots);
                    this.$callbackSuccess.invoke();
                } else {
                    Iterator<T> it = list.iterator();
                    loop0: while (it.hasNext()) {
                        List<AigcItem> aigcItems = ((AigcSlotParams) it.next()).getAigcItems();
                        if (aigcItems != null) {
                            if (!(aigcItems instanceof Collection) || !aigcItems.isEmpty()) {
                                Iterator<T> it2 = aigcItems.iterator();
                                while (it2.hasNext()) {
                                    String preAigcResult = ((AigcItem) it2.next()).getPreAigcResult();
                                    if (preAigcResult == null || preAigcResult.length() == 0) {
                                    }
                                }
                            }
                        }
                        ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigcPrepare failed");
                        this.$callbackError.invoke("not all success");
                    }
                    ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigcPrepare success " + this.$slots);
                    this.$callbackSuccess.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CountDownLatch countDownLatch = new CountDownLatch(this.$aigcResult.size());
            List<Pair<String, String>> list = this.$aigcResult;
            C0GHA c0gha = this.$aigcService;
            C0GYJ c0gyj = this.$input;
            String str = this.$dir;
            List<AigcSlotParams> list2 = this.$slots;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                C0GFD c0gfdLIZJ = c0gyj.LIZJ();
                String str2 = (String) pair.getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) pair.getFirst());
                sb.append(".png");
                c0gha.LJIIIZ(c0gfdLIZJ, str2, StringBuilderCache.release(sb), str, CollectionsKt__CollectionsKt.emptyList(), 3, new ALambdaS79S1300000_9((List) list2, (List<AigcSlotParams>) pair, (Pair<String, String>) str, (String) countDownLatch, (CountDownLatch) 2), new ALambdaS893S0100000_9(countDownLatch, 252));
            }
            try {
                countDownLatch.await();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pix.aig.AigcTemplatePrepareKt$handleAigcSuccess$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aigcPrepare error happend! ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sb2.append(Unit.INSTANCE);
                ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb2));
                HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callbackError, null);
                this.label = 1;
                if (BuildersKt.withContext(handlerDispatcher, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        HandlerDispatcher handlerDispatcher2 = C0MDO.LIZ;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$slots, this.$callbackSuccess, this.$callbackError, null);
        this.label = 2;
        if (BuildersKt.withContext(handlerDispatcher2, anonymousClass3, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
