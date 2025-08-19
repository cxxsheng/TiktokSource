package com.bytedance.locallife.dito.common.provider.handler;

import X.C1908520zeh;
import X.C1910330zhc;
import X.C1911960zkF;
import X.C1911980zkH;
import X.C1915460zpt;
import X.InterfaceC1912060zkP;
import Y.AObjectS135S0300000_37;
import Y.AObjectS56S0400000_37;
import Y.AObjectS90S0200000_37;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS156S0400000_37;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class DitoLocateActionHandler implements InterfaceC1912060zkP {
    public static final /* synthetic */ int b = 0;
    public final DitoViewModel a;

    @Override // X.InterfaceC1912060zkP
    public final String getName() {
        return C1911980zkH.LIZ(this);
    }

    public DitoLocateActionHandler(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
    }

    public final BaseDitoView<?> LIZIZ(View view) {
        if (view instanceof BaseDitoView) {
            return (BaseDitoView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "itemView.getChildAt(index)");
                BaseDitoView<?> baseDitoViewLIZIZ = LIZIZ(childAt);
                if (baseDitoViewLIZIZ != null) {
                    return baseDitoViewLIZIZ;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean LIZJ(C1911960zkF c1911960zkF, C1915460zpt c1915460zpt) {
        String str;
        C1908520zeh value = this.a.g.LJJIJIIJI().getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "REQUEST_COMPLETE")) {
            this.a.g.LJJIJIIJI().observe(this.a.a, new AObjectS135S0300000_37(this, c1911960zkF, c1915460zpt, 1));
            return false;
        }
        if (this.a.a.cW().LJ.LIZ == 1) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = this.a.a.gW();
            Intrinsics.checkNotNull(abstractInteractBehaviorGW, "null cannot be cast to non-null type com.bytedance.locallife.dito.interact.AbstractInteractBehavior<out android.view.View>");
            if (abstractInteractBehaviorGW.c != 7) {
                this.a.g.LJJJJI().observeForever(new AObjectS56S0400000_37(this, c1911960zkF, c1915460zpt, abstractInteractBehaviorGW, 1));
                int i = abstractInteractBehaviorGW.c;
                if (i != 3 && i != 2 && i != 5) {
                    abstractInteractBehaviorGW.LJIIIZ();
                }
                return false;
            }
        } else if (this.a.a.cW().LJ.LIZ == 2) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = this.a.a.gW();
            if (abstractInteractBehaviorGW2 != null) {
                abstractInteractBehaviorGW2.LJIIIZ();
            }
            return LIZLLL(c1911960zkF, c1915460zpt);
        }
        return LIZLLL(c1911960zkF, c1915460zpt);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.locallife.dito.model.BaseDitoModel<?>] */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.Object] */
    public final boolean LIZLLL(C1911960zkF c1911960zkF, C1915460zpt c1915460zpt) {
        Object obj;
        String type;
        String str;
        String str2;
        int i;
        C1910330zhc c1910330zhc;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Map<String, Object> params = c1911960zkF.LIZ.getParams();
        String type2 = null;
        if (params != null) {
            obj = params.get("node_tag");
        } else {
            obj = null;
        }
        C1910330zhc c1910330zhc2 = (C1910330zhc) ((LinkedHashMap) this.a.p).get(obj);
        if (c1910330zhc2 == null) {
            return false;
        }
        DitoNode ditoNode = c1910330zhc2.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "group")) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.a.q).get("body");
            if (copyOnWriteArrayList == null) {
                return false;
            }
            C1910330zhc c1910330zhcLIZLLL = C1910330zhc.LIZLLL(c1910330zhc2);
            Iterator it = copyOnWriteArrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BaseDitoModel baseDitoModel = (BaseDitoModel) it.next();
                if (baseDitoModel != null && (c1910330zhc = baseDitoModel.LIZIZ) != null) {
                    str = c1910330zhc.LIZIZ;
                } else {
                    str = null;
                }
                if (c1910330zhcLIZLLL != null) {
                    str2 = c1910330zhcLIZLLL.LIZIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str, str2)) {
                    if (i2 < 0 || (i = i2 + c1915460zpt.LIZIZ) < 0 || copyOnWriteArrayList.size() <= i) {
                        return false;
                    }
                    objectRef.element = copyOnWriteArrayList.get(i);
                } else {
                    i2++;
                }
            }
            return false;
        }
        DitoNode ditoNode2 = c1910330zhc2.LIZ;
        if (ditoNode2 != null) {
            type2 = ditoNode2.getType();
        }
        if (Intrinsics.areEqual(type2, "component")) {
            objectRef.element = c1911960zkF.LIZJ;
        }
        if (objectRef.element == 0) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        RecyclerView recyclerView = this.a.a.l;
        if (recyclerView != null) {
            LIZ(recyclerView, new ALambdaS156S0400000_37(booleanRef, (Ref.BooleanRef) this, (DitoLocateActionHandler) objectRef, (Ref.ObjectRef<BaseDitoModel<?>>) c1915460zpt, (C1915460zpt) 5), c1915460zpt.LJIIIZ);
        }
        this.a.g.LJJJJLL().observeForever(new AObjectS90S0200000_37(booleanRef, this, 3));
        return true;
    }

    @Override // X.InterfaceC1912060zkP
    public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        Number numberValueOf;
        Object obj4;
        boolean zBooleanValue;
        Object obj5;
        Number numberValueOf2;
        Object obj6;
        Number numberValueOf3;
        Object obj7;
        boolean zBooleanValue2;
        Object obj8;
        long jLongValue;
        Object obj9;
        long jLongValue2;
        Object obj10;
        long jLongValue3;
        long jLongValue4;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Map<String, Object> params = ditoAction.LIZ.getParams();
        boolean zBooleanValue3 = true;
        if (params == null || params.isEmpty()) {
            return false;
        }
        Map<String, Object> params2 = ditoAction.LIZ.getParams();
        Object obj11 = null;
        if (params2 != null) {
            obj = params2.get("highlight_background");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        ColorDrawable colorDrawable = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        if (params2 != null) {
            obj2 = params2.get("need_locate");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Boolean) && (bool3 = (Boolean) obj2) != null) {
            zBooleanValue3 = bool3.booleanValue();
        }
        if (params2 != null) {
            obj3 = params2.get("locate_index");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Number) {
            numberValueOf = (Number) obj3;
        } else {
            numberValueOf = null;
        }
        if (numberValueOf == null) {
            numberValueOf = Float.valueOf(0.0f);
        }
        int iIntValue = numberValueOf.intValue();
        if (params2 != null) {
            obj4 = params2.get("smooth_scroll");
        } else {
            obj4 = null;
        }
        if ((obj4 instanceof Boolean) && (bool2 = (Boolean) obj4) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (params2 != null) {
            obj5 = params2.get("scroll_offset");
        } else {
            obj5 = null;
        }
        if (!(obj5 instanceof Number) || (numberValueOf2 = (Number) obj5) == null) {
            numberValueOf2 = Float.valueOf(0.0f);
        }
        float fFloatValue = numberValueOf2.floatValue();
        if (params2 != null) {
            obj6 = params2.get("speed_multiple");
        } else {
            obj6 = null;
        }
        if (!(obj6 instanceof Number) || (numberValueOf3 = (Number) obj6) == null) {
            numberValueOf3 = Float.valueOf(1.0f);
        }
        float fFloatValue2 = numberValueOf3.floatValue();
        if (params2 != null) {
            obj7 = params2.get("need_highlight");
        } else {
            obj7 = null;
        }
        if ((obj7 instanceof Boolean) && (bool = (Boolean) obj7) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (params2 != null) {
            obj8 = params2.get("highlight_delay");
        } else {
            obj8 = null;
        }
        if ((obj8 instanceof Long) && (l4 = (Long) obj8) != null) {
            jLongValue = l4.longValue();
        } else {
            jLongValue = 0;
        }
        if (params2 != null) {
            obj9 = params2.get("highlight_duration");
        } else {
            obj9 = null;
        }
        if ((obj9 instanceof Long) && (l3 = (Long) obj9) != null) {
            jLongValue2 = l3.longValue();
        } else {
            jLongValue2 = PageSessionHandleDelay.DEFAULT;
        }
        if (params2 != null) {
            obj10 = params2.get("layout_state_check_interval");
        } else {
            obj10 = null;
        }
        if ((obj10 instanceof Long) && (l2 = (Long) obj10) != null) {
            jLongValue3 = l2.longValue();
        } else {
            jLongValue3 = 300;
        }
        if (params2 != null) {
            obj11 = params2.get("move_to_expand_delay");
        }
        if ((obj11 instanceof Long) && (l = (Long) obj11) != null) {
            jLongValue4 = l.longValue();
        } else {
            jLongValue4 = 120;
        }
        C1915460zpt c1915460zpt = new C1915460zpt(zBooleanValue3, iIntValue, zBooleanValue, fFloatValue, fFloatValue2, zBooleanValue2, jLongValue, jLongValue2, colorDrawable, jLongValue3, jLongValue4);
        if (!zBooleanValue3 && !zBooleanValue2) {
            return false;
        }
        return LIZJ(ditoAction, c1915460zpt);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.0zpv, android.view.View$OnLayoutChangeListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0zpx, java.lang.Runnable] */
    public final void LIZ(final RecyclerView recyclerView, Function0 function0, final long j) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ALambdaS276S0300000_1 aLambdaS276S0300000_1 = new ALambdaS276S0300000_1(objectRef, (Ref.ObjectRef<View.OnLayoutChangeListener>) recyclerView, (View) function0, (Function0<Unit>) 3);
        final ?? r3 = new Runnable(aLambdaS276S0300000_1) { // from class: X.0zpx
            public CallbackRunnable _d_p;
            public final Function0<Unit> a;
            public boolean b;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b) {
                    return;
                }
                this.b = true;
                this.a.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS276S0300000_1, "runnable");
                this.a = aLambdaS276S0300000_1;
            }
        };
        if (j <= 0) {
            r3.run();
            return;
        }
        ?? r0 = new View.OnLayoutChangeListener() { // from class: X.0zpv
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                TimonTransmit.android_view_View_removeCallbacks(recyclerView, r3);
                TimonTransmit.android_view_View_postDelayed(recyclerView, r3, j);
            }
        };
        objectRef.element = r0;
        recyclerView.addOnLayoutChangeListener(r0);
        TimonTransmit.android_view_View_postDelayed(recyclerView, r3, j);
        if (!ViewCompat.isAttachedToWindow(recyclerView)) {
            recyclerView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) objectRef.element);
        } else {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.03nG
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    recyclerView.removeOnAttachStateChangeListener(this);
                    recyclerView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) objectRef.element);
                }
            });
        }
    }
}
