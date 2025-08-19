package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C1748520vUd;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupSilentMemberListFragment$adapter$2$3 extends FunctionReferenceImpl implements Function1<IMMember, Unit> {
    public GroupSilentMemberListFragment$adapter$2$3(Object obj) {
        super(1, obj, GroupSilentMemberListFragment.class, "enterPersonalDetail", "enterPersonalDetail(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
        invoke2(iMMember);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IMMember p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Context context = ((Fragment) this.receiver).getContext();
        if (context != null) {
            IMUser imUser = p0.getImUser();
            Intrinsics.checkNotNull(imUser);
            C1748520vUd.LIZJ(context, imUser, p0.getConversationId(), "AvatarViewHolder-initEvents", null);
        }
    }
}
