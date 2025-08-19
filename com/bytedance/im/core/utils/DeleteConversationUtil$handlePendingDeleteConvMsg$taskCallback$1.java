package com.bytedance.im.core.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes37.dex */
public final /* synthetic */ class DeleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DeleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1(Object obj) {
        super(1, obj, DeleteConversationUtil.class, "afterHandlePendingDelete", "afterHandlePendingDelete(Z)V", 0);
    }

    public final void invoke(boolean z) {
        DeleteConversationUtil deleteConversationUtil = (DeleteConversationUtil) this.receiver;
        if (z) {
            deleteConversationUtil.r3();
        } else {
            deleteConversationUtil.getClass();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
