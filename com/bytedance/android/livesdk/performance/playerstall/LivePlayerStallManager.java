package com.bytedance.android.livesdk.performance.playerstall;

import X.InterfaceC935640aLX;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes16.dex */
public class LivePlayerStallManager implements InterfaceC935640aLX {
    public final CopyOnWriteArrayList<InterfaceC935640aLX> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC935640aLX
    public void onAudioStall(Long l) {
        Iterator<InterfaceC935640aLX> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onAudioStall(l);
        }
    }

    @Override // X.InterfaceC935640aLX
    public void onStreamNetStall(Long l) {
        Iterator<InterfaceC935640aLX> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onStreamNetStall(l);
        }
    }

    @Override // X.InterfaceC935640aLX
    public void onVideoRenderStall(Long l) {
        Iterator<InterfaceC935640aLX> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onVideoRenderStall(l);
        }
    }
}
