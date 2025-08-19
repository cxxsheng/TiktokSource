package com.ss.android.ugc.aweme.deeplink.route;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class JxCollectionRouter extends BaseDeeplinkRouter {
    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "profile_jx";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0AzO
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "profile_jx";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        bundle.putString(entry.getKey(), value.toString());
                    }
                }
                return bundle;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return MapsKt__MapsKt.mutableMapOf(new Pair("profile_jx", "com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity"));
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        Intent intent = super.getIntent(context, str, bundle);
        try {
            if (Intrinsics.areEqual(Uri.parse(str).getQueryParameter("launch_mode"), "desktop_widget") && intent != null) {
                intent.addFlags(603979776);
                return intent;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.rou.jxc", "gint2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return intent;
    }
}
