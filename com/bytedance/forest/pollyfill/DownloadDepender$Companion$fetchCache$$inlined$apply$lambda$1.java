package com.bytedance.forest.pollyfill;

import X.C1530850ppY;
import X.InterfaceC1531120ppz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.ALambdaS556S0200000_31;

/* loaded from: classes26.dex */
public final class DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1 implements InterfaceC1531120ppz {
    public final /* synthetic */ File LIZ;
    public final /* synthetic */ C1530850ppY LIZIZ;

    @Override // X.InterfaceC1531120ppz
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1531120ppz
    public final InputStream provideInputStream() {
        try {
            return new FileInputStream(this.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.for2.pollyfill.DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1", "provideInputStream", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZIZ.LJI.LIZIZ(6, ForestBuffer.TAG, true, e, "cdn_downloader_get_input_stream_error", new ALambdaS556S0200000_31(this, e, 12));
            return null;
        }
    }

    public DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1(File file, C1530850ppY c1530850ppY) {
        this.LIZ = file;
        this.LIZIZ = c1530850ppY;
    }
}
