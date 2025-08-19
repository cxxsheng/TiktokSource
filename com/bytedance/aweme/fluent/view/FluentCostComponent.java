package com.bytedance.aweme.fluent.view;

import X.C20302214Ph;
import X.C20302314Pi;
import X.C20302414Pj;
import X.C20302814Pn;
import X.InterfaceC20302614Pl;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* loaded from: classes37.dex */
public final class FluentCostComponent {
    public final String TAG;
    public long addViewCost;
    public int drawCount;
    public boolean hasConstructor;
    public boolean hasDraw;
    public boolean hasLayout;
    public boolean hasMeasured;
    public boolean hasStart;
    public boolean hasVisibled;
    public boolean isViewGroup;
    public int layoutCount;
    public long mCreateCost;
    public long mCurrentTime;
    public long mDrawCost;
    public long mLayoutCost;
    public long mMesureCost;
    public int measureCount;
    public boolean open;
    public final C20302214Ph snopShot;
    public WeakReference<? extends View> viewHost;
    public String viewName;

    public enum CostType {
        MEASURE,
        LAYOUT,
        DRAW,
        ADDVIEW,
        CONSTRUCTOR
    }

    public final long getAddViewCost() {
        return this.addViewCost;
    }

    public final int getDrawCount() {
        return this.drawCount;
    }

    public final boolean getHasConstructor() {
        return this.hasConstructor;
    }

    public final boolean getHasDraw() {
        return this.hasDraw;
    }

    public final boolean getHasLayout() {
        return this.hasLayout;
    }

    public final boolean getHasMeasured() {
        return this.hasMeasured;
    }

    public final boolean getHasStart() {
        return this.hasStart;
    }

    public final boolean getHasVisibled() {
        return this.hasVisibled;
    }

    public final int getLayoutCount() {
        return this.layoutCount;
    }

    public final long getMCreateCost() {
        return this.mCreateCost;
    }

    public final long getMDrawCost() {
        return this.mDrawCost;
    }

    public final long getMLayoutCost() {
        return this.mLayoutCost;
    }

    public final long getMMesureCost() {
        return this.mMesureCost;
    }

    public final int getMeasureCount() {
        return this.measureCount;
    }

    public final boolean getOpen$fluentlib_release() {
        return this.open;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final WeakReference<? extends View> getViewHost() {
        return this.viewHost;
    }

    public final String getViewName() {
        return this.viewName;
    }

    public final boolean isViewGroup() {
        return this.isViewGroup;
    }

    public final void start() {
        start(System.nanoTime());
    }

    public final void updateScene$fluentlib_release() {
        C20302314Pi.LIZ(this.snopShot);
    }

    public FluentCostComponent() {
        this.viewName = "";
        this.open = C20302414Pj.LIZJ;
        this.snopShot = new C20302214Ph(this);
        WeakReference<? extends View> weakReference = this.viewHost;
        if (weakReference != null) {
            weakReference.get();
        }
        this.TAG = "Fluent";
    }

    public final void setHasConstructor(boolean z) {
        this.hasConstructor = z;
    }

    public final void setHasDraw(boolean z) {
        this.hasDraw = z;
    }

    public final void setHasLayout(boolean z) {
        this.hasLayout = z;
    }

    public final void setHasMeasured(boolean z) {
        this.hasMeasured = z;
    }

    public final void setHasStart(boolean z) {
        this.hasStart = z;
    }

    public final void setHasVisibled(boolean z) {
        this.hasVisibled = z;
    }

    public final void setMCreateCost$fluentlib_release(long j) {
        this.mCreateCost = j;
    }

    public final void setOpen$fluentlib_release(boolean z) {
        this.open = z;
    }

    public final void setViewGroup(boolean z) {
        this.isViewGroup = z;
    }

    public final void setViewHost(WeakReference<? extends View> weakReference) {
        this.viewHost = weakReference;
    }

    public final void setViewName$fluentlib_release(String str) {
        this.viewName = str;
    }

    public final void end(CostType costType) {
        end(System.nanoTime(), costType);
    }

    public final void invokeRLayoutEnd(View view) {
        InterfaceC20302614Pl interfaceC20302614Pl = C20302414Pj.LIZIZ;
        if (interfaceC20302614Pl != null) {
            interfaceC20302614Pl.LIZIZ(view);
        }
    }

    public final void invokeRLayoutStart(View view) {
        InterfaceC20302614Pl interfaceC20302614Pl = C20302414Pj.LIZIZ;
        if (interfaceC20302614Pl != null) {
            interfaceC20302614Pl.LIZJ(view);
        }
    }

    public FluentCostComponent(View view) {
        this();
        this.viewHost = new WeakReference<>(view);
        this.isViewGroup = view instanceof ViewGroup;
    }

    public final void start(long j) {
        if (this.open && (!C20302314Pi.LIZ.isEmpty())) {
            this.mCurrentTime = j;
            this.hasStart = true;
        }
    }

    public final void end(long j, CostType costType) {
        if (this.open && this.hasStart) {
            C20302314Pi.LIZ(this.snopShot);
            int i = C20302814Pn.LIZ[costType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.addViewCost += (j - this.mCurrentTime) / 1000;
                            }
                        } else {
                            this.mCreateCost = (j - this.mCurrentTime) / 1000;
                        }
                    } else {
                        this.mLayoutCost += (j - this.mCurrentTime) / 1000;
                        this.layoutCount++;
                    }
                } else {
                    this.mDrawCost += (j - this.mCurrentTime) / 1000;
                    this.drawCount++;
                }
            } else {
                this.mMesureCost += (j - this.mCurrentTime) / 1000;
                this.measureCount++;
            }
            this.hasStart = false;
        }
    }

    public final void invokeInvalidateEnd(View view, View view2, View view3) {
        InterfaceC20302614Pl interfaceC20302614Pl = C20302414Pj.LIZIZ;
        if (interfaceC20302614Pl != null) {
            interfaceC20302614Pl.LIZ(view, view3);
        }
    }

    public final void invokeInvalidateStart(View view, View view2, View view3) {
        InterfaceC20302614Pl interfaceC20302614Pl = C20302414Pj.LIZIZ;
        if (interfaceC20302614Pl != null) {
            interfaceC20302614Pl.LIZLLL(view, view3);
        }
    }
}
