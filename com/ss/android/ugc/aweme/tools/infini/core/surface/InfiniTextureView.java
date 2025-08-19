package com.ss.android.ugc.aweme.tools.infini.core.surface;

import X.C0XNL;
import X.C2274461DtZ;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ToolFixInfiniTextureViewDestroyAnr;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes16.dex */
public final class InfiniTextureView extends TextureView {
    public boolean a;
    public SurfaceTexture b;
    public int c;
    public int d;
    public TextureView.SurfaceTextureListener e;

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        SurfaceTexture surfaceTexture;
        this.e = surfaceTextureListener;
        if (this.a && (surfaceTexture = this.b) != null && this.c != -1 && this.d != -1 && surfaceTextureListener != null) {
            Intrinsics.checkNotNull(surfaceTexture);
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, this.c, this.d);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.sur.InfiniTextureView", "com_ss_android_ugc_aweme_tools_infini_core_surface_InfiniTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniTextureView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.d = -1;
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.ss.android.ugc.aweme.tools.infini.core.surface.InfiniTextureView$innerListener$1
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                InfiniTextureView infiniTextureView = this.a;
                infiniTextureView.b = surface;
                TextureView.SurfaceTextureListener surfaceTextureListener = infiniTextureView.e;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surface);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                CoroutineScope coroutineScope;
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.a = false;
                if (((Boolean) ToolFixInfiniTextureViewDestroyAnr.LIZ.getValue()).booleanValue()) {
                    Context context2 = context;
                    if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null || (coroutineScope = (LifecycleCoroutineScope) C2274461DtZ.LIZ(fragmentActivity, new ALambdaS844S0100000_13(fragmentActivity, 702))) == null) {
                        coroutineScope = GlobalScope.INSTANCE;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfiniTextureView$innerListener$1$onSurfaceTextureDestroyed$1(this.a, surface, null), 2, null);
                    return true;
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.e;
                if (surfaceTextureListener == null) {
                    return true;
                }
                return surfaceTextureListener.onSurfaceTextureDestroyed(surface);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                InfiniTextureView infiniTextureView = this.a;
                infiniTextureView.a = true;
                infiniTextureView.b = surface;
                infiniTextureView.c = i;
                infiniTextureView.d = i2;
                TextureView.SurfaceTextureListener surfaceTextureListener = infiniTextureView.e;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(surface, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                InfiniTextureView infiniTextureView = this.a;
                infiniTextureView.b = surface;
                infiniTextureView.c = i;
                infiniTextureView.d = i2;
                TextureView.SurfaceTextureListener surfaceTextureListener = infiniTextureView.e;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surface, i, i2);
                }
            }
        });
    }
}
