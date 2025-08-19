package com.ss.ugc.effectplatform.algorithm;

import X.C1766120vx1;
import X.C2314631FcA;
import X.C2314881FcZ;
import X.C2314921Fcd;
import X.C2315271FdC;
import X.C2315641Fdn;
import X.C2318031Fhe;
import X.C762600Tp1;
import X.InterfaceC1766130vx2;
import X.InterfaceC2314741FcL;
import X.InterfaceC2316071FeU;
import X.InterfaceC2316321Fet;
import X.InterfaceC965670b7y;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.CommonResourceFinder;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class AlgorithmModelResourceFinder extends C2314881FcZ {
    public static InterfaceC1766130vx2 commonResFinderInject;
    public final C2314921Fcd algorithmModelCache;
    public final C2315271FdC buildInAssetsManager;
    public final EffectConfig effectConfig;
    public final InterfaceC2316071FeU eventListener;
    public static final C1766120vx1 Companion = new Object() { // from class: X.0vx1
    };
    public static final ConcurrentHashMap<String, Boolean> modelsNotFoundRecord = new ConcurrentHashMap<>();

    private final native long nativeCommonResourceFinder(long j);

    private final native long nativeCreateResourceFinder(long j);

    @JvmStatic
    public static final String findCommonResourceDir() {
        String commonResourceDir;
        Companion.getClass();
        if (commonResFinderInject == null || (commonResourceDir = CommonResourceFinder.getCommonResourceDir()) == null) {
            return "";
        }
        return commonResourceDir;
    }

    public final long getCommonResourceFinder() {
        C2315641Fdn.LIZ.LIZ();
        try {
            return nativeCommonResourceFinder(0L);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.AlgorithmModelResourceFinder", "getCommonResourceFinder", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("ResourceFinder", "UnsatisfiedLinkError common finder: ", e);
            InterfaceC2314741FcL interfaceC2314741FcL = C2315641Fdn.LJ;
            if (interfaceC2314741FcL != null) {
                interfaceC2314741FcL.LIZ();
            }
            return 0L;
        }
    }

    public final long getNativeResourceFinder() {
        C2315641Fdn.LIZ.LIZ();
        try {
            return nativeCreateResourceFinder(0L);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.AlgorithmModelResourceFinder", "getNativeResourceFinder", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("ResourceFinder", "UnsatisfiedLinkError native resource finder: ", e);
            InterfaceC2314741FcL interfaceC2314741FcL = C2315641Fdn.LJ;
            if (interfaceC2314741FcL != null) {
                interfaceC2314741FcL.LIZ();
            }
            return 0L;
        }
    }

    @Override // X.C2314881FcZ
    public void onModelFound(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        mobModelFound(modelName);
    }

    @JvmStatic
    public static final void commonResourceNotFound(String nameStr) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        String strStringPlus = Intrinsics.stringPlus("CommonResourceNotFound : nameStr=", nameStr);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZIZ("ResourceFinder", strStringPlus, null);
    }

    @JvmStatic
    public static final String findCommonResourceUri(String resourceId) {
        String strCommonResourceFinder;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        if (commonResFinderInject == null || (strCommonResourceFinder = CommonResourceFinder.commonResourceFinder(resourceId)) == null) {
            return "";
        }
        return strCommonResourceFinder;
    }

    private final void mobModelFound(String str) {
        EffectConfig effectConfig = this.effectConfig;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJIIJ(interfaceC965670b7y, true, effectConfig, str, "");
        }
    }

    @JvmStatic
    public static final void modelNotFound(String nameStr) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[模型][查找][失败][Name: ");
        sb.append(nameStr);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZIZ("ResourceFinder", strRelease, null);
        AlgorithmResourceManager.Companion.getInstance().getResourceFinder().onModelNotFound(nameStr, "asset://not_found");
    }

    @Override // X.C2314881FcZ
    public boolean isExactBuiltInResource(String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2315271FdC c2315271FdC = this.buildInAssetsManager;
        c2315271FdC.getClass();
        Boolean bool = c2315271FdC.LJ.get(nameStr);
        if (bool == null) {
            if (c2315271FdC.LIZLLL(nameStr, new ALambdaS174S1100000_50(c2315271FdC, nameStr, 28))) {
                return true;
            }
            boolean zLIZIZ = c2315271FdC.LIZIZ(Intrinsics.stringPlus("model/", nameStr));
            c2315271FdC.LJ.put(nameStr, Boolean.valueOf(zLIZIZ));
            return zLIZIZ;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2314881FcZ
    public String getBuiltInResourceUrl(String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2315271FdC c2315271FdC = this.buildInAssetsManager;
        c2315271FdC.getClass();
        String str = c2315271FdC.LJFF.get(nameStr);
        if (str == null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            c2315271FdC.LIZLLL(nameStr, new ALambdaS130S1200000_50(c2315271FdC, (C2315271FdC) nameStr, (String) objectRef, (Ref.ObjectRef<String>) 7));
            if (!StringsKt__StringsKt.isBlank((CharSequence) objectRef.element)) {
                return (String) objectRef.element;
            }
            String strStringPlus = Intrinsics.stringPlus("asset://model/", nameStr);
            c2315271FdC.LJFF.put(nameStr, strStringPlus);
            return strStringPlus;
        }
        return str;
    }

    private final void mobModelNotFound(String str, String str2) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = modelsNotFoundRecord;
        if (concurrentHashMap.contains(str)) {
            return;
        }
        concurrentHashMap.put(str, Boolean.TRUE);
        EffectConfig effectConfig = this.effectConfig;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJIIJ(interfaceC965670b7y, false, effectConfig, str, str2);
        }
    }

    @Override // X.C2314881FcZ
    public void onModelNotFound(String modelName, String errorMessage) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        super.onModelNotFound(modelName, errorMessage);
        mobModelNotFound(modelName, errorMessage);
    }

    @JvmStatic
    public static final String findResourceUri(String str, String nameStr) {
        InterfaceC2316321Fet interfaceC2316321Fet;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        AlgorithmResourceManager.Companion companion = AlgorithmResourceManager.Companion;
        if (!companion.isInitialized()) {
            return "asset://not_initialized";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strRealFindResourceUri = companion.getInstance().getResourceFinder().realFindResourceUri(0, str, nameStr);
        if (C762600Tp1.LIZ && Intrinsics.areEqual(strRealFindResourceUri, "asset://not_found") && (interfaceC2316321Fet = companion.getInstance().LJI) != null) {
            strRealFindResourceUri = interfaceC2316321Fet.LIZ(nameStr);
        }
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[模型][查找][Name: ");
        sb.append(nameStr);
        sb.append("][Result: ");
        sb.append(strRealFindResourceUri);
        sb.append("][耗时: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" ms]");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
        return strRealFindResourceUri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlgorithmModelResourceFinder(C2314921Fcd algorithmModelCache, C2315271FdC buildInAssetsManager, InterfaceC2316071FeU interfaceC2316071FeU, EffectConfig effectConfig) {
        super(algorithmModelCache, buildInAssetsManager, interfaceC2316071FeU);
        Intrinsics.checkNotNullParameter(algorithmModelCache, "algorithmModelCache");
        Intrinsics.checkNotNullParameter(buildInAssetsManager, "buildInAssetsManager");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.algorithmModelCache = algorithmModelCache;
        this.buildInAssetsManager = buildInAssetsManager;
        this.eventListener = interfaceC2316071FeU;
        this.effectConfig = effectConfig;
    }
}
