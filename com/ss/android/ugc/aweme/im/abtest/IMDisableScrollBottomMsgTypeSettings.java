package com.ss.android.ugc.aweme.im.abtest;

import X.C1731290v2q;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_disable_scroll_bottom_msg_type_settings")
/* loaded from: classes6.dex */
public final class IMDisableScrollBottomMsgTypeSettings {

    @Group(isDefault = true)
    public static final MessageTypeData[] LIZ = {new MessageTypeData(1, CollectionsKt__CollectionsKt.mutableListOf(246, 172, 292, 293))};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(155));

    public static boolean LIZ(Message currentMessage) {
        List<Integer> aweType;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        for (MessageTypeData messageTypeData : (MessageTypeData[]) LIZIZ.getValue()) {
            Integer messageType = messageTypeData.getMessageType();
            int msgType = currentMessage.getMsgType();
            if (messageType != null && messageType.intValue() == msgType) {
                List<Integer> aweType2 = messageTypeData.getAweType();
                if (aweType2 != null && !aweType2.isEmpty() && ((aweType = messageTypeData.getAweType()) == null || !aweType.contains(Integer.valueOf(C1731290v2q.LIZJ(currentMessage))))) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
