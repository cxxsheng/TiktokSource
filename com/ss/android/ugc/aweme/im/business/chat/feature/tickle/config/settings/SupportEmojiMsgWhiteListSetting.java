package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings;

import X.C1731290v2q;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.MessageTypeData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_match_emotions_notice_types")
/* loaded from: classes6.dex */
public final class SupportEmojiMsgWhiteListSetting {

    @Group(isDefault = true)
    public static final MessageTypeData[] LIZ = {new MessageTypeData(1, CollectionsKt__CollectionsKt.mutableListOf(292))};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(202));

    public static boolean LIZ(Message message) {
        List<Integer> aweType;
        MessageTypeData[] messageTypeDataArr = (MessageTypeData[]) LIZIZ.getValue();
        int length = messageTypeDataArr.length;
        int i = 0;
        while (true) {
            Integer numValueOf = null;
            if (i >= length) {
                return false;
            }
            MessageTypeData messageTypeData = messageTypeDataArr[i];
            Integer messageType = messageTypeData.getMessageType();
            if (message != null) {
                numValueOf = Integer.valueOf(message.getMsgType());
            }
            if (Intrinsics.areEqual(messageType, numValueOf)) {
                List<Integer> aweType2 = messageTypeData.getAweType();
                if (aweType2 != null && !aweType2.isEmpty() && ((aweType = messageTypeData.getAweType()) == null || !aweType.contains(Integer.valueOf(C1731290v2q.LIZJ(message))))) {
                    return false;
                }
                return true;
            }
            i++;
        }
    }
}
