package com.ss.android.ugc.aweme.power.frame;

import X.C1282400jMp;
import X.C20038213Lt;
import X.C20057313Tc;
import X.C20153513mc;
import X.C20154213mj;
import X.InterfaceC1288270jWI;
import X.InterfaceC20154813mp;
import X.InterfaceC20154913mq;
import X.InterfaceC791210Uu4;
import X.RunnableC20154313mk;
import X.RunnableC20154413ml;
import X.RunnableC20154513mm;
import X.RunnableC20154613mn;
import Y.AObjectS44S0000000_40;
import Y.ARunnableS20S0110000_40;
import Y.ARunnableS53S1100000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class PowerFeedManager implements InterfaceC791210Uu4<C20057313Tc>, InterfaceC1288270jWI {
    public static volatile PowerFeedManager v;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public PowerFeedComponent f;
    public String h;
    public C20153513mc k;
    public int g = -1;
    public C20154213mj i = new C20154213mj();
    public final FIFOCache<String, C20154213mj> j = new FIFOCache<>(10);
    public String l = null;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f11775m = Boolean.FALSE;
    public boolean n = false;
    public boolean o = false;
    public final List<InterfaceC20154813mp> p = new ArrayList();
    public final List<InterfaceC20154913mq> q = new ArrayList();
    public final RunnableC20154313mk r = new RunnableC20154313mk(this);
    public final RunnableC20154413ml s = new Runnable() { // from class: X.13ml
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.a.p) {
                Iterator it = ((ArrayList) this.a.p).iterator();
                while (it.hasNext()) {
                    ((InterfaceC20154813mp) it.next()).LIZJ(this.a.f11775m.booleanValue());
                }
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC20154613mn f11776t = new Runnable() { // from class: X.13mn
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.a.p) {
                Iterator it = ((ArrayList) this.a.p).iterator();
                while (it.hasNext()) {
                    ((InterfaceC20154813mp) it.next()).LIZIZ(this.a.g);
                }
            }
        }
    };
    public final RunnableC20154513mm u = new Runnable() { // from class: X.13mm
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.a.p) {
                Iterator it = ((ArrayList) this.a.q).iterator();
                while (it.hasNext()) {
                    ((InterfaceC20154913mq) it.next()).LIZ(Boolean.valueOf(this.a.o));
                }
            }
        }
    };

    /* loaded from: classes3.dex */
    public static class FIFOCache<String, VideoInfo> extends LinkedHashMap<String, VideoInfo> {
        public LinkedList<VideoInfo> cacheQueue;
        public int cacheSize;

        public VideoInfo getFromCacheQueue() {
            return this.cacheQueue.poll();
        }

        public FIFOCache(int i) {
            super(i, 0.75f, true);
            this.cacheQueue = new LinkedList<>();
            this.cacheSize = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            if (size() > this.cacheSize) {
                this.cacheQueue.add(entry.getValue());
                return true;
            }
            return false;
        }
    }

    public static PowerFeedManager LIZJ() {
        if (v == null) {
            synchronized (PowerFeedManager.class) {
                if (v == null) {
                    v = new PowerFeedManager();
                }
            }
        }
        return v;
    }

    public final String LIZIZ() {
        IPadCommonService iPadCommonServiceLIZJ;
        if (this.l == null && (iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ()) != null) {
            this.l = (String) iPadCommonServiceLIZJ.LJJIFFI(new AObjectS44S0000000_40(2), new AObjectS44S0000000_40(3));
        }
        return this.l;
    }

    public final void LIZLLL() {
        String aid;
        boolean z;
        if (!this.a) {
            return;
        }
        try {
            PowerFeedComponent powerFeedComponent = this.f;
            if (powerFeedComponent != null) {
                Aweme currentAweme = powerFeedComponent.getCurrentAweme();
                if (currentAweme != null) {
                    aid = currentAweme.getAid();
                } else {
                    aid = null;
                }
                String str = this.h;
                if (aid == str && str != null) {
                    z = false;
                } else {
                    z = true;
                    C20154213mj c20154213mj = this.j.get(aid);
                    this.h = aid;
                    if (c20154213mj == null) {
                        C20154213mj fromCacheQueue = this.j.getFromCacheQueue();
                        int awemeType = -1;
                        if (fromCacheQueue == null) {
                            fromCacheQueue = new C20154213mj();
                            fromCacheQueue.LJ = aid;
                            if (this.b) {
                                IFeedViewHolder currentViewHolder = this.f.getCurrentViewHolder();
                                if (currentViewHolder != null) {
                                    awemeType = currentViewHolder.getAwemeType();
                                }
                                fromCacheQueue.LIZ = awemeType;
                            }
                            if (this.c) {
                                PowerFeedComponent powerFeedComponent2 = this.f;
                                powerFeedComponent2.getClass();
                                fromCacheQueue.LIZJ = IDanmakuService.LIZ.getInstance().v0(powerFeedComponent2.getCurrentAweme());
                            }
                        } else {
                            fromCacheQueue.LIZ = -1;
                            fromCacheQueue.LIZIZ = 0.0f;
                            fromCacheQueue.LIZJ = false;
                            fromCacheQueue.LIZLLL = false;
                            fromCacheQueue.LJ = aid;
                            if (this.b) {
                                IFeedViewHolder currentViewHolder2 = this.f.getCurrentViewHolder();
                                if (currentViewHolder2 != null) {
                                    awemeType = currentViewHolder2.getAwemeType();
                                }
                                fromCacheQueue.LIZ = awemeType;
                            }
                            if (this.c) {
                                PowerFeedComponent powerFeedComponent3 = this.f;
                                powerFeedComponent3.getClass();
                                fromCacheQueue.LIZJ = IDanmakuService.LIZ.getInstance().v0(powerFeedComponent3.getCurrentAweme());
                            }
                        }
                        this.j.put(this.h, fromCacheQueue);
                        this.i = fromCacheQueue;
                    } else {
                        this.i = c20154213mj;
                    }
                    this.r.run();
                }
                if (ABConfig.LIZJ()) {
                    C1282400jMp.LIZ("refreshVideoInfo, aid changed:" + z + ",type:" + this.i.LIZ + ",rate:" + this.i.LIZIZ + ", aid:" + aid);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.fra2.pow3", "refvii", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1288270jWI
    public final void LIZ(boolean z) {
        C20038213Lt.LIZ().LIZIZ(0L, new ARunnableS20S0110000_40(this, z, 1));
    }

    @Override // X.InterfaceC791210Uu4
    public final void accept(C20057313Tc c20057313Tc) {
        String str = c20057313Tc.LIZIZ;
        if (this.i.LIZIZ == 0.0f) {
            C20038213Lt.LIZ().LIZIZ(0L, new ARunnableS53S1100000_40(this, str, 10));
        }
    }

    public final void LJ(InterfaceC20154813mp interfaceC20154813mp) {
        synchronized (this.p) {
            if (!((ArrayList) this.p).contains(interfaceC20154813mp)) {
                ((ArrayList) this.p).add(interfaceC20154813mp);
                this.e = true;
                if (this.n) {
                    interfaceC20154813mp.LIZJ(this.f11775m.booleanValue());
                }
            }
        }
    }
}
