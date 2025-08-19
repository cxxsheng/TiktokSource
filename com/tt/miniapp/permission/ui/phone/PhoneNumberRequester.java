package com.tt.miniapp.permission.ui.phone;

import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsPhoneNumberRequester;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PhoneNumberRequester extends AbsPhoneNumberRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() throws ReqParamError {
        String str = AccountHelper.INSTANCE.getUserInfo("").sessionId;
        if (str != null) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
