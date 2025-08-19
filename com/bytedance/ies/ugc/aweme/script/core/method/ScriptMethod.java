package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1511700pKf;
import X.C1868210ybg;
import X.C1868610ycK;
import X.C1868730ycW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.method.Type;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ScriptMethod implements IScriptMethod {
    public C1868210ybg hostInfo;
    public String name;
    public C1868730ycW options;
    public IScriptMethodInvoker scriptMethodInvoker;

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public String name() {
        return this.name;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public boolean isGlobal() {
        C1868730ycW c1868730ycW = this.options;
        if (c1868730ycW != null && c1868730ycW.LIZ == ScriptMethodType.Global) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public boolean isProperty() {
        C1868730ycW c1868730ycW = this.options;
        if (c1868730ycW != null && c1868730ycW.LIZ == ScriptMethodType.Property) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public boolean isPrototype() {
        C1868730ycW c1868730ycW = this.options;
        if (c1868730ycW != null && c1868730ycW.LIZ == ScriptMethodType.ProtoType) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public void onDestroy() {
        this.scriptMethodInvoker.onDestroy();
        this.hostInfo = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public void injectHostInfo(C1868210ybg c1868210ybg) {
        this.hostInfo = c1868210ybg;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethod
    public Object invoke(Object obj) {
        return targetInvoke(this, obj);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public boolean isMatchMethodOptions(C1868730ycW c1868730ycW) {
        if (c1868730ycW == null) {
            if (this.options == null) {
                return true;
            }
            return false;
        }
        return c1868730ycW.equals(this.options);
    }

    public static ScriptMethod createMethod(String str, IScriptMethodInvoker iScriptMethodInvoker) {
        return new ScriptMethod(str, iScriptMethodInvoker, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List] */
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod
    public Object targetInvoke(Object obj, Object obj2) throws JSONException {
        IModulesCollectorService iModulesCollectorServiceLIZ;
        long jCurrentTimeMillis;
        C1868610ycK c1868610ycK;
        C1868210ybg c1868210ybg = this.hostInfo;
        Object objInvokeWithArgs = null;
        ArrayList arrayList = null;
        if (c1868210ybg != null && (c1868610ycK = c1868210ybg.LJI) != null) {
            iModulesCollectorServiceLIZ = c1868610ycK.LIZ();
        } else {
            iModulesCollectorServiceLIZ = null;
        }
        if (iModulesCollectorServiceLIZ != null) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (this.scriptMethodInvoker != null) {
            if (obj2 instanceof List) {
                arrayList = (List) obj2;
            } else if (obj2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(obj2);
                arrayList = arrayList2;
            }
            objInvokeWithArgs = this.scriptMethodInvoker.invokeWithArgs(obj, arrayList);
        }
        if (iModulesCollectorServiceLIZ != null) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("target", obj);
                jSONObject.put("args", obj2);
                iModulesCollectorServiceLIZ.LIZIZ(new C1511700pKf(Type.Call, this.name, jCurrentTimeMillis, String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), objInvokeWithArgs.toString()));
                return objInvokeWithArgs;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.ScriptMethod", "targetInvoke", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return objInvokeWithArgs;
    }

    public ScriptMethod(String str, IScriptMethodInvoker iScriptMethodInvoker, C1868730ycW c1868730ycW) {
        this.name = str;
        this.scriptMethodInvoker = iScriptMethodInvoker;
        this.options = c1868730ycW;
    }
}
