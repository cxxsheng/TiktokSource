package com.ss.android.ugc.aweme.dylite_assistant.anchor;

import X.C0LNW;
import X.C1136690fZo;
import X.C1137940fbp;
import X.InterfaceC1137960fbr;
import X.InterfaceC396901Zk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DyliteAssistantAnchorImpl implements InterfaceC396901Zk {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(205));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(204));

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            if (r8 == 0) goto L94
            int r0 = r8.length()
            if (r0 == 0) goto L94
            android.net.Uri r8 = android.net.Uri.parse(r8)
            java.lang.String r0 = "sslocal://polaris/lynxview"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r7 = r0.buildUpon()
            java.lang.String r0 = "buildUpon(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.util.Set r1 = r8.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r0.addAll(r1)
            java.lang.String r6 = "positions"
            r0.add(r6)
            java.lang.String r5 = "scene"
            r0.add(r5)
            java.lang.String r4 = "direct_task"
            r0.add(r4)
            java.util.Iterator r3 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L44:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r3.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            int r1 = r2.hashCode()
            r0 = -1640932325(0xffffffff9e315c1b, float:-9.389349E-21)
            if (r1 == r0) goto L82
            r0 = 109254796(0x683188c, float:4.931279E-35)
            if (r1 == r0) goto L7a
            r0 = 1707117674(0x65c08c6a, float:1.1366057E23)
            if (r1 != r0) goto L6e
            boolean r0 = r2.equals(r6)
            if (r0 != 0) goto L89
        L6e:
            java.lang.String r0 = r8.getQueryParameter(r2)
            if (r0 != 0) goto L76
            java.lang.String r0 = ""
        L76:
            r7.appendQueryParameter(r2, r0)
            goto L44
        L7a:
            boolean r0 = r2.equals(r5)
            if (r0 == 0) goto L6e
            r0 = r10
            goto L76
        L82:
            boolean r0 = r2.equals(r4)
            if (r0 != 0) goto L89
            goto L6e
        L89:
            r0 = r9
            goto L76
        L8b:
            android.net.Uri r0 = r7.build()
            java.lang.String r0 = r0.toString()
            return r0
        L94:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dylite_assistant.anchor.DyliteAssistantAnchorImpl.LIZ(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // X.InterfaceC396901Zk
    public final Pair<Boolean, String> anchorBySelf(String str, String str2, JSONObject originEvent, Function2<? super String, ? super JSONObject, Unit> callback) {
        String strLJ;
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before: enterFrom = ");
        sb.append(str);
        sb.append(", schema = ");
        sb.append(str2);
        sb.append(", originEvent = ");
        sb.append(originEvent);
        ALog.i("DyliteAssistantAnchorImpl", StringBuilderCache.release(sb));
        DyliteAssistantPopViewTrigger dyliteAssistantPopViewTrigger = DyliteAssistantPopViewTrigger.LIZ;
        dyliteAssistantPopViewTrigger.getClass();
        C1136690fZo c1136690fZo = (C1136690fZo) PopViewManager.LIZLLL(C0LNW.LIZ(dyliteAssistantPopViewTrigger));
        if (c1136690fZo == null) {
            return new Pair<>(Boolean.FALSE, "assistantModel is null.");
        }
        InterfaceC1137960fbr interfaceC1137960fbr = (InterfaceC1137960fbr) this.LIZIZ.getValue();
        if (interfaceC1137960fbr != null && interfaceC1137960fbr.LIZLLL(c1136690fZo)) {
            C1137940fbp c1137940fbpLJIIIIZZ = c1136690fZo.LJIIIIZZ();
            String strLIZ = null;
            if (c1137940fbpLJIIIIZZ != null) {
                strLJ = c1137940fbpLJIIIIZZ.LJ();
            } else {
                strLJ = null;
            }
            if (Intrinsics.areEqual(str, ((IGoldBoosterService) this.LIZ.getValue()).getEntranceFrameManagerEnterFrom())) {
                C1137940fbp c1137940fbpLJIIIIZZ2 = c1136690fZo.LJIIIIZZ();
                if (c1137940fbpLJIIIIZZ2 != null) {
                    strLIZ = c1137940fbpLJIIIIZZ2.LIZJ();
                }
            } else {
                C1137940fbp c1137940fbpLJIIIIZZ3 = c1136690fZo.LJIIIIZZ();
                if (c1137940fbpLJIIIIZZ3 != null) {
                    strLIZ = c1137940fbpLJIIIIZZ3.LIZ();
                }
            }
            if (strLJ == null) {
                return new Pair<>(Boolean.FALSE, "taskKey is not valid.");
            }
            if (strLIZ == null) {
                return new Pair<>(Boolean.FALSE, "scene is not valid.");
            }
            try {
                String strLIZ2 = LIZ(str2, strLJ, strLIZ);
                try {
                    originEvent.put("positions", strLJ);
                    originEvent.put(Scene.SCENE_SERVICE, strLIZ);
                    originEvent.put("direct_task", strLJ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl.an.dyl6", "gnee", "java/lang/Throwable", ProfileManager.VERSION);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("after: enterFrom = ");
                sb2.append(str);
                sb2.append(", schema = ");
                sb2.append(strLIZ2);
                sb2.append(", event = ");
                sb2.append(originEvent);
                ALog.i("DyliteAssistantAnchorImpl", StringBuilderCache.release(sb2));
                callback.invoke(strLIZ2, originEvent);
                return new Pair<>(Boolean.TRUE, "");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dyl.an.dyl6", "ancbsel2", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("errorMsg = ");
                sb3.append(th2.getMessage());
                ALog.e("DyliteAssistantAnchorImpl", StringBuilderCache.release(sb3));
                Boolean bool = Boolean.FALSE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("errorMsg = ");
                sb4.append(th2.getMessage());
                return new Pair<>(bool, StringBuilderCache.release(sb4));
            }
        }
        return new Pair<>(Boolean.FALSE, "checkAssistantModel is not valid.");
    }
}
