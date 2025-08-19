package com.ss.android.ugc.aweme.im.streak.pet.space;

import X.C1730140v0z;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.client.IMsgBodyBizFilter;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BAccountMsgFilter implements IMsgBodyBizFilter {
    public static volatile BAccountMsgFilter LIZ;

    public static BAccountMsgFilter LIZIZ() {
        if (LIZ == null) {
            synchronized (BAccountMsgFilter.class) {
                if (LIZ == null) {
                    LIZ = new BAccountMsgFilter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.im.core.api.client.IMsgBodyBizFilter
    public final boolean LIZ(MessageBody msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.conversation_id;
        if (str == null || !Intrinsics.areEqual(msg.ext.get("a:b_account_invisible"), ProfileManager.VERSION) || !C1730140v0z.LIZ(str)) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BAccountMsgFilter][b account] filter invisible msg: ");
        sb.append(msg.server_message_id);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return true;
    }
}
