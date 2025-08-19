package com.bytedance.android.livesdk.performance.playerstall;

import X.InterfaceC935640aLX;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes16.dex */
public class LivePlayerStallMonitor implements InterfaceC935640aLX {
    public final LivePlayerStallManager LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public final CopyOnWriteArrayList<Long> LJII = new CopyOnWriteArrayList<>();
    public volatile boolean LJIIIIZZ = false;

    public List<Long> getVideoOriginInfo() {
        return this.LJII;
    }

    public synchronized void start() {
        if (!this.LJIIIIZZ && this.LIZ != null) {
            this.LJIIIIZZ = true;
            this.LIZIZ = 0L;
            this.LIZJ = 0L;
            this.LIZLLL = 0L;
            this.LJ = 0L;
            this.LJFF = 0L;
            this.LJI = 0L;
            this.LJII.clear();
            this.LIZ.LIZ.addIfAbsent(this);
        }
    }

    public synchronized Map<String, Long> stop() {
        if (this.LJIIIIZZ && this.LIZ != null) {
            this.LJIIIIZZ = false;
            this.LIZ.LIZ.remove(this);
            Map<String, Long> mapLIZ = LIZ();
            this.LIZIZ = 0L;
            this.LIZJ = 0L;
            this.LIZLLL = 0L;
            this.LJ = 0L;
            this.LJFF = 0L;
            this.LJI = 0L;
            this.LJII.clear();
            return mapLIZ;
        }
        return null;
    }

    public final Map<String, Long> LIZ() {
        HashMap map = new HashMap();
        map.put("video_render_stall_count", Long.valueOf(this.LIZIZ));
        map.put("video_render_stall_duration", Long.valueOf(this.LIZJ));
        map.put("audio_stall_count", Long.valueOf(this.LIZLLL));
        map.put("audio_stall_duration", Long.valueOf(this.LJ));
        map.put("net_stall_count", Long.valueOf(this.LJFF));
        map.put("net_stall_duration", Long.valueOf(this.LJI));
        return map;
    }

    public LivePlayerStallMonitor(LivePlayerStallManager livePlayerStallManager) {
        this.LIZ = livePlayerStallManager;
    }

    @Override // X.InterfaceC935640aLX
    public final void onAudioStall(Long l) {
        this.LIZLLL++;
        this.LJ += l.longValue();
    }

    @Override // X.InterfaceC935640aLX
    public final void onStreamNetStall(Long l) {
        this.LJFF++;
        this.LJI += l.longValue();
    }

    @Override // X.InterfaceC935640aLX
    public final void onVideoRenderStall(Long l) {
        this.LIZIZ++;
        this.LIZJ += l.longValue();
        this.LJII.add(l);
    }
}
