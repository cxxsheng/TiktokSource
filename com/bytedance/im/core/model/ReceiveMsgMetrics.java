package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.MsgTracePath;
import java.util.Map;

/* loaded from: classes29.dex */
public class ReceiveMsgMetrics {
    public final MsgTracePath LIZ;
    public final Map<String, Long> LIZIZ;
    public final int LIZJ;
    public final TraceStruct traceStruct;

    public ReceiveMsgMetrics(TraceStruct traceStruct, MsgTracePath msgTracePath, Map<String, Long> map, Integer num) {
        this.traceStruct = traceStruct;
        this.LIZ = msgTracePath;
        this.LIZIZ = map;
        this.LIZJ = num.intValue();
    }

    public static ReceiveMsgMetrics LIZ(TraceStruct traceStruct, MsgTracePath msgTracePath, Map<String, Long> map, Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return new ReceiveMsgMetrics(traceStruct, msgTracePath, map, Integer.valueOf(iIntValue));
    }
}
