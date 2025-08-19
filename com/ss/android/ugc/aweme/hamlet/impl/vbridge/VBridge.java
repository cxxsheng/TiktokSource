package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import com.ss.android.ugc.aweme.hamlet.impl.vbridge.internal.VBridgeImpl;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.BridgeMsg;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class VBridge implements IVBridgeRemoteMsgHook {
    public static final Map<String, VBridge> mBridgeMap = new ConcurrentHashMap();
    public static final Map<String, IRemoteCall> mEngineCallMap = new ConcurrentHashMap();
    public final VBridgeImpl bridgeImpl;
    public final String mCurrentTunnel;

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeRemoteMsgHook
    public void afterHandleRemoteCallback(boolean z, BridgeMsg bridgeMsg, JSONObject jSONObject) {
    }

    public VBridgeImpl getBridgeImpl() {
        return this.bridgeImpl;
    }

    public String getTunnel() {
        return this.mCurrentTunnel;
    }

    public static List<VBridge> getAllVBridge() {
        return new ArrayList(mBridgeMap.values());
    }

    public void handleMsgFromRemote(JSONObject jSONObject) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.handleMsgFromRemote(jSONObject, this);
        }
    }

    public void registerAPI(IVBridgeAPI iVBridgeAPI) throws Exception {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.registerAPI(iVBridgeAPI);
        }
    }

    public void registerModule(IVBridgeModule iVBridgeModule) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.registerModule(iVBridgeModule);
        }
    }

    public void setCallbackTimeout(long j) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.setCallbackTimeout(j);
        }
    }

    public void setCheckParamNull(boolean z) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.setCheckParamNull(z);
        }
    }

    public void setRemoteCall(IRemoteCall iRemoteCall) {
        mEngineCallMap.put(this.mCurrentTunnel, iRemoteCall);
    }

    public VBridge(String str) {
        this.mCurrentTunnel = str;
        this.bridgeImpl = new VBridgeImpl(str);
    }

    public static IRemoteCall getCurrentRemoteCall(String str) {
        return mEngineCallMap.get(str);
    }

    public boolean hasNativeAPI(String str) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            return vBridgeImpl.hasNativeAPI(str);
        }
        return false;
    }

    public void unListen(String str) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.unListen(str);
        }
    }

    public void call(String str) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.call(str);
        }
    }

    public static VBridge getInstance(String str) {
        Map<String, VBridge> map = mBridgeMap;
        if (!map.containsKey(str)) {
            synchronized (VBridge.class) {
                if (!map.containsKey(str)) {
                    map.put(str, new VBridge(str));
                }
            }
        }
        return map.get(str);
    }

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeRemoteMsgHook
    public void onRemoteCallMsg(BridgeMsg bridgeMsg) {
        if (bridgeMsg.getType() == 3) {
            String str = "tunnel_fe_native";
            if ("tunnel_fe_native".equals(this.mCurrentTunnel)) {
                str = "tunnel_unity_native";
            }
            getInstance(str).getBridgeImpl().sendEvent(bridgeMsg.getTarget(), bridgeMsg.getParam());
        }
    }

    public static void updateTunnel(String str, VBridge vBridge) {
        mBridgeMap.put(str, vBridge);
    }

    public void listen(String str, VBridgeEventCallback vBridgeEventCallback) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.listen(str, vBridgeEventCallback);
        }
    }

    public void sendEvent(String str, Map<String, Object> map) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.sendEvent(str, map);
        }
    }

    public void unListen(String str, VBridgeEventCallback vBridgeEventCallback) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.unListen(str, vBridgeEventCallback);
        }
    }

    public void call(String str, Map<String, Object> map) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.call(str, map);
        }
    }

    public void call(String str, Map<String, Object> map, VBridgeCallback vBridgeCallback) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.call(str, map, vBridgeCallback);
        }
    }

    public void call(String str, Map<String, Object> map, VBridgeCallback vBridgeCallback, long j) {
        VBridgeImpl vBridgeImpl = this.bridgeImpl;
        if (vBridgeImpl != null) {
            vBridgeImpl.call(str, map, vBridgeCallback, j);
        }
    }
}
