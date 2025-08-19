package com.bytedance.ies.xelement.viewpager.viewpager;

import X.AbstractC2294401Ekd;
import X.C1ASX;
import X.C2294441Ekh;
import X.C2294561Ekt;
import X.InterfaceC1904890zYq;
import X.InterfaceC2183831ASc;
import X.InterfaceC2294551Eks;
import X.InterfaceC2294571Eku;
import Y.ARunnableS385S0100000_49;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.PatchFinishListener;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public abstract class BaseLynxViewPager<K extends C1ASX, T extends AbstractC2294401Ekd<K>> extends UISimpleView<T> implements PatchFinishListener {
    public static final C2294561Ekt Companion = new Object() { // from class: X.1Ekt
    };
    public TabLayout.Tab mClickedTab;
    public String mCurrentOffset;
    public boolean mEnableChangeEvent;
    public boolean mEnableOffsetChangeEvent;
    public boolean mEnableTabBarCellAppear;
    public boolean mEnableTabBarCellDisappear;
    public boolean mFirstSelected;
    public boolean mIsKeepItemView;
    public TabLayout.OnTabSelectedListener mOnTabSelectedListener;
    public T mPager;

    public abstract void addPagerChildItem(LynxViewpagerItem lynxViewpagerItem, int i);

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public abstract T createView(Context context);

    public abstract void initViewPagerChangeListener();

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    public void selectIndexIsSet(int i) {
    }

    @LynxUIMethod
    public abstract void selectTab(ReadableMap readableMap, Callback callback);

    public abstract void sendTabChangeEvent(String str, int i, String str2);

    public final TabLayout.Tab getMClickedTab() {
        return this.mClickedTab;
    }

    public final String getMCurrentOffset() {
        return this.mCurrentOffset;
    }

    public final boolean getMEnableChangeEvent() {
        return this.mEnableChangeEvent;
    }

    public final boolean getMEnableOffsetChangeEvent() {
        return this.mEnableOffsetChangeEvent;
    }

    public final boolean getMEnableTabBarCellAppear() {
        return this.mEnableTabBarCellAppear;
    }

    public final boolean getMEnableTabBarCellDisappear() {
        return this.mEnableTabBarCellDisappear;
    }

    public final boolean getMFirstSelected() {
        return this.mFirstSelected;
    }

    public final boolean getMIsKeepItemView() {
        return this.mIsKeepItemView;
    }

    private final void initPagerListener() {
        initViewPagerChangeListener();
        getMPager().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: X.1Ek3
            public final /* synthetic */ BaseLynxViewPager<K, T> a;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
            }

            {
                this.a = this;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                TimonTransmit.android_view_View_post(this.a.getMPager(), new ARunnableS385S0100000_49(this.a, 7));
            }
        });
    }

    public T getMPager() {
        T t2 = this.mPager;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPager");
        return null;
    }

    private final void initGestureListener() {
        getMPager().getMViewPager().setMInterceptTouchEventListener(new InterfaceC2183831ASc(this) { // from class: X.1Ek0
            public final /* synthetic */ BaseLynxViewPager<K, T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2183831ASc
            public final void LIZ(boolean z) {
                LynxContext lynxContext;
                if (z && (lynxContext = this.LIZ.getLynxContext()) != null) {
                    lynxContext.onGestureRecognized();
                }
            }
        });
    }

    private final void initTabListener() {
        this.mOnTabSelectedListener = new TabLayout.OnTabSelectedListener(this) { // from class: X.1Ekf
            public final /* synthetic */ BaseLynxViewPager<K, T> a;

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab tab) {
            }

            {
                this.a = this;
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab tab) {
                View customView;
                TextView textView;
                if (tab != null && (customView = tab.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.text1)) != null) {
                    this.a.getMPager().setUnSelectedTextStyle(textView);
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab tab) {
                View customView;
                TextView textView;
                String str;
                if (tab != null && (customView = tab.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.text1)) != null) {
                    BaseLynxViewPager<K, T> baseLynxViewPager = this.a;
                    baseLynxViewPager.getMPager().setSelectedTextStyle(textView);
                    if (baseLynxViewPager.getMEnableChangeEvent()) {
                        String string = textView.getText().toString();
                        int iFindTabIndex = baseLynxViewPager.findTabIndex(baseLynxViewPager.getMPager().getMTabLayout(), tab);
                        if (baseLynxViewPager.getMFirstSelected()) {
                            str = "";
                        } else if (baseLynxViewPager.getMClickedTab() == tab) {
                            str = "click";
                        } else {
                            str = "slide";
                        }
                        baseLynxViewPager.sendTabChangeEvent(string, iFindTabIndex, str);
                        baseLynxViewPager.setMFirstSelected(false);
                    }
                }
                this.a.setMClickedTab(null);
            }
        };
        getMPager().setTabSelectedListener$x_element_fold_view_release(this.mOnTabSelectedListener);
        getMPager().setTabClickListenerListener(new InterfaceC2294551Eks(this) { // from class: X.1Ekk
            public final /* synthetic */ BaseLynxViewPager<K, T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2294551Eks
            public final void LIZ(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.LIZ.setMClickedTab(tab);
            }
        });
    }

    public final void notifyDefaultTabSelected() {
        Integer numValueOf;
        int iIntValue;
        TabLayout mTabLayout = getMPager().getMTabLayout();
        TabLayout.Tab tabAt = null;
        if (mTabLayout != null) {
            numValueOf = Integer.valueOf(mTabLayout.getSelectedTabPosition());
        } else {
            numValueOf = null;
        }
        TabLayout mTabLayout2 = getMPager().getMTabLayout();
        if (mTabLayout2 != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            tabAt = mTabLayout2.getTabAt(iIntValue);
        }
        TabLayout.OnTabSelectedListener onTabSelectedListener = this.mOnTabSelectedListener;
        if (onTabSelectedListener != null) {
            onTabSelectedListener.onTabSelected(tabAt);
        }
    }

    @Override // com.lynx.tasm.behavior.PatchFinishListener
    public void onPatchFinish() throws Throwable {
        if (getMPager().getMChanged()) {
            AbstractC2294401Ekd mPager = getMPager();
            if (mPager.f) {
                mPager.f = false;
                ((ArrayList) mPager.g).clear();
                ((ArrayList) mPager.g).addAll(mPager.h);
                mPager.d.notifyDataSetChanged();
                mPager.LJFF();
            }
            selectIndexIsSet(getMPager().getMViewPager().getCurrentItem());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void layoutChildren() {
        int size = this.mChildren.size();
        for (int i = 0; i < size; i++) {
            LynxBaseUI lynxBaseUI = this.mChildren.get(i);
            if (this.mIsKeepItemView || !(lynxBaseUI instanceof LynxUI) || ViewCompat.isAttachedToWindow(((LynxUI) lynxBaseUI).getView())) {
                if (!needCustomLayout()) {
                    if (lynxBaseUI instanceof LynxUI) {
                        lynxBaseUI.layout();
                    }
                } else if (lynxBaseUI instanceof UIGroup) {
                    ((UIGroup) lynxBaseUI).layoutChildren();
                }
            }
        }
    }

    public final void setMClickedTab(TabLayout.Tab tab) {
        this.mClickedTab = tab;
    }

    public final void setMEnableChangeEvent(boolean z) {
        this.mEnableChangeEvent = z;
    }

    public final void setMEnableOffsetChangeEvent(boolean z) {
        this.mEnableOffsetChangeEvent = z;
    }

    public final void setMEnableTabBarCellAppear(boolean z) {
        this.mEnableTabBarCellAppear = z;
    }

    public final void setMEnableTabBarCellDisappear(boolean z) {
        this.mEnableTabBarCellDisappear = z;
    }

    public final void setMFirstSelected(boolean z) {
        this.mFirstSelected = z;
    }

    public final void setMIsKeepItemView(boolean z) {
        this.mIsKeepItemView = z;
    }

    @LynxProp(name = "allow-horizontal-gesture")
    public final void setAllowHorizontalGesture(boolean z) {
        getMPager().setAllowHorizontalGesture(z);
    }

    @LynxProp(name = "border-height")
    public final void setBorderHeight(float f) throws Throwable {
        getMPager().setBorderHeight(f);
    }

    @LynxProp(name = "border-width")
    public final void setBorderWidth(float f) throws Throwable {
        getMPager().setBorderWidth(f);
    }

    public final void setMCurrentOffset(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mCurrentOffset = str;
    }

    public void setMPager(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.mPager = t2;
    }

    @LynxProp(name = "selected-text-size")
    public final void setSelectedTextSize(float f) {
        getMPager().setSelectedTextSize(f);
    }

    @LynxProp(name = "tabbar-drag")
    public final void setTabBarDragEnable(boolean z) {
        getMPager().setTabBarDragEnable(z);
    }

    @LynxProp(name = "tab-indicator-height")
    public final void setTabIndicatorHeight(float f) throws Throwable {
        getMPager().setTabIndicatorHeight(f);
    }

    @LynxProp(name = "tab-indicator-radius")
    public final void setTabIndicatorRadius(float f) throws Throwable {
        getMPager().setTabIndicatorRadius(f);
    }

    @LynxProp(name = "tab-indicator-width")
    public final void setTabIndicatorWidth(float f) throws Throwable {
        getMPager().setTabIndicatorWidth(f);
    }

    @LynxProp(name = "tab-inter-space")
    public final void setTabInterspace(float f) {
        getMPager().setTabInterspace(f);
    }

    @LynxProp(name = "tab-padding-bottom")
    public final void setTabPaddingBottom(int i) throws Throwable {
        getMPager().setTabPaddingBottom(i);
    }

    @LynxProp(name = "tab-padding-left")
    public final void setTabPaddingLeft(int i) throws Throwable {
        getMPager().setTabPaddingStart(i);
    }

    @LynxProp(name = "tab-padding-right")
    public final void setTabPaddingRight(int i) throws Throwable {
        getMPager().setTabPaddingEnd(i);
    }

    @LynxProp(name = "tab-padding-top")
    public final void setTabPaddingTop(int i) throws Throwable {
        getMPager().setTabPaddingTop(i);
    }

    @LynxProp(name = "unselected-text-size")
    public final void setUnSelectedTextSize(float f) {
        getMPager().setUnSelectedTextSize(f);
    }

    public BaseLynxViewPager(LynxContext lynxContext) {
        super(lynxContext);
        this.mEnableOffsetChangeEvent = true;
        this.mFirstSelected = true;
        this.mCurrentOffset = "";
    }

    public void initListener(Context context) {
        initGestureListener();
        initTabListener();
        initPagerListener();
    }

    @LynxProp(name = "border-color")
    public final void setBorderLineColor(String color) throws Throwable {
        Intrinsics.checkNotNullParameter(color, "color");
        getMPager().setBorderLineColor(color);
    }

    @LynxProp(name = "keep-item-view")
    public final void setKeepItemView(boolean z) throws Resources.NotFoundException {
        this.mIsKeepItemView = z;
        getMPager().setKeepItemView(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) throws Throwable {
        super.setLynxDirection(i);
        getMPager().setLynxDirection(i);
    }

    @LynxProp(name = "selected-text-color")
    public final void setSelectedTextColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        getMPager().setSelectedTextColor(color);
    }

    @LynxProp(name = "tab-height")
    public final void setTabHeight(float f) {
        getMPager().LIZLLL(f, false);
    }

    @LynxProp(name = "tab-height-rpx")
    public final void setTabHeightRpx(float f) {
        getMPager().LIZLLL(f, true);
    }

    @LynxProp(name = "tab-indicator-color")
    public final void setTabIndicatorColor(String color) throws Throwable {
        Intrinsics.checkNotNullParameter(color, "color");
        getMPager().setSelectedTabIndicatorColor(color);
    }

    @LynxProp(name = "tabbar-background")
    public final void setTabbarBackground(String color) throws Throwable {
        Intrinsics.checkNotNullParameter(color, "color");
        getMPager().setTabbarBackground(color);
    }

    @LynxProp(name = "tab-layout-gravity")
    public final void setTablayoutGravity(String gravity) throws Throwable {
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        getMPager().setTablayoutGravity(gravity);
    }

    @LynxProp(name = "text-bold-mode")
    public final void setTextBoldMode(String boldMode) {
        Intrinsics.checkNotNullParameter(boldMode, "boldMode");
        getMPager().setTextBold(boldMode);
    }

    @LynxProp(name = "unselected-text-color")
    public final void setUnSelectedTextColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        getMPager().setUnSelectedTextColor(color);
    }

    @LynxProp(name = "background")
    public final void setBackground(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        getMPager().setBackgroundColor(C2294441Ekh.LIZLLL(color));
    }

    @LynxProp(name = "hide-indicator")
    public final void setIndicatorVisibility(String bool) {
        TabLayout mTabLayout;
        Intrinsics.checkNotNullParameter(bool, "bool");
        if (Intrinsics.areEqual(bool, "true") && (mTabLayout = getMPager().getMTabLayout()) != null) {
            mTabLayout.setSelectedTabIndicator((Drawable) null);
        }
    }

    @LynxProp(name = "select-index")
    public final void setSelect(int i) throws Resources.NotFoundException {
        PagerAdapter adapter;
        TabLayout mTabLayout = getMPager().getMTabLayout();
        if (mTabLayout != null && mTabLayout.getSelectedTabPosition() == i) {
            return;
        }
        if (i >= 0 && (adapter = getMPager().getMViewPager().getAdapter()) != null && i < adapter.getCount()) {
            getMPager().setCurrentSelectIndex(i);
        }
        getMPager().setSelectedIndex(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableChangeEvent = true;
            this.mEnableTabBarCellAppear = map.containsKey("tabbarcellappear");
            boolean zContainsKey = map.containsKey("tabbarcelldisappear");
            this.mEnableTabBarCellDisappear = zContainsKey;
            if (this.mEnableTabBarCellAppear || zContainsKey) {
                final AbstractC2294401Ekd mPager = getMPager();
                int sign = getSign();
                InterfaceC2294571Eku interfaceC2294571Eku = new InterfaceC2294571Eku(this) { // from class: X.1Ekl
                    public final /* synthetic */ BaseLynxViewPager<K, T> LIZ;

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC2294571Eku
                    public final void LIZ(int i, String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        this.LIZ.sendTabBarExposureEvent(i, type);
                    }
                };
                mPager.getClass();
                if (!mPager.D) {
                    DisplayMetrics realScreenDisplayMetrics = DisplayMetricsHolder.getRealScreenDisplayMetrics(mPager.getContext());
                    mPager.B.set(0, 0, realScreenDisplayMetrics.widthPixels, realScreenDisplayMetrics.heightPixels);
                    mPager.E = sign;
                    mPager.F = interfaceC2294571Eku;
                    mPager.G = "tabbarcellappear";
                    mPager.H = "tabbarcelldisappear";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(mPager.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: X.1Ekn
                        @Override // android.view.ViewTreeObserver.OnDrawListener
                        public final void onDraw() {
                            AbstractC2294401Ekd this$0 = mPager;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.LIZJ();
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(mPager.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1Eko
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            AbstractC2294401Ekd this$0 = mPager;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.LIZJ();
                        }
                    });
                    mPager.D = true;
                }
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) throws Throwable {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
            child.setParent(null);
            if (child instanceof LynxViewpagerItem) {
                LynxViewpagerItem lynxViewpagerItem = (LynxViewpagerItem) child;
                if (lynxViewpagerItem.getProps().hasKey("tag")) {
                    AbstractC2294401Ekd mPager = getMPager();
                    String tag = lynxViewpagerItem.getTag$x_element_fold_view_release();
                    mPager.getClass();
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    if (tag.length() != 0) {
                        if (((ArrayList) mPager.i).contains(tag)) {
                            ((ArrayList) mPager.i).remove(tag);
                        }
                        if (((ArrayList) mPager.i).size() > 0) {
                            mPager.LIZIZ(null);
                        }
                    }
                }
                AbstractC2294401Ekd mPager2 = getMPager();
                mPager2.getClass();
                mPager2.f = true;
                ((ArrayList) mPager2.h).remove(lynxViewpagerItem);
                return;
            }
            if (child instanceof LynxTabBarView) {
                AbstractC2294401Ekd mPager3 = getMPager();
                TabLayout tabLayout = ((LynxTabBarView) child).getTabLayout();
                mPager3.getClass();
                if (tabLayout == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mPager3, tabLayout);
                return;
            }
            LLog.e("LynxViewPager", "x-viewpager's child illegal, please check behaviors or child tag");
        }
    }

    public final int findTabIndex(TabLayout tabLayout, TabLayout.Tab tab) {
        TabLayout.Tab tabAt;
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tabLayout != null) {
            int tabCount = tabLayout.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                if (tabLayout != null && (tabAt = tabLayout.getTabAt(i)) != null && tabAt == tab) {
                    return i;
                }
            }
        }
        return 0;
    }

    public String handleFormatStr(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        String str = String.format(format, Arrays.copyOf(new Object[]{args}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    public final void sendTabBarExposureEvent(int i, String str) {
        if (Intrinsics.areEqual(str, "tabbarcellappear") || Intrinsics.areEqual(str, "tabbarcelldisappear")) {
            EventEmitter eventEmitter = getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
            lynxDetailEvent.addDetail("position", Integer.valueOf(i));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, final int i) throws Throwable {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.add(i, child);
            child.setParent(this);
            if (child instanceof LynxViewpagerItem) {
                LynxViewpagerItem lynxViewpagerItem = (LynxViewpagerItem) child;
                if (lynxViewpagerItem.getProps().hasKey("tag")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("insertChild: at ");
                    sb.append(i);
                    sb.append(" with tag = ");
                    sb.append(lynxViewpagerItem.getTag$x_element_fold_view_release());
                    LLog.i("LynxViewPager", StringBuilderCache.release(sb));
                    AbstractC2294401Ekd mPager = getMPager();
                    String tag = lynxViewpagerItem.getTag$x_element_fold_view_release();
                    mPager.getClass();
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ((ArrayList) mPager.i).add(tag);
                    if (tag.length() > 0) {
                        mPager.LIZIZ(null);
                    }
                    lynxViewpagerItem.setPropChaneListener$x_element_fold_view_release(new InterfaceC1904890zYq(this) { // from class: X.1Ekg
                        public final /* synthetic */ BaseLynxViewPager<K, T> LIZ;

                        @Override // X.InterfaceC1904890zYq
                        public final void LIZ(String tag2) throws Throwable {
                            Intrinsics.checkNotNullParameter(tag2, "tag");
                            AbstractC2294401Ekd mPager2 = this.LIZ.getMPager();
                            int i2 = i;
                            mPager2.getClass();
                            List<String> list = mPager2.i;
                            if (mPager2.b != null) {
                                i2--;
                            }
                            ((ArrayList) list).set(i2, tag2);
                            mPager2.d.notifyDataSetChanged();
                            mPager2.LJFF();
                        }

                        {
                            this.LIZ = this;
                        }
                    });
                }
                addPagerChildItem(lynxViewpagerItem, i);
                return;
            }
            if (child instanceof LynxTabBarView) {
                getMPager().setTabBarElementAdded(true);
                getMPager().setTabLayout((LynxTabBarView) child);
            } else {
                LLog.e("LynxViewPager", "x-viewpager's child illegal, please check behaviors or child tag");
            }
        }
    }
}
