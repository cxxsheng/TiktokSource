package com.tt.miniapp.util;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;

/* loaded from: classes4.dex */
public class ChannelUtil {
    public static Boolean isLocalTest;

    public static boolean isBetaCp() {
        return TextUtils.equals(BdpAppInfoUtil.getInstance().getChannel(), "feature_beta_tmg_cp");
    }

    public static boolean isLocalTest() {
        if (isLocalTest == null) {
            isLocalTest = Boolean.FALSE;
        }
        return isLocalTest.booleanValue();
    }
}
