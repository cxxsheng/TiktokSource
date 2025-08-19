package com.ss.android.ugc.aweme.awemeservice;

import X.C1EIE;
import X.C1EIG;
import X.InterfaceC1121400fB9;
import Y.ACallableS140S0200000_49;
import Y.AObjectS184S0100000_49;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AwemeCollectEventDispatcher implements IAwemeCollectEventDispatcher {
    public static final AwemeCollectEventDispatcher LIZ = new AwemeCollectEventDispatcher();
    public static final QLiveData<C1EIG> LIZIZ = new QLiveData<>();

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher
    public final Function0<Unit> LIZ(InterfaceC1121400fB9 listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        AObjectS184S0100000_49 aObjectS184S0100000_49 = new AObjectS184S0100000_49(listener, 11);
        Task.call(new ACallableS140S0200000_49(lifecycleOwner, aObjectS184S0100000_49, 2), Task.UI_THREAD_EXECUTOR);
        return new ALambdaS880S0100000_49(aObjectS184S0100000_49, (Observer<C1EIG>) 125);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher
    public final Function0<Unit> LIZIZ(final String awemeId, final C1EIE listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Observer observer = new Observer() { // from class: X.1EIF
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C1EIG c1eig = (C1EIG) obj;
                String aid = c1eig.LIZ.getAid();
                if (aid != null && Intrinsics.areEqual(aid, awemeId)) {
                    listener.K(aid, c1eig.LIZIZ);
                }
            }
        };
        Task.call(new ACallableS140S0200000_49(lifecycleOwner, observer, 1), Task.UI_THREAD_EXECUTOR);
        return new ALambdaS880S0100000_49(observer, (Observer<C1EIG>) 124);
    }
}
