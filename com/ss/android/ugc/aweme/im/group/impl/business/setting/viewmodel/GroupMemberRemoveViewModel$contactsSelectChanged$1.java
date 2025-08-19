package com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$contactsSelectChanged$1", f = "GroupMemberRemoveViewModel.kt", i = {}, l = {61, 65, 70, 72, 74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupMemberRemoveViewModel$contactsSelectChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $contacts;
    public int label;
    public final /* synthetic */ GroupMemberRemoveViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupMemberRemoveViewModel$contactsSelectChanged$1(GroupMemberRemoveViewModel groupMemberRemoveViewModel, List<? extends IMContact> list, Continuation<? super GroupMemberRemoveViewModel$contactsSelectChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = groupMemberRemoveViewModel;
        this.$contacts = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberRemoveViewModel$contactsSelectChanged$1(this.this$0, this.$contacts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r4 = 5
            r5 = 4
            r2 = 3
            r9 = 2
            r8 = 1
            if (r0 == 0) goto L1d
            if (r0 == r8) goto L67
            if (r0 == r9) goto L67
            if (r0 == r2) goto L94
            if (r0 == r5) goto L94
            if (r0 != r4) goto Lb3
            kotlin.ResultKt.throwOnFailure(r11)
        L1a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel r0 = r10.this$0
            java.util.LinkedHashMap<java.lang.String, com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r0.c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel r0 = r10.this$0
            kotlinx.coroutines.flow.MutableStateFlow<X.0EgZ> r7 = r0.d
            X.0EgZ r6 = new X.0EgZ
            r0 = 2131837400(0x7f1141d8, float:1.9307994E38)
            java.lang.String r1 = X.C0FEA.LIZ(r0)
            r0 = 0
            r6.<init>(r1, r0)
            r10.label = r8
            java.lang.Object r0 = r7.emit(r6, r10)
            if (r0 != r3) goto L6a
            return r3
        L44:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel r0 = r10.this$0
            kotlinx.coroutines.flow.MutableStateFlow<X.0EgZ> r7 = r0.d
            X.0EgZ r6 = new X.0EgZ
            java.util.LinkedHashMap<java.lang.String, com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r0.c
            int r0 = r0.size()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r0 = 2131837401(0x7f1141d9, float:1.9307996E38)
            java.lang.String r0 = X.C0FEA.LIZIZ(r0, r1)
            r6.<init>(r0, r8)
            r10.label = r9
            java.lang.Object r0 = r7.emit(r6, r10)
            if (r0 != r3) goto L6a
            return r3
        L67:
            kotlin.ResultKt.throwOnFailure(r11)
        L6a:
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r10.$contacts
            int r0 = r0.size()
            if (r0 != r8) goto L85
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel r0 = r10.this$0
            kotlinx.coroutines.flow.MutableSharedFlow<com.ss.android.ugc.aweme.im.service.model.IMContact> r1 = r0.e
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r10.$contacts
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            r10.label = r2
            java.lang.Object r0 = r1.emit(r0, r10)
            if (r0 != r3) goto L97
            return r3
        L85:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel r0 = r10.this$0
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r1 = r0.f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r10.label = r5
            java.lang.Object r0 = r1.emit(r0, r10)
            if (r0 != r3) goto L97
            return r3
        L94:
            kotlin.ResultKt.throwOnFailure(r11)
        L97:
            com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel r0 = r10.this$0
            kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r2 = r0.g
            java.util.LinkedHashMap<java.lang.String, com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r0.c
            java.util.Collection r1 = r0.values()
            java.lang.String r0 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r1)
            r10.label = r4
            java.lang.Object r0 = r2.emit(r0, r10)
            if (r0 != r3) goto L1a
            return r3
        Lb3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel$contactsSelectChanged$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
