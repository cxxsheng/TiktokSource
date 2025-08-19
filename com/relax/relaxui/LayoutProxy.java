package com.relax.relaxui;

import X.C2272351DqA;
import X.C2292041Egp;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.shadow.CustomMeasureFunc;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.event.EventsListener;
import com.relax.util.LynxUIParamAdapter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class LayoutProxy {
    public C2292041Egp LIZJ;
    public LynxUIOwner LIZLLL;
    public final HashSet<Integer> LIZIZ = new HashSet<>();
    public final HashMap<Integer, HashMap<String, EventsListener>> LJ = new HashMap<>();
    public final long LIZ = nativeCreateLayoutProxy(this);

    private native long nativeCreateLayoutProxy(Object obj);

    private native void nativeTriggerLayout(long j);

    public void destroy() {
    }

    public final void LIZ() {
        long j = this.LIZ;
        if (j != 0) {
            nativeTriggerLayout(j);
        }
    }

    public void scheduleLayout() {
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null) {
            return;
        }
        c2292041Egp.triggerLayout();
    }

    public void destroyAllNodes() {
        if (this.LIZJ == null) {
            return;
        }
        int size = this.LIZIZ.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            Iterator<Integer> it = this.LIZIZ.iterator();
            if (it.hasNext()) {
                iArr[i] = it.next().intValue();
            }
        }
        this.LIZIZ.clear();
        destroyNodes(iArr);
    }

    public void align(int i) {
        ShadowNode shadowNode = getShadowNode(i);
        if (shadowNode == null) {
            return;
        }
        shadowNode.align();
    }

    public void attachLayoutNodeManager(long j) {
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null) {
            return;
        }
        c2292041Egp.attachLayoutNodeManager(j);
    }

    public void dispatchOnLayoutBefore(int i) {
        ShadowNode shadowNode;
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null || (shadowNode = c2292041Egp.getShadowNode(i)) == null) {
            return;
        }
        shadowNode.onLayoutBefore();
    }

    public void setFontFaces(ReadableMap readableMap) {
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null) {
            return;
        }
        c2292041Egp.setFontFaces(readableMap);
    }

    public void afterLayout(int i) {
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null) {
            return;
        }
        Object extraBundle = c2292041Egp.getExtraBundle(i);
        LynxUIOwner lynxUIOwner = this.LIZLLL;
        if (lynxUIOwner != null) {
            lynxUIOwner.updateViewExtraData(i, extraBundle);
        }
    }

    public void destroyNode(int i) {
        if (this.LIZJ == null) {
            return;
        }
        this.LIZIZ.remove(Integer.valueOf(i));
        destroyNodes(new int[]{i});
    }

    public void updateProps(int i, ReadableMap readableMap) {
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null) {
            return;
        }
        c2292041Egp.updateProps(i, readableMap, null, null);
    }

    public void removeNode(int i, int i2) {
        if (this.LIZJ == null) {
            return;
        }
        this.LIZIZ.remove(Integer.valueOf(i2));
        removeNode(i, i2, -1);
    }

    public void addLayoutEventProps(int i, String str) {
        ShadowNode shadowNode;
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp != null && (shadowNode = c2292041Egp.getShadowNode(i)) != null) {
            HashMap<String, EventsListener> map = this.LJ.get(Integer.valueOf(i));
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(str, new C2272351DqA(str));
            this.LJ.put(Integer.valueOf(i), map);
            shadowNode.setEvents(map);
        }
    }

    public void insertNode(int i, int i2, int i3) {
        if (this.LIZJ == null) {
            return;
        }
        this.LIZIZ.add(Integer.valueOf(i2));
        ShadowNode shadowNode = getShadowNode(i);
        ShadowNode shadowNode2 = getShadowNode(i2);
        if (i3 == -1) {
            i3 = shadowNode.getChildCount();
        }
        shadowNode.addChildAt(shadowNode2, i3);
    }

    public void moveNode(int i, int i2, int i3, int i4) {
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null) {
            return;
        }
        c2292041Egp.moveNode(i, i2, i3, i4);
    }

    public void dispatchOnLayout(int i, int i2, int i3, int i4, int i5) {
        ShadowNode shadowNode;
        C2292041Egp c2292041Egp = this.LIZJ;
        if (c2292041Egp == null || (shadowNode = c2292041Egp.getShadowNode(i)) == null) {
            return;
        }
        shadowNode.onLayout(i2, i3, i4, i5);
    }

    public int createNode(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z) {
        if (this.LIZJ != null) {
            this.LIZIZ.add(Integer.valueOf(i));
            int iCreateNode = createNode(i, LynxUIParamAdapter.LIZIZ(str), readableMap, readableMapBuffer, readableArray, true);
            if (getShadowNode(i) instanceof CustomMeasureFunc) {
                return iCreateNode | 4096;
            }
            return iCreateNode;
        }
        return -1;
    }

    public float[] measure(int i, float f, int i2, float f2, int i3, boolean z) {
        ShadowNode shadowNode = getShadowNode(i);
        if (shadowNode == null) {
            return new float[]{0.0f, 0.0f, 0.0f};
        }
        return shadowNode.measure(f, i2, f2, i3, z);
    }
}
