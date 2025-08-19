package com.ss.android.ugc.aweme.search.service;

import X.C0KK2;
import X.C1210630hV4;
import X.InterfaceC1210770hVI;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.api.absettings.SearchAISceneVideoGenerationConfig;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS1S3600000_12;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.ALambdaS4S2500000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SearchVideoEditorImpl implements InterfaceC1210770hVI {
    public static void LJ(Activity activity, String scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS137S1100000_12(activity, scene, 78));
    }

    @Override // X.InterfaceC1210770hVI
    public final void LIZIZ(FragmentActivity activity, String effectID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS34S2100000_12(activity, "AISearch", effectID, 14));
    }

    @Override // X.InterfaceC1210770hVI
    public final void LIZ(FragmentActivity activity, C0KK2 config, Map map, Map map2, Map map3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.LIZ;
        String str2 = config.LIZIZ;
        String str3 = config.LIZLLL;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS1S3600000_12((Activity) activity, (Activity) str, (String) this, (SearchVideoEditorImpl) map, (Map<String, String>) map3, (Map<String, String>) config, (C0KK2) str2, str3, (String) map2, (Map<String, Object>) 1));
    }

    @Override // X.InterfaceC1210770hVI
    public final void LIZJ(final FragmentActivity activity, final Bitmap inputImageBitmap, final String effectID, final boolean z, final long j, final C1210630hV4 callback) {
        final String str = "AISearch";
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(inputImageBitmap, "inputImageBitmap");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl$produceVideoWithPicture$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final Activity activity2 = activity;
                final String str2 = str;
                final Bitmap bitmap = inputImageBitmap;
                final String str3 = effectID;
                final boolean z2 = z;
                final long j2 = j;
                final IComposerToolsService.ProduceVideoCallback produceVideoCallback = callback;
                execute.asyncService(activity2, str2, new SimpleServiceLoadCallback() { // from class: X.19XK
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j3) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().toolsService().produceVideoWithPicture(activity2, str2, bitmap, str3, z2, new IComposerToolsService.VideoConfig(j2, SearchAISceneVideoGenerationConfig.LIZ().LIZ(), SearchAISceneVideoGenerationConfig.LIZ().LJI(), SearchAISceneVideoGenerationConfig.LIZ().LIZIZ(), SearchAISceneVideoGenerationConfig.LIZ().LJIIJ()), new IComposerToolsService.MonitorParams("search_aigc_image_to_video_monitor", null), produceVideoCallback);
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1210770hVI
    public final void LIZLLL(FragmentActivity activity, String scene, String videoPath, Map map, Map map2, Map map3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS4S2500000_12((Activity) activity, (Activity) scene, (String) this, (SearchVideoEditorImpl) videoPath, (String) map2, (Map<String, Object>) map, (Map<String, String>) map3, (Map<String, String>) 1));
    }
}
