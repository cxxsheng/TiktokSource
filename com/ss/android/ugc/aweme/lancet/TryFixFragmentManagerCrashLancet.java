package com.ss.android.ugc.aweme.lancet;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class TryFixFragmentManagerCrashLancet {
    public static final List<Class> WHITE_LIST = new ArrayList<Class>() { // from class: com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.1
        {
            try {
                add(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.commercialize.views.form.AdFormMaskFragment"));
                add(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.commercialize.views.cards.AdHalfWebPageFragment"));
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.TryFixFragmentManagerCrashLancet$1", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void moveToExpectedState() throws java.lang.Exception {
        /*
            r12 = this;
            java.lang.String r0 = "mFragment"
            java.lang.Object r2 = me.ele.lancet.base.This.getField(r0)
            com.bytedance.ies.abmock.ABManager r5 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L3d
            java.lang.String r4 = "douyin_refined_boost_ab"
            r3 = 31744(0x7c00, float:4.4483E-41)
            r1 = 0
            r0 = 1
            int r0 = r5.getIntValue(r0, r4, r3, r1)     // Catch: java.lang.Exception -> L3d
            r0 = r0 & 4
            if (r0 == 0) goto L39
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L3d
            r4 = 1
            java.lang.String r5 = "douyin_framework_perflock_control_ab"
            r6 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.1ECV> r7 = X.C1ECV.class
            r8 = 0
            java.lang.Object r1 = r3.getValueSafely(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L3d
            X.1ECV r1 = (X.C1ECV) r1     // Catch: java.lang.Exception -> L3d
            if (r1 == 0) goto L39
            boolean r0 = r1.LIZ     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L39
            int r3 = r1.LIZIZ     // Catch: java.lang.Exception -> L3d
            java.lang.String r1 = r1.LIZJ     // Catch: java.lang.Exception -> L3d
            r0 = 50
            com.bytedance.sysoptimizer.perflock.PerfLockBooster.boostByFrameworkPerfLock(r8, r3, r1, r0)     // Catch: java.lang.Exception -> L3d
        L39:
            me.ele.lancet.base.Origin.callVoid()     // Catch: java.lang.Exception -> L3d
            return
        L3d:
            r5 = move-exception
            java.lang.String r9 = "c.s.a.u.aw.la.try"
            java.lang.String r8 = "movtexp15sta1"
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r9, r8, r7, r6)
            java.lang.String r10 = ""
            if (r2 == 0) goto L4e
            goto L50
        L4e:
            r11 = r10
            goto L58
        L50:
            java.lang.Class r0 = r2.getClass()     // Catch: java.lang.Exception -> La1
            java.lang.String r11 = r0.getName()     // Catch: java.lang.Exception -> La1
        L58:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> La1
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto L9f
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> La1
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Exception -> La1
        L68:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r3 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = "fragmentname"
            r3.addValuePair(r0, r11)     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = "currentActivity"
            r3.addValuePair(r0, r1)     // Catch: java.lang.Exception -> La1
            java.lang.String r1 = "errorMsg"
            java.lang.String r0 = android.util.Log.getStackTraceString(r5)     // Catch: java.lang.Exception -> La1
            r3.addValuePair(r1, r0)     // Catch: java.lang.Exception -> La1
            org.json.JSONObject r0 = r3.build()     // Catch: java.lang.Exception -> La1
            java.lang.String r4 = "fragment_crash_log"
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r3 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> La1
            java.lang.String r1 = "errorDesc"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> La1
            r3.addValuePair(r1, r0)     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = "fragment_name"
            r3.addValuePair(r0, r11)     // Catch: java.lang.Exception -> La1
            org.json.JSONObject r0 = r3.build()     // Catch: java.lang.Exception -> La1
            X.C1271630j5S.monitorCommonLog(r4, r10, r0)     // Catch: java.lang.Exception -> La1
            goto La5
        L9f:
            r1 = r10
            goto L68
        La1:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r9, r8, r7, r6)
        La5:
            java.util.List<java.lang.Class> r0 = com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.WHITE_LIST
            java.util.Iterator r1 = r0.iterator()
        Lab:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r0 = r1.next()
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isInstance(r2)
            if (r0 == 0) goto Lab
            return
        Lbe:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.moveToExpectedState():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void moveToState(androidx.fragment.app.Fragment r12, int r13) throws java.lang.Exception {
        /*
            r11 = this;
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L37
            java.lang.String r3 = "douyin_refined_boost_ab"
            r2 = 31744(0x7c00, float:4.4483E-41)
            r1 = 0
            r0 = 1
            int r0 = r4.getIntValue(r0, r3, r2, r1)     // Catch: java.lang.Exception -> L37
            r0 = r0 & 4
            if (r0 == 0) goto L33
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L37
            r1 = 1
            java.lang.String r2 = "douyin_framework_perflock_control_ab"
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.1ECV> r4 = X.C1ECV.class
            r5 = 0
            java.lang.Object r1 = r0.getValueSafely(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L37
            X.1ECV r1 = (X.C1ECV) r1     // Catch: java.lang.Exception -> L37
            if (r1 == 0) goto L33
            boolean r0 = r1.LIZ     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L33
            int r2 = r1.LIZIZ     // Catch: java.lang.Exception -> L37
            java.lang.String r1 = r1.LIZJ     // Catch: java.lang.Exception -> L37
            r0 = 50
            com.bytedance.sysoptimizer.perflock.PerfLockBooster.boostByFrameworkPerfLock(r5, r2, r1, r0)     // Catch: java.lang.Exception -> L37
        L33:
            me.ele.lancet.base.Origin.callVoid()     // Catch: java.lang.Exception -> L37
            return
        L37:
            r4 = move-exception
            java.lang.String r8 = "c.s.a.u.aw.la.try"
            java.lang.String r7 = "movtsta1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r8, r7, r6, r5)
            java.lang.String r9 = ""
            if (r12 == 0) goto L48
            goto L4a
        L48:
            r10 = r9
            goto L52
        L4a:
            java.lang.Class r0 = r12.getClass()     // Catch: java.lang.Exception -> La4
            java.lang.String r10 = r0.getName()     // Catch: java.lang.Exception -> La4
        L52:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> La4
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> La4
            if (r0 == 0) goto La2
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> La4
            java.lang.String r3 = r0.getName()     // Catch: java.lang.Exception -> La4
        L62:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = "fragmentname"
            r2.addValuePair(r0, r10)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "newState"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Exception -> La4
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = "currentActivity"
            r2.addValuePair(r0, r3)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "errorMsg"
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Exception -> La4
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> La4
            org.json.JSONObject r0 = r2.build()     // Catch: java.lang.Exception -> La4
            java.lang.String r3 = "fragment_crash_log"
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "errorDesc"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> La4
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = "fragment_name"
            r2.addValuePair(r0, r10)     // Catch: java.lang.Exception -> La4
            org.json.JSONObject r0 = r2.build()     // Catch: java.lang.Exception -> La4
            X.C1271630j5S.monitorCommonLog(r3, r9, r0)     // Catch: java.lang.Exception -> La4
            goto La8
        La2:
            r3 = r9
            goto L62
        La4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r7, r6, r5)
        La8:
            java.util.List<java.lang.Class> r0 = com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.WHITE_LIST
            java.util.Iterator r1 = r0.iterator()
        Lae:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r1.next()
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isInstance(r12)
            if (r0 == 0) goto Lae
            return
        Lc1:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.TryFixFragmentManagerCrashLancet.moveToState(androidx.fragment.app.Fragment, int):void");
    }
}
