package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1719910ukU;
import X.C1720710ulm;
import X.C1723450uqC;
import X.C1747520vT1;
import X.C1754050vdY;
import X.C522410KUa;
import X.C568800MCl;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.component.ChatProfileSetAvatarAndNameDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EditGroupInfoRoute extends BaseActionbarRoute {
    public static final C1720710ulm Companion = new Object() { // from class: X.0ulm
    };
    public static boolean isHalfScreen;
    public static Integer lastSessionHashCode;
    public static int lastShowCount;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        boolean loadingByHalfScreen;
        Integer numValueOf;
        int i;
        boolean z;
        Member member;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo != null) {
            loadingByHalfScreen = sessionInfo.getLoadingByHalfScreen();
        } else {
            loadingByHalfScreen = false;
        }
        isHalfScreen = loadingByHalfScreen;
        String param = getParam("conversation_id");
        if (param == null) {
            param = "";
        }
        if (sessionInfo != null) {
            numValueOf = Integer.valueOf(sessionInfo.hashCode());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(numValueOf, lastSessionHashCode)) {
            i = lastShowCount;
        } else {
            Keva keva = C1754050vdY.LJ().LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_edit_group_show_count");
            sb.append(param);
            i = keva.getInt(StringBuilderCache.release(sb), 0);
        }
        int iLIZIZ = C522410KUa.LIZIZ(-1, getParam("biz_max_group_enter_count"));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if (conversationLJII != null && (!ConversationExtKt.LLIIZ(conversationLJII) || ConversationExtKt.LLILL(conversationLJII))) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            long jLIZLLL = C568800MCl.LIZLLL();
            C568800MCl.LIZJ();
            IMMember iMMemberLJI = GroupMemberManager.LJI(jLIZLLL, param, "EditGroupInfoRoute");
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), ProfileManager.VERSION)) {
                z = false;
            } else {
                z = true;
            }
            if ((ConversationExtKt.LJLLILLLL(conversationLJII) || ConversationExtKt.LLILII(conversationLJII)) && iMMemberLJI != null && (member = iMMemberLJI.getMember()) != null && member.getRole() == GroupRole.ORDINARY.getValue() ? !(!z || i >= iLIZIZ || !GroupConfigsManager.LIZ(conversationLJII)) : !(!z || i >= iLIZIZ || !GroupConfigsManager.LIZ(conversationLJII))) {
                if (sessionInfo == null || sessionInfo.isPreloadTmp()) {
                    return true;
                }
                if (!Intrinsics.areEqual(numValueOf, lastSessionHashCode)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setEditGroupShowCount ");
                    int i2 = i + 1;
                    sb2.append(i2);
                    IMLog.i(StringBuilderCache.release(sb2));
                    Keva keva2 = C1754050vdY.LJ().LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("key_edit_group_show_count");
                    sb3.append(param);
                    keva2.storeInt(StringBuilderCache.release(sb3), i2);
                    EventBusWrapper.postSticky(new C1719910ukU(sessionInfo));
                }
                lastSessionHashCode = numValueOf;
                lastShowCount = i;
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1747520vT1 c1747520vT1 = ChatProfileSetAvatarAndNameDialog.Companion;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        c1747520vT1.getClass();
        ChatProfileSetAvatarAndNameDialog chatProfileSetAvatarAndNameDialogLIZ = C1747520vT1.LIZ(conversationLJII, "edit_group_info_route", false, false);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        chatProfileSetAvatarAndNameDialogLIZ.show(((FragmentActivity) context).getSupportFragmentManager(), "EditGroupInfoRoute");
        return Boolean.TRUE;
    }
}
