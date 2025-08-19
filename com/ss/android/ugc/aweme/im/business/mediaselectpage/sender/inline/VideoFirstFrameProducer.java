package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline;

import X.InterfaceC1101530ef6;
import X.InterfaceC1745160vPD;
import X.InterfaceC2385431IJm;
import X.InterfaceC2385461IJp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class VideoFirstFrameProducer implements InterfaceC2385431IJm<String> {
    @Override // X.InterfaceC2385431IJm
    public final void LIZ(InterfaceC1101530ef6<String> consumer, InterfaceC2385461IJp context, RequestLevel requestLevel) throws IOException {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFirstFrameProducer call ");
        sb.append(context.LIZJ());
        context.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("_video_tmp");
        File fileLIZIZ = context.LIZIZ(StringBuilderCache.release(sb2));
        try {
            if (!fileLIZIZ.exists()) {
                fileLIZIZ.createNewFile();
            }
            InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
            String strLIZJ = context.LIZJ();
            String absolutePath = fileLIZIZ.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            avTools.getImVideoFirstFramePath(strLIZJ, absolutePath, 0, 0, new ALambdaS248S0300000_25(context, (InterfaceC2385461IJp) consumer, (InterfaceC1101530ef6<String>) fileLIZIZ, (File) 8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl1.vid233", "pro17res", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VideoFirstFrameProducer exception ");
            sb3.append(e);
            context.LIZ(StringBuilderCache.release(sb3));
            consumer.onResult(null);
        }
    }
}
