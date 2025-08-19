package com.ss.android.ugc.aweme.face2face.v2;

import X.C407010Fqq;
import X.C409940FvZ;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2$emitScrollEvent$1", f = "F2FFragmentV2.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class F2FFragmentV2$emitScrollEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $position;
    public final /* synthetic */ float $realPositionOffset;
    public int label;
    public final /* synthetic */ F2FFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFragmentV2$emitScrollEvent$1(F2FFragmentV2 f2FFragmentV2, int i, float f, Continuation<? super F2FFragmentV2$emitScrollEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FFragmentV2;
        this.$position = i;
        this.$realPositionOffset = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FFragmentV2$emitScrollEvent$1(this.this$0, this.$position, this.$realPositionOffset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String uid;
        User user;
        User user2;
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
            MutableStateFlow<C407010Fqq> mutableStateFlow = this.this$0.getVm().p;
            C409940FvZ[] c409940FvZArr = new C409940FvZ[2];
            Face2FaceUser face2FaceUser = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.this$0.uV().d, this.$position);
            String uid2 = null;
            if (face2FaceUser != null && (user2 = face2FaceUser.user) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            c409940FvZArr[0] = new C409940FvZ(uid, 1.0f - this.$realPositionOffset);
            Face2FaceUser face2FaceUser2 = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.this$0.uV().d, this.$position + 1);
            if (face2FaceUser2 != null && (user = face2FaceUser2.user) != null) {
                uid2 = user.getUid();
            }
            c409940FvZArr[1] = new C409940FvZ(uid2, this.$realPositionOffset);
            C407010Fqq c407010Fqq = new C407010Fqq(c409940FvZArr);
            this.label = 1;
            if (mutableStateFlow.emit(c407010Fqq, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
