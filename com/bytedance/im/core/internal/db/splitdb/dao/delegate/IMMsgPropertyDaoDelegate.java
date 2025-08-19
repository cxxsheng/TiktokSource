package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20428814pv;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMsgPropertyDaoDelegate extends BaseDaoDelegate implements InterfaceC20428814pv {
    @Override // X.InterfaceC20428814pv
    public final int LJJIJLIJ() {
        return u3().LJJIJLIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgPropertyDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20428814pv
    public final void injectMessageProperties(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        u3().injectMessageProperties(message);
    }

    @Override // X.InterfaceC20428814pv
    public final void v0(LocalPropertyItem localPropertyItem, String str) {
        u3().updatePropertySending(localPropertyItem);
    }

    @Override // X.InterfaceC20428814pv
    public final LocalPropertyItem LLJZ(String str, LocalPropertyItem localPropertyItem, boolean z) {
        return u3().updateSendingProperty(localPropertyItem, z);
    }
}
