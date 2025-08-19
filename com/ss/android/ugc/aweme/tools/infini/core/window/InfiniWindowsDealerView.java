package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.AbstractC761690TnY;
import X.AbstractC767230TwU;
import X.C1776250wDM;
import X.C1EWL;
import X.C1EWM;
import X.C1EWN;
import X.C1EWO;
import X.C1EWQ;
import X.C1EWR;
import X.C1G59;
import X.C706840RhH;
import X.C736460Snx;
import X.C736560So7;
import X.C761740Tnd;
import X.C761780Tnh;
import X.C767180TwP;
import X.InterfaceC2276321DwZ;
import X.InterfaceC704170Rcy;
import X.InterfaceC741680SwN;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class InfiniWindowsDealerView extends ViewGroup {
    public static final /* synthetic */ int V = 0;
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public final int F;
    public int G;
    public VelocityTracker H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f13229J;
    public int K;
    public int L;
    public EdgeEffect M;
    public EdgeEffect N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13230O;
    public boolean P;
    public List<C1EWO> Q;
    public int R;
    public boolean S;
    public final C1EWN T;
    public int U;
    public final int a;
    public int b;
    public boolean c;
    public final List<InfiniWindow> d;
    public C736560So7 e;
    public CreationData f;
    public AbstractC767230TwU g;
    public AbstractC767230TwU h;
    public List<? extends InterfaceC741680SwN> i;
    public C1EWQ j;
    public C1EWL k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Scroller f13231m;
    public boolean n;
    public int o;
    public Drawable p;
    public final int q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13232t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    private final int getPageMargin() {
        return this.o;
    }

    public final AbstractC767230TwU getActiveWindow() {
        return this.g;
    }

    public final CreationData getCreationData() {
        return this.f;
    }

    public final boolean getForbidDrag() {
        return this.x;
    }

    public final C736560So7 getFullScreenHelper() {
        return this.e;
    }

    public final C1EWL getLayoutManager() {
        return this.k;
    }

    public final int getMCurItem() {
        return this.l;
    }

    public final List<InfiniWindow> getMItems() {
        return this.d;
    }

    public final int getMScrollState() {
        return this.U;
    }

    public final List<InterfaceC741680SwN> getPacks() {
        return this.i;
    }

    public final C1EWQ getWindowFactory() {
        return this.j;
    }

    public final int getWindowOffset() {
        return this.b;
    }

    public final void LJIJ() {
        LJIJI(this.l);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EWM();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f13230O = true;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Perform {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Perform[] $VALUES;
        public static final Perform IDLE;
        public static final Perform KEEP;
        public static final Perform UPDATE;

        public static EnumEntries<Perform> getEntries() {
            return $ENTRIES;
        }

        public static Perform[] values() {
            return (Perform[]) $VALUES.clone();
        }

        static {
            Perform perform = new Perform("UPDATE", 0);
            UPDATE = perform;
            Perform perform2 = new Perform("KEEP", 1);
            KEEP = perform2;
            Perform perform3 = new Perform("IDLE", 2);
            IDLE = perform3;
            Perform[] performArr = {perform, perform2, perform3};
            $VALUES = performArr;
            $ENTRIES = EnumEntriesKt.enumEntries(performArr);
        }

        public static Perform valueOf(String str) {
            return (Perform) Enum.valueOf(Perform.class, str);
        }

        public Perform(String str, int i) {
        }
    }

    private final int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.p;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Rect LJI() {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736560So7 c736560So7 = this.e;
        if (c736560So7 != null && (infiniPreviewWindowSizeManager = c736560So7.LIZJ) != null) {
            C736460Snx c736460Snx = (C736460Snx) infiniPreviewWindowSizeManager.LIZLLL.getValue();
            c736460Snx.getClass();
            int i = c736460Snx.LJ;
            int i2 = c736460Snx.LJFF;
            return new Rect(i, i2, c736460Snx.LIZJ + i, c736460Snx.LIZLLL + i2);
        }
        throw new IllegalStateException("windowSizeManager is null in InfiniWindowsDealerView.getWindowExpectedSize");
    }

    public final boolean LJIJJLI() {
        this.G = this.F;
        this.v = false;
        this.w = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.H = null;
        EdgeEffect edgeEffect = this.M;
        Intrinsics.checkNotNull(edgeEffect);
        edgeEffect.onRelease();
        EdgeEffect edgeEffect2 = this.N;
        Intrinsics.checkNotNull(edgeEffect2);
        edgeEffect2.onRelease();
        EdgeEffect edgeEffect3 = this.M;
        Intrinsics.checkNotNull(edgeEffect3);
        if (!edgeEffect3.isFinished()) {
            EdgeEffect edgeEffect4 = this.N;
            Intrinsics.checkNotNull(edgeEffect4);
            if (!edgeEffect4.isFinished()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.T);
        if (!this.f13231m.isFinished()) {
            this.f13231m.abortAnimation();
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InfiniWindow) it.next()).LJIJI(true);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.n = true;
        if (!this.f13231m.isFinished() && this.f13231m.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.f13231m.getCurrX();
            int currY = this.f13231m.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJIIJJI(currX)) {
                    this.f13231m.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LJ(true);
    }

    public final void setActiveWindow(AbstractC767230TwU abstractC767230TwU) {
        this.g = abstractC767230TwU;
    }

    public final void setAutoScrollDuration(int i) {
        this.R = i;
    }

    public final void setCreationData(CreationData creationData) {
        this.f = creationData;
    }

    public final void setForbidDrag(boolean z) {
        this.x = z;
    }

    public final void setFullScreenHelper(C736560So7 c736560So7) {
        this.e = c736560So7;
    }

    public final void setLayoutManager(C1EWL c1ewl) {
        this.k = c1ewl;
    }

    public final void setMCurItem(int i) {
        this.l = i;
    }

    public final void setPacks(List<? extends InterfaceC741680SwN> list) {
        this.i = list;
    }

    private final void setScrollingCacheEnabled(boolean z) {
        if (this.f13232t != z) {
            this.f13232t = z;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1EWM();
    }

    private final void setPageMargin(int i) {
        int i2 = this.o;
        this.o = i;
        int width = getWidth();
        LJIJJ(width, width, i, i2);
        requestLayout();
    }

    private final void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EWM) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EWM(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.s) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
        } else {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
    }

    public final void setCurItemBeforeWindowSettle(int i) {
        if (!this.c) {
            this.l = i;
            return;
        }
        throw new IllegalStateException("call before window settle");
    }

    private final void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.p = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final InfiniWindow LJII(View view) {
        int size = ((ArrayList) this.d).size();
        for (int i = 0; i < size; i++) {
            InfiniWindow infiniWindow = (InfiniWindow) ((ArrayList) this.d).get(i);
            if (view == infiniWindow.a) {
                return infiniWindow;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX > clientWidth * this.q) {
                return true;
            }
            return false;
        }
        if (i > 0 && scrollX < clientWidth * this.r) {
            return true;
        }
        return false;
    }

    public final void setWindowFactory(C1EWQ c1ewq) {
        this.j = c1ewq;
        boolean z = this.f13230O;
        this.f13230O = true;
        if (!z) {
            LJIJ();
        } else {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && who != this.p) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.G) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.B = motionEvent.getX(i);
            this.G = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                InfiniWindow infiniWindowLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (infiniWindowLJII != null && infiniWindowLJII.e == this.l) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addTouchables(arrayList);
                }
            }
        }
    }

    public final void LJ(boolean z) {
        boolean z2;
        if (this.U == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            Intrinsics.checkNotNull(this.f13231m);
            if (!r0.isFinished()) {
                Scroller scroller = this.f13231m;
                Intrinsics.checkNotNull(scroller);
                scroller.abortAnimation();
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                Scroller scroller2 = this.f13231m;
                Intrinsics.checkNotNull(scroller2);
                int currX = scroller2.getCurrX();
                Scroller scroller3 = this.f13231m;
                Intrinsics.checkNotNull(scroller3);
                int currY = scroller3.getCurrY();
                if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        LJIIJJI(currX);
                    }
                }
            }
        } else {
            z2 = false;
        }
        this.u = false;
        int size = ((ArrayList) this.d).size();
        for (int i = 0; i < size; i++) {
            AbstractC767230TwU abstractC767230TwU = (AbstractC767230TwU) ((ArrayList) this.d).get(i);
            if (abstractC767230TwU.b) {
                abstractC767230TwU.b = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.T);
            } else {
                this.T.run();
            }
        }
    }

    public final boolean LJIIJJI(int i) {
        if (((ArrayList) this.d).size() == 0) {
            if (this.f13230O) {
                return false;
            }
            this.P = false;
            LJIIIZ(0.0f, 0);
            if (this.P) {
                return false;
            }
            "onPageScrolled did not call superclass implementation".toString();
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        AbstractC767230TwU abstractC767230TwU = this.g;
        Intrinsics.checkNotNull(abstractC767230TwU);
        float clientWidth = getClientWidth();
        int i2 = abstractC767230TwU.e;
        float f = ((i / clientWidth) - i2) / (abstractC767230TwU.c + (this.o / clientWidth));
        this.P = false;
        LJIIIZ(f, i2);
        if (this.P) {
            return true;
        }
        "onPageScrolled did not call superclass implementation".toString();
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final void LJIJI(int i) {
        boolean z;
        this.l = i;
        if (this.u || getWindowToken() == null) {
            return;
        }
        if (this.j == null) {
            z = false;
        } else {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C1EWL c1ewl = this.k;
            if (c1ewl != null) {
                c1ewl.LIZJ();
                while (((ArrayList) this.d).size() < 3) {
                    LJIIIIZZ(this, booleanRef);
                }
            }
            z = booleanRef.element;
        }
        LIZ(this.l, false);
        if (z) {
            this.c = true;
            C1EWQ c1ewq = this.j;
            if (c1ewq != null) {
                c1ewq.LIZ();
            }
        }
        for (int i2 = 0; i2 < ((ArrayList) this.d).size(); i2++) {
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LayoutParams");
            layoutParams.getClass();
        }
    }

    public final boolean LJIILJJIL(float f) {
        Integer num;
        AbstractC767230TwU abstractC767230TwU;
        Integer numValueOf;
        float f2 = this.B - f;
        this.B = f;
        float scrollX = getScrollX() + f2;
        int clientWidth = getClientWidth();
        C1EWL c1ewl = this.k;
        Integer numValueOf2 = null;
        if (c1ewl != null && (abstractC767230TwU = this.h) != null) {
            if (c1ewl.LIZLLL(abstractC767230TwU)) {
                numValueOf = Integer.valueOf(abstractC767230TwU.e * clientWidth);
            } else {
                numValueOf = null;
            }
            if (c1ewl.LJ(abstractC767230TwU)) {
                numValueOf2 = Integer.valueOf(abstractC767230TwU.e * clientWidth);
            }
            num = numValueOf2;
            numValueOf2 = numValueOf;
        } else {
            num = null;
        }
        boolean z = true;
        boolean z2 = false;
        if (numValueOf2 != null) {
            float fIntValue = numValueOf2.intValue();
            if (scrollX < fIntValue) {
                float f3 = fIntValue - scrollX;
                EdgeEffect edgeEffect = this.M;
                if (edgeEffect != null) {
                    edgeEffect.onPull(Math.abs(f3) / clientWidth);
                }
                scrollX = fIntValue;
                z2 = true;
            }
        }
        if (num != null) {
            float fIntValue2 = num.intValue();
            if (scrollX > fIntValue2) {
                float f4 = scrollX - fIntValue2;
                EdgeEffect edgeEffect2 = this.N;
                if (edgeEffect2 != null) {
                    edgeEffect2.onPull(Math.abs(f4) / clientWidth);
                }
                scrollX = fIntValue2;
            } else {
                z = z2;
            }
            z2 = z;
        }
        int i = (int) scrollX;
        this.B += scrollX - i;
        scrollTo(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        LJIIJJI(i);
        return z2;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode != 0 && overScrollMode != 1) {
            EdgeEffect edgeEffect = this.M;
            Intrinsics.checkNotNull(edgeEffect);
            edgeEffect.finish();
            EdgeEffect edgeEffect2 = this.N;
            Intrinsics.checkNotNull(edgeEffect2);
            edgeEffect2.finish();
            return;
        }
        EdgeEffect edgeEffect3 = this.M;
        Intrinsics.checkNotNull(edgeEffect3);
        if (!edgeEffect3.isFinished()) {
            int iSave = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate((-height) + getPaddingTop(), this.q * width);
            EdgeEffect edgeEffect4 = this.M;
            Intrinsics.checkNotNull(edgeEffect4);
            edgeEffect4.setSize(height, width);
            EdgeEffect edgeEffect5 = this.M;
            Intrinsics.checkNotNull(edgeEffect5);
            zDraw = false | edgeEffect5.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect6 = this.N;
        Intrinsics.checkNotNull(edgeEffect6);
        if (!edgeEffect6.isFinished()) {
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.r + 1)) * width2);
            EdgeEffect edgeEffect7 = this.N;
            Intrinsics.checkNotNull(edgeEffect7);
            edgeEffect7.setSize(height2, width2);
            EdgeEffect edgeEffect8 = this.N;
            Intrinsics.checkNotNull(edgeEffect8);
            zDraw |= edgeEffect8.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        if (!zDraw) {
            return;
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        Intrinsics.checkNotNull(null);
        throw null;
    }

    public final void LJIIIZ(float f, int i) {
        List<C1EWO> list = this.Q;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((C1EWO) it.next()).LIZIZ(f);
            }
        }
        this.P = true;
    }

    public static void LJJIII(int i, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (layoutParams2.leftMargin != i || layoutParams2.rightMargin != i) {
                    layoutParams2.leftMargin = i;
                    layoutParams2.rightMargin = i;
                }
            }
        }
    }

    public final void LJFF(boolean z, boolean z2) {
        List<C1EWO> list;
        System.currentTimeMillis();
        InfiniWindow infiniWindowLIZ = LIZ(this.l, true);
        System.currentTimeMillis();
        if (infiniWindowLIZ != null && (list = this.Q) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((C1EWO) it.next()).LIZ(infiniWindowLIZ, z, z2);
            }
        }
    }

    public final void LJJIFFI(int i, int i2) {
        if (this.U == i) {
            return;
        }
        this.U = i;
        List<C1EWO> list = this.Q;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((C1EWO) it.next()).onPageScrollStateChanged(i, i2);
            }
        }
    }

    public final boolean LJJIIJ(int i, boolean z) {
        AbstractC767230TwU abstractC767230TwU = this.g;
        int iHashCode = 0;
        if (abstractC767230TwU == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("windowOffsetByLivePos: offset[");
        sb.append(this.b);
        sb.append("]offset2[");
        sb.append(i - abstractC767230TwU.e);
        sb.append("] surface[");
        AbstractC767230TwU abstractC767230TwU2 = this.g;
        if (abstractC767230TwU2 != null) {
            iHashCode = abstractC767230TwU2.hashCode();
        }
        sb.append(iHashCode);
        sb.append(']');
        StringBuilderCache.release(sb);
        return LJJII(i - abstractC767230TwU.e, z);
    }

    public InfiniWindowsDealerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 600;
        C1EWR c1ewr = new Interpolator() { // from class: X.1EWR
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        this.d = new ArrayList();
        this.f13231m = new Scroller(getContext(), c1ewr);
        this.q = -2147483647;
        this.r = UserPublishActiveness.INVALID_VALUE;
        this.F = -1;
        this.G = -1;
        this.f13230O = true;
        this.R = -1;
        this.T = new C1EWN(this);
        this.U = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.A = viewConfiguration.getScaledPagingTouchSlop();
        this.I = (int) (400 * f);
        this.f13229J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.M = new EdgeEffect(context2);
        this.N = new EdgeEffect(context2);
        this.K = (int) (25 * f);
        this.L = (int) (2 * f);
        this.y = (int) (16 * f);
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLQ
            public final Rect a = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat originalInsets) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(originalInsets, "originalInsets");
                WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = ViewCompat.onApplyWindowInsets(v, originalInsets);
                Intrinsics.checkNotNullExpressionValue(windowInsetsCompatOnApplyWindowInsets, "onApplyWindowInsets(...)");
                if (windowInsetsCompatOnApplyWindowInsets.isConsumed()) {
                    return windowInsetsCompatOnApplyWindowInsets;
                }
                Rect rect = this.a;
                rect.left = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetLeft();
                rect.top = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetTop();
                rect.right = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetRight();
                rect.bottom = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetBottom();
                int childCount = this.b.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.b, i), windowInsetsCompatOnApplyWindowInsets);
                    Intrinsics.checkNotNullExpressionValue(windowInsetsCompatDispatchApplyWindowInsets, "dispatchApplyWindowInsets(...)");
                    rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                WindowInsetsCompat windowInsetsCompatReplaceSystemWindowInsets = windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
                Intrinsics.checkNotNullExpressionValue(windowInsetsCompatReplaceSystemWindowInsets, "replaceSystemWindowInsets(...)");
                return windowInsetsCompatReplaceSystemWindowInsets;
            }
        });
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        this.z = Math.min(getMeasuredWidth() / 10, this.y);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int iWidth = (measuredWidth - LJI().width()) / 2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            LJJIII(iWidth, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
        int childCount2 = getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
        }
        View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.s = true;
        LJIJ();
        this.s = false;
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [X.0TwK] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0TnY, X.0Tnn] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0TnY, X.0Tnn] */
    public static final void LJIIIIZZ(InfiniWindowsDealerView infiniWindowsDealerView, Ref.BooleanRef booleanRef) {
        View viewInflate;
        SurfaceHolder holder;
        SurfaceView surfaceView;
        C1EWQ c1ewq = infiniWindowsDealerView.j;
        Intrinsics.checkNotNull(c1ewq);
        final InfiniWindow infiniWindowLIZIZ = c1ewq.LIZIZ();
        infiniWindowLIZIZ.getClass();
        if (C706840RhH.LIZ(infiniWindowLIZIZ.LJIIZILJ(), infiniWindowLIZIZ.LJIILL())) {
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "reuse surfaceView init");
            viewInflate = View.inflate(infiniWindowsDealerView.getContext(), R.layout.__res_0x7f0d1fc9, null);
            InterfaceC704170Rcy interfaceC704170RcyLJIIZILJ = infiniWindowLIZIZ.LJIIZILJ();
            if (interfaceC704170RcyLJIIZILJ != null && (surfaceView = interfaceC704170RcyLJIIZILJ.getSurfaceView()) != null) {
                infiniWindowLIZIZ.p = surfaceView;
                final ?? r2 = new AbstractC761690TnY() { // from class: X.0Tnn
                };
                ProgressPerformanceMonitor progressPerformanceMonitorLJIILLIIL = infiniWindowLIZIZ.LJIILLIIL();
                if (progressPerformanceMonitorLJIILLIIL != null) {
                    C761740Tnd.LIZJ(progressPerformanceMonitorLJIILLIIL, r2);
                }
                ProgressPerformanceMonitor progressPerformanceMonitorLJIILLIIL2 = infiniWindowLIZIZ.LJIILLIIL();
                if (progressPerformanceMonitorLJIILLIIL2 != null) {
                    C761740Tnd.LIZ(progressPerformanceMonitorLJIILLIIL2, C761780Tnh.LIZLLL);
                }
                infiniWindowLIZIZ.A = new InterfaceC2276321DwZ() { // from class: X.0TwK
                    @Override // X.InterfaceC2276321DwZ
                    public final void LIZIZ() {
                        infiniWindowLIZIZ.LJJIFFI();
                    }

                    @Override // X.InterfaceC2276321DwZ
                    public final void LIZJ(Surface surface) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        infiniWindowLIZIZ.LJJI(r2);
                    }

                    @Override // X.InterfaceC2276321DwZ
                    public final void LIZ(Surface surface, int i, int i2) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        infiniWindowLIZIZ.LJJ(i, i2);
                    }
                };
                InterfaceC704170Rcy interfaceC704170RcyLJIIZILJ2 = infiniWindowLIZIZ.LJIIZILJ();
                if (interfaceC704170RcyLJIIZILJ2 != null) {
                    interfaceC704170RcyLJIIZILJ2.Fx0(infiniWindowLIZIZ.A);
                }
                Intrinsics.checkNotNull(viewInflate);
            } else {
                Intrinsics.checkNotNull(viewInflate);
            }
            infiniWindowLIZIZ.s = (InfiniWindowNativeFrameView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryn);
        } else {
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "surfaceView init");
            viewInflate = View.inflate(infiniWindowsDealerView.getContext(), R.layout.__res_0x7f0d1fc9, null);
            infiniWindowLIZIZ.p = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zkf);
            final ?? r22 = new AbstractC761690TnY() { // from class: X.0Tnn
            };
            ProgressPerformanceMonitor progressPerformanceMonitorLJIILLIIL3 = infiniWindowLIZIZ.LJIILLIIL();
            if (progressPerformanceMonitorLJIILLIIL3 != null) {
                C761740Tnd.LIZJ(progressPerformanceMonitorLJIILLIIL3, r22);
            }
            ProgressPerformanceMonitor progressPerformanceMonitorLJIILLIIL4 = infiniWindowLIZIZ.LJIILLIIL();
            if (progressPerformanceMonitorLJIILLIIL4 != null) {
                C761740Tnd.LIZ(progressPerformanceMonitorLJIILLIIL4, C761780Tnh.LIZLLL);
            }
            SurfaceView surfaceView2 = infiniWindowLIZIZ.p;
            if (surfaceView2 != null && (holder = surfaceView2.getHolder()) != null) {
                SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.1EWK
                    public AsyncContext _async_context;

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceDestroyed(SurfaceHolder holder2) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        infiniWindowLIZIZ.LJJIFFI();
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceCreated(SurfaceHolder holder2) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            Intrinsics.checkNotNullParameter(holder2, "holder");
                            infiniWindowLIZIZ.LJJI(r22);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        infiniWindowLIZIZ.LJJ(i2, i3);
                    }
                };
                CallbackContextCarrier.captureAndSet(callback);
                holder.addCallback(callback);
            }
            Intrinsics.checkNotNull(viewInflate);
            InfiniWindowNativeFrameView infiniWindowNativeFrameView = (InfiniWindowNativeFrameView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryn);
            infiniWindowLIZIZ.s = infiniWindowNativeFrameView;
            if (infiniWindowNativeFrameView != null) {
                infiniWindowNativeFrameView.setVisibility(0);
            }
        }
        infiniWindowLIZIZ.q = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0fi_res_0x7f0aac42);
        infiniWindowLIZIZ.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0fd_res_0x7f0aac3d);
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = (InfiniSurfaceCompanionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zj__res_0x7f0aa6b7);
        infiniWindowLIZIZ.f13228t = infiniSurfaceCompanionView;
        if (infiniSurfaceCompanionView != null) {
            infiniSurfaceCompanionView.setPacks(infiniWindowLIZIZ.n);
        }
        SurfaceView surfaceView3 = infiniWindowLIZIZ.p;
        Intrinsics.checkNotNull(surfaceView3);
        infiniWindowLIZIZ.u = new C767180TwP(surfaceView3, infiniWindowLIZIZ.f13228t);
        Context context = infiniWindowsDealerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        infiniWindowLIZIZ.o = context;
        infiniWindowLIZIZ.a = viewInflate;
        infiniWindowLIZIZ.c = 1.0f;
        infiniWindowLIZIZ.g = infiniWindowsDealerView.b;
        infiniWindowsDealerView.addView(viewInflate, -1, -1);
        ((ArrayList) infiniWindowsDealerView.d).add(infiniWindowLIZIZ);
        booleanRef.element = true;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [T, X.0TwU] */
    public final boolean LJJII(int i, boolean z) {
        Object next;
        boolean z2;
        boolean z3;
        if (!z && this.b == i) {
            return false;
        }
        C1EWL c1ewl = this.k;
        if (c1ewl != null) {
            c1ewl.LIZIZ();
            this.b = i;
            if (this.c) {
                Iterator it = ((ArrayList) this.d).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((AbstractC767230TwU) next).h) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AbstractC767230TwU abstractC767230TwU = (AbstractC767230TwU) next;
                Iterator it2 = ((ArrayList) this.d).iterator();
                while (it2.hasNext()) {
                    ((AbstractC767230TwU) it2.next()).g = i;
                }
                Perform perform = Perform.UPDATE;
                final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(perform, perform, perform);
                List<? extends InterfaceC741680SwN> list = this.i;
                if (list != null && abstractC767230TwU != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.size() < 3) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        Iterator it3 = ((ArrayList) this.d).iterator();
                        while (it3.hasNext()) {
                            ?? r7 = (AbstractC767230TwU) it3.next();
                            int i2 = r7.e + r7.g;
                            int i3 = abstractC767230TwU.e + abstractC767230TwU.g;
                            if (i2 < i3) {
                                objectRef.element = r7;
                            }
                            if (i2 > i3) {
                                objectRef2.element = r7;
                            }
                        }
                        Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView$setWindowOffset$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                                boolean zBooleanValue = bool.booleanValue();
                                boolean zBooleanValue2 = bool2.booleanValue();
                                if (zBooleanValue && objectRef.element != null) {
                                    listMutableListOf.set(this.getMItems().indexOf(objectRef.element), InfiniWindowsDealerView.Perform.KEEP);
                                }
                                if (zBooleanValue2 && objectRef2.element != null) {
                                    listMutableListOf.set(this.getMItems().indexOf(objectRef2.element), InfiniWindowsDealerView.Perform.KEEP);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        List<? extends InterfaceC741680SwN> list2 = this.i;
                        if (list2 != null && list2.size() == 2) {
                            int i4 = (abstractC767230TwU.e + abstractC767230TwU.g) % 2;
                            if (i4 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                                if (i4 == 1) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        } else {
                            z2 = false;
                            z3 = false;
                        }
                        List<? extends InterfaceC741680SwN> list3 = this.i;
                        if (list3 != null && list3.size() == 1) {
                            z2 = true;
                            z3 = true;
                        }
                        function2.invoke(Boolean.valueOf(z3), Boolean.valueOf(z2));
                    }
                }
                LJIILLIIL((Perform) listMutableListOf.get(0), (Perform) listMutableListOf.get(1), (Perform) listMutableListOf.get(2));
                LJIIL((Perform) listMutableListOf.get(0), (Perform) listMutableListOf.get(1), (Perform) listMutableListOf.get(2));
            } else {
                requestLayout();
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow LIZ(int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LIZ(int, boolean):com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow");
    }

    public static final void LJIILIIL(InfiniWindowsDealerView infiniWindowsDealerView, AbstractC767230TwU abstractC767230TwU, Perform perform) {
        List<? extends InterfaceC741680SwN> list = infiniWindowsDealerView.i;
        if (list != null) {
            if (perform == Perform.UPDATE) {
                int i = abstractC767230TwU.e;
                int i2 = abstractC767230TwU.g;
                if (i + i2 >= 0) {
                    int size = (i + i2) % list.size();
                    InterfaceC741680SwN interfaceC741680SwN = list.get(size);
                    abstractC767230TwU.k = interfaceC741680SwN;
                    if (!Intrinsics.areEqual(abstractC767230TwU.j, interfaceC741680SwN)) {
                        abstractC767230TwU.j = abstractC767230TwU.k;
                    }
                    abstractC767230TwU.LJFF(size);
                    return;
                }
            }
            if (perform == Perform.KEEP) {
                return;
            }
            abstractC767230TwU.j = null;
            abstractC767230TwU.k = null;
            abstractC767230TwU.LJFF(-1);
        }
    }

    public static final void LJIIZILJ(InfiniWindowsDealerView infiniWindowsDealerView, AbstractC767230TwU abstractC767230TwU, Perform perform) {
        List<? extends InterfaceC741680SwN> list = infiniWindowsDealerView.i;
        if (list != null) {
            if (perform == Perform.UPDATE) {
                int i = abstractC767230TwU.f;
                int i2 = abstractC767230TwU.g;
                if (i + i2 >= 0) {
                    int size = (i + i2) % list.size();
                    abstractC767230TwU.j = list.get(size);
                    abstractC767230TwU.LJII(size);
                    return;
                }
            }
            if (perform == Perform.KEEP) {
                return;
            }
            abstractC767230TwU.j = null;
            abstractC767230TwU.LJII(-1);
        }
    }

    public final void LJIIL(Perform perform, Perform perform2, Perform perform3) {
        LJIILIIL(this, (AbstractC767230TwU) ((ArrayList) this.d).get(0), perform);
        LJIILIIL(this, (AbstractC767230TwU) ((ArrayList) this.d).get(1), perform2);
        LJIILIIL(this, (AbstractC767230TwU) ((ArrayList) this.d).get(2), perform3);
    }

    public final void LJIILLIIL(Perform perform, Perform perform2, Perform perform3) {
        LJIIZILJ(this, (AbstractC767230TwU) ((ArrayList) this.d).get(0), perform);
        LJIIZILJ(this, (AbstractC767230TwU) ((ArrayList) this.d).get(1), perform2);
        LJIIZILJ(this, (AbstractC767230TwU) ((ArrayList) this.d).get(2), perform3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkLayoutParams(params)) {
            params = new C1EWM();
        }
        Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LayoutParams");
        C1EWM c1ewm = (C1EWM) params;
        if (this.s) {
            c1ewm.LIZ = true;
            addViewInLayout(child, i, params);
        } else {
            super.addView(child, i, params);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        Intrinsics.checkNotNull(arrayList);
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    InfiniWindow infiniWindowLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (infiniWindowLJII != null && infiniWindowLJII.e == this.l) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addFocusables(arrayList, i, i2);
                    }
                }
            }
            if (descendantFocusability == 262144 && size != arrayList.size()) {
                return;
            }
        }
        if (!isFocusable()) {
            return;
        }
        if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    public final void LJIILL(boolean z, boolean z2, boolean z3) {
        AbstractC767230TwU abstractC767230TwU = (AbstractC767230TwU) ((ArrayList) this.d).get(0);
        if (!z && abstractC767230TwU.i) {
            abstractC767230TwU.i = false;
            abstractC767230TwU.LJIIIIZZ();
        }
        AbstractC767230TwU abstractC767230TwU2 = (AbstractC767230TwU) ((ArrayList) this.d).get(1);
        if (!z2 && abstractC767230TwU2.i) {
            abstractC767230TwU2.i = false;
            abstractC767230TwU2.LJIIIIZZ();
        }
        AbstractC767230TwU abstractC767230TwU3 = (AbstractC767230TwU) ((ArrayList) this.d).get(2);
        if (!z3 && abstractC767230TwU3.i) {
            abstractC767230TwU3.i = false;
            abstractC767230TwU3.LJIIIIZZ();
        }
        AbstractC767230TwU abstractC767230TwU4 = (AbstractC767230TwU) ((ArrayList) this.d).get(0);
        if (z && !abstractC767230TwU4.i) {
            abstractC767230TwU4.i = true;
            abstractC767230TwU4.LJI();
        }
        AbstractC767230TwU abstractC767230TwU5 = (AbstractC767230TwU) ((ArrayList) this.d).get(1);
        if (z2 && !abstractC767230TwU5.i) {
            abstractC767230TwU5.i = true;
            abstractC767230TwU5.LJI();
        }
        AbstractC767230TwU abstractC767230TwU6 = (AbstractC767230TwU) ((ArrayList) this.d).get(2);
        if (z3 && !abstractC767230TwU6.i) {
            abstractC767230TwU6.i = true;
            abstractC767230TwU6.LJI();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.o;
            LJIJJ(i, i3, i5, i5);
        }
    }

    public static boolean LJJI(InfiniWindow infiniWindow, String str, int i, boolean z) {
        if (!z) {
            if (infiniWindow.e == i) {
                return false;
            }
            infiniWindow.e = i;
            return true;
        }
        infiniWindow.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        infiniWindow.d = str;
        if (infiniWindow.f == i) {
            return false;
        }
        infiniWindow.f = i;
        return true;
    }

    public static final void LIZIZ(InfiniWindowsDealerView infiniWindowsDealerView, InfiniWindow infiniWindow, boolean z, Function2 function2) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        List<? extends InterfaceC741680SwN> list = infiniWindowsDealerView.i;
        boolean z4 = true;
        if (list != null && list.size() == 2) {
            if (z) {
                i = infiniWindow.f;
                i2 = infiniWindow.g;
            } else {
                i = infiniWindow.e;
                i2 = infiniWindow.g;
            }
            int i3 = (i + i2) % 2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
                if (i3 == 1) {
                    z3 = true;
                }
            }
            z3 = false;
        } else {
            z2 = false;
            z3 = false;
        }
        List<? extends InterfaceC741680SwN> list2 = infiniWindowsDealerView.i;
        if (list2 != null && list2.size() == 1) {
            z3 = true;
        } else {
            z4 = z2;
        }
        function2.invoke(Boolean.valueOf(z4), Boolean.valueOf(z3));
    }

    public final void LJJ(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (this.l != i) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f13230O) {
            this.l = i;
            LJFF(z3, z2);
            requestLayout();
        } else {
            LJIJI(i);
            LJIL(i, z, i2, Boolean.valueOf(z3), z2);
        }
    }

    public final void LJIJJ(int i, int i2, int i3, int i4) {
        int iMin;
        if (i2 > 0 && !((ArrayList) this.d).isEmpty()) {
            if (!this.f13231m.isFinished()) {
                this.f13231m.setFinalX(this.l * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            return;
        }
        int i5 = this.l;
        int size = ((ArrayList) this.d).size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                AbstractC767230TwU abstractC767230TwU = (AbstractC767230TwU) ((ArrayList) this.d).get(i6);
                if (abstractC767230TwU.e == i5) {
                    iMin = Math.min(abstractC767230TwU.e, this.r);
                    break;
                }
                i6++;
            } else {
                iMin = 0;
                break;
            }
        }
        int paddingLeft = iMin * ((i - getPaddingLeft()) - getPaddingRight());
        if (paddingLeft == getScrollX()) {
            return;
        }
        LJ(false);
        scrollTo(paddingLeft, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    public static boolean LIZLLL(View v, boolean z, int i, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof ViewGroup) {
            int scrollX = v.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(v);
            ViewGroup viewGroup = (ViewGroup) v;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i5 = i2 + scrollX;
                if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && v.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        getScrollX();
        int i6 = (i5 - paddingLeft) - paddingRight;
        int i7 = ((i4 - i2) - paddingTop) - paddingBottom;
        for (int i8 = 0; i8 < childCount; i8++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LayoutParams");
                C1EWM c1ewm = (C1EWM) layoutParams;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                InfiniWindow infiniWindowLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (infiniWindowLJII != null) {
                    int i9 = infiniWindowLJII.e * i6;
                    if (c1ewm.LIZ) {
                        c1ewm.LIZ = false;
                        LJJIII((i5 - LJI().width()) / 2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i9, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i9, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                }
            }
        }
        if (this.f13230O) {
            LJIL(this.l, false, 0, null, false);
        }
        this.f13230O = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(final int r14, boolean r15, int r16, java.lang.Boolean r17, final boolean r18) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LJIL(int, boolean, int, java.lang.Boolean, boolean):void");
    }

    public static final void LIZJ(boolean z, InfiniWindowsDealerView infiniWindowsDealerView, InfiniWindow infiniWindow, Perform perform, Perform perform2, Perform perform3, boolean z2, boolean z3, boolean z4) {
        if (!z) {
            infiniWindowsDealerView.h = infiniWindow;
            if (infiniWindowsDealerView.g == null) {
                infiniWindowsDealerView.g = infiniWindow;
                infiniWindowsDealerView.LJIILLIIL(perform, perform2, perform3);
                infiniWindowsDealerView.LJIILL(z2, z3, z4);
            }
            infiniWindowsDealerView.LJIIL(perform, perform2, perform3);
            AbstractC767230TwU abstractC767230TwU = (AbstractC767230TwU) ((ArrayList) infiniWindowsDealerView.d).get(0);
            if (!z2 && abstractC767230TwU.h) {
                abstractC767230TwU.h = false;
                abstractC767230TwU.LJIIIZ();
            }
            AbstractC767230TwU abstractC767230TwU2 = (AbstractC767230TwU) ((ArrayList) infiniWindowsDealerView.d).get(1);
            if (!z3 && abstractC767230TwU2.h) {
                abstractC767230TwU2.h = false;
                abstractC767230TwU2.LJIIIZ();
            }
            AbstractC767230TwU abstractC767230TwU3 = (AbstractC767230TwU) ((ArrayList) infiniWindowsDealerView.d).get(2);
            if (!z4 && abstractC767230TwU3.h) {
                abstractC767230TwU3.h = false;
                abstractC767230TwU3.LJIIIZ();
            }
            AbstractC767230TwU abstractC767230TwU4 = (AbstractC767230TwU) ((ArrayList) infiniWindowsDealerView.d).get(0);
            if (z2 && !abstractC767230TwU4.h) {
                abstractC767230TwU4.h = true;
                abstractC767230TwU4.LJ();
            }
            AbstractC767230TwU abstractC767230TwU5 = (AbstractC767230TwU) ((ArrayList) infiniWindowsDealerView.d).get(1);
            if (z3 && !abstractC767230TwU5.h) {
                abstractC767230TwU5.h = true;
                abstractC767230TwU5.LJ();
            }
            AbstractC767230TwU abstractC767230TwU6 = (AbstractC767230TwU) ((ArrayList) infiniWindowsDealerView.d).get(2);
            if (z4 && !abstractC767230TwU6.h) {
                abstractC767230TwU6.h = true;
                abstractC767230TwU6.LJ();
                return;
            }
            return;
        }
        infiniWindowsDealerView.g = infiniWindow;
        infiniWindowsDealerView.LJIILLIIL(perform, perform2, perform3);
        infiniWindowsDealerView.LJIILL(z2, z3, z4);
    }
}
