package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;

/* loaded from: classes9.dex */
public final class CommentCameraParam implements ComposerPassData {
    public Boolean isLivePhotoEnable;
    public String cmtTipsName = "";
    public String enterFrom = "";
    public boolean enableAlbumCamera = true;

    public final String getCmtTipsName() {
        return this.cmtTipsName;
    }

    public final boolean getEnableAlbumCamera() {
        return this.enableAlbumCamera;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Boolean isLivePhotoEnable() {
        return this.isLivePhotoEnable;
    }

    public final void setCmtTipsName(String str) {
        this.cmtTipsName = str;
    }

    public final void setEnableAlbumCamera(boolean z) {
        this.enableAlbumCamera = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setLivePhotoEnable(Boolean bool) {
        this.isLivePhotoEnable = bool;
    }
}
