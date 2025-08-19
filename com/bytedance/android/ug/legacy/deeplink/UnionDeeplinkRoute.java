package com.bytedance.android.ug.legacy.deeplink;

import X.C1109430erq;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UnionDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1109430erq Companion = new Object() { // from class: X.0erq
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("main", "com.ss.android.ugc.aweme.splash.SplashActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "UnionDeeplinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0eqv
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                UnderTakeServiceImpl.LIZLLL().LIZJ(params);
                return "main";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                if (Intrinsics.areEqual(ProfileManager.VERSION, DeeplinkUtilsKt.LIZ(params, "luckydog_cross_reack_install"))) {
                    bundle.putString("enter_from", "diversion_install");
                    String str = BargainNetworkHelper.LIZ;
                    BargainNetworkHelper.LIZJ = "diversion_install";
                    return bundle;
                }
                bundle.putString("enter_from", "diversion_reactivate");
                String str2 = BargainNetworkHelper.LIZ;
                BargainNetworkHelper.LIZJ = "diversion_reactivate";
                return bundle;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnionDeeplinkRoute ");
        sb.append(uri);
        campaignLogger.d("UnionDeeplinkRoute", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "luckydog_from_did", uri.getQueryParameter("luckydog_from_did"));
        safelyPutValue(linkedHashMap, "gd_label", uri.getQueryParameter("gd_label"));
        safelyPutValue(linkedHashMap, "luckydog_hash", uri.getQueryParameter("luckydog_hash"));
        safelyPutValue(linkedHashMap, "luckydog_activity_id", uri.getQueryParameter("luckydog_activity_id"));
        safelyPutValue(linkedHashMap, "luckydog_from_aid", uri.getQueryParameter("luckydog_from_aid"));
        safelyPutValue(linkedHashMap, "luckydog_cross_token", uri.getQueryParameter("luckydog_cross_token"));
        safelyPutValue(linkedHashMap, "luckydog_cross_ack_time", uri.getQueryParameter("luckydog_cross_ack_time"));
        safelyPutValue(linkedHashMap, "luckydog_cross_reack_install", uri.getQueryParameter("luckydog_cross_reack_install"));
        safelyPutValue(linkedHashMap, "diversion_channel", uri.getQueryParameter("diversion_channel"));
        safelyPutValue(linkedHashMap, "diversion_user_type", uri.getQueryParameter("diversion_user_type"));
        safelyPutValue(linkedHashMap, "luckydog_task_type", uri.getQueryParameter("luckydog_task_type"));
        return linkedHashMap;
    }
}
