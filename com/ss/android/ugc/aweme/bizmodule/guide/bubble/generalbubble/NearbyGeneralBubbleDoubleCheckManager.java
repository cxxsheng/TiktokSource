package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import Y.AConsumerS110S0100000_23;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble.DoubleCheckAPI;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.GuideDoubleCheckConfig;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleDoubleCheckManager {
    public static Disposable LIZ;
    public static boolean LIZIZ;

    public static void LIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, int i, Function1 onSuccess) {
        String double_check_url;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        GuideDoubleCheckConfig guideDoubleCheckConfig = nearbyGeneralBubbleStruct.getGuideDoubleCheckConfig();
        String double_check_param = null;
        if (guideDoubleCheckConfig != null) {
            double_check_url = guideDoubleCheckConfig.getDouble_check_url();
        } else {
            double_check_url = null;
        }
        GuideDoubleCheckConfig guideDoubleCheckConfig2 = nearbyGeneralBubbleStruct.getGuideDoubleCheckConfig();
        if (guideDoubleCheckConfig2 != null) {
            double_check_param = guideDoubleCheckConfig2.getDouble_check_param();
        }
        Integer sceneType = nearbyGeneralBubbleStruct.getSceneType();
        if (double_check_url != null && double_check_url.length() > 0) {
            CrashlyticsWrapper.log(4, "GeneralBubbleDoubleCheck", "requestDoubleCheck: start");
            LIZIZ = true;
            Object value = DoubleCheckAPI.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            LIZ = ((DoubleCheckAPI.RetrofitApi) value).doubleCheckData(double_check_url, Integer.valueOf(i), sceneType, double_check_param).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(nearbyGeneralBubbleStruct, 294), 38)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(onSuccess, (Function1<Object, ? extends Object>) 295), 38), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(176), 38));
        }
    }
}
