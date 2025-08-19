package com.bytedance.bdp.appbase.helper;

import android.content.Context;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class AlertDialogHelper {
    public static int[] getAdjustWidthAndHeight(Context context, boolean z) {
        Context hostApplication;
        boolean z2;
        int integer;
        float f;
        int integer2;
        int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(context);
        if (context == null || (hostApplication = context.getApplicationContext()) == null) {
            hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
        float fPx2dip = UIUtils.px2dip(hostApplication, screenAvailableWidth) / ResUtils.getResources().getInteger(R.integer.__res_0x7f0b009a);
        if (ResUtils.getResources().getConfiguration().orientation == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            integer = ResUtils.getResources().getInteger(R.integer.__res_0x7f0b0099);
        } else {
            integer = (int) (ResUtils.getResources().getInteger(R.integer.__res_0x7f0b0099) * fPx2dip);
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        if (z2) {
            integer2 = UIUtils.px2dip(hostApplication, DevicesUtil.getScreenHeight(hostApplication) * f);
        } else {
            integer2 = (int) (ResUtils.getResources().getInteger(R.integer.__res_0x7f0b0098) * fPx2dip);
        }
        return new int[]{integer, integer2};
    }
}
