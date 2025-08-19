package com.ss.android.ugc.aweme.share.improve.action;

import X.C015S;
import X.C0M60;
import X.C1073000dv5;
import X.C1083510eC2;
import X.C1092970eRI;
import X.C1440650nU4;
import X.C303000zh;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FeedbackEntrance;
import com.ss.android.ugc.aweme.dsp.settings.MiniLunaShareUrlSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpDialogFragment;
import com.ss.android.ugc.aweme.miniluna.share.FeedbackPageFrom;
import com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.playerkit.feedback.PlayerFeedbackDialogFragment;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoFeedbackAction implements SheetAction {
    public static final String d = ChannelKey.videoFeedback.getValue();
    public final Aweme a;
    public final Lazy b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f116745;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859cf;
        }
        return R.drawable.__res_0x7f0859a5;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public VideoFeedbackAction(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(174));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(327));
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("video_id", this.a.getAid());
        eventMapBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_video_feedback_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction", "com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction", "onFirstVisibleToUser", "(Landroid/content/Context;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Set<String> setKeySet;
        String value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String strLIZ = C303000zh.LIZ();
        int i = sharePackage.getExtras().getInt("is_meteormode", 0);
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        String str = "";
        eventMapBuilder.appendParam("is_meteormode", "" + i);
        eventMapBuilder.appendParam("video_id", this.a.getAid());
        eventMapBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_feedback_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction", "com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        if (MusicCardExtKt.LIZIZ(this.a)) {
            String strLIZ2 = C1073000dv5.LIZ(this.a);
            MusicCardInfo musicCardInfo = this.a.musicCardInfo;
            Intrinsics.checkNotNull(musicCardInfo);
            String str2 = musicCardInfo.lyricId;
            Uri.Builder builderBuildUpon = Uri.parse("aweme://webview/").buildUpon();
            builderBuildUpon.appendQueryParameter("hide_nav_bar", ProfileManager.VERSION);
            builderBuildUpon.appendQueryParameter("status_bar_color", "121212");
            Uri.Builder builderBuildUpon2 = Uri.parse(((C1092970eRI) MiniLunaShareUrlSettings.LIZIZ.getValue()).LIZ).buildUpon();
            FeedbackEntrance feedbackEntrance = FeedbackEntrance.TRACK;
            if (feedbackEntrance == null || (value = feedbackEntrance.getValue()) == null) {
                value = "";
            }
            builderBuildUpon2.appendQueryParameter("type", value);
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            builderBuildUpon2.appendQueryParameter("id", str);
            if (str2 != null) {
                builderBuildUpon2.appendQueryParameter("lyric_id", str2);
            }
            builderBuildUpon2.appendQueryParameter("page_from", FeedbackPageFrom.MUSIC_CARD.getLogValue());
            String string = builderBuildUpon2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            builderBuildUpon.appendQueryParameter("url", string);
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            SmartRouter.buildRoute(context, string2).open();
            return;
        }
        if (C015S.LIZ() && (context instanceof AppCompatActivity)) {
            if (ABManager.getInstance().getBooleanValue(true, "feed_player_feedback_enable_kmp", 31744, false)) {
                PlayerFeedbackKmpDialogFragment playerFeedbackKmpDialogFragment = (PlayerFeedbackKmpDialogFragment) this.c.getValue();
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                playerFeedbackKmpDialogFragment.show(supportFragmentManager);
                return;
            }
            PlayerFeedbackDialogFragment playerFeedbackDialogFragment = (PlayerFeedbackDialogFragment) this.b.getValue();
            FragmentManager supportFragmentManager2 = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            playerFeedbackDialogFragment.show(supportFragmentManager2);
            return;
        }
        HomeLaunchServiceImpl.createHomeLaunchServicebyMonsterPlugin(false).videoFeedbackAction();
        Bundle bundle = sharePackage.getExtras().getBundle("play_feed_back_params");
        if (bundle != null) {
            setKeySet = bundle.keySet();
        } else {
            setKeySet = null;
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4(strLIZ);
        c1440650nU4.LIZLLL("awemeID", this.a.getAid());
        if (setKeySet != null) {
            for (String str3 : setKeySet) {
                c1440650nU4.LIZLLL(str3, bundle.getString(str3, ""));
            }
        }
        SmartRouter.buildRoute(context, c1440650nU4.LJ()).open();
    }
}
