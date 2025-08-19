package com.ss.android.ugc.aweme.comment.ui;

import X.C0XNL;
import X.C777090UTo;
import X.C781400UeF;
import X.C782940Ugj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentBottomAreaLayout extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public final List<C782940Ugj> a;
    public final List<C781400UeF> b;
    public final Function1<C781400UeF, Integer> c;
    public boolean d;

    public final void setKeepLayout(boolean z) {
        this.d = z;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.ui.CommentBottomAreaLayout", "com_ss_android_ugc_aweme_comment_ui_CommentBottomAreaLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CommentBottomAreaLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = AFLambdaS377S0000000_19.get$arr$(294);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Object next;
        Function0<Unit> function0;
        Object next2;
        Function0<Unit> function02;
        int measuredWidth;
        int measuredWidth2;
        int i3;
        int i4;
        if (this.d) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        Iterator<View> it = ViewGroupKt.getChildren(this).iterator();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (!it.hasNext()) {
                break;
            }
            View next3 = it.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = next3;
            view.measure(iMakeMeasureSpec, i2);
            if (view.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                }
                int measuredWidth3 = view.getMeasuredWidth();
                if (marginLayoutParams != null) {
                    i3 = marginLayoutParams.leftMargin;
                } else {
                    i3 = 0;
                }
                int i8 = measuredWidth3 + i3;
                if (marginLayoutParams != null) {
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i4 = 0;
                }
                i5 += i8 + i4;
            }
            i6 = i7;
        }
        boolean z = true;
        if (i5 > size) {
            ((ArrayList) this.b).clear();
            Iterator it2 = ((ArrayList) this.a).iterator();
            while (it2.hasNext()) {
                C782940Ugj c782940Ugj = (C782940Ugj) it2.next();
                List<C777090UTo> list = c782940Ugj.LIZJ;
                if (list != null) {
                    for (C777090UTo c777090UTo : list) {
                        ((ArrayList) this.b).add(new C781400UeF(c777090UTo.LIZ, c782940Ugj.LIZIZ, c782940Ugj.LIZ, c777090UTo.LIZIZ));
                    }
                }
            }
            List<C781400UeF> list2 = this.b;
            final Function1<C781400UeF, Integer> function1 = this.c;
            ArrayList arrayList = (ArrayList) list2;
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Cf
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        Function1 function12 = function1;
                        return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function12.invoke(t2), (Comparable) function12.invoke(t3));
                    }
                });
            }
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            Iterator it3 = ((ArrayList) this.b).iterator();
            while (it3.hasNext()) {
                C781400UeF c781400UeF = (C781400UeF) it3.next();
                if (c781400UeF.LIZLLL != null) {
                    View view2 = c781400UeF.LIZIZ;
                    if (view2 != null) {
                        view2.measure(iMakeMeasureSpec2, i2);
                    }
                    View view3 = c781400UeF.LIZIZ;
                    if (view3 != null) {
                        measuredWidth = view3.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    c781400UeF.LIZLLL.invoke();
                    View view4 = c781400UeF.LIZIZ;
                    if (view4 != null) {
                        view4.measure(iMakeMeasureSpec2, i2);
                    }
                    View view5 = c781400UeF.LIZIZ;
                    if (view5 != null) {
                        measuredWidth2 = view5.getMeasuredWidth();
                    } else {
                        measuredWidth2 = 0;
                    }
                    if ((measuredWidth2 + i5) - measuredWidth <= size) {
                        break;
                    }
                }
            }
        }
        for (View view6 : ViewGroupKt.getChildren(this)) {
            if (view6.getVisibility() == 0) {
                if (z) {
                    Iterator it4 = ((ArrayList) this.a).iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (Intrinsics.areEqual(((C782940Ugj) next).LIZIZ, view6)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C782940Ugj c782940Ugj2 = (C782940Ugj) next;
                    if (c782940Ugj2 != null && (function0 = c782940Ugj2.LIZLLL) != null) {
                        function0.invoke();
                    }
                    z = false;
                } else {
                    Iterator it5 = ((ArrayList) this.a).iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next2 = it5.next();
                            if (Intrinsics.areEqual(((C782940Ugj) next2).LIZIZ, view6)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    C782940Ugj c782940Ugj3 = (C782940Ugj) next2;
                    if (c782940Ugj3 != null && (function02 = c782940Ugj3.LJ) != null) {
                        function02.invoke();
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public final void LIZ(String name, View view, List<C777090UTo> list, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(name, "name");
        ((ArrayList) this.a).add(new C782940Ugj(name, view, list, function0, function02));
    }
}
