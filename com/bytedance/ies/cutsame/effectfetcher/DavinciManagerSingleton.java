package com.bytedance.ies.cutsame.effectfetcher;

import X.InterfaceC2316321Fet;
import android.content.Context;
import android.os.Build;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloader;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloaderParams;
import com.ss.android.vesdk.VESDK;
import com.ss.ugc.android.davinciresource.DavinciResource;
import com.ss.ugc.android.davinciresource.RequirementsPeeker;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceFinder;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceGlobalSettings;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DavinciManagerSingleton {
    public static final DavinciManagerSingleton LIZ = new DavinciManagerSingleton();
    public static NLEModelDownloader LIZIZ;
    public static NLEModelDownloaderParams LIZJ;
    public static final RequirementsPeeker LIZLLL;
    public static final Lazy LJ;

    static {
        RequirementsPeeker requirementsPeeker = new RequirementsPeeker();
        LIZLLL = requirementsPeeker;
        AlgorithmResourceGlobalSettings.setRequirementsPeeker(requirementsPeeker);
        AlgorithmResourceManager.Companion companion = AlgorithmResourceManager.Companion;
        if (companion.isInitialized()) {
            AlgorithmResourceManager companion2 = companion.getInstance();
            InterfaceC2316321Fet interfaceC2316321Fet = new InterfaceC2316321Fet() { // from class: X.0fCo
                @Override // X.InterfaceC2316321Fet
                public final String LIZ(String nameStr) {
                    Intrinsics.checkNotNullParameter(nameStr, "nameStr");
                    String strResourceFinder = AlgorithmResourceFinder.resourceFinder(null, "", nameStr);
                    Intrinsics.checkNotNullExpressionValue(strResourceFinder, "resourceFinder(null, \"\", nameStr)");
                    return strResourceFinder;
                }
            };
            companion2.getClass();
            synchronized (companion2) {
                companion2.LJI = interfaceC2316321Fet;
            }
        }
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(87));
    }

    public final synchronized NLEModelDownloader LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NLEModelDownloader nLEModelDownloader = LIZIZ;
        if (nLEModelDownloader != null) {
            Intrinsics.checkNotNull(nLEModelDownloader);
            return nLEModelDownloader;
        }
        DavinciResource davinciResource = DavinciResource.INSTANCE;
        if (davinciResource.getHttpClient() == null) {
            davinciResource.setHttpClient((DavNetWorker) LJ.getValue());
        }
        NLEModelDownloader nLEModelDownloader2 = new NLEModelDownloader(LIZ(context));
        LIZIZ = nLEModelDownloader2;
        Intrinsics.checkNotNull(nLEModelDownloader2);
        return nLEModelDownloader2;
    }

    public final synchronized NLEModelDownloaderParams LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NLEModelDownloaderParams nLEModelDownloaderParams = LIZJ;
        if (nLEModelDownloaderParams != null) {
            Intrinsics.checkNotNull(nLEModelDownloaderParams);
            return nLEModelDownloaderParams;
        }
        NLEModelDownloaderParams nLEModelDownloaderParams2 = new NLEModelDownloaderParams("1775", "9.7.0", VESDK.getEffectSDKVer(), "0", Build.MODEL, TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.EFFECT_MANAGER), "", TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.EFFECT_MANAGER_MODEL), "", TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.ARTIST_CACHE), TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.IMUSE_CACHE), "");
        LIZJ = nLEModelDownloaderParams2;
        Intrinsics.checkNotNull(nLEModelDownloaderParams2);
        return nLEModelDownloaderParams2;
    }
}
