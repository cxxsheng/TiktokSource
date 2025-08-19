package com.ss.android.ugc.aweme.im.abtest;

import X.C0FQE;
import X.C0UUE;
import X.C1723450uqC;
import X.C522410KUa;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_report_message_optimize_configs_unsocial")
/* loaded from: classes29.dex */
public final class IMAbReportServiceSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final C0UUE LIZ = new C0UUE(true, true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 5, 18, 22, 24, 25}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(164));

    @JvmStatic
    public static final boolean LIZ(Conversation conversation) {
        if (conversation != null && conversation.isConsultChat() && ((C0UUE) LIZIZ.getValue()).LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(Conversation conversation) {
        if (conversation == null || !conversation.isGroupChat()) {
            return false;
        }
        int iLIZIZ = C522410KUa.LIZIZ(0, ConversationExtKt.LJJJJ(conversation));
        List<Integer> listLIZIZ = ((C0UUE) LIZIZ.getValue()).LIZIZ();
        if (listLIZIZ != null && listLIZIZ.contains(Integer.valueOf(iLIZIZ))) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(IMUser iMUser, String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (!LIZ(conversationLJII) && !LIZJ(conversationLJII, iMUser) && !LIZIZ(conversationLJII)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Conversation conversation, IMUser iMUser) {
        if (iMUser != null && conversation != null && conversation.isSingleChat() && !ConversationExtKt.LLJJIJIL(conversation)) {
            if (iMUser.isEnterprise()) {
                return ((C0UUE) LIZIZ.getValue()).LIZ();
            }
            if (IMUser.Companion.fromUser(C0FQE.LIZIZ()).isEnterprise()) {
                return ((C0UUE) LIZIZ.getValue()).LIZLLL();
            }
        }
        return false;
    }
}
