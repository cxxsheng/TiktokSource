package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt;

import X.C1740710vI2;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class SwitchNetNoticeHelper extends LocalBaseInnerPushHandler {
    public static final SwitchNetNoticeHelper a = new SwitchNetNoticeHelper();

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "SWITCH_NET_NOTICE";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "local_trigger";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "weak_network_switched";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 16949L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "general";
    }

    @JvmStatic
    public static final void LJIIIIZZ() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || activityLJ.isFinishing()) {
            return;
        }
        SwitchNetNoticeHelper switchNetNoticeHelper = a;
        switchNetNoticeHelper.getClass();
        InnerPushPriority innerPushPriority = InnerPushPriority.Priority70;
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new SwitchNetNoticeBannerNB(switchNetNoticeHelper), new SwitchNetNoticeBannerInfo(), "SWITCH_NET_NOTICE");
        bannerWindowConfig.setShowDuration((int) TimeUnit.SECONDS.toMillis(5L));
        String strAddInnerPushRequest = switchNetNoticeHelper.addInnerPushRequest(new InnerPushRequest("SWITCH_NET_NOTICE", innerPushPriority, bannerWindowConfig, KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(341)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSwitchNetNotice, id=");
        sb.append(strAddInnerPushRequest);
        ALog.i("SwitchNetNoticeTag", StringBuilderCache.release(sb));
    }
}
