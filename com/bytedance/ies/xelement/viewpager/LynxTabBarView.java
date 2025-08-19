package com.bytedance.ies.xelement.viewpager;

import X.AnonymousClass1810;
import X.C10725041g;
import X.C2200308cw;
import X.C2294411Eke;
import X.C2294441Ekh;
import X.InterfaceC2294541Ekr;
import Y.ACListenerS60S0200000_49;
import Y.ARunnableS385S0100000_49;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxTabbarItem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LynxTabBarView extends UISimpleView<C10725041g> {
    public static final AnonymousClass1810 Companion = new AnonymousClass1810();
    public final ArrayList<C2200308cw> customViewList;
    public boolean disableAttachEvent;
    public TabLayout.Tab mClickedTab;
    public boolean mEnableTabChangedEvent;
    public InterfaceC2294541Ekr mTabClickListenerListener;
    public float mTabHeightRpx;
    public float mTabInterspaceDp;
    public C10725041g mTabLayout;
    public final C2294411Eke mTabSelectedListener;
    public Map<Integer, String> mTag;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    public final TabLayout getTabLayout() {
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            return null;
        }
        return c10725041g;
    }

    private final void checkBackgroundResource() {
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        if (c10725041g.getBackground() == null) {
            C10725041g c10725041g3 = this.mTabLayout;
            if (c10725041g3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g3 = null;
            }
            c10725041g3.setBackgroundResource(R.drawable.__res_0x7f0844c4);
            C10725041g c10725041g4 = this.mTabLayout;
            if (c10725041g4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            } else {
                c10725041g2 = c10725041g4;
            }
            c10725041g2.getBackground().mutate();
        }
    }

    public final void bindTabOnSelectedListener() {
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        c10725041g.addOnTabSelectedListener(this.mTabSelectedListener);
        if (!this.disableAttachEvent) {
            C2294411Eke c2294411Eke = this.mTabSelectedListener;
            C10725041g c10725041g3 = this.mTabLayout;
            if (c10725041g3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g3 = null;
            }
            C10725041g c10725041g4 = this.mTabLayout;
            if (c10725041g4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            } else {
                c10725041g2 = c10725041g4;
            }
            c2294411Eke.onTabSelected(c10725041g3.getTabAt(c10725041g2.getSelectedTabPosition()));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        if (this.mTabHeightRpx > 0.0f) {
            C10725041g c10725041g = this.mTabLayout;
            if (c10725041g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g = null;
            }
            ViewGroup.LayoutParams layoutParams = c10725041g.getLayoutParams();
            if (layoutParams != null) {
                LynxContext lynxContext = this.mContext;
                Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
                layoutParams.height = C2294441Ekh.LIZJ(this.mTabHeightRpx, lynxContext);
            }
        }
        super.measure();
    }

    private final void setTabClickListenerListener(InterfaceC2294541Ekr interfaceC2294541Ekr) {
        this.mTabClickListenerListener = interfaceC2294541Ekr;
    }

    @LynxProp(defaultBoolean = true, name = "disable-attach-event")
    public final void setDisableAttachEvent(boolean z) {
        this.disableAttachEvent = z;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LinearLayout.LayoutParams(-2, -2);
    }

    @LynxProp(defaultBoolean = false, name = "android-force-bind-change-event")
    public final void setOriginChangeEvent(boolean z) {
        if (this.mTabLayout != null) {
            bindTabOnSelectedListener();
        }
    }

    @LynxProp(name = "tab-inter-space")
    public final void setTabInterspace(float f) {
        this.mTabInterspaceDp = f / 2;
    }

    @LynxProp(name = "background")
    public final void setBackground(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        setBackGroundInternal(color);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableTabChangedEvent = map.containsKey("change");
        }
    }

    @LynxProp(defaultBoolean = false, name = "tab-new-gesture-enable")
    public final void setTabNewGesture(boolean z) {
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        c10725041g.setNewGesture(z);
    }

    private final void setCurrentSelectIndex(int i) {
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        TabLayout.Tab tabAt = c10725041g.getTabAt(i);
        if (tabAt != null) {
            tabAt.select();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C10725041g createView(Context context) {
        if (context == null) {
            return null;
        }
        initDefaultValue(context);
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            return null;
        }
        return c10725041g;
    }

    @LynxProp(name = "tab-indicator-color")
    public final void setTabIndicatorColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        c10725041g.setSelectedTabIndicatorColor(C2294441Ekh.LIZLLL(color));
    }

    public LynxTabBarView(LynxContext lynxContext) {
        super(lynxContext);
        this.mTabInterspaceDp = 9.0f;
        this.disableAttachEvent = true;
        this.mTag = new HashMap();
        this.customViewList = new ArrayList<>();
        this.mTabHeightRpx = -1.0f;
        this.mTabSelectedListener = new C2294411Eke(this);
    }

    private final void initDefaultValue(Context context) {
        Companion.getClass();
        this.mTabLayout = AnonymousClass1810.LIZ(context);
        setTabClickListenerListener(new InterfaceC2294541Ekr() { // from class: X.1Ekm
            @Override // X.InterfaceC2294541Ekr
            public final void LIZ(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.LIZ.mClickedTab = tab;
            }
        });
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        c10725041g.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Ekj
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                C10725041g c10725041g2 = this.a.mTabLayout;
                if (c10725041g2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    c10725041g2 = null;
                }
                TimonTransmit.android_view_View_post(c10725041g2, new ARunnableS385S0100000_49(this.a, 24));
            }
        });
    }

    private final void setBackGroundInternal(String str) {
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        checkBackgroundResource();
        C10725041g c10725041g = this.mTabLayout;
        Drawable drawable = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable background = c10725041g.getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            drawable = layerDrawable.getDrawable(0);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            gradientDrawable.setColor(C2294441Ekh.LIZLLL(str));
        }
    }

    public final int findTabIndex(TabLayout.Tab tab) {
        if (tab == null) {
            return 0;
        }
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        int tabCount = c10725041g.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            C10725041g c10725041g2 = this.mTabLayout;
            if (c10725041g2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g2 = null;
            }
            if (c10725041g2.getTabAt(i) == tab) {
                return i;
            }
        }
        return 0;
    }

    public final void refreshCustomView(int i) {
        Object next;
        Integer index;
        List<LynxBaseUI> mChildren = this.mChildren;
        Intrinsics.checkNotNullExpressionValue(mChildren, "mChildren");
        Iterator<T> it = mChildren.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                LynxBaseUI lynxBaseUI = (LynxBaseUI) next;
                if ((lynxBaseUI instanceof LynxTabbarItem) && ((LynxTabbarItem) lynxBaseUI).isSelect$x_element_fold_view_release()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LynxTabbarItem lynxTabbarItem = (LynxTabbarItem) next;
        if (lynxTabbarItem != null && (index = lynxTabbarItem.getIndex()) != null) {
            i = index.intValue();
        }
        updatedTabbarCustomView(0, i);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        if ((lynxBaseUI instanceof LynxUI) && (lynxBaseUI instanceof LynxTabbarItem)) {
            this.mChildren.remove(lynxBaseUI);
            ArrayList<C2200308cw> arrayList = this.customViewList;
            LynxTabbarItem lynxTabbarItem = (LynxTabbarItem) lynxBaseUI;
            TypeIntrinsics.asMutableCollection(arrayList).remove(lynxTabbarItem.getCustomView());
            C10725041g c10725041g = this.mTabLayout;
            if (c10725041g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g = null;
            }
            c10725041g.removeTab(lynxTabbarItem.getTab());
        }
    }

    @LynxProp(name = "tab-indicator-top")
    public final void set(float f) {
        LayerDrawable layerDrawable;
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable tabSelectedIndicator = c10725041g.getTabSelectedIndicator();
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
            layerDrawable.setLayerInset(0, 0, 0, 0, C2294441Ekh.LIZ(lynxContext, f));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBackgroundColor(int i) {
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        checkBackgroundResource();
        C10725041g c10725041g = this.mTabLayout;
        Drawable drawable = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable background = c10725041g.getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            drawable = layerDrawable.getDrawable(0);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            gradientDrawable.setColor(i);
        }
    }

    @LynxProp(name = "border-height")
    public final void setBorderHeight(float f) {
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        checkBackgroundResource();
        C10725041g c10725041g = this.mTabLayout;
        Drawable drawable = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable background = c10725041g.getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            drawable = layerDrawable.getDrawable(1);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
            gradientDrawable.setSize(intrinsicWidth, C2294441Ekh.LIZ(lynxContext, f));
        }
    }

    @LynxProp(name = "border-color")
    public final void setBorderLineColor(String color) {
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        Intrinsics.checkNotNullParameter(color, "color");
        checkBackgroundResource();
        C10725041g c10725041g = this.mTabLayout;
        Drawable drawable = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable background = c10725041g.getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            drawable = layerDrawable.getDrawable(1);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            gradientDrawable.setColor(C2294441Ekh.LIZLLL(color));
        }
    }

    @LynxProp(name = "border-top")
    public final void setBorderTop(float f) {
        LayerDrawable layerDrawable;
        checkBackgroundResource();
        C10725041g c10725041g = this.mTabLayout;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable background = c10725041g.getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
            layerDrawable.setLayerInset(0, 0, 0, 0, C2294441Ekh.LIZ(lynxContext, f));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) {
        super.setLynxDirection(i);
        C10725041g c10725041g = null;
        if (i != 2 && i != 2) {
            C10725041g c10725041g2 = this.mTabLayout;
            if (c10725041g2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            } else {
                c10725041g = c10725041g2;
            }
            ViewCompat.setLayoutDirection(c10725041g, 0);
            return;
        }
        C10725041g c10725041g3 = this.mTabLayout;
        if (c10725041g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            c10725041g = c10725041g3;
        }
        ViewCompat.setLayoutDirection(c10725041g, 1);
    }

    @LynxProp(name = "tab-height")
    public final void setTabHeight(float f) {
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        ViewGroup.LayoutParams layoutParams = c10725041g.getLayoutParams();
        if (layoutParams != null) {
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
            layoutParams.height = C2294441Ekh.LIZ(lynxContext, f);
        }
        C10725041g c10725041g3 = this.mTabLayout;
        if (c10725041g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            c10725041g2 = c10725041g3;
        }
        c10725041g2.requestLayout();
    }

    @LynxProp(name = "tab-height-rpx")
    public final void setTabHeightRpx(float f) {
        this.mTabHeightRpx = f;
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        ViewGroup.LayoutParams layoutParams = c10725041g.getLayoutParams();
        if (layoutParams != null) {
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
            layoutParams.height = C2294441Ekh.LIZJ(this.mTabHeightRpx, lynxContext);
        }
        C10725041g c10725041g3 = this.mTabLayout;
        if (c10725041g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            c10725041g2 = c10725041g3;
        }
        c10725041g2.requestLayout();
    }

    @LynxProp(name = "border-width")
    public final void setBorderWidth(float f) {
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        checkBackgroundResource();
        Intrinsics.checkNotNullExpressionValue(this.mContext, "this.mContext");
        int iLIZIZ = (int) (C2294441Ekh.LIZIZ(r1) * (f / 375.0f));
        C10725041g c10725041g = this.mTabLayout;
        Drawable drawable = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable background = c10725041g.getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            drawable = layerDrawable.getDrawable(1);
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            gradientDrawable.setSize(iLIZIZ, gradientDrawable.getIntrinsicHeight());
        }
    }

    @LynxProp(name = "tab-indicator-height")
    public final void setTabIndicatorHeight(float f) {
        Drawable drawable;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable tabSelectedIndicator = c10725041g.getTabSelectedIndicator();
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            drawable = layerDrawable.getDrawable(0);
        } else {
            drawable = null;
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            int intrinsicWidth = gradientDrawable.getIntrinsicWidth();
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this.mContext");
            gradientDrawable.setSize(intrinsicWidth, C2294441Ekh.LIZ(lynxContext, f));
        }
        C10725041g c10725041g3 = this.mTabLayout;
        if (c10725041g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            c10725041g2 = c10725041g3;
        }
        c10725041g2.requestLayout();
    }

    @LynxProp(name = "tab-indicator-radius")
    public final void setTabIndicatorRadius(float f) {
        Drawable drawable;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable tabSelectedIndicator = c10725041g.getTabSelectedIndicator();
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            drawable = layerDrawable.getDrawable(0);
        } else {
            drawable = null;
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            Intrinsics.checkNotNullExpressionValue(this.mContext, "this.mContext");
            gradientDrawable.setCornerRadius(C2294441Ekh.LIZ(r1, f));
        }
        C10725041g c10725041g3 = this.mTabLayout;
        if (c10725041g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            c10725041g2 = c10725041g3;
        }
        c10725041g2.requestLayout();
    }

    @LynxProp(name = "tab-indicator-width")
    public final void setTabIndicatorWidth(float f) {
        Drawable drawable;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        C10725041g c10725041g = this.mTabLayout;
        C10725041g c10725041g2 = null;
        if (c10725041g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g = null;
        }
        Drawable tabSelectedIndicator = c10725041g.getTabSelectedIndicator();
        if ((tabSelectedIndicator instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) tabSelectedIndicator) != null) {
            drawable = layerDrawable.getDrawable(0);
        } else {
            drawable = null;
        }
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            Intrinsics.checkNotNullExpressionValue(this.mContext, "this.mContext");
            gradientDrawable.setSize((int) (C2294441Ekh.LIZIZ(r1) * (f / 375.0f)), gradientDrawable.getIntrinsicHeight());
        }
        C10725041g c10725041g3 = this.mTabLayout;
        if (c10725041g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
        } else {
            c10725041g2 = c10725041g3;
        }
        c10725041g2.requestLayout();
    }

    @LynxProp(name = "tab-padding-right")
    public final void setTabPaddingRight(int i) {
        Field declaredField;
        try {
            C10725041g c10725041g = this.mTabLayout;
            C10725041g c10725041g2 = null;
            if (c10725041g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g = null;
            }
            Class<? super Object> superclass = c10725041g.getClass().getSuperclass();
            if (superclass != null && (declaredField = superclass.getDeclaredField("slidingTabIndicator")) != null) {
                declaredField.setAccessible(true);
                C10725041g c10725041g3 = this.mTabLayout;
                if (c10725041g3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    c10725041g3 = null;
                }
                Object obj = declaredField.get(c10725041g3);
                if (obj != null) {
                    LinearLayout linearLayout = (LinearLayout) obj;
                    int paddingStart = linearLayout.getPaddingStart();
                    int paddingTop = linearLayout.getPaddingTop();
                    LynxContext mContext = this.mContext;
                    Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                    ViewCompat.setPaddingRelative(linearLayout, paddingStart, paddingTop, C2294441Ekh.LIZ(mContext, i), linearLayout.getPaddingBottom());
                    C10725041g c10725041g4 = this.mTabLayout;
                    if (c10725041g4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    } else {
                        c10725041g2 = c10725041g4;
                    }
                    c10725041g2.requestLayout();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.lyn43", "setabpad2ri", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @LynxProp(name = "tab-padding-left")
    public final void setTabPaddingLeft(int i) {
        Field declaredField;
        Method declaredMethod;
        try {
            C10725041g c10725041g = this.mTabLayout;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            if (c10725041g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g = null;
            }
            Class<? super Object> superclass = c10725041g.getClass().getSuperclass();
            if (superclass != null) {
                declaredField = superclass.getDeclaredField("contentInsetStart");
            } else {
                declaredField = null;
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
                C10725041g c10725041g2 = this.mTabLayout;
                if (c10725041g2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    c10725041g2 = null;
                }
                LynxContext mContext = this.mContext;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                declaredField.set(c10725041g2, Integer.valueOf(C2294441Ekh.LIZ(mContext, i)));
            }
            C10725041g c10725041g3 = this.mTabLayout;
            if (c10725041g3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g3 = null;
            }
            Class<? super Object> superclass2 = c10725041g3.getClass().getSuperclass();
            if (superclass2 != null && (declaredMethod = superclass2.getDeclaredMethod("applyModeAndGravity", new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                C10725041g c10725041g4 = this.mTabLayout;
                if (c10725041g4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                } else {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = c10725041g4;
                }
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
            }
            Result.m1866constructorimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.lyn43", "setabpad2lef", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @LynxProp(name = "tab-layout-gravity")
    public final void setTablayoutGravity(String gravity) {
        Class<? super Object> superclass;
        Field declaredField;
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = gravity.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iHashCode = lowerCase.hashCode();
        C10725041g c10725041g = null;
        if (iHashCode != -1364013995) {
            if (iHashCode != 3143043) {
                if (iHashCode == 3317767 && lowerCase.equals("left")) {
                    C10725041g c10725041g2 = this.mTabLayout;
                    if (c10725041g2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                        c10725041g2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = c10725041g2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                    }
                    C10725041g c10725041g3 = this.mTabLayout;
                    if (c10725041g3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    } else {
                        c10725041g = c10725041g3;
                    }
                    c10725041g.requestLayout();
                    return;
                }
                return;
            }
            if (!lowerCase.equals("fill")) {
                return;
            }
            C10725041g c10725041g4 = this.mTabLayout;
            if (c10725041g4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g4 = null;
            }
            c10725041g4.setTabMode(1);
            C10725041g c10725041g5 = this.mTabLayout;
            if (c10725041g5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g5 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = c10725041g5.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
            }
            C10725041g c10725041g6 = this.mTabLayout;
            if (c10725041g6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g6 = null;
            }
            c10725041g6.setTabGravity(0);
            C10725041g c10725041g7 = this.mTabLayout;
            if (c10725041g7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            } else {
                c10725041g = c10725041g7;
            }
            c10725041g.requestLayout();
            return;
        }
        if (!lowerCase.equals("center")) {
            return;
        }
        C10725041g c10725041g8 = this.mTabLayout;
        if (c10725041g8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g8 = null;
        }
        c10725041g8.setTabGravity(1);
        C10725041g c10725041g9 = this.mTabLayout;
        if (c10725041g9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            c10725041g9 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = c10725041g9.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = -1;
        }
        try {
            C10725041g c10725041g10 = this.mTabLayout;
            if (c10725041g10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g10 = null;
            }
            superclass = c10725041g10.getClass().getSuperclass();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.lyn43", "setab9gra3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (superclass != null && (declaredField = superclass.getDeclaredField("slidingTabIndicator")) != null) {
            declaredField.setAccessible(true);
            C10725041g c10725041g11 = this.mTabLayout;
            if (c10725041g11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g11 = null;
            }
            Object obj = declaredField.get(c10725041g11);
            if (obj != null) {
                LinearLayout linearLayout = (LinearLayout) obj;
                linearLayout.setGravity(17);
                linearLayout.getLayoutParams().width = -2;
                Result.m1866constructorimpl(Unit.INSTANCE);
                C10725041g c10725041g12 = this.mTabLayout;
                if (c10725041g12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                } else {
                    c10725041g = c10725041g12;
                }
                c10725041g.requestLayout();
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        int i2;
        if ((lynxBaseUI instanceof LynxUI) && (lynxBaseUI instanceof LynxTabbarItem)) {
            LynxTabbarItem lynxTabbarItem = (LynxTabbarItem) lynxBaseUI;
            lynxTabbarItem.setParent(this);
            this.mChildren.add(i, lynxBaseUI);
            C2200308cw c2200308cw = new C2200308cw(this.mContext);
            c2200308cw.setOverflow(lynxTabbarItem.getOverflow());
            c2200308cw.addView(((LynxUI) lynxBaseUI).getView());
            lynxTabbarItem.setCustomView(c2200308cw);
            this.customViewList.add(i, c2200308cw);
            if (lynxTabbarItem.getProps().containsKey("tag")) {
                this.mTag.put(Integer.valueOf(i), String.valueOf(lynxTabbarItem.getProps().get("tag")));
            }
            if (lynxTabbarItem.isSelect$x_element_fold_view_release()) {
                i2 = i;
            } else {
                i2 = 0;
            }
            updatedTabbarCustomView(i, i2);
            C10725041g c10725041g = this.mTabLayout;
            if (c10725041g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g = null;
            }
            lynxTabbarItem.markParent$x_element_fold_view_release(i, c10725041g);
        }
    }

    @LynxUIMethod
    public final void selectTab(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("success", Boolean.FALSE);
        if (params.hasKey("index")) {
            int i = params.getInt("index");
            if (i >= 0) {
                C10725041g c10725041g = this.mTabLayout;
                if (c10725041g == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    c10725041g = null;
                }
                if (i < c10725041g.getTabCount()) {
                    setCurrentSelectIndex(i);
                    javaOnlyMap.put("success", Boolean.TRUE);
                    if (callback != null) {
                        callback.invoke(0, javaOnlyMap);
                        return;
                    }
                    return;
                }
            }
            javaOnlyMap.put("msg", "index out of bounds");
            if (callback == null) {
                return;
            }
            callback.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.put("msg", "no index key");
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.google.android.material.tabs.TabLayout$Tab] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.google.android.material.tabs.TabLayout$Tab] */
    public final void updatedTabbarCustomView(int i, int i2) {
        View customView;
        View customView2;
        TabLayout.TabView tabView;
        TabLayout.TabView tabView2;
        TabLayout.Tab tab;
        int size = this.mChildren.size();
        while (i < size) {
            LynxBaseUI lynxBaseUI = this.mChildren.get(i);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C10725041g c10725041g = this.mTabLayout;
            View customView3 = null;
            if (c10725041g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                c10725041g = null;
            }
            ?? tabAt = c10725041g.getTabAt(i);
            objectRef.element = tabAt;
            if (tabAt == 0) {
                C10725041g c10725041g2 = this.mTabLayout;
                if (c10725041g2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    c10725041g2 = null;
                }
                ?? NewTab = c10725041g2.newTab();
                C10725041g c10725041g3 = this.mTabLayout;
                C10725041g c10725041g4 = c10725041g3;
                if (c10725041g3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                    c10725041g4 = 0;
                }
                c10725041g4.addTab(NewTab);
                objectRef.element = NewTab;
            }
            if (lynxBaseUI instanceof LynxTabbarItem) {
                ((LynxTabbarItem) lynxBaseUI).setTab((TabLayout.Tab) objectRef.element);
            }
            if (i2 == i && (tab = (TabLayout.Tab) objectRef.element) != null) {
                tab.select();
            }
            TabLayout.Tab tab2 = (TabLayout.Tab) objectRef.element;
            if (tab2 != null) {
                tab2.setCustomView(this.customViewList.get(i));
            }
            TabLayout.Tab tab3 = (TabLayout.Tab) objectRef.element;
            if (tab3 != null && (tabView2 = tab3.view) != null) {
                tabView2.setBackgroundColor(0);
            }
            LynxContext lynxContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(lynxContext, "this@LynxTabBarView.mContext");
            int iLIZ = C2294441Ekh.LIZ(lynxContext, this.mTabInterspaceDp);
            TabLayout.Tab tab4 = (TabLayout.Tab) objectRef.element;
            if (tab4 != null) {
                customView = tab4.getCustomView();
            } else {
                customView = null;
            }
            Intrinsics.checkNotNull(customView);
            TabLayout.Tab tab5 = (TabLayout.Tab) objectRef.element;
            if (tab5 != null) {
                customView2 = tab5.getCustomView();
            } else {
                customView2 = null;
            }
            Intrinsics.checkNotNull(customView2);
            int paddingTop = customView2.getPaddingTop();
            TabLayout.Tab tab6 = (TabLayout.Tab) objectRef.element;
            if (tab6 != null) {
                customView3 = tab6.getCustomView();
            }
            Intrinsics.checkNotNull(customView3);
            ViewCompat.setPaddingRelative(customView, iLIZ, paddingTop, iLIZ, customView3.getPaddingBottom());
            TabLayout.Tab tab7 = (TabLayout.Tab) objectRef.element;
            if (tab7 != null && (tabView = tab7.view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tabView, new ACListenerS60S0200000_49(this, objectRef, 6));
                i++;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: updatedTabbarCustomView$lambda-3, reason: not valid java name */
    public static final void m562updatedTabbarCustomView$lambda3(LynxTabBarView this$0, Ref.ObjectRef tabAti, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tabAti, "$tabAti");
        InterfaceC2294541Ekr interfaceC2294541Ekr = this$0.mTabClickListenerListener;
        if (interfaceC2294541Ekr != null) {
            T t2 = tabAti.element;
            Intrinsics.checkNotNull(t2);
            interfaceC2294541Ekr.LIZ((TabLayout.Tab) t2);
        }
    }
}
