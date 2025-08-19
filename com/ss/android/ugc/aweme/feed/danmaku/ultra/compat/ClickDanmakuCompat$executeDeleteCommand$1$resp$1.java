package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C398430Fd0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$resp$1", f = "ClickDanmakuCompat.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ClickDanmakuCompat$executeDeleteCommand$1$resp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseDanmakuResp>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $danmakuId;
    public final /* synthetic */ Ref.ObjectRef<Throwable> $tr;
    public final /* synthetic */ DeleteDanmakuUserType $userType;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDanmakuCompat$executeDeleteCommand$1$resp$1(Ref.ObjectRef<String> objectRef, DeleteDanmakuUserType deleteDanmakuUserType, Ref.ObjectRef<Throwable> objectRef2, Continuation<? super ClickDanmakuCompat$executeDeleteCommand$1$resp$1> continuation) {
        super(2, continuation);
        this.$danmakuId = objectRef;
        this.$userType = deleteDanmakuUserType;
        this.$tr = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClickDanmakuCompat$executeDeleteCommand$1$resp$1(this.$danmakuId, this.$userType, this.$tr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BaseDanmakuResp> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Throwable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<String> objectRef = this.$danmakuId;
                DeleteDanmakuUserType deleteDanmakuUserType = this.$userType;
                DanmakuApi.LIZ.getClass();
                DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
                String str = objectRef.element;
                int value = deleteDanmakuUserType.getValue();
                this.label = 1;
                obj = danmakuApiLIZ.deleteDanmakuV2New(str, value, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (BaseDanmakuResp) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dan.ul.com10.ClickDanmakuCompat$executeDeleteCommand$1$resp$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Ref.ObjectRef<Throwable> objectRef2 = this.$tr;
        ?? M1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (M1869exceptionOrNullimpl != 0) {
            objectRef2.element = M1869exceptionOrNullimpl;
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
