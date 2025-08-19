package com.ss.android.ugc.aweme.face2face.v2;

import X.C407010Fqq;
import android.view.View;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserAddMateViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserAddMateViewHolder$initObserver$9", f = "F2FUserAddMateViewHolder.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class F2FUserAddMateViewHolder$initObserver$9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ F2FUserAddMateViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FUserAddMateViewHolder$initObserver$9(F2FUserAddMateViewHolder f2FUserAddMateViewHolder, Continuation<? super F2FUserAddMateViewHolder$initObserver$9> continuation) {
        super(2, continuation);
        this.this$0 = f2FUserAddMateViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FUserAddMateViewHolder$initObserver$9(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<C407010Fqq> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            F2FUserViewModel f2FUserViewModelK2 = this.this$0.k2();
            if (f2FUserViewModelK2 != null && (mutableStateFlow = f2FUserViewModelK2.p) != null) {
                final F2FUserAddMateViewHolder f2FUserAddMateViewHolder = this.this$0;
                FlowCollector<? super C407010Fqq> flowCollector = new FlowCollector() { // from class: X.0LRh
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        User user;
                        String uid;
                        C409940FvZ[] c409940FvZArr;
                        C407010Fqq c407010Fqq = (C407010Fqq) obj2;
                        f2FUserAddMateViewHolder.j2().setAlpha(f2FUserAddMateViewHolder.m2());
                        ((View) f2FUserAddMateViewHolder.i.getValue()).setAlpha(f2FUserAddMateViewHolder.m2());
                        Face2FaceUser face2FaceUser = f2FUserAddMateViewHolder.a;
                        if (face2FaceUser != null && (user = face2FaceUser.user) != null && (uid = user.getUid()) != null) {
                            F2FUserAddMateViewHolder f2FUserAddMateViewHolder2 = f2FUserAddMateViewHolder;
                            if (c407010Fqq != null && (c409940FvZArr = c407010Fqq.LIZ) != null) {
                                int length = c409940FvZArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        break;
                                    }
                                    C409940FvZ c409940FvZ = c409940FvZArr[i2];
                                    if (Intrinsics.areEqual(c409940FvZ.LIZ, uid)) {
                                        f2FUserAddMateViewHolder2.j2().setAlpha(c409940FvZ.LIZIZ);
                                        ((View) f2FUserAddMateViewHolder2.i.getValue()).setAlpha(c409940FvZ.LIZIZ);
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
