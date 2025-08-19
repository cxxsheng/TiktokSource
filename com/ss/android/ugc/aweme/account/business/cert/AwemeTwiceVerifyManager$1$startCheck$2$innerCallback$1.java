package com.ss.android.ugc.aweme.account.business.cert;

import X.C801000VNn;
import X.InterfaceC801120VNz;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyManager;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S2300000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1 implements IAwemeCert.FaceLiveProxyCallback {
    public final /* synthetic */ AwemeTwiceVerifyManager.AnonymousClass1 a;
    public final /* synthetic */ InterfaceC801120VNz b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1(String str, String str2, Activity activity, AwemeTwiceVerifyManager.AnonymousClass1 anonymousClass1, InterfaceC801120VNz interfaceC801120VNz) {
        this.a = anonymousClass1;
        this.b = interfaceC801120VNz;
        this.c = activity;
        this.d = str;
        this.e = str2;
    }

    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
    public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetectFaceLiveFinish errCode(");
        sb.append(i);
        sb.append(") httpCode(");
        sb.append(i2);
        sb.append(") errMsg(");
        sb.append(str);
        sb.append(") ticket(");
        sb.append(str2);
        sb.append(')');
        CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
        if (i == -10000) {
            CrashlyticsWrapper.log(6, "AwemeTwiceVerifyManager", "plugin not install for first install");
            AwemeTwiceVerifyManager.AnonymousClass1 anonymousClass1 = this.a;
            InterfaceC801120VNz interfaceC801120VNz = this.b;
            anonymousClass1.getClass();
            AwemeTwiceVerifyManager.AnonymousClass1.LIZJ(interfaceC801120VNz);
            return;
        }
        Activity context = this.c;
        AccountProxyService.get().twoStepVerificationService().getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C801000VNn.LIZ(i, i2, context, str, str2, "AwemeTwiceVerifyManager").subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS10S2300000_19(this, this.d, str2, this.b, this.c, 0), 40), new AConsumerS106S0100000_19(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1$onDetectFaceLiveFinish$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.catchException(new RuntimeException(th));
                return Unit.INSTANCE;
            }
        }, 40));
    }
}
