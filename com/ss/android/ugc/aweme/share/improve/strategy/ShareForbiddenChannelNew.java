package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC20673315oG;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareForbiddenChannelNew extends ForwardChannel {
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareForbiddenChannelNew(GrDownloadForbiddenChannel channel, boolean z) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = z;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b) {
            DmtToast.makeNeutralToast(context, "选择好友时不支持转发").show();
            return false;
        }
        return this.a.LJI(context, content);
    }
}
