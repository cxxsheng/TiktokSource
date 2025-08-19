package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C2185491AYm;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS126S1200000_46;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketFollowViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(296));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(458));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(459));

    public final void Yk1(String secUid, Function1 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        ALambdaS126S1200000_46 aLambdaS126S1200000_46 = new ALambdaS126S1200000_46(this, (RedPacketFollowViewModel) secUid, (String) onSuccess, (Function1<? super C2185491AYm, Unit>) 4);
        ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23(this, (RedPacketFollowViewModel) onError, (Function1<? super Throwable, Unit>) 50);
        companion.getClass();
        Single.fromObservable(RedPacketApi.Companion.LIZ().commitFollowUser(secUid, 1, 191, 27, 0, 300102)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS126S1200000_46, 68), new AConsumerS133S0100000_46((Function1) aLambdaS496S0200000_23, 68));
    }
}
