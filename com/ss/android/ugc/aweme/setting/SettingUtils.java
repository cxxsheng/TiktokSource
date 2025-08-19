package com.ss.android.ugc.aweme.setting;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import java.util.List;

/* loaded from: classes23.dex */
public class SettingUtils {
    public static void hideSettingItem(int i, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        List<String> settingWhiteList = ComplianceServiceProvider.businessService().getSettingWhiteList(i);
        if (CollectionUtils.isEmpty(settingWhiteList)) {
            return;
        }
        List<String> settingBlackList = ComplianceServiceProvider.businessService().getSettingBlackList();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                if (tag instanceof String) {
                    String str = (String) tag;
                    if (!TextUtils.isEmpty(str) && (!settingWhiteList.contains(str) || settingBlackList.contains(str))) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                    }
                }
            }
        }
    }
}
