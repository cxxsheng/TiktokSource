package com.bytedance.ies.xelement.viewpager.foldview;

import X.AbstractC2235581CVd;
import X.C0W7V;
import X.C1CKS;
import X.C2288541EbB;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxIntersectionObserverManager;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public abstract class BaseLynxFoldView<K extends C0W7V, T extends AbstractC2235581CVd<K>> extends UISimpleView<T> {
    public static final C2288541EbB Companion = new Object() { // from class: X.1EbB
    };
    public final Lazy animateOffsetToMethod$delegate;
    public float lastSendOffset;
    public boolean mEnableBindOffsetEvent;
    public T mFoldViewLayout;
    public float mGranularity;
    public int mLastOffset;
    public final Lazy offsetWithoutAnimToMethod$delegate;

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public abstract T createView(Context context);

    public int getHeaderTapSlopNum() {
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public abstract void insertChild(LynxBaseUI lynxBaseUI, int i);

    public boolean isOffsetSupportHeight() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    public abstract void onAppBarOffsetChanged(AppBarLayout appBarLayout, int i);

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public abstract void removeChild(LynxBaseUI lynxBaseUI);

    public abstract void updateTabViewOnLynxUITree();

    public final float getLastSendOffset() {
        return this.lastSendOffset;
    }

    public final boolean getMEnableBindOffsetEvent() {
        return this.mEnableBindOffsetEvent;
    }

    public final float getMGranularity() {
        return this.mGranularity;
    }

    public final int getYOffset() {
        return Math.abs(this.mLastOffset);
    }

    public final boolean isFoldViewLayoutInited() {
        if (this.mFoldViewLayout != null) {
            return true;
        }
        return false;
    }

    private final Method getAnimateOffsetToMethod() {
        return (Method) this.animateOffsetToMethod$delegate.getValue();
    }

    private final Method getOffsetWithoutAnimToMethod() {
        return (Method) this.offsetWithoutAnimToMethod$delegate.getValue();
    }

    public T getMFoldViewLayout() {
        T t2 = this.mFoldViewLayout;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFoldViewLayout");
        return null;
    }

    public final void bindOnOffsetChangedListener() {
        getMFoldViewLayout().getAppBarLayout().addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener(this) { // from class: X.1EbA
            public final /* synthetic */ BaseLynxFoldView<K, T> a;

            {
                this.a = this;
            }

            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                int height;
                this.a.onAppBarOffsetChanged(appBarLayout, i);
                if (Math.abs(this.a.mLastOffset - i) > this.a.getHeaderTapSlopNum()) {
                    this.a.recognizeGesturere();
                    this.a.mLastOffset = i;
                }
                LynxIntersectionObserverManager intersectionObserverManager = this.a.getLynxContext().getIntersectionObserverManager();
                if (intersectionObserverManager != null) {
                    intersectionObserverManager.notifyObservers();
                }
                if (!this.a.getMEnableBindOffsetEvent() || (height = this.a.getMFoldViewLayout().getCollapsingToolbarLayout().getHeight() - this.a.getMFoldViewLayout().getFoldToolBar().getHeight()) == 0) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOffsetChanged: ");
                sb.append(i);
                sb.append(", height = ");
                sb.append(height);
                sb.append(' ');
                LLog.d("LynxFoldView", StringBuilderCache.release(sb));
                float f = height;
                float fAbs = Math.abs(i) / f;
                if ((Math.abs(this.a.getLastSendOffset() - fAbs) >= this.a.getMGranularity() || fAbs >= 1.0f) && this.a.getLastSendOffset() != fAbs) {
                    EventEmitter eventEmitter = this.a.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "offset");
                    BaseLynxFoldView<K, T> baseLynxFoldView = this.a;
                    if (baseLynxFoldView.isOffsetSupportHeight()) {
                        LynxContext mContext = baseLynxFoldView.mContext;
                        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                        lynxDetailEvent.addDetail("offset", Integer.valueOf((int) ((Math.abs(i) / mContext.getResources().getDisplayMetrics().density) + 0.5f)));
                        LynxContext mContext2 = baseLynxFoldView.mContext;
                        Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
                        lynxDetailEvent.addDetail("height", Integer.valueOf((int) ((f / mContext2.getResources().getDisplayMetrics().density) + 0.5f)));
                    } else {
                        String str = String.format(Locale.ENGLISH, "%.5f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                        lynxDetailEvent.addDetail("offset", str);
                    }
                    eventEmitter.sendCustomEvent(lynxDetailEvent);
                    StringBuilder sb2 = new StringBuilder("send ");
                    String str2 = String.format(Locale.ENGLISH, "%.5f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
                    sb2.append(str2);
                    LLog.d("LynxFoldView", sb2.toString());
                    this.a.setLastSendOffset(fAbs);
                }
            }
        });
    }

    @LynxProp(defaultFloat = 0.01f, name = "granularity")
    public final void setGranularity(float f) {
        this.mGranularity = f;
    }

    public final void setLastSendOffset(float f) {
        this.lastSendOffset = f;
    }

    public final void setMEnableBindOffsetEvent(boolean z) {
        this.mEnableBindOffsetEvent = z;
    }

    public final void setMGranularity(float f) {
        this.mGranularity = f;
    }

    @LynxProp(defaultBoolean = false, name = "compat-container-popup")
    public final void setCompatContainerPopup(boolean z) {
        getMFoldViewLayout().setCompatContainerPopup(z);
    }

    public void setMFoldViewLayout(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.mFoldViewLayout = t2;
    }

    public final void initDefaultValue(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMFoldViewLayout(), new ViewGroup.LayoutParams(-1, -1));
        bindOnOffsetChangedListener();
    }

    @LynxProp(defaultBoolean = true, name = "scroll-enable")
    public final void setScrollEnable(boolean z) {
        getMFoldViewLayout().setScrollEnable(z);
        ((C0W7V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMFoldViewLayout(), R.id.a06)).setScrollEnable(z);
    }

    public BaseLynxFoldView(LynxContext lynxContext) {
        super(lynxContext);
        this.mGranularity = 0.01f;
        this.offsetWithoutAnimToMethod$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(279));
        this.animateOffsetToMethod$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(278));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("events: ");
        sb.append(map);
        LLog.d("LynxFoldView", StringBuilderCache.release(sb));
        if (map != null) {
            this.mEnableBindOffsetEvent = map.containsKey("offset");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            if (layoutParams.width == -1 && layoutParams.height == -2) {
                return layoutParams;
            }
            layoutParams.width = -1;
            layoutParams.height = -2;
            if (layoutParams instanceof CollapsingToolbarLayout.LayoutParams) {
                return new CollapsingToolbarLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams);
            }
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.LayoutParams layoutParams2 = new CoordinatorLayout.LayoutParams((CoordinatorLayout.LayoutParams) layoutParams);
                layoutParams2.setBehavior(new AppBarLayout.ScrollingViewBehavior());
                return layoutParams2;
            }
            if (layoutParams instanceof C1CKS) {
                return new C1CKS((C1CKS) layoutParams);
            }
        }
        CoordinatorLayout.LayoutParams layoutParams3 = new CoordinatorLayout.LayoutParams(-1, -2);
        layoutParams3.setBehavior(new AppBarLayout.ScrollingViewBehavior());
        return layoutParams3;
    }

    public final void doAnimateOffsetToMethod(double d, int i) {
        int i2;
        AppBarLayout appBarLayout = getMFoldViewLayout().getAppBarLayout();
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        if (layoutParams != null) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                if (i >= 0) {
                    i2 = -i;
                } else {
                    try {
                        i2 = -((int) (appBarLayout.getTotalScrollRange() * (1 - d)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.foldview.BaseLynxFoldView", "doAnimateOffsetToMethod", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invoke animateOffsetToMethod error ");
                        sb.append(e.getMessage());
                        LLog.e("LynxFoldView", StringBuilderCache.release(sb));
                        return;
                    }
                }
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, -appBarLayout.getTotalScrollRange());
                Method animateOffsetToMethod = getAnimateOffsetToMethod();
                if (animateOffsetToMethod != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(animateOffsetToMethod, behavior, new Object[]{getMFoldViewLayout(), appBarLayout, Integer.valueOf(iCoerceAtLeast), 0});
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
    }

    public final void doOffsetToMethodWithoutAnim(double d, int i) {
        int i2;
        AppBarLayout appBarLayout = getMFoldViewLayout().getAppBarLayout();
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        if (layoutParams != null) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                if (i >= 0) {
                    i2 = -i;
                } else {
                    try {
                        i2 = -((int) (appBarLayout.getTotalScrollRange() * (1 - d)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.foldview.BaseLynxFoldView", "doOffsetToMethodWithoutAnim", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invoke doOffsetToMethodWithoutAnim error ");
                        sb.append(e.getMessage());
                        LLog.e("LynxFoldView", StringBuilderCache.release(sb));
                        return;
                    }
                }
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, -appBarLayout.getTotalScrollRange());
                Method offsetWithoutAnimToMethod = getOffsetWithoutAnimToMethod();
                if (offsetWithoutAnimToMethod != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(offsetWithoutAnimToMethod, behavior, new Object[]{getMFoldViewLayout(), appBarLayout, Integer.valueOf(iCoerceAtLeast), Integer.MIN_VALUE, Integer.valueOf(UserPublishActiveness.INVALID_VALUE)});
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
    }

    public static /* synthetic */ void doAnimateOffsetToMethod$default(BaseLynxFoldView baseLynxFoldView, double d, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                d = -1.0d;
            }
            if ((i2 & 2) != 0) {
                i = -1;
            }
            baseLynxFoldView.doAnimateOffsetToMethod(d, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doAnimateOffsetToMethod");
    }

    public static /* synthetic */ void doOffsetToMethodWithoutAnim$default(BaseLynxFoldView baseLynxFoldView, double d, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                d = -1.0d;
            }
            if ((i2 & 2) != 0) {
                i = -1;
            }
            baseLynxFoldView.doOffsetToMethodWithoutAnim(d, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doOffsetToMethodWithoutAnim");
    }
}
