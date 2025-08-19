package com.ss.android.ugc.aweme.rips;

import X.C1725830uu2;
import X.C1725840uu3;
import X.C1737900vDV;
import X.InterfaceC1713350uZu;
import X.InterfaceC1725850uu4;
import X.InterfaceC1738350vEE;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BasicRipsLogic<State extends State> implements InterfaceC1738350vEE {
    public final InjectionAware injectionAware;
    public final LifecycleOwner owner;
    public MutableLiveData<State> state;
    public boolean stateHasInit;

    public void doLogicAfterFirstFrame() {
    }

    public boolean needFirstFrameOpt() {
        return false;
    }

    public void observerDataAfterBootFinish() {
    }

    @Override // X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public InjectionAware getInjectionAware() {
        return this.injectionAware;
    }

    public final LifecycleOwner getOwner() {
        return this.owner;
    }

    public final LiveData<State> getInitState$rips_release() {
        MutableLiveData<State> mutableLiveData = this.state;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        return mutableLiveData;
    }

    public final State getState() {
        MutableLiveData<State> mutableLiveData = this.state;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        return mutableLiveData.getValue();
    }

    public void onBootFinished() {
        if (needFirstFrameOpt()) {
            doLogicAfterFirstFrame();
            observerDataAfterBootFinish();
        }
    }

    @Override // X.InterfaceC1738350vEE
    public void onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicRipsLogic onCreate ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onCreateOpt() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onCreateOpt: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicRipsLogic onDestroy ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicRipsLogic onPause ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicRipsLogic onResume ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicRipsLogic onStop ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public BasicRipsLogic(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.injectionAware = injectionAware;
        this.owner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
    }

    public final void createStateUseReflect$rips_release(InterfaceC1725850uu4<? extends State> stateProvider) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        if (!this.stateHasInit) {
            this.state = new MutableLiveData<>(stateProvider.provide());
            this.stateHasInit = true;
        }
    }

    public final MutableLiveData<State> initState$rips_release(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.stateHasInit) {
            this.state = new MutableLiveData<>(state);
            this.stateHasInit = true;
        }
        MutableLiveData<State> mutableLiveData = this.state;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        return mutableLiveData;
    }

    public final InterfaceC1713350uZu<State> postState(Function1<? super State, ? extends State> block) {
        State stateInvoke;
        Intrinsics.checkNotNullParameter(block, "block");
        MutableLiveData<State> mutableLiveData = this.state;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        State value = mutableLiveData.getValue();
        if (value != null) {
            stateInvoke = block.invoke(value);
        } else {
            stateInvoke = null;
        }
        MutableLiveData<State> mutableLiveData2 = this.state;
        if (mutableLiveData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        mutableLiveData2.postValue(stateInvoke);
        return new C1725840uu3(value, stateInvoke);
    }

    public final InterfaceC1713350uZu<State> setState(Function1<? super State, ? extends State> block) {
        State stateInvoke;
        Intrinsics.checkNotNullParameter(block, "block");
        MutableLiveData<State> mutableLiveData = this.state;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        State value = mutableLiveData.getValue();
        if (value != null) {
            stateInvoke = block.invoke(value);
        } else {
            stateInvoke = null;
        }
        MutableLiveData<State> mutableLiveData2 = this.state;
        if (mutableLiveData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        mutableLiveData2.setValue(stateInvoke);
        return new C1725830uu2(value, stateInvoke);
    }
}
