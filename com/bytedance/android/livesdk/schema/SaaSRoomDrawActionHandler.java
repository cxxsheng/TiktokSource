package com.bytedance.android.livesdk.schema;

import X.C1422940n1V;
import X.C279020Apt;
import X.C279150Aq6;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class SaaSRoomDrawActionHandler implements IBaseSchemaHandler<RoomDrawSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, RoomDrawSchemaModel roomDrawSchemaModel) throws JSONException {
        Uri uri;
        if (roomDrawSchemaModel != null && (uri = roomDrawSchemaModel.getUri()) != null) {
            String queryParameter = uri.getQueryParameter("from_coin_task");
            HashMap map = new HashMap();
            String queryParameter2 = uri.getQueryParameter("enter_from_merge");
            if (queryParameter2 != null) {
                map.put("enter_from_merge", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("enter_method");
            if (queryParameter3 != null) {
                map.put("enter_method", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("gift_id");
            if (queryParameter4 != null) {
                map.put("gift_id", queryParameter4);
                map.put("live.intent.extra.OPEN_GIFT_PAGE_TYPE", ProfileManager.VERSION);
            }
            String queryParameter5 = uri.getQueryParameter("pop_type");
            if (queryParameter5 != null) {
                map.put("pop_type", queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("force_is_draw");
            if (queryParameter6 != null) {
                map.put("force_is_draw", queryParameter6);
            }
            String queryParameter7 = uri.getQueryParameter("campaign_task_token");
            if (queryParameter7 != null) {
                map.put("campaign_task_token", queryParameter7);
            }
            String queryParameter8 = uri.getQueryParameter("campaign_task_timer_interval");
            if (queryParameter8 != null) {
                map.put("campaign_task_timer_interval", queryParameter8);
            }
            String queryParameter9 = uri.getQueryParameter("campaign_task_timer_left_times");
            if (queryParameter9 != null) {
                map.put("campaign_task_timer_left_times", queryParameter9);
            }
            String queryParameter10 = uri.getQueryParameter("toast_text");
            if (queryParameter10 != null) {
                map.put("toast_text", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("task_id");
            if (queryParameter11 != null) {
                map.put("task_id", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("activity_id");
            if (queryParameter12 != null) {
                map.put("activity_id", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("is_digg_task");
            if (queryParameter13 != null) {
                map.put("is_digg_task", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("ecom_live_params");
            if (queryParameter14 != null) {
                map.put("ecom_live_params", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("to_single_room");
            if (queryParameter15 != null) {
                map.put("to_single_room", queryParameter15);
            }
            String queryParameter16 = uri.getQueryParameter("is_reenter");
            if (queryParameter16 != null && Intrinsics.areEqual(ProfileManager.VERSION, queryParameter16)) {
                map.put("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", "true");
            }
            if (queryParameter != null) {
                map.put("live.intent.extra.FROM_COIN_TASK", queryParameter);
                CoinTaskStatus coinTaskStatus = CoinTaskStatus.UNKNOWN;
                String queryParameter17 = uri.getQueryParameter("task_status");
                if (queryParameter17 != null) {
                    CoinTaskStatus.Companion.getClass();
                    switch (queryParameter17.hashCode()) {
                        case -2037316153:
                            if (queryParameter17.equals("duration_chest_first")) {
                                coinTaskStatus = CoinTaskStatus.WATCH_FIRST;
                                break;
                            }
                            break;
                        case -670705622:
                            if (queryParameter17.equals("duration_chest_everyday")) {
                                coinTaskStatus = CoinTaskStatus.WATCH_DAILY;
                                break;
                            }
                            break;
                        case 829188185:
                            if (queryParameter17.equals("send_gift_everyday")) {
                                coinTaskStatus = CoinTaskStatus.GIFT_DAILY;
                                break;
                            }
                            break;
                        case 1446312952:
                            if (queryParameter17.equals("send_gift_first")) {
                                coinTaskStatus = CoinTaskStatus.GIFT_FIRST;
                                break;
                            }
                            break;
                    }
                }
                C279020Apt.LIZ(map, new C279150Aq6(coinTaskStatus), new C1422940n1V(uri, new WeakReference(context)));
                return true;
            }
            C279020Apt.LIZ(map, null, null);
            return true;
        }
        return false;
    }
}
