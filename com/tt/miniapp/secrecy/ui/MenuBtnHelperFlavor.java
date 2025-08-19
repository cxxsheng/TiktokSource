package com.tt.miniapp.secrecy.ui;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class MenuBtnHelperFlavor {
    public static Drawable getImageDrawable(int i) {
        if (MiniAppPermissions.LOCATION.getPermissionId() == i) {
            return ResUtils.getDrawable(R.drawable.__res_0x7f0846cf);
        }
        return null;
    }
}
