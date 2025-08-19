package com.ss.android.ugc.aweme.im.streak.pet.space;

import com.bytedance.ies.im.core.api.client.IMsgBodyBizFilter;

/* loaded from: classes29.dex */
public final class StreakMsgFilter implements IMsgBodyBizFilter {
    public static volatile StreakMsgFilter LIZ;

    public static StreakMsgFilter LIZIZ() {
        if (LIZ == null) {
            synchronized (StreakMsgFilter.class) {
                if (LIZ == null) {
                    LIZ = new StreakMsgFilter();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x013c, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r10, java.lang.Boolean.FALSE)) == false) goto L63;
     */
    @Override // com.bytedance.ies.im.core.api.client.IMsgBodyBizFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.im.core.proto.MessageBody r21) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.space.StreakMsgFilter.LIZ(com.bytedance.im.core.proto.MessageBody):boolean");
    }
}
