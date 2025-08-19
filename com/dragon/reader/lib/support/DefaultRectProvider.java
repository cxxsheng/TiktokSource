package com.dragon.reader.lib.support;

import X.C2216451BiC;
import X.HandlerC2216431BiA;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.DataDispatcher;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.interfaces.IRectProvider;
import com.dragon.reader.lib.interfaces.ReaderLayoutMetrics;
import com.dragon.reader.lib.model.ImmutableRect;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes43.dex */
public class DefaultRectProvider implements IRectProvider, IClient {
    public final DataDispatcher<Rect> a;
    public ReaderClient b;
    public int c;
    public final HandlerC2216431BiA e;
    public final CountDownLatch d = new CountDownLatch(1);
    public volatile ReaderLayoutMetrics layoutMetricsCache = new ReaderLayoutMetrics();

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.a.onDestroy();
        this.b = null;
    }

    @Override // com.dragon.reader.lib.interfaces.IRectProvider
    public final Rect getRect() {
        ImmutableRect content = getLayoutMetrics().getContent();
        content.getClass();
        return new Rect(content.LIZIZ, content.LIZJ, content.right, content.LIZLLL);
    }

    public void resetContentRect() {
        ReaderLog.info("DefaultRectProvider", "resetContentRect", new Object[0]);
        this.layoutMetricsCache = new ReaderLayoutMetrics();
    }

    public DefaultRectProvider() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1BiA
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r6) {
                /*
                    r5 = this;
                    super.handleMessage(r6)
                    com.dragon.reader.lib.support.DefaultRectProvider r0 = r5.r
                    com.dragon.reader.lib.ReaderClient r0 = r0.b
                    r3 = 1
                    r4 = 0
                    if (r0 == 0) goto L4a
                    com.dragon.reader.lib.pager.AbsFrameController r0 = r0.getFrameController()
                    android.view.View r1 = r0.getCurrentView()
                    if (r1 == 0) goto L4a
                    android.view.ViewParent r0 = r1.getParent()
                    boolean r0 = r0 instanceof com.dragon.reader.lib.pager.FramePager
                    if (r0 == 0) goto L4a
                    android.view.ViewParent r1 = r1.getParent()
                    android.view.View r1 = (android.view.View) r1
                    int r0 = r1.getMeasuredWidth()
                    if (r0 <= 0) goto L4a
                    int r0 = r1.getMeasuredHeight()
                    if (r0 <= 0) goto L4a
                    r0 = 1
                L30:
                    java.lang.String r2 = "DefaultRectProvider"
                    if (r0 == 0) goto L4c
                    java.lang.String r1 = "framePager已有宽高，等待结束"
                    java.lang.Object[] r0 = new java.lang.Object[r4]
                    com.dragon.reader.lib.util.ReaderLog.info(r2, r1, r0)
                    com.dragon.reader.lib.support.DefaultRectProvider r0 = r5.r
                    java.util.concurrent.CountDownLatch r0 = r0.d
                    r0.countDown()
                    com.dragon.reader.lib.support.DefaultRectProvider r0 = r5.r
                    X.1BiA r0 = r0.e
                    com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
                    return
                L4a:
                    r0 = 0
                    goto L30
                L4c:
                    java.lang.String r1 = "等待获取framePager的宽高，耗时5ms"
                    java.lang.Object[] r0 = new java.lang.Object[r4]
                    com.dragon.reader.lib.util.ReaderLog.info(r2, r1, r0)
                    com.dragon.reader.lib.support.DefaultRectProvider r0 = r5.r
                    X.1BiA r2 = r0.e
                    r0 = 5
                    r2.sendEmptyMessageDelayed(r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC2216431BiA.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "DefaultRectProvider_<init>_mHandle");
        this.e = (HandlerC2216431BiA) transmitHandler;
        this.a = new DataDispatcher<>(null, new C2216451BiC(this));
    }

    @Override // com.dragon.reader.lib.interfaces.IRectProvider
    public final ReaderLayoutMetrics getLayoutMetrics() throws InterruptedException {
        ReaderLayoutMetrics readerLayoutMetrics;
        ReaderLayoutMetrics readerLayoutMetrics2 = this.layoutMetricsCache;
        ReaderClient readerClient = this.b;
        if (readerClient != null && !readerClient.l) {
            if (readerLayoutMetrics2.getContent().LIZ) {
                View currentView = this.b.getFrameController().getCurrentView();
                if (currentView != null && (currentView.getParent() instanceof FramePager)) {
                    View view = (View) currentView.getParent();
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0) {
                        readerLayoutMetrics = new ReaderLayoutMetrics(measuredWidth, measuredHeight, LJFF(measuredWidth, measuredHeight));
                        ReaderLog.info("DefaultRectProvider", "content rect:%s", readerLayoutMetrics.getContent());
                    } else {
                        try {
                            ReaderLog.info("DefaultRectProvider", "获取不到framePager的宽高，等待一下", new Object[0]);
                            sendEmptyMessage(1);
                            this.d.await(100L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e) {
                            ReaderLog.error("DefaultRectProvider", Log.getStackTraceString(e), new Object[0]);
                        }
                        readerLayoutMetrics = readerLayoutMetrics2;
                        ReaderLog.info("DefaultRectProvider", "content rect:%s", readerLayoutMetrics.getContent());
                    }
                } else {
                    readerLayoutMetrics = readerLayoutMetrics2;
                    ReaderLog.info("DefaultRectProvider", "content rect:%s", readerLayoutMetrics.getContent());
                }
            } else {
                readerLayoutMetrics = readerLayoutMetrics2;
            }
            int pageTurnMode = this.b.getReaderConfig().getPageTurnMode();
            if (pageTurnMode != this.c && ReaderUtils.LIZLLL(pageTurnMode) != ReaderUtils.LIZLLL(this.c)) {
                this.c = this.b.getReaderConfig().getPageTurnMode();
                readerLayoutMetrics = new ReaderLayoutMetrics();
                ReaderLog.info("DefaultRectProvider", "reset content due to turn direction changed", new Object[0]);
            }
            if (readerLayoutMetrics.getContent().LIZ) {
                View currentView2 = this.b.getFrameController().getCurrentView();
                if (currentView2 != null) {
                    View view2 = (View) currentView2.getParent();
                    if (view2 instanceof FramePager) {
                        int measuredWidth2 = view2.getMeasuredWidth();
                        int measuredHeight2 = view2.getMeasuredHeight();
                        if (measuredWidth2 > 0 && measuredHeight2 > 0) {
                            readerLayoutMetrics = new ReaderLayoutMetrics(measuredWidth2, measuredHeight2, LJFF(measuredWidth2, measuredHeight2));
                        } else {
                            ReaderLog.info("DefaultRectProvider", "get rect again failed", new Object[0]);
                        }
                    }
                }
                ReaderLog.info("DefaultRectProvider", "get rect again, content rect:%s", readerLayoutMetrics.getContent());
            }
            if (readerLayoutMetrics != readerLayoutMetrics2) {
                this.layoutMetricsCache = readerLayoutMetrics;
            }
            return readerLayoutMetrics;
        }
        ReaderLog.info("DefaultRectProvider", "getRect while client not available, content rect:%s", readerLayoutMetrics2.getContent());
        return readerLayoutMetrics2;
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.b = readerClient;
        this.c = readerClient.getReaderConfig().getPageTurnMode();
    }

    @Override // X.InterfaceC2216421Bi9
    public final void dispatch(Rect rect) {
        ReaderLog.info("DefaultRectProvider", "dispatch rect:%s, content rect:%s", rect, this.layoutMetricsCache.getContent());
        DataDispatcher<Rect> dataDispatcher = this.a;
        ImmutableRect content = this.layoutMetricsCache.getContent();
        content.getClass();
        dataDispatcher.dispatch(new Rect(content.LIZIZ, content.LIZJ, content.right, content.LIZLLL));
    }

    public final ImmutableRect LJFF(int i, int i2) {
        IReaderConfig readerConfig = this.b.getReaderConfig();
        int marginTop = readerConfig.getMarginTop();
        int marginBottom = readerConfig.getMarginBottom();
        int marginLeft = readerConfig.getMarginLeft();
        int marginRight = i - readerConfig.getMarginRight();
        if (readerConfig.isUpDownPageMode()) {
            return new ImmutableRect(marginLeft, 0, marginRight, i2);
        }
        return new ImmutableRect(marginLeft, marginTop + readerConfig.getConcaveHeight(), marginRight, i2 - marginBottom);
    }
}
