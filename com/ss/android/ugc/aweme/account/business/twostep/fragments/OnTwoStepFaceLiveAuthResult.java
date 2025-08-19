package com.ss.android.ugc.aweme.account.business.twostep.fragments;

import X.AbstractC801020VNp;
import X.C0V7K;
import X.C801000VNn;
import X.InterfaceC800920VNf;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OnTwoStepFaceLiveAuthResult implements IAwemeCert.FaceLiveProxyCallback, IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> {
    public static final /* synthetic */ int e = 0;
    public final BaseAccountFlowFragment a;
    public final InterfaceC800920VNf b;
    public final HashMap<String, String> c;
    public AccountStatusViewDialog d;

    public final void LIZ(Single<AbstractC801020VNp> single, String str, Context context) {
        single.doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 319), 97)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this, str, context, 4), 97), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(230), 97));
    }

    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
    public final void onCertResult(final int i, final String str, BaseResult baseResult) {
        final AwemeCertResult awemeCertResult = (AwemeCertResult) baseResult;
        final Context context = this.a.getContext();
        if (context != null) {
            if (awemeCertResult == null) {
                AccountLog.LIZJ("TwoStepAuthListFragment", "flow cert result is null");
                return;
            }
            String str2 = "";
            if (str == null) {
                str = "";
            }
            Single<AbstractC801020VNp> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VNs
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<AbstractC801020VNp> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDetectFaceLiveFinish errCode(");
                    sb.append(i);
                    sb.append(")errMsg(");
                    sb.append(str);
                    sb.append(") ticket(");
                    sb.append(awemeCertResult.getTicket());
                    sb.append(')');
                    AccountLog.LIZJ("TwoStepAuthListFragment", StringBuilderCache.release(sb));
                    String ticket = awemeCertResult.getTicket();
                    if (ticket != null && ticket.length() != 0) {
                        if (awemeCertResult.getCertStatus() != 1) {
                            DmtToast.makeNeutralToast(context, R.string.__res_0x7f112c8d).show();
                            it.onSuccess(new C801010VNo(Integer.valueOf(i), str));
                            return;
                        } else {
                            it.onSuccess(new C801030VNq());
                            return;
                        }
                    }
                    AccountLog.LIZJ("TwoStepAuthListFragment", "ticket is null");
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f116154).show();
                    it.onSuccess(new C801010VNo(Integer.valueOf(i), "ticket is null"));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            String ticket = awemeCertResult.getTicket();
            if (ticket != null) {
                str2 = ticket;
            }
            LIZ(singleCreate, str2, context);
        }
    }

    public OnTwoStepFaceLiveAuthResult(BaseAccountFlowFragment fragment, C0V7K authWay, InterfaceC800920VNf interfaceC800920VNf, HashMap<String, String> authRequestParams) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(authWay, "authWay");
        Intrinsics.checkNotNullParameter(authRequestParams, "authRequestParams");
        this.a = fragment;
        this.b = interfaceC800920VNf;
        this.c = authRequestParams;
    }

    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
    public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
        String str3 = str2;
        Context context = this.a.getContext();
        if (context == null) {
            return;
        }
        Single<AbstractC801020VNp> singleLIZ = C801000VNn.LIZ(i, i2, context, str, str3, "TwoStepAuthListFragment");
        if (str3 == null) {
            str3 = "";
        }
        LIZ(singleLIZ, str3, context);
    }
}
