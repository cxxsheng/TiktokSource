package com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.component;

import X.C1834820xjp;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.BaseChatProfileGroupChatRenameDialog;
import kotlin.jvm.JvmStatic;

/* loaded from: classes31.dex */
public final class ChatProfileGroupChatRenameDialog extends BaseChatProfileGroupChatRenameDialog {
    public static final C1834820xjp Companion = new C1834820xjp();

    @JvmStatic
    public static final ChatProfileGroupChatRenameDialog newInstance(Conversation conversation, int i, String str, String str2) {
        Companion.getClass();
        return C1834820xjp.LIZ(conversation, i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.BaseChatProfileGroupChatRenameDialog
    public int getLayoutResource() {
        return R.layout.__res_0x7f0d18c3;
    }
}
