package com.ss.android.ugc.gamora.editor.sticker.info;

import X.InterfaceC383980Eun;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MobClickUtils {
    public static volatile boolean LIZ;
    public static Disposable LIZIZ;

    public static void LIZ() {
        if (!LIZ) {
            LIZ = true;
            Observable<InterfaceC383980Eun> observableHide = MobClickBus.LIZJ.getValue().hide();
            final AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(342);
            Observable<R> map = observableHide.filter(new Predicate(aFLambdaS360S0000000_8) { // from class: X.0Eup
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS360S0000000_8, "function");
                    this.a = aFLambdaS360S0000000_8;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).map(new AFunctionS442S0100000_8(AFLambdaS360S0000000_8.get$arr$(343), 21));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            LIZIZ = map.debounce(500L, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).subscribe(new AConsumerS96S0100000_8(AFLambdaS373S0000000_17.get$arr$(293), 45));
        }
    }
}
