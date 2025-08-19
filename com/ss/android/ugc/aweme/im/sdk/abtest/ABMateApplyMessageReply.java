package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MateApplyInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("ab_im_mate_apply_message_reply")
/* loaded from: classes6.dex */
public final class ABMateApplyMessageReply {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(288));

    public static boolean LIZ(HalfFastReplyInfo halfFastReplyInfo) {
        ExternalRefInfo externalRef;
        MateApplyInfo mateApplyInfo;
        List<String> applyMessages;
        if (halfFastReplyInfo == null) {
            return false;
        }
        if (((Boolean) LIZ.getValue()).booleanValue() && (externalRef = halfFastReplyInfo.getExternalRef()) != null && (mateApplyInfo = externalRef.getMateApplyInfo()) != null) {
            if (mateApplyInfo.getApplyMessages() == null || !(!r0.isEmpty()) || (applyMessages = mateApplyInfo.getApplyMessages()) == null) {
                return false;
            }
            if (!(applyMessages instanceof Collection) || !applyMessages.isEmpty()) {
                Iterator<T> it = applyMessages.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).length() <= 0) {
                        return false;
                    }
                }
            }
            String applyName = mateApplyInfo.getApplyName();
            if (applyName == null || applyName.length() <= 0 || mateApplyInfo.getApplyUid() == null) {
                return false;
            }
        }
        return true;
    }
}
