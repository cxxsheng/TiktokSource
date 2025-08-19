package com.ss.android.ugc.aweme.shortvideo.dylite.theme.video;

import X.C0R66;
import X.C14JC;
import X.C1795710wik;
import X.InterfaceC687550QrG;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ThemeVideoScene extends Scene implements ByteXGenericLifecycleObserver {
    public final InterfaceC687550QrG a;
    public C14JC b;
    public boolean c;
    public ImageView d;
    public SurfaceView e;
    public View f;
    public ViewGroup g;
    public final Lazy h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C14JC c14jc = this.b;
        if (c14jc != null) {
            c14jc.release();
        }
    }

    public final void LLJJIJIIJIL() {
        ImageView imageView = this.d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            imageView = null;
        }
        imageView.setVisibility(0);
        C14JC c14jc = this.b;
        if (c14jc != null) {
            c14jc.pause();
        }
    }

    public final void LLJJIJIL() {
        ImageView imageView = this.d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            imageView = null;
        }
        imageView.setVisibility(8);
        C14JC c14jc = this.b;
        if (c14jc != null) {
            c14jc.LJI();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        ViewGroup viewGroup = this.g;
        SurfaceView surfaceView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        SurfaceView surfaceView2 = this.e;
        if (surfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
        } else {
            surfaceView = surfaceView2;
        }
        surfaceView.setVisibility(8);
        C14JC c14jc = this.b;
        if (c14jc != null && c14jc.LIZJ()) {
            this.c = true;
            LLJJIJIIJIL();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (this.c && isVisible()) {
            this.c = false;
            LLJJIJIL();
        }
        ViewGroup viewGroup = this.g;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0R2k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceView surfaceView = this.a.e;
                if (surfaceView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                    surfaceView = null;
                }
                surfaceView.setVisibility(0);
                this.a.getClass();
            }
        });
    }

    public ThemeVideoScene(InterfaceC687550QrG cameraCoreComponent) {
        Intrinsics.checkNotNullParameter(cameraCoreComponent, "cameraCoreComponent");
        this.a = cameraCoreComponent;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 465));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        C14JC c14jc;
        TTVideoEngine tTVideoEngine;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4458, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.g = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0gn_res_0x7f0aac70);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0gl_res_0x7f0aac6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._0gk_res_0x7f0aac6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SurfaceView surfaceView = this.e;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(surfaceView, new ACListenerS43S0100000_6(this, 581));
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C0R66.LJIIIZ(this, (ComponentActivity) activity).getLifecycle().addObserver(this);
        SurfaceView surfaceView2 = this.e;
        if (surfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView2 = null;
        }
        Activity activity2 = getActivity();
        if (activity2 != null) {
            SurfaceHolder holder = surfaceView2.getHolder();
            Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
            c14jc = new C14JC(activity2, holder);
        } else {
            c14jc = null;
        }
        this.b = c14jc;
        if (c14jc != null) {
            c14jc.LJ((C1795710wik) this.h.getValue());
        }
        C14JC c14jc2 = this.b;
        if (c14jc2 != null && (tTVideoEngine = c14jc2.LIZ) != null) {
            tTVideoEngine.setIntOption(4, 2);
        }
        ViewGroup viewGroup4 = this.g;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup4;
    }
}
