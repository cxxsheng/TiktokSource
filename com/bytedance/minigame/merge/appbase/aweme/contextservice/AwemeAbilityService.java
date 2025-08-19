package com.bytedance.minigame.merge.appbase.aweme.contextservice;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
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

    public abstract void requestOpenAuth(JSONObject jSONObject, ExtendDataFetchListenerWrapper<AuthResult, AuthFailType> extendDataFetchListenerWrapper);

    public static final class AuthResult {
        public final String authCode;
        public final List<String> grantPermissions;

        private Object[] getObjects() {
            return new Object[]{this.authCode, this.grantPermissions};
        }

        public final AuthResult copy(String authCode, List<String> grantPermissions) {
            Intrinsics.checkNotNullParameter(authCode, "authCode");
            Intrinsics.checkNotNullParameter(grantPermissions, "grantPermissions");
            return new AuthResult(authCode, grantPermissions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AuthResult) {
                return CheckNpe.checkEqual(((AuthResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AwemeAbilityService$AuthResult:%s,%s", getObjects());
        }

        public final String getAuthCode() {
            return this.authCode;
        }

        public final List<String> getGrantPermissions() {
            return this.grantPermissions;
        }

        public AuthResult(String authCode, List<String> grantPermissions) {
            Intrinsics.checkNotNullParameter(authCode, "authCode");
            Intrinsics.checkNotNullParameter(grantPermissions, "grantPermissions");
            this.authCode = authCode;
            this.grantPermissions = grantPermissions;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeAbilityService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
