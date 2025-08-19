package com.bytedance.im.core.label;

import com.bytedance.im.core.model.Conversation;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes37.dex */
public final class LabelManager$getMuteConversations$task$1 extends Lambda implements Function0<List<? extends Conversation>> {
    public final /* synthetic */ int $limit;
    public final /* synthetic */ long $maxSortOrder;
    public final /* synthetic */ long $minSortOrder;
    public final /* synthetic */ LabelManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelManager$getMuteConversations$task$1(LabelManager labelManager, long j, long j2, int i) {
        super(0);
        this.this$0 = labelManager;
        this.$maxSortOrder = j;
        this.$minSortOrder = j2;
        this.$limit = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ List<? extends Conversation> invoke() {
        return this.this$0.getIMConversationDaoDelegate().getMuteConversations(this.$maxSortOrder, this.$minSortOrder, this.$limit);
    }
}
