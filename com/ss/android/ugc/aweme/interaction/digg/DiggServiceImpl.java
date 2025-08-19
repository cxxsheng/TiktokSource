package com.ss.android.ugc.aweme.interaction.digg;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.interaction.api.digg.IDiggService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DiggServiceImpl implements IDiggService {
    public static volatile DiggServiceImpl LIZ;

    public static DiggServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DiggServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DiggServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.digg.IDiggService
    public final Fragment LIZ(Aweme aweme, String str, String previousPage, String str2, VideoCommentPageParam videoCommentPageParam) {
        int awemeType;
        long diggCount;
        String aid;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        LikeUsersFragment likeUsersFragment = new LikeUsersFragment();
        Bundle bundle = new Bundle();
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        bundle.putInt("awemeType", awemeType);
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        bundle.putLong("awemeLikeCount", diggCount);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("awemeAid", aid);
        bundle.putString("enterFrom", "video_like_list");
        bundle.putString("likeUsers", null);
        bundle.putString("likeUserIds", str);
        bundle.putInt("dialogHeight", 0);
        bundle.putString("previousPage", previousPage);
        bundle.putBoolean("keyShowTitle", false);
        bundle.putString("account_type", str2);
        bundle.putSerializable("page_param", videoCommentPageParam);
        likeUsersFragment.setArguments(bundle);
        return likeUsersFragment;
    }
}
