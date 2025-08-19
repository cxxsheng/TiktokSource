package com.bytedance.ies.nleeditor;

import X.C0SRH;
import X.C1757360vit;
import X.C1766440vxX;
import X.C1766490vxc;
import X.C1766500vxd;
import X.C1766510vxe;
import X.C1766530vxg;
import X.C715230Ruo;
import com.bytedance.ies.nle.editor_jni.INLEMonitor;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELogger;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMonitor;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NLE {
    public static NLELoggerListener LIZIZ;
    public static boolean LJ;
    public static INLEMonitor LJFF;
    public static final NLE LIZ = new NLE();
    public static LogLevel LIZJ = LogLevel.LEVEL_INFO;
    public static C0SRH LIZLLL = C1766530vxg.LIZ;

    public static void LJ(NLELoggerListener nLELoggerListener) {
        if (LJ && nLELoggerListener != null) {
            NLELogger.LIZ().LIZIZ(nLELoggerListener);
        }
        LIZIZ = nLELoggerListener;
    }

    public static void LJFF(C715230Ruo c715230Ruo) {
        if (LJ && c715230Ruo != null) {
            NLEMonitor.LIZ().LIZIZ(c715230Ruo);
        }
        LJFF = c715230Ruo;
    }

    public static void LIZLLL(LogLevel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ = value;
        if (LJ) {
            NLELogger.LIZ().LIZJ(value);
        }
    }

    public static void LIZJ(List libs) {
        Intrinsics.checkNotNullParameter(libs, "libs");
        C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
        if (MultiMediaEnv.LJFF == MultiMediaEnvContext.HostBuildType.INTERNAL && C1766490vxc.LIZIZ().LIZIZ) {
            boolean z = C1766510vxe.LIZ;
            Object[] array = libs.toArray(new String[0]);
            if (array != null) {
                C1766500vxd.LIZ((String[]) array);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    public final synchronized void LIZIZ(boolean z) {
        List<String> listListOf;
        if (!z) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"NLEEditorJni", "NLEMediaJni"});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"NLEEditorJni", "NLEMediaJni", "NLETemplateModelJni", "NLEResourcesDAVJni"});
        }
        C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
        if (MultiMediaEnv.LJFF == MultiMediaEnvContext.HostBuildType.INTERNAL && C1766490vxc.LIZIZ().LIZ) {
            LIZ(LIZLLL, listListOf);
        } else {
            LIZLLL.LIZ(listListOf);
        }
        LIZJ(listListOf);
        if (!LJ) {
            NLELoggerListener nLELoggerListener = LIZIZ;
            if (nLELoggerListener != null) {
                NLELogger.LIZ().LIZIZ(nLELoggerListener);
            }
            NLELogger.LIZ().LIZJ(LIZJ);
            INLEMonitor iNLEMonitor = LJFF;
            if (iNLEMonitor != null) {
                NLEMonitor.LIZ().LIZIZ(iNLEMonitor);
            }
        }
        LJ = true;
    }

    public static boolean LIZ(final C0SRH loader, List libs) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(libs, "libs");
        return new C0SRH() { // from class: com.bytedance.ies.nleeditor.NLE$loadLibraryWrapper$newLoader$1
            @Override // X.C0SRH
            public final boolean LIZ(List<String> list) {
                C1766440vxX c1766440vxX = C1757360vit.LIZ;
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                return c1766440vxX.LIZIZ(list, new NLE$loadLibraryWrapper$newLoader$1$onLoadNativeLibs$1(loader));
            }
        }.LIZ(libs);
    }
}
