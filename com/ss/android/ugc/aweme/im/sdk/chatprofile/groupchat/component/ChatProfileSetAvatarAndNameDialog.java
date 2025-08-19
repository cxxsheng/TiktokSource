package com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.component;

import X.C0FYB;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747520vT1;
import X.C1833180xhB;
import X.C1833580xhp;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1833140xh7;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* loaded from: classes31.dex */
public final class ChatProfileSetAvatarAndNameDialog extends BaseChatProfileSetAvatarAndNameDialog {
    public static final C1747520vT1 Companion = new C1747520vT1();

    @JvmStatic
    public static final ChatProfileSetAvatarAndNameDialog newInstance(Conversation conversation, String str, boolean z, boolean z2, boolean z3) {
        Companion.getClass();
        return C1747520vT1.LIZ(conversation, str, z2, z3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog
    public int getLayoutResource() {
        return R.layout.__res_0x7f0d1709;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog, com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.components.BaseChatProfileSetAvatarAndNameDialog
    public void afterChangeAvatar() {
        Activity activityLJ = C1740710vI2.LJ();
        String conversationId = null;
        if ((activityLJ instanceof FragmentActivity) && activityLJ != null) {
            Conversation mConversation = getMConversation();
            if (mConversation != null) {
                conversationId = mConversation.getConversationId();
            }
            changeGroupAvatar(activityLJ, conversationId);
        }
    }

    private final void changeGroupAvatar(Activity activity, String str) {
        Conversation conversationLJII;
        if (str != null && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null) {
            if (ConversationExtKt.LLLFF(conversationLJII)) {
                InterfaceC1833140xh7 interfaceC1833140xh7 = (InterfaceC1833140xh7) new C1833580xhp(activity, conversationLJII).e.getValue();
                PlatformAbility.LIZIZ.getProfile().LJJIIJZLJL();
                interfaceC1833140xh7.LJIIJ(14);
                C1833180xhB.LIZ(conversationLJII, "change_group_profile_pic");
                return;
            }
            C0FYB.LIZ(activity, str, Boolean.FALSE);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", str);
            C1866710yZG.LJFF("chat_logo_click", c1849320y7D.builder());
        }
    }
}
