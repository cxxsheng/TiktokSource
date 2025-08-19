package com.bytedance.android.livesdk.player.game;

import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public /* synthetic */ class MultiRenderSeiFrame$multiViewDataJSONObject$2 extends FunctionReferenceImpl implements Function0<JSONObject> {
    public MultiRenderSeiFrame$multiViewDataJSONObject$2(Object obj) {
        super(0, obj, MultiRenderSeiFrame.class, "parseMultiViewDataJson", "parseMultiViewDataJson()Lorg/json/JSONObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final JSONObject invoke() {
        try {
            return LiveSeiUtil.INSTANCE.getRawSeiJsonObject(((MultiRenderSeiFrame) this.receiver).LIZ).optJSONObject("multi_view_data");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.gam.MultiRenderSeiFrame", "parseMultiViewDataJson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
