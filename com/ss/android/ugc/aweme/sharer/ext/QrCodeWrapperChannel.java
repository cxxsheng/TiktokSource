package com.ss.android.ugc.aweme.sharer.ext;

import X.AbstractC20673315oG;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class QrCodeWrapperChannel extends ForwardChannel {
    public abstract void LJ(Context context, AbstractC20673315oG abstractC20673315oG);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeWrapperChannel(InterfaceC1094210eTI channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        LJ(context, content);
        return true;
    }
}
