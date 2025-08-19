package com.ss.android.ugc.aweme.feed.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicCommandParams extends ShareCommandParams {
    public static final MusicCommandParams INSTANCE = new MusicCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String musicName = ((MusicSharePackage) sharePackage).a.getMusicName();
        if (musicName == null) {
            musicName = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(musicName);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage");
        MusicSharePackage musicSharePackage = (MusicSharePackage) sharePackage;
        Music music = musicSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://music/detail/");
        sb.append(music.getId());
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage");
        return new CommandMessageV1(String.valueOf(musicSharePackage.a.getId()), new HashMap(), strRelease);
    }
}
