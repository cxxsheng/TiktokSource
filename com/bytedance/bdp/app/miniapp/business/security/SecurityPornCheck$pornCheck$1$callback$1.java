package com.bytedance.bdp.app.miniapp.business.security;

import X.C474650Ice;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecurityPornCheck$pornCheck$1$callback$1 implements TaskResultCallback {
    public final /* synthetic */ C474650Ice LIZ;
    public final /* synthetic */ double LIZIZ;
    public final /* synthetic */ PuppetValue<C474650Ice> LIZJ;

    public SecurityPornCheck$pornCheck$1$callback$1(C474650Ice c474650Ice, double d, PuppetValue<C474650Ice> puppetValue) {
        this.LIZ = c474650Ice;
        this.LIZIZ = d;
        this.LIZJ = puppetValue;
    }

    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    public final void onResult(final boolean z, final StrategyError strategyError, final JSONObject jSONObject, final JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
        final C474650Ice c474650Ice = this.LIZ;
        final double d = this.LIZIZ;
        final PuppetValue<C474650Ice> puppetValue = this.LIZJ;
        BdpPool.runOnAsyncIfMain(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck$pornCheck$1$callback$1$onResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                long jValueOf;
                float fOptDouble;
                boolean z2;
                String summary;
                String str;
                JSONObject jSONObjectOptJSONObject;
                C474650Ice c474650Ice2 = c474650Ice;
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    jValueOf = Long.valueOf(jSONObject3.optLong("algorithm_duration", -1L));
                } else {
                    jValueOf = -1L;
                }
                c474650Ice2.LJIIIIZZ = jValueOf;
                boolean z3 = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("「色情检测」outputData = ");
                sb.append(jSONObject);
                BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb));
                JSONObject jSONObjectPut = new JSONObject().put("threshold", String.valueOf(d));
                C474650Ice c474650Ice3 = c474650Ice;
                c474650Ice3.LJ = jSONObjectPut;
                String strValueOf = String.valueOf(jSONObject);
                c474650Ice3.getClass();
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c474650Ice3.LJFF = strValueOf;
                JSONObject jSONObject4 = jSONObject;
                if (jSONObject4 != null && (jSONObjectOptJSONObject = jSONObject4.optJSONObject("rst")) != null) {
                    fOptDouble = (float) jSONObjectOptJSONObject.optDouble("confidence");
                } else {
                    fOptDouble = -1.0f;
                }
                if (z && fOptDouble >= 0.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C474650Ice c474650Ice4 = c474650Ice;
                c474650Ice4.LIZIZ = z2;
                StrategyError strategyError2 = strategyError;
                if (strategyError2 == null || (summary = strategyError2.getSummary()) == null) {
                    summary = "";
                }
                c474650Ice4.LJI = summary;
                if (z2) {
                    jSONObjectPut.put("value", String.valueOf(fOptDouble));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("「色情检测」模型执行成功，得分 = ");
                    sb2.append(fOptDouble);
                    BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb2));
                    if (fOptDouble < d) {
                        z3 = false;
                    }
                    C474650Ice c474650Ice5 = c474650Ice;
                    c474650Ice5.LIZJ = z3;
                    if (z3) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    c474650Ice5.getClass();
                    c474650Ice5.LIZLLL = str;
                } else {
                    BdpLogger.i("PICS_CHECK", "「色情检测」模型执行失败");
                }
                puppetValue.resume(c474650Ice);
                return Unit.INSTANCE;
            }
        });
    }
}
