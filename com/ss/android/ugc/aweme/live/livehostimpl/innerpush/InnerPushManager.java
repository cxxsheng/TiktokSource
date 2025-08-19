package com.ss.android.ugc.aweme.live.livehostimpl.innerpush;

import X.C0B8Z;
import android.app.Activity;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushManager implements IInnerPushHandler {
    public static final InnerPushManager a = new InnerPushManager();
    public static final IInnerPushService b = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);

    /* loaded from: classes52.dex */
    public static final class LiveApmPushInfo extends BannerInfo {
        public final C0B8Z callback;
        public final LiveCommonPushMessage message;
        public final int type;

        public final C0B8Z getCallback() {
            return this.callback;
        }

        public final LiveCommonPushMessage getMessage() {
            return this.message;
        }

        public final int getType() {
            return this.type;
        }

        public LiveApmPushInfo(int i, LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z) {
            this.type = i;
            this.message = liveCommonPushMessage;
            this.callback = c0b8z;
        }
    }

    public static final class LiveCommonPushInfo extends BannerInfo {
        public final LivePushInfo info;

        public final LivePushInfo getInfo() {
            return this.info;
        }

        public LiveCommonPushInfo(LivePushInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.info = info;
        }
    }

    @JvmStatic
    public static final void LIZJ(LivePushInfo pushInfo) {
        Intrinsics.checkNotNullParameter(pushInfo, "pushInfo");
        LiveCommonInnerPushView liveCommonInnerPushView = new LiveCommonInnerPushView(pushInfo);
        liveCommonInnerPushView.onInit(pushInfo);
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(liveCommonInnerPushView, new LiveCommonPushInfo(pushInfo), "LIVE_COMMON_PUSH");
        if (pushInfo.getMsg().k > 0) {
            bannerWindowConfig.setShowDuration((int) pushInfo.getMsg().k);
        }
        InnerPushRequest innerPushRequest = new InnerPushRequest("LivePush", InnerPushPriority.Priority40, bannerWindowConfig, KickInnerPushPolicy.None, null, AFLambdaS346S0000000_48.get$arr$(378));
        innerPushRequest.setIgnoreCheckNotLogin(true);
        b.addInnerPushRequest(innerPushRequest, a);
    }

    @JvmStatic
    public static final void LIZIZ(LiveCommonPushMessage pushMessage, C0B8Z callback) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LivePushInfo.Builder builder = LivePushInfo.Companion.builder(pushMessage);
        builder.callback(new ALambdaS916S0100000_32(callback, 996));
        LIZJ(builder.build());
    }

    @JvmStatic
    public static final void LIZ(int i, LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        InnerPushRequest innerPushRequest = new InnerPushRequest("LivePush", InnerPushPriority.Priority70, new BannerWindowConfig(new LiveInnerPushView(), new LiveApmPushInfo(i, liveCommonPushMessage, c0b8z), "LIVE_ANCHOR_APM_MONITOR"), KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(377));
        innerPushRequest.setIgnoreCheckNotLogin(true);
        b.addInnerPushRequest(innerPushRequest, a);
    }
}
