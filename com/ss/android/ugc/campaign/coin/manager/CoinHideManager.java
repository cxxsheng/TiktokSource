package com.ss.android.ugc.campaign.coin.manager;

import X.C1126770fJo;
import X.C1126800fJr;
import X.InterfaceC1126790fJq;
import Y.AConsumerS112S0100000_25;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS95S0110000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinHideManager {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LJ(String str) {
        if (str != null && str.length() != 0) {
            InterfaceC1126790fJq.LIZ.getClass();
            InterfaceC1126790fJq interfaceC1126790fJqLIZ = C1126800fJr.LIZ();
            if (interfaceC1126790fJqLIZ != null) {
                ((C1126770fJo) interfaceC1126790fJqLIZ).LIZLLL(null, str, false);
            }
            LIZLLL(str);
        }
    }

    public static void LIZJ(String snackBarFreqId) {
        Intrinsics.checkNotNullParameter(snackBarFreqId, "snackBarFreqId");
        Server.LIZ.reportSnackBarShow(snackBarFreqId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(604), 137), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(605), 137));
    }

    public static void LIZLLL(String toastString) {
        Intrinsics.checkNotNullParameter(toastString, "toastString");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_type", "readprogress_close");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, toastString);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.manager.CoinHideManager", "com.ss.android.ugc.campaign.coin.manager.CoinHideManager", "sendToastShowEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, Function1 function1, boolean z) {
        LIZ(i, "feed", new ALambdaS95S0110000_25(z, (boolean) function1, (Function1<? super Boolean, Unit>) 6), z);
    }

    public static void LIZ(int i, String str, Function1 function1, boolean z) {
        Server.LIZ.closeGoldPendant(str, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS95S0110000_25(z, (boolean) function1, (Function1<? super Boolean, Unit>) 5), 137), new AConsumerS112S0100000_25((Function1) new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 331), 137));
    }
}
