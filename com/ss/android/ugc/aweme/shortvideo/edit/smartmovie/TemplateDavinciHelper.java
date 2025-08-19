package com.ss.android.ugc.aweme.shortvideo.edit.smartmovie;

import X.C762600Tp1;
import com.bytedance.ies.cutsame.cut_android.TemplateSDK;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloaderParams;
import com.ss.ugc.android.davinciresource.DavinciResource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TemplateDavinciHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(448));

    @JvmStatic
    public static final void LIZ() {
        TemplateSDK.LIZ.LIZ();
        DavinciManagerSingleton davinciManagerSingleton = DavinciManagerSingleton.LIZ;
        DavinciResource davinciResource = DavinciResource.INSTANCE;
        if (davinciResource.getHttpClient() == null) {
            davinciResource.setHttpClient(SmartMovieTTnetImpl.LIZIZ.getValue());
        }
        C762600Tp1.LIZ = true;
        NLEModelDownloaderParams nleModelDownloaderParams = (NLEModelDownloaderParams) LIZ.getValue();
        Intrinsics.checkNotNullParameter(nleModelDownloaderParams, "nleModelDownloaderParams");
        DavinciManagerSingleton.LIZJ = nleModelDownloaderParams;
    }
}
