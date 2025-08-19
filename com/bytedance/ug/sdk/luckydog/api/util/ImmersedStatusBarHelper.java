package com.bytedance.ug.sdk.luckydog.api.util;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;

/* loaded from: classes23.dex */
public class ImmersedStatusBarHelper {
    public static int getStatusBarHeight(Context context, boolean z) {
        int dimension;
        int iDip2Px;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            if (z) {
                dimension = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                iDip2Px = (int) UIUtils.dip2Px(context, 25.0f);
            } else {
                dimension = (int) (context.getResources().getDimension(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier) / context.getResources().getDisplayMetrics().density);
                iDip2Px = 25;
            }
        } else {
            dimension = 0;
            if (z) {
                iDip2Px = (int) UIUtils.dip2Px(context, 25.0f);
            } else {
                iDip2Px = 25;
            }
        }
        if (dimension == 0) {
            return iDip2Px;
        }
        return dimension;
    }
}
