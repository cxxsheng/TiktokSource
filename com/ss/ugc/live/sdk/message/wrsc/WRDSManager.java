package com.ss.ugc.live.sdk.message.wrsc;

import X.C1618190s6Q;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.msg.data.HeartbeatPacket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class WRDSManager implements IWRDSManager {
    public final CopyOnWriteArrayList<OnRoomDataSyncListener> allRoomDataSyncListeners;
    public final Map<String, RoomDataSync> currentRoomDataSync;
    public final IMonitor monitor;
    public final LimitedSizeHashMap<String, Long> normalHeartbeatInfo;
    public final HashMap<String, Set<OnRoomDataSyncListener>> roomDataSyncListenerMap;
    public long roomId;
    public final LimitedSizeHashMap<String, Long> whiteListHeartbeatInfo;
    public final WRDSConfig wrdsConfig;

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public long getChannelId() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public long getRoomId() {
        return this.roomId;
    }

    public final void release() {
        this.currentRoomDataSync.clear();
        Iterator<Map.Entry<String, Set<OnRoomDataSyncListener>>> it = this.roomDataSyncListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                ((OnRoomDataSyncListener) it2.next()).onClear();
            }
        }
        this.roomDataSyncListenerMap.clear();
        this.allRoomDataSyncListeners.clear();
    }

    public final List<HeartbeatPacket.WrdsKeyVersion> generateHeartbeatInfo$wrds_release() {
        ArrayList arrayList = new ArrayList();
        LimitedSizeHashMap<String, Long> limitedSizeHashMap = this.whiteListHeartbeatInfo;
        ArrayList arrayList2 = new ArrayList(limitedSizeHashMap.size());
        for (Map.Entry<String, Long> entry : limitedSizeHashMap.entrySet()) {
            arrayList2.add(new HeartbeatPacket.WrdsKeyVersion(entry.getKey(), entry.getValue()));
        }
        arrayList.addAll(arrayList2);
        LimitedSizeHashMap<String, Long> limitedSizeHashMap2 = this.normalHeartbeatInfo;
        ArrayList arrayList3 = new ArrayList(limitedSizeHashMap2.size());
        for (Map.Entry<String, Long> entry2 : limitedSizeHashMap2.entrySet()) {
            arrayList3.add(new HeartbeatPacket.WrdsKeyVersion(entry2.getKey(), entry2.getValue()));
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public RoomDataSync getDataSync(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getRoomDataSync(key);
    }

    public final RoomDataSync getRoomDataSync(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.currentRoomDataSync.get(key);
    }

    public final void removeAllRoomDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.allRoomDataSyncListeners.remove(listener);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public void removeDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        removeRoomDataSyncListener(listener);
    }

    public final void addAllRoomDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.allRoomDataSyncListeners.contains(listener)) {
            this.allRoomDataSyncListeners.add(listener);
        }
    }

    public final void removeRoomDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Map.Entry<String, Set<OnRoomDataSyncListener>>> it = this.roomDataSyncListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().remove(listener);
        }
    }

    private final void notifyRoomDataSync(RoomDataSync roomDataSync) {
        if (this.wrdsConfig.getHeartbeatKeyWhiteList().contains(roomDataSync.getKey())) {
            this.whiteListHeartbeatInfo.put(roomDataSync.getKey(), Long.valueOf(roomDataSync.getVersion()));
        } else if (this.wrdsConfig.getHeartbeatKeyCountLimit() > 0) {
            this.normalHeartbeatInfo.put(roomDataSync.getKey(), Long.valueOf(roomDataSync.getVersion()));
        }
        Set<OnRoomDataSyncListener> set = this.roomDataSyncListenerMap.get(roomDataSync.getKey());
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((OnRoomDataSyncListener) it.next()).onRoomDataSync(roomDataSync);
            }
        }
        Iterator<OnRoomDataSyncListener> it2 = this.allRoomDataSyncListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onRoomDataSync(roomDataSync);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public void addDataSyncListener(String key, OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        addRoomDataSyncListener(key, listener);
    }

    private final void addTimeInfo(WRDSMessage wRDSMessage, RoomDataSync roomDataSync) {
        roomDataSync.setHttpSendTime$wrds_release(wRDSMessage.getHttpSendTime$wrds_release());
        roomDataSync.setReceiveTime$wrds_release(wRDSMessage.getReceiveTime$wrds_release());
        roomDataSync.setDecodeStartTime$wrds_release(wRDSMessage.getDecodeStartTime$wrds_release());
        roomDataSync.setDecodeEndTime$wrds_release(wRDSMessage.getDecodeEndTime$wrds_release());
        roomDataSync.setEnqueueDispatchTime$wrds_release(wRDSMessage.getEnqueueDispatchTime$wrds_release());
        roomDataSync.setConsumeTime$wrds_release(wRDSMessage.getConsumeTime$wrds_release());
    }

    public final void addRoomDataSyncListener(String dataSyncKey, OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(dataSyncKey, "dataSyncKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnRoomDataSyncListener> copyOnWriteArraySet = this.roomDataSyncListenerMap.get(dataSyncKey);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.roomDataSyncListenerMap.put(dataSyncKey, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
    }

    private final void monitorVersionError(RoomDataSync roomDataSync, RoomDataSync roomDataSync2) throws JSONException {
        boolean z;
        long version;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", roomDataSync.getKey());
        long version2 = roomDataSync.getVersion();
        if (roomDataSync2 != null && version2 == roomDataSync2.getVersion()) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("version_equal", z);
        JSONObject jSONObject2 = new JSONObject();
        if (roomDataSync2 != null) {
            version = roomDataSync2.getVersion();
        } else {
            version = -1;
        }
        jSONObject2.put("previous_version", version);
        jSONObject2.put("receive_version", roomDataSync.getVersion());
        jSONObject2.put("msg_id", roomDataSync.getMsgId());
        jSONObject2.put("bizLogId", roomDataSync.getBizLogId());
        jSONObject2.put("room_id", this.roomId);
        this.monitor.monitor("wrds_version_error", jSONObject, null, jSONObject2);
    }

    private final void monitorVersionUpdate(RoomDataSync roomDataSync, RoomDataSync roomDataSync2) throws JSONException {
        long version;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", roomDataSync.getKey());
        JSONObject jSONObject2 = new JSONObject();
        if (roomDataSync2 != null) {
            version = roomDataSync2.getVersion();
        } else {
            version = -1;
        }
        jSONObject2.put("previous_version", version);
        jSONObject2.put("receive_version", roomDataSync.getVersion());
        jSONObject2.put("msg_id", roomDataSync.getMsgId());
        jSONObject2.put("bizLogId", roomDataSync.getBizLogId());
        jSONObject2.put("room_id", this.roomId);
        this.monitor.monitor("wrds_version_update", jSONObject, null, jSONObject2);
    }

    public final void updateAndNotify$wrds_release(WRDSMessage message, ILogger logger) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (this.currentRoomDataSync.isEmpty()) {
            this.currentRoomDataSync.putAll(message.getRoomDataSyncs());
            for (Map.Entry<String, RoomDataSync> entry : this.currentRoomDataSync.entrySet()) {
                addTimeInfo(message, entry.getValue());
                notifyRoomDataSync(entry.getValue());
            }
            return;
        }
        for (Map.Entry<String, RoomDataSync> entry2 : message.getRoomDataSyncs().entrySet()) {
            RoomDataSync value = entry2.getValue();
            RoomDataSync roomDataSync = this.currentRoomDataSync.get(entry2.getKey());
            if (roomDataSync != null && value.getVersion() <= roomDataSync.getVersion()) {
                z = false;
            } else {
                z = true;
            }
            Long lValueOf = null;
            if (z) {
                this.currentRoomDataSync.put(entry2.getKey(), value);
                addTimeInfo(message, value);
                notifyRoomDataSync(value);
                monitorVersionUpdate(value, roomDataSync);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wrds key: ");
                sb.append(entry2.getKey());
                sb.append(" update, previous version: ");
                if (roomDataSync != null) {
                    lValueOf = Long.valueOf(roomDataSync.getVersion());
                }
                sb.append(lValueOf);
                sb.append(", update version: ");
                sb.append(value.getVersion());
                C1618190s6Q.LIZJ(logger, StringBuilderCache.release(sb));
            } else {
                monitorVersionError(value, roomDataSync);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("wrds key: ");
                sb2.append(entry2.getKey());
                sb2.append(" no need update, previous version: ");
                if (roomDataSync != null) {
                    lValueOf = Long.valueOf(roomDataSync.getVersion());
                }
                sb2.append(lValueOf);
                sb2.append(", update version: ");
                sb2.append(value.getVersion());
                C1618190s6Q.LIZJ(logger, StringBuilderCache.release(sb2));
            }
        }
    }

    public WRDSManager(long j, WRDSConfig wrdsConfig, IMonitor monitor) {
        Intrinsics.checkNotNullParameter(wrdsConfig, "wrdsConfig");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.roomId = j;
        this.wrdsConfig = wrdsConfig;
        this.monitor = monitor;
        this.currentRoomDataSync = new LinkedHashMap();
        this.roomDataSyncListenerMap = new HashMap<>();
        this.allRoomDataSyncListeners = new CopyOnWriteArrayList<>();
        this.whiteListHeartbeatInfo = new LimitedSizeHashMap<>(Math.max(1, wrdsConfig.getHeartbeatKeyWhiteList().size()));
        this.normalHeartbeatInfo = new LimitedSizeHashMap<>(Math.max(1, wrdsConfig.getHeartbeatKeyCountLimit() - wrdsConfig.getHeartbeatKeyWhiteList().size()));
    }
}
