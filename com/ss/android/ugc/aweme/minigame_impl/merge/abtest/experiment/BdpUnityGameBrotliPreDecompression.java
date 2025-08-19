package com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;

@ABKey("unity_game_pre_brotli_decompression")
/* loaded from: classes.dex */
public final class BdpUnityGameBrotliPreDecompression {
    public static final BdpUnityGameBrotliPreDecompression INSTANCE = new BdpUnityGameBrotliPreDecompression();

    public final boolean useBrotliPreDecompress() {
        int intValue = ABManager.getInstance().getIntValue(true, "unity_game_pre_brotli_decompression", 31744, -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre decompress: ");
        sb.append(intValue);
        sb.append(' ');
        BdpLogger.i("BdpUnityGameBrotliPreDecompressiony", StringBuilderCache.release(sb));
        if (intValue == 1) {
            return true;
        }
        return false;
    }
}
