package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1723450uqC;
import X.C1838840xqJ;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OpenGroupChatProfileRoute extends BaseActionbarRoute {
    private final boolean checkCanEditGroupInfo(Context context) {
        boolean z;
        Member member;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null) {
            return false;
        }
        if (ConversationExtKt.LLIIZ(conversationLJII) && !ConversationExtKt.LLILL(conversationLJII)) {
            z = false;
        } else {
            z = true;
        }
        if ((ConversationExtKt.LJLLILLLL(conversationLJII) || ConversationExtKt.LLILII(conversationLJII)) && (member = conversationLJII.getMember()) != null && member.getRole() == GroupRole.ORDINARY.getValue() && !GroupConfigsManager.LIZ(conversationLJII)) {
            z = false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if ((GroupConfigsManager.LJJJZ(conversationLJII) || GroupConfigsManager.LJJLIIIJL(conversationLJII)) && z) {
            return true;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "不能修改群名称和头像", null, null, 0, false, null, false, 252, null);
        return false;
    }

    private final boolean isGroupValid(Context context) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null) {
            return false;
        }
        if (!conversationLJII.isMember()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "你已被移出群聊,操作失败", null, null, 0, false, null, false, 252, null);
            return false;
        }
        if (conversationLJII.isDissolved()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "本群已被解散,不支持该功能", null, null, 0, false, null, false, 252, null);
            return false;
        }
        if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "群聊已被封禁", null, null, 0, false, null, false, 252, null);
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        String param = getParam("conversation_id");
        if (param == null) {
            return Boolean.FALSE;
        }
        String param2 = getParam("enter_from");
        if (param2 == null) {
            param2 = "";
        }
        if (!isGroupValid(context)) {
            return Boolean.FALSE;
        }
        if (!Intrinsics.areEqual(getParam("edit_group_info_notice"), ProfileManager.VERSION)) {
            C1838840xqJ.LIZIZ.LJFF().LIZJ(context, param, param2, false);
            return Boolean.TRUE;
        }
        if (checkCanEditGroupInfo(context)) {
            C1838840xqJ.LIZIZ.LJFF().LIZJ(context, param, param2, true);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
