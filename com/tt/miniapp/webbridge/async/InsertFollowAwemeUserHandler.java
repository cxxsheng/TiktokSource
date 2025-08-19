package com.tt.miniapp.webbridge.async;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InsertFollowAwemeUserHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        final JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(this.mArgs);
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        BCAuthHelper bCAuthHelper = new BCAuthHelper(appContext);
        String apiName = getApiName();
        Intrinsics.checkNotNullExpressionValue(apiName, "apiName");
        bCAuthHelper.checkBCAuthForUidWithSuffixBackup(apiName, jSONObjectSafeToJsonObj.optString("awemeId"), new Function4<String, String, Boolean, String, Unit>() { // from class: com.tt.miniapp.webbridge.async.InsertFollowAwemeUserHandler.act.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Boolean bool, String str3) throws JSONException {
                String uid = str;
                String secUid = str2;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                JSONObject jSONObject = jSONObjectSafeToJsonObj;
                jSONObject.putOpt("uid", uid);
                jSONObject.putOpt("secUid", secUid);
                jSONObject.putOpt("openId", str3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("params: ");
                sb.append(jSONObjectSafeToJsonObj);
                BdpLogger.i("InsertFollowAwemeUserHandler", StringBuilderCache.release(sb));
                BdpPool.postMain(new ALambdaS536S0200000_11(this, jSONObjectSafeToJsonObj, 149));
                return Unit.INSTANCE;
            }
        }, new ALambdaS842S0100000_11(this, 690), new ALambdaS895S0100000_11(this, 158), new ALambdaS842S0100000_11(this, 691), new ALambdaS842S0100000_11(this, 692), new ALambdaS842S0100000_11(this, 693), new ALambdaS895S0100000_11(this, 159));
        String strEmpty = CharacterUtils.empty();
        Intrinsics.checkNotNullExpressionValue(strEmpty, "empty()");
        return strEmpty;
    }
}
