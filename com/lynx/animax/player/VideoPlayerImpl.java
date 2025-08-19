package com.lynx.animax.player;

import X.AbstractC1787040wUl;
import X.C1139530feO;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class VideoPlayerImpl extends AbstractC1787040wUl implements SurfaceTexture.OnFrameAvailableListener {
    public DelegateOnFrameAvailableListener _d_p;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f8282m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public MediaCodec f8283t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final Lock x;
    public final Condition y;
    public final TransmitHandler z;

    public enum ProcessFrameStatus {
        SUCCESS,
        TRY_AGAIN_IF_NECESSARY,
        TRY_AGAIN,
        FATAL
    }

    @Override // com.lynx.animax.player.IVideoPlayer
    public final void onCommand(int i) {
    }

    @Override // X.AbstractC1787040wUl, com.lynx.animax.player.IVideoPlayer
    public final void destroy() {
        LJ();
        super.destroy();
    }

    public final void LJ() {
        if (this.f8283t == null) {
            return;
        }
        AnimaXLog.LIZIZ("VideoPlayerImpl", "releaseDecoder");
        try {
            this.f8283t.stop();
        } catch (IllegalStateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopDecoder IllegalStateException: ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
        }
        this.u = false;
        this.f8283t.release();
        this.f8283t = null;
        this.l = 0;
        LJI();
        this.n = -1;
        this.o = 0;
        this.p = 0;
        this.q = -1;
    }

    public final void LJI() {
        if (this.l < 0) {
            this.l = 0;
        }
        int i = this.l;
        if (i > 1) {
            this.k = Math.min(20, i + 5);
        } else {
            this.k = Math.min(20, (i * 3) + 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x002d, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.player.VideoPlayerImpl.LIZJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() throws android.media.MediaCodec.CryptoException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.player.VideoPlayerImpl.LIZLLL():boolean");
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ((ReentrantLock) this.x).lock();
        this.w = true;
        try {
            this.y.signalAll();
        } finally {
            ((ReentrantLock) this.x).unlock();
        }
    }

    @Override // X.AbstractC1787040wUl, com.lynx.animax.player.IVideoPlayer
    public final void setSurface(int i) {
        super.setSurface(i);
        this.w = false;
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.b, this, this.z);
        if (this.a == null) {
            AnimaXLog.LIZ("VideoPlayerImpl", "setSurface error: mAsset is null");
        } else {
            LIZJ();
        }
    }

    @Override // X.AbstractC1787040wUl, com.lynx.animax.player.IVideoPlayer
    public final void attachAsset(VideoAsset videoAsset) {
        super.attachAsset(videoAsset);
        VideoAsset videoAsset2 = this.a;
        if (videoAsset2 == null) {
            return;
        }
        if (!videoAsset2.LIZ()) {
            AnimaXLog.LIZ("VideoPlayerImpl", "attachAsset error: prepareFrameBuffer fail, reset mAsset");
            this.a = null;
        } else {
            long frameRate = (long) this.a.getFrameRate();
            if (frameRate <= 0) {
                frameRate = 30;
            }
            this.f8282m = 1000000 / frameRate;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    @Override // com.lynx.animax.player.IVideoPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateSurface(int r13) throws android.media.MediaCodec.CryptoException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.player.VideoPlayerImpl.updateSurface(int):boolean");
    }

    public VideoPlayerImpl(long j, C1139530feO c1139530feO) {
        super(j, c1139530feO);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.x = reentrantLock;
        this.y = reentrantLock.newCondition();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoPlayerImpl_<init>_mOnFrameAvailableHander");
        this.z = transmitHandler;
        this.l = 0;
        LJI();
        this.n = -1;
        this.o = 0;
        this.p = 0;
        this.q = -1;
        C1139530feO c1139530feO2 = this.j;
        if (c1139530feO2.LIZJ <= 0) {
            c1139530feO2.LIZJ = 20L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayerImpl, frame wait timeout: ");
        sb.append(this.j.LIZJ);
        AnimaXLog.LIZIZ("VideoPlayerImpl", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r3 = "["
            android.media.MediaCodec r0 = r4.f8283t     // Catch: java.lang.IllegalStateException -> L8 android.media.MediaCodec.CodecException -> L26
            r0.releaseOutputBuffer(r5, r6)     // Catch: java.lang.IllegalStateException -> L8 android.media.MediaCodec.CodecException -> L26
            return
        L8:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r4.s
            r1.append(r0)
            java.lang.String r0 = "]: releaseOutputBuffer IllegalStateException: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L43
        L26:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r4.s
            r1.append(r0)
            java.lang.String r0 = "]: releaseOutputBuffer CodecException: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L43:
            if (r0 == 0) goto L48
            r4.LIZIZ(r0)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.player.VideoPlayerImpl.LJFF(int, boolean):void");
    }
}
