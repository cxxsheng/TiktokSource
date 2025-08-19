package com.ss.android.ugc.aweme.storytab.data;

import X.C373670EeA;
import X.C377750Ekk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.useritem.bean.UserItemResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getUserItemsFromRec$2", f = "Story24Api.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class Story24NetRepo$getUserItemsFromRec$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends UserItemResponse>>, Object> {
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story24NetRepo$getUserItemsFromRec$2(String str, Continuation<? super Story24NetRepo$getUserItemsFromRec$2> continuation) {
        super(2, continuation);
        this.$uid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Story24NetRepo$getUserItemsFromRec$2(this.$uid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends UserItemResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<UserItemResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<UserItemResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        long jLongValue;
        Long longOrNull;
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
                String str = this.$uid;
                C377750Ekk c377750Ekk = C377750Ekk.LIZIZ;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                C373670EeA c373670EeA = new C373670EeA(CollectionsKt__CollectionsJVMKt.listOf(Boxing.boxLong(jLongValue)));
                this.label = 1;
                obj = c377750Ekk.LIZ(c373670EeA, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (UserItemResponse) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto6.dat.Story24NetRepo$getUserItemsFromRec$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
