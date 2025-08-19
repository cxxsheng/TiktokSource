package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.AbstractC1860600yPP;
import X.C1861730yRE;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class RubbishTabSessionListLogic extends LabelTabSessionListLogic {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RubbishTabSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean acceptSessionData(AbstractC1860600yPP sessionData) {
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        return super.acceptSessionData(sessionData);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean acceptConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (super.acceptConversation(conversation) && ConversationExtKt.LLIILII(conversation)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public Pair<List<Conversation>, Boolean> loadConversations(boolean z) {
        boolean z2;
        int page_size = getPAGE_SIZE();
        List listLIZ = C1861730yRE.LIZ().LIZ(CollectionsKt__CollectionsJVMKt.listOf("6-无效消息"), getSortOrder(), page_size);
        if ((z || !listLIZ.isEmpty()) && listLIZ.size() >= page_size) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new Pair<>(listLIZ, Boolean.valueOf(z2));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onBind(String id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        super.onBind(id, i);
    }
}
