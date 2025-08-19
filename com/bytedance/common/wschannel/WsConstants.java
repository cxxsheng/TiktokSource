package com.bytedance.common.wschannel;

import com.bytedance.common.wschannel.app.OnBindWsChannelServiceListener;
import com.bytedance.common.wschannel.app.OnMessageAckListener;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.app.OnServiceConnectListener;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.ServiceConnectEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class WsConstants {
    public static OnMessageAckListener sAckListener;
    public static OnBindWsChannelServiceListener sBindWsChannelServiceListener;
    public static OnMessageReceiveListener sListener;
    public static OnServiceConnectListener sServiceListener;
    public static Map<Integer, ConnectionState> sStates = new ConcurrentHashMap();
    public static Map<Integer, Boolean> sPrivateProtocolState = new ConcurrentHashMap();
    public static Map<Integer, Map<Integer, Boolean>> sServiceState = new HashMap();
    public static final Object sServiceLock = new Object();
    public static volatile ConfigProvider<Boolean> optLogic = DefaultConfigProviders.DEFAULT_BOOLEAN;

    public static OnBindWsChannelServiceListener getBindWsChannelServiceListener() {
        return sBindWsChannelServiceListener;
    }

    public static OnMessageAckListener getMessageAckListener() {
        return sAckListener;
    }

    public static ConfigProvider<Boolean> getOptLogic() {
        return optLogic;
    }

    public static OnServiceConnectListener getServiceConnectListener() {
        return sServiceListener;
    }

    public static OnMessageReceiveListener getListener(int i) {
        return sListener;
    }

    public static void setBindWsChannelServiceListener(OnBindWsChannelServiceListener onBindWsChannelServiceListener) {
        sBindWsChannelServiceListener = onBindWsChannelServiceListener;
    }

    public static void setMessageAckListener(OnMessageAckListener onMessageAckListener) {
        sAckListener = onMessageAckListener;
    }

    public static void setOnMessageReceiveListener(OnMessageReceiveListener onMessageReceiveListener) {
        sListener = onMessageReceiveListener;
    }

    public static void setServiceConnectListener(OnServiceConnectListener onServiceConnectListener) {
        sServiceListener = onServiceConnectListener;
    }

    public static void setOptLogic(ConfigProvider<Boolean> configProvider) {
        if (configProvider == null) {
            return;
        }
        optLogic = configProvider;
    }

    public static boolean isWsChannelConnected(int i) {
        if (sStates.get(Integer.valueOf(i)) == ConnectionState.CONNECTED) {
            return true;
        }
        return false;
    }

    public static void remove(int i) {
        sStates.remove(Integer.valueOf(i));
        synchronized (sServiceLock) {
            sServiceState.remove(Integer.valueOf(i));
        }
    }

    public static boolean isPrivateProtocolEnabled(int i) {
        if (!sPrivateProtocolState.containsKey(Integer.valueOf(i)) || !sPrivateProtocolState.get(Integer.valueOf(i)).booleanValue()) {
            return false;
        }
        return true;
    }

    public static void setServiceState(ServiceConnectEvent serviceConnectEvent) {
        synchronized (sServiceLock) {
            Map<Integer, Boolean> map = sServiceState.get(Integer.valueOf(serviceConnectEvent.getChannelId()));
            if (map == null) {
                return;
            }
            map.put(Integer.valueOf(serviceConnectEvent.getServiceId()), Boolean.valueOf(serviceConnectEvent.isServiceConnected()));
        }
    }

    public static void removeService(int i, int i2) {
        synchronized (sServiceLock) {
            Map<Integer, Boolean> map = sServiceState.get(Integer.valueOf(i));
            if (map == null) {
                return;
            }
            map.remove(Integer.valueOf(i2));
        }
    }

    public static void initServiceState(int i, List<Integer> list) {
        synchronized (sServiceLock) {
            HashMap map = new HashMap();
            if (list == null) {
                sServiceState.put(Integer.valueOf(i), map);
                return;
            }
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                map.put(it.next(), Boolean.FALSE);
            }
            sServiceState.put(Integer.valueOf(i), map);
        }
    }

    public static boolean isServiceConnected(int i, int i2) {
        synchronized (sServiceLock) {
            Map<Integer, Boolean> map = sServiceState.get(Integer.valueOf(i));
            if (map == null) {
                return false;
            }
            Boolean bool = map.get(Integer.valueOf(i2));
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
    }

    public static void setConnectionState(int i, ConnectionState connectionState, boolean z) {
        sStates.put(Integer.valueOf(i), connectionState);
        sPrivateProtocolState.put(Integer.valueOf(i), Boolean.valueOf(z));
    }
}
