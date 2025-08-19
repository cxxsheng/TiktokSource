package com.ss.android.ugc.aweme.sharer.ext;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ToutiaoChannel extends IntentChannel {
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830de;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return "com.ss.android.article.news";
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f08337a;
    }

    @Override // X.InterfaceC1094210eTI
    public String key() {
        return "toutiao";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "今日头条";
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f118d10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
