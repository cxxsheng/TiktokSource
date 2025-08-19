package com.bytedance.android.shopping.store.home.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class StoreUserActionEvent extends BaseMetricsEvent2 {

    @EventKey("action")
    public Integer action;

    public final Integer getAction() {
        return this.action;
    }

    public StoreUserActionEvent() {
        super("store_user_action_event");
    }

    public final void setAction(Integer num) {
        this.action = num;
    }
}
