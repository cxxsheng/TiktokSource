package com.bytedance.dux.banner;

import X.C09LI;
import X.C0XNL;
import X.C192412109f;
import X.C192413109g;
import X.C1EDI;
import X.C21014084z;
import X.C941790aVS;
import X.C941890aVc;
import X.C941940aVh;
import X.C960320azL;
import X.C960330azM;
import X.InterfaceC2203841B7b;
import X.InterfaceC2221808gP;
import X.InterfaceC941710aVK;
import X.RunnableC2203861B7d;
import Y.AUListenerS218S0200000_20;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class DuxBanner extends RadiusLayout implements InterfaceC941710aVK {
    public int A;
    public BannerStyle B;
    public boolean C;
    public final float D;
    public int E;
    public boolean F;
    public Observer<BreakPointUpdate> G;
    public float H;
    public long h;
    public final Lazy i;
    public InterfaceC2203841B7b j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public Interpolator f7496m;
    public boolean n;
    public InterfaceC2221808gP o;
    public final Lazy p;
    public final RunnableC2203861B7d q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7497t;
    public final MutableLiveData<Integer> u;
    public final MutableLiveData<Boolean> v;
    public final Lazy w;
    public MarginPageTransformer x;
    public ViewPager2.OnPageChangeCallback y;
    public C941940aVh z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC941710aVK
    public long getAutoSwitchIntervalMs() {
        return this.h;
    }

    public final long getCustomSwitchDuration() {
        return this.l;
    }

    public final Interpolator getCustomSwitchInterceptor() {
        return this.f7496m;
    }

    public final long getDelayAfterUserTouch() {
        return this.h;
    }

    @Override // X.InterfaceC941710aVK
    public LiveData<Boolean> getHavingFocus() {
        return this.v;
    }

    public final long getLastUserTouchTime() {
        return this.k;
    }

    public final float getProportion() {
        return this.H;
    }

    @Override // X.InterfaceC941710aVK
    public LiveData<Integer> getSelectedPosition() {
        return this.u;
    }

    public final int getStartPosition() {
        return this.A;
    }

    public final InterfaceC2203841B7b getTriptychGirdHelper() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // X.InterfaceC941710aVK
    public final void LIZ() {
        this.s = true;
        LJIIJ();
    }

    public final void LJ() {
        this.f7497t = true;
        LJIIJ();
    }

    public final boolean LJIIJJI() {
        return getAdapter().h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJIIJ();
    }

    private final CompositePageTransformer getCompositePageTransformer() {
        return (CompositePageTransformer) this.w.getValue();
    }

    public final void LIZJ() {
        Handler handler = getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.q);
        }
        this.f7497t = false;
    }

    public final C941890aVc getAdapter() {
        return (C941890aVc) this.p.getValue();
    }

    public final int getCurrentItem() {
        return getViewPager2().getCurrentItem();
    }

    public final int getItemCount() {
        return getAdapter().getItemCount();
    }

    public final int getRealCount() {
        return getAdapter().g.size();
    }

    public final ViewPager2 getViewPager2() {
        return (ViewPager2) this.i.getValue();
    }

    public final void LJIIL() {
        RecyclerView recyclerView;
        View view = ViewGroupKt.get(getViewPager2(), 0);
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            recyclerView.scrollToPosition(getViewPager2().getCurrentItem());
        }
    }

    public final int getCurrentRealPos() {
        boolean zLJIIJJI = LJIIJJI();
        int currentItem = getCurrentItem();
        int realCount = getRealCount();
        if (zLJIIJJI) {
            if (realCount <= 0) {
                realCount = 1;
            }
            return currentItem % realCount;
        }
        return currentItem;
    }

    public final void LJIILJJIL() {
        if (this.l > 0) {
            final ViewPager2 viewPager2 = getViewPager2();
            int currentItem = getViewPager2().getCurrentItem() + 1;
            long j = this.l;
            TimeInterpolator accelerateDecelerateInterpolator = this.f7496m;
            if (accelerateDecelerateInterpolator == null) {
                accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, viewPager2.getWidth() * (currentItem - viewPager2.getCurrentItem()));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0200000_20(viewPager2, new Ref.IntRef(), 17));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0mOS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    viewPager2.endFakeDrag();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    viewPager2.beginFakeDrag();
                }
            });
            valueAnimatorOfInt.setInterpolator(accelerateDecelerateInterpolator);
            valueAnimatorOfInt.setDuration(j);
            valueAnimatorOfInt.start();
            return;
        }
        getViewPager2().setCurrentItem(getViewPager2().getCurrentItem() + 1, true);
    }

    public final void release() {
        Handler handler = getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.q);
        }
        Iterator<Map.Entry<BannerViewHolder, Unit>> it = getAdapter().f.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().onDetach();
        }
        C941940aVh c941940aVh = this.z;
        if (c941940aVh != null) {
            getViewPager2().unregisterOnPageChangeCallback(c941940aVh);
        }
        getViewPager2().setAdapter(null);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.G;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.G = null;
    }

    public final void LJIIJ() {
        if (this.f7497t && this.h > 0) {
            if (this.r) {
                C1EDI.LIZ("检查换页：正在拖动，不换页");
                return;
            }
            if (!this.F) {
                C1EDI.LIZ("剥离window，不换页");
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeAfterLastTouch=");
            sb.append(jUptimeMillis);
            sb.append(", delayAfterUserTouch=");
            sb.append(this.h);
            sb.append(", pageInvalid=");
            sb.append(this.s);
            C1EDI.LIZ(StringBuilderCache.release(sb));
            if (jUptimeMillis < this.h) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("检查换页: 刚松手");
                sb2.append(jUptimeMillis);
                sb2.append(" ms，delay换页");
                C1EDI.LIZ(StringBuilderCache.release(sb2));
                Handler handler = getHandler();
                if (handler != null) {
                    handler.postDelayed(this.q, this.h - jUptimeMillis);
                    return;
                }
                return;
            }
            if (this.s) {
                LJIILJJIL();
                return;
            } else {
                C1EDI.LIZ("检查换页：不是业务触发的，不换页");
                return;
            }
        }
        C1EDI.LIZ("检查换页：开关 false，不换页");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0aVh, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback] */
    public final void initViewPager2() {
        LifecycleOwner lifecycleOwner;
        addView(getViewPager2(), new FrameLayout.LayoutParams(-1, -1));
        getViewPager2().setAdapter(getAdapter());
        getViewPager2().setPageTransformer(getCompositePageTransformer());
        ?? r1 = new ViewPager2.OnPageChangeCallback() { // from class: X.0aVh
            public int a = -1;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                int i2;
                boolean zLJIIJJI = this.b.LJIIJJI();
                int realCount = this.b.getRealCount();
                if (!zLJIIJJI) {
                    i2 = i;
                } else {
                    if (realCount <= 0) {
                        realCount = 1;
                    }
                    i2 = i % realCount;
                }
                this.a = i;
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.b.y;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageSelected(i2);
                }
                DuxBanner duxBanner = this.b;
                duxBanner.s = false;
                duxBanner.u.setValue(Integer.valueOf(i2));
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                if (i == 0 && this.a != -1) {
                    if (C941800aVT.LIZ[this.b.B.ordinal()] == 1) {
                        int i2 = this.a;
                        if (i2 == 0) {
                            DuxBanner duxBanner = this.b;
                            duxBanner.LJIILIIL(duxBanner.getStartPosition(), false);
                        } else if (i2 == 1) {
                            DuxBanner duxBanner2 = this.b;
                            duxBanner2.LJIILIIL(duxBanner2.getStartPosition() + 1, false);
                        } else if (i2 == this.b.getItemCount() - 1) {
                            DuxBanner duxBanner3 = this.b;
                            duxBanner3.LJIILIIL(duxBanner3.getStartPosition() - 1, false);
                        } else if (i2 == this.b.getItemCount() - 2) {
                            DuxBanner duxBanner4 = this.b;
                            duxBanner4.LJIILIIL(duxBanner4.getStartPosition(), false);
                        }
                    } else if (this.a != -1 && this.b.LJIIJJI()) {
                        int i3 = this.a;
                        if (i3 == 0) {
                            DuxBanner duxBanner5 = this.b;
                            duxBanner5.LJIILIIL(duxBanner5.getRealCount(), false);
                        } else if (i3 == this.b.getItemCount() - 1) {
                            this.b.LJIILIIL(1, false);
                        }
                    }
                }
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.b.y;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                boolean zLJIIJJI = this.b.LJIIJJI();
                int realCount = this.b.getRealCount();
                boolean z = true;
                if (zLJIIJJI) {
                    if (realCount <= 0) {
                        realCount = 1;
                    }
                    i %= realCount;
                }
                if (C941800aVT.LIZ[this.b.B.ordinal()] != 1 ? i != this.b.getCurrentItem() - 1 : i != ((this.b.getCurrentItem() - 2) + this.b.getRealCount()) % this.b.getRealCount()) {
                    z = false;
                }
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.b.y;
                if (onPageChangeCallback != null && z) {
                    onPageChangeCallback.onPageScrolled(i, f, i2);
                }
            }
        };
        getViewPager2().registerOnPageChangeCallback(r1);
        this.z = r1;
        if ((DuxConfig.LIZ && this.C) || DuxConfig.LIZIZ) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            LJIIIZ(new BreakPointUpdate(1, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null)), true);
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
                BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
                breakPointConfig.setOrientation(3);
                this.G = DuxWindowAdaptManager.LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.1B7c
                    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                    public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                        Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                        this.a.LJIIIZ(windowSizeWithPageSize, false);
                    }
                });
            }
        }
        ViewCompat.setAccessibilityDelegate(getViewPager2(), new AccessibilityDelegateCompat() { // from class: X.1CWL
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 4096) {
                    int size = this.a.getAdapter().g.size();
                    event.setItemCount(size);
                    if (size > 0) {
                        event.setFromIndex(this.a.getViewPager2().getCurrentItem() % size);
                        event.setToIndex(this.a.getViewPager2().getCurrentItem() % size);
                    }
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1B7a
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.F = false;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.k = SystemClock.uptimeMillis();
                this.a.F = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewAttachedToWindow lastUserTouchTime=");
                sb.append(this.a.getLastUserTouchTime());
                C1EDI.LIZ(StringBuilderCache.release(sb));
            }
        });
    }

    public final void setCustomSwitchDuration(long j) {
        this.l = j;
    }

    public final void setCustomSwitchInterceptor(Interpolator interpolator) {
        this.f7496m = interpolator;
    }

    public final void setDelayAfterUserTouch(long j) {
        this.h = j;
    }

    public final void setTriptychGirdHelper(InterfaceC2203841B7b interfaceC2203841B7b) {
        this.j = interfaceC2203841B7b;
    }

    public final void setUserInputEnabled(boolean z) {
        this.n = z;
    }

    public final void setBannerItemClickListener(InterfaceC2221808gP listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    public final void setBannerStyle(BannerStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.B = style;
    }

    public final void setOnPageChangeListener(ViewPager2.OnPageChangeCallback onPageChangeListener) {
        Intrinsics.checkNotNullParameter(onPageChangeListener, "onPageChangeListener");
        this.y = onPageChangeListener;
    }

    public final void setInfiniteSwitchEnabled(boolean z) {
        getAdapter().h = z;
        getAdapter().notifyDataSetChanged();
    }

    public final void setProportion(float f) {
        if (f < 0.0f) {
            this.H = 0.0f;
        } else {
            this.H = f;
            invalidate();
        }
    }

    @Override // X.InterfaceC941710aVK
    public final void LIZLLL(BannerViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2203841B7b interfaceC2203841B7b = this.j;
        if (interfaceC2203841B7b != null) {
            View view = viewHolder.itemView;
            if (view != null) {
                view.setClipToOutline(true);
            }
            View view2 = viewHolder.itemView;
            if (view2 != null) {
                interfaceC2203841B7b.LIZIZ(view2);
            }
        }
    }

    public final void registerViewHolder(IBannerViewHolderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        C941890aVc adapter = getAdapter();
        adapter.getClass();
        adapter.b.put(factory.getKey(), factory);
        ((ArrayList) adapter.c).add(factory);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.n) {
            return true;
        }
        int action = ev.getAction();
        if (action == 0) {
            this.r = true;
        } else if (action == 1 || action == 3) {
            this.r = false;
            this.k = SystemClock.uptimeMillis();
            LJIIJ();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.ban.dux25", "com_bytedance_dux_banner_DuxBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<? extends BannerData> dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        C941890aVc adapter = getAdapter();
        adapter.getClass();
        adapter.g = dataSet;
        adapter.notifyDataSetChanged();
        int realCount = 1;
        if (dataSet.size() == 1) {
            LIZJ();
            setInfiniteSwitchEnabled(false);
        }
        if (LJIIJJI()) {
            realCount = getRealCount() * 100;
        } else {
            if (C941790aVS.LIZ[this.B.ordinal()] != 1) {
                realCount = 0;
            }
        }
        this.A = realCount;
        LJIILIIL(realCount, false);
        getViewPager2().requestTransform();
    }

    public final void LJIILIIL(int i, boolean z) {
        if (getViewPager2().getScrollState() == 0) {
            try {
                getViewPager2().setCurrentItem(i, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.ban.dux25", "secuit", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.H > 0.0f) {
            boolean z = DuxConfig.LIZ;
            if (!DuxConfig.LIZ || !this.C) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.floor(r3 / this.H), 1073741824));
                return;
            }
        }
        super.onMeasure(i, i2);
    }

    public final void LJIIIZ(BreakPointUpdate breakPointUpdate, boolean z) {
        int iLJFF;
        int iLIZ;
        int padding;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        RecyclerView recyclerView;
        int left;
        View view;
        int i3 = breakPointUpdate.getPageSize().LIZJ;
        if (this.E != i3) {
            if (DuxConfig.LIZIZ) {
                View view2 = ViewGroupKt.get(getViewPager2(), 0);
                if ((view2 instanceof RecyclerView) && (recyclerView = (RecyclerView) view2) != null) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(getViewPager2().getCurrentItem());
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        left = view.getLeft();
                    } else {
                        left = 0;
                    }
                    recyclerView.scrollBy(left, 0);
                    return;
                }
                return;
            }
            this.E = i3;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            BannerStyle bannerStyle = this.B;
            int[] iArr = C941790aVS.LIZ;
            int i4 = iArr[bannerStyle.ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        C960330azM c960330azMLIZ = C192413109g.LIZ(breakPointUpdate.getHorizontalBreakPoint());
                        int i5 = breakPointUpdate.getPageSize().LIZJ - (breakPointUpdate.getHorizontalBreakPoint().LIZIZ.LIZJ * 2);
                        Pair pair = new Pair(Integer.valueOf(i5), Integer.valueOf(Math.min(c960330azMLIZ.LIZJ, (int) (i5 * c960330azMLIZ.LIZIZ))));
                        layoutParams.width = ((Number) pair.getFirst()).intValue();
                        layoutParams.height = ((Number) pair.getSecond()).intValue();
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        int i6 = DuxWindowAdaptManager.LJIIIZ().LIZIZ.LIZJ;
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                i = marginLayoutParams3.topMargin;
                            } else {
                                i = 0;
                            }
                            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
                            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                i2 = marginLayoutParams2.bottomMargin;
                            } else {
                                i2 = 0;
                            }
                            marginLayoutParams.setMargins(i6, i, i6, i2);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    layoutParams.width = i3;
                    C960320azL c960320azLLIZ = C192412109f.LIZ(breakPointUpdate.getHorizontalBreakPoint());
                    layoutParams.height = Math.min(c960320azLLIZ.LIZJ, (int) (breakPointUpdate.getPageSize().LIZJ * c960320azLLIZ.LIZIZ));
                    setRadius(0.0f);
                }
            } else {
                layoutParams.width = i3;
                InterfaceC2203841B7b interfaceC2203841B7b = this.j;
                if (interfaceC2203841B7b != null) {
                    Intrinsics.checkNotNull(interfaceC2203841B7b);
                    layoutParams.height = interfaceC2203841B7b.LIZLLL();
                } else {
                    BreakPointClass currentWindowSizeClass = breakPointUpdate.getHorizontalBreakPoint();
                    Intrinsics.checkNotNullParameter(currentWindowSizeClass, "currentWindowSizeClass");
                    int i7 = C09LI.LIZ(currentWindowSizeClass).LIZIZ;
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    layoutParams.height = (int) (((int) ((i7 * DuxWindowAdaptManager.LJFF(null)) + ((i7 - 1) * currentWindowSizeClass.LIZIZ.LIZIZ))) * this.D);
                }
                setRadius(0.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            if (!z) {
                InterfaceC2203841B7b interfaceC2203841B7b2 = this.j;
                if (interfaceC2203841B7b2 != null) {
                    interfaceC2203841B7b2.LIZJ();
                } else {
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.1B7e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIILJJIL();
                        }
                    }, 200L);
                }
            }
            int i8 = iArr[this.B.ordinal()];
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        C960330azM config = C192413109g.LIZ(breakPointUpdate.getHorizontalBreakPoint());
                        C941890aVc adapter = getAdapter();
                        adapter.getClass();
                        Intrinsics.checkNotNullParameter(config, "config");
                        adapter.d = config;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    C960320azL config2 = C192412109f.LIZ(breakPointUpdate.getHorizontalBreakPoint());
                    C941890aVc adapter2 = getAdapter();
                    adapter2.getClass();
                    Intrinsics.checkNotNullParameter(config2, "config");
                    adapter2.d = config2;
                }
            } else {
                C21014084z c21014084zLIZ = C09LI.LIZ(breakPointUpdate.getHorizontalBreakPoint());
                int i9 = c21014084zLIZ.LIZIZ;
                InterfaceC2203841B7b interfaceC2203841B7b3 = this.j;
                if (interfaceC2203841B7b3 != null) {
                    iLJFF = interfaceC2203841B7b3.LJ();
                } else {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    iLJFF = (int) ((i9 * DuxWindowAdaptManager.LJFF(null)) + ((i9 - 1) * breakPointUpdate.getHorizontalBreakPoint().LIZIZ.LIZIZ));
                }
                DuxWindowAdaptManager.INSTANCE.getClass();
                int i10 = DuxWindowAdaptManager.LJI(null).LIZJ;
                InterfaceC2203841B7b interfaceC2203841B7b4 = this.j;
                if (interfaceC2203841B7b4 != null) {
                    iLIZ = interfaceC2203841B7b4.LIZ();
                } else {
                    iLIZ = c21014084zLIZ.LIZJ;
                }
                InterfaceC2203841B7b interfaceC2203841B7b5 = this.j;
                if (interfaceC2203841B7b5 != null) {
                    padding = interfaceC2203841B7b5.getPadding();
                } else {
                    padding = (i10 - iLJFF) >> 1;
                }
                ViewPager2 viewPager2 = getViewPager2();
                View childAt = viewPager2.getChildAt(0);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView recyclerView2 = (RecyclerView) childAt;
                if (viewPager2.getOrientation() == 1) {
                    recyclerView2.setPadding(viewPager2.getPaddingLeft(), padding, viewPager2.getPaddingRight(), padding);
                } else {
                    recyclerView2.setPadding(padding, viewPager2.getPaddingTop(), padding, viewPager2.getPaddingBottom());
                }
                recyclerView2.setClipToPadding(false);
                MarginPageTransformer marginPageTransformer = this.x;
                if (marginPageTransformer != null) {
                    getCompositePageTransformer().removeTransformer(marginPageTransformer);
                }
                MarginPageTransformer marginPageTransformer2 = new MarginPageTransformer(iLIZ);
                getCompositePageTransformer().addTransformer(marginPageTransformer2);
                this.x = marginPageTransformer2;
                C941890aVc adapter3 = getAdapter();
                adapter3.getClass();
                adapter3.d = c21014084zLIZ;
            }
            getAdapter().notifyDataSetChanged();
            getViewPager2().requestTransform();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1B7d] */
    public DuxBanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = 5000L;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(context, 10));
        this.k = -1L;
        this.l = -1L;
        this.n = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 458));
        this.q = new Runnable() { // from class: X.1B7d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJ();
            }
        };
        this.u = new MutableLiveData<>(0);
        this.v = new MutableLiveData<>(Boolean.TRUE);
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(4));
        BannerStyle bannerStyle = BannerStyle.FILL;
        this.B = bannerStyle;
        this.D = 0.5625f;
        this.E = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400db, R.attr.__res_0x7f0400dd, R.attr.__res_0x7f0400de, R.attr.__res_0x7f04019a, R.attr.__res_0x7f04019d, R.attr.__res_0x7f04019e});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i2 = typedArrayObtainStyledAttributes.getInt(5, 0);
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        bannerStyle = BannerStyle.TRIPTYCH;
                    }
                } else {
                    bannerStyle = BannerStyle.INDENT;
                }
            }
            this.B = bannerStyle;
            this.C = typedArrayObtainStyledAttributes.getBoolean(3, false);
            setProportion(typedArrayObtainStyledAttributes.getFloat(4, 0.0f));
            this.f7497t = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.h = typedArrayObtainStyledAttributes.getInt(0, 5000);
            setInfiniteSwitchEnabled(typedArrayObtainStyledAttributes.getBoolean(2, true));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ DuxBanner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
