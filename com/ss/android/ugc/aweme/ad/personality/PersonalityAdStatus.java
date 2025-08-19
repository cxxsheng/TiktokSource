package com.ss.android.ugc.aweme.ad.personality;

import X.C1792730wdw;
import Y.AConsumerS122S0100000_35;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

/* loaded from: classes30.dex */
public final class PersonalityAdStatus implements IPersonalityAdStatus {
    public static volatile PersonalityAdStatus LIZ;

    public static PersonalityAdStatus LIZJ() {
        if (LIZ == null) {
            synchronized (PersonalityAdStatus.class) {
                if (LIZ == null) {
                    LIZ = new PersonalityAdStatus();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.personality.IPersonalityAdStatus
    public final Boolean LIZ() {
        BehaviorSubject<Boolean> behaviorSubject = C1792730wdw.LIZ;
        return C1792730wdw.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.personality.IPersonalityAdStatus
    public final BehaviorSubject LIZIZ() {
        BehaviorSubject<Boolean> behaviorSubject = C1792730wdw.LIZ;
        if (!behaviorSubject.hasValue()) {
            C1792730wdw.LIZJ = C1792730wdw.LIZIZ.getAdPersonalitySwitch().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).retry(2L).subscribe(new AConsumerS122S0100000_35((PersonalityAdHelper$updatePersonalityStatusFromServer$1) new Function1<PersonalityAdResponse, Unit>() { // from class: com.ss.android.ugc.aweme.ad.personality.PersonalityAdHelper$updatePersonalityStatusFromServer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PersonalityAdResponse personalityAdResponse) {
                    Boolean adSwitchStatus;
                    PersonalityAdData data = personalityAdResponse.getData();
                    if (data != null && (adSwitchStatus = data.getAdSwitchStatus()) != null) {
                        C1792730wdw.LIZ.onNext(Boolean.valueOf(adSwitchStatus.booleanValue()));
                    }
                    return Unit.INSTANCE;
                }
            }, 34), new AConsumerS122S0100000_35(AFLambdaS383S0000000_25.get$arr$(261), 34));
        }
        return behaviorSubject;
    }
}
