package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadFileAbility;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS17S1201000_12;
import kotlin.jvm.internal.ALambdaS34S0301000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class HostUploadFileAbility implements IUploadFileAbility {
    public static IECSendJsEventCallBack LIZ;

    @Override // com.bytedance.android.ec.host.api.media.IUploadFileAbility
    public final void updateSendJsEventEmitter(IECSendJsEventCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ = callback;
    }

    public HostUploadFileAbility(IECSendJsEventCallBack sendJsEventEmitter) {
        Intrinsics.checkNotNullParameter(sendJsEventEmitter, "sendJsEventEmitter");
        LIZ = sendJsEventEmitter;
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadFileAbility
    public final void uploadImage(String imageAK, String imageSK, String imageToken, String serviceID, String imageDomain, List<String> imageTempFiles, int i) {
        Intrinsics.checkNotNullParameter(imageAK, "imageAK");
        Intrinsics.checkNotNullParameter(imageSK, "imageSK");
        Intrinsics.checkNotNullParameter(imageToken, "imageToken");
        Intrinsics.checkNotNullParameter(serviceID, "serviceID");
        Intrinsics.checkNotNullParameter(imageDomain, "imageDomain");
        Intrinsics.checkNotNullParameter(imageTempFiles, "imageTempFiles");
        AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS34S0301000_12((List) imageTempFiles, (List<String>) i, (int) new AuthConfig(imageAK, imageSK, imageToken, serviceID, imageDomain), (AuthConfig) this, (HostUploadFileAbility) 0));
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadFileAbility
    public final void uploadVideo(String videoAK, String videoSK, String videoToken, String spaceName, String videoDomain, List<String> videoTempFiles, int i) {
        Intrinsics.checkNotNullParameter(videoAK, "videoAK");
        Intrinsics.checkNotNullParameter(videoSK, "videoSK");
        Intrinsics.checkNotNullParameter(videoToken, "videoToken");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(videoDomain, "videoDomain");
        Intrinsics.checkNotNullParameter(videoTempFiles, "videoTempFiles");
        AuthConfig authConfig = new AuthConfig(videoAK, videoSK, videoToken, spaceName, videoDomain);
        Iterator<T> it = videoTempFiles.iterator();
        while (it.hasNext()) {
            AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS17S1201000_12((String) it.next(), i, authConfig, this, 1));
        }
    }
}
