package com.ss.android.ugc.aweme.adaptation.singlecreation.root;

import X.C1153004Wf;
import X.C1898500zOX;
import X.InterfaceC2273741DsP;
import android.os.Bundle;
import com.ss.android.ugc.aweme.property.ToolFixSCSaveInstanceAnr;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.KevaDiskCache;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes32.dex */
public final class SCSceneStateSaveStrategy implements InterfaceC2273741DsP {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public SCSceneStateSaveStrategy() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZ = string;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        this.LIZIZ = string2;
    }

    @Override // X.InterfaceC2273741DsP
    public final void onClear() {
        Map<String, Bundle> map = C1153004Wf.LIZ;
        TypeIntrinsics.asMutableMap(map).remove(this.LIZJ);
        ((HashMap) map).remove(this.LIZ);
        KevaDiskCache kevaDiskCache = C1898500zOX.LIZ;
        final String str = this.LIZJ;
        final String str2 = this.LIZLLL;
        ExecutorService executorService = C1898500zOX.LIZJ;
        executorService.execute(new Runnable() { // from class: X.0zOY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str;
                if (str3 != null) {
                    C1898500zOX.LIZ.LIZIZ(str3);
                }
                String str4 = str2;
                if (str4 != null) {
                    C1898500zOX.LIZ.LIZIZ(str4);
                }
            }
        });
        final String str3 = this.LIZ;
        final String str4 = this.LIZIZ;
        executorService.execute(new Runnable() { // from class: X.0zOY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str32 = str3;
                if (str32 != null) {
                    C1898500zOX.LIZ.LIZIZ(str32);
                }
                String str42 = str4;
                if (str42 != null) {
                    C1898500zOX.LIZ.LIZIZ(str42);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    @Override // X.InterfaceC2273741DsP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LIZIZ(android.os.Bundle r8) {
        /*
            r7 = this;
            java.lang.String r0 = "hostSavedInstanceState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "key_sc_scene_state_save_strategy"
            java.lang.String r5 = r8.getString(r0)
            r6 = 0
            if (r5 != 0) goto Lf
            return r6
        Lf:
            java.lang.String r0 = "key_sc_scene_state_save_strategy_verify"
            java.lang.String r3 = r8.getString(r0)
            if (r3 != 0) goto L18
            return r6
        L18:
            r7.LIZJ = r5
            r7.LIZLLL = r3
            java.util.Map<java.lang.String, android.os.Bundle> r0 = X.C1153004Wf.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r5)
            android.os.Bundle r0 = (android.os.Bundle) r0
            if (r0 == 0) goto L29
            return r0
        L29:
            com.ss.android.ugc.tools.large.transaction.KevaDiskCache r0 = X.C1898500zOX.LIZ
            com.ss.android.ugc.tools.large.transaction.KevaDiskCache r1 = X.C1898500zOX.LIZ
            r1.getClass()
            kotlin.Lazy r0 = r1.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            r2 = 0
            boolean r0 = r0.getBoolean(r3, r2)
            if (r0 == 0) goto L75
            byte[] r1 = r1.LIZLLL(r5)
            int r0 = r1.length
            if (r0 != 0) goto L47
            r2 = 1
        L47:
            r0 = r2 ^ 1
            if (r0 == 0) goto L75
            android.os.Bundle r1 = X.C1898520zOZ.LIZ(r1)     // Catch: java.lang.Exception -> L50
            goto L76
        L50:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.t.lar5.tra17.SceneLargeTransaction"
            java.lang.String r0 = "readBundleFromDiskSync"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "SceneLargeTransaction read disk failed uuid: "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = ", exception: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.LIZIZ(r0)
        L75:
            r1 = r6
        L76:
            if (r1 == 0) goto L7f
            int r0 = r1.size()
            if (r0 <= 0) goto L7f
            return r1
        L7f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adaptation.singlecreation.root.SCSceneStateSaveStrategy.LIZIZ(android.os.Bundle):android.os.Bundle");
    }

    @Override // X.InterfaceC2273741DsP
    public final void LIZ(Bundle hostOutState, Bundle sceneOutState) {
        Intrinsics.checkNotNullParameter(hostOutState, "hostOutState");
        Intrinsics.checkNotNullParameter(sceneOutState, "sceneOutState");
        if (!hostOutState.containsKey("key_sc_scene_state_save_strategy") && !hostOutState.containsKey("key_sc_scene_state_save_strategy_verify")) {
            hostOutState.putString("key_sc_scene_state_save_strategy", this.LIZ);
            hostOutState.putString("key_sc_scene_state_save_strategy_verify", this.LIZIZ);
            ((HashMap) C1153004Wf.LIZ).put(this.LIZ, sceneOutState);
            if (ToolFixSCSaveInstanceAnr.LIZ() == 1) {
                ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS562S0200000_37(this, sceneOutState, 93), 31, null);
                return;
            } else {
                KevaDiskCache kevaDiskCache = C1898500zOX.LIZ;
                C1898500zOX.LIZ(this.LIZ, this.LIZIZ, sceneOutState);
                return;
            }
        }
        throw new IllegalStateException("Host have multi scene environment");
    }
}
