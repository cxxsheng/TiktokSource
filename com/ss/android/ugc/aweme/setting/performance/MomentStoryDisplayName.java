package com.ss.android.ugc.aweme.setting.performance;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import java.util.Map;

/* loaded from: classes5.dex */
public final class MomentStoryDisplayName {
    public static final MomentStoryDisplayName INSTANCE = new MomentStoryDisplayName();

    public final String getName() {
        IExternalService.Companion companion = IExternalService.Companion;
        ISocialBrandService iSocialBrandServiceSocialBrandService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).socialBrandService();
        String str = "{social_brand}";
        String momentStoryDisplayName = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).closeFriendsExternalService().getMomentStoryDisplayName("{social_brand}");
        if (momentStoryDisplayName != null) {
            str = momentStoryDisplayName;
        }
        return ISocialBrandService.DefaultImpls.replaceBrand$default(iSocialBrandServiceSocialBrandService, str, (Map) null, 2, (Object) null);
    }
}
