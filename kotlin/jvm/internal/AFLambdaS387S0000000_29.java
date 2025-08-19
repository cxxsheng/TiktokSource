package kotlin.jvm.internal;

import O.O;
import X.AbstractC1407010mbo;
import X.AbstractC20837916Zi;
import X.AnonymousClass0436;
import X.C01OI;
import X.C0IID;
import X.C0LWJ;
import X.C0R30;
import X.C1283704tU;
import X.C1354070lEQ;
import X.C1354320lEp;
import X.C1354330lEq;
import X.C1354380lEv;
import X.C1354400lEx;
import X.C1354610lFI;
import X.C1354620lFJ;
import X.C1354630lFK;
import X.C1354640lFL;
import X.C1356390lIA;
import X.C1360870lPO;
import X.C1362550lS6;
import X.C1367420lZx;
import X.C1367620laH;
import X.C1367840lad;
import X.C1367960lap;
import X.C1368030law;
import X.C1368050lay;
import X.C1368300lbN;
import X.C1368780lc9;
import X.C1368880lcJ;
import X.C1368890lcK;
import X.C1369390ld8;
import X.C1369910ldy;
import X.C1370950lfe;
import X.C1371030lfm;
import X.C1371750lgw;
import X.C1371820lh3;
import X.C1371830lh4;
import X.C1371840lh5;
import X.C1371860lh7;
import X.C1372030lhO;
import X.C1373200ljH;
import X.C1373270ljO;
import X.C1373490ljk;
import X.C1373580ljt;
import X.C1373810lkG;
import X.C1373920lkR;
import X.C1374300ll3;
import X.C1374370llA;
import X.C1374760lln;
import X.C1374960lm7;
import X.C1374980lm9;
import X.C1375860lnZ;
import X.C1376110lny;
import X.C1378280lrT;
import X.C1378300lrV;
import X.C1378540lrt;
import X.C1380200luZ;
import X.C1380390lus;
import X.C1381520lwh;
import X.C1385880m3j;
import X.C1386290m4O;
import X.C1386310m4Q;
import X.C1387700m6f;
import X.C1388360m7j;
import X.C1389030m8o;
import X.C1389930mAG;
import X.C1391680mD5;
import X.C1391920mDT;
import X.C1392600mEZ;
import X.C1393040mFH;
import X.C1393070mFK;
import X.C1393080mFL;
import X.C1393100mFN;
import X.C1393120mFP;
import X.C1393250mFc;
import X.C1393260mFd;
import X.C1393420mFt;
import X.C1396220mKP;
import X.C1396230mKQ;
import X.C1404260mXN;
import X.C1405120mYl;
import X.C1406120maN;
import X.C1406170maS;
import X.C1406380man;
import X.C1406990mbm;
import X.C1409240mfP;
import X.C1476605jV;
import X.C1632560sTb;
import X.C16ET;
import X.C16ZU;
import X.C1754050vdY;
import X.C1760190vnS;
import X.C1771850w6G;
import X.C1771910w6M;
import X.C1789000wXv;
import X.C1853500yDx;
import X.C194921117s;
import X.C19785612Mp;
import X.C19813712Xk;
import X.C1DQS;
import X.C1FEY;
import X.C20646215jt;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2301201Evb;
import X.C2311641FTr;
import X.C535270KsE;
import X.C693630R2o;
import X.C693740R2z;
import X.C701010RUy;
import X.C716760RxH;
import X.C730400SeB;
import X.C765500Tth;
import X.C809602zD;
import X.C813402zp;
import X.C937503ek;
import X.InterfaceC1354200lEd;
import X.InterfaceC1367490la4;
import X.InterfaceC1367560laB;
import X.InterfaceC1389380m9N;
import X.InterfaceC1404450mXg;
import X.InterfaceC1406230maY;
import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.livesdk.service.UserSearchServiceV2;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelState;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.learning.utils.annotation.LearningFeedException;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.heytap.mcssdk.constant.MessageConstant;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRouterConstant$EnterMethod;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.closefriends.feed.entity.CloseGroupStruct;
import com.ss.android.ugc.aweme.closefriends.feed.service.MomentFeedResponse;
import com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor;
import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.aweme.closefriends.notes.NotesDataCenter;
import com.ss.android.ugc.aweme.closefriends.notes.NotesDataRepository;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.closefriends.notes.UpdateOpType;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.effectplatform.EPTCColorDropInterceptor;
import com.ss.android.ugc.aweme.event.MomentPostType;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.RecordRequestOptiPrefetchFilterNExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.filter.widget.FilterTitleBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListRepo$loadByCache$1$2;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerInstances;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.EcAssetPreviewViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.MediaPreviewState;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListActivity;
import com.ss.android.ugc.aweme.message2.settings.SettingsFlashbackMoveBackShowCount;
import com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishFinishParam;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishState;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Result;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.ClickFrom;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettings;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerListResponse;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelStates;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelState;
import com.ss.android.ugc.aweme.textcorrection.ErrorTextDataRes;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyResetViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyTabViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.PanelStatus;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.NotesType;
import com.ss.android.ugc.aweme.usercenter.model.UCNotesInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyComponent$onCreate$1$2$1;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyComponent$onCreate$1$3$1;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyComponent$onCreate$1$4$1;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyState;
import com.ss.android.ugc.gamora.editor.cutsame.viewModel.CutSameShowState;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterState;
import com.ss.android.ugc.gamora.editor.filter.core.FilterItemIconStyle;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketState;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketViewModel;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.streamedit.StreamEditState;
import com.ss.android.ugc.gamora.editor.text.content.TextContentState;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarState;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import com.ss.ugc.aweme.CFStruct;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public class AFLambdaS387S0000000_29 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(455);
    public final int $t;

    public static AFLambdaS387S0000000_29 get$arr$(int i) {
        AFLambdaS387S0000000_29 aFLambdaS387S0000000_29 = (AFLambdaS387S0000000_29) arr$.get(i);
        if (aFLambdaS387S0000000_29 != null) {
            return aFLambdaS387S0000000_29;
        }
        arr$.compareAndSet(i, null, new AFLambdaS387S0000000_29(i));
        return (AFLambdaS387S0000000_29) arr$.get(i);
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
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            case 369:
                return invoke$369(this, obj);
            case 370:
                return invoke$370(this, obj);
            case 371:
                return invoke$371(this, obj);
            case 372:
                return invoke$372(this, obj);
            case 373:
                return invoke$373(this, obj);
            case 374:
                return invoke$374(this, obj);
            case 375:
                return invoke$375(this, obj);
            case 376:
                return invoke$376(this, obj);
            case 377:
                return invoke$377(this, obj);
            case 378:
                return invoke$378(this, obj);
            case 379:
                return invoke$379(this, obj);
            case 380:
                return invoke$380(this, obj);
            case 381:
                return invoke$381(this, obj);
            case 382:
                return invoke$382(this, obj);
            case 383:
                return invoke$383(this, obj);
            case 384:
                return invoke$384(this, obj);
            case 385:
                return invoke$385(this, obj);
            case 386:
                return invoke$386(this, obj);
            case 387:
                return invoke$387(this, obj);
            case 388:
                return invoke$388(this, obj);
            case 389:
                return invoke$389(this, obj);
            case 390:
                return invoke$390(this, obj);
            case 391:
                return invoke$391(this, obj);
            case 392:
                return invoke$392(this, obj);
            case 393:
                return invoke$393(this, obj);
            case 394:
                return invoke$394(this, obj);
            case 395:
                return invoke$395(this, obj);
            case 396:
                return invoke$396(this, obj);
            case 397:
                return invoke$397(this, obj);
            case 398:
                return invoke$398(this, obj);
            case 399:
                return invoke$399(this, obj);
            case 400:
                return invoke$400(this, obj);
            case 401:
                return invoke$401(this, obj);
            case 402:
                return invoke$402(this, obj);
            case 403:
                return invoke$403(this, obj);
            case 404:
                return invoke$404(this, obj);
            case 405:
                return invoke$405(this, obj);
            case 406:
                return invoke$406(this, obj);
            case 407:
                return invoke$407(this, obj);
            case 408:
                return invoke$408(this, obj);
            case 409:
                return invoke$409(this, obj);
            case 410:
                return invoke$410(this, obj);
            case 411:
                return invoke$411(this, obj);
            case 412:
                return invoke$412(this, obj);
            case 413:
                return invoke$413(this, obj);
            case 414:
                return invoke$414(this, obj);
            case 415:
                return invoke$415(this, obj);
            case 416:
                return invoke$416(this, obj);
            case 417:
                return invoke$417(this, obj);
            case 418:
                return invoke$418(this, obj);
            case 419:
                return invoke$419(this, obj);
            case 420:
                return invoke$420(this, obj);
            case 421:
                return invoke$421(this, obj);
            case 422:
                return invoke$422(this, obj);
            case 423:
                return invoke$423(this, obj);
            case 424:
                return invoke$424(this, obj);
            case 425:
                return invoke$425(this, obj);
            case 426:
                return invoke$426(this, obj);
            case 427:
                return invoke$427(this, obj);
            case 428:
                return invoke$428(this, obj);
            case 429:
                return invoke$429(this, obj);
            case 430:
                return invoke$430(this, obj);
            case 431:
                return invoke$431(this, obj);
            case 432:
                return invoke$432(this, obj);
            case 433:
                return invoke$433(this, obj);
            case 434:
                return invoke$434(this, obj);
            case 435:
                return invoke$435(this, obj);
            case 436:
                return invoke$436(this, obj);
            case 437:
                return invoke$437(this, obj);
            case 438:
                return invoke$438(this, obj);
            case 439:
                return invoke$439(this, obj);
            case 440:
                return invoke$440(this, obj);
            case 441:
                return invoke$441(this, obj);
            case 442:
                return invoke$442(this, obj);
            case 443:
                return invoke$443(this, obj);
            case 444:
                return invoke$444(this, obj);
            case 445:
                return invoke$445(this, obj);
            case 446:
                return invoke$446(this, obj);
            case 447:
                return invoke$447(this, obj);
            case 448:
                return invoke$448(this, obj);
            case 449:
                return invoke$449(this, obj);
            case 450:
                return invoke$450(this, obj);
            case 451:
                return invoke$451(this, obj);
            case 452:
                return invoke$452(this, obj);
            case 453:
                return invoke$453(this, obj);
            case 454:
                return invoke$454(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS387S0000000_29(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        BaseNetResponse it = (BaseNetResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        BaseNetResponse it = (BaseNetResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ((C16ET) obj).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.height = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ((Boolean) obj).booleanValue();
        EventBusWrapper.post(new C1389030m8o());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Lifecycle it = (Lifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new EcAssetPreviewViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "dy_text_template";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextView textView = (TextView) obj;
        if (textView != null) {
            textView.setTypeface(null, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextView textView = (TextView) obj;
        if (textView != null) {
            textView.setTypeface(null, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C19813712Xk.LIZIZ.LIZIZ("IndicatorLiveDataController#IndicatorLiveDataController -> delayHideIndicator error", null, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText("已添加到收藏");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f081446);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C20646215jt it = (C20646215jt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText("已添加到收藏");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f081446);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367420lZx it = (C1367420lZx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        RelationLog.i("SetSettingChecker", "check success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        UploadAuthKeyConfig it = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1283704tU setState = (C1283704tU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1283704tU.LIZ(setState, false, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1283704tU setState = (C1283704tU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1283704tU.LIZ(setState, true, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ErrorTextDataRes it = (ErrorTextDataRes) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String originalText = it.getOriginalText();
        if (originalText == null) {
            return "*";
        }
        return originalText;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1386290m4O setState = (C1386290m4O) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1386290m4O.LIZ(setState, null, false, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1386290m4O setState = (C1386290m4O) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1386290m4O.LIZ(setState, null, true, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1386290m4O setState = (C1386290m4O) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1386290m4O.LIZ(setState, null, false, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1283704tU setState = (C1283704tU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1283704tU.LIZ(setState, false, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1283704tU setState = (C1283704tU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1283704tU.LIZ(setState, true, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.ERROR) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.ERROR) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082e30);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "dy_text_template";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.ERROR) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.ERROR) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String searchWord = (String) obj;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect().getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect().getEffectId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect().getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect().getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect().getEffectId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEffect().getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373810lkG setState = (C1373810lkG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373810lkG.LIZ(setState, false, null, false, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373810lkG setState = (C1373810lkG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373810lkG.LIZ(setState, false, null, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373810lkG setState = (C1373810lkG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373810lkG.LIZ(setState, false, null, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1391680mD5 it = (C1391680mD5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373490ljk element = (C1373490ljk) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        element.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373490ljk element = (C1373490ljk) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        element.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "videocover_template_text";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "cover_text_template";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ValueAnimator it = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1369910ldy buildInfiniFilterData = (C1369910ldy) obj;
        Intrinsics.checkNotNullParameter(buildInfiniFilterData, "$this$buildInfiniFilterData");
        buildInfiniFilterData.LIZIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374980lm9 setState = (C1374980lm9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374980lm9.LIZ(setState, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374980lm9 setState = (C1374980lm9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374980lm9.LIZ(setState, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, true, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, true, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, true, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374300ll3.LIZ(setState, false, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        InfoStickerEffect infoStickerEffect = (InfoStickerEffect) obj;
        Intrinsics.checkNotNullParameter(infoStickerEffect, "infoStickerEffect");
        return new C1380200luZ(infoStickerEffect);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "subtitles_template";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "dy_text_template";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditRedPacketViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        TextTemplateEffectHelper.LJI = "dy_text_template";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.ERROR) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        if (((CommonUiState) obj) == CommonUiState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        InfoStickerEffect it = (InfoStickerEffect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        InfoStickerEffect it = (InfoStickerEffect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CloseFriendsStatusResponse cfStatusResponse = (CloseFriendsStatusResponse) obj;
        Intrinsics.checkNotNullParameter(cfStatusResponse, "cfStatusResponse");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C194921117s.LIZIZ.LJIILJJIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        IMomentPublishModel it = (IMomentPublishModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(NotesDataCenter.LIZLLL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368780lc9 it = (C1368780lc9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Set set = (Set) obj;
        UserSearchServiceV2 userSearchServiceV2 = UserSearchServiceV2.LIZ;
        Intrinsics.checkNotNull(set);
        UserSearchServiceV2.LIZJ(set);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C730400SeB it = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJI = -1.0f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        AbstractC20837916Zi it = (AbstractC20837916Zi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C16ZU);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1391680mD5 it = (C1391680mD5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZLLL(parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b89);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(Boolean.FALSE, "is_did_first_request");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367420lZx it = (C1367420lZx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367420lZx it = (C1367420lZx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextView desc = (TextView) obj;
        Intrinsics.checkNotNullParameter(desc, "desc");
        desc.setText(R.string.__res_0x7f118c92);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Intrinsics.checkNotNullParameter((Throwable) obj, "<unused var>");
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ContextWrapper(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        final View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new InterfaceC1367560laB(it) { // from class: X.0la7
            public final View LIZ;
            public View.OnClickListener LIZIZ;
            public boolean LIZJ;

            {
                int i;
                Intrinsics.checkNotNullParameter(it, "applyToAllView");
                this.LIZ = it;
                if (this.LIZJ) {
                    i = 0;
                } else {
                    i = 8;
                }
                it.setVisibility(i);
            }

            @Override // X.InterfaceC1367560laB
            public final void LIZ(ACListenerS53S0100000_16 aCListenerS53S0100000_16) {
                this.LIZIZ = aCListenerS53S0100000_16;
                if (this.LIZJ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, aCListenerS53S0100000_16);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, null);
                }
            }

            @Override // X.InterfaceC1367560laB
            public final void setEnable(boolean z) {
                int i;
                this.LIZJ = z;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.LIZ.setVisibility(i);
                if (this.LIZJ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, this.LIZIZ);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        final FilterTitleBar it = (FilterTitleBar) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new InterfaceC1367490la4(it) { // from class: X.0laA
            public final FilterTitleBar LIZ;
            public View.OnClickListener LIZIZ;
            public View.OnClickListener LIZJ;
            public View.OnClickListener LIZLLL;
            public boolean LJ;
            public boolean LJFF;

            @Override // X.InterfaceC1367490la4
            public final void LIZIZ(boolean z) {
                this.LIZ.setAdjustmentNewTagVisible(z);
            }

            @Override // X.InterfaceC1367490la4
            public final void LIZLLL(boolean z) {
                this.LIZ.setFilterTabSelected(z);
            }

            {
                Intrinsics.checkNotNullParameter(it, "defaultTitleBarContainer");
                this.LIZ = it;
            }

            @Override // X.InterfaceC1367490la4
            public final void LJ(ACListenerS53S0100000_16 aCListenerS53S0100000_16) {
                this.LIZLLL = aCListenerS53S0100000_16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._1mn_res_0x7f0ab3be), aCListenerS53S0100000_16);
            }

            @Override // X.InterfaceC1367490la4
            public final void LJFF(ACListenerS53S0100000_16 aCListenerS53S0100000_16) {
                this.LIZIZ = aCListenerS53S0100000_16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lkk), aCListenerS53S0100000_16);
            }

            @Override // X.InterfaceC1367490la4
            public final void LJI(ACListenerS53S0100000_16 aCListenerS53S0100000_16) {
                this.LIZJ = aCListenerS53S0100000_16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lkl), aCListenerS53S0100000_16);
            }

            @Override // X.InterfaceC1367490la4
            public final void setEnable(boolean z) {
                int i;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.LIZ.setVisibility(i);
            }

            @Override // X.InterfaceC1367490la4
            public final void LIZJ(boolean z) {
                this.LJ = z;
                this.LIZ.setAdjustmentGroupVisible(z);
                if (this.LJ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._0m__res_0x7f0aad7d), null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._0m2_res_0x7f0aad72), this.LIZLLL);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._0m__res_0x7f0aad7d), null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._0m2_res_0x7f0aad72), null);
                }
            }

            @Override // X.InterfaceC1367490la4
            public final void LIZ(boolean z) {
                this.LJFF = z;
                this.LIZ.setCancelButtonVisible(z);
                this.LIZ.setConfirmButtonVisible(z);
                if (this.LJFF) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lkk), this.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lkl), this.LIZJ);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lkk), null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lkl), null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_CLICK_PLAYER_PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1378280lrT boxData = (C1378280lrT) obj;
        Intrinsics.checkNotNullParameter(boxData, "boxData");
        boxData.LJIIIIZZ = C1378300lrV.LIZLLL;
        boxData.LJII = C1378300lrV.LIZJ;
        float f = C1378300lrV.LJFF;
        boxData.LJ = f;
        boxData.LJFF = f;
        boxData.LJI = C1378300lrV.LJI * 2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2311641FTr(it, false, new AccelerateDecelerateInterpolator(), new AccelerateDecelerateInterpolator(), 300L, 300L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = -2;
        updateLayoutParams.topMargin = DuxUnitExtensionKt.LJIIIIZZ(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = DuxUnitExtensionKt.LJIIIIZZ(64);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = DuxUnitExtensionKt.LJIIIIZZ(164);
        updateLayoutParams.topMargin = DuxUnitExtensionKt.LJIIIIZZ(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        EventBusWrapper.post(new C1389030m8o());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String string;
        EpisodeHighlight episodeHighlight = (EpisodeHighlight) ((Pair) obj).getSecond();
        if (episodeHighlight == null || (string = Long.valueOf(episodeHighlight.highlightEpisodeId).toString()) == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MediaPreviewState setState = (MediaPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.previewStartEvent, setState.previewStopEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        FilterPanelState setState = (FilterPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.selectedFilter, setState.disableFilter, setState.data, new JediUnitEvent(), setState.pendingSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MediaPreviewState setState = (MediaPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.previewStartEvent, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MediaPreviewState setState = (MediaPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.previewStartEvent, setState.previewStopEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Memento it = (Memento) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Memento it = (Memento) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, false, 0, 0, null, false, 0, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, true, 0, 0, null, false, 0, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, false, 0, 0, ToolsSeekBarState.Action.DRAG, true, 0, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        FilterPanelState setStateImmediate = (FilterPanelState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, null, setStateImmediate.disableFilter, setStateImmediate.data, setStateImmediate.enterFilterBoxEvent, setStateImmediate.pendingSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, false, 0, 0, ToolsSeekBarState.Action.RELEASE, false, 0, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, false, 0, 0, null, false, 0, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374960lm7 setState = (C1374960lm7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374960lm7.LIZ(setState, null, new JediUnitEvent(), null, null, null, null, null, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374960lm7 setState = (C1374960lm7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374960lm7.LIZ(setState, new JediUnitEvent(), null, null, null, null, null, null, 126);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374960lm7 setState = (C1374960lm7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374960lm7.LIZ(setState, null, null, null, null, new JediUnitEvent(), null, null, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventMapBuilder memoryAggregateTrack = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
        memoryAggregateTrack.appendParam("sub_stage", "from_complete_cache");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventMapBuilder memoryAggregateTrack = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
        memoryAggregateTrack.appendParam("sub_stage", "from_aggregating_more");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventMapBuilder memoryAggregateTrack = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
        memoryAggregateTrack.appendParam("sub_stage", "from_aggregating_cache");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventMapBuilder memoryAggregateTrack = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
        memoryAggregateTrack.appendParam("sub_stage", "from_aggregated_db");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        FilterPanelState setState = (FilterPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.selectedFilter, false, setState.data, setState.enterFilterBoxEvent, setState.pendingSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventMapBuilder memoryAggregateTrack = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
        memoryAggregateTrack.appendParam("sub_stage", "from_aggregating");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1388360m7j it = (C1388360m7j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String source_ = it.LIZ.getSource_();
        Intrinsics.checkNotNullExpressionValue(source_, "getSource_(...)");
        return source_;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Memento it = (Memento) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Memento it = (Memento) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_CLICK_TEMPLATE_EDIT_PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterMethod("click_favourite_tab");
        mob.setEnterFrom("favorite_tab");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterMethod("click_favourite_tab");
        mob.setEnterFrom("favorite_tab");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        LaunchConfig launcherConfig = (LaunchConfig) obj;
        Intrinsics.checkNotNullParameter(launcherConfig, "$this$launcherConfig");
        launcherConfig.mob(get$arr$(139));
        launcherConfig.setHasAweme(false);
        launcherConfig.setVerifyAuthorization(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_CLICK_GRIDVIEW_PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "close");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "help");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368880lcJ sceneBuilder = (C1368880lcJ) obj;
        Intrinsics.checkNotNullParameter(sceneBuilder, "sceneBuilder");
        sceneBuilder.LIZ = get$arr$(163);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368890lcK configBuilder = (C1368890lcK) obj;
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        configBuilder.LIZIZ = get$arr$(164);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367620laH config = (C1367620laH) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZ(FilterItemIconStyle.Rect);
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterMethod("click_flashback_entrance");
        mob.setEnterFrom("message");
        mob.setShootEnterFrom("flashback_online_board");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1385880m3j creativePopoverLocation = (C1385880m3j) obj;
        Intrinsics.checkNotNullParameter(creativePopoverLocation, "$this$creativePopoverLocation");
        creativePopoverLocation.LIZ = 48;
        DuxPopoverPrompt.ArrowLocation arrowLocation = DuxPopoverPrompt.ArrowLocation.MIDDLE;
        Intrinsics.checkNotNullParameter(arrowLocation, "<set-?>");
        creativePopoverLocation.LIZIZ = arrowLocation;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check failed ");
        sb.append(((Throwable) obj).getMessage());
        RelationLog.LIZ("SetSettingChecker", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String str;
        TextTemplateEffectHelper TextTemplateEffectHelper = (TextTemplateEffectHelper) obj;
        Intrinsics.checkNotNullParameter(TextTemplateEffectHelper, "$this$TextTemplateEffectHelper");
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            str = "videocovernewtext";
        } else {
            str = "videocovertext";
        }
        TextTemplateEffectHelper.LJI = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String str = (String) obj;
        InterfaceC1354200lEd interfaceC1354200lEd = (InterfaceC1354200lEd) InfoStickerInstances.LIZJ.getValue();
        Intrinsics.checkNotNull(str);
        EffectCategoryModel effectCategoryModelLJ = interfaceC1354200lEd.LJ(str);
        Intrinsics.checkNotNull(effectCategoryModelLJ);
        return effectCategoryModelLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1386310m4Q setState = (C1386310m4Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1386310m4Q.LIZ(setState, null, false, null, true, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1386310m4Q setState = (C1386310m4Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1386310m4Q.LIZ(setState, null, false, null, false, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1386310m4Q setState = (C1386310m4Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1386310m4Q.LIZ(setState, null, false, null, false, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        InterfaceC1389380m9N it = (InterfaceC1389380m9N) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != MemoriesEntranceType.LOCAL && it.getType() != MemoriesEntranceType.CLOUD) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        C19785612Mp c19785612Mp = new C19785612Mp();
        c19785612Mp.LIZJ = CollectionsKt__CollectionsJVMKt.listOf(new EPTCColorDropInterceptor(true, 6));
        effectplatform.setEffectNetWorker(c19785612Mp);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        LearningFeedException.Companion.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("learning_feed_exception");
        sb.append(0);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EditStickerPanelState setState = (EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, setState.selectEffectEvent, setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, setState.launchSearchPanel, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367620laH config = (C1367620laH) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZ(FilterItemIconStyle.Rect);
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1356390lIA setState = (C1356390lIA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Map exclusionMap = MapsKt__MapsKt.emptyMap();
        setState.getClass();
        Intrinsics.checkNotNullParameter(exclusionMap, "exclusionMap");
        return new C1356390lIA((Map<String, Boolean>) exclusionMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1356390lIA setState = (C1356390lIA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Map exclusionMap = MapsKt__MapsKt.emptyMap();
        setState.getClass();
        Intrinsics.checkNotNullParameter(exclusionMap, "exclusionMap");
        return new C1356390lIA((Map<String, Boolean>) exclusionMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374760lln setState = (C1374760lln) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374760lln.LIZ(setState, false, false, null, null, null, null, null, null, null, 2046);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374760lln setState = (C1374760lln) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374760lln.LIZ(setState, false, false, null, null, null, null, new UIEvent(Boolean.FALSE), null, null, 1981);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374760lln setState = (C1374760lln) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374760lln.LIZ(setState, false, false, null, null, null, null, null, null, null, 2045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374760lln setState = (C1374760lln) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374760lln.LIZ(setState, true, false, null, null, null, null, null, null, null, 2046);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374760lln setState = (C1374760lln) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374760lln.LIZ(setState, false, true, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, 2029);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373810lkG setState = (C1373810lkG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373810lkG.LIZ(setState, true, null, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373810lkG setState = (C1373810lkG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373810lkG.LIZ(setState, false, null, true, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373810lkG setState = (C1373810lkG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373810lkG.LIZ(setState, true, null, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373580ljt setState = (C1373580ljt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373580ljt.LIZ(setState, false, false, 0, 0, ToolsSeekBarState.Action.DRAG, false, true, null, 175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373580ljt setState = (C1373580ljt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373580ljt.LIZ(setState, false, false, 0, 0, ToolsSeekBarState.Action.RELEASE, false, false, null, 175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373580ljt setState = (C1373580ljt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373580ljt.LIZ(setState, false, false, 0, 0, ToolsSeekBarState.Action.PAUSE, false, false, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373580ljt setState = (C1373580ljt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373580ljt.LIZ(setState, false, false, 0, 0, ToolsSeekBarState.Action.RESUME, false, false, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396220mKP.LIZ(setState, null, null, null, null, null, 0, 0, null, null, false, false, null, 31743);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, new ArrayList(), null, null, null, null, null, null, 4087);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, new C693630R2o(Boolean.TRUE), null, null, null, null, null, 507);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1378540lrt setState = (C1378540lrt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        JediUnitEvent jediUnitEvent = new JediUnitEvent();
        boolean z = setState.LIZIZ;
        JediUnitEvent jediUnitEvent2 = setState.LIZJ;
        setState.getClass();
        return new C1378540lrt(jediUnitEvent, z, jediUnitEvent2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1378540lrt setState = (C1378540lrt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        JediUnitEvent jediUnitEvent = new JediUnitEvent();
        JediUnitEvent jediUnitEvent2 = setState.LIZ;
        boolean z = setState.LIZIZ;
        setState.getClass();
        return new C1378540lrt(jediUnitEvent2, z, jediUnitEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        GenericEffectPanelStates setState = (GenericEffectPanelStates) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new GenericEffectPanelStates(setState.LIZ, new C693630R2o(Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        GenericEffectPanelStates setState = (GenericEffectPanelStates) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new GenericEffectPanelStates(setState.LIZ, new C693630R2o(Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C2301201Evb setState = (C2301201Evb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2301201Evb.LIZ(setState, false, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C2301201Evb setState = (C2301201Evb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2301201Evb.LIZ(setState, true, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, true, false, 0, 0, null, false, 0, 2035);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, null, false, 0, 2045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, ToolsSeekBarState.Action.DRAG, true, 0, 1659);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, ToolsSeekBarState.Action.RELEASE, false, 0, 1663);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, ToolsSeekBarState.Action.PAUSE, false, 0, 1919);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, ToolsSeekBarState.Action.RESUME, false, 0, 1919);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, true, false, false, 0, 0, null, false, 0, 2035);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, true, false, 0, 0, null, false, 0, 2035);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, null, false, 0, 2045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, ToolsSeekBarState.Action.DRAG, true, 0, 1659);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, 0, ToolsSeekBarState.Action.RESUME, false, 0, 1919);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374370llA setState = (C1374370llA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374370llA.LIZ(setState, 0, null, null, null, false, 0, null, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374370llA setState = (C1374370llA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374370llA.LIZ(setState, 0, null, null, null, false, 2, null, 79);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374370llA setState = (C1374370llA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374370llA.LIZ(setState, 0, null, null, null, false, 2, null, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374370llA setState = (C1374370llA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374370llA.LIZ(setState, 0, null, null, null, false, 1, null, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1374300ll3 setState = (C1374300ll3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1374300ll3(false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, null, null, null, null, null, null, new UIEvent(Boolean.TRUE), null, 3071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, null, null, null, new UIEvent(Boolean.TRUE), null, null, null, null, 4031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, null, null, new UIEvent(Boolean.TRUE), null, null, null, null, null, 4063);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, new UIEvent(Boolean.TRUE), null, null, null, null, null, null, null, 4087);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, new UIEvent(Boolean.TRUE), null, null, null, null, null, null, null, 4087);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, new UIEvent(PanelStatus.LOKI), null, null, null, null, null, null, null, null, null, null, 4094);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, new UIEvent(PanelStatus.NETWORK_ERROR), null, null, null, null, null, null, null, null, null, null, 4094);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, new UIEvent(PanelStatus.SEARCH), null, null, null, null, null, null, null, null, null, null, 4094);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query remote error");
        sb.append(((Throwable) obj).getStackTrace());
        socialLog.LIZIZ("ColorRingStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteLastFrag ");
        sb.append((Integer) obj);
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        effectplatform.setEffectNetWorker(new C1389930mAG());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        effectplatform.setEffectNetWorker(new C1389930mAG());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367620laH config = (C1367620laH) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZ(FilterItemIconStyle.Rect);
        config.LIZIZ = true;
        config.LJ = RecordRequestOptiPrefetchFilterNExp.LIZ();
        config.LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        BeautyTabViewConfig it = (BeautyTabViewConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EditBeautyComponent$onCreate$1$2$1 editBeautyComponent$onCreate$1$2$1 = (EditBeautyComponent$onCreate$1$2$1) new Function4<Context, View, C1393100mFN, C1393080mFL, C1393070mFK>() { // from class: com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyComponent$onCreate$1$2$1
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0mFK] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ C1393070mFK invoke(Context context, View view, C1393100mFN c1393100mFN, C1393080mFL c1393080mFL) {
                Context context2 = context;
                View root = view;
                C1393100mFN viewConfig = c1393100mFN;
                C1393080mFL tabViewBusiness = c1393080mFL;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(root, "root");
                Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
                Intrinsics.checkNotNullParameter(tabViewBusiness, "tabViewBusiness");
                return new C1393040mFH(context2, root, viewConfig, tabViewBusiness) { // from class: X.0mFK
                    @Override // X.C1393040mFH
                    public final void LIZJ(int i) {
                        this.LJ.setHideIndicatorView(true);
                    }

                    @Override // X.C1393040mFH
                    public final void LIZLLL(int i) {
                        this.LJ.setTabMode(1);
                        ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, root, viewConfig, tabViewBusiness);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(root, "parent");
                        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
                        Intrinsics.checkNotNullParameter(tabViewBusiness, "beautyListBusiness");
                    }
                };
            }
        };
        it.getClass();
        Intrinsics.checkNotNullParameter(editBeautyComponent$onCreate$1$2$1, "<set-?>");
        it.LIZ = editBeautyComponent$onCreate$1$2$1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        BeautyResetViewConfig it = (BeautyResetViewConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EditBeautyComponent$onCreate$1$3$1 editBeautyComponent$onCreate$1$3$1 = (EditBeautyComponent$onCreate$1$3$1) new Function4<Context, View, C1393100mFN, C1393250mFc, C1393420mFt>() { // from class: com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyComponent$onCreate$1$3$1
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0mFt] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ C1393420mFt invoke(Context context, View view, C1393100mFN c1393100mFN, C1393250mFc c1393250mFc) {
                Context context2 = context;
                View root = view;
                C1393100mFN viewConfig = c1393100mFN;
                C1393250mFc business = c1393250mFc;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(root, "root");
                Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
                Intrinsics.checkNotNullParameter(business, "business");
                return new C1393260mFd(context2, root, viewConfig, business) { // from class: X.0mFt
                    @Override // X.C1393260mFd
                    public final void LJII() {
                        super.LJII();
                        this.LJFF.setText(this.LIZ.getString(R.string.__res_0x7f1129cb));
                    }

                    @Override // X.C1393260mFd
                    public final void LJIIIZ(Context context3) {
                        Intrinsics.checkNotNullParameter(context3, "context");
                        C1393800mGV c1393800mGV = new C1393800mGV();
                        c1393800mGV.LIZ = context3;
                        String string = context3.getString(R.string.__res_0x7f110cfa);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1393800mGV.LIZIZ = string;
                        String string2 = context3.getString(R.string.__res_0x7f1129cc);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1393800mGV.LIZJ = string2;
                        String string3 = context3.getString(R.string.__res_0x7f110cf8);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        c1393800mGV.LIZLLL = string3;
                        String string4 = context3.getString(R.string.__res_0x7f110cf9);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        c1393800mGV.LJ = string4;
                        c1393800mGV.LJFF = new InterfaceC290640BKp() { // from class: X.0mGZ
                            @Override // X.InterfaceC290640BKp
                            public final void LIZIZ() {
                                this.LIZ.LIZLLL.LJIIJ();
                            }

                            @Override // X.InterfaceC290640BKp
                            public final void LIZ() {
                                LJIIIIZZ();
                                this.LIZ.LIZLLL.LJIIJJI();
                            }
                        };
                        C1393360mFn.LIZ(c1393800mGV);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, root, viewConfig, business);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(root, "parent");
                        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
                        Intrinsics.checkNotNullParameter(business, "business");
                    }
                };
            }
        };
        it.getClass();
        Intrinsics.checkNotNullParameter(editBeautyComponent$onCreate$1$3$1, "<set-?>");
        it.LIZ = editBeautyComponent$onCreate$1$3$1;
        it.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        BeautyListViewConfig it = (BeautyListViewConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ = false;
        EditBeautyComponent$onCreate$1$4$1 editBeautyComponent$onCreate$1$4$1 = (EditBeautyComponent$onCreate$1$4$1) new Function4<Context, View, C1393100mFN, C1393120mFP, C1392600mEZ>() { // from class: com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyComponent$onCreate$1$4$1
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0mEZ] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ C1392600mEZ invoke(Context context, View view, C1393100mFN c1393100mFN, C1393120mFP c1393120mFP) {
                Context context2 = context;
                View root = view;
                C1393100mFN viewConfig = c1393100mFN;
                C1393120mFP business = c1393120mFP;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(root, "root");
                Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
                Intrinsics.checkNotNullParameter(business, "business");
                return new InternalBeautyListView(context2, root, viewConfig, business) { // from class: X.0mEZ
                    @Override // com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView
                    public final void LJIL(ComposerBeauty composerBeauty, String str) {
                        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
                        super.LJIL(composerBeauty, str);
                        C1393120mFP c1393120mFP2 = this.LIZLLL;
                        c1393120mFP2.getClass();
                        c1393120mFP2.LIZ.LJJIJ(composerBeauty);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, root, viewConfig, business);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(root, "parent");
                        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
                        Intrinsics.checkNotNullParameter(business, "beautyListBusiness");
                    }
                };
            }
        };
        Intrinsics.checkNotNullParameter(editBeautyComponent$onCreate$1$4$1, "<set-?>");
        it.LJIJ = editBeautyComponent$onCreate$1$4$1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EditBeautyState setState = (EditBeautyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.panelShow, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CutSameShowState setStateImmediate = (CutSameShowState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(new C0R30(), setStateImmediate.hotMusic);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EditFilterState setState = (EditFilterState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        JediUnitEvent jediUnitEvent = new JediUnitEvent();
        return setState.copy(setState.panelShow, new C693630R2o<>(null), jediUnitEvent, setState.data, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EditFilterState setState = (EditFilterState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.panelShow, setState.curFilter, setState.cancelStatus, setState.data, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367620laH config = (C1367620laH) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZ(FilterItemIconStyle.Rect);
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367620laH config = (C1367620laH) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZ(FilterItemIconStyle.Rect);
        config.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EditRedPacketState setStateImmediate = (EditRedPacketState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.result, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EditRedPacketState setStateImmediate = (EditRedPacketState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.result, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        IPublishStateChangeEvent it = (IPublishStateChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != MomentPublishEventType.FAIL && it.getType() != MomentPublishEventType.SUCCESS) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CustomStickerListResponse it = (CustomStickerListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CustomStickerList data = it.getData();
        if (data != null) {
            return data.getStickerList();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        StreamEditState setState = (StreamEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new StreamEditState(new C0R30(), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        TextContentState setState = (TextContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.bgData, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        effectplatform.setCacheDir(new File(C1FEY.LJJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        creativeMobEvent.appendParam("enter_method", "fold_keyboard");
        creativeMobEvent.appendParam("event_from", "fold_keyboard");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        KeyBoardToolbarState setState = (KeyBoardToolbarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.curBg, setState.toolbarVisible, setState.showInteractView, new JediUnitEvent(), setState.enableSetShowInProfile, setState.showInProfile, setState.bgData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        IPublishStateChangeEvent it = (IPublishStateChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != MomentPublishEventType.FAIL && it.getType() != MomentPublishEventType.SUCCESS) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        IPublishStateChangeEvent it = (IPublishStateChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        return Boolean.valueOf(NotesDataCenter.LIZLLL(it.getPublishModel()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        IPublishStateChangeEvent it = (IPublishStateChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == MomentPublishEventType.FAIL) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        IPublishStateChangeEvent it = (IPublishStateChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == MomentPublishEventType.SUCCESS) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        MomentPageEnterParamsBuilder.setEnterFrom("online_board_icon");
        MomentPageEnterParamsBuilder.setEnterMethodValue(CloseFriendsRouterConstant$EnterMethod.OTHER_CLICK.getValue());
        MomentPageEnterParamsBuilder.setEnterType("camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368880lcJ sceneBuilder = (C1368880lcJ) obj;
        Intrinsics.checkNotNullParameter(sceneBuilder, "sceneBuilder");
        sceneBuilder.LIZ = get$arr$(75);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368890lcK configBuilder = (C1368890lcK) obj;
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        configBuilder.LIZIZ = get$arr$(76);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368880lcJ sceneBuilder = (C1368880lcJ) obj;
        Intrinsics.checkNotNullParameter(sceneBuilder, "sceneBuilder");
        sceneBuilder.LIZ = get$arr$(78);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368890lcK configBuilder = (C1368890lcK) obj;
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        configBuilder.LIZIZ = get$arr$(79);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_LONG_PRESS_PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRequestCount error: ");
        sb.append(((Throwable) obj).getMessage());
        socialLog.LIZIZ("RecFriendBadgeComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MemoriesPublishSettings settings = (MemoriesPublishSettings) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setSilentPublish(false);
        settings.setEnterEditMethod(ClickFrom.ENTER_FROM_LONG_PRESS_PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Intrinsics.checkNotNullParameter((Throwable) obj, "<unused var>");
        return Observable.just(new C1368300lbN(DataFunctionsKt.LIZ, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1368300lbN c1368300lbN = (C1368300lbN) obj;
        if (c1368300lbN.LIZIZ && c1368300lbN.LIZ.LIZ.isEmpty()) {
            throw new RuntimeException("Failed to fetch filter data.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C937503ek.LIZ(parent, get$arr$(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        effectplatform.setAccessKey(C2268221DjV.LIZ().LJJZZIII().LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String error = (String) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preUploadDanmuEmoji ");
        sb.append(error);
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Result.Known it = (Result.Known) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALog.i("MemoLog", "FlashbackIconType <customization> local flashback data [refresh]");
        if (!FlashbackIconType.LIZLLL) {
            EventBusWrapper.post(new C1389030m8o());
            FlashbackIconType flashbackIconType = FlashbackIconType.LIZJ;
            FlashbackIconType.LIZLLL = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Result.Known it = (Result.Known) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALog.i("MemoLog", "FlashbackIconType <customization> activity local flashback data [refresh]");
        if (!FlashbackIconType.LJ) {
            EventBusWrapper.post(new C1389030m8o());
            FlashbackIconType flashbackIconType = FlashbackIconType.LIZJ;
            FlashbackIconType.LJ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ((Boolean) obj).booleanValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1381520lwh.LIZIZ());
        sb.append("_has_request_permission_last_time");
        keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ((Boolean) obj).booleanValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1381520lwh.LIZIZ());
        sb.append("_has_request_permission_last_time");
        keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        UIConfig ui = (UIConfig) obj;
        Intrinsics.checkNotNullParameter(ui, "$this$ui");
        ui.setPlayerTitle("2022年度回忆");
        ui.setPlayerSubTitle("M 月 d 日");
        ui.setPlayerEmptyText("暂无回忆，去拍摄吧");
        ui.setPlayerHideMenu(false);
        ui.setPublishBtn("生成回忆");
        ui.setGuideBtnAgree("解锁 2022 年相册里回忆");
        ui.setGuideBtnRefuse("暂不开启");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        LaunchConfig launcherConfig = (LaunchConfig) obj;
        Intrinsics.checkNotNullParameter(launcherConfig, "$this$launcherConfig");
        launcherConfig.mob(get$arr$(136));
        launcherConfig.ui(get$arr$(137));
        launcherConfig.publish(AFLambdaS365S0000000_12.get$arr$(502));
        launcherConfig.setHasAweme(true);
        launcherConfig.setVerifyAuthorization(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C01OI c01oi = (C01OI) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_record code: ");
        sb.append(c01oi.LIZ());
        sb.append(", ");
        sb.append(c01oi.LIZ());
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (ActivityStack.getValidTopActivity() instanceof MemoriesListActivity) {
            str = "inside_gridview";
        } else {
            str = "inside_player";
        }
        creativeMobEvent.appendParam("position", str);
        creativeMobEvent.appendParam("total_pic_cnt", MemoriesDataCenter.LIZLLL(null).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get AI Recommend Music Failed. Reason:");
        sb.append(((Throwable) obj).getMessage());
        c1dqsLJIIJ.LIZLLL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C701010RUy setState = (C701010RUy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setState.LIZ);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1373920lkR(CollectionsKt__CollectionsKt.emptyList()));
        return C701010RUy.LIZ(mutableList, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, null, null, null, null, null, null, null, null, new UIEvent(new Pair(C1368030law.LIZ, null)), null, false, 0, null, null, 516095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, null, null, null, null, null, null, null, null, new UIEvent(new Pair(C1368050lay.LIZ, null)), null, false, 0, null, null, 516095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String strLIZ;
        C1391920mDT c1391920mDT = (C1391920mDT) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        Boolean boolValueOf = null;
        if (c1391920mDT != null) {
            strLIZ = c1391920mDT.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(',');
        if (c1391920mDT != null) {
            boolValueOf = Boolean.valueOf(c1391920mDT.LJ());
        }
        sb.append(boolValueOf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396220mKP.LIZ(setState, null, null, new UIEvent(Unit.INSTANCE), null, null, 0, 0, null, null, false, false, null, 32763);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, null, new C693630R2o(-1), null, null, null, new C693630R2o(Boolean.TRUE), 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EpTemplateWrapper epTemplateWrapper = (EpTemplateWrapper) obj;
        String logId = epTemplateWrapper.getLogId();
        long id = epTemplateWrapper.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已复制，模板id：");
        sb.append(id);
        sb.append(", 请求id：");
        sb.append(logId);
        String strRelease = StringBuilderCache.release(sb);
        C1476605jV.LIZ("template", C765500Tth.LIZIZ(), strRelease);
        CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217725);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217723);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217711);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217599);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.TRUE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.TRUE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217599);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217599);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217725);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217723);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217725);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217711);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, new UIEvent(Boolean.TRUE), null, null, false, 133169151);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, true, null, null, null, null, null, null, false, 134152191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134152191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134152191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 125829119);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, new UIEvent(Boolean.FALSE), null, false, 132120575);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, true, 125829119);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, new UIEvent(Boolean.TRUE), null, false, 132120575);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        int i = C1771910w6M.LIZ.getInt("selected_filter", 0);
        Object obj2 = null;
        if (i != 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((FilterBean) next).getId() == i) {
                    obj2 = next;
                    break;
                }
            }
        }
        return TuplesKt.to(list, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.TRUE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, new UIEvent(Unit.INSTANCE), null, null, null, false, null, null, null, null, null, null, false, 134213631);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217725);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217719);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, new UIEvent(Boolean.TRUE), null, null, false, 133169151);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217599);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.TRUE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, new UIEvent(Boolean.FALSE), null, null, null, null, false, null, null, null, null, null, null, false, 134215679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny postState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1376110lny.LIZ(postState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217725);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, 0.0f, null, null, null, null, new UIEvent(Boolean.FALSE), 65535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, 0.0f, null, null, null, null, new UIEvent(Boolean.TRUE), 65535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, 0.0f, new UIEvent(Unit.INSTANCE), null, null, null, null, 126975);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1369390ld8 setState = (C1369390ld8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1369390ld8.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(Boolean.FALSE), null, null, null, null, 129023);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, 0, 0, false, 0, 0.0f, null, null, new UIEvent(Unit.INSTANCE), null, MessageConstant.CommandId.COMMAND_ERROR);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, 0, 0, false, 0, 0.0f, null, null, null, new UIEvent(Unit.INSTANCE), 8191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, new UIEvent(new Pair(Boolean.TRUE, null)), null, null, null, null, null, null, null, null, null, 4093);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, 0, 0, false, 0, 1.0f, null, new UIEvent(Unit.INSTANCE), null, null, 13823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, new UIEvent(new Pair(Boolean.FALSE, Boolean.TRUE)), null, null, null, null, null, null, null, null, null, 4093);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.FALSE;
        return C1380390lus.LIZ(setState, null, null, null, null, null, new UIEvent(bool), new UIEvent(bool), null, null, null, null, 3999);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, false, false, 0, 33488895);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33553407);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, null, false, false, 0, 33538047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, new UIEvent(ToolsSeekBarState.Action.DRAG), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554399);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, new UIEvent(ToolsSeekBarState.Action.RELEASE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554399);
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, SlotsType.MUSIC, null, false, false, 0, 32505855);
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371750lgw(true)), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, SlotsType.ORIGINAL, null, false, false, 0, 32505855);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371750lgw(true)), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, new UIEvent(Unit.INSTANCE), 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554429);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, new UIEvent(Unit.INSTANCE), null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554430);
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, new UIEvent(Unit.INSTANCE), 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554429);
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 2, ViewCompat.MEASURED_SIZE_MASK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(C1371830lh4.LIZ), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(C1371830lh4.LIZ), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 2, ViewCompat.MEASURED_SIZE_MASK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, null, false, false, 0, 33538047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33553407);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, false, false, 0, 33521663);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, false, false, 0, 33423359);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, new UIEvent(Boolean.TRUE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554415);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(C1371820lh3.LIZ), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554427);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(C1371860lh7.LIZ), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371750lgw(true)), null, null, false, false, 0, 20447231);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371750lgw(false)), null, null, false, false, 0, 33030143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, new UIEvent(ToolsSeekBarState.Action.PAUSE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554399);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, new UIEvent(ToolsSeekBarState.Action.RESUME), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 0, 33554399);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectConfiguration.Builder builder = (EffectConfiguration.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.effectNetWorker(new C19785612Mp());
        builder.appVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectConfiguration.Builder builder = (EffectConfiguration.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.effectNetWorker(new C19785612Mp());
        builder.appVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        int i = C1771910w6M.LIZ.getInt("selected_filter", 0);
        Object obj2 = null;
        if (i != 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((FilterBean) next).getId() == i) {
                    obj2 = next;
                    break;
                }
            }
        }
        return TuplesKt.to(list, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EpTemplateWrapper epTemplateWrapper = (EpTemplateWrapper) obj;
        String logId = epTemplateWrapper.getLogId();
        long id = epTemplateWrapper.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已复制，模板id：");
        sb.append(id);
        sb.append(", 请求id：");
        sb.append(logId);
        String strRelease = StringBuilderCache.release(sb);
        C1476605jV.LIZ("template", C765500Tth.LIZIZ(), strRelease);
        CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState setState = (com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, setState.selectEffectEvent, setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, new JediUnitEvent(), setState.hidePanelEvent, setState.refreshCustomStickerEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState setState = (com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, setState.selectEffectEvent, setState.locationErrorEvent, new JediUnitEvent(), setState.launchChooseImageActivityEvent, setState.launchSearchPanel, setState.hidePanelEvent, setState.refreshCustomStickerEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState setStateImmediate = (com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.stickerViewVisibleEvent, setStateImmediate.selectEffectEvent, setStateImmediate.locationErrorEvent, setStateImmediate.temperatureErrorEvent, setStateImmediate.launchChooseImageActivityEvent, setStateImmediate.launchSearchPanel, setStateImmediate.hidePanelEvent, new JediUnitEvent(), setStateImmediate.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState setState = (com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.stickerViewVisibleEvent, setState.selectEffectEvent, setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, setState.launchSearchPanel, setState.hidePanelEvent, setState.refreshCustomStickerEvent, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        EffectConfiguration.Builder builder = (EffectConfiguration.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.effectNetWorker(new C19785612Mp());
        builder.appVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CommonDataState commonDataState;
        C1354640lFL event = (C1354640lFL) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Effect effect = event.LIZ;
        int i = C1354330lEq.LIZ[event.LIZIZ.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            commonDataState = CommonDataState.UNKNOWN;
                        } else {
                            commonDataState = CommonDataState.DOWNLOAD_FAILED;
                        }
                    } else {
                        commonDataState = CommonDataState.DOWNLOAD_SUCCESS;
                    }
                } else {
                    commonDataState = CommonDataState.NOT_DOWNLOAD;
                }
            } else {
                commonDataState = CommonDataState.DOWNLOADING;
            }
        } else {
            commonDataState = CommonDataState.UNKNOWN;
        }
        return new Tuple3(effect, commonDataState, event.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CommonDataState commonDataState;
        C1354630lFK event = (C1354630lFK) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        InfoStickerEffect infoStickerEffect = event.LIZ;
        int i = C1354320lEp.LIZ[event.LIZIZ.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            commonDataState = CommonDataState.UNKNOWN;
                        } else {
                            commonDataState = CommonDataState.DOWNLOAD_FAILED;
                        }
                    } else {
                        commonDataState = CommonDataState.DOWNLOAD_SUCCESS;
                    }
                } else {
                    commonDataState = CommonDataState.NOT_DOWNLOAD;
                }
            } else {
                commonDataState = CommonDataState.DOWNLOADING;
            }
        } else {
            commonDataState = CommonDataState.UNKNOWN;
        }
        return new Tuple3(infoStickerEffect, commonDataState, event.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CommonDataState commonDataState;
        C1354620lFJ event = (C1354620lFJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ProviderEffect providerEffect = event.LIZ;
        int i = C1354400lEx.LIZ[event.LIZIZ.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            commonDataState = CommonDataState.UNKNOWN;
                        } else {
                            commonDataState = CommonDataState.DOWNLOAD_FAILED;
                        }
                    } else {
                        commonDataState = CommonDataState.DOWNLOAD_SUCCESS;
                    }
                } else {
                    commonDataState = CommonDataState.NOT_DOWNLOAD;
                }
            } else {
                commonDataState = CommonDataState.DOWNLOADING;
            }
        } else {
            commonDataState = CommonDataState.UNKNOWN;
        }
        return new Tuple3(providerEffect, commonDataState, event.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        CommonDataState commonDataState;
        C1354610lFI event = (C1354610lFI) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        InfoStickerEffect infoStickerEffect = event.LIZ;
        int i = C1354380lEv.LIZ[event.LIZIZ.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            commonDataState = CommonDataState.UNKNOWN;
                        } else {
                            commonDataState = CommonDataState.DOWNLOAD_FAILED;
                        }
                    } else {
                        commonDataState = CommonDataState.DOWNLOAD_SUCCESS;
                    }
                } else {
                    commonDataState = CommonDataState.NOT_DOWNLOAD;
                }
            } else {
                commonDataState = CommonDataState.DOWNLOADING;
            }
        } else {
            commonDataState = CommonDataState.UNKNOWN;
        }
        return new Tuple3(infoStickerEffect, commonDataState, event.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$52(kotlin.jvm.internal.AFLambdaS387S0000000_29 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent r2 = (com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType r1 = r2.getType()
            com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType r0 = com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType.FAIL
            if (r1 != r0) goto L21
            java.util.Set<X.0mbo> r0 = com.ss.android.ugc.aweme.closefriends.notes.NotesDataCenter.LIZ
            com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel r0 = r2.getPublishModel()
            boolean r0 = com.ss.android.ugc.aweme.closefriends.notes.NotesDataCenter.LIZLLL(r0)
            if (r0 == 0) goto L21
            r0 = 1
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L21:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS387S0000000_29.invoke$52(kotlin.jvm.internal.AFLambdaS387S0000000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String strLIZ;
        C1391920mDT c1391920mDT = (C1391920mDT) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        Boolean boolValueOf = null;
        if (c1391920mDT != null) {
            strLIZ = c1391920mDT.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(',');
        if (c1391920mDT != null) {
            boolValueOf = Boolean.valueOf(c1391920mDT.LJ());
        }
        sb.append(boolValueOf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Pair p = (Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        C1632560sTb c1632560sTb = (C1632560sTb) p.getFirst();
        boolean z = false;
        if (c1632560sTb != null && Intrinsics.areEqual(c1632560sTb.LIZ, Boolean.TRUE) && !((Boolean) ((C1632560sTb) p.getSecond()).LIZ).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Pair p = (Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        C1632560sTb c1632560sTb = (C1632560sTb) p.getFirst();
        boolean z = false;
        if (c1632560sTb != null && Intrinsics.areEqual(c1632560sTb.LIZ, Boolean.FALSE) && ((Boolean) ((C1632560sTb) p.getSecond()).LIZ).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Single singleCreate = Single.create(C1360870lPO.LIZ);
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        Observable observable = singleCreate.toObservable();
        Observable observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.0Es3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CloseFriendsDataService.INSTANCE.LJIIIIZZ();
            }
        });
        final FriendListRepo$loadByCache$1$2 friendListRepo$loadByCache$1$2 = (FriendListRepo$loadByCache$1$2) new Function2<List<? extends String>, List<? extends String>, Pair<? extends List<? extends String>, ? extends List<? extends String>>>() { // from class: com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListRepo$loadByCache$1$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends List<? extends String>, ? extends List<? extends String>> invoke(List<? extends String> list, List<? extends String> list2) {
                List<? extends String> friendUids = list;
                List<? extends String> cfUids = list2;
                Intrinsics.checkNotNullParameter(friendUids, "friendUids");
                Intrinsics.checkNotNullParameter(cfUids, "cfUids");
                return TuplesKt.to(friendUids, cfUids);
            }
        };
        return Observable.zip(observable, observableFromCallable, new BiFunction(friendListRepo$loadByCache$1$2) { // from class: X.0lPN
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(friendListRepo$loadByCache$1$2, "function");
                this.LIZ = friendListRepo$loadByCache$1$2;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj2, Object obj3) {
                return this.LIZ.invoke(obj2, obj3);
            }
        }).subscribeOn(Schedulers.io());
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) throws JSONException {
        C0IID lyric = (C0IID) obj;
        Intrinsics.checkNotNullParameter(lyric, "lyric");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<C1362550lS6> it = lyric.LIZLLL.iterator();
        int i = 0;
        while (it.hasNext()) {
            C1362550lS6 next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", next.LIZ);
            jSONObject2.put("timeId", r2.LIZIZ / 1000.0d);
            jSONArray.put(i, jSONObject2);
            i = i2;
        }
        jSONObject.put("lyrics", jSONArray);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            CampusGuideDialogHelper campusGuideDialogHelper = CampusGuideDialogHelper.LIZ;
            campusGuideDialogHelper.getClass();
            CampusGuideDialogHelper.LJ.LIZIZ(campusGuideDialogHelper, CampusGuideDialogHelper.LIZIZ[0], true);
            EventBusWrapper.post(new Object() { // from class: X.0m7m
            });
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report campus card guide dialog shown request failed with status_code: ");
            sb.append(baseResponse.status_code);
            sb.append(", status_msg: ");
            sb.append(baseResponse.status_msg);
            CrashlyticsWrapper.log(6, "CampusGuideDialogHelper", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String str;
        Map<String, String> mapLIZ;
        BasicUserModel it = (BasicUserModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = NotificationColorRingUtil.LIZ;
        String uid = it.getUid();
        int followStatus = it.getFollowStatus();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "notification_notice");
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
        InterfaceC1406230maY mobService = c1853500yDx.getMobService();
        String str2 = "";
        if (uid == null) {
            str = "";
        } else {
            str = uid;
        }
        eventMapBuilderNewBuilder.appendParam("circle_type", mobService.getCircleType(str));
        InterfaceC1406230maY mobService2 = c1853500yDx.getMobService();
        if (uid != null) {
            str2 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("circle_source", mobService2.LJIIJ(str2));
        if (uid != null) {
            mapLIZ = c1853500yDx.getMobService().LIZ(uid);
        } else {
            mapLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZ);
        eventMapBuilderNewBuilder.appendParam("type", "circle");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_circle_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil", "mobCircleShow", "(Ljava/lang/String;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, new UIEvent(new C1375860lnZ(1, "", true, false, 24)), null, null, false, null, null, null, new UIEvent(Boolean.FALSE), null, null, false, 133160959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(Boolean.TRUE);
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, false, false, null, null, new UIEvent(new C1375860lnZ(0, "", false, false, 28)), null, null, false, null, null, null, uIEvent, null, null, false, 133160831);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(Boolean.TRUE);
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, false, false, null, null, new UIEvent(new C1375860lnZ(0, "", false, false, 28)), null, null, false, null, null, null, uIEvent, null, null, false, 133160831);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, new UIEvent(new C1375860lnZ(0, "", false, false, 28)), null, null, false, null, null, null, null, null, null, false, 134209535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, new UIEvent(Boolean.FALSE), null, null, null, false, false, 0, 33275903);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, new UIEvent(Boolean.TRUE), null, null, null, false, false, 0, 33275903);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, new UIEvent(Boolean.TRUE), null, null, null, false, false, 0, 33275903);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        boolean z2;
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(new C1371750lgw(true));
        SlotsType slotsType = setState.LJIJJ;
        if (slotsType == SlotsType.ORIGINAL) {
            z = false;
        } else {
            z = setState.LJIL;
        }
        if (slotsType == SlotsType.MUSIC) {
            z2 = false;
        } else {
            z2 = setState.LJJ;
        }
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, uIEvent, null, null, z, z2, 0, 20447231);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        boolean z;
        boolean z2;
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SlotsType slotsType = setState.LJIJJ;
        if (slotsType == SlotsType.ORIGINAL) {
            z = false;
        } else {
            z = setState.LJIL;
        }
        if (slotsType == SlotsType.MUSIC) {
            z2 = false;
        } else {
            z2 = setState.LJJ;
        }
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, z, z2, 0, 20971519);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1372030lhO setState = (C1372030lhO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1372030lhO.LIZ(setState, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new UIEvent(new C1371840lh5(C1371860lh7.LIZ)), null, null, false, false, 1, 16252927);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        C1393100mFN beautyPanelConfig = (C1393100mFN) obj;
        Intrinsics.checkNotNullParameter(beautyPanelConfig, "beautyPanelConfig");
        AFLambdaS378S0000000_20 contentViewConfigBuilder = AFLambdaS378S0000000_20.get$arr$(202);
        beautyPanelConfig.getClass();
        Intrinsics.checkNotNullParameter(contentViewConfigBuilder, "contentViewConfigBuilder");
        contentViewConfigBuilder.invoke(beautyPanelConfig.LIZLLL);
        beautyPanelConfig.LIZ = false;
        AFLambdaS387S0000000_29 tabViewConfigBuilder = get$arr$(414);
        Intrinsics.checkNotNullParameter(tabViewConfigBuilder, "tabViewConfigBuilder");
        tabViewConfigBuilder.invoke(beautyPanelConfig.LJI);
        AFLambdaS387S0000000_29 resetConfigBuilder = get$arr$(415);
        Intrinsics.checkNotNullParameter(resetConfigBuilder, "resetConfigBuilder");
        resetConfigBuilder.invoke(beautyPanelConfig.LJII);
        AFLambdaS387S0000000_29 listConfigBuilder = get$arr$(416);
        Intrinsics.checkNotNullParameter(listConfigBuilder, "listConfigBuilder");
        listConfigBuilder.invoke(beautyPanelConfig.LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        InterfaceC1404450mXg aweme;
        IExternalService iExternalService;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        ICloseFriendsConvertor closeFriendsConvertor;
        Aweme awemeConvert2Aweme;
        IPublishStateChangeEvent iPublishStateChangeEvent = (IPublishStateChangeEvent) obj;
        MomentPublishFinishParam finishParam = iPublishStateChangeEvent.getFinishParam();
        if (finishParam != null && finishParam.getResult() && CloseFriendsFeatureExperiment.LIZ()) {
            MomentPublishFinishParam finishParam2 = iPublishStateChangeEvent.getFinishParam();
            C1406380man c1406380man = null;
            if (finishParam2 != null && (aweme = finishParam2.getAweme()) != null && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (closeFriendsConvertor = iCloseFriendsExternalServiceCloseFriendsExternalService.getCloseFriendsConvertor()) != null && (awemeConvert2Aweme = closeFriendsConvertor.convert2Aweme(aweme)) != null) {
                AwemeService.LJIJI().LLIIIZ(awemeConvert2Aweme);
                c1406380man = new C1406380man(awemeConvert2Aweme, MomentPostType.PUBLISH);
            }
            EventBusWrapper.postSticky(c1406380man);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Object next;
        IconInfo iconInfo;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List infoList = CollectionsKt___CollectionsKt.toMutableList((Collection) it);
        Iterator it2 = it.iterator();
        while (true) {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
            BaseInfo baseInfo = (BaseInfo) next;
            if ((baseInfo instanceof IconInfo) && ((IconInfo) baseInfo).LJJI() == TopWindowType.PastMemory.getType()) {
                break;
            }
        }
        if ((next instanceof IconInfo) && (iconInfo = (IconInfo) next) != null) {
            if (C1754050vdY.LJ().LJIILL(iconInfo.LJJI(), String.valueOf(iconInfo.LJJIFFI())) >= ((Number) SettingsFlashbackMoveBackShowCount.LIZ.getValue()).intValue()) {
                Intrinsics.checkNotNullParameter(infoList, "infoList");
                ListIterator listIterator = infoList.listIterator(infoList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    BaseInfo baseInfo2 = (BaseInfo) listIterator.previous();
                    if ((baseInfo2 instanceof RecommendFriendsInfo) && PlatformAbility.LIZIZ.getMoment().LJJLIIIJLJLI(baseInfo2) == 2) {
                        int iNextIndex = listIterator.nextIndex();
                        if (iNextIndex > -1) {
                            infoList.add(iNextIndex + 1, iconInfo);
                            infoList.remove(iconInfo);
                        }
                    }
                }
            }
            return infoList;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, new JediUnitEvent(), setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, new JediBooleanEvent(true), setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, new JediBooleanEvent(false), setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setStateImmediate = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.finish, setStateImmediate.loadingState, setStateImmediate.dataSourceError, setStateImmediate.toQRCodePage, setStateImmediate.getIpError, setStateImmediate.getSecUidError, setStateImmediate.genSecretKeyError, setStateImmediate.startSocketServerError, setStateImmediate.qrCodeContentEncryptError, setStateImmediate.genQrCodeError, setStateImmediate.updateQrCode, setStateImmediate.qrCodeTimeout, setStateImmediate.connectSuccess, new JediUnitEvent(), setStateImmediate.toEnsurePage, setStateImmediate.updateEnsureEnable, setStateImmediate.allDraftMigrated, setStateImmediate.toDoingPage, setStateImmediate.transStatus, setStateImmediate.transEnd, setStateImmediate.notEnoughStorageSpace, setStateImmediate.retryDraftTrans, setStateImmediate.senderSocketError, setStateImmediate.unavailableIpError, setStateImmediate.receiverSocketTimeoutError, setStateImmediate.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, new JediUnitEvent(), setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, new JediUnitEvent(), setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, new JediUnitEvent(), setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, new JediUnitEvent(), setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, new JediUnitEvent(), setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, new JediBooleanEvent(true), setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, new JediUnitEvent(), setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, new JediUnitEvent(), setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, new JediUnitEvent(), setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, new JediUnitEvent(), setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setStateImmediate = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.finish, setStateImmediate.loadingState, setStateImmediate.dataSourceError, setStateImmediate.toQRCodePage, setStateImmediate.getIpError, setStateImmediate.getSecUidError, setStateImmediate.genSecretKeyError, setStateImmediate.startSocketServerError, setStateImmediate.qrCodeContentEncryptError, setStateImmediate.genQrCodeError, setStateImmediate.updateQrCode, setStateImmediate.qrCodeTimeout, new JediUnitEvent(), setStateImmediate.toConnectPage, setStateImmediate.toEnsurePage, setStateImmediate.updateEnsureEnable, setStateImmediate.allDraftMigrated, setStateImmediate.toDoingPage, setStateImmediate.transStatus, setStateImmediate.transEnd, setStateImmediate.notEnoughStorageSpace, setStateImmediate.retryDraftTrans, setStateImmediate.senderSocketError, setStateImmediate.unavailableIpError, setStateImmediate.receiverSocketTimeoutError, setStateImmediate.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, new JediUnitEvent(), setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, new JediUnitEvent(), setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, new JediUnitEvent(), setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, new JediUnitEvent(), setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, new JediUnitEvent(), setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, new JediUnitEvent(), setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, new JediUnitEvent(), setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, setState.loadingState, setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, new JediUnitEvent(), setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Aweme story;
        String str;
        MomentFeedResponse it = (MomentFeedResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CFGroupStruct cFGroupStructLJJLIIIJLJLI = it.LJJLIIIJLJLI();
        if (cFGroupStructLJJLIIIJLJLI == null) {
            return null;
        }
        CloseGroupStruct closeGroupStruct = new CloseGroupStruct();
        closeGroupStruct.setTotal(cFGroupStructLJJLIIIJLJLI.total);
        closeGroupStruct.setOffset(cFGroupStructLJJLIIIJLJLI.offset);
        List<CFStruct> list = cFGroupStructLJJLIIIJLJLI.cfList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new StoryStruct(((CFStruct) it2.next()).cf, false));
            }
        } else {
            arrayList = null;
        }
        closeGroupStruct.setStoryList(arrayList);
        List<CFIdStruct> list2 = cFGroupStructLJJLIIIJLJLI.cfIdList;
        if (list2 != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (CFIdStruct cFIdStruct : list2) {
                StoryIdStruct storyIdStruct = new StoryIdStruct();
                storyIdStruct.setStoryId(cFIdStruct.id);
                storyIdStruct.setOffset(cFIdStruct.offset);
                storyIdStruct.picCount = Integer.valueOf(cFIdStruct.picCount);
                arrayList2.add(storyIdStruct);
            }
        } else {
            arrayList2 = null;
        }
        closeGroupStruct.setStoryIdList(arrayList2);
        closeGroupStruct.setFolderId(cFGroupStructLJJLIIIJLJLI.folderId);
        List<StoryStruct> storyList = closeGroupStruct.getStoryList();
        if (storyList != null) {
            for (StoryStruct storyStruct : storyList) {
                if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                    BaseResponse.ServerTimeExtra serverTimeExtra = it.extra;
                    if (serverTimeExtra != null) {
                        str = serverTimeExtra.logid;
                    } else {
                        str = null;
                    }
                    story.setRequestId(str);
                }
            }
        }
        return closeGroupStruct;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.AFLambdaS387S0000000_29 r10, java.lang.Object r11) {
        /*
            com.ss.android.ugc.aweme.im.service.model.IMUser r11 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r11
            java.lang.String r5 = "story_circle_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "chat"
            r2.appendParam(r1, r0)
            r3 = 0
            if (r11 == 0) goto Lb0
            java.lang.String r1 = r11.getUid()
        L16:
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            if (r11 == 0) goto La3
            java.lang.String r0 = r11.getUid()
        L31:
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion.LIZJ(r0)
            if (r0 == 0) goto La5
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L3f:
            java.lang.String r0 = "relation_tag"
            r2.appendParam(r0, r3)
            X.0yDx r4 = X.C1853500yDx.LIZIZ
            X.0maY r1 = r4.getMobService()
            java.lang.String r3 = ""
            if (r11 == 0) goto L54
            java.lang.String r0 = r11.getUid()
            if (r0 != 0) goto L55
        L54:
            r0 = r3
        L55:
            java.lang.String r1 = r1.getCircleType(r0)
            java.lang.String r0 = "circle_type"
            r2.appendParam(r0, r1)
            X.0maY r1 = r4.getMobService()
            if (r11 == 0) goto L6a
            java.lang.String r0 = r11.getUid()
            if (r0 != 0) goto L6b
        L6a:
            r0 = r3
        L6b:
            java.lang.String r1 = r1.LJIIJ(r0)
            java.lang.String r0 = "circle_source"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "type"
            java.lang.String r0 = "circle"
            r2.appendParam(r1, r0)
            X.0maY r1 = r4.getMobService()
            if (r11 == 0) goto L88
            java.lang.String r0 = r11.getUid()
            if (r0 == 0) goto L88
            r3 = r0
        L88:
            java.util.Map r0 = r1.LIZ(r3)
            r2.appendParam(r0)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.closefriends.colorring.im.ImSingleChatTitleColorRingCompatible"
            java.lang.String r8 = "com.ss.android.ugc.aweme.closefriends.colorring.im.ImSingleChatTitleColorRingCompatible$mobShow$1"
            java.lang.String r9 = "invoke"
            java.lang.String r10 = "(Lcom/ss/android/ugc/aweme/im/service/model/IMUser;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La3:
            r0 = r3
            goto L31
        La5:
            if (r11 == 0) goto L3f
            int r0 = r11.getFollowStatus()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L3f
        Lb0:
            r1 = r3
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS387S0000000_29.invoke$40(kotlin.jvm.internal.AFLambdaS387S0000000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String str;
        IPublishStateChangeEvent iPublishStateChangeEvent = (IPublishStateChangeEvent) obj;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Iterator<NotesInfo> it = NotesDataCenter.LIZIZ.LIZIZ().iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            NotesInfo next = it.next();
            if (Intrinsics.areEqual(next.getFakeId(), C1409240mfP.LIZ(iPublishStateChangeEvent.getPublishModel().getPublishId()))) {
                if (next != null) {
                    NotesDataCenter.LIZIZ.LIZIZ().remove(next);
                }
            }
        }
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1407010mbo abstractC1407010mbo : set) {
            if (Intrinsics.areEqual(abstractC1407010mbo.LIZ, curUserId)) {
                arrayList.add(abstractC1407010mbo);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC1407010mbo abstractC1407010mbo2 = (AbstractC1407010mbo) it2.next();
            Intrinsics.checkNotNull(curUserId);
            UpdateOpType updateOpType = UpdateOpType.PUBLISH_FAIL;
            abstractC1407010mbo2.LIZ(new C1406990mbm(curUserId, NotesDataCenter.LIZIZ(curUserId), iPublishStateChangeEvent.getPublishModel(), updateOpType));
        }
        String publishId = iPublishStateChangeEvent.getPublishModel().getPublishId();
        List<String> extraUploadText = iPublishStateChangeEvent.getPublishModel().getExtraUploadText();
        if (extraUploadText != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) extraUploadText);
        }
        ALog.i("NotesDataCenter", O.C("publish fail id: ", publishId, ", publish text: ", str, '}'));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        MomentPublishState momentPublishState;
        String aid;
        IPublishStateChangeEvent it = (IPublishStateChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = new StringBuilder("PublishStateChange ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("event_type=");
        sb2.append(it.getType());
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("publish_id=");
        sb3.append(it.getPublishModel().getPublishId());
        sb3.append(", ");
        sb.append(StringBuilderCache.release(sb3));
        MomentPublishFinishParam finishParam = it.getFinishParam();
        if (finishParam != null) {
            if (finishParam.getResult()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("aweme_id=");
                InterfaceC1404450mXg aweme = finishParam.getAweme();
                Integer privateStatus = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb4.append(aid);
                sb4.append(", ");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("aweme_private_status=");
                InterfaceC1404450mXg aweme2 = finishParam.getAweme();
                if (aweme2 != null) {
                    privateStatus = aweme2.getPrivateStatus();
                }
                sb5.append(privateStatus);
                sb5.append(", ");
                sb.append(StringBuilderCache.release(sb5));
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("msg=");
            sb6.append(finishParam.getMsg());
            sb.append(StringBuilderCache.release(sb6));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1771850w6G.LJIIIIZZ(string);
        int i = C1406120maN.LIZ[it.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            momentPublishState = MomentPublishState.IDLE;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        momentPublishState = MomentPublishState.FAIL;
                    }
                } else {
                    momentPublishState = MomentPublishState.SUCCESS;
                }
            } else {
                momentPublishState = MomentPublishState.RUNNING;
            }
        } else {
            momentPublishState = MomentPublishState.PENDING;
        }
        it.getPublishModel().moveToState(momentPublishState);
        MomentPublishManager.LIZJ.onNext(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String aid;
        Integer numValueOf;
        List<CFStruct> list;
        CFGroupStruct cFGroupStruct;
        List<CFStruct> list2;
        String authorUid;
        CFGroupStruct cFGroupStruct2;
        List<CFIdStruct> list3;
        C1406170maS c1406170maS = (C1406170maS) obj;
        List<String> list4 = c1406170maS.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(C809602zD.LIZIZ((String) it.next()));
        }
        List deleteAwemes = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        Intrinsics.checkNotNullParameter(deleteAwemes, "deleteAwemes");
        Iterator it2 = deleteAwemes.iterator();
        while (true) {
            Boolean boolValueOf = null;
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Aweme aweme = (Aweme) it2.next();
            Aweme aweme2 = C1354070lEQ.LIZ.get(aweme.getAuthorUid());
            if (aweme2 != null && (cFGroupStruct2 = aweme2.cfGroup) != null && (list3 = cFGroupStruct2.cfIdList) != null) {
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        if (Intrinsics.areEqual(((CFIdStruct) it3.next()).id, aweme.getAid())) {
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                C1354070lEQ.LIZ.remove(aweme.getAuthorUid());
            }
        }
        for (AwemeCacheBean awemeCacheBean : c1406170maS.LIZ) {
            String str = "";
            if (C1404260mXN.LIZLLL(awemeCacheBean.getAweme())) {
                Aweme aweme3 = awemeCacheBean.getAweme();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveAggregationMoment: ");
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(", count ");
                if (aweme3 != null && (cFGroupStruct = aweme3.cfGroup) != null && (list2 = cFGroupStruct.cfList) != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C813402zp.LIZ(StringBuilderCache.release(sb));
                if (aweme3 != null) {
                    aweme3.setStoryGroup(null);
                }
                C1354070lEQ.LIZ(aweme3);
                if (aweme3 != null) {
                    String authorUid2 = aweme3.getAuthorUid();
                    if (authorUid2 != null) {
                        str = authorUid2;
                    }
                    CFGroupStruct cFGroupStruct3 = aweme3.cfGroup;
                    if (cFGroupStruct3 != null && (list = cFGroupStruct3.cfList) != null) {
                        Iterator<T> it4 = list.iterator();
                        while (it4.hasNext()) {
                            Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(((CFStruct) it4.next()).cf);
                            Map<String, List<Aweme>> map = C809602zD.LIZIZ;
                            if (map.containsKey(str)) {
                                List list5 = (List) ((LinkedHashMap) map).get(str);
                                if (list5 != null) {
                                    list5.add(awemeLLIIIZ);
                                }
                            } else {
                                map.put(str, CollectionsKt__CollectionsKt.mutableListOf(awemeLLIIIZ));
                            }
                        }
                    }
                }
            } else {
                Aweme aweme4 = awemeCacheBean.getAweme();
                if (aweme4 != null && (authorUid = aweme4.getAuthorUid()) != null) {
                    str = authorUid;
                }
                Aweme awemeLLIIIZ2 = AwemeService.LJIJI().LLIIIZ(awemeCacheBean.getAweme());
                Map<String, List<Aweme>> map2 = C809602zD.LIZIZ;
                if (map2.containsKey(str)) {
                    List list6 = (List) ((LinkedHashMap) map2).get(str);
                    if (list6 != null) {
                        list6.add(awemeLLIIIZ2);
                    }
                } else {
                    map2.put(str, CollectionsKt__CollectionsKt.mutableListOf(awemeLLIIIZ2));
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("UcMomentMemoryCacheHelper writeToAwemeManager modifyList uid = ");
        List<AwemeCacheBean> list7 = c1406170maS.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
        Iterator<T> it5 = list7.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((AwemeCacheBean) it5.next()).getAuthorUid());
        }
        sb2.append(arrayList2);
        sb2.append(", aids = ");
        List<AwemeCacheBean> list8 = c1406170maS.LIZ;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
        Iterator<T> it6 = list8.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((AwemeCacheBean) it6.next()).getAid());
        }
        sb2.append(arrayList3);
        C813402zp.LIZ(sb2.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        int i;
        Integer numValueOf;
        String str;
        IMomentPublishModel iMomentPublishModel = (IMomentPublishModel) obj;
        String curUserId = AccountProxyService.userService().getCurUserId();
        int permissionType = iMomentPublishModel.getPermissionType();
        if (C1405120mYl.LIZIZ.LIZIZ().contains(Integer.valueOf(permissionType))) {
            i = 2;
        } else if (permissionType == 5) {
            i = 1;
        } else {
            i = 0;
        }
        String sourceType = iMomentPublishModel.getSourceType();
        String str2 = null;
        if (Intrinsics.areEqual(sourceType, "notes")) {
            numValueOf = Integer.valueOf(NotesType.TYPE_TEXT.getValue());
        } else if (Intrinsics.areEqual(sourceType, "voice")) {
            numValueOf = Integer.valueOf(NotesType.TYPE_AUDIO.getValue());
        } else {
            numValueOf = null;
        }
        String strLIZ = C1409240mfP.LIZ(iMomentPublishModel.getPublishId());
        List<String> extraUploadText = iMomentPublishModel.getExtraUploadText();
        if (extraUploadText != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) extraUploadText);
        } else {
            str = null;
        }
        NotesInfo notesInfo = new NotesInfo(null, str, false, Long.valueOf(iMomentPublishModel.getUpdateTime()), null, numValueOf, Double.valueOf(iMomentPublishModel.getVideoDuration() / 1000.0d), null, strLIZ, i, iMomentPublishModel.getPublishId(), iMomentPublishModel);
        NotesDataCenter.LIZIZ.LIZIZ().add(notesInfo);
        ((ConcurrentHashSet) NotesDataCenter.LIZJ.getValue()).add(iMomentPublishModel);
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1407010mbo abstractC1407010mbo : set) {
            if (Intrinsics.areEqual(abstractC1407010mbo.LIZ, curUserId)) {
                arrayList.add(abstractC1407010mbo);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1407010mbo abstractC1407010mbo2 = (AbstractC1407010mbo) it.next();
            Intrinsics.checkNotNull(curUserId);
            abstractC1407010mbo2.LIZ(new C1406990mbm(curUserId, notesInfo, UpdateOpType.UPDATE, 4));
        }
        String publishId = iMomentPublishModel.getPublishId();
        List<String> extraUploadText2 = iMomentPublishModel.getExtraUploadText();
        if (extraUploadText2 != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) extraUploadText2);
        }
        ALog.i("NotesDataCenter", O.C("fake publish id: ", publishId, ", publish text: ", str2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        String str;
        NotesInfo next;
        int i;
        Integer numValueOf;
        String aid;
        String str2;
        String aid2;
        InterfaceC1404450mXg aweme;
        InterfaceC1404450mXg aweme2;
        IPublishStateChangeEvent iPublishStateChangeEvent = (IPublishStateChangeEvent) obj;
        Iterator<NotesInfo> it = NotesDataCenter.LIZIZ.LIZIZ().iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getFakeId(), C1409240mfP.LIZ(iPublishStateChangeEvent.getPublishModel().getPublishId()))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NotesInfo notesInfo = next;
        if (notesInfo != null) {
            NotesDataCenter.LIZIZ.LIZIZ().remove(notesInfo);
            Iterator it2 = ((ConcurrentHashSet) NotesDataCenter.LIZJ.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((IMomentPublishModel) next2).getPublishId(), notesInfo.getPublishId())) {
                    if (next2 != null) {
                        ((ConcurrentHashSet) NotesDataCenter.LIZJ.getValue()).remove(next2);
                    }
                }
            }
        }
        String key = AccountProxyService.userService().getCurUserId();
        int permissionType = iPublishStateChangeEvent.getPublishModel().getPermissionType();
        if (C1405120mYl.LIZIZ.LIZIZ().contains(Integer.valueOf(permissionType))) {
            i = 2;
        } else if (permissionType == 5) {
            i = 1;
        } else {
            i = 0;
        }
        String sourceType = iPublishStateChangeEvent.getPublishModel().getSourceType();
        if (Intrinsics.areEqual(sourceType, "notes")) {
            numValueOf = Integer.valueOf(NotesType.TYPE_TEXT.getValue());
        } else if (Intrinsics.areEqual(sourceType, "voice")) {
            numValueOf = Integer.valueOf(NotesType.TYPE_AUDIO.getValue());
        } else {
            numValueOf = null;
        }
        MomentPublishFinishParam finishParam = iPublishStateChangeEvent.getFinishParam();
        if (finishParam != null && (aweme2 = finishParam.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        long updateTime = iPublishStateChangeEvent.getPublishModel().getUpdateTime();
        List<String> extraUploadText = iPublishStateChangeEvent.getPublishModel().getExtraUploadText();
        if (extraUploadText != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) extraUploadText);
        } else {
            str2 = null;
        }
        NotesInfo notesInfo2 = new NotesInfo(aid, str2, false, Long.valueOf(updateTime), null, numValueOf, Double.valueOf(iPublishStateChangeEvent.getPublishModel().getVideoDuration() / 1000.0d), null, null, i, null, iPublishStateChangeEvent.getPublishModel());
        NotesDataRepository<NotesInfo> notesDataRepository = NotesDataCenter.LIZIZ;
        Intrinsics.checkNotNull(key);
        Intrinsics.checkNotNullParameter(key, "key");
        notesDataRepository.LIZJ().put(key, notesInfo2);
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1407010mbo abstractC1407010mbo : set) {
            if (Intrinsics.areEqual(abstractC1407010mbo.LIZ, key)) {
                arrayList.add(abstractC1407010mbo);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((AbstractC1407010mbo) it3.next()).LIZ(new C1406990mbm(key, notesInfo2, UpdateOpType.PUBLISH_SUCCESS, 4));
        }
        MomentPublishFinishParam finishParam2 = iPublishStateChangeEvent.getFinishParam();
        if (finishParam2 != null && (aweme = finishParam2.getAweme()) != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        List<String> extraUploadText2 = iPublishStateChangeEvent.getPublishModel().getExtraUploadText();
        if (extraUploadText2 != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) extraUploadText2);
        }
        ALog.i("NotesDataCenter", O.C("publish success id: ", aid2, ", publish text: ", str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS387S0000000_29 aFLambdaS387S0000000_29, Object obj) {
        Object next;
        int iLJFF;
        Pair pair = (Pair) obj;
        List<ColorRingIdlModel> list = (List) pair.getFirst();
        Iterable iterable = (Iterable) pair.getFirst();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (((ColorRingIdlModel) obj2).getNotes() == null) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String uid = ((ColorRingIdlModel) it.next()).getUid();
            if (uid != null) {
                arrayList2.add(uid);
            }
        }
        Iterator it2 = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) pair.getSecond()).iterator();
        while (true) {
            NotesInfo notesInfo = null;
            if (!it2.hasNext()) {
                break;
            }
            String key = (String) it2.next();
            NotesDataRepository<NotesInfo> notesDataRepository = NotesDataCenter.LIZIZ;
            notesDataRepository.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            notesDataRepository.LIZJ().remove(key);
            Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC1407010mbo abstractC1407010mbo : set) {
                if (Intrinsics.areEqual(abstractC1407010mbo.LIZ, key)) {
                    arrayList3.add(abstractC1407010mbo);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((AbstractC1407010mbo) it3.next()).LIZ(new C1406990mbm(key, notesInfo, UpdateOpType.DELETE, 6));
            }
        }
        for (ColorRingIdlModel colorRingIdlModel : list) {
            String uid2 = colorRingIdlModel.getUid();
            if (uid2 != null) {
                Set<AbstractC1407010mbo> set2 = NotesDataCenter.LIZ;
                UCNotesInfo notes = colorRingIdlModel.getNotes();
                if (notes != null) {
                    NotesInfo notesInfo2 = new NotesInfo(notes.getItemId(), notes.getText(), notes.getHasDigg(), notes.getCreateTime(), notes.getTextTtl(), notes.getNotesType(), notes.getDuration(), notes.getTexts(), null, 1, null, null);
                    Iterator<T> it4 = colorRingIdlModel.getItems().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (Intrinsics.areEqual(notesInfo2.getItemId(), ((C1760190vnS) next).LIZLLL())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1760190vnS c1760190vnS = (C1760190vnS) next;
                    if (c1760190vnS != null) {
                        iLJFF = c1760190vnS.LJFF();
                    } else {
                        iLJFF = 1;
                    }
                    notesInfo2.setScope(iLJFF);
                    NotesDataRepository<NotesInfo> notesDataRepository2 = NotesDataCenter.LIZIZ;
                    notesDataRepository2.getClass();
                    notesDataRepository2.LIZJ().put(uid2, notesInfo2);
                    Set<AbstractC1407010mbo> set3 = NotesDataCenter.LIZ;
                    ArrayList arrayList4 = new ArrayList();
                    for (AbstractC1407010mbo abstractC1407010mbo2 : set3) {
                        if (Intrinsics.areEqual(abstractC1407010mbo2.LIZ, uid2)) {
                            arrayList4.add(abstractC1407010mbo2);
                        }
                    }
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        ((AbstractC1407010mbo) it5.next()).LIZ(new C1406990mbm(uid2, notesInfo2, UpdateOpType.UPDATE, 4));
                    }
                }
            }
        }
        if (!NotesDataCenter.LJ) {
            NotesDataCenter.LJ = true;
        }
        StringBuilder sb = new StringBuilder("uc sync modify ");
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            arrayList5.add(((ColorRingIdlModel) it6.next()).getNotes());
        }
        sb.append(arrayList5);
        sb.append(", delete ids: ");
        sb.append(pair.getSecond());
        ALog.i("NotesDataCenter", sb.toString());
        Map<String, C1789000wXv> map = MomentReachTrackMonitor.LIZ;
        MomentReachTrackMonitor.LIZJ("bubble");
        return Unit.INSTANCE;
    }
}
