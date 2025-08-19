package com.bytedance.im.core.client;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;

/* loaded from: classes37.dex */
public interface SortOrderCalculator {
    long calculate(Conversation conversation);

    boolean needCalculate(Message message);
}
