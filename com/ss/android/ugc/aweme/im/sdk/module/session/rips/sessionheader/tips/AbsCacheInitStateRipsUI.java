package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1750190vXK;
import X.C859403Hh;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsCacheInitStateRipsUI<Logic extends BasicRipsLogic<State>, State extends State> extends RipsUI<Logic, State> {
    public abstract State noCacheInitialState();

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public State initialState() {
        State stateProvideInitialState = provideInitialState();
        if (stateProvideInitialState == null) {
            return (State) noCacheInitialState();
        }
        return stateProvideInitialState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsLiveDataDslKt.LIZ(getUiState()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C859403Hh(AFLambdaS392S0000000_34.get$arr$(252)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public State provideInitialState() {
        Class<?> clazz = noCacheInitialState().getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (State) iMKevaConfigLIZ.readByParcel(name, clazz, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCacheInitStateRipsUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
    }
}
