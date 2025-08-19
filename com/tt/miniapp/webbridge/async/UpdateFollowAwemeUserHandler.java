package com.tt.miniapp.webbridge.async;

import X.C0JQ4;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UpdateFollowAwemeUserHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        JSONObject jSONObject = new JSONObject(this.mArgs);
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        BCAuthHelper bCAuthHelper = new BCAuthHelper(appContext);
        String apiName = getApiName();
        Intrinsics.checkNotNullExpressionValue(apiName, "apiName");
        bCAuthHelper.checkBCAuthForUidWithoutSuffixBackup(apiName, jSONObject.optString("awemeId"), new ALambdaS587S0200000_11(jSONObject, this, 271), new ALambdaS842S0100000_11(this, 694), new ALambdaS842S0100000_11(this, 695), new ALambdaS842S0100000_11(this, 696), new ALambdaS895S0100000_11(this, BalanceExecutionNormalLow.ID));
        String strEmpty = CharacterUtils.empty();
        Intrinsics.checkNotNullExpressionValue(strEmpty, "empty()");
        return strEmpty;
    }
}
