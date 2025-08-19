package com.tt.miniapp.component.nativeview.rtc.view;

import X.C1CCK;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class EmbedRtcRoom$createView$1$1 implements C1CCK {
    public final /* synthetic */ TextureView $view;
    public final Object lockObj = new Object();
    public SurfaceTexture surfaceTexture;
    public final /* synthetic */ EmbedRtcRoom this$0;

    @Override // X.C1CCK
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.C1CCK
    public void onSurfaceDestroyed() {
        BdpLogger.i("MiniAppRtc_EmbedRtcRoom", "onSurfaceDestroyed");
        final SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            final TextureView textureView = this.$view;
            BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.component.nativeview.rtc.view.EmbedRtcRoom$createView$1$1$onSurfaceDestroyed$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EmbedRtcRoom$createView$1$1 embedRtcRoom$createView$1$1 = this.this$0;
                    Object obj = embedRtcRoom$createView$1$1.lockObj;
                    TextureView textureView2 = textureView;
                    SurfaceTexture surfaceTexture2 = surfaceTexture;
                    synchronized (obj) {
                        if (embedRtcRoom$createView$1$1.surfaceTexture == null) {
                            return;
                        }
                        TextureView.SurfaceTextureListener surfaceTextureListener = textureView2.getSurfaceTextureListener();
                        if (surfaceTextureListener != null) {
                            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture2);
                        }
                        embedRtcRoom$createView$1$1.surfaceTexture = null;
                    }
                }
            });
        }
    }

    public EmbedRtcRoom$createView$1$1(TextureView textureView, EmbedRtcRoom embedRtcRoom) {
        this.$view = textureView;
        this.this$0 = embedRtcRoom;
    }

    @Override // X.C1CCK
    public void onBindSurface(final SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        BdpLogger.i("MiniAppRtc_EmbedRtcRoom", "onBindSurface");
        this.surfaceTexture = surfaceTexture;
        this.$view.setSurfaceTexture(surfaceTexture);
        final EmbedRtcRoom embedRtcRoom = this.this$0;
        final TextureView textureView = this.$view;
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.component.nativeview.rtc.view.EmbedRtcRoom$createView$1$1$onBindSurface$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = embedRtcRoom.getRtcRoomModel().style.width;
                int i2 = embedRtcRoom.getRtcRoomModel().style.height;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
                }
            }
        });
    }

    @Override // X.C1CCK
    public void onSurfaceSizeChanged(int i, int i2, final int i3, final int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceSizeChanged, x = ");
        sb.append(i);
        sb.append(",y = ");
        sb.append(i2);
        sb.append(" , width = ");
        sb.append(i3);
        sb.append(", height = ");
        sb.append(i4);
        sb.append(" mode = ");
        sb.append(this.this$0.getRtcRoomModel().mode);
        BdpLogger.i("MiniAppRtc_EmbedRtcRoom", StringBuilderCache.release(sb));
        final SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            final TextureView textureView = this.$view;
            BdpPool.postMain(new Function0<Unit>() { // from class: com.tt.miniapp.component.nativeview.rtc.view.EmbedRtcRoom$createView$1$1$onSurfaceSizeChanged$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    EmbedRtcRoom$createView$1$1 embedRtcRoom$createView$1$1 = this.this$0;
                    Object obj = embedRtcRoom$createView$1$1.lockObj;
                    TextureView textureView2 = textureView;
                    SurfaceTexture surfaceTexture2 = surfaceTexture;
                    int i5 = i3;
                    int i6 = i4;
                    synchronized (obj) {
                        if (embedRtcRoom$createView$1$1.surfaceTexture != null) {
                            TextureView.SurfaceTextureListener surfaceTextureListener = textureView2.getSurfaceTextureListener();
                            if (surfaceTextureListener != null) {
                                surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture2, i5, i6);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
