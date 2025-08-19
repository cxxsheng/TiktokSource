package com.bytedance.bdp.app.miniapp.se.contextservice.aweme;

import X.C1800600wqd;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AwemeAbilityService extends ContextService<BdpAppContext> {

    public enum AuthFailType {
        CANCEL,
        LOGIN_FAIL,
        REQUEST_AUTH_TICKET_FAIL,
        REQUEST_AUTH_SCOPE_INFO_FAIL,
        REQUEST_NO_USAGE_SCOPE,
        REQUEST_AUTH_CODE_FAIL
    }

    public abstract void requestOpenAuth(JSONObject jSONObject, ExtendDataFetchListenerWrapper<C1800600wqd, AuthFailType> extendDataFetchListenerWrapper);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeAbilityService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
