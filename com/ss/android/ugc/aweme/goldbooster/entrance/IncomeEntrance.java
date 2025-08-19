package com.ss.android.ugc.aweme.goldbooster.entrance;

import X.C1143490fkm;
import X.C1143910flS;
import X.C1143930flU;
import X.C779860Ubl;
import X.InterfaceC1143900flR;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.utils.AlignTimeUtils;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class IncomeEntrance {
    public static Disposable LIZ;
    public static InterfaceC1143900flR LIZIZ;

    public static void LIZ() {
        LIZIZ();
        OperateLevel.Companion.getClass();
        OperateLevel operateLevel = OperateLevel.LJFF;
        ExtKt.LIZJ(operateLevel).recoverDefault(EntranceComponents.Icon);
        ExtKt.LIZJ(operateLevel).recoverDefault(EntranceComponents.Tips);
    }

    public static void LIZIZ() {
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
            LIZ = null;
            InterfaceC1143900flR interfaceC1143900flR = LIZIZ;
            if (interfaceC1143900flR != null) {
                interfaceC1143900flR.onCountDownEnd();
            }
        }
    }

    public static void LIZJ(C1143910flS c1143910flS) {
        long jLongValue;
        long j;
        int i;
        Long lLIZIZ;
        InterfaceC1143900flR interfaceC1143900flR;
        LIZIZ();
        OperateLevel.Companion.getClass();
        ExtKt.LIZJ(OperateLevel.LJFF).recoverDefault(EntranceComponents.Icon);
        Long lLIZ = c1143910flS.LIZ();
        long jLongValue2 = 0;
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long jLIZ = jLongValue - AlignTimeUtils.LIZ();
        if (jLIZ >= 9223372036854775L) {
            j = Long.MAX_VALUE;
        } else {
            j = jLIZ * 1000;
        }
        boolean zOperate = ExtKt.LIZJ(OperateLevel.LIZLLL).operate(new TipsData(new ALambdaS52S0100100_25(c1143910flS, j, 0)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTipRemind showSuccess:");
        sb.append(zOperate);
        sb.append(" todoInfo:");
        sb.append(c1143910flS);
        C779860Ubl.LIZJ("IncomeEntrance", StringBuilderCache.release(sb));
        if (zOperate && (interfaceC1143900flR = LIZIZ) != null) {
            interfaceC1143900flR.onTipsShow(c1143910flS);
        }
        String strLIZLLL = c1143910flS.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        if (zOperate) {
            i = 0;
        } else {
            i = 4;
        }
        Integer numValueOf = Integer.valueOf(i);
        C1143930flU c1143930flULIZJ = c1143910flS.LIZJ();
        if (c1143930flULIZJ != null && (lLIZIZ = c1143930flULIZJ.LIZIZ()) != null) {
            jLongValue2 = lLIZIZ.longValue();
        }
        C1143490fkm.LIZIZ(strLIZLLL, null, numValueOf, String.valueOf(jLongValue2), 37);
    }

    public static void LIZLLL(C1143910flS taskInfo, long j) {
        Long lLIZIZ;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        if (GoldBoosterDowngradeImpl.LIZ().isUnLoginActive()) {
            C779860Ubl.LIZJ("IncomeEntrance", "canUpdateIconInfo false ,未登录承接已开启");
            return;
        }
        if (MoneyGrowthEntranceManager.LIZIZ()) {
            C779860Ubl.LIZJ("IncomeEntrance", "canUpdateIconInfo false ,未登录承接已开启");
            return;
        }
        long jLongValue = 0;
        if (j > 0) {
            LIZ();
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = j;
            LIZ = Observable.interval(1L, TimeUnit.SECONDS).observeOn(Schedulers.io()).map(new AFunctionS458S0100000_25(new ALambdaS896S0100000_12(longRef, 353), 7)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(taskInfo, longRef, 24), 57), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(339), 57));
            InterfaceC1143900flR interfaceC1143900flR = LIZIZ;
            if (interfaceC1143900flR != null) {
                interfaceC1143900flR.onCountDownStart(taskInfo);
            }
            String strLIZLLL = taskInfo.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strValueOf = String.valueOf(j);
            C1143930flU c1143930flULIZJ = taskInfo.LIZJ();
            if (c1143930flULIZJ != null && (lLIZIZ = c1143930flULIZJ.LIZIZ()) != null) {
                jLongValue = lLIZIZ.longValue();
            }
            C1143490fkm.LIZIZ(strLIZLLL, strValueOf, 4, String.valueOf(jLongValue), 33);
            return;
        }
        LIZJ(taskInfo);
    }
}
