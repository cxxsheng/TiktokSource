package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.services.IFollowSourceMobService;

/* loaded from: classes12.dex */
public final class FollowSourceMobServiceImplForMaya implements IFollowSourceMobService {
    @Override // com.ss.android.ugc.aweme.services.IFollowSourceMobService
    public int getFollowFromTypeInFullScreen(String str) {
        if (TextUtils.equals(str, "others_homepage")) {
            return 61001;
        }
        if (TextUtils.equals(str, "homepage_discovery")) {
            return 61101;
        }
        return 18;
    }
}
