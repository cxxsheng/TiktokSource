package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import android.content.Context;
import com.bd.im.model.share.MobParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GroupTokenShareChannel extends GroupInviteChannel {
    public final GroupSharePackage e;

    @Override // com.ss.android.ugc.aweme.share.improve.channel.GroupInviteChannel, com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        IMProxy.get().getShareService().LJJIIJZLJL(this.e, null, "share_password");
        super.LJI(context, content);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTokenShareChannel(GroupSharePackage sharePackage, DouYinGroupPswChannelV2 channel, String conversationId, int i, MobParams mobParams) {
        super(channel, conversationId, i, mobParams);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.e = sharePackage;
    }
}
