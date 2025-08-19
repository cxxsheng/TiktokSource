package com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated;

import X.InterfaceC488820IzV;
import X.InterfaceC488830IzW;
import X.InterfaceC488840IzX;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class HostRelatedService extends ContextService<BdpAppContext> {

    public enum OpenUserProfileError {
        REQUEST_SEC_UID_ERROR,
        SERVER_ERROR
    }

    public abstract void dealUserRelation(JSONObject jSONObject, String str, String str2, InterfaceC488830IzW interfaceC488830IzW);

    public abstract long getUseDuration();

    public abstract void navigateToVideoView(String str, InterfaceC488840IzX interfaceC488840IzX);

    public abstract void openCustomerService(InterfaceC488820IzV interfaceC488820IzV);

    public abstract void openUserProfile(String str, String str2, String str3, ExtendOperateListener<OpenUserProfileError> extendOperateListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostRelatedService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
