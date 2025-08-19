package com.ss.android.ugc.aweme.aigc;

import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;

/* loaded from: classes2.dex */
public interface LoraPortraitCallback {

    public static final class DefaultImpls {
        public static void onGetLoraPortraitFailed(LoraPortraitCallback loraPortraitCallback, AiProfileModelResponse aiProfileModelResponse) {
        }
    }

    void LIZ(AiProfileModelResponse aiProfileModelResponse);

    void onGetLoraPortraitFailed(AiProfileModelResponse aiProfileModelResponse);

    void onGetLoraPortraitSuccess(AiProfileModelResponse aiProfileModelResponse);
}
