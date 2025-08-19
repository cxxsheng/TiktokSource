package com.ss.android.ugc.aweme.minigame.merge.cloudgame;

import X.C489900J2z;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.cloudminigame.base.CloudFileType;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class XGroundMediaDownloadListener implements CGMediaDownloadListener {
    public final BdpAppContext LIZ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener
    public final void onRemoteUploadFileStatus(int i, int i2, int i3) {
    }

    public XGroundMediaDownloadListener(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener
    public final void onSaveImageWithUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveImageWithUrl... url ");
        sb.append(url);
        BdpLogger.i("XGroundMediaDownloadListener", StringBuilderCache.release(sb));
        C489900J2z.LIZ().LJIIIZ(new String[]{url}, CloudFileType.Image, new ALambdaS895S0100000_11(this, 92), new ALambdaS948S0100000_11(this, 490));
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaDownloadListener
    public final void onSaveVideoWithUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveVideoWithUrl... url ");
        sb.append(url);
        BdpLogger.i("XGroundMediaDownloadListener", StringBuilderCache.release(sb));
        C489900J2z.LIZ().LJIIIZ(new String[]{url}, CloudFileType.Video, new ALambdaS895S0100000_11(this, 93), new ALambdaS948S0100000_11(this, 491));
    }
}
