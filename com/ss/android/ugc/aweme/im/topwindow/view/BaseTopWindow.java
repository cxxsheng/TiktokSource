package com.ss.android.ugc.aweme.im.topwindow.view;

import X.C0XKR;
import X.C0XNL;
import X.C1750190vXK;
import X.C1860790yPi;
import X.C1861580yQz;
import X.C1861630yR4;
import X.C1861890yRU;
import X.C1BN0;
import X.C1IJ9;
import X.InterfaceC1109500erx;
import X.InterfaceC1234520i7b;
import X.InterfaceC1861810yRM;
import X.InterfaceC2183761ARv;
import Y.AObjectS166S0100000_29;
import Y.AObjectS173S0100000_36;
import Y.AUListenerS26S0301000_36;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.im.sdk.setting.IMGlobalPlaneTopWindowScrollLimitSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalTopWindowUIExp;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS9S2100100_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseTopWindow extends FrameLayout implements InterfaceC2183761ARv, ActivityStack.OnAppBackGroundListener {
    public final String a;
    public final int b;
    public Paint c;
    public PorterDuffXfermode d;
    public C1IJ9 e;
    public int f;
    public View g;
    public DuxTextView h;
    public DuxTextView i;
    public DuxImageView j;
    public DuxImageView k;
    public InterfaceC1861810yRM l;

    /* renamed from: m, reason: collision with root package name */
    public String f10903m;
    public String n;
    public long o;
    public long p;
    public final int q;
    public final boolean r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS166S0100000_29 f10904t;
    public final AObjectS173S0100000_36 u;
    public final AObjectS166S0100000_29 v;
    public boolean w;
    public final AnimatorSet x;

    @Override // X.InterfaceC2183711ARq
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC2183711ARq
    public final void LJIIIIZZ() {
    }

    public abstract void LJIIJJI(String str, boolean z);

    public abstract void LJIIL();

    public abstract void LJIILIIL(List<C1860790yPi> list);

    @Override // X.InterfaceC2183761ARv
    public final void LJFF() {
        IMLog iMLog = IMLog.LIZ;
    }

    @Override // X.InterfaceC2183761ARv
    public final void LJI() {
        IMLog iMLog = IMLog.LIZ;
    }

    public final InterfaceC1861810yRM getAbility() {
        return this.l;
    }

    public final AnimatorSet getArrowDownAnimatorSet() {
        return this.x;
    }

    public final DuxImageView getArrowDownImgDown() {
        return this.k;
    }

    public final DuxImageView getArrowDownImgTop() {
        return this.j;
    }

    public final PorterDuffXfermode getClearMode() {
        return this.d;
    }

    public final C1IJ9 getContainer() {
        return this.e;
    }

    public final int getContentHeight() {
        return this.f;
    }

    public final String getCurrentShowType() {
        return this.n;
    }

    public final String getEnterFrom() {
        return this.a;
    }

    public final View getForegroundView() {
        return this.g;
    }

    public final String getFromTabId() {
        return this.f10903m;
    }

    public final long getOpenFinishedTime() {
        return this.p;
    }

    public final Paint getPaint() {
        return this.c;
    }

    public final long getPrepareOpenTime() {
        return this.o;
    }

    public final DuxTextView getSlideTextDown() {
        return this.i;
    }

    public final DuxTextView getSlideTextUp() {
        return this.h;
    }

    @Override // X.InterfaceC2183761ARv
    public View getView() {
        IMLog iMLog = IMLog.LIZ;
        return this;
    }

    @Override // X.InterfaceC2183761ARv, X.InterfaceC2183711ARq
    public void onCancelEvent() {
        LJIILLIIL();
    }

    @Override // X.InterfaceC2183711ARq
    public final boolean LIZ() {
        LJIIJJI("mask_click", true);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        IMLog.LIZIZ("ImPlane", "onAppBackground");
    }

    @Override // X.InterfaceC2183761ARv
    public void onPause() {
        IMLog.LIZIZ("ImPlane", "onPause");
    }

    public final String getDuration() {
        long jLJ = C1861890yRU.LJ(this.a);
        if (jLJ > 0) {
            return String.valueOf(System.currentTimeMillis() - jLJ);
        }
        return "";
    }

    public final String getSkylightProcessDuration() {
        long j = this.o;
        if (j != 0) {
            return String.valueOf(this.p - j);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        IMLog.LIZIZ("ImPlane", "onAppForeground");
        LJIIJ("hot_launch", "");
        LJIIL();
    }

    @Override // X.InterfaceC2183761ARv
    public final void onResume() {
        IMLog.LIZIZ("ImPlane", "onResume");
        InterfaceC1861810yRM interfaceC1861810yRM = this.l;
        if (interfaceC1861810yRM != null && interfaceC1861810yRM.isShowing()) {
            C1861890yRU.LJIIIIZZ(System.currentTimeMillis(), this.a);
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing()) {
                LJIIJJI("publish_icon", false);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMLog.LIZIZ("ImPlane", "onDetachedFromWindow");
        GlobalPlaneTopWindowManager.a.LJFF();
        AObjectS166S0100000_29 observer = this.f10904t;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (ABImGlobalPlaneExp.LJ(-1)) {
            IMLog.i("ImPlane", "removeDataChangedListener");
            GlobalPlaneTopWindowManager.c.removeObserver(observer);
        }
        AObjectS173S0100000_36 observer2 = this.u;
        Intrinsics.checkNotNullParameter(observer2, "observer");
        GlobalPlaneTopWindowManager.d.removeObserver(observer2);
        AObjectS166S0100000_29 observer3 = this.v;
        Intrinsics.checkNotNullParameter(observer3, "observer");
        GlobalPlaneTopWindowManager.e.removeObserver(observer3);
        ActivityStack.removeAppBackGroundListener(this);
        this.n = "";
        this.o = 0L;
        this.p = 0L;
        GlobalPlaneTopWindowManager.i.clear();
        this.f10903m = "";
    }

    public final void LJIILLIIL() {
        C1IJ9 c1ij9 = this.e;
        if (c1ij9 != null) {
            int contentHeight = c1ij9.getContentHeight();
            int i = this.f;
            int i2 = this.b + i;
            if (contentHeight <= i - UExKt.dp(2)) {
                LJIILL(false);
                Animator animatorLIZIZ = C1861630yR4.LIZIZ(c1ij9, "slide_up", new ALambdaS867S0100000_36(this, 816));
                if (animatorLIZIZ != null) {
                    animatorLIZIZ.setDuration(200L);
                    animatorLIZIZ.start();
                }
            } else if (contentHeight >= i2) {
                LJIILL(true);
                int iLIZJ = C0XKR.LIZJ(getContext());
                ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 817);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c1ij9.getContentHeight(), iLIZJ);
                valueAnimatorOfInt.setDuration(400L);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS26S0301000_36(c1ij9, iLIZJ, this, aLambdaS867S0100000_36, 1));
                valueAnimatorOfInt.start();
            } else {
                DuxTextView duxTextView = this.h;
                if (duxTextView != null) {
                    duxTextView.setAlpha(0.0f);
                }
                DuxTextView duxTextView2 = this.i;
                if (duxTextView2 != null) {
                    duxTextView2.setAlpha(1.0f);
                }
                LJIILL(true);
                c1ij9.updateContentHeight(this.f);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentHeight = ");
            sb.append(contentHeight);
            sb.append(", contentHeight = ");
            sb.append(this.f);
            IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
        }
    }

    public final void setAbility(InterfaceC1861810yRM interfaceC1861810yRM) {
        this.l = interfaceC1861810yRM;
    }

    public final void setAnimating(boolean z) {
        this.w = z;
    }

    public final void setArrowDownImgDown(DuxImageView duxImageView) {
        this.k = duxImageView;
    }

    public final void setArrowDownImgTop(DuxImageView duxImageView) {
        this.j = duxImageView;
    }

    public final void setClearMode(PorterDuffXfermode porterDuffXfermode) {
        this.d = porterDuffXfermode;
    }

    public final void setContainer(C1IJ9 c1ij9) {
        this.e = c1ij9;
    }

    public final void setContentHeight(int i) {
        this.f = i;
    }

    public final void setForegroundView(View view) {
        this.g = view;
    }

    public final void setOpenFinishedTime(long j) {
        this.p = j;
    }

    public final void setPaint(Paint paint) {
        this.c = paint;
    }

    public final void setPrepareOpenTime(long j) {
        this.o = j;
    }

    public final void setSlideTextDown(DuxTextView duxTextView) {
        this.i = duxTextView;
    }

    public final void setSlideTextUp(DuxTextView duxTextView) {
        this.h = duxTextView;
    }

    @Override // X.InterfaceC2183761ARv
    public final void LJ(InterfaceC1861810yRM ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.l = ability;
    }

    public final void setCurrentShowType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.n = str;
    }

    public final void setFromTabId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f10903m = str;
    }

    public final void LJIILL(boolean z) {
        if (z) {
            this.x.resume();
            DuxImageView duxImageView = this.j;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.k;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
                return;
            }
            return;
        }
        this.x.pause();
        DuxImageView duxImageView3 = this.j;
        if (duxImageView3 != null) {
            duxImageView3.setVisibility(4);
        }
        DuxImageView duxImageView4 = this.k;
        if (duxImageView4 == null) {
            return;
        }
        duxImageView4.setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.topwindow.v.BaseTopWindow", "com_ss_android_ugc_aweme_im_topwindow_view_BaseTopWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTopWindow(Context context) {
        int i;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "from_top_window_familiar";
        this.b = (int) UExKt.dp(((Number) IMGlobalPlaneTopWindowScrollLimitSettings.LIZ.getValue()).intValue());
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        this.f = GlobalPlaneTopWindowManager.LIZJ();
        this.f10903m = "";
        this.n = "";
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#202020");
        this.r = ABImGlobalTopWindowUIExp.LIZ();
        if (ABImGlobalTopWindowUIExp.LIZ()) {
            i = 20;
        } else {
            i = 12;
        }
        this.s = UExKt.dp(i);
        this.f10904t = new AObjectS166S0100000_29(this, 151);
        this.u = new AObjectS173S0100000_36(this, 74);
        this.v = new AObjectS166S0100000_29(this, 152);
        this.x = new AnimatorSet();
    }

    @Override // X.InterfaceC2183761ARv
    public void LIZIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide, ability = ");
        sb.append(this.l);
        IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
        String str = this.a;
        if (Intrinsics.areEqual(str, "from_top_window_feed")) {
            GlobalPlaneTopWindowManager.f = false;
        } else if (Intrinsics.areEqual(str, "from_top_window_familiar")) {
            GlobalPlaneTopWindowManager.g = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().saveLastGlobalPlaneTopWindowShowTime(jCurrentTimeMillis);
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        String from2 = this.a;
        Intrinsics.checkNotNullParameter(from2, "from");
        Iterator it = ((ArrayList) GlobalPlaneTopWindowManager.h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1109500erx) it.next()).LIZ(from2, false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.c;
        if (paint != null) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            if (this.r) {
                canvas.drawColor(0);
                float fDp = UExKt.dp(960);
                canvas.drawCircle(getWidth() / 2, getBottom() - fDp, fDp, paint);
                canvas.restoreToCount(iSaveLayer);
                return;
            }
            canvas.drawColor(this.q);
            paint.setXfermode(this.d);
            float height = getHeight() - this.s;
            float width = getWidth();
            float height2 = getHeight();
            float f = this.s;
            canvas.drawRoundRect(0.0f, height, width, height2 + f, f, f, paint);
            paint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    @Override // X.InterfaceC2183761ARv
    public final void LIZJ(C1IJ9 container) {
        Intrinsics.checkNotNullParameter(container, "container");
        IMLog.LIZIZ("ImPlane", "onBindContainer");
        this.e = container;
        container.setOffsetWithAnchor((-((int) this.s)) - UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()));
        this.d = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        Paint paint = new Paint();
        paint.setColor(this.q);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.c = paint;
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        int iLIZJ = GlobalPlaneTopWindowManager.LIZJ();
        this.f = iLIZJ;
        container.updateContentHeight(iLIZJ);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ComponentActivity owner = (ComponentActivity) context;
        AObjectS166S0100000_29 observer = this.f10904t;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (ABImGlobalPlaneExp.LJ(-1)) {
            IMLog.i("ImPlane", "setDataChangedListener");
            GlobalPlaneTopWindowManager.c.observe(owner, observer);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ComponentActivity owner2 = (ComponentActivity) context2;
        AObjectS173S0100000_36 observer2 = this.u;
        Intrinsics.checkNotNullParameter(owner2, "owner");
        Intrinsics.checkNotNullParameter(observer2, "observer");
        GlobalPlaneTopWindowManager.d.observe(owner2, observer2);
        Context context3 = getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ComponentActivity owner3 = (ComponentActivity) context3;
        AObjectS166S0100000_29 observer3 = this.v;
        Intrinsics.checkNotNullParameter(owner3, "owner");
        Intrinsics.checkNotNullParameter(observer3, "observer");
        GlobalPlaneTopWindowManager.e.observe(owner3, observer3);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.0yR0
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    String strCurrentShowTab;
                    ITopTabAbility topTabAbility;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observeAllTabChange tabId = ");
                    sb.append(tabId);
                    sb.append(", enterFrom = ");
                    sb.append(this.a.getEnterFrom());
                    sb.append(", ability = ");
                    sb.append(this.a.getAbility());
                    IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
                    if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing()) {
                        return;
                    }
                    switch (tabId.hashCode()) {
                        case -1289597002:
                            if (!tabId.equals("homepage_familiar")) {
                                return;
                            }
                            if (!Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_home") || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
                                strCurrentShowTab = otherTabChangeInfo.LIZJ;
                            }
                            if (!Intrinsics.areEqual(this.a.getEnterFrom(), "from_top_window_familiar")) {
                                return;
                            }
                            this.a.LJIIJ("switch_tab", strCurrentShowTab);
                            return;
                        case -1188378498:
                            if (!tabId.equals("homepage_hot_container")) {
                                return;
                            }
                            break;
                        case 910467728:
                            if (!tabId.equals("homepage_home")) {
                                return;
                            }
                            break;
                        case 1691937916:
                            if (!tabId.equals("homepage_hot")) {
                                return;
                            }
                            break;
                        default:
                            return;
                    }
                    if (!Intrinsics.areEqual(this.a.getEnterFrom(), "from_top_window_feed")) {
                        return;
                    }
                    this.a.LJIIJ("switch_tab", otherTabChangeInfo.LIZJ);
                }
            });
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // X.InterfaceC2183761ARv
    public void onShow(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow, ability = ");
        sb.append(this.l);
        IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            duxTextView.setAlpha(0.0f);
        }
        DuxTextView duxTextView2 = this.i;
        if (duxTextView2 != null) {
            duxTextView2.setAlpha(1.0f);
        }
        View view = this.g;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        this.f = GlobalPlaneTopWindowManager.LIZJ();
        String str = this.a;
        if (Intrinsics.areEqual(str, "from_top_window_feed")) {
            GlobalPlaneTopWindowManager.f = true;
        } else if (Intrinsics.areEqual(str, "from_top_window_familiar")) {
            GlobalPlaneTopWindowManager.g = true;
        }
        LJIILL(true);
        this.x.start();
        String from2 = this.a;
        Intrinsics.checkNotNullParameter(from2, "from");
        Iterator it = ((ArrayList) GlobalPlaneTopWindowManager.h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1109500erx) it.next()).LIZ(from2, true);
        }
        this.p = System.currentTimeMillis();
        C1861890yRU.LJIIIIZZ(System.currentTimeMillis(), this.a);
        this.n = from;
    }

    @Override // X.InterfaceC2183711ARq
    public final boolean LJIIIZ(float f, float f2) {
        LJIILLIIL();
        return false;
    }

    public final void LJIIJ(final String str, final String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseTopWindow_checkAndShowWindow");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow$checkAndShowWindow$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
                String enterFrom = this.a.getEnterFrom();
                String str3 = str;
                GlobalPlaneTopWindowManager.LIZ(enterFrom, str3, false, new ALambdaS9S2100100_36(this.a, str3, jCurrentTimeMillis, str2, 2));
            }
        });
    }

    @Override // X.InterfaceC2183711ARq
    public final boolean LIZLLL(float f, float f2) {
        C1IJ9 c1ij9;
        if ((!this.w || !this.r) && (c1ij9 = this.e) != null) {
            int contentHeight = c1ij9.getContentHeight() + ((int) f2);
            float fDp = this.f + UExKt.dp(10);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMaskScroll dx = ");
            sb.append(f);
            sb.append(", dy = ");
            sb.append(f2);
            sb.append("， newContentHeight = ");
            sb.append(contentHeight);
            sb.append(" contentHeight = ");
            sb.append(this.f);
            IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
            int i = this.f;
            if (contentHeight <= i) {
                DuxTextView duxTextView = this.h;
                if (duxTextView != null) {
                    duxTextView.setAlpha(0.0f);
                }
                DuxTextView duxTextView2 = this.i;
                if (duxTextView2 != null) {
                    duxTextView2.setAlpha(0.0f);
                }
                LJIILL(false);
            } else if (contentHeight >= fDp) {
                DuxTextView duxTextView3 = this.h;
                if (duxTextView3 != null) {
                    duxTextView3.setAlpha(1.0f);
                }
                DuxTextView duxTextView4 = this.i;
                if (duxTextView4 != null) {
                    duxTextView4.setAlpha(0.0f);
                }
                LJIILL(true);
            } else {
                float f3 = (contentHeight - i) / (fDp - i);
                DuxTextView duxTextView5 = this.h;
                if (duxTextView5 != null) {
                    duxTextView5.setAlpha(f3);
                }
                DuxTextView duxTextView6 = this.i;
                if (duxTextView6 != null) {
                    duxTextView6.setAlpha(1 - f3);
                }
                LJIILL(true);
            }
            if (contentHeight >= this.f) {
                int iLIZJ = C0XKR.LIZJ(getContext()) - ((int) UExKt.dp(57));
                int i2 = this.f;
                double d = (contentHeight - i2) / (iLIZJ - i2);
                View view = this.g;
                if (view != null) {
                    view.setAlpha((float) d);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentHeight = ");
                sb2.append(contentHeight);
                sb2.append(" screenHeight = ");
                sb2.append(iLIZJ);
                sb2.append(" contentHeight = ");
                sb2.append(this.f);
                sb2.append(" alpha = ");
                sb2.append(d);
                IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb2));
            }
            if (this.r) {
                if (contentHeight < this.f && f2 < UExKt.dp(-2)) {
                    this.w = true;
                    Animator animatorLIZIZ = C1861630yR4.LIZIZ(c1ij9, "slide_up", new ALambdaS867S0100000_36(this, 816));
                    if (animatorLIZIZ != null) {
                        animatorLIZIZ.setDuration(400L);
                        animatorLIZIZ.start();
                    }
                } else {
                    c1ij9.updateContentHeight(contentHeight);
                    return true;
                }
            } else {
                c1ij9.updateContentHeight(contentHeight);
                return true;
            }
        }
        return true;
    }

    public final void LJIILJJIL(final long j, final String str, final String str2) {
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        this.f = GlobalPlaneTopWindowManager.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showWindow, ability = ");
        sb.append(this.l);
        sb.append(", contentHeight = ");
        sb.append(this.f);
        IMLog.LIZ(StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow$showWindow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Boolean boolValueOf;
                GlobalPlaneTopWindowManager globalPlaneTopWindowManager2 = GlobalPlaneTopWindowManager.a;
                boolean zLIZLLL = GlobalPlaneTopWindowManager.LIZLLL(this.this$0.getEnterFrom(), str, false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showWindow, ability = ");
                sb2.append(this.this$0.getAbility());
                sb2.append(", contentHeight = ");
                sb2.append(this.this$0.getContentHeight());
                sb2.append("， isShowing = ");
                InterfaceC1861810yRM ability = this.this$0.getAbility();
                if (ability != null) {
                    boolValueOf = Boolean.valueOf(ability.isShowing());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                sb2.append(", preCheck = ");
                sb2.append(zLIZLLL);
                IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb2));
                InterfaceC1861810yRM ability2 = this.this$0.getAbility();
                if ((ability2 == null || !ability2.isShowing()) && zLIZLLL) {
                    this.this$0.setFromTabId(str2);
                    this.this$0.setPrepareOpenTime(j);
                    InterfaceC1861810yRM ability3 = this.this$0.getAbility();
                    if (ability3 == null || !ability3.canShow()) {
                        C1861580yQz.LIZ("avoid", this.this$0.getEnterFrom(), str, false);
                    }
                    InterfaceC1861810yRM ability4 = this.this$0.getAbility();
                    if (ability4 != null) {
                        ability4.show(str, this.this$0.getContentHeight());
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
