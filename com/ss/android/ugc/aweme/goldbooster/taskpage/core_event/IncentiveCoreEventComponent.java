package com.ss.android.ugc.aweme.goldbooster.taskpage.core_event;

import X.C039G;
import X.C0O4K;
import X.C296760BdP;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IncentiveCoreEventComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(228));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(131));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(639));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(638));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(335));

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "IncentiveCoreEventComponent";
    }

    public final ConcurrentHashMap<String, Stack<String>> LLFZ() {
        return (ConcurrentHashMap) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Disposable disposableSubscribe3 = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 480), 146));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            ((CopyOnWriteArrayList) this.a.getValue()).add(disposableSubscribe3);
            Disposable disposableSubscribe4 = ((IGoldBoosterService) this.c.getValue()).luckyCatVisibleChange().subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(354), 146));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
            ((CopyOnWriteArrayList) this.a.getValue()).add(disposableSubscribe4);
            BehaviorSubject<C296760BdP> behaviorSubjectObserveEventChange = ((IIncentiveCoreEventService) this.b.getValue()).observeEventChange();
            if (behaviorSubjectObserveEventChange != null && (disposableSubscribe2 = behaviorSubjectObserveEventChange.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 478), 146))) != null) {
                ((CopyOnWriteArrayList) this.a.getValue()).add(disposableSubscribe2);
            }
            BehaviorSubject<String> behaviorSubjectObserveBehaviorChange = ((IIncentiveCoreEventService) this.b.getValue()).observeBehaviorChange();
            if (behaviorSubjectObserveBehaviorChange != null && (disposableSubscribe = behaviorSubjectObserveBehaviorChange.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 479), 146))) != null) {
                ((CopyOnWriteArrayList) this.a.getValue()).add(disposableSubscribe);
                return;
            }
            return;
        }
        if (i == 102) {
            Iterator it = ((CopyOnWriteArrayList) this.a.getValue()).iterator();
            while (it.hasNext()) {
                Disposable disposable = (Disposable) it.next();
                if (!disposable.isDisposed()) {
                    disposable.dispose();
                }
            }
        }
    }
}
