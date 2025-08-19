package com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed;

import X.C03B7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumDetailFeedMobExtension extends DetailFeedMobExtension<TeenAlbumDetailFeedParam> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        String requestId;
        String albumId;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumInfo teenAlbumInfo2;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        String title = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        trackParams.LIZJ(requestId, "impr_id", false, "default");
        trackParams.LIZJ(getFeedParam().getPreviousPage(), "previous_page", false, "default");
        trackParams.LIZJ(ProfileManager.VERSION, "is_in_album", false, "default");
        if (aweme != null && (teenAlbumInfo2 = aweme.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo2.getAlbumId();
        } else {
            albumId = null;
        }
        trackParams.LIZJ(albumId, "album_id", false, "default");
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null) {
            title = teenAlbumInfo.getTitle();
        }
        trackParams.LIZJ(title, "album_title", false, "default");
        trackParams.LIZJ(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumIndexId(), "album_index_id", false, "default");
        trackParams.LIZJ(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumIndexName(), "album_index_name", false, "default");
        trackParams.LIZJ(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumChannelId(), "channel_id", false, "default");
        trackParams.LIZJ(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumChannelName(), "channel_title", false, "default");
        trackParams.LIZJ(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenModePartner(), "teen_mode_partner", false, "default");
        trackParams.LIZJ(ProfileManager.VERSION, "is_teen_mode", false, "default");
    }
}
