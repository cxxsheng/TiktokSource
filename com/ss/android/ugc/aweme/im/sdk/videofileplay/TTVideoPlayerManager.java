package com.ss.android.ugc.aweme.im.sdk.videofileplay;

import X.C1752310vak;
import X.C1752320val;
import X.C2350161GsN;
import X.C558610Lom;
import X.C558620Lon;
import X.InterfaceC2350171GsO;
import X.InterfaceC2351151Gty;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS161S0110000_51;
import kotlin.jvm.internal.ALambdaS193S0101000_51;
import kotlin.jvm.internal.ALambdaS225S1100000_51;
import kotlin.jvm.internal.ALambdaS24S0102000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class TTVideoPlayerManager implements InterfaceC2350171GsO, WeakHandler.IHandler {

    /* renamed from: m, reason: collision with root package name */
    public static int f10872m;
    public final boolean a;
    public final PthreadHandlerThreadV2 b;
    public final C2350161GsN c;
    public InterfaceC2351151Gty d;
    public boolean e;
    public boolean f;
    public final ImHandler g;
    public String h;
    public final WeakHandler i;
    public final int j;
    public boolean k;
    public boolean l;

    @Override // X.InterfaceC2350171GsO
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2350171GsO
    public final void LJII() {
    }

    @Override // X.InterfaceC2350171GsO
    public final void LJ() {
        LJJIII(new ALambdaS882S0100000_51(this, 262));
    }

    public final boolean LJIIIZ() {
        if (this.c.a.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2350171GsO
    public final void LIZJ() throws JSONException {
        C1752310vak.LIZJ(this.h);
        C1752310vak.LJFF(this.h, UGCMonitor.TYPE_VIDEO, true);
        LJJIII(new ALambdaS882S0100000_51(this, 267));
    }

    public final void LJIILIIL() {
        this.k = false;
        if (this.l) {
            return;
        }
        this.l = true;
        if (this.a) {
            this.c.LIZ();
        } else {
            LJIIL(new ALambdaS882S0100000_51(this, 270));
        }
    }

    public final void LJJII() {
        if (this.a) {
            this.c.a.stop();
        } else {
            LJIIL(new ALambdaS882S0100000_51(this, 272));
        }
    }

    @Override // X.InterfaceC2350171GsO
    public final void LIZ() {
        C1752320val c1752320val;
        if (this.l) {
            this.l = false;
            this.k = true;
        }
        LJJIII(new ALambdaS882S0100000_51(this, 266));
        String str = this.h;
        if (str != null) {
            HashMap<String, C1752320val> map = C1752310vak.LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LJ = SystemClock.elapsedRealtime();
            }
        }
    }

    @Override // X.InterfaceC2350171GsO
    public final void LJFF() {
        C1752320val c1752320val;
        LJJIII(new ALambdaS882S0100000_51(this, 265));
        String str = this.h;
        if (str != null) {
            HashMap<String, C1752320val> map = C1752310vak.LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LIZLLL = SystemClock.elapsedRealtime();
            }
        }
    }

    public final void LJIIJ() {
        if (LJIIIZ()) {
            this.e = false;
            if (this.a) {
                this.c.a.pause();
            } else {
                LJIIL(new ALambdaS882S0100000_51(this, 268));
            }
            QmiHandler.removeMessages2(this.i, this.j);
            return;
        }
        this.e = true;
    }

    public final void LJIIJJI() {
        this.k = false;
        this.l = false;
        C1752310vak.LIZLLL(this.h);
        if (this.a) {
            C2350161GsN c2350161GsN = this.c;
            c2350161GsN.a.setIntOption(199, 0);
            c2350161GsN.a.setIntOption(100, 1);
            c2350161GsN.a.play();
            c2350161GsN.f = true;
            return;
        }
        LJIIL(new ALambdaS882S0100000_51(this, 269));
    }

    public void LJIILJJIL() {
        this.k = false;
        this.l = false;
        if (this.a) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.b;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
            }
            C2350161GsN c2350161GsN = this.c;
            if (c2350161GsN.f) {
                c2350161GsN.a.release();
                return;
            }
            return;
        }
        LJIIL(new ALambdaS882S0100000_51(this, 271));
    }

    public final void LJJIII(final Function0<Unit> function0) {
        Task.call(new Callable() { // from class: X.01TL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                function0.invoke();
                return Boolean.TRUE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC2350171GsO
    public final void onLoadStateChanged(int i) {
        LJJIII(new ALambdaS193S0101000_51(i, this, 7));
    }

    public final void LJIIL(final Function0<Unit> function0) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.b;
        if (pthreadHandlerThreadV2 != null && pthreadHandlerThreadV2.getLooper() != null) {
            this.g.post(new Runnable() { // from class: X.0Jb5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            LJJIII(function0);
        }
    }

    public final void LJIILL(int i) {
        if (this.a) {
            this.c.a.setIntOption(4, 2);
        } else {
            LJIIL(new ALambdaS193S0101000_51(this, 2, 8));
        }
    }

    public final void LJIIZILJ(String str) {
        this.h = null;
        if (this.a) {
            this.c.a.setDirectURL(str);
        } else {
            LJIIL(new ALambdaS225S1100000_51(this, str, 12));
        }
    }

    public final void LJIJI(boolean z) {
        if (this.a) {
            this.c.a.setIntOption(7, 0);
        } else {
            LJIIL(new ALambdaS161S0110000_51(this, false, 1));
        }
    }

    public final void LJIJJ(boolean z) {
        this.f = z;
        if (this.a) {
            this.c.a.setIsMute(z);
        } else {
            LJIIL(new ALambdaS161S0110000_51(this, z, 2));
        }
    }

    public final void LJIJJLI(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (this.a) {
                this.c.a.setIntOption(4, iIntValue);
            } else {
                LJIIL(new ALambdaS193S0101000_51(this, iIntValue, 9));
            }
        }
    }

    public final void LJJ(boolean z) {
        if (this.a) {
            this.c.a.setLooping(z);
        } else {
            LJIIL(new ALambdaS161S0110000_51(this, z, 3));
        }
    }

    public final void LJJI(Surface surface) {
        if (this.a) {
            this.c.a.setSurface(surface);
        } else {
            LJIIL(new ALambdaS576S0200000_51(this, surface, 57));
        }
    }

    public static String LJIIIIZZ(String str) {
        if (ABManager.getInstance().getBooleanValue(true, "im_video_player_cache_key", 31744, false)) {
            str = String.valueOf(System.currentTimeMillis());
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDirectURL mediaKey ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return str;
    }

    @Override // X.InterfaceC2350171GsO
    public final void LJI(int i) {
        if (i == 1) {
            if (this.e) {
                LJIIJ();
            } else {
                LJJIII(new ALambdaS882S0100000_51(this, 263));
            }
            this.i.sendEmptyMessage(this.j);
            return;
        }
        LJJIII(new ALambdaS882S0100000_51(this, 264));
    }

    public final void LJIILLIIL(String str) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDecryptionKey decryptionKey ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (this.a) {
            this.c.a.setDecryptionKey(str);
        } else {
            LJIIL(new ALambdaS225S1100000_51(this, str, 11));
        }
    }

    @Override // X.InterfaceC2350171GsO
    public final void onVideoStatusException(int i) throws JSONException {
        C1752320val c1752320val;
        String str = this.h;
        if (str != null) {
            HashMap<String, C1752320val> map = C1752310vak.LIZ;
            if (map.containsKey(str) && (c1752320val = map.get(str)) != null) {
                c1752320val.LJFF = Integer.valueOf(i);
            }
        }
        C1752310vak.LJFF(this.h, UGCMonitor.TYPE_VIDEO, false);
    }

    @Override // X.InterfaceC2350171GsO
    public final void onError(Error error) throws JSONException {
        C1752320val c1752320val;
        long j;
        String str;
        LJJIII(new ALambdaS576S0200000_51(this, error, 56));
        String str2 = this.h;
        if (str2 != null) {
            HashMap<String, C1752320val> map = C1752310vak.LIZ;
            if (map.containsKey(str2) && (c1752320val = map.get(str2)) != null) {
                C558610Lom c558610Lom = new C558610Lom(5);
                if (error != null) {
                    j = error.code;
                } else {
                    j = 0;
                }
                c558610Lom.LIZ(j);
                if (error != null) {
                    str = error.description;
                } else {
                    str = null;
                }
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZJ = str;
                c1752320val.LJI = c558620Lon;
            }
        }
        C1752310vak.LJFF(this.h, UGCMonitor.TYPE_VIDEO, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r11) {
        /*
            r10 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r1 = r11.what
            int r0 = r10.j
            if (r1 != r0) goto L8c
            X.1GsN r0 = r10.c
            com.ss.ttvideoengine.TTVideoEngine r0 = r0.a
            int r8 = r0.getCurrentPlaybackTime()
            X.1GsN r0 = r10.c
            com.ss.ttvideoengine.TTVideoEngine r0 = r0.a
            int r7 = r0.getDuration()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaVideoProgressSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0b82 r0 = (X.C965710b82) r0
            java.util.Map<java.lang.Long, java.lang.Long> r9 = r0.LIZ
            java.util.Set r0 = r9.keySet()
            java.util.List r0 = kotlin.collections.CollectionsKt.sorted(r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8f
            java.util.Set r0 = r9.keySet()
            java.util.List r1 = kotlin.collections.CollectionsKt.sorted(r0)
            int r0 = r1.size()
            java.util.ListIterator r6 = r1.listIterator(r0)
        L43:
            boolean r0 = r6.hasPrevious()
            if (r0 == 0) goto L8d
            java.lang.Object r5 = r6.previous()
            r0 = r5
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            long r1 = (long) r7
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L43
        L59:
            java.lang.Object r0 = r9.get(r5)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L8f
            long r1 = r0.longValue()
        L65:
            if (r7 <= 0) goto L74
            boolean r0 = r10.LJIIIZ()
            if (r0 == 0) goto L74
            X.1Gty r0 = r10.d
            if (r0 == 0) goto L74
            r0.onProgressUpdate(r8, r7)
        L74:
            boolean r0 = r10.LJIIIZ()
            if (r0 == 0) goto L8c
            com.bytedance.common.utility.collection.WeakHandler r3 = r10.i
            int r0 = r10.j
            android.os.Message r3 = r3.obtainMessage(r0)
            java.lang.String r0 = "obtainMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.common.utility.collection.WeakHandler r0 = r10.i
            r0.sendMessageDelayed(r3, r1)
        L8c:
            return
        L8d:
            r5 = 0
            goto L59
        L8f:
            r1 = 100
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager.handleMsg(android.os.Message):void");
    }

    @Override // X.InterfaceC2350171GsO
    public final void LIZLLL(int i, int i2) {
        LJJIII(new ALambdaS24S0102000_51(this, i, i2, 3));
    }

    public final void LJIL(String str, String str2) {
        this.h = LJIIIIZZ(str);
        if (this.a) {
            this.c.a.setLocalURL(str2);
        } else {
            LJIIL(new ALambdaS225S1100000_51(this, str2, 14));
        }
    }

    public final void LJIJ(String str, String str2) {
        int iHashCode;
        String strLJIIIIZZ = LJIIIIZZ(str);
        this.h = strLJIIIIZZ;
        if (this.a) {
            C2350161GsN c2350161GsN = this.c;
            if (strLJIIIIZZ != null) {
                iHashCode = strLJIIIIZZ.hashCode();
            } else {
                iHashCode = 0;
            }
            String strValueOf = String.valueOf(iHashCode);
            c2350161GsN.a.setIntOption(BalanceExecutionNormalLow.ID, 1);
            c2350161GsN.a.setIntOption(21, 1);
            c2350161GsN.a.setDirectUrlUseDataLoader(str2, strValueOf);
            return;
        }
        LJIIL(new ALambdaS225S1100000_51(this, str2, 13));
    }

    public final void LJJIFFI(String str, VideoModel videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        this.h = LJIIIIZZ(str);
        if (this.a) {
            this.c.a.setVideoModel(videoModel);
        } else {
            LJIIL(new ALambdaS576S0200000_51(this, videoModel, 58));
        }
    }

    public TTVideoPlayerManager(Context context, boolean z, String tag, String subTag, int i) {
        z = (i & 2) != 0 ? false : z;
        tag = (i & 4) != 0 ? "" : tag;
        subTag = (i & 8) != 0 ? "" : subTag;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.a = z;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "TTVideoPlayerManager_<init>_mHandler");
        this.i = weakHandler;
        this.j = 99;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player_thread");
        int i2 = f10872m;
        f10872m = i2 + 1;
        sb.append(i2);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb), 0);
        this.b = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNull(looper);
        this.g = new ImHandler(looper);
        C2350161GsN c2350161GsN = new C2350161GsN(context);
        this.c = c2350161GsN;
        c2350161GsN.a.setVideoEngineInfoListener(new VideoEngineInfoListener() { // from class: X.0IN2
            @Override // com.ss.ttvideoengine.VideoEngineInfoListener
            public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                if (videoEngineInfos != null && TextUtils.equals(videoEngineInfos.getKey(), "mdlhitcachesize")) {
                    videoEngineInfos.getUsingMDLPlayTaskKey();
                    videoEngineInfos.getUsingMDLHitCacheSize();
                }
            }
        });
        ((ArrayList) c2350161GsN.b).add(this);
        TTVideoEngine tTVideoEngine = c2350161GsN.a;
        if (tTVideoEngine != null) {
            tTVideoEngine.setTag(tag);
            c2350161GsN.a.setSubTag(subTag);
        }
    }
}
