package com.ss.android.ugc.aweme.minigame.merge.bdp.service.im;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BdpCustomImServiceImpl implements BdpImService, IInnerPushHandler {
    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService
    public void showImLocalInnerPush(String title, String description, String avatarUrl, String scheme, String businessType) {
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin;
        BaseBannerView defaultInnerPushWidget;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInnerPush: ");
        sb.append(scheme);
        BdpLogger.d("BdpCustomAnchorServiceImpl", StringBuilderCache.release(sb));
        try {
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            defaultInnerPushWidget = iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.getDefaultInnerPushWidget(this);
        } catch (Exception e) {
            e = e;
        }
        try {
            InnerPushContent innerPushContent = new InnerPushContent(title, description, avatarUrl, scheme, businessType, false, null, null, null, null);
            Intrinsics.checkNotNull(defaultInnerPushWidget);
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.showLocalInnerPush(new InnerPushConfig(innerPushContent, defaultInnerPushWidget, businessType, InnerPushPriority.PriorityMax, 8000, false, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359)), this);
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.i.bdp81", "simlocinnpus", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpCustomAnchorServiceImpl", e.getMessage());
        }
    }
}
