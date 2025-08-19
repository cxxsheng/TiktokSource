package com.bytedance.im.core.customer_box.notify.handler;

import com.bytedance.im.core.customer_box.db.CSBDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseNotifyHandler extends CSBDaoProvider {
    public final String a;

    public abstract HandleResult j3(BusinessBoxType businessBoxType, CSBConversationModel cSBConversationModel, NewCSBMessageNotify newCSBMessageNotify);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseNotifyHandler(IMSdkContext context, String name) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
    }
}
