package com.ss.android.ugc.aweme.services.composer.common;

import com.ss.android.ugc.aweme.services.composer.camera.CameraCallback;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.io.Serializable;

/* loaded from: classes5.dex */
public class Callback implements Serializable {
    public AlbumCallback albumCallback;
    public CameraCallback cameraCallback;
    public EditCallback editCallback;
    public IntentCallback intentCallback;
    public PublishCallback publishCallback;
    public SilentPublishCallback silentPublishCallback;

    public final AlbumCallback getAlbumCallback() {
        return this.albumCallback;
    }

    public final CameraCallback getCameraCallback() {
        return this.cameraCallback;
    }

    public final EditCallback getEditCallback() {
        return this.editCallback;
    }

    public final IntentCallback getIntentCallback() {
        return this.intentCallback;
    }

    public final PublishCallback getPublishCallback() {
        return this.publishCallback;
    }

    public final SilentPublishCallback getSilentPublishCallback() {
        return this.silentPublishCallback;
    }

    public final void setAlbumCallback(AlbumCallback albumCallback) {
        this.albumCallback = albumCallback;
    }

    public final void setCameraCallback(CameraCallback cameraCallback) {
        this.cameraCallback = cameraCallback;
    }

    public final void setEditCallback(EditCallback editCallback) {
        this.editCallback = editCallback;
    }

    public final void setIntentCallback(IntentCallback intentCallback) {
        this.intentCallback = intentCallback;
    }

    public final void setPublishCallback(PublishCallback publishCallback) {
        this.publishCallback = publishCallback;
    }

    public final void setSilentPublishCallback(SilentPublishCallback silentPublishCallback) {
        this.silentPublishCallback = silentPublishCallback;
    }
}
