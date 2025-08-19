package com.ss.android.ugc.aweme.services.utils;

import X.C524340Kab;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SaveLocalMobUtilKt {
    public static final void mobBeginDownloadImageToVideo(int i) {
        String str;
        if (i == 3) {
            str = "both";
        } else if (i == 2) {
            str = "cloud";
        } else {
            str = "local";
        }
        VideoEditPageMobHelper.LJJIII(new C524340Kab("slideshow", 68, 1, str));
    }

    public static final void mobBeginDownloadVideo(int i, VideoPublishEditModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        if (i == 3) {
            str = "both";
        } else if (i == 2) {
            str = "cloud";
        } else {
            str = "local";
        }
        VideoEditPageMobHelper.LJJIII(new C524340Kab(VideoPublishEditModelExtKt.LJIL(model), VideoPublishEditModelExtKt.LJIIZILJ(model), 1, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void mobBeginDownloadImage(int r3, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4) {
        /*
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r4.getImageAlbumData()
            if (r0 == 0) goto L30
            java.util.List r0 = r0.getImageAlbumItems()
            if (r0 == 0) goto L30
            int r4 = r0.size()
        L15:
            r0 = 3
            if (r3 != r0) goto L27
            java.lang.String r3 = "both"
        L1a:
            X.0Kab r2 = new X.0Kab
            java.lang.String r1 = "multi_photo"
            r0 = 68
            r2.<init>(r1, r0, r4, r3)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJJIII(r2)
            return
        L27:
            r0 = 2
            if (r3 != r0) goto L2d
            java.lang.String r3 = "cloud"
            goto L1a
        L2d:
            java.lang.String r3 = "local"
            goto L1a
        L30:
            com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r0 = r4.canvasVideoData
            if (r0 == 0) goto L3f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getSourceInfo()
            if (r0 == 0) goto L3f
            r4 = 1
            goto L15
        L3f:
            r4 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.utils.SaveLocalMobUtilKt.mobBeginDownloadImage(int, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }
}
