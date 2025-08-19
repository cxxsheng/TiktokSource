package com.bytedance.bdp.live.livecontainer.base;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface ILivePluginInstance {
    void addJsMessageHandler(ILivePluginMessageChannel$ILivePluginMessageHandler iLivePluginMessageChannel$ILivePluginMessageHandler);

    void destroy();

    void execCommandAsync(String str, Bundle bundle, Function3<? super Integer, ? super String, ? super Bundle, Unit> function3);

    Bundle execCommandSync(String str, Bundle bundle);

    void pause();

    void postJsMessage(int i, JSONObject jSONObject, ILivePluginMessageChannel$ILivePluginMessageCallback iLivePluginMessageChannel$ILivePluginMessageCallback);

    void removeJsMessageHandler(ILivePluginMessageChannel$ILivePluginMessageHandler iLivePluginMessageChannel$ILivePluginMessageHandler);

    void resume();

    public static final class DefaultImpls {
        public static /* synthetic */ void destroy$default(ILivePluginInstance iLivePluginInstance, boolean z, int i, Object obj) {
            if (obj == null) {
                iLivePluginInstance.destroy();
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroy");
        }
    }
}
