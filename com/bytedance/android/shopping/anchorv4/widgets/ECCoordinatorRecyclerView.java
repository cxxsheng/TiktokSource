package com.bytedance.android.shopping.anchorv4.widgets;

import X.AbstractC331090Crg;
import X.C337470D4s;
import X.InterfaceC347510Dd4;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECCoordinatorRecyclerView extends AbstractC331090Crg {

    /* renamed from: t, reason: collision with root package name */
    public static final boolean f7076t = ECSettingKeys.getEC_PDP_FIX_GUL_SCROLL();
    public static final boolean u = ECSettingKeys.getEC_PDP_FIX_GUL_FLING();
    public final Lazy c;
    public boolean d;
    public boolean e;
    public View f;
    public RecyclerView g;
    public final List<InterfaceC347510Dd4> h;
    public final int i;
    public final Scroller j;
    public final VelocityTracker k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f7077m;
    public int n;
    public boolean o;
    public float p;
    public float q;
    public final Lazy r;
    public final Lazy s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECCoordinatorRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC331090Crg
    public final boolean LJIJJLI() {
        return this.d;
    }

    public final RecyclerView getSecondaryScrollView() {
        return this.g;
    }

    public final View getSecondaryViewContainer() {
        return this.f;
    }

    private final Method getMethodDispatchOnScrollStateChanged() {
        return (Method) this.s.getValue();
    }

    private final Method getMethodSetScrollState() {
        return (Method) this.r.getValue();
    }

    private final int getWindowHeight() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void LJJIIZ() {
        this.j.forceFinished(true);
        this.o = false;
        if (u) {
            LJJIIJZLJL(this, 0);
            LJJIIJZLJL(this.g, 0);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (!this.e) {
            super.computeScroll();
        }
        if (this.j.computeScrollOffset()) {
            int currY = this.j.getCurrY() - this.n;
            this.o = true;
            try {
                LJJII(currY);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.ecc2", "com8scr1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            this.n = this.j.getCurrY();
            invalidate();
            return;
        }
        if (this.o) {
            LJJIIJZLJL(this, 0);
            LJJIIJZLJL(this.g, 0);
            this.o = false;
        }
    }

    public final void setSecondaryViewContainer(View view) {
        this.f = view;
    }

    public final void setSecondaryScrollView(RecyclerView recyclerView) {
        if (f7076t && recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        this.g = recyclerView;
    }

    public final boolean LJJIFFI(View view) {
        if (view == null) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.bottom - rect.top != view.getHeight() || !view.isShown()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIJ(View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        if (iArr[1] >= getWindowHeight()) {
            return false;
        }
        return true;
    }

    public final boolean LJJI(MotionEvent motionEvent) {
        if (f7076t) {
            if (!LJJIFFI(this) || (motionEvent.getY() > this.f7077m && !canScrollVertically(-1))) {
                return true;
            }
            return false;
        }
        if ((!LJJIFFI(this) || (this.f7077m - motionEvent.getY() < 0.0f && LJJIII(this))) && !LJJIFFI(this.g)) {
            return true;
        }
        return false;
    }

    public final boolean LJJIII(View view) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null) {
            return false;
        }
        int top = view.getTop();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        if ((top - i) - getPaddingTop() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC331090Crg
    public final boolean LJJ(MotionEvent motionEvent) {
        int i;
        if (motionEvent != null && this.e) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 2) {
                    if (action != 5) {
                        return super.LJJ(motionEvent);
                    }
                } else {
                    this.f7077m = motionEvent.getY();
                    int i2 = this.l;
                    if (i2 == 2) {
                        return true;
                    }
                    if (i2 == 1) {
                        return false;
                    }
                    if (i2 == 0 && Math.abs(this.q - motionEvent.getY()) > this.i) {
                        View viewLIZ = C337470D4s.LIZ(motionEvent.getRawX(), motionEvent.getRawY(), this);
                        if (Math.abs(this.q - motionEvent.getY()) * 1.2f <= Math.abs(this.p - motionEvent.getX()) && Intrinsics.areEqual(viewLIZ, this)) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        this.l = i;
                    }
                    if (this.l != 2) {
                        return false;
                    }
                    return true;
                }
            }
            this.p = motionEvent.getX();
            this.q = motionEvent.getY();
            this.f7077m = motionEvent.getY();
            this.l = 0;
            return false;
        }
        return super.LJJ(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (f7076t) {
            if (motionEvent == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            boolean z = this.e;
            if (motionEvent.getAction() == 0) {
                this.e = false;
            } else if (motionEvent.getAction() == 2) {
                this.e = !LJJI(motionEvent);
            }
            if (z && !this.e) {
                onInterceptTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 5) {
                this.p = motionEvent.getX();
                this.q = motionEvent.getY();
                this.f7077m = motionEvent.getY();
                this.l = 0;
                if (this.o) {
                    LJJIIZ();
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent != null && !LJJI(motionEvent)) {
            this.e = true;
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 5) {
                this.f7077m = motionEvent.getY();
                if (this.o) {
                    LJJIIZ();
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void LJJII(int i) {
        int i2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        if (i == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchScrollY, dy = ");
        sb.append(i);
        sb.append(", flagFling = ");
        sb.append(this.o);
        StringBuilderCache.release(sb);
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            ((InterfaceC347510Dd4) it.next()).LIZ();
        }
        if (this.o) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        if (i > 0) {
            if (LJJIII(this) && canScrollVertically(i)) {
                scrollBy(0, i);
                LJJIIJZLJL(this, i2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dispatchScrollY, dispatch to primaryScrollView, dy = ");
                sb2.append(i);
                StringBuilderCache.release(sb2);
                return;
            }
            if (LJJIII(this.f) && (recyclerView5 = this.g) != null && recyclerView5.canScrollVertically(i)) {
                RecyclerView recyclerView6 = this.g;
                if (recyclerView6 != null) {
                    if (recyclerView6.getHeight() < 10) {
                        return;
                    }
                    recyclerView6.scrollBy(0, i);
                    LJJIIJZLJL(recyclerView6, i2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("dispatchScrollY, dispatch to secondaryScrollView, dy = ");
                sb3.append(i);
                StringBuilderCache.release(sb3);
                return;
            }
            if (canScrollVertically(i)) {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                scrollBy(0, i);
                int i3 = i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i3 > 0 && (recyclerView4 = this.g) != null && recyclerView4.canScrollVertically(i3)) {
                    scrollBy(0, i3);
                }
                LJJIIJZLJL(this, i2);
                LJJIIJZLJL(this.g, i2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("dispatchScrollY, dispatch to self, dy = ");
                sb4.append(i);
                sb4.append(", remain = ");
                sb4.append(i3);
                sb4.append(", scrollY = ");
                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                StringBuilderCache.release(sb4);
                return;
            }
            if (u) {
                LJJIIZ();
            } else {
                scrollBy(0, i);
                LJJIIJZLJL(this, i2);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("dispatchScrollY, no target, scrollY = ");
            sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            sb5.append(", maxScrollY = ");
            sb5.append(0);
            sb5.append(", dy = ");
            sb5.append(i);
            StringBuilderCache.release(sb5);
            return;
        }
        if (LJJIII(this.f) && (recyclerView3 = this.g) != null && recyclerView3.canScrollVertically(i)) {
            RecyclerView recyclerView7 = this.g;
            if (recyclerView7 != null) {
                recyclerView7.scrollBy(0, i);
                LJJIIJZLJL(recyclerView7, i2);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("dispatchScrollY, dispatch to secondaryScrollView, dy = ");
            sb6.append(i);
            sb6.append(", state = ");
            sb6.append(i2);
            StringBuilderCache.release(sb6);
            return;
        }
        if (LJJIII(this) && canScrollVertically(i)) {
            scrollBy(0, i);
            LJJIIJZLJL(this, i2);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("dispatchScrollY, dispatch to primaryScrollView, dy = ");
            sb7.append(i);
            sb7.append(", state = ");
            sb7.append(i2);
            StringBuilderCache.release(sb7);
            return;
        }
        if (canScrollVertically(i)) {
            int i4 = -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            scrollBy(0, i);
            int i5 = i4 + i;
            if (i5 < 0 && (recyclerView = this.g) != null && recyclerView.canScrollVertically(i5) && (recyclerView2 = this.g) != null) {
                recyclerView2.scrollBy(0, i5);
            }
            LJJIIJZLJL(this, i2);
            LJJIIJZLJL(this.g, i2);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("dispatchScrollY, dispatch to self, dy = ");
            sb8.append(i);
            sb8.append(", remain = ");
            sb8.append(i5);
            sb8.append(", scrollY = ");
            sb8.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            StringBuilderCache.release(sb8);
            return;
        }
        if (u) {
            LJJIIZ();
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("dispatchScrollY, no target, scrollY = ");
        sb9.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        sb9.append(", maxScrollY = ");
        sb9.append(0);
        sb9.append(", dy = ");
        sb9.append(i);
        StringBuilderCache.release(sb9);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    @Override // X.AbstractC331090Crg, androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJJIIJZLJL(RecyclerView recyclerView, int i) {
        Object objCreateFailure;
        if (recyclerView == null) {
            return;
        }
        try {
            Method methodSetScrollState = getMethodSetScrollState();
            if (methodSetScrollState != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodSetScrollState, recyclerView, new Object[]{Integer.valueOf(i)});
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setScrollState, target = ");
            sb.append(recyclerView);
            sb.append(", state = ");
            sb.append(i);
            StringBuilderCache.release(sb);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.wid.ecc2", "sescr1sta1t", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere("reflect invoke setScrollState failed");
            if (ECAppInfoService.INSTANCE.isLocalTest()) {
                throw thM1869exceptionOrNullimpl;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCoordinatorRecyclerView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 124));
        setEdgeEffectFactory(new RecyclerView.EdgeEffectFactory() { // from class: X.0BPF
            @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
            public final EdgeEffect createEdgeEffect(RecyclerView view, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                EdgeEffect edgeEffect = new EdgeEffect(context);
                edgeEffect.setColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f060183));
                return edgeEffect;
            }
        });
        addOnScrollListener(new ASListenerS3S0100000_7(this, 14));
        this.h = new ArrayList();
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
        this.j = new Scroller(context);
        this.k = VelocityTracker.obtain();
        this.r = LazyKt__LazyJVMKt.lazy((ECCoordinatorRecyclerView$methodSetScrollState$2) new Function0<Method>() { // from class: com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView$methodSetScrollState$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() throws Throwable {
                Object obj;
                try {
                    Method declaredMethod = RecyclerView.class.getDeclaredMethod("setScrollState", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    Result.m1866constructorimpl(declaredMethod);
                    obj = declaredMethod;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.wid.ECCoordinatorRecyclerView$methodSetScrollState$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere("reflect setScrollState method failed");
                    if (ECAppInfoService.INSTANCE.isLocalTest()) {
                        throw thM1869exceptionOrNullimpl;
                    }
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                return (Method) obj2;
            }
        });
        this.s = LazyKt__LazyJVMKt.lazy((ECCoordinatorRecyclerView$methodDispatchOnScrollStateChanged$2) new Function0<Method>() { // from class: com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView$methodDispatchOnScrollStateChanged$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() throws Throwable {
                Object obj;
                try {
                    Method declaredMethod = RecyclerView.class.getDeclaredMethod("dispatchOnScrollStateChanged", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    Result.m1866constructorimpl(declaredMethod);
                    obj = declaredMethod;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.wid.ECCoordinatorRecyclerView$methodDispatchOnScrollStateChanged$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere("reflect dispatchOnScrollStateChanged method failed");
                    if (ECAppInfoService.INSTANCE.isLocalTest()) {
                        throw thM1869exceptionOrNullimpl;
                    }
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                return (Method) obj2;
            }
        });
    }

    public /* synthetic */ ECCoordinatorRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
