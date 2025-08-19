package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupMemberSelectViewHolder$tagMethodList$2$4 extends FunctionReferenceImpl implements Function1<IMMember, Boolean> {
    public GroupMemberSelectViewHolder$tagMethodList$2$4(Object obj) {
        super(1, obj, GroupMemberSelectViewHolder.class, "bindActiveStatusTagIfNot", "bindActiveStatusTagIfNot(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(IMMember iMMember) {
        return Boolean.valueOf(((GroupMemberSelectViewHolder) this.receiver).o2(iMMember));
    }
}
