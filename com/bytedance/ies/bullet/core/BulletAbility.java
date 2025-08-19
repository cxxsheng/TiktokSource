package com.bytedance.ies.bullet.core;

import X.C1528970pmW;
import X.C1528980pmX;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletAbility implements IBulletAbility {
    public final String bid;

    public String getBid() {
        return this.bid;
    }

    public BulletAbility(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.bid = bid;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletAbility
    public IBulletContainer getIBulletContainer(String sessionId) {
        String sessionId2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1528970pmW c1528970pmW = C1528970pmW.LIZIZ;
        String bid = getBid();
        c1528970pmW.getClass();
        Map<String, IBulletContainer> mapLIZ = c1528970pmW.LIZ(bid);
        if (mapLIZ == null) {
            return null;
        }
        for (Object obj : mapLIZ.keySet()) {
            IBulletContainer iBulletContainer = mapLIZ.get(obj);
            if (iBulletContainer != null) {
                sessionId2 = iBulletContainer.getSessionId();
            } else {
                sessionId2 = null;
            }
            if (Intrinsics.areEqual(sessionId2, sessionId)) {
                return mapLIZ.get(obj);
            }
        }
        return null;
    }

    public void onAppStateChange(AppState state) {
        IEvent iEvent;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1528980pmX.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iEvent = new IEvent() { // from class: X.0pmd
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "appResignActive";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return null;
                    }
                };
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            iEvent = new IEvent() { // from class: X.0pmc
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "appBecomeActive";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            };
        }
        Map<String, IBulletContainer> mapLIZ = C1528970pmW.LIZIZ.LIZ(this.bid);
        if (mapLIZ != null) {
            Iterator<T> it = mapLIZ.values().iterator();
            while (it.hasNext()) {
                ((IBulletContainer) it.next()).onEvent(iEvent);
            }
        }
    }

    public void dispatchEvent(String bid, IEvent event) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, IBulletContainer> mapLIZ = C1528970pmW.LIZIZ.LIZ(bid);
        if (mapLIZ != null) {
            Iterator<T> it = mapLIZ.values().iterator();
            while (it.hasNext()) {
                ((IBulletContainer) it.next()).onEvent(event);
            }
        }
    }
}
