package com.ss.android.ugc.aweme.sharer.ext;

import X.AbstractC20673315oG;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class CommandWrapperChannel extends ForwardChannel {
    public abstract void LJ(Context context, AbstractC20673315oG abstractC20673315oG);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandWrapperChannel(InterfaceC1094210eTI channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        LJ(context, content);
        return true;
    }
}
