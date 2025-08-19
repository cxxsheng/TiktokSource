package com.bytedance.android.livesdk.livecommerce.room.coupon;

import X.C0G8C;
import X.C2346451GmO;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS79S0210000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ReferralCoupon {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ECRoomState eCRoomState, Context context, boolean z) {
        if (eCRoomState == null || context == null || !Intrinsics.areEqual(eCRoomState.getEnterRoomParams().get("pop_fission_coupon"), "true")) {
            return;
        }
        final ALambdaS79S0210000_14 aLambdaS79S0210000_14 = new ALambdaS79S0210000_14(eCRoomState, context, z, 0);
        if (!eCRoomState.isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("source", "live");
            ECLoginParams.Builder builder = ECLoginParams.Companion.builder();
            builder.setMsg(PluginResourcesKt.string(context, R.string.__res_0x7f112870));
            builder.setEnterFrom("live_detail");
            builder.setSource("live");
            C2346451GmO.LIZ(context, builder.build(), new C0G8C<ECIUser>() { // from class: X.1Glx
                @Override // X.C0G8C, io.reactivex.Observer
                public final void onNext(Object iUser) {
                    Intrinsics.checkNotNullParameter(iUser, "iUser");
                    aLambdaS79S0210000_14.invoke();
                }
            });
            return;
        }
        aLambdaS79S0210000_14.invoke();
    }

    public static Uri.Builder LIZ(ECRoomState eCRoomState, String schema, String referralId, String str) {
        String roomAnchorId;
        String str2;
        Map<String, String> reportParams;
        String str3;
        Map<String, String> reportParams2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(referralId, "referralId");
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        String roomId = null;
        if (eCRoomState != null) {
            roomId = eCRoomState.getRoomId();
        }
        String str4 = "";
        if (roomId == null) {
            roomId = "";
        }
        builderBuildUpon.appendQueryParameter("room_id", roomId);
        if (eCRoomState == null || (roomAnchorId = eCRoomState.getRoomAnchorId()) == null) {
            roomAnchorId = "";
        }
        builderBuildUpon.appendQueryParameter("anchor_id", roomAnchorId);
        builderBuildUpon.appendQueryParameter("item_id", referralId);
        JSONObject jSONObject = new JSONObject();
        if (eCRoomState == null || (reportParams2 = eCRoomState.getReportParams()) == null || (str2 = reportParams2.get("enter_method")) == null) {
            str2 = "";
        }
        jSONObject.put("enter_method", str2);
        jSONObject.put("ecom_group_type", "live");
        if (eCRoomState != null && (reportParams = eCRoomState.getReportParams()) != null && (str3 = reportParams.get("enter_from_merge")) != null) {
            str4 = str3;
        }
        jSONObject.put("enter_from_merge", str4);
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (str != null) {
            jSONObject.put("ecom_entrance_form", str);
        }
        builderBuildUpon.appendQueryParameter("log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Intrinsics.checkNotNull(builderBuildUpon);
        return builderBuildUpon;
    }
}
