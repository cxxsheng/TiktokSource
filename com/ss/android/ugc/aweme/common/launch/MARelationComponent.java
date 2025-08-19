package com.ss.android.ugc.aweme.common.launch;

import X.C039G;
import X.C0O4K;
import Y.ACallableS434S0100000_48;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.common.lego.RelationMainPageLegoTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.pineapple.RPBtnSettings;
import com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS854S0100000_23;

/* loaded from: classes19.dex */
public final class MARelationComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MARelationComponent";
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new RelationMainPageLegoTask(new WeakReference(getActivity())));
                transaction.commit();
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            RelationRPServiceImpl relationRPServiceImpl = RelationRPServiceImpl.LIZ;
            if (RPBtnSettings.LIZ().isEnable()) {
                Task.callInBackground(new ACallableS434S0100000_48(this, 1));
                TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
                ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 299);
                tetrisExecutor.getClass();
                TetrisExecutor.LIZJ("relation_component", aLambdaS854S0100000_23, false);
            }
            TetrisExecutor tetrisExecutor2 = TetrisExecutor.LIZ;
            ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 126);
            tetrisExecutor2.getClass();
            TetrisExecutor.LIZJ("relation_component", aLambdaS839S0100000_8, false);
        }
    }
}
