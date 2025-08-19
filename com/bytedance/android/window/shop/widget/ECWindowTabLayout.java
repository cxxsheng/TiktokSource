package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import X.C344910DXi;
import X.C344920DXj;
import X.C344950DXm;
import X.C344960DXn;
import X.C344970DXo;
import X.C344980DXp;
import X.C357840Dtj;
import X.C606390Nje;
import X.C606820NkL;
import X.C606970Nka;
import X.C610910Nqw;
import X.C610950Nr0;
import X.C611000Nr5;
import X.C611010Nr6;
import X.RunnableC610980Nr3;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowTabLayout extends ECTabLayout {
    public final List<ClickSeparatedTabSelectListener> a;
    public final Map<C606820NkL, ECTabLayout.Tab> b;
    public final C610950Nr0 c;
    public final C610910Nqw d;

    private final int getScreenWidth() {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources.getDisplayMetrics().widthPixels;
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout
    public void setSelectedTabIndicatorColor(int i) {
        super.setSelectedTabIndicatorColor(i);
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout
    public final void addOnTabSelectedListener(ECTabLayout.BaseOnTabSelectedListener<?> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (listener instanceof ClickSeparatedTabSelectListener) {
            this.a.add(listener);
        } else {
            super.addOnTabSelectedListener(listener);
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ECWindowTabLayout", "com_bytedance_android_window_shop_widget_ECWindowTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTabWidth(ECTabLayout eCTabLayout) {
        ViewGroup viewGroup;
        View customView;
        int tabCount = eCTabLayout.getTabCount();
        if (tabCount <= 0) {
            return;
        }
        Context context = eCTabLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int screenWidth = getScreenWidth() - (PluginResourcesKt.pluginResources(context).getDimensionPixelSize(R.dimen.__res_0x7f070576) * 2);
        float dpFloat = DimensUtilKt.getDpFloat(8);
        int i = 0;
        do {
            ECTabLayout.Tab tabAt = eCTabLayout.getTabAt(i);
            View childAt = eCTabLayout.getChildAt(0);
            if ((childAt instanceof LinearLayout) && (viewGroup = (ViewGroup) childAt) != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getChildAt(i).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.width = (int) ((screenWidth / tabCount) - dpFloat);
                if (tabAt != null && (customView = tabAt.getCustomView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customView, layoutParams2);
                }
            }
            i++;
        } while (i < tabCount);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0DXo, android.view.View, com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView] */
    public final void LIZIZ(C606390Nje c606390Nje) {
        C344950DXm c344950DXm;
        C344950DXm c344950DXm2;
        ViewGroup.LayoutParams layoutParams;
        int i = 0;
        for (Object obj : c606390Nje.j.j) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C611000Nr5 c611000Nr5 = (C611000Nr5) obj;
            ECTabLayout.Tab tabAt = getTabAt(i);
            if (tabAt != null) {
                int i3 = c606390Nje.k;
                if (c611000Nr5 instanceof C344980DXp) {
                    C344980DXp c344980DXp = (C344980DXp) c611000Nr5;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ?? c344970DXo = new C344970DXo(c344980DXp, context);
                    int height = getHeight() - getPaddingTop();
                    if (c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())) > height && height != 0) {
                        layoutParams = new ViewGroup.LayoutParams((c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getWidth())) * height) / c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())), height);
                    } else {
                        layoutParams = new ViewGroup.LayoutParams(c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getWidth())), c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c344970DXo, layoutParams);
                    c344950DXm2 = c344970DXo;
                } else if (c611000Nr5 instanceof C344920DXj) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C344950DXm c344950DXm3 = new C344950DXm((C344920DXj) c611000Nr5, context2, new C344960DXn());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c344950DXm3, new ViewGroup.LayoutParams(-2, -2));
                    c344950DXm3.setPadding(0, C357840Dtj.LIZIZ(2), 0, 0);
                    c344950DXm2 = c344950DXm3;
                } else {
                    c344950DXm = null;
                    tabAt.setCustomView(c344950DXm);
                }
                if (i == i3) {
                    c344950DXm2.LIZIZ();
                    c344950DXm = c344950DXm2;
                } else {
                    c344950DXm2.LJ();
                    c344950DXm = c344950DXm2;
                }
                tabAt.setCustomView(c344950DXm);
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0DXo, android.view.View, com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView] */
    public final void LIZJ(C606970Nka c606970Nka) {
        int measuredWidth;
        View customView;
        C344910DXi c344910DXi;
        ViewGroup.LayoutParams layoutParams;
        Iterator it = c606970Nka.j.j.iterator();
        int i = 0;
        while (true) {
            C344910DXi c344910DXi2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C611000Nr5 c611000Nr5 = (C611000Nr5) next;
            ECTabLayout.Tab tabNewTab = newTab();
            tabNewTab.setTag(c611000Nr5.LIZ);
            addTab(tabNewTab, i);
            ECTabLayout.Tab tabAt = getTabAt(i);
            if (tabAt != null) {
                int i3 = c606970Nka.l;
                if (c611000Nr5 instanceof C344980DXp) {
                    C344980DXp c344980DXp = (C344980DXp) c611000Nr5;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ?? c344970DXo = new C344970DXo(c344980DXp, context);
                    int height = getHeight() - getPaddingTop();
                    if (c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())) > height && c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())) > 0 && height != 0) {
                        layoutParams = new ViewGroup.LayoutParams((c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getWidth())) * height) / c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())), height);
                    } else {
                        layoutParams = new ViewGroup.LayoutParams(c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getWidth())), c344970DXo.getDp(Integer.valueOf(c344980DXp.LIZLLL.getHeight())));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c344970DXo, layoutParams);
                    c344910DXi = c344970DXo;
                } else {
                    if (c611000Nr5 instanceof C344920DXj) {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C344910DXi c344910DXi3 = new C344910DXi((C344920DXj) c611000Nr5, context2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c344910DXi3, new ViewGroup.LayoutParams(-2, C357840Dtj.LIZIZ(24)));
                        c344910DXi = c344910DXi3;
                    }
                    tabAt.setCustomView(c344910DXi2);
                }
                if (i == i3) {
                    ECTabLayout.Tab tabAt2 = getTabAt(i);
                    if (tabAt2 != null) {
                        tabAt2.select();
                    }
                    c344910DXi.LIZIZ();
                    c344910DXi2 = c344910DXi;
                } else {
                    c344910DXi.LJ();
                    c344910DXi2 = c344910DXi;
                }
                tabAt.setCustomView(c344910DXi2);
            }
            i = i2;
        }
        int tabCount = getTabCount();
        int i4 = 0;
        for (int i5 = 0; i5 < tabCount; i5++) {
            ECTabLayout.Tab tabAt3 = getTabAt(i5);
            if (tabAt3 != null && (customView = tabAt3.getCustomView()) != null) {
                customView.measure(0, 0);
                measuredWidth = customView.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            i4 += measuredWidth;
        }
        if (i4 > getScreenWidth() - C357840Dtj.LIZIZ(14)) {
            setTabMode(0);
        } else {
            setTabMode(1);
            setTabWidth(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECWindowTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout
    public final void addTab(ECTabLayout.Tab tab, int i, boolean z) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        super.addTab(tab, i, z);
        C610950Nr0 c610950Nr0 = this.c;
        c610950Nr0.getClass();
        ECTabLayout.TabView tabView = tab.view;
        Intrinsics.checkNotNull(tabView, "null cannot be cast to non-null type android.view.View");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tabView, new ACListenerS16S0200000_2(c610950Nr0, tab, 177));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Nr0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Nqw] */
    public ECWindowTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TimonTransmit.android_view_View_post(this, new RunnableC610980Nr3(this));
        setSelectedTabIndicator(R.drawable.__res_0x7f085b7e);
        setTabRippleColor(null);
        addOnTabSelectedListener(new C611010Nr6());
        this.a = new ArrayList();
        this.b = new LinkedHashMap();
        ResourcesCompat.getColor(getResources(), R.color.__res_0x7f060b3f, null);
        this.c = new ClickSeparatedTabSelectListener() { // from class: X.0Nr0
            @Override // com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener
            public final void LIZIZ(ECTabLayout.Tab tab, ClickSeparatedTabSelectListener.ActionType actionType) {
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                Iterator it = ((ArrayList) this.b.a).iterator();
                if (it.hasNext()) {
                    ((ClickSeparatedTabSelectListener) it.next()).LIZIZ(tab, actionType);
                }
            }
        };
        this.d = new ClickSeparatedTabSelectListener() { // from class: X.0Nqw
            @Override // com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener
            public final void LIZIZ(ECTabLayout.Tab tab, ClickSeparatedTabSelectListener.ActionType actionType) {
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                ArrayList arrayList = (ArrayList) this.b.a;
                Integer numValueOf = Integer.valueOf(arrayList.indexOf(this));
                if (numValueOf.intValue() >= 0) {
                    int size = arrayList.size();
                    for (int iIntValue = numValueOf.intValue() + 1; iIntValue < size; iIntValue++) {
                        ((ClickSeparatedTabSelectListener) arrayList.get(iIntValue)).LIZ(tab, actionType);
                    }
                }
            }
        };
    }
}
