package com.bytedance.android.shopping.anchorv3.detail.widget;

import X.C0XNL;
import X.C329450Cp2;
import X.InterfaceC317810CRc;
import X.InterfaceC317830CRe;
import X.InterfaceC321890Ccq;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoImageSquareViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoImageSquareViewPager extends ViewPager {
    public Function1<? super Integer, Unit> a;
    public float b;
    public float c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public int j;
    public boolean k;

    public final InterfaceC321890Ccq getOnVideoImageIndicatorChangedListener() {
        return null;
    }

    public final void setCollisionNegotiator(C329450Cp2 collisionNegotiator) {
        Intrinsics.checkNotNullParameter(collisionNegotiator, "collisionNegotiator");
    }

    public final void setOnVideoImageIndicatorChangedListener(InterfaceC321890Ccq interfaceC321890Ccq) {
    }

    public int getCurrentImagePosition() {
        return this.i;
    }

    public int getCurrentVideoPosition() {
        return this.j;
    }

    public final boolean getV4Head() {
        return this.k;
    }

    public int getCurrentItemPosition() {
        return getCurrentItem();
    }

    private final ArrayList<Object> getMImageHolders() {
        return (ArrayList) this.e.getValue();
    }

    private final ArrayList<InterfaceC317810CRc> getMOnPageChangedListeners() {
        return (ArrayList) this.g.getValue();
    }

    private final ArrayList<InterfaceC317830CRe> getMOnPageDataSetChangedListeners() {
        return (ArrayList) this.h.getValue();
    }

    private final ArrayList<VideoHolder> getMVideoHolders() {
        return (ArrayList) this.f.getValue();
    }

    public VideoHolder getVideoHolder() {
        if (!getMVideoHolders().isEmpty()) {
            return getMVideoHolders().get(0);
        }
        return null;
    }

    public void setCurrentSelected(int i) throws Resources.NotFoundException {
        setCurrentItem(i);
    }

    public final void setV4Head(boolean z) {
        this.k = z;
    }

    public void setItemClickListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public void setOnScrollBeginListener(final Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.03n1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                listener.invoke(Integer.valueOf(i + 1));
            }
        });
    }

    public final void LJII(int i) {
        Iterator<InterfaceC317810CRc> it = getMOnPageChangedListeners().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC317810CRc next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 2) {
                if (Math.abs(ev.getY() - this.c) <= Math.abs(ev.getX() - this.b)) {
                    ViewParent parent = getParent();
                    z = true;
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else {
                    z = false;
                }
                this.d = z;
            }
        } else {
            this.b = ev.getX();
            this.c = ev.getY();
        }
        if (this.d) {
            super.onTouchEvent(ev);
            zOnTouchEvent = this.d;
        } else {
            zOnTouchEvent = super.onTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.VideoImageSquareViewPager", "com_bytedance_android_shopping_anchorv3_detail_widget_VideoImageSquareViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        super.onMeasure(i, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoImageSquareViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(70));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(263));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(261));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(262));
        this.i = -2;
        this.j = -2;
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Ccp
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                PagerAdapter adapter = this.a.getAdapter();
                if ((adapter instanceof C321640CcR) && adapter != null) {
                    VideoImageSquareViewPager videoImageSquareViewPager = this.a;
                    if (i < 0) {
                        videoImageSquareViewPager.i = i;
                        videoImageSquareViewPager.LJII(i);
                        return;
                    }
                    throw null;
                }
            }
        });
    }
}
