package com.ss.android.ugc.aweme.share.improve;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VsCopyLinkChannel extends CopyLinkChannel {
    @Override // com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830aa;
    }

    @Override // com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannel, X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830aa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VsCopyLinkChannel(SharePackage sharePackage) {
        super(35, sharePackage);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }
}
