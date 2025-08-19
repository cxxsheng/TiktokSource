package com.ss.android.ugc.aweme.base.redpacket.viewmodel;

import X.C940110aSk;
import Y.AConsumerS131S0100000_44;
import androidx.lifecycle.ViewModel;
import com.ss.android.agilelogger.ALog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS67S0100100_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketDetailViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(223));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(184));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(222));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(183));
    public volatile boolean e;
    public volatile boolean f;

    public final void Yk1(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (this.e) {
            ALog.i("RedPacketDetailViewModel", "is requesting, return");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e = true;
        C940110aSk.LIZ(token).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS67S0100100_44(this, jCurrentTimeMillis, 0), 18), new AConsumerS131S0100000_44((Function1) new ALambdaS67S0100100_44(jCurrentTimeMillis, this, 1), 18));
    }

    public final void Zk1(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (this.f) {
            ALog.i("RedPacketDetailViewModel", "refresh detail is requesting, return");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f = true;
        C940110aSk.LIZ(token).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS67S0100100_44(this, jCurrentTimeMillis, 2), 18), new AConsumerS131S0100000_44((Function1) new ALambdaS67S0100100_44(this, jCurrentTimeMillis, 3), 18));
    }
}
