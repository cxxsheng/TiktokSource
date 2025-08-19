package com.ss.android.ugc.aweme.serviceimpl;

import com.ss.android.ugc.aweme.services.audio.IAudioModeAVEnvOpt;
import com.ss.android.ugc.aweme.services.audio.IAudioModelService;
import com.ss.android.ugc.aweme.services.audio.IAudioParams;
import com.ss.android.ugc.aweme.services.audio.IAudioService;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AudioModelServiceFactory implements IAudioModelService, IAudioServiceFactory<IAudioModeAVEnvOpt> {
    public static final Lazy<AudioModelServiceFactory> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(438));
    public IAudioModeAVEnvOpt LIZ;

    @Override // com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory
    public final IAudioService getAudioService(IAudioParams iAudioParams) {
        this.LIZ = (IAudioModeAVEnvOpt) iAudioParams;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.services.audio.IAudioModelService
    public final void fetchResourcesByRequirementsAndModelNames(String requirement, final String modelName, final IDownloadModelCallback callback) {
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IAudioModeAVEnvOpt iAudioModeAVEnvOpt = this.LIZ;
        if (iAudioModeAVEnvOpt != null) {
            iAudioModeAVEnvOpt.initDownloadableModel();
        }
        DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{requirement}, MapsKt__MapsKt.mutableMapOf(new Pair(requirement, CollectionsKt__CollectionsKt.mutableListOf(modelName))), new IFetchResourceListener() { // from class: X.0fCn
            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onFailure(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                callback.onFailure();
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0035 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x000d, B:7:0x001c, B:9:0x0022, B:12:0x003d, B:10:0x0035), top: B:17:0x0000 }] */
            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(long r6) {
                /*
                    r5 = this;
                    boolean r0 = com.ss.android.ugc.effectmanager.knadapt.UseKNPlatform.enableKNPlatform     // Catch: java.lang.Exception -> L43
                    r3 = 0
                    if (r0 == 0) goto L35
                    com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager$Companion r1 = com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager.Companion     // Catch: java.lang.Exception -> L43
                    boolean r0 = r1.isInitialized()     // Catch: java.lang.Exception -> L43
                    if (r0 == 0) goto L35
                    com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager r0 = r1.getInstance()     // Catch: java.lang.Exception -> L43
                    com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder r2 = r0.getResourceFinder()     // Catch: java.lang.Exception -> L43
                    java.lang.String r1 = r1     // Catch: java.lang.Exception -> L43
                    r0 = 0
                    java.lang.String r1 = r2.realFindResourceUri(r0, r3, r1)     // Catch: java.lang.Exception -> L43
                L1c:
                    boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)     // Catch: java.lang.Exception -> L43
                    if (r0 == 0) goto L3d
                    com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback r2 = r2     // Catch: java.lang.Exception -> L43
                    java.net.URI r0 = java.net.URI.create(r1)     // Catch: java.lang.Exception -> L43
                    java.lang.String r1 = r0.getPath()     // Catch: java.lang.Exception -> L43
                    java.lang.String r0 = "getPath(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L43
                    r2.onSuccess(r1)     // Catch: java.lang.Exception -> L43
                    goto L3c
                L35:
                    java.lang.String r0 = r1     // Catch: java.lang.Exception -> L43
                    java.lang.String r1 = com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder.findResourceUri(r3, r0)     // Catch: java.lang.Exception -> L43
                    goto L1c
                L3c:
                    return
                L3d:
                    com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback r0 = r2     // Catch: java.lang.Exception -> L43
                    r0.onFailure()     // Catch: java.lang.Exception -> L43
                    return
                L43:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.ser3.AudioModelServiceFactory$fetchResourcesByRequirementsAndModelNames$1"
                    java.lang.String r0 = "osu"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.StackTraceElement[] r1 = r4.getStackTrace()
                    java.io.PrintStream r0 = java.lang.System.out
                    r0.print(r1)
                    com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback r0 = r2
                    r0.onFailure()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1122420fCn.onSuccess(long):void");
            }
        });
    }
}
