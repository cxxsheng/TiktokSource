package com.minigame.merge.miniapp.video.view;

import X.C0XNL;
import X.C1CBC;
import X.C1CBD;
import X.C1CBK;
import X.InterfaceC2230391CBe;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.video.view.widget.VideoTextureView;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class CoreVideoView extends RelativeLayout implements TextureView.SurfaceTextureListener {
    public VideoTextureView a;
    public C1CBC b;
    public InterfaceC2230391CBe c;
    public View d;
    public boolean e;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public TextureView getRenderView() {
        return this.a;
    }

    public void setFullScreenCallback(InterfaceC2230391CBe interfaceC2230391CBe) {
        this.c = interfaceC2230391CBe;
    }

    public void setVideoViewCallback(C1CBC c1cbc) {
        this.b = c1cbc;
    }

    public void setObjectFit(String str) {
        VideoTextureView videoTextureView = this.a;
        if (videoTextureView != null) {
            videoTextureView.setObjectFit(str);
        }
    }

    public final void LIZ(boolean z) {
        if (this.a != null) {
            AppBrandLogger.d("tmg_CoreVideoView", "setKeepScreenOn#", Boolean.valueOf(z));
            this.a.setKeepScreenOn(z);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        LIZ(false);
        C1CBC c1cbc = this.b;
        if (c1cbc != null) {
            new Surface(surfaceTexture);
            C1CBK c1cbk = (C1CBK) c1cbc;
            C1CBD.LIZ("textureViewDestroyed");
            c1cbk.q = false;
            c1cbk.j = null;
            c1cbk.LJIJ(false);
            c1cbk.r = false;
        }
        return false;
    }

    public void setBlackForegroundOverlayVisibility(boolean z) {
        ColorDrawable colorDrawable;
        View view = this.d;
        if (z) {
            colorDrawable = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        } else {
            colorDrawable = null;
        }
        view.setForeground(colorDrawable);
    }

    public void setSurfaceViewVisible(int i) {
        AppBrandLogger.d("tmg_CoreVideoView", "setSurfaceViewVisible ", Integer.valueOf(i));
        VideoTextureView videoTextureView = this.a;
        if (videoTextureView != null) {
            videoTextureView.setVisibility(i);
        }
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.v.cor3", "com_minigame_merge_miniapp_video_view_CoreVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CoreVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d25ab, this);
        this.d = viewInflate;
        VideoTextureView videoTextureView = (VideoTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqc);
        this.a = videoTextureView;
        videoTextureView.setSurfaceTextureListener(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        TTVideoEngine tTVideoEngine;
        C1CBC c1cbc = this.b;
        if (c1cbc != null && (tTVideoEngine = ((C1CBK) c1cbc).h) != null) {
            tTVideoEngine.setSurface(new Surface(surfaceTexture));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        TTVideoEngine tTVideoEngine;
        ArrayList<Runnable> arrayList;
        LIZ(true);
        C1CBC c1cbc = this.b;
        if (c1cbc != null) {
            Surface surface = new Surface(surfaceTexture);
            C1CBK c1cbk = (C1CBK) c1cbc;
            C1CBD.LIZ("textureViewCreated");
            c1cbk.q = true;
            c1cbk.j = surface;
            if (!c1cbk.r && (tTVideoEngine = c1cbk.h) != null) {
                tTVideoEngine.setSurface(surface);
                c1cbk.r = true;
                if (!c1cbk.x && (arrayList = c1cbk.w) != null && !arrayList.isEmpty()) {
                    c1cbk.x = true;
                    Iterator it = new ArrayList(c1cbk.w).iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    c1cbk.w.clear();
                    c1cbk.x = false;
                }
            }
        }
    }
}
