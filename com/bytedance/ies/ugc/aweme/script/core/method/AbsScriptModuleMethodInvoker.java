package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868760ycZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* loaded from: classes21.dex */
public abstract class AbsScriptModuleMethodInvoker implements IScriptMethodInvoker {
    public abstract Object invoke(List<?> list);

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
    public /* synthetic */ void onDestroy() {
        IScriptMethodInvoker.CC.$default$onDestroy(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
    public final Object invokeWithArgs(Object obj, List<?> list) {
        try {
            return invoke(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.scr8.co.met.abs58", "inv1warg", "java/lang/Throwable", ProfileManager.VERSION);
            C1868760ycZ.LIZ(th);
            return null;
        }
    }
}
