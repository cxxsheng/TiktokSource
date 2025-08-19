package com.bytedance.im.core.customer_box.notify;

import com.bytedance.im.core.customer_box.manager.BoxTempVersionManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangeManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangerFactory;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxNotifyContinueUtil extends BoxBaseNotifyUtils {
    public final Lazy b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxNotifyContinueUtil(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 39));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 40));
    }

    @Override // com.bytedance.im.core.customer_box.notify.BoxBaseNotifyUtils
    public final void h3(BusinessBoxType boxType, NewCSBMessageNotify notify) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        BoxVersionRangeManager boxVersionRangeManagerG3 = ((BoxVersionRangerFactory) this.c.getValue()).g3(boxType);
        int iI3 = boxVersionRangeManagerG3.i3(notify.previous_conversation_version);
        TempVersionRangeManager.ProcessingVersion processingVersionI3 = ((BoxTempVersionManager) this.b.getValue()).g3(boxType).i3(notify.conversation_version);
        if (iI3 != -1) {
            Long conversation_version = notify.conversation_version;
            Intrinsics.checkNotNullExpressionValue(conversation_version, "conversation_version");
            boxVersionRangeManagerG3.k3(iI3, conversation_version.longValue());
        } else if (processingVersionI3 != null) {
            boxVersionRangeManagerG3.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
        }
        boxVersionRangeManagerG3.j3();
        boxVersionRangeManagerG3.q3(boxType.LIZIZ);
    }
}
