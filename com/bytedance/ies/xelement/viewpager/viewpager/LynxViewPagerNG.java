package com.bytedance.ies.xelement.viewpager.viewpager;

import X.C1ASZ;
import X.C2183851ASe;
import X.C2294001Ejz;
import X.InterfaceC2183821ASb;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.ies.xelement.viewpager.viewpager.LynxViewPagerNG;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxViewPagerNG extends BaseLynxViewPager<C1ASZ, C2183851ASe> {
    public static final C2294001Ejz Companion = new Object() { // from class: X.1Ejz
    };
    public boolean mDistinguishTapSwap;
    public boolean mDragged;
    public boolean mDraggingDetectedByDraggingAndActionUp;
    public int mIndexSelectedWhileIdle;
    public int mInitialSelectIndex;
    public float mLastOffset;
    public boolean mSinglePageTouch;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() throws Resources.NotFoundException {
        super.onNodeReload();
        getMPager().a.setCurrentItem(0, false);
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void initViewPagerChangeListener() {
        getMPager().getMViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1Ejv
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View] */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            LynxViewPagerNG lynxViewPagerNG = this.a;
                            if (lynxViewPagerNG.mSinglePageTouch) {
                                lynxViewPagerNG.getMPager().setAllowHorizontalGesture(false);
                            }
                            if (this.a.isEnableScrollMonitor()) {
                                this.a.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(this.a.getView(), this.a.getTagName(), this.a.getScrollMonitorTag()));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LynxViewPagerNG lynxViewPagerNG2 = this.a;
                    lynxViewPagerNG2.mDragged = true;
                    lynxViewPagerNG2.mDraggingDetectedByDraggingAndActionUp = true;
                    if (!lynxViewPagerNG2.isEnableScrollMonitor()) {
                        return;
                    }
                    this.a.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(this.a.getView(), this.a.getTagName(), this.a.getScrollMonitorTag()));
                    return;
                }
                LynxViewPagerNG lynxViewPagerNG3 = this.a;
                if (lynxViewPagerNG3.mSinglePageTouch) {
                    lynxViewPagerNG3.getMPager().setAllowHorizontalGesture(true);
                }
                if (this.a.isEnableScrollMonitor()) {
                    this.a.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(this.a.getView(), this.a.getTagName(), this.a.getScrollMonitorTag()));
                }
                if (this.a.getMEnableChangeEvent()) {
                    LynxViewPagerNG lynxViewPagerNG4 = this.a;
                    if (lynxViewPagerNG4.mIndexSelectedWhileIdle != lynxViewPagerNG4.getMPager().getMViewPager().getCurrentItem()) {
                        LynxViewPagerNG lynxViewPagerNG5 = this.a;
                        lynxViewPagerNG5.mIndexSelectedWhileIdle = lynxViewPagerNG5.getMPager().getMViewPager().getCurrentItem();
                        LynxViewPagerNG lynxViewPagerNG6 = this.a;
                        lynxViewPagerNG6.sendTabChangeEvent("", lynxViewPagerNG6.mIndexSelectedWhileIdle, "");
                    }
                }
                this.a.mDragged = false;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                this.a.recognizeGestureWhenScroll(f);
                if (this.a.getMEnableOffsetChangeEvent()) {
                    String str = String.format(Locale.ENGLISH, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i + f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                    if (Intrinsics.areEqual(str, this.a.getMCurrentOffset())) {
                        return;
                    }
                    this.a.setMCurrentOffset(str);
                    this.a.sendOffsetChangeEvent(str);
                }
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() throws Resources.NotFoundException {
        int i;
        PagerAdapter adapter;
        super.onNodeReady();
        if (this.mFirstRender && (i = this.mInitialSelectIndex) != -1 && i >= 0 && (adapter = getMPager().getMViewPager().getAdapter()) != null && i < adapter.getCount()) {
            getMPager().setCurrentSelectIndex(this.mInitialSelectIndex);
            this.mIndexSelectedWhileIdle = getMPager().getMViewPager().getCurrentItem();
        }
        this.mFirstRender = false;
    }

    @LynxProp(defaultBoolean = true, name = "android-distinguish-swipe-tap")
    public final void setDistinguishSwipeTap(boolean z) {
        this.mDistinguishTapSwap = z;
    }

    @LynxProp(name = "initial-select-index")
    public final void setInitialSelect(int i) {
        this.mInitialSelectIndex = i;
    }

    @LynxProp(name = "single-page-touch")
    public final void setSinglePageTouch(boolean z) {
        this.mSinglePageTouch = z;
    }

    @LynxProp(name = "enable-scroll")
    public final void setEnableScroll(boolean z) {
        getMPager().setAllowHorizontalGesture(z);
    }

    public LynxViewPagerNG(LynxContext lynxContext) {
        super(lynxContext);
        this.mDistinguishTapSwap = true;
        this.mInitialSelectIndex = -1;
    }

    public final void recognizeGestureWhenScroll(float f) {
        if (this.mDistinguishTapSwap && this.mLastOffset != f) {
            recognizeGesturere();
            this.mLastOffset = f;
        }
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void selectIndexIsSet(int i) {
        if (this.mIndexSelectedWhileIdle != i) {
            this.mIndexSelectedWhileIdle = i;
            sendTabChangeEvent("", i, "");
        }
    }

    @LynxProp(defaultBoolean = false, name = "android-always-overscroll")
    public final void setAndroidAlwaysOverscroll(boolean z) {
        getMPager().setViewPagerOverScrollMode(z);
    }

    @LynxProp(name = "android-force-can-scroll")
    public final void setForceCanScroll(boolean z) {
        getMPager().setForceCanScroll(z);
    }

    @LynxProp(name = "page-change-animation")
    public final void setPageChangeAnimation(boolean z) {
        getMPager().setPagerChangeAnimation(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2183851ASe createView(Context context) {
        if (context == null) {
            return null;
        }
        setMPager(new C2183851ASe(context));
        initListener(context);
        return getMPager();
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void initListener(Context context) {
        super.initListener(context);
        getMPager().getMViewPager().setMTouchHandler(new InterfaceC2183821ASb() { // from class: X.1Ejx
            @Override // X.InterfaceC2183821ASb
            public final void onTouch(MotionEvent motionEvent) {
                Integer numValueOf;
                if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
                    if (numValueOf.intValue() == 1) {
                        LynxViewPagerNG lynxViewPagerNG = this.LIZ;
                        if (lynxViewPagerNG.mDraggingDetectedByDraggingAndActionUp) {
                            lynxViewPagerNG.sendTabWillChangeEvent(lynxViewPagerNG.getMPager().getMViewPager().getCurrentItem(), true);
                        }
                        this.LIZ.mDraggingDetectedByDraggingAndActionUp = false;
                        return;
                    }
                    if (numValueOf.intValue() != 3) {
                        return;
                    }
                    LynxViewPagerNG lynxViewPagerNG2 = this.LIZ;
                    if (lynxViewPagerNG2.mDraggingDetectedByDraggingAndActionUp) {
                        lynxViewPagerNG2.sendTabWillChangeEvent(lynxViewPagerNG2.getMPager().getMViewPager().getCurrentItem(), true);
                    }
                    this.LIZ.mDraggingDetectedByDraggingAndActionUp = false;
                }
            }
        });
    }

    public final void sendOffsetChangeEvent(String offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "offsetchange");
        lynxDetailEvent.addDetail("offset", offset);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(int i) {
        super.setOverflow(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        getMPager().setClipChildren(z);
        getMPager().getMViewPager().setClipChildren(z);
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public String handleFormatStr(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        String str = String.format(Locale.ENGLISH, format, Arrays.copyOf(new Object[]{args}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void addPagerChildItem(LynxViewpagerItem child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        C2183851ASe mPager = getMPager();
        mPager.getClass();
        mPager.setMChanged(true);
        if (mPager.getMTabLayout() != null && Intrinsics.areEqual(mPager.I, Boolean.TRUE)) {
            i--;
        }
        if (i >= 0 && i <= mPager.getMPendingChildren().size()) {
            mPager.getMPendingChildren().add(i, child);
        } else {
            mPager.getMPendingChildren().add(child);
        }
    }

    public final void sendTabWillChangeEvent(int i, boolean z) {
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "willchange");
        lynxDetailEvent.addDetail("isDragged", Boolean.valueOf(z));
        lynxDetailEvent.addDetail("index", Integer.valueOf(i));
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    @LynxUIMethod
    public final void setDragGesture(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("success", Boolean.FALSE);
        if (params.hasKey("canDrag")) {
            setAllowHorizontalGesture(params.getBoolean("canDrag"));
        }
        if (callback != null) {
            callback.invoke(0, javaOnlyMap);
        }
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    @LynxUIMethod
    public void selectTab(ReadableMap params, Callback callback) throws Resources.NotFoundException {
        PagerAdapter adapter;
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("success", Boolean.FALSE);
        if (params.hasKey("index")) {
            int i = params.getInt("index");
            if (i >= 0 && (adapter = getMPager().getMViewPager().getAdapter()) != null && i < adapter.getCount()) {
                sendTabWillChangeEvent(i, false);
                if (params.hasKey("smooth")) {
                    boolean z = params.getBoolean("smooth", true);
                    getMPager().a.setCurrentItem(i, z);
                    if (!z && this.mIndexSelectedWhileIdle != getMPager().getMViewPager().getCurrentItem()) {
                        int currentItem = getMPager().getMViewPager().getCurrentItem();
                        this.mIndexSelectedWhileIdle = currentItem;
                        sendTabChangeEvent("", currentItem, "");
                    }
                } else {
                    getMPager().a.setCurrentItem(i, true);
                }
                javaOnlyMap.put("success", Boolean.TRUE);
                if (callback != null) {
                    callback.invoke(0, javaOnlyMap);
                    return;
                }
                return;
            }
            javaOnlyMap.put("msg", "index out of bounds");
            if (callback == null) {
                return;
            }
            callback.invoke(4, javaOnlyMap);
            return;
        }
        javaOnlyMap.put("msg", "no index key");
        if (callback == null) {
            return;
        }
        callback.invoke(4, javaOnlyMap);
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void sendTabChangeEvent(String tag, int i, String scene) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "change");
        lynxDetailEvent.addDetail("isDragged", Boolean.valueOf(this.mDragged));
        lynxDetailEvent.addDetail("index", Integer.valueOf(i));
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }
}
