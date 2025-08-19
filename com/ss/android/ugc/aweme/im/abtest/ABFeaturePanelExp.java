package com.ss.android.ugc.aweme.im.abtest;

import X.C1723450uqC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_feature_panel_exp")
/* loaded from: classes29.dex */
public final class ABFeaturePanelExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(97));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(96));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ(SessionInfo sessionInfo) {
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!LIZ()) {
            return false;
        }
        if (sessionInfo.isGroupChat()) {
            if (LIZ() && (conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId())) != null) {
                if (!ConversationExtKt.LLILZ(conversationLJII) && !ConversationExtKt.LLJILLL(conversationLJII)) {
                    IMModuleTag iMModuleTag = IMModuleTag.FeturePanel;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("conversation filter, cid = ");
                    sb.append(conversationLJII.getConversationId());
                    sb.append(", isSocial:");
                    sb.append(ConversationExtKt.LLJILLL(conversationLJII));
                    sb.append(", isPublic:");
                    sb.append(ConversationExtKt.LLILZ(conversationLJII));
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                } else {
                    return true;
                }
            }
            return false;
        }
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        if (!LIZ() || singleChatFromUser == null) {
            return false;
        }
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        long[] jArr = ABFeaturePanelFilterExp.LIZ;
        if (!ABFeaturePanelFilterExp.LIZ(curUser.getRoleIds()) && !ABFeaturePanelFilterExp.LIZ(singleChatFromUser.getRoleIds())) {
            if (singleChatFromUser.getFollowStatus() != 2) {
                return false;
            }
            return true;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.FeturePanel;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("user filter,secUid:");
        sb2.append(singleChatFromUser.getSecUid());
        sb2.append(", curIdList:");
        sb2.append(curUser.getRoleIds());
        sb2.append(", roleIdList:");
        sb2.append(singleChatFromUser.getRoleIds());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return false;
    }
}
