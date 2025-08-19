package com.ss.android.ugc.aweme.openplatform.model;

import X.C0LI7;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.ss.android.ugc.aweme.openplatform.api.model.VerifyObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AuthorizationRequest extends SendAuth$Request {
    public String LIZ;
    public VerifyObject LIZIZ;
    public final Lazy LIZJ;
    public Bundle LIZLLL;
    public C0LI7 LJ;

    public AuthorizationRequest() {
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(226));
        this.LIZLLL = new Bundle();
        this.LJ = new C0LI7();
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public final boolean checkArgs() {
        if (this.clientKey != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.scope);
            sb.append(this.optionalScope0);
            sb.append(this.optionalScope1);
            if (StringBuilderCache.release(sb).length() != 0) {
                return super.checkArgs();
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthorizationRequest(Bundle bundle) {
        this();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        fromBundle(bundle);
    }

    @Override // com.bytedance.sdk.account.common.model.SendAuth$Request, com.bytedance.sdk.account.common.model.BaseReq
    public final void toBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.toBundle(bundle);
        bundle.putString("_aweme_params_verify_scope", GsonUtil.toJson(this.LIZIZ));
        bundle.putString("_aweme_params_template_id", this.LIZ);
        bundle.putBundle("__aweme_open_sdk_params_callback_extra", this.LIZLLL);
        bundle.putString("__aweme_open_sdk_params_open_extra_data", this.LJ.LJII());
    }

    @Override // com.bytedance.sdk.account.common.model.SendAuth$Request, com.bytedance.sdk.account.common.model.BaseReq
    public final void fromBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.fromBundle(bundle);
        this.LIZ = bundle.getString("_aweme_params_template_id");
        String string = bundle.getString("_aweme_params_verify_scope");
        if (string != null) {
            try {
                this.LIZIZ = (VerifyObject) GsonUtil.fromJson(string, VerifyObject.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.mo.aut48", "fbun", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZIZ = new VerifyObject();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Bundle bundle2 = bundle.getBundle("__aweme_open_sdk_params_callback_extra");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        this.LIZLLL = bundle2;
        C0LI7 c0li7LIZLLL = C0LI7.LIZLLL(bundle.getString("__aweme_open_sdk_params_open_extra_data"));
        if (c0li7LIZLLL != null) {
            this.LJ = c0li7LIZLLL;
        }
    }
}
