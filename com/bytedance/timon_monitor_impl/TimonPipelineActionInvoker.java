package com.bytedance.timon_monitor_impl;

import X.C0ITF;
import X.C1245170iOm;
import X.C1245210iOq;
import X.C1245740iPh;
import X.C1245800iPn;
import X.C1246130iQK;
import X.C1246210iQS;
import X.C1246250iQW;
import X.C1246360iQh;
import X.C1246840iRT;
import X.C833110WfS;
import com.bytedance.helios.statichook.api.ActionInvoker;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon_monitor_impl.basicpipline.ApiBasicModePipeline;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class TimonPipelineActionInvoker implements ActionInvoker {
    public static final TimonPipelineActionInvoker INSTANCE = new TimonPipelineActionInvoker();

    private final TimonPipeline getCurrentPipeline() {
        C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
        Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
        if (c1245740iPhLIZ.LJFF()) {
            return C1245800iPn.LIZ;
        }
        return ApiBasicModePipeline.INSTANCE;
    }

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) throws JSONException {
        boolean zIsReflection;
        int i2;
        String str4 = null;
        if ((getCurrentPipeline() instanceof ApiBasicModePipeline) && extraInfo != null && extraInfo.isReflection()) {
            return new Result(false, null);
        }
        TimonEntity timonEntityLIZ = C1246210iQS.LIZ(null);
        if (extraInfo != null) {
            zIsReflection = extraInfo.isReflection();
            i2 = extraInfo.psm;
        } else {
            zIsReflection = false;
            i2 = 0;
        }
        timonEntityLIZ.LIZ(C1246130iQK.class, new C1246130iQK(i, str, str2, obj, objArr, str3, zIsReflection, i2));
        if (extraInfo != null) {
            if (extraInfo.proxyCallerToken != null) {
                String str5 = extraInfo.proxyCallerToken;
                Intrinsics.checkExpressionValueIsNotNull(str5, "extraInfo.proxyCallerToken");
                timonEntityLIZ.LIZ(C1246250iQW.class, new C1246250iQW(str5));
            } else if (extraInfo != null) {
            }
            if (Integer.valueOf(extraInfo.hashTokenValue) != null) {
                timonEntityLIZ.LIZ(C1245170iOm.class, new C1245170iOm(extraInfo.hashTokenValue));
            }
        }
        getCurrentPipeline().preInvoke(timonEntityLIZ);
        C0ITF c0itfLIZIZ = timonEntityLIZ.LIZIZ(C1245210iOq.class);
        if (!(c0itfLIZIZ instanceof C1245210iOq)) {
            c0itfLIZIZ = null;
        }
        C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
        Result result = new Result(false, null);
        if (c1245210iOq != null) {
            result = new Result(c1245210iOq.a, c1245210iOq.b);
        }
        boolean zLIZJ = timonEntityLIZ.LIZJ(C833110WfS.class);
        C1246840iRT.LJ.getClass();
        C1246360iQh c1246360iQhLIZ = C1246840iRT.LIZ(i);
        if (c1246360iQhLIZ != null) {
            str4 = c1246360iQhLIZ.LJIIIIZZ;
        }
        if ((true ^ Intrinsics.areEqual(str4, "around")) && (!result.isIntercept() || zLIZJ)) {
            getCurrentPipeline().postInvoke(timonEntityLIZ);
        }
        return result;
    }

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) throws JSONException {
        boolean zIsReflection;
        TimonEntity timonEntityLIZ = C1246210iQS.LIZ(null);
        int i2 = 0;
        if (extraInfo != null) {
            zIsReflection = extraInfo.isReflection();
        } else {
            zIsReflection = false;
        }
        if (extraInfo != null) {
            i2 = extraInfo.psm;
        }
        timonEntityLIZ.LIZ(C1246130iQK.class, new C1246130iQK(i, str, str2, obj, objArr, "", zIsReflection, i2));
        if (extraInfo != null) {
            if (extraInfo.proxyCallerToken != null) {
                String str3 = extraInfo.proxyCallerToken;
                Intrinsics.checkExpressionValueIsNotNull(str3, "extraInfo.proxyCallerToken");
                timonEntityLIZ.LIZ(C1246250iQW.class, new C1246250iQW(str3));
            } else if (extraInfo != null) {
            }
            if (Integer.valueOf(extraInfo.hashTokenValue) != null) {
                timonEntityLIZ.LIZ(C1245170iOm.class, new C1245170iOm(extraInfo.hashTokenValue));
            }
        }
        timonEntityLIZ.LIZ(C1245210iOq.class, new C1245210iOq(obj2, !z, z));
        getCurrentPipeline().postInvoke(timonEntityLIZ);
    }
}
