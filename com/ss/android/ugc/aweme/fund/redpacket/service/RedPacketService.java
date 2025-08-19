package com.ss.android.ugc.aweme.fund.redpacket.service;

import X.C1723450uqC;
import X.C1733990v7C;
import X.C1AYJ;
import X.C1AYK;
import X.C1AYN;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketEnterMethod;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.FeedVideoRedPacketModule;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.api.VideoRedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.VideoRedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketService implements IRedPacketService {
    public static volatile RedPacketService LIZIZ;
    public final String LIZ = "RedPacketOutService";

    public static RedPacketService LIZLLL() {
        if (LIZIZ == null) {
            synchronized (RedPacketService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RedPacketService();
                }
            }
        }
        return LIZIZ;
    }

    public static IRedPacketService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRedPacketService.class, false);
        if (serviceFromMap != null) {
            return (IRedPacketService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final QUIModule LJIIJ() {
        IMRedPacketCommonConfig.LIZ.getClass();
        if (IMRedPacketCommonConfig.LIZ().getShowVideoRedPacket()) {
            return (QUIModule) NunkiKt.LJ(new FeedVideoRedPacketModule(), "FeedIMVideoRedPacketModule");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final RedPacketChatViewModel LJIIIIZZ(FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return C1733990v7C.LIZ(ctx);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final boolean LJIIIZ(FragmentActivity ctx, RedPacketSendParams sendParams) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(sendParams, "sendParams");
        C1AYJ c1ayj = C1AYJ.LIZ;
        c1ayj.getClass();
        return c1ayj.LJIIIIZZ(ctx, false, sendParams);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final boolean LIZ(FragmentActivity ctx, Message chatMessage, String orderNumber) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        return C1AYK.LIZLLL(ctx, chatMessage, orderNumber);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final void LJII(FragmentActivity ctx, Message chatMessage, String orderNumber, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        C1AYK.LIZJ(ctx, chatMessage, orderNumber, sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final boolean LIZIZ(FragmentActivity context, String conversationId, String str, boolean z, String str2) {
        String str3;
        RedPacketEnterMethod redPacketEnterMethod;
        boolean z2;
        String defaultNormalCoverId;
        String confId = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(confId, "confId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (z) {
            str3 = "action_bar";
            redPacketEnterMethod = RedPacketEnterMethod.CLICK_ACTION_BAR;
        } else {
            str3 = "babus";
            redPacketEnterMethod = RedPacketEnterMethod.CLICK_CHAT_PANEL;
        }
        String value = redPacketEnterMethod.getValue();
        Triple<Boolean, RedPacketSendParams, String> tripleLIZIZ = RedPacketUtils.LIZIZ(context, conversationId, value, str3, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ);
        sb.append("]: openChannel: ");
        sb.append(tripleLIZIZ.getFirst().booleanValue());
        sb.append(", ");
        boolean z3 = true;
        if (tripleLIZIZ.getSecond() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (tripleLIZIZ.getFirst().booleanValue() && tripleLIZIZ.getSecond() != null) {
            RedPacketSendParams second = tripleLIZIZ.getSecond();
            Intrinsics.checkNotNull(second);
            RedPacketSendParams redPacketSendParams = second;
            redPacketSendParams.setTeaSource(str3);
            redPacketSendParams.setEnterMethod(value);
            Boolean boolValueOf = null;
            if (z) {
                if (confId.length() <= 0) {
                    z3 = false;
                }
                if (!Boolean.valueOf(z3).booleanValue()) {
                    confId = IMRedPacketCoverConfig.LIZJ();
                }
            } else {
                confId = IMRedPacketCoverConfig.LIZJ();
            }
            redPacketSendParams.setConfigId(confId);
            RedPacketCoverConfig redPacketCoverConfigLIZIZ = IMRedPacketCoverConfig.LIZIZ(redPacketSendParams.getConfigId());
            if (redPacketCoverConfigLIZIZ == null || (defaultNormalCoverId = redPacketCoverConfigLIZIZ.getDefaultNormalCoverId()) == null) {
                defaultNormalCoverId = "";
            }
            if (conversationLJII != null) {
                boolValueOf = Boolean.valueOf(conversationLJII.isGroupChat());
            }
            C1AYN.LJIILLIIL(conversationId, boolValueOf, true, redPacketSendParams.getEnterMethod(), redPacketSendParams.getFansCreatorRedPacketInfo(), redPacketSendParams.getTeaSource(), defaultNormalCoverId);
            return LJIIIZ(context, redPacketSendParams);
        }
        String third = tripleLIZIZ.getThird();
        if (third.length() == 0) {
            third = "checkSendPacket inValid";
        }
        C1AYN.LJIILIIL(str3, third);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService
    public final void LJIIJJI(final Activity activity, String orderNo, final String videoItemId, String enterFrom, final String authorUid, final String videoCoverUrl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(videoItemId, "videoItemId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        Intrinsics.checkNotNullParameter(videoCoverUrl, "videoCoverUrl");
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService$sendVideoRedPacket$sendRedPacket$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                VideoRedPacketSendParams videoRedPacketSendParams = new VideoRedPacketSendParams(videoItemId, authorUid, videoCoverUrl);
                videoRedPacketSendParams.setTeaSource("selfvideo_page");
                videoRedPacketSendParams.setConfigId("action_video");
                C1AYJ c1ayj = C1AYJ.LIZ;
                Activity ctx = activity;
                c1ayj.getClass();
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                return Boolean.valueOf(c1ayj.LJIIIIZZ(ctx, true, videoRedPacketSendParams));
            }
        };
        if (orderNo.length() == 0) {
            function0.invoke();
            IMLog iMLog = IMLog.LIZ;
            C1AYN.LJIILIIL("selfvideo_page", "orderNo isEmpty");
        } else {
            VideoRedPacketApi.Companion companion = VideoRedPacketApi.LIZ;
            ALambdaS268S0300000_46 aLambdaS268S0300000_46 = new ALambdaS268S0300000_46((Function0) function0, (Function0<Boolean>) this, (RedPacketService) activity, (Activity) 19);
            ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(activity, 437);
            companion.getClass();
            VideoRedPacketApi.Companion.LIZIZ(1, orderNo, aLambdaS268S0300000_46, aLambdaS930S0100000_46);
        }
    }
}
