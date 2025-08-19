package com.tt.miniapp.video.event;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class BaseVideoEventUploader implements IVideoEventUploader {
    public final BdpAppContext appContext;

    public abstract String type();

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.video.event.IVideoEventUploader
    public void onPrepared() {
        Event.builder("mp_video_prepared", this.appContext, null, null).flush();
    }

    public BaseVideoEventUploader(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.tt.miniapp.video.event.IVideoEventUploader
    public void onSetVideoSource(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Event.builder("mp_video_source", this.appContext, null, null).flush();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x014e A[PHI: r9
      0x014e: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:7:0x0015, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tt.miniapp.video.event.IVideoEventUploader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onError(final com.tt.miniapp.component.nativeview.api.VideoModelWrap r23, com.ss.ttvideoengine.utils.Error r24, int r25, boolean r26, long r27, java.lang.String r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.event.BaseVideoEventUploader.onError(com.tt.miniapp.component.nativeview.api.VideoModelWrap, com.ss.ttvideoengine.utils.Error, int, boolean, long, java.lang.String):void");
    }
}
