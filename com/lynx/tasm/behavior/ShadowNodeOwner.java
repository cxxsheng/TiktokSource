package com.lynx.tasm.behavior;

import android.util.DisplayMetrics;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;
import com.lynx.tasm.behavior.shadow.LayoutTick;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.event.EventsListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public class ShadowNodeOwner extends LayoutContext {
    public final BehaviorRegistry mBehaviorRegistry;
    public final LayoutTick mLayoutTick;
    public LynxContext mLynxContext;
    public final ShadowNodeRegistry mShadowNodeRegistry = new ShadowNodeRegistry();
    public LayoutNodeManager mLayoutNodeManager = new LayoutNodeManager();

    @Override // com.lynx.tasm.behavior.LayoutContext
    public DisplayMetrics getScreenMetrics() {
        return this.mLynxContext.getScreenMetrics();
    }

    private void requestRelayout() {
        this.mLayoutTick.request(new Runnable() { // from class: com.lynx.tasm.behavior.ShadowNodeOwner.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ShadowNodeOwner.this.triggerLayout();
            }
        });
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void scheduleLayout() {
        if (isDestroyed()) {
            return;
        }
        requestRelayout();
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void detachNativePtr() {
        SparseArray<ShadowNode> allNodes;
        super.detachNativePtr();
        ShadowNodeRegistry shadowNodeRegistry = this.mShadowNodeRegistry;
        if (shadowNodeRegistry != null && (allNodes = shadowNodeRegistry.getAllNodes()) != null && allNodes.size() > 0) {
            for (int i = 0; i < allNodes.size(); i++) {
                allNodes.valueAt(i).destroy();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void attachLayoutNodeManager(long j) {
        this.mLayoutNodeManager.attachNativePtr(j);
    }

    public ShadowNode getShadowNode(int i) {
        return this.mShadowNodeRegistry.getNode(i);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void dispatchOnLayoutBefore(int i) {
        this.mShadowNodeRegistry.getNode(i).onLayoutBefore();
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public Object getExtraBundle(int i) {
        ShadowNode node = this.mShadowNodeRegistry.getNode(i);
        if (node == null) {
            return null;
        }
        return node.getExtraBundle();
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void setFontFaces(ReadableMap readableMap) {
        this.mLynxContext.setFontFaces(readableMap.getMap("fontfaces"));
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void destroyNodes(int[] iArr) {
        for (int i : iArr) {
            ShadowNode shadowNodeRemoveNode = this.mShadowNodeRegistry.removeNode(i);
            if (shadowNodeRemoveNode != null) {
                shadowNodeRemoveNode.destroy();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void removeNode(int i, int i2, int i3) {
        this.mShadowNodeRegistry.getNode(i).removeChildAt(i3);
    }

    public ShadowNodeOwner(LynxContext lynxContext, BehaviorRegistry behaviorRegistry, LayoutTick layoutTick) {
        this.mLynxContext = lynxContext;
        this.mBehaviorRegistry = behaviorRegistry;
        this.mLayoutTick = layoutTick;
        createNativeLayoutContext(this);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void insertNode(int i, int i2, int i3) {
        ShadowNode node = this.mShadowNodeRegistry.getNode(i);
        ShadowNode node2 = this.mShadowNodeRegistry.getNode(i2);
        if (i3 == -1) {
            i3 = node.getChildCount();
        }
        node.addChildAt(node2, i3);
        node.markDirty();
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void moveNode(int i, int i2, int i3, int i4) {
        ShadowNode node = this.mShadowNodeRegistry.getNode(i);
        ShadowNode node2 = this.mShadowNodeRegistry.getNode(i2);
        node.removeChildAt(i3);
        node.addChildAt(node2, i4);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void updateProps(int i, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray) {
        ShadowNode node = this.mShadowNodeRegistry.getNode(i);
        if (node != null) {
            if (readableMap != null) {
                node.updateProperties(new StylesDiffMap(readableMap, readableMapBuffer));
            }
            if (readableArray != null) {
                node.setEvents(EventsListener.convertEventListeners(readableArray));
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trying to update non-existent view with tag ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void dispatchOnLayout(int i, int i2, int i3, int i4, int i5) {
        this.mShadowNodeRegistry.getNode(i).onLayout(i2, i3, i4, i5);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public int createNode(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z) {
        int i2;
        ShadowNode shadowNodeCreateShadowNode = this.mBehaviorRegistry.get(str).createShadowNode();
        if (shadowNodeCreateShadowNode != null) {
            i2 = 4;
        } else {
            i2 = 1;
            if (!z) {
                return 1;
            }
            shadowNodeCreateShadowNode = new NativeLayoutNodeRef();
        }
        shadowNodeCreateShadowNode.setSignature(i);
        shadowNodeCreateShadowNode.setTagName(str);
        shadowNodeCreateShadowNode.setContext(this.mLynxContext);
        shadowNodeCreateShadowNode.setLayoutNodeManager(this.mLayoutNodeManager);
        shadowNodeCreateShadowNode.setEvents(EventsListener.convertEventListeners(readableArray));
        this.mShadowNodeRegistry.addNode(shadowNodeCreateShadowNode);
        if (readableMap != null) {
            shadowNodeCreateShadowNode.updateProperties(new StylesDiffMap(readableMap, readableMapBuffer));
        }
        if (!isDestroyed()) {
            shadowNodeCreateShadowNode.attachNativePtr(1L);
        }
        if (shadowNodeCreateShadowNode.isVirtual()) {
            i2 |= 2;
        }
        if (z && shadowNodeCreateShadowNode.supportInlineView()) {
            return i2 | 32;
        }
        return i2;
    }
}
