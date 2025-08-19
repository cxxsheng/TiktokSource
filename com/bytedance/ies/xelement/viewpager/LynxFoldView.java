package com.bytedance.ies.xelement.viewpager;

import X.AbstractC2235581CVd;
import X.AbstractC2294401Ekd;
import X.C1AVG;
import X.C2183841ASd;
import X.InterfaceC2288561EbD;
import Y.ARunnableS385S0100000_49;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxFoldView extends BaseLynxFoldView<CustomAppBarLayout, C1AVG> {
    public Handler mHandler;
    public final ArrayList<LynxBaseUI> mMockChildren;

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public boolean isOffsetSupportHeight() {
        return false;
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public void onAppBarOffsetChanged(AppBarLayout appBarLayout, int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeAll() {
        this.mMockChildren.clear();
        super.removeAll();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() {
        super.measureChildren();
        Iterator<LynxBaseUI> it = this.mMockChildren.iterator();
        while (it.hasNext()) {
            LynxBaseUI next = it.next();
            if (next != null) {
                next.measure();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void layoutChildren() {
        super.layoutChildren();
        Iterator<LynxBaseUI> it = this.mMockChildren.iterator();
        while (it.hasNext()) {
            LynxBaseUI next = it.next();
            if (needCustomLayout() && (next instanceof UIGroup)) {
                ((UIGroup) next).layoutChildren();
            }
        }
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public void updateTabViewOnLynxUITree() {
        if (this.mHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LynxFoldView_updateTabViewOnLynxUITree_mHandler");
            this.mHandler = transmitHandler;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new ARunnableS385S0100000_49(this, 23));
        }
    }

    public final void insertMockChild(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null) {
            this.mMockChildren.add(lynxBaseUI);
        }
    }

    public final void removeMockChild(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null) {
            this.mMockChildren.remove(lynxBaseUI);
        }
    }

    public LynxFoldView(LynxContext lynxContext) {
        super(lynxContext);
        this.mMockChildren = new ArrayList<>();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1AVG createView(final Context context) {
        if (context == null) {
            return null;
        }
        setMFoldViewLayout(new AbstractC2235581CVd<CustomAppBarLayout>(context) { // from class: X.1AVG
            @Override // X.AbstractC2235581CVd
            public int getLayoutIntRes() {
                return R.layout.__res_0x7f0d4501;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(context);
            }

            @Override // X.AbstractC2235581CVd, androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.foldview.FoldViewLayout", "com_bytedance_ies_xelement_viewpager_foldview_FoldViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.AbstractC2235581CVd
            public void setScrollEnable(boolean z) {
                setMScrollEnable(z);
                ViewGroup.LayoutParams layoutParams = getMCollapsingToolbarLayout().getLayoutParams();
                if (layoutParams instanceof AppBarLayout.LayoutParams) {
                    if (!z) {
                        ((AppBarLayout.LayoutParams) layoutParams).setScrollFlags(0);
                    } else {
                        ((AppBarLayout.LayoutParams) layoutParams).setScrollFlags(getMInitScrollFlag());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMCollapsingToolbarLayout(), layoutParams);
                }
            }
        });
        initDefaultValue(context);
        return getMFoldViewLayout();
    }

    /* renamed from: updateTabViewOnLynxUITree$lambda-0, reason: not valid java name */
    public static final void m560updateTabViewOnLynxUITree$lambda0(LynxFoldView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (LynxBaseUI lynxBaseUI : this$0.getChildren()) {
            if (lynxBaseUI instanceof LynxViewPager) {
                for (LynxBaseUI lynxBaseUI2 : lynxBaseUI.getChildren()) {
                    if (lynxBaseUI2 instanceof LynxTabBarView) {
                        this$0.insertMockChild(lynxBaseUI2);
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI instanceof LynxViewPager) {
            Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LynxBaseUI next = it.next();
                if (next instanceof LynxTabBarView) {
                    removeMockChild(next);
                    break;
                }
            }
        }
        super.removeView(lynxBaseUI);
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
            LynxUI lynxUI = (LynxUI) child;
            lynxUI.setParent(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getMFoldViewLayout(), lynxUI.getView());
            View childAt = getMFoldViewLayout().getAppBarLayout().getChildAt(getMFoldViewLayout().getAppBarLayout().getChildCount() - 1);
            if (childAt instanceof TabLayout) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getMFoldViewLayout().getAppBarLayout(), childAt);
            }
        }
    }

    @LynxUIMethod
    public final void setFoldExpanded(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("success", Boolean.FALSE);
        if (params.hasKey("expanded")) {
            double d = params.getDouble("expanded", -9999.0d);
            if (d >= 0.0d && d <= 1.0d) {
                if (params.hasKey("enableAnimation") && !params.getBoolean("enableAnimation")) {
                    BaseLynxFoldView.doOffsetToMethodWithoutAnim$default(this, d, 0, 2, null);
                } else {
                    BaseLynxFoldView.doAnimateOffsetToMethod$default(this, d, 0, 2, null);
                }
                javaOnlyMap.put("success", Boolean.TRUE);
            } else {
                javaOnlyMap.put("msg", "expanded value must be 0~1");
            }
        } else {
            javaOnlyMap.put("msg", "no index key");
        }
        if (callback != null) {
            callback.invoke(0, javaOnlyMap);
        }
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.add(i, child);
            LynxUI lynxUI = (LynxUI) child;
            lynxUI.setParent(this);
            if (child instanceof LynxFoldToolbar) {
                C1AVG mFoldViewLayout = getMFoldViewLayout();
                View view = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view, "child.view");
                mFoldViewLayout.getClass();
                mFoldViewLayout.f.setVisibility(0);
                ViewCompat.setPaddingRelative(mFoldViewLayout.f, 0, 0, 0, 0);
                mFoldViewLayout.f.addView(view);
                return;
            }
            if (child instanceof LynxFoldHeader) {
                C1AVG mFoldViewLayout2 = getMFoldViewLayout();
                View view2 = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view2, "child.view");
                mFoldViewLayout2.getClass();
                mFoldViewLayout2.e.addView(view2, 0);
                return;
            }
            final C1AVG mFoldViewLayout3 = getMFoldViewLayout();
            final View view3 = lynxUI.getView();
            Intrinsics.checkNotNullExpressionValue(view3, "child.view");
            mFoldViewLayout3.getClass();
            if (view3 instanceof C2183841ASd) {
                AbstractC2294401Ekd abstractC2294401Ekd = (AbstractC2294401Ekd) view3;
                abstractC2294401Ekd.setTabLayoutUpdateListener$x_element_fold_view_release(new InterfaceC2288561EbD() { // from class: X.1CVg
                    @Override // X.InterfaceC2288561EbD
                    public final void LIZ(TabLayout tabLayout, boolean z) {
                        ViewGroup viewGroup = (ViewGroup) view3;
                        viewGroup.getClass();
                        if (tabLayout != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, tabLayout);
                        }
                        C1AVG c1avg = mFoldViewLayout3;
                        if (tabLayout == null) {
                            c1avg.getClass();
                        } else {
                            int childCount = c1avg.getMAppBarLayout().getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = c1avg.getMAppBarLayout().getChildAt(i2);
                                if (childAt instanceof TabLayout) {
                                    if (childAt != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1avg.getMAppBarLayout(), childAt);
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            c1avg.d.addView(tabLayout);
                        }
                        ((C0W7V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mFoldViewLayout3, R.id.a06)).setIsEnableTabbarDrag(z);
                    }
                });
                if (abstractC2294401Ekd.getMTabLayout() != null) {
                    TabLayout mTabLayout = abstractC2294401Ekd.getMTabLayout();
                    if (mTabLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(abstractC2294401Ekd, mTabLayout);
                    }
                    View mTabLayout2 = abstractC2294401Ekd.getMTabLayout();
                    if (mTabLayout2 != null) {
                        mFoldViewLayout3.d.addView(mTabLayout2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                }
                CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(new ViewGroup.LayoutParams(-1, -1));
                layoutParams.setBehavior(new AppBarLayout.ScrollingViewBehavior());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abstractC2294401Ekd, layoutParams);
            }
            mFoldViewLayout3.addView(view3);
            updateTabViewOnLynxUITree();
        }
    }
}
