package com.ss.android.ugc.aweme.goldbooster.taskpage.core_event;

import X.C1147980fs1;
import X.C296760BdP;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IncentiveCoreEventServiceImpl implements IIncentiveCoreEventService {
    public static final C1147980fs1 Companion = new Object() { // from class: X.0fs1
    };
    public static final Lazy<BehaviorSubject<C296760BdP>> incentiveEventSubject$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(311));
    public static final Lazy<BehaviorSubject<String>> behaviorSubject$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(310));

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public BehaviorSubject<String> observeBehaviorChange() {
        Companion.getClass();
        return behaviorSubject$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public BehaviorSubject<C296760BdP> observeEventChange() {
        Companion.getClass();
        return incentiveEventSubject$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public void notifyBehaviorChange(String behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Companion.getClass();
        behaviorSubject$delegate.getValue().onNext(behavior);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public void notifyEventChange(C296760BdP model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Companion.getClass();
        incentiveEventSubject$delegate.getValue().onNext(model);
    }
}
