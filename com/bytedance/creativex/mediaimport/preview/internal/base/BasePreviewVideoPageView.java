package com.bytedance.creativex.mediaimport.preview.internal.base;

import X.AbstractC1354670lFO;
import X.C0MAK;
import X.C0MAV;
import X.C0QYP;
import X.C0QYW;
import X.C0U20;
import X.C19900812mx;
import X.C1FVF;
import X.C2308601FHz;
import X.C2312101FVl;
import X.InterfaceC2312071FVi;
import X.InterfaceC2312111FVm;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewVideoPageView;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BasePreviewVideoPageView<DATA, IMAGE_VIEW extends View> extends BasePreviewPageView<DATA> {
    public IMAGE_VIEW A;
    public View B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final BasePreviewVideoPageView$lifecycleObserver$1 G;
    public boolean H;
    public boolean I;
    public final boolean u;
    public final Function0<InterfaceC2312071FVi> v;
    public InterfaceC2312071FVi w;
    public final C2312101FVl x;
    public TextureView y;
    public Surface z;

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final LifecycleObserver LJI() {
        return this.G;
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final boolean LJIILL() {
        return this.x.LIZ;
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final C0QYW LJIIZILJ() {
        return this.x.LJ;
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final C0QYP LJIILIIL() {
        C0QYP c0qyp = this.x.LIZLLL;
        if (c0qyp == null) {
            return super.LJIILIIL();
        }
        return c0qyp;
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final InterfaceC2312111FVm LJIILLIIL() {
        final C19900812mx c19900812mx = new C19900812mx(this);
        return new InterfaceC2312111FVm(c19900812mx, this) { // from class: X.1FVk
            public final /* synthetic */ InterfaceC2312111FVm LIZ;
            public final /* synthetic */ InterfaceC2312111FVm LIZIZ;
            public final /* synthetic */ BasePreviewVideoPageView<DATA, IMAGE_VIEW> LIZJ;

            @Override // X.InterfaceC2312111FVm
            public final void LIZIZ() {
                this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC2312111FVm
            public final void LJJJLZIJ() {
                this.LIZ.LJJJLZIJ();
            }

            @Override // X.InterfaceC2312111FVm
            public final void onClick() {
                this.LIZ.onClick();
            }

            @Override // X.InterfaceC2312111FVm
            public final void onExit() {
                this.LIZ.onExit();
            }

            @Override // X.InterfaceC2312111FVm
            public final void onLongPress() {
                this.LIZ.onLongPress();
            }

            @Override // X.InterfaceC2312111FVm
            public final void onScaleEnd(float f) {
                this.LIZ.onScaleEnd(f);
            }

            @Override // X.InterfaceC2312111FVm
            public final void LIZ(float f) {
                this.LIZIZ.LIZ(f);
                BasePreviewVideoPageView<DATA, IMAGE_VIEW> basePreviewVideoPageView = this.LIZJ;
                if (basePreviewVideoPageView.I) {
                    if (f == 1.0f) {
                        return;
                    }
                } else if (f != 1.0f) {
                    return;
                }
                if (basePreviewVideoPageView.w != null) {
                    if (f < 1.0f) {
                        basePreviewVideoPageView.LJIJJLI(false);
                        basePreviewVideoPageView.I = false;
                    } else {
                        if (f != 1.0f) {
                            return;
                        }
                        basePreviewVideoPageView.LJIL();
                        basePreviewVideoPageView.I = true;
                    }
                }
            }

            {
                this.LIZIZ = c19900812mx;
                this.LIZJ = this;
                this.LIZ = c19900812mx;
            }
        };
    }

    public final TextureView LJIJJ() {
        TextureView textureView = this.y;
        if (textureView != null) {
            return textureView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textureView");
        return null;
    }

    public final void LJIL() {
        if (this.C) {
            return;
        }
        if (!this.E) {
            this.F = true;
        }
        InterfaceC2312071FVi interfaceC2312071FVi = this.w;
        if (interfaceC2312071FVi != null && !interfaceC2312071FVi.isPlaying()) {
            interfaceC2312071FVi.play();
        }
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView, X.InterfaceC1370420len
    public final void destroy() {
        final DATA data;
        final int iLIZJ;
        if (this.C) {
            return;
        }
        this.C = true;
        if (this.E && (data = this.p) != null) {
            InterfaceC2312071FVi interfaceC2312071FVi = this.w;
            if (interfaceC2312071FVi != null) {
                iLIZJ = interfaceC2312071FVi.LIZJ();
            } else {
                iLIZJ = 0;
            }
            final boolean z = this.D;
            this.j.onNext(new AbstractC1354670lFO<DATA>(iLIZJ, data, z) { // from class: X.0lFN
                public final DATA LIZ;
                public final int LIZIZ;
                public final boolean LIZJ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C1354660lFN)) {
                        return false;
                    }
                    C1354660lFN c1354660lFN = (C1354660lFN) obj;
                    return Intrinsics.areEqual(this.LIZ, c1354660lFN.LIZ) && this.LIZIZ == c1354660lFN.LIZIZ && this.LIZJ == c1354660lFN.LIZJ;
                }

                public final int hashCode() {
                    DATA data2 = this.LIZ;
                    return ((((data2 == null ? 0 : data2.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237);
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoPlayStatus(data=");
                    sb.append(this.LIZ);
                    sb.append(", playedDuration=");
                    sb.append(this.LIZIZ);
                    sb.append(", errorOccurred=");
                    sb.append(this.LIZJ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = data;
                    this.LIZIZ = iLIZJ;
                    this.LIZJ = z;
                }
            });
        }
        super.destroy();
        InterfaceC2312071FVi interfaceC2312071FVi2 = this.w;
        if (interfaceC2312071FVi2 != null) {
            interfaceC2312071FVi2.stop();
        }
        InterfaceC2312071FVi interfaceC2312071FVi3 = this.w;
        if (interfaceC2312071FVi3 != null) {
            interfaceC2312071FVi3.release();
        }
        Surface surface = this.z;
        if (surface != null) {
            surface.release();
        }
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final void LJIIIZ() {
        this.C = false;
        this.H = false;
        this.I = false;
        this.F = false;
        super.LJIIIZ();
        if (this.x.LIZJ) {
            LJFF().setKeepScreenOn(true);
        }
        ViewGroup content = LJFF();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id._4j5_res_0x7f0ac640);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextureView textureView = (TextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(textureView, "<set-?>");
        this.y = textureView;
        ViewGroup content2 = LJFF();
        Intrinsics.checkNotNullParameter(content2, "content");
        IMAGE_VIEW image_view = (IMAGE_VIEW) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.ntw);
        Intrinsics.checkNotNullExpressionValue(image_view, "findViewById(...)");
        this.A = image_view;
        ViewGroup content3 = LJFF();
        Intrinsics.checkNotNullParameter(content3, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content3, R.id._4gh_res_0x7f0ac5b0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final void LJII(DATA data) {
        if (Intrinsics.areEqual(data, this.p)) {
            LJIL();
        } else {
            LJIJJLI(this.x.LIZIZ);
        }
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final void LJIIIIZZ(boolean z) {
        super.LJIIIIZZ(z);
        if (z && LJIIJ()) {
            LJIL();
        } else {
            LJIJJLI(false);
        }
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final void LJIIL(DATA data) {
        this.h.onNext(data);
        View view = this.n;
        if (view != null) {
            C0U20.LIZIZ(view, true);
        }
        C0U20.LIZIZ(LJIJJ(), false);
        IMAGE_VIEW image_view = this.A;
        if (image_view != null) {
            C0U20.LIZIZ(image_view, false);
        }
    }

    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final ViewGroup LJIILJJIL(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3763, viewGroup, this.u);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIJJLI(boolean z) {
        InterfaceC2312071FVi interfaceC2312071FVi;
        if (!this.C && (interfaceC2312071FVi = this.w) != null) {
            if (interfaceC2312071FVi.isPlaying()) {
                interfaceC2312071FVi.pause();
            }
            if (interfaceC2312071FVi.isPrepared() && z) {
                interfaceC2312071FVi.LIZLLL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FVg] */
    @Override // com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView
    public final void LJIIJJI(Uri uri, Object obj) {
        View view;
        Intrinsics.checkNotNullParameter(uri, "uri");
        View view2 = this.n;
        if (view2 != null) {
            C0U20.LIZIZ(view2, false);
        }
        C0U20.LIZIZ(LJIJJ(), true);
        if (!this.H && (view = this.B) != null) {
            C0U20.LIZIZ(view, true);
        }
        if (this.w != null) {
            return;
        }
        this.w = this.v.invoke();
        C1FVF c1fvf = (C1FVF) this;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) c1fvf.A;
        if (simpleDraweeView != null && !C0U20.LIZ(simpleDraweeView)) {
            C0U20.LIZIZ(simpleDraweeView, true);
            AVFrescoHelper.bindImage(simpleDraweeView, uri, -1, -1);
        }
        ScaleGestureLayout scaleGestureLayout = this.o;
        if (scaleGestureLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureLayout");
            scaleGestureLayout = null;
        }
        InterfaceC2312111FVm interfaceC2312111FVmLJIILLIIL = LJIILLIIL();
        scaleGestureLayout.LJIILIIL(c1fvf.LJJI(obj), c1fvf.LJJ(obj));
        scaleGestureLayout.setZoomListener(interfaceC2312111FVmLJIILLIIL);
        InterfaceC2312071FVi interfaceC2312071FVi = this.w;
        if (interfaceC2312071FVi != 0) {
            interfaceC2312071FVi.LIZIZ();
            interfaceC2312071FVi.LIZ(uri);
            interfaceC2312071FVi.LJ(new C2308601FHz(this) { // from class: X.1FVg
                public final /* synthetic */ BasePreviewVideoPageView<Object, View> LIZ;

                @Override // X.C2308601FHz, X.InterfaceC2308531FHs
                public final void onError() {
                    super.onError();
                    this.LIZ.D = true;
                }

                @Override // X.C2308601FHz, X.InterfaceC2308531FHs
                public final void onRenderStart() {
                    BasePreviewVideoPageView<Object, View> basePreviewVideoPageView = this.LIZ;
                    basePreviewVideoPageView.H = true;
                    IMAGE_VIEW image_view = basePreviewVideoPageView.A;
                    if (image_view != 0) {
                        C0U20.LIZIZ(image_view, false);
                    }
                    View view3 = this.LIZ.B;
                    if (view3 != null) {
                        C0U20.LIZIZ(view3, false);
                    }
                }

                {
                    this.LIZ = this;
                }

                @Override // X.C2308601FHz, X.InterfaceC2308531FHs
                public final void LIZ(InterfaceC2312071FVi player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    BasePreviewVideoPageView<Object, View> basePreviewVideoPageView = this.LIZ;
                    basePreviewVideoPageView.E = true;
                    if (!basePreviewVideoPageView.LJIIJ()) {
                        player.pause();
                    }
                    BasePreviewVideoPageView<Object, View> basePreviewVideoPageView2 = this.LIZ;
                    int videoWidth = player.getVideoWidth();
                    int videoHeight = player.getVideoHeight();
                    basePreviewVideoPageView2.getClass();
                    if (videoWidth > 0 && videoHeight > 0) {
                        int screenHeight = UIUtils.getScreenHeight(basePreviewVideoPageView2.a);
                        int screenWidth = UIUtils.getScreenWidth(basePreviewVideoPageView2.a);
                        float f = videoHeight;
                        float f2 = videoWidth;
                        float screenWidth2 = (UIUtils.getScreenWidth(basePreviewVideoPageView2.a) * f) / f2;
                        float f3 = screenHeight;
                        if (screenWidth2 >= f3) {
                            screenWidth = (int) ((f3 * f2) / f);
                        } else {
                            screenHeight = (int) screenWidth2;
                        }
                        ViewGroup.LayoutParams layoutParams = basePreviewVideoPageView2.LJIJJ().getLayoutParams();
                        if (layoutParams != null && (layoutParams.width != screenWidth || layoutParams.height != screenHeight)) {
                            layoutParams.width = screenWidth;
                            layoutParams.height = screenHeight;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(basePreviewVideoPageView2.LJIJJ(), layoutParams);
                        }
                    }
                    BasePreviewVideoPageView<Object, View> basePreviewVideoPageView3 = this.LIZ;
                    if (basePreviewVideoPageView3.F) {
                        basePreviewVideoPageView3.LJIL();
                        this.LIZ.F = false;
                    }
                }
            });
        }
        LJIJJ().setSurfaceTextureListener(new TextureView.SurfaceTextureListener(this) { // from class: X.1FVj
            public final /* synthetic */ BasePreviewVideoPageView<Object, View> a;

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            {
                this.a = this;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                BasePreviewVideoPageView<Object, View> basePreviewVideoPageView = this.a;
                InterfaceC2312071FVi interfaceC2312071FVi2 = basePreviewVideoPageView.w;
                if (interfaceC2312071FVi2 != null) {
                    Surface surface = new Surface(texture);
                    basePreviewVideoPageView.z = surface;
                    interfaceC2312071FVi2.setSurface(surface);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewVideoPageView$lifecycleObserver$1] */
    public BasePreviewVideoPageView(Context context, LifecycleOwner lifecycle, C0MAV<DATA> c0mav, ViewGroup viewGroup, boolean z, List<? extends C0MAK<DATA>> validators, Function2<? super Boolean, ? super DATA, ? extends Pair<? extends View, Boolean>> function2, Function1<? super C2312101FVl, Unit> function1, Function0<? extends InterfaceC2312071FVi> videoPlayerProvider) {
        super(context, lifecycle, c0mav, viewGroup, z, function2, validators);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(validators, "validators");
        Intrinsics.checkNotNullParameter(videoPlayerProvider, "videoPlayerProvider");
        this.u = z;
        this.v = videoPlayerProvider;
        C2312101FVl c2312101FVl = new C2312101FVl();
        this.x = c2312101FVl;
        this.G = new ByteXGenericLifecycleObserver(this) { // from class: com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewVideoPageView$lifecycleObserver$1
            public final /* synthetic */ BasePreviewVideoPageView<DATA, IMAGE_VIEW> a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJIJJLI(false);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                if (this.a.LJIIJ()) {
                    if (this.a.LJIJI()) {
                        this.a.LJIL();
                        return;
                    }
                    return;
                }
                this.a.LJIJJLI(false);
            }

            {
                this.a = this;
            }
        };
        if (function1 != null) {
            function1.invoke(c2312101FVl);
        }
    }
}
