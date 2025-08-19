package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.ss.ugc.aweme.creative.ImportModel;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class EditImportModel extends ImportModel {
    public boolean enableMusicSyncMode;
    public int fastImportErrorCode;
    public boolean fromCut;
    public boolean fromMultiCut;

    public final boolean getEnableMusicSyncMode() {
        return this.enableMusicSyncMode;
    }

    public final int getFastImportErrorCode() {
        return this.fastImportErrorCode;
    }

    public final boolean getFromCut() {
        return this.fromCut;
    }

    public final boolean getFromMultiCut() {
        return this.fromMultiCut;
    }

    public final boolean containsPhoto() {
        if (getPhotoCount() > 0) {
            return true;
        }
        return false;
    }

    public final int getMobMultiContent() {
        if (getVideoCount() + getPhotoCount() > 1) {
            return 1;
        }
        return 0;
    }

    public final boolean isMixType() {
        if (getVideoCount() > 0 && getPhotoCount() > 0) {
            return true;
        }
        return false;
    }

    public final boolean isMultiContent() {
        if (getMobMultiContent() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isUploadType() {
        if (!this.fromCut && !this.fromMultiCut) {
            return false;
        }
        return true;
    }

    public final boolean isVideoImageMixFastImport() {
        if (isMixType() && isFastImport()) {
            return true;
        }
        return false;
    }

    public final void setFrom() {
        int i;
        if (this.fromCut) {
            i = 0;
        } else if (this.fromMultiCut) {
            i = 1;
        } else {
            i = 3;
        }
        setFrom(i);
    }

    public EditImportModel() {
        super(null, 0, 0, false, 0, false, null, new ArrayList(), false, false, null, null, false, null, null, -1, false, false, false, null);
        this.fastImportErrorCode = -1;
    }

    public final void setEnableMusicSyncMode(boolean z) {
        this.enableMusicSyncMode = z;
    }

    public final void setFastImportErrorCode(int i) {
        this.fastImportErrorCode = i;
    }

    public final void setFromCut(boolean z) {
        this.fromCut = z;
        setFrom();
    }

    public final void setFromMultiCut(boolean z) {
        this.fromMultiCut = z;
        setFrom();
    }
}
