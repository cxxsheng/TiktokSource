package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet;

import X.C0FF8;
import X.C0FQE;
import X.C1709030uSw;
import X.C1711930uXc;
import X.C1754050vdY;
import X.C1754270vdu;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS19S0410000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BulletMsgBlockStatusManager {
    public static final Companion LJIIIZ = new Companion();
    public static final Map<String, Boolean> LJIIJ = new LinkedHashMap();
    public final Conversation LIZ;
    public final SessionInfo LIZIZ;
    public final View LIZJ;
    public LinearLayout LIZLLL;
    public ImageView LJ;
    public TextView LJFF;
    public final List<Integer> LJI;
    public final List<Integer> LJII;
    public final List<Integer> LJIIIIZZ;

    public final boolean LIZ() {
        String str;
        Map<String, String> blockMsgLocalStatus = this.LIZIZ.getBlockMsgLocalStatus();
        if (blockMsgLocalStatus != null) {
            str = blockMsgLocalStatus.get("shop_coupon_card");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public final boolean LIZIZ() {
        String str;
        Map<String, String> blockMsgLocalStatus = this.LIZIZ.getBlockMsgLocalStatus();
        if (blockMsgLocalStatus != null) {
            str = blockMsgLocalStatus.get("daily_activity_goods_card");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static final class Companion {
        public static void LIZ(Context context, Conversation conversation) {
            Object next;
            IIMXRtcProxy xrtcProxy;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            if ((context instanceof Activity) && conversation.isSingleChat() && C1754050vdY.LJ().LIZ.getBoolean("key_shop_block_need_show", false)) {
                List<Member> singleChatMembers = conversation.getSingleChatMembers();
                Intrinsics.checkNotNullExpressionValue(singleChatMembers, "getSingleChatMembers(...)");
                Iterator<T> it = singleChatMembers.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (!Intrinsics.areEqual(String.valueOf(((Member) next).getUid()), C0FQE.LIZ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Member member = (Member) next;
                if (member == null) {
                    return;
                }
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                c0ff8.LIZ.LJ = "BulletMsgBlockStatusManager-Companion-imUser";
                c0ff8.LIZ.LIZ = String.valueOf(member.getUid());
                String secUid = member.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZIZ = secUid;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                if (iMUserLJJ == null) {
                    return;
                }
                boolean zLIZIZ = C1709030uSw.LIZIZ(conversation.getConversationId());
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
                    PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJIL();
                    xrtcProxy.LJJJJI(1, null, new ALambdaS19S0410000_34(member, conversation, context, iMUserLJJ, zLIZIZ, 0));
                } else {
                    IMLog.i("RtcChatCallHelper", "checkShowChatCallEntrance rtcProxy null");
                    C1754270vdu.LJFF().LJJIIZI((Activity) context, iMUserLJJ, conversation.isStranger(), zLIZIZ, false, true);
                }
                if (ImAbNewReportV2Experiment.LIZ()) {
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    new C1711930uXc(conversationId).report();
                }
            }
        }
    }

    public BulletMsgBlockStatusManager(Conversation conversation, SessionInfo sessionInfo, View itemView) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = conversation;
        this.LIZIZ = sessionInfo;
        this.LIZJ = itemView;
        this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11062, 11060, 11061});
        this.LJII = CollectionsKt__CollectionsJVMKt.listOf(11061);
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11062, 11060});
    }
}
