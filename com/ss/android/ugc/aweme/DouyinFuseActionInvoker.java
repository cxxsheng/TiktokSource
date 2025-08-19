package com.ss.android.ugc.aweme;

import X.AbstractC1246040iQB;
import X.C833800WgZ;
import X.C833810Wga;
import X.C833820Wgb;
import X.C833830Wgc;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon_monitor_impl.fuse.RunningProcessFuseSystem;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DouyinFuseActionInvoker extends AbstractC1246040iQB {
    public final String TAG = "DouyinFuseActionInvoker";

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.List] */
    @Override // X.AbstractC1246040iQB
    public List<TimonSystem> pipelines() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = CollectionsKt__CollectionsKt.listOf((Object[]) new TimonSystem[]{GetPackageWrapperSystem.LIZ, new RunningProcessFuseSystem(), C833810Wga.LIZ, AppListWrapperSystem.LIZ, C833800WgZ.LIZ, C833820Wgb.LIZ, new TimonSystem() { // from class: X.0Wfm
                public final boolean LIZ = true;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "MacAddress";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity entity) {
                    int iLIZ;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    if (!this.LIZ) {
                        return true;
                    }
                    C0ITF c0itfLIZLLL = entity.LIZLLL(C1246130iQK.class);
                    if (c0itfLIZLLL != null) {
                        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                        C0ITF c0itfLIZIZ = entity.LIZIZ(C833280Wfj.class);
                        if (!(c0itfLIZIZ instanceof C833280Wfj)) {
                            c0itfLIZIZ = null;
                        }
                        C833280Wfj c833280Wfj = (C833280Wfj) c0itfLIZIZ;
                        if (c833280Wfj != null) {
                            iLIZ = c833280Wfj.a;
                        } else {
                            iLIZ = c1246130iQK.LIZ();
                        }
                        if (iLIZ == 101700) {
                            entity.LIZ(C1245210iOq.class, new C1245210iOq("", true, true));
                            return false;
                        }
                        if (iLIZ == 101701) {
                            entity.LIZ(C1245210iOq.class, new C1245210iOq(null, true, true));
                            return false;
                        }
                        if (iLIZ != 100015) {
                            return true;
                        }
                        entity.LIZ(C1245210iOq.class, new C1245210iOq("", true, true));
                        return false;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }
            }, new TimonSystem() { // from class: X.0Wfk
                public final String[] LIZ = {"com.asus.msa.SupplementaryDID.SupplementaryDIDService", "com.coolpad.deviceidsupport.DeviceIdService", "com.heytap.openid.IdentifyService", "com.mdid.msa.service.MsaIdService", "com.samsung.android.deviceidservice.DeviceIdService"};
                public final String[] LIZIZ = {"com.uodis.opendevice.OPENIDS_SERVICE", "com.hihonor.id.HnOaIdService"};
                public final String[] LIZJ = {"com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider", "cn.nubia.identity"};

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "OAIDFuseSystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity entity) {
                    int iLIZ;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                        return true;
                    }
                    C0ITF c0itfLIZLLL = entity.LIZLLL(C1246130iQK.class);
                    if (c0itfLIZLLL != null) {
                        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                        C0ITF c0itfLIZIZ = entity.LIZIZ(C833280Wfj.class);
                        String className = null;
                        if (!(c0itfLIZIZ instanceof C833280Wfj)) {
                            c0itfLIZIZ = null;
                        }
                        C833280Wfj c833280Wfj = (C833280Wfj) c0itfLIZIZ;
                        if (c833280Wfj != null) {
                            iLIZ = c833280Wfj.a;
                        } else {
                            iLIZ = c1246130iQK.LIZ();
                        }
                        Object[] objArr = c1246130iQK.f;
                        if (ArraysKt___ArraysKt.contains(new int[]{101603, 9000001, 9000002}, iLIZ)) {
                            LIZ(entity, null);
                            return true;
                        }
                        if (ArraysKt___ArraysKt.contains(new int[]{240004, 240008, 240016}, iLIZ)) {
                            if (objArr != null && objArr.length != 0) {
                                Object obj = objArr[0];
                                if ((obj instanceof Uri) && ArraysKt___ArraysKt.contains(this.LIZJ, ((Uri) obj).getAuthority())) {
                                    LIZ(entity, null);
                                    return true;
                                }
                            }
                        } else if (iLIZ == 101401) {
                            if (objArr != null && objArr.length != 0) {
                                Object obj2 = objArr[0];
                                if (obj2 instanceof Intent) {
                                    Intent intent = (Intent) obj2;
                                    ComponentName component = intent.getComponent();
                                    if (component != null) {
                                        className = component.getClassName();
                                    }
                                    String action = intent.getAction();
                                    if (ArraysKt___ArraysKt.contains(this.LIZ, className) || ArraysKt___ArraysKt.contains(this.LIZIZ, action)) {
                                        LIZ(entity, Boolean.FALSE);
                                        return true;
                                    }
                                }
                            }
                        } else if (iLIZ == 102027 && objArr != null && objArr.length > 1 && Intrinsics.areEqual("pps_oaid", objArr[1])) {
                            LIZ(entity, "");
                        }
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }

                public static void LIZ(TimonEntity timonEntity, Object obj) {
                    C1245210iOq c1245210iOq = new C1245210iOq(obj, true, true);
                    timonEntity.getClass();
                    timonEntity.LIZ(C1245210iOq.class, c1245210iOq);
                    timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("OAIDFuseSystem"));
                    ALog.e("OAIDFuseSystem", timonEntity.toString());
                }
            }, C833830Wgc.LIZ});
        }
        return (List) callScope.getCallResult().value;
    }
}
