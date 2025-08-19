package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868760ycZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* loaded from: classes21.dex */
public abstract class AbsPropertyMethodInvoker implements IScriptMethodInvoker {
    public abstract Object invoke(Object obj);

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
    public final /* synthetic */ void onDestroy() {
        IScriptMethodInvoker.CC.$default$onDestroy(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker
    public final Object invokeWithArgs(Object obj, List<?> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    if (list.size() <= 1) {
                        return invoke(list.remove(0));
                    }
                    throw new IllegalArgumentException("property method call args size must be 1,but get " + list.size());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.scr8.co.met.abs39", "inv1warg", "java/lang/Throwable", ProfileManager.VERSION);
                C1868760ycZ.LIZ(th);
                return null;
            }
        }
        return invoke(obj);
    }
}
