package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392501Xs;
import X.AbstractC392601Xt;
import X.AbstractC435801g1;
import X.C02EQ;
import X.C02ER;
import X.C20041013Mv;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.player.TFEDelayCalculator;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.aweme.player.ab.abs.SuperResolutionStrategyExperimentV2;
import com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayerLaunchOpt {
    public static final CopyOnWriteArrayList<Object> LIZ = new CopyOnWriteArrayList<>();
    public static final BehaviorSubject<Boolean> LIZIZ;
    public static boolean LIZJ;
    public static final Lazy LIZLLL;

    public static Keva LIZJ() {
        return (Keva) LIZLLL.getValue();
    }

    static {
        Boolean bool = Boolean.FALSE;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LIZIZ = behaviorSubjectCreateDefault;
        Intrinsics.checkNotNullExpressionValue(BehaviorSubject.createDefault(bool), "createDefault(...)");
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(740));
    }

    @JvmStatic
    public static final void LIZLLL() {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(LIZ);
        LIZJ = true;
        Task.callInBackground(new C02EQ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt$onSettingUpdate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Iterator<Object> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    CopyOnWriteArrayList<Object> copyOnWriteArrayList2 = PlayerLaunchOpt.LIZ;
                    Intrinsics.checkNotNull(next);
                    PlayerLaunchOpt.LJ(next);
                }
                return Unit.INSTANCE;
            }
        }));
        PlayerAbDynamicOptionKeysExp.LIZ.getClass();
        PlayerAbDynamicOptionKeysExp.LIZJ();
        LaunchABKevaOpt.LIZ.decrementAndGet();
        LaunchABKevaOpt.LIZ();
        TFEDelayCalculator.LIZIZ();
        if (SuperResolutionStrategyExperimentV2.LJ == SuperResolutionStrategyExperimentV2.LIZLLL && SuperResolutionStrategyExperimentV2.LIZ.getValue() == null) {
            SuperResolutionStrategyExperimentV2.LJFF = (C20041013Mv) ABManager.getInstance().getValueSafely(false, "super_resolution_strategy_v2", 31744, C20041013Mv.class, null);
        }
    }

    public static void LJ(Object obj) {
        if (obj instanceof AbstractC392501Xs) {
            LaunchOpt launchOpt = (LaunchOpt) obj;
            LIZJ().storeBoolean(launchOpt.kevaKey(), ((Boolean) launchOpt.abValue()).booleanValue());
            return;
        }
        if (obj instanceof AbstractC392601Xt) {
            LaunchOpt launchOpt2 = (LaunchOpt) obj;
            LIZJ().storeInt(launchOpt2.kevaKey(), ((Number) launchOpt2.abValue()).intValue());
        } else if (obj instanceof C02ER) {
            LaunchOpt launchOpt3 = (LaunchOpt) obj;
            LIZJ().storeLong(launchOpt3.kevaKey(), ((Number) launchOpt3.abValue()).longValue());
        } else {
            if (!(obj instanceof AbstractC435801g1)) {
                return;
            }
            LaunchOpt launchOpt4 = (LaunchOpt) obj;
            LIZJ().storeString(launchOpt4.kevaKey(), (String) launchOpt4.abValue());
        }
    }

    public static Observable LIZ(Observable observable) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(observable, "<this>");
        if (((Boolean) PlayerDelaySettingResponse.LIZIZ.getValue()).booleanValue()) {
            if (new AbstractC392501Xs() { // from class: X.01GC
                @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                public final String kevaKey() {
                    return "player_delay_setting_before_request";
                }

                @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                public final Boolean abValue() {
                    return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_delay_setting_before_request", 31744, false));
                }
            }.getValue().booleanValue()) {
                Observable observableJust = Observable.just(1);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                long jLIZ = PlayerDelaySettingResponse.LIZ.LIZ();
                if (((Boolean) PlayerDelaySettingResponse.LJ.getValue()).booleanValue()) {
                    i2 = PlayerDelaySettingResponse.LIZLLL;
                } else {
                    PlayerDelaySettingFailed.LIZ.getClass();
                    i2 = PlayerDelaySettingFailed.LIZLLL;
                }
                Observable observableDoOnError = LIZIZ(observableJust, jLIZ, i2, new AbstractC392501Xs() { // from class: X.01GD
                    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                    public final String kevaKey() {
                        return "player_delay_setting_exec_on_bg";
                    }

                    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                    public final Boolean abValue() {
                        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_delay_setting_exec_on_bg", 31744, false));
                    }
                }.getValue().booleanValue()).flatMap(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(observable, (Observable<Object>) 192), 15)).doOnSubscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(96), 66)).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(97), 66)).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(467), 66));
                Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
                return observableDoOnError;
            }
            long jLIZ2 = PlayerDelaySettingResponse.LIZ.LIZ();
            if (((Boolean) PlayerDelaySettingResponse.LJ.getValue()).booleanValue()) {
                i = PlayerDelaySettingResponse.LIZLLL;
            } else {
                PlayerDelaySettingFailed.LIZ.getClass();
                i = PlayerDelaySettingFailed.LIZLLL;
            }
            Observable observableDoOnError2 = LIZIZ(observable, jLIZ2, i, new AbstractC392501Xs() { // from class: X.01GD
                @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                public final String kevaKey() {
                    return "player_delay_setting_exec_on_bg";
                }

                @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                public final Boolean abValue() {
                    return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_delay_setting_exec_on_bg", 31744, false));
                }
            }.getValue().booleanValue()).doOnSubscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(98), 66)).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(99), 66)).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(468), 66));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError2, "doOnError(...)");
            return observableDoOnError2;
        }
        Observable observableDoOnError3 = observable.doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(100), 66)).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(469), 66));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError3, "doOnError(...)");
        return observableDoOnError3;
    }

    public static Observable LIZIZ(Observable observable, long j, long j2, boolean z) {
        Observable observableJust = Observable.just(Boolean.TRUE);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Observable observableDoOnNext = observableJust.delay(j, timeUnit).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(103), 66));
        BehaviorSubject<Boolean> behaviorSubject = LIZIZ;
        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(229);
        Observable<Boolean> observableDoOnNext2 = behaviorSubject.filter(new Predicate(aFLambdaS397S0000000_39) { // from class: X.13hg
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS397S0000000_39, "function");
                this.a = aFLambdaS397S0000000_39;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).delay(j2, timeUnit).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(104), 66));
        Observable<R> map = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(Schedulers.io()).map(new AFunctionS472S0100000_40(new ALambdaS29S0010000_19(z, 14), 15));
        final AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(412);
        Observable observableFlatMap = observable.flatMap(new AFunctionS472S0100000_40((Function1) new ALambdaS263S0300000_40(observableDoOnNext, observableDoOnNext2, (Observable<Boolean>) map.filter(new Predicate(aFLambdaS377S0000000_19) { // from class: X.13hg
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS377S0000000_19, "function");
                this.a = aFLambdaS377S0000000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(102), 66)), (Observable<Boolean>) 21), 15));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
