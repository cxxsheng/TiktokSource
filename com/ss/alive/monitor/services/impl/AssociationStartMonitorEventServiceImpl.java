package com.ss.alive.monitor.services.impl;

import X.C0HZA;
import X.C448270HbC;
import X.InterfaceC448390HbO;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AssociationStartMonitorEventServiceImpl extends BaseJson implements InterfaceC448390HbO, IMethodObserver {
    public boolean mEnableReport;
    public boolean mIsActive;
    public ProcessEnum mProcessEnum;
    public final String TAG = "AssociationStartMonitor";
    public final String ALOG_TAG = "ALOG_ASSOCIATION_START_MONITOR";
    public final String ASSOCIATION_START_METHOD_NAME = "onAssociationStartEvent";

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public String getMethodName() {
        return "onAssociationStartEvent";
    }

    @Override // X.InterfaceC448390HbO
    public void onUserActive() {
        this.mIsActive = true;
    }

    @Override // X.InterfaceC448390HbO
    public void enableReport(boolean z) {
        this.mEnableReport = z;
    }

    @Override // X.InterfaceC448390HbO
    public void onAssociationStartEvent(C448270HbC c448270HbC) throws JSONException {
        monitorEvent("association_start_event", c448270HbC.LJJ(), null, null);
    }

    public AssociationStartMonitorEventServiceImpl(Context context) {
        ProcessEnum processEnumLJII = ToolUtils.LJII(context);
        this.mProcessEnum = processEnumLJII;
        if (processEnumLJII == ProcessEnum.MAIN) {
            CrossProcessHelper.getInstance().registerMethodObserver(this);
            this.mIsActive = ToolUtils.LJIJJLI(context);
        }
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public String onMethodCall(ProcessEnum processEnum, List list) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        try {
            if (this.mProcessEnum == ProcessEnum.MAIN && list.size() == 4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recv  rom the chain-start record of ");
                sb.append(processEnum);
                C0HZA.LJ("AssociationStartMonitor", StringBuilderCache.release(sb));
                String str = (String) list.get(1);
                String str2 = (String) list.get(2);
                String str3 = (String) list.get(3);
                String str4 = (String) list.get(0);
                if (TextUtils.isEmpty(str)) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject(str);
                }
                if (TextUtils.isEmpty(str2)) {
                    jSONObject2 = null;
                } else {
                    jSONObject2 = new JSONObject(str2);
                }
                if (TextUtils.isEmpty(str3)) {
                    jSONObject3 = null;
                } else {
                    jSONObject3 = new JSONObject(str3);
                }
                monitorEventInternal(str4, jSONObject, jSONObject2, jSONObject3);
                return null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ser.im.AssociationStartMonitorEventServiceImpl", "onMethodCall", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMethodCall error : origin processName is ");
            sb2.append(processEnum);
            C0HZA.LJ("AssociationStartMonitor", StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }

    @Override // X.InterfaceC448390HbO
    public void onHookResult(String str, boolean z, String str2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "hook_name", str);
        add(jSONObject, "result", z);
        add(jSONObject, "msg", str2);
        add(jSONObject, "process", this.mProcessEnum.processSuffix);
        add(jSONObject, "client_time", ToolUtils.LJFF());
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "duration", j);
        monitorEvent("push_hook_result", jSONObject, jSONObject2, null);
    }

    private void monitorEventInternal(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        long j;
        if (this.mProcessEnum != ProcessEnum.MAIN) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        add(jSONObject, "sdk_version", "1.0");
        if (this.mIsActive) {
            j = 1;
        } else {
            j = 0;
        }
        add(jSONObject, "is_active", j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[monitorEventInternal] serviceName is ");
        sb.append(str);
        C0HZA.LIZIZ("AssociationStartMonitor", StringBuilderCache.release(sb));
        PushServiceManager.get().getPushExternalService().monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        if (!this.mEnableReport) {
            return;
        }
        ProcessEnum processEnum = this.mProcessEnum;
        ProcessEnum processEnum2 = ProcessEnum.MAIN;
        if (processEnum == processEnum2) {
            monitorEventInternal(str, jSONObject, jSONObject2, jSONObject3);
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
        CrossProcessHelper.getInstance().callMethod(processEnum2, "onAssociationStartEvent", arrayList, true);
    }
}
