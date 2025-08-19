package com.bytedance.ies.xelement.blur;

import X.ViewTreeObserverOnPreDrawListenerC2293701EjV;
import android.content.Context;
import android.graphics.RenderNode;
import android.renderscript.Allocation;
import android.view.View;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.utils.UnitUtils;

/* loaded from: classes46.dex */
public class UIBlurView<T extends ViewTreeObserverOnPreDrawListenerC2293701EjV> extends UIView {
    public boolean isSetWillNotDraw;
    public int[] mChildLocation;
    public int[] mParentLocation;
    public View mPreDrawingParent;

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (!this.isSetWillNotDraw) {
            this.mView.setWillNotDraw(false);
            this.isSetWillNotDraw = true;
        }
    }

    public LynxBaseUI getTargetParent() {
        LynxBaseUI parentBaseUI = getParentBaseUI();
        getUIViewLocation(this, this.mChildLocation);
        ((ViewTreeObserverOnPreDrawListenerC2293701EjV) this.mView).setBlurViewLocation(this.mChildLocation);
        while (true) {
            if (!(parentBaseUI instanceof UIBody) && parentBaseUI != null) {
                if (parentBaseUI.getOverflow() == 0) {
                    getUIViewLocation(parentBaseUI, this.mParentLocation);
                    ((ViewTreeObserverOnPreDrawListenerC2293701EjV) this.mView).setRootLocation(this.mParentLocation);
                    break;
                }
                if (isInTargetParent(parentBaseUI)) {
                    break;
                }
                parentBaseUI = parentBaseUI.getParentBaseUI();
            } else {
                break;
            }
        }
        return parentBaseUI;
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        T t2 = this.mView;
        if (t2 != 0) {
            ViewTreeObserverOnPreDrawListenerC2293701EjV viewTreeObserverOnPreDrawListenerC2293701EjV = (ViewTreeObserverOnPreDrawListenerC2293701EjV) t2;
            viewTreeObserverOnPreDrawListenerC2293701EjV.q = true;
            TraceEvent.beginSection("BlurView.destroy");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC2293701EjV.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC2293701EjV);
            viewTreeObserverOnPreDrawListenerC2293701EjV.f4842m = false;
            viewTreeObserverOnPreDrawListenerC2293701EjV.n = false;
            RenderNode renderNode = viewTreeObserverOnPreDrawListenerC2293701EjV.a;
            if (renderNode != null) {
                renderNode.discardDisplayList();
                viewTreeObserverOnPreDrawListenerC2293701EjV.a = null;
            }
            viewTreeObserverOnPreDrawListenerC2293701EjV.LIZIZ();
            Allocation allocation = viewTreeObserverOnPreDrawListenerC2293701EjV.r;
            if (allocation != null) {
                allocation.destroy();
                viewTreeObserverOnPreDrawListenerC2293701EjV.r = null;
            }
            viewTreeObserverOnPreDrawListenerC2293701EjV.l = null;
            viewTreeObserverOnPreDrawListenerC2293701EjV.f = null;
            viewTreeObserverOnPreDrawListenerC2293701EjV.k = null;
            viewTreeObserverOnPreDrawListenerC2293701EjV.g = null;
            viewTreeObserverOnPreDrawListenerC2293701EjV.d = false;
            TraceEvent.endSection("BlurView.destroy");
        }
    }

    public UIBlurView(LynxContext lynxContext) {
        super(lynxContext);
        this.mChildLocation = new int[2];
        this.mParentLocation = new int[2];
    }

    @LynxProp(defaultBoolean = true, name = "enable-auto-blur")
    public void setEnableAutoBlur(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((ViewTreeObserverOnPreDrawListenerC2293701EjV) t2).setEnableBlurAutoUpdate(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.LynxUI
    public T createView(Context context) {
        T t2 = (T) new ViewTreeObserverOnPreDrawListenerC2293701EjV(context);
        t2.setLynxBaseUI(this);
        return t2;
    }

    @LynxUIMethod
    public void enableAutoBlur(ReadableMap readableMap) {
        boolean z;
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey("enable")) {
            z = readableMap.getBoolean("enable");
        } else {
            z = false;
        }
        T t2 = this.mView;
        if (t2 != 0) {
            ((ViewTreeObserverOnPreDrawListenerC2293701EjV) t2).setEnableBlurAutoUpdate(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        super.onBorderRadiusUpdated(i);
        T t2 = this.mView;
        if (t2 != 0) {
            ((ViewTreeObserverOnPreDrawListenerC2293701EjV) t2).setHasRadiusIfRadiusChanged(getHasRadius());
        }
    }

    @LynxProp(defaultInt = 0, name = "blur-radius")
    public void setBlurRadius(String str) {
        if (this.mView != 0) {
            UIBody uIBody = this.mContext.getUIBody();
            ((ViewTreeObserverOnPreDrawListenerC2293701EjV) this.mView).setBlurRadius(Math.round(UnitUtils.toPxWithDisplayMetrics(str, uIBody.getFontSize(), this.mFontSize, uIBody.getWidth(), uIBody.getHeight(), this.mContext.getScreenMetrics())));
        }
    }

    private boolean isInTargetParent(LynxBaseUI lynxBaseUI) {
        int[] iArr = this.mChildLocation;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = getWidth() + i;
        int height = getHeight() + i2;
        getUIViewLocation(lynxBaseUI, this.mParentLocation);
        int[] iArr2 = this.mParentLocation;
        int left = iArr2[0];
        int top = iArr2[1];
        if (lynxBaseUI.isFlatten()) {
            left += lynxBaseUI.getLeft();
            top += lynxBaseUI.getTop();
        }
        int width2 = lynxBaseUI.getWidth() + left;
        int height2 = lynxBaseUI.getHeight() + top;
        ((ViewTreeObserverOnPreDrawListenerC2293701EjV) this.mView).setRootLocation(this.mParentLocation);
        if (i < left || i2 < top || width > width2 || height > height2) {
            return false;
        }
        return true;
    }

    private void getUIViewLocation(LynxBaseUI lynxBaseUI, int[] iArr) {
        if (lynxBaseUI.isFlatten()) {
            View view = ((LynxUI) lynxBaseUI.getDrawParent()).getView();
            if (view != null && this.mPreDrawingParent != view) {
                this.mPreDrawingParent = view;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                return;
            }
            return;
        }
        View view2 = ((LynxUI) lynxBaseUI).getView();
        if (view2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
    }
}
