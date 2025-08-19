package com.bytedance.timon.clipboard.suite.ab;

import X.C1243720iMR;
import X.C1243770iMW;
import X.C1244690iO0;
import X.C1244720iO3;
import X.C1244760iO7;
import X.C1245150iOk;
import X.C822790W9i;
import X.C833590WgE;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ITMClipboardSuiteInitService;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.bytedance.timon.clipboard.suite.report.ReportHelper;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TMClipboardSuiteAbWrapper {
    public static Function0<Boolean> LIZ;
    public static Function0<Boolean> LIZIZ;
    public static boolean LIZJ;
    public static final TMClipboardSuiteAbWrapper LIZLLL = new TMClipboardSuiteAbWrapper();

    public static boolean LIZIZ() {
        Boolean boolInvoke;
        ITMClipboardSuiteInitService iTMClipboardSuiteInitServiceLIZIZ;
        if (!LIZJ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITMClipboardSuiteInitService.class, false);
            if (serviceFromMap != null) {
                iTMClipboardSuiteInitServiceLIZIZ = (ITMClipboardSuiteInitService) serviceFromMap;
            } else {
                iTMClipboardSuiteInitServiceLIZIZ = TMClipboardSuiteConfigImpl.LIZIZ();
            }
            LIZJ = iTMClipboardSuiteInitServiceLIZIZ.LIZ();
        }
        Function0<Boolean> function0 = LIZIZ;
        if (function0 == null || (boolInvoke = function0.invoke()) == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }

    @JvmStatic
    public static final ClipData getPrimaryClip(ClipboardManager clipboardManager, Cert cert) {
        return LIZJ(clipboardManager, cert, null);
    }

    @JvmStatic
    public static final ClipDescription LIZLLL(ClipboardManager clipboardManager, TokenCert tokenCert) {
        Boolean boolInvoke;
        ITMClipboardSuiteInitService iTMClipboardSuiteInitServiceLIZIZ;
        LIZLLL.getClass();
        if (!LIZJ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITMClipboardSuiteInitService.class, false);
            if (serviceFromMap != null) {
                iTMClipboardSuiteInitServiceLIZIZ = (ITMClipboardSuiteInitService) serviceFromMap;
            } else {
                iTMClipboardSuiteInitServiceLIZIZ = TMClipboardSuiteConfigImpl.LIZIZ();
            }
            LIZJ = iTMClipboardSuiteInitServiceLIZIZ.LIZ();
        }
        Function0<Boolean> function0 = LIZ;
        if (function0 != null && (boolInvoke = function0.invoke()) != null && boolInvoke.booleanValue()) {
            TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
            timonClipboardSuite.getClass();
            if (TimonClipboardSuite.LJ()) {
                return timonClipboardSuite.LJI(tokenCert);
            }
        }
        return ClipboardEntry.Companion.getPrimaryClipDescription(clipboardManager, tokenCert);
    }

    @JvmStatic
    public static final void setPrimaryClip(ClipboardManager clipboardManager, Cert cert, ClipData clipData) {
        LJ(clipboardManager, cert, clipData, null);
    }

    @JvmStatic
    public static final void setText(ClipboardManager clipboardManager, Cert cert, CharSequence charSequence) {
        if (charSequence != null) {
            LIZLLL.getClass();
            if (LIZIZ()) {
                TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
                timonClipboardSuite.getClass();
                if (TimonClipboardSuite.LJ()) {
                    ClipData clipDataNewPlainText = ClipData.newPlainText(null, charSequence);
                    Intrinsics.checkExpressionValueIsNotNull(clipDataNewPlainText, "ClipData.newPlainText(null, text)");
                    timonClipboardSuite.LJIJ(cert, clipDataNewPlainText, null, 101808, "clipboard_setText");
                    return;
                }
            }
            if (clipboardManager == null) {
                return;
            }
            ClipboardEntry.Companion.setText(clipboardManager, charSequence, cert);
        }
    }

    @JvmStatic
    public static final ClipData LIZJ(ClipboardManager clipboardManager, Cert cert, Function1<? super String, Unit> function1) {
        Boolean boolInvoke;
        ITMClipboardSuiteInitService iTMClipboardSuiteInitServiceLIZIZ;
        LIZLLL.getClass();
        if (!LIZJ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITMClipboardSuiteInitService.class, false);
            if (serviceFromMap != null) {
                iTMClipboardSuiteInitServiceLIZIZ = (ITMClipboardSuiteInitService) serviceFromMap;
            } else {
                iTMClipboardSuiteInitServiceLIZIZ = TMClipboardSuiteConfigImpl.LIZIZ();
            }
            LIZJ = iTMClipboardSuiteInitServiceLIZIZ.LIZ();
        }
        Function0<Boolean> function0 = LIZ;
        if (function0 != null && (boolInvoke = function0.invoke()) != null && boolInvoke.booleanValue()) {
            TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
            timonClipboardSuite.getClass();
            if (TimonClipboardSuite.LJ()) {
                return timonClipboardSuite.LJFF(cert, function1);
            }
        }
        if (clipboardManager != null) {
            return ClipboardEntry.Companion.getPrimaryClip(clipboardManager, cert);
        }
        return null;
    }

    @JvmStatic
    public static final void LIZ(ClipboardManager clipboardManager, Cert cert, Function1<? super String, Unit> function1) {
        LIZLLL.getClass();
        if (LIZIZ()) {
            TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
            timonClipboardSuite.getClass();
            if (TimonClipboardSuite.LJ()) {
                if (cert == null) {
                    cert = C1245150iOk.LIZ();
                }
                String str = C822790W9i.LIZ.get(101800);
                if (str == null) {
                    str = "";
                }
                C1244690iO0 c1244690iO0 = new C1244690iO0(str, cert, 101800, 14911);
                TimonClipboardSuite.LIZJ(null);
                timonClipboardSuite.LJIIJ();
                C1244760iO7 c1244760iO7LIZ = C1244720iO3.LIZ(cert);
                if (c1244760iO7LIZ.LIZ) {
                    c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ.LIZLLL);
                    c1244690iO0.LIZIZ.LJIIJ();
                    ReportHelper.LIZIZ(c1244690iO0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error: ");
                    sb.append(c1244760iO7LIZ);
                    TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb), function1);
                    return;
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    C1244760iO7 c1244760iO7LIZ2 = C833590WgE.LIZ(101800, "clipboard_clear", cert);
                    if (!c1244760iO7LIZ2.LIZ) {
                        C1244760iO7 c1244760iO7LIZ3 = C1243770iMW.LIZ(101800, cert);
                        if (c1244760iO7LIZ3.LIZ) {
                            c1244690iO0.LJIILLIIL = c1244760iO7LIZ3;
                            c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ3.LIZLLL);
                            ReportHelper.LIZIZ(c1244690iO0);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Error: ");
                            sb2.append(c1244760iO7LIZ3);
                            TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb2), function1);
                            return;
                        }
                        ClipboardManager clipboardManager2 = TimonClipboardSuite.LIZIZ;
                        if (clipboardManager2 != null) {
                            try {
                                clipboardManager2.clearPrimaryClip();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.TimonClipboardSuite", "safeClearPrimaryClip", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        TimonClipboardSuite.LJFF = null;
                        ReportHelper.LIZIZ(c1244690iO0);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cert=");
                        sb3.append(cert.certToken());
                        sb3.append(" clear success");
                        TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb3), function1);
                        return;
                    }
                    c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ2.LIZLLL);
                    ReportHelper.LIZIZ(c1244690iO0);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cert=");
                    sb4.append(cert.certToken());
                    sb4.append(" is not valid, because of ");
                    sb4.append(c1244760iO7LIZ2.LIZIZ);
                    TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb4), function1);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("cert=");
                    sb5.append(cert);
                    sb5.append(" is not valid, because of ");
                    sb5.append(c1244760iO7LIZ2.LIZIZ);
                    C1243720iMR.LIZJ("ClipboardSuite", StringBuilderCache.release(sb5));
                    return;
                }
                C1244690iO0 c1244690iO02 = new C1244690iO0("setPrimaryClip", cert, 101807, 14911);
                C1244760iO7 c1244760iO7LIZ4 = C833590WgE.LIZ(101807, "clipboard_setClip", cert);
                if (!c1244760iO7LIZ4.LIZ) {
                    C1244760iO7 c1244760iO7LIZ5 = C1243770iMW.LIZ(101807, cert);
                    if (c1244760iO7LIZ5.LIZ) {
                        c1244690iO0.LJIILLIIL = c1244760iO7LIZ5;
                        c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ5.LIZLLL);
                        ReportHelper.LIZIZ(c1244690iO0);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Error: ");
                        sb6.append(c1244760iO7LIZ5);
                        TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb6), function1);
                        return;
                    }
                    ClipboardManager clipboardManager3 = TimonClipboardSuite.LIZIZ;
                    if (clipboardManager3 != null) {
                        ClipData clipDataNewPlainText = ClipData.newPlainText("", "");
                        Intrinsics.checkExpressionValueIsNotNull(clipDataNewPlainText, "ClipData.newPlainText(\"\", \"\")");
                        try {
                            clipboardManager3.setPrimaryClip(clipDataNewPlainText);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.tim.cli7.suite.TimonClipboardSuite", "safeSetPrimaryClip", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    TimonClipboardSuite.LJFF = null;
                    ReportHelper.LIZIZ(c1244690iO02);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("cert=");
                    sb7.append(cert.certToken());
                    sb7.append(" clear success, by setPrimaryCLip");
                    TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb7), function1);
                    return;
                }
                c1244690iO02.LIZIZ.LJIIIIZZ(c1244760iO7LIZ4.LIZLLL);
                ReportHelper.LIZIZ(c1244690iO02);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("cert=");
                sb8.append(cert.certToken());
                sb8.append(" is not valid, because of ");
                sb8.append(c1244760iO7LIZ4.LIZIZ);
                TimonClipboardSuite.LJIIJJI(StringBuilderCache.release(sb8), function1);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("cert=");
                sb9.append(cert);
                sb9.append(" is not valid, because of ");
                sb9.append(c1244760iO7LIZ4.LIZIZ);
                C1243720iMR.LIZJ("ClipboardSuite", StringBuilderCache.release(sb9));
                return;
            }
        }
        if (clipboardManager == null) {
            return;
        }
        ClipboardEntry.Companion.clearPrimaryClip(clipboardManager, cert);
    }

    @JvmStatic
    public static final void LJ(ClipboardManager clipboardManager, Cert cert, ClipData clipData, Function1<? super String, Unit> function1) {
        if (clipData != null) {
            LIZLLL.getClass();
            if (LIZIZ()) {
                TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
                timonClipboardSuite.getClass();
                if (TimonClipboardSuite.LJ()) {
                    timonClipboardSuite.LJIJ(cert, clipData, function1, 101807, "clipboard_setClip");
                    return;
                }
            }
            if (clipboardManager == null) {
                return;
            }
            ClipboardEntry.Companion.setPrimaryClip(clipboardManager, clipData, cert);
        }
    }
}
