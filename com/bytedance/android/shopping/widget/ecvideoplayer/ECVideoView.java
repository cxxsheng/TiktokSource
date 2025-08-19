package com.bytedance.android.shopping.widget.ecvideoplayer;

import X.AbstractRunnableC20270014Cx;
import X.C0XNL;
import X.C14D6;
import X.C20268714Ck;
import X.C20269114Co;
import X.C20269314Cq;
import X.InterfaceC20268814Cl;
import X.InterfaceC20268914Cm;
import X.InterfaceC613490Nv6;
import X.TextureViewSurfaceTextureListenerC20268614Cj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECVideoView extends FrameLayout implements InterfaceC20268814Cl {
    public static final /* synthetic */ int h = 0;
    public final TextureViewSurfaceTextureListenerC20268614Cj a;
    public ECVideoPlayer b;
    public final LinkedList<InterfaceC613490Nv6> c;
    public int d;
    public final SimpleDraweeView e;
    public InterfaceC20268914Cm f;
    public final View g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final SimpleDraweeView getCoverView() {
        return this.e;
    }

    public final InterfaceC20268914Cm getOnVideoViewListener() {
        return this.f;
    }

    public final ECVideoPlayer getPlayer() {
        return this.b;
    }

    public final int getScaleType() {
        return this.d;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onBuffering() {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onBuffering();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onBuffering();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPaused() {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onPaused();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onPaused();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlayCompleted() {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onPlayCompleted();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlaying() {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onPlaying();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onPlaying();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPreparing() {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onPreparing();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onPreparing();
        }
    }

    public final void LIZ() {
        this.e.setVisibility(8);
        this.g.setVisibility(8);
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.LL(8);
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LL(8);
        }
    }

    public final void LIZJ() {
        this.g.setVisibility(0);
        this.e.setVisibility(0);
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.LL(0);
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LL(0);
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onIdle() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowMaskAndCover ECVideoView");
        sb.append(hashCode());
        sb.append(" due to onIdle");
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        LIZJ();
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onIdle();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onIdle();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRelease() {
        LIZIZ();
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onRelease();
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRenderStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HideMaskAndCover ECVideoView");
        sb.append(hashCode());
        sb.append(" due to onRenderStart");
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        LIZ();
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onRenderStart();
        }
    }

    public final void LIZIZ() {
        int iHashCode;
        C20269314Cq c20269314Cq;
        if (this.b == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Remove PlayerTaskExecutor");
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null && (c20269314Cq = eCVideoPlayer.c) != null) {
            iHashCode = c20269314Cq.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" ECVideoView");
        sb.append(hashCode());
        sb.append(" playerStatus=");
        ECVideoPlayer eCVideoPlayer2 = this.b;
        Intrinsics.checkNotNull(eCVideoPlayer2);
        sb.append(C14D6.LIZ(eCVideoPlayer2.h.LIZLLL));
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        TextureViewSurfaceTextureListenerC20268614Cj textureViewSurfaceTextureListenerC20268614Cj = this.a;
        ECVideoPlayer eCVideoPlayer3 = textureViewSurfaceTextureListenerC20268614Cj.b;
        if (eCVideoPlayer3 != null) {
            eCVideoPlayer3.LJIIIZ();
        }
        textureViewSurfaceTextureListenerC20268614Cj.b = null;
        ECVideoPlayer eCVideoPlayer4 = this.b;
        if (eCVideoPlayer4 != null) {
            eCVideoPlayer4.LJIILIIL(this);
        }
        ECVideoPlayer eCVideoPlayer5 = this.b;
        if (eCVideoPlayer5 != null) {
            InterfaceC20268914Cm interfaceC20268914Cm = this.f;
            if (interfaceC20268914Cm != null) {
                interfaceC20268914Cm.LLII(eCVideoPlayer5);
            }
            Iterator<InterfaceC613490Nv6> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().LLII(eCVideoPlayer5);
            }
        }
        this.b = null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ShowMaskAndCover ECVideoView");
        sb2.append(hashCode());
        sb2.append(" due to removePlayer");
        C20269114Co.LIZ(StringBuilderCache.release(sb2));
        LIZJ();
    }

    public final void setOnVideoViewListener(InterfaceC20268914Cm interfaceC20268914Cm) {
        this.f = interfaceC20268914Cm;
    }

    public final void setCoverResourceId(int i) {
        this.e.setVisibility(0);
        this.e.setActualImageResource(i);
    }

    @Override // X.InterfaceC20268814Cl
    public final void onError(Error error) {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onError(error);
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onError(error);
        }
    }

    public final void setCoverUrl(String imgUrl) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        this.e.setVisibility(0);
        this.e.setImageURI(imgUrl);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.ecvideoplayer.ECVideoView", "com_bytedance_android_shopping_widget_ecvideoplayer_ECVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setScaleType(int i) {
        if (this.d != i) {
            if (i != 0) {
                if (i == 1) {
                    this.e.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
            } else {
                this.e.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            }
            this.a.setScaleType(i);
            this.d = i;
        }
    }

    public final void setPlayer(ECVideoPlayer ecVideoPlayer) {
        Intrinsics.checkNotNullParameter(ecVideoPlayer, "ecVideoPlayer");
        if (this.b == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SetPlayer PlayerTaskExecutor");
            sb.append(ecVideoPlayer.c.hashCode());
            sb.append(" ECVideoView");
            sb.append(hashCode());
            sb.append(" playerStatus=");
            sb.append(C14D6.LIZ(ecVideoPlayer.h.LIZLLL));
            C20269114Co.LIZ(StringBuilderCache.release(sb));
            this.b = ecVideoPlayer;
            this.a.setPlayer(ecVideoPlayer);
            ECVideoPlayer eCVideoPlayer = this.b;
            if (eCVideoPlayer != null) {
                eCVideoPlayer.LIZ(this);
            }
            if (ecVideoPlayer.LJFF() || ecVideoPlayer.LJ()) {
                C20269314Cq c20269314Cq = ecVideoPlayer.c;
                synchronized (c20269314Cq.LJI) {
                    AbstractRunnableC20270014Cx abstractRunnableC20270014Cx = c20269314Cq.LJII;
                    if (abstractRunnableC20270014Cx == null || abstractRunnableC20270014Cx.a != 2) {
                        Iterator<AbstractRunnableC20270014Cx> it = c20269314Cq.LJ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().a == 2) {
                                    break;
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("HideMaskAndCover ECVideoView");
                                sb2.append(hashCode());
                                sb2.append(" due to setPlayer");
                                C20269114Co.LIZ(StringBuilderCache.release(sb2));
                                LIZ();
                                break;
                            }
                        }
                    }
                }
            }
            InterfaceC20268914Cm interfaceC20268914Cm = this.f;
            if (interfaceC20268914Cm != null) {
                interfaceC20268914Cm.LLLZI(ecVideoPlayer);
            }
            Iterator<InterfaceC613490Nv6> it2 = this.c.iterator();
            while (it2.hasNext()) {
                it2.next().LLLZI(ecVideoPlayer);
            }
            return;
        }
        throw new IllegalStateException("ECVideoView already has player");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onProgressUpdate(int i, int i2) {
        InterfaceC20268914Cm interfaceC20268914Cm = this.f;
        if (interfaceC20268914Cm != null) {
            interfaceC20268914Cm.onProgressUpdate(i, i2);
        }
        Iterator<InterfaceC613490Nv6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onProgressUpdate(i, i2);
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onVideoSizeChanged(int i, int i2) {
        C20268714Ck c20268714Ck = this.a.f;
        if (c20268714Ck.LIZJ != i2 || c20268714Ck.LIZIZ != i) {
            c20268714Ck.LIZJ = i2;
            c20268714Ck.LIZIZ = i;
            c20268714Ck.LIZ.requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECVideoView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        TextureViewSurfaceTextureListenerC20268614Cj textureViewSurfaceTextureListenerC20268614Cj = new TextureViewSurfaceTextureListenerC20268614Cj(context);
        this.a = textureViewSurfaceTextureListenerC20268614Cj;
        this.c = new LinkedList<>();
        this.d = 1;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.e = simpleDraweeView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textureViewSurfaceTextureListenerC20268614Cj, layoutParams);
        addView(textureViewSurfaceTextureListenerC20268614Cj);
        setScaleType(1);
        View view = new View(context);
        this.g = view;
        addView(view, -1, -1);
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        addView(simpleDraweeView, -1, -1);
    }
}
