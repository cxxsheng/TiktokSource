package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender;

import Y.ACallableS110S0200000_13;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS126S0110000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImMediaPreHandleManager {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String fileName) {
        VideoMsgSender.LJFF.getClass();
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Lazy lazy = VideoMsgSender.LJIIIZ;
        FileHelper.LIZJ((String) lazy.getValue(), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) lazy.getValue());
        sb.append('/');
        sb.append(fileName);
        sb.append("_pic");
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(Object obj, boolean z) {
        Task.call(new ACallableS110S0200000_13(new ALambdaS126S0110000_13(obj, z, 1), obj, 8), ThreadPoolHelper.getIOExecutor());
    }
}
