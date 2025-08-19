package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868760ycZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* loaded from: classes21.dex */
public abstract class AbsProtoTypeMethodInvoker implements IScriptMethodInvoker {
    public abstract Object invoke(Object obj, List<?> list);

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
    public final /* synthetic */ void onDestroy() {
        IScriptMethodInvoker.CC.$default$onDestroy(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
    public final Object invokeWithArgs(Object obj, List<?> list) {
        try {
            if (obj instanceof IMethod) {
                if (list != null && list.size() > 0) {
                    return invoke(list.remove(0), list);
                }
                throw new RuntimeException("args size cannot <= 0");
            }
            return invoke(obj, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.scr8.co.met.abs44", "inv1warg", "java/lang/Throwable", ProfileManager.VERSION);
            C1868760ycZ.LIZ(th);
            return null;
        }
    }
}
