package com.bytedance.push.monitor;

import X.C0HIE;
import X.C447790HaQ;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitor;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MultiProcessMonitor implements IMultiProcessMonitor, IMethodObserver {
    public final String METHOD_NAME_MULTI_PROCESS_MONITOR = "multi_process_monitor";

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public String getMethodName() {
        return "multi_process_monitor";
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitor
    public void init(Context context) {
        if (ToolUtils.LJJIFFI(context)) {
            CrossProcessHelper.getInstance().registerMethodObserver(this);
        }
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public String onMethodCall(ProcessEnum processEnum, List list) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        try {
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            String str4 = (String) list.get(3);
            if (TextUtils.isEmpty(str2)) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject(str2);
            }
            if (TextUtils.isEmpty(str3)) {
                jSONObject2 = null;
            } else {
                jSONObject2 = new JSONObject(str3);
            }
            if (TextUtils.isEmpty(str4)) {
                jSONObject3 = null;
            } else {
                jSONObject3 = new JSONObject(str4);
            }
            monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.MultiProcessMonitor", "onMethodCall", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitor
    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        if (ToolUtils.LJJIFFI(C447790HaQ.LJJJJIZL.LIZ)) {
            C0HIE.LIZJ(str, jSONObject, jSONObject2, jSONObject3);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = "";
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (jSONObject2 == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        if (jSONObject3 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
        CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "multi_process_monitor", arrayList, true);
    }
}
