package com.ss.android.ugc.aweme.im.sdk.module.session.expire;

import X.C1858310yLi;
import X.C1858320yLj;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_ab_session_expire")
/* loaded from: classes31.dex */
public final class IMABSessionExpired {

    @Group(isDefault = true, value = "线上对照")
    public static final C1858310yLi LIZ = new C1858310yLi(new C1858320yLj(7, 5, 10, true), new C1858320yLj(7, 5, 10, true), new C1858320yLj(7, 0, 0, false));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(556));

    public static C1858310yLi LIZIZ() {
        return (C1858310yLi) LIZIZ.getValue();
    }

    public static boolean LIZ(Conversation conversation) {
        Map<String, String> ext;
        String str;
        String str2;
        if (conversation == null || conversation.isSingleChat() || !conversation.isGroupChat()) {
            return false;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_create_type")) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 50) {
                if (iHashCode != 53) {
                    if (iHashCode == 1570) {
                        str2 = "13";
                    }
                } else {
                    str2 = "5";
                }
            } else {
                str2 = "2";
            }
            str.equals(str2);
        }
        return true;
    }
}
