package com.bytedance.ies.ugc.aweme.evil.tree;

import X.C1868280ybn;
import X.C1869100yd7;
import com.bytedance.ies.ugc.aweme.evil.node.EvilNode;
import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NativeProtoTree extends C1868280ybn {
    public Css css;
    public final C1869100yd7 evilTemplateParser;
    public Map<String, ? extends EvilNode> mNativeNodeMap;
    public volatile long protoTreeNativePtr;

    private Object[] getObjects() {
        return new Object[]{this.evilTemplateParser, Long.valueOf(this.protoTreeNativePtr)};
    }

    private final native void native_init_call(long j, long j2, long j3, IScriptMethodContext iScriptMethodContext, long j4, LogMonitor logMonitor, boolean z);

    public final NativeProtoTree copy(C1869100yd7 c1869100yd7, long j) {
        return new NativeProtoTree(c1869100yd7, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NativeProtoTree) {
            return CheckNpe.checkEqual(((NativeProtoTree) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final native Object getNativeCss(long j);

    public final native Object getNativeNormalNodeMap(long j);

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public final native void release(long j);

    public String toString() {
        return CheckNpe.toStringFormat("NativeProtoTree:%s,%s", getObjects());
    }

    public final void finalize() {
        nativeRelease();
    }

    @Override // X.C1868280ybn
    public Css getCss() {
        return this.css;
    }

    public final C1869100yd7 getEvilTemplateParser() {
        return this.evilTemplateParser;
    }

    public final long getProtoTreeNativePtr() {
        return this.protoTreeNativePtr;
    }

    public final void preCallInitCall() {
        native_init_call(0L, 0L, 0L, null, 0L, null, true);
    }

    private final synchronized void nativeRelease() {
        if (this.protoTreeNativePtr == 0) {
            return;
        }
        release(this.protoTreeNativePtr);
        this.protoTreeNativePtr = 0L;
    }

    public final synchronized boolean isValid() {
        boolean z;
        if (this.protoTreeNativePtr != 0) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    @Override // X.C1868280ybn
    public Map<String, EvilNode> getNodeMap() {
        Map<String, ? extends EvilNode> map = this.mNativeNodeMap;
        Map mapEmptyMap = map;
        if (map == null) {
            Object nativeNormalNodeMap = getNativeNormalNodeMap(this.protoTreeNativePtr);
            if (!(nativeNormalNodeMap instanceof Map)) {
                nativeNormalNodeMap = null;
            }
            Map map2 = (Map) nativeNormalNodeMap;
            mapEmptyMap = map2;
            if (map2 == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        if (!Intrinsics.areEqual(this.mNativeNodeMap, mapEmptyMap)) {
            this.mNativeNodeMap = mapEmptyMap;
        }
        return mapEmptyMap;
    }

    @Override // X.C1868280ybn
    public void setCss(Css css) {
        this.css = css;
    }

    public final void setProtoTreeNativePtr(long j) {
        this.protoTreeNativePtr = j;
    }

    @Override // X.C1868280ybn
    public void setNodeMap(Map<String, ? extends EvilNode> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mNativeNodeMap = value;
    }

    public NativeProtoTree(C1869100yd7 c1869100yd7, long j) {
        super(c1869100yd7, MapsKt__MapsKt.emptyMap(), null, CollectionsKt__CollectionsKt.emptyList(), "", "", "");
        this.evilTemplateParser = c1869100yd7;
        this.protoTreeNativePtr = j;
        Object nativeCss = getNativeCss(this.protoTreeNativePtr);
        this.css = (Css) (nativeCss instanceof Css ? nativeCss : null);
    }

    public final void initCall(JData jData, JData jBuildInMap, IScriptMethodContext javaScriptContext, long j, LogMonitor logMonitor) {
        Intrinsics.checkNotNullParameter(jData, "jData");
        Intrinsics.checkNotNullParameter(jBuildInMap, "jBuildInMap");
        Intrinsics.checkNotNullParameter(javaScriptContext, "javaScriptContext");
        Intrinsics.checkNotNullParameter(logMonitor, "logMonitor");
        native_init_call(this.protoTreeNativePtr, jData.getNativePtr(), jBuildInMap.getNativePtr(), javaScriptContext, j, logMonitor, false);
    }
}
