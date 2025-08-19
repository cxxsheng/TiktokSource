package com.ss.android.ugc.aweme.privacy.story.data;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$loadData$2$getFriends$1", f = "StoryDataLoader.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class StoryDataLoader$loadData$2$getFriends$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<DataSource> $dataSources;
    public final /* synthetic */ List<String> $filterUserIds;
    public final /* synthetic */ List<IMUser> $users;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryDataLoader$loadData$2$getFriends$1(List<? extends DataSource> list, List<IMUser> list2, List<String> list3, Continuation<? super StoryDataLoader$loadData$2$getFriends$1> continuation) {
        super(2, continuation);
        this.$dataSources = list;
        this.$users = list2;
        this.$filterUserIds = list3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoryDataLoader$loadData$2$getFriends$1(this.$dataSources, this.$users, this.$filterUserIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0072 -> B:6:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r6 = 1
            if (r0 == 0) goto L44
            if (r0 != r6) goto L75
            java.lang.Object r9 = r10.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r8 = r10.L$2
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r5 = r10.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r10.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.throwOnFailure(r11)
        L1e:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r11.iterator()
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r5, r0)
            if (r0 != 0) goto L29
            r3.add(r1)
            goto L29
        L44:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List<com.ss.android.ugc.aweme.privacy.model.DataSource> r0 = r10.$dataSources
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r4 = r10.$users
            java.util.List<java.lang.String> r5 = r10.$filterUserIds
            java.util.Iterator r8 = r0.iterator()
            goto L55
        L52:
            r9.addAll(r3)
        L55:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r8.next()
            com.ss.android.ugc.aweme.privacy.model.DataSource r0 = (com.ss.android.ugc.aweme.privacy.model.DataSource) r0
            r10.L$0 = r4
            r10.L$1 = r5
            r10.L$2 = r8
            r10.L$3 = r4
            r10.label = r6
            java.lang.Object r11 = r0.loadData(r10)
            if (r11 != r7) goto L72
            return r7
        L72:
            r9 = r4
            r4 = r9
            goto L1e
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$loadData$2$getFriends$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
