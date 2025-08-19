package kotlin.jvm.internal;

import O.O;
import X.AbstractC2251971CyO;
import X.C0FQE;
import X.C1234190i74;
import X.C1340330ksG;
import X.C14K2;
import X.C1723450uqC;
import X.C1854550yFe;
import X.C19273510Lq;
import X.C1D26;
import X.C1DXJ;
import X.C1DXS;
import X.C2242961Cjr;
import X.C2251991CyQ;
import X.C2253121D0p;
import X.C2342931Ggi;
import X.C2342941Ggj;
import X.InterfaceC1477705jg;
import X.InterfaceC21561519Jq;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionCallback;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.DecisionParamsPatternDsl;
import com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin;
import com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.LigoEventProcessPluginV3;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryDetailFeedUIExtension;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.familiar.tab.storytab.IProfileStoryTabHolderCreator;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatBackgroundPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.view.ShowImFeedShareAnimHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension;
import com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader;
import com.ss.android.ugc.aweme.storytab.listdata.StoryTabPostDataManager;
import com.ss.android.ugc.aweme.storytab.listdata.StoryTabSocialTabRepo;
import com.ss.android.ugc.aweme.storytab.ui.holder.StoryProfileTabAwemeHolderCreator;
import com.ss.android.ugc.aweme.storytab.ui.holder.StoryTabHolderType;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ALambdaS321S0300000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS321S0300000_48(C2342931Ggi c2342931Ggi, C2342931Ggi c2342931Ggi2, Boolean bool, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = c2342931Ggi;
        this.l1 = c2342931Ggi2;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(LyricChooseMusicFragment lyricChooseMusicFragment, LyricChooseMusicDataModel.CurMusicFrom curMusicFrom, MusicBuzModel musicBuzModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = lyricChooseMusicFragment;
        this.l1 = curMusicFrom;
        this.l0 = musicBuzModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(FriendActivePushHandler friendActivePushHandler, FriendActiveContent friendActiveContent, IMUser iMUser, int i) {
        super(0);
        this.$t = i;
        this.l2 = friendActivePushHandler;
        this.l0 = friendActiveContent;
        this.l1 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(SocialInteractionInnerPushHandler socialInteractionInnerPushHandler, SocialNotificationContent socialNotificationContent, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l2 = socialInteractionInnerPushHandler;
        this.l1 = socialNotificationContent;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(StoryProfileTabAwemeHolderCreator storyProfileTabAwemeHolderCreator, ViewGroup viewGroup, C2253121D0p c2253121D0p, int i) {
        super(0);
        this.$t = i;
        this.l2 = storyProfileTabAwemeHolderCreator;
        this.l0 = viewGroup;
        this.l1 = c2253121D0p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS321S0300000_48(JSONObject jSONObject, JSONObject jSONObject2, LigoEventProcessPluginV3 ligoEventProcessPluginV3, List<DecisionParamsPatternDsl> list) {
        super(0);
        this.$t = list;
        this.l1 = jSONObject;
        this.l2 = jSONObject2;
        this.l0 = ligoEventProcessPluginV3;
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
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        ((AbsLigoEventProcessPlugin) aLambdaS321S0300000_48.l2).LIZIZ.execute((LigoDecisionDsl) aLambdaS321S0300000_48.l1, (ILigoDecisionCallback) aLambdaS321S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        boolean zBooleanValue;
        C2342931Ggi c2342931Ggi = (C2342931Ggi) aLambdaS321S0300000_48.l2;
        Boolean bool = (Boolean) aLambdaS321S0300000_48.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c2342931Ggi.LJIJI("dsl", (Map) aLambdaS321S0300000_48.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        boolean zBooleanValue;
        C2342931Ggi c2342931Ggi = (C2342931Ggi) aLambdaS321S0300000_48.l2;
        Boolean bool = (Boolean) aLambdaS321S0300000_48.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c2342931Ggi.LJIJI("dsl", (Map) aLambdaS321S0300000_48.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        boolean zBooleanValue;
        C2342931Ggi c2342931Ggi = (C2342931Ggi) aLambdaS321S0300000_48.l2;
        Boolean bool = (Boolean) aLambdaS321S0300000_48.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c2342931Ggi.LJIJI("dsl", (Map) aLambdaS321S0300000_48.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        ((SocialInteractionInnerPushHandler) aLambdaS321S0300000_48.l2).LJ((SocialNotificationContent) aLambdaS321S0300000_48.l1, (InnerPushMessage) aLambdaS321S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        ((SocialInteractionInnerPushHandler) aLambdaS321S0300000_48.l2).LJ((SocialNotificationContent) aLambdaS321S0300000_48.l1, (InnerPushMessage) aLambdaS321S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        boolean zBooleanValue;
        C2342941Ggj c2342941Ggj = (C2342941Ggj) aLambdaS321S0300000_48.l2;
        Boolean bool = (Boolean) aLambdaS321S0300000_48.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c2342941Ggj.LJIJI("dsl", (Map) aLambdaS321S0300000_48.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        boolean zBooleanValue;
        C2342941Ggj c2342941Ggj = (C2342941Ggj) aLambdaS321S0300000_48.l2;
        Boolean bool = (Boolean) aLambdaS321S0300000_48.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c2342941Ggj.LJIJI("dsl", (Map) aLambdaS321S0300000_48.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        boolean zBooleanValue;
        C2342941Ggj c2342941Ggj = (C2342941Ggj) aLambdaS321S0300000_48.l2;
        Boolean bool = (Boolean) aLambdaS321S0300000_48.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c2342941Ggj.LJIJI("dsl", (Map) aLambdaS321S0300000_48.l0, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        return ((FriendActivePushHandler) aLambdaS321S0300000_48.l2).canShowPush((FriendActiveContent) aLambdaS321S0300000_48.l0, (IMUser) aLambdaS321S0300000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..append params with pattern: params result=");
        sb.append((JSONObject) aLambdaS321S0300000_48.l1);
        sb.append(", ruleName=");
        sb.append(((LigoEventProcessPluginV3) aLambdaS321S0300000_48.l2).LIZ);
        sb.append(", params_pattern=");
        sb.append((List) aLambdaS321S0300000_48.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        ((C1DXJ) aLambdaS321S0300000_48.l2).LJJIIZ(true);
        C1DXS c1dxs = (C1DXS) ((C1DXJ) aLambdaS321S0300000_48.l2).LJIIIIZZ(C1DXS.class);
        if (c1dxs != null) {
            View view = (View) aLambdaS321S0300000_48.l1;
            Aweme aweme = (Aweme) aLambdaS321S0300000_48.l0;
            InterfaceC1477705jg interfaceC1477705jg = c1dxs.LJII;
            if (interfaceC1477705jg != null) {
                interfaceC1477705jg.onClickDiggItem(view, aweme, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        ((C1DXJ) aLambdaS321S0300000_48.l2).LJJIIZ(false);
        C1DXS c1dxs = (C1DXS) ((C1DXJ) aLambdaS321S0300000_48.l2).LJIIIIZZ(C1DXS.class);
        if (c1dxs != null) {
            View view = (View) aLambdaS321S0300000_48.l1;
            Aweme aweme = (Aweme) aLambdaS321S0300000_48.l0;
            InterfaceC1477705jg interfaceC1477705jg = c1dxs.LJII;
            if (interfaceC1477705jg != null) {
                interfaceC1477705jg.onClickDiggItem(view, aweme, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        String pushType;
        SocialInnerPushWidgetNB socialInnerPushWidgetNB = (SocialInnerPushWidgetNB) aLambdaS321S0300000_48.l2;
        EntryLightInteractionConf entryLightInteractionConf = socialInnerPushWidgetNB.e;
        BaseNotice notice = socialInnerPushWidgetNB.getNotice();
        SocialNotificationContent socialNotificationContent = ((SocialInnerPushWidgetNB) aLambdaS321S0300000_48.l2).c;
        if (socialNotificationContent != null) {
            pushType = socialNotificationContent.getPushType();
        } else {
            pushType = null;
        }
        C2242961Cjr.LJFF(entryLightInteractionConf, notice, pushType, (View) aLambdaS321S0300000_48.l1, (View) aLambdaS321S0300000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        String string = ((Context) aLambdaS321S0300000_48.l0).getString(R.string.__res_0x7f117d16);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C2251991CyQ(string, ((Context) aLambdaS321S0300000_48.l0).getString(R.string.__res_0x7f117c12), Integer.valueOf(((PushSettings) aLambdaS321S0300000_48.l1).LLJLLL()), new ALambdaS984S0100000_48((AbstractC2251971CyO) aLambdaS321S0300000_48.l2, 20), 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        int iIntValue;
        int iIntValue2;
        AudioFocusUtils audioFocusUtils = AudioFocusUtils.LIZ;
        AudioManager audioManager = (AudioManager) AudioFocusUtils.LIZIZ.getValue();
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = null;
        if (audioManager == null) {
            return null;
        }
        Object obj = (AudioManager.OnAudioFocusChangeListener) aLambdaS321S0300000_48.l0;
        if (obj == null) {
            obj = AFLambdaS346S0000000_48.get$arr$(421);
        }
        if (obj instanceof AudioManager.OnAudioFocusChangeListener) {
            onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) obj;
        }
        Integer num = (Integer) aLambdaS321S0300000_48.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        Integer num2 = (Integer) aLambdaS321S0300000_48.l1;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 1;
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, onAudioFocusChangeListener, iIntValue, iIntValue2));
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.1D0h] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        String str;
        boolean z;
        IProfileStoryTabHolderCreator iProfileStoryTabHolderCreator = (IProfileStoryTabHolderCreator) ((StoryProfileTabAwemeHolderCreator) aLambdaS321S0300000_48.l2).LIZIZ.getValue();
        ViewGroup viewGroup = (ViewGroup) aLambdaS321S0300000_48.l0;
        C2253121D0p c2253121D0p = (C2253121D0p) aLambdaS321S0300000_48.l1;
        if (c2253121D0p.LIZIZ) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        String str2 = c2253121D0p.LIZJ;
        List listLIZIZ = ((IProfileStoryTabHolderCreator) ((StoryProfileTabAwemeHolderCreator) aLambdaS321S0300000_48.l2).LIZIZ.getValue()).LIZIZ();
        final StoryProfileTabAwemeHolderCreator storyProfileTabAwemeHolderCreator = (StoryProfileTabAwemeHolderCreator) aLambdaS321S0300000_48.l2;
        if (storyProfileTabAwemeHolderCreator.LIZ == StoryTabHolderType.POST_IMAGE) {
            z = true;
        } else {
            z = false;
        }
        final C2253121D0p c2253121D0p2 = (C2253121D0p) aLambdaS321S0300000_48.l1;
        return iProfileStoryTabHolderCreator.LIZ(viewGroup, new C1D26(c2253121D0p, str, str2, listLIZIZ, z, new InterfaceC1477705jg() { // from class: X.1D0h
            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
            }

            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str3, int i) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1477705jg
            public final void onClick(View view, Aweme aweme, String str3) {
                InterfaceC2252991D0c interfaceC2252991D0cLLJI;
                StoryTabSocialTabRepo storyTabSocialTabRepo;
                StoryTabPostDataManager storyTabPostDataManager;
                String uid;
                String str4;
                if (aweme == null) {
                    return;
                }
                C2253121D0p c2253121D0p3 = c2253121D0p2;
                Hive hive = Hive.INSTANCE;
                ISearchService iSearchService = (ISearchService) Hive.LIZIZ(ISearchService.class);
                FragmentActivity activity = c2253121D0p3.LJ.getActivity();
                if (iSearchService != null && iSearchService.LJLZ(activity, view, aweme, c2253121D0p3.LJII, ISearchService.HandleProfileCardClick4aiTab.STORY)) {
                    ALog.i("click", "StoryProfileTabAwemeHolderCreator searchService.handleProfileCardClick4ai return");
                    return;
                }
                Object objInvoke = c2253121D0p3.LJI.invoke(C1D0T.class);
                if (!(objInvoke instanceof C1D0T)) {
                    objInvoke = null;
                }
                C1D0T c1d0t = (C1D0T) objInvoke;
                if (c1d0t != null) {
                    interfaceC2252991D0cLLJI = c1d0t.LLJI();
                } else {
                    interfaceC2252991D0cLLJI = null;
                }
                if (!(interfaceC2252991D0cLLJI instanceof StoryTabSocialTabRepo) || (storyTabSocialTabRepo = (StoryTabSocialTabRepo) interfaceC2252991D0cLLJI) == null || (storyTabPostDataManager = storyTabSocialTabRepo.LIZ) == null) {
                    return;
                }
                C2253051D0i c2253051D0i = new C2253051D0i(view, c2253121D0p3.LJIIIZ, new ALambdaS879S0100000_48(storyTabPostDataManager, 581), new ALambdaS879S0100000_48(c2253121D0p3, 582), c2253121D0p3.LJ);
                User userLIZIZ = c2253121D0p3.LIZIZ();
                boolean z2 = c2253121D0p3.LIZIZ;
                StoryFeedPageLoader pageLoader = storyTabPostDataManager.LJ;
                final ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(c2253121D0p3, 471);
                Intrinsics.checkNotNullParameter(pageLoader, "pageLoader");
                String aid = aweme.getAid();
                if (userLIZIZ != null) {
                    uid = userLIZIZ.getUid();
                } else {
                    uid = null;
                }
                C2253271D1e.LIZLLL(O.C("openDetail, aid:", aid, ", uid:", uid));
                if (userLIZIZ == null) {
                    return;
                }
                View view2 = c2253051D0i.LIZ;
                if (view2 != null && NoDoubleClickUtils.isDoubleClick(view2)) {
                    C2253271D1e.LIZLLL("openDetail debounce");
                    return;
                }
                if (!NetworkUtils.isNetworkAvailable(c2253051D0i.LIZIZ)) {
                    DuxToast.showText(c2253051D0i.LIZIZ, R.string.network_unavailable);
                    return;
                }
                if (z2) {
                    str4 = "personal_homepage";
                } else {
                    str4 = "others_homepage";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!z2) {
                    linkedHashMap.put("is_guest", 1);
                }
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                InterfaceC2253061D0j interfaceC2253061D0jStoryTabService = c19512111Fk.storyTabService();
                Fragment fragment = c2253051D0i.LJ;
                if (fragment == null) {
                    fragment = new Fragment();
                }
                String strInvoke = c2253051D0i.LIZLLL.invoke();
                if (strInvoke == null) {
                    strInvoke = "";
                }
                ProfileDetailParam profileDetailParamLJ = interfaceC2253061D0jStoryTabService.LJ(fragment, aweme, userLIZIZ, z2, str4, strInvoke);
                Intrinsics.checkNotNull(profileDetailParamLJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.param.DetailFeedParam");
                Bundle bundleLIZ = c19512111Fk.storyTabService().LIZ(c2253051D0i.LJ, aweme, userLIZIZ);
                C1002950c66 c1002950c66 = new C1002950c66(c2253051D0i.LIZJ.invoke(), pageLoader);
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(c2253051D0i.LIZIZ);
                detailFeedRouterBuildRoute.feedParam(profileDetailParamLJ);
                detailFeedRouterBuildRoute.dataExtension(StoryDetailFeedDataExtension.class, c1002950c66);
                Class<?> clsLIZLLL = c19512111Fk.storyTabService().LIZLLL();
                Intrinsics.checkNotNull(clsLIZLLL, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension<out com.ss.android.ugc.aweme.feed.param.FeedParam>>");
                detailFeedRouterBuildRoute.animExtension(clsLIZLLL);
                detailFeedRouterBuildRoute.addDetailPageReporter(str4, profileDetailParamLJ.getFrom(), linkedHashMap);
                Class<?> clsLIZIZ = c19512111Fk.storyTabService().LIZIZ();
                Intrinsics.checkNotNull(clsLIZIZ, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension<out com.ss.android.ugc.aweme.feed.param.FeedParam>>");
                detailFeedRouterBuildRoute.mobExtension(clsLIZIZ);
                detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0M4F
                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void onExit() {
                        IDetailFeedListener.DefaultImpls.onExit(this);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJLIIL(Aweme aweme2) {
                        IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme2);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void O1(DetailDataEvent detailDataEvent) {
                        IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                    public final void LJIIJ(Aweme aweme2) {
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        Function1<Aweme, Unit> function1 = aLambdaS932S0100000_48;
                        if (function1 != null) {
                            function1.invoke(aweme2);
                        }
                    }
                }, c2253051D0i.LJ);
                Class<?> clsLIZLLL2 = C1406180maT.LIZIZ.LIZLLL();
                if ((clsLIZLLL2 instanceof Class) && clsLIZLLL2 != null) {
                    detailFeedRouterBuildRoute.componentExtension(clsLIZLLL2);
                }
                detailFeedRouterBuildRoute.uiExtension(StoryDetailFeedUIExtension.class);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", profileDetailParamLJ.getEnterFrom());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_moment_feed_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.storytab.logic.StoryTabFeedDetailLauncher", "com.ss.android.ugc.aweme.storytab.logic.StoryTabFeedDetailLauncher", "openDetail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;ZLcom/ss/android/ugc/aweme/storytab/listdata/StoryFeedPageLoader;Lkotlin/jvm/functions/Function1;)V", "0");
                detailFeedRouterBuildRoute.withParam(bundleLIZ);
                View view3 = c2253051D0i.LIZ;
                if (view3 != null) {
                    C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view3, view3.getWidth(), c2253051D0i.LIZ.getHeight());
                    Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                    detailFeedRouterBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
                }
                detailFeedRouterBuildRoute.open();
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        LyricChooseMusicFragment lyricChooseMusicFragment = (LyricChooseMusicFragment) aLambdaS321S0300000_48.l2;
        LyricChooseMusicDataModel.CurMusicFrom curMusicFrom = (LyricChooseMusicDataModel.CurMusicFrom) aLambdaS321S0300000_48.l1;
        lyricChooseMusicFragment.getClass();
        String strBV = LyricChooseMusicFragment.BV(curMusicFrom);
        if (!Intrinsics.areEqual(strBV, "search_music")) {
            LyricChooseMusicDataModel lyricChooseMusicDataModelJV = ((LyricChooseMusicFragment) aLambdaS321S0300000_48.l2).JV();
            MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS321S0300000_48.l0;
            LyricChooseMusicDataModel.CurMusicFrom from = (LyricChooseMusicDataModel.CurMusicFrom) aLambdaS321S0300000_48.l1;
            lyricChooseMusicDataModelJV.getClass();
            Intrinsics.checkNotNullParameter(from, "from");
            lyricChooseMusicDataModelJV.b = musicBuzModel;
            lyricChooseMusicDataModelJV.c = from;
            MusicPlayerV2 musicPlayerV2 = ((LyricChooseMusicFragment) aLambdaS321S0300000_48.l2).q;
            if (musicPlayerV2 != null) {
                musicPlayerV2.LJFF((MusicBuzModel) aLambdaS321S0300000_48.l0);
            }
            ChooseMusicLyricRequest chooseMusicLyricRequestHV = ((LyricChooseMusicFragment) aLambdaS321S0300000_48.l2).HV();
            LyricChooseMusicFragment lyricChooseMusicFragment2 = (LyricChooseMusicFragment) aLambdaS321S0300000_48.l2;
            LyricChooseMusicDataModel.CurMusicFrom curMusicFrom2 = (LyricChooseMusicDataModel.CurMusicFrom) aLambdaS321S0300000_48.l1;
            MusicBuzModel musicBuzModel2 = (MusicBuzModel) aLambdaS321S0300000_48.l0;
            lyricChooseMusicFragment2.getClass();
            C1234190i74.LIZ.LJFF().LJJJJIZL(strBV, chooseMusicLyricRequestHV.getEnterFrom(), musicBuzModel2.getMusic().getMid(), chooseMusicLyricRequestHV.getCreationId(), LyricChooseMusicFragment.vV(curMusicFrom2), LyricChooseMusicFragment.wV(curMusicFrom2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.19Jq, X.1DUe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, android.view.View, android.widget.ImageView, com.bytedance.lighten.loader.SmartImageView] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        BaseFeedPlayerView baseFeedPlayerView;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS321S0300000_48.l0;
        Context context = null;
        if (videoItemParams != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = baseFeedPlayerView.LJII();
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null && (view = ((FormatBackgroundPresenter) aLambdaS321S0300000_48.l2).u) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jgw);
        }
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewGroup != 0) {
            final View view2 = (View) aLambdaS321S0300000_48.l1;
            final FormatBackgroundPresenter formatBackgroundPresenter = (FormatBackgroundPresenter) aLambdaS321S0300000_48.l2;
            VideoItemParams videoItemParams2 = (VideoItemParams) aLambdaS321S0300000_48.l0;
            viewGroup.setVisibility(0);
            if (viewGroup.getChildCount() == 0) {
                if (view2 != null) {
                    context = view2.getContext();
                }
                ?? smartImageView = new SmartImageView(context);
                smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                objectRef.element = smartImageView;
                viewGroup.addView((View) smartImageView, 0, new FrameLayout.LayoutParams(-1, -1, 17));
            } else {
                objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            }
            View view3 = (View) objectRef.element;
            if (view3 != null) {
                view3.setId(R.id.p45);
                SceneContextHookUtil.setViewInvokePoint(view3, "com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatBackgroundPresenter$onAsyncBind$1.invoke()");
            }
            SmartImageView smartImageView2 = (SmartImageView) objectRef.element;
            formatBackgroundPresenter.v = smartImageView2;
            if (smartImageView2 != null) {
                formatBackgroundPresenter.LJJJIL(smartImageView2, videoItemParams2, false);
                formatBackgroundPresenter.LJJJJ();
            }
            ?? r1 = new InterfaceC21561519Jq() { // from class: X.1DUe
                @Override // X.InterfaceC21561519Jq
                public final void LIZ(Activity activity, int i, int i2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    View view4 = view2;
                    if (view4 != null) {
                        final FormatBackgroundPresenter formatBackgroundPresenter2 = formatBackgroundPresenter;
                        TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.1DUf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                formatBackgroundPresenter2.LJJJJ();
                            }
                        });
                    }
                }
            };
            formatBackgroundPresenter.w = r1;
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            Intrinsics.checkNotNull(r1);
            iPadCommonServiceDelegate.LJIJJ(r1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS321S0300000_48 aLambdaS321S0300000_48) {
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        String name;
        String aid;
        String uid;
        String displayName;
        IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
        C14K2 c14k2 = new C14K2();
        SessionInfo sessionInfo = (SessionInfo) aLambdaS321S0300000_48.l1;
        ShowImFeedShareAnimHelper showImFeedShareAnimHelper = (ShowImFeedShareAnimHelper) aLambdaS321S0300000_48.l2;
        Integer numValueOf = null;
        String str = "";
        if (sessionInfo instanceof SingleSessionInfo) {
            SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
            IMUser fromUser = singleSessionInfo.getFromUser();
            if (fromUser == null || (uid = fromUser.getUid()) == null) {
                uid = "";
            }
            c14k2.LJIILL = uid;
            IMUser fromUser2 = singleSessionInfo.getFromUser();
            if (fromUser2 != null) {
                fromUser2.getSecUid();
            }
            IMUser fromUser3 = singleSessionInfo.getFromUser();
            if (fromUser3 != null && (displayName = fromUser3.getDisplayName()) != null) {
                str = displayName;
            }
            c14k2.LJIILLIIL = str;
            IMUser fromUser4 = singleSessionInfo.getFromUser();
            if (fromUser4 != null) {
                fromUser4.getFollowStatus();
            }
        } else if (sessionInfo instanceof GroupSessionInfo) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                str = name;
            }
            c14k2.LJIILLIIL = str;
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (conversationLJII2 != null) {
                lValueOf = Long.valueOf(conversationLJII2.getConversationShortId());
            } else {
                lValueOf = null;
            }
            c14k2.LJIJ = lValueOf;
            sessionInfo.getConversationId();
        }
        c14k2.LJ = C1340330ksG.LIZ(showImFeedShareAnimHelper.LIZIZ.LJIIIIZZ());
        Aweme awemeLIZ = C1340330ksG.LIZ(showImFeedShareAnimHelper.LIZIZ.LJIIIIZZ());
        if (awemeLIZ != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        c14k2.LIZJ = aid;
        Aweme awemeLIZ2 = C1340330ksG.LIZ(showImFeedShareAnimHelper.LIZIZ.LJIIIIZZ());
        if (awemeLIZ2 != null) {
            numValueOf = Integer.valueOf(awemeLIZ2.getAwemeType());
        }
        c14k2.LIZLLL = numValueOf;
        c14k2.LIZ = true;
        C19273510Lq c19273510Lq = new C19273510Lq();
        c19273510Lq.LIZ = "message";
        c19273510Lq.LIZIZ = "video_detail_page";
        c19273510Lq.LJII = "live_cover";
        c19273510Lq.LJIIIZ = "invite_panel";
        c14k2.LIZIZ = c19273510Lq;
        iManageRoomServiceLJIIJJI.LIZJ((Context) aLambdaS321S0300000_48.l0, c14k2);
        C1854550yFe.LJLJL(C0FQE.LIZIZ().getUid(), "co_play_watch", "video_detail_page");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(Context context, PushSettings pushSettings, AbstractC2251971CyO abstractC2251971CyO, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = pushSettings;
        this.l2 = abstractC2251971CyO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(Context context, SessionInfo sessionInfo, ShowImFeedShareAnimHelper showImFeedShareAnimHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = sessionInfo;
        this.l2 = showImFeedShareAnimHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Integer num, Integer num2, int i) {
        super(0);
        this.$t = i;
        this.l0 = onAudioFocusChangeListener;
        this.l2 = num;
        this.l1 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(VideoItemParams videoItemParams, FormatBackgroundPresenter formatBackgroundPresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l2 = formatBackgroundPresenter;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(AbsLigoEventProcessPlugin absLigoEventProcessPlugin, LigoDecisionDsl ligoDecisionDsl, ILigoDecisionCallback iLigoDecisionCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = absLigoEventProcessPlugin;
        this.l1 = ligoDecisionDsl;
        this.l0 = iLigoDecisionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(C1DXJ c1dxj, View view, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1dxj;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS321S0300000_48(C2342941Ggj c2342941Ggj, C2342941Ggj c2342941Ggj2, Boolean bool, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = c2342941Ggj;
        this.l1 = c2342941Ggj2;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS321S0300000_48(SocialInnerPushWidgetNB socialInnerPushWidgetNB, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = socialInnerPushWidgetNB;
        this.l1 = view;
        this.l0 = view2;
    }
}
