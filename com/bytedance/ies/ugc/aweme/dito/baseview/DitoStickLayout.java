package com.bytedance.ies.ugc.aweme.dito.baseview;

import X.C0XNL;
import X.C1911470zjS;
import X.InterfaceC1912880zlj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoStickLayout extends LinearLayout {
    public final LinkedHashMap<String, C1911470zjS> a;
    public final List<InterfaceC1912880zlj> b;
    public final Map<String, Float> c;
    public final boolean d;
    public boolean e;

    @Deprecated(message = "只有 DitoStickPlugin#scrollStickViewByTranslationY() 在使用")
    public static /* synthetic */ void getTranslationYMap$annotations() {
    }

    public final LinkedHashMap<String, C1911470zjS> getStickMap() {
        return this.a;
    }

    public final int getRealBottom() {
        return (int) (getY() + getHeight());
    }

    public final String LIZLLL() {
        Iterator<Map.Entry<String, C1911470zjS>> it = this.a.entrySet().iterator();
        String key = "";
        while (it.hasNext()) {
            key = it.next().getKey();
        }
        return key;
    }

    public final int getAlwaysVisibleRectBottom() {
        int realBottom = getRealBottom();
        C1911470zjS c1911470zjS = this.a.get(LIZLLL());
        if (c1911470zjS != null && c1911470zjS.LIZJ == 1) {
            return realBottom - getLastStickViewVisibleHeight();
        }
        return realBottom;
    }

    public final Pair<String, C1911470zjS> getLastStickPair() {
        String strLIZLLL = LIZLLL();
        C1911470zjS c1911470zjS = this.a.get(strLIZLLL);
        if (c1911470zjS != null) {
            return new Pair<>(strLIZLLL, c1911470zjS);
        }
        return null;
    }

    public final int getRealHeight() {
        if (getChildCount() == 0 && getHeight() == 1) {
            return 0;
        }
        return getHeight();
    }

    public final int getLastStickViewVisibleHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = (View) CollectionsKt___CollectionsKt.lastOrNull((List) DitoUIUtils.INSTANCE.getChildren(this));
        int iLIZJ = 0;
        if (view == null) {
            return 0;
        }
        if (this.d) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                iLIZJ = marginLayoutParams.topMargin;
            }
        } else {
            iLIZJ = (int) LIZJ(LIZLLL());
        }
        return iLIZJ + view.getHeight();
    }

    public final void setEnableStickSubViewVariableHeight(boolean z) {
        this.e = z;
    }

    @Deprecated(message = "")
    public final float LIZJ(String viewTag) {
        Float f;
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        if (!this.c.containsKey(viewTag) || (f = (Float) ((LinkedHashMap) this.c).get(viewTag)) == null) {
            return 0.0f;
        }
        return f.floatValue();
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.baseview.DitoStickLayout", "com_bytedance_ies_ugc_aweme_dito_baseview_DitoStickLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.d) {
            int i3 = (i - 1) - i2;
            if (i3 < i) {
                return i3;
            }
            return i2;
        }
        return super.getChildDrawingOrder(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoStickLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap<>();
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
        Dito dito = Dito.LIZ;
        boolean enableMultiSticky = Dito.LIZJ().getEnableMultiSticky();
        this.d = enableMultiSticky;
        setOrientation(1);
        setMinimumHeight(1);
        if (enableMultiSticky) {
            setChildrenDrawingOrderEnabled(true);
        }
    }

    @Deprecated(message = "")
    public final void LJ(float f, String viewTag) {
        Float f2;
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        if (this.c.containsKey(viewTag) && (f2 = (Float) ((LinkedHashMap) this.c).get(viewTag)) != null) {
            this.c.put(viewTag, Float.valueOf(f2.floatValue() + f));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            Iterator<InterfaceC1912880zlj> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
        super.onMeasure(i, i2);
        if (!this.e) {
            Iterator<InterfaceC1912880zlj> it2 = this.b.iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ();
            }
        }
    }

    public final void LIZIZ(LinearLayout linearLayout, String str, DitoViewModel ditoViewModel) {
        Integer numValueOf;
        int iIndexOfChild;
        IndexedValue<BaseDitoModel<?>> indexedValueLJFF = ditoViewModel.LJFF(str, "body");
        if (indexedValueLJFF != null) {
            numValueOf = Integer.valueOf(indexedValueLJFF.getIndex());
        } else {
            numValueOf = null;
        }
        int i = -1;
        if (numValueOf != null) {
            Set<Map.Entry<String, C1911470zjS>> setEntrySet = this.a.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            iIndexOfChild = -1;
            for (Object obj : CollectionsKt__ReversedViewsKt.asReversed(CollectionsKt___CollectionsKt.toList(setEntrySet))) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                C1911470zjS c1911470zjS = (C1911470zjS) value;
                IndexedValue<BaseDitoModel<?>> indexedValueLJFF2 = ditoViewModel.LJFF((String) key, "body");
                if (indexedValueLJFF2 != null) {
                    int index = indexedValueLJFF2.getIndex();
                    if (index > numValueOf.intValue()) {
                        iIndexOfChild = indexOfChild(c1911470zjS.LIZIZ);
                    } else if (index < numValueOf.intValue()) {
                        break;
                    }
                }
            }
        } else {
            iIndexOfChild = -1;
        }
        if (iIndexOfChild <= getChildCount()) {
            i = iIndexOfChild;
        }
        addView(linearLayout, i);
    }

    public final ViewGroup LIZ(View child, String tag, int i, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(child);
        Dito dito = Dito.LIZ;
        if (Dito.LIZJ().getEnableFixStickOrder()) {
            LIZIZ(linearLayout, tag, ditoViewModel);
        } else {
            addView(linearLayout);
        }
        this.a.put(tag, new C1911470zjS(i, child, linearLayout));
        return linearLayout;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Iterator<InterfaceC1912880zlj> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
