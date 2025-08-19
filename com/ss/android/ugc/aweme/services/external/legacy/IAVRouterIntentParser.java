package com.ss.android.ugc.aweme.services.external.legacy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.publish.JumpType;

/* loaded from: classes22.dex */
public interface IAVRouterIntentParser {

    public interface Callback {
        void response(int i, String str, String str2);
    }

    public static final class DefaultImpls {
    }

    void directFromPushIntent(Activity activity, Uri uri, boolean z);

    void handlePublishVideoIntent(Context context, Intent intent, Callback callback);

    void handlePublishVideoRouteUri(Context context, Uri uri, JumpType jumpType);

    void liveCallBack(Integer num, String str, String str2);

    void parserTo(Context context, Uri uri);

    void parserTo(Context context, Uri uri, Intent intent);

    void parserTo(Context context, Uri uri, boolean z);

    void parserToDraftBox(Context context, Uri uri);

    void parserToEdit(Context context, RouteIntent routeIntent);
}
