package com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event;

import X.C296760BdP;
import io.reactivex.subjects.BehaviorSubject;

/* loaded from: classes6.dex */
public interface IIncentiveCoreEventService {
    void notifyBehaviorChange(String str);

    void notifyEventChange(C296760BdP c296760BdP);

    BehaviorSubject<String> observeBehaviorChange();

    BehaviorSubject<C296760BdP> observeEventChange();
}
