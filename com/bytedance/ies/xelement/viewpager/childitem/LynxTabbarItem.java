package com.bytedance.ies.xelement.viewpager.childitem;

import X.C2200308cw;
import X.C2293951Eju;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.tabs.TabLayout;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.PatchFinishListener;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxTabbarItem extends UIGroup<AndroidView> implements PatchFinishListener {
    public static final C2293951Eju Companion = new Object() { // from class: X.1Eju
    };
    public View customView;
    public Integer index;
    public boolean mIsChange;
    public boolean select;
    public TabLayout.Tab tab;
    public TabLayout tabLayout;

    public final View getCustomView() {
        return this.customView;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final TabLayout.Tab getTab() {
        return this.tab;
    }

    public final boolean isSelect$x_element_fold_view_release() {
        return this.select;
    }

    @Override // com.lynx.tasm.behavior.PatchFinishListener
    public void onPatchFinish() {
        if (this.mIsChange) {
            this.mIsChange = false;
            setItemSelected();
        }
    }

    private final void setItemSelected() {
        TabLayout tabLayout;
        Integer num;
        if (this.select && (tabLayout = this.tabLayout) != null && (num = this.index) != null) {
            Intrinsics.checkNotNull(num);
            TabLayout.Tab tabAt = tabLayout.getTabAt(num.intValue());
            if (tabAt != null) {
                tabAt.select();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        C2200308cw c2200308cw;
        super.onPropsUpdated();
        ViewParent parent = this.mView.getParent();
        if ((parent instanceof C2200308cw) && (c2200308cw = (C2200308cw) parent) != null) {
            c2200308cw.setOverflow(getOverflow());
        }
    }

    public LynxTabbarItem(LynxContext lynxContext) {
        super(lynxContext);
    }

    public final void setCustomView(View view) {
        this.customView = view;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setTab(TabLayout.Tab tab) {
        this.tab = tab;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        return new AndroidView(context);
    }

    @LynxProp(name = "select")
    public final void setSelect(boolean z) {
        if (this.select == z) {
            return;
        }
        this.mIsChange = true;
        this.select = z;
        setItemSelected();
    }

    public final void markParent$x_element_fold_view_release(int i, TabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.index = Integer.valueOf(i);
        this.tabLayout = tabLayout;
    }
}
