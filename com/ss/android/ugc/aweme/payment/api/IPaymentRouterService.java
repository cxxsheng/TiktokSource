package com.ss.android.ugc.aweme.payment.api;

import android.content.Context;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes28.dex */
public interface IPaymentRouterService {
    void LIZ(Context context, String str, HashMap<String, String> map, HashMap<String, String> map2, Aweme aweme, AbsOpenResultCallback absOpenResultCallback, String str2);

    String LIZIZ(Context context, AbsOpenResultCallback absOpenResultCallback, Aweme aweme, String str, String str2, HashMap map, HashMap map2, Map map3);
}
