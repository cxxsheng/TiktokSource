package com.ss.android.ugc.aweme.services.external.draft;

import O.O;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IAVMobService;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class FunExtKt {
    public static final <T> T syncGet(final CoroutineDispatcher dispatcher, final Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> block) {
        T t2;
        Unit unit;
        IAVMobService iAVMobService;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.external.draft.FunExtKt$syncGet$1$single$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<T> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, dispatcher, null, new AnonymousClass1(block, emitter, null), 2, null);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.services.external.draft.FunExtKt$syncGet$1$single$1$1", f = "FunExt.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.services.external.draft.FunExtKt$syncGet$1$single$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Function2<CoroutineScope, Continuation<? super T>, Object> $block;
                    public final /* synthetic */ SingleEmitter<T> $emitter;
                    public /* synthetic */ Object L$0;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, SingleEmitter<T> singleEmitter, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$block = function2;
                        this.$emitter = singleEmitter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, this.$emitter, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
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
                            Object obj2 = this.L$0;
                            Function2<CoroutineScope, Continuation<? super T>, Object> function2 = this.$block;
                            this.label = 1;
                            obj = function2.invoke(obj2, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (obj == null) {
                            this.$emitter.onError(new IllegalStateException("<syncGet> null result"));
                        } else {
                            this.$emitter.onSuccess(obj);
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            t2 = (T) singleCreate.blockingGet();
            Result.m1866constructorimpl(t2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ext.dr.fun2", "syg", "java/lang/Throwable", ProfileManager.VERSION);
            t2 = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(t2);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(t2);
        if (thM1869exceptionOrNullimpl != null) {
            try {
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iAVMobService = (IAVMobService) serviceManager.getService(IAVMobService.class)) != null) {
                    Pair[] pairArr = new Pair[2];
                    String message = thM1869exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "none";
                    }
                    pairArr[0] = TuplesKt.to("fail_name", message);
                    pairArr[1] = TuplesKt.to("fail_stack", Log.getStackTraceString(thM1869exceptionOrNullimpl));
                    iAVMobService.onEventV3("coroutine_sync_get", MapsKt__MapsKt.mutableMapOf(pairArr));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser.ext.dr.fun2", "syg", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            ALog.e("Tools-Client.album.draft", O.C("blockingGet is Interrupted. error=", Log.getStackTraceString(thM1869exceptionOrNullimpl)));
        }
        if (Result.m1872isFailureimpl(t2)) {
            return null;
        }
        return t2;
    }
}
