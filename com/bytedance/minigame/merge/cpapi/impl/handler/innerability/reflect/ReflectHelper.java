package com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect;

import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ReflectHelper {
    public static final ReflectHelper INSTANCE = new ReflectHelper();
    public static final Map<Integer, JSONObject> modelCaches = new LinkedHashMap();

    private final BdpDevToolService.ReflectResult reflectInChildProcess(JSONObject jSONObject) {
        return ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).reflectInChildProcess(jSONObject);
    }

    public final void reflectByCaches(int i) {
        JSONObject jSONObjectRemove = modelCaches.remove(Integer.valueOf(i));
        if (jSONObjectRemove != null) {
            INSTANCE.reflect(jSONObjectRemove, -1, jSONObjectRemove.optInt("reflectProcess"));
        }
    }

    private final BdpDevToolService.ReflectResult reflectInMainProcess(JSONObject jSONObject) {
        try {
            return ((ReflectIpcProvider) HostProcessHelper.getProvider(ReflectIpcProvider.class)).reflectInMainProcess(jSONObject);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.inn3.ref24.ReflectHelper", "reflectInMainProcess", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ipc exception: ");
            sb.append(e);
            return new BdpDevToolService.ReflectResult(1005, StringBuilderCache.release(sb));
        }
    }

    public final BdpDevToolService.ReflectResult reflect(JSONObject model, int i, int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (i != -1) {
            modelCaches.put(Integer.valueOf(i), model);
            return new BdpDevToolService.ReflectResult(0, "model cache success");
        }
        if (i2 == 0) {
            return reflectInChildProcess(model);
        }
        return reflectInMainProcess(model);
    }
}
