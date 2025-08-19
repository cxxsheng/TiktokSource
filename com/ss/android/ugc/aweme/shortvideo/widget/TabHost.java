package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0RKD;
import X.C0RKJ;
import X.C0XNL;
import X.C1339120kqJ;
import X.C1G59;
import X.C687160Qqd;
import X.InterfaceC687050QqS;
import X.InterfaceC687460Qr7;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public class TabHost extends FrameLayout implements View.OnTouchListener {
    public boolean A;
    public Function3<Integer, Integer, Float, Unit> B;
    public int a;
    public boolean b;
    public List<Integer> c;
    public Scroller d;
    public LinearLayout e;
    public GestureDetector f;
    public final ArrayList<OnTabIndexChangedListener> g;
    public final ArrayList<InterfaceC687050QqS> h;
    public InterfaceC687460Qr7 i;
    public View.OnScrollChangeListener j;
    public C0RKD k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f12644m;
    public float n;
    public float o;
    public float p;
    public float q;
    public View r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12645t;
    public int u;
    public int v;
    public Boolean w;
    public FrameLayout x;
    public VelocityTracker y;
    public boolean z;

    public interface OnTabIndexChangedListener {

        /* renamed from: com.ss.android.ugc.aweme.shortvideo.widget.TabHost$OnTabIndexChangedListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static boolean $default$blockSelected(OnTabIndexChangedListener onTabIndexChangedListener, int i, int i2) {
                return false;
            }
        }

        void LIZ(int i, int i2, int i3, boolean z);

        boolean blockSelected(int i, int i2);
    }

    public int getCurrentIndex() {
        return this.a;
    }

    public int getTabCount() {
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            return 0;
        }
        return linearLayout.getChildCount();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.e = linearLayout;
        linearLayout.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0RKE
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                View.OnScrollChangeListener onScrollChangeListener = this.LIZ.j;
                if (onScrollChangeListener != null) {
                    onScrollChangeListener.onScrollChange(view, i, i2, i3, i4);
                }
            }
        });
    }

    public final void LJIIIIZZ() {
        boolean z;
        int i;
        int iIntValue;
        int i2;
        int iIntValue2;
        boolean z2;
        if (C0RKJ.LIZ(getContext())) {
            if (this.f12644m < this.n) {
                z2 = true;
            } else {
                z2 = false;
            }
            float scrollX = this.e.getScrollX() + ((Integer) ((ArrayList) this.c).get(0)).intValue();
            int size = ((ArrayList) this.c).size();
            if (z2) {
                i = 0;
                int i3 = 0;
                while (true) {
                    if (i < size) {
                        if (((Integer) ((ArrayList) this.c).get(i)).intValue() < scrollX) {
                            break;
                        }
                        i3 = i;
                        i++;
                    } else {
                        i = i3;
                        break;
                    }
                }
            } else {
                i = size - 1;
                i2 = 0;
                while (i >= 0) {
                    if (((Integer) ((ArrayList) this.c).get(i)).intValue() >= scrollX) {
                        break;
                    }
                    i2 = i;
                    i--;
                }
                i = i2;
                break;
            }
        } else {
            if (this.f12644m < this.n) {
                z = true;
            } else {
                z = false;
            }
            float scrollX2 = this.e.getScrollX() + ((Integer) ((ArrayList) this.c).get(0)).intValue();
            int size2 = ((ArrayList) this.c).size();
            if (z) {
                i2 = size2 - 1;
                i = 0;
                while (i2 >= 0) {
                    if (i2 > 0) {
                        iIntValue2 = (int) ((((Integer) ((ArrayList) this.c).get(i2)).intValue() - ((Integer) ((ArrayList) this.c).get(i2 - 1)).intValue()) * 0.5d);
                    } else {
                        iIntValue2 = 0;
                    }
                    if (((Integer) ((ArrayList) this.c).get(i2)).intValue() - iIntValue2 >= scrollX2) {
                        i = i2;
                        i2--;
                    } else {
                        i = i2;
                        break;
                    }
                }
            } else {
                i = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    if (i4 < size2 - 1) {
                        iIntValue = (int) ((((Integer) ((ArrayList) this.c).get(i4 + 1)).intValue() - ((Integer) ((ArrayList) this.c).get(i4)).intValue()) * 0.5d);
                    } else {
                        iIntValue = 0;
                    }
                    if (((Integer) ((ArrayList) this.c).get(i4)).intValue() + iIntValue >= scrollX2) {
                        i = i4;
                        break;
                    } else {
                        i = i4;
                        i4++;
                    }
                }
            }
        }
        LJ(i, 2, true, false);
    }

    private void setIndexValueActual(int i) {
        this.a = i;
    }

    public void setAdjustLayout(Boolean bool) {
        this.w = bool;
    }

    public void setEditContainerView(FrameLayout frameLayout) {
        this.x = frameLayout;
    }

    public void setIndexValue(int i) {
        setIndexValueActual(i);
    }

    public void setOnCurrentTabClickListener(InterfaceC687460Qr7 interfaceC687460Qr7) {
        this.i = interfaceC687460Qr7;
    }

    public void setScrollChangeTextColor(boolean z) {
        this.A = z;
    }

    public void setScrollEnabled(boolean z) {
        this.b = z;
    }

    public void setScrollFlyingOptimize(boolean z) {
        this.z = z;
    }

    public void setSelectedBGUpdateListener(Function3<Integer, Integer, Float, Unit> function3) {
        this.B = function3;
    }

    public void setTabOnScrollChangeListener(View.OnScrollChangeListener onScrollChangeListener) {
        this.j = onScrollChangeListener;
    }

    public void setTouchEventWrapper(C0RKD c0rkd) {
        this.k = c0rkd;
    }

    public void setNormalTextColor(int i) {
        this.f12645t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
    }

    public void setSelectedTextColor(int i) {
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
    }

    public void setStartMargin(int i) {
        this.v = i;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && (linearLayout instanceof ScrollableLinearLayout)) {
            ((ScrollableLinearLayout) linearLayout).setCanMeasureExtra(i);
        }
    }

    public final Object LIZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i)) == null) {
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
    }

    public void setTabTextColor(int i) {
        if (this.e == null) {
            return;
        }
        for (int i2 = 0; i2 < this.e.getChildCount(); i2++) {
            LJII(i2, i);
        }
    }

    private void setNextOrPrev(boolean z) {
        int i;
        int currentIndex = getCurrentIndex();
        if (z) {
            i = currentIndex + 1;
        } else {
            i = currentIndex - 1;
        }
        if (i < ((ArrayList) this.c).size() && i >= 0) {
            LJ(i, 2, true, false);
        } else {
            LJ(currentIndex, 2, true, false);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.tab24", "com_ss_android_ugc_aweme_shortvideo_widget_TabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTabTextSize(int i) {
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) {
                    ((C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setTabTextSize(i);
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setTextSize(i);
                }
            }
        }
    }

    public final void LIZLLL(final int i) {
        List<Integer> list = this.c;
        if (list != null && !((ArrayList) list).isEmpty() && this.e != null && i >= 0 && i < ((ArrayList) this.c).size()) {
            final int iIntValue = ((Integer) ((ArrayList) this.c).get(i)).intValue() - ((Integer) ((ArrayList) this.c).get(0)).intValue();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.e.getScrollX(), iIntValue);
            valueAnimatorOfInt.setDuration(150L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0RKC
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2;
                    TabHost tabHost = this.a;
                    int i3 = i;
                    int i4 = iIntValue;
                    List<Integer> list2 = tabHost.c;
                    if (list2 != null && !((ArrayList) list2).isEmpty()) {
                        int iIntValue2 = ((Integer) ((ArrayList) tabHost.c).get(i3)).intValue() - ((Integer) ((ArrayList) tabHost.c).get(0)).intValue();
                        if (i4 != iIntValue2) {
                            i2 = iIntValue2 - i4;
                        } else {
                            i2 = 0;
                        }
                        tabHost.e.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue() + i2, 0);
                    }
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    public final void LJI(int i, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i)) == null) {
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) {
            C687160Qqd c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            c687160Qqd.a.setSelected(z);
            if (c687160Qqd.g) {
                if (z) {
                    c687160Qqd.a.setTypeface(null, 1);
                    return;
                } else {
                    c687160Qqd.a.setTypeface(null, 0);
                    return;
                }
            }
            return;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView)) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(z);
    }

    public TabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = true;
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061be9);
        this.f12645t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061bec);
        this.w = Boolean.FALSE;
        this.z = false;
        this.A = false;
        this.B = null;
        this.u = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.c = new ArrayList();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.d = new Scroller(getContext());
        this.y = VelocityTracker.obtain();
        this.f = new GestureDetector(getContext(), new GestureDetector.OnGestureListener() { // from class: X.0RKB
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                TabHost tabHost = this.a;
                if (!tabHost.equals(tabHost.r)) {
                    TabHost tabHost2 = this.a;
                    if (!tabHost2.e.equals(tabHost2.r)) {
                        TabHost tabHost3 = this.a;
                        int i = tabHost3.a;
                        int i2 = tabHost3.l;
                        if (i != i2 && !tabHost3.g.isEmpty()) {
                            Iterator<TabHost.OnTabIndexChangedListener> it = tabHost3.g.iterator();
                            while (it.hasNext()) {
                                if (it.next().blockSelected(i, i2)) {
                                    return false;
                                }
                            }
                        }
                        TabHost tabHost4 = this.a;
                        tabHost4.LJ(tabHost4.l, 1, true, false);
                    }
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TabHost tabHost = this.a;
                if (!tabHost.b) {
                    return false;
                }
                if (f2 < 20.0f) {
                    f2 = 20.0f;
                }
                tabHost.e.scrollBy((int) ((f * 20.0f) / f2), 0);
                this.a.invalidate();
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TabHost tabHost = this.a;
                if (tabHost.b && f2 < 20.0f) {
                    Scroller scroller = tabHost.d;
                    scroller.fling(scroller.getFinalX(), this.a.d.getFinalY(), (int) f2, 0, LivePhotoEditExperiments.DEFAULT, (int) f, 0, this.a.getHeight());
                }
                return false;
            }
        });
    }

    public final void LJII(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i)) == null) {
            return;
        }
        int i3 = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) {
            C687160Qqd c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            c687160Qqd.setTextColor(i2);
            int iAlpha = Color.alpha(i2);
            if (c687160Qqd.getTextView() != null) {
                Drawable[] compoundDrawables = c687160Qqd.getTextView().getCompoundDrawables();
                int length = compoundDrawables.length;
                while (i3 < length) {
                    Drawable drawable = compoundDrawables[i3];
                    if (drawable == null) {
                        return;
                    }
                    drawable.setAlpha(iAlpha);
                    i3++;
                }
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            textView.setTextColor(i2);
            int iAlpha2 = Color.alpha(i2);
            Drawable[] compoundDrawables2 = textView.getCompoundDrawables();
            int length2 = compoundDrawables2.length;
            while (i3 < length2) {
                Drawable drawable2 = compoundDrawables2[i3];
                if (drawable2 == null) {
                    return;
                }
                drawable2.setAlpha(iAlpha2);
                i3++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0133, code lost:
    
        if (r3 == r4) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0135, code lost:
    
        r2 = androidx.core.graphics.ColorUtils.blendARGB(r10.s, r10.f12645t, r5);
        r0 = androidx.core.graphics.ColorUtils.blendARGB(r10.f12645t, r10.s, r5);
        LJII(r3, r2);
        LJII(r4, r0);
        r6 = r10.B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014d, code lost:
    
        if (r6 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014f, code lost:
    
        r6.invoke(java.lang.Integer.valueOf(r3), java.lang.Integer.valueOf(r4), java.lang.Float.valueOf(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01cd  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.widget.TabHost.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final boolean LIZIZ(int i, int i2, boolean z) {
        if (this.h.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC687050QqS> it = this.h.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(i, i2, z)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZJ(int i, int i2, int i3, boolean z) {
        if (this.g.isEmpty()) {
            return;
        }
        Iterator<OnTabIndexChangedListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, i2, i3, z);
        }
    }

    public final void LJ(int i, int i2, boolean z, boolean z2) {
        InterfaceC687460Qr7 interfaceC687460Qr7;
        int i3;
        int i4 = this.a;
        if (LIZIZ(i4, i, z2)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blocked withoutAnim the set index is ");
            sb.append(i);
            sb.append(" mCurIndex:");
            sb.append(this.a);
            sb.append(" isInitial:");
            sb.append(z2);
            C1G59.LIZLLL(c1339120kqJ, "TabHost", StringBuilderCache.release(sb));
            LIZLLL(i4);
            return;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("withoutAnim the set index is ");
        sb2.append(i);
        sb2.append(" mCurIndex:");
        sb2.append(this.a);
        sb2.append(" isInitial:");
        sb2.append(z2);
        C1G59.LIZLLL(c1339120kqJ2, "TabHost", StringBuilderCache.release(sb2));
        setIndexValueActual(i);
        for (int i5 = 0; i5 < this.e.getChildCount(); i5++) {
            if (i5 == i) {
                i3 = this.s;
            } else {
                i3 = this.f12645t;
            }
            LJII(i5, i3);
            if (this.e != null) {
                for (int i6 = 0; i6 < this.e.getChildCount(); i6++) {
                    if (i6 != i) {
                        LJI(i6, false);
                    }
                }
                LJI(i, true);
            }
        }
        if (i4 != i && z) {
            LIZJ(i4, i, i2, z2);
        } else if (i4 == i && i2 == 1 && (interfaceC687460Qr7 = this.i) != null) {
            interfaceC687460Qr7.onCurrentTabClick(i);
        }
        LIZLLL(i);
    }

    public final void LJFF(int i, int i2, boolean z, boolean z2) {
        int i3;
        int i4 = this.a;
        if (LIZIZ(i4, i, z2)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blocked the set index is ");
            sb.append(i);
            sb.append(" mCurIndex:");
            sb.append(this.a);
            sb.append(" isInitial:");
            sb.append(z2);
            C1G59.LIZLLL(c1339120kqJ, "TabHost", StringBuilderCache.release(sb));
            return;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the set index is ");
        sb2.append(i);
        sb2.append(" mCurIndex:");
        sb2.append(this.a);
        sb2.append(" isInitial:");
        sb2.append(z2);
        C1G59.LIZLLL(c1339120kqJ2, "TabHost", StringBuilderCache.release(sb2));
        setIndexValueActual(i);
        for (int i5 = 0; i5 < this.e.getChildCount(); i5++) {
            if (i5 == i) {
                i3 = this.s;
            } else {
                i3 = this.f12645t;
            }
            LJII(i5, i3);
            if (this.e != null) {
                for (int i6 = 0; i6 < this.e.getChildCount(); i6++) {
                    if (i6 != i) {
                        LJI(i6, false);
                    }
                }
                LJI(i, true);
            }
        }
        if ((z2 || i4 != i) && z) {
            LIZJ(i4, i, i2, z2);
        }
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int width2;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (C0RKJ.LIZ(getContext())) {
            int childCount = this.e.getChildCount();
            ((ArrayList) this.c).clear();
            int width3 = i3;
            for (int i6 = 0; i6 < childCount; i6++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    if (i6 == 0) {
                        int i7 = i3 - i;
                        width3 = (width3 - (i7 / 2)) + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() / 2) + ((this.e.getRight() - this.e.getLeft()) - i7);
                    }
                    ((ArrayList) this.c).add(Integer.valueOf(width3 - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() / 2)));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(width3 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), width3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
                    width3 -= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth();
                }
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the xPivots size is ");
            sb.append(childCount);
            sb.append(" mCurIndex:");
            sb.append(this.a);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
            int iClamp = MathUtils.clamp(this.a, 0, childCount - 1);
            try {
                this.e.scrollTo(((Integer) ((ArrayList) this.c).get(iClamp)).intValue() - ((Integer) ((ArrayList) this.c).get(0)).intValue(), 0);
                if (this.a > iClamp) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mCurIndex is dangerous， modify it !!! safeIndex: ");
                    sb2.append(iClamp);
                    sb2.append(" mCurIndex:");
                    sb2.append(this.a);
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb2));
                    setIndexValueActual(iClamp);
                    return;
                }
                return;
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.tab24", "dis2layrtl", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                StringBuilder sb3 = new StringBuilder();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i8);
                    sb3.append("index ");
                    sb3.append(i8);
                    sb3.append(' ');
                    sb3.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getClass());
                    sb3.append(' ');
                    sb3.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTag());
                    sb3.append('\n');
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Inconsistency detected. children are ");
                sb4.append((Object) sb3);
                throw new IllegalStateException(StringBuilderCache.release(sb4), e);
            }
        }
        int childCount2 = this.e.getChildCount();
        ((ArrayList) this.c).clear();
        int width4 = i;
        for (int i9 = 0; i9 < childCount2; i9++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i9);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                if (i9 == 0) {
                    if (this.w.booleanValue()) {
                        width2 = (this.e.getWidth() / 2) - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getWidth() / 2);
                        i5 = this.v;
                    } else {
                        width2 = (width4 + ((i3 - i) / 2)) - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getWidth() / 2);
                        i5 = this.v;
                    }
                    width4 = width2 - i5;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof C687160Qqd) {
                    C687160Qqd c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                    int paddingLeft = c687160Qqd.getTextView().getPaddingLeft() + (((c687160Qqd.getTextView().getWidth() - c687160Qqd.getTextView().getPaddingLeft()) - c687160Qqd.getTextView().getPaddingRight()) / 2);
                    if (c687160Qqd.getCoverView() != null && c687160Qqd.getCoverView().getVisibility() != 8 && paddingLeft < (width = c687160Qqd.getCoverView().getWidth() / 2)) {
                        paddingLeft = width;
                    }
                    ((ArrayList) this.c).add(Integer.valueOf(paddingLeft + width4));
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof TextView) {
                    ((ArrayList) this.c).add(Integer.valueOf((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getWidth() / 2) + width4));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.layout(width4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getWidth() + width4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getBottom());
                width4 += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getWidth();
            }
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("the xPivots size is ");
        sb5.append(childCount2);
        sb5.append(" mCurIndex:");
        sb5.append(this.a);
        C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb5));
        int iClamp2 = MathUtils.clamp(this.a, 0, childCount2 - 1);
        try {
            if (((ArrayList) this.c).size() > 0) {
                try {
                    this.e.scrollTo(((Integer) ((ArrayList) this.c).get(iClamp2)).intValue() - ((Integer) ((ArrayList) this.c).get(0)).intValue(), 0);
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.tab24", "dis2lay", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    StringBuilder sb6 = new StringBuilder();
                    for (int i10 = 0; i10 < childCount2; i10++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i10);
                        sb6.append("index ");
                        sb6.append(i10);
                        sb6.append(' ');
                        sb6.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getClass());
                        sb6.append(' ');
                        sb6.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getTag());
                        sb6.append('\n');
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Inconsistency detected. children are ");
                    sb7.append((Object) sb6);
                    throw new IllegalStateException(StringBuilderCache.release(sb7), e);
                }
            }
            if (this.a > iClamp2) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("mCurIndex is dangerous， modify it !!! safeIndex: ");
                sb8.append(iClamp2);
                sb8.append(" mCurIndex:");
                sb8.append(this.a);
                C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb8));
                setIndexValueActual(iClamp2);
            }
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
        }
    }
}
