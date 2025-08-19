package com.ss.android.ugc.aweme.bizmodule.common.ai;

import X.C13HV;
import X.C20015813Dd;
import X.C20015913De;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class NearbyClientAiMsgHandler implements PTYMessageHandler {
    public static final C20015913De Companion = new Object() { // from class: X.13De
    };
    public final NearbyClientAiBusiness business;

    public final NearbyClientAiBusiness getBusiness() {
        return this.business;
    }

    public NearbyClientAiMsgHandler(NearbyClientAiBusiness business) {
        Intrinsics.checkNotNullParameter(business, "business");
        this.business = business;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            ?? FromJson = GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message), (Class<??>) C13HV.class);
            ((C13HV) FromJson).getClass();
            objectRef.element = FromJson;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.ai.nea71", "tra5tneacliaires1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C13HV c13hv = (C13HV) objectRef.element;
        if (c13hv != null) {
            EventBusWrapper.post(new C20015813Dd(this.business, c13hv));
            return null;
        }
        return null;
    }
}
