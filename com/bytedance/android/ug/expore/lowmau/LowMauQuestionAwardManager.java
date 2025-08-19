package com.bytedance.android.ug.expore.lowmau;

import X.C1122210fCS;
import X.InterfaceC1122220fCT;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import com.bytedance.android.ug.expore.lowmau.api.LowDauUserApi;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LowMauQuestionAwardManager {
    public static final LowMauQuestionAwardManager LIZ = new LowMauQuestionAwardManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(28));

    public static void LIZIZ(Activity activity, String str, String str2, Integer num) {
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18Om
        });
        if (str == null) {
            str = "感谢您的反馈！";
        }
        builder.setLeftTitle(str);
        builder.setLeftIconAttrs(AFLambdaS383S0000000_25.get$arr$(186));
        if (str2 != null && str2.length() != 0) {
            builder.setRightTitle("查看");
            builder.setRightTextAttrs(AFLambdaS378S0000000_20.get$arr$(23));
            builder.setRightIconAttrs(AFLambdaS383S0000000_25.get$arr$(187));
            builder.setRightAction(new ALambdaS138S1100000_13(activity, str2, 0));
        }
        builder.build().show();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("money_type", num);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dihuo_snackbar_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.LowMauUserMobHelper", "com.bytedance.android.ug.expore.lowmau.LowMauUserMobHelper", "mobSnackBarShow", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        CrashlyticsWrapper.log(4, "LowMauQuestionAwardManager", "show snackBar success");
    }

    public static void LIZ(String str, String str2, String str3, String str4, InterfaceC1122220fCT callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((LowDauUserApi) LIZIZ.getValue()).getQuestionAward(str, str2, str3, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(callback, (InterfaceC1122220fCT<C1122210fCS>) 7), 4), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(callback, (InterfaceC1122220fCT<C1122210fCS>) 8), 4));
    }
}
