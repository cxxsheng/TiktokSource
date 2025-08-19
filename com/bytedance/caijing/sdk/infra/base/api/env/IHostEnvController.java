package com.bytedance.caijing.sdk.infra.base.api.env;

import android.app.Activity;
import android.content.res.AssetManager;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.CJPluginLoadedResult;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginInfoData;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IHostEnvController {
    void ensureCJPluginEnvReady(String str, CJCallback<PluginState> cJCallback);

    PluginInfoData getPluginInfo();

    boolean isCJPluginLoaded();

    boolean isCJPluginReady();

    void loadCJPlugin(String str, CJCallback<CJPluginLoadedResult> cJCallback);

    void prepareCJPlugin(String str, CJCallback<CJPluginLoadedResult> cJCallback);

    boolean updateCJPluginResource(Activity activity, boolean z, AssetManager assetManager);

    /* loaded from: classes35.dex */
    public static final class DefaultImpls {
        public static PluginInfoData getPluginInfo(IHostEnvController iHostEnvController) {
            return null;
        }

        public static boolean updateCJPluginResource(IHostEnvController iHostEnvController, Activity activty, boolean z, AssetManager assetsManager) {
            Intrinsics.checkNotNullParameter(activty, "activty");
            Intrinsics.checkNotNullParameter(assetsManager, "assetsManager");
            return false;
        }

        public static void ensureCJPluginEnvReady(IHostEnvController iHostEnvController, String triggerFrom, CJCallback<PluginState> callback) {
            Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
            Intrinsics.checkNotNullParameter(callback, "callback");
            callback.onResult(new CJResult<>(0, "", new PluginState(true)));
        }
    }
}
