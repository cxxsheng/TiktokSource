package com.ss.android.ugc.aweme.sharer.ext;

import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SystemChannel extends IntentChannel {
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f08342c;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f083378;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "more";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel
    public final boolean LIZJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intent intentCreateChooser = Intent.createChooser(intent, "");
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        return super.LIZJ(context, intentCreateChooser);
    }
}
