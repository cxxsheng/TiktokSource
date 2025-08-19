package com.bytedance.timon_monitor_impl;

import X.C1243540iM9;
import X.C1244540iNl;
import X.C1244850iOG;
import X.C1245210iOq;
import X.C1246090iQG;
import X.C1246130iQK;
import X.C1246210iQS;
import X.C471380ITt;
import X.C721202kx;
import android.os.Handler;
import android.os.Message;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.statichook.api.ActionInvoker;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon_monitor_impl.TimonArchType;
import com.bytedance.timon_monitor_impl.basicpipline.ApiBasicModePipeline;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMReportCache;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class TimonActionInvoker extends C1246090iQG {
    public final Lazy cacheSystem$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(344));

    private final C1244850iOG getCacheSystem() {
        return (C1244850iOG) this.cacheSystem$delegate.getValue();
    }

    private final ActionInvoker getPipelineActionInvoker() {
        if (C1244540iNl.LIZ) {
            return new ActionInvoker() { // from class: X.0iQC
                @Override // com.bytedance.helios.statichook.api.ActionInvoker
                public final Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) throws JSONException {
                    TimonSystem timonSystem;
                    TimonEntity timonEntityLIZ;
                    boolean zIsReflection;
                    int i2;
                    C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
                    Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
                    if (c1245740iPhLIZ.LJFF()) {
                        timonSystem = C1245800iPn.LIZ;
                    } else {
                        timonSystem = ApiBasicModePipeline.INSTANCE;
                    }
                    String str4 = null;
                    if ((timonSystem instanceof ApiBasicModePipeline) && extraInfo != null && extraInfo.isReflection()) {
                        return new Result(false, null);
                    }
                    if (C1244540iNl.LIZIZ) {
                        timonEntityLIZ = C1246210iQS.LIZ(new TimonArchType());
                    } else {
                        timonEntityLIZ = C1246210iQS.LIZ(null);
                    }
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
                        } else if (extraInfo != null) {
                        }
                        extraInfo.obj = timonEntityLIZ;
                    }
                    timonSystem.preInvoke(timonEntityLIZ);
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
                        timonSystem.postInvoke(timonEntityLIZ);
                    }
                    return result;
                }

                @Override // com.bytedance.helios.statichook.api.ActionInvoker
                public final void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) throws JSONException {
                    Object obj3;
                    TimonSystem timonSystem;
                    boolean zIsReflection;
                    if (extraInfo != null) {
                        obj3 = extraInfo.obj;
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof TimonEntity)) {
                        obj3 = null;
                    }
                    TimonEntity timonEntityLIZ = (TimonEntity) obj3;
                    if (timonEntityLIZ == null) {
                        timonEntityLIZ = C1246210iQS.LIZ(null);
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
                    }
                    timonEntityLIZ.LIZ(C1245210iOq.class, new C1245210iOq(obj2, !z, z));
                    C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
                    Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
                    if (c1245740iPhLIZ.LJFF()) {
                        timonSystem = C1245800iPn.LIZ;
                    } else {
                        timonSystem = ApiBasicModePipeline.INSTANCE;
                    }
                    timonSystem.postInvoke(timonEntityLIZ);
                }
            };
        }
        return TimonPipelineActionInvoker.INSTANCE;
    }

    private final void reportApiCall(int i, Result result, C1243540iM9 c1243540iM9, boolean z) {
        Lazy lazy = TMReportCache.LIZ;
        if (!TMReportCache.LIZJ || z) {
            return;
        }
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        boolean zLJFF = heliosEnvImpl.LJFF();
        boolean z2 = C721202kx.LJII;
        boolean zLIZJ = TMThreadUtils.LIZJ();
        boolean zIsIntercept = result.isIntercept();
        c1243540iM9.getClass();
        Message.obtain((Handler) TMReportCache.LIZ.getValue(), 1, new C471380ITt(i, z2, zLJFF, zLIZJ, zIsIntercept, Long.valueOf(System.currentTimeMillis() - c1243540iM9.LIZJ), TMEnv.LIZIZ)).sendToTarget();
    }

    private final void directInvokeCacheSystem(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo) {
        int i2;
        TimonEntity timonEntityLIZ = C1246210iQS.LIZ(null);
        if (extraInfo != null) {
            i2 = extraInfo.psm;
        } else {
            i2 = 0;
        }
        timonEntityLIZ.LIZ(C1246130iQK.class, new C1246130iQK(i, str, str2, obj, objArr, null, false, i2));
        timonEntityLIZ.LIZ(C1245210iOq.class, new C1245210iOq(obj2, false, true));
        getCacheSystem().postInvoke(timonEntityLIZ);
    }

    @Override // X.C1246090iQG, com.bytedance.helios.statichook.api.ActionInvoker
    public Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) {
        Result resultPreInvoke;
        boolean zLIZ = TMEnv.LIZ();
        C1243540iM9 c1243540iM9 = new C1243540iM9(null, 7);
        if (TMEnv.LJIILJJIL) {
            resultPreInvoke = getPipelineActionInvoker().preInvoke(i, str, str2, obj, objArr, str3, extraInfo);
            Intrinsics.checkExpressionValueIsNotNull(resultPreInvoke, "pipelineActionInvoker.pr…  extraInfo\n            )");
        } else {
            resultPreInvoke = super.preInvoke(i, str, str2, obj, objArr, str3, extraInfo);
            Intrinsics.checkExpressionValueIsNotNull(resultPreInvoke, "super.preInvoke(\n       …  extraInfo\n            )");
        }
        if (extraInfo == null || !extraInfo.isReflection()) {
            reportApiCall(i, resultPreInvoke, c1243540iM9, zLIZ);
        }
        return resultPreInvoke;
    }

    @Override // X.C1246090iQG, com.bytedance.helios.statichook.api.ActionInvoker
    public void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) {
        boolean z2 = TMEnv.LIZ;
        if (TMEnv.LJIILJJIL) {
            getPipelineActionInvoker().postInvoke(i, str, str2, obj, objArr, obj2, extraInfo, z);
        } else {
            directInvokeCacheSystem(i, str, str2, obj, objArr, obj2, extraInfo);
            super.postInvoke(i, str, str2, obj, objArr, obj2, extraInfo, z);
        }
    }
}
