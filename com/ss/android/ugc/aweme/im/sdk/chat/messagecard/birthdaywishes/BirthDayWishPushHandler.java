package com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes;

import X.C0FF8;
import X.C2245571Co4;
import X.C559630LqQ;
import X.C580930Mjg;
import Y.ACallableS139S0200000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMPlatformInnerPushPromoteChatSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BirthDayWishPushHandler extends IMCBaseInnerPushHandler {
    public static final C2245571Co4 Companion = new C2245571Co4();

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "birthday_wish";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Companion.getClass();
        return C2245571Co4.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Companion.getClass();
        return C2245571Co4.LIZ();
    }

    public final BaseBannerView obtainWidget(InnerPushMessage innerPushMessage) {
        String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
        if (IMPlatformInnerPushPromoteChatSetting.LIZ(businessType()) && BannerPlatformExp.INSTANCE.accessedPlatform(innerPushMessage)) {
            return new BirthDayBannerWidgetNB(this);
        }
        return new BirthDayBannerWidget();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            showInnerPush((InnerPushMessage) it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ImTask.callInBackground("BirthDayWishPushHandler_showInnerPush", new ACallableS139S0200000_48(this, message, 5));
    }

    public final void preloadUserInfo(BirthDayWishPushContent birthDayWishPushContent) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = birthDayWishPushContent.getFromSecUid();
        FriendActivePushHandler.Companion.getClass();
        c0ff8.LIZJ(FriendActivePushHandler.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS932S0100000_48(birthDayWishPushContent, 199));
    }

    public final void requestPushRequest(final InnerPushMessage msg) {
        BirthDayWishPushContent.Companion.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            final BirthDayWishPushContent birthDayWishPushContent = (BirthDayWishPushContent) GsonUtil.LJ(BirthDayWishPushContent.class, msg.getExtraStr());
            if (birthDayWishPushContent != null) {
                birthDayWishPushContent.setTitle(msg.getTitle());
                birthDayWishPushContent.setContent(msg.getText());
                birthDayWishPushContent.setInnerPushMessage(msg);
                C580930Mjg.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushHandler$requestPushRequest$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strAddInnerPushRequest;
                        this.a.preloadUserInfo(birthDayWishPushContent);
                        InnerPushRequest innerPushRequest = new InnerPushRequest(this.a.businessType(), InnerPushPriority.PriorityMin, new BannerWindowConfig(this.a.obtainWidget(msg), birthDayWishPushContent, "birthday_wish"), KickInnerPushPolicy.None, null, AFLambdaS346S0000000_48.get$arr$(273));
                        String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
                        if (!IMPlatformInnerPushPromoteChatSetting.LIZ(this.a.businessType())) {
                            strAddInnerPushRequest = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).addInnerPushRequest(innerPushRequest, this.a);
                        } else {
                            strAddInnerPushRequest = this.a.addInnerPushRequest(innerPushRequest);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showInnerPush requestId ");
                        sb.append(strAddInnerPushRequest);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mes2.bir.bir3", "pa", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }
}
