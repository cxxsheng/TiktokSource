package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.ConversationApplyInfo;
import java.util.List;

/* loaded from: classes6.dex */
public class ConversationAuditListResult {
    public final long LIZ;
    public final List<ConversationApplyInfo> LIZIZ;
    public final boolean LIZJ;

    public ConversationAuditListResult(long j, List<ConversationApplyInfo> list, boolean z) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = z;
    }
}
