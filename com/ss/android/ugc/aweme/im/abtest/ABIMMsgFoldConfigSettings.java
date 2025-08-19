package com.ss.android.ugc.aweme.im.abtest;

import X.C1723450uqC;
import X.C1731290v2q;
import X.C319750CYo;
import X.C549401yL;
import X.C785040Uk7;
import X.C785050Uk8;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_msg_fold_config")
/* loaded from: classes13.dex */
public final class ABIMMsgFoldConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C319750CYo LIZ;
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        C319750CYo c319750CYo = (C319750CYo) LIZIZ.getValue();
        if (c319750CYo != null) {
            return Intrinsics.areEqual(c319750CYo.LIZ(), Boolean.TRUE);
        }
        return false;
    }

    static {
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        LIZ = new C319750CYo(bool, bool2, CollectionsKt__CollectionsJVMKt.listOf(new C785040Uk7(null, CollectionsKt__CollectionsKt.arrayListOf(new C549401yL(1001, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100140, 100150, 100100, 100128, 100111}))), CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(IMEnum.ConversationType.GROUP_CHAT)), null, bool2, 3, Boolean.FALSE, Boolean.TRUE, Boolean.TRUE, new C785050Uk8("等 %s 位新成员加入了群聊", FillingType.PASSIVE_USER.getValue(), 3))));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(666));
    }

    public static boolean LIZJ(Message msg) {
        Boolean boolLIZJ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C785040Uk7 c785040Uk7LJ = LJ(msg);
        if (c785040Uk7LJ != null && (boolLIZJ = c785040Uk7LJ.LIZJ()) != null) {
            return boolLIZJ.booleanValue();
        }
        return true;
    }

    public static boolean LIZLLL(Message msg) {
        Boolean boolLIZLLL;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C785040Uk7 c785040Uk7LJ = LJ(msg);
        if (c785040Uk7LJ != null && (boolLIZLLL = c785040Uk7LJ.LIZLLL()) != null) {
            return boolLIZLLL.booleanValue();
        }
        return true;
    }

    public static C785040Uk7 LJ(Message message) {
        List<C785040Uk7> listLIZJ;
        List<Integer> listLIZ;
        C319750CYo c319750CYo = (C319750CYo) LIZIZ.getValue();
        Object obj = null;
        if (c319750CYo == null || (listLIZJ = c319750CYo.LIZJ()) == null) {
            return null;
        }
        loop0: for (Object obj2 : listLIZJ) {
            List<C549401yL> listLJIIIZ = ((C785040Uk7) obj2).LJIIIZ();
            if (listLJIIIZ != null && (!(listLJIIIZ instanceof Collection) || !listLJIIIZ.isEmpty())) {
                for (C549401yL c549401yL : listLJIIIZ) {
                    Integer numLIZIZ = c549401yL.LIZIZ();
                    int msgType = message.getMsgType();
                    if (numLIZIZ != null && numLIZIZ.intValue() == msgType && ((listLIZ = c549401yL.LIZ()) == null || listLIZ.isEmpty() || c549401yL.LIZ().contains(Integer.valueOf(C1731290v2q.LIZJ(message))))) {
                        obj = obj2;
                        break loop0;
                    }
                }
            }
        }
        return (C785040Uk7) obj;
    }

    public static Boolean LIZIZ(Message msg, String str) {
        C785040Uk7 c785040Uk7LJ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!LJFF(msg, str) || (c785040Uk7LJ = LJ(msg)) == null) {
            return null;
        }
        return c785040Uk7LJ.LIZIZ();
    }

    public static boolean LJFF(Message msg, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!LIZ()) {
            return false;
        }
        C785040Uk7 c785040Uk7LJ = LJ(msg);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            if (c785040Uk7LJ == null) {
                return false;
            }
            if (c785040Uk7LJ.LIZ() != null) {
                List<Integer> listLIZ = c785040Uk7LJ.LIZ();
                if (conversationLJII != null) {
                    numValueOf = Integer.valueOf(conversationLJII.getConversationType());
                }
                if (!CollectionsKt___CollectionsKt.contains(listLIZ, numValueOf)) {
                    return false;
                }
            }
            List<String> listLJIIIIZZ = c785040Uk7LJ.LJIIIIZZ();
            if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty() && !CollectionsKt___CollectionsKt.contains(c785040Uk7LJ.LJIIIIZZ(), ConversationExtKt.LJJJI(conversationLJII))) {
                return false;
            }
        } else {
            if (c785040Uk7LJ == null) {
                return false;
            }
            if (c785040Uk7LJ.LIZ() != null) {
                List<Integer> listLIZ2 = c785040Uk7LJ.LIZ();
                if (conversationLJII != null) {
                    numValueOf = Integer.valueOf(conversationLJII.getConversationType());
                }
                if (!CollectionsKt___CollectionsKt.contains(listLIZ2, numValueOf)) {
                    return false;
                }
            }
        }
        return true;
    }
}
