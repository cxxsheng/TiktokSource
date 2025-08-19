package com.tt.miniapp.component;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.media_recorder.RecordingVideoPath;
import com.bytedance.sonic.media_recorder.SonicMediaRecorderService;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class SonicRecorderServiceImpl extends SonicMediaRecorderService {
    public final BdpAppContext appContext;
    public final String mTempPath;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.sonic.media_recorder.SonicMediaRecorderService
    public RecordingVideoPath getVideoPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mTempPath);
        sb.append(File.separator);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        sb.append(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null));
        sb.append(".mp4");
        String strRelease = StringBuilderCache.release(sb);
        return new RecordingVideoPath(strRelease, ((PathService) this.appContext.getService(PathService.class)).toSchemePath(strRelease));
    }

    public SonicRecorderServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        String absolutePath = ((PathService) appContext.getService(PathService.class)).getCurrentContextTempDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "appContext.getService(Pa…extTempDir().absolutePath");
        this.mTempPath = absolutePath;
    }
}
