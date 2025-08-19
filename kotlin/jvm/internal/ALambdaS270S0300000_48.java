package kotlin.jvm.internal;

import X.AbstractC2243321CkR;
import X.C094F;
import X.C0FEA;
import X.C0W1G;
import X.C112J;
import X.C12IG;
import X.C1382170lxk;
import X.C1695330u6q;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1D9D;
import X.C20848816bT;
import X.C2239081Cdb;
import X.C2242301Cin;
import X.C2243311CkQ;
import X.C2244351Cm6;
import X.C2245971Coi;
import X.C2247561CrH;
import X.C2249521CuR;
import X.C2249761Cup;
import X.C2249771Cuq;
import X.C2249781Cur;
import X.C2249791Cus;
import X.C2251331CxM;
import X.C2264901De9;
import X.C2264991DeI;
import X.C430450GnY;
import X.InterfaceC2239111Cde;
import X.InterfaceC2243171CkC;
import X.InterfaceC2243341CkT;
import X.InterfaceC2244381Cm9;
import X.InterfaceC677120QaR;
import Y.ACallableS4S2100000_19;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.android.ec.core.eztf.EZTFJsModule;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingInnerPushHandler;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse;
import com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.LoadingStatusCanCloseDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes.HolidayWishPushWidget;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.NoticePushExtra;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.notification.PushWithGestureDetectorLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.interaction.comment.presenter.CommentBottomAnimationPresenter;
import com.ss.android.ugc.aweme.invite.calling.DirectInviteNotificationWidget;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionResp;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.view.ServerPermissionAuthDialog;
import com.ss.android.ugc.aweme.music.model.RecentMusicData;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import com.ss.android.ugc.aweme.music.uipack.utils.RecentMusicHelper;
import com.ss.android.ugc.aweme.payment.ability.PaymentAdAuthenticationAbility;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastSceneIdOptEnableExperiment;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import com.ss.android.ugc.aweme.setting.search.SettingSearchManager;
import com.ss.android.ugc.aweme.setting.search.SettingSearchManager$mobSearch$1;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchState;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchViewModel;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateUserPanelV2;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.RouteType;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl;
import io.reactivex.disposables.Disposable;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ALambdaS270S0300000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS270S0300000_48(C1695330u6q c1695330u6q, C1695330u6q c1695330u6q2, PaymentAdAuthenticationAbility paymentAdAuthenticationAbility, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = c1695330u6q;
        this.l2 = c1695330u6q2;
        this.l0 = paymentAdAuthenticationAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(C2243311CkQ c2243311CkQ, AbstractC2243321CkR abstractC2243321CkR, C112J c112j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2243311CkQ;
        this.l2 = abstractC2243321CkR;
        this.l0 = c112j;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS270S0300000_48(androidx.fragment.app.Fragment r3, com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 2 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l0 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.l2 = r4
            r1.l1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS270S0300000_48.<init>(androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(Message message, TextWebLinkCardCellUI textWebLinkCardCellUI, C2249791Cus c2249791Cus, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l2 = textWebLinkCardCellUI;
        this.l1 = c2249791Cus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(Message message, TextWebLinkCardViewHolder textWebLinkCardViewHolder, C2249791Cus c2249791Cus, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l2 = textWebLinkCardViewHolder;
        this.l1 = c2249791Cus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(AnimationImageView animationImageView, CommentBottomAnimationPresenter commentBottomAnimationPresenter, CommentEmoji commentEmoji, int i) {
        super(1);
        this.$t = i;
        this.l0 = animationImageView;
        this.l2 = commentBottomAnimationPresenter;
        this.l1 = commentEmoji;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(TextWebLinkCardViewHolder textWebLinkCardViewHolder, C2249791Cus c2249791Cus, Message message, int i) {
        super(1);
        this.$t = i;
        this.l2 = textWebLinkCardViewHolder;
        this.l1 = c2249791Cus;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(FeedGuideShareBtnBizPresenter feedGuideShareBtnBizPresenter, Fragment fragment, FeedItemFragmentVM feedItemFragmentVM, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedGuideShareBtnBizPresenter;
        this.l1 = fragment;
        this.l0 = feedItemFragmentVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(PushWithGestureDetectorLayout pushWithGestureDetectorLayout, NoticePushMessage noticePushMessage, DirectInviteNotificationWidget directInviteNotificationWidget, int i) {
        super(1);
        this.$t = i;
        this.l1 = pushWithGestureDetectorLayout;
        this.l0 = noticePushMessage;
        this.l2 = directInviteNotificationWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS270S0300000_48(ServerPermissionAuthDialog serverPermissionAuthDialog, ServerPermissionAuthDialog serverPermissionAuthDialog2, Button button, List<MglServerPermissionAuthModel> list) {
        super(1);
        this.$t = list;
        this.l2 = serverPermissionAuthDialog;
        this.l0 = serverPermissionAuthDialog2;
        this.l1 = button;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(MusicBuzModel musicBuzModel, ImportMediaListView importMediaListView, MusicBuzModel musicBuzModel2, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicBuzModel;
        this.l2 = importMediaListView;
        this.l1 = musicBuzModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(User user, C430450GnY c430450GnY, CoCreateUserPanelV2 coCreateUserPanelV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = user;
        this.l1 = c430450GnY;
        this.l2 = coCreateUserPanelV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS270S0300000_48(Function2 function2, Function2<? super List<MusicBuzModel>, ? super Boolean, Unit> function22, List<RecentMusicData> list, RecentMusicHelper recentMusicHelper) {
        super(1);
        this.$t = recentMusicHelper;
        this.l0 = function2;
        this.l1 = function22;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(Ref.IntRef intRef, C0W1G c0w1g, SettingChatProtocolActivity settingChatProtocolActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = c0w1g;
        this.l2 = settingChatProtocolActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS270S0300000_48(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, ShoppingInnerPushHandler shoppingInnerPushHandler, InnerPushMessage innerPushMessage) {
        super(1);
        this.$t = innerPushMessage;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = shoppingInnerPushHandler;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        ((SocialInteractionInnerPushHandler) aLambdaS270S0300000_48.l2).LIZ((SocialNotificationContent) aLambdaS270S0300000_48.l1, (InnerPushMessage) aLambdaS270S0300000_48.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FlowBizServiceImpl flowBizServiceImpl = (FlowBizServiceImpl) aLambdaS270S0300000_48.l2;
        IMContact iMContact = (IMContact) aLambdaS270S0300000_48.l1;
        Function1 function1 = (Function1) aLambdaS270S0300000_48.l0;
        flowBizServiceImpl.getClass();
        FlowBizServiceImpl.LJJII(iMContact, function1, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FlowBizServiceImpl flowBizServiceImpl = (FlowBizServiceImpl) aLambdaS270S0300000_48.l2;
        IMContact iMContact = (IMContact) aLambdaS270S0300000_48.l1;
        Function1 function1 = (Function1) aLambdaS270S0300000_48.l0;
        flowBizServiceImpl.getClass();
        FlowBizServiceImpl.LJJII(iMContact, function1, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        C1D9D component = (C1D9D) obj;
        Intrinsics.checkNotNullParameter(component, "component");
        component.LIZIZ(((FeedGuideShareBtnBizPresenter) aLambdaS270S0300000_48.l2).getQContext(), (Fragment) aLambdaS270S0300000_48.l1, (FeedItemFragmentVM) aLambdaS270S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS270S0300000_48.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        ((ShoppingInnerPushHandler) aLambdaS270S0300000_48.l2).reportPushHandlerEvent(new CheckResult(true, "pigeon_delay_show"), ((InnerPushMessage) aLambdaS270S0300000_48.l0).getExtraStr());
        ((ShoppingInnerPushHandler) aLambdaS270S0300000_48.l2).showInnerPush((InnerPushMessage) aLambdaS270S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        List<String> list = OpenPlatformSchemaUtils.LIZ;
        OpenPlatformSchemaUtils.LIZJ((IMGameShareInviteContent) aLambdaS270S0300000_48.l2, "fail");
        ((LoadingStatusCanCloseDialog) aLambdaS270S0300000_48.l1).dismiss();
        DmtToast.makeNeutralToast((Activity) aLambdaS270S0300000_48.l0, C0FEA.LIZ(R.string.__res_0x7f1145a1)).show();
        IMLog.LIZJ("can not fetch inviteeRoleId and inviteeServerId from open platform");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        String str = (String) obj;
        if (str != null && str.length() > 0) {
            ((MusicBuzModel) aLambdaS270S0300000_48.l0).setLocalPath(str);
        }
        ((ImportMediaListView) aLambdaS270S0300000_48.l2).LJII(((MusicBuzModel) aLambdaS270S0300000_48.l0).getLocalPath(), (MusicBuzModel) aLambdaS270S0300000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        boolean z;
        List list = (List) obj;
        Function2 function2 = (Function2) aLambdaS270S0300000_48.l0;
        Intrinsics.checkNotNull(list);
        if (((List) aLambdaS270S0300000_48.l1).size() == 20) {
            z = true;
        } else {
            z = false;
        }
        function2.invoke(list, Boolean.valueOf(z));
        ((RecentMusicHelper) aLambdaS270S0300000_48.l2).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        boolean z;
        List list = (List) obj;
        Function2 function2 = (Function2) aLambdaS270S0300000_48.l0;
        Intrinsics.checkNotNull(list);
        if (((List) aLambdaS270S0300000_48.l1).size() == 20) {
            z = true;
        } else {
            z = false;
        }
        function2.invoke(list, Boolean.valueOf(z));
        ((RecentMusicHelper) aLambdaS270S0300000_48.l2).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS270S0300000_48.l1;
        SettingChatProtocolActivity settingChatProtocolActivity = (SettingChatProtocolActivity) aLambdaS270S0300000_48.l2;
        int i = -1;
        if (intRef.element == -1) {
            i = 1;
        }
        SettingChatProtocolActivity.a4(intRef, settingChatProtocolActivity, i, (C0W1G) aLambdaS270S0300000_48.l0);
        DmtToast.makeNegativeToast((SettingChatProtocolActivity) aLambdaS270S0300000_48.l2, R.string.__res_0x7f117d7f).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        ((User) aLambdaS270S0300000_48.l0).setRoleId(((Number) obj).intValue());
        UserSelectCallBack userSelectCallBack = ((C430450GnY) aLambdaS270S0300000_48.l1).e.getUserSelectCallBack();
        if (userSelectCallBack != null) {
            userSelectCallBack.onUserSelect(CollectionsKt__CollectionsKt.mutableListOf((User) aLambdaS270S0300000_48.l0));
        }
        ((CoCreateUserPanelV2) aLambdaS270S0300000_48.l2).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        BaseNotice baseNotice;
        SocialInteractionInnerPushHandler socialInteractionInnerPushHandler = (SocialInteractionInnerPushHandler) aLambdaS270S0300000_48.l2;
        SocialNotificationContent socialNotificationContent = (SocialNotificationContent) aLambdaS270S0300000_48.l1;
        InnerPushMessage innerPushMessage = (InnerPushMessage) aLambdaS270S0300000_48.l0;
        List<BaseNotice> listLJJLIIIJLJLI = ((NoticeDetailResponse) obj).LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            baseNotice = listLJJLIIIJLJLI.get(0);
        } else {
            baseNotice = null;
        }
        socialInteractionInnerPushHandler.LIZ(socialNotificationContent, innerPushMessage, baseNotice);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        String strLJIIIIZZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InteractiveCFDiggTransmit interactiveCFDiggTransmit = (InteractiveCFDiggTransmit) aLambdaS270S0300000_48.l2;
        C2242301Cin c2242301Cin = ((BaseNotice) aLambdaS270S0300000_48.l1).interactiveGeneralNoticeStruct;
        if (c2242301Cin != null) {
            strLJIIIIZZ = c2242301Cin.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        BaseNotice baseNotice = (BaseNotice) aLambdaS270S0300000_48.l1;
        Activity activity = (Activity) aLambdaS270S0300000_48.l0;
        interactiveCFDiggTransmit.getClass();
        SmartRoute smartRouteLJIIL = InteractiveCFDiggTransmit.LJIIL(zBooleanValue, strLJIIIIZZ, baseNotice, activity);
        ((InteractiveCFDiggTransmit) aLambdaS270S0300000_48.l2).LJIIJ((Activity) aLambdaS270S0300000_48.l0, smartRouteLJIIL, (BaseNotice) aLambdaS270S0300000_48.l1, null, RouteType.CELL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        String strLJIILJJIL;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InteractiveCFDiggTransmit interactiveCFDiggTransmit = (InteractiveCFDiggTransmit) aLambdaS270S0300000_48.l2;
        C2242301Cin c2242301Cin = ((BaseNotice) aLambdaS270S0300000_48.l1).interactiveGeneralNoticeStruct;
        if (c2242301Cin != null) {
            strLJIILJJIL = c2242301Cin.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        BaseNotice baseNotice = (BaseNotice) aLambdaS270S0300000_48.l1;
        Activity activity = (Activity) aLambdaS270S0300000_48.l0;
        interactiveCFDiggTransmit.getClass();
        SmartRoute smartRouteLJIIL = InteractiveCFDiggTransmit.LJIIL(zBooleanValue, strLJIILJJIL, baseNotice, activity);
        ((InteractiveCFDiggTransmit) aLambdaS270S0300000_48.l2).LJIIJ((Activity) aLambdaS270S0300000_48.l0, smartRouteLJIIL, (BaseNotice) aLambdaS270S0300000_48.l1, null, RouteType.COVER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextWebLinkCardViewHolder ??ylq webLinkCardInfo e = ");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        ((TextWebLinkCardCellUI) aLambdaS270S0300000_48.l2).updateCardView((C2249791Cus) aLambdaS270S0300000_48.l1, null, (Message) aLambdaS270S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextWebLinkCardViewHolder ??ylq webLinkCardInfo e = ");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        ((TextWebLinkCardViewHolder) aLambdaS270S0300000_48.l2).v4((C2249791Cus) aLambdaS270S0300000_48.l1, null, (Message) aLambdaS270S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        String strIesec_goods_detail;
        EZTFJsModule eZTFJsModule = (EZTFJsModule) obj;
        ((InterfaceC2239111Cde) aLambdaS270S0300000_48.l2).tag();
        if (Intrinsics.areEqual("iesec_goods_detail", "iesec_goods_detail")) {
            if (eZTFJsModule != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS270S0300000_48.l1);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                strIesec_goods_detail = eZTFJsModule.iesec_goods_detail(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (strIesec_goods_detail != null) {
                }
            }
            return Unit.INSTANCE;
        }
        strIesec_goods_detail = "";
        final String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strIesec_goods_detail);
        if (strTakeIfNotEmpty != null) {
            JSONObject jSONObject = (JSONObject) aLambdaS270S0300000_48.l1;
            final Function3 function3 = (Function3) aLambdaS270S0300000_48.l0;
            ECLogService.INSTANCE.tag("eztf").d("jsworker success");
            C2239081Cdb.LIZ.LIZIZ(jSONObject, new Function0<Unit>() { // from class: com.bytedance.android.ec.core.eztf.EZTFManager$executeJsScript$1$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    function3.invoke(strTakeIfNotEmpty, Boolean.TRUE, null);
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottom_comment_input_key_");
        sb.append(((AnimationImageView) aLambdaS270S0300000_48.l0).getId());
        LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream((InputStream) obj, StringBuilderCache.release(sb));
        final AnimationImageView animationImageView = (AnimationImageView) aLambdaS270S0300000_48.l0;
        final CommentBottomAnimationPresenter commentBottomAnimationPresenter = (CommentBottomAnimationPresenter) aLambdaS270S0300000_48.l2;
        final CommentEmoji commentEmoji = (CommentEmoji) aLambdaS270S0300000_48.l1;
        lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.1DUt
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj2) {
                animationImageView.setComposition((LottieComposition) obj2);
                commentBottomAnimationPresenter.V(commentEmoji);
                commentBottomAnimationPresenter.n = true;
                SocialLog.LIZ.LIZ("CommentBottomAnimationPresenter", "loadLottieFromAsset success");
            }
        });
        lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.1DUq
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj2) {
                SocialLog.LIZ.LIZLLL("CommentBottomAnimationPresenter", "loadLottieFromAsset failure");
            }
        });
        SocialLog.LIZ.LIZ("CommentBottomAnimationPresenter", "subscribe success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        Integer num;
        C2264901De9 builder = (C2264901De9) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZIZ = new WeakReference<>((Fragment) aLambdaS270S0300000_48.l0);
        builder.LIZLLL = new WeakReference<>(((CastControlComponent) aLambdaS270S0300000_48.l2).a.getActivityP());
        builder.LIZJ = new WeakReference<>(((CastControlComponent) aLambdaS270S0300000_48.l2).a.getContextP());
        final CastControlComponent castControlComponent = (CastControlComponent) aLambdaS270S0300000_48.l2;
        final Aweme aweme = (Aweme) aLambdaS270S0300000_48.l1;
        builder.LJIIIZ = new WeakReference<>(new C2264991DeI() { // from class: X.1Deg
            @Override // X.C2264991DeI
            public final void LIZIZ() {
            }

            @Override // X.C2264991DeI
            public final long LIZ() {
                return castControlComponent.a.feedPlayerContext().LJIILIIL().getCurrentPosition(aweme.getAid());
            }
        });
        builder.LJIIJ = false;
        int iIntValue = 109;
        builder.LJI = 109;
        if (CastSceneIdOptEnableExperiment.LIZ() && (num = (Integer) ((CastControlComponent) aLambdaS270S0300000_48.l2).l.LJIIIIZZ().getValue()) != null) {
            iIntValue = num.intValue();
        }
        builder.LJIIL = iIntValue;
        String eventType = ((CastControlComponent) aLambdaS270S0300000_48.l2).getEventType();
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        builder.LJ = eventType;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            final HolidayWishPushWidget holidayWishPushWidget = (HolidayWishPushWidget) aLambdaS270S0300000_48.l2;
            if (holidayWishPushWidget.b != null) {
                View view = (View) aLambdaS270S0300000_48.l1;
                View view2 = (View) aLambdaS270S0300000_48.l0;
                if (holidayWishPushWidget.getLeftShowTime() > ImLightFriendActivePushAniTimeSetting.LIZ()) {
                    LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LJFF(holidayWishPushWidget.b);
                    c1735060v8v.LJIILIIL(iMUser.getUid());
                    c1735060v8v.LJI(new C1734970v8m("click_inner_push", "message", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_type", "festival")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_type", "festival")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
                    c1735060v8v.LIZIZ(new C1737590vD0(view, view2));
                    c1735060v8v.LJII(new C1382170lxk(true, 2));
                    lightInteractionService.LIZJ(c1735060v8v.LIZ());
                    if (view != null) {
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes.HolidayWishPushWidget$sendLightMsg$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                BaseBannerView.dismiss$default(holidayWishPushWidget, false, false, AFLambdaS346S0000000_48.get$arr$(320), 3, null);
                            }
                        }, ImLightFriendActivePushAniTimeSetting.LIZ());
                    }
                } else {
                    BaseBannerView.dismiss$default(holidayWishPushWidget, false, false, new ALambdaS573S0200000_48(holidayWishPushWidget, iMUser, 43), 3, null);
                }
            } else {
                BaseBannerView.dismiss$default(holidayWishPushWidget, false, false, new ALambdaS137S1200000_8(holidayWishPushWidget, iMUser, C2245971Coi.LIZ(), 3), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        MglServerPermissionResp mglServerPermissionResp = (MglServerPermissionResp) obj;
        if (mglServerPermissionResp.getErrNo() != 0) {
            ServerPermissionAuthDialog serverPermissionAuthDialog = (ServerPermissionAuthDialog) aLambdaS270S0300000_48.l2;
            Context context = ((Button) aLambdaS270S0300000_48.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            serverPermissionAuthDialog.showToast(context, "授权失败");
            OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener = ((ServerPermissionAuthDialog) aLambdaS270S0300000_48.l2).eventListener;
            if (onMiniGameAuthorizeEventListener != null) {
                onMiniGameAuthorizeEventListener.onAuthorizeFail(3, mglServerPermissionResp.getErrMsg());
            }
        } else {
            ServerPermissionAuthDialog serverPermissionAuthDialog2 = (ServerPermissionAuthDialog) aLambdaS270S0300000_48.l2;
            Context context2 = ((Button) aLambdaS270S0300000_48.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            serverPermissionAuthDialog2.showToast(context2, "授权成功");
            List list = (List) aLambdaS270S0300000_48.l1;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = TuplesKt.to(((MglServerPermissionAuthModel) it.next()).getScope(), Boolean.TRUE);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener2 = ((ServerPermissionAuthDialog) aLambdaS270S0300000_48.l2).eventListener;
            if (onMiniGameAuthorizeEventListener2 != null) {
                onMiniGameAuthorizeEventListener2.onAuthorizeSuccess(true, linkedHashMap);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        int searchState;
        NextLiveData<SettingSearchState> nextLiveData;
        SettingSearchState value;
        List<InterfaceC2244381Cm9> list = (List) obj;
        SettingSearchManager settingSearchManager = (SettingSearchManager) aLambdaS270S0300000_48.l2;
        SettingSearchViewModel settingSearchViewModel = settingSearchManager.LJ;
        if (settingSearchViewModel != null && (nextLiveData = settingSearchViewModel.a) != null && (value = nextLiveData.getValue()) != null) {
            searchState = value.getSearchState();
        } else {
            searchState = 0;
        }
        DmtStatusView dmtStatusView = (DmtStatusView) aLambdaS270S0300000_48.l1;
        TextView textView = (TextView) aLambdaS270S0300000_48.l0;
        if (searchState != 2 && textView != null) {
            textView.setCursorVisible(true);
        }
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (CollectionUtils.isEmpty(list) && dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
        settingSearchManager.LIZLLL.setData(list);
        C2244351Cm6 c2244351Cm6 = settingSearchManager.LIZLLL;
        String str = settingSearchManager.LIZJ;
        c2244351Cm6.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2244351Cm6.x = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("显示的搜索词:");
        sb.append(settingSearchManager.LIZJ);
        C2251331CxM.LIZIZ(StringBuilderCache.release(sb));
        settingSearchManager.LJIIJ = list;
        String str2 = settingSearchManager.LIZJ;
        Job job = settingSearchManager.LJIIJJI;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(settingSearchManager.LJIIIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SettingSearchManager$mobSearch$1(settingSearchManager, str2, null), 2, null);
        jobLaunch$default.invokeOnCompletion(AFLambdaS365S0000000_12.get$arr$(682));
        settingSearchManager.LJIIJJI = jobLaunch$default;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        C094F c094f;
        C20848816bT c20848816bTLJIIIIZZ;
        Integer num;
        C2264901De9 builder = (C2264901De9) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZIZ = new WeakReference<>((Fragment) aLambdaS270S0300000_48.l1);
        builder.LIZLLL = new WeakReference<>(((CastControlComponent) aLambdaS270S0300000_48.l2).a.getActivityP());
        builder.LIZJ = new WeakReference<>(((CastControlComponent) aLambdaS270S0300000_48.l2).a.getContextP());
        int iIntValue = 109;
        builder.LJI = 109;
        if (CastSceneIdOptEnableExperiment.LIZ() && (c094f = ((CastControlComponent) aLambdaS270S0300000_48.l2).l) != null && (c20848816bTLJIIIIZZ = c094f.LJIIIIZZ()) != null && (num = (Integer) c20848816bTLJIIIIZZ.getValue()) != null) {
            iIntValue = num.intValue();
        }
        builder.LJIIL = iIntValue;
        final CastControlComponent castControlComponent = (CastControlComponent) aLambdaS270S0300000_48.l2;
        final Aweme aweme = (Aweme) aLambdaS270S0300000_48.l0;
        builder.LJIIIZ = new WeakReference<>(new C2264991DeI() { // from class: X.1Deh
            @Override // X.C2264991DeI
            public final void LIZIZ() {
            }

            @Override // X.C2264991DeI
            public final long LIZ() {
                return castControlComponent.a.feedPlayerContext().LJIILIIL().getCurrentPosition(aweme.getAid());
            }
        });
        String eventType = ((CastControlComponent) aLambdaS270S0300000_48.l2).getEventType();
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        builder.LJ = eventType;
        builder.LJIIJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        NoticePushExtra extra;
        String strValueOf;
        String strValueOf2;
        String gameRoomId;
        String gameId;
        String fromUid;
        String strValueOf3;
        NoticePushExtra extra2;
        String liveType;
        NoticePushExtra extra3;
        NoticePushExtra extra4;
        NoticePushExtra extra5;
        Long roomId;
        NoticePushExtra extra6;
        Long roomOwnerId;
        NoticePushExtra extra7;
        SmartRouter.buildRoute(((PushWithGestureDetectorLayout) aLambdaS270S0300000_48.l1).getContext(), ((NoticePushMessage) aLambdaS270S0300000_48.l0).getOpenUrl()).open();
        ((DirectInviteNotificationWidget) aLambdaS270S0300000_48.l2).LIZ(true);
        DirectInviteNotificationWidget directInviteNotificationWidget = (DirectInviteNotificationWidget) aLambdaS270S0300000_48.l2;
        NoticePushMessage noticePushMessage = directInviteNotificationWidget.q;
        String functionType = null;
        if (noticePushMessage != null) {
            extra = noticePushMessage.getExtra();
        } else {
            extra = null;
        }
        String strValueOf4 = "";
        if (extra == null) {
            strValueOf = "";
        } else {
            NoticePushMessage noticePushMessage2 = directInviteNotificationWidget.q;
            if (noticePushMessage2 != null && (extra7 = noticePushMessage2.getExtra()) != null) {
                roomOwnerId = extra7.getRoomOwnerId();
            } else {
                roomOwnerId = null;
            }
            strValueOf = String.valueOf(roomOwnerId);
        }
        NoticePushMessage noticePushMessage3 = directInviteNotificationWidget.q;
        if (noticePushMessage3 == null || noticePushMessage3.getExtra() == null) {
            strValueOf2 = "";
        } else {
            NoticePushMessage noticePushMessage4 = directInviteNotificationWidget.q;
            if (noticePushMessage4 != null && (extra6 = noticePushMessage4.getExtra()) != null) {
                roomId = extra6.getRoomId();
            } else {
                roomId = null;
            }
            strValueOf2 = String.valueOf(roomId);
        }
        NoticePushMessage noticePushMessage5 = directInviteNotificationWidget.q;
        if (noticePushMessage5 == null || noticePushMessage5.getExtra() == null) {
            gameRoomId = "";
        } else {
            NoticePushMessage noticePushMessage6 = directInviteNotificationWidget.q;
            if (noticePushMessage6 != null && (extra5 = noticePushMessage6.getExtra()) != null) {
                gameRoomId = extra5.getGameRoomId();
            } else {
                gameRoomId = null;
            }
        }
        NoticePushMessage noticePushMessage7 = directInviteNotificationWidget.q;
        if (noticePushMessage7 == null || noticePushMessage7.getExtra() == null) {
            gameId = "";
        } else {
            NoticePushMessage noticePushMessage8 = directInviteNotificationWidget.q;
            if (noticePushMessage8 != null && (extra4 = noticePushMessage8.getExtra()) != null) {
                gameId = extra4.getGameId();
            } else {
                gameId = null;
            }
        }
        NoticePushMessage noticePushMessage9 = directInviteNotificationWidget.q;
        if (noticePushMessage9 == null || (fromUid = noticePushMessage9.getFromUid()) == null) {
            fromUid = "";
        }
        NoticePushMessage noticePushMessage10 = directInviteNotificationWidget.q;
        if (noticePushMessage10 == null || noticePushMessage10.getExtra() == null) {
            strValueOf3 = "";
        } else {
            NoticePushMessage noticePushMessage11 = directInviteNotificationWidget.q;
            if (noticePushMessage11 != null && (extra3 = noticePushMessage11.getExtra()) != null) {
                liveType = extra3.getLiveType();
            } else {
                liveType = null;
            }
            strValueOf3 = String.valueOf(liveType);
        }
        NoticePushMessage noticePushMessage12 = directInviteNotificationWidget.q;
        if (noticePushMessage12 != null && noticePushMessage12.getExtra() != null) {
            NoticePushMessage noticePushMessage13 = directInviteNotificationWidget.q;
            if (noticePushMessage13 != null && (extra2 = noticePushMessage13.getExtra()) != null) {
                functionType = extra2.getFunctionType();
            }
            strValueOf4 = String.valueOf(functionType);
        }
        FamiliarInviteReportParam familiarInviteReportParam = new FamiliarInviteReportParam();
        familiarInviteReportParam.LIZJ = strValueOf;
        familiarInviteReportParam.LIZLLL = strValueOf2;
        familiarInviteReportParam.LJIJ = fromUid;
        Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
        familiarInviteReportParam.LJ = strValueOf3;
        Intrinsics.checkNotNullParameter(strValueOf4, "<set-?>");
        familiarInviteReportParam.LJFF = strValueOf4;
        if (!TextUtils.isEmpty(gameRoomId)) {
            familiarInviteReportParam.LIZ = "inner_calling_push";
            familiarInviteReportParam.LIZLLL = gameRoomId;
            familiarInviteReportParam.LJIJJLI = gameId;
            familiarInviteReportParam.LJIIIZ = "click";
            familiarInviteReportParam.LJIJ = fromUid;
            familiarInviteReportParam.LJI = strValueOf4;
            C2247561CrH.LIZJ(familiarInviteReportParam);
        } else {
            C2247561CrH.LIZJ(familiarInviteReportParam);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e1, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, r1.LIZ()) == false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS270S0300000_48 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS270S0300000_48.invoke$18(kotlin.jvm.internal.ALambdaS270S0300000_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1Ckf] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Ckd] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.1Cka] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        boolean z;
        boolean z2;
        C2243311CkQ c2243311CkQ;
        Integer num;
        InterfaceC2243341CkT build = (InterfaceC2243341CkT) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        String strLJIIIZ = ((C2243311CkQ) aLambdaS270S0300000_48.l1).LJIIIZ();
        String str = "";
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        build.setTitle(strLJIIIZ);
        String strLJ = ((C2243311CkQ) aLambdaS270S0300000_48.l1).LJ();
        if (strLJ != null) {
            str = strLJ;
        }
        build.setContent(str);
        if (((C2243311CkQ) aLambdaS270S0300000_48.l1).LJIIJ() == 0) {
            z = true;
        } else {
            z = false;
        }
        build.LJI(z);
        if (((C2243311CkQ) aLambdaS270S0300000_48.l1).LJFF() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        build.LIZ(z2);
        build.LJIIIIZZ(((C2243311CkQ) aLambdaS270S0300000_48.l1).LIZLLL());
        final AbstractC2243321CkR abstractC2243321CkR = (AbstractC2243321CkR) aLambdaS270S0300000_48.l2;
        build.LIZLLL(new InterfaceC677120QaR() { // from class: X.1Ckf
            @Override // X.InterfaceC677120QaR
            public final boolean LIZ(InterfaceC2243381CkX interfaceC2243381CkX, PopViewClickType clickType) {
                Intrinsics.checkNotNullParameter(interfaceC2243381CkX, "<unused var>");
                Intrinsics.checkNotNullParameter(clickType, "clickType");
                IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                if (iPizzaPopViewExtendServiceLJI != null) {
                    iPizzaPopViewExtendServiceLJI.LIZIZ(abstractC2243321CkR.c.LIZ, clickType);
                    return false;
                }
                return false;
            }
        });
        final AbstractC2243321CkR abstractC2243321CkR2 = (AbstractC2243321CkR) aLambdaS270S0300000_48.l2;
        final C112J c112j = (C112J) aLambdaS270S0300000_48.l0;
        build.LJFF(new InterfaceC2243171CkC() { // from class: X.1Ckd
            @Override // X.InterfaceC2243171CkC
            public final void LIZ(PopViewCloseType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AbstractC2243321CkR abstractC2243321CkR3 = abstractC2243321CkR2;
                IDynamicPopViewHandler iDynamicPopViewHandler = abstractC2243321CkR3.d;
                if (iDynamicPopViewHandler != null) {
                    iDynamicPopViewHandler.LLILLIZIL(new C2243481Ckh(c112j, abstractC2243321CkR3.b, null), it);
                }
                IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                if (iPizzaPopViewExtendServiceLJI != null) {
                    iPizzaPopViewExtendServiceLJI.LIZ(abstractC2243321CkR2.c.LIZ, it);
                }
            }
        });
        if (((C2243311CkQ) aLambdaS270S0300000_48.l1).LJIIL()) {
            String strLJI = ((C2243311CkQ) aLambdaS270S0300000_48.l1).LJI();
            if (strLJI != null) {
                build.LJII(strLJI, ((C2243311CkQ) aLambdaS270S0300000_48.l1).LJII());
            }
        } else {
            C2243311CkQ c2243311CkQ2 = (C2243311CkQ) aLambdaS270S0300000_48.l1;
            if (c2243311CkQ2.LJIIJ != null && c2243311CkQ2.LJII() != DynamicPopViewIconStyle.NO_ICON && (num = (c2243311CkQ = (C2243311CkQ) aLambdaS270S0300000_48.l1).LJIIJ) != null) {
                build.LJ(num.intValue(), c2243311CkQ.LJII());
            }
        }
        List<C12IG> listLIZJ = ((C2243311CkQ) aLambdaS270S0300000_48.l1).LIZJ();
        if (listLIZJ != null) {
            final AbstractC2243321CkR abstractC2243321CkR3 = (AbstractC2243321CkR) aLambdaS270S0300000_48.l2;
            final C112J c112j2 = (C112J) aLambdaS270S0300000_48.l0;
            for (final C12IG c12ig : listLIZJ) {
                DynamicPopViewDialogStyle dynamicPopViewDialogStyleLIZ = c12ig.LIZ();
                if (dynamicPopViewDialogStyleLIZ != null) {
                    int iLIZJ = c12ig.LIZJ();
                    String strLJ2 = c12ig.LJ();
                    if (strLJ2 != null) {
                        PopViewClickType popViewClickTypeLIZIZ = c12ig.LIZIZ();
                        abstractC2243321CkR3.getClass();
                        build.LIZIZ(dynamicPopViewDialogStyleLIZ, iLIZJ, strLJ2, popViewClickTypeLIZIZ, new InterfaceC677120QaR() { // from class: X.1Cka
                            @Override // X.InterfaceC677120QaR
                            public final boolean LIZ(InterfaceC2243381CkX pop, PopViewClickType clickType) {
                                Boolean boolValueOf;
                                String strLIZLLL;
                                String strLIZLLL2;
                                Intrinsics.checkNotNullParameter(pop, "pop");
                                Intrinsics.checkNotNullParameter(clickType, "clickType");
                                DynamicPopViewDialogStyle dynamicPopViewDialogStyleLIZ2 = c12ig.LIZ();
                                if (dynamicPopViewDialogStyleLIZ2 == null) {
                                    return false;
                                }
                                IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                                String id = abstractC2243321CkR3.c.LIZ;
                                Intrinsics.checkNotNullParameter(id, "id");
                                if (clickType == PopViewClickType.ACCEPT) {
                                    if (iPizzaPopViewExtendServiceLJI != null) {
                                        iPizzaPopViewExtendServiceLJI.LIZJ(id);
                                        iPizzaPopViewExtendServiceLJI.LIZIZ(abstractC2243321CkR3.c.LIZ, clickType);
                                    }
                                } else if (iPizzaPopViewExtendServiceLJI != null) {
                                    iPizzaPopViewExtendServiceLJI.LIZIZ(abstractC2243321CkR3.c.LIZ, clickType);
                                }
                                if (abstractC2243321CkR3.d == null && ((strLIZLLL2 = c12ig.LIZLLL()) == null || strLIZLLL2.length() == 0)) {
                                    AbstractC2243321CkR abstractC2243321CkR4 = abstractC2243321CkR3;
                                    C2243451Cke c2243451Cke = abstractC2243321CkR4.c;
                                    String componentId = c2243451Cke.LIZIZ;
                                    C2243471Ckg config = abstractC2243321CkR4.b;
                                    String triggerIdentify = c2243451Cke.LIZJ;
                                    Intrinsics.checkNotNullParameter(componentId, "componentId");
                                    Intrinsics.checkNotNullParameter(config, "config");
                                    Intrinsics.checkNotNullParameter(triggerIdentify, "triggerIdentify");
                                    Task.callInBackground(new ACallableS4S2100000_19(componentId, config, triggerIdentify, 0));
                                    return false;
                                }
                                AbstractC2243321CkR abstractC2243321CkR5 = abstractC2243321CkR3;
                                IDynamicPopViewHandler iDynamicPopViewHandler = abstractC2243321CkR5.d;
                                if (iDynamicPopViewHandler != null) {
                                    boolValueOf = Boolean.valueOf(iDynamicPopViewHandler.LLIL(dynamicPopViewDialogStyleLIZ2, new C2243481Ckh(c112j2, abstractC2243321CkR5.b, pop)));
                                } else {
                                    boolValueOf = null;
                                }
                                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (strLIZLLL = c12ig.LIZLLL()) != null) {
                                    SmartRouter.buildRoute(c112j2.LIZ, strLIZLLL).open();
                                }
                                if (boolValueOf == null) {
                                    return false;
                                }
                                return boolValueOf.booleanValue();
                            }
                        });
                    }
                }
            }
        }
        build.LIZJ(new ALambdaS879S0100000_48((AbstractC2243321CkR) aLambdaS270S0300000_48.l2, 162));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        Integer numLIZJ;
        Integer numLIZJ2;
        WebLinkCardInfoResponse webLinkCardInfoResponse = (WebLinkCardInfoResponse) obj;
        int iIntValue = 0;
        C2249761Cup c2249761Cup = null;
        if (C2249771Cuq.LJFF((Message) aLambdaS270S0300000_48.l0)) {
            Intrinsics.checkNotNull(webLinkCardInfoResponse);
            if (C2249771Cuq.LJ(webLinkCardInfoResponse)) {
                ((TextWebLinkCardCellUI) aLambdaS270S0300000_48.l2).setNeedScrollToBottom(true);
                if (webLinkCardInfoResponse.LJJLIIIJLJLI() != null) {
                    c2249761Cup = C2249771Cuq.LIZ(webLinkCardInfoResponse, (C2249791Cus) aLambdaS270S0300000_48.l1);
                }
            } else {
                C2249781Cur c2249781CurLJJLIIIJLJLI = webLinkCardInfoResponse.LJJLIIIJLJLI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TextWebLinkCardViewHolder ??ylq webLinkCardInfo response = ");
                sb.append(c2249781CurLJJLIIIJLJLI);
                IMLog.i(StringBuilderCache.release(sb));
                if (c2249781CurLJJLIIIJLJLI != null) {
                    if (C2249771Cuq.LJFF((Message) aLambdaS270S0300000_48.l0)) {
                        c2249761Cup = C2249771Cuq.LIZ(webLinkCardInfoResponse, (C2249791Cus) aLambdaS270S0300000_48.l1);
                    } else {
                        String strLIZ = c2249781CurLJJLIIIJLJLI.LIZ();
                        String strLJI = c2249781CurLJJLIIIJLJLI.LJI();
                        String strLJFF = c2249781CurLJJLIIIJLJLI.LJFF();
                        String strLJ = c2249781CurLJJLIIIJLJLI.LJ();
                        C2249791Cus c2249791Cus = (C2249791Cus) aLambdaS270S0300000_48.l1;
                        if (c2249791Cus != null && (numLIZJ2 = c2249791Cus.LIZJ()) != null) {
                            iIntValue = numLIZJ2.intValue();
                        }
                        c2249761Cup = new C2249761Cup(strLIZ, strLJI, strLJFF, strLJ, iIntValue, System.currentTimeMillis(), null, null, null, null, null, null, 8128);
                    }
                }
            }
            ((TextWebLinkCardCellUI) aLambdaS270S0300000_48.l2).updateCardView((C2249791Cus) aLambdaS270S0300000_48.l1, c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
            ((TextWebLinkCardCellUI) aLambdaS270S0300000_48.l2).saveWebCardInfoToLocalExt(c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
        } else {
            C2249781Cur c2249781CurLJJLIIIJLJLI2 = webLinkCardInfoResponse.LJJLIIIJLJLI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TextWebLinkCardViewHolder ??ylq webLinkCardInfo response = ");
            sb2.append(c2249781CurLJJLIIIJLJLI2);
            IMLog.i(StringBuilderCache.release(sb2));
            if (c2249781CurLJJLIIIJLJLI2 != null) {
                String strLIZ2 = c2249781CurLJJLIIIJLJLI2.LIZ();
                String strLJI2 = c2249781CurLJJLIIIJLJLI2.LJI();
                String strLJFF2 = c2249781CurLJJLIIIJLJLI2.LJFF();
                String strLJ2 = c2249781CurLJJLIIIJLJLI2.LJ();
                C2249791Cus c2249791Cus2 = (C2249791Cus) aLambdaS270S0300000_48.l1;
                if (c2249791Cus2 != null && (numLIZJ = c2249791Cus2.LIZJ()) != null) {
                    iIntValue = numLIZJ.intValue();
                }
                c2249761Cup = new C2249761Cup(strLIZ2, strLJI2, strLJFF2, strLJ2, iIntValue, System.currentTimeMillis(), null, null, null, null, null, null, 8128);
            }
            ((TextWebLinkCardCellUI) aLambdaS270S0300000_48.l2).updateCardView((C2249791Cus) aLambdaS270S0300000_48.l1, c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
            ((TextWebLinkCardCellUI) aLambdaS270S0300000_48.l2).saveWebCardInfoToLocalExt(c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS270S0300000_48 aLambdaS270S0300000_48, Object obj) {
        Integer numLIZJ;
        Integer numLIZJ2;
        WebLinkCardInfoResponse webLinkCardInfoResponse = (WebLinkCardInfoResponse) obj;
        int iIntValue = 0;
        C2249761Cup c2249761Cup = null;
        if (C2249771Cuq.LJFF((Message) aLambdaS270S0300000_48.l0)) {
            Intrinsics.checkNotNull(webLinkCardInfoResponse);
            if (C2249771Cuq.LJ(webLinkCardInfoResponse)) {
                ((TextWebLinkCardViewHolder) aLambdaS270S0300000_48.l2).M4 = true;
                if (webLinkCardInfoResponse.LJJLIIIJLJLI() != null) {
                    c2249761Cup = C2249771Cuq.LIZ(webLinkCardInfoResponse, (C2249791Cus) aLambdaS270S0300000_48.l1);
                }
            } else {
                C2249781Cur c2249781CurLJJLIIIJLJLI = webLinkCardInfoResponse.LJJLIIIJLJLI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TextWebLinkCardViewHolder ??ylq webLinkCardInfo response = ");
                sb.append(c2249781CurLJJLIIIJLJLI);
                IMLog.i(StringBuilderCache.release(sb));
                if (c2249781CurLJJLIIIJLJLI != null) {
                    if (C2249771Cuq.LJFF((Message) aLambdaS270S0300000_48.l0)) {
                        c2249761Cup = C2249771Cuq.LIZ(webLinkCardInfoResponse, (C2249791Cus) aLambdaS270S0300000_48.l1);
                    } else {
                        String strLIZ = c2249781CurLJJLIIIJLJLI.LIZ();
                        String strLJI = c2249781CurLJJLIIIJLJLI.LJI();
                        String strLJFF = c2249781CurLJJLIIIJLJLI.LJFF();
                        String strLJ = c2249781CurLJJLIIIJLJLI.LJ();
                        C2249791Cus c2249791Cus = (C2249791Cus) aLambdaS270S0300000_48.l1;
                        if (c2249791Cus != null && (numLIZJ2 = c2249791Cus.LIZJ()) != null) {
                            iIntValue = numLIZJ2.intValue();
                        }
                        c2249761Cup = new C2249761Cup(strLIZ, strLJI, strLJFF, strLJ, iIntValue, System.currentTimeMillis(), null, null, null, null, null, null, 8128);
                    }
                }
            }
            ((TextWebLinkCardViewHolder) aLambdaS270S0300000_48.l2).v4((C2249791Cus) aLambdaS270S0300000_48.l1, c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
            ((TextWebLinkCardViewHolder) aLambdaS270S0300000_48.l2).u4(c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
        } else {
            C2249781Cur c2249781CurLJJLIIIJLJLI2 = webLinkCardInfoResponse.LJJLIIIJLJLI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TextWebLinkCardViewHolder ??ylq webLinkCardInfo response = ");
            sb2.append(c2249781CurLJJLIIIJLJLI2);
            IMLog.i(StringBuilderCache.release(sb2));
            if (c2249781CurLJJLIIIJLJLI2 != null) {
                String strLIZ2 = c2249781CurLJJLIIIJLJLI2.LIZ();
                String strLJI2 = c2249781CurLJJLIIIJLJLI2.LJI();
                String strLJFF2 = c2249781CurLJJLIIIJLJLI2.LJFF();
                String strLJ2 = c2249781CurLJJLIIIJLJLI2.LJ();
                C2249791Cus c2249791Cus2 = (C2249791Cus) aLambdaS270S0300000_48.l1;
                if (c2249791Cus2 != null && (numLIZJ = c2249791Cus2.LIZJ()) != null) {
                    iIntValue = numLIZJ.intValue();
                }
                c2249761Cup = new C2249761Cup(strLIZ2, strLJI2, strLJFF2, strLJ2, iIntValue, System.currentTimeMillis(), null, null, null, null, null, null, 8128);
            }
            ((TextWebLinkCardViewHolder) aLambdaS270S0300000_48.l2).v4((C2249791Cus) aLambdaS270S0300000_48.l1, c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
            ((TextWebLinkCardViewHolder) aLambdaS270S0300000_48.l2).u4(c2249761Cup, (Message) aLambdaS270S0300000_48.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS270S0300000_48(InterfaceC2239111Cde interfaceC2239111Cde, InterfaceC2239111Cde interfaceC2239111Cde2, JSONObject jSONObject, Function3<? super String, ? super Boolean, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = interfaceC2239111Cde;
        this.l1 = interfaceC2239111Cde2;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(SocialInteractionInnerPushHandler socialInteractionInnerPushHandler, SocialNotificationContent socialNotificationContent, InnerPushMessage innerPushMessage, int i) {
        super(1);
        this.$t = i;
        this.l2 = socialInteractionInnerPushHandler;
        this.l1 = socialNotificationContent;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(TextWebLinkCardCellUI textWebLinkCardCellUI, C2249791Cus c2249791Cus, Message message, int i) {
        super(1);
        this.$t = i;
        this.l2 = textWebLinkCardCellUI;
        this.l1 = c2249791Cus;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS270S0300000_48(FlowBizServiceImpl flowBizServiceImpl, FlowBizServiceImpl flowBizServiceImpl2, IMContact iMContact, Function1<? super C2249521CuR, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = flowBizServiceImpl;
        this.l1 = flowBizServiceImpl2;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(InteractiveCFDiggTransmit interactiveCFDiggTransmit, BaseNotice baseNotice, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = interactiveCFDiggTransmit;
        this.l1 = baseNotice;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(SettingSearchManager settingSearchManager, DmtStatusView dmtStatusView, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l2 = settingSearchManager;
        this.l1 = dmtStatusView;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(IMGameShareInviteContent iMGameShareInviteContent, LoadingStatusCanCloseDialog loadingStatusCanCloseDialog, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = iMGameShareInviteContent;
        this.l1 = loadingStatusCanCloseDialog;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS270S0300000_48(HolidayWishPushWidget holidayWishPushWidget, View view, View view2, int i) {
        super(1);
        this.$t = i;
        this.l2 = holidayWishPushWidget;
        this.l1 = view;
        this.l0 = view2;
    }
}
