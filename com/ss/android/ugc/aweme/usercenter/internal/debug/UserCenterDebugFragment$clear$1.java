package com.ss.android.ugc.aweme.usercenter.internal.debug;

import X.C378670EmE;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterDebugFragment$clear$1", f = "UserCenterDebugFragment.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserCenterDebugFragment$clear$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<UCTable, Boolean> $tableFilter;
    public int label;
    public final /* synthetic */ UserCenterDebugFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserCenterDebugFragment$clear$1(Function1<? super UCTable, Boolean> function1, UserCenterDebugFragment userCenterDebugFragment, Continuation<? super UserCenterDebugFragment$clear$1> continuation) {
        super(2, continuation);
        this.$tableFilter = function1;
        this.this$0 = userCenterDebugFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserCenterDebugFragment$clear$1(this.$tableFilter, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterDebugFragment$clear$1$3", f = "UserCenterDebugFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterDebugFragment$clear$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ UserCenterDebugFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserCenterDebugFragment userCenterDebugFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = userCenterDebugFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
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
                UserCenterDebugFragment userCenterDebugFragment = this.this$0;
                userCenterDebugFragment.uV(userCenterDebugFragment.c);
                UIUtils.displayToast(this.this$0.requireContext(), "done");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            UCTable[] uCTableArrValues = UCTable.values();
            Function1<UCTable, Boolean> function1 = this.$tableFilter;
            ArrayList arrayList = new ArrayList();
            for (UCTable uCTable : uCTableArrValues) {
                if (function1.invoke(uCTable).booleanValue()) {
                    arrayList.add(uCTable);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                UCTable uCTable2 = (UCTable) it.next();
                uCTable2.getStorage().LIZLLL("").LJIIIIZZ(null);
                TableStorageIns tableStorageIns = TableStorageIns.LIZ;
                TableStorageIns.LIZIZ.remove(uCTable2);
            }
            for (UCTable uCTable3 : UCTable.values()) {
                C378670EmE.LJIIIIZZ(uCTable3, "", "debug");
                C378670EmE.LJIIIZ(uCTable3, 0L);
                C378670EmE.LJII(uCTable3, 0L);
                C378670EmE.LJIIJ(uCTable3, false);
            }
            C378670EmE.LJI("");
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
