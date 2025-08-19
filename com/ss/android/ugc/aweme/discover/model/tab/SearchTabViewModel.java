package com.ss.android.ugc.aweme.discover.model.tab;

import X.C1175870gb0;
import Y.AObjectS317S0100000_26;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchTabViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final NextLiveData<C1175870gb0> tabInfo = new NextLiveData<>();

    public static final class Companion {
    }

    public final NextLiveData<C1175870gb0> Yk1() {
        return this.tabInfo;
    }

    public static final class SearchObserver implements Observer<C1175870gb0> {
        public Function1<? super C1175870gb0, Unit> listener = AFLambdaS384S0000000_26.get$arr$(24);

        public final void LIZ(AObjectS317S0100000_26 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            if (obj != null) {
                this.listener.invoke(obj);
            }
        }
    }
}
