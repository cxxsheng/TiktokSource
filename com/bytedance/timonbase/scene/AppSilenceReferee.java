package com.bytedance.timonbase.scene;

import X.InterfaceC833580WgD;
import com.bytedance.timonbase.scene.silenceimpl.WindowManagerGlobalInfiltrator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;

/* loaded from: classes14.dex */
public final class AppSilenceReferee {
    public final List<Long> LIZ;
    public long LIZIZ;

    public AppSilenceReferee(long j) {
        this.LIZIZ = j;
        WindowManagerGlobalInfiltrator.LIZJ.getClass();
        WindowManagerGlobalInfiltrator.LIZ();
        InterfaceC833580WgD interfaceC833580WgD = ScenesDetector.LJI;
        if (interfaceC833580WgD != null) {
            interfaceC833580WgD.LIZ(AFLambdaS378S0000000_20.get$arr$(64));
        }
        this.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{0L, 30000L, 600000L, 1200000L});
    }
}
