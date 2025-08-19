package com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MiniAppCopyLinkChannel extends CopyLinkChannel {
    @Override // com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannel, X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f084780;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCopyLinkChannel(SharePackage sharePackage) {
        super(34, sharePackage);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }
}
