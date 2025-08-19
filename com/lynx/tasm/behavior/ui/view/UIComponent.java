package com.lynx.tasm.behavior.ui.view;

import android.content.Context;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;

/* loaded from: classes46.dex */
public class UIComponent extends UIView {
    public String mItemKey;
    public NodeReadyListener mNodeReadyListener;
    public OnUpdateListener mOnUpdateListener;
    public String mType;
    public int mZIndex;

    public interface NodeReadyListener {
        void onComponentNodeReady(UIComponent uIComponent);
    }

    public interface OnUpdateListener {
        void onLayoutUpdated(UIComponent uIComponent);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isAccessibilityHostUI() {
        return true;
    }

    public String getItemKey() {
        return this.mItemKey;
    }

    public OnUpdateListener getOnUpdateListener() {
        return this.mOnUpdateListener;
    }

    public String getType() {
        return this.mType;
    }

    public int getZIndex() {
        return this.mZIndex;
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        this.mOnUpdateListener = null;
        this.mNodeReadyListener = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        OnUpdateListener onUpdateListener = this.mOnUpdateListener;
        if (onUpdateListener != null) {
            onUpdateListener.onLayoutUpdated(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        NodeReadyListener nodeReadyListener = this.mNodeReadyListener;
        if (nodeReadyListener != null) {
            nodeReadyListener.onComponentNodeReady(this);
        }
    }

    @LynxProp(name = "item-key")
    public void setItemKey(String str) {
        this.mItemKey = str;
    }

    public void setNodeReadyListener(NodeReadyListener nodeReadyListener) {
        this.mNodeReadyListener = nodeReadyListener;
    }

    public void setOnUpdateListener(OnUpdateListener onUpdateListener) {
        this.mOnUpdateListener = onUpdateListener;
    }

    public void setType(String str) {
        this.mType = str;
    }

    @LynxProp(defaultInt = 0, name = "z-index")
    public void setZIndex(int i) {
        this.mZIndex = i;
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView
    public AndroidView onCreateView(Context context) {
        return new ComponentView(context);
    }

    public UIComponent(LynxContext lynxContext) {
        super(lynxContext);
        if (lynxContext.getDefaultOverflowVisible()) {
            this.mOverflow = 3;
        }
    }
}
