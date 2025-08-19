package com.tt.miniapphost.ad.video;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapphost.ad.video.VideoServiceImpl;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class JumpAdImageHelper {
    public static final JumpAdImageHelper INSTANCE = new JumpAdImageHelper();
    public static Bitmap jumpAdImage;
    public static boolean requestEd;

    public final Bitmap getJumpAdImage() {
        return jumpAdImage;
    }

    public final boolean getRequestEd() {
        return requestEd;
    }

    public final void setJumpAdImage(Bitmap bitmap) {
        jumpAdImage = bitmap;
    }

    public final void setRequestEd(boolean z) {
        requestEd = z;
    }

    public final void getAJumpAdImage(BdpAppContext bdpAppContext, VideoServiceImpl.GetImageCallback callback) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpPool.runOnAsyncIfMain(new ALambdaS560S0200000_35(callback, bdpAppContext, 88));
    }
}
