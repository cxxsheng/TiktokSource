package com.bytedance.im.core.model;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes19.dex */
public interface IConvReadInfoHelper {
    HashMap<Long, ParticipantIndexInfo> getConReadInfo(String str);

    MessageReadStatusModel getMsgReadInfo(Message message);

    void updateNetReadInfo(List<String> list, String str);
}
