package kotlin.jvm.internal;

import X.C1DRC;
import X.C693502gU;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationWindow;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidgetNB;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountDownMusicPlayer;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.musicprovider.network.MainThreadMusicDownloadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class ALambdaS190S0101000_48 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(ImPushNotificationWidgetNB imPushNotificationWidgetNB, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = imPushNotificationWidgetNB;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS190S0101000_48 aLambdaS190S0101000_48) throws JSONException {
        ((ImPushNotificationWidget) aLambdaS190S0101000_48.l0).doEnterCurrentConversation(aLambdaS190S0101000_48.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS190S0101000_48 aLambdaS190S0101000_48) {
        ((MainThreadMusicDownloadListener) aLambdaS190S0101000_48.l0).LIZ.onProgress(aLambdaS190S0101000_48.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS190S0101000_48 aLambdaS190S0101000_48) {
        ((ImPushNotificationWidgetNB) aLambdaS190S0101000_48.l0).doEnterCurrentConversation(aLambdaS190S0101000_48.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS190S0101000_48 aLambdaS190S0101000_48) throws JSONException {
        SocialNotificationContent socialNotificationContent = ((PromoteFollowInnerPushWidgetNB) aLambdaS190S0101000_48.l0).a;
        if (socialNotificationContent != null) {
            socialNotificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS190S0101000_48 aLambdaS190S0101000_48) {
        C1DRC c1drc = ((CountDownMusicPlayer) aLambdaS190S0101000_48.l0).LJI;
        if (c1drc != null) {
            c1drc.LIZ(aLambdaS190S0101000_48.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS190S0101000_48 aLambdaS190S0101000_48) throws JSONException {
        SocialNotificationContent socialNotificationContent = ((SocialInnerPushWidgetNB) aLambdaS190S0101000_48.l0).c;
        if (socialNotificationContent != null) {
            socialNotificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS190S0101000_48 aLambdaS190S0101000_48) {
        C693502gU.LIZ("IMGuessFacialFragment-updateProgress", new ALambdaS186S0101000_42(aLambdaS190S0101000_48.i1, (IMGuessFacialFragment) aLambdaS190S0101000_48.l0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS190S0101000_48 aLambdaS190S0101000_48) throws JSONException {
        NotificationContent notificationContent = ((ImPushNotificationWidget) aLambdaS190S0101000_48.l0).mCurrNotificationContent;
        if (notificationContent != null) {
            notificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
        }
        ImPushNotificationWidget.logInnerPushEvent$default((ImPushNotificationWidget) aLambdaS190S0101000_48.l0, "click", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS190S0101000_48 aLambdaS190S0101000_48) {
        NotificationContent notificationContent = ((ImPushNotificationWidgetNB) aLambdaS190S0101000_48.l0).a;
        if (notificationContent != null) {
            notificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
        }
        ((ImPushNotificationWidgetNB) aLambdaS190S0101000_48.l0).logInnerPushEvent("click", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS190S0101000_48 aLambdaS190S0101000_48) {
        NotificationContent notificationContent = ((NotificationWindow) aLambdaS190S0101000_48.l0).c;
        if (notificationContent != null) {
            notificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
        }
        ((NotificationWindow) aLambdaS190S0101000_48.l0).LIZIZ("click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS190S0101000_48 aLambdaS190S0101000_48) throws JSONException {
        SocialNotificationContent socialNotificationContent = ((PromoteFollowInnerPushWidget) aLambdaS190S0101000_48.l0).mCurrNotificationContent;
        if (socialNotificationContent != null) {
            socialNotificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
        }
        ((PromoteFollowInnerPushWidget) aLambdaS190S0101000_48.l0).logInnerPushEvent("click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS190S0101000_48 aLambdaS190S0101000_48) throws JSONException {
        SocialInnerPushWidgetNB socialInnerPushWidgetNB = (SocialInnerPushWidgetNB) aLambdaS190S0101000_48.l0;
        SocialNotificationContent socialNotificationContent = socialInnerPushWidgetNB.c;
        if (socialNotificationContent != null) {
            socialNotificationContent.enterCurrentConversation(aLambdaS190S0101000_48.i1);
            IMProxy.get().getContactService().LJJJJZI(socialNotificationContent.getFromUserId(), socialNotificationContent.getFromSecUid(), "inner_push", true, new ALambdaS922S0100000_38(socialInnerPushWidgetNB, 909));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(ImPushNotificationWidget imPushNotificationWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = imPushNotificationWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(IMGuessFacialFragment iMGuessFacialFragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iMGuessFacialFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(SocialInnerPushWidgetNB socialInnerPushWidgetNB, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = socialInnerPushWidgetNB;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(PromoteFollowInnerPushWidgetNB promoteFollowInnerPushWidgetNB, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = promoteFollowInnerPushWidgetNB;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(CountDownMusicPlayer countDownMusicPlayer, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = countDownMusicPlayer;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(MainThreadMusicDownloadListener mainThreadMusicDownloadListener, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = mainThreadMusicDownloadListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(NotificationWindow notificationWindow, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = notificationWindow;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S0101000_48(PromoteFollowInnerPushWidget promoteFollowInnerPushWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = promoteFollowInnerPushWidget;
        this.i1 = i;
    }
}
