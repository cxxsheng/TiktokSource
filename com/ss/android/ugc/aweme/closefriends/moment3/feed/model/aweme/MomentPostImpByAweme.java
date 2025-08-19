package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme;

import X.C1G2C;
import X.C1G2D;
import X.C1G2E;
import X.C21629519e6;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MomentPostImpByAweme extends C1G2C implements IMomentPost, C1G2E<IMomentPost> {
    public final Aweme LIZ;
    public final IMomentPost LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC1401270mSY
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZJ;
    }

    @Override // X.C1G2E
    public final IMomentPost getProxy() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        String strLJI = C21629519e6.LJI(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(strLJI, "getCloseFriendsMomentType(...)");
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final long LJIJJLI() {
        return this.LIZ.getCreateTime() * 1000;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final User author() {
        User author = this.LIZ.getAuthor();
        if (author == null) {
            return new User();
        }
        return author;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String authorId() {
        return author().getUid();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        String aid = this.LIZ.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return (String) C1G2D.LIZ(this, AFLambdaS410S0000000_50.get$arr$(55), new ALambdaS881S0100000_50(this, 137));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJIILIIL() {
        String strLJIILIIL;
        IMomentPost iMomentPost = this.LIZIZ;
        if (iMomentPost == null || (strLJIILIIL = iMomentPost.LJIILIIL()) == null) {
            String aid = this.LIZ.getAid();
            if (aid == null) {
                return "";
            }
            return aid;
        }
        return strLJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final boolean LJIILJJIL() {
        String uid;
        User author = this.LIZ.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        return Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final IMomentPost.UPLOAD_SOURCE LJIL() {
        long j = this.LIZ.original;
        if (j == 0) {
            return IMomentPost.UPLOAD_SOURCE.FROM_ALBUM;
        }
        if (j == 1) {
            return IMomentPost.UPLOAD_SOURCE.SHOOT;
        }
        return IMomentPost.UPLOAD_SOURCE.OTHER;
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        String aid;
        if (C21629519e6.LJJLI(this.LIZ)) {
            aid = this.LIZ.getStoryWrappedAwemeId();
        } else {
            aid = this.LIZ.getAid();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId");
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final IMomentPublishState.SCOPE LJIIL() {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJIJIL(this.LIZ)) {
            return IMomentPublishState.SCOPE.MOMENT_CLOSE_FRIEND;
        }
        if (privacyPermissionService.LJII(this.LIZ)) {
            return IMomentPublishState.SCOPE.MOMENT_PART_SEE;
        }
        if (privacyPermissionService.LJIIJJI(this.LIZ)) {
            return IMomentPublishState.SCOPE.MOMENT_FRIEND_SEE;
        }
        if (privacyPermissionService.LJJIJIIJIL(this.LIZ)) {
            return IMomentPublishState.SCOPE.MOMENT_MATE_SEE;
        }
        if (privacyPermissionService.LIZ(this.LIZ)) {
            return IMomentPublishState.SCOPE.MOMENT_PRIVATE;
        }
        if (privacyPermissionService.LJFF(this.LIZ)) {
            return IMomentPublishState.SCOPE.MOMENT_PUBLIC;
        }
        return IMomentPublishState.SCOPE.UNKNOWN;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZJ = i;
    }

    public MomentPostImpByAweme(IMomentPost iMomentPost, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = iMomentPost;
        this.LIZJ = ViewCompat.MEASURED_STATE_MASK;
    }
}
