package com.ss.android.ugc.aweme.services.social;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface IVideoComposerService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Object composeVideoModel(Context context, VideoComposer videoComposer, Continuation<? super BaseShortVideoContext> continuation);

    void doCloudCompilerAndSilentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22);

    void downloadVideo(Activity activity, VideoComposer videoComposer, boolean z, String str, Function1<? super Intent, Unit> function1, Function1<? super File, Unit> function12);

    void generateCover(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Boolean> function1, Function1<? super String, Unit> function12);

    @Deprecated(message = "不再维护，请使用新的调用方式：IComposerService.startEditor()")
    void preview(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Unit> function1, Function1<? super Boolean, Unit> function12);

    void silentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void preview$default(IVideoComposerService iVideoComposerService, Activity activity, VideoComposer videoComposer, Function1 function1, Function1 function12, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    function1 = null;
                }
                if ((i & 8) != 0) {
                    function12 = null;
                }
                iVideoComposerService.preview(activity, videoComposer, function1, function12);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preview");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void silentPublish$default(IVideoComposerService iVideoComposerService, Activity activity, VideoComposer videoComposer, Function2 function2, Function2 function22, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    function2 = null;
                }
                if ((i & 8) != 0) {
                    function22 = null;
                }
                iVideoComposerService.silentPublish(activity, videoComposer, function2, function22);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: silentPublish");
        }

        public static /* synthetic */ void downloadVideo$default(IVideoComposerService iVideoComposerService, Activity activity, VideoComposer videoComposer, boolean z, String str, Function1 function1, Function1 function12, int i, Object obj) {
            Function1 function13 = function1;
            String str2 = str;
            if (obj == null) {
                Function1 function14 = null;
                if ((i & 8) != 0) {
                    str2 = null;
                }
                if ((i & 16) != 0) {
                    function13 = null;
                }
                if ((i & 32) == 0) {
                    function14 = function12;
                }
                iVideoComposerService.downloadVideo(activity, videoComposer, z, str2, function13, function14);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadVideo");
        }
    }
}
