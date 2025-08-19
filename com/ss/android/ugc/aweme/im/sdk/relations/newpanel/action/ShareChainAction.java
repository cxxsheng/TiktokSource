package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.action;

import X.C1723450uqC;
import X.C1748520vUd;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ShareAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareChainAction extends ChainAction {
    public final ActionChain LIZLLL;
    public final Context LJ;
    public final ShareParams LJFF;

    @Override // com.ss.android.ugc.aweme.im.picker.ChainAction
    public final void LIZ(int i, Map<String, String> formalChainParams) {
        IMContact iMContactLIZIZ;
        Intrinsics.checkNotNullParameter(formalChainParams, "formalChainParams");
        this.LIZIZ = i;
        if (this.LJFF == null) {
            this.LIZLLL.LIZLLL(i, this);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(formalChainParams.get("cid"));
        if (conversationLJII != null && (iMContactLIZIZ = C1748520vUd.LIZIZ(conversationLJII, "ShareChainAction")) != null) {
            this.LJFF.b = CollectionsKt__CollectionsKt.mutableListOf(iMContactLIZIZ);
        }
        ShareParams shareParams = this.LJFF;
        if (shareParams.b == null) {
            this.LIZLLL.LIZLLL(i, this);
            return;
        }
        ShareAction.LIZIZ(this.LJ, shareParams, new ALambdaS973S0100000_36(this, 32));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(formalChainParams);
        this.LIZJ.invoke(linkedHashMap, Boolean.FALSE);
    }

    public /* synthetic */ ShareChainAction(ActionChain actionChain, Context context, ShareParams shareParams) {
        this(actionChain, context, shareParams, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareChainAction(ActionChain chain, Context context, ShareParams shareParams, Long l) {
        super(chain, l);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = chain;
        this.LJ = context;
        this.LJFF = shareParams;
    }
}
