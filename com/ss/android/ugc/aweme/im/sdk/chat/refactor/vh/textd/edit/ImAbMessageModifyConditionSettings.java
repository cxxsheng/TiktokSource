package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit;

import X.C0FQE;
import X.C966430b9C;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_msg_modify_config_settings")
/* loaded from: classes29.dex */
public final class ImAbMessageModifyConditionSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final C966430b9C LIZ = new C966430b9C();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(620));

    public static C966430b9C LIZ() {
        return (C966430b9C) LIZIZ.getValue();
    }

    public static boolean LIZIZ(Conversation conversation) {
        if (conversation == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start check support edit ");
        sb.append(conversation.getConversationId());
        IMLog.i(StringBuilderCache.release(sb));
        if (conversation.isConsultChat()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(conversation.getConversationId());
            sb2.append(" is consult, edit not support");
            IMLog.i(StringBuilderCache.release(sb2));
            return false;
        }
        if (conversation.isThreadChat()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            sb3.append(conversation.getConversationId());
            sb3.append(" is ThreadChat, edit not support");
            IMLog.i(StringBuilderCache.release(sb3));
            return false;
        }
        if (conversation.isSingleChat()) {
            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "edit_support");
            if (iMUserLJIJJLI == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(' ');
                sb4.append(conversation.getConversationId());
                sb4.append(" user not found, edit not support");
                IMLog.i(StringBuilderCache.release(sb4));
                return false;
            }
            if (iMUserLJIJJLI.isEnterprise()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(' ');
                sb5.append(conversation.getConversationId());
                sb5.append(" user is enterprise, edit not support");
                IMLog.i(StringBuilderCache.release(sb5));
                return false;
            }
            if (IMUser.Companion.fromUser(C0FQE.LIZIZ()).isEnterprise()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(' ');
                sb6.append(conversation.getConversationId());
                sb6.append(" I am enterprise, edit not support");
                IMLog.i(StringBuilderCache.release(sb6));
                return false;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(' ');
            sb7.append(conversation.getConversationId());
            sb7.append(" single chat follow each other, edit support");
            IMLog.i(StringBuilderCache.release(sb7));
            return true;
        }
        if (conversation.isGroupChat()) {
            if (IMUser.Companion.fromUser(C0FQE.LIZIZ()).isEnterprise()) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(' ');
                sb8.append(conversation.getConversationId());
                sb8.append(" I am enterprise, edit not support");
                IMLog.i(StringBuilderCache.release(sb8));
                return false;
            }
            String strLJJJJ = ConversationExtKt.LJJJJ(conversation);
            List<String> listLIZJ = LIZ().LIZJ();
            if (listLIZJ != null && listLIZJ.contains(strLJJJJ)) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(' ');
                sb9.append(conversation.getConversationId());
                sb9.append(" group chat type ");
                sb9.append(ConversationExtKt.LJJJJ(conversation));
                sb9.append(", edit support");
                IMLog.i(StringBuilderCache.release(sb9));
                return true;
            }
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(' ');
        sb10.append(conversation.getConversationId());
        sb10.append(" default, edit not support");
        IMLog.i(StringBuilderCache.release(sb10));
        return false;
    }
}
