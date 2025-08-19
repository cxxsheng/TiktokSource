package com.ss.android.ugc.aweme.album.extra;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class UploadTrayClickNextEvent {
    public final ShortVideoContext LIZ;
    public final AICreationModel LIZIZ;

    public final void LIZ() {
        ShortVideoContext shortVideoContext = this.LIZ;
        if (shortVideoContext != null && TextUtils.equals(shortVideoContext.getEditReportModel().getEnterMethodAlbum(), "click_fast_album")) {
            return;
        }
        CreativeMonitorExperiment.LJII("prop_tray_click", new ALambdaS900S0100000_16(this, 117));
    }

    public UploadTrayClickNextEvent(ShortVideoContext shortVideoContext, AICreationModel aiCreationModel) {
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        this.LIZ = shortVideoContext;
        this.LIZIZ = aiCreationModel;
    }
}
