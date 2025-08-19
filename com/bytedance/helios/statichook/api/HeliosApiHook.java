package com.bytedance.helios.statichook.api;

import X.C1246850iRU;
import X.C1248400iTz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.config.ApiHookConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class HeliosApiHook {
    public final List<ActionInvoker> postInvokers = new ArrayList();

    public Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) {
        ActionInvoker[] actionInvokerArr;
        Result resultPreInvoke;
        C1246850iRU c1246850iRU = ApiHookConfig.LIZIZ.get(Integer.valueOf(i));
        if (c1246850iRU != null) {
            actionInvokerArr = c1246850iRU.LJIIIIZZ;
        } else {
            actionInvokerArr = ApiHookConfig.LIZLLL;
        }
        for (ActionInvoker actionInvoker : actionInvokerArr) {
            try {
                resultPreInvoke = actionInvoker.preInvoke(i, str, str2, obj, objArr, str3, extraInfo);
            } catch (Exception e) {
                e = e;
            }
            if (!resultPreInvoke.isIntercept()) {
                try {
                    this.postInvokers.add(actionInvoker);
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.hel2.statichook.api.HeliosApiHook", "preInvoke", "java/lang/Exception", ProfileManager.VERSION);
                    C1248400iTz.LIZ(e);
                }
            } else {
                return resultPreInvoke;
            }
        }
        return new Result(false, null);
    }

    public void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) {
        for (int size = this.postInvokers.size() - 1; size >= 0; size--) {
            try {
                this.postInvokers.get(size).postInvoke(i, str, str2, obj, objArr, obj2, extraInfo, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.statichook.api.HeliosApiHook", "postInvoke", "java/lang/Exception", ProfileManager.VERSION);
                C1248400iTz.LIZ(e);
            }
        }
    }
}
