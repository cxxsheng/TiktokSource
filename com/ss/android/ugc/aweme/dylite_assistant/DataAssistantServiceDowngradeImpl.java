package com.ss.android.ugc.aweme.dylite_assistant;

import X.C1136690fZo;
import X.C964640b6J;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DataAssistantServiceDowngradeImpl implements IDataAssistantService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(446));

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final boolean containsTriggerGuideType(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final C964640b6J getCurrentLuckyBagGuideTime() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyLuckyBagGuideTime(C964640b6J c964640b6J) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyResponse(C1136690fZo c1136690fZo) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyShowGuideConf(CoinPendantConf coinPendantConf) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void updateTriggerGuideTypes(List<String> list) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final BehaviorSubject<C964640b6J> getCurrentLuckyBagGuideBehavior() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BehaviorSubject) value;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final Disposable doRequest(Function1<? super C1136690fZo, Unit> onSuccess, Function1<? super String, Unit> onFailed, String str) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        onFailed.invoke("not impl");
        return null;
    }
}
