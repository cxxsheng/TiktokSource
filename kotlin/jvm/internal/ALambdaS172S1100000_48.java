package kotlin.jvm.internal;

import X.AbstractC1344790kzS;
import X.C19895512m6;
import X.C1D2F;
import X.C2244031Cla;
import X.C2253531D2e;
import X.C2253571D2i;
import X.C2253581D2j;
import X.C2253641D2p;
import X.C2263811DcO;
import X.C408980Fu1;
import X.InterfaceC2248051Cs4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.external.DownloadVideoServiceImpl;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost.GeneralPostCardData;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost.GeneralPostFeedCardComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.recommend.model.FRTagInfo;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlineColdLaunchNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.netapi.ResourceUrlResponse;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interaction.mention.strategy.base.MentionBaseStrategy;
import com.ss.android.ugc.aweme.ktv.download.KtvResourceFetcher;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public class ALambdaS172S1100000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(C2244031Cla c2244031Cla, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2244031Cla;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(InterfaceC2248051Cs4 interfaceC2248051Cs4, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC2248051Cs4;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(C2253571D2i c2253571D2i, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2253571D2i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(SearchMusicDataModel searchMusicDataModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchMusicDataModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(FriendActiveNotificationWidget friendActiveNotificationWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = friendActiveNotificationWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(ScenarioSayHelloWidget scenarioSayHelloWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = scenarioSayHelloWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = friendActiveNotificationWidgetNB;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(DownloadMonitorData downloadMonitorData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadMonitorData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(SocialInnerPushWidgetNB socialInnerPushWidgetNB, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = socialInnerPushWidgetNB;
        this.s0 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        KtvResourceFetcher.LJ(aLambdaS172S1100000_48.s0, (KtvResourceFetcher) aLambdaS172S1100000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            ((FriendOnlineColdLaunchNotificationWidget) aLambdaS172S1100000_48.l1).sendLightText(iMUser);
        } else {
            ((FriendOnlineColdLaunchNotificationWidget) aLambdaS172S1100000_48.l1).sendHelloText(aLambdaS172S1100000_48.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getUid() != null) {
            ((ScenarioSayHelloWidget) aLambdaS172S1100000_48.l1).sendLightText(iMUser);
        } else {
            ((ScenarioSayHelloWidget) aLambdaS172S1100000_48.l1).sendHelloText(aLambdaS172S1100000_48.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C2244031Cla) aLambdaS172S1100000_48.l1).LJI(aLambdaS172S1100000_48.s0, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((MentionBaseStrategy) aLambdaS172S1100000_48.l1).LJI(aLambdaS172S1100000_48.s0, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        C19895512m6 c19895512m6 = (C19895512m6) obj;
        AwemeService.LJIJI().LIZJ(c19895512m6.LIZIZ, c19895512m6.LIZ);
        Lazy lazy = PostTabHolderHelper.LIZ;
        PostTabHolderHelper.LJIILIIL(aLambdaS172S1100000_48.s0, (Aweme) aLambdaS172S1100000_48.l1, c19895512m6.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        C19895512m6 c19895512m6 = (C19895512m6) obj;
        AwemeService.LJIJI().LIZJ(c19895512m6.LIZIZ, c19895512m6.LIZ);
        Lazy lazy = PostTabHolderHelper.LIZ;
        PostTabHolderHelper.LJIILIIL(aLambdaS172S1100000_48.s0, (Aweme) aLambdaS172S1100000_48.l1, c19895512m6.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        SearchMusicDataModel searchMusicDataModel = (SearchMusicDataModel) aLambdaS172S1100000_48.l1;
        searchMusicDataModel.o.LJ = false;
        searchMusicDataModel.el1().setValue(SearchMusicDataModel.LoadingState.None);
        ((SearchMusicDataModel) aLambdaS172S1100000_48.l1).el1().setValue(SearchMusicDataModel.LoadingState.Error);
        SearchMusicDataModel searchMusicDataModel2 = (SearchMusicDataModel) aLambdaS172S1100000_48.l1;
        searchMusicDataModel2.w = aLambdaS172S1100000_48.s0;
        AbstractC1344790kzS abstractC1344790kzS = searchMusicDataModel2.c;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJJIIZ(false);
        }
        AbstractC1344790kzS abstractC1344790kzS2 = ((SearchMusicDataModel) aLambdaS172S1100000_48.l1).c;
        if (abstractC1344790kzS2 != null) {
            abstractC1344790kzS2.LJJIJIIJI(null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        SearchMusicDataModel searchMusicDataModel = (SearchMusicDataModel) aLambdaS172S1100000_48.l1;
        searchMusicDataModel.o.LJ = false;
        searchMusicDataModel.el1().setValue(SearchMusicDataModel.LoadingState.None);
        ((SearchMusicDataModel) aLambdaS172S1100000_48.l1).el1().setValue(SearchMusicDataModel.LoadingState.Error);
        SearchMusicDataModel searchMusicDataModel2 = (SearchMusicDataModel) aLambdaS172S1100000_48.l1;
        searchMusicDataModel2.w = aLambdaS172S1100000_48.s0;
        AbstractC1344790kzS abstractC1344790kzS = searchMusicDataModel2.c;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJJIIZ(false);
        }
        AbstractC1344790kzS abstractC1344790kzS2 = ((SearchMusicDataModel) aLambdaS172S1100000_48.l1).c;
        if (abstractC1344790kzS2 != null) {
            abstractC1344790kzS2.LJJIJIIJI(null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            FriendActiveContent friendActiveContent = ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).a;
            if (friendActiveContent != null && friendActiveContent.isMissCallFeedRemind()) {
                FriendActiveActionHelper.Companion.LIZJ(aLambdaS172S1100000_48.s0);
            } else {
                FriendActiveContent friendActiveContent2 = ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).a;
                if (friendActiveContent2 != null && friendActiveContent2.isMissCallGameRemind()) {
                    ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).recordBtmInfo();
                    FriendActiveActionHelper.Companion.LIZ(aLambdaS172S1100000_48.s0, "friend_online_call_remind", 0, true, 4);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        C408980Fu1 c408980Fu1LJJLIIIJLJLI;
        ResourceUrlResponse resourceUrlResponse = (ResourceUrlResponse) obj;
        if (resourceUrlResponse != null && (c408980Fu1LJJLIIIJLJLI = resourceUrlResponse.LJJLIIIJLJLI()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("old = ");
            sb.append(aLambdaS172S1100000_48.s0);
            sb.append(", new = ");
            sb.append(c408980Fu1LJJLIIIJLJLI);
            IMLog.i(StringBuilderCache.release(sb));
            ((InterfaceC2248051Cs4) aLambdaS172S1100000_48.l1).LIZ(c408980Fu1LJJLIIIJLJLI);
        } else {
            ((InterfaceC2248051Cs4) aLambdaS172S1100000_48.l1).onFailure(new IllegalStateException("response body is null"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IExternalInnerPushService innerPushService = IMProxy.get().getInnerPushService();
            Context context = ((SocialInnerPushWidgetNB) aLambdaS172S1100000_48.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            innerPushService.LJJIJIIJI(iMUser, context, ((SocialInnerPushWidgetNB) aLambdaS172S1100000_48.l1).getRootBannerView(), aLambdaS172S1100000_48.s0, AFLambdaS346S0000000_48.get$arr$(627));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        String themeId;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IGeneralPostService iGeneralPostServiceGeneralPostService = execute.generalPostService();
        GeneralPostCardData generalPostCardData = ((GeneralPostFeedCardComponent) aLambdaS172S1100000_48.l1).f;
        if (generalPostCardData == null || (themeId = generalPostCardData.getThemeId()) == null) {
            themeId = "";
        }
        iGeneralPostServiceGeneralPostService.cancelPreLoad(themeId, aLambdaS172S1100000_48.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2253581D2j c2253581D2j = (C2253581D2j) aLambdaS172S1100000_48.l1;
        Aweme aweme = c2253581D2j.a;
        if (aweme != null) {
            String str = aLambdaS172S1100000_48.s0;
            C2253531D2e c2253531D2e = new C2253531D2e();
            c2253531D2e.LIZ = aweme;
            c2253531D2e.LIZIZ = str;
            c2253531D2e.LIZJ = "click";
            c2253531D2e.LIZLLL = "plus_one";
            c2253531D2e.LJ = 1;
            c2253531D2e.LJFF = c2253581D2j.n;
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            c2253641D2p.LJIIJ(c2253531D2e);
            if (c2253581D2j.i != null) {
                c2253641D2p.LJJIIZ(c2253531D2e, "plus_one");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        Aweme aweme;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2253531D2e c2253531D2e = new C2253531D2e();
        C2253571D2i c2253571D2i = (C2253571D2i) aLambdaS172S1100000_48.l1;
        String str = aLambdaS172S1100000_48.s0;
        FRTagInfo fRTagInfo = c2253571D2i.o;
        if (fRTagInfo != null) {
            aweme = fRTagInfo.LIZ;
        } else {
            aweme = null;
        }
        c2253531D2e.LIZ = aweme;
        c2253531D2e.LIZIZ = str;
        c2253531D2e.LIZJ = "click";
        c2253531D2e.LIZLLL = "plus_one";
        c2253531D2e.LJ = 1;
        c2253531D2e.LJFF = c2253571D2i.f4683m;
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        c2253641D2p.LJIIJ(c2253531D2e);
        if (((C2253571D2i) aLambdaS172S1100000_48.l1).i != null) {
            c2253641D2p.LJJIIZ(c2253531D2e, "plus_one");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            FriendActiveContent friendActiveContent = ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).curFriendActiveContent;
            if (friendActiveContent != null && friendActiveContent.isMissCallFeedRemind()) {
                FriendActiveActionHelper.Companion.LIZJ(aLambdaS172S1100000_48.s0);
            } else {
                FriendActiveContent friendActiveContent2 = ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).curFriendActiveContent;
                if (friendActiveContent2 != null && friendActiveContent2.isMissCallGameRemind()) {
                    ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).recordBtmInfo();
                    FriendActiveActionHelper.Companion.LIZ(aLambdaS172S1100000_48.s0, "friend_online_call_remind", 0, true, 4);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        FriendActiveContent friendActiveContent;
        FriendActiveContent friendActiveContent2;
        int i;
        if (!((Boolean) obj).booleanValue() && (((friendActiveContent = ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).a) != null && friendActiveContent.isMissCallVideoRemind()) || ((friendActiveContent2 = ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).a) != null && friendActiveContent2.isMissCallAudioRemind()))) {
            ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).recordBtmInfo();
            String str = aLambdaS172S1100000_48.s0;
            FriendActiveContent friendActiveContent3 = ((FriendActiveNotificationWidgetNB) aLambdaS172S1100000_48.l1).a;
            if (friendActiveContent3 != null && friendActiveContent3.isMissCallVideoRemind()) {
                i = 1;
            } else {
                i = 0;
            }
            FriendActiveActionHelper.Companion.LIZ(str, "friend_online_call_remind", 1 ^ i, false, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("type", ((DownloadMonitorData) aLambdaS172S1100000_48.l1).isPic() ? 1 : 0);
        creativeMobEvent.appendParam("activity_video_type", ((DownloadMonitorData) aLambdaS172S1100000_48.l1).getActivityVideoType());
        creativeMobEvent.appendParam("is_predownload", ((DownloadMonitorData) aLambdaS172S1100000_48.l1).isPreDownload() ? 1 : 0);
        String str = aLambdaS172S1100000_48.s0;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            creativeMobEvent.appendParam("error_desc", aLambdaS172S1100000_48.s0);
        }
        if (-1 != ((DownloadMonitorData) aLambdaS172S1100000_48.l1).getDownloadStartTime()) {
            creativeMobEvent.appendParam("duration", System.currentTimeMillis() - ((DownloadMonitorData) aLambdaS172S1100000_48.l1).getDownloadStartTime());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("type", ((DownloadMonitorData) aLambdaS172S1100000_48.l1).isPic() ? 1 : 0);
        creativeMobEvent.appendParam("activity_video_type", ((DownloadMonitorData) aLambdaS172S1100000_48.l1).getActivityVideoType());
        creativeMobEvent.appendParam("is_predownload", ((DownloadMonitorData) aLambdaS172S1100000_48.l1).isPreDownload() ? 1 : 0);
        DownloadVideoServiceImpl downloadVideoServiceImpl = DownloadVideoServiceImpl.LIZ;
        String str = aLambdaS172S1100000_48.s0;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                long length = file.length();
                if (-1 != length) {
                    creativeMobEvent.appendParam("file_size", length);
                }
            }
        }
        if (-1 != ((DownloadMonitorData) aLambdaS172S1100000_48.l1).getDownloadStartTime()) {
            creativeMobEvent.appendParam("duration", System.currentTimeMillis() - ((DownloadMonitorData) aLambdaS172S1100000_48.l1).getDownloadStartTime());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        FragmentManager supportFragmentManager;
        C2253571D2i c2253571D2i;
        FRTagInfo fRTagInfo;
        Aweme aweme;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2253571D2i c2253571D2i2 = (C2253571D2i) aLambdaS172S1100000_48.l1;
        FRTagInfo fRTagInfo2 = c2253571D2i2.o;
        if (fRTagInfo2 != null) {
            FamiliarRecommendMobUtils.LJIIJ(fRTagInfo2.LIZ, fRTagInfo2.LIZJ, "click", c2253571D2i2.l, c2253571D2i2.f4683m, "friends_watching_show_button");
        }
        Context context = ((C2253571D2i) aLambdaS172S1100000_48.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity fragmentActivityLIZJ = IMExtensionsKt.LIZJ(context);
        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null && (fRTagInfo = (c2253571D2i = (C2253571D2i) aLambdaS172S1100000_48.l1).o) != null && (aweme = fRTagInfo.LIZ) != null) {
            String str = aLambdaS172S1100000_48.s0;
            Set<String> set = FRPostscriptUtils.LIZ;
            FRPostscriptUtils.LJIIIZ(supportFragmentManager, aweme, new C1D2F(str, c2253571D2i.f4683m, "friends_watching_show_button", 8));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        FriendActiveContent friendActiveContent;
        FriendActiveContent friendActiveContent2;
        int i;
        if (!((Boolean) obj).booleanValue() && (((friendActiveContent = ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).curFriendActiveContent) != null && friendActiveContent.isMissCallVideoRemind()) || ((friendActiveContent2 = ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).curFriendActiveContent) != null && friendActiveContent2.isMissCallAudioRemind()))) {
            ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).recordBtmInfo();
            String str = aLambdaS172S1100000_48.s0;
            FriendActiveContent friendActiveContent3 = ((FriendActiveNotificationWidget) aLambdaS172S1100000_48.l1).curFriendActiveContent;
            if (friendActiveContent3 != null && friendActiveContent3.isMissCallVideoRemind()) {
                i = 1;
            } else {
                i = 0;
            }
            FriendActiveActionHelper.Companion.LIZ(str, "friend_online_call_remind", 1 ^ i, false, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS172S1100000_48 aLambdaS172S1100000_48, Object obj) {
        String str;
        String imprId;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str7 = aLambdaS172S1100000_48.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", it.getAwemeId());
        C2263811DcO c2263811DcO = ((SearchGifViewHolder) aLambdaS172S1100000_48.l1).h;
        String str8 = null;
        if (c2263811DcO != null) {
            str = c2263811DcO.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("author_id", it.getAwemeUid());
        eventMapBuilderNewBuilder.appendParam("emoji_from", "search_recommended");
        eventMapBuilderNewBuilder.appendParam("emoji_id", ((GifEmoji) ((SearchGifViewHolder) aLambdaS172S1100000_48.l1).getItem()).getId());
        eventMapBuilderNewBuilder.appendParam("rank", ((SearchGifViewHolder) aLambdaS172S1100000_48.l1).getAdapterPosition());
        LogPbBean logPb = ((GifEmoji) ((SearchGifViewHolder) aLambdaS172S1100000_48.l1).getItem()).getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_log_id", imprId);
        SearchGifViewHolder searchGifViewHolder = (SearchGifViewHolder) aLambdaS172S1100000_48.l1;
        C2263811DcO c2263811DcO2 = searchGifViewHolder.h;
        if (c2263811DcO2 != null) {
            str2 = c2263811DcO2.LIZIZ;
        } else {
            str2 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            C2263811DcO c2263811DcO3 = searchGifViewHolder.h;
            if (c2263811DcO3 != null) {
                str6 = c2263811DcO3.LIZIZ;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("reply_comment_id", str6);
        }
        C2263811DcO c2263811DcO4 = searchGifViewHolder.h;
        if (c2263811DcO4 != null) {
            str3 = c2263811DcO4.LIZJ;
        } else {
            str3 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str3)) {
            C2263811DcO c2263811DcO5 = searchGifViewHolder.h;
            if (c2263811DcO5 != null) {
                str5 = c2263811DcO5.LIZJ;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("reply_uid", str5);
        }
        C2263811DcO c2263811DcO6 = searchGifViewHolder.h;
        if (c2263811DcO6 != null) {
            str4 = c2263811DcO6.LIZLLL;
        } else {
            str4 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str4)) {
            C2263811DcO c2263811DcO7 = searchGifViewHolder.h;
            if (c2263811DcO7 != null) {
                str8 = c2263811DcO7.LIZLLL;
            }
            eventMapBuilderNewBuilder.appendParam("search_query", str8);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str7, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder", "com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder$realMobEvent$1", "invoke", "(Lcom/ss/android/ugc/aweme/social/gif/GifEmojiListState;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS172S1100000_48 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS172S1100000_48.invoke$17(kotlin.jvm.internal.ALambdaS172S1100000_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(String str, KtvResourceFetcher ktvResourceFetcher, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = ktvResourceFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(String str, SearchGifViewHolder searchGifViewHolder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = searchGifViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(C2253581D2j c2253581D2j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2253581D2j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(KtvResourceFetcher ktvResourceFetcher, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvResourceFetcher;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(GeneralPostFeedCardComponent generalPostFeedCardComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = generalPostFeedCardComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = friendOnlineColdLaunchNotificationWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1100000_48(MentionBaseStrategy mentionBaseStrategy, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mentionBaseStrategy;
        this.s0 = str;
    }
}
