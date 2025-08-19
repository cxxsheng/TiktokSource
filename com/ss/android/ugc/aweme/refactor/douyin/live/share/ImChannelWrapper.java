package com.ss.android.ugc.aweme.refactor.douyin.live.share;

import X.AbstractC20673315oG;
import X.C953190anq;
import android.content.Context;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImChannelWrapper extends ForwardChannel {
    public final LiveWebShareParams b;

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(this.b.LJJIJIL(), "live_fission_coupon")) {
            C953190anq.LIZ(this.b);
        }
        return this.a.LJI(context, content);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImChannelWrapper(LiveWebShareParams params, WebSharePackage sharePackage, ForwardChannel channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = params;
    }
}
