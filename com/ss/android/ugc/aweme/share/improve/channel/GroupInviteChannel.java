package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import android.content.Context;
import com.bd.im.model.share.MobParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class GroupInviteChannel extends ForwardChannel {
    public final String b;
    public final int c;
    public final MobParams d;

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public boolean LJI(Context context, AbstractC20673315oG content) {
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        IMProxy.get().getGroupService().LJJJJJ(this.c, context, this.d, this.b);
        int i = this.c;
        String str2 = "";
        if (i != 1) {
            if (i != 3) {
                str = "";
            } else {
                str = "qq";
            }
        } else {
            str = "weixin";
        }
        IExternalGroupService groupService = IMProxy.get().getGroupService();
        String str3 = this.b;
        String enterFrom = this.d.getEnterFrom();
        if (enterFrom != null) {
            str2 = enterFrom;
        }
        groupService.LJIIZILJ(str3, str2, str);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInviteChannel(DouYinGroupPswChannelV2 channel, String conversationId, int i, MobParams mobParams) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.b = conversationId;
        this.c = i;
        this.d = mobParams;
    }
}
