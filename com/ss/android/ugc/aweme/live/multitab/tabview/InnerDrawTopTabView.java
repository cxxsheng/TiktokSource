package com.ss.android.ugc.aweme.live.multitab.tabview;

import X.C0XNL;
import X.C1881180ywb;
import X.C1881190ywc;
import X.C2284211EMe;
import X.C913410Zlg;
import X.C915890Zpg;
import X.InterfaceC1881200ywd;
import Y.ACListenerS49S0200000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InnerDrawTopTabView extends HorizontalScrollView {
    public ViewPager2 a;
    public InterfaceC1881200ywd b;
    public final List<InterfaceC1881200ywd> c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public int g;
    public final Lazy h;
    public boolean i;

    private final C1881190ywc getItem2ViewFactory() {
        return (C1881190ywc) this.e.getValue();
    }

    private final C1881180ywb getPageListener() {
        return (C1881180ywb) this.h.getValue();
    }

    private final LinearLayout getTabsContainer() {
        return (LinearLayout) this.d.getValue();
    }

    public final void LIZIZ(ViewPager2 viewPager2) {
        if (viewPager2 != null) {
            ViewPager2 viewPager22 = this.a;
            if (viewPager22 != null) {
                viewPager22.unregisterOnPageChangeCallback(getPageListener());
            }
            viewPager2.registerOnPageChangeCallback(getPageListener());
            this.a = viewPager2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewPager2(");
            sb.append(viewPager2.hashCode());
            sb.append(')');
            C913410Zlg.LIZ(this, "InnerDrawTopTabView", "setViewPager", StringBuilderCache.release(sb));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mul.tab60.InnerDrawTopTabView", "com_ss_android_ugc_aweme_live_multitab_tabview_InnerDrawTopTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerDrawTopTabView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 345));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 343));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 344));
        this.i = true;
        getTabsContainer().setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTabsContainer(), new FrameLayout.LayoutParams(-1, -1));
        addView(getTabsContainer());
    }

    public final void LIZ(List list) {
        String strLJIIIIZZ;
        if (list != null) {
            int iLIZIZ = C915890Zpg.LIZIZ(14);
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2284211EMe c2284211EMe = (C2284211EMe) obj;
                C1881190ywc item2ViewFactory = getItem2ViewFactory();
                item2ViewFactory.getClass();
                if (c2284211EMe != null) {
                    NormalTabItemView normalTabItemView = new NormalTabItemView(item2ViewFactory.LIZ);
                    ((TextView) normalTabItemView.LIZIZ.getValue()).setText(c2284211EMe.LJIIIIZZ());
                    normalTabItemView.LIZJ = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(normalTabItemView.LIZIZ(), new ACListenerS49S0200000_37(this, normalTabItemView, 3));
                    arrayList.add(normalTabItemView);
                }
                i2 = i3;
            }
            this.b = null;
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).addAll(arrayList);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getTabsContainer());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC1881200ywd interfaceC1881200ywd = (InterfaceC1881200ywd) next;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (i == 0) {
                    layoutParams.setMarginStart(iLIZIZ);
                } else if (i == list.size() - 1) {
                    layoutParams.setMarginEnd(iLIZIZ);
                }
                getTabsContainer().addView(interfaceC1881200ywd.LIZIZ(), layoutParams);
                i = i4;
            }
            StringBuilder sb = new StringBuilder("tabInfo(");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C2284211EMe c2284211EMe2 = (C2284211EMe) it2.next();
                if (c2284211EMe2 != null) {
                    strLJIIIIZZ = c2284211EMe2.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                arrayList2.add(strLJIIIIZZ);
            }
            sb.append(arrayList2);
            sb.append(')');
            C913410Zlg.LIZ(this, "InnerDrawTopTabView", "setTabInfo", sb.toString());
        }
    }

    public final int LIZJ(int i, int i2) {
        int width = 0;
        if (i >= 0 && i < i2 && i2 <= ((ArrayList) this.c).size()) {
            Iterator it = ((ArrayList) this.c).subList(i, i2).iterator();
            while (it.hasNext()) {
                width += ((InterfaceC1881200ywd) it.next()).LIZIZ().getWidth();
            }
        }
        return width;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerDrawTopTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 345));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 343));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 344));
        this.i = true;
        getTabsContainer().setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTabsContainer(), new FrameLayout.LayoutParams(-1, -1));
        addView(getTabsContainer());
    }
}
