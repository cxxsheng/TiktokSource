package com.ss.android.ugc.aweme.im.share.settings.backup;

import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes33.dex */
public final class PetElfInviteConfigBackUp extends ShareListConfig {
    public PetElfInviteConfigBackUp() {
        LJIIIIZZ(Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        ShareListInfo shareListInfo = new ShareListInfo();
        shareListInfo.LJIIIZ("consecutive_chat_list");
        shareListInfo.LJIIIIZZ(1);
        shareListInfo.LJFF(-1);
        shareListInfo.LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_source_pet_elf_list"));
        ShareListInfo shareListInfo2 = new ShareListInfo();
        shareListInfo2.LJIIIZ("affinity_sort");
        shareListInfo2.LJIIIIZZ(2);
        shareListInfo2.LJFF(-1);
        shareListInfo2.LJI(CollectionsKt__CollectionsJVMKt.listOf("filter_source_pet_elf_list"));
        ShareListInfo shareListInfo3 = new ShareListInfo();
        shareListInfo3.LJIIIZ("pet_elf_list");
        shareListInfo3.LJIIIIZZ(3);
        shareListInfo3.LJFF(-1);
        LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new ShareListInfo[]{shareListInfo, shareListInfo2, shareListInfo3}));
        LJI(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"filter_group", "filter_block", "filter_not_friend", "filter_self"}));
    }
}
