package com.bytedance.android.shopping.anchorv3.guessulike.api;

import X.C325030Chu;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackResponseDTO;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface GULFeedbackApi {
    public static final C325030Chu LIZ = C325030Chu.LIZ;

    @GET("https://ecom.snssdk.com/aweme/v2/commerce/negfeedback/style")
    Observable<GULFeedbackResponseDTO> fetchGULFeedbackData();
}
