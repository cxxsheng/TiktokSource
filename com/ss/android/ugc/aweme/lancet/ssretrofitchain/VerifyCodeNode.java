package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C1280980jKX;
import X.C802800VUl;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;

/* loaded from: classes13.dex */
public class VerifyCodeNode extends ChainNode {

    public static final class ResponseVerifyLancet extends C1280980jKX<Boolean> {
        public Request request;

        @Override // X.C1280980jKX, X.C1280960jKV, X.InterfaceC1280970jKW
        public Boolean onVerifyFail() {
            if (this.request.getUrl().contains("/passport/user/check_email_registered") || this.request.getUrl().contains("/passport/email/register/v2/")) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
                eventMapBuilder.appendParam("status", "2");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_verification_response", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lancet.ssretrofitchain.VerifyCodeNode", "com.ss.android.ugc.aweme.lancet.ssretrofitchain.VerifyCodeNode$ResponseVerifyLancet", "onVerifyFail", "()Ljava/lang/Boolean;", "0");
            }
            return Boolean.FALSE;
        }

        @Override // X.C1280980jKX, X.C1280960jKV, X.InterfaceC1280970jKW
        public Boolean onVerifySuccess() {
            if (this.request.getUrl().contains("/passport/user/check_email_registered") || this.request.getUrl().contains("/passport/email/register/v2/")) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
                eventMapBuilder.appendParam("status", ProfileManager.VERSION);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_verification_response", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lancet.ssretrofitchain.VerifyCodeNode", "com.ss.android.ugc.aweme.lancet.ssretrofitchain.VerifyCodeNode$ResponseVerifyLancet", "onVerifySuccess", "()Ljava/lang/Boolean;", "0");
            }
            return Boolean.TRUE;
        }

        public ResponseVerifyLancet(Request request) {
            this.request = request;
        }
    }

    public VerifyCodeNode(ChainNode chainNode) {
        super(chainNode);
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse ssResponse) {
        ResponseVerifyLancet responseVerifyLancet = new ResponseVerifyLancet(request);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ssr.ver10", "dosel2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(c802800VUl.LIZ.LIZJ) && responseVerifyLancet.verifyByConfig(c802800VUl.LIZ.LIZJ) && responseVerifyLancet.getResult() != null && responseVerifyLancet.getResult().booleanValue()) {
            return new ChainNode.Result(true, true);
        }
        if (responseVerifyLancet.verify(c802800VUl.LIZ.LIZ) && responseVerifyLancet.getResult() != null && responseVerifyLancet.getResult().booleanValue()) {
            return new ChainNode.Result(true, true);
        }
        return ChainManager.IGNORE_RESULT;
    }
}
