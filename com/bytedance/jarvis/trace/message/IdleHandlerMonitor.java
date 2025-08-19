package com.bytedance.jarvis.trace.message;

import X.C1261020ioL;
import android.os.MessageQueue;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class IdleHandlerMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static final class MonitoredIdleHandlers extends ArrayList<MessageQueue.IdleHandler> {
        public MonitoredIdleHandlers(ArrayList<MessageQueue.IdleHandler> arrayList) {
            super(arrayList);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(MessageQueue.IdleHandler idleHandler) {
            if (idleHandler != null) {
                return super.add((MonitoredIdleHandlers) new C1261020ioL(idleHandler));
            }
            return super.add((MonitoredIdleHandlers) idleHandler);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            if (obj instanceof C1261020ioL) {
                return super.remove(obj);
            }
            for (int i = 0; i < size(); i++) {
                MessageQueue.IdleHandler idleHandler = get(i);
                if (idleHandler instanceof C1261020ioL) {
                    if (Objects.equals(((C1261020ioL) idleHandler).LIZ, obj)) {
                        if (remove(i) == null) {
                            return false;
                        }
                        return true;
                    }
                } else if (Objects.equals(idleHandler, obj)) {
                    if (remove(i) == null) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
