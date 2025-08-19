package com.bytedance.lynx.webview.mixrender.video;

import X.AbstractC2339021GaP;
import X.C1683090tn6;
import X.InterfaceC1683130tnA;
import com.ss.android.agilelogger.ALog;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class VideoPluginCreator {
    public static AbstractC2339021GaP create(InterfaceC1683130tnA interfaceC1683130tnA, JSONObject jSONObject) {
        ALog.d("MixRenderVideoPlugin", "video_plugin_creator create VideoPlugin instance");
        return new C1683090tn6(interfaceC1683130tnA, jSONObject);
    }
}
