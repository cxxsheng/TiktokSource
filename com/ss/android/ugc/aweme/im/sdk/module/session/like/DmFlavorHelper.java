package com.ss.android.ugc.aweme.im.sdk.module.session.like;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class DmFlavorHelper {
    public final Keva LIZ = Keva.getRepo("dm_guide");
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(663));

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.CharSequence, java.lang.Integer> LIZ(com.bytedance.im.core.model.Conversation r10) {
        /*
            r9 = this;
            com.google.gson.Gson r0 = X.C1743770vMy.LIZ
            r3 = 1
            r2 = 0
            if (r10 == 0) goto L23
            com.bytedance.im.core.model.Message r0 = r10.getLastMessage()
            if (r0 == 0) goto L23
            long r6 = r0.getCreatedAt()
            long r4 = X.C1743770vMy.LJFF(r10)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L23
            r0 = 1
        L19:
            r8 = 0
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty r7 = X.C1743770vMy.LJIIIIZZ(r10)
            if (r7 != 0) goto L25
            return r8
        L23:
            r0 = 0
            goto L19
        L25:
            java.lang.String r6 = r7.getKey()
            if (r6 != 0) goto L2c
            return r8
        L2c:
            X.0vN0 r4 = new X.0vN0
            X.0vN1 r0 = com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty.Companion
            r0.getClass()
            com.bytedance.im.core.model.LocalPropertyItem r5 = new com.bytedance.im.core.model.LocalPropertyItem
            r5.<init>()
            java.lang.String r0 = r7.getKey()
            r5.key = r0
            java.lang.String r0 = r7.getIdempotent_id()
            r5.idempotent_id = r0
            java.lang.Long r0 = r7.getCreate_at()
            r5.create_time = r0
            java.lang.String r0 = r7.getValue()
            r5.value = r0
            java.lang.String r0 = r7.getSender_uid()
            long r0 = com.im.infra.utils.IMExtKt.LJIJ(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.uid = r0
            java.lang.String r0 = r7.getSender_sec_uid()
            r5.sec_uid = r0
            java.lang.String r0 = r7.getMessage_id()
            r5.msgUuid = r0
            r4.<init>(r5, r6)
            com.bytedance.im.core.model.Message r1 = r7.getMessage()
            if (r1 == 0) goto L80
            boolean r0 = r1.isRecalled()
            if (r0 == r3) goto L7f
            boolean r0 = r1.isDeleted()
            if (r0 != r3) goto L80
        L7f:
            return r8
        L80:
            kotlin.Pair r0 = X.C1743770vMy.LIZ(r1, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.like.DmFlavorHelper.LIZ(com.bytedance.im.core.model.Conversation):kotlin.Pair");
    }
}
