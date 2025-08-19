package com.ss.android.ugc.aweme.services.composer.common;

import com.ss.ugc.aweme.creation.publish.PublishSettings;

/* loaded from: classes5.dex */
public class PublishSettingCompat extends PublishSettings {
    public boolean disableSaveLocal;
    public Integer shootCameraSource;

    public final boolean getDisableSaveLocal() {
        return this.disableSaveLocal;
    }

    public final Integer getShootCameraSource() {
        return this.shootCameraSource;
    }

    public PublishSettingCompat() {
        super(null, null);
    }

    public final void setDisableSaveLocal(boolean z) {
        this.disableSaveLocal = z;
    }

    public final void setShootCameraSource(Integer num) {
        this.shootCameraSource = num;
    }
}
