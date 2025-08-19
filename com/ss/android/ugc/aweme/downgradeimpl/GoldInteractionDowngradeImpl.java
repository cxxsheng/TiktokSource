package com.ss.android.ugc.aweme.downgradeimpl;

import X.C1139710feg;
import X.C1AWT;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction;
import io.reactivex.Single;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GoldInteractionDowngradeImpl implements IGoldInteraction {
    public static volatile GoldInteractionDowngradeImpl LIZLLL;
    public boolean LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";

    public static GoldInteractionDowngradeImpl LIZIZ() {
        if (LIZLLL == null) {
            synchronized (GoldInteractionDowngradeImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new GoldInteractionDowngradeImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void clearCanGoldInteraction() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final View findAvatarView(View view, String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void handleFamiliarFeedNoVideo() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void markAvatar(View view, Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final boolean openSendGoldOptimize() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void showAwemeDeletePopup(FragmentActivity activity, String aid, String authorId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void showNoGoldItemPopup(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void updateCanGoldInteraction(List<? extends Aweme> list) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final boolean getFamiliarFromTaskPage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final String getSendGoldCampaignTaskToken() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final String getSendGoldTaskBizFrom() {
        return this.LIZIZ;
    }

    public static IGoldInteraction LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldInteraction.class, false);
        if (serviceFromMap != null) {
            return (IGoldInteraction) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void setFamiliarFromTaskPage(boolean z) {
        this.LIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void setSendGoldCampaignTaskToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void setSendGoldTaskBizFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final void showCommentGoldPanel(Activity activity, Aweme aweme, VideoCommentPageParam paramCommentDialog) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramCommentDialog, "paramCommentDialog");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final Single<C1139710feg<C1AWT>> sendGold(String awemeId, String authorId, String sendUserId, String toUserId, String enterFrom, String token) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public final Single<C1139710feg<C1AWT>> sendGold(String awemeId, String authorId, String sendUserId, String toUserId, String enterFrom, String token, String socialLibraInfo, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(socialLibraInfo, "socialLibraInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
