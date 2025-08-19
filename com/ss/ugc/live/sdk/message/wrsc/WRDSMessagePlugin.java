package com.ss.ugc.live.sdk.message.wrsc;

import X.AbstractC1611600rvn;
import X.C1618190s6Q;
import X.C280520AsJ;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IDataSync;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncKeyValue;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncMessage;
import com.ss.ugc.live.sdk.message.wrsc.utils.WrdsUtils;
import com.ss.ugc.live.sdk.msg.data.HeartbeatPacket;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class WRDSMessagePlugin extends AbstractC1611600rvn<WRDSMessage> {
    public static final Companion Companion = new Companion();
    public final ILogger logger;
    public final WRDSManager manager;
    public final int uniqueMessageId;
    public final IWRDSDecoder wrdsDecoder;
    public final String wrdsMessageMethod;

    public static final class Companion {
    }

    @Override // X.C1DHV
    public boolean needPluginMessageEnqueue() {
        return false;
    }

    public final WRDSManager getWRDSManager() {
        return this.manager;
    }

    @Override // X.C1DHV
    public int pluginMessageIntType() {
        return this.uniqueMessageId;
    }

    @Override // X.C1DHV
    public String pluginMessageMethod() {
        return this.wrdsMessageMethod;
    }

    @Override // X.C1DHV
    public void processHeartbeatPacket(HeartbeatPacket.Builder packetBuilder) {
        Intrinsics.checkNotNullParameter(packetBuilder, "packetBuilder");
        packetBuilder.wrdsKeyVersions(this.manager.generateHeartbeatInfo$wrds_release());
        packetBuilder.roomID(Long.valueOf(this.manager.getRoomId()));
    }

    @Override // X.AbstractC1611600rvn
    public void onPluginMessage(WRDSMessage message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        ILogger iLogger = this.logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrds message update and notify, key with value: ");
        sb.append(WrdsUtils.retrieveWrdsKeyInfo(message));
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        this.manager.updateAndNotify$wrds_release(message, this.logger);
    }

    @Override // X.C1DGR
    public IMessage decode(SdkMessage sdkMessage) {
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        if (!TextUtils.equals(this.wrdsMessageMethod, sdkMessage.method)) {
            return null;
        }
        WebcastRoomDataSyncMessage webcastRoomDataSyncMessageDecode = WebcastRoomDataSyncMessage.ADAPTER.decode(sdkMessage.payload);
        ILogger iLogger = this.logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrds message received, key with value: ");
        sb.append(WrdsUtils.retrieveWrdsKeyInfo(webcastRoomDataSyncMessageDecode));
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        WebcastRoomDataSyncKeyValue.Builder builder = new WebcastRoomDataSyncKeyValue.Builder();
        builder.payload(webcastRoomDataSyncMessageDecode.payload);
        builder.bizLogID(webcastRoomDataSyncMessageDecode.bizLogID);
        builder.version(webcastRoomDataSyncMessageDecode.version);
        builder.msgID(sdkMessage.msg_id);
        WebcastRoomDataSyncKeyValue webcastRoomDataSyncKeyValueBuild = builder.build();
        String str = webcastRoomDataSyncMessageDecode.syncKey;
        boolean z = false;
        if (str != null && str.length() != 0 && webcastRoomDataSyncKeyValueBuild != null) {
            Object objDecode = this.wrdsDecoder.decode(str, webcastRoomDataSyncKeyValueBuild);
            Long l = webcastRoomDataSyncMessageDecode.roomID;
            Intrinsics.checkNotNullExpressionValue(l, "dataSyncMessage.roomID");
            RoomDataSync roomDataSync = new RoomDataSync(l.longValue(), str, webcastRoomDataSyncKeyValueBuild, objDecode);
            if (roomDataSync.getRoomId() != this.manager.getRoomId()) {
                long roomId = roomDataSync.getRoomId();
                if (((CopyOnWriteArraySet) C280520AsJ.LIZ).contains(Long.valueOf(roomId))) {
                    String syncKey = roomDataSync.getSyncKey();
                    Intrinsics.checkNotNullExpressionValue(syncKey, "dataSync.syncKey");
                    String strLIZ = C280520AsJ.LIZ(syncKey, null);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C280520AsJ.LIZJ;
                    Map concurrentHashMap2 = (Map) concurrentHashMap.get(Long.valueOf(roomId));
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                        concurrentHashMap.put(Long.valueOf(roomId), concurrentHashMap2);
                    }
                    IDataSync iDataSync = (IDataSync) concurrentHashMap2.get(strLIZ);
                    if (iDataSync == null || roomDataSync.getWRDSVersion() > iDataSync.getWRDSVersion()) {
                        concurrentHashMap2.put(strLIZ, roomDataSync);
                        z = true;
                    }
                }
                ILogger iLogger2 = this.logger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive preload wrds: ");
                String syncKey2 = roomDataSync.getSyncKey();
                Intrinsics.checkNotNullExpressionValue(syncKey2, "dataSync.syncKey");
                sb2.append(C280520AsJ.LIZ(syncKey2, null));
                sb2.append('_');
                sb2.append(roomDataSync.getRoomId());
                sb2.append(", preload: ");
                sb2.append(z);
                C1618190s6Q.LIZJ(iLogger2, StringBuilderCache.release(sb2));
                return null;
            }
            linkedHashMap.put(str, roomDataSync);
        }
        return new WRDSMessage(this.uniqueMessageId, sdkMessage, webcastRoomDataSyncMessageDecode, linkedHashMap);
    }

    public WRDSMessagePlugin(int i, IWRDSDecoder wrdsDecoder, WRDSManager manager, ILogger logger, String wrdsMessageMethod) {
        Intrinsics.checkNotNullParameter(wrdsDecoder, "wrdsDecoder");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(wrdsMessageMethod, "wrdsMessageMethod");
        this.uniqueMessageId = i;
        this.wrdsDecoder = wrdsDecoder;
        this.manager = manager;
        this.logger = logger;
        this.wrdsMessageMethod = wrdsMessageMethod;
    }
}
