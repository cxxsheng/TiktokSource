package com.bytedance.android.livesdkapi.ws.host;

import X.C1DG2;
import X.C1DGE;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.common.utility.collection.WeakContainer;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class LiveHostWsMessageBridge {
    public static volatile LiveHostWsMessageBridge LJII;
    public C1DGE LIZ;
    public final WeakContainer<C1DG2> LIZIZ = new WeakContainer<>();
    public final WeakContainer<C1DG2> LIZJ = new WeakContainer<>();
    public final WeakContainer<C1DG2> LIZLLL = new WeakContainer<>();
    public final WeakContainer<C1DG2> LJ = new WeakContainer<>();
    public final WeakContainer<C1DG2> LJFF = new WeakContainer<>();
    public final WeakContainer<C1DG2> LJI = new WeakContainer<>();

    public static LiveHostWsMessageBridge LIZ() {
        if (LJII == null) {
            synchronized (LiveWsMessage.class) {
                if (LJII == null) {
                    LJII = new LiveHostWsMessageBridge();
                }
            }
        }
        return LJII;
    }

    public void registerDynamicStrategyListener(C1DG2 c1dg2) {
        if (c1dg2 == null) {
            return;
        }
        this.LJ.add(c1dg2);
    }

    public final void LIZIZ(LiveWsMessage liveWsMessage) {
        Iterator<C1DG2> it = this.LJFF.iterator();
        while (it.hasNext()) {
            C1DG2 next = it.next();
            if (next != null) {
                next.LIZ(liveWsMessage);
            }
        }
    }

    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
        Iterator<C1DG2> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceiveConnectEvent(liveWsConnectState, jSONObject);
        }
        Iterator<C1DG2> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            it2.next().onReceiveConnectEvent(liveWsConnectState, jSONObject);
        }
        Iterator<C1DG2> it3 = this.LJFF.iterator();
        while (it3.hasNext()) {
            it3.next().onReceiveConnectEvent(liveWsConnectState, jSONObject);
        }
    }
}
