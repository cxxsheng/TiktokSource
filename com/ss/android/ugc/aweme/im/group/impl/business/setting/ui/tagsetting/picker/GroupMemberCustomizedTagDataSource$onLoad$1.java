package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagDataSource", f = "GroupMemberCustomizedTagDataSource.kt", i = {}, l = {20}, m = "onLoad-IoAF18A", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupMemberCustomizedTagDataSource$onLoad$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GroupMemberCustomizedTagDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberCustomizedTagDataSource$onLoad$1(GroupMemberCustomizedTagDataSource groupMemberCustomizedTagDataSource, Continuation<? super GroupMemberCustomizedTagDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = groupMemberCustomizedTagDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJI = this.this$0.LJI(this);
        return objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJI : Result.m1865boximpl(objLJI);
    }
}
