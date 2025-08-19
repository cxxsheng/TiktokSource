package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DowngradeTriggerServiceImpl implements ITriggerService {
    public static volatile DowngradeTriggerServiceImpl LIZ;

    public static DowngradeTriggerServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (DowngradeTriggerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeTriggerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final void init() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final void onDeviceRegister() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final Observable<Integer> LIZ() {
        Observable<Integer> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023W
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Integer> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final Observable<Boolean> LIZIZ() {
        Observable<Boolean> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023Z
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final Observable<Boolean> LIZLLL() {
        Observable<Boolean> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023X
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.trigger.ITriggerService
    public final Observable<Boolean> LJ() {
        Observable<Boolean> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023Y
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static ITriggerService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITriggerService.class, false);
        if (serviceFromMap != null) {
            return (ITriggerService) serviceFromMap;
        }
        return LJII();
    }
}
