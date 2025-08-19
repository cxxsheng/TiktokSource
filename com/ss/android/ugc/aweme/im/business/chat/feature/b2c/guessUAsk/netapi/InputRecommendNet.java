package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.netapi;

import X.C1713340uZt;
import X.C387501Vu;
import X.C426101eS;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes29.dex */
public interface InputRecommendNet {
    public static final C1713340uZt LIZ = C1713340uZt.LIZ;

    @POST("/aweme/v1/im/service/b2c/suggest_question/")
    Observable<C426101eS> getRecommendQuestionList(@Body C387501Vu c387501Vu);
}
