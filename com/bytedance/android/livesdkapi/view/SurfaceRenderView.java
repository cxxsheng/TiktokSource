package com.bytedance.android.livesdkapi.view;

import X.C0XNL;
import X.C0ZMM;
import X.C0ZMN;
import X.C0ZR4;
import X.C818160VwR;
import X.C903150ZOk;
import X.InterfaceC903610ZQe;
import X.InterfaceC903650ZQi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes16.dex */
public class SurfaceRenderView extends SurfaceView implements IRenderView {
    public IPlayerLogger a;
    public int b;
    public int c;
    public int d;
    public C0ZR4 e;
    public C903150ZOk f;
    public final Set<C0ZMN> g;
    public final Set<C0ZMM> h;
    public final Set<InterfaceC903650ZQi> i;
    public boolean j;
    public final Set<InterfaceC903610ZQe> k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6991m;
    public boolean n;
    public int o;
    public boolean p;

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public Bitmap getBitmap() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public View getSelfView() {
        return this;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceTexture getSurfaceTexture() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public C903150ZOk getDisplayRatio() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public long getNotVisibleTime() {
        return this.l;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public int getScaleType() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceHolder getSurfaceHolder() {
        return getHolder();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final boolean LIZIZ() {
        if (this.b != 0 && this.c != 0 && this.p) {
            return true;
        }
        return false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJII("SurfaceRenderView onAttachedFromWindow", true);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJII("SurfaceRenderView onDetachedFromWindow", false);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void reset() {
        LJII("SurfaceRenderView reset", true);
        this.b = 0;
        this.c = 0;
        this.d = 2;
    }

    private View getDecorView() {
        Window window;
        Context context = getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public Pair<Integer, Integer> getMeasuredSize() {
        return new Pair<>(Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getMeasuredHeight()));
    }

    public final void LJIIIIZZ() {
        Iterator it = ((HashSet) this.i).iterator();
        while (it.hasNext()) {
            ((InterfaceC903650ZQi) it.next()).LIZ(getTranslationX(), getTranslationY(), getScaleX(), getScaleY());
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setCurrentLandscape(boolean z) {
        this.f6991m = z;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setDisplayRatio(C903150ZOk c903150ZOk) {
        this.f = c903150ZOk;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setStrictMeasureData(C0ZR4 c0zr4) {
        this.e = c0zr4;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void LIZ(C0ZMM c0zmm) {
        this.h.remove(c0zmm);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void LIZJ(InterfaceC903650ZQi interfaceC903650ZQi) {
        this.i.add(interfaceC903650ZQi);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void LIZLLL(C0ZMM c0zmm) {
        this.h.add(c0zmm);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void LJ(C0ZMN c0zmn) {
        this.g.add(c0zmn);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void LJFF(C0ZMN c0zmn) {
        this.g.remove(c0zmn);
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void LJI(InterfaceC903650ZQi interfaceC903650ZQi) {
        this.i.remove(interfaceC903650ZQi);
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        LJIIIIZZ();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        LJIIIIZZ();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        LJIIIIZZ();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        LJIIIIZZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.sur9", "com_bytedance_android_livesdkapi_view_SurfaceRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setEnableClipping(boolean z) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = SurfaceView.class.getDeclaredMethod("setEnableSurfaceClipping", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this, new Object[]{Boolean.valueOf(z)});
            IPlayerLogger iPlayerLogger = this.a;
            if (iPlayerLogger != null) {
                iPlayerLogger.logCallStack("surface view setEnableSurfaceClipping");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.sur9", "seenacli17", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View, com.bytedance.android.livesdkapi.view.IRenderView
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        IPlayerLogger iPlayerLogger = this.a;
        if (iPlayerLogger != null) {
            iPlayerLogger.logCallStack("surface view set layout params");
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setPlayerLogger(IPlayerLogger iPlayerLogger) {
        boolean zIsFoldScreen;
        if (this.a == iPlayerLogger) {
            return;
        }
        this.a = iPlayerLogger;
        if (iPlayerLogger != null) {
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
            boolean z = false;
            if (iLivePlayerHostServiceHostService != null) {
                zIsFoldScreen = iLivePlayerHostServiceHostService.isFoldScreen();
            } else {
                zIsFoldScreen = false;
            }
            PlayerConfig playerConfig = (PlayerConfig) LivePlayer.playerService().getConfig(PlayerConfig.class);
            if (playerConfig != null && playerConfig.getFoldScreenAdapt() && !playerConfig.getFoldScreenAdaptV2() && zIsFoldScreen) {
                z = true;
            }
            this.j = z;
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setScaleType(int i) {
        this.d = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceRenderView setScaleType :");
        sb.append(i);
        LJII(StringBuilderCache.release(sb), true);
        if (i != 4) {
            this.e = null;
            if (i == 6) {
                return;
            }
        }
        this.f = null;
    }

    @Override // android.view.SurfaceView, android.view.View, com.bytedance.android.livesdkapi.view.IRenderView
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.l = SystemClock.elapsedRealtime();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibility ");
        sb.append(i);
        LJII(StringBuilderCache.release(sb), false);
        IPlayerLogger iPlayerLogger = this.a;
        if (iPlayerLogger != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SurfaceRenderView.setVisibility: ");
            sb2.append(i);
            iPlayerLogger.logCallStack(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setVrMode(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceRenderView setVrMode from ");
        sb.append(this.n);
        sb.append(" to ");
        sb.append(z);
        LJII(StringBuilderCache.release(sb), true);
        this.n = z;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setVrStyle(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceRenderView setVrStyle from ");
        sb.append(this.o);
        sb.append(" to ");
        sb.append(i);
        LJII(StringBuilderCache.release(sb), true);
        this.o = i;
    }

    public SurfaceRenderView(Context context) {
        super(context);
        this.d = 2;
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = false;
        this.k = new HashSet();
        this.l = 0L;
        this.f6991m = false;
        this.n = true;
        this.o = 10000;
        this.p = false;
    }

    public void setWindowCrop(Rect rect) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            SurfaceControl surfaceControl = getSurfaceControl();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Method declaredMethod = SurfaceControl.Transaction.class.getDeclaredMethod("setWindowCrop", SurfaceControl.class, Rect.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, transaction, new Object[]{surfaceControl, rect});
            transaction.apply();
            IPlayerLogger iPlayerLogger = this.a;
            if (iPlayerLogger != null) {
                iPlayerLogger.logCallStack("surface view setWindowCrop");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.sur9", "sewicro", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJII(String str, boolean z) {
        IPlayerLogger iPlayerLogger = this.a;
        if (iPlayerLogger != null) {
            iPlayerLogger.logPlayerView(str, null, z);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        Iterator it = ((HashSet) this.k).iterator();
        while (it.hasNext()) {
            ((InterfaceC903610ZQe) it.next()).LIZ();
        }
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 2;
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = false;
        this.k = new HashSet();
        this.l = 0L;
        this.f6991m = false;
        this.n = true;
        this.o = 10000;
        this.p = false;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void setVideoSize(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceRenderView setVideoSize width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        LJII(StringBuilderCache.release(sb), true);
        if (i > 0 && i2 > 0) {
            this.b = i;
            this.c = i2;
            requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ad, code lost:
    
        if (r1 == 5) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8 A[PHI: r9
      0x00e8: PHI (r9v18 int) = (r9v0 int), (r9v23 int) binds: [B:12:0x0070, B:14:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[PHI: r9
      0x0116: PHI (r9v1 int) = (r9v0 int), (r9v5 int) binds: [B:35:0x00f9, B:37:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b  */
    @Override // android.view.SurfaceView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.view.SurfaceRenderView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Iterator it = ((HashSet) this.h).iterator();
        while (it.hasNext()) {
            ((C0ZMM) it.next()).LIZ(i, i2, i3, i4);
        }
        if (this.b != 0 && this.c != 0) {
            this.p = true;
        }
    }
}
