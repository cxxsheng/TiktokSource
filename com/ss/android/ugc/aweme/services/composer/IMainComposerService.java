package com.ss.android.ugc.aweme.services.composer;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;

/* loaded from: classes5.dex */
public interface IMainComposerService {

    /* loaded from: classes22.dex */
    public interface IMainComposerDownloadCallback {
        void downloadFailed(String str);

        void downloadSuccess(String str);
    }

    void downloadVideo(Activity activity, String str, IMainComposerDownloadCallback iMainComposerDownloadCallback);

    void goComposerDuetWithMovie(DuetRecordShortcutConfig duetRecordShortcutConfig, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, Callback callback);
}
