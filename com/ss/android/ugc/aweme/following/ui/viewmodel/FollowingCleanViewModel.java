package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.AbstractC19467110zC;
import X.C0G0B;
import X.C100D;
import X.C113T;
import X.C412220FzF;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.repository.FollowingCleanApi;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class FollowingCleanViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public Disposable a;
    public C113T b = new C113T(true, 0, 0, 0);
    public final NextLiveData<AbstractC19467110zC> c = new NextLiveData<>();
    public final C100D d = new C100D(0);

    public final void Yk1() {
        super.onCleared();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Zk1() {
        FollowingCleanApi.LIZ.getClass();
        FollowingCleanApi followingCleanApiLIZ = C412220FzF.LIZ();
        C113T c113t = this.b;
        this.a = C0G0B.LIZ(followingCleanApiLIZ.fetchFollowingCleanList(c113t.LIZIZ, 20, 1, c113t.LIZJ, c113t.LIZLLL)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 438), 83), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 439), 83), new Action() { // from class: X.113V
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 440), 83));
    }

    public final void refresh() {
        FollowingCleanApi.LIZ.getClass();
        this.a = C0G0B.LIZ(C412220FzF.LIZ().fetchFollowingCleanList(0, 20, 1, 0, 0)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 441), 83), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 442), 83), new Action() { // from class: X.113W
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 443), 83));
    }
}
