package com.tt.miniapp.event.remedy.delegate;

import com.tt.miniapp.event.remedy.AbsEventDelegate;
import com.tt.miniapp.event.remedy.EventEntity;
import com.tt.miniapp.event.remedy.InnerEventHandler;

/* loaded from: classes4.dex */
public class DelegateStayPage extends AbsEventDelegate {
    public DelegateStayPage(InnerEventHandler innerEventHandler) {
        super(innerEventHandler);
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public boolean handle(EventEntity eventEntity) {
        if (!"stay_page".equals(eventEntity.eventName)) {
            return false;
        }
        if (eventEntity.innerHandled) {
            keepKeyVal(eventEntity);
            addOrUpdate(eventEntity);
            return true;
        }
        return !remove(eventEntity);
    }
}
