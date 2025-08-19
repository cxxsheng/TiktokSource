package com.tt.miniapp.permission;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.event.CommonEventHelper;

/* loaded from: classes4.dex */
public class PermissionHelper {
    public static void reportAuthAlertShow(BdpAppContext bdpAppContext, String str) {
        CommonEventHelper.mpAuthAlertShow(bdpAppContext, str);
    }

    public static void reportAuthSuccessResult(BdpAppContext bdpAppContext, String str) {
        CommonEventHelper.mpAuthAlertResult(bdpAppContext, str, "", true);
    }

    public static void reportAuthFailResult(BdpAppContext bdpAppContext, String str, String str2) {
        CommonEventHelper.mpAuthAlertResult(bdpAppContext, str, str2, false);
    }
}
