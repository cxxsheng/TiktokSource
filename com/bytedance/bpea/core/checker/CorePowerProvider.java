package com.bytedance.bpea.core.checker;

import X.InterfaceC1243900iMj;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.core.abnormal.AbnormalHandleAction;
import com.bytedance.bpea.core.event.EventLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class CorePowerProvider implements InterfaceC1243900iMj {
    public static final CorePowerProvider INSTANCE = new CorePowerProvider();

    @Override // X.InterfaceC1243900iMj
    public CertChecker checker() {
        return new CertChecker() { // from class: X.0iN7
            @Override // com.bytedance.bpea.basics.CertChecker
            public final String name() {
                return "MainCheck";
            }

            @Override // com.bytedance.bpea.basics.CertChecker
            public final CheckResult check(CertContext certContext) {
                C1244290iNM.LJIIL.getClass();
                C1244290iNM c1244290iNMLIZ = C1244300iNN.LIZ(certContext, "MainCheck");
                try {
                    try {
                        long jNanoTime = System.nanoTime();
                        CertChecker[] certCheckerArrLIZ = C1244240iNH.LIZ(certContext);
                        if (C1244220iNF.LIZ) {
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getCheckListCostTime:");
                            sb.append(jNanoTime2 / 1000.0f);
                            sb.append("us");
                            bPEALogUtil.d("MainCertChecker", StringBuilderCache.release(sb));
                        }
                        int i = 0;
                        CheckResult checkResult = new CheckResult(0, "");
                        if (certCheckerArrLIZ == null) {
                            if (C1244220iNF.LIZ) {
                                BPEALogUtil.INSTANCE.w("MainCertChecker", "checkerList is empty,skip.");
                            }
                        } else {
                            if (C1244220iNF.LIZ) {
                                BPEALogUtil bPEALogUtil2 = BPEALogUtil.INSTANCE;
                                StringBuilder sb2 = new StringBuilder("checkerList is ");
                                String string = Arrays.toString(certCheckerArrLIZ);
                                Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
                                sb2.append(string);
                                bPEALogUtil2.d("MainCertChecker", sb2.toString());
                            }
                            int length = certCheckerArrLIZ.length;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                CheckResult checkResultLIZ = LIZ(certContext, certCheckerArrLIZ[i]);
                                JSONObject jSONObjectLIZJ = C1244030iMw.LIZJ(checkResultLIZ);
                                if (jSONObjectLIZJ != null) {
                                    C1244030iMw.LIZ(checkResult, jSONObjectLIZJ);
                                }
                                if (checkResultLIZ.getIntercept()) {
                                    if (C1244220iNF.LIZ) {
                                        BPEALogUtil.INSTANCE.d("the check is intercepted");
                                    }
                                } else {
                                    i++;
                                }
                            }
                            if (C1244220iNF.LIZ) {
                                BPEALogUtil bPEALogUtil3 = BPEALogUtil.INSTANCE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("checkResult=");
                                sb3.append(checkResult);
                                bPEALogUtil3.d("MainCertChecker", StringBuilderCache.release(sb3));
                            }
                        }
                        return checkResult;
                    } finally {
                        c1244290iNMLIZ.LJ.LIZ();
                        C1244170iNA.LIZ(c1244290iNMLIZ);
                    }
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bp.co.che.MainCertChecker", "ch", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    if (C1244220iNF.LIZ) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    c1244290iNMLIZ.LJFF = EventLevel.ERROR;
                    c1244290iNMLIZ.LIZJ = e.getErrorCode();
                    c1244290iNMLIZ.LIZLLL = e.getErrorMsg();
                    c1244290iNMLIZ.LJI = e;
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bp.co.che.MainCertChecker", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                    if (C1244220iNF.LIZ) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    c1244290iNMLIZ.LJFF = EventLevel.WARN;
                    c1244290iNMLIZ.LIZJ = -1;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MainCheck inner error:");
                    sb4.append(th.getLocalizedMessage());
                    c1244290iNMLIZ.LIZLLL = StringBuilderCache.release(sb4);
                    c1244290iNMLIZ.LJI = th;
                    String localizedMessage = th.getLocalizedMessage();
                    if (localizedMessage == null) {
                        localizedMessage = "";
                    }
                    return new CheckResult(-1, localizedMessage);
                }
            }

            public static CheckResult LIZ(CertContext certContext, CertChecker certChecker) {
                AbnormalHandleAction abnormalHandleActionLIZIZ;
                C1244300iNN c1244300iNN = C1244290iNM.LJIIL;
                String strName = certChecker.name();
                c1244300iNN.getClass();
                C1244290iNM c1244290iNMLIZ = C1244300iNN.LIZ(certContext, strName);
                try {
                    try {
                        try {
                            CheckResult checkResultCheck = certChecker.check(certContext);
                            Object obj = checkResultCheck.getExtraMap$basics_release().get("extraInfo");
                            if (!TypeIntrinsics.isMutableMap(obj)) {
                                obj = null;
                            }
                            c1244290iNMLIZ.LJII = (Map) obj;
                            if (checkResultCheck.getCode() != 0) {
                                if (checkResultCheck.getNeedAbnormalHandler()) {
                                    abnormalHandleActionLIZIZ = C1244020iMv.LIZIZ(certContext, certChecker.name(), checkResultCheck.getCode());
                                    if (C1244220iNF.LIZ) {
                                        BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("checkerName: ");
                                        sb.append(certChecker.name());
                                        sb.append(" resultCode:");
                                        sb.append(checkResultCheck.getCode());
                                        sb.append(" >>>>>> handler action is :");
                                        sb.append(abnormalHandleActionLIZIZ);
                                        bPEALogUtil.d("MainCheck", StringBuilderCache.release(sb));
                                    }
                                } else {
                                    if (C1244220iNF.LIZ) {
                                        BPEALogUtil bPEALogUtil2 = BPEALogUtil.INSTANCE;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("checkerName: ");
                                        sb2.append(certChecker.name());
                                        sb2.append(" resultCode:");
                                        sb2.append(checkResultCheck.getCode());
                                        sb2.append(" >>>>>> needAbnormalHandler is false , warn by default");
                                        bPEALogUtil2.d("MainCheck", StringBuilderCache.release(sb2));
                                    }
                                    abnormalHandleActionLIZIZ = AbnormalHandleAction.WARNING;
                                }
                                if (abnormalHandleActionLIZIZ != null) {
                                    int i = C1244390iNW.LIZ[abnormalHandleActionLIZIZ.ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i == 3) {
                                                throw new BPEAException(checkResultCheck.getCode(), checkResultCheck.getMsg());
                                            }
                                            c1244290iNMLIZ.LJFF = EventLevel.WARN;
                                        } else {
                                            c1244290iNMLIZ.LJFF = EventLevel.WARN;
                                            c1244290iNMLIZ.LJI = new Throwable();
                                        }
                                    } else {
                                        c1244290iNMLIZ.LJFF = EventLevel.INFO;
                                        checkResultCheck.setCode(0);
                                        checkResultCheck.setMsg("");
                                    }
                                } else {
                                    c1244290iNMLIZ.LJFF = EventLevel.WARN;
                                }
                            }
                            c1244290iNMLIZ.LIZJ = checkResultCheck.getCode();
                            c1244290iNMLIZ.LIZLLL = checkResultCheck.getMsg();
                            c1244290iNMLIZ.LJ.LIZ();
                            C1244170iNA.LIZ(c1244290iNMLIZ);
                            return checkResultCheck;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bp.co.che.MainCertChecker", "executeCheck", "java/lang/Throwable", ProfileManager.VERSION);
                            c1244290iNMLIZ.LJFF = EventLevel.WARN;
                            c1244290iNMLIZ.LIZJ = -1;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(certChecker.name());
                            sb3.append(" inner error:");
                            sb3.append(th.getLocalizedMessage());
                            String strRelease = StringBuilderCache.release(sb3);
                            c1244290iNMLIZ.LIZLLL = strRelease;
                            c1244290iNMLIZ.LJI = th;
                            if (strRelease == null) {
                                strRelease = th.getLocalizedMessage();
                                Intrinsics.checkExpressionValueIsNotNull(strRelease, "t.localizedMessage");
                            }
                            CheckResult checkResult = new CheckResult(-1, strRelease);
                            c1244290iNMLIZ.LJ.LIZ();
                            C1244170iNA.LIZ(c1244290iNMLIZ);
                            return checkResult;
                        }
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bp.co.che.MainCertChecker", "executeCheck", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        c1244290iNMLIZ.LJFF = EventLevel.ERROR;
                        c1244290iNMLIZ.LIZJ = e.getErrorCode();
                        c1244290iNMLIZ.LIZLLL = e.getErrorMsg();
                        c1244290iNMLIZ.LJI = e;
                        throw e;
                    }
                } catch (Throwable th2) {
                    c1244290iNMLIZ.LJ.LIZ();
                    C1244170iNA.LIZ(c1244290iNMLIZ);
                    throw th2;
                }
            }
        };
    }
}
