package com.ss.android.ugc.aweme.services.social;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.io.File;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultVideoComposerService implements IVideoComposerService {
    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void doCloudCompilerAndSilentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void downloadVideo(Activity activity, VideoComposer videoComposer, boolean z, String str, Function1<? super Intent, Unit> function1, Function1<? super File, Unit> function12) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void generateCover(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Boolean> function1, Function1<? super String, Unit> onGenerateDone) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(onGenerateDone, "onGenerateDone");
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void preview(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void silentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public Object composeVideoModel(Context context, VideoComposer videoComposer, Continuation<? super BaseShortVideoContext> continuation) {
        throw new NotImplementedError(null, 1, null);
    }
}
