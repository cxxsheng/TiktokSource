package com.ss.android.ugc.aweme.closefriends.homepage;

import X.C039G;
import X.C0O4K;
import X.C372201Px;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes12.dex */
public final class ProfileMomentStateComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(198));

    static {
        ArrayList arrayList = new ArrayList(3);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(103, 0, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "ProfileMomentStateComponent";
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C372201Px.LIZ("profile_moment_state_component", new ALambdaS864S0100000_33(this, 177));
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        if (i == 102) {
            this.a.clear();
            return;
        }
        if (i == 103) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
        }
    }
}
