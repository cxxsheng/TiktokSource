package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDT;
import X.C0FDV;
import X.C375570EhE;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository$loadData$1$1", f = "InactiveMembersRepository.kt", i = {}, l = {90, 99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InactiveMembersRepository$loadData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isLoadingMore;
    public final /* synthetic */ GroupMemberTagPageModel $response;
    public int label;
    public final /* synthetic */ InactiveMembersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InactiveMembersRepository$loadData$1$1(InactiveMembersRepository inactiveMembersRepository, GroupMemberTagPageModel groupMemberTagPageModel, boolean z, Continuation<? super InactiveMembersRepository$loadData$1$1> continuation) {
        super(2, continuation);
        this.this$0 = inactiveMembersRepository;
        this.$response = groupMemberTagPageModel;
        this.$isLoadingMore = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InactiveMembersRepository$loadData$1$1(this.this$0, this.$response, this.$isLoadingMore, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0EhD] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        String strLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = false;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.l = false;
            List<C375570EhE> listLJLIIL = this.$response.LJLIIL();
            if (listLJLIIL != null) {
                InactiveMembersRepository inactiveMembersRepository = this.this$0;
                EmptyList = new ArrayList();
                for (C375570EhE c375570EhE : listLJLIIL) {
                    Set<String> set = inactiveMembersRepository.j;
                    String strLIZ2 = c375570EhE.LIZ();
                    if (strLIZ2 != null && set.add(strLIZ2) && (strLIZ = c375570EhE.LIZ()) != null) {
                        EmptyList.add(strLIZ);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ?? r0 = this.this$0.e;
            this.label = 1;
            obj = r0.LIZIZ(EmptyList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (!this.$isLoadingMore) {
            ((ArrayList) this.this$0.k).clear();
        }
        ((ArrayList) this.this$0.k).addAll(list);
        InactiveMembersRepository inactiveMembersRepository2 = this.this$0;
        Integer hasMore = this.$response.getHasMore();
        if (hasMore != null && hasMore.intValue() == 1) {
            z = true;
        }
        inactiveMembersRepository2.f10573m = z;
        this.this$0.n = NullableExtensionsKt.LIZIZ(this.$response.getNextCursor());
        InactiveMembersRepository inactiveMembersRepository3 = this.this$0;
        MutableStateFlow<C0FDV> mutableStateFlow = inactiveMembersRepository3.h;
        C0FDT c0fdt = new C0FDT(this.$isLoadingMore, CollectionsKt___CollectionsKt.toList(inactiveMembersRepository3.k), list, this.this$0.f10573m);
        this.label = 2;
        if (mutableStateFlow.emit(c0fdt, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
