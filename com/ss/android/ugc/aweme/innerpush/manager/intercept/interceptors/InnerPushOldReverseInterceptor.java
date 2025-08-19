package com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors;

import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushOldReverseInterceptor extends AbsCommonInterceptor {
    private final boolean checkHitReverseExp(InnerPushRequest innerPushRequest) {
        String bannerType;
        String str;
        if (innerPushRequest == null || (bannerType = innerPushRequest.getBannerType()) == null) {
            return false;
        }
        switch (bannerType.hashCode()) {
            case -1813183603:
                str = "Social";
                break;
            case -857159606:
                str = "promote_vv:most_visit";
                break;
            case -816367546:
                str = "ANTI_ADDICT_TIME_MANAGER_NOTICE_PUSH";
                break;
            case -815170125:
                str = "im_banner_id";
                break;
            case -344460952:
                str = "shopping";
                break;
            case 466059214:
                str = "notice_banner_tag";
                break;
            case 1064026548:
                str = "ANTI_ADDICTION_NOTICE_PUSH";
                break;
            case 1539199374:
                str = "following_post";
                break;
            default:
                return false;
        }
        bannerType.equals(str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor
    public CheckResult check(InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (checkHitReverseExp(innerPushRequest)) {
            return new CheckResult(false, "inner_push_reverse_exp");
        }
        return new CheckResult(true, "");
    }
}
