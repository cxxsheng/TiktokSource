package com.bytedance.ies.xelement.viewpager.childitem;

import X.AbstractC2294401Ekd;
import X.C2183851ASe;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.viewpager.LynxViewPagerNG;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxFoldSlot extends UIGroup<AndroidView> {
    public LynxFoldSlotDrag mSlotDrag;
    public LynxTabBarView mTabbarView;

    private final void addSlotDragView(LynxFoldSlotDrag lynxFoldSlotDrag) {
        this.mSlotDrag = lynxFoldSlotDrag;
    }

    private final void addTabBarView(LynxTabBarView lynxTabBarView) {
        this.mTabbarView = lynxTabBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxFoldSlot(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        return new AndroidView(context);
    }

    private final void addViewPager(View view) throws Throwable {
        if (view != null && (view instanceof C2183851ASe)) {
            LynxFoldSlotDrag lynxFoldSlotDrag = this.mSlotDrag;
            if (lynxFoldSlotDrag != null) {
                this.mTabbarView = lynxFoldSlotDrag.getTabBarView();
                LynxFoldSlotDrag lynxFoldSlotDrag2 = this.mSlotDrag;
                if (lynxFoldSlotDrag2 != null) {
                    lynxFoldSlotDrag2.setViewPager((C2183851ASe) view);
                }
            }
            LynxTabBarView lynxTabBarView = this.mTabbarView;
            if (lynxTabBarView != null) {
                AbstractC2294401Ekd abstractC2294401Ekd = (AbstractC2294401Ekd) view;
                abstractC2294401Ekd.setTabLayout(lynxTabBarView);
                abstractC2294401Ekd.setTabBarElementAdded(false);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) throws Throwable {
        super.insertChild(lynxBaseUI, i);
        if (lynxBaseUI instanceof LynxUI) {
            lynxBaseUI.setParent(this);
            if (lynxBaseUI instanceof LynxViewPagerNG) {
                addViewPager(((LynxUI) lynxBaseUI).getView());
            } else if (lynxBaseUI instanceof LynxTabBarView) {
                addTabBarView((LynxTabBarView) lynxBaseUI);
            } else {
                if (!(lynxBaseUI instanceof LynxFoldSlotDrag)) {
                    return;
                }
                addSlotDragView((LynxFoldSlotDrag) lynxBaseUI);
            }
        }
    }
}
