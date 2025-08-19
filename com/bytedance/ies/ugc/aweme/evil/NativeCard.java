package com.bytedance.ies.ugc.aweme.evil;

import X.C1868540ycD;
import X.InterfaceC1868380ybx;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree;
import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NativeCard extends Card {
    public final JData LJIILL;
    public final JData LJIILLIIL;
    public final JData LJIIZILJ;
    public final JData LJIJ;

    public final native void native_call_lifecycle(EvilEngine evilEngine, String str, long j, long j2, long j3, long j4, long j5, IScriptMethodContext iScriptMethodContext, LogMonitor logMonitor);

    @Override // com.bytedance.ies.ugc.aweme.evil.Card
    public final void LIZLLL() {
        super.LIZLLL();
        LJIIIZ(new NativeCard$destroyOther$1(this, null));
        LJIIIZ(new NativeCard$destroyOther$2(this, null));
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.Card
    public final void LJIIJJI(Map<String, Object> lifeCycleData) {
        Intrinsics.checkNotNullParameter(lifeCycleData, "lifeCycleData");
        LJIIIZ(new NativeCard$updateLifeCycle$1(this, lifeCycleData, null));
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.Card
    public final Object LJFF(Continuation<? super Unit> continuation) {
        Object objLJIIIIZZ = LJIIIIZZ(continuation, new NativeCard$initCall$2(this, null));
        if (objLJIIIIZZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIIIIZZ;
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.Card
    public final void LIZIZ(C1868540ycD loadConfig, String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        LJIIIZ(new NativeCard$callLifeCycle$1(this, loadConfig, script, null));
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.Card
    public final Object LJII(Map<Object, ? extends Object> map, Continuation<? super Unit> continuation) {
        Object objLJIIIIZZ = LJIIIIZZ(continuation, new NativeCard$mergeData$2(this, map, null));
        if (objLJIIIIZZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIIIIZZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeCard(String uniqueID, C1868540ycD loadContext, NativeProtoTree protoTree, Map<Object, Object> data, InterfaceC1868380ybx interfaceC1868380ybx, Map<String, ? extends Object> buildInMap) {
        super(uniqueID, loadContext, protoTree, data, interfaceC1868380ybx, buildInMap);
        Intrinsics.checkNotNullParameter(uniqueID, "uniqueID");
        Intrinsics.checkNotNullParameter(loadContext, "loadContext");
        Intrinsics.checkNotNullParameter(protoTree, "protoTree");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(buildInMap, "buildInMap");
        JData jData = new JData();
        this.LJIILL = jData;
        JData jData2 = new JData();
        this.LJIILLIIL = jData2;
        JData jData3 = new JData();
        this.LJIIZILJ = jData3;
        JData jData4 = new JData();
        this.LJIJ = jData4;
        jData.putAll((Map<Object, ? extends Object>) data);
        jData2.putAll(buildInMap);
        jData4.putAll(jData2);
        jData4.putMap("__lifecycle", jData3);
    }
}
