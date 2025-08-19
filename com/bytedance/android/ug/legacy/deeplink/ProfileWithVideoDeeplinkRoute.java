package com.bytedance.android.ug.legacy.deeplink;

import X.C1278680jGp;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ProfileWithVideoDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1278680jGp Companion = new Object() { // from class: X.0jGp
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("profile_with_video", "com.ss.android.ugc.aweme.detail.ui.DetailActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "profile_with_video";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0jGo
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "profile_with_video";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "user_id");
                if (strLIZ == null) {
                    return false;
                }
                boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(strLIZ);
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "item_id");
                if (strLIZ2 == null) {
                    return false;
                }
                boolean zIsNonNullOrEmpty2 = StringUtilsKt.isNonNullOrEmpty(strLIZ2);
                if (!zIsNonNullOrEmpty || !zIsNonNullOrEmpty2) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                String strValueOf = String.valueOf(DeeplinkUtilsKt.LIZ(params, "item_id"));
                String strValueOf2 = String.valueOf(DeeplinkUtilsKt.LIZ(params, "user_id"));
                String strValueOf3 = String.valueOf(DeeplinkUtilsKt.LIZ(params, "enter_from"));
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "can_back_profile");
                if (strLIZ == null) {
                    strLIZ = "0";
                }
                boolean zAreEqual = Intrinsics.areEqual(strLIZ, ProfileManager.VERSION);
                if (AppMonitor.INSTANCE.isHomeActivityLaunch() && zAreEqual) {
                    Bundle bundle = new Bundle();
                    bundle.putString("uid", strValueOf2);
                    bundle.putString("enter_from", strValueOf3);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.open();
                }
                C19512111Fk.LIZIZ.syncDetailFeedWithProfile(strValueOf2, strValueOf, null, 6);
                Bundle bundle2 = new Bundle();
                bundle2.putString("id", String.valueOf(DeeplinkUtilsKt.LIZ(params, "item_id")));
                bundle2.putString("userid", String.valueOf(DeeplinkUtilsKt.LIZ(params, "user_id")));
                bundle2.putString("enter_from", strValueOf3);
                bundle2.putString("page_type", "profile_with_video_push");
                bundle2.putString("video_from", "profile_with_video_push");
                bundle2.putInt("from_post_list", 1);
                return bundle2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "user_id", uri.getQueryParameter("user_id"));
        safelyPutValue(linkedHashMap, "item_id", uri.getQueryParameter("item_id"));
        String queryParameter = uri.getQueryParameter("enter_from");
        if (queryParameter == null) {
            queryParameter = "profile_with_video_push";
        }
        safelyPutValue(linkedHashMap, "enter_from", queryParameter);
        String queryParameter2 = uri.getQueryParameter("can_back_profile");
        if (queryParameter2 == null) {
            queryParameter2 = "0";
        }
        safelyPutValue(linkedHashMap, "can_back_profile", queryParameter2);
        return linkedHashMap;
    }
}
