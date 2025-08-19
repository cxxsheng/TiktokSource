package com.ss.android.ugc.aweme.feed.danmaku.statistic;

import X.RunnableC2320708wM;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuFrameDataMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class DanmakuFrameDataMonitor {
    public final TransmitHandler LIZ;
    public ArrayList<Long> LIZIZ;
    public volatile long LIZJ;
    public long LIZLLL;
    public String LJ;
    public boolean LJFF;
    public volatile boolean LJI;
    public final RunnableC2320708wM LJII;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.08wM] */
    public DanmakuFrameDataMonitor() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanmakuFrameDataMonitor_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new ArrayList<>();
        this.LIZLLL = -1L;
        this.LJ = "";
        this.LJII = new Runnable() { // from class: X.08wM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DanmakuFrameDataMonitor danmakuFrameDataMonitor = this.a;
                danmakuFrameDataMonitor.LIZLLL = -1L;
                danmakuFrameDataMonitor.LJFF = false;
            }
        };
    }

    public final void LIZ() {
        this.LIZLLL = -1L;
        this.LJFF = false;
        if (this.LJI || this.LIZIZ.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.LIZIZ);
        long j = this.LIZJ;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = 0L;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DanmakuFrameDataMonitor$report$1(arrayList, this, j, null), 2, null);
    }
}
