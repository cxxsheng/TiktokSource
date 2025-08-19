package com.ss.android.ugc.aweme.commercialize.pitaya.controller;

import X.C13DR;
import X.C146D;
import X.C1569790qqM;
import X.C1673830tYA;
import X.C191Y;
import X.C19B6;
import X.C20262514Aa;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ClientCtrAdjustSecondsAB;
import com.ss.android.ugc.aweme.commercialize.service.preload.clientmodel.FeedAdCTRModelOnBindIgnorePreloadAB;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0301000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CtrModelController implements C19B6 {
    public C191Y LIZ;

    @Override // X.C19B6
    public final void clear() {
    }

    public final void LIZIZ(boolean z, JSONObject jSONObject, Aweme aweme, C146D c146d) {
        final double dOptDouble;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model response: ");
        sb.append(jSONObject);
        C20262514Aa.LIZIZ("CLIENT_CTR", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            dOptDouble = jSONObject.optDouble("result");
        } else {
            dOptDouble = -1.0d;
        }
        if (z && ClientCtrAdjustSecondsAB.LIZ().LIZ() && dOptDouble >= ClientCtrAdjustSecondsAB.LIZ().LIZLLL()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS74S0301000_44(this, aweme, ClientCtrAdjustSecondsAB.LIZ().LIZJ(), c146d, 1));
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.CtrModelController$handleCTRModelResultCallback$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1673830tYA<Double> c1673830tYA;
                C191Y c191y = this.this$0.LIZ;
                if (c191y != null && (c1673830tYA = c191y.b) != null) {
                    c1673830tYA.setValue(Double.valueOf(dOptDouble));
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C19B6
    public final void LIZ(final C146D provider, final Aweme aweme, String modelName, Function1 result) throws JSONException {
        long jLongValue;
        Long creativeId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(result, "result");
        Fragment fragment = provider.getFragment();
        if (fragment != null) {
            this.LIZ = C1569790qqM.LIZ(fragment);
        }
        if (!((Boolean) FeedAdCTRModelOnBindIgnorePreloadAB.LIZ.getValue()).booleanValue()) {
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            if (C13DR.LIZIZ(aid)) {
                C20262514Aa.LIZIZ("CLIENT_CTR", "hit ctr model preload cache");
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                JSONObject jSONObjectLIZ = C13DR.LIZ(str);
                if (jSONObjectLIZ != null) {
                    LIZIZ(true, jSONObjectLIZ, aweme, provider);
                    return;
                }
                return;
            }
        }
        C20262514Aa.LIZIZ("CLIENT_CTR", "trigger model predict...");
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("item_id", aweme.getAid());
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("creative_id", jLongValue);
        IPitayaCore.DefaultImpls.runTask$default(core, modelName, new PTYTaskData(jSONObject), null, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.CtrModelController$startPredict$4
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                CtrModelController ctrModelController = this.this$0;
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                ctrModelController.LIZIZ(z, params, aweme, provider);
            }
        }, 4, null);
    }
}
