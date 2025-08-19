package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import X.C01LI;
import X.C1047010dFA;
import Y.AConsumerS101S0100000_14;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.net.ECVideoMallApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class RecommendFeedLeafCategoriesMachine {
    public static final ECVideoMallApi LIZ;

    static {
        ECVideoMallApi.LIZ.getClass();
        LIZ = C1047010dFA.LIZ();
    }

    public static void LIZIZ(String str) throws JSONException {
        IPitayaCore core = PitayaCoreFactory.getCore("1128");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pitaya_method", "set_categories");
        jSONObject.put("categories", str);
        core.runTask("pitaya_analyze_interest_on_good", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedLeafCategoriesMachine$sendLeafCategoriesToPitaya$2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
            }
        });
    }

    public static void LIZ(String str) {
        LIZ.requestProductCategorys(str, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedLeafCategoriesMachine$requestLeafCategories$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14(new Function1<C01LI, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedLeafCategoriesMachine$requestLeafCategories$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C01LI c01li) {
                C01LI c01li2 = c01li;
                if (c01li2 != null) {
                    try {
                        List<Object> listLIZ = c01li2.LIZ();
                        if (listLIZ != null && !listLIZ.isEmpty()) {
                            ECVideoMallApi eCVideoMallApi = RecommendFeedLeafCategoriesMachine.LIZ;
                            RecommendFeedLeafCategoriesMachine.LIZIZ(FormatExtensionKtKt.toJSONString(listLIZ));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.pitayamachine.RecommendFeedLeafCategoriesMachine$requestLeafCategories$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 109), new AConsumerS101S0100000_14(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedLeafCategoriesMachine$requestLeafCategories$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                return Unit.INSTANCE;
            }
        }, 109));
    }
}
