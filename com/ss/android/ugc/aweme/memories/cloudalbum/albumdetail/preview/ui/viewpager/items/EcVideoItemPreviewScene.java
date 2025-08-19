package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items;

import X.AbstractC1390060mAT;
import X.C1312004y3;
import X.C1390030mAQ;
import X.C14JC;
import X.C501180JeL;
import X.C528780Khl;
import X.C540160L0h;
import X.InterfaceC2312111FVm;
import X.InterfaceC383480Etz;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public final class EcVideoItemPreviewScene extends AbstractC1390060mAT {
    public final InterfaceC383480Etz c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public ScaleGestureLayout j;
    public SurfaceView k;
    public C14JC l;

    /* renamed from: m, reason: collision with root package name */
    public int f11216m;
    public long n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11217t;

    public final LineProgressBar LLJJIJIIJIL() {
        return (LineProgressBar) this.r.getValue();
    }

    public final ImageView LLJJIJIL() {
        return (ImageView) this.q.getValue();
    }

    public final SmartImageView LLJJJ() {
        return (SmartImageView) this.p.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [onPause]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [onStart]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        this.h = true;
        this.f = false;
        C528780Khl c528780Khl = this.a;
        this.f11216m = 0;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcVideoItemPreviewScene$preparePlayerAsset$1(c528780Khl, this, null), 3, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [onStop]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        this.h = false;
        LLJLLL();
        C14JC c14jc = this.l;
        if (c14jc != null) {
            c14jc.release();
        }
    }

    public final void LLJJL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [playVideo] onPlayFailed");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        this.f = true;
        Activity activity = getActivity();
        if (activity != null) {
            this.g = true;
            LLJJIJIIJIL().LIZIZ();
            LLJJIJIL().setVisibility(8);
            LLJJJ().setVisibility(8);
            ((ImageView) this.s.getValue()).setVisibility(0);
            if (this.f11216m == 3) {
                CreativeStyleToastFactory.LIZJ(getActivity(), activity.getString(R.string.__res_0x7f111550));
            }
        }
    }

    public final void LLJLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [stopVideo]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        this.g = true;
        C14JC c14jc = this.l;
        if (c14jc != null) {
            c14jc.LIZIZ();
            c14jc.LIZ.stop();
        }
        LLJJIJIL().setVisibility(8);
        LLJJJ().setVisibility(0);
        ((ImageView) this.s.getValue()).setVisibility(8);
    }

    public final void LLJLIL() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [playVideo] isVisible: ");
        sb.append(isVisible());
        sb.append(", isResume: ");
        sb.append(this.h);
        sb.append(", canPlay: ");
        sb.append(this.e);
        sb.append(", isPlaying: ");
        C14JC c14jc = this.l;
        if (c14jc != null) {
            boolValueOf = Boolean.valueOf(c14jc.LIZJ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (!this.h || !this.e) {
            return;
        }
        this.g = false;
        int i = this.f11216m;
        if (i == 0) {
            LLJJIJIIJIL().LIZ();
            return;
        }
        if (i == 1) {
            C14JC c14jc2 = this.l;
            if (c14jc2 == null) {
                LLJJL();
                return;
            }
            if (c14jc2.LIZJ()) {
                return;
            }
            LLJJIJIIJIL().LIZ();
            C14JC c14jc3 = this.l;
            if (c14jc3 != null) {
                c14jc3.LJI();
            }
            this.n = System.currentTimeMillis();
            return;
        }
        LLJJL();
    }

    public final void LLJZIJLIL() {
        C14JC c14jc;
        if (LLJJIJIL().getVisibility() == 8) {
            LLJJIJIL().animate().alpha(1.0f).setDuration(100L).withStartAction(new Runnable() { // from class: X.0mJW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLJJIJIL().setVisibility(0);
                }
            }).start();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcVideoItemPreviewScene: ");
            sb.append(this.a.LIZIZ);
            sb.append(", [pauseVideo]: isStopped: ");
            sb.append(this.g);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            if (!this.g && (c14jc = this.l) != null) {
                c14jc.pause();
                return;
            }
            return;
        }
        LLJJIJIL().animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0mJX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJJIJIL().setVisibility(8);
            }
        }).start();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EcVideoItemPreviewScene: ");
        sb2.append(this.a.LIZIZ);
        sb2.append(", [resumeVideo]: isStopped: ");
        sb2.append(this.g);
        C501180JeL.LIZ(StringBuilderCache.release(sb2));
        if (this.g) {
            LLJLIL();
            return;
        }
        C14JC c14jc2 = this.l;
        if (c14jc2 == null) {
            return;
        }
        c14jc2.LJI();
    }

    @Override // X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        ScaleGestureLayout scaleGestureLayout;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [setUserVisibleHint]: ");
        sb.append(z);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        super.setUserVisibleHint(z);
        if (!z && (scaleGestureLayout = this.j) != null) {
            scaleGestureLayout.f11210m.reset();
            scaleGestureLayout.s = null;
            scaleGestureLayout.f11211t = null;
            scaleGestureLayout.LJII();
            scaleGestureLayout.invalidate();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [onActivityCreated]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        super.onActivityCreated(bundle);
        this.j = (ScaleGestureLayout) requireViewById(R.id.uho);
        this.k = (SurfaceView) requireViewById(R.id.zkf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJIJIL(), new ACListenerS40S0100000_2(this, 3121));
        Flower.Builder builder = new Flower.Builder();
        builder.with(getActivity());
        builder.into(LLJJJ());
        builder.localPath(this.a.LIZJ());
        builder.remoteUrl(this.a.LIZ.getPreviewUrl());
        builder.actualImageScaleType(ScaleType.FIT_CENTER);
        Context context = LLJJJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.descriptor(C540160L0h.LIZ(context, this.a));
        builder.requestSize(LLJJJ().getWidth(), LLJJJ().getHeight());
        builder.displayListener(new DummyImageDisplayListener() { // from class: X.0mJO
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                String message;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EcVideoItemPreviewScene: ");
                sb2.append(this.LIZIZ.a.LIZIZ);
                sb2.append(", [loadCover] failed: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Integer numValueOf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EcVideoItemPreviewScene: ");
                sb2.append(this.LIZIZ.a.LIZIZ);
                sb2.append(", [loadCover] onComplete: width: ");
                Integer numValueOf2 = null;
                if (imageInfo != null) {
                    numValueOf = Integer.valueOf(imageInfo.getWidth());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(", height: ");
                if (imageInfo != null) {
                    numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                }
                sb2.append(numValueOf2);
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                if (imageInfo != null) {
                    EcVideoItemPreviewScene ecVideoItemPreviewScene = this.LIZIZ;
                    ScaleGestureLayout scaleGestureLayout = ecVideoItemPreviewScene.j;
                    if (scaleGestureLayout != null) {
                        scaleGestureLayout.LJIIIZ(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                    SurfaceView surfaceView = ecVideoItemPreviewScene.k;
                    if (surfaceView != null) {
                        ecVideoItemPreviewScene.LLJLLIL(ecVideoItemPreviewScene.a.LJ(), ecVideoItemPreviewScene.a.LIZ(), surfaceView);
                    }
                }
            }
        });
        Flower flowerBuild = builder.build();
        FlowerLoader.LIZ.getClass();
        FlowerLoader.LIZ(flowerBuild);
        ((C1390030mAQ) this.o.getValue()).a.observe(this, new C1312004y3(new ALambdaS913S0100000_29(this, 393)));
        ((C1390030mAQ) this.o.getValue()).b.observe(this, new C1312004y3(new ALambdaS913S0100000_29(this, 394)));
        ((C1390030mAQ) this.o.getValue()).c.observe(this, new C1312004y3(new ALambdaS913S0100000_29(this, 395)));
        ScaleGestureLayout scaleGestureLayout = this.j;
        if (scaleGestureLayout != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EcVideoItemPreviewScene: ");
            sb2.append(this.a.LIZIZ);
            sb2.append(", [gestureLayout?.apply]: width: ");
            sb2.append(this.a.LJ());
            sb2.append(", height: ");
            sb2.append(this.a.LIZ());
            C501180JeL.LIZ(StringBuilderCache.release(sb2));
            if (this.a.LJ() != 0 && this.a.LIZ() != 0) {
                scaleGestureLayout.LJIIIZ(this.a.LJ(), this.a.LIZ());
                SurfaceView surfaceView = this.k;
                if (surfaceView != null) {
                    LLJLLIL(this.a.LJ(), this.a.LIZ(), surfaceView);
                }
            }
            scaleGestureLayout.setZoomListener(new InterfaceC2312111FVm() { // from class: X.0mJY
                @Override // X.InterfaceC2312111FVm
                public final void LIZ(float f) {
                }

                @Override // X.InterfaceC2312111FVm
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void LJJJLZIJ() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onExit() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onLongPress() {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onScaleEnd(float f) {
                }

                @Override // X.InterfaceC2312111FVm
                public final void onClick() {
                    EcVideoItemPreviewScene ecVideoItemPreviewScene = this.LIZ;
                    if (ecVideoItemPreviewScene.f) {
                        return;
                    }
                    ecVideoItemPreviewScene.LLJZIJLIL();
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1dc2, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcVideoItemPreviewScene(C528780Khl curModel, InterfaceC383480Etz ecVideoInfoFetcher, long j) {
        super(curModel);
        Intrinsics.checkNotNullParameter(curModel, "curModel");
        Intrinsics.checkNotNullParameter(ecVideoInfoFetcher, "ecVideoInfoFetcher");
        this.c = ecVideoInfoFetcher;
        this.d = j;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 507));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 506));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 505));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, BuildConfig.VERSION_CODE));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 502));
        this.f11217t = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, curModel, 39));
    }

    public final void LLJLLIL(final int i, final int i2, final View view) {
        if (i != 0 && i2 != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcVideoItemPreviewScene: ");
            sb.append(this.a.LIZIZ);
            sb.append(", [resizeRenderSize] videoSize: videoWidth: ");
            sb.append(i);
            sb.append(", videoHeight: ");
            sb.append(i2);
            sb.append(", viewSize: viewWidth: ");
            sb.append(view.getWidth());
            sb.append(", viewHeight: ");
            sb.append(view.getHeight());
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                LLJJJIL(i, i2, view);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mJM
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("EcVideoItemPreviewScene: ");
                        sb2.append(this.a.a.LIZIZ);
                        sb2.append(", [onGlobalLayout]");
                        C501180JeL.LIZ(StringBuilderCache.release(sb2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                        this.a.LLJJJIL(i, i2, view);
                    }
                });
            }
        }
    }

    public final void LLJJJIL(int i, int i2, View view) {
        int i3;
        int i4;
        if (this.i) {
            return;
        }
        this.i = true;
        int height = view.getHeight();
        int width = view.getWidth();
        float f = i2;
        float f2 = i;
        float f3 = (width * f) / f2;
        float f4 = height;
        if (f3 >= f4) {
            i4 = (int) ((f4 * f2) / f);
            i3 = height;
        } else {
            i3 = (int) f3;
            i4 = width;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcVideoItemPreviewScene: ");
        sb.append(this.a.LIZIZ);
        sb.append(", [innerResizeRenderSize] targetSize: targetWidth: ");
        sb.append(i4);
        sb.append(", targetHeight: ");
        sb.append(i3);
        sb.append(", viewSize: viewWidth: ");
        sb.append(width);
        sb.append(", viewHeight: ");
        sb.append(height);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (Math.abs(width - i4) <= 2 && Math.abs(height - i3) <= 2) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EcVideoItemPreviewScene: ");
        sb2.append(this.a.LIZIZ);
        sb2.append(", [innerResizeRenderSize] try update layout: targetWidth: ");
        sb2.append(i4);
        sb2.append(", targetHeight: ");
        sb2.append(i3);
        sb2.append(',');
        C501180JeL.LIZ(StringBuilderCache.release(sb2));
        UIUtils.updateLayout(view, i4, i3);
    }
}
