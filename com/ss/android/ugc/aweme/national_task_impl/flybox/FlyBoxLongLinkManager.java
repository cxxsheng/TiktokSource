package com.ss.android.ugc.aweme.national_task_impl.flybox;

import X.C1031190cpe;
import X.C19853412fJ;
import X.InterfaceC537170KvI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Queue;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class FlyBoxLongLinkManager {
    public static volatile C19853412fJ LIZIZ;
    public static boolean LJFF;
    public static final FlyBoxLongLinkManager LIZ = new FlyBoxLongLinkManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(660));
    public static final Stack<Pair<Integer, String>> LIZLLL = new Stack<>();
    public static final Queue<String> LJ = new ConcurrentLinkedQueue();

    @Subscribe
    public final void onTryCloseBulletPopUpEvent(C1031190cpe closePopUpEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(closePopUpEvent, "closePopUpEvent");
        JSONObject jSONObject = closePopUpEvent.LIZ;
        Object obj = closePopUpEvent.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bullet.bridge.BaseBridgeMethod.IReturn");
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) obj;
        Object obj2 = null;
        if (jSONObject.optBoolean("force_close")) {
            ((ConcurrentLinkedQueue) LJ).clear();
            LJFF = false;
            interfaceC537170KvI.onSuccess(null);
            return;
        }
        String strOptString = jSONObject.optString("task_id");
        String strOptString2 = jSONObject.optString("challenge_id");
        for (Object obj3 : LJ) {
            String str = (String) obj3;
            if (str != null) {
                Intrinsics.checkNotNull(strOptString);
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strOptString, false, 2, (Object) null)) {
                    Intrinsics.checkNotNull(strOptString2);
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strOptString2, false, 2, (Object) null)) {
                    }
                }
                obj2 = obj3;
                break;
            }
        }
        String str2 = (String) obj2;
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            ((ConcurrentLinkedQueue) LJ).remove(str2);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("schema", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.nat7.fly.fly1", "otrclobulpop1upe", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject2.put("schema", "");
            }
            interfaceC537170KvI.onSuccess(jSONObject2);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("schema", "");
        interfaceC537170KvI.onSuccess(jSONObject3);
        LJFF = false;
    }

    public static void LIZ(Integer num, String str) {
        if (num == null) {
            Stack<Pair<Integer, String>> stack = LIZLLL;
            if (!stack.isEmpty()) {
                stack.pop();
                return;
            }
            return;
        }
        LIZLLL.push(new Pair<>(num, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            java.util.Queue<java.lang.String> r0 = com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxLongLinkManager.LJ
            java.util.concurrent.ConcurrentLinkedQueue r0 = (java.util.concurrent.ConcurrentLinkedQueue) r0
            java.util.Iterator r8 = r0.iterator()
        L8:
            boolean r0 = r8.hasNext()
            r5 = 0
            r4 = 1
            r7 = 0
            if (r0 == 0) goto L33
            java.lang.Object r6 = r8.next()
            r3 = r6
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = ""
            if (r10 != 0) goto L6c
            r0 = r2
        L1d:
            int r0 = r0.length()
            if (r0 <= 0) goto L6a
            r0 = 1
        L24:
            r1 = 2
            if (r0 == 0) goto L53
            if (r3 == 0) goto L53
            if (r10 != 0) goto L51
            r0 = r2
        L2c:
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r0, r7, r1, r5)
            if (r0 != r4) goto L53
        L32:
            r5 = r6
        L33:
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r5)
            if (r0 == 0) goto L6e
            java.util.Queue<java.lang.String> r0 = com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxLongLinkManager.LJ
            java.util.concurrent.ConcurrentLinkedQueue r0 = (java.util.concurrent.ConcurrentLinkedQueue) r0
            r0.remove(r5)
            if (r5 == 0) goto L50
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            X.19X6 r0 = new X.19X6
            r0.<init>(r1, r5)
            t.TimonTransmit.android_app_Activity_runOnUiThread(r1, r0)
        L50:
            return r4
        L51:
            r0 = r10
            goto L2c
        L53:
            if (r11 != 0) goto L68
            r0 = r2
        L56:
            int r0 = r0.length()
            if (r0 <= 0) goto L8
            if (r3 == 0) goto L8
            if (r11 == 0) goto L61
            r2 = r11
        L61:
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r2, r7, r1, r5)
            if (r0 != r4) goto L8
            goto L32
        L68:
            r0 = r11
            goto L56
        L6a:
            r0 = 0
            goto L24
        L6c:
            r0 = r10
            goto L1d
        L6e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxLongLinkManager.LIZIZ(java.lang.String, java.lang.String):boolean");
    }
}
