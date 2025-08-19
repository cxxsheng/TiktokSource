package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;

@ABKey("AWENotesAutoPlay")
/* loaded from: classes11.dex */
public final class PhotosNotesAutoPlayExperiment {
    public static final PhotosNotesAutoPlayExperiment INSTANCE = new PhotosNotesAutoPlayExperiment();
    public static final boolean LIZ;

    public final boolean getEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "AWENotesAutoPlay", 31744, false) || !CreateImageAlbumNoteFeedExperiment.getEnable()) {
            z = false;
        }
        LIZ = z;
    }
}
