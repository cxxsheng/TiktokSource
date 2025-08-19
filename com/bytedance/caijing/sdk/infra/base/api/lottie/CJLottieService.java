package com.bytedance.caijing.sdk.infra.base.api.lottie;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public interface CJLottieService extends ICJService {
    ILottieAnimationView createLottieView(Context context);

    boolean isLottieJson(JSONObject jSONObject);
}
