package com.ss.android.ugc.aweme.homepage.notice.component;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class MAPullNewsCountComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a = true;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 100, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPullNewsCountComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (!this.a) {
                Worker.postWorker(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.notice.component.MAPullNewsCountComponent$pullNewsCount$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2;
                        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.homepage.notice.component.MAPullNewsCountComponent$pullNewsCount$1.1
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 0;
                            }
                        };
                        int i3 = 1;
                        if (this.a.a) {
                            i2 = 1;
                        } else {
                            i2 = 5;
                        }
                        Lazy lazy = NoticeManager.LIZ;
                        NoticeManager.LIZJ().pullUnReadNotifyCount(bDNetworkTagContextProviderAdapter, false, i2);
                        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter2 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.homepage.notice.component.MAPullNewsCountComponent$pullNewsCount$1.2
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 0;
                            }
                        };
                        if (!this.a.a) {
                            i3 = 5;
                        }
                        NoticeManager.LJIIIZ(bDNetworkTagContextProviderAdapter2, false, i3);
                    }
                });
            }
            this.a = false;
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(933);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZLLL(aFLambdaS325S0000000_27, true);
        }
    }
}
