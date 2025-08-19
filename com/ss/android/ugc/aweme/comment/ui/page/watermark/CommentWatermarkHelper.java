package com.ss.android.ugc.aweme.comment.ui.page.watermark;

import X.C1053070dOw;
import X.C1066540dkf;
import X.C1066550dkg;
import X.C1615920s2l;
import X.C895003Uz;
import Y.AConsumerS111S0100000_24;
import Y.AFunctionS457S0100000_24;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.WatermarkResponse;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentWatermarkHelper {
    public static final HashMap<WatermarkVersion, String> LIZ = new HashMap<>();

    public static Observable LIZ() {
        if (LIZ.isEmpty()) {
            return ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).requestWatermark().subscribeOn(Schedulers.io()).map(new AFunctionS457S0100000_24(AFLambdaS356S0000000_4.get$arr$(208), 1)).doOnNext(new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(59), 19)).doOnError(new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(60), 19));
        }
        return null;
    }

    public static String LIZIZ(WatermarkVersion version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String str = LIZ.get(version);
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LJ(WatermarkResponse watermarkResponse) {
        if (watermarkResponse == null) {
            return;
        }
        String strLIZIZ = watermarkResponse.LIZIZ();
        if (strLIZIZ == null || strLIZIZ.length() <= 0) {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("request watermark url is null");
            commentLoggerBuilderLIZIZ.LJ("CommentWatermarkHelper", "fetchWatermarkUrl");
            commentLoggerBuilderLIZIZ.LIZLLL();
        }
        String strLIZIZ2 = watermarkResponse.LIZIZ();
        if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
            LIZ.put(WatermarkVersion.smooth_watermark, watermarkResponse.LIZIZ());
        }
        String strLIZ = watermarkResponse.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            LIZ.put(WatermarkVersion.texture_watermark, watermarkResponse.LIZ());
        }
    }

    public static void LIZLLL(WatermarkVersion watermarkVersion, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, str);
        eventMapBuilderNewBuilder.appendParam("watermark_type", watermarkVersion);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("failed_special_mask_cmt", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper", "com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper", "mobWatermarkFailed", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/services/WatermarkVersion;)V", "0");
    }

    public static void LIZJ(WatermarkVersion version, LifecycleOwner lifecycleOwner, View watermarkView) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(watermarkView, "watermarkView");
        Intrinsics.checkNotNullParameter(version, "version");
        if (LIZIZ(version).length() == 0) {
            Observable observableLIZ = LIZ();
            if (observableLIZ != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(version, lifecycleOwner, watermarkView, 20), 19), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(version, 289), 19))) != null) {
                C895003Uz.LIZ(disposableSubscribe, lifecycleOwner);
                return;
            }
            return;
        }
        String strLIZIZ = LIZIZ(version);
        if (strLIZIZ.length() == 0) {
            return;
        }
        C1615920s2l.LIZ(lifecycleOwner, strLIZIZ, new C1066550dkg(version, strLIZIZ, watermarkView), new C1066540dkf(version, strLIZIZ));
    }
}
