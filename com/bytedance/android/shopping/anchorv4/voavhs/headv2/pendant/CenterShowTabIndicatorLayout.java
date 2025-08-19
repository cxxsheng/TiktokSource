package com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant;

import X.AnonymousClass0424;
import X.C049Z;
import X.C0D3Q;
import X.C0XNL;
import X.C331230Cru;
import X.C331490CsK;
import X.C331510CsM;
import X.C331530CsO;
import X.C337140D3l;
import X.C337470D4s;
import X.C357840Dtj;
import X.InterfaceC330420Cqb;
import X.InterfaceC331050Crc;
import X.InterfaceC331600CsV;
import Y.ACListenerS5S0201000_7;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantNative;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant.CenterShowTabIndicatorLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CenterShowTabIndicatorLayout extends FrameLayout implements InterfaceC331050Crc<HeaderPendantNative>, InterfaceC331600CsV {
    public final InterfaceC330420Cqb a;
    public int b;
    public List<C331490CsK> c;
    public C331510CsM d;
    public C331490CsK e;
    public HeaderPendantNative f;
    public boolean g;
    public boolean h;
    public final Paint i;
    public final RectF j;
    public final C049Z k;
    public final HorizontalScrollView l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f7071m;
    public final AnonymousClass0424 n;

    @Override // X.InterfaceC331600CsV
    public final void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC331600CsV
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC331600CsV
    public final void LIZIZ() {
        int i;
        if (getVisibility() != 8) {
            Device.LIZ.getClass();
            if (Device.LIZ() && !this.a.LJFF() && !this.a.isExpanded()) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
    }

    public final int getMinSaveWidth() {
        return RangesKt___RangesKt.coerceAtMost((ScreenUtils.getScreenWidth(getContext()) - C357840Dtj.LIZIZ(84)) - C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(178));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final void LJIIIIZZ() throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        final int i;
        final C331490CsK c331490CsK;
        boolean z;
        boolean z2;
        boolean z3;
        ?? r4;
        int size;
        String strLIZLLL;
        int size2;
        C331490CsK c331490CsK2;
        int i2;
        int i3;
        List<C331490CsK> list = this.c;
        if (list != null) {
            i = 0;
            for (Object obj : list) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C331490CsK c331490CsK3 = (C331490CsK) obj;
                if (this.b >= c331490CsK3.LJ() && this.b < c331490CsK3.LJ() + c331490CsK3.LJI()) {
                    break;
                } else {
                    i = i4;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        List<C331490CsK> list2 = this.c;
        if (list2 != null) {
            c331490CsK = (C331490CsK) CollectionsKt___CollectionsKt.getOrNull(list2, i);
        } else {
            c331490CsK = null;
        }
        if (c331490CsK == null) {
            setVisibility(8);
            return;
        }
        if (getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        setVisibility(0);
        String strLIZIZ = c331490CsK.LIZIZ(this.b);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (!this.a.LR() && !Intrinsics.areEqual(c331490CsK.LJFF, Boolean.FALSE)) {
                int iLJ = c331490CsK.LJ() + c331490CsK.LJI();
                boolean z4 = false;
                i2 = 0;
                i3 = 0;
                for (int iLJ2 = c331490CsK.LJ(); iLJ2 < iLJ; iLJ2++) {
                    if (this.a.CM(iLJ2)) {
                        i3++;
                        if (iLJ2 < this.b) {
                            i2++;
                        }
                        z4 = true;
                    }
                }
                c331490CsK.LJFF = Boolean.valueOf(z4);
            } else {
                i2 = 0;
                i3 = 0;
            }
            int iLJ3 = ((this.b - c331490CsK.LJ()) - i2) + 1;
            int iLJI = c331490CsK.LJI() - i3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iLJ3);
            sb.append('/');
            sb.append(iLJI);
            strLIZIZ = StringBuilderCache.release(sb);
            List<C331490CsK> list3 = this.c;
            if (list3 == null || list3.size() != 1) {
                if (c331490CsK.LJI() > 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c331490CsK.LIZLLL());
                    sb2.append(strLIZIZ);
                    strLIZIZ = StringBuilderCache.release(sb2);
                } else {
                    strLIZIZ = c331490CsK.LIZLLL();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                }
            }
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final AnonymousClass0424 anonymousClass0424 = this.n;
        List<C331490CsK> list4 = this.c;
        if (list4 != null && list4.size() == anonymousClass0424.getChildCount()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(anonymousClass0424);
            List<C331490CsK> list5 = this.c;
            if (list5 != null) {
                int i5 = 0;
                for (Object obj2 : list5) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C331490CsK c331490CsK4 = (C331490CsK) obj2;
                    Context context = anonymousClass0424.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String strLIZLLL2 = c331490CsK4.LIZLLL();
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                    TextView textView = new TextView(context);
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    textView.setSingleLine(true);
                    textView.setTextSize(10.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                    textView.setGravity(17);
                    textView.setText(strLIZLLL2);
                    textView.setTag(c331490CsK4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS5S0201000_7(i5, c331490CsK4, this, 2));
                    anonymousClass0424.addView(textView);
                    i5 = i6;
                }
            }
        }
        int childCount = anonymousClass0424.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = anonymousClass0424.getChildAt(i7);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) childAt;
            if (!Intrinsics.areEqual(textView2.getTag(), c331490CsK)) {
                Object tag = textView2.getTag();
                if (!(tag instanceof C331490CsK) || (c331490CsK2 = (C331490CsK) tag) == null || (strLIZLLL = c331490CsK2.LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                textView2.setText(strLIZLLL);
                List<C331490CsK> list6 = this.c;
                if (list6 != null) {
                    size2 = list6.size();
                } else {
                    size2 = 0;
                }
                C331530CsO.LIZ(textView2, false, i7, i, size2);
            } else {
                intRef.element = i7;
                textView2.setText(strLIZIZ);
                List<C331490CsK> list7 = this.c;
                if (list7 != null) {
                    size = list7.size();
                } else {
                    size = 0;
                }
                C331530CsO.LIZ(textView2, true, i7, i, size);
            }
        }
        if (this.d == null) {
            FrameLayout frameLayout = this.f7071m;
            Context context2 = anonymousClass0424.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C331510CsM c331510CsM = new C331510CsM(context2);
            c331510CsM.setBackgroundResource(R.drawable.__res_0x7f080436);
            this.d = c331510CsM;
            r4 = 0;
            frameLayout.addView(c331510CsM, 0, new FrameLayout.LayoutParams(0, 0));
        } else {
            r4 = 0;
        }
        C331510CsM c331510CsM2 = this.d;
        if (c331510CsM2 != 0) {
            c331510CsM2.setVisibility(r4);
        }
        if (anonymousClass0424.getHasMeasuredButNotLayout()) {
            TimonTransmit.android_view_View_post(anonymousClass0424, new Runnable() { // from class: X.0CsR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int childCount2 = anonymousClass0424.getChildCount();
                    for (int i8 = 0; i8 < childCount2; i8++) {
                        anonymousClass0424.getChildAt(i8).requestLayout();
                    }
                    anonymousClass0424.invalidate();
                    this.LIZJ(intRef.element, c331490CsK, false, true);
                }
            });
        }
        List<C331490CsK> list8 = this.c;
        if (list8 != null && list8.size() == 1) {
            View childAt2 = this.n.getChildAt(r4);
            Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView3 = (TextView) childAt2;
            textView3.setTextColor(-1);
            textView3.setPadding(C357840Dtj.LIZIZ(10), r4, C357840Dtj.LIZIZ(10), r4);
            C331510CsM c331510CsM3 = this.d;
            if (c331510CsM3 != null) {
                c331510CsM3.setVisibility(8);
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0CsP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CenterShowTabIndicatorLayout centerShowTabIndicatorLayout = this;
                centerShowTabIndicatorLayout.n.requestLayout();
                View view = centerShowTabIndicatorLayout.n;
                while (view != null && view.getParent() != null) {
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                        if (view != null && !view.isLayoutRequested()) {
                            view.requestLayout();
                        }
                    } else {
                        view = null;
                    }
                    if (Intrinsics.areEqual(view, centerShowTabIndicatorLayout)) {
                        break;
                    }
                }
                final CenterShowTabIndicatorLayout centerShowTabIndicatorLayout2 = this;
                AnonymousClass0424 anonymousClass04242 = centerShowTabIndicatorLayout2.n;
                final C331490CsK c331490CsK5 = c331490CsK;
                final int i8 = i;
                anonymousClass04242.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CsN
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                        int size3;
                        view2.removeOnLayoutChangeListener(this);
                        if (centerShowTabIndicatorLayout2.n.getWidth() > centerShowTabIndicatorLayout2.getMinSaveWidth()) {
                            CenterShowTabIndicatorLayout centerShowTabIndicatorLayout3 = centerShowTabIndicatorLayout2;
                            centerShowTabIndicatorLayout3.h = true;
                            View viewFindViewWithTag = centerShowTabIndicatorLayout3.n.findViewWithTag(c331490CsK5);
                            if (viewFindViewWithTag != null) {
                                CenterShowTabIndicatorLayout centerShowTabIndicatorLayout4 = centerShowTabIndicatorLayout2;
                                centerShowTabIndicatorLayout4.l.smoothScrollTo(viewFindViewWithTag.getLeft() - ((centerShowTabIndicatorLayout4.getMinSaveWidth() / 2) - (viewFindViewWithTag.getWidth() / 2)), 0);
                            }
                        } else {
                            centerShowTabIndicatorLayout2.h = false;
                        }
                        CenterShowTabIndicatorLayout centerShowTabIndicatorLayout5 = centerShowTabIndicatorLayout2;
                        int i17 = i8;
                        List<C331490CsK> list9 = centerShowTabIndicatorLayout5.c;
                        if (list9 != null && Integer.valueOf(list9.size()) != null) {
                            List<C331490CsK> list10 = centerShowTabIndicatorLayout5.c;
                            if (list10 != null && list10.size() == 0) {
                                return;
                            }
                            List<C331490CsK> list11 = centerShowTabIndicatorLayout5.c;
                            if (list11 != null && list11.size() == 1) {
                                return;
                            }
                            List<C331490CsK> list12 = centerShowTabIndicatorLayout5.c;
                            if (list12 != null) {
                                size3 = list12.size();
                            } else {
                                size3 = 0;
                            }
                            if (centerShowTabIndicatorLayout5.h) {
                                if (i17 == 0) {
                                    centerShowTabIndicatorLayout5.k.LIZIZ(0, C357840Dtj.LIZIZ(36));
                                    return;
                                } else if (i17 == size3 - 1) {
                                    centerShowTabIndicatorLayout5.k.LIZIZ(C357840Dtj.LIZIZ(36), 0);
                                    return;
                                } else {
                                    centerShowTabIndicatorLayout5.k.LIZIZ(C357840Dtj.LIZIZ(36), C357840Dtj.LIZIZ(36));
                                    return;
                                }
                            }
                            centerShowTabIndicatorLayout5.k.LIZIZ(0, 0);
                        }
                    }
                });
            }
        });
        LIZJ(intRef.element, c331490CsK, !z, r4);
        if (!Intrinsics.areEqual(c331490CsK, this.e) && this.e != null) {
            LJII(i, r4);
        }
        this.e = c331490CsK;
        if (!this.g) {
            this.g = true;
            final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 477);
            if (C337140D3l.LJ()) {
                PdpTaskManager pdpTaskManager = this.a.getAnchorV4VM().P2;
                C0D3Q c0d3q = new C0D3Q() { // from class: X.0Csa
                    @Override // X.C0D3Q
                    public final void LIZLLL() {
                        aLambdaS838S0100000_7.invoke();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }
                };
                TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
                pdpTaskManager.LJII(c0d3q, r4);
            } else {
                aLambdaS838S0100000_7.invoke();
            }
        }
        LIZIZ();
    }

    @Override // X.InterfaceC331600CsV
    public final void onPageSelected(int i) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        this.b = i;
        LJIIIIZZ();
    }

    @Override // X.InterfaceC331600CsV
    public final void LIZ(HeaderPendantNative headerPendantNative) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        List<C331490CsK> headerTabs;
        boolean z = !Intrinsics.areEqual(headerPendantNative, this.f);
        this.f = headerPendantNative;
        if (headerPendantNative != null) {
            headerTabs = headerPendantNative.getHeaderTabs();
        } else {
            headerTabs = null;
        }
        this.c = headerTabs;
        if (z) {
            LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC331600CsV
    public final void LIZLLL(boolean z) {
        if (getVisibility() == 0) {
            if (z) {
                C337470D4s.LIZJ(3, this, false);
            } else {
                C337470D4s.LJIIIZ(this);
            }
        }
    }

    public final Map<String, Object> LJFF(int i) {
        C331490CsK c331490CsK;
        Map<String, Object> mapLJII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C331490CsK> list = this.c;
        if (list != null && (c331490CsK = (C331490CsK) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (mapLJII = c331490CsK.LJII()) != null) {
            linkedHashMap.putAll(mapLJII);
            linkedHashMap.put("tab_rank", Integer.valueOf(i + 1));
        }
        return linkedHashMap;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.pen1.CenterShowTabIndicatorLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_pendant_CenterShowTabIndicatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float height = getHeight() / 2.0f;
        float dpFloat = DimensUtilKt.getDpFloat(Double.valueOf(0.5d));
        this.j.set(0.0f, 0.0f, getWidth(), getHeight());
        this.j.inset(dpFloat, dpFloat);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setColor(-2146035677);
        canvas.drawRoundRect(this.j, height, height, this.i);
        float f = (-dpFloat) / 2;
        this.j.inset(f, f);
        this.i.setStyle(Paint.Style.STROKE);
        this.i.setStrokeWidth(dpFloat);
        this.i.setColor(536870911);
        canvas.drawRoundRect(this.j, height, height, this.i);
        super.onDraw(canvas);
    }

    public final void LJII(int i, boolean z) {
        TabClickType tabClickType;
        List<C331490CsK> list = this.c;
        if (list != null && CollectionsKt___CollectionsKt.getOrNull(list, i) != null) {
            C331230Cru logAbility = this.a.getLogAbility();
            if (z) {
                tabClickType = TabClickType.TYPE_CLICK;
            } else {
                tabClickType = TabClickType.TYPE_DRAW;
            }
            logAbility.LJI(tabClickType.getType(), LJFF(i));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > getMinSaveWidth()) {
            this.k.measure(View.MeasureSpec.makeMeasureSpec(getMinSaveWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.k.getMeasuredHeight(), 1073741824));
            setMeasuredDimension(getMinSaveWidth(), getMeasuredHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterShowTabIndicatorLayout(Context context, InterfaceC330420Cqb headAbility) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = headAbility;
        this.b = headAbility.getCurrentPosition();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.i = paint;
        this.j = new RectF();
        C049Z c049z = new C049Z(context);
        this.k = c049z;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.l = horizontalScrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f7071m = frameLayout;
        AnonymousClass0424 anonymousClass0424 = new AnonymousClass0424(context);
        this.n = anonymousClass0424;
        frameLayout.addView(anonymousClass0424, new FrameLayout.LayoutParams(-2, -1));
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -1));
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        c049z.addView(horizontalScrollView, new FrameLayout.LayoutParams(-2, -1));
        addView(c049z, new FrameLayout.LayoutParams(-2, -1));
        setWillNotDraw(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(horizontalScrollView, new View.OnTouchListener() { // from class: X.0Csb
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }

    public final void LIZJ(int i, C331490CsK c331490CsK, boolean z, boolean z2) {
        final View childAt;
        final boolean z3;
        final C331510CsM c331510CsM = this.d;
        if (c331510CsM != null && (childAt = this.n.getChildAt(i)) != null) {
            if (!z2 && Intrinsics.areEqual(c331510CsM.getTag(), c331490CsK)) {
                return;
            }
            if (c331510CsM.getTag() != null && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            c331510CsM.setTag(c331490CsK);
            View view = c331510CsM.a;
            if (view != null) {
                view.removeOnLayoutChangeListener(c331510CsM.b);
            }
            childAt.addOnLayoutChangeListener(c331510CsM.b);
            c331510CsM.a = childAt;
            c331510CsM.LIZ(childAt, false);
            TimonTransmit.android_view_View_post(c331510CsM, new Runnable() { // from class: X.0CsQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c331510CsM.animate().cancel();
                    if (z3) {
                        if (childAt.isLayoutRequested()) {
                            final View view2 = childAt;
                            final C331510CsM c331510CsM2 = c331510CsM;
                            view2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CsU
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                    view3.removeOnLayoutChangeListener(this);
                                    c331510CsM2.animate().translationX(view2.getX()).setDuration(250L).start();
                                }
                            });
                            return;
                        }
                        c331510CsM.animate().translationX(childAt.getX()).setDuration(250L).start();
                        return;
                    }
                    c331510CsM.setTranslationX(childAt.getX());
                }
            });
        }
    }
}
