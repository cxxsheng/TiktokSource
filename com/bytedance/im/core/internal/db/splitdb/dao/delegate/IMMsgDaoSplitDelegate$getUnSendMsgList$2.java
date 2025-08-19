package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public final class IMMsgDaoSplitDelegate$getUnSendMsgList$2 extends Lambda implements Function2<Message, Message, Integer> {
    public static final IMMsgDaoSplitDelegate$getUnSendMsgList$2 INSTANCE = new IMMsgDaoSplitDelegate$getUnSendMsgList$2();

    public IMMsgDaoSplitDelegate$getUnSendMsgList$2() {
        super(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ java.lang.Integer invoke(com.bytedance.im.core.model.Message r7, com.bytedance.im.core.model.Message r8) {
        /*
            r6 = this;
            com.bytedance.im.core.model.Message r7 = (com.bytedance.im.core.model.Message) r7
            com.bytedance.im.core.model.Message r8 = (com.bytedance.im.core.model.Message) r8
            long r3 = r7.getRowId()
            long r1 = r8.getRowId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 1
            if (r0 > 0) goto L36
            long r3 = r7.getRowId()
            long r1 = r8.getRowId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            long r3 = r7.getCreatedAt()
            long r1 = r8.getCreatedAt()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L36
            long r3 = r7.getCreatedAt()
            long r1 = r8.getCreatedAt()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            r5 = 0
        L36:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            return r0
        L3b:
            r5 = -1
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate$getUnSendMsgList$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
