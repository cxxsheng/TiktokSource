package com.lynx.tasm.behavior;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.BehaviorClassWarmer;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;

/* loaded from: classes32.dex */
public class Behavior {
    public final boolean mCreateAsync;
    public final boolean mFlatten;
    public String mName;

    public BehaviorClassWarmer createClassWarmer() {
        return null;
    }

    public LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
        return null;
    }

    public LynxFlattenUI createFlattenUIFiber(LynxContext lynxContext) {
        return null;
    }

    public ShadowNode createShadowNode() {
        return null;
    }

    public String getName() {
        return this.mName;
    }

    public boolean supportCreateAsync() {
        return this.mCreateAsync;
    }

    public final boolean supportUIFlatten() {
        return this.mFlatten;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(getClass().getSimpleName());
        sb.append(" - ");
        sb.append(this.mName);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public Behavior(String str) {
        this(str, false, false);
    }

    public LynxUI createUI(LynxContext lynxContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mName);
        sb.append(" is a virtual node, do not have real ui!");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public LynxUI createUIFiber(LynxContext lynxContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mName);
        sb.append(" is a virtual node, do not have real ui!");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public Behavior(String str, boolean z) {
        this.mName = str;
        this.mFlatten = z;
    }

    public Behavior(String str, boolean z, boolean z2) {
        this.mName = str;
        this.mFlatten = z;
        this.mCreateAsync = z2;
    }
}
