package com.ss.android.ugc.aweme.im.share.settings.backup;

import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListInfo;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes33.dex */
public final class LiveStreamerShareConfigBackUp extends ShareListConfig {
    public LiveStreamerShareConfigBackUp() {
        LJIIIIZZ(25);
        ShareListInfo shareListInfo = new ShareListInfo();
        shareListInfo.LJIIIZ("nested");
        shareListInfo.LJIIIIZZ(1);
        shareListInfo.LJFF(3);
        ShareListConfig shareListConfig = new ShareListConfig();
        shareListConfig.LJIIIIZZ(3);
        ShareListInfo shareListInfo2 = new ShareListInfo();
        shareListInfo2.LJIIIZ("aggregate_recent_share");
        shareListInfo2.LJIIIIZZ(1);
        shareListInfo2.LJFF(1);
        shareListInfo2.LJI(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"filter_block", "filter_invalid_group"}));
        ShareListInfo shareListInfo3 = new ShareListInfo();
        shareListInfo3.LJIIIZ("recent_share");
        shareListInfo3.LJIIIIZZ(2);
        shareListInfo3.LJFF(3);
        shareListInfo3.LJI(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"filter_block", "filter_invalid_group"}));
        shareListConfig.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new ShareListInfo[]{shareListInfo2, shareListInfo3}));
        shareListInfo.LJII(shareListConfig);
        ShareListInfo shareListInfo4 = new ShareListInfo();
        shareListInfo4.LJIIIZ("live_fans_group_list");
        shareListInfo4.LJIIIIZZ(2);
        shareListInfo4.LJFF(4);
        shareListInfo4.LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_invalid_group"));
        ShareListInfo shareListInfo5 = new ShareListInfo();
        shareListInfo5.LJIIIZ("live_fans_list");
        shareListInfo5.LJIIIIZZ(3);
        shareListInfo5.LJFF(-1);
        shareListInfo5.LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_block"));
        ShareListInfo shareListInfo6 = new ShareListInfo();
        shareListInfo6.LJIIIZ("recent_share");
        shareListInfo6.LJIIIIZZ(4);
        shareListInfo6.LJFF(-1);
        shareListInfo6.LJI(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"filter_block", "filter_invalid_group"}));
        ShareListInfo shareListInfo7 = new ShareListInfo();
        shareListInfo7.LJIIIZ("sorted");
        shareListInfo7.LJIIIIZZ(5);
        shareListInfo7.LJFF(-1);
        shareListInfo7.LJI(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"filter_block", "filter_invalid_group"}));
        ShareListInfo shareListInfo8 = new ShareListInfo();
        shareListInfo8.LJIIIZ("double_follow");
        shareListInfo8.LJIIIIZZ(6);
        shareListInfo8.LJFF(-1);
        shareListInfo8.LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_block"));
        ShareListInfo shareListInfo9 = new ShareListInfo();
        shareListInfo9.LJIIIZ("single_follow");
        shareListInfo9.LJIIIIZZ(7);
        shareListInfo9.LJFF(-1);
        shareListInfo9.LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_block"));
        LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new ShareListInfo[]{shareListInfo, shareListInfo4, shareListInfo5, shareListInfo6, shareListInfo7, shareListInfo8, shareListInfo9}));
        LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_source_remove_list"));
    }
}
