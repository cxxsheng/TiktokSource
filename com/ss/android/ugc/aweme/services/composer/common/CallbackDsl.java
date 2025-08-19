package com.ss.android.ugc.aweme.services.composer.common;

import com.ss.android.ugc.aweme.services.composer.camera.CameraCallback;
import com.ss.android.ugc.aweme.services.composer.camera.CameraCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallback;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallbackDsl;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CallbackDsl extends Callback implements Slab {
    public final AlbumCallback albumCallback(Function1<? super AlbumCallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AlbumCallbackDsl albumCallbackDsl = new AlbumCallbackDsl();
        init.invoke(albumCallbackDsl);
        setAlbumCallback(albumCallbackDsl);
        return albumCallbackDsl;
    }

    public final CameraCallback cameraCallback(Function1<? super CameraCallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CameraCallbackDsl cameraCallbackDsl = new CameraCallbackDsl();
        init.invoke(cameraCallbackDsl);
        setCameraCallback(cameraCallbackDsl);
        return cameraCallbackDsl;
    }

    public final EditCallback editCallback(Function1<? super EditCallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditCallbackDsl editCallbackDsl = new EditCallbackDsl();
        init.invoke(editCallbackDsl);
        setEditCallback(editCallbackDsl);
        return editCallbackDsl;
    }

    public final PublishCallback publishCallback(Function1<? super PublishCallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishCallbackDsl publishCallbackDsl = new PublishCallbackDsl();
        init.invoke(publishCallbackDsl);
        setPublishCallback(publishCallbackDsl);
        return publishCallbackDsl;
    }

    public final SilentPublishCallback silentPublishCallback(Function1<? super SilentPublishCallbackDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        SilentPublishCallbackDsl silentPublishCallbackDsl = new SilentPublishCallbackDsl();
        init.invoke(silentPublishCallbackDsl);
        setSilentPublishCallback(silentPublishCallbackDsl);
        return silentPublishCallbackDsl;
    }
}
