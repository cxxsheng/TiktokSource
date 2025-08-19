package com.bytedance.ies.xelement.viewpager;

import X.AbstractC2294401Ekd;
import X.C1ASY;
import X.C2183841ASd;
import X.C2293991Ejy;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.event.LynxDetailEvent;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class LynxViewPager extends BaseLynxViewPager<C1ASY, C2183841ASd> {
    public static final C2293991Ejy Companion = new Object() { // from class: X.1Ejy
    };
    public boolean mIsViewPagerDynamic;

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void initViewPagerChangeListener() {
        getMPager().getMViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1Ejw
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (this.a.getMEnableChangeEvent() && this.a.getMPager().getMTabLayout() == null) {
                    this.a.sendTabChangeEvent("", i, "slide");
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.a.getMEnableOffsetChangeEvent()) {
                    String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i + f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    if (Intrinsics.areEqual(str, this.a.getMCurrentOffset())) {
                        return;
                    }
                    this.a.setMCurrentOffset(str);
                    this.a.sendOffsetChangeEvent(str);
                }
            }
        });
    }

    public LynxViewPager(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "viewpager-dynamic")
    public final void setViewPagerDynamic(boolean z) {
        this.mIsViewPagerDynamic = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2183841ASd createView(final Context context) {
        if (context == null) {
            return null;
        }
        setMPager(new AbstractC2294401Ekd<C1ASY>(context) { // from class: X.1ASd
            @Override // X.AbstractC2294401Ekd
            public void setTabBarElementAdded(boolean z) {
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(new C1ASX(context) { // from class: X.1ASY
                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        new LinkedHashMap();
                        super(context);
                    }

                    @Override // X.C1ASX, androidx.viewpager.widget.ViewPager, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.CustomViewPager", "com_bytedance_ies_xelement_viewpager_viewpager_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // androidx.viewpager.widget.ViewPager
                    public void setCurrentItem(int i) throws Resources.NotFoundException {
                        PagerAdapter adapter = super.getAdapter();
                        if (adapter != null && this.g) {
                            i = (adapter.getCount() - i) - 1;
                        }
                        super.setCurrentItem(i);
                    }

                    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
                    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                        boolean zOnInterceptTouchEvent;
                        Integer numValueOf;
                        if (!getMAllowHorizontalGesture()) {
                            if (motionEvent != null) {
                                numValueOf = Integer.valueOf(motionEvent.getActionMasked());
                            } else {
                                numValueOf = null;
                            }
                            zOnInterceptTouchEvent = false;
                            if (numValueOf != null) {
                                if (numValueOf.intValue() == 0) {
                                    setMLastMotionX(motionEvent.getX());
                                    setMLastMotionY(motionEvent.getY());
                                    setMActivePointerId(motionEvent.getPointerId(0));
                                } else if (numValueOf.intValue() == 2 && getMActivePointerId() != -1) {
                                    int iFindPointerIndex = motionEvent.findPointerIndex(getMActivePointerId());
                                    float x = motionEvent.getX(iFindPointerIndex);
                                    float y = motionEvent.getY(iFindPointerIndex);
                                    if (Math.abs(x - getMLastMotionX()) * 0.5f > Math.abs(y - getMLastMotionY())) {
                                        setMLastMotionX(x);
                                        setMLastMotionY(y);
                                        Field isUnableToDrag = getIsUnableToDrag();
                                        if (isUnableToDrag != null) {
                                            isUnableToDrag.setAccessible(true);
                                            if (isUnableToDrag.getBoolean(this)) {
                                                isUnableToDrag.set(this, Boolean.FALSE);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                        }
                        InterfaceC2183831ASc mInterceptTouchEventListener = getMInterceptTouchEventListener();
                        if (mInterceptTouchEventListener != null) {
                            mInterceptTouchEventListener.LIZ(zOnInterceptTouchEvent);
                        }
                        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.CustomViewPager", "com_bytedance_ies_xelement_viewpager_viewpager_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // androidx.viewpager.widget.ViewPager
                    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
                        PagerAdapter adapter = super.getAdapter();
                        if (adapter != null && this.g) {
                            i = (adapter.getCount() - i) - 1;
                        }
                        super.setCurrentItem(i, z);
                    }
                }, context);
            }

            @Override // X.AbstractC2294401Ekd, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.ViewPagerImpl", "com_bytedance_ies_xelement_viewpager_viewpager_ViewPagerImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        initListener(context);
        return getMPager();
    }

    public final void sendOffsetChangeEvent(String offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "offsetchange");
        lynxDetailEvent.addDetail("offset", offset);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void addPagerChildItem(LynxViewpagerItem child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.mIsViewPagerDynamic) {
            if (getMPager().getMTabLayout() != null && getMPager().getTabLayoutCodeMode() != 0) {
                C2183841ASd mPager = getMPager();
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i - 1, 0);
                mPager.getClass();
                mPager.setMChanged(true);
                mPager.getMPendingChildren().add(iCoerceAtLeast, child);
                return;
            }
            C2183841ASd mPager2 = getMPager();
            mPager2.getClass();
            mPager2.setMChanged(true);
            mPager2.getMPendingChildren().add(i, child);
            return;
        }
        C2183841ASd mPager3 = getMPager();
        mPager3.getClass();
        mPager3.f = true;
        ((ArrayList) mPager3.h).add(child);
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
                getMPager().setCurrentSelectIndex(i);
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
            callback.invoke(0, javaOnlyMap);
            return;
        }
        javaOnlyMap.put("msg", "no index key");
        if (callback == null) {
            return;
        }
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager
    public void sendTabChangeEvent(String tag, int i, String scene) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "change");
        lynxDetailEvent.addDetail("tag", tag);
        lynxDetailEvent.addDetail("index", Integer.valueOf(i));
        lynxDetailEvent.addDetail(Scene.SCENE_SERVICE, scene);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }
}
