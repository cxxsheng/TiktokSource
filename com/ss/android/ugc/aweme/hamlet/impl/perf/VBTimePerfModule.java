package com.ss.android.ugc.aweme.hamlet.impl.perf;

import X.C19800512Si;
import X.C405550FoU;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class VBTimePerfModule implements IVBridgeModule {
    public final String tunnel;

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return this.tunnel;
    }

    public VBTimePerfModule(String tunnel) {
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        this.tunnel = tunnel;
    }

    @VBridgeMethod(callName = "cancelTimeStatistics")
    public final void cancel(@VBridgeParam VBridgeContext context, @VBridgeParam("tag") String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C405550FoU.LIZIZ(tag);
    }

    @VBridgeMethod(callName = "endTimeStatistics")
    public final void end(@VBridgeParam VBridgeContext context, @VBridgeParam("tag") String tag, @VBridgeParam(optional = true, value = MiPushMessage.KEY_EXTRA) JSONObject jSONObject) {
        Map mapLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (jSONObject == null) {
            mapLJI = null;
        } else {
            mapLJI = C19800512Si.LJI(jSONObject);
        }
        C405550FoU.LIZJ(tag, mapLJI);
    }

    @VBridgeMethod(callName = "beginTimeStatistics")
    public final void start(@VBridgeParam VBridgeContext context, @VBridgeParam("tag") String tag, @VBridgeParam(optional = true, value = MiPushMessage.KEY_EXTRA) JSONObject jSONObject) {
        Map mapLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (jSONObject == null) {
            mapLJI = null;
        } else {
            mapLJI = C19800512Si.LJI(jSONObject);
        }
        C405550FoU.LJ(tag, mapLJI);
    }

    @VBridgeMethod(callName = "splitTimeStatistics")
    public final void addSplit(@VBridgeParam VBridgeContext context, @VBridgeParam("tag") String tag, @VBridgeParam("sub_tag") String splitName, @VBridgeParam(optional = true, value = MiPushMessage.KEY_EXTRA) JSONObject jSONObject) {
        Map mapLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        if (jSONObject == null) {
            mapLJI = null;
        } else {
            mapLJI = C19800512Si.LJI(jSONObject);
        }
        C405550FoU.LIZ(tag, splitName, mapLJI);
    }
}
