package com.ss.android.ugc.aweme.im.sdk.notification.legacy.streakremind;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StreakRemindInnerPushHander extends IMCBaseInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final String businessType() {
        return "streak_remind";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_REMIND_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreakRemindInnerPushHander title*****");
        sb.append(message.getTitle());
        sb.append(" subTitle*****");
        sb.append(message.getText());
        sb.append(" headUrl*****");
        sb.append(message.getImageUrl());
        sb.append(" schema*****");
        sb.append(message.getOpenUrl());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StreakRemindInnerPushContent.Companion.getClass();
        StreakRemindInnerPushContent streakRemindInnerPushContent = new StreakRemindInnerPushContent();
        streakRemindInnerPushContent.setTitle(message.getTitle());
        streakRemindInnerPushContent.setAvatarUrl(message.getImageUrl());
        streakRemindInnerPushContent.setSchema(message.getOpenUrl());
        streakRemindInnerPushContent.setText(message.getText());
        streakRemindInnerPushContent.setBusinessType(message.getBusinessType());
        streakRemindInnerPushContent.setPushMessage(message);
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = "streak_remind";
        }
        String strAddInnerPushRequest = addInnerPushRequest(new InnerPushRequest(businessType, InnerPushPriority.Priority30, new BannerWindowConfig(new StreakRemindInnerPushWidget(this), streakRemindInnerPushContent, businessType), KickInnerPushPolicy.None, message, AFLambdaS346S0000000_48.get$arr$(342)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StreakRemindInnerPushHander showInnerPush requestId");
        sb2.append(strAddInnerPushRequest);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
    }
}
