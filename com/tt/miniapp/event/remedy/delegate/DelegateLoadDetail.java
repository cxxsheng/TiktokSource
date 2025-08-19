package com.tt.miniapp.event.remedy.delegate;

import com.tt.miniapp.event.remedy.AbsEventDelegate;
import com.tt.miniapp.event.remedy.EventEntity;
import com.tt.miniapp.event.remedy.InnerEventHandler;

/* loaded from: classes4.dex */
public class DelegateLoadDetail extends AbsEventDelegate {
    public DelegateLoadDetail(InnerEventHandler innerEventHandler) {
        super(innerEventHandler);
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public boolean handle(EventEntity eventEntity) {
        if (!"load_detail".equals(eventEntity.eventName)) {
            return false;
        }
        if (eventEntity.innerHandled) {
            keepKeyVal(eventEntity);
            addOrUpdate(eventEntity);
            return true;
        }
        boolean zRemove = remove(eventEntity);
        if (eventEntity.eventData.optInt("load_type", 1) != 0) {
            return false;
        }
        return !zRemove;
    }
}
