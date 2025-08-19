package org.greenrobot.eventbus;

import java.util.List;

/* loaded from: classes46.dex */
public interface IFastEventBus {
    Class getFastEventBusSubscriberClass();

    List<FastSubscriberMethod> getSubscriberEventTypes();
}
