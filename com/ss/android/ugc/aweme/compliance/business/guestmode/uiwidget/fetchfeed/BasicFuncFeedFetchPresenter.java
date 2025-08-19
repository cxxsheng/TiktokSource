package com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.fetchfeed;

import X.C0M5A;
import X.C1675600tb1;
import Y.AConsumerS100S0100000_13;
import Y.AOSubscribeS764S0100000_13;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BasicFuncFeedFetchPresenter {
    public boolean LIZ;
    public final List<C0M5A> LIZIZ;
    public final Lazy LIZJ;

    public final void LIZIZ() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        Observable.create(new AOSubscribeS764S0100000_13(this, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 109), 22), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 110), 22));
    }

    public final void LIZJ() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        Observable.create(new AOSubscribeS764S0100000_13(this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 111), 22), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 112), 22));
    }

    public BasicFuncFeedFetchPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = new ArrayList();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(505));
    }

    public static void LIZ(List list) {
        Iterator it;
        if (list == null || (it = list.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LJ(aweme)) {
                it.remove();
            }
        }
    }
}
