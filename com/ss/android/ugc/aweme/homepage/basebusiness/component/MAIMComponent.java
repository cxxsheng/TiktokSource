package com.ss.android.ugc.aweme.homepage.basebusiness.component;

import X.C039G;
import X.C0O4K;
import X.C372201Px;
import X.InterfaceC21634319es;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MAIMComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(4);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_ACTIVITY_RESULT, false, "onActivityResult"));
        arrayList.add(new C0O4K(103, 0, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAIMComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJJIIZ(getActivity(), intent);
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C372201Px.LIZ("maim_component_real_run", AFLambdaS321S0000000_23.get$arr$(575));
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        if (i == 102) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            return;
        }
        if (i == 103) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            return;
        }
        if (i == 104) {
            IMProxy.get().getSessionListService().LIZ();
        }
    }
}
