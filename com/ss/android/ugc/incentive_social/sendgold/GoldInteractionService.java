package com.ss.android.ugc.incentive_social.sendgold;

import X.C1139170fdo;
import X.C1139710feg;
import X.C1AWQ;
import X.C1AWT;
import X.C1AWW;
import X.C1AWX;
import X.C2184791AVu;
import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.luckycat.ui.NoGoldItemDialog;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.experiment.SendGoldBottomBtnRefactorExp;
import com.ss.android.ugc.incentive_social.sendgold.ui.GoldInteractionDialog;
import com.ss.android.ugc.incentive_social.sendgold.ui.GoldInteractionFragment;
import com.ss.android.ugc.incentive_social.sendgold.ui.SendGoldAnimModule;
import com.ss.android.ugc.incentive_social.sendgold.ui.SendGoldFeedModule;
import io.reactivex.Single;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class GoldInteractionService implements IGoldInteraction {
    public boolean familiarFromTaskPage;
    public String sendGoldTaskBizFrom = "";
    public String sendGoldCampaignTaskToken = "";
    public final String TAG = "SendGold";

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public boolean openSendGoldOptimize() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void clearCanGoldInteraction() {
        C1AWW.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public String getSendGoldCampaignTaskToken() {
        return this.sendGoldCampaignTaskToken;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public String getSendGoldTaskBizFrom() {
        return this.sendGoldTaskBizFrom;
    }

    public QUIModule provideSendGoldButton() {
        return new SendGoldFeedModule();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public boolean getFamiliarFromTaskPage() {
        return TextUtils.equals(getSendGoldTaskBizFrom(), "task_page");
    }

    public boolean sendGoldBottomBtnRefactorEnable() {
        return ((Boolean) SendGoldBottomBtnRefactorExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void handleFamiliarFeedNoVideo() {
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: X.1AWR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (currentActivity.getIntent().getIntExtra("from_task_page", -1) == 1) {
                        currentActivity.getIntent().putExtra("from_task_page", -1);
                        this.showNoGoldItemToast(currentActivity);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void setFamiliarFromTaskPage(boolean z) {
        this.familiarFromTaskPage = z;
    }

    public QUIModule provideSendGoldAnimModule(int i) {
        return new SendGoldAnimModule(i);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void setSendGoldCampaignTaskToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sendGoldCampaignTaskToken = str;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void setSendGoldTaskBizFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sendGoldTaskBizFrom = str;
    }

    public BehaviorSubject<Boolean> sendGoldLimitSubject(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public void showNoGoldItemToast(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1139170fdo c1139170fdo = new C1139170fdo();
        c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
        c1139170fdo.LIZLLL = 1;
        c1139170fdo.LIZIZ = "当前没有可赠送金币的好友";
        c1139170fdo.LIZJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void showNoGoldItemPopup(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!Keva.getRepo("repo_lite_send_gold").getBoolean("key_no_gold_send_popup", false)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new NoGoldItemDialog(activity));
            Keva.getRepo("repo_lite_send_gold").storeBoolean("key_no_gold_send_popup", true);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("none_send_gold_coin_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.incentive_social.sendgold.GoldInteractionService", "com.ss.android.ugc.incentive_social.sendgold.GoldInteractionService", "showNoGoldItemPopup", "(Landroid/app/Activity;)V", "0");
            return;
        }
        showNoGoldItemToast(activity);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void updateCanGoldInteraction(List<? extends Aweme> list) {
        AwemeLiteStruct liteInfoV2;
        String aid;
        if (list != null && !list.isEmpty()) {
            for (Aweme aweme : list) {
                if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && liteInfoV2.canDoneLiteVideoInteraction && (aid = aweme.getAid()) != null) {
                    LruCache<String, C1AWX> lruCache = C1AWW.LIZ;
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid == null) {
                        authorUid = "";
                    }
                    C1AWW.LIZ.put(aid, new C1AWX(authorUid, true));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void markAvatar(View view, Aweme aweme) {
        if (aweme == null || view == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getAid());
        sb.append(this.TAG);
        view.setTag(StringBuilderCache.release(sb));
    }

    public AbsFragment provideGoldInteractionFragment(Aweme aweme, VideoCommentPageParam pageParam) {
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        GoldInteractionFragment goldInteractionFragment = new GoldInteractionFragment();
        Bundle bundle = new Bundle();
        goldInteractionFragment.d = aweme;
        goldInteractionFragment.f = pageParam;
        bundle.putString("account_type", pageParam.getNoticeAccountType());
        return goldInteractionFragment;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public View findAvatarView(View view, String str) {
        if (view != null && str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(this.TAG);
            return view.findViewWithTag(StringBuilderCache.release(sb));
        }
        return null;
    }

    public BehaviorSubject<Boolean> sendStatusSubject(String awemeId, String toUserId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void showAwemeDeletePopup(FragmentActivity activity, String aid, String authorId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new GoldInteractionDialog(activity, aid, authorId, R.style.Theme.Translucent.NoTitleBar));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public void showCommentGoldPanel(Activity activity, Aweme aweme, VideoCommentPageParam paramCommentDialog) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramCommentDialog, "paramCommentDialog");
        paramCommentDialog.setLocatePageType(7);
        paramCommentDialog.getExtra().put("force_refresh_gold_tab", Boolean.TRUE);
        FeedCommentDialogParam.LJI(aweme, paramCommentDialog);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJ(activity, aweme, paramCommentDialog);
    }

    public Single<C1139710feg<C1AWQ>> receiveGold(String awemeId, String authorId, String sendUserId, String toUserId, String token, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(token, "token");
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        return SendGoldApi.LJI(awemeId, authorId, sendUserId, toUserId, token, z);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public Single<C1139710feg<C1AWT>> sendGold(String awemeId, String authorId, String sendUserId, String toUserId, String enterFrom, String token) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        return SendGoldApi.LJII(awemeId, authorId, sendUserId, toUserId, enterFrom, token, "", 0, 0, 0, false);
    }

    public Single<C1139710feg<C2184791AVu>> getSendGoldList(String awemeId, String authorId, String cursor, String token, boolean z, String str) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(token, "token");
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        return SendGoldApi.LIZLLL(awemeId, authorId, cursor, token, str, CollectionsKt__CollectionsKt.emptyList(), z);
    }

    public Single<C1139710feg<C2184791AVu>> getSendGoldList(String awemeId, String authorId, String cursor, String token, List<String> topIds, boolean z, String str) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(topIds, "topIds");
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        return SendGoldApi.LIZLLL(awemeId, authorId, cursor, token, str, topIds, z);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction
    public Single<C1139710feg<C1AWT>> sendGold(String awemeId, String authorId, String sendUserId, String toUserId, String enterFrom, String token, String socialLibraInfo, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(socialLibraInfo, "socialLibraInfo");
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        return SendGoldApi.LJII(awemeId, authorId, sendUserId, toUserId, enterFrom, token, socialLibraInfo, i, i2, i3, z);
    }
}
