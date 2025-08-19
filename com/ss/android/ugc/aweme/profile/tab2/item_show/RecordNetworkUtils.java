package com.ss.android.ugc.aweme.profile.tab2.item_show;

import X.C0GAV;
import X.C0GAW;
import X.C415210G9s;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class RecordNetworkUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C0GAW c0gaw) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", c0gaw.LIZ);
        jSONObject.put("id", String.valueOf(c0gaw.LIZIZ));
        jSONObject.put("sub_type", c0gaw.LIZJ);
        jSONObject.put("action_type", c0gaw.LIZLLL);
        jSONObject.put("disable_extra", c0gaw.LJ);
        jSONObject.put("from_uid", c0gaw.LJFF);
        jSONObject.put("to_uid", c0gaw.LJI);
        jSONObject.put("item_id", c0gaw.LJII);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LIZIZ(C0GAW reportItemData, C0GAV listener) {
        Intrinsics.checkNotNullParameter(reportItemData, "reportItemData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            String strLIZ = LIZ(reportItemData);
            C415210G9s c415210G9s = new C415210G9s("post_reach_module");
            c415210G9s.LIZJ.put("post_reach_module", strLIZ);
            PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, new ALambdaS893S0100000_9(listener, 291));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.ite1.rec149", "rits", "java/lang/Exception", ProfileManager.VERSION);
            listener.onResult(false);
        }
    }
}
