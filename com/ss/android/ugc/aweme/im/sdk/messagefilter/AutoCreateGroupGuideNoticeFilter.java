package com.ss.android.ugc.aweme.im.sdk.messagefilter;

import X.AbstractC1866800yZP;
import X.C1754270vdu;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public final class AutoCreateGroupGuideNoticeFilter extends AbstractC1866800yZP {
    public static final Lazy<String> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(551));
    public final int LIZJ = 1;
    public final int LIZLLL = 0;

    @Override // X.AbstractC1866800yZP
    public final int LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1866800yZP
    public final Integer LIZ() {
        return Integer.valueOf(this.LIZLLL);
    }

    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        if (message == null || message.getMsgType() != this.LIZJ) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        BaseContent baseContent = (BaseContent) contentObj;
        if (baseContent == null || baseContent.getType() != LIZ().intValue() || !(baseContent instanceof SystemContent)) {
            return false;
        }
        return StringsKt__StringsJVMKt.equals$default(((SystemContent) baseContent).getTips(), LJ.getValue(), false, 2, null);
    }
}
