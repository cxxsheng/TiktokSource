package com.ss.android.ugc.aweme.deeplink.route;

import X.C284960AzT;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CampaignTaskTestRoute extends BaseDeeplinkRouter {
    public static final C284960AzT Companion = new Object() { // from class: X.0AzT
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("home", "com.ss.android.ugc.aweme.main.MainActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "CampaignTaskTestRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        try {
            return new DeeplinkHandlerV2() { // from class: X.0AzQ
                @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
                public final String selectTag(Context context, Map<String, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return "home";
                }

                @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
                public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(params, "params");
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
                public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                    ALog.i("NearByCampaignTaskTestDeeplinkHandler", "invoke");
                    return null;
                }
            };
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.cam53", "ghan", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        return new LinkedHashMap();
    }
}
