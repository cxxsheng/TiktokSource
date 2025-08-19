package com.bytedance.android.livesdk.player.statehandler;

import X.C0ZXY;
import X.C0ZXZ;
import X.C0ZYG;
import X.C903550ZPy;
import X.C903600ZQd;
import X.C905480ZXj;
import X.C905660ZYb;
import X.TextureViewSurfaceTextureListenerC905390ZXa;
import X.TextureViewSurfaceTextureListenerC905400ZXb;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.statehandler.BindRenderViewStateHandler;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.roomplayer.IFrameCallback;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BindRenderViewStateHandler implements C0ZXY {
    public final C905480ZXj LIZ;
    public final LivePlayerStateMachine LIZIZ;
    public TextureRenderView LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final TextureViewSurfaceTextureListenerC905390ZXa LJFF;
    public final TextureViewSurfaceTextureListenerC905400ZXb LJI;
    public final C0ZXZ LJII;

    public final void LJ() {
        if (this.LIZLLL) {
            C903550ZPy.LJ(0L, true, true, new ALambdaS853S0100000_22(this, 437), 1);
        } else {
            LJFF(this);
        }
    }

    public final void LIZLLL() {
        this.LIZ.LIZIZ("releaseOtherSurfaceTexture", true);
        LJ();
        Surface surface = this.LIZ.d;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.LIZ.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        C905480ZXj c905480ZXj = this.LIZ;
        c905480ZXj.d = null;
        c905480ZXj.c = null;
    }

    public static final void LJFF(BindRenderViewStateHandler bindRenderViewStateHandler) {
        Integer numValueOf;
        ViewGroup viewGroup;
        TextureRenderView textureRenderView = bindRenderViewStateHandler.LIZJ;
        if (textureRenderView != null) {
            ViewParent parent = textureRenderView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                textureRenderView.getSelfView();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, textureRenderView);
            }
            C905480ZXj c905480ZXj = bindRenderViewStateHandler.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releasePreCreatedSurface() release renderView : ");
            TextureRenderView textureRenderView2 = bindRenderViewStateHandler.LIZJ;
            if (textureRenderView2 != null) {
                numValueOf = Integer.valueOf(textureRenderView2.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
        }
        bindRenderViewStateHandler.LIZJ = null;
        bindRenderViewStateHandler.LIZLLL = false;
    }

    public static final void LJI(BindRenderViewStateHandler bindRenderViewStateHandler) {
        SurfaceTexture surfaceTexture;
        TextureView textureView;
        bindRenderViewStateHandler.LJ = false;
        IRenderView iRenderViewLIZ = bindRenderViewStateHandler.LIZ.LIZ();
        if (iRenderViewLIZ != null && iRenderViewLIZ.getSurfaceTexture() != null) {
            bindRenderViewStateHandler.LJ();
            return;
        }
        TextureRenderView textureRenderView = bindRenderViewStateHandler.LIZJ;
        if (textureRenderView != null && (surfaceTexture = textureRenderView.getSurfaceTexture()) != null) {
            bindRenderViewStateHandler.LIZIZ(surfaceTexture);
            Object objLIZ = bindRenderViewStateHandler.LIZ.LIZ();
            if ((objLIZ instanceof TextureRenderView) && (textureView = (TextureView) objLIZ) != null) {
                if (!Intrinsics.areEqual(textureView.getSurfaceTexture(), surfaceTexture)) {
                    C905480ZXj c905480ZXj = bindRenderViewStateHandler.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryUsePreCreatedSurface() renderView : ");
                    sb.append(surfaceTexture.hashCode());
                    c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
                    textureView.setSurfaceTexture(surfaceTexture);
                }
                bindRenderViewStateHandler.LJ();
            }
        }
    }

    public final void LIZIZ(SurfaceTexture surfaceTexture) {
        State.Preparing preparing;
        Integer numValueOf;
        if (surfaceTexture == null) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(surfaceTexture, this.LIZ.c);
        State stateLIZIZ = this.LIZIZ.LIZIZ();
        Integer numValueOf2 = null;
        if (stateLIZIZ instanceof State.Preparing) {
            preparing = (State.Preparing) stateLIZIZ;
        } else {
            preparing = null;
        }
        boolean z = false;
        if ((preparing != null && preparing.getSurfaceReady()) || (this.LIZIZ.LIZIZ() instanceof State.Playing)) {
            z = true;
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((PlayerModularizationConfig) livePlayerService.getConfig(PlayerModularizationConfig.class)).getEnableV2() && zAreEqual) {
            return;
        }
        if (!((PlayerModularizationConfig) livePlayerService.getConfig(PlayerModularizationConfig.class)).getEnableV2() && zAreEqual && z) {
            return;
        }
        LivePlayerClient livePlayerClient = this.LIZ.g;
        if (livePlayerClient != null) {
            livePlayerClient.setFrameCallback(new IFrameCallback() { // from class: X.0ZXd
                @Override // com.bytedance.android.livesdkapi.roomplayer.IFrameCallback
                public final void onFrame(Surface surface) {
                    if (Intrinsics.areEqual(surface, this.LIZ.LIZ.d)) {
                        LivePlayerClient livePlayerClient2 = this.LIZ.LIZ.g;
                        if (livePlayerClient2 != null) {
                            livePlayerClient2.setFrameCallback(null);
                        }
                        this.LIZ.LIZ.f.LJIIZILJ.LIZ(Boolean.TRUE, "BindRenderViewStateHandler surfaceReady first render");
                    }
                }
            });
        }
        Surface surface = this.LIZ.d;
        if (surface != null) {
            surface.release();
        }
        this.LIZ.c = surfaceTexture;
        Surface surface2 = new Surface(surfaceTexture);
        C905480ZXj c905480ZXj = this.LIZ;
        c905480ZXj.d = surface2;
        c905480ZXj.g.getEventController().LIZ();
        this.LIZ.g.setSurfaceDisplay(surface2);
        C905480ZXj c905480ZXj2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player use texture view surface : ");
        Surface surface3 = this.LIZ.d;
        if (surface3 != null) {
            numValueOf = Integer.valueOf(surface3.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",  surfaceTexture : ");
        SurfaceTexture surfaceTexture2 = this.LIZ.c;
        if (surfaceTexture2 != null) {
            numValueOf2 = Integer.valueOf(surfaceTexture2.hashCode());
        }
        sb.append(numValueOf2);
        c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        this.LIZIZ.LJ(Event.Prepare.SurfaceReady.INSTANCE);
        this.LIZ.f.LJJJIL.setValue(Boolean.TRUE);
    }

    public final void LIZJ(C0ZYG effect) {
        Integer numValueOf;
        SurfaceTexture surfaceTexture;
        SurfaceView surfaceView;
        SurfaceHolder holder;
        TextureView textureView;
        IRenderView renderView;
        Intrinsics.checkNotNullParameter(effect, "effect");
        C905480ZXj c905480ZXj = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BindRenderViewStateHandler handle, cur render view : ");
        LivePlayerClient livePlayerClient = this.LIZ.g;
        if (livePlayerClient != null && (renderView = livePlayerClient.getRenderView()) != null) {
            numValueOf = Integer.valueOf(renderView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        c905480ZXj.LIZIZ(StringBuilderCache.release(sb), false);
        this.LIZ.g.getEventController().LJIIJ(this.LIZ.g.getRenderView());
        if (this.LJ) {
            C903550ZPy.LJ(0L, true, true, new ALambdaS853S0100000_22(this, 438), 1);
        } else {
            LJI(this);
        }
        IRenderView iRenderViewLIZ = this.LIZ.LIZ();
        if (iRenderViewLIZ != null) {
            surfaceTexture = iRenderViewLIZ.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        LIZIZ(surfaceTexture);
        if (((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getFixSurfaceCallbackIsNullForReuseAfterRelease()) {
            this.LIZ.l = this.LJII;
        }
        Object objLIZ = this.LIZ.LIZ();
        if ((objLIZ instanceof TextureRenderView) && (textureView = (TextureView) objLIZ) != null) {
            textureView.setSurfaceTextureListener(this.LJFF);
        }
        IRenderView iRenderViewLIZ2 = this.LIZ.LIZ();
        if ((iRenderViewLIZ2 instanceof C903600ZQd) && iRenderViewLIZ2 != null) {
            throw null;
        }
        Object objLIZ2 = this.LIZ.LIZ();
        if ((objLIZ2 instanceof SurfaceRenderView) && (surfaceView = (SurfaceView) objLIZ2) != null && (holder = surfaceView.getHolder()) != null) {
            holder.removeCallback(this.LJII);
            C0ZXZ c0zxz = this.LJII;
            if (c0zxz != null) {
                CallbackContextCarrier.captureAndSet(c0zxz);
            }
            holder.addCallback(c0zxz);
            C905480ZXj c905480ZXj2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set surfaceholder listener ");
            sb2.append(hashCode());
            c905480ZXj2.LIZIZ(StringBuilderCache.release(sb2), true);
            if (holder.getSurface() != null && holder.getSurface().isValid()) {
                LIZLLL();
                LIZ(holder, effect instanceof C905660ZYb);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZXa] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZXb] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ZXZ, android.view.SurfaceHolder$Callback] */
    public BindRenderViewStateHandler(C905480ZXj context, LivePlayerStateMachine stateMachine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.LIZ = context;
        this.LIZIZ = stateMachine;
        this.LJFF = new TextureView.SurfaceTextureListener() { // from class: X.0ZXa
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C905480ZXj c905480ZXj = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("textureListener onSurfaceTextureDestroyed() surface : ");
                sb.append(Integer.valueOf(surface.hashCode()));
                sb.append(" shouldDestroySurface : ");
                sb.append(this.a.LIZ.o);
                c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
                this.a.LIZ.g.setSurfaceDisplay(null);
                return this.a.LIZ.o;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C905480ZXj c905480ZXj = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("textureListener onSurfaceTextureAvailable ");
                sb.append(Integer.valueOf(surface.hashCode()));
                c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
                TextureRenderView textureRenderView = this.a.LIZJ;
                if ((textureRenderView instanceof TextureRenderView) && textureRenderView != null) {
                    textureRenderView.setSurfaceTextureListener(null);
                }
                BindRenderViewStateHandler bindRenderViewStateHandler = this.a;
                bindRenderViewStateHandler.LIZLLL = true;
                bindRenderViewStateHandler.LJ = false;
                bindRenderViewStateHandler.LJ();
                this.a.LIZIZ(surface);
            }
        };
        this.LJI = new TextureView.SurfaceTextureListener() { // from class: X.0ZXb
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C905480ZXj c905480ZXj = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preCreateTextureListener onSurfaceTextureAvailable() ");
                sb.append(surface.hashCode());
                sb.append(' ');
                boolean z = true;
                c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
                BindRenderViewStateHandler bindRenderViewStateHandler = this.a;
                if (bindRenderViewStateHandler.LIZ.LIZ() == null) {
                    z = false;
                }
                bindRenderViewStateHandler.LJ = z;
                this.a.LIZIZ(surface);
            }
        };
        ?? r0 = new SurfaceHolder.Callback() { // from class: X.0ZXZ
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(SurfaceHolder holder) {
                SurfaceView surfaceView;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C905480ZXj c905480ZXj = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SurfaceView surfaceCreated, surface : ");
                Object objLIZ = this.a.LIZ.LIZ();
                SurfaceHolder holder2 = null;
                if ((objLIZ instanceof SurfaceRenderView) && (surfaceView = (SurfaceView) objLIZ) != null) {
                    holder2 = surfaceView.getHolder();
                }
                sb.append(holder2);
                sb.append(", ");
                sb.append(holder);
                c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
                if (this.a.LIZ.LIZ() instanceof SurfaceRenderView) {
                    Object objLIZ2 = this.a.LIZ.LIZ();
                    Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.SurfaceRenderView");
                    if (Intrinsics.areEqual(((SurfaceView) objLIZ2).getHolder(), holder)) {
                        this.a.LIZLLL();
                        this.a.LIZ(holder, false);
                    }
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C905480ZXj c905480ZXj = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("surfaceDestroyed , surface : ");
                Surface surface = holder.getSurface();
                if (surface != null) {
                    numValueOf = Integer.valueOf(surface.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
                if (Intrinsics.areEqual(this.a.LIZ.x, holder) && (this.a.LIZ.LIZ() instanceof SurfaceRenderView)) {
                    C905480ZXj c905480ZXj2 = this.a.LIZ;
                    c905480ZXj2.x = null;
                    c905480ZXj2.g.setHasFirstFrameCacheForSurfaceView(false);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (((PlayerOptimizeConfig) LivePlayerService.INSTANCE.getConfig(PlayerOptimizeConfig.class)).getSurfaceFixedSize()) {
                    holder.setFixedSize(i2, i3);
                }
            }
        };
        this.LJII = r0;
        context.l = r0;
    }

    public final void LIZ(SurfaceHolder surfaceHolder, boolean z) {
        Integer numValueOf;
        Surface surface;
        if (Intrinsics.areEqual(surfaceHolder, this.LIZ.x) && !z) {
            return;
        }
        C905480ZXj c905480ZXj = this.LIZ;
        c905480ZXj.x = surfaceHolder;
        LivePlayerClient livePlayerClient = c905480ZXj.g;
        if (livePlayerClient != null) {
            livePlayerClient.setFrameCallback(new IFrameCallback() { // from class: X.0ZXc
                @Override // com.bytedance.android.livesdkapi.roomplayer.IFrameCallback
                public final void onFrame(Surface surface2) {
                    Surface surface3;
                    SurfaceHolder surfaceHolder2 = this.LIZ.LIZ.x;
                    if (surfaceHolder2 != null) {
                        surface3 = surfaceHolder2.getSurface();
                    } else {
                        surface3 = null;
                    }
                    if (Intrinsics.areEqual(surface2, surface3)) {
                        LivePlayerClient livePlayerClient2 = this.LIZ.LIZ.g;
                        if (livePlayerClient2 != null) {
                            livePlayerClient2.setFrameCallback(null);
                        }
                        this.LIZ.LIZ.f.LJIIZILJ.LIZ(Boolean.TRUE, "BindRenderViewStateHandler surfaceReady first render");
                    }
                }
            });
        }
        this.LIZ.g.getEventController().LIZ();
        this.LIZ.g.setDisplay(surfaceHolder);
        C905480ZXj c905480ZXj2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player use surface view surface : ");
        Integer numValueOf2 = null;
        if (surfaceHolder != null && (surface = surfaceHolder.getSurface()) != null) {
            numValueOf = Integer.valueOf(surface.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",  surfaceHolder : ");
        SurfaceHolder surfaceHolder2 = this.LIZ.x;
        if (surfaceHolder2 != null) {
            numValueOf2 = Integer.valueOf(surfaceHolder2.hashCode());
        }
        sb.append(numValueOf2);
        c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        this.LIZIZ.LJ(Event.Prepare.SurfaceReady.INSTANCE);
        this.LIZ.f.LJJJIL.setValue(Boolean.TRUE);
    }
}
