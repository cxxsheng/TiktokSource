package com.bytedance.common.wschannel.converter;

import android.text.TextUtils;
import com.bytedance.common.wschannel.model.Frame;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.wire.Wire;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.ByteString;

/* loaded from: classes49.dex */
public class WireConverter implements MsgConverter {
    public static String appendServerTiming(String str) {
        StringBuilder sb;
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = (sb = new StringBuilder(str)).indexOf("ttnet;")) < 0) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recv_time=");
        sb2.append(System.currentTimeMillis());
        sb2.append(";");
        sb.insert(iIndexOf + 6, StringBuilderCache.release(sb2));
        return sb.toString();
    }

    @Override // com.bytedance.common.wschannel.converter.MsgConverter
    public WsChannelMsg decode(byte[] bArr) {
        Frame frameDecode = Frame.ADAPTER.decode(bArr);
        long jLongValue = ((Long) Wire.get(frameDecode.seqid, Frame.DEFAULT_SEQID)).longValue();
        long jLongValue2 = ((Long) Wire.get(frameDecode.logid, Frame.DEFAULT_LOGID)).longValue();
        int iIntValue = ((Integer) Wire.get(frameDecode.service, Frame.DEFAULT_SERVICE)).intValue();
        int iIntValue2 = ((Integer) Wire.get(frameDecode.method, Frame.DEFAULT_METHOD)).intValue();
        List<Frame.ExtendedEntry> list = (List) Wire.get(frameDecode.headers, Collections.emptyList());
        String str = (String) Wire.get(frameDecode.payload_encoding, "");
        String str2 = (String) Wire.get(frameDecode.payload_type, "");
        byte[] byteArray = ((ByteString) Wire.get(frameDecode.payload, Frame.DEFAULT_PAYLOAD)).toByteArray();
        String str3 = (String) Wire.get(frameDecode.serverTiming, "");
        String str4 = (String) Wire.get(frameDecode.msgId, "");
        WsChannelMsg wsChannelMsg = new WsChannelMsg();
        wsChannelMsg.setLogId(jLongValue2);
        wsChannelMsg.setSeqId(jLongValue);
        wsChannelMsg.setService(iIntValue);
        wsChannelMsg.setMethod(iIntValue2);
        if (list != null && list.size() >= 0) {
            ArrayList arrayList = new ArrayList();
            for (Frame.ExtendedEntry extendedEntry : list) {
                WsChannelMsg.MsgHeader msgHeader = new WsChannelMsg.MsgHeader();
                msgHeader.setKey((String) Wire.get(extendedEntry.key, ""));
                msgHeader.setValue((String) Wire.get(extendedEntry.value, ""));
                arrayList.add(msgHeader);
            }
            wsChannelMsg.setMsgHeaders(arrayList);
        }
        wsChannelMsg.setPayloadEncoding(str);
        wsChannelMsg.setPayloadType(str2);
        wsChannelMsg.setPayload(byteArray);
        String strAppendServerTiming = appendServerTiming(str3);
        if (!TextUtils.isEmpty(strAppendServerTiming)) {
            str3 = strAppendServerTiming;
        }
        wsChannelMsg.setServerTiming(str3);
        wsChannelMsg.setMsgId(str4);
        return wsChannelMsg;
    }

    @Override // com.bytedance.common.wschannel.converter.MsgConverter
    public byte[] encode(WsChannelMsg wsChannelMsg) {
        ByteString byteStringOf;
        if (wsChannelMsg == null) {
            return null;
        }
        if (wsChannelMsg.getPayload() != null) {
            byteStringOf = ByteString.of(wsChannelMsg.getPayload());
        } else {
            byteStringOf = ByteString.EMPTY;
        }
        Frame.Builder builder = new Frame.Builder();
        builder.logid(Long.valueOf(wsChannelMsg.getLogId()));
        builder.seqid(Long.valueOf(wsChannelMsg.getSeqId()));
        builder.service(Integer.valueOf(wsChannelMsg.getService()));
        builder.payload_encoding(wsChannelMsg.getPayloadEncoding());
        builder.payload_type(wsChannelMsg.getPayloadType());
        builder.payload(byteStringOf);
        builder.method(Integer.valueOf(wsChannelMsg.getMethod()));
        List<WsChannelMsg.MsgHeader> msgHeaders = wsChannelMsg.getMsgHeaders();
        ArrayList arrayList = new ArrayList();
        if (msgHeaders != null) {
            for (WsChannelMsg.MsgHeader msgHeader : msgHeaders) {
                Frame.ExtendedEntry.Builder builder2 = new Frame.ExtendedEntry.Builder();
                builder2.key(msgHeader.getKey());
                builder2.value(msgHeader.getValue());
                arrayList.add(builder2.build());
            }
        }
        if (!arrayList.isEmpty()) {
            builder.headers(arrayList);
        }
        return Frame.ADAPTER.encode(builder.build());
    }
}
