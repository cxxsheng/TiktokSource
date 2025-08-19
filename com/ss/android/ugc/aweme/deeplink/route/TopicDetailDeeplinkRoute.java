package com.ss.android.ugc.aweme.deeplink.route;

import X.C1279460jI5;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes21.dex */
public final class TopicDetailDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1279460jI5 Companion = new Object() { // from class: X.0jI5
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("topicDetail", "com.ss.android.ugc.aweme.topic.TopicDetailActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "TopicDetailDeeplinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0jI6
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "topicDetail";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) throws NumberFormatException {
                boolean z;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "id");
                int iIntValue = 0;
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    strLIZ = DeeplinkUtilsKt.LIZ(params, "cid");
                }
                bundle.putString("id", strLIZ);
                bundle.putString("cid", strLIZ);
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "show_tab");
                if (strLIZ2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZ2)) != null) {
                    iIntValue = intOrNull.intValue();
                }
                bundle.putInt("show_tab_index", iIntValue - 1);
                bundle.putString("is_commerce", DeeplinkUtilsKt.LIZ(params, "is_commerce"));
                String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "enter_from");
                String str = "";
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                bundle.putString("enter_from", strLIZ3);
                String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "extra_challenge_from");
                if (strLIZ4 != null) {
                    str = strLIZ4;
                }
                bundle.putString("extra_challenge_from", str);
                bundle.putString("aweme_id", DeeplinkUtilsKt.LIZ(params, "aweme_id"));
                bundle.putString("trigger_by", DeeplinkUtilsKt.LIZ(params, "trigger_by"));
                bundle.putString("previous_page", DeeplinkUtilsKt.LIZ(params, "previous_page"));
                bundle.putString("frame_number", DeeplinkUtilsKt.LIZ(params, "frame_number"));
                if (strLIZ != null) {
                    try {
                        Long.parseLong(strLIZ);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.top46", "buex", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        bundle.putBoolean("extra_challenge_is_hashtag", true);
                    }
                }
                String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "is_from_ad");
                String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "log_extra");
                String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "creative_id");
                if (strLIZ5 != null && strLIZ6 != null && strLIZ7 != null) {
                    bundle.putString("is_from_ad", strLIZ5);
                    bundle.putString("log_extra", strLIZ6);
                    bundle.putString("creative_id", strLIZ7);
                }
                bundle.putString("process_id", DeeplinkUtilsKt.LIZ(params, "process_id"));
                return bundle;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "id", uri.getQueryParameter("id"));
        safelyPutValue(linkedHashMap, "is_commerce", uri.getQueryParameter("is_commerce"));
        safelyPutValue(linkedHashMap, "enter_from", uri.getQueryParameter("enter_from"));
        safelyPutValue(linkedHashMap, "trigger_by", uri.getQueryParameter("trigger_by"));
        return linkedHashMap;
    }
}
