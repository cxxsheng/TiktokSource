package com.ss.android.ugc.aweme.share.improve.strategy;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GuideShareChannelNew extends ForwardChannel {
    public final Aweme b;
    public final String c;
    public final SharePackage d;

    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(android.content.Context r13, X.AbstractC20673315oG r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.strategy.GuideShareChannelNew.LJI(android.content.Context, X.15oG):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideShareChannelNew(Aweme aweme, IntentChannel channel, SharePackage sharePackage, String enterFrom) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = aweme;
        this.c = enterFrom;
        this.d = sharePackage;
    }
}
