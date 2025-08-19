package com.bytedance.locallife.tempo2;

import X.C1868600ycJ;
import X.C1869320ydT;
import X.C1869700ye5;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoTemplateCard {
    public final String LIZ;
    public final String LIZIZ;
    public final C1869320ydT LIZJ;
    public final ProtoTree LIZLLL;
    public final Map<String, Object> LJ;
    public final ConcurrentHashMap<String, C1869700ye5> LJFF;
    public final ConcurrentHashMap<String, Object> LJI;
    public volatile boolean LJII;
    public StretchTree LJIIIIZZ;
    public final YogaNode LJIIIZ;

    public enum RefreshFrom {
        LOAD,
        SET_STATE
    }

    public TempoTemplateCard(String str, String str2, C1869320ydT loadConfig, ProtoTree protoTree, Map<String, ? extends Object> props, Map<String, ? extends Object> bizGlobalProps, Map<String, ? extends Object> engineGlobalProps, String str3) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(protoTree, "protoTree");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(bizGlobalProps, "bizGlobalProps");
        Intrinsics.checkNotNullParameter(engineGlobalProps, "engineGlobalProps");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = loadConfig;
        this.LIZLLL = protoTree;
        this.LJ = props;
        new LinkedBlockingQueue();
        this.LJFF = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(engineGlobalProps);
        concurrentHashMap.putAll(bizGlobalProps);
        if (str3 != null) {
            concurrentHashMap.put("containerID", str3);
        }
        C1868600ycJ c1868600ycJ = loadConfig.LJIIZILJ;
        if (c1868600ycJ != null) {
            concurrentHashMap.put("geckoId", c1868600ycJ.LIZ);
        }
        concurrentHashMap.put("font_scale", Float.valueOf(loadConfig.LJ));
        this.LJI = concurrentHashMap;
        this.LJIIIZ = YogaNodeFactory.create();
    }
}
