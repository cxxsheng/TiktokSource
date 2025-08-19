package com.ss.android.ugc.aweme.goldbooster_api.sendgold;

import X.C1139710feg;
import X.C1AWT;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Single;
import java.util.List;

/* loaded from: classes42.dex */
public interface IGoldInteraction {
    void clearCanGoldInteraction();

    View findAvatarView(View view, String str);

    boolean getFamiliarFromTaskPage();

    String getSendGoldCampaignTaskToken();

    String getSendGoldTaskBizFrom();

    void handleFamiliarFeedNoVideo();

    void markAvatar(View view, Aweme aweme);

    boolean openSendGoldOptimize();

    Single<C1139710feg<C1AWT>> sendGold(String str, String str2, String str3, String str4, String str5, String str6);

    Single<C1139710feg<C1AWT>> sendGold(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, boolean z);

    void setFamiliarFromTaskPage(boolean z);

    void setSendGoldCampaignTaskToken(String str);

    void setSendGoldTaskBizFrom(String str);

    void showAwemeDeletePopup(FragmentActivity fragmentActivity, String str, String str2);

    void showCommentGoldPanel(Activity activity, Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    void showNoGoldItemPopup(Activity activity);

    void updateCanGoldInteraction(List<? extends Aweme> list);
}
