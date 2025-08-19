package com.ss.android.ugc.aweme.share.improve.pkg;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LongVideoSharePackage extends LinkDefaultSharePackage {
    public static final Set<String> d = SetsKt__SetsKt.setOf((Object[]) new String[]{ChannelKey.weixin.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.weibo.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.lark.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.qrCode.getValue(), ChannelKey.copyToken.getValue()});
    public final Aweme a;
    public final LVideoBriefStruct b;
    public final EpisodeInfoStructNew c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoSharePackage(Aweme aweme, LVideoBriefStruct longVideoMeta, EpisodeInfoStructNew episodeInfoStructNew, SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(longVideoMeta, "longVideoMeta");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = aweme;
        this.b = longVideoMeta;
        this.c = episodeInfoStructNew;
    }
}
