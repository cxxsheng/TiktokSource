package com.ss.android.ugc.aweme.lite.dylite_assistant.exp;

import X.C1003540c73;
import X.C1136690fZo;
import X.C964640b6J;
import com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService;
import com.ss.android.ugc.aweme.dylite_assistant.net.DyliteAssistantNetHelper;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DyliteDataAssistantService implements IDataAssistantService {
    public static final C1003540c73 Companion = new Object() { // from class: X.0c73
    };
    public final Lazy behaviorSubject$delegate;
    public final Lazy netHelper$delegate;

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public boolean containsTriggerGuideType(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public void notifyResponse(C1136690fZo c1136690fZo) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public void notifyShowGuideConf(CoinPendantConf coinPendantConf) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public void updateTriggerGuideTypes(List<String> list) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public BehaviorSubject<C964640b6J> getCurrentLuckyBagGuideBehavior() {
        return getBehaviorSubject();
    }

    private final BehaviorSubject<C964640b6J> getBehaviorSubject() {
        Object value = this.behaviorSubject$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BehaviorSubject) value;
    }

    private final DyliteAssistantNetHelper getNetHelper() {
        return (DyliteAssistantNetHelper) this.netHelper$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public C964640b6J getCurrentLuckyBagGuideTime() {
        return getBehaviorSubject().getValue();
    }

    public DyliteDataAssistantService() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.behaviorSubject$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(739));
        this.netHelper$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(740));
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public void notifyLuckyBagGuideTime(C964640b6J c964640b6J) {
        if (c964640b6J != null) {
            getBehaviorSubject().onNext(c964640b6J);
        }
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public Disposable doRequest(Function1<? super C1136690fZo, Unit> onSuccess, Function1<? super String, Unit> onFailed, String str) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        return getNetHelper().LIZ(onSuccess, onFailed, str);
    }
}
