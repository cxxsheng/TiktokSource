package com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt;

import X.C039G;
import X.C0O4K;
import X.C793030Ux0;
import X.InterfaceC19956812vz;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageLeavePredictComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class TaskPageLeavePredictComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(642));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(159));
    public final C793030Ux0 c = new InterfaceC19956812vz() { // from class: X.0Ux0
        @Override // X.InterfaceC19956812vz
        public final void LJIIZILJ(SmartOutputData smartOutputData) {
            if (smartOutputData != null && smartOutputData.success()) {
                String label = smartOutputData.getLabel();
                if (Intrinsics.areEqual(label, "0")) {
                    TaskPageLeavePredictComponent taskPageLeavePredictComponent = this.a;
                    BuildersKt__Builders_commonKt.async$default((CoroutineScope) taskPageLeavePredictComponent.b.getValue(), null, null, new TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1(taskPageLeavePredictComponent, null), 3, null);
                    ALog.e("TaskPageLeaveOptComponent", "will not come back task page, tryRemoveMoneyGrowthFragment");
                    return;
                } else {
                    if (!Intrinsics.areEqual(label, ProfileManager.VERSION)) {
                        return;
                    }
                    ALog.e("TaskPageLeaveOptComponent", "will come back task page");
                    return;
                }
            }
            ALog.e("TaskPageLeaveOptComponent", "predict fail, data is not success");
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "TaskPageLeavePredictComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        SmartService service;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            SmartService service2 = SmartServiceManager.Companion.instance().getService("smart_user_activity_incentive_service");
            if (service2 != null) {
                service2.LIZIZ(this.c);
                return;
            }
            return;
        }
        if (i == 102 && (service = SmartServiceManager.Companion.instance().getService("smart_user_activity_incentive_service")) != null) {
            service.LJIIJ(this.c);
        }
    }
}
