package com.ss.ugc.effectplatform.util;

import X.C1385280m2l;
import X.C2315641Fdn;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.InterfaceC2314741FcL;
import X.InterfaceC965670b7y;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class EffectUtilsKt {
    public static final void LIZJ(EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
    }

    public static final native boolean nativeCheckEffectChildrenFile(String str);

    public static final native String nativeCheckEffectChildrenFilePath(String str);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    public static final boolean LIZIZ(String effectUnzipPath) {
        String strNativeCheckEffectChildrenFilePath;
        Intrinsics.checkNotNullParameter(effectUnzipPath, "effectUnzipPath");
        C2315641Fdn.LIZ.LIZ();
        EpABConfig.INSTANCE.getClass();
        String strNativeCheckEffectChildrenFile = "c.s.u.eff1.uti.EffectUtilsKt";
        if (EpABConfig.LIZLLL) {
            try {
                strNativeCheckEffectChildrenFilePath = nativeCheckEffectChildrenFilePath(effectUnzipPath);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.EffectUtilsKt", "checkZipChildrenFile", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("EffectUtils", "UnsatisfiedLinkError", e);
                InterfaceC2314741FcL interfaceC2314741FcL = C2315641Fdn.LJ;
                if (interfaceC2314741FcL != null) {
                    interfaceC2314741FcL.LIZ();
                }
                strNativeCheckEffectChildrenFilePath = "false";
            }
            return Intrinsics.areEqual(strNativeCheckEffectChildrenFilePath, "true");
        }
        try {
            strNativeCheckEffectChildrenFile = nativeCheckEffectChildrenFile(effectUnzipPath);
            return strNativeCheckEffectChildrenFile;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, strNativeCheckEffectChildrenFile, "checkZipChildrenFile", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("EffectUtils", "UnsatisfiedLinkError", e2);
            InterfaceC2314741FcL interfaceC2314741FcL2 = C2315641Fdn.LJ;
            if (interfaceC2314741FcL2 != null) {
                interfaceC2314741FcL2.LIZ();
                return false;
            }
            return false;
        }
    }

    public static final void LIZLLL(String unzipPath, String logInfo) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(unzipPath, "unzipPath");
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZ = C1385280m2l.LIZ(unzipPath);
        FileManager.LIZ.getClass();
        String strStringPlus = Intrinsics.stringPlus(strLIZ, FileManager.LIZLLL);
        String strStringPlus2 = Intrinsics.stringPlus(C1385280m2l.LIZ(unzipPath), FileManager.LJ);
        try {
            List listLJFF = FileManager.LJFF(unzipPath);
            Integer numValueOf = null;
            if (listLJFF == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                Iterator it = listLJFF.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.removePrefix((String) it.next(), (CharSequence) unzipPath));
                }
                FileManager.LJIJJ(FileManager.LIZ, strStringPlus, CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            }
            FileManager.LJIJJ(FileManager.LIZ, strStringPlus2, ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = new StringBuilder();
            sb.append("write effect: ");
            sb.append(logInfo);
            sb.append(" children count: ");
            if (arrayList != null) {
                numValueOf = Integer.valueOf(arrayList.size());
            }
            sb.append(numValueOf);
            sb.append(" time cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" ms");
            String string = sb.toString();
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("writeEffect", string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.EffectUtilsKt", "writeEffectChildrenFile", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("write effect: ");
            sb2.append(logInfo);
            sb2.append(" children tag file failed!");
            String strRelease = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZIZ("writeEffect", strRelease, e);
            FileManager.LIZ.getClass();
            FileManager.LJIILJJIL(strStringPlus);
        }
    }

    public static final boolean LIZ(Effect effect, EffectConfig effectConfig) {
        C2317631Fh0<InterfaceC965670b7y> c2317631Fh0;
        InterfaceC965670b7y interfaceC965670b7y;
        int iIntValue;
        Intrinsics.checkNotNullParameter(effect, "effect");
        C2315641Fdn.LIZ.LIZ();
        String unzipPath = effect.getUnzipPath();
        EpABConfig.INSTANCE.getClass();
        boolean z = EpABConfig.LIZLLL;
        String lostPath = ProfileManager.VERSION;
        boolean zNativeCheckEffectChildrenFile = false;
        if (z) {
            try {
                lostPath = nativeCheckEffectChildrenFilePath(unzipPath);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.EffectUtilsKt", "checkEffectChildrenFile", "java/lang/UnsatisfiedLinkError", lostPath);
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("EffectUtils", "UnsatisfiedLinkError", e);
                InterfaceC2314741FcL interfaceC2314741FcL = C2315641Fdn.LJ;
                if (interfaceC2314741FcL != null) {
                    interfaceC2314741FcL.LIZ();
                }
                lostPath = "false";
            }
            if (Intrinsics.areEqual(lostPath, "true")) {
                return true;
            }
            if (effectConfig == null || (c2317631Fh0 = effectConfig.LJJ) == null || (interfaceC965670b7y = c2317631Fh0.LIZ) == null) {
                return false;
            }
            Intrinsics.checkNotNullParameter(lostPath, "lostPath");
            String unzipPath2 = effect.getUnzipPath();
            FileManager.LIZ.getClass();
            String strRemovePrefix = StringsKt__StringsKt.removePrefix(lostPath, (CharSequence) Intrinsics.stringPlus(unzipPath2, FileManager.LJFF));
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[LostPath][Panel:");
            sb.append(effect.getPanel());
            sb.append("][ID:");
            sb.append(effect.getEffect_id());
            sb.append("][Name:");
            sb.append(effect.getName());
            sb.append("][Type:");
            sb.append(effect.getFile_url().getUrl_type());
            sb.append("][Path:");
            sb.append(strRemovePrefix);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("JKL", strRelease, null);
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("panel", effect.getPanel());
            pairArr[1] = TuplesKt.to("effect_id", effect.getEffect_id());
            pairArr[2] = TuplesKt.to("effect_name", effect.getName());
            Integer url_type = effect.getFile_url().getUrl_type();
            if (url_type == null) {
                iIntValue = 0;
            } else {
                iIntValue = url_type.intValue();
            }
            pairArr[3] = TuplesKt.to("effect_type", Integer.valueOf(iIntValue));
            pairArr[4] = TuplesKt.to("lost_file", strRemovePrefix);
            interfaceC965670b7y.monitorStatusRate("ep_effect_lost_path_info", 1, MapsKt__MapsKt.mutableMapOf(pairArr));
            return false;
        }
        try {
            zNativeCheckEffectChildrenFile = nativeCheckEffectChildrenFile(unzipPath);
            return zNativeCheckEffectChildrenFile;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.eff1.uti.EffectUtilsKt", "checkEffectChildrenFile", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("EffectUtils", "UnsatisfiedLinkError", e2);
            InterfaceC2314741FcL interfaceC2314741FcL2 = C2315641Fdn.LJ;
            if (interfaceC2314741FcL2 != null) {
                interfaceC2314741FcL2.LIZ();
                return zNativeCheckEffectChildrenFile;
            }
            return zNativeCheckEffectChildrenFile;
        }
    }
}
