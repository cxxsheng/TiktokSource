package com.lynx.tasm.behavior.shadow;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.Assertions;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.PaintingContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.shadow.text.EventTargetSpan;
import com.lynx.tasm.behavior.utils.PropsUpdater;
import com.lynx.tasm.event.EventsListener;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes46.dex */
public class ShadowNode extends LayoutNode {
    public ArrayList<ShadowNode> mChildren;
    public LynxContext mContext;
    public ReadableMap mDataset = new JavaOnlyMap();
    public boolean mDestroyed;
    public boolean mEnableTouchPseudoPropagation;
    public EventTarget.EnableStatus mEventThrough;
    public Map<String, EventsListener> mEvents;
    public EventTarget.EnableStatus mIgnoreFocus;
    public ShadowNode mParent;
    public ShadowNode mRootNode;
    public ShadowStyle mShadowStyle;
    public String mTagName;

    public Object getExtraBundle() {
        return null;
    }

    public boolean isVirtual() {
        return false;
    }

    public void onAfterUpdateTransaction() {
    }

    public void onCollectExtraUpdates(PaintingContext paintingContext) {
    }

    public void onDestroy() {
    }

    public boolean supportInlineView() {
        return false;
    }

    public final ShadowNode getParent() {
        return this.mParent;
    }

    public ShadowStyle getShadowStyle() {
        return this.mShadowStyle;
    }

    public final boolean isDestroyed() {
        return this.mDestroyed;
    }

    public String toString() {
        return this.mTagName;
    }

    public final LynxContext getContext() {
        LynxContext lynxContext = this.mContext;
        Assertions.assertNotNull(lynxContext);
        return lynxContext;
    }

    public final String getTagName() {
        String str = this.mTagName;
        Assertions.assertNotNull(str);
        return str;
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public final void destroy() {
        this.mDestroyed = true;
        onDestroy();
        super.destroy();
    }

    public final int getChildCount() {
        ArrayList<ShadowNode> arrayList = this.mChildren;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public ShadowNode() {
        EventTarget.EnableStatus enableStatus = EventTarget.EnableStatus.Undefined;
        this.mIgnoreFocus = enableStatus;
        this.mEventThrough = enableStatus;
        this.mEnableTouchPseudoPropagation = true;
    }

    private ShadowNode findNonVirtualNode() {
        if (!isVirtual()) {
            return this;
        }
        ShadowNode parent = getParent();
        while (parent != null && parent.isVirtual()) {
            parent = parent.getParent();
        }
        return parent;
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public boolean isDirty() {
        if (!isVirtual()) {
            return super.isDirty();
        }
        ShadowNode shadowNodeFindNonVirtualNode = findNonVirtualNode();
        if (shadowNodeFindNonVirtualNode != null) {
            return shadowNodeFindNonVirtualNode.isDirty();
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public void markDirty() {
        if (this.mDestroyed) {
            return;
        }
        if (!isVirtual()) {
            super.markDirty();
            return;
        }
        ShadowNode shadowNodeFindNonVirtualNode = findNonVirtualNode();
        if (shadowNodeFindNonVirtualNode != null) {
            shadowNodeFindNonVirtualNode.markDirty();
        }
    }

    public boolean needGenerateEventTargetSpan() {
        Map<String, EventsListener> map = this.mEvents;
        if (map == null || map.isEmpty()) {
            EventTarget.EnableStatus enableStatus = this.mIgnoreFocus;
            EventTarget.EnableStatus enableStatus2 = EventTarget.EnableStatus.Undefined;
            if (enableStatus == enableStatus2 && this.mEventThrough == enableStatus2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public EventTargetSpan toEventTargetSpan() {
        return new EventTargetSpan(getSignature(), this.mEvents, this.mIgnoreFocus, this.mEnableTouchPseudoPropagation, this.mEventThrough, this.mDataset);
    }

    public void setContext(LynxContext lynxContext) {
        this.mContext = lynxContext;
    }

    @LynxProp(name = "dataset")
    public void setDataset(ReadableMap readableMap) {
        this.mDataset = readableMap;
    }

    public void setEvents(Map<String, EventsListener> map) {
        this.mEvents = map;
    }

    public final void setTagName(String str) {
        this.mTagName = str;
    }

    public final int indexOf(ShadowNode shadowNode) {
        ArrayList<ShadowNode> arrayList = this.mChildren;
        if (arrayList == null) {
            return -1;
        }
        return arrayList.indexOf(shadowNode);
    }

    @LynxProp(name = "vertical-align")
    public void setVerticalAlign(ReadableArray readableArray) {
        if (!this.mContext.isTextRefactorEnabled()) {
            setVerticalAlignOnShadowNode(readableArray);
        }
    }

    public void reportNullError(String str) {
        if (this.mContext != null) {
            this.mContext.handleLynxError(new LynxError(60401, str, "", "error"));
        }
    }

    @LynxProp(name = "enable-touch-pseudo-propagation")
    public void setEventThroughPropagation(Dynamic dynamic) {
        if (dynamic == null) {
            this.mEnableTouchPseudoPropagation = true;
            return;
        }
        try {
            this.mEnableTouchPseudoPropagation = dynamic.asBoolean();
        } catch (Throwable th) {
            LLog.i("lynx_ShadowNode", th.toString());
            this.mEnableTouchPseudoPropagation = true;
        }
    }

    public final ShadowNode getChildAt(int i) {
        ArrayList<ShadowNode> arrayList = this.mChildren;
        if (arrayList != null) {
            return arrayList.get(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" out of bounds: node has no children");
        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public ShadowNode removeChildAt(int i) {
        ArrayList<ShadowNode> arrayList = this.mChildren;
        if (arrayList != null) {
            ShadowNode shadowNodeRemove = arrayList.remove(i);
            shadowNodeRemove.mParent = null;
            return shadowNodeRemove;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" out of bounds: node has no children");
        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @LynxProp(name = "event-through")
    public void setEventThrough(Dynamic dynamic) {
        EventTarget.EnableStatus enableStatus;
        if (dynamic == null) {
            this.mEventThrough = EventTarget.EnableStatus.Undefined;
        }
        try {
            if (dynamic.asBoolean()) {
                enableStatus = EventTarget.EnableStatus.Enable;
            } else {
                enableStatus = EventTarget.EnableStatus.Disable;
            }
            this.mEventThrough = enableStatus;
        } catch (Throwable th) {
            LLog.i("lynx_ShadowNode", th.toString());
            this.mEventThrough = EventTarget.EnableStatus.Undefined;
        }
    }

    @LynxProp(name = "ignore-focus")
    public void setIgnoreFocus(Dynamic dynamic) {
        EventTarget.EnableStatus enableStatus;
        if (dynamic == null) {
            this.mIgnoreFocus = EventTarget.EnableStatus.Undefined;
            return;
        }
        try {
            if (dynamic.asBoolean()) {
                enableStatus = EventTarget.EnableStatus.Enable;
            } else {
                enableStatus = EventTarget.EnableStatus.Disable;
            }
            this.mIgnoreFocus = enableStatus;
        } catch (Throwable th) {
            LLog.i("lynx_ShadowNode", th.toString());
            this.mIgnoreFocus = EventTarget.EnableStatus.Undefined;
        }
    }

    public void setVerticalAlignOnShadowNode(ReadableArray readableArray) {
        if (this.mShadowStyle == null) {
            this.mShadowStyle = new ShadowStyle();
        }
        if (readableArray != null && readableArray.size() >= 2) {
            this.mShadowStyle.verticalAlign = readableArray.getInt(0);
            this.mShadowStyle.verticalAlignLength = (float) readableArray.getDouble(1);
        } else {
            ShadowStyle shadowStyle = this.mShadowStyle;
            shadowStyle.verticalAlign = 0;
            shadowStyle.verticalAlignLength = 0.0f;
        }
        markDirty();
    }

    public final void updateProperties(StylesDiffMap stylesDiffMap) {
        try {
            PropsUpdater.updateProps(this, stylesDiffMap);
            onAfterUpdateTransaction();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Catch exception for tag: ");
            sb.append(getTagName());
            LLog.e("lynx_ShadowNode", StringBuilderCache.release(sb));
            getContext().handleException(e);
        }
    }

    public void addChildAt(ShadowNode shadowNode, int i) {
        if (shadowNode.getParent() == null) {
            if (this.mChildren == null) {
                this.mChildren = new ArrayList<>(4);
            }
            this.mChildren.add(i, shadowNode);
            shadowNode.mParent = this;
            return;
        }
        throw new RuntimeException("Tried to add child that already has a parent! Remove it from its parent first.");
    }
}
