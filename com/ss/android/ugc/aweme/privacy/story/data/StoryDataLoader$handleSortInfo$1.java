package com.ss.android.ugc.aweme.privacy.story.data;

import X.C097R;
import com.ss.android.ugc.aweme.privacy.model.SortSource;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$handleSortInfo$1", f = "StoryDataLoader.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"it"}, s = {"L$6"})
/* loaded from: classes45.dex */
public final class StoryDataLoader$handleSortInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $bottomUsers;
    public final /* synthetic */ List<String> $selectUsers;
    public final /* synthetic */ List<SortSource> $sortSources;
    public final /* synthetic */ List<String> $topUsers;
    public final /* synthetic */ List<String> $unSelectUsers;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ C097R this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryDataLoader$handleSortInfo$1(List<? extends SortSource> list, C097R c097r, List<String> list2, List<String> list3, List<String> list4, List<String> list5, Continuation<? super StoryDataLoader$handleSortInfo$1> continuation) {
        super(2, continuation);
        this.$sortSources = list;
        this.this$0 = c097r;
        this.$topUsers = list2;
        this.$bottomUsers = list3;
        this.$selectUsers = list4;
        this.$unSelectUsers = list5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoryDataLoader$handleSortInfo$1(this.$sortSources, this.this$0, this.$topUsers, this.$bottomUsers, this.$selectUsers, this.$unSelectUsers, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c4 -> B:6:0x0028). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r7 = 1
            if (r0 == 0) goto L84
            if (r0 != r7) goto Lc7
            java.lang.Object r3 = r13.L$6
            com.ss.android.ugc.aweme.privacy.model.SortSource r3 = (com.ss.android.ugc.aweme.privacy.model.SortSource) r3
            java.lang.Object r9 = r13.L$5
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r0 = r13.L$4
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r13.L$3
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r6 = r13.L$2
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = r13.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r13.L$0
            kotlin.ResultKt.throwOnFailure(r14)
        L28:
            java.util.List r14 = (java.util.List) r14
            com.ss.android.ugc.aweme.privacy.model.SortSource$SortType r2 = r3.getSortType()
            int[] r10 = X.C097S.LIZ
            int r2 = r2.ordinal()
            r12 = r10[r2]
            r2 = 3
            r11 = 0
            r10 = 2
            if (r12 == r7) goto L45
            if (r12 == r10) goto L52
            if (r12 == r2) goto L5e
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L45:
            java.util.List[] r2 = new java.util.List[r10]
            r2[r11] = r5
            r2[r7] = r6
            r4.getClass()
            X.C097R.LIZ(r14, r5, r2)
            goto L5e
        L52:
            java.util.List[] r2 = new java.util.List[r10]
            r2[r11] = r5
            r2[r7] = r6
            r4.getClass()
            X.C097R.LIZ(r14, r6, r2)
        L5e:
            com.ss.android.ugc.aweme.privacy.model.SortSource$SelectType r2 = r3.defaultSelectUser()
            int[] r3 = X.C097S.LIZIZ
            int r2 = r2.ordinal()
            r3 = r3[r2]
            if (r3 == r7) goto L77
            if (r3 == r10) goto L98
            r2 = 3
            if (r3 == r2) goto La4
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L77:
            java.util.List[] r2 = new java.util.List[r10]
            r2[r11] = r1
            r2[r7] = r0
            r4.getClass()
            X.C097R.LIZ(r14, r1, r2)
            goto La4
        L84:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.List<com.ss.android.ugc.aweme.privacy.model.SortSource> r2 = r13.$sortSources
            X.097R r4 = r13.this$0
            java.util.List<java.lang.String> r5 = r13.$topUsers
            java.util.List<java.lang.String> r6 = r13.$bottomUsers
            java.util.List<java.lang.String> r1 = r13.$selectUsers
            java.util.List<java.lang.String> r0 = r13.$unSelectUsers
            java.util.Iterator r9 = r2.iterator()
            goto La4
        L98:
            java.util.List[] r2 = new java.util.List[r10]
            r2[r11] = r1
            r2[r7] = r0
            r4.getClass()
            X.C097R.LIZ(r14, r0, r2)
        La4:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto Lcf
            java.lang.Object r3 = r9.next()
            com.ss.android.ugc.aweme.privacy.model.SortSource r3 = (com.ss.android.ugc.aweme.privacy.model.SortSource) r3
            r13.L$0 = r4
            r13.L$1 = r5
            r13.L$2 = r6
            r13.L$3 = r1
            r13.L$4 = r0
            r13.L$5 = r9
            r13.L$6 = r3
            r13.label = r7
            java.lang.Object r14 = r3.getSortUser(r13)
            if (r14 != r8) goto L28
            return r8
        Lc7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lcf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$handleSortInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
