package com.tt.miniapp.video.event;

import com.ss.ttvideoengine.utils.Error;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;

/* loaded from: classes43.dex */
public interface IVideoEventUploader {

    public static final class DefaultImpls {
    }

    void onError(VideoModelWrap videoModelWrap, Error error, int i, boolean z, long j, String str);

    void onPrepared();

    void onSetVideoSource(VideoModelWrap videoModelWrap);
}
