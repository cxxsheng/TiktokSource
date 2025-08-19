package com.ss.android.ugc.aweme.face2face.v2;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FAdapter$doAnimate$1$diff$1", f = "F2FAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FAdapter$doAnimate$1$diff$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiffUtil.DiffResult>, Object> {
    public final /* synthetic */ List<Face2FaceUser> $new;
    public final /* synthetic */ List<Face2FaceUser> $old;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F2FAdapter$doAnimate$1$diff$1(List<? extends Face2FaceUser> list, List<? extends Face2FaceUser> list2, Continuation<? super F2FAdapter$doAnimate$1$diff$1> continuation) {
        super(2, continuation);
        this.$old = list;
        this.$new = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FAdapter$doAnimate$1$diff$1(this.$old, this.$new, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DiffUtil.DiffResult> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final List<Face2FaceUser> list = this.$old;
            final List<Face2FaceUser> list2 = this.$new;
            return DiffUtil.calculateDiff(new DiffUtil.Callback(list, list2) { // from class: X.0kQE
                public final List<Face2FaceUser> a;
                public final List<Face2FaceUser> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list, "oldItems");
                    Intrinsics.checkNotNullParameter(list2, "newItems");
                    this.a = list;
                    this.b = list2;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                    if (orNull != null && Intrinsics.areEqual(orNull, orNull2)) {
                        return true;
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    User user;
                    String uid;
                    User user2;
                    Face2FaceUser face2FaceUser = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                    Face2FaceUser face2FaceUser2 = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                    String uid2 = null;
                    if (face2FaceUser != null && (user = face2FaceUser.user) != null && user.getUid() != null) {
                        User user3 = face2FaceUser.user;
                        if (user3 != null) {
                            uid = user3.getUid();
                        } else {
                            uid = null;
                        }
                        if (face2FaceUser2 != null && (user2 = face2FaceUser2.user) != null) {
                            uid2 = user2.getUid();
                        }
                        if (Intrinsics.areEqual(uid, uid2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
