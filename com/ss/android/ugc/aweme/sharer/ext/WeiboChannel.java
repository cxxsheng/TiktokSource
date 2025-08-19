package com.ss.android.ugc.aweme.sharer.ext;

import X.C20673115oE;
import X.C20673515oI;
import android.app.Activity;
import android.content.Context;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.share.WbShareHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.ALambdaS233S0300000_10;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class WeiboChannel extends IntentChannel {
    public final Activity a;

    public WeiboChannel() {
        this(null, null, 3, null);
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830dd;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return "com.sina.weibo";
    }

    @Override // X.InterfaceC1094210eTI
    public int LJIIJ() {
        return R.drawable.__res_0x7f083377;
    }

    @Override // X.InterfaceC1094210eTI
    public String key() {
        return "weibo";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "微博";
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f11b898);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel
    public final boolean LIZ(C20673115oE content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof Activity)) {
            return super.LIZ(content, context);
        }
        WbShareHandler wbShareHandler = new WbShareHandler((Activity) context);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "1462309810";
        }
        WbSdk.install(this.a, new AuthInfo(this.a, (String) callScope.getCallResult().value, "https://api.snssdk.com/auth/login_success/", ""));
        wbShareHandler.registerApp();
        C20673515oI.LIZ(content, context, new ALambdaS233S0300000_10(wbShareHandler, this, content, 3));
        return true;
    }

    public WeiboChannel(Activity activity, String appKey, int i, DefaultConstructorMarker defaultConstructorMarker) {
        activity = (i & 1) != 0 ? null : activity;
        Intrinsics.checkNotNullParameter((i & 2) != 0 ? "1462309810" : appKey, "appKey");
        this.a = activity;
    }
}
