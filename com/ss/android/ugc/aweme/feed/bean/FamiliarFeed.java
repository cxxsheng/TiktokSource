package com.ss.android.ugc.aweme.feed.bean;

import X.AnonymousClass0340;
import X.C399610Feu;
import X.C933803e9;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.camera.sdk.bean.Mode;
import java.util.List;

/* loaded from: classes17.dex */
public class FamiliarFeed extends BaseFlowFeed {
    public static final /* synthetic */ int n = 0;

    @SerializedName("feed_type")
    public int a;

    @SerializedName("aweme")
    public Aweme b;

    @SerializedName("comment_list")
    public List<Comment> c;

    @SerializedName("like_list")
    public List<User> d;

    @SerializedName("lynx_info")
    public AnonymousClass0340 e;

    @SerializedName("cell_room")
    public final C399610Feu f;
    public RoomFeedCellStruct g;

    @SerializedName("recommend_reason")
    public String h;

    @SerializedName("interactive_info")
    public InteractiveInfo j;

    @SerializedName("item_interactive_info")
    public C933803e9 k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9799m;

    @SerializedName("source")
    public int i = -1;
    public int l = ReportExperiment.MASK_REPORT;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final boolean needUpdateComment() {
        return true;
    }

    public final InteractiveInfo LJJLIIIJLJLI() {
        return this.j;
    }

    public final C933803e9 LJJLIIIJLLLLLLLZ() {
        return this.k;
    }

    public final AnonymousClass0340 LJJLIIJ() {
        return this.e;
    }

    public final C399610Feu LJJLJ() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final Aweme getAweme() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final List<Comment> getCommentList() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final List<User> getLikeList() {
        return this.d;
    }

    public final String getRecommendReason() {
        return this.h;
    }

    public final int getSource() {
        return this.i;
    }

    public final boolean LJJLJLI() {
        if (this.i == 0) {
            return true;
        }
        return false;
    }

    public final User getAuthor() {
        RoomFeedCellStruct roomFeedCellStruct;
        LiveRoomStruct newLiveRoomData;
        int i = this.a;
        if (i != 1) {
            if (i != 3 || (roomFeedCellStruct = this.g) == null || (newLiveRoomData = roomFeedCellStruct.getNewLiveRoomData()) == null) {
                return null;
            }
            return newLiveRoomData.owner;
        }
        Aweme aweme = this.b;
        if (aweme == null) {
            return null;
        }
        return aweme.getAuthor();
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final int getFeedType() {
        int i = this.a;
        if (i != -1) {
            if (i != 1) {
                if (i != 3) {
                    if (i == 5) {
                        return Mode.VIDEO_SUPERNIGHT;
                    }
                    return i;
                }
                return Mode.BOKEH;
            }
            return 65280;
        }
        return 65288;
    }

    public final RoomFeedCellStruct getRoomStruct() {
        RoomFeedCellStruct roomFeedCellStructLIZ;
        RoomFeedCellStruct roomFeedCellStruct = this.g;
        if (roomFeedCellStruct != null) {
            return roomFeedCellStruct;
        }
        C399610Feu c399610Feu = this.f;
        if (c399610Feu != null) {
            roomFeedCellStructLIZ = c399610Feu.LIZ();
        } else {
            roomFeedCellStructLIZ = null;
        }
        this.g = roomFeedCellStructLIZ;
        return roomFeedCellStructLIZ;
    }

    public final void LJJLL(InteractiveInfo interactiveInfo) {
        this.j = interactiveInfo;
    }

    public final void LJJZ(int i) {
        this.i = 0;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setAweme(Aweme aweme) {
        this.b = aweme;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setCommentList(List<Comment> list) {
        this.c = list;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setFeedType(int i) {
        this.a = i;
    }
}
