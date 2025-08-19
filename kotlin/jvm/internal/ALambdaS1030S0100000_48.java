package kotlin.jvm.internal;

import X.C0FEA;
import X.C0FF8;
import X.C0LKR;
import X.C116P;
import X.C1382170lxk;
import X.C1733930v76;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1744080vNT;
import X.C1754620veT;
import X.C1847660y4X;
import X.C2245971Coi;
import X.C580930Mjg;
import X.InterfaceC205053155k;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeBanner;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayBannerWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes.HolidayWishPushWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeSocialInnerPushWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.streakremind.StreakRemindInnerPushWidget;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.banner.widget.GeneralInnerPushWidgetNB;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.music.uipack.panel.VerticalMusicPanelNewStructureView;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectSearchFragment;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.MateDontSharePermissionPresenter;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public class ALambdaS1030S0100000_48 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(FamiliarShakeBanner familiarShakeBanner, int i) {
        super(3);
        this.$t = i;
        this.l0 = familiarShakeBanner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(ImPushNotificationWidgetNB imPushNotificationWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = imPushNotificationWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = friendActiveNotificationWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = friendOnlineColdLaunchNotificationWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(LivePlatformNotificationWidget livePlatformNotificationWidget, int i) {
        super(3);
        this.$t = i;
        this.l0 = livePlatformNotificationWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(STFinishNoticeBannerNB sTFinishNoticeBannerNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = sTFinishNoticeBannerNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(QRCodeSocialInnerPushWidgetNB qRCodeSocialInnerPushWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = qRCodeSocialInnerPushWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(VerticalMusicPanelNewStructureView verticalMusicPanelNewStructureView, int i) {
        super(3);
        this.$t = i;
        this.l0 = verticalMusicPanelNewStructureView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(UserSelectSearchFragment userSelectSearchFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = userSelectSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(FriendsDontSharePermissionPresenter friendsDontSharePermissionPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = friendsDontSharePermissionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(SocialInnerPushWidgetNB socialInnerPushWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = socialInnerPushWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1030S0100000_48(Function0 function0, Function0<Unit> function02) {
        super(3);
        this.$t = function02;
        this.l0 = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2, obj3);
            case 24:
                return invoke$24(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2, obj3);
            case 26:
                return invoke$26(this, obj, obj2, obj3);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2, obj3);
            case 28:
                return invoke$28(this, obj, obj2, obj3);
            case 29:
                return invoke$29(this, obj, obj2, obj3);
            case 30:
                return invoke$30(this, obj, obj2, obj3);
            case 31:
                return invoke$31(this, obj, obj2, obj3);
            case 32:
                return invoke$32(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(EffectGameDialogFragment effectGameDialogFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = effectGameDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(StreakRemindInnerPushWidget streakRemindInnerPushWidget, int i) {
        super(3);
        this.$t = i;
        this.l0 = streakRemindInnerPushWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(MateDontSharePermissionPresenter mateDontSharePermissionPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = mateDontSharePermissionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(BirthDayBannerWidgetNB birthDayBannerWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = birthDayBannerWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(GeneralInnerPushWidgetNB generalInnerPushWidgetNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = generalInnerPushWidgetNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(PublishPermissionDialog publishPermissionDialog, int i) {
        super(3);
        this.$t = i;
        this.l0 = publishPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(InfiniVoiceCloneComponent infiniVoiceCloneComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniVoiceCloneComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1030S0100000_48(HolidayWishPushWidget holidayWishPushWidget, int i) {
        super(3);
        this.$t = i;
        this.l0 = holidayWishPushWidget;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((GeneralInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).openAction1Schema();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((GeneralInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).openAction1Schema();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((GeneralInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).openAction1Schema();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((GeneralInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).openAction1Schema();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((GeneralInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).openAction1Schema();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((FamiliarShakeBanner) aLambdaS1030S0100000_48.l0).getMRootViewClickListener().invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        STFinishNoticeBannerNB sTFinishNoticeBannerNB = (STFinishNoticeBannerNB) aLambdaS1030S0100000_48.l0;
        BaseBannerView.dismiss$default(sTFinishNoticeBannerNB, false, false, new ALambdaS573S0200000_48(sTFinishNoticeBannerNB, (View) obj, 46), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        ((VerticalMusicPanelNewStructureView) aLambdaS1030S0100000_48.l0).LJJL(((Number) obj).intValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        ((SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).getMRootViewClickListener().invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB = (FriendActiveNotificationWidgetNB) aLambdaS1030S0100000_48.l0;
        boolean z = friendActiveNotificationWidgetNB.g;
        boolean z2 = friendActiveNotificationWidgetNB.h;
        FriendActiveNotificationWidgetNB.LIZJ(friendActiveNotificationWidgetNB, z2, z, false, (View) obj2, (View) obj, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB = (FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS1030S0100000_48.l0;
        friendOnlineColdLaunchNotificationWidgetNB.LIZ((View) obj2, (View) obj, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        String fromSecUid;
        View view = (View) obj;
        View view2 = (View) obj2;
        HolidayWishPushWidget holidayWishPushWidget = (HolidayWishPushWidget) aLambdaS1030S0100000_48.l0;
        holidayWishPushWidget.getClass();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        ScenarioSayHelloContent scenarioSayHelloContent = holidayWishPushWidget.a;
        if (scenarioSayHelloContent != null) {
            fromSecUid = scenarioSayHelloContent.getFromSecUid();
        } else {
            fromSecUid = null;
        }
        c0ff8.LIZ.LIZIZ = fromSecUid;
        c0ff8.LIZ.LJ = "HolidayWishPushWidget";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS270S0300000_48(holidayWishPushWidget, view, view2, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((LivePlatformNotificationWidget) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((LivePlatformNotificationWidget) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        String errorMsg = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((Function0) aLambdaS1030S0100000_48.l0).invoke();
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LJIIIIZZ(1, jLongValue, iIntValue, "loki", "click_delete_btn", errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((ImPushNotificationWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((ImPushNotificationWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((FriendActiveNotificationWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        Integer num;
        String url = (String) obj;
        SpannableStringBuilder text = (SpannableStringBuilder) obj2;
        Integer num2 = (Integer) obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(text, "text");
        if (num2 == null) {
            num = null;
        } else {
            num = 10;
        }
        BaseBannerViewNormative.setTitleChatIcon$default((FriendActiveNotificationWidgetNB) aLambdaS1030S0100000_48.l0, text, url, 0, num2, num, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z5 = false;
        if (target instanceof RecyclerView) {
            if (fFloatValue < 0.0f && target.canScrollVertically(-1)) {
                z = true;
            } else {
                z = false;
            }
            if (fFloatValue > 0.0f && target.canScrollVertically(1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            EffectGameDialogFragment effectGameDialogFragment = (EffectGameDialogFragment) aLambdaS1030S0100000_48.l0;
            if (effectGameDialogFragment.segmentListOffset == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i = effectGameDialogFragment.bottomState;
            if (i != 1 && i != 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((z || z2 || !z3) && z4) {
                z5 = true;
            }
        }
        return Boolean.valueOf(z5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        boolean zCanReply;
        View view = (View) obj;
        View view2 = (View) obj2;
        SocialInnerPushWidgetNB socialInnerPushWidgetNB = (SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0;
        if (socialInnerPushWidgetNB.e != null) {
            if (socialInnerPushWidgetNB.getReplaceLight()) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null || (currentActivity = ActivityStack.getTopActivity()) != null) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "aweme://notification");
                    smartRouteBuildRoute.withParam("from_where", 64);
                    smartRouteBuildRoute.open();
                }
            } else {
                ((SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).LIZ(view, view2, 10);
            }
        } else {
            SocialNotificationContent socialNotificationContent = socialInnerPushWidgetNB.c;
            if (socialNotificationContent != null) {
                zCanReply = socialNotificationContent.canReply();
            } else {
                zCanReply = false;
            }
            if (zCanReply) {
                ((SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).LIZ(null, null, 6);
            } else {
                SocialInnerPushWidgetNB socialInnerPushWidgetNB2 = (SocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0;
                int i = socialInnerPushWidgetNB2.d;
                if (i == 12) {
                    socialInnerPushWidgetNB2.LIZ(view, null, 9);
                } else if (i == 22) {
                    socialInnerPushWidgetNB2.LIZ(null, null, 13);
                } else {
                    socialInnerPushWidgetNB2.LIZ(null, null, 7);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        String name;
        long jLongValue = ((Number) obj).longValue();
        String errorMsg = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Effect effect = ((InfiniVoiceCloneComponent) aLambdaS1030S0100000_48.l0).q;
        if (effect != null && (name = effect.getName()) != null && StringsKt__StringsJVMKt.startsWith$default(name, "我的声音", false, 2, null)) {
            ((InfiniVoiceCloneComponent) aLambdaS1030S0100000_48.l0).r++;
        }
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) aLambdaS1030S0100000_48.l0;
        infiniVoiceCloneComponent.l = null;
        infiniVoiceCloneComponent.n = null;
        infiniVoiceCloneComponent.o = null;
        infiniVoiceCloneComponent.p = null;
        infiniVoiceCloneComponent.q = null;
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LJIIIIZZ(1, jLongValue, iIntValue, "loki", "click_record_again_btn", errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        String innerPushEnterFrom;
        View view = (View) obj;
        View view2 = (View) obj2;
        long leftShowTime = ((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).getLeftShowTime();
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).b);
        c1735060v8v.LJ(((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).d);
        c1735060v8v.LJIILIIL(((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).f);
        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
        if (imMainProxy == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null) {
            innerPushEnterFrom = "others";
        }
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", innerPushEnterFrom, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", ((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).getPushType())), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", ((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).getPushType())), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
        if (leftShowTime > ImLightFriendActivePushAniTimeSetting.LIZ()) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            c1735060v8v.LIZIZ(new C1737590vD0(view, view2));
            C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
            ViewGroup rootBannerView = ((StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0).getRootBannerView();
            if (rootBannerView != null) {
                C1744080vNT.LJI(rootBannerView, c1735050v8uLIZ, LinkScene.INNER_PUSH);
            }
            lightInteractionService.LIZJ(c1735050v8uLIZ);
        } else {
            StreakRemindInnerPushWidget streakRemindInnerPushWidget = (StreakRemindInnerPushWidget) aLambdaS1030S0100000_48.l0;
            BaseBannerView.dismiss$default(streakRemindInnerPushWidget, false, false, new ALambdaS573S0200000_48(c1735060v8v, streakRemindInnerPushWidget, 50), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$26(kotlin.jvm.internal.ALambdaS1030S0100000_48 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            java.util.List r5 = (java.util.List) r5
            java.util.List r6 = (java.util.List) r6
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            java.lang.String r0 = "selectUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "unselectUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r1 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r1
            r0 = 1
            r1.dontSharePermissionChanged = r0
            java.util.List<java.lang.String> r0 = r1.mDontShareSelectUidList
            r0.clear()
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r0 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r0
            java.util.List<java.lang.String> r0 = r0.mDontShareSelectUidList
            r0.addAll(r5)
            java.lang.Object r3 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r3 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r3
            boolean r0 = r5.isEmpty()
            r2 = 164(0xa4, float:2.3E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r0 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r0
            int r0 = r0.mSelectedPermission
            if (r0 == r1) goto L7c
            if (r0 != r2) goto L58
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJJ()
            if (r0 != 0) goto L7c
            r2 = 163(0xa3, float:2.28E-43)
        L4a:
            r3.mSelectedPermission = r2
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r1 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r1
            java.lang.String r0 = "click_confirm"
            r1.handleSelection(r0)
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L58:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            android.content.Context r0 = r0.getApplicationContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131848151(0x7f116bd7, float:1.93298E38)
            java.lang.String r0 = r1.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
            r0.show()
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r0 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r0
            r0.dismissSafely()
            goto L55
        L7c:
            r2 = 2
            goto L4a
        L7e:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.privacy.PublishPermissionDialog r0 = (com.ss.android.ugc.aweme.privacy.PublishPermissionDialog) r0
            boolean r0 = r0.useMateDontSharePermission()
            if (r0 != 0) goto L4a
            r2 = 146(0x92, float:2.05E-43)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1030S0100000_48.invoke$26(kotlin.jvm.internal.ALambdaS1030S0100000_48, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS1030S0100000_48 r10, java.lang.Object r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r3 = r13.booleanValue()
            java.lang.Object r5 = r10.l0
            com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectSearchFragment r5 = (com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectSearchFragment) r5
            X.1DC4 r4 = r5.e
            if (r4 == 0) goto L47
            com.ss.android.ugc.aweme.privacy.model.CommonPanelParams r0 = r4.e
            kotlin.jvm.functions.Function5 r6 = r0.getSelfCheck()
            r2 = 0
            if (r6 == 0) goto L4c
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r4.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.profile.model.User
            if (r0 == 0) goto L4a
            r8 = r12
        L2d:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            com.ss.android.ugc.aweme.privacy.model.CommonPanelParams r0 = r4.e
            java.util.List r10 = r0.getLastSelectList()
            java.util.List r11 = r4.dl1()
            java.lang.Object r0 = r6.invoke(r7, r8, r9, r10, r11)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4c
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            r8 = r2
            goto L2d
        L4c:
            if (r3 != 0) goto L6e
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.profile.model.User
            if (r0 == 0) goto L55
            r2 = r12
            com.ss.android.ugc.aweme.profile.model.User r2 = (com.ss.android.ugc.aweme.profile.model.User) r2
        L55:
            r4.el1(r2, r3)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Boolean, java.lang.Object>> r2 = r4.j
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1.<init>(r0, r12)
            r2.setValue(r1)
            com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectAdapter r0 = r5.uV()
            r0.notifyDataSetChanged()
            goto L47
        L6e:
            com.ss.android.ugc.aweme.privacy.model.CommonPanelParams r0 = r4.e
            kotlin.jvm.functions.Function5 r0 = r0.getSelfCheck()
            if (r0 != 0) goto L94
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r4.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            com.ss.android.ugc.aweme.privacy.model.CommonPanelParams r0 = r4.e
            int r0 = r0.getMaxSelectSize()
            if (r1 < r0) goto L94
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "已达最高人数上限，无法勾选"
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            goto L47
        L94:
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.profile.model.User
            if (r0 == 0) goto L9b
            r2 = r12
            com.ss.android.ugc.aweme.profile.model.User r2 = (com.ss.android.ugc.aweme.profile.model.User) r2
        L9b:
            r4.el1(r2, r3)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Boolean, java.lang.Object>> r2 = r4.j
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1.<init>(r0, r12)
            r2.setValue(r1)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1030S0100000_48.invoke$27(kotlin.jvm.internal.ALambdaS1030S0100000_48, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.ALambdaS1030S0100000_48 r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            java.util.List r2 = (java.util.List) r2
            java.util.List r3 = (java.util.List) r3
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            java.lang.String r0 = "selectUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "unselectUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r3 = r1.l0
            com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter r3 = (com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter) r3
            r3.LJ()
            com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel r0 = r3.LJ()
            if (r0 == 0) goto L23
            r0.Zk1(r2)
        L23:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L95
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L57
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.FRIEND_AND_DONT_SHARE
            int r1 = r0.getValue()
            if (r2 == 0) goto L57
            int r0 = r2.intValue()
            if (r0 != r1) goto L57
            r1 = 2
        L48:
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L51
            r0.Yk1(r1)
        L51:
            r3.LIZLLL()
        L54:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L78
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L78
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE_AND_DONT_SHARE
            int r1 = r0.getValue()
            if (r2 == 0) goto L78
            int r0 = r2.intValue()
            if (r0 != r1) goto L78
            r1 = 163(0xa3, float:2.28E-43)
            goto L48
        L78:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            android.content.Context r0 = r0.getApplicationContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131848151(0x7f116bd7, float:1.93298E38)
            java.lang.String r0 = r1.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
            r0.show()
            goto L54
        L95:
            X.1DAR r0 = r3.LIZIZ
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = r0.LIZIZ
            int r1 = r0.getValue()
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1030S0100000_48.invoke$28(kotlin.jvm.internal.ALambdaS1030S0100000_48, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.ALambdaS1030S0100000_48 r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            java.util.List r2 = (java.util.List) r2
            java.util.List r3 = (java.util.List) r3
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            java.lang.String r0 = "selectUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "unselectUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r3 = r1.l0
            com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.MateDontSharePermissionPresenter r3 = (com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.MateDontSharePermissionPresenter) r3
            r3.getClass()
            com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel r0 = r3.LJ()
            if (r0 == 0) goto L23
            r0.Zk1(r2)
        L23:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L9d
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L57
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.FRIEND_AND_DONT_SHARE
            int r1 = r0.getValue()
            if (r2 == 0) goto L57
            int r0 = r2.intValue()
            if (r0 != r1) goto L57
        L47:
            r1 = 2
        L48:
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L51
            r0.Yk1(r1)
        L51:
            r3.LIZLLL()
        L54:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L57:
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L80
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L80
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE_AND_DONT_SHARE
            int r1 = r0.getValue()
            if (r2 == 0) goto L80
            int r0 = r2.intValue()
            if (r0 != r1) goto L80
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJJ()
            if (r0 != 0) goto L47
            r1 = 163(0xa3, float:2.28E-43)
            goto L48
        L80:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            android.content.Context r0 = r0.getApplicationContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131848151(0x7f116bd7, float:1.93298E38)
            java.lang.String r0 = r1.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
            r0.show()
            goto L54
        L9d:
            X.1DAR r0 = r3.LIZIZ
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = r0.LIZIZ
            int r1 = r0.getValue()
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1030S0100000_48.invoke$29(kotlin.jvm.internal.ALambdaS1030S0100000_48, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        SocialNotificationContent socialNotificationContent;
        String fromUserId;
        String fromUserId2;
        String fromUserId3;
        String fromSecUid;
        String fromUserId4;
        String fromSecUid2;
        final View view = (View) obj;
        final View view2 = (View) obj3;
        if ((view instanceof DuxTextView) && (view2 instanceof DuxTextView)) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) view;
            CharSequence text = appCompatTextView.getText();
            String fromUserId5 = null;
            if (Intrinsics.areEqual(text, C0FEA.LIZ(R.string.__res_0x7f113fec))) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC205053155k follow = platformAbility.getFollow();
                SocialNotificationContent socialNotificationContent2 = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a;
                if (socialNotificationContent2 != null) {
                    fromUserId4 = socialNotificationContent2.getFromUserId();
                } else {
                    fromUserId4 = null;
                }
                SocialNotificationContent socialNotificationContent3 = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a;
                if (socialNotificationContent3 != null) {
                    fromSecUid2 = socialNotificationContent3.getFromSecUid();
                } else {
                    fromSecUid2 = null;
                }
                platformAbility.getRelation().LJJJJZ();
                platformAbility.getRelation().LJIL();
                final QRCodeSocialInnerPushWidgetNB qRCodeSocialInnerPushWidgetNB = (QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0;
                follow.LIZ(fromUserId4, fromSecUid2, 1, 35, -1, 1, null, new C116P() { // from class: X.1CnO
                    @Override // X.C116P
                    public final void LIZIZ(String str) {
                    }

                    @Override // X.C116P
                    public final void LIZ() {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff1), 0).show();
                        ((TextView) view).setText(C0FEA.LIZ(R.string.__res_0x7f113fff));
                        ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(qRCodeSocialInnerPushWidgetNB.getContext(), R.color.__res_0x7f060192));
                    }

                    @Override // X.C116P
                    public final void LIZJ() {
                        String fromUserId6;
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff2), 0).show();
                        ((TextView) view2).setText(C0FEA.LIZ(R.string.__res_0x7f1146c9));
                        EntryLightInteractionConf entryLightInteractionConf = qRCodeSocialInnerPushWidgetNB.b;
                        if (entryLightInteractionConf != null) {
                            TextView textView = (TextView) view;
                            textView.setText(LightInteractionService.LIZIZ.LJIIIZ(entryLightInteractionConf, textView.getLineHeight()));
                            Lazy lazy = IMSendMessageLinkUtils.LIZ;
                            View view3 = view;
                            SocialNotificationContent socialNotificationContent4 = qRCodeSocialInnerPushWidgetNB.a;
                            if (socialNotificationContent4 != null) {
                                fromUserId6 = socialNotificationContent4.getFromUserId();
                            } else {
                                fromUserId6 = null;
                            }
                            IMSendMessageLinkUtils.LIZIZ(view3, fromUserId6);
                            qRCodeSocialInnerPushWidgetNB.resetWindowTimer();
                            return;
                        }
                        ((TextView) view).setText(C0FEA.LIZ(R.string.__res_0x7f113ffe));
                        ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(qRCodeSocialInnerPushWidgetNB.getContext(), R.color.__res_0x7f060192));
                    }

                    @Override // X.C116P
                    public final void onFailed(Exception exc) {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff0), 0).show();
                    }
                });
                SocialNotificationContent socialNotificationContent4 = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a;
                if (socialNotificationContent4 != null) {
                    fromUserId5 = socialNotificationContent4.getFromUserId();
                }
                FollowUserEvent followUserEvent = new FollowUserEvent("follow");
                followUserEvent.LIZJ = "qr_code_detail";
                followUserEvent.LJJLI = "scan_follow_back_push";
                followUserEvent.LJJJLL = fromUserId5;
                followUserEvent.LLFII = fromUserId5;
                followUserEvent.post();
            } else if (Intrinsics.areEqual(text, LightInteractionService.LIZIZ.LJIIIZ(((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).b, appCompatTextView.getLineHeight())) && (socialNotificationContent = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a) != null && (fromUserId = socialNotificationContent.getFromUserId()) != null && fromUserId.length() != 0 && ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).b != null) {
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).b);
                SocialNotificationContent socialNotificationContent5 = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a;
                if (socialNotificationContent5 != null) {
                    fromUserId2 = socialNotificationContent5.getFromUserId();
                } else {
                    fromUserId2 = null;
                }
                c1735060v8v.LJIILIIL(fromUserId2);
                c1735060v8v.LJI(new C1734970v8m("click_inner_push", "qr_code_detail", 4));
                C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                Lazy lazy = IMSendMessageLinkUtils.LIZ;
                IMSendMessageLinkUtils.LIZ(view, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                LightInteractionService.LIZIZ.LIZJ(c1735050v8uLIZ);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                StartNodeInfo startNodeInfo = new StartNodeInfo();
                startNodeInfo.setType("inner_push");
                btmSDK.externalEvoke(startNodeInfo);
                IImConversationService conversationService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService();
                Context context = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).getContext();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                SocialNotificationContent socialNotificationContent6 = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a;
                if (socialNotificationContent6 != null) {
                    fromUserId3 = socialNotificationContent6.getFromUserId();
                } else {
                    fromUserId3 = null;
                }
                c0lkr.LIZIZ = fromUserId3;
                SocialNotificationContent socialNotificationContent7 = ((QRCodeSocialInnerPushWidgetNB) aLambdaS1030S0100000_48.l0).a;
                if (socialNotificationContent7 != null) {
                    fromSecUid = socialNotificationContent7.getFromSecUid();
                } else {
                    fromSecUid = null;
                }
                c0lkr.LIZJ = fromSecUid;
                c0lkr.LJI = "qr_code_detail";
                c0lkr.LJII = "scan_follow_back_push";
                conversationService.LJIILL(context, c0lkr.LIZ(), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1030S0100000_48 aLambdaS1030S0100000_48, Object obj, Object obj2, Object obj3) {
        String secUid;
        String uid;
        String secUid2;
        String uid2;
        String str;
        String strLIZ;
        IMUser user;
        String fromSecUid;
        IMUser user2;
        IMUser user3;
        IMUser user4;
        IMUser user5;
        View view = (View) obj;
        View view2 = (View) obj2;
        final BirthDayBannerWidgetNB birthDayBannerWidgetNB = (BirthDayBannerWidgetNB) aLambdaS1030S0100000_48.l0;
        birthDayBannerWidgetNB.getClass();
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        BirthDayWishPushContent birthDayWishPushContent = birthDayBannerWidgetNB.a;
        String uid3 = null;
        if (birthDayWishPushContent != null && (user5 = birthDayWishPushContent.getUser()) != null) {
            secUid = user5.getSecUid();
        } else {
            secUid = null;
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = lightInteractionService.LJIIIIZZ("birthday_wish", secUid);
        C1733930v76 c1733930v76 = C1733930v76.LIZ;
        BirthDayWishPushContent birthDayWishPushContent2 = birthDayBannerWidgetNB.a;
        if (birthDayWishPushContent2 != null && (user4 = birthDayWishPushContent2.getUser()) != null) {
            uid = user4.getUid();
        } else {
            uid = null;
        }
        BirthDayWishPushContent birthDayWishPushContent3 = birthDayBannerWidgetNB.a;
        if (birthDayWishPushContent3 != null && (user3 = birthDayWishPushContent3.getUser()) != null) {
            secUid2 = user3.getSecUid();
        } else {
            secUid2 = null;
        }
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(entryLightInteractionConfLJIIIIZZ);
        BirthDayWishPushContent birthDayWishPushContent4 = birthDayBannerWidgetNB.a;
        if (birthDayWishPushContent4 != null && (user2 = birthDayWishPushContent4.getUser()) != null) {
            uid2 = user2.getUid();
        } else {
            uid2 = null;
        }
        c1735060v8v.LJIILIIL(uid2);
        c1735060v8v.LIZIZ(new C1737590vD0(view, view2));
        c1735060v8v.LJII(new C1382170lxk(true, 2));
        C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
        if (birthDayBannerWidgetNB.getEnableBirthdayEmoji()) {
            str = "click_inner_push_birthday_wishes";
        } else {
            str = "click_inner_push";
        }
        c1734970v8m.LIZ = str;
        if (!birthDayBannerWidgetNB.getEnableBirthdayEmoji()) {
            strLIZ = "message";
        } else {
            strLIZ = C2245971Coi.LIZ();
        }
        c1734970v8m.LIZIZ = strLIZ;
        c1734970v8m.LJ = "message";
        c1734970v8m.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "birthday_remind"));
        c1734970v8m.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "birthday_remind"));
        c1735060v8v.LJI(c1734970v8m);
        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
        c1733930v76.getClass();
        C1733930v76.LIZ(uid, secUid2, c1735050v8uLIZ);
        if (entryLightInteractionConfLJIIIIZZ != null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = "";
            BirthDayWishPushContent birthDayWishPushContent5 = birthDayBannerWidgetNB.a;
            if (birthDayWishPushContent5 != null) {
                fromSecUid = birthDayWishPushContent5.getFromSecUid();
            } else {
                fromSecUid = null;
            }
            c0ff8.LIZ.LIZIZ = fromSecUid;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
            Context context = birthDayBannerWidgetNB.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            birthDayBannerWidgetNB.getRootBannerView();
            C1847660y4X.LIZ(iMUserLJIILJJIL, context, C2245971Coi.LIZ(), AFLambdaS346S0000000_48.get$arr$(271));
        }
        C580930Mjg.LIZJ(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayBannerWidgetNB$clickBtn$3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(birthDayBannerWidgetNB, false, false, AFLambdaS346S0000000_48.get$arr$(272), 3, null);
            }
        }, ImLightFriendActivePushAniTimeSetting.LIZ());
        if (birthDayBannerWidgetNB.getEnableBirthdayEmoji()) {
            BirthDayWishPushContent birthDayWishPushContent6 = birthDayBannerWidgetNB.a;
            if (birthDayWishPushContent6 != null && (user = birthDayWishPushContent6.getUser()) != null) {
                uid3 = user.getUid();
            }
            C1733930v76.LIZJ(C1754620veT.LIZJ(uid3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS1030S0100000_48 r28, java.lang.Object r29, java.lang.Object r30, java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1030S0100000_48.invoke$3(kotlin.jvm.internal.ALambdaS1030S0100000_48, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
