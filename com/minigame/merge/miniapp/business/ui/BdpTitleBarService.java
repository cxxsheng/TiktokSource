package com.minigame.merge.miniapp.business.ui;

import X.C0J5S;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpTitleBarService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public C0J5S a;
    public final List<StateObserver> b;
    public AbsBdpTitleBar c;

    public final AbsBdpTitleBar getAbsGameTitleBar() {
        return this.c;
    }

    public final C0J5S getState() {
        return this.a;
    }

    public final AbsBdpTitleBar getTopTitleBar() {
        return this.c;
    }

    public final class StateObserver implements ByteXGenericLifecycleObserver {
        public final LifecycleOwner a;
        public final Function1<C0J5S, Unit> b;
        public final /* synthetic */ BdpTitleBarService c;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_CREATE) {
                onCreate();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        public final void onCreate() {
            this.c.dispatchDataChange(this);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            this.a.getLifecycle().removeObserver(this);
        }

        public StateObserver(BdpTitleBarService bdpTitleBarService, LifecycleOwner owner, Function1<? super C0J5S, Unit> onDataChange) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(onDataChange, "onDataChange");
            this.c = bdpTitleBarService;
            this.a = owner;
            this.b = new ALambdaS484S0200000_11(this, (StateObserver) onDataChange, (Function1<? super C0J5S, Unit>) 12);
            owner.getLifecycle().addObserver(this);
            bdpTitleBarService.dispatchDataChange(this);
        }
    }

    public final void setAbsGameTitleBar(AbsBdpTitleBar absBdpTitleBar) {
        this.c = absBdpTitleBar;
    }

    public static final class Companion {
        public static Function1 LIZ(AbsBdpTitleBar titleBar) {
            Intrinsics.checkNotNullParameter(titleBar, "titleBar");
            return new ALambdaS895S0100000_11(titleBar, 65);
        }
    }

    public final void setState(C0J5S value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
        dispatchDataChange(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpTitleBarService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new C0J5S(0);
        this.b = new ArrayList();
    }

    public final void dispatchDataChange(StateObserver stateObserver) {
        if (stateObserver == null) {
            Iterator<StateObserver> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().b.invoke(this.a);
            }
            return;
        }
        stateObserver.b.invoke(this.a);
    }

    public final void observeState(LifecycleOwner lifecycleOwner, Function1<? super C0J5S, Unit> onDataChange) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onDataChange, "onDataChange");
        ((ArrayList) this.b).add(new StateObserver(this, lifecycleOwner, onDataChange));
    }
}
