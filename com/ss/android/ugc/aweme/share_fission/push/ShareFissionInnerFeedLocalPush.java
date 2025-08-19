package com.ss.android.ugc.aweme.share_fission.push;

import X.C2246991CqM;
import X.C2247001CqN;
import X.InterfaceC2247051CqS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.ug_common.UgCommonService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.ug_common.IUgCommonService;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShareFissionInnerFeedLocalPush {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CharSequence title) {
        C2247001CqN c2247001CqNLIZ;
        Intrinsics.checkNotNullParameter(title, "title");
        ALog.i("ShareFissionInnerFeedLocalPush", "tryShowPush start");
        InterfaceC2247051CqS.LIZ.getClass();
        IUgCommonService iUgCommonServiceLJ = UgCommonService.LJ();
        if (iUgCommonServiceLJ != null) {
            iUgCommonServiceLJ.LIZLLL();
            C2246991CqM c2246991CqM = C2246991CqM.LIZIZ;
            if (c2246991CqM != null && (c2247001CqNLIZ = c2246991CqM.LIZ()) != null) {
                InnerPushPriority innerPushPriority = InnerPushPriority.Priority70;
                BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new ShareFissionInnerFeedLocalPushBanner(c2247001CqNLIZ), new ShareFissionInnerFeedLocalPushBannerInfo(title), "share_fission_inner_feed");
                bannerWindowConfig.setShowDuration(5000);
                String strAddInnerPushRequest = c2247001CqNLIZ.addInnerPushRequest(new InnerPushRequest("share_fission_inner_feed", innerPushPriority, bannerWindowConfig, KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(585)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryShowPush, id=");
                sb.append(strAddInnerPushRequest);
                ALog.i("ShareFissionInnerFeedLocalPush", StringBuilderCache.release(sb));
                return;
            }
        }
        ALog.e("ShareFissionInnerFeedLocalPush", "tryShowPush failed, pushHandler=null");
    }
}
