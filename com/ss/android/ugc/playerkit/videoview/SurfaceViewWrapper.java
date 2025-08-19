package com.ss.android.ugc.playerkit.videoview;

import X.AnonymousClass1455;
import X.C0ZR5;
import X.C13XX;
import X.C13Y0;
import X.C20067713Xc;
import X.C20091913cg;
import X.C20093413cv;
import X.C20174413pz;
import X.C20177013qP;
import X.C20177813qX;
import X.C20178313qc;
import X.C20179713qq;
import X.InterfaceC1670780tTF;
import X.InterfaceC20067813Xd;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import X.InterfaceC20178413qd;
import X.InterfaceC20178913qi;
import X.RunnableC20177713qW;
import X.RunnableC20178113qa;
import X.SurfaceHolderCallbackC20177213qR;
import X.ViewOnLayoutChangeListenerC20177613qV;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class SurfaceViewWrapper implements VideoSurfaceHolder, InterfaceC20067813Xd {
    public static final String v;
    public static int w;
    public SurfaceView a;
    public final CopyOnWriteArrayList<InterfaceC20176913qO> b = new CopyOnWriteArrayList<>();
    public boolean c;
    public InterfaceC20178413qd d;
    public final SurfaceHolderCallbackC20177213qR e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public InterfaceC20178913qi l;

    /* renamed from: m, reason: collision with root package name */
    public int f14080m;
    public ViewOnLayoutChangeListenerC20177613qV n;
    public final C20178313qc o;
    public InterfaceC20093313cu p;
    public final RunnableC20177713qW q;
    public final RunnableC20178113qa r;
    public SurfaceView s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f14081t;
    public InterfaceC20176913qO u;

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final int LIZIZ() {
        return 1;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIL() {
        this.c = false;
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIILIIL(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void release() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void resume() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean LJIILL() {
        return this.c;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View getView() {
        return this.a;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View LJIJJLI() {
        if (!LJIJ()) {
            return this.a;
        }
        return this.s;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final FrameLayout LJJ() {
        InterfaceC20178413qd interfaceC20178413qd = this.d;
        if (interfaceC20178413qd != null) {
            return interfaceC20178413qd.LIZIZ(this.a);
        }
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final ImageView LJJIFFI() {
        InterfaceC20178413qd interfaceC20178413qd = this.d;
        if (interfaceC20178413qd != null) {
            return interfaceC20178413qd.LIZLLL(this.a);
        }
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final Surface getSurface() {
        return this.a.getHolder().getSurface();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean isTextureAvailable() {
        return this.a.getHolder().getSurface().isValid();
    }

    static {
        String str;
        if (PlayerSettingCenter.isFixSetLayoutParamsANR().booleanValue()) {
            str = "SurfaceViewWrapper<init>";
        } else {
            str = "UNKNOWN";
        }
        v = str;
        w = 0;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIJI() {
        if (!this.f && !this.g) {
            this.e.surfaceCreated(this.a.getHolder());
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJJII() {
        ViewGroup viewGroup = this.f14081t;
        if (viewGroup != null) {
            ViewParent parent = viewGroup.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.f14081t);
            }
        }
        this.u = null;
        this.s = null;
        this.f14081t = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJ() {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("SurfaceView", "doTranslateBackSurfaceView transX: 0");
        }
        SurfaceView surfaceView = this.a;
        if (surfaceView instanceof InterfaceC1670780tTF) {
            ((InterfaceC1670780tTF) surfaceView).Qd(0.0f, "SurfaceViewWrapper");
        } else {
            surfaceView.setTranslationX(0.0f);
        }
    }

    public final void LJJIJ() {
        Surface surface = getSurface();
        if (surface != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SurfaceView-");
            sb.append(C20093413cv.LIZ(this.p));
            C20174413pz.LIZ(StringBuilderCache.release(sb), surface);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZ() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPagePause, surface = ");
            sb.append(C13XX.LJIIIIZZ(getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        this.f = true;
        this.g = false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIIZ() {
        InterfaceC20093313cu interfaceC20093313cu;
        if (PlayerSettingCenter.isAlwaysTranslateBackSurfaceViewWhenPlaying() && !PlayerSettingCenter.isSurfaceViewEnableNewScrolling() && (interfaceC20093313cu = this.p) != null) {
            C20091913cg.LJIJI.LJIILJJIL.LIZLLL(interfaceC20093313cu.getSourceId(), this.o);
        }
        this.p = null;
        LJJIJ();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean LJIJ() {
        ViewGroup viewGroup = this.f14081t;
        if (viewGroup != null && viewGroup.getVisibility() == 0 && this.f14081t.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4 && this.a.getTranslationX() == ScreenUtils.LIZ(this.a.getContext()) * 4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onScrolling() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScrolling, translate back the surface = ");
            sb.append(C13XX.LJIIIIZZ(getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (!this.h) {
            if (this.a.getVisibility() != 0) {
                this.a.setVisibility(0);
            }
            LJJIIJ();
        }
        this.i = true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIJJI() {
        ViewGroup viewGroup = this.f14081t;
        if (viewGroup != null && this.s != null) {
            if (viewGroup.getVisibility() != 0) {
                this.f14081t.setVisibility(0);
            }
            if (this.s.getVisibility() != 0) {
                this.s.setVisibility(0);
            }
            if (this.f14081t.getTranslationX() != 0.0f) {
                this.f14081t.setTranslationX(0.0f);
            }
            if (this.s.getTranslationX() != 0.0f) {
                this.s.setTranslationX(0.0f);
            }
            if (this.a.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4) {
                this.a.setTranslationX(ScreenUtils.LIZ(r1.getContext()) * 4);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIII() {
        Context context = this.a.getContext();
        if (w <= 0) {
            w = ScreenUtils.LIZ(context);
        }
        int dSurfaceViewTranslationMultple = w * PlayerSettingCenter.getDSurfaceViewTranslationMultple();
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doTranslateAwaySurfaceView transX: ");
            sb.append(dSurfaceViewTranslationMultple);
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        SurfaceView surfaceView = this.a;
        if (surfaceView instanceof InterfaceC1670780tTF) {
            ((InterfaceC1670780tTF) surfaceView).Qd(dSurfaceViewTranslationMultple, "SurfaceViewWrapper");
        } else {
            surfaceView.setTranslationX(dSurfaceViewTranslationMultple);
        }
    }

    public final boolean LJJIIZI() {
        int screenHeight = ScreenUtils.getScreenHeight(this.a.getContext());
        Rect surfaceFrame = this.a.getHolder().getSurfaceFrame();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
        int iHeight = iArr[1] + (surfaceFrame.height() / 2);
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSurfaceViewCenterYNotInScreen, screenHeight:");
            sb.append(screenHeight);
            sb.append(", surfaceViewFrame: ");
            sb.append(surfaceFrame);
            sb.append(", location[0] ");
            sb.append(iArr[0]);
            sb.append(", location[1]: ");
            sb.append(iArr[1]);
            sb.append(" , surfaceViewCenterY: ");
            sb.append(iHeight);
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (iHeight < 0 || iHeight > screenHeight) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onScrollEnd() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScrollEnd, mIsSelected = ");
            sb.append(this.h);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (!this.h && LJJIIZI()) {
            if (PlayerLog.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onScrollEnd, ycenter not in screen, translate away the surface = ");
                sb2.append(C13Y0.LJ(getSurface()));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb2));
            }
            LJJIII();
            if (this.j) {
                TimonTransmit.android_view_View_post(this.a, this.r);
                this.j = false;
            }
        }
        this.i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.13qV, android.view.View$OnLayoutChangeListener] */
    @Override // X.InterfaceC20067813Xd
    public final void LJIIJ() {
        String str;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshSurfaceDirectly, reason = ");
            sb.append("EngineRefreshSurfaceHelper: NativeWindow");
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (!PlayerSettingCenter.isRecreateSurfaceWhenNativeRenderSwitch()) {
            this.a.setVisibility(8);
            this.a.setVisibility(0);
            return;
        }
        this.f14080m = this.a.getContext().getApplicationInfo().targetSdkVersion;
        this.a.getContext().getApplicationInfo().targetSdkVersion = 24;
        if (PlayerLog.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recreateSurface, original target sdk version is ");
            sb2.append(this.f14080m);
            sb2.append(", surface = ");
            sb2.append(C13Y0.LJ(getSurface()));
            sb2.append(", surface mNativeObject = ");
            sb2.append(LJJIIJZLJL(getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb2));
        }
        ?? r1 = new View.OnLayoutChangeListener() { // from class: X.13qV
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                SurfaceViewWrapper surfaceViewWrapper = this.a;
                surfaceViewWrapper.a.removeOnLayoutChangeListener(surfaceViewWrapper.n);
                surfaceViewWrapper.n = null;
                if (surfaceViewWrapper.f14080m != -1) {
                    surfaceViewWrapper.a.getContext().getApplicationInfo().targetSdkVersion = surfaceViewWrapper.f14080m;
                    surfaceViewWrapper.f14080m = -1;
                    if (PlayerLog.LIZ) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onLayoutChange, restore target sdk version to ");
                        sb3.append(surfaceViewWrapper.a.getContext().getApplicationInfo().targetSdkVersion);
                        sb3.append(", surface = ");
                        sb3.append(C13Y0.LJ(surfaceViewWrapper.getSurface()));
                        sb3.append(", currently surface mNativeObject = ");
                        sb3.append(SurfaceViewWrapper.LJJIIJZLJL(surfaceViewWrapper.getSurface()));
                        PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb3));
                    }
                    if (surfaceViewWrapper.l != null) {
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "onLayoutChange, notify the callback that recreated the surface");
                        }
                        surfaceViewWrapper.l.LIZ();
                        surfaceViewWrapper.l = null;
                    }
                }
            }
        };
        this.n = r1;
        this.a.addOnLayoutChangeListener(r1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        marginLayoutParams.width = this.a.getWidth() + 1;
        SurfaceView surfaceView = this.a;
        if (surfaceView instanceof InterfaceC1670780tTF) {
            InterfaceC1670780tTF interfaceC1670780tTF = (InterfaceC1670780tTF) surfaceView;
            if (PlayerSettingCenter.isFixSetLayoutParamsANR().booleanValue()) {
                str = "SurfaceViewWrapper.recreateSurface";
            } else {
                str = "UNKNOWN";
            }
            interfaceC1670780tTF.Od(marginLayoutParams, str);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, marginLayoutParams);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIILJJIL() {
        ViewGroup viewGroup = this.f14081t;
        if (viewGroup != null && this.s != null) {
            if (viewGroup.getVisibility() != 4) {
                this.f14081t.setVisibility(4);
            }
            if (this.s.getVisibility() != 4) {
                this.s.setVisibility(4);
            }
            if (this.f14081t.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4) {
                this.f14081t.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
            }
            if (this.s.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4) {
                this.s.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
            }
            if (this.a.getTranslationX() != 0.0f) {
                this.a.setTranslationX(0.0f);
            }
        }
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIJJ(C20067713Xc c20067713Xc) {
        this.l = c20067713Xc;
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJJI(String str) {
        this.k = true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJ(InterfaceC20176913qO interfaceC20176913qO) {
        this.b.add(interfaceC20176913qO);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJII(InterfaceC20176913qO interfaceC20176913qO) {
        this.b.remove(interfaceC20176913qO);
    }

    public static Long LJJIIJZLJL(Surface surface) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Surface.class.getDeclaredField("mNativeObject");
            declaredField.setAccessible(true);
            return Long.valueOf(declaredField.getLong(surface));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.sur19", "getNativeObjectOfSurface", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIIIZZ(InterfaceC20093313cu interfaceC20093313cu) {
        this.p = interfaceC20093313cu;
        LJJIJ();
        if (PlayerSettingCenter.isAlwaysTranslateBackSurfaceViewWhenPlaying() && !PlayerSettingCenter.isSurfaceViewEnableNewScrolling() && interfaceC20093313cu != null) {
            C20091913cg.LJIJI.LJIILJJIL.LIZJ(interfaceC20093313cu.getSourceId(), this.o);
        }
    }

    public final Rect LJJIIZ(View view) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = SurfaceView.class.getDeclaredField("mRTLastReportedPosition");
            declaredField.setAccessible(true);
            return (Rect) declaredField.get(view);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.sur19", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJI(boolean z) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageDragSwipe, isSwiping: ");
            sb.append(z);
            sb.append(", mIsSelected: ");
            sb.append(this.h);
            sb.append(", mIsScrolling:");
            sb.append(this.i);
            sb.append(", surface = ");
            sb.append(C13XX.LJIIIIZZ(getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (z && !this.h) {
            LJJIII();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIZILJ(View view) {
        InterfaceC20178413qd interfaceC20178413qd = (InterfaceC20178413qd) view.getTag(R.id.yb__res_0x7f0a9f22);
        this.d = interfaceC20178413qd;
        if (interfaceC20178413qd != null) {
            C0ZR5 c0zr5LIZ = interfaceC20178413qd.LIZ(view);
            this.a = c0zr5LIZ;
            c0zr5LIZ.getHolder().removeCallback(this.e);
            SurfaceHolder holder = this.a.getHolder();
            SurfaceHolderCallbackC20177213qR surfaceHolderCallbackC20177213qR = this.e;
            if (surfaceHolderCallbackC20177213qR != null) {
                CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC20177213qR);
            }
            holder.addCallback(surfaceHolderCallbackC20177213qR);
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.13qN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect surfaceFrame = this.a.a.getHolder().getSurfaceFrame();
                    Iterator<InterfaceC20176913qO> it = this.a.b.iterator();
                    while (it.hasNext()) {
                        InterfaceC20176913qO next = it.next();
                        SurfaceViewWrapper surfaceViewWrapper = this.a;
                        next.onSurfaceAvailable(surfaceViewWrapper.p, surfaceViewWrapper.getSurface(), surfaceFrame.width(), surfaceFrame.height());
                    }
                    Surface surface = this.a.a.getHolder().getSurface();
                    if (surface instanceof SurfaceWrapper) {
                        SurfaceWrapper surfaceWrapper = (SurfaceWrapper) surface;
                        surfaceWrapper.c = surfaceFrame.width();
                        surfaceWrapper.d = surfaceFrame.height();
                    }
                }
            });
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHolderBind, surface = ");
                sb.append(C13Y0.LJ(getSurface()));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
            Surface surface = this.a.getHolder().getSurface();
            Intrinsics.checkNotNullParameter(surface, "surface");
            C13XX.LIZJ.put(surface, this);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIL(View view) {
        InterfaceC20178413qd interfaceC20178413qd = (InterfaceC20178413qd) view.getTag(R.id.yb__res_0x7f0a9f22);
        this.d = interfaceC20178413qd;
        if (interfaceC20178413qd != null) {
            this.a.getHolder().removeCallback(this.e);
            this.d.LIZJ(view);
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.13qQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC20176913qO> it = this.a.b.iterator();
                    while (it.hasNext()) {
                        InterfaceC20176913qO next = it.next();
                        SurfaceViewWrapper surfaceViewWrapper = this.a;
                        next.onSurfaceDestroyed(surfaceViewWrapper.p, surfaceViewWrapper.getSurface());
                    }
                }
            });
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHolderUnbind, surface = ");
                sb.append(C13Y0.LJ(getSurface()));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
            Surface surface = this.a.getHolder().getSurface();
            Intrinsics.checkNotNullParameter(surface, "surface");
            C13XX.LIZJ.remove(surface);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onSelected(boolean z) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelected, isSelected = ");
            sb.append(z);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(getSurface()));
            sb.append(" , mIsScrolling = ");
            sb.append(this.i);
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (z) {
            if (this.k) {
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZIZ("SurfaceView", "onSelected, return this surfaceview, try refreshsurface");
                }
                this.k = false;
                this.a.setVisibility(8);
                this.a.setVisibility(0);
            }
            if (Build.VERSION.SDK_INT >= 33 && this.a.getVisibility() != 0) {
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZIZ("SurfaceView", "onSelected, set selected surfaceview visible");
                }
                this.a.setVisibility(0);
            }
            LJJIIJ();
        } else if (!PlayerSettingCenter.isSurfaceViewEnableNewScrolling()) {
            if (PlayerLog.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSelected, not selected, just translate away the surface = ");
                sb2.append(C13Y0.LJ(getSurface()));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb2));
            }
            LJJIII();
        } else if (!this.i) {
            if (this.a.getTranslationX() == 0.0f && LJJIIZI()) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSelected, ycenter not in screen, not scrolling, not selected, but translationx is 0, translate away the surface = ");
                    sb3.append(C13Y0.LJ(getSurface()));
                    PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb3));
                }
                LJJIII();
            }
            if (Build.VERSION.SDK_INT == 33) {
                TimonTransmit.android_view_View_post(this.a, this.q);
            }
        } else {
            this.j = true;
        }
        this.h = z;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.13qW] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.13qa] */
    public SurfaceViewWrapper(ViewGroup viewGroup) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i;
        IJatoInterface iJatoInterface;
        SurfaceHolderCallbackC20177213qR surfaceHolderCallbackC20177213qR = new SurfaceHolderCallbackC20177213qR(this);
        this.e = surfaceHolderCallbackC20177213qR;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = null;
        this.f14080m = -1;
        this.n = null;
        this.o = new C20178313qc(this);
        this.q = new Runnable() { // from class: X.13qW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchFieldException, SecurityException {
                SurfaceViewWrapper surfaceViewWrapper = this.a;
                if (!surfaceViewWrapper.h) {
                    SurfaceView surfaceView = surfaceViewWrapper.a;
                    if (surfaceView == null) {
                        surfaceViewWrapper.getClass();
                        return;
                    }
                    Rect rectLJJIIZ = surfaceViewWrapper.LJJIIZ(surfaceView);
                    if (rectLJJIIZ == null) {
                        return;
                    }
                    if ((!rectLJJIIZ.isEmpty() && rectLJJIIZ.centerX() >= ScreenUtils.LIZ(surfaceView.getContext())) || !surfaceViewWrapper.LJJIIZI()) {
                        return;
                    }
                    if (PlayerLog.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("abnormal case, checkAbnormalSurfaceViewCaseInAndroid13, ycenter not in screen, set the unselected surfaceview invisible, surface = ");
                        sb.append(C13XX.LJIIIIZZ(surfaceViewWrapper.getSurface()));
                        PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
                    }
                    surfaceView.setVisibility(4);
                }
            }
        };
        this.r = new Runnable() { // from class: X.13qa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchFieldException, SecurityException {
                SurfaceViewWrapper surfaceViewWrapper = this.a;
                if (!surfaceViewWrapper.h) {
                    SurfaceView surfaceView = surfaceViewWrapper.a;
                    if (surfaceView == null) {
                        surfaceViewWrapper.getClass();
                        return;
                    }
                    Rect rectLJJIIZ = surfaceViewWrapper.LJJIIZ(surfaceView);
                    if (rectLJJIIZ == null || rectLJJIIZ.centerX() >= ScreenUtils.LIZ(surfaceView.getContext())) {
                        return;
                    }
                    if (PlayerLog.LIZ) {
                        PlayerLog.LIZIZ("SurfaceView", "SurfaceViewWrapper, abnormal case, unselected SurfaceView still on screen, try set gone/visible");
                    }
                    surfaceView.setVisibility(8);
                    surfaceView.setVisibility(0);
                }
            }
        };
        this.u = null;
        View view = (View) viewGroup.getParent();
        if (view != null) {
            InterfaceC20178413qd interfaceC20178413qd = (InterfaceC20178413qd) view.getTag(R.id.yb__res_0x7f0a9f22);
            this.d = interfaceC20178413qd;
            if (interfaceC20178413qd != null) {
                this.a = new C0ZR5(viewGroup.getContext());
                return;
            }
        }
        C0ZR5 c0zr5 = new C0ZR5(viewGroup.getContext());
        this.a = c0zr5;
        if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
            C13XX.LJII(getSurface(), new C20177813qX(this.a));
        }
        if ((PlayerSettingCenter.isProxyPositionChangeListenerOfSurfaceView() && Build.VERSION.SDK_INT == 29) || (PlayerSettingCenter.isEnableSurfaceViewPositionChangeProxyForAndroid11() && Build.VERSION.SDK_INT == 30)) {
            new C20179713qq().LIZIZ(this.a);
        }
        if (PlayerSettingCenter.isFixAndroidNineCrashForSurfaceView() && (((i = Build.VERSION.SDK_INT) == 27 || i == 28) && (iJatoInterface = (IJatoInterface) InjectedConfigManager.getConfig(IJatoInterface.class)) != null && iJatoInterface.isJatoLibraryLoaded())) {
            iJatoInterface.fixAndroid8and9CrashForSurfaceViewClass(this.a.getClass());
        }
        if (viewGroup instanceof FrameLayout) {
            c0zr5.Od(new FrameLayout.LayoutParams(-1, -1, 17), v);
            viewGroup.addView(c0zr5, 0);
        } else if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13, -1);
            c0zr5.Od(layoutParams, v);
            viewGroup.addView(c0zr5, 0);
        } else {
            c0zr5.Od(new ViewGroup.LayoutParams(-1, -1), v);
            viewGroup.addView(c0zr5, 0);
        }
        SurfaceHolder holder = this.a.getHolder();
        CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC20177213qR);
        holder.addCallback(surfaceHolderCallbackC20177213qR);
        this.a.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.13qM
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onViewAttachedToWindow， surface = ");
                    SurfaceViewWrapper surfaceViewWrapper = this.a;
                    Surface surface = surfaceViewWrapper.getSurface();
                    surfaceViewWrapper.getClass();
                    sb.append(C13XX.LJIIIIZZ(surface));
                    PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onViewDetachedFromWindow， surface = ");
                    sb.append(C13Y0.LJ(this.a.getSurface()));
                    PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
                }
                if (!PlayerSettingCenter.isEnableSetSurfaceOptimize() && !PlayerSettingCenter.isRemoveMapEntryWhenSurfaceDestroyed()) {
                    if (PlayerLog.LIZ) {
                        PlayerLog.LIZIZ("SurfaceView", "onViewDetachedFromWindow, remove entries");
                    }
                    Surface surface = this.a.a.getHolder().getSurface();
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    C13XX.LIZ.remove(surface);
                    Surface surface2 = this.a.a.getHolder().getSurface();
                    Intrinsics.checkNotNullParameter(surface2, "surface");
                    C13XX.LIZJ.remove(surface2);
                    C13XX.LJFF(this.a.a.getHolder().getSurface());
                }
                this.a.k = false;
            }
        });
        LJ(C20177013qP.a);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJFF(boolean z, boolean z2) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageResume, surface = ");
            sb.append(C13XX.LJIIIIZZ(getSurface()));
            sb.append(", isHolderInPaused = ");
            sb.append(this.f);
            sb.append(", isSurfaceDestroyed = ");
            sb.append(this.g);
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (z || (PlayerSettingCenter.isAlwaysCheckWhenActivityResume() && !z2)) {
            if (this.f && !this.g) {
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZIZ("SurfaceView", "resetSurfaceViewIfNeed, found abnormal case");
                }
                if (PlayerSettingCenter.isEnableRefreshSurfaceviewInAbnormalCase()) {
                    if (PlayerLog.LIZ) {
                        PlayerLog.LIZIZ("SurfaceView", "resetSurfaceViewIfNeed, abnormal case and call SurfaceView GONE/VISIBLE");
                    }
                    this.a.setVisibility(8);
                    this.a.setVisibility(0);
                }
            }
            this.f = false;
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View LJIILLIIL(ViewGroup viewGroup, AnonymousClass1455 anonymousClass1455) {
        SurfaceView surfaceView = this.a;
        if (surfaceView != null && (surfaceView.getParent() instanceof ViewGroup)) {
            this.f14081t = viewGroup;
            viewGroup.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, this.a.getLayoutParams());
            viewGroup.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
            SurfaceView surfaceView2 = new SurfaceView(this.a.getContext());
            this.s = surfaceView2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView2, new FrameLayout.LayoutParams(-1, -1, 17));
            this.s.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
            viewGroup.addView(this.s);
            ViewParent parent = this.a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).addView(viewGroup);
            }
            this.u = anonymousClass1455;
            SurfaceHolder holder = this.s.getHolder();
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.13qS
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                    SurfaceViewWrapper surfaceViewWrapper = this.a;
                    InterfaceC20176913qO interfaceC20176913qO = surfaceViewWrapper.u;
                    if (interfaceC20176913qO != null) {
                        interfaceC20176913qO.onSurfaceDestroyed(surfaceViewWrapper.p, surfaceHolder.getSurface());
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        SurfaceViewWrapper surfaceViewWrapper = this.a;
                        InterfaceC20176913qO interfaceC20176913qO = surfaceViewWrapper.u;
                        if (interfaceC20176913qO != null) {
                            interfaceC20176913qO.onSurfaceAvailable(surfaceViewWrapper.p, surfaceHolder.getSurface(), surfaceHolder.getSurfaceFrame().width(), surfaceHolder.getSurfaceFrame().height());
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                    SurfaceViewWrapper surfaceViewWrapper = this.a;
                    InterfaceC20176913qO interfaceC20176913qO = surfaceViewWrapper.u;
                    if (interfaceC20176913qO != null) {
                        interfaceC20176913qO.onSurfaceTextureSizeChanged(surfaceViewWrapper.p, surfaceHolder.getSurface(), i2, i3);
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            holder.addCallback(callback);
            return this.s;
        }
        return null;
    }
}
