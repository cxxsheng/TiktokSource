package com.tt.miniapp.secrecy.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class MenuItemHelperFlavor {
    public static Drawable getTipIcon(Context context, int i) {
        if (MiniAppPermissions.LOCATION.getPermissionId() == i) {
            return context.getDrawable(R.drawable.__res_0x7f0846d3);
        }
        return null;
    }

    public static String getTipStr(Context context, int i) {
        if (MiniAppPermissions.LOCATION.getPermissionId() == i) {
            return context.getString(R.string.__res_0x7f110c5a);
        }
        return null;
    }
}
