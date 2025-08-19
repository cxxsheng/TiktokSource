package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum;

import X.AbstractC1671740tUn;
import X.C0M17;
import X.C1752030vaI;
import X.C1752090vaO;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C556930Lm4;
import X.C558580Loj;
import X.C558590Lok;
import X.InterfaceC2351151Gty;
import X.RunnableC1752110vaQ;
import Y.ATListenerS640S0100000_34;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumVideoViewHolder;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS42S0200100_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class SharedAlbumVideoViewHolder extends AbstractC1671740tUn implements InterfaceC2351151Gty {
    public FrameLayout c;
    public DmtStatusView d;
    public RemoteImageView e;
    public KeepSurfaceTextureView f;
    public ImageView g;
    public ImageView h;
    public C556930Lm4 i;
    public C1752090vaO j;
    public String k;
    public C1752030vaI l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f10788m;
    public boolean n;
    public final RunnableC1752110vaQ o;
    public final Lazy p;

    @Override // X.AbstractC1671740tUn
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d17e6;
    }

    @Override // X.InterfaceC2351151Gty
    public final void LLD(boolean z) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPlayComplete() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onProgressUpdate(int i, int i2) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.AbstractC1671740tUn
    public final void LJ() {
        LJIIIZ().LJIIJ();
    }

    @Override // X.AbstractC1671740tUn
    public final void LJFF() {
        LJIIIZ().LJIIJJI();
    }

    @Override // X.AbstractC1671740tUn
    public final void LJII() {
        EventBusWrapper.unregister(this);
        LJIIIZ().LJIIJ();
    }

    public final void LJIIIIZZ() {
        TimonTransmit.android_view_View_removeCallbacks(this.b, this.o);
        DmtStatusView dmtStatusView = this.d;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    public final TTVideoPlayerManager LJIIIZ() {
        return (TTVideoPlayerManager) this.p.getValue();
    }

    @Override // X.InterfaceC2351151Gty
    public final void onRenderStart() {
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null) {
            remoteImageView.setAlpha(0.0f);
        }
        LJIIIIZZ();
    }

    @Override // X.AbstractC1671740tUn
    public final void LIZLLL() {
        EventBusWrapper.unregister(this);
        LJIIIZ().d = null;
        LJIIIZ().LJIILJJIL();
    }

    @Override // X.AbstractC1671740tUn
    public final void LJI() {
        KeepSurfaceTextureView keepSurfaceTextureView;
        EventBusWrapper.register(this);
        if (Intrinsics.areEqual(this.f10788m, Boolean.FALSE)) {
            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getString(R.string.__res_0x7f114529));
            LJIIIIZZ();
            LJIIJ(false);
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.b, this.o);
        TimonTransmit.android_view_View_postDelayed(this.b, this.o, 400L);
        if (Intrinsics.areEqual(this.f10788m, Boolean.TRUE) && (keepSurfaceTextureView = this.f) != null && keepSurfaceTextureView.c) {
            this.n = false;
            LJIIIZ().LJIIJJI();
        } else {
            this.n = true;
        }
    }

    @Override // X.AbstractC1671740tUn
    public final void LIZJ() {
        View view = this.b;
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oe3);
        this.d = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gko);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_8_res_0x7f0a9226);
        KeepSurfaceTextureView keepSurfaceTextureView = null;
        if (remoteImageView != null) {
            remoteImageView.setAlpha(1.0f);
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            }
        } else {
            remoteImageView = null;
        }
        this.e = remoteImageView;
        KeepSurfaceTextureView keepSurfaceTextureView2 = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zbt);
        if (keepSurfaceTextureView2 != null) {
            keepSurfaceTextureView2.setSurfaceTextureListener(new C0M17() { // from class: X.0vaN
                @Override // X.C0M17, android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.a.LJIIIZ().LJJII();
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Surface surface2;
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    TTVideoPlayerManager tTVideoPlayerManagerLJIIIZ = this.a.LJIIIZ();
                    KeepSurfaceTextureView keepSurfaceTextureView3 = this.a.f;
                    if (keepSurfaceTextureView3 != null) {
                        surface2 = keepSurfaceTextureView3.getSurface();
                    } else {
                        surface2 = null;
                    }
                    tTVideoPlayerManagerLJIIIZ.LJJI(surface2);
                    SharedAlbumVideoViewHolder sharedAlbumVideoViewHolder = this.a;
                    if (sharedAlbumVideoViewHolder.n) {
                        sharedAlbumVideoViewHolder.LJI();
                    }
                }
            });
            keepSurfaceTextureView = keepSurfaceTextureView2;
        }
        this.f = keepSurfaceTextureView;
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.na__res_0x7f0a59ae);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nab);
        DmtStatusView dmtStatusView = this.d;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(view.getContext()));
        }
        GestureDetector gestureDetector = new GestureDetector(this.a, new GestureDetector.SimpleOnGestureListener() { // from class: X.0vaP
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLongPress(e);
                this.a.getClass();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                SharedAlbumVideoViewHolder sharedAlbumVideoViewHolder = this.a;
                if (sharedAlbumVideoViewHolder.LJIIIZ().LJIIIZ()) {
                    sharedAlbumVideoViewHolder.LJIIIZ().LJIIJ();
                    return true;
                }
                sharedAlbumVideoViewHolder.LJIIIZ().LJIIJJI();
                return true;
            }
        });
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS640S0100000_34(gestureDetector, 24));
        }
    }

    @Override // X.InterfaceC2351151Gty
    public final void m(boolean z) {
        LJIIIIZZ();
        LJIIJ(z);
    }

    @Override // X.InterfaceC2351151Gty
    public final void onError(String str) {
        LJIIIIZZ();
        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getString(R.string.__res_0x7f114cb0));
        LJIIIIZZ();
        LJIIJ(false);
    }

    public final void LJIIJ(boolean z) {
        ImageView imageView;
        final ImageView imageView2;
        if (z) {
            ImageView imageView3 = this.g;
            if (imageView3 != null && imageView3.getVisibility() == 0 && (imageView2 = this.g) != null && imageView2.getVisibility() == 0) {
                imageView2.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0Uao
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView2.setVisibility(8);
                    }
                }).start();
                return;
            }
            return;
        }
        ImageView imageView4 = this.g;
        if ((imageView4 != null && imageView4.getVisibility() == 0) || (imageView = this.g) == null) {
            return;
        }
        imageView.setScaleX(2.5f);
        imageView.setScaleY(2.5f);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0vaS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        }).start();
    }

    @Override // X.AbstractC1671740tUn
    public final void LIZ(C556930Lm4 media) throws Exception {
        final C1752090vaO c1752090vaOLJIIIZ;
        EncryptUrlModel encryptUrlModelLIZ;
        Intrinsics.checkNotNullParameter(media, "media");
        this.l = new C1752030vaI(0);
        this.f10788m = null;
        this.n = false;
        this.k = null;
        this.j = null;
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null) {
            remoteImageView.setAlpha(1.0f);
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null) {
            imageView2.setAlpha(0.0f);
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            ViewExtensionsKt.makeGone(imageView3);
        }
        ImageView imageView4 = this.h;
        if (imageView4 != null) {
            ViewExtensionsKt.makeGone(imageView4);
        }
        this.i = media;
        this.j = media.LJIIIZ();
        this.k = String.valueOf(media.LJ());
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout);
        }
        C556930Lm4 c556930Lm4 = this.i;
        if (c556930Lm4 != null && (c1752090vaOLJIIIZ = c556930Lm4.LJIIIZ()) != null) {
            C558590Lok c558590LokLIZLLL = c1752090vaOLJIIIZ.LIZLLL();
            if (c558590LokLIZLLL != null) {
                encryptUrlModelLIZ = C558580Loj.LIZ(c558590LokLIZLLL);
            } else {
                encryptUrlModelLIZ = null;
            }
            RemoteImageView remoteImageView2 = this.e;
            UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModelLIZ);
            if (urlModelConvert == null) {
                IMLog.LIZJ("imageUrlModel null");
            } else if (remoteImageView2 != null) {
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView2);
                frescoLoadParams.setUrlModel(urlModelConvert);
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                frescoLoadParams.setLowUrl(null);
                frescoLoadParams.setPostprocessor(null);
                frescoLoadParams.LJFF = UIUtils.getScreenWidth(remoteImageView2.getContext());
                frescoLoadParams.LJI = UIUtils.getScreenHeight(remoteImageView2.getContext());
                frescoLoadParams.LJII = 10240.0f;
                frescoLoadParams.setCallerId("SharedAlbumVideoViewHolder");
                frescoLoadParams.setAutoPlayAnimations(true);
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 != null) {
                TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0vaM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SharedAlbumVideoViewHolder sharedAlbumVideoViewHolder = this.a;
                        int iLJII = c1752090vaOLJIIIZ.LJII();
                        int iLIZIZ = c1752090vaOLJIIIZ.LIZIZ();
                        sharedAlbumVideoViewHolder.getClass();
                        if (iLJII > 0 && iLIZIZ > 0) {
                            FrameLayout frameLayout3 = sharedAlbumVideoViewHolder.c;
                            if (frameLayout3 != null) {
                                int width = frameLayout3.getWidth();
                                int height = frameLayout3.getHeight();
                                if (width > 0 && height > 0) {
                                    float f = iLIZIZ / iLJII;
                                    ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
                                    if (f > (height / width) * 0.8f) {
                                        layoutParams.width = (int) (height / f);
                                        layoutParams.height = height;
                                    } else {
                                        layoutParams.width = width;
                                        layoutParams.height = (int) (width * f);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
                                    return;
                                }
                                IMModuleTag iMModuleTag = IMModuleTag.SHARED_ALBUM;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("resizeHeight error wrapWidth: ");
                                sb.append(height);
                                sb.append(" wrapHeight: ");
                                sb.append(height);
                                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                                return;
                            }
                            return;
                        }
                        IMModuleTag iMModuleTag2 = IMModuleTag.SHARED_ALBUM;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("resizeHeight error rawWidth: ");
                        sb2.append(iLJII);
                        sb2.append(" rawHeight: ");
                        sb2.append(iLIZIZ);
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    }
                });
            }
        }
        LJIIIZ().d = this;
        if (LJIIIZ().k) {
            this.f10788m = Boolean.TRUE;
            if (this.n) {
                LJI();
                return;
            }
            return;
        }
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 934);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.l.LJ = this.k;
        try {
            C1752090vaO c1752090vaO = this.j;
            if (c1752090vaO != null) {
                String strLJFF = c1752090vaO.LJFF();
                if (strLJFF != null) {
                    String strLJ = c1752090vaO.LJ();
                    if (strLJ != null) {
                        this.l.LJIIIIZZ = strLJ;
                        String str = EncryptedVideoApiManager.LIZ;
                        EncryptedVideoApiManager.LIZLLL(strLJFF, null, new ALambdaS42S0200100_34(this, (SharedAlbumVideoViewHolder) jElapsedRealtime, (long) aLambdaS865S0100000_34, (Function0<Unit>) 2));
                        return;
                    }
                    throw new Exception("secretKey is null");
                }
                throw new Exception("tosKey is null");
            }
            throw new Exception("video is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.sha84.sha85", "inpld", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, String.valueOf(e.getMessage()), e);
            C1838840xqJ.LIZIZ.LIZLLL().LIZ(SystemClock.elapsedRealtime() - jElapsedRealtime, "2", false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vaQ] */
    public SharedAlbumVideoViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = new C1752030vaI(0);
        this.o = new Runnable() { // from class: X.0vaQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView = this.a.d;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 935));
    }
}
