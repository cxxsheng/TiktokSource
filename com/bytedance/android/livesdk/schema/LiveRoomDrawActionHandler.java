package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class LiveRoomDrawActionHandler implements IBaseSchemaHandler<RoomDrawSchemaModel> {
    public final String defaultUrl = "https://webcast.amemv.com/webcast/feed/?content_type=0&channel_id=21";
    public final Map<String, String> map = MapsKt__MapsKt.mapOf(TuplesKt.to("activity_page_activity_envelope", "https://webcast.amemv.com/webcast/feed/?content_type=0&channel_id=21"), TuplesKt.to("activity_page_activity_chat", "https://webcast.amemv.com/webcast/feed/?content_type=0&channel_id=21"), TuplesKt.to("activity_page_activity_play", "https://webcast.amemv.com/webcast/feed/?content_type=0&channel_id=21"));

    public final Map<String, String> getMap() {
        return this.map;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri == null || (host = uri.getHost()) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(host, "webcast_room_draw", false, 2, null);
    }

    private final void optMainActivity(Context context) {
        if (LiveFlavorUtils.isDouyin && new SSettingKey<Boolean>() { // from class: X.0Apf
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getMainActivity() == null && context != null) {
            ActivityUtil activityUtil = ActivityUtil.LIZ;
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            activityUtil.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, ActivityUtil.LIZ(context, packageName));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x01dc A[PHI: r8 r12
      0x01dc: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String), (r8v13 java.lang.String) binds: [B:69:0x0163, B:71:0x016e, B:73:0x0174, B:75:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v1 java.lang.String), (r12v1 java.lang.String), (r12v6 java.lang.String) binds: [B:69:0x0163, B:71:0x016e, B:73:0x0174, B:75:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f5  */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(final android.content.Context r32, final com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.LiveRoomDrawActionHandler.handle(android.content.Context, com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel):boolean");
    }
}
