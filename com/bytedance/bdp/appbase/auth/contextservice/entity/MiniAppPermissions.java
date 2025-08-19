package com.bytedance.bdp.appbase.auth.contextservice.entity;

import android.content.Context;
import android.os.Build;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppPermissions {
    public static final BdpPermission ADDRESS;
    public static final BdpPermission ALBUM;
    public static final BdpPermission CACHE_LOCATION;
    public static final BdpPermission CALENDAR;
    public static final BdpPermission CAMERA;
    public static final BdpPermission CLIPBOARD;
    public static final BdpPermission FACIAL_VERIFY;
    public static final BdpPermission GENERAL_INFO;
    public static final BdpPermission IDENTITY_INFO;
    public static final List<BdpPermission> LIZ;
    public static final List<BdpPermission> LIZIZ;
    public static final BdpPermission LOCATION;
    public static final BdpPermission PHONE_NUMBER;
    public static final BdpPermission RECORD_AUDIO;
    public static final BdpPermission SCREEN_RECORD;
    public static final BdpPermission SUBSCRIBE_MESSAGE;
    public static final BdpPermission VIDEO_BACKGROUND_PLAY;
    public static final MiniAppPermissions INSTANCE = new MiniAppPermissions();
    public static final BdpPermission USER_PROFILE = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$USER_PROFILE$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getEventAuthType() {
            return "user_profile";
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public boolean isIndependentPermission() {
            return true;
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public boolean isStrictPermission() {
            return true;
        }
    };
    public static final BdpPermission USER_INFO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$USER_INFO$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public int getAuthPass() {
            return 4;
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getEventAuthType() {
            return "user_info";
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public boolean isIndependentPermission() {
            return true;
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c5f, PackageUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…s.java).hostApplication))");
            return string;
        }
    };
    public static final BdpPermission USER_TOTAL_INFO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$USER_TOTAL_INFO$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getEventAuthType() {
            return "user_total_info";
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public boolean isIndependentPermission() {
            return true;
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public boolean isStrictPermission() {
            return true;
        }
    };
    public static final BdpPermission HOST_ID = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$HOST_ID$1
        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getEventAuthType() {
            return "user_hostid";
        }

        @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
        public String getPermissionName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = UIUtils.getString(context, R.string.__res_0x7f110c59);
            Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…_auth_permission_host_id)");
            return string;
        }
    };

    @JvmStatic
    public static /* synthetic */ void getInnerRecordAccessPermissions$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getRecordAccessPermissions$annotations() {
    }

    public static final List<BdpPermission> getInnerRecordAccessPermissions() {
        return LIZIZ;
    }

    public static final List<BdpPermission> getRecordAccessPermissions() {
        return LIZ;
    }

    @JvmStatic
    public static final List<BdpPermission> allPermissions() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BdpPermission[]{USER_PROFILE, USER_TOTAL_INFO, PHONE_NUMBER, FACIAL_VERIFY, SUBSCRIBE_MESSAGE, USER_INFO, HOST_ID, ADDRESS, VIDEO_BACKGROUND_PLAY, GENERAL_INFO, LOCATION, CACHE_LOCATION, RECORD_AUDIO, CAMERA, ALBUM, SCREEN_RECORD, CLIPBOARD, CALENDAR, IDENTITY_INFO});
    }

    static {
        BdpPermission bdpPermission = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$LOCATION$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 32;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "location";
            }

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
        LOCATION = bdpPermission;
        BdpPermission bdpPermission2 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$CACHE_LOCATION$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "location";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isUserDefinablePermission() {
                return false;
            }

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
        CACHE_LOCATION = bdpPermission2;
        BdpPermission bdpPermission3 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$RECORD_AUDIO$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 8;
            }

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
        RECORD_AUDIO = bdpPermission3;
        BdpPermission bdpPermission4 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$CAMERA$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 1;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String[] getSystemPermission() {
                return new String[]{"android.permission.CAMERA"};
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c54);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…ermission_camera_miniapp)");
                return string;
            }
        };
        CAMERA = bdpPermission4;
        BdpPermission bdpPermission5 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$ALBUM$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 2;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return UGCMonitor.TYPE_PHOTO;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String[] getSystemPermission() {
                String str;
                int i = Build.VERSION.SDK_INT;
                if (i >= 33 && BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion >= 33) {
                    String[] strArr = new String[3];
                    strArr[0] = "android.permission.READ_MEDIA_IMAGES";
                    strArr[1] = "android.permission.READ_MEDIA_VIDEO";
                    if (i >= 34 && BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion >= 34) {
                        str = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
                    } else {
                        str = null;
                    }
                    strArr[2] = str;
                    return (String[]) ArraysKt___ArraysKt.filterNotNull(strArr).toArray(new String[0]);
                }
                if (i >= 29 && BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion >= 29) {
                    return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                }
                return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c53);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…dp_auth_permission_album)");
                return string;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean hasAllPermissions(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34 && ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                    return true;
                }
                return super.hasAllPermissions(context);
            }
        };
        ALBUM = bdpPermission5;
        ADDRESS = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$ADDRESS$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 16;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c51);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…rmission_address_miniapp)");
                return string;
            }
        };
        BdpPermission bdpPermission6 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$PHONE_NUMBER$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "phone_num";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isStrictPermission() {
                return true;
            }
        };
        PHONE_NUMBER = bdpPermission6;
        SCREEN_RECORD = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$SCREEN_RECORD$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 64;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "screen_record";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c5d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…permission_screen_record)");
                return string;
            }
        };
        BdpPermission bdpPermission7 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$FACIAL_VERIFY$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "facial_verify";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isStrictPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return UIUtils.getString(context, R.string.__res_0x7f110c57);
            }
        };
        FACIAL_VERIFY = bdpPermission7;
        SUBSCRIBE_MESSAGE = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$SUBSCRIBE_MESSAGE$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "subscribe_assistant";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isStrictPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c6b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…p_auth_subscribe_message)");
                return string;
            }
        };
        VIDEO_BACKGROUND_PLAY = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$VIDEO_BACKGROUND_PLAY$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "pip";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c5b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…ssion_play_in_background)");
                return string;
            }
        };
        BdpPermission bdpPermission8 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$CLIPBOARD$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 128;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c56);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…uth_permission_clipboard)");
                return string;
            }
        };
        CLIPBOARD = bdpPermission8;
        GENERAL_INFO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$GENERAL_INFO$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public int getAuthPass() {
                return 512;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "generalInfoPrivacy";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c58);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…_permission_general_info)");
                return string;
            }
        };
        BdpPermission bdpPermission9 = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$CALENDAR$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String[] getSystemPermission() {
                return new String[]{"android.permission.WRITE_CALENDAR"};
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getPermissionName(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = UIUtils.getString(context, R.string.__res_0x7f110c2f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(context, R.str…dp_auth_acquire_calendar)");
                return string;
            }
        };
        CALENDAR = bdpPermission9;
        IDENTITY_INFO = new BdpPermission() { // from class: com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions$IDENTITY_INFO$1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public String getEventAuthType() {
                return "identity_info_verified";
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isIndependentPermission() {
                return true;
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission
            public boolean isStrictPermission() {
                return true;
            }
        };
        List<BdpPermission> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new BdpPermission[]{bdpPermission4, bdpPermission8, bdpPermission, bdpPermission5, bdpPermission3, bdpPermission9, bdpPermission7, bdpPermission, bdpPermission2});
        LIZ = listListOf;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listListOf);
        arrayList.add(bdpPermission6);
        LIZIZ = arrayList;
    }
}
