package com.ss.android.ugc.aweme.refactor.douyin.live.share.channel;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AwemeQrChannel extends IntentChannel {
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830cd;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return "com.ss.android.ugc.aweme";
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830cd;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel, com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "qr_code";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "抖音码";
    }
}
