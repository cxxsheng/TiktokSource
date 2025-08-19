package com.ss.android.ugc.aweme.im.notification;

import X.C0W5I;
import X.C1750190vXK;
import X.C400120Ffj;
import Y.AConsumerS121S0100000_34;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.SingleScheduler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;

/* loaded from: classes29.dex */
public final class IMPushSettingRepo {
    public static Disposable LIZIZ;
    public static C400120Ffj LIZLLL;
    public static final SingleScheduler LIZ = new SingleScheduler();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(478));

    public static C0W5I LIZIZ() {
        return (C0W5I) ((LiveData) LIZJ.getValue()).getValue();
    }

    public static C400120Ffj LIZ() {
        C400120Ffj iMPushBusinessModel = LIZLLL;
        if (iMPushBusinessModel == null) {
            IMKevaConfig.Companion.getClass();
            iMPushBusinessModel = C1750190vXK.LIZ().getIMPushBusinessModel();
            if (iMPushBusinessModel != null) {
                LIZLLL = iMPushBusinessModel;
            } else {
                return null;
            }
        }
        return iMPushBusinessModel;
    }

    public static void LIZJ(Integer num, Long l) {
        C400120Ffj c400120FfjLIZ = LIZ();
        if (l == null) {
            if (c400120FfjLIZ != null) {
                l = c400120FfjLIZ.LIZIZ();
            } else {
                l = null;
            }
        }
        if (num == null) {
            if (c400120FfjLIZ != null) {
                num = c400120FfjLIZ.LIZ();
            } else {
                num = null;
            }
        }
        C400120Ffj c400120Ffj = new C400120Ffj(l, num);
        LIZLLL = c400120Ffj;
        LIZIZ = Observable.just(c400120Ffj).observeOn(LIZ).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(233), 88));
    }

    public static void LIZLLL(C0W5I c0w5i, String str) {
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZIZ = Observable.just(c0w5i).observeOn(LIZ).subscribe(new AConsumerS121S0100000_34(new ALambdaS85S1000000_34(str, 15), 88));
    }
}
