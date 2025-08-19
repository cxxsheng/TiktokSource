package com.ss.android.ugc.aweme.mate.matelist.data;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$fetchPrivacy$1$1", f = "MateListDataRepo.kt", i = {0}, l = {201, 207}, m = "invokeSuspend", n = {"userList"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MateListDataRepo$fetchPrivacy$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ MateListDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataRepo$fetchPrivacy$1$1(MateListDataRepo mateListDataRepo, Continuation<? super MateListDataRepo$fetchPrivacy$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataRepo$fetchPrivacy$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<User> listLJ;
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
            listLJ = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            listLJ = this.this$0.LJ();
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            MateListDataRepo$fetchPrivacy$1$1$ret$1 mateListDataRepo$fetchPrivacy$1$1$ret$1 = new MateListDataRepo$fetchPrivacy$1$1$ret$1(this.this$0, listLJ, null);
            this.L$0 = listLJ;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, mateListDataRepo$fetchPrivacy$1$1$ret$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MateListDataRepo mateListDataRepo = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPrivacy finish, user_count:");
        sb.append(listLJ.size());
        sb.append(", write to user change:");
        sb.append(zBooleanValue);
        String strRelease = StringBuilderCache.release(sb);
        mateListDataRepo.getClass();
        MateListDataRepo.LJI(strRelease);
        if (zBooleanValue) {
            MateListDataRepo mateListDataRepo2 = this.this$0;
            List<User> listLJ2 = mateListDataRepo2.LJ();
            this.L$0 = null;
            this.label = 2;
            if (mateListDataRepo2.LJII(listLJ2, 6, true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
