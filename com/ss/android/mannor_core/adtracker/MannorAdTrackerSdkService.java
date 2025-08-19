package com.ss.android.mannor_core.adtracker;

import X.C1544500qBZ;
import X.C1GP0;
import X.C1GP1;
import X.C20317814Vh;
import X.InterfaceC21449718qC;
import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MannorAdTrackerSdkService implements InterfaceC21449718qC {
    private final C20317814Vh getAdTrackerSetting(C1GP1 c1gp1) {
        throw null;
    }

    private final void initTrackSDK(C1GP0 c1gp0) {
        c1gp0.LIZJ();
        throw null;
    }

    public void init(C1GP0 depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        initTrackSDK(depend);
    }

    @Override // X.InterfaceC21449718qC
    public void onC2SEvent(AdTrackEventModel eventModel) {
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        if (!AdTrackerSDK.getInstance().LIZJ()) {
            return;
        }
        AdTrackerSDK adTrackerSDK = AdTrackerSDK.getInstance();
        C2STrackEvent.Builder builder = C2STrackEvent.builder();
        builder.trackLabel(eventModel.getTrackLabel());
        builder.adId(eventModel.getAdId());
        builder.urls(eventModel.getUrls());
        builder.standard(eventModel.isStandard());
        builder.LIZJ = eventModel.getNonStdAdid();
        builder.logExtra(eventModel.getLogExtra());
        builder.adExtJson(eventModel.getAdExtJson());
        builder.LIZ(eventModel.getContextMacroMap());
        adTrackerSDK.onC2SEvent(builder.build());
    }

    /* renamed from: initTrackSDK$lambda-0, reason: not valid java name */
    public static final void m786initTrackSDK$lambda0(String event, JSONObject jSONObject) {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            Intrinsics.checkNotNullExpressionValue(event, "event");
            iAppLogDepend.onEventV3Json(event, jSONObject);
        }
    }
}
