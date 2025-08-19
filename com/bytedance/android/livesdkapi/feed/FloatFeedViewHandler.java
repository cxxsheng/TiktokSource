package com.bytedance.android.livesdkapi.feed;

import X.C908800ZeF;
import X.InterfaceC908850ZeK;
import X.RunnableC908820ZeH;
import android.os.Handler;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FloatFeedViewHandler {
    public final int LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public C908800ZeF LIZLLL;
    public RunnableC908820ZeH LJ;
    public final Lazy LJFF;
    public IFloatFeedContext LJI;

    public interface IFloatFeedContext {

        public static final class DefaultImpls {
            public static long getShowDelay(IFloatFeedContext iFloatFeedContext) {
                return 2000L;
            }
        }

        ViewGroup getContainer();

        MessageHub getMessageHub();

        IRenderView getRenderView();

        Room getRoom();

        long getShowDelay();

        boolean isFeedEnable();
    }

    public FloatFeedViewHandler() {
        this(7);
    }

    public final void hide() {
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        if (this.LJ != null) {
            Handler handler = (Handler) this.LJFF.getValue();
            RunnableC908820ZeH runnableC908820ZeH = this.LJ;
            Intrinsics.checkNotNull(runnableC908820ZeH);
            QmiHandler.removeCallbacks2(handler, runnableC908820ZeH);
            this.LJ = null;
        }
        C908800ZeF c908800ZeF = this.LIZLLL;
        if (c908800ZeF != null && c908800ZeF.LJIILJJIL) {
            c908800ZeF.LJIILJJIL = false;
            IInteractFeedView iInteractFeedView = c908800ZeF.LJFF;
            if (iInteractFeedView != null) {
                iInteractFeedView.LJIIIZ();
            }
            IInteractFeedView iInteractFeedView2 = c908800ZeF.LJFF;
            if (iInteractFeedView2 != null) {
                iInteractFeedView2.onViewHolderUnSelected();
            }
            IInteractFeedView iInteractFeedView3 = c908800ZeF.LJFF;
            if (iInteractFeedView3 != null) {
                iInteractFeedView3.reset();
            }
            c908800ZeF.LJFF = null;
        }
        this.LIZLLL = null;
        this.LIZIZ = null;
    }

    public final void setFeedContext(IFloatFeedContext iFloatFeedContext) {
        this.LJI = iFloatFeedContext;
    }

    public FloatFeedViewHandler(int i) {
        this.LIZ = i;
        this.LJFF = LazyKt__LazyJVMKt.lazy((FloatFeedViewHandler$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FloatFeedViewHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void setPlayer(IRenderView iRenderView) {
        C908800ZeF c908800ZeF;
        IInteractFeedView iInteractFeedView;
        IInteractFeedView iInteractFeedView2;
        if (iRenderView != null && (c908800ZeF = this.LIZLLL) != null) {
            c908800ZeF.LIZLLL = iRenderView;
            IInteractFeedView iInteractFeedView3 = c908800ZeF.LJFF;
            if (iInteractFeedView3 != null) {
                iInteractFeedView3.setLivePlayerView(iRenderView);
            }
            String str = c908800ZeF.LJIIJ;
            if (str != null && (iInteractFeedView2 = c908800ZeF.LJFF) != null) {
                iInteractFeedView2.LJIILJJIL(str);
            }
            SeiAppData seiAppData = c908800ZeF.LJIIJJI;
            if (seiAppData != null && (iInteractFeedView = c908800ZeF.LJFF) != null) {
                iInteractFeedView.onSeiUpdated(seiAppData);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b A[PHI: r9
      0x007b: PHI (r9v1 org.json.JSONObject) = (r9v0 org.json.JSONObject), (r9v0 org.json.JSONObject), (r9v0 org.json.JSONObject), (r9v5 org.json.JSONObject) binds: [B:18:0x005a, B:20:0x0060, B:22:0x006c, B:24:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSei(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.onSei(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ZeH, java.lang.Runnable] */
    private final void show(Room room, ViewGroup viewGroup, IRenderView iRenderView, MessageHub messageHub, long j) {
        C908800ZeF c908800ZeF;
        C908800ZeF c908800ZeF2;
        C908800ZeF c908800ZeF3;
        IInteractFeedView iInteractFeedView;
        IInteractFeedView iInteractFeedView2;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        if (room == null) {
            return;
        }
        if (this.LJ != null) {
            Handler handler = (Handler) this.LJFF.getValue();
            RunnableC908820ZeH runnableC908820ZeH = this.LJ;
            Intrinsics.checkNotNull(runnableC908820ZeH);
            QmiHandler.removeCallbacks2(handler, runnableC908820ZeH);
        }
        if (viewGroup != null) {
            c908800ZeF = new C908800ZeF(viewGroup, this.LIZ);
        } else {
            c908800ZeF = null;
        }
        this.LIZLLL = c908800ZeF;
        if (c908800ZeF != null) {
            ((LinkedHashMap) c908800ZeF.LJIILL).clear();
            System.currentTimeMillis();
            c908800ZeF.LJI = room;
            c908800ZeF.LJIIL = "";
            c908800ZeF.LJIILIIL = "";
            c908800ZeF.LIZ();
            c908800ZeF.LJII = 0;
            c908800ZeF.LJIIIZ = 0;
            InterfaceC908850ZeK interfaceC908850ZeK = c908800ZeF.LJ;
            if (interfaceC908850ZeK != null) {
                interfaceC908850ZeK.resetSeiTime();
            }
        }
        if (iRenderView != null && (c908800ZeF3 = this.LIZLLL) != null) {
            c908800ZeF3.LIZLLL = iRenderView;
            IInteractFeedView iInteractFeedView3 = c908800ZeF3.LJFF;
            if (iInteractFeedView3 != null) {
                iInteractFeedView3.setLivePlayerView(iRenderView);
            }
            String str = c908800ZeF3.LJIIJ;
            if (str != null && (iInteractFeedView2 = c908800ZeF3.LJFF) != null) {
                iInteractFeedView2.LJIILJJIL(str);
            }
            SeiAppData seiAppData = c908800ZeF3.LJIIJJI;
            if (seiAppData != null && (iInteractFeedView = c908800ZeF3.LJFF) != null) {
                iInteractFeedView.onSeiUpdated(seiAppData);
            }
        }
        if (messageHub != null && (c908800ZeF2 = this.LIZLLL) != null) {
            c908800ZeF2.LIZJ = messageHub;
            IInteractFeedView iInteractFeedView4 = c908800ZeF2.LJFF;
            if (iInteractFeedView4 != null) {
                iInteractFeedView4.L0(messageHub);
            }
        }
        ?? r1 = new Runnable() { // from class: X.0ZeH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C908800ZeF c908800ZeF4 = this.a.LIZLLL;
                if (c908800ZeF4 != null && !c908800ZeF4.LJIILJJIL) {
                    c908800ZeF4.LJIILJJIL = true;
                    ((LinkedHashMap) c908800ZeF4.LJIILL).clear();
                    System.currentTimeMillis();
                    InterfaceC908850ZeK interfaceC908850ZeK2 = c908800ZeF4.LJ;
                    if (interfaceC908850ZeK2 != null) {
                        interfaceC908850ZeK2.resetSeiTime();
                    }
                    IInteractFeedView iInteractFeedView5 = c908800ZeF4.LJFF;
                    if (iInteractFeedView5 != null) {
                        iInteractFeedView5.LJIJI();
                    }
                    IInteractFeedView iInteractFeedView6 = c908800ZeF4.LJFF;
                    if (iInteractFeedView6 != null) {
                        iInteractFeedView6.LIZIZ();
                    }
                }
            }
        };
        ((Handler) this.LJFF.getValue()).postDelayed(r1, j);
        this.LJ = r1;
    }
}
