package com.ss.android.ugc.aweme.share.fe.method;

import X.AbstractC20673315oG;
import X.CallableC1629380sOT;
import X.InterfaceC1094210eTI;
import Y.ACallableS429S0100000_42;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AwemeIdShareChannel extends ForwardChannel {
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeIdShareChannel(String awemeId, InterfaceC1094210eTI channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = awemeId;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        ACallableS429S0100000_42 aCallableS429S0100000_42 = new ACallableS429S0100000_42(this, 20);
        ObjectHelper.requireNonNull(aCallableS429S0100000_42, "callable is null");
        new CallableC1629380sOT(aCallableS429S0100000_42).LJIIIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS265S0300000_42(context, this, content, 12), 94));
        return true;
    }
}
