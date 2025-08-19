package com.ss.android.ugc.aweme.deeplink.route;

import X.C1833460xhd;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FansGroupDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1833460xhd Companion = new Object() { // from class: X.0xhd
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("FansGroupDeeplinkRoute", "com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "FansGroupDeeplinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0xhc
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "FansGroupDeeplinkRoute";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                bundle.putString("from_user_id", DeeplinkUtilsKt.LIZ(params, "from_user_id"));
                bundle.putString("from_user_name", DeeplinkUtilsKt.LIZ(params, "from_user_name"));
                bundle.putString("from_user_sec_uid", DeeplinkUtilsKt.LIZ(params, "from_user_sec_uid"));
                bundle.putString("push_id", DeeplinkUtilsKt.LIZ(params, "push_id"));
                bundle.putString("push_type", DeeplinkUtilsKt.LIZ(params, "push_type"));
                bundle.putString("enter_from", DeeplinkUtilsKt.LIZ(params, "enter_from"));
                bundle.putString("enter_method", DeeplinkUtilsKt.LIZ(params, "enter_method"));
                bundle.putString("chat_type", DeeplinkUtilsKt.LIZ(params, "chat_type"));
                bundle.putString("sec_target_uid", DeeplinkUtilsKt.LIZ(params, "sec_target_uid"));
                bundle.putString("need_filter_uid", DeeplinkUtilsKt.LIZ(params, "need_filter_uid"));
                bundle.putString("follow_status", DeeplinkUtilsKt.LIZ(params, "follow_status"));
                bundle.putString("enter_position", DeeplinkUtilsKt.LIZ(params, "enter_position"));
                bundle.putString("need_float_mode", DeeplinkUtilsKt.LIZ(params, "need_float_mode"));
                bundle.putString("panel_height_bias", DeeplinkUtilsKt.LIZ(params, "panel_height_bias"));
                bundle.putString("dark_mode", DeeplinkUtilsKt.LIZ(params, "dark_mode"));
                bundle.putString("group_apply_enter_from", DeeplinkUtilsKt.LIZ(params, "group_apply_enter_from"));
                bundle.putString("group_apply_enter_method", DeeplinkUtilsKt.LIZ(params, "group_apply_enter_method"));
                bundle.putString("room_id", DeeplinkUtilsKt.LIZ(params, "group_apply_room_id"));
                bundle.putString("search_params", DeeplinkUtilsKt.LIZ(params, "search_params"));
                IMLog2.LJIIJ(IMModuleTag.PUBLIC_GROUP_LIST, "//im/FansGroup/GuestStatePage open by FansGroupDeeplinkRoute", null);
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
        safelyPutValue(linkedHashMap, "from_user_id", uri.getQueryParameter("from_user_id"));
        safelyPutValue(linkedHashMap, "from_user_sec_uid", uri.getQueryParameter("from_user_sec_uid"));
        safelyPutValue(linkedHashMap, "push_id", uri.getQueryParameter("push_id"));
        safelyPutValue(linkedHashMap, "push_type", uri.getQueryParameter("push_type"));
        safelyPutValue(linkedHashMap, "enter_method", uri.getQueryParameter("enter_method"));
        safelyPutValue(linkedHashMap, "chat_type", uri.getQueryParameter("chat_type"));
        safelyPutValue(linkedHashMap, "sec_target_uid", uri.getQueryParameter("sec_target_uid"));
        safelyPutValue(linkedHashMap, "need_filter_uid", uri.getQueryParameter("need_filter_uid"));
        safelyPutValue(linkedHashMap, "follow_status", uri.getQueryParameter("follow_status"));
        safelyPutValue(linkedHashMap, "enter_position", uri.getQueryParameter("enter_position"));
        safelyPutValue(linkedHashMap, "need_float_mode", uri.getQueryParameter("need_float_mode"));
        safelyPutValue(linkedHashMap, "panel_height_bias", uri.getQueryParameter("panel_height_bias"));
        safelyPutValue(linkedHashMap, "dark_mode", uri.getQueryParameter("dark_mode"));
        safelyPutValue(linkedHashMap, "group_apply_enter_from", uri.getQueryParameter("group_apply_enter_from"));
        safelyPutValue(linkedHashMap, "group_apply_enter_method", uri.getQueryParameter("group_apply_enter_method"));
        safelyPutValue(linkedHashMap, "room_id", uri.getQueryParameter("room_id"));
        safelyPutValue(linkedHashMap, "search_params", uri.getQueryParameter("search_params"));
        return linkedHashMap;
    }
}
