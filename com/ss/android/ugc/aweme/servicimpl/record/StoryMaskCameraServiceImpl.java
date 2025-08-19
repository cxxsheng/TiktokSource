package com.ss.android.ugc.aweme.servicimpl.record;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.recording.IStoryMaskCameraService;
import com.ss.android.ugc.aweme.services.recording.StoryMaskCameraBizData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StoryMaskCameraServiceImpl implements IStoryMaskCameraService {
    public static final Lazy<StoryMaskCameraServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(402));

    @Override // com.ss.android.ugc.aweme.services.recording.IStoryMaskCameraService
    public final void openCamera(Activity activity, StoryMaskCameraBizData storyMaskCameraBizData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(storyMaskCameraBizData, "storyMaskCameraBizData");
        IComposerService.DefaultImpls.startCamera$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService(), activity, CreationDslKt.camera(AFLambdaS362S0000000_9.get$arr$(330)), CreationDslKt.oldEditor(new ALambdaS896S0100000_12(storyMaskCameraBizData, 795)), null, CreationDslKt.bizData(new ALambdaS896S0100000_12(storyMaskCameraBizData, 797)), null, null, null, 232, null);
    }
}
