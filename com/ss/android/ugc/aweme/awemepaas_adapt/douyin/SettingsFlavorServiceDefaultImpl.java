package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import X.C852700XQj;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsFlavorService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;

/* loaded from: classes14.dex */
public final class SettingsFlavorServiceDefaultImpl implements ISettingsFlavorService {
    public static volatile SettingsFlavorServiceDefaultImpl LIZ;

    public static SettingsFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (SettingsFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new SettingsFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsFlavorService
    public final C852700XQj getProfileSlideDoubleListConfig() {
        String thirdPartyList = ComplianceBusinessServiceImpl.LIZ().getThirdPartyList();
        if (thirdPartyList == null) {
            thirdPartyList = "https://aweme.snssdk.com/falcon/douyin/agreements/?aid=6765318474873964556&hide_nav_bar=1&hide_nav_bar=1";
        }
        return new C852700XQj("个人信息收集清单", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1", "第三方信息共享清单", thirdPartyList);
    }
}
