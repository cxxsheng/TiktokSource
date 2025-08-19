package com.ss.android.ugc.aweme.mate.matesimplelist.data;

import X.C375070EgQ;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$observeCloseFriendChange$1$1", f = "MateSimpleListDataVM.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSimpleListDataVM$observeCloseFriendChange$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSimpleListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSimpleListDataVM$observeCloseFriendChange$1$1(MateSimpleListDataVM mateSimpleListDataVM, Continuation<? super MateSimpleListDataVM$observeCloseFriendChange$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mateSimpleListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSimpleListDataVM$observeCloseFriendChange$1$1(this.this$0, continuation);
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
            List<User> listLJ = this.this$0.f.LJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                arrayList.add(new C375070EgQ((User) it.next()));
            }
            MateSimpleListDataVM mateSimpleListDataVM = this.this$0;
            this.label = 1;
            if (mateSimpleListDataVM.el1("onCloseFriendsChange", arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
