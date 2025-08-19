package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import X.C1724400urj;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupMemberSelectViewHolder$tagMethodList$2$2 extends FunctionReferenceImpl implements Function1<IMMember, Boolean> {
    public GroupMemberSelectViewHolder$tagMethodList$2$2(Object obj) {
        super(1, obj, GroupMemberSelectViewHolder.class, "bindSubscribeTag", "bindSubscribeTag(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(IMMember iMMember) {
        GroupMemberSelectViewHolder groupMemberSelectViewHolder = (GroupMemberSelectViewHolder) this.receiver;
        groupMemberSelectViewHolder.getClass();
        return Boolean.valueOf(C1724400urj.LJ(groupMemberSelectViewHolder.D, iMMember));
    }
}
