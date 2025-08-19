package com.ss.android.ugc.aweme.property;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("cutsame_loop_filling_slot_template")
/* loaded from: classes.dex */
public final class CusameLoopFillingSlotTemplate {

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CusameLoopFillingSlotTemplate$value$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<String> arrayList = CusameLoopFillingSlotTemplate.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) settingsManager.getValueSafely("cutsame_loop_filling_slot_template", ArrayList.class, arrayList);
                if (arrayList2 != null) {
                    return arrayList2;
                }
                return arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.CusameLoopFillingSlotTemplate$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return CusameLoopFillingSlotTemplate.LIZ;
            }
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:7:0x0007  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized boolean LIZ(java.lang.String r7) {
        /*
            java.lang.Class<com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate> r6 = com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate.class
            monitor-enter(r6)
            r5 = 0
            if (r7 == 0) goto L7
            goto L9
        L7:
            r0 = 0
            goto L27
        L9:
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L7
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate.LIZIZ     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L2f
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L2f
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L7
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L2f
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L2f
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> L2f
        L27:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L2f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2f
            goto L42
        L2f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pro.cus29"
            java.lang.String r2 = "con11"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L53
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L53
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L53
        L42:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L49
            r1 = 0
        L49:
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L51
            boolean r5 = r1.booleanValue()     // Catch: java.lang.Throwable -> L53
        L51:
            monitor-exit(r6)
            return r5
        L53:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate.LIZ(java.lang.String):boolean");
    }
}
