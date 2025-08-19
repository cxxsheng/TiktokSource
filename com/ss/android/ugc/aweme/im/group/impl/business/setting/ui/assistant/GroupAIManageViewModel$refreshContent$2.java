package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$refreshContent$2", f = "GroupAIManageViewModel.kt", i = {0, 0, 1}, l = {134, 138}, m = "invokeSuspend", n = {"loadList", "loadAIDoubleTask", "loadList"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes54.dex */
public final class GroupAIManageViewModel$refreshContent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ boolean $summarySwitch;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ GroupAIManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIManageViewModel$refreshContent$2(GroupAIManageViewModel groupAIManageViewModel, boolean z, boolean z2, Continuation<? super GroupAIManageViewModel$refreshContent$2> continuation) {
        super(2, continuation);
        this.this$0 = groupAIManageViewModel;
        this.$enabled = z;
        this.$summarySwitch = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupAIManageViewModel$refreshContent$2 groupAIManageViewModel$refreshContent$2 = new GroupAIManageViewModel$refreshContent$2(this.this$0, this.$enabled, this.$summarySwitch, continuation);
        groupAIManageViewModel$refreshContent$2.L$0 = obj;
        return groupAIManageViewModel$refreshContent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$refreshContent$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
