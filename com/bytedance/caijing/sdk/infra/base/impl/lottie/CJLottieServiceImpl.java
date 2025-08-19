package com.bytedance.caijing.sdk.infra.base.impl.lottie;

import android.content.Context;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.caijing.sdk.infra.base.api.lottie.CJLottieService;
import com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class CJLottieServiceImpl implements CJLottieService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.CJLottieService
    public final ILottieAnimationView createLottieView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LottieAnimationViewProxy(context);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.CJLottieService
    public final boolean isLottieJson(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (LottieCompositionFactory.fromJsonSync(jsonObject, null).getValue() != null) {
            return true;
        }
        return false;
    }
}
