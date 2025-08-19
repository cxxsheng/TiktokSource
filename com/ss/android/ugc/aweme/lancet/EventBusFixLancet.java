package com.ss.android.ugc.aweme.lancet;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import org.greenrobot.eventbus.EventBusException;

/* loaded from: classes21.dex */
public class EventBusFixLancet {
    public void register(Object obj) {
        try {
            Origin.callVoid();
        } catch (EventBusException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.eve17", "reg", "org/greenrobot/eventbus/EventBusException", ProfileManager.VERSION);
        }
    }
}
