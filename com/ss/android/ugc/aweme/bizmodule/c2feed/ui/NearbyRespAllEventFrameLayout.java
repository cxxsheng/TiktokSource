package com.ss.android.ugc.aweme.bizmodule.c2feed.ui;

import X.C04EM;
import X.C085A;
import X.C0XNL;
import X.C787940Uon;
import X.C996730bw4;
import X.InterfaceC996750bw6;
import X.RunnableC996780bw9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.LynxPresetMeasureOptSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.ui.NearbyRespAllEventFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class NearbyRespAllEventFrameLayout extends NearbyLongClickFrameLayout implements View.OnLayoutChangeListener, InterfaceC996750bw6 {

    /* renamed from: m, reason: collision with root package name */
    public int f8725m;
    public Function0<Unit> n;
    public boolean o;
    public Integer p;
    public int q;
    public boolean r;

    @Override // X.InterfaceC996750bw6
    public final void LJII() {
    }

    @Override // X.InterfaceC996750bw6
    public final void LIZJ() {
        C996730bw4.LIZLLL(this);
    }

    public final int getCardIndex() {
        return this.f8725m;
    }

    public final Function0<Unit> getOnClickListener() {
        return this.n;
    }

    public final Integer getPredictHeight() {
        return this.p;
    }

    @Override // X.InterfaceC996750bw6
    public final boolean LJI() {
        return C996730bw4.LIZIZ(this).LJI;
    }

    @Override // X.InterfaceC996750bw6
    public C04EM getCacheMockImageView() {
        return C996730bw4.LIZ(this);
    }

    @Override // X.InterfaceC996750bw6
    public boolean getHasGesture() {
        return C996730bw4.LIZIZ(this).LIZJ;
    }

    @Override // X.InterfaceC996750bw6
    public Function0<Unit> getHideAction() {
        return C996730bw4.LIZIZ(this).LJFF;
    }

    public static boolean LJIILJJIL() {
        C787940Uon.LIZ.getClass();
        return Intrinsics.areEqual(C787940Uon.LIZJ(), Boolean.TRUE);
    }

    public final void LJIIJ() {
        if (this.o) {
            Iterator<T> it = LJIIJJI(this).iterator();
            while (it.hasNext()) {
                ((View) it.next()).removeOnLayoutChangeListener(this);
            }
            this.o = false;
        }
    }

    public final boolean LJIILIIL() {
        for (Object obj : LJIIJJI(this)) {
            View view = (View) obj;
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final boolean LJIILL() {
        Integer numValueOf;
        List<View> listLJIIJJI = LJIIJJI(this);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJIIJJI.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((View) it2.next()).getMeasuredHeight());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((View) it2.next()).getMeasuredHeight());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        }
        int measuredHeight = getMeasuredHeight();
        if (numValueOf != null && numValueOf.intValue() == measuredHeight) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL() {
        if (!((Boolean) LynxPresetMeasureOptSetting.LIZ.getValue()).booleanValue() && LJIILJJIL()) {
            if (LJIILIIL()) {
                LJIIJ();
                return;
            }
            List<View> listLJIIJJI = LJIIJJI(this);
            if (!(!listLJIIJJI.isEmpty())) {
                return;
            }
            Iterator<T> it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                ((View) it.next()).addOnLayoutChangeListener(this);
            }
            this.o = true;
        }
    }

    public final void setCardIndex(int i) {
        this.f8725m = i;
    }

    public final void setOnClickListener(Function0<Unit> function0) {
        this.n = function0;
    }

    public final void setPredictHeight(Integer num) {
        this.p = num;
    }

    @Override // X.InterfaceC996750bw6
    public void setHideAction(Function0<Unit> function0) {
        C996730bw4.LIZIZ(this).LJFF = function0;
    }

    @Override // X.InterfaceC996750bw6
    public void setIsOverlayMockImage(boolean z) {
        C996730bw4.LIZIZ(this).LJI = z;
    }

    public final void LJIIZILJ(int i) {
        this.q = i;
        this.r = true;
        setMeasuredDimension(getMeasuredWidth(), i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    ev.getRawX();
                    ev.getRawY();
                }
            } else if (!this.c && (function0 = this.n) != null) {
                function0.invoke();
            }
        } else {
            ev.getEventTime();
            ev.getRawX();
            ev.getRawY();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.ui.NearbyRespAllEventFrameLayout", "com_ss_android_ugc_aweme_bizmodule_c2feed_ui_NearbyRespAllEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (((Boolean) LynxPresetMeasureOptSetting.LIZ.getValue()).booleanValue() && view != null && LJIILJJIL()) {
            if (LJIILIIL()) {
                LJIIJ();
            } else {
                view.addOnLayoutChangeListener(this);
                this.o = true;
            }
        }
    }

    public final List<View> LJIIJJI(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, ((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (C996730bw4.LJ(this, ev)) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.ui.NearbyRespAllEventFrameLayout", "com_ss_android_ugc_aweme_bizmodule_c2feed_ui_NearbyRespAllEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC996750bw6
    public final void LJIIIIZZ(int i, RunnableC996780bw9 task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyRespAllEventFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfiguration.getLongPressTimeout();
        C996730bw4.LIZJ(this, context, this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        String hexString;
        float fLIZIZ;
        float fLIZIZ2;
        if (!this.r && !LJIILIIL() && LJIILJJIL()) {
            super.onMeasure(i, i2);
            Integer num = this.p;
            if (num != null) {
                fLIZIZ2 = C085A.LIZIZ(num.intValue());
            } else {
                fLIZIZ2 = C085A.LIZIZ(295);
            }
            setMeasuredDimension(i, (int) fLIZIZ2);
            return;
        }
        if (this.r) {
            super.onMeasure(i, i2);
            setMeasuredDimension(getMeasuredWidth(), this.q);
            if (((Boolean) LynxPresetMeasureOptSetting.LIZ.getValue()).booleanValue() && !LJIILL()) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0bvG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.a.LJIILL()) {
                            if (!this.a.isInLayout()) {
                                this.a.requestLayout();
                            } else {
                                final NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout = this.a;
                                TimonTransmit.android_view_View_post(nearbyRespAllEventFrameLayout, new Runnable() { // from class: X.0bvN
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        nearbyRespAllEventFrameLayout.forceLayout();
                                        nearbyRespAllEventFrameLayout.requestLayout();
                                    }
                                });
                            }
                        }
                    }
                });
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("useSpecifyHeightLastMeasure，pos=");
            sb.append(this.f8725m + 1);
            sb.append(", 用缓存高度");
            sb.append(this.q);
            sb.append(", mDynamicContainer = ");
            Integer numValueOf = Integer.valueOf(hashCode());
            StringBuilder sb2 = new StringBuilder("#");
            if (numValueOf != null) {
                hexString = Integer.toHexString(numValueOf.intValue());
            } else {
                hexString = null;
            }
            sb2.append(hexString);
            sb.append(sb2.toString());
            sb.append(" predictHeight=");
            Integer num2 = this.p;
            if (num2 != null) {
                fLIZIZ = C085A.LIZIZ(num2.intValue());
            } else {
                fLIZIZ = C085A.LIZIZ(295);
            }
            sb.append((int) fLIZIZ);
            StringBuilderCache.release(sb);
            this.r = false;
            this.q = 0;
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (LJIILIIL() && LJIILJJIL()) {
            LJIIJ();
            if (!isInLayout()) {
                requestLayout();
            } else {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0bvM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.forceLayout();
                        this.a.requestLayout();
                    }
                });
            }
        }
    }
}
