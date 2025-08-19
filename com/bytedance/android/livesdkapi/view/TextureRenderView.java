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
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.TextureView;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes16.dex */
public class TextureRenderView extends TextureView implements IRenderView {
    public IPlayerLogger a;
    public int b;
    public int c;
    public int d;
    public C0ZR4 e;
    public C903150ZOk f;
    public final Set<C0ZMN> g;
    public final Set<C0ZMM> h;
    public final Set<InterfaceC903650ZQi> i;
    public final Set<InterfaceC903610ZQe> j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6992m;
    public boolean n;
    public int o;
    public boolean p;

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public View getSelfView() {
        return this;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceHolder getSurfaceHolder() {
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

    public int getTextureLayout() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final boolean LIZIZ() {
        if (this.b != 0 && this.c != 0 && this.p) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IPlayerLogger iPlayerLogger = this.a;
        if (iPlayerLogger != null) {
            iPlayerLogger.logPlayerView("TextureRenderView onDetachedFromWindow", null, false);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void reset() {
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

    public final void LJII() {
        Iterator it = ((HashSet) this.i).iterator();
        while (it.hasNext()) {
            ((InterfaceC903650ZQi) it.next()).LIZ(getTranslationX(), getTranslationY(), getScaleX(), getScaleY());
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setCurrentLandscape(boolean z) {
        this.f6992m = z;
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
    public void setVrMode(boolean z) {
        this.n = z;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setVrStyle(int i) {
        this.o = i;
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
        LJII();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        LJII();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        LJII();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        LJII();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.TextureRenderView", "com_bytedance_android_livesdkapi_view_TextureRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
            iPlayerLogger.logCallStack("texture view set layout params");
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
            this.k = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setScaleType(int r5) {
        /*
            r4 = this;
            r4.d = r5
            r0 = 4
            r3 = 0
            if (r5 == r0) goto Lb
            r4.e = r3
            r0 = 6
            if (r5 == r0) goto Ld
        Lb:
            r4.f = r3
        Ld:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TextureRenderView setScaleType: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger r1 = r4.a
            if (r1 == 0) goto L25
            r0 = 1
            r1.logPlayerView(r2, r3, r0)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.view.TextureRenderView.setScaleType(int):void");
    }

    @Override // android.view.View, com.bytedance.android.livesdkapi.view.IRenderView
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.l = SystemClock.elapsedRealtime();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibility ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        IPlayerLogger iPlayerLogger = this.a;
        if (iPlayerLogger != null) {
            iPlayerLogger.logPlayerView(strRelease, null, false);
        }
        IPlayerLogger iPlayerLogger2 = this.a;
        if (iPlayerLogger2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TextureRenderView.setVisibility: ");
            sb2.append(Integer.toString(i));
            iPlayerLogger2.logCallStack(StringBuilderCache.release(sb2));
        }
    }

    public TextureRenderView(Context context) {
        super(context);
        this.d = 2;
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = new HashSet();
        this.k = false;
        this.l = 0L;
        this.f6992m = false;
        this.n = true;
        this.o = 10000;
        this.p = false;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        Iterator it = ((HashSet) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC903610ZQe) it.next()).LIZ();
        }
    }

    public TextureRenderView(Context context, int i) {
        super(context, null, 0);
        this.d = 2;
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = new HashSet();
        this.k = false;
        this.l = 0L;
        this.f6992m = false;
        this.n = true;
        this.o = 10000;
        this.p = false;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public final void setVideoSize(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextureRenderView setVideoSize width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        IPlayerLogger iPlayerLogger = this.a;
        if (iPlayerLogger != null) {
            iPlayerLogger.logPlayerView(strRelease, null, true);
        }
        if (i > 0 && i2 > 0) {
            this.b = i;
            this.c = i2;
            requestLayout();
        }
    }

    public TextureRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 2;
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = new HashSet();
        this.k = false;
        this.l = 0L;
        this.f6992m = false;
        this.n = true;
        this.o = 10000;
        this.p = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2 A[PHI: r1
      0x00c2: PHI (r1v26 int) = (r1v1 int), (r1v31 int) binds: [B:12:0x0048, B:14:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed A[PHI: r1
      0x00ed: PHI (r1v2 int) = (r1v1 int), (r1v5 int) binds: [B:40:0x00d3, B:42:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r15, int r16) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.view.TextureRenderView.onMeasure(int, int):void");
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
