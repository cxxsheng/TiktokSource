package com.ss.android.ugc.aweme.search.widget;

import X.C1118830f70;
import X.InterfaceC1112130ewC;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class SearchWidgetOperator {
    public static WeakReference<InterfaceC1112130ewC> LIZ;
    public static boolean LIZIZ;

    public static void LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || LIZIZ) {
            return;
        }
        LIZIZ = true;
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("search_business", "search_result_page", "none_guide", "", "0", StringBuilderCache.release(sb), null);
        AFLambdaS438S0000000_25 aFLambdaS438S0000000_25 = AFLambdaS438S0000000_25.get$arr$(18);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aFLambdaS438S0000000_25);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.ss.android.ugc.aweme.search.activity.SearchResultActivity r6) {
        /*
            r5 = 0
            r1 = 1
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel$Companion r0 = com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel.Companion     // Catch: java.lang.Exception -> L3f
            r0.getClass()     // Catch: java.lang.Exception -> L3f
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r2 = com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel.Companion.LIZIZ(r6)     // Catch: java.lang.Exception -> L3f
            boolean r0 = r2.Fl1()     // Catch: java.lang.Exception -> L3f
            if (r0 != r1) goto L53
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r2.vl1()     // Catch: java.lang.Exception -> L3f
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L3f
            java.lang.String r0 = "general"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L3f
            if (r0 != 0) goto L2b
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r2.vl1()     // Catch: java.lang.Exception -> L3f
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L3f
            if (r0 != 0) goto L53
        L2b:
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r2.ul1()     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L53
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L3f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L3f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L53
            r1 = 1
            goto L54
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.w.sea128"
            java.lang.String r2 = "shosdi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "search_widget"
            java.lang.String r1 = "search widget guide dialog error."
            r0 = 0
            X.C1181130gjU.LIZIZ(r2, r1, r0)
        L53:
            r1 = 0
        L54:
            boolean r0 = r6.z
            if (r1 == 0) goto L5c
            if (r0 == 0) goto L5c
            r5 = 1
        L5b:
            return r5
        L5c:
            java.lang.ref.WeakReference<X.0ewC> r0 = com.ss.android.ugc.aweme.search.widget.SearchWidgetOperator.LIZ
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r0.get()
            X.0ewC r0 = (X.InterfaceC1112130ewC) r0
            if (r0 == 0) goto L5b
            r0.onFail()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.SearchWidgetOperator.LIZJ(com.ss.android.ugc.aweme.search.activity.SearchResultActivity):boolean");
    }

    public static void LIZIZ(String str, List list) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SignalInfo signalInfo = ((DesktopSignal) it.next()).getSignalInfo();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("add_widget_type", "manual_via_card");
                jSONObject.put("add_widget_from_token_type", str);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.sea128", "gsig1so", "java/lang/Exception", ProfileManager.VERSION);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            signalInfo.setSignalSource(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        C1118830f70.LIZJ("new", list, "set");
    }
}
