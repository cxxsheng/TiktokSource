package com.ss.android.ugc.aweme.im.share.sharelist;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactListComponent$fillContactList$1$2$result$1", f = "IMShareContactListComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMShareContactListComponent$fillContactList$1$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiffUtil.DiffResult>, Object> {
    public final /* synthetic */ List<IMContact> $newList;
    public final /* synthetic */ List<IMContact> $oldList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareContactListComponent$fillContactList$1$2$result$1(List<IMContact> list, List<IMContact> list2, Continuation<? super IMShareContactListComponent$fillContactList$1$2$result$1> continuation) {
        super(2, continuation);
        this.$oldList = list;
        this.$newList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMShareContactListComponent$fillContactList$1$2$result$1(this.$oldList, this.$newList, continuation);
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
            final List<IMContact> list = this.$oldList;
            final List<IMContact> list2 = this.$newList;
            return DiffUtil.calculateDiff(new DiffUtil.Callback(list, list2) { // from class: X.0911
                public final List<IMContact> a;
                public final List<IMContact> b;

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
                    Intrinsics.checkNotNullParameter(list, "oldList");
                    Intrinsics.checkNotNullParameter(list2, "newList");
                    this.a = list;
                    this.b = list2;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    return Intrinsics.areEqual(this.a.get(i).getSingleId(), this.b.get(i2).getSingleId());
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    return Intrinsics.areEqual(this.a.get(i).getSingleId(), this.b.get(i2).getSingleId());
                }
            });
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
