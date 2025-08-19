package com.bytedance.ott.sourceui.api.plugin.loader;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class CastSourceUIPluginController$loadPluginAsync$pluginCallback$1 implements ICastSourceUIPluginCallback {
    public final /* synthetic */ boolean $fromPreload;
    public final /* synthetic */ long $loadStartTimestamp;
    public final /* synthetic */ CastSourceUIPluginController this$0;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
    public void onSuccess() throws JSONException {
        CastSourceUILog.INSTANCE.d("CastSourceUIPluginContr", "loadPluginAsync#pluginCallback：pluginCallback");
        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(SystemClock.uptimeMillis() - this.$loadStartTimestamp, true, 0, null);
        if (this.$fromPreload) {
            if (!this.this$0.needPluginLoaded) {
                this.this$0.hasPreLoadPlugin = true;
                return;
            } else {
                this.this$0.hasPreLoadPlugin = false;
                this.this$0.needPluginLoaded = false;
            }
        }
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CastSourceUIPluginController$loadPluginAsync$pluginCallback$1_onSuccess");
            transmitHandler.post(new Runnable() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController$loadPluginAsync$pluginCallback$1$onSuccess$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.this$0.onPluginLoaded();
                }
            });
            return;
        }
        this.this$0.onPluginLoaded();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
    public void onFailed(String str) throws JSONException {
        CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadPluginAsync#pluginCallback：onFailed reason=");
        sb.append(str);
        castSourceUILog.e("CastSourceUIPluginContr", StringBuilderCache.release(sb));
        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(SystemClock.uptimeMillis() - this.$loadStartTimestamp, false, -1, str);
        CastSourceUIPluginController castSourceUIPluginController = this.this$0;
        castSourceUIPluginController.hasLoadPlugin = false;
        IPluginLoadListener iPluginLoadListener = castSourceUIPluginController.controllerLoadedListener;
        if (iPluginLoadListener != null) {
            iPluginLoadListener.onFailed(3, str);
        }
    }

    public CastSourceUIPluginController$loadPluginAsync$pluginCallback$1(CastSourceUIPluginController castSourceUIPluginController, long j, boolean z) {
        this.this$0 = castSourceUIPluginController;
        this.$loadStartTimestamp = j;
        this.$fromPreload = z;
    }
}
