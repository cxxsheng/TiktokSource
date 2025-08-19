package com.ss.android.ugc.aweme.share;

import X.AbstractC20673315oG;
import X.C20680015pL;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.CommandWrapperChannel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class CommonCommandChannel extends CommandWrapperChannel {
    public abstract String LJIIIIZZ();

    public abstract String LJIILJJIL();

    public void LJIILL() {
    }

    public void LJIILLIIL() {
    }

    public abstract String LJIIZILJ();

    public abstract int LJIJ();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCommandChannel(IntentChannel channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ext.CommandWrapperChannel
    public void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        new C20680015pL(context).LIZ(LJIIZILJ(), LJIJ(), LJIIIIZZ(), "").doOnSuccess(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, context, 83), 93)).subscribe(new AConsumerS129S0100000_42((Function1) AFLambdaS401S0000000_42.get$arr$(108), 93), new AConsumerS129S0100000_42((Function1) AFLambdaS356S0000000_4.get$arr$(568), 93));
    }
}
