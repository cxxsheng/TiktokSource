package com.ss.ugc.live.sdk.message.interceptor;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import java.util.Map;

/* loaded from: classes27.dex */
public class DeduplicateInterceptorWithType implements IDeduplicateInterceptor {
    public static Map<String, Object> sGlobalBufferMap = new LimitedSizeHashMap(512);
    public final Map<String, MessageInfo> mP2pBufferMap;
    public final Map<String, Object> mRoomBufferMap;
    public final OnMessageDuplicateListener onMessageDuplicateListener;

    @Override // com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName
    public String getName() {
        return "MsgIdDuplicateWithType";
    }

    @Override // com.ss.ugc.live.sdk.message.interceptor.IDeduplicateInterceptor
    public void clear() {
        this.mRoomBufferMap.clear();
        this.mP2pBufferMap.clear();
    }

    public void justAddMessage(IMessage iMessage) {
        this.mRoomBufferMap.put(getFilterKey(iMessage), null);
    }

    private String getFilterKey(IMessage iMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iMessage.getMessageMethod());
        sb.append("_");
        sb.append(iMessage.getMessageId());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public boolean onMessage(IMessage iMessage) {
        int generalMessageType = iMessage.getGeneralMessageType();
        String filterKey = getFilterKey(iMessage);
        if (iMessage.isGlobalMessage()) {
            if (sGlobalBufferMap.containsKey(filterKey)) {
                return true;
            }
            sGlobalBufferMap.put(filterKey, null);
            return false;
        }
        if (generalMessageType == 0) {
            if (this.mRoomBufferMap.containsKey(filterKey)) {
                return true;
            }
            this.mRoomBufferMap.put(filterKey, null);
        } else if (generalMessageType == 1) {
            if (this.mP2pBufferMap.containsKey(filterKey)) {
                MessageInfo messageInfo = this.mP2pBufferMap.get(filterKey);
                if (this.onMessageDuplicateListener != null && messageInfo != null) {
                    this.onMessageDuplicateListener.onMessageDuplicated(iMessage.getMessageId(), messageInfo.messageFrom, iMessage.getMessageFrom(), System.currentTimeMillis() - messageInfo.messageReceiveTime);
                }
                return true;
            }
            this.mP2pBufferMap.put(getFilterKey(iMessage), new MessageInfo(iMessage.getMessageFrom(), System.currentTimeMillis()));
            return false;
        }
        return false;
    }

    public static class MessageInfo {
        public final int messageFrom;
        public final long messageReceiveTime;

        public MessageInfo(int i, long j) {
            this.messageFrom = i;
            this.messageReceiveTime = j;
        }
    }

    public DeduplicateInterceptorWithType(OnMessageDuplicateListener onMessageDuplicateListener, int i) {
        this.onMessageDuplicateListener = onMessageDuplicateListener;
        this.mRoomBufferMap = new LimitedSizeHashMap(Math.max(i, 512));
        this.mP2pBufferMap = new LimitedSizeHashMap(Math.max(i, 512));
    }
}
