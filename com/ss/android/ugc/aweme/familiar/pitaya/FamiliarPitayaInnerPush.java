package com.ss.android.ugc.aweme.familiar.pitaya;

import X.C1D3X;
import X.C1D3Y;
import X.C2020307p0;
import X.C21290118Dg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FamiliarPitayaInnerPush {
    public static final /* synthetic */ int LIZ = 0;

    public static final class FamiliarInnerPushMessageHandler implements PTYMessageHandler {
        public static final FamiliarInnerPushMessageHandler INSTANCE = new FamiliarInnerPushMessageHandler();

        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) throws JSONException {
            C2020307p0 c2020307p0;
            int iLIZ;
            Intrinsics.checkNotNullParameter(message, "message");
            try {
                c2020307p0 = new C2020307p0(message.optString(Scene.SCENE_SERVICE));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.pit.fam43", "res5innpusres", "java/lang/Exception", ProfileManager.VERSION);
                c2020307p0 = new C2020307p0("");
            }
            if (Intrinsics.areEqual("social", c2020307p0.LIZ)) {
                JSONObject jSONObject = new JSONObject();
                int iCoerceAtMost = 0;
                if (C1D3Y.LIZ() == FamiliarDotType.TRUE_DOT_UNREAD) {
                    C1D3X c1d3x = C1D3X.LIZ;
                    c1d3x.getClass();
                    Lazy lazy = NoticeManager.LIZ;
                    int iLJI = NoticeManager.LJI(new int[]{53});
                    if (c1d3x.LIZ()) {
                        iLIZ = C21290118Dg.LIZ.LIZ();
                    } else {
                        iLIZ = 99;
                    }
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iLJI, iLIZ);
                }
                jSONObject.put("familiar_tab_unread_count", iCoerceAtMost);
                jSONObject.put("enter_familiar_tab_1day", FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJI());
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ret", ProfileManager.VERSION);
            return jSONObject2;
        }
    }
}
