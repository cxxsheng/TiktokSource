package com.bytedance.bdp.app.interactgame.biz.externalaccess;

import android.os.Bundle;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.core.EventDispatchOwner;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpInteractGameInstance extends AbsBdpAppInstance {
    public final SchemaInfo LIZ;
    public final EventDispatchOwner<String, BdpAppInstanceEventListener> LIZIZ;
    public BdpAppContext LIZJ;

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void finish() {
        BdpAppContext appContext = getAppContext();
        if (appContext != null) {
            AppContextManager.finishAppContext(appContext, 1);
        }
    }

    public final BdpAppContext getAppContext() {
        BdpAppContext bdpAppContext = this.LIZJ;
        if (bdpAppContext != null) {
            return bdpAppContext;
        }
        return AppContextManager.getAppContextByAppId(this.LIZ.getAppId());
    }

    public static final Bundle executeCommand$success() {
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", 0);
        bundle.putString("error_msg", "");
        return bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpInteractGameInstance(SchemaInfo schemaInfo, BdpStartUpParam startUpParam) {
        super(schemaInfo.toSchema(), startUpParam);
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        this.LIZ = schemaInfo;
        this.LIZIZ = new EventDispatchOwner<>();
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void addEventListener(String event, BdpAppInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        EventDispatchOwner<String, BdpAppInstanceEventListener> eventDispatchOwner = this.LIZIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) eventDispatchOwner.LIZ.getValue()).get(event);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            ((ConcurrentHashMap) eventDispatchOwner.LIZ.getValue()).put(event, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(listener);
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final Bundle executeCommand(String command, Bundle bundle) {
        String string;
        int i;
        BdpAppContext appContext;
        Intrinsics.checkNotNullParameter(command, "command");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeCommand, command=");
        sb.append(command);
        sb.append(", params=");
        sb.append(bundle);
        BdpLogger.i("BdpInteractGameInstance", StringBuilderCache.release(sb));
        int iHashCode = command.hashCode();
        if (iHashCode != -1584194106) {
            if (iHashCode != -156187719) {
                if (iHashCode == 1985977095 && command.equals("command_set_sonic_preferred_fps") && bundle != null && (i = bundle.getInt("fps", -1)) > 0 && (appContext = getAppContext()) != null) {
                    ((InteractViewService) appContext.getService(InteractViewService.class)).setCastPreferredFPS(i);
                    return executeCommand$success();
                }
                return null;
            }
            if (command.equals("command_send_event_to_js_core") && bundle != null && (string = bundle.getString("event")) != null && string.length() != 0) {
                JSONObject jSONObject = new JSONObject(bundle.getString("data", ""));
                BdpAppContext appContext2 = getAppContext();
                if (appContext2 != null) {
                    ((JsRuntimeService) appContext2.getService(JsRuntimeService.class)).sendJsonDataToJsCore(string, jSONObject).start();
                    return executeCommand$success();
                }
                return null;
            }
            return null;
        }
        if (command.equals("command_dispatch_sonic_lifecycle") && bundle != null) {
            String string2 = bundle.getString("state");
            BdpAppContext appContext3 = getAppContext();
            if (appContext3 != null) {
                SonicRenderService sonicRenderService = (SonicRenderService) appContext3.getService(SonicRenderService.class);
                if (Intrinsics.areEqual(string2, "pause")) {
                    sonicRenderService.dispatchSonicPause();
                } else if (Intrinsics.areEqual(string2, "resume")) {
                    sonicRenderService.dispatchSonicResume();
                }
                return executeCommand$success();
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void executeCommandAsync(String str, Bundle bundle, BdpResultListener<Bundle> bdpResultListener) {
        if (Intrinsics.areEqual(str, "command_sonic_performance_timing")) {
            BdpAppContext appContext = getAppContext();
            if (appContext != null) {
                SonicRenderService sonicRenderService = (SonicRenderService) appContext.getService(SonicRenderService.class);
                long j = 1000;
                if (bundle != null) {
                    j = bundle.getLong("collect_duration", 1000L);
                }
                sonicRenderService.getSonicPerfData(j).map(new ALambdaS948S0100000_11(bdpResultListener, (BdpResultListener<Bundle>) 22)).start();
                return;
            }
            return;
        }
        if (bdpResultListener != null) {
            bdpResultListener.onResult(-2, "command unsupported", null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("command unsupported:");
        sb.append(str);
        BdpLogger.i("BdpInteractGameInstance", StringBuilderCache.release(sb));
    }
}
