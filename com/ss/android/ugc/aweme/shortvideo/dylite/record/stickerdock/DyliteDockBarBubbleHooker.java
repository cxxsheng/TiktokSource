package com.ss.android.ugc.aweme.shortvideo.dylite.record.stickerdock;

import X.C0OAG;
import X.InterfaceC682220Qif;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordDockBarSceneV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DyliteDockBarBubbleHooker implements InterfaceC682220Qif {
    public final RecordDockBarSceneV2 LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC682220Qif
    public final void LIZ() {
        ObjectContainerExtensionsKt.LIZIZ(this.LIZ.a, C0OAG.class, new ALambdaS898S0100000_14(this, 579));
    }

    public DyliteDockBarBubbleHooker(RecordDockBarSceneV2 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS845S0100000_14(this, 969));
    }
}
