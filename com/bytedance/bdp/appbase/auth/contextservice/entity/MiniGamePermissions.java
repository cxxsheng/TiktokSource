package com.bytedance.bdp.appbase.auth.contextservice.entity;

import android.content.Context;
import android.os.Build;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniGamePermissions {
    public static final MiniGamePermissions INSTANCE = new MiniGamePermissions();
    public static final BdpPermission USER_INFO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$USER_INFO$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c5e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…sion_user_info_microgame)");
            return string;
        }
    };
    public static final BdpPermission LOCATION = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$LOCATION$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String[] getSystemPermission() {
            return new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c5a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…auth_permission_location)");
            return string;
        }
    };
    public static final BdpPermission RECORD_AUDIO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$RECORD_AUDIO$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String[] getSystemPermission() {
            return new String[]{"android.permission.RECORD_AUDIO"};
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c5c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…_permission_record_audio)");
            return string;
        }
    };
    public static final BdpPermission CAMERA = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$CAMERA$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String[] getSystemPermission() {
            return new String[]{"android.permission.CAMERA"};
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c55);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…rmission_camera_minigame)");
            return string;
        }
    };
    public static final BdpPermission ALBUM = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$ALBUM$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String[] getSystemPermission() {
            ArrayList arrayList = new ArrayList();
            int i = Build.VERSION.SDK_INT;
            if (i < 33) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            } else {
                if (i >= 34) {
                    arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                }
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            return (String[]) arrayList.toArray(new String[0]);
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c53);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…dp_auth_permission_album)");
            return string;
        }
    };
    public static final BdpPermission ADDRESS = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$ADDRESS$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c52);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…mission_address_minigame)");
            return string;
        }
    };
    public static final BdpPermission PHONE_NUMBER = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$PHONE_NUMBER$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f115c4c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…_permission_phone_number)");
            return string;
        }
    };
    public static final BdpPermission SCREEN_RECORD = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$SCREEN_RECORD$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f115c51);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…permission_screen_record)");
            return string;
        }
    };
    public static final BdpPermission FACIAL_VERIFY = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$FACIAL_VERIFY$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f115c48);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…permission_facial_verify)");
            return string;
        }
    };
    public static final BdpPermission SUBSCRIBE_MESSAGE = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$SUBSCRIBE_MESSAGE$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c6b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(\n             …ibe_message\n            )");
            return string;
        }
    };
    public static final BdpPermission GENERAL_INFO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$GENERAL_INFO$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c58);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…_permission_general_info)");
            return string;
        }
    };
    public static final BdpPermission CALENDAR_EVENT = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$CALENDAR_EVENT$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String[] getSystemPermission() {
            return new String[]{"android.permission.WRITE_CALENDAR"};
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f115c50);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…rmission_record_calendar)");
            return string;
        }
    };
    public static final BdpPermission GOLD_COIN_PAY = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$GOLD_COIN_PAY$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f115c4a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(\n             …ld_coin_pay\n            )");
            return string;
        }
    };
    public static final BdpPermission FRIEND_RELATION = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions$FRIEND_RELATION$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f115508);
            Intrinsics.checkNotNullExpressionValue(string, "getString(\n             …elation\n                )");
            return string;
        }
    };
}
