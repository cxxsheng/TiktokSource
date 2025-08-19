package com.ss.android.ugc.aweme.im.enter;

import X.AbstractC1727630uww;
import X.C1727620uwv;
import X.C1727840uxH;
import X.C1740710vI2;
import X.C1835810xlQ;
import X.C1838840xqJ;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CheckGroupKickoffInterceptorV2 extends AbstractC1727630uww {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckGroupKickoffInterceptorV2(Context context, EnterChatParamsV2 enterChatParams) {
        super(context, enterChatParams);
        Intrinsics.checkNotNullParameter(enterChatParams, "enterChatParams");
    }

    @Override // X.AbstractC1727630uww
    public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) throws Resources.NotFoundException {
        Conversation conversation = c1727620uwv.LIZLLL;
        if (conversation != null && !conversation.isMember()) {
            Context contextLIZJ = this.LIZ;
            if (contextLIZJ == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            String string = contextLIZJ.getResources().getString(R.string.__res_0x7f11424a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1838840xqJ.LIZIZ.quit().LIZLLL(contextLIZJ, string, this.LIZIZ.getConversationId(), new ALambdaS865S0100000_34(c1727620uwv, 729));
            C1727840uxH c1727840uxH = new C1727840uxH();
            c1727840uxH.LIZ = 306;
            c1727840uxH.LIZJ = "被踢后不可进入";
            c1727840uxH.LJII = this.LIZIZ;
            return c1727840uxH;
        }
        return null;
    }
}
