package com.ss.android.ugc.aweme.share.channel;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InnerImQrChannel extends IntentChannel {
    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return "";
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f08342b;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel, com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "chat_merge";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "私信朋友";
    }
}
