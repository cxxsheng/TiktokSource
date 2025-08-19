package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C0M17;
import X.C1866710yZG;
import X.C2256411DDg;
import X.C2256471DDm;
import X.C503960Jip;
import X.InterfaceC1375305Js;
import Y.ACListenerS16S0200000_2;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoDowngradeSettings;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class EffectViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC1375305Js a;
    public final RemoteImageView b;
    public final View c;
    public final KeepSurfaceTextureView d;
    public String e;
    public boolean f;
    public long g;
    public final View h;
    public final ImageView i;
    public final DuxTextView j;
    public final ImageView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public C2256471DDm f10656m;
    public final Lazy n;
    public boolean o;
    public final C2256411DDg p;

    public final TTVideoPlayerManager h2() {
        return (TTVideoPlayerManager) this.n.getValue();
    }

    public final void l2() {
        if (IMMangoDowngradeSettings.LIZ().LIZ()) {
            i2("tryStopVideo disable by settings");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("holder pause ");
        sb.append(this);
        i2(StringBuilderCache.release(sb));
        h2().LJJII();
        this.f = false;
    }

    public final void k2() {
        String str;
        C503960Jip c503960Jip;
        UrlModel urlModelLJII;
        List<String> urlList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("holder currentSelectedPosition = ");
        sb.append(this.a.LIZIZ().getCurrentItem());
        sb.append(", isPlaying = ");
        sb.append(this.f);
        i2(StringBuilderCache.release(sb));
        if (IMMangoDowngradeSettings.LIZ().LIZ()) {
            i2("tryPlayVideo disable by settings");
            return;
        }
        if (!IMMangoDowngradeSettings.LIZ().LIZ() && ImSocialEffectSetting.LIZ().LJIILIIL()) {
            if (this.a.LIZIZ().getCurrentItem() == getAdapterPosition()) {
                C2256471DDm c2256471DDm = this.f10656m;
                if (c2256471DDm != null && (c503960Jip = c2256471DDm.LIZ) != null && (urlModelLJII = c503960Jip.LJII()) != null && (urlList = urlModelLJII.getUrlList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                if (!this.f && !TextUtils.isEmpty(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("holder start play ");
                    sb2.append(this);
                    sb2.append(", player is ");
                    sb2.append(h2());
                    i2(StringBuilderCache.release(sb2));
                    h2().LJIJJ(true);
                    h2().LJIIJJI();
                    this.f = true;
                    this.g = System.currentTimeMillis();
                    return;
                }
                return;
            }
            return;
        }
        i2("tryPlayVideo disable by settings");
    }

    public final void i2(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/holder, position=");
        sb.append(getAdapterPosition());
        sb.append(", ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public final void j2(boolean z) {
        String str;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(System.currentTimeMillis() - this.g));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("success", str);
        C1866710yZG.LJFF("im_mango25_playsticker_panel_video_cover", map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1DDg] */
    public EffectViewHolder(View itemView, InterfaceC1375305Js holderDelegate) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holderDelegate, "holderDelegate");
        this.a = holderDelegate;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(itemView, this, 33));
        this.p = new ViewPager2.OnPageChangeCallback() { // from class: X.1DDg
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                if (i != 0) {
                    if (i == 1) {
                        this.a.o = true;
                    }
                } else {
                    this.a.i2("holder onPageScrollStateChanged");
                    EffectViewHolder effectViewHolder = this.a;
                    if (effectViewHolder.a.LIZIZ().getCurrentItem() == effectViewHolder.getAdapterPosition()) {
                        effectViewHolder.k2();
                    } else {
                        effectViewHolder.l2();
                    }
                    this.a.o = false;
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                EffectViewHolder effectViewHolder = this.a;
                if (!effectViewHolder.o) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holder onPageSelected, now is ");
                    sb.append(i);
                    effectViewHolder.i2(StringBuilderCache.release(sb));
                    EffectViewHolder effectViewHolder2 = this.a;
                    if (effectViewHolder2.a.LIZIZ().getCurrentItem() == effectViewHolder2.getAdapterPosition()) {
                        effectViewHolder2.k2();
                    } else {
                        effectViewHolder2.l2();
                    }
                }
            }
        };
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_icon);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mw1);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y0p);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y01);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y02);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_9_res_0x7f0a5959);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y1l);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_icon);
        KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tk3);
        this.d = keepSurfaceTextureView;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setSurfaceTextureListener(new C0M17() { // from class: X.1DDd
                @Override // X.C0M17, android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    EffectViewHolder effectViewHolder = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holder onSurfaceTextureDestroyed ");
                    sb.append(this.a);
                    effectViewHolder.i2(StringBuilderCache.release(sb));
                    this.a.l2();
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Surface surface2;
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    EffectViewHolder effectViewHolder = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holder get surface ");
                    sb.append(this.a);
                    sb.append(", ");
                    KeepSurfaceTextureView keepSurfaceTextureView2 = this.a.d;
                    Surface surface3 = null;
                    if (keepSurfaceTextureView2 != null) {
                        surface2 = keepSurfaceTextureView2.getSurface();
                    } else {
                        surface2 = null;
                    }
                    sb.append(surface2);
                    effectViewHolder.i2(StringBuilderCache.release(sb));
                    if (IMMangoDowngradeSettings.LIZ().LIZ()) {
                        return;
                    }
                    TTVideoPlayerManager tTVideoPlayerManagerH2 = this.a.h2();
                    KeepSurfaceTextureView keepSurfaceTextureView3 = this.a.d;
                    if (keepSurfaceTextureView3 != null) {
                        surface3 = keepSurfaceTextureView3.getSurface();
                    }
                    tTVideoPlayerManagerH2.LJJI(surface3);
                    this.a.k2();
                }
            });
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 689));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 690));
        holderDelegate.getLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1DDe
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    resume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    pause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    destroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void pause() {
                this.a.l2();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void resume() {
                this.a.k2();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void destroy() {
                EffectViewHolder effectViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("holder destroy ");
                sb.append(this.a);
                effectViewHolder.i2(StringBuilderCache.release(sb));
                if (IMMangoDowngradeSettings.LIZ().LIZ()) {
                    return;
                }
                this.a.h2().LJIILJJIL();
            }
        });
    }
}
