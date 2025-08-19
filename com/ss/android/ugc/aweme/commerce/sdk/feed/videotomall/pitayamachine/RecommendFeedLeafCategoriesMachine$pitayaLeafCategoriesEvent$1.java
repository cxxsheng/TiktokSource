package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class RecommendFeedLeafCategoriesMachine$pitayaLeafCategoriesEvent$1 implements Runnable {
    public static final RecommendFeedLeafCategoriesMachine$pitayaLeafCategoriesEvent$1 a = new RecommendFeedLeafCategoriesMachine$pitayaLeafCategoriesEvent$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PitayaCoreFactory.getCore("1128").registerMessageHandler("pitaya_analyze_interest_on_good.batch_get_leaf_categories", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedLeafCategoriesMachine$pitayaLeafCategoriesEvent$1.1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Object objCreateFailure;
                List<Object> list;
                String strJoinToString$default;
                String str = "";
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    try {
                        JSONArray jSONArrayOptJSONArray = message.optJSONArray("product_ids");
                        if (jSONArrayOptJSONArray != null && (list = BtmExtKt.toList(jSONArrayOptJSONArray)) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                            str = strJoinToString$default;
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.vid16.pitayamachine.RecommendFeedLeafCategoriesMachine$pitayaLeafCategoriesEvent$1$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (str.length() > 0) {
                        RecommendFeedLeafCategoriesMachine.LIZ(str);
                        return null;
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.pitayamachine.RecommendFeedLeafCategoriesMachine$pitayaLeafCategoriesEvent$1$1", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }
        });
    }
}
