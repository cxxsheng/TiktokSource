package com.bytedance.android.livesdk.player.monitor;

import X.C0ZP5;
import X.C906690Zaq;
import X.C906700Zar;
import X.C906730Zau;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ScreenJumpRenderChecker {
    public final LivePlayerClient LIZ;
    public final Lazy LIZIZ;
    public final Map<String, C906690Zaq> LIZJ;
    public final C906700Zar LIZLLL;
    public final C906730Zau LJ;

    public ScreenJumpRenderChecker(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(555));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZJ = linkedHashMap;
        LivePlayerScene.LIZ.getClass();
        C0ZP5 c0zp5 = LivePlayerScene.LJIIIZ;
        C906690Zaq c906690Zaq = new C906690Zaq(c0zp5.LIZJ);
        C0ZP5 c0zp52 = LivePlayerScene.LIZIZ;
        C906690Zaq c906690Zaq2 = new C906690Zaq(c0zp52.LIZJ);
        c906690Zaq.LJ = c906690Zaq2;
        c906690Zaq2.LJ = c906690Zaq;
        linkedHashMap.put(c0zp5.LIZJ, c906690Zaq);
        linkedHashMap.put(c0zp52.LIZJ, c906690Zaq2);
        this.LIZLLL = new C906700Zar(this);
        this.LJ = new C906730Zau();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e4, code lost:
    
        r0 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.view.IRenderView r13) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.monitor.ScreenJumpRenderChecker.LIZ(com.bytedance.android.livesdkapi.view.IRenderView):void");
    }
}
