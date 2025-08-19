package com.ss.android.ugc.aweme.following.group.viewModel;

import X.AbstractC851310XLa;
import X.C0G0B;
import X.C0XLE;
import X.C1489270okU;
import X.C851050XKa;
import Y.AConsumerS107S0100000_20;
import androidx.lifecycle.ViewModel;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;

/* loaded from: classes14.dex */
public final class FollowingGroupDetailViewModel extends ViewModel {
    public Disposable b;
    public Long h;
    public final C851050XKa a = new C851050XKa(0);
    public final C0XLE c = new C0XLE();
    public final NextLiveData<AbstractC851310XLa> d = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> e = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> f = new NextLiveData<>();
    public List<? extends Object> g = new ArrayList();
    public final NextLiveData<AbstractC851310XLa> i = new NextLiveData<>();

    public final void Yk1() {
        Disposable disposableSubscribe;
        Long l = this.h;
        if (l != null) {
            long jLongValue = l.longValue();
            FollowingGroupApi.LIZ.getClass();
            disposableSubscribe = C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupUserList(jLongValue, this.c.LIZIZ, 20)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 188), 30), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 189), 30), new Action() { // from class: X.0XLG
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, BuildConfig.VERSION_CODE), 30));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }

    public final void Zk1(Long l) {
        Disposable disposableSubscribe;
        if (l != null) {
            long jLongValue = l.longValue();
            FollowingGroupApi.LIZ.getClass();
            disposableSubscribe = C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupUserList(jLongValue, 0L, 20)).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 191), 30), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 192), 30), new Action() { // from class: X.0XLH
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 193), 30));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }
}
