package com.ss.android.ugc.aweme.services;

import X.C423120Gbj;
import X.C515440K3f;
import android.app.Activity;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.external.ISyntheticService;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS2S2001000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class SyntheticServiceImpl implements ISyntheticService {
    @Override // com.ss.android.ugc.aweme.services.external.ISyntheticService
    public void silentSynthetic(final Activity activity, String videoPath, String imagePath, Function1<? super String, Unit> function1) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(videoPath);
        if (vEVideoFileInfoLIZIZ != null) {
            i = vEVideoFileInfoLIZIZ.duration;
        } else {
            i = 10000;
        }
        final VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS2S2001000_12(videoPath, imagePath, i, 0));
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService == null) {
            return;
        }
        final IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.SyntheticServiceImpl.silentSynthetic.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<File> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                iVideoComposerServiceVideoComposerService.downloadVideo(activity, videoComposer, false, null, AFLambdaS365S0000000_12.get$arr$(674), new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 304));
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9((Function1) function1, 305);
        Consumer consumer = new Consumer(aLambdaS893S0100000_9) { // from class: com.ss.android.ugc.aweme.services.SyntheticServiceImpl$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS893S0100000_9, "function");
                this.function = aLambdaS893S0100000_9;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        };
        final ALambdaS893S0100000_9 aLambdaS893S0100000_92 = new ALambdaS893S0100000_9((Function1) function1, 306);
        observableObserveOn.subscribe(consumer, new Consumer(aLambdaS893S0100000_92) { // from class: com.ss.android.ugc.aweme.services.SyntheticServiceImpl$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS893S0100000_92, "function");
                this.function = aLambdaS893S0100000_92;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        });
    }
}
