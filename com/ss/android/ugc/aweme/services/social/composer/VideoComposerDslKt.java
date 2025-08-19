package com.ss.android.ugc.aweme.services.social.composer;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VideoComposerDslKt {
    @Deprecated(message = "使用 editor { }", replaceWith = @ReplaceWith(expression = "editor", imports = {}))
    public static final VideoComposer videoComposer(Function1<? super VideoComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        VideoComposer videoComposer = new VideoComposer();
        init.invoke(videoComposer);
        return videoComposer;
    }
}
