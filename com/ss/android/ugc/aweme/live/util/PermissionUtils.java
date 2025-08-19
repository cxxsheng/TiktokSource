package com.ss.android.ugc.aweme.live.util;

import X.C1I28;
import X.C505530JlM;
import X.InterfaceC2273541Ds5;
import X.InterfaceC952820anF;
import android.app.Activity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS648S0200000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PermissionUtils {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Activity activity, final InterfaceC952820anF interfaceC952820anF, Cert cert, String... permissions) {
        ALambdaS648S0200000_49 aLambdaS648S0200000_49;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (activity == null || cert == null) {
            return;
        }
        if (EzPermission.isAllGranted(activity, (String[]) Arrays.copyOf(permissions, permissions.length))) {
            aLambdaS648S0200000_49 = new ALambdaS648S0200000_49(interfaceC952820anF, permissions, 0);
        } else {
            aLambdaS648S0200000_49 = new ALambdaS648S0200000_49(interfaceC952820anF, permissions, 1);
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, cert);
        ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(permissions, permissions.length));
        ezPermissionRequestBuilderWith.onEachRequest(new InterfaceC2273541Ds5() { // from class: X.1Drt
            @Override // X.InterfaceC2273541Ds5
            public final void LIZ(List<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC952820anF interfaceC952820anF2 = interfaceC952820anF;
                if (interfaceC952820anF2 != null) {
                    ALogger.i("PermissionFragment", "requestPermissions use ezpermission; beforeRequest called");
                    ((C2273411Drs) interfaceC952820anF2).LIZ.LIZ();
                }
            }
        });
        ezPermissionRequestBuilderWith.onExplainAfter(new C1I28() { // from class: X.12i4
            @Override // X.C1I28
            public final void LIZ(List deniedList, SafeContinuation continuation) {
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                if (interfaceC952820anF != null) {
                    deniedList.toArray(new String[0]);
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                    return;
                }
                Boolean bool2 = Boolean.TRUE;
                Result.m1866constructorimpl(bool2);
                continuation.resumeWith(bool2);
            }
        });
        ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.1Drr
            @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
            public final void onPermanentDenied(List<String> deniedList, final Continuation<? super Boolean> continuation) {
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                InterfaceC952820anF interfaceC952820anF2 = interfaceC952820anF;
                if (interfaceC952820anF2 != null) {
                    deniedList.toArray(new String[0]);
                    final C2273411Drs c2273411Drs = (C2273411Drs) interfaceC952820anF2;
                    boolean z = !C197309121o.LJFF(c2273411Drs.LIZIZ, c2273411Drs.LIZJ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestPermissions use ezpermission; goToAppSetting called, go=");
                    sb.append(z);
                    ALogger.i("PermissionFragment", StringBuilderCache.release(sb));
                    if (z) {
                        c2273411Drs.LIZ.LIZJ = C197309121o.LIZ(c2273411Drs.LIZIZ, c2273411Drs.LIZJ);
                        c2273411Drs.LIZLLL.LIZ(c2273411Drs.LIZIZ, new InterfaceC1304604wr() { // from class: X.1Drq
                            public boolean LIZ;

                            @Override // X.InterfaceC1304604wr
                            public final void cancel() {
                                if (!this.LIZ) {
                                    this.LIZ = true;
                                    Continuation continuation2 = continuation;
                                    Boolean bool = Boolean.FALSE;
                                    Intrinsics.checkNotNullParameter(continuation2, "<this>");
                                    Result.m1866constructorimpl(bool);
                                    continuation2.resumeWith(bool);
                                }
                            }

                            @Override // X.InterfaceC1304604wr
                            public final void execute() {
                                String strLIZ;
                                if (!this.LIZ) {
                                    ALogger.i("PermissionFragment", "requestPermissions use ezpermission; beforeGoToAppSetting called");
                                    c2273411Drs.LIZ.LIZIZ();
                                    this.LIZ = true;
                                    String[] strArr = c2273411Drs.LIZJ;
                                    if (new SSettingKey<Boolean>() { // from class: X.0Olj
                                        {
                                            Boolean bool = Boolean.TRUE;
                                        }
                                    }.getValue().booleanValue()) {
                                        if (strArr.length == 1) {
                                            strLIZ = FragmentC2273351Drm.LIZ(strArr[0]);
                                        } else {
                                            if (strArr.length == 2) {
                                                boolean z2 = false;
                                                boolean z3 = false;
                                                for (String str : strArr) {
                                                    if ("android.permission.CAMERA".equals(str)) {
                                                        z2 = true;
                                                    } else if ("android.permission.RECORD_AUDIO".equals(str)) {
                                                        z3 = true;
                                                    }
                                                }
                                                if (z2 && z3) {
                                                    strLIZ = FragmentC2273351Drm.LIZ("audio_camera");
                                                }
                                            }
                                            ALogger.e("PermissionFragment", "当前申请的权限信息无法找到对应的鉴权 id，出错");
                                        }
                                        if (strLIZ != null) {
                                            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce(strLIZ, null, null);
                                        } else {
                                            ALogger.e("PermissionFragment", "当前申请的权限信息无法找到对应的鉴权 id，出错");
                                        }
                                    }
                                    Continuation continuation2 = continuation;
                                    Boolean bool = Boolean.TRUE;
                                    Intrinsics.checkNotNullParameter(continuation2, "<this>");
                                    Result.m1866constructorimpl(bool);
                                    continuation2.resumeWith(bool);
                                }
                            }
                        }, c2273411Drs.LIZ.LIZIZ);
                        return;
                    }
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                }
            }
        });
        ezPermissionRequestBuilderWith.request(new C505530JlM(aLambdaS648S0200000_49));
    }
}
