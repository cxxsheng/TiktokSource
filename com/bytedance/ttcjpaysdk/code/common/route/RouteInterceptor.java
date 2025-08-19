package com.bytedance.ttcjpaysdk.code.common.route;

import android.content.Context;
import android.content.Intent;
import java.util.List;

/* loaded from: classes35.dex */
public interface RouteInterceptor {

    public interface InterceptCallback {
        void onHandleResult(boolean z);
    }

    List<String> getInterceptPath();

    void interceptRoute(Context context, Intent intent, InterceptCallback interceptCallback);

    boolean needIntercept();
}
