package com.ss.android.ugc.aweme.feed.panel;

import X.C1977007i1;
import X.InterfaceC1234030i6o;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.ab.PlayTimingChangedLogAB;
import com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService;
import com.ss.android.ugc.aweme.lego.Lego;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedPanelPlayerService implements IFeedPanelPlayerService {
    public static volatile FeedPanelPlayerService LIZLLL;
    public volatile boolean LIZ;
    public volatile WeakReference<Aweme> LIZIZ;
    public final ConcurrentHashMap<WeakReference<Aweme>, WeakReference<InterfaceC1234030i6o>> LIZJ = new ConcurrentHashMap<>();

    public static FeedPanelPlayerService LJFF() {
        if (LIZLLL == null) {
            synchronized (FeedPanelPlayerService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedPanelPlayerService();
                }
            }
        }
        return LIZLLL;
    }

    public static IFeedPanelPlayerService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPanelPlayerService.class, false);
        if (serviceFromMap != null) {
            return (IFeedPanelPlayerService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final synchronized void LIZIZ() {
        ALog.i("FeedPanelPlayerService", "cancelChangePlayTiming");
        this.LIZ = false;
        this.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final void pausePlayer() {
        Aweme aweme;
        WeakReference<Aweme> weakReference = this.LIZIZ;
        String aid = null;
        if (weakReference != null) {
            aweme = weakReference.get();
        } else {
            aweme = null;
        }
        InterfaceC1234030i6o interfaceC1234030i6oLJI = LJI(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pausePlayer, ");
        sb.append(this.LIZ);
        sb.append(", ");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", ");
        sb.append(interfaceC1234030i6oLJI);
        ALog.i("FeedPanelPlayerService", StringBuilderCache.release(sb));
        if (this.LIZ && interfaceC1234030i6oLJI != null) {
            interfaceC1234030i6oLJI.pausePlayer();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final void pausePlayerAndCancelPlayTiming() {
        Aweme aweme;
        WeakReference<Aweme> weakReference = this.LIZIZ;
        String aid = null;
        if (weakReference != null) {
            aweme = weakReference.get();
        } else {
            aweme = null;
        }
        InterfaceC1234030i6o interfaceC1234030i6oLJI = LJI(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pausePlayerAndCancelPlayTiming, ");
        sb.append(this.LIZ);
        sb.append(", ");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", ");
        sb.append(interfaceC1234030i6oLJI);
        ALog.i("FeedPanelPlayerService", StringBuilderCache.release(sb));
        if (this.LIZ) {
            LIZIZ();
            if (interfaceC1234030i6oLJI != null) {
                interfaceC1234030i6oLJI.pausePlayer();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final void resumePlayer() {
        Aweme aweme;
        WeakReference<Aweme> weakReference = this.LIZIZ;
        String aid = null;
        if (weakReference != null) {
            aweme = weakReference.get();
        } else {
            aweme = null;
        }
        InterfaceC1234030i6o interfaceC1234030i6oLJI = LJI(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumePlayer, ");
        sb.append(this.LIZ);
        sb.append(", ");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", ");
        sb.append(interfaceC1234030i6oLJI);
        ALog.i("FeedPanelPlayerService", StringBuilderCache.release(sb));
        if (this.LIZ && interfaceC1234030i6oLJI != null) {
            interfaceC1234030i6oLJI.resumePlayer();
        }
    }

    public final InterfaceC1234030i6o LJI(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        for (Map.Entry<WeakReference<Aweme>, WeakReference<InterfaceC1234030i6o>> entry : this.LIZJ.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey().get(), aweme)) {
                return entry.getValue().get();
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final synchronized boolean LIZ(Aweme aweme) {
        String aid;
        if (((Boolean) PlayTimingChangedLogAB.LIZ.getValue()).booleanValue()) {
            Lego lego = Lego.INSTANCE;
            if (!lego.isColdBoot() || lego.isBootFinish()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isPlayTimingChanged, ");
                sb.append(this.LIZ);
                sb.append(", ");
                if (aweme == null) {
                    aid = null;
                } else {
                    aid = aweme.getAid();
                }
                sb.append(aid);
                sb.append(", ");
                sb.append(Log.getStackTraceString(new Throwable()));
                ALog.i("FeedPanelPlayerService", StringBuilderCache.release(sb));
            }
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final synchronized void LIZJ(Aweme aweme) {
        boolean zIsPlaying;
        InterfaceC1234030i6o interfaceC1234030i6oLJI = LJI(aweme);
        if (interfaceC1234030i6oLJI != null) {
            zIsPlaying = interfaceC1234030i6oLJI.isPlaying();
            if (zIsPlaying) {
                this.LIZ = true;
                this.LIZIZ = new WeakReference<>(aweme);
            }
        } else {
            zIsPlaying = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePlayTiming, isChanged = ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(zIsPlaying);
        sb.append(", ");
        sb.append(interfaceC1234030i6oLJI);
        sb.append(", ");
        sb.append(aweme.getAid());
        ALog.i("FeedPanelPlayerService", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.pannel.IFeedPanelPlayerService
    public final void LIZLLL(Aweme aweme, C1977007i1 c1977007i1) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayer, ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", ");
        sb.append(c1977007i1);
        ALog.i("FeedPanelPlayerService", StringBuilderCache.release(sb));
        if (aweme != null && !Intrinsics.areEqual(LJI(aweme), c1977007i1)) {
            this.LIZJ.put(new WeakReference<>(aweme), new WeakReference<>(c1977007i1));
        }
    }
}
