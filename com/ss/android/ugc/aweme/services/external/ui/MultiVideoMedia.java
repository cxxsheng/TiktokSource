package com.ss.android.ugc.aweme.services.external.ui;

import android.os.Bundle;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MultiVideoMedia implements MediaInfo {
    public Bundle extraBundle;
    public final ArrayList<MediaModel> videoMedias;

    public final Bundle getExtraBundle() {
        return this.extraBundle;
    }

    public final ArrayList<MediaModel> getVideoMedias() {
        return this.videoMedias;
    }

    public final void setExtraBundle(Bundle bundle) {
        this.extraBundle = bundle;
    }

    public MultiVideoMedia(ArrayList<MediaModel> videoMedias) {
        Intrinsics.checkNotNullParameter(videoMedias, "videoMedias");
        this.videoMedias = videoMedias;
    }
}
