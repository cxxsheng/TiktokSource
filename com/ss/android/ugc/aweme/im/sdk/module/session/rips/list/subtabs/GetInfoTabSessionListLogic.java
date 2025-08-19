package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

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
public class GetInfoTabSessionListLogic extends LabelTabSessionListLogic {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 10;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean needLabelObserver() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetInfoTabSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean acceptConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (super.acceptConversation(conversation) && ConversationExtKt.LJIIIZ(conversation, "6-已留资") && !ConversationExtKt.LLIILII(conversation)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public Pair<List<Conversation>, Boolean> loadConversations(boolean z) {
        boolean z2;
        List listLIZ = C1861730yRE.LIZ().LIZ(CollectionsKt__CollectionsJVMKt.listOf("6-已留资"), getSortOrder(), getPAGE_SIZE());
        if (listLIZ.size() < getPAGE_SIZE()) {
            z2 = false;
        } else {
            z2 = true;
        }
        return new Pair<>(listLIZ, Boolean.valueOf(z2));
    }
}
