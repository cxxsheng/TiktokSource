package com.ss.ugc.live.sdk.message.wrsc.utils;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.wrsc.WRDSMessage;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.message.wrsc.data.WebcastRoomDataSyncMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WrdsUtils {
    public static final WrdsUtils INSTANCE = new WrdsUtils();

    @JvmStatic
    public static final String retrieveWrdsKeyInfo(WebcastRoomDataSyncMessage webcastRoomDataSyncMessage) {
        if (webcastRoomDataSyncMessage != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(webcastRoomDataSyncMessage.syncKey);
            sb.append("|version.");
            sb.append(webcastRoomDataSyncMessage.version);
            return StringBuilderCache.release(sb);
        }
        return "null";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    @JvmStatic
    public static final String retrieveWrdsKeyInfo(WRDSMessage wRDSMessage) {
        ?? EmptyList;
        Map<String, RoomDataSync> roomDataSyncs;
        if (wRDSMessage != null && (roomDataSyncs = wRDSMessage.getRoomDataSyncs()) != null) {
            EmptyList = new ArrayList(roomDataSyncs.size());
            for (Map.Entry<String, RoomDataSync> entry : roomDataSyncs.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append("|version.");
                sb.append(entry.getValue().getVersion());
                EmptyList.add(StringBuilderCache.release(sb));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (Iterable) EmptyList);
        Intrinsics.checkNotNullExpressionValue(strJoin, "TextUtils.join(\",\", wrds…} ?: emptyList<String>())");
        return strJoin;
    }

    @JvmStatic
    public static final void addTimeInfo(WRDSMessage message, RoomDataSync roomDataSync) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
        roomDataSync.setHttpSendTime$wrds_release(message.getHttpSendTime$wrds_release());
        roomDataSync.setReceiveTime$wrds_release(message.getReceiveTime$wrds_release());
        roomDataSync.setDecodeStartTime$wrds_release(message.getDecodeStartTime$wrds_release());
        roomDataSync.setDecodeEndTime$wrds_release(message.getDecodeEndTime$wrds_release());
        roomDataSync.setEnqueueDispatchTime$wrds_release(message.getEnqueueDispatchTime$wrds_release());
        roomDataSync.setConsumeTime$wrds_release(message.getConsumeTime$wrds_release());
    }
}
