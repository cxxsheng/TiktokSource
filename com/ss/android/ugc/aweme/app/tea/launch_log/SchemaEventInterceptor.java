package com.ss.android.ugc.aweme.app.tea.launch_log;

import X.C1270390j3S;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ug.Log;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.RouteManager;
import com.bytedance.router.interceptor.IInterceptor;

/* loaded from: classes21.dex */
public final class SchemaEventInterceptor implements IInterceptor {
    public static final C1270390j3S Companion = new Object() { // from class: X.0j3S
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "SchemaEventInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        if (!RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt || (routeIntent != null && routeIntent.curInterceptorExecMode == 2)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        SchemaEventReport$ChengFeng.LIZ(uri);
        Log.d("SchemaEventInterceptor", "sendSchemaRecognitionByChengFeng");
        return false;
    }
}
