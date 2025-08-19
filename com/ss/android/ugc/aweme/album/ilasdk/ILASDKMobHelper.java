package com.ss.android.ugc.aweme.album.ilasdk;

import X.InterfaceC1776010wCy;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ILASDKMobHelper implements InterfaceC1776010wCy {
    public static final ILASDKMobHelper LIZ = new ILASDKMobHelper();

    @Override // X.InterfaceC1776010wCy
    public final void onEventV3(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreativeMonitorExperiment.LJII(event, new ALambdaS896S0100000_12(jSONObject, 129));
    }
}
