package com.bytedance.ies.xelement.banner;

import X.C2291921Egd;
import X.C2291931Ege;
import X.C2291981Egj;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes46.dex */
public class LynxSwiperView extends UISimpleView<C2291921Egd> {
    public static final C2291981Egj Companion = new Object() { // from class: X.1Egj
    };
    public int mCurrentPosition;
    public boolean mEnableChangeEvent;
    public boolean mEnableScrollEnd;
    public boolean mEnableScrollStart;
    public boolean mEnableTransitionEvent;

    public boolean enableBannerCircularFix() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityDirectionVertical() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityHostUI() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isScrollable() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getAccessibilityHostView() {
        return ((C2291921Egd) this.mView).A;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        super.onNodeReload();
        ((C2291921Egd) this.mView).LJI(0);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() throws Resources.NotFoundException {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        this.mView.setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
        ((C2291921Egd) this.mView).y = getWidth();
        ((C2291921Egd) this.mView).LJII();
    }

    @LynxProp(defaultInt = 0, name = "current")
    public final void setCurrentIndex(int i) {
        ((C2291921Egd) this.mView).LJI(i);
    }

    @LynxProp(defaultInt = LivePhotoEditExperiments.DEFAULT, name = "duration")
    public final void setDuration(int i) {
        ((C2291921Egd) this.mView).f = i;
    }

    @LynxProp(defaultBoolean = true, name = "hideshadow")
    public final void setHideShadow(boolean z) {
        ((C2291921Egd) this.mView).r = z;
    }

    @LynxProp(defaultBoolean = false, name = "indicator-dots")
    public final void setIndicator(boolean z) {
        ((C2291921Egd) this.mView).n = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxSwiperView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(defaultBoolean = false, name = "autoplay")
    public final void setAutoPlay(boolean z) {
        C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
        c2291921Egd.p = z;
        c2291921Egd.LJIIIIZZ();
    }

    @LynxProp(name = "end-margin")
    public final void setEndMargin(Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        ((C2291921Egd) this.mView).k = dynamicToPxValue(margin);
    }

    @LynxProp(defaultInt = 5000, name = "interval")
    public final void setInterval(int i) {
        C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
        c2291921Egd.e = i;
        c2291921Egd.LJIIIIZZ();
    }

    @LynxProp(name = "item-width")
    public final void setItemWidth(Dynamic itemWidth) {
        Intrinsics.checkNotNullParameter(itemWidth, "itemWidth");
        ((C2291921Egd) this.mView).l = dynamicToPxValue(itemWidth);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(int i) {
        super.setOverflow(i);
        ((C2291921Egd) this.mView).setOverflow(i);
    }

    @LynxProp(name = "start-margin")
    public final void setStartMargin(Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        ((C2291921Egd) this.mView).j = dynamicToPxValue(margin);
    }

    @LynxProp(defaultBoolean = false, name = "touchable")
    public final void setTouchable(boolean z) {
        C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
        c2291921Egd.q = z;
        BannerViewPager bannerViewPager = c2291921Egd.A;
        if (bannerViewPager != null) {
            bannerViewPager.setScrollable(z);
        }
    }

    @LynxProp(name = "indicator-active-color")
    public final void setIndicatorActiveColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            ((C2291921Egd) this.mView).u = ColorUtils.parse(color);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.LynxSwiperView", "setIndicatorActiveColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(name = "indicator-color")
    public final void setIndicatorColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            ((C2291921Egd) this.mView).v = ColorUtils.parse(color);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.LynxSwiperView", "setIndicatorColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(name = "hardware_texture")
    public final void setRenderHardwareTexture(boolean z) {
        if (z) {
            ((C2291921Egd) this.mView).setLayerTextureType(2);
        } else {
            ((C2291921Egd) this.mView).setLayerTextureType(0);
        }
    }

    @LynxProp(name = "shadow-color")
    public final void setShadowColor(String shadowColor) {
        Intrinsics.checkNotNullParameter(shadowColor, "shadowColor");
        try {
            ((C2291921Egd) this.mView).f4838t = ColorUtils.parse(shadowColor);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.LynxSwiperView", "setShadowColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxProp(defaultBoolean = true, name = "smooth-scroll")
    public final void setSmoothScroll(boolean z) throws Resources.NotFoundException {
        C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
        c2291921Egd.s = z;
        c2291921Egd.LJFF(c2291921Egd.g, c2291921Egd.h, c2291921Egd.i, c2291921Egd.f4837m);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2291921Egd createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LynxFeatureCounter.count(60, this.mContext.getInstanceId());
        LynxError lynxError = new LynxError(220101, "A legacy x-swiper is created, please use the new x-swiper instead.", "Please check the official Lynx documentation to enable the `useNewSwiper` config", "error");
        lynxError.setLogBoxOnly(true);
        getLynxContext().handleLynxError(lynxError);
        C2291921Egd c2291921Egd = new C2291921Egd(context);
        c2291921Egd.setTwoItemCircularSwipe(enableBannerCircularFix());
        c2291921Egd.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1Efr
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                LynxSwiperView lynxSwiperView = this.a;
                lynxSwiperView.mCurrentPosition = i;
                if (lynxSwiperView.mEnableChangeEvent) {
                    EventEmitter eventEmitter = lynxSwiperView.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "change");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(i));
                    eventEmitter.sendCustomEvent(lynxDetailEvent);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    this.a.recognizeGesturere();
                }
                LynxSwiperView lynxSwiperView = this.a;
                if (lynxSwiperView.mEnableScrollStart && i == 1) {
                    EventEmitter eventEmitter = lynxSwiperView.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "scrollstart");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(this.a.mCurrentPosition));
                    eventEmitter.sendCustomEvent(lynxDetailEvent);
                }
                LynxSwiperView lynxSwiperView2 = this.a;
                if (lynxSwiperView2.mEnableScrollEnd && i == 0) {
                    EventEmitter eventEmitter2 = lynxSwiperView2.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent2 = new LynxDetailEvent(this.a.getSign(), "scrollend");
                    lynxDetailEvent2.addDetail("current", Integer.valueOf(this.a.mCurrentPosition));
                    eventEmitter2.sendCustomEvent(lynxDetailEvent2);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                LynxSwiperView lynxSwiperView = this.a;
                if (lynxSwiperView.mEnableTransitionEvent) {
                    EventEmitter eventEmitter = lynxSwiperView.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "transition");
                    lynxDetailEvent.addDetail("current", Integer.valueOf(i));
                    lynxDetailEvent.addDetail("positionOffset", Float.valueOf(f));
                    lynxDetailEvent.addDetail("dx", Float.valueOf(PixelUtils.pxToDip(i2)));
                    eventEmitter.sendCustomEvent(lynxDetailEvent);
                }
            }
        });
        return c2291921Egd;
    }

    @LynxProp(defaultBoolean = false, name = "circular")
    public final void setCircular(boolean z) throws Resources.NotFoundException {
        C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
        if (c2291921Egd.o != z) {
            int iLJIIIZ = c2291921Egd.LJIIIZ(c2291921Egd.A.getCurrentItem());
            c2291921Egd.o = z;
            C2291931Ege c2291931Ege = c2291921Egd.C;
            if (c2291931Ege != null) {
                c2291931Ege.notifyDataSetChanged();
                c2291921Egd.A.setCurrentItem(iLJIIIZ);
            }
        }
    }

    @LynxProp(name = "current-item-id")
    public final void setCurrentItemId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<LynxBaseUI> mChildren = this.mChildren;
        Intrinsics.checkNotNullExpressionValue(mChildren, "mChildren");
        for (Object obj : mChildren) {
            if (Intrinsics.areEqual(((LynxBaseUI) obj).getName(), id)) {
                if (obj != null) {
                    ((C2291921Egd) this.mView).LJI(this.mChildren.indexOf(obj));
                    return;
                }
                return;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableChangeEvent = map.containsKey("change");
            this.mEnableTransitionEvent = map.containsKey("transition");
            this.mEnableScrollStart = map.containsKey("scrollstart");
            this.mEnableScrollEnd = map.containsKey("scrollend");
        }
    }

    @LynxProp(name = "mode")
    public final void setMode(String mode) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
        c2291921Egd.f4837m = mode;
        if (!mode.equals("coverflow") && !mode.equals("flat-coverflow")) {
            c2291921Egd.r = true;
            c2291921Egd.f4838t = Color.argb(128, 0, 0, 0);
        }
        c2291921Egd.LJFF(c2291921Egd.g, c2291921Egd.h, c2291921Egd.i, c2291921Egd.f4837m);
    }

    public final int dynamicToPxValue(Dynamic itemWidth) {
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(itemWidth, "itemWidth");
        if (itemWidth.getType() == ReadableType.String) {
            String itemWidthStrValue = itemWidth.asString();
            Intrinsics.checkNotNullExpressionValue(itemWidthStrValue, "itemWidthStrValue");
            if ((StringsKt__StringsJVMKt.endsWith$default(itemWidthStrValue, "px", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(itemWidthStrValue, "rpx", false, 2, null)) && (iIntValue = (numValueOf = Integer.valueOf((int) UnitUtils.toPxWithDisplayMetrics(itemWidthStrValue, 0.0f, 10.0f, this.mContext.getScreenMetrics()))).intValue()) >= 0 && iIntValue <= this.mContext.getScreenMetrics().widthPixels) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
            C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
            Iterator it = ((CopyOnWriteArrayList) c2291921Egd.F).iterator();
            while (it.hasNext()) {
                if (it.next() == child) {
                    ((CopyOnWriteArrayList) c2291921Egd.F).remove(child);
                    if (c2291921Egd.n) {
                        try {
                            ((ArrayList) c2291921Egd.z).remove(0);
                            LinearLayout linearLayout = c2291921Egd.B;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, linearLayout.getChildAt(0));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.Banner", "removeChild", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    if (c2291921Egd.C != null) {
                        c2291921Egd.LJ();
                        c2291921Egd.C.notifyDataSetChanged();
                    }
                    c2291921Egd.LIZJ();
                    return;
                }
            }
        }
    }

    @LynxProp(name = "next-margin")
    public final void setNextMargin(Dynamic nextMarginValue) throws Resources.NotFoundException {
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(nextMarginValue, "nextMarginValue");
        if (nextMarginValue.getType() == ReadableType.String) {
            String nextMarginStrValue = nextMarginValue.asString();
            Intrinsics.checkNotNullExpressionValue(nextMarginStrValue, "nextMarginStrValue");
            if ((StringsKt__StringsJVMKt.endsWith$default(nextMarginStrValue, "px", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(nextMarginStrValue, "rpx", false, 2, null)) && (iIntValue = (numValueOf = Integer.valueOf((int) UnitUtils.toPxWithDisplayMetrics(nextMarginStrValue, 0.0f, -1.0f, this.mContext.getScreenMetrics()))).intValue()) >= 0 && iIntValue <= this.mContext.getScreenMetrics().widthPixels) {
                int iIntValue2 = numValueOf.intValue();
                C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
                c2291921Egd.i = iIntValue2;
                c2291921Egd.LJFF(c2291921Egd.g, c2291921Egd.h, iIntValue2, c2291921Egd.f4837m);
            }
        }
    }

    @LynxProp(name = "page-margin")
    public final void setPageMargin(Dynamic pageMargin) throws Resources.NotFoundException {
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(pageMargin, "pageMargin");
        if (pageMargin.getType() == ReadableType.String) {
            String pageMarginStrValue = pageMargin.asString();
            Intrinsics.checkNotNullExpressionValue(pageMarginStrValue, "pageMarginStrValue");
            if ((StringsKt__StringsJVMKt.endsWith$default(pageMarginStrValue, "px", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(pageMarginStrValue, "rpx", false, 2, null)) && (iIntValue = (numValueOf = Integer.valueOf((int) UnitUtils.toPxWithDisplayMetrics(pageMarginStrValue, 0.0f, 10.0f, this.mContext.getScreenMetrics()))).intValue()) >= 0 && iIntValue <= this.mContext.getScreenMetrics().widthPixels) {
                int iIntValue2 = numValueOf.intValue();
                C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
                c2291921Egd.g = iIntValue2;
                c2291921Egd.LJFF(iIntValue2, c2291921Egd.h, c2291921Egd.i, c2291921Egd.f4837m);
            }
        }
    }

    @LynxProp(name = "previous-margin")
    public final void setPreviousMargin(Dynamic previousMarginValue) throws Resources.NotFoundException {
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(previousMarginValue, "previousMarginValue");
        if (previousMarginValue.getType() == ReadableType.String) {
            String previousMarginStrValue = previousMarginValue.asString();
            Intrinsics.checkNotNullExpressionValue(previousMarginStrValue, "previousMarginStrValue");
            if ((StringsKt__StringsJVMKt.endsWith$default(previousMarginStrValue, "px", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(previousMarginStrValue, "rpx", false, 2, null)) && (iIntValue = (numValueOf = Integer.valueOf((int) UnitUtils.toPxWithDisplayMetrics(previousMarginStrValue, 0.0f, -1.0f, this.mContext.getScreenMetrics()))).intValue()) >= 0 && iIntValue <= this.mContext.getScreenMetrics().widthPixels) {
                int iIntValue2 = numValueOf.intValue();
                C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
                c2291921Egd.h = iIntValue2;
                c2291921Egd.LJFF(c2291921Egd.g, iIntValue2, c2291921Egd.i, c2291921Egd.f4837m);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.add(i, child);
            C2291921Egd c2291921Egd = (C2291921Egd) this.mView;
            ((CopyOnWriteArrayList) c2291921Egd.F).add(child);
            if (c2291921Egd.n) {
                View view = new View(c2291921Egd.getContext());
                view.setClickable(false);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c2291921Egd.c, c2291921Egd.d);
                int i2 = c2291921Egd.b;
                layoutParams.leftMargin = i2;
                layoutParams.rightMargin = i2;
                c2291921Egd.B.addView(view, layoutParams);
                view.setBackground(C2291921Egd.LIZ(c2291921Egd.v));
                ((ArrayList) c2291921Egd.z).add(view);
            }
            if (c2291921Egd.C != null) {
                c2291921Egd.LJ();
                c2291921Egd.C.notifyDataSetChanged();
            }
            c2291921Egd.LIZJ();
            child.setParent(this);
        }
    }
}
