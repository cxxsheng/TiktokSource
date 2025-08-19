package kotlin.jvm.internal;

import X.C02ER;
import X.C0KV8;
import X.C0MP8;
import X.C0MPE;
import X.C0MXS;
import X.C1105180ekz;
import X.C116N;
import X.C1276530jDM;
import X.C14PS;
import X.C157W;
import X.C1743980vNJ;
import X.C1745850vQK;
import X.C1856810yJI;
import X.C1GMK;
import X.C1GML;
import X.C1I1T;
import X.C1I4U;
import X.C1IB5;
import X.C1IJX;
import X.C1ILZ;
import X.C1IQU;
import X.C1IRX;
import X.C1IRY;
import X.C1IS7;
import X.C1IS8;
import X.C1IS9;
import X.C1ITS;
import X.C1ITT;
import X.C1ITU;
import X.C1ITV;
import X.C205123158c;
import X.C205163159q;
import X.C21247217yd;
import X.C2200241Ax9;
import X.C2201211Ayi;
import X.C2209831BUc;
import X.C2220321BoR;
import X.C2248391Csc;
import X.C2370421Hjx;
import X.C2370431Hjy;
import X.C2370461Hk1;
import X.C2370501Hk5;
import X.C2371121Hl5;
import X.C2371171HlA;
import X.C2371181HlB;
import X.C2371531Hlk;
import X.C2376581Htt;
import X.C2382161I6x;
import X.C2382181I6z;
import X.C2385331IJc;
import X.C2387421IRd;
import X.C2387441IRf;
import X.C2396861IlV;
import X.C268930AZc;
import X.C559630LqQ;
import X.C637302Tw;
import X.C818850VxY;
import X.InterfaceC1325790kUo;
import X.InterfaceC1351420lA9;
import X.InterfaceC1389020m8n;
import X.InterfaceC1420580mxh;
import X.InterfaceC1711370uWi;
import X.InterfaceC1721890ung;
import X.InterfaceC1722310uoM;
import X.InterfaceC1722610uoq;
import X.InterfaceC1724670usA;
import X.InterfaceC1727990uxW;
import X.InterfaceC1728050uxc;
import X.InterfaceC1731900v3p;
import X.InterfaceC1732920v5T;
import X.InterfaceC1737640vD5;
import X.InterfaceC1737840vDP;
import X.InterfaceC1738470vEQ;
import X.InterfaceC1740150vH8;
import X.InterfaceC1740560vHn;
import X.InterfaceC1740700vI1;
import X.InterfaceC1743600vMh;
import X.InterfaceC1744050vNQ;
import X.InterfaceC1745430vPe;
import X.InterfaceC1748800vV5;
import X.InterfaceC1750100vXB;
import X.InterfaceC1750510vXq;
import X.InterfaceC1751310vZ8;
import X.InterfaceC1752760vbT;
import X.InterfaceC1822650xQC;
import X.InterfaceC1838080xp5;
import X.InterfaceC1839040xqd;
import X.InterfaceC1840290xse;
import X.InterfaceC1842370xw0;
import X.InterfaceC1842430xw6;
import X.InterfaceC1844110xyo;
import X.InterfaceC1844120xyp;
import X.InterfaceC1847800y4l;
import X.InterfaceC1848870y6U;
import X.InterfaceC1854590yFi;
import X.InterfaceC1854600yFj;
import X.InterfaceC1854610yFk;
import X.InterfaceC1856270yIQ;
import X.InterfaceC1858290yLg;
import X.InterfaceC1860000yOR;
import X.InterfaceC1860550yPK;
import X.InterfaceC1861440yQl;
import X.InterfaceC1861760yRH;
import X.InterfaceC1862050yRk;
import X.InterfaceC1864200yVD;
import X.InterfaceC1865610yXU;
import X.InterfaceC1865910yXy;
import X.InterfaceC1866120yYJ;
import X.InterfaceC1866140yYL;
import X.InterfaceC1866720yZH;
import X.InterfaceC1919650zwe;
import X.InterfaceC20412714nK;
import X.InterfaceC20440714rq;
import X.InterfaceC205102157h;
import X.InterfaceC20554715Ok;
import X.InterfaceC21443918pG;
import X.InterfaceC2254961D7r;
import X.InterfaceC557320Lmh;
import X.InterfaceC560390Lre;
import X.InterfaceC569980MGz;
import X.InterfaceC576910MdC;
import X.InterfaceC576950MdG;
import Y.AContinuationS681S0100000_36;
import Y.AFunctionS482S0100000_51;
import Y.AObjectS327S0100000_38;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.eventbus.EventAdapterManager;
import com.aweme.im.platform.host.business.account.wrapper.AwemeCertResultStub;
import com.aweme.im.platform.host.business.bizsession.BizSessionAbilityImpl;
import com.aweme.im.platform.host.business.flow.FlowBizAbilityImpl;
import com.aweme.im.platform.host.business.friends.FriendsAbilityImpl;
import com.aweme.im.platform.host.business.homepage.AwemeMainAbilityImpl;
import com.aweme.im.platform.host.business.infrastructure.AwemeUserAbilityImpl;
import com.aweme.im.platform.host.business.map.MapAbilityImpl;
import com.aweme.im.platform.host.business.performance.PerfOptAbilityImpl;
import com.aweme.im.platform.host.business.pitaya.PitayaAbilityImpl;
import com.aweme.im.platform.host.business.plugin.PluginAbilityImpl;
import com.aweme.im.platform.host.business.push.AwemePushAbilityImpl;
import com.aweme.im.platform.host.business.relation.RelationAbilityImpl;
import com.aweme.im.platform.host.business.shopping.ShoppingAbilityImpl;
import com.aweme.im.platform.host.inner.business.format.FormatAbilityImpl;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bd.im.model.IIMContact;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.gamecp.common.model.banner.FeedBannerContainer__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.banner.FeedBanner__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.banner.RankRoundBanner__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.feed.FeedExtra_LogPb__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.RankUser__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.Ranking__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.RoomStats_UserComposition__ProtoDecoder;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel__ProtoDecoder;
import com.bytedance.android.live.base.model.dynamic.VideoItem__ProtoDecoder;
import com.bytedance.android.live.base.model.user.AnchorLevel__ProtoDecoder;
import com.bytedance.android.live.base.model.user.FollowInfo__ProtoDecoder;
import com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder;
import com.bytedance.android.live.base.model.user.NobleLevelInfo__ProtoDecoder;
import com.bytedance.android.live.base.model.user.UserHonor__ProtoDecoder;
import com.bytedance.android.live.base.model.user.User__ProtoDecoder;
import com.bytedance.android.live.base.model.user.XiguaParams__ProtoDecoder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feed.tab.model.NewItemTab__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus_Style__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text__ProtoDecoder;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.android.xrsdk.api.ab.IXrtcAbService;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.utils.AbiUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.im.core.exp.DbCostMonitorNeedStackTagWhiteListInternal;
import com.bytedance.ies.im.core.exp.IMSdkDBReportSettings;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nlemedia.DefaultNLEExecutor;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.im.core.abtest.DBCostReportConfig;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.account.AccountAbilityImpl;
import com.im.platform.aweme.legacy.BusinessCommonAbilityImpl;
import com.im.platform.aweme.moment.MomentAbilityImpl;
import com.im.platform.basic.IMLogInstance;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.common.lib.AppLogNewUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.legoimpl.configservice.EzPermissionGlobalConfigProviderServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.business.nonage.config.NewUserAgeConfirmSetting;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.search.experiment.AdSearchXScreenEnterIMAddQuery;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.base.Callback;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.ShareRecommendTextSettings;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitSetting;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HotLaunchFakeQuitRefreshExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HotLaunchRefreshExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TabChangeRefreshExp;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.closefriends.service.IMomentService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.closefriends.service.MomentServiceImp;
import com.ss.android.ugc.aweme.comment.CommentWatermarkServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentWatermarkService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogBasicService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.decoupling.service.PluginResourcesAdaptAdaptServiceImpl;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeFeedAnchorEnabledExp;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeQuickModuleDegradeExp;
import com.ss.android.ugc.aweme.degrade.experiment.BizDegradeModuleConfig;
import com.ss.android.ugc.aweme.degrade.experiment.FeedAnchorDegradeConfig;
import com.ss.android.ugc.aweme.degrade.experiment.FeedHighPerfModeExp;
import com.ss.android.ugc.aweme.discover.net.SearchThreadPriorityExperiment;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveDex2OatPythiaAB;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveParamAB;
import com.ss.android.ugc.aweme.dpf.stats.GcDetailInfoSignalAB;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiGenerateHelper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseBtmChainConfigSetting;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.experiment.FollowLongLinkOpt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.XiaoyiIMDonationExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarService;
import com.ss.android.ugc.aweme.feed.chapter.experiment.EachChapterShareEnable;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketLoggerService;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketLogService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketUtilService;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.fund.transfer.service.ITransferService;
import com.ss.android.ugc.aweme.fund.transfer.service.TransferService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkMsgExtra;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.RemoteLongLinkMessage;
import com.ss.android.ugc.aweme.helper.imagex.experiment.SearchImageShrinkExperiment;
import com.ss.android.ugc.aweme.homepage.ILegouMessageServiceDefaultImpl;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.abtest.ABLongArticle;
import com.ss.android.ugc.aweme.im.abtest.ActionBarMiniAppUnionSettings;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.biz.api.IIMBizService;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveCardSettings;
import com.ss.android.ugc.aweme.im.notification.IMPushSettingRepo;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMActTimeFixSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMActTimeIMockEnableSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMActTimeLogReportSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMUnReadGroupOwnerMsgOptFallback;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveFollowStatusFixSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.ActionBarMiniSchemaCommonChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.X2CSessionListFragmentHeadViewInflate;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.X2CSessionListFragmentInflate;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.X2CSessionListViewHolderInflate;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.init.HLGImRainBubbleFor2023SpringFestival;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxHelper;
import com.ss.android.ugc.aweme.im.sdk.deeplink.IMRouteSettings;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2;
import com.ss.android.ugc.aweme.im.sdk.group.xr.CallingInviteFiendPureFragment;
import com.ss.android.ugc.aweme.im.sdk.huawei.xiaoyi.DonationStatusStore;
import com.ss.android.ugc.aweme.im.sdk.huawei.xiaoyi.IMDonationProvider;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.TabSpecActController;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleLayoutApi;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.configure.memories.FlashbackIconType;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImLogInstanceSetting;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.aweme.im.ui.IncentiveChatOutSiteShareHelper;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.interaction.mention.feed.service.MentionFeedServiceImpl;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.jingxuan.core.api.praise.JXPraiseTriggerScene;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.block.ExitReasonAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.ForestWatcherAB;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.listen.IListenAwemeService;
import com.ss.android.ugc.aweme.listen.ListenAwemeServiceImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManager;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushExp;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.net.monitor.TrafficErrorManager;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.NoticeServiceServiceImpl;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeExperiment;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.search.IByteSyncInitService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.settings.SearchFeedbackTips;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.PrivacyServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.ByteSyncInitServiceImpl;
import com.ss.android.ugc.aweme.services.FollowService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.LocalBasicUserServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.config.AlbumAutoFilmLoadingUiConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.shadow.config.HpVideoTopShadowConfig;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceController;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExp;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl;
import com.ss.android.ugc.aweme.xiaoyi.experiment.DonationFrequencyController;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.byteaudiokit.type.BAudioKitAudioCodecType;
import com.ss.byteaudiokit.type.BAudioKitChannelNumber;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.BAudioKitSampleRate;
import com.ss.byteaudiokit.type.device.BAudioKitADMConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioEncodeConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioInputStreamConfig;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapp.titlebar.CustomNavigtionBarConfigHelper;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.internal.schedulers.SingleScheduler;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class AFLambdaS350S0000000_52 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(433);
    public final int $t;

    public static AFLambdaS350S0000000_52 get$arr$(int i) {
        AFLambdaS350S0000000_52 aFLambdaS350S0000000_52 = (AFLambdaS350S0000000_52) arr$.get(i);
        if (aFLambdaS350S0000000_52 != null) {
            return aFLambdaS350S0000000_52;
        }
        arr$.compareAndSet(i, null, new AFLambdaS350S0000000_52(i));
        return (AFLambdaS350S0000000_52) arr$.get(i);
    }

    public static final Object invoke$20(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$25(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$26(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$27(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$28(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$29(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return C21247217yd.LIZJ(IImageModel.class);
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
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ImmutableList.of(new CountryCode(R.string.__res_0x7f1104f1, "A", "AL", "+355"), new CountryCode(R.string.__res_0x7f110589, "A", "DZ", "+213"), new CountryCode(R.string.__res_0x7f110388, "A", "AF", "+93"), new CountryCode(R.string.__res_0x7f11067b, "A", "AR", "+54"), new CountryCode(R.string.__res_0x7f11b508, "A", "AE", "+971"), new CountryCode(R.string.__res_0x7f110683, "A", "AW", "+297"), new CountryCode(R.string.__res_0x7f11647c, "A", "OM", "+968"), new CountryCode(R.string.__res_0x7f110bcf, "A", "AZ", "+994"), new CountryCode(R.string.__res_0x7f110685, "A", "SH", "+247"), new CountryCode(R.string.__res_0x7f112a90, "A", "EG", "+20"), new CountryCode(R.string.__res_0x7f112c41, "A", "ET", "+251"), new CountryCode(R.string.__res_0x7f114f59, "A", "IE", "+353"), new CountryCode(R.string.__res_0x7f112c3f, "A", "EE", "+372"), new CountryCode(R.string.__res_0x7f1105ee, "A", "AD", "+376"), new CountryCode(R.string.__res_0x7f1105f0, "A", "AO", "+244"), new CountryCode(R.string.__res_0x7f1105f1, "A", "AI", "+1 264"), new CountryCode(R.string.__res_0x7f110621, "A", "AG", "+1 268"), new CountryCode(R.string.__res_0x7f1106be, "A", "AT", "+43"), new CountryCode(R.string.__res_0x7f11bc5b, "A", "AX", "+358 18"), new CountryCode(R.string.__res_0x7f1106bc, "A", "AU", "+61"), new CountryCode(R.string.__res_0x7f1106bd, "A", "AU", "+672"), new CountryCode(R.string.__res_0x7f110c08, "B", "BB", "+1 246"), new CountryCode(R.string.__res_0x7f110bf6, "B", "BS", "+1 242"), new CountryCode(R.string.__res_0x7f11661d, "B", "PK", "+92"), new CountryCode(R.string.__res_0x7f116623, "B", "PY", "+595"), new CountryCode(R.string.__res_0x7f116620, "B", "PS", "+970"), new CountryCode(R.string.__res_0x7f110bf7, "B", "BH", "+973"), new CountryCode(R.string.__res_0x7f116621, "B", "PA", "+507"), new CountryCode(R.string.__res_0x7f110e60, "B", "BR", "+55"), new CountryCode(R.string.__res_0x7f116622, "B", "PG", "+675"), new CountryCode(R.string.__res_0x7f110d23, "B", "BY", "+375"), new CountryCode(R.string.__res_0x7f110d27, "B", "BM", "+1 441"), new CountryCode(R.string.__res_0x7f110e97, "B", "BG", "+359"), new CountryCode(R.string.__res_0x7f11636a, "B", "MP", "+1 670"), new CountryCode(R.string.__res_0x7f110d26, "B", "BJ", "+229"), new CountryCode(R.string.__res_0x7f110d24, "B", "BE", "+32"), new CountryCode(R.string.__res_0x7f113a6d, "B", "IS", "+354"), new CountryCode(R.string.__res_0x7f110e30, "B", "BA", "+387"), new CountryCode(R.string.__res_0x7f116b24, "B", "PL", "+48"), new CountryCode(R.string.__res_0x7f110e2d, "B", "BO", "+591"), new CountryCode(R.string.__res_0x7f110d25, "B", "BZ", "+501"), new CountryCode(R.string.__res_0x7f110e31, "B", "BW", "+267"), new CountryCode(R.string.__res_0x7f110d3d, "B", "BT", "+975"), new CountryCode(R.string.__res_0x7f110ea6, "B", "BF", "+226"), new CountryCode(R.string.__res_0x7f110ea7, "B", "BI", "+257"), new CountryCode(R.string.__res_0x7f116369, "C", "KP", "+850"), new CountryCode(R.string.__res_0x7f112c13, "C", "GQ", "+240"), new CountryCode(R.string.__res_0x7f11233e, "D", "DK", "+45"), new CountryCode(R.string.__res_0x7f1135f8, "D", "DE", "+49"), new CountryCode(R.string.__res_0x7f118c30, "D", "TG", "+228"), new CountryCode(R.string.__res_0x7f110867, "D", "DM", "+1 767"), new CountryCode(R.string.__res_0x7f110868, "D", "DO", "+1 809"), new CountryCode(R.string.__res_0x7f110868, "D", "DO", "+1 829"), new CountryCode(R.string.__res_0x7f110868, "D", "DO", "+1 849"), new CountryCode(R.string.__res_0x7f117707, "E", "RU", "+7"), new CountryCode(R.string.__res_0x7f1129bc, "E", "EC", "+593"), new CountryCode(R.string.__res_0x7f112c15, "E", "ER", "+291"), new CountryCode(R.string.__res_0x7f11330f, "F", "FR", "+33"), new CountryCode(R.string.__res_0x7f112f32, "F", "FO", "+298"), new CountryCode(R.string.__res_0x7f11331d, "F", "PF", "+689"), new CountryCode(R.string.__res_0x7f11331c, "F", "GF", "+594"), new CountryCode(R.string.__res_0x7f11b64c, "F", "VA", "+379"), new CountryCode(R.string.__res_0x7f110fd3, "F", "CV", "+238"), new CountryCode(R.string.__res_0x7f1166e6, "F", "PH", "+63"), new CountryCode(R.string.__res_0x7f113078, "F", "FJ", "+679"), new CountryCode(R.string.__res_0x7f1130a9, "F", "FI", "+358"), new CountryCode(R.string.__res_0x7f11343a, "G", "GM", "+220"), new CountryCode(R.string.__res_0x7f11018b, "G", "CG", "+242"), new CountryCode(R.string.__res_0x7f11018c, "G", "CD", "+243"), new CountryCode(R.string.__res_0x7f1115db, "G", "CO", "+57"), new CountryCode(R.string.__res_0x7f111f39, "G", "CR", "+506"), new CountryCode(R.string.__res_0x7f1137d4, "G", "GD", "+1 473"), new CountryCode(R.string.__res_0x7f1137d3, "G", "GL", "+299"), new CountryCode(R.string.__res_0x7f1135f7, "G", "GE", "+995"), new CountryCode(R.string.__res_0x7f11380b, "G", "GP", "+590"), new CountryCode(R.string.__res_0x7f11380c, "G", "GU", "+1 671"), new CountryCode(R.string.__res_0x7f11384b, "G", "GY", "+592"), new CountryCode(R.string.__res_0x7f11226d, "G", "CU", "+53"), new CountryCode(R.string.__res_0x7f113850, "H", "HT", "+509"), new CountryCode(R.string.__res_0x7f1184eb, "H", "KR", "+82"), new CountryCode(R.string.__res_0x7f116217, "H", "NL", "+31"), new CountryCode(R.string.__res_0x7f11620e, "H", "AN", "+599"), new CountryCode(R.string.__res_0x7f113961, "H", "HN", "+504"), new CountryCode(R.string.__res_0x7f115e2f, "H", "ME", "+382"), new CountryCode(R.string.__res_0x7f114f93, "H", "KZ", "+7 6"), new CountryCode(R.string.__res_0x7f114f93, "H", "KZ", "+7 7"), new CountryCode(R.string.__res_0x7f112566, "J", "DJ", "+253"), new CountryCode(R.string.__res_0x7f110f99, "J", "CA", "+1"), new CountryCode(R.string.__res_0x7f114fbc, "J", "KG", "+996"), new CountryCode(R.string.__res_0x7f113849, "J", "GN", "+224"), new CountryCode(R.string.__res_0x7f113609, "J", "GH", "+233"), new CountryCode(R.string.__res_0x7f113435, "J", "GA", "+241"), new CountryCode(R.string.__res_0x7f110f5a, "J", "KH", "+855"), new CountryCode(R.string.__res_0x7f112299, "J", "CZ", "+420"), new CountryCode(R.string.__res_0x7f11384a, "J", "GW", "+245"), new CountryCode(R.string.__res_0x7f114fa3, "J", "KI", "+686"), new CountryCode(R.string.__res_0x7f11bc55, "J", "ZW", "+263"), new CountryCode(R.string.__res_0x7f110f81, "K", "CM", "+237"), new CountryCode(R.string.__res_0x7f1172b6, "K", "QA", "+974"), new CountryCode(R.string.__res_0x7f111023, "K", "KY", "+1 345"), new CountryCode(R.string.__res_0x7f111dad, "K", "KM", "+269"), new CountryCode(R.string.__res_0x7f114f96, "K", "XK", "+383"), new CountryCode(R.string.__res_0x7f11229b, "K", "CI", "+225"), new CountryCode(R.string.__res_0x7f114fbb, "K", "KW", "+965"), new CountryCode(R.string.__res_0x7f112261, "K", "HR", "+385"), new CountryCode(R.string.__res_0x7f114f95, "K", "KE", "+254"), new CountryCode(R.string.__res_0x7f11502a, "L", "LV", "+371"), new CountryCode(R.string.__res_0x7f115084, "L", "LS", "+266"), new CountryCode(R.string.__res_0x7f114fe5, "L", "LA", "+856"), new CountryCode(R.string.__res_0x7f11507b, "L", "LB", "+961"), new CountryCode(R.string.__res_0x7f11514b, "L", "LT", "+370"), new CountryCode(R.string.__res_0x7f115089, "L", "LR", "+231"), new CountryCode(R.string.__res_0x7f11508c, "L", "LY", "+218"), new CountryCode(R.string.__res_0x7f11508d, "L", "LI", "+423"), new CountryCode(R.string.__res_0x7f117691, "L", "RE", "+262"), new CountryCode(R.string.__res_0x7f115611, "L", "LU", "+352"), new CountryCode(R.string.__res_0x7f117709, "L", "RW", "+250"), new CountryCode(R.string.__res_0x7f1176e3, "L", "RO", "+40"), new CountryCode(R.string.__res_0x7f115646, "M", "MG", "+261"), new CountryCode(R.string.__res_0x7f11566a, "M", "MV", "+960"), new CountryCode(R.string.__res_0x7f115676, "M", "MT", "+356"), new CountryCode(R.string.__res_0x7f115668, "M", "MW", "+265"), new CountryCode(R.string.__res_0x7f115669, "M", "MY", "+60"), new CountryCode(R.string.__res_0x7f11566c, "M", "ML", "+223"), new CountryCode(R.string.__res_0x7f115645, "M", "MK", "+389"), new CountryCode(R.string.__res_0x7f115694, "M", "MH", "+692"), new CountryCode(R.string.__res_0x7f115695, "M", "MQ", "+596"), new CountryCode(R.string.__res_0x7f1156da, "M", "YT", "+262"), new CountryCode(R.string.__res_0x7f1156cf, "M", "MU", "+230"), new CountryCode(R.string.__res_0x7f1156ce, "M", "MR", "+222"), new CountryCode(R.string.__res_0x7f11b50a, "M", "US", "+1"), new CountryCode(R.string.__res_0x7f1105e3, "M", "AS", "+1 684"), new CountryCode(R.string.__res_0x7f11b45d, "M", "VI", "+1 340"), new CountryCode(R.string.__res_0x7f115e2e, "M", "MN", "+976"), new CountryCode(R.string.__res_0x7f115e31, "M", "MS", "+1 664"), new CountryCode(R.string.__res_0x7f110c01, "M", "BD", "+880"), new CountryCode(R.string.__res_0x7f1166db, "M", "PE", "+51"), new CountryCode(R.string.__res_0x7f115b8f, "M", "FM", "+691"), new CountryCode(R.string.__res_0x7f11613b, "M", "MM", "+95"), new CountryCode(R.string.__res_0x7f115ddb, "M", "MD", "+373"), new CountryCode(R.string.__res_0x7f115e49, "M", "MA", "+212"), new CountryCode(R.string.__res_0x7f115e2a, "M", "MC", "+377"), new CountryCode(R.string.__res_0x7f115e74, "M", "MZ", "+258"), new CountryCode(R.string.__res_0x7f1157db, "M", "MX", "+52"), new CountryCode(R.string.__res_0x7f116145, "N", "NA", "+264"), new CountryCode(R.string.__res_0x7f1184e9, "N", "ZA", "+27"), new CountryCode(R.string.__res_0x7f116214, "N", "NP", "+977"), new CountryCode(R.string.__res_0x7f1162e7, "N", "NI", "+505"), new CountryCode(R.string.__res_0x7f1162f0, "N", "NE", "+227"), new CountryCode(R.string.__res_0x7f1162f1, "N", "NG", "+234"), new CountryCode(R.string.__res_0x7f11636b, "N", "NO", "+47"), new CountryCode(R.string.__res_0x7f11661e, "P", "PW", "+680"), new CountryCode(R.string.__res_0x7f116b67, "P", "PT", "+351"), new CountryCode(R.string.__res_0x7f114f76, "R", "JP", "+81"), new CountryCode(R.string.__res_0x7f1186fe, "R", "SE", "+46"), new CountryCode(R.string.__res_0x7f118724, "R", "CH", "+41"), new CountryCode(R.string.__res_0x7f1113a4, "S", "CX", "+61"), new CountryCode(R.string.__res_0x7f118593, "S", "KN", "+1 869"), new CountryCode(R.string.__res_0x7f118594, "S", "LC", "+1 758"), new CountryCode(R.string.__res_0x7f11771d, "S", "SM", "+378"), new CountryCode(R.string.__res_0x7f118596, "S", "PM", "+508"), new CountryCode(R.string.__res_0x7f118597, "S", "VC", "+1 784"), new CountryCode(R.string.__res_0x7f118521, "S", "LK", "+94"), new CountryCode(R.string.__res_0x7f11846a, "S", "SK", "+421"), new CountryCode(R.string.__res_0x7f11846b, "S", "SI", "+386"), new CountryCode(R.string.__res_0x7f1186fd, "S", "SZ", "+268"), new CountryCode(R.string.__res_0x7f1186cd, "S", "SD", "+249"), new CountryCode(R.string.__res_0x7f1186f7, "S", "SR", "+597"), new CountryCode(R.string.__res_0x7f1184cd, "S", "SO", "+252"), new CountryCode(R.string.__res_0x7f11772e, "S", "SA", "+966"), new CountryCode(R.string.__res_0x7f117fec, "S", "SC", "+248"), new CountryCode(R.string.__res_0x7f112298, "S", "CY", "+357"), new CountryCode(R.string.__res_0x7f117ad3, "S", "SN", "+221"), new CountryCode(R.string.__res_0x7f1183ad, "S", "SL", "+232"), new CountryCode(R.string.__res_0x7f117ae0, "S", "RS", "+381"), new CountryCode(R.string.__res_0x7f112a91, "S", "SV", "+503"), new CountryCode(R.string.__res_0x7f11771b, "S", "WS", "+685"), new CountryCode(R.string.__res_0x7f118c33, "T", "TO", "+676"), new CountryCode(R.string.__res_0x7f1187bf, "T", "TZ", "+255"), new CountryCode(R.string.__res_0x7f118b07, "T", "TH", "+66"), new CountryCode(R.string.__res_0x7f11b430, "T", "TC", "+1 649"), new CountryCode(R.string.__res_0x7f11b401, "T", "TN", "+216"), new CountryCode(R.string.__res_0x7f11b439, "T", "TV", "+688"), new CountryCode(R.string.__res_0x7f11b42e, "T", "TR", "+90"), new CountryCode(R.string.__res_0x7f11b42f, "T", "TM", "+993"), new CountryCode(R.string.__res_0x7f1187b3, "T", "TJ", "+992"), new CountryCode(R.string.__res_0x7f118d64, "T", "TT", "+1 868"), new CountryCode(R.string.__res_0x7f11b647, "W", "UZ", "+998"), new CountryCode(R.string.__res_0x7f11b5af, "W", "UY", "+598"), new CountryCode(R.string.__res_0x7f11b4ab, "W", "UA", "+380"), new CountryCode(R.string.__res_0x7f11b46a, "W", "UG", "+256"), new CountryCode(R.string.__res_0x7f110e81, "W", "BN", "+673"), new CountryCode(R.string.__res_0x7f11b664, "W", "VE", "+58"), new CountryCode(R.string.__res_0x7f113815, "W", "GT", "+502"), new CountryCode(R.string.__res_0x7f11b64a, "W", "VU", "+678"), new CountryCode(R.string.__res_0x7f113a41, "X", "HU", "+36"), new CountryCode(R.string.__res_0x7f1162d3, "X", "NZ", "+64"), new CountryCode(R.string.__res_0x7f11623d, "X", "NC", "+687"), new CountryCode(R.string.__res_0x7f1183ec, "X", "SG", "+65"), new CountryCode(R.string.__res_0x7f1137c4, "X", "GR", "+30"), new CountryCode(R.string.__res_0x7f1184f0, "X", "ES", "+34"), new CountryCode(R.string.__res_0x7f11877b, "X", "SY", "+963"), new CountryCode(R.string.__res_0x7f11b784, "Y", "VN", "+84"), new CountryCode(R.string.__res_0x7f114f8e, "Y", "JO", "+962"), new CountryCode(R.string.__res_0x7f110e67, "Y", "VG", "+1 284"), new CountryCode(R.string.__res_0x7f11b509, "Y", "GB", "+44"), new CountryCode(R.string.__res_0x7f114e0a, "Y", "ID", "+62"), new CountryCode(R.string.__res_0x7f114e09, "Y", "IN", "+91"), new CountryCode(R.string.__res_0x7f114f70, "Y", "IT", "+39"), new CountryCode(R.string.__res_0x7f114f69, "Y", "IL", "+972"), new CountryCode(R.string.__res_0x7f114f57, "Y", "IR", "+98"), new CountryCode(R.string.__res_0x7f114f58, "Y", "IQ", "+964"), new CountryCode(R.string.__res_0x7f11bbd1, "Y", "YE", "+967"), new CountryCode(R.string.__res_0x7f11067c, "Y", "AM", "+374"), new CountryCode(R.string.__res_0x7f114f75, "Y", "JM", "+1 876"), new CountryCode(R.string.__res_0x7f110e66, "Y", "IO", "+246"), new CountryCode(R.string.__res_0x7f115644, "Z", "MO", "+853"), new CountryCode(R.string.__res_0x7f111368, "Z", "CN", "+86"), new CountryCode(R.string.__res_0x7f1187b2, "Z", "TW", "+886"), new CountryCode(R.string.__res_0x7f113963, "Z", "HK", "+852"), new CountryCode(R.string.__res_0x7f111050, "Z", "CF", "+236"), new CountryCode(R.string.__res_0x7f111366, "Z", "CL", "+56"), new CountryCode(R.string.__res_0x7f11360a, "Z", "GI", "+350"), new CountryCode(R.string.__res_0x7f11108b, "Z", "TD", "+235"), new CountryCode(R.string.__res_0x7f11bc51, "Z", "ZM", "+260"));
    }

    public static final Object invoke$1(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ImageModelLive.a;
    }

    public static final Object invoke$10(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ImageModelLive.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ImageModelLive.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ImageModelLive.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS350S0000000_52(int i) {
        super(0);
        this.$t = i;
    }

    public static final Object invoke$11(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RankUser__ProtoDecoder.Companion.getClass();
        return RankUser__ProtoDecoder.META;
    }

    public static final Object invoke$112(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$113(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$114(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$115(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$116(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$117(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$118(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$119(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$12(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomStats_UserComposition__ProtoDecoder.Companion.getClass();
        return RoomStats_UserComposition__ProtoDecoder.META;
    }

    public static final Object invoke$123(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        NewItemTab__ProtoDecoder.Companion.getClass();
        return NewItemTab__ProtoDecoder.META;
    }

    public static final Object invoke$124(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$125(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$126(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$127(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$128(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$129(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$13(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        VideoItem__ProtoDecoder.Companion.getClass();
        return VideoItem__ProtoDecoder.META;
    }

    public static final Object invoke$130(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$131(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$132(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$133(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$134(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$135(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$136(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$137(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$138(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$139(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$14(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        VideoItem__ProtoDecoder.Companion.getClass();
        return VideoItem__ProtoDecoder.META;
    }

    public static final Object invoke$140(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$141(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$142(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$143(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$144(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$145(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$146(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$147(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$148(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$149(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$15(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        VideoItem__ProtoDecoder.Companion.getClass();
        return VideoItem__ProtoDecoder.META;
    }

    public static final Object invoke$150(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$151(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$152(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$153(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$154(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$155(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$156(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$157(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$158(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$159(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$16(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        VideoItem__ProtoDecoder.Companion.getClass();
        return VideoItem__ProtoDecoder.META;
    }

    public static final Object invoke$160(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$161(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$162(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$163(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$164(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$165(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$166(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$167(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$168(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$169(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$17(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        VideoItem__ProtoDecoder.Companion.getClass();
        return VideoItem__ProtoDecoder.META;
    }

    public static final Object invoke$170(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$177(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static final Object invoke$178(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static final Object invoke$179(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static final Object invoke$18(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$180(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static final Object invoke$181(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static final Object invoke$182(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static final Object invoke$183(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$184(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$185(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$19(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new DefaultNLEExecutor(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C2371121Hl5();
    }

    public static final Object invoke$2(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FeedBanner__ProtoDecoder.Companion.getClass();
        return FeedBanner__ProtoDecoder.META;
    }

    public static final Object invoke$21(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$22(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$23(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$24(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$3(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Ranking__ProtoDecoder.Companion.getClass();
        return Ranking__ProtoDecoder.META;
    }

    public static final Object invoke$30(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$31(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C1I4U(new Executor() { // from class: com.ss.android.ugc.aweme.aigc.manager.EditAigcExecutor$mainExecutor$2$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS883S0100000_52(runnable, 53));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C1ITU(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C1ITV(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C1ITS(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C1ITT(0);
    }

    public static final Object invoke$32(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$33(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FollowInfo__ProtoDecoder.Companion.getClass();
        return FollowInfo__ProtoDecoder.META;
    }

    public static final Object invoke$34(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$35(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$36(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new BAudioKitMp4WriterConfig();
    }

    public static final Object invoke$37(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Keva keva = ScreenInBurnManager.LIZ;
        return Unit.INSTANCE;
    }

    public static final Object invoke$38(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Keva.getRepo("album_auto_film_repo");
    }

    public static final Object invoke$39(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$4(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FeedBannerContainer__ProtoDecoder.Companion.getClass();
        return FeedBannerContainer__ProtoDecoder.META;
    }

    public static final Object invoke$40(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new NetworkSmartSliceController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C1I4U(new Executor() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.tarot.TarotFollowExecutor$mainExecutor$2$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS883S0100000_52(runnable, 192));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Jato.keepBuffers();
        return Unit.INSTANCE;
    }

    public static final Object invoke$41(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Jato.glPrioPromote("0100");
        return Unit.INSTANCE;
    }

    public static final Object invoke$42(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Jato.optTextureBufferQueue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Jato.releaseBuffers();
        return Unit.INSTANCE;
    }

    public static final Object invoke$43(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$44(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$45(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$46(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$47(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$48(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$49(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$5(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FeedExtra_LogPb__ProtoDecoder.Companion.getClass();
        return FeedExtra_LogPb__ProtoDecoder.META;
    }

    public static final Object invoke$50(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$51(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$52(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$53(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$54(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$55(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FollowInfo__ProtoDecoder.Companion.getClass();
        return FollowInfo__ProtoDecoder.META;
    }

    public static final Object invoke$56(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        HostInfo__ProtoDecoder.Companion.getClass();
        return HostInfo__ProtoDecoder.META;
    }

    public static final Object invoke$57(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$58(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$59(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$6(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        RankRoundBanner__ProtoDecoder.Companion.getClass();
        return RankRoundBanner__ProtoDecoder.META;
    }

    public static final Object invoke$60(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        NobleLevelInfo__ProtoDecoder.Companion.getClass();
        return NobleLevelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$61(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        UserHonor__ProtoDecoder.Companion.getClass();
        return UserHonor__ProtoDecoder.META;
    }

    public static final Object invoke$62(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$63(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$64(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        User__ProtoDecoder.Companion.getClass();
        return User__ProtoDecoder.META;
    }

    public static final Object invoke$65(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        AnchorLevel__ProtoDecoder.Companion.getClass();
        return AnchorLevel__ProtoDecoder.META;
    }

    public static final Object invoke$66(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        XiguaParams__ProtoDecoder.Companion.getClass();
        return XiguaParams__ProtoDecoder.META;
    }

    public static final Object invoke$67(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$68(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$69(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$7(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FeedBannerContainer__ProtoDecoder.Companion.getClass();
        return FeedBannerContainer__ProtoDecoder.META;
    }

    public static final Object invoke$70(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$71(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$72(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$73(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$74(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$75(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$76(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$77(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$78(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$79(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$80(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$81(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$82(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$83(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FollowInfo__ProtoDecoder.Companion.getClass();
        return FollowInfo__ProtoDecoder.META;
    }

    public static final Object invoke$84(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Text__ProtoDecoder.Companion.getClass();
        return Text__ProtoDecoder.META;
    }

    public static final Object invoke$85(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$86(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$87(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$88(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$91(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$92(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$93(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$94(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$95(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Object invoke$96(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceLynxExplainCardContextService", "on explain card create");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceLynxExplainCardContextService", "on explain card start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceImportantCardContextService", "on important card create");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceImportantCardContextService", "on important card start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceImportantCardContextService", "on important card show");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceImportantCardContextService", "on important card hide");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceImportantCardContextService", "on important card destroy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceExplainCardContextService", "card create");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceExplainCardContextService", "card start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceExplainCardContextService", "card show");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceExplainCardContextService", "card hide");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AudienceExplainCardContextService", "card destroy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("WelfareCommonCard", "onCreate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("WelfareCommonCard", "onStart");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("WelfareCommonCard", "onDestroy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new SSettingKey<C2370461Hk1>() { // from class: X.1Hk3
            {
                new C2370461Hk1();
                new C2370461Hk1();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("EcommerceCommonCard", "onCreate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("EcommerceCommonCard", "onStart");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("EcommerceCommonCard", "onShow");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("EcommerceCommonCard", "onHide");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ALogger.i("EcommerceCommonCard", "onDestroy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        EzPermission.globalConfig = EzPermissionGlobalConfigProviderServiceImpl.LJIIIIZZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().LIZLLL();
        return AccountAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().kf();
        return new C1IS7() { // from class: X.1IS4
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Bf();
        return new InterfaceC1737840vDP() { // from class: X.1Dhb
            @Override // X.InterfaceC1737840vDP
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1737840vDP
            public final void onConvertPagePause(int i) {
                C787810Uoa.LIZ(i);
            }

            @Override // X.InterfaceC1737840vDP
            public final void onConvertPageResume(int i) {
                C787810Uoa.LIZIZ(i);
            }

            @Override // X.InterfaceC1737840vDP
            public final void onEnterConvertPage(int i) {
                C787810Uoa.LIZJ(i, ConvertPageType.CHAT_ROOM);
            }

            @Override // X.InterfaceC1737840vDP
            public final void onLeaveConvertPage(int i) {
                C787810Uoa.LJ(i, ConvertPageType.CHAT_ROOM);
            }

            @Override // X.InterfaceC1737840vDP
            public final void LIZ(String str, Map extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (!Intrinsics.areEqual("im", "im")) {
                    return;
                }
                C1565020qif.LIZIZ(str, RouterType.IM, extra);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().application();
        return new InterfaceC1740700vI1() { // from class: X.12XD
            @Override // X.InterfaceC1740700vI1
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1740700vI1
            public final void LJI() {
            }

            @Override // X.InterfaceC1740700vI1
            public final void isDebug() {
            }

            @Override // X.InterfaceC1740700vI1
            public final Observable<Application> LJ() {
                return AppMonitor.INSTANCE.getAppQuitOb();
            }

            @Override // X.InterfaceC1740700vI1
            public final Activity LJFF() {
                return AppMonitor.INSTANCE.getTopResumeActivity();
            }

            @Override // X.InterfaceC1740700vI1
            public final Observable<Activity> LJII() {
                return AppMonitor.INSTANCE.getActivityPausedOb();
            }

            @Override // X.InterfaceC1740700vI1
            public final String LJIIIZ() {
                return AppContextManager.getApiHost().API_HOST_I_SNSSDK;
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean LJIIJ() {
                return C1270020j2r.LIZ().LIZ;
            }

            @Override // X.InterfaceC1740700vI1
            public final long LJIIJJI() {
                return AppContextManager.INSTANCE.getBussinessVersionCode();
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean LJIIL() {
                return AppContextManager.INSTANCE.isHotsoon();
            }

            @Override // X.InterfaceC1740700vI1
            public final long LJIILL() {
                return AppMonitor.INSTANCE.getLastTimeEnterForeground();
            }

            @Override // X.InterfaceC1740700vI1
            public final int getAppId() {
                return AppContextManager.INSTANCE.getAppId();
            }

            @Override // X.InterfaceC1740700vI1
            public final String getAppName() {
                return AppContextManager.INSTANCE.getAppName();
            }

            @Override // X.InterfaceC1740700vI1
            public final Context getApplicationContext() {
                return AppContextManager.INSTANCE.getApplicationContext();
            }

            @Override // X.InterfaceC1740700vI1
            public final String getBusinessVersionName() {
                return AppContextManager.INSTANCE.getBussinessVersionName();
            }

            @Override // X.InterfaceC1740700vI1
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // X.InterfaceC1740700vI1
            public final Activity getCurrentActivity() {
                return AppMonitor.INSTANCE.getCurrentActivity();
            }

            @Override // X.InterfaceC1740700vI1
            public final Activity getTopActivity() {
                return ActivityStack.getTopActivity();
            }

            @Override // X.InterfaceC1740700vI1
            public final long getUpdateVersionCode() {
                return AppContextManager.INSTANCE.getUpdateVersionCode();
            }

            @Override // X.InterfaceC1740700vI1
            public final long getVersionCode() {
                return AppContextManager.INSTANCE.getVersionCode();
            }

            @Override // X.InterfaceC1740700vI1
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean isAppBackground() {
                return AppMonitor.INSTANCE.isAppBackground();
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean isAppHot() {
                return AppMonitor.INSTANCE.isAppHot();
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean isNightMode() {
                return TiktokSkinHelper.isNightMode();
            }

            @Override // X.InterfaceC1740700vI1
            public final int getAppVersionCode() {
                return ToolUtils.getVersionCode(getApplicationContext(), "my.maya.android");
            }

            @Override // X.InterfaceC1740700vI1
            public final Application getApplication() {
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                return application;
            }

            @Override // X.InterfaceC1740700vI1
            public final Resources getResources() {
                Resources resources = ApplicationHolder.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                return resources;
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean isPerformancePoor() {
                AhaUtil.Companion.getClass();
                return C464000I1j.LIZIZ();
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean LJIIIIZZ() {
                boolean z = false;
                try {
                    if (!TextUtils.isEmpty(AbiUtil.getHostAbi())) {
                        z = !"arm64-v8a".equals(AbiUtil.getHostAbi());
                        return z;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ba.ut.AbiUtil", "is3", "java/lang/Exception", ProfileManager.VERSION);
                }
                return z;
            }

            @Override // X.InterfaceC1740700vI1
            public final void LJIILJJIL(boolean z) {
                TiktokSkinHelper.sIsNightModeHookOpen = z;
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C460350Hug.LIZ(context);
            }

            @Override // X.InterfaceC1740700vI1
            public final Observable<Boolean> LIZIZ(boolean z) {
                if (z) {
                    return AppBackgroundSwitchAB.LIZ();
                }
                return AppMonitor.INSTANCE.getAppEnterBackgroundOb();
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean LIZJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C19631711ke.LIZ(context);
            }

            @Override // X.InterfaceC1740700vI1
            public final void supportAssetManager(AssetManager assetManager) {
                Intrinsics.checkNotNullParameter(assetManager, "assetManager");
                PluginResourcesAdaptAdaptServiceImpl.LIZIZ().supportAssetManager(assetManager);
            }

            @Override // X.InterfaceC1740700vI1
            public final boolean LJIILIIL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return OldPluginService.createIPluginServicebyMonsterPlugin(false).isMiraResources(context.getResources());
            }

            @Override // X.InterfaceC1740700vI1
            public final void restartApp(Context curContext) {
                Intrinsics.checkNotNullParameter(curContext, "curContext");
                Activity[] activityArrLIZ = AhaUtil.Companion.activity().LIZ();
                Class<?> cls = null;
                if (activityArrLIZ != null) {
                    for (Activity activity : activityArrLIZ) {
                        if (activity != null && (activity instanceof IMainActivity)) {
                            cls = activity.getClass();
                            if (activity instanceof AppCompatActivity) {
                                ((C783820Ui9) ViewModelProviders.of((FragmentActivity) activity).get(C783820Ui9.class)).a.postValue(Boolean.TRUE);
                            }
                        }
                    }
                    if (cls != null) {
                        Activity activity2 = (Activity) curContext;
                        Intent intent = new Intent(activity2, cls);
                        intent.addFlags(268468224);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
                        activity2.finish();
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(10);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Rf();
        return new InterfaceC1728050uxc() { // from class: X.1CzK
            @Override // X.InterfaceC1728050uxc
            public final void LIZJ() {
                C2252541CzJ.LIZIZ.LJII();
            }

            @Override // X.InterfaceC1728050uxc
            public final boolean LIZIZ() {
                ITopTabAbility topTabAbility;
                if (EzHomePage.getTopTabAbility() == null || ((topTabAbility = EzHomePage.getTopTabAbility()) != null && topTabAbility.getBadgeStyle("homepage_follow") == 0)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1728050uxc
            public final void LIZ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                C2252541CzJ.LIZIZ.LJ(eventType);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().Kf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().LJII();
        return new InterfaceC1744050vNQ() { // from class: X.13xq
            @Override // X.InterfaceC1744050vNQ
            public final Aweme LLIIIZ(Aweme aweme) {
                return AwemeService.LJIJI().LLIIIZ(aweme);
            }

            @Override // X.InterfaceC1744050vNQ
            public final Aweme LLIIJI(String str) {
                return AwemeService.LJIJI().LLIIJI(str);
            }

            @Override // X.InterfaceC1744050vNQ
            public final Aweme getAwemeById(String str) {
                return AwemeService.LJIJI().getAwemeById(str);
            }

            @Override // X.InterfaceC1744050vNQ
            public final boolean LLIIJLIL(String str) {
                if (C21629519e6.LJJIJL(getAwemeById(str)) && ABLongArticle.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1744050vNQ
            public final JSONObject LLIIL(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(99, aweme);
                Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
                return jSONObjectLIZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().qf();
        return new C0MPE() { // from class: X.12p9
            @Override // X.C0MPE
            public final void LIZ() {
            }

            @Override // X.C0MPE
            public final void LIZIZ() {
            }

            @Override // X.C0MPE
            public final void LIZJ() {
            }

            @Override // X.C0MPE
            public final void LIZLLL() {
            }

            @Override // X.C0MPE
            public final void LJ() {
            }

            @Override // X.C0MPE
            public final void LJFF() {
            }

            @Override // X.C0MPE
            public final void LJII() {
            }

            @Override // X.C0MPE
            public final void LJIIIIZZ() {
            }

            @Override // X.C0MPE
            public final void LJIIIZ() {
            }

            @Override // X.C0MPE
            public final void LJIIJ() {
                C032U.LIZIZ = true;
            }

            @Override // X.C0MPE
            public final void LJIIL() {
            }

            @Override // X.C0MPE
            public final boolean LJI() {
                Lazy lazy = EachChapterShareEnable.LIZ;
                return EachChapterShareEnable.LIZIZ;
            }

            @Override // X.C0MPE
            public final void LJIIJJI(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(params);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_chapter_share_show", eventMapBuilderNewBuilder.builder(), "com.aweme.im.platform.host.business.comment.AwemeChapterAbilityImpl", "com.aweme.im.platform.host.business.comment.AwemeChapterAbilityImpl", "mobChapterMsgShowEvent", "(Ljava/util/Map;)V", "0");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().gf();
        return new InterfaceC1731900v3p() { // from class: X.1AYW
            @Override // X.InterfaceC1731900v3p
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIIL() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIILLIIL() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIJJ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIL() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJI() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJIFFI() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJII() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJIIZ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJIJ() {
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJFF() {
                ITransferService iTransferServiceLIZ = TransferService.LIZ();
                if (iTransferServiceLIZ != null) {
                    iTransferServiceLIZ.LJFF();
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final boolean LJJ() {
                if (RedPacketService.LIZJ() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1731900v3p
            public final boolean LJIIJJI(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                RedPacketChatViewModel redPacketChatViewModelLJIIIIZZ = RedPacketService.LIZJ().LJIIIIZZ(activity);
                if (redPacketChatViewModelLJIIIIZZ != null && redPacketChatViewModelLJIIIIZZ.isViewValid()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIJI(FragmentActivity context) {
                RedPacketChatViewModel redPacketChatViewModelLJIIIIZZ;
                NextLiveData<Boolean> nextLiveDataCl1;
                Intrinsics.checkNotNullParameter(context, "context");
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null && (redPacketChatViewModelLJIIIIZZ = iRedPacketServiceLIZJ.LJIIIIZZ(context)) != null && (nextLiveDataCl1 = redPacketChatViewModelLJIIIIZZ.cl1()) != null) {
                    nextLiveDataCl1.setValue(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final boolean LJJIIJ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                RedPacketChatViewModel redPacketChatViewModelLJIIIIZZ = RedPacketService.LIZJ().LJIIIIZZ(activity);
                if (redPacketChatViewModelLJIIIIZZ != null && redPacketChatViewModelLJIIIIZZ.isLoading()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIJJLI(FragmentActivity context) {
                RedPacketChatViewModel redPacketChatViewModelLJIIIIZZ;
                Intrinsics.checkNotNullParameter(context, "context");
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null && (redPacketChatViewModelLJIIIIZZ = iRedPacketServiceLIZJ.LJIIIIZZ(context)) != null) {
                    NextLiveData<Boolean> nextLiveDataCl1 = redPacketChatViewModelLJIIIIZZ.cl1();
                    Boolean bool = Boolean.TRUE;
                    nextLiveDataCl1.setValue(bool);
                    if (Intrinsics.areEqual(redPacketChatViewModelLJIIIIZZ.bl1().getValue(), bool)) {
                        redPacketChatViewModelLJIIIIZZ.bl1().setValue(Boolean.FALSE);
                    }
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJIIZILJ(Context context, String groupId) {
                long jLJ;
                String str;
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                if (context == null) {
                    return;
                }
                RedPacketSendParams redPacketSendParams = new RedPacketSendParams(groupId, groupId, true);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(redPacketSendParams.getConversationId());
                boolean zIsGroupChat = false;
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    redPacketSendParams.setGroupMemberCount(conversationLJII.getMemberCount());
                }
                redPacketSendParams.setFanGroupOwner(true);
                redPacketSendParams.setTeaSource("fans_card");
                String str2 = C1848800y6N.LIZ;
                String conversationId = redPacketSendParams.getConversationId();
                if (conversationLJII != null) {
                    zIsGroupChat = conversationLJII.isGroupChat();
                }
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (zIsGroupChat) {
                    jLJ = -1;
                } else {
                    jLJ = C1754620veT.LJ(conversationId);
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                if (zIsGroupChat) {
                    str = "group";
                } else {
                    str = "private";
                }
                c1849320y7D.LJJIFFI("chat_type", str);
                if (jLJ > 0) {
                    c1849320y7D.LJIJJLI(jLJ, "to_user_id");
                }
                if (zIsGroupChat) {
                    c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(conversationId)));
                }
                if (StringExtKt.isNotNullOrEmpty("milestone_card")) {
                    c1849320y7D.LJJIFFI("enter_method", "milestone_card");
                }
                C1866710yZG.LJFF("chat_redpacket_click", c1849320y7D.builder());
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null) {
                    iRedPacketServiceLIZJ.LJIIIZ((FragmentActivity) context, redPacketSendParams);
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final boolean LIZ(FragmentActivity activity, Message chatMessage, String orderNumber) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
                Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
                return RedPacketService.LIZJ().LIZ(activity, chatMessage, orderNumber);
            }

            @Override // X.InterfaceC1731900v3p
            public final void LIZLLL(FragmentActivity activity, Message chatMessage, String orderNo) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
                Intrinsics.checkNotNullParameter(orderNo, "orderNo");
                TransferService.LIZ().LIZLLL(activity, chatMessage, orderNo);
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJ(FragmentActivity activity, Message chatMessage, String orderNo) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
                Intrinsics.checkNotNullParameter(orderNo, "orderNo");
                TransferService.LIZ().LJ(activity, chatMessage, orderNo);
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJIII(RemoteImageView remoteImageView, String str, String imageName) {
                Intrinsics.checkNotNullParameter(imageName, "imageName");
                IRedPacketUtilService iRedPacketUtilServiceLIZ = RedPacketUtilService.LIZ();
                if (iRedPacketUtilServiceLIZ != null) {
                    iRedPacketUtilServiceLIZ.setGeckoRadiusImage(remoteImageView, str, imageName, 12.0f, null);
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJIIJZLJL(FragmentActivity context, LifecycleOwner owner, Observer<Boolean> observer) {
                RedPacketChatViewModel redPacketChatViewModelLJIIIIZZ;
                NextLiveData<Boolean> nextLiveDataBl1;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null && (redPacketChatViewModelLJIIIIZZ = iRedPacketServiceLIZJ.LJIIIIZZ(context)) != null && (nextLiveDataBl1 = redPacketChatViewModelLJIIIIZZ.bl1()) != null) {
                    nextLiveDataBl1.removeObserver(observer);
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final void LJJIIZI(FragmentActivity context, LifecycleOwner owner, Observer<Boolean> observer) {
                RedPacketChatViewModel redPacketChatViewModelLJIIIIZZ;
                NextLiveData<Boolean> nextLiveDataBl1;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null && (redPacketChatViewModelLJIIIIZZ = iRedPacketServiceLIZJ.LJIIIIZZ(context)) != null && (nextLiveDataBl1 = redPacketChatViewModelLJIIIIZZ.bl1()) != null) {
                    nextLiveDataBl1.observe(owner, observer);
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final void LIZJ(String conversationId, String orderNo, boolean z, boolean z2) {
                IRedPacketLoggerService iRedPacketLoggerServiceLIZ;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(orderNo, "orderNo");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRedPacketLoggerService.class, false);
                if (serviceFromMap != null) {
                    iRedPacketLoggerServiceLIZ = (IRedPacketLoggerService) serviceFromMap;
                } else {
                    iRedPacketLoggerServiceLIZ = RedPacketLogService.LIZ();
                }
                if (iRedPacketLoggerServiceLIZ != null) {
                    iRedPacketLoggerServiceLIZ.LIZJ(conversationId, orderNo, z, z2);
                }
            }

            @Override // X.InterfaceC1731900v3p
            public final Boolean LJI(FragmentActivity context, String conversationId, boolean z, String entrance) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(entrance, "entrance");
                ITransferService iTransferServiceLIZ = TransferService.LIZ();
                if (iTransferServiceLIZ != null) {
                    return Boolean.valueOf(iTransferServiceLIZ.LJI(context, conversationId, z, entrance));
                }
                return null;
            }

            @Override // X.InterfaceC1731900v3p
            public final boolean LJII(FragmentActivity activity, Message chatMessage, String orderNumber, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
                Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null) {
                    iRedPacketServiceLIZJ.LJII(activity, chatMessage, orderNumber, sessionInfo);
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1731900v3p
            public final boolean LIZIZ(FragmentActivity activity, String conversationId, String configId, boolean z, String str) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(configId, "configId");
                IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                if (iRedPacketServiceLIZJ != null) {
                    return iRedPacketServiceLIZJ.LIZIZ(activity, conversationId, configId, z, str);
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ig();
        return AwemeMainAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().zf();
        return new InterfaceC1861440yQl() { // from class: X.158Y
            @Override // X.InterfaceC1861440yQl
            public final void LJJI() {
            }

            @Override // X.InterfaceC1861440yQl
            public final String LJJIJIIJI(int i) {
                if (i == 0) {
                    return "fans";
                }
                if (i == 3) {
                    return UGCMonitor.EVENT_COMMENT;
                }
                if (i != 64) {
                    return null;
                }
                return "interaction";
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIJLIJ() {
            }

            @Override // X.InterfaceC1861440yQl
            public final List<Integer> LIZJ() {
                return C851220XKr.LIZIZ.LIZJ();
            }

            @Override // X.InterfaceC1861440yQl
            public final void LIZLLL() {
                C158Z.LIZIZ.LIZLLL();
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIILIIL() {
                C851220XKr.LIZIZ.LJIILIIL();
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJIILJJIL() {
                return C1867430yaQ.LIZ();
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIILL() {
                C205122158b.LIZ("[NotificationManager] mLiveInnerPushOpen is false");
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJJIIJ() {
                return SideBarNoticeExperiment.LIZ();
            }

            @Override // X.InterfaceC1861440yQl
            public final void LIZIZ() {
                InterfaceC205121158a sessionManager = NoticeManager.LJ().getSessionManager();
                if (sessionManager != null) {
                    sessionManager.LIZIZ();
                }
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJFF() {
                InterfaceC205121158a sessionManager = NoticeManager.LJ().getSessionManager();
                if (sessionManager != null) {
                    sessionManager.LJFF();
                }
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJII() {
                InterfaceC205121158a sessionManager = NoticeManager.LJ().getSessionManager();
                if (sessionManager != null) {
                    sessionManager.LJII();
                }
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJIJI() {
                return ((Boolean) SideBarNoticeExperiment.LIZJ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC1861440yQl
            public final Map<Integer, Integer> getImUnreadGroupAndCount() {
                return NoticeCountServiceImpl.LIZIZ().getImUnreadGroupAndCount();
            }

            @Override // X.InterfaceC1861440yQl
            public final int getInteractiveNoticeUnreadCount() {
                return NoticeManager.LIZJ().getInteractiveNoticeUnreadCount();
            }

            @Override // X.InterfaceC1861440yQl
            public final Map<Integer, Integer> getNoticeUnReadCountInUseArray() {
                return NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCountInUseArray();
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean isMsgTabDowngradeExpOpen() {
                return NoticeCountServiceImpl.LIZIZ().isMsgTabDowngradeExpOpen();
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIIZILJ(long j) {
                C20461414vB.LIZLLL(59, j);
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJIJJ(long j) {
                return C20461414vB.LIZJ(59, j);
            }

            @Override // X.InterfaceC1861440yQl
            public final AbstractC1859050yMu LIZ(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return C158Z.LIZIZ.LIZ(sessionId);
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJ(AbstractC1859050yMu session) {
                Intrinsics.checkNotNullParameter(session, "session");
                return NoticeServiceServiceImpl.LJJIJLIJ().LJ(session);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJI(int i) {
                InterfaceC205121158a sessionManager = NoticeManager.LJ().getSessionManager();
                if (sessionManager != null) {
                    sessionManager.LJI(i);
                }
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJIIIIZZ(SessionInteract interact) {
                Intrinsics.checkNotNullParameter(interact, "interact");
                return NoticeServiceServiceImpl.LJJIJLIJ().LJIIIIZZ(interact);
            }

            @Override // X.InterfaceC1861440yQl
            public final InterfaceC1857280yK3 LJIIIZ(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return C158Z.LIZIZ.LJIIIZ(sessionId);
            }

            @Override // X.InterfaceC1861440yQl
            public final List<InterfaceC1857280yK3> LJIIJ(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                return NoticeServiceServiceImpl.LJJIJLIJ().LJIIJ(keyword);
            }

            @Override // X.InterfaceC1861440yQl
            public final List<InterfaceC1857400yKF> LJIIJJI(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                return NoticeServiceServiceImpl.LJJIJLIJ().LJIIJJI(keyword);
            }

            @Override // X.InterfaceC1861440yQl
            public final int LJIIL(InterfaceC1857280yK3 noticeSessionInteract) {
                Intrinsics.checkNotNullParameter(noticeSessionInteract, "noticeSessionInteract");
                return NoticeServiceServiceImpl.LJJIJLIJ().LJIIL(noticeSessionInteract);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIJJLI(AbstractC1859050yMu session) {
                Intrinsics.checkNotNullParameter(session, "session");
                C158Z.LIZIZ.LJJIIJZLJL(session);
            }

            @Override // X.InterfaceC1861440yQl
            public final int LJJIFFI(int[] iArr) {
                return NoticeCountServiceImpl.LIZIZ().getUnreadSumByShowType(2, iArr);
            }

            @Override // X.InterfaceC1861440yQl
            public final int LJJII(String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                Lazy lazy = NoticeManager.LIZ;
                return NoticeManager.LIZJ().getNoticeUnReadCount(from);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIJ(AbstractC1859050yMu session) {
                Intrinsics.checkNotNullParameter(session, "session");
                NoticeServiceServiceImpl.LJJIJLIJ().LJJIIJZLJL(session);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIL(SessionInteract interact) {
                Intrinsics.checkNotNullParameter(interact, "interact");
                NoticeServiceServiceImpl.LJJIJLIJ().LJJII(interact);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIZ(AbstractC1861480yQp interact) {
                Intrinsics.checkNotNullParameter(interact, "interact");
                C158Z.LIZIZ.LJJII(interact);
            }

            @Override // X.InterfaceC1861440yQl
            public final int getNoticeCountByGroup(int i) {
                return NoticeCountServiceImpl.LIZIZ().getNoticeCountByGroup(i);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIILLIIL(C1861980yRd c1861980yRd) {
                if (c1861980yRd == null) {
                    return;
                }
                NoticeManager.LIZJ().unRegisterRedPointListener(4, new C158R(c1861980yRd));
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIJ(AbstractC1859580yNl abstractInteractiveNoticeSession) {
                Intrinsics.checkNotNullParameter(abstractInteractiveNoticeSession, "abstractInteractiveNoticeSession");
                Lazy lazy = NoticeManager.LIZ;
                PlatformAbility.LIZIZ.getSocialNotice().LJIJI(abstractInteractiveNoticeSession.LJJII(), abstractInteractiveNoticeSession.LJJJJZI());
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIIZI(C1861980yRd c1861980yRd) {
                if (c1861980yRd == null) {
                    return;
                }
                NoticeManager.LIZJ().registerRedPointListener(4, new C158R(c1861980yRd));
            }

            @Override // X.InterfaceC1861440yQl
            public final boolean LJJIJIIJIL(int i) {
                if (!C1867440yaR.LIZ()) {
                    return false;
                }
                return NoticeCountServiceImpl.LIZIZ().getDowngradeGroupList().contains(Integer.valueOf(i));
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJ(BasicSessionContentUI parentRipsUI) {
                Intrinsics.checkNotNullParameter(parentRipsUI, "parentRipsUI");
                NoticePushGuideUI noticePushGuideUI = new NoticePushGuideUI(parentRipsUI.getRipsContext());
                parentRipsUI.linkToParent(noticePushGuideUI);
                parentRipsUI.getRipsContext().bindInternal(noticePushGuideUI, R.id.sb__res_0x7f0a794c, NoticePushGuideUI.class, NoticePushGuideLogic.class, C15AT.class);
            }

            @Override // X.InterfaceC1861440yQl
            public final C1721260umf LJJIII(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(ripsContext, 2);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS872S0100000_41, 0);
                return new C1721260umf(new RipsNode(aLambdaS872S0100000_41, NoticePushGuideUI.class, NoticePushGuideLogic.class, C15AT.class, R.id.sb__res_0x7f0a794c), (List<? extends InterfaceC1721300umj>) null);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIIJZLJL(int i, int i2) {
                NoticeManager.LIZ("AwemeNoticeAbilityImpl_clearUnreadCount", i, i2);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIJIL(int i, int i2) {
                EventBusWrapper.post(new NotificationIndicator("AwemeNoticeAbilityImpl_notifyNotificationIndicatorEvent", i, i2));
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJIL(Fragment lifecycleOwner, Function1 executor) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(executor, "executor");
                NoticeCountServiceImpl.LIZIZ().observeIMDowngradeChange(lifecycleOwner, executor);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIIZ(Context context, final Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                NoticeManager.LJ().showFoldGuideDialog(context, new Callback() { // from class: X.0Bfa
                    @Override // com.ss.android.ugc.aweme.base.Callback
                    public final void run(Object obj) {
                        Function1<Boolean, Unit> function1 = callback;
                        Intrinsics.checkNotNull(obj);
                        function1.invoke(obj);
                    }
                });
            }

            @Override // X.InterfaceC1861440yQl
            public final void setNoticeUnReadCount(int i, int i2, boolean z) {
                NoticeManager.LJIIJ(i, i2, z);
            }

            @Override // X.InterfaceC1861440yQl
            public final void LJJIJL(String str, int i, int i2, int i3, int i4, String cid, Function1<? super Map<String, String>, Unit> fillParam, Function0<String> highLightHint) {
                String str2;
                Intrinsics.checkNotNullParameter(cid, "cid");
                Intrinsics.checkNotNullParameter(fillParam, "fillParam");
                Intrinsics.checkNotNullParameter(highLightHint, "highLightHint");
                if (str != null) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("account_type", str), TuplesKt.to("client_order", String.valueOf(i3)));
                    if (i4 != 0) {
                        if (i2 == 1 || (i2 != 2 && i2 == 3)) {
                            str2 = "yellow_dot";
                        } else {
                            str2 = "number_dot";
                        }
                        mapMutableMapOf.put("notice_type", str2);
                        if (Intrinsics.areEqual(str2, "yellow_dot") && i4 > 0) {
                            mapMutableMapOf.put("show_cnt", ProfileManager.VERSION);
                        } else {
                            if (i4 < 0) {
                                i4 = 0;
                            }
                            mapMutableMapOf.put("show_cnt", String.valueOf(i4));
                        }
                    }
                    fillParam.invoke(mapMutableMapOf);
                    mapMutableMapOf.put("homepage_message_filter_type", "message");
                    if (!TextUtils.isEmpty(highLightHint.invoke())) {
                        mapMutableMapOf.put("hint_text", highLightHint.invoke());
                    }
                    mapMutableMapOf.put("status_version", IMInternalProxy.get().getB2CService().LJII());
                    int demoteCountInfo = NoticeCountServiceImpl.LIZIZ().getDemoteCountInfo(i);
                    if (demoteCountInfo != -1) {
                        mapMutableMapOf.put("is_reduce", String.valueOf(demoteCountInfo));
                    }
                    C1866710yZG.LJFF("show_official_business_message", mapMutableMapOf);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().De();
        return AwemePushAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Df();
        return AwemeUserAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Pe();
        return BizSessionAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Ie();
        return new InterfaceC1862050yRk() { // from class: X.1ISA
            @Override // X.InterfaceC1862050yRk
            public final void LJ() {
                ILegouMessageServiceDefaultImpl.LJIJ().LJ();
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean supportDarkMode() {
                LJIILL();
                return true;
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LIZIZ() {
                ILegouMessageServiceDefaultImpl.LJIJ().LIZIZ();
                return false;
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LIZJ() {
                ILegouMessageServiceDefaultImpl.LJIJ().LIZJ();
                return false;
            }

            @Override // X.InterfaceC1862050yRk
            public final List<Object> LJFF() {
                return ILegouMessageServiceDefaultImpl.LJIJ().LJFF();
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LJIILL() {
                ILegouMessageServiceDefaultImpl.LJIJ().LJIILL();
                return false;
            }

            @Override // X.InterfaceC1862050yRk
            public final Object LIZLLL(InjectionAware injectionAware) {
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                ILegouMessageServiceDefaultImpl.LJIJ().LIZLLL(injectionAware);
                return null;
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LJII(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ILegouMessageServiceDefaultImpl.LJIJ().LJII(id);
                return true;
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LJIIIIZZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ILegouMessageServiceDefaultImpl.LJIJ().LJIIIIZZ(id);
                return true;
            }

            @Override // X.InterfaceC1862050yRk
            public final int LJIIJ(Function0<Integer> injectDefault) {
                Intrinsics.checkNotNullParameter(injectDefault, "injectDefault");
                return ILegouMessageServiceDefaultImpl.LJIJ().LJIIJ(injectDefault);
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LJIIJJI(long j) {
                ILegouMessageServiceDefaultImpl.LJIJ().LJIIJJI();
                return false;
            }

            @Override // X.InterfaceC1862050yRk
            public final String LJIILJJIL(int i) {
                ILegouMessageServiceDefaultImpl.LJIJ().LJIILIIL();
                return "";
            }

            @Override // X.InterfaceC1862050yRk
            public final Object LJIIZILJ(android.os.Message message) {
                ILegouMessageServiceDefaultImpl.LJIJ().LJIILLIIL();
                return null;
            }

            @Override // X.InterfaceC1862050yRk
            public final void LJIJI(Function0<Unit> invokeCall) {
                Intrinsics.checkNotNullParameter(invokeCall, "invokeCall");
                LegouBizServiceDefault.LJJIJLIJ().LJIL();
            }

            @Override // X.InterfaceC1862050yRk
            public final boolean LJI(BaseCellModel cellModel) {
                Intrinsics.checkNotNullParameter(cellModel, "cellModel");
                if (cellModel instanceof BaseCellModel) {
                    ILegouMessageServiceDefaultImpl.LJIJ().LJI(cellModel);
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1862050yRk
            public final void LJIIL(View view, View view2) {
                ILegouMessageServiceDefaultImpl.LJIJ().LJIIZILJ();
            }

            @Override // X.InterfaceC1862050yRk
            public final String LJIILLIIL(int i, String defaultContent) {
                Intrinsics.checkNotNullParameter(defaultContent, "defaultContent");
                ILegouMessageServiceDefaultImpl.LJIJ().LIZ(defaultContent);
                return "";
            }

            @Override // X.InterfaceC1862050yRk
            public final int LJIJ(int i, int i2) {
                ILegouMessageServiceDefaultImpl.LJIJ().getUnreadCount();
                return 0;
            }

            @Override // X.InterfaceC1862050yRk
            public final void LJIILIIL(Map map, AObjectS327S0100000_38 callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
                MapsKt__MapsKt.emptyMap();
                iLegouBizServiceLJJIJLIJ.LJIJJ("order_message_page_back_event");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().cg();
        return new InterfaceC1740560vHn() { // from class: X.19ey
            @Override // X.InterfaceC1740560vHn
            public final long LIZIZ() {
                return C997103oM.LIZ.LJIIIIZZ;
            }

            @Override // X.InterfaceC1740560vHn
            public final long LIZJ() {
                return C997103oM.LIZ.LJIILIIL;
            }

            @Override // X.InterfaceC1740560vHn
            public final long LIZLLL() {
                return C997103oM.LIZ.LJJIFFI;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Nf();
        return new InterfaceC576950MdG() { // from class: X.0wCG
            @Override // X.InterfaceC576950MdG
            public final Map<String, String> getDefaultMapForMoment() {
                BrandService.INSTANCE.getClass();
                return BrandService.LIZIZ;
            }

            @Override // X.InterfaceC576950MdG
            public final String getString(String str, Map<String, String> map) {
                return BrandService.INSTANCE.getString(str, map);
            }

            @Override // X.InterfaceC576950MdG
            public final String getString(int i, Map<String, String> map) {
                return BrandService.INSTANCE.getString(i, map);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().nf();
        return C1745850vQK.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().mf();
        return BusinessCommonAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().Gf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().vf();
        return new InterfaceC1420580mxh() { // from class: X.0mxg
            @Override // X.InterfaceC1420580mxh
            public final void LIZIZ(Context context, HashMap<String, String> dict, final Function1<? super AwemeCertResultStub, Unit> function1) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dict, "dict");
                CertServiceImpl.LJII().startBytedCertFlow(context, dict, new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.0mxX
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                    public final void onCertResult(int i, String str, BaseResult baseResult) {
                        AwemeCertResultStub awemeCertResultStub;
                        AwemeCertResult awemeCertResult = (AwemeCertResult) baseResult;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("code=");
                        sb.append(i);
                        sb.append(" message=");
                        sb.append(str);
                        sb.append(" certResult=");
                        sb.append(awemeCertResult);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        Function1<AwemeCertResultStub, Unit> function12 = function1;
                        if (function12 != null) {
                            if (awemeCertResult != null) {
                                awemeCertResultStub = new AwemeCertResultStub(awemeCertResult.getTicket(), awemeCertResult.getCertStatus(), awemeCertResult.getManualStatus(), awemeCertResult.getAgeRange(), awemeCertResult.getExtra());
                            } else {
                                awemeCertResultStub = null;
                            }
                            function12.invoke(awemeCertResultStub);
                        }
                    }
                });
            }

            @Override // X.InterfaceC1420580mxh
            public final void LIZ(final Context context, String identityName, String identityCode, HashMap<String, String> dict, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(identityName, "identityName");
                Intrinsics.checkNotNullParameter(identityCode, "identityCode");
                Intrinsics.checkNotNullParameter(dict, "dict");
                CertServiceImpl.LJII().LJ(context, identityName, identityCode, dict, z, new IAwemeCert.FaceLiveProxyCallback() { // from class: X.11A5
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
                    public final void onDetectFaceLiveFinish(boolean z2, int i, int i2, String str, String str2, JSONObject jSONObject) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isSuccess=");
                        sb.append(z2);
                        sb.append(" errorCode=");
                        sb.append(i);
                        sb.append(" serverCode=");
                        sb.append(i2);
                        sb.append(" errorMsg=");
                        sb.append(str);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        if (!z2) {
                            Context context2 = context;
                            if (str == null || str.length() <= 0) {
                                str = "验证失败";
                            }
                            DmtToast.makeNeutralToast(context2, str).show();
                        }
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Qf();
        return new InterfaceC1866120yYJ() { // from class: X.0tBS
            @Override // X.InterfaceC1866120yYJ
            public final void LIZ(Fragment fragment) {
                CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "clean_for_pad_message");
                cleanModeCommand.LJFF = false;
                cleanModeCommand.LIZIZ();
                cleanModeCommand.LIZJ();
                cleanModeCommand.LIZLLL();
                CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(fragment, "message_tab_event_pad_mode", cleanModeCommand);
            }

            @Override // X.InterfaceC1866120yYJ
            public final void LIZIZ(Fragment fragment) {
                CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "clean_for_pad_message");
                cleanModeCommand.LJFF = false;
                cleanModeCommand.LIZIZ();
                cleanModeCommand.LIZJ();
                cleanModeCommand.LIZLLL();
                CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(fragment, "message_tab_event_pad_mode", cleanModeCommand.LJ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().og();
        return new InterfaceC1865610yXU() { // from class: X.163X
            @Override // X.InterfaceC1865610yXU
            public final void LIZ(InterfaceC559030LpS builder, Aweme aweme) {
                String str;
                int iIntValue;
                Integer numIsBizAccount;
                Intrinsics.checkNotNullParameter(builder, "builder");
                User author = aweme.getAuthor();
                if (author != null) {
                    str = author.accountCertInfo;
                } else {
                    str = null;
                }
                UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str);
                if (userCertInfoFromJsonString != null && (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) != null) {
                    iIntValue = numIsBizAccount.intValue();
                } else {
                    iIntValue = 0;
                }
                builder.LJIL(iIntValue, "clue_is_biz_account");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().eg();
        return C1105180ekz.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().lf();
        return new C0MXS() { // from class: X.12Zm
            @Override // X.C0MXS
            public final void LIZ(SharePackage sharePackage, Map<String, String> vsLogParams) {
                Map map;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(vsLogParams, "vsLogParams");
                if (sharePackage.getExtras().getBoolean("enter_from_dou_plus", false)) {
                    Serializable serializable = sharePackage.getExtras().getSerializable("live_douplus_log_extra");
                    if ((serializable instanceof Map) && (map = (Map) serializable) != null) {
                        Object obj = map.get("value");
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        String str3 = "";
                        if (str == null) {
                            str = "";
                        }
                        Object obj2 = map.get("log_extra");
                        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                            str3 = str2;
                        }
                        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("vs_ad", "share", str, str3, null, null);
                        c19818112ZcLIZ.LIZJ(vsLogParams.get("enter_from_merge"), "enter_from_merge");
                        c19818112ZcLIZ.LIZJ(vsLogParams.get("enter_method"), "enter_from_method");
                        c19818112ZcLIZ.LIZJ(vsLogParams.get("room_id"), "room_id");
                        c19818112ZcLIZ.LIZJ(vsLogParams.get("author_id"), "author_id");
                        c19818112ZcLIZ.LIZJ(vsLogParams.get("vs_episode_id"), "vs_episode_id");
                        c19818112ZcLIZ.LIZJ(vsLogParams.get("vs_episode_stage"), "vs_episode_stage");
                        c19818112ZcLIZ.LIZJ(ProfileManager.VERSION, "is_ad_event");
                        c19818112ZcLIZ.LIZLLL("vs_video_native_action", "event_type");
                        c19818112ZcLIZ.LJIIIZ();
                    }
                }
            }

            @Override // X.C0MXS
            public void onAdEvent(Context context, String tag, String str, String str2, String str3, long j, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(tag, "tag");
                AdLogBasicService.LIZJ().onAdEvent(context, tag, str, str2, str3, j, jSONObject);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().Ye();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().mo729if();
        return new InterfaceC1711370uWi() { // from class: X.0y7t
            @Override // X.InterfaceC1711370uWi
            public final boolean isPersonalRecommendOn() {
                return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().LIZJ();
        return new InterfaceC1847800y4l() { // from class: X.116i
            @Override // X.InterfaceC1847800y4l
            public final boolean LIZ() {
                return C19343610fH.LIZIZ.LIZIZ().LIZ();
            }

            @Override // X.InterfaceC1847800y4l
            public final int LIZIZ() {
                return C19343610fH.LIZIZ.LIZIZ().LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ff();
        return new InterfaceC20412714nK() { // from class: X.0yOJ
            @Override // X.InterfaceC20412714nK
            public final int LIZ(CSBBox csbBox) {
                Intrinsics.checkNotNullParameter(csbBox, "csbBox");
                UnreadState countState = CSBBoxHelper.LIZJ(csbBox);
                Intrinsics.checkNotNullParameter(countState, "countState");
                if (countState.LIZJ() == UnreadState.UnreadStyle.Number) {
                    return countState.LIZLLL();
                }
                return 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ye();
        return new InterfaceC1858290yLg() { // from class: X.13It
            @Override // X.InterfaceC1858290yLg
            public final void LIZJ() {
                IMDonationProvider.LIZIZ = false;
                C442550HGw.LJ(new Runnable() { // from class: X.13Is
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DonationStatusStore.LIZ().storeBoolean("is_donation_expire", true);
                    }
                }, C442550HGw.LIZ(C442550HGw.LIZLLL));
            }

            @Override // X.InterfaceC1858290yLg
            public final void LIZLLL() {
                IMDonationProvider iMDonationProvider = IMDonationProvider.LIZ;
                C442550HGw.LJ(new Runnable() { // from class: X.13Ir
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DonationStatusStore.LIZ().storeBoolean("is_donation_expire", true);
                        DonationStatusStore.LIZ().storeLong("last_browse_time", System.currentTimeMillis());
                        IMDonationProvider.LIZIZ = true;
                    }
                }, C442550HGw.LIZ(C442550HGw.LIZLLL));
            }

            @Override // X.InterfaceC1858290yLg
            public final void LIZ() {
                if (((Boolean) XiaoyiIMDonationExperiment.LIZ.getValue()).booleanValue()) {
                    DonationCenterImpl donationCenterImpl = DonationCenterImpl.a;
                    DonationCenterImpl.LJFF(IMDonationProvider.LIZ);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().jg();
        return new C0KV8() { // from class: X.11da
            @Override // X.C0KV8
            public final boolean LIZJ() {
                return DownloadServiceManager.INSTANCE.isAutoRemoveListener();
            }

            @Override // X.C0KV8
            public final void cancel(int i) {
                DownloadServiceManager.INSTANCE.getDownloadService().cancel(i);
            }

            @Override // X.C0KV8
            public final void cancelAll(List<Integer> list) {
                DownloadServiceManager.INSTANCE.getDownloadService().cancelAll(list);
            }

            @Override // X.C0KV8
            public final void pause(int i) {
                DownloadServiceManager.INSTANCE.getDownloadService().pause(i);
            }

            @Override // X.C0KV8
            public final void restart(int i) {
                DownloadServiceManager.INSTANCE.getDownloadService().restart(i);
            }

            @Override // X.C0KV8
            public final void resume(int i) {
                DownloadServiceManager.INSTANCE.getDownloadService().resume(i);
            }

            @Override // X.C0KV8
            public final C19586211dJ LIZIZ(String str) {
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str, "bpea-fe_method_ImDownloadFileMethod");
                Intrinsics.checkNotNullExpressionValue(absDownloadTaskWith, "with(...)");
                return new C19586211dJ(absDownloadTaskWith);
            }

            @Override // X.C0KV8
            public final C19586211dJ getDownloadTask(int i) {
                AbsDownloadTask downloadTask = DownloadServiceManager.INSTANCE.getDownloadService().getDownloadTask(i);
                if (downloadTask != null) {
                    return new C19586211dJ(downloadTask);
                }
                return null;
            }

            @Override // X.C0KV8
            public final C19586211dJ with(String str) {
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
                Intrinsics.checkNotNullExpressionValue(absDownloadTaskWith, "with(...)");
                return new C19586211dJ(absDownloadTaskWith);
            }

            @Override // X.C0KV8
            public final int getDownloadId(String str, String str2) {
                return DownloadServiceManager.INSTANCE.getDownloadService().getDownloadId(str, str2);
            }

            @Override // X.C0KV8
            public final boolean LIZLLL(String url, String savePath) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                return downloadServiceManager.getDownloadService().isDownloading(downloadServiceManager.getDownloadService().getDownloadId(url, savePath));
            }

            @Override // X.C0KV8
            public final void LIZ(String url, String downloadPath) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(downloadPath, "downloadPath");
                DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                AbsDownloadTask downloadTask = downloadServiceManager.getDownloadService().getDownloadTask(downloadServiceManager.getDownloadService().getDownloadId(url, downloadPath));
                if (downloadTask != null) {
                    downloadTask.mainThreadListener(null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().He();
        return new InterfaceC1737640vD5() { // from class: X.0vD3
            @Override // X.InterfaceC1737640vD5
            public final boolean LIZ() {
                boolean z = C3259018c.LIZ;
                if (C3259018c.LIZ) {
                    boolean z2 = C1705320uMx.LIZ;
                    if (C1705320uMx.LIZ) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1737640vD5
            public final boolean LIZJ(Context context) {
                return C1708870uSg.LIZIZ(context);
            }

            @Override // X.InterfaceC1737640vD5
            public final void LJ(XEmojiComposeActivity context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                XEmojiGenerateHelper.LIZ(context, bundle);
            }

            @Override // X.InterfaceC1737640vD5
            public final void LIZIZ(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intent intent = new Intent(activity, (Class<?>) AIEmojiComposeActivity.class);
                intent.putExtras(bundle);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            }

            @Override // X.InterfaceC1737640vD5
            public final void LIZLLL(Context context, String str, boolean z, InterfaceC2167108Ug interfaceC2167108Ug) {
                Intrinsics.checkNotNullParameter(context, "context");
                Lazy lazy = XEmojiGenerateHelper.LIZ;
                XEmojiGenerateHelper.LIZIZ(context, str, z, (AIEmojiRouteParam) interfaceC2167108Ug);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Ef();
        return new InterfaceC1745430vPe() { // from class: X.1Flh
            @Override // X.InterfaceC1745430vPe
            public final boolean LIZ(Bitmap bitmap, int i, OutputStream stream) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(stream, "stream");
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IIMBizService iIMBizService = (IIMBizService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IIMBizService.class));
                if (iIMBizService != null) {
                    return iIMBizService.compressBitmap(bitmap, i, false, stream);
                }
                Hive.INSTANCE.loadService(IIMBizService.class).justPrepare("EncoderAbilityImpl.compressBitmap");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Mf();
        return new InterfaceC1722310uoM() { // from class: X.114u
            @Override // X.InterfaceC1722310uoM
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIIZILJ() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIJI() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIJJLI() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIL() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJJ() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJJIFFI() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJJII() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJJIIZ() {
            }

            @Override // X.InterfaceC1722310uoM
            public final void LIZLLL() {
                ((LinkedHashMap) C2032707r0.LIZ).clear();
            }

            @Override // X.InterfaceC1722310uoM
            public final int LJ() {
                return EnterpriseBtmChainConfigSetting.LIZ().LIZ();
            }

            @Override // X.InterfaceC1722310uoM
            public final int LJIJJ() {
                return ((C194846114v) EnterpriseBtmChainConfigSetting.LIZJ.getValue()).LIZ();
            }

            @Override // X.InterfaceC1722310uoM
            public final JSONObject LJJIII() {
                C10WG c10wg = new C10WG();
                c10wg.LIZ = 29;
                return c10wg.LIZ();
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LJJIIJZLJL() {
                return ((C194846114v) EnterpriseBtmChainConfigSetting.LIZJ.getValue()).LIZJ();
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LJJIIJ(AbstractC1722200uoB abstractC1722200uoB) {
                return abstractC1722200uoB instanceof EnterpriseMarketingToolsChannel;
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIIJ(OfflineInfo.Phone phone) {
                phone.setSmart(1);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LIZIZ(User user) {
                return EnterpriseServiceImpl.LJJJJLL().LIZIZ(user);
            }

            @Override // X.InterfaceC1722310uoM
            public final String LIZJ(User user) {
                return EnterpriseServiceImpl.LJJJJLL().LIZJ(user);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LJFF(String str) {
                return EnterpriseServiceImpl.LJJJJLL().LJFF(str);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LJIIIIZZ(User user) {
                return EnterpriseServiceImpl.LJJJJLL().LJIIIIZZ(user);
            }

            @Override // X.InterfaceC1722310uoM
            public final EnterpriseMarketingToolsChannel LJIILIIL(InputPanelParams inputPanelParams) {
                Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
                return new EnterpriseMarketingToolsChannel(inputPanelParams);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean isEnterpriseVerified(User user) {
                return EnterpriseServiceImpl.LJJJJLL().isEnterpriseVerified(user);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LIZ(User user, String str) {
                return EnterpriseServiceImpl.LJJJJLL().LIZ(user, str);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean LJI(Context context, String str) {
                return EnterpriseServiceImpl.LJJJJLL().LJI(context, str);
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIIL(String pageName, String enterSource) {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                Intrinsics.checkNotNullParameter(enterSource, "enterSource");
                AnonymousClass1153.LIZIZ(pageName, enterSource);
            }

            @Override // X.InterfaceC1722310uoM
            public final String LJIILL(String str, JSONObject jSONObject) {
                return EnterpriseServiceImpl.LJJJJLL().LJIJI(5, str, jSONObject);
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJJI(String pageName, String enterSource) {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                Intrinsics.checkNotNullParameter(enterSource, "enterSource");
                AnonymousClass1153.LIZJ(pageName, enterSource);
            }

            @Override // X.InterfaceC1722310uoM
            public final boolean startAdsAppActivity(Context context, String str) {
                return EnterpriseServiceImpl.LJJJJLL().startAdsAppActivity(context, str);
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIIJJI(Activity activity, List list, HashMap map) {
                EnterpriseServiceImpl.LJJJJLL().LJJJJI(activity, list, null, map);
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJII(Context context, String str, String str2, HashMap<String, String> map) {
                EnterpriseServiceImpl.LJJJJLL().LJII(context, str, str2, map);
            }

            @Override // X.InterfaceC1722310uoM
            public final void LJIILLIIL(Activity activity, List list, HashMap map, BtmItem btmItem) {
                Intrinsics.checkNotNullParameter(btmItem, "btmItem");
                if (!(btmItem instanceof BtmItem)) {
                    C559630LqQ.LJFF("btmItem should be BtmItem", false, false, false, 14);
                } else {
                    EnterpriseServiceImpl.LJJJJLL().LJJIIZ(activity, list, null, null, null, map, btmItem);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().eventBus();
        return new InterfaceC1860000yOR() { // from class: X.0yRw
            @Override // X.InterfaceC1860000yOR
            public final void LIZ() {
                EventAdapterManager eventAdapterManager = EventAdapterManager.LIZ;
                AtomicBoolean atomicBoolean = EventAdapterManager.LIZIZ;
                if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
                    EventBusWrapper.register(eventAdapterManager);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().jf();
        return new InterfaceC1750100vXB() { // from class: X.1D8l
            @Override // X.InterfaceC1750100vXB
            public final void LJFF() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJI() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJII() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1750100vXB
            public final boolean LIZ() {
                return C2255181D8n.LIZIZ.LIZ();
            }

            @Override // X.InterfaceC1750100vXB
            public final boolean LIZJ() {
                return MomentService.INSTANCE.LIZJ();
            }

            @Override // X.InterfaceC1750100vXB
            public final boolean LJIIJJI() {
                return IMExperienceOpt.LIZ(4);
            }

            @Override // X.InterfaceC1750100vXB
            public final boolean LJIIL() {
                Lazy lazy = UserActiveFollowStatusFixSettings.LIZ;
                return ((Boolean) UserActiveFollowStatusFixSettings.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC1750100vXB
            public final void LJ() {
                IMomentService iMomentServiceLJJJLIIL;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentService.class, false);
                if (serviceFromMap != null) {
                    iMomentServiceLJJJLIIL = (IMomentService) serviceFromMap;
                } else {
                    iMomentServiceLJJJLIIL = MomentServiceImp.LJJJLIIL();
                }
                iMomentServiceLJJJLIIL.LJJJJL(true);
            }

            @Override // X.InterfaceC1750100vXB
            public final void LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                C2255181D8n.LIZIZ.LIZIZ(uid);
            }

            @Override // X.InterfaceC1750100vXB
            public final boolean LIZLLL(List<? extends IIMContact> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                return C2255181D8n.LIZIZ.LIZLLL(TypeIntrinsics.asMutableList(list));
            }

            @Override // X.InterfaceC1750100vXB
            public final void enterSocialScene(String enterFrom, int i) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                FamiliarTabService.INSTANCE.getSocialSceneService().enterSocialScene(enterFrom, i);
            }

            @Override // X.InterfaceC1750100vXB
            public final void exitSocialScene(String enterFrom, int i) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                FamiliarTabService.INSTANCE.getSocialSceneService().exitSocialScene(enterFrom, i);
            }

            @Override // X.InterfaceC1750100vXB
            public final Integer LJIIIZ(Bitmap bitmap, Rect rect, boolean z) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                IFamiliarService iFamiliarServiceLJIJ = FamiliarServiceImpl.LJIJ();
                if (iFamiliarServiceLJIJ != null) {
                    return Integer.valueOf(iFamiliarServiceLJIJ.LJIILJJIL(bitmap, rect, z));
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().rg();
        return new InterfaceC1844120xyp() { // from class: X.1Cwb
            @Override // X.InterfaceC1844120xyp
            public final void LJII() {
            }

            @Override // X.InterfaceC1844120xyp
            public final boolean LIZ() {
                return IMGreetCardInsertExp.LIZJ.LJII();
            }

            @Override // X.InterfaceC1844120xyp
            public final boolean LIZJ() {
                return IMGreetCardInsertExp.LIZJ.LJI();
            }

            @Override // X.InterfaceC1844120xyp
            public final boolean LJ() {
                return IMGreetCardInsertExp.LIZJ.LJI();
            }

            @Override // X.InterfaceC1844120xyp
            public final boolean LJI() {
                return C2253641D2p.LIZIZ.LJI();
            }

            @Override // X.InterfaceC1844120xyp
            public final Integer LJIIJ() {
                return Integer.valueOf(PhotosService.LIZIZ.LJJLIL(null));
            }

            @Override // X.InterfaceC1844120xyp
            public final void LJIIIZ(View view) {
                PhotosService.LIZIZ.LJJIJL(view, null);
            }

            @Override // X.InterfaceC1844120xyp
            public final List<RelationLabelUser> LIZIZ(List<User> userList) {
                Intrinsics.checkNotNullParameter(userList, "userList");
                return C2253641D2p.LIZIZ.LIZIZ(userList);
            }

            @Override // X.InterfaceC1844120xyp
            public final void LIZLLL(boolean z) {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(z);
            }

            @Override // X.InterfaceC1844120xyp
            public final Map<String, String> LJFF(Aweme aweme) {
                return FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService().LJFF(aweme);
            }

            @Override // X.InterfaceC1844120xyp
            public final void LJIIIIZZ(Aweme aweme, String str) {
                C2253641D2p.LIZIZ.LJJZZIII(aweme, str, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ef();
        return new C157W() { // from class: X.158O
            @Override // X.C157W
            public final long LIZJ() {
                return FamiliarTabService.INSTANCE.dotService().LIZJ();
            }

            @Override // X.C157W
            public final String LIZLLL() {
                return FamiliarTabService.INSTANCE.dotService().LIZLLL();
            }

            @Override // X.C157W
            public final boolean LJII() {
                return FamiliarTabService.INSTANCE.dotService().LJII();
            }

            @Override // X.C157W
            public final String LJIIIIZZ() {
                return FamiliarTabService.INSTANCE.repetitionService().LJIIIIZZ();
            }

            @Override // X.C157W
            public final long LJIIIZ() {
                return FamiliarTabService.INSTANCE.dotService().LJIIIZ();
            }

            @Override // X.C157W
            public final long LJIIJ() {
                return FamiliarTabService.INSTANCE.dotService().LJIIJ();
            }

            @Override // X.C157W
            public final String LJIIL() {
                return FamiliarTabService.INSTANCE.repetitionService().LJIIL();
            }

            @Override // X.C157W
            public final String LJIILIIL() {
                return FamiliarTabService.INSTANCE.dotService().LJIILIIL();
            }

            @Override // X.C157W
            public final List LJIIZILJ() {
                return FamiliarTabService.INSTANCE.repetitionService().LJIILL(false, false);
            }

            @Override // X.C157W
            public final boolean LJIILL(Fragment fragment) {
                return fragment instanceof C1BXO;
            }

            @Override // X.C157W
            public final void setHistoryType(Integer num) {
                FamiliarTabService.INSTANCE.setHistoryType(num);
            }

            @Override // X.C157W
            public final void LJFF(String str) {
                FamiliarTabService.INSTANCE.dotService().LJFF(str);
            }

            @Override // X.C157W
            public final Long LJI(int i) {
                return FamiliarTabService.INSTANCE.dotService().LJI(i);
            }

            @Override // X.C157W
            public final void LJIIJJI(String str) {
                FamiliarTabService.INSTANCE.dotService().LJIIJJI(str);
            }

            @Override // X.C157W
            public final void LJIILLIIL(ConcurrentHashSet concurrentHashSet) {
                EventBusWrapper.postSticky(new C19514211Gf(concurrentHashSet));
            }

            @Override // X.C157W
            public final boolean LLIIL(Activity activity) {
                return FamiliarTabService.INSTANCE.baseService().LLIIL(activity);
            }

            @Override // X.C157W
            public final View LJIILJJIL(FragmentActivity lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                C788130Up6.LIZ.getClass();
                InterfaceC2253771D3c interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, lifecycleOwner);
                if (interfaceC2253771D3c != null) {
                    return interfaceC2253771D3c.d();
                }
                return null;
            }

            @Override // X.C157W
            public final void LIZ(int i, String logId) {
                Intrinsics.checkNotNullParameter(logId, "logId");
                FamiliarTabService.INSTANCE.dotService().LIZ(i, logId);
            }

            @Override // X.C157W
            public final int LIZIZ(int i, boolean z) {
                return FamiliarTabService.INSTANCE.dotService().LIZIZ(i, z);
            }

            @Override // X.C157W
            public final void LJ(int i, int i2, String logId) {
                Intrinsics.checkNotNullParameter(logId, "logId");
                FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJ(i, i2, logId);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().Je();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().re();
        return FlowBizAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().follow();
        return C116N.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Fe();
        return new InterfaceC205102157h() { // from class: X.158H
            @Override // X.InterfaceC205102157h
            public final void LJIILIIL() {
                FollowFlowerYellowDotDowngrade.LIZIZ();
            }

            @Override // X.InterfaceC205102157h
            public final void LJIILL() {
                FollowFlowerYellowDotDowngrade.LIZ();
            }

            @Override // X.InterfaceC205102157h
            public final void LJIL() {
                FollowFlowerYellowDotDowngrade.LIZLLL();
            }

            @Override // X.InterfaceC205102157h
            public final void LIZ() {
                C2397141Ilx.LIZIZ.LIZ();
            }

            @Override // X.InterfaceC205102157h
            public final boolean LIZIZ() {
                return FollowFlowerYellowDotDowngrade.LJ();
            }

            @Override // X.InterfaceC205102157h
            public final int LJIIJ() {
                return C2397141Ilx.LIZIZ.LJIIJ();
            }

            @Override // X.InterfaceC205102157h
            public final boolean LJIILJJIL() {
                FollowFlowerYellowDotDowngrade followFlowerYellowDotDowngrade = FollowFlowerYellowDotDowngrade.LIZ;
                return FollowFlowerYellowDotDowngrade.LJIIIZ;
            }

            @Override // X.InterfaceC205102157h
            public final boolean LJJ() {
                return FollowLongLinkOpt.LIZ();
            }

            @Override // X.InterfaceC205102157h
            public final int getFrequency() {
                return C158I.LIZ.LIZ();
            }

            @Override // X.InterfaceC205102157h
            public final long LIZJ() {
                return C2397141Ilx.LIZIZ.LJJIII().LIZJ();
            }

            @Override // X.InterfaceC205102157h
            public final boolean LIZLLL() {
                return C2397141Ilx.LIZIZ.LJJLIIJ().LIZLLL();
            }

            @Override // X.InterfaceC205102157h
            public final long LJ() {
                return C2397141Ilx.LIZIZ.LJJIII().LJ();
            }

            @Override // X.InterfaceC205102157h
            public final String LJFF() {
                return C2397141Ilx.LIZIZ.LJJIII().LJFF();
            }

            @Override // X.InterfaceC205102157h
            public final void LJIIIZ() {
                C2397141Ilx.LIZIZ.LJJIII().LJIIIZ();
            }

            @Override // X.InterfaceC205102157h
            public final int LJIIJJI() {
                return C2397141Ilx.LIZIZ.LJJIII().LJIJ().LIZ;
            }

            @Override // X.InterfaceC205102157h
            public final String LJIIL() {
                return C2397141Ilx.LIZIZ.LJJIII().LJIIL();
            }

            @Override // X.InterfaceC205102157h
            public final boolean LJIIZILJ() {
                C2397141Ilx.LIZIZ.LJJIL().LJFF(FollowNoticeType.DOT);
                return false;
            }

            @Override // X.InterfaceC205102157h
            public final boolean LJIJ() {
                C2397141Ilx.LIZIZ.LJJIL().LJFF(FollowNoticeType.LIVE);
                return false;
            }

            @Override // X.InterfaceC205102157h
            public final void LJIJJ() {
                C2397141Ilx.LIZIZ.LJJIII().LJIL(false);
            }

            @Override // X.InterfaceC205102157h
            public final boolean LJJI() {
                return C2397141Ilx.LIZIZ.LJJIII().LJIJ().LIZIZ;
            }

            @Override // X.InterfaceC205102157h
            public final int getBadgeStyle() {
                return C2397141Ilx.LIZIZ.LJJIII().LJIJ().LIZJ;
            }

            @Override // X.InterfaceC205102157h
            public final long getId() {
                return C2397141Ilx.LIZIZ.LJJJJLL().LIZ().getId();
            }

            @Override // X.InterfaceC205102157h
            public final void LJIILLIIL(int i) {
                FollowFlowerYellowDotDowngrade.LJII = i;
            }

            @Override // X.InterfaceC205102157h
            public final void LJIJI(int i) {
                FollowFlowerYellowDotDowngrade.LJI = i;
            }

            @Override // X.InterfaceC205102157h
            public final boolean LJIIIIZZ(int i) {
                return C2397141Ilx.LIZIZ.LJIIIIZZ(i);
            }

            @Override // X.InterfaceC205102157h
            public final void LJI(int i) {
                C2397141Ilx.LIZIZ.LJJIII().LJI(i);
            }

            @Override // X.InterfaceC205102157h
            public final void LJII(int i) {
                C2397141Ilx.LIZIZ.LJJIII().LJII(i);
            }

            @Override // X.InterfaceC205102157h
            public final void LJIJJLI(int i, Object obj, boolean z) {
                C2397141Ilx.LIZIZ.pullUnReadSocialCount((IBDNetworkTagContextProvider) obj, z, i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ue();
        return new C0MP8() { // from class: X.112L
            @Override // X.C0MP8
            public final Map<String, String> LIZ(Map<String, String> map) {
                return C1301950jsM.LIZ.LIZ(map);
            }

            @Override // X.C0MP8
            public final List<InterfaceC375520Eh9> LIZIZ(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                List<LocalBasicUser> listSearchUserList = LocalBasicUserServiceImpl.createILocalBasicUserServicebyMonsterPlugin(false).searchUserList(keyword, SceneType.FOLLOWER_LIST);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSearchUserList, 10));
                for (LocalBasicUser localBasicUser : listSearchUserList) {
                    LocalBasicUser.Companion.getClass();
                    IMUser iMUserLIZ = C115O.LIZ(localBasicUser);
                    int searchType = localBasicUser.getSearchType();
                    int i = 1;
                    if (searchType != 1) {
                        if (searchType != 2) {
                            if (searchType != 3) {
                                i = 0;
                            } else {
                                i = 5;
                            }
                        } else {
                            i = 3;
                        }
                    }
                    iMUserLIZ.setSearchType(i);
                    arrayList.add(iMUserLIZ);
                }
                return arrayList;
            }

            @Override // X.C0MP8
            public final void LIZLLL(String str, String str2, int i, int i2, C112N followCallback) {
                Intrinsics.checkNotNullParameter(followCallback, "followCallback");
                FollowService.createIFollowServicebyMonsterPlugin(false).sendRequest(str, str2, 1, i, i2, new C112M(followCallback));
            }

            @Override // X.C0MP8
            public final void LIZJ(String str, String str2, int i, int i2, int i3, boolean z, C0MOV followCallback) {
                Intrinsics.checkNotNullParameter(followCallback, "followCallback");
                FollowService.createIFollowServicebyMonsterPlugin(false).sendRequest(str, str2, 1, i, i2, i3, z, new C112M(followCallback));
            }

            @Override // X.C0MP8
            public final void LJ(String str, String str2, int i, int i2, int i3, boolean z, int i4, C112N followCallback) {
                Intrinsics.checkNotNullParameter(followCallback, "followCallback");
                FollowService.createIFollowServicebyMonsterPlugin(false).sendRequest(str, str2, 1, i, i2, i3, z, i4, new C112M(followCallback));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().format();
        return FormatAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().qe();
        return FriendsAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().rf();
        return new InterfaceC20440714rq() { // from class: X.1D5Y
            public static boolean LIZIZ = true;

            @Override // X.InterfaceC20440714rq
            public final long LIZ() {
                return WsServiceManager.INSTANCE.getWsMessageService().firstConnectTime();
            }

            @Override // X.InterfaceC20440714rq
            public final void closeMessageWS() {
                WsServiceManager.INSTANCE.getWsMessageService().closeMessageWS();
            }

            @Override // X.InterfaceC20440714rq
            public final String getLastConnectedUrl() {
                return WsServiceManager.INSTANCE.getWsChannelBridgeService().getLastConnectedUrl();
            }

            @Override // X.InterfaceC20440714rq
            public final boolean isConnected() {
                return WsServiceManager.INSTANCE.getWsMessageService().isConnected();
            }

            @Override // X.InterfaceC20440714rq
            public final void timerReportWsState() {
                WsServiceManager.INSTANCE.getWsReportService().timerReportWsState();
            }

            @Override // X.InterfaceC20440714rq
            public final void sendMsgAsync(C1DF5 c1df5) {
                WsServiceManager.INSTANCE.getWsChannelBridgeService().sendMsgAsync(c1df5);
            }

            @Override // X.InterfaceC20440714rq
            public final void LIZIZ(InterfaceC1827610xYC listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                WsServiceManager.INSTANCE.getWsChannelBridgeService().unregisterDataReceiveListener(new PsmIdentifier(33554629, 1), new C1827600xYB(listener));
            }

            @Override // X.InterfaceC20440714rq
            public final void LIZLLL(WsDependImpl listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                WsServiceManager.INSTANCE.getWsChannelBridgeService().registerConnectStateListener(new WsStateListener(listener) { // from class: X.11KL
                    public final C11KM a;

                    public final int hashCode() {
                        return Objects.hash(this.a);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("WsDataReceiveListenerProxyKt$unwrap$WsStateListenerInternal:%s", this.a);
                    }

                    {
                        Intrinsics.checkNotNullParameter(listener, "real");
                        this.a = listener;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C11KL)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C11KL) obj).a}, new Object[]{this.a});
                    }

                    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
                    public void onReceiveConnectEvent(WsConnectState state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        this.a.onReceiveConnectEvent(state.getConnectEvent(), state.getConnectJson());
                    }
                });
            }

            @Override // X.InterfaceC20440714rq
            public final void LJFF(Context context) {
                final Context applicationContext;
                if (context != null && (applicationContext = context.getApplicationContext()) != null && LIZIZ && !WsServiceManager.INSTANCE.getWsMessageService().isConnected()) {
                    LIZIZ = false;
                    final LegoTask webSocketTask = WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false).getWebSocketTask();
                    ImThreadManager.LJFF().execute(new Runnable() { // from class: X.0iEr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            webSocketTask.run(applicationContext);
                        }
                    });
                }
            }

            @Override // X.InterfaceC20440714rq
            public final void connectWsOnMessageSend(boolean z, String method) {
                Intrinsics.checkNotNullParameter(method, "method");
                WsServiceManager.INSTANCE.getWsExperimentService().connectWsOnMessageSend(z, method);
            }

            @Override // X.InterfaceC20440714rq
            public final void LIZJ(MessageType messageType, InterfaceC20440814rr listener) {
                Intrinsics.checkNotNullParameter(messageType, "messageType");
                Intrinsics.checkNotNullParameter(listener, "listener");
                WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false).registerMessageListener(messageType, new C158D(listener) { // from class: X.158C
                    public final InterfaceC20440814rr LIZ;

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("WsDataReceiveListenerProxyKt$unwrap$WSMessageListenerInternal:%s", this.LIZ);
                    }

                    @Override // X.C158D
                    public final void LIZ(C157C c157c) {
                        ((RedPointManager) this.LIZ).LJIL(c157c);
                    }

                    {
                        Intrinsics.checkNotNullParameter(listener, "real");
                        this.LIZ = listener;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C158C)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C158C) obj).LIZ}, new Object[]{this.LIZ});
                    }
                });
            }

            @Override // X.InterfaceC20440714rq
            public final void LJ(int i, InterfaceC1827610xYC listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(i, 1), new C1827600xYB(listener));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Zf();
        return new InterfaceC1861760yRH() { // from class: X.0yTs
            @Override // X.InterfaceC1861760yRH
            public final void LIZ() {
                GlobalPlaneTopWindowManager.a.LJFF();
            }

            @Override // X.InterfaceC1861760yRH
            public final void preload() {
                GlobalPlaneTopWindowManager.a.LJ();
            }

            @Override // X.InterfaceC1861760yRH
            public final void LIZIZ() {
                C158Z.LIZIZ.LIZIZ();
                ((Number) SideBarNoticeExperiment.LIZLLL.getValue()).intValue();
                ((Boolean) SideBarNoticeExperiment.LIZJ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC1861760yRH
            public final boolean LIZLLL() {
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && topActivity != null) {
                    C579310Mh4.LIZJ().getClass();
                    return C1736950vBy.LJI(topActivity, true, true);
                }
                return false;
            }

            @Override // X.InterfaceC1861760yRH
            public final boolean LJFF() {
                FragmentActivity fragmentActivity;
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                    C579310Mh4.LIZJ().getClass();
                    return C1736950vBy.LJIIIIZZ(fragmentActivity);
                }
                return false;
            }

            @Override // X.InterfaceC1861760yRH
            public final String LJI() {
                C20639715iq.LIZJ.getClass();
                Activity[] activityStack = ActivityStack.getActivityStack();
                for (int length = activityStack.length - 1; -1 < length; length--) {
                    Activity activity = activityStack[length];
                    if (activity instanceof MessagePageActivity) {
                        EnterMessageListActivityParams enterMessageListActivityParams = ((MessagePageActivity) activity).e;
                        if (enterMessageListActivityParams == null) {
                            return null;
                        }
                        return enterMessageListActivityParams.getEnterMethodForMob();
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1861760yRH
            public final boolean LJ(Activity activity) {
                return activity instanceof MessagePageActivity;
            }

            @Override // X.InterfaceC1861760yRH
            public final EnterMessageListActivityParams LIZJ(FragmentActivity fragmentActivity) {
                if (fragmentActivity instanceof MessagePageActivity) {
                    return ((MessagePageActivity) fragmentActivity).e;
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Me();
        return new InterfaceC1842370xw0() { // from class: X.1GPV
            @Override // X.InterfaceC1842370xw0
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJ() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJFF() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJII() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC1842370xw0
            public final long getServerTime() {
                return C1114080ezL.LIZ();
            }

            @Override // X.InterfaceC1842370xw0
            public final boolean showDyliteSocialGold(Bundle bundle) {
                return C1GPY.LIZIZ.showDyliteSocialGold(bundle);
            }

            @Override // X.InterfaceC1842370xw0
            public final View LIZJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C1GPY.LIZIZ.getRemindView(context, 1);
            }

            @Override // X.InterfaceC1842370xw0
            public final RemoteLongLinkMessage LJI(String str) {
                RemoteLongLinkMessage remoteLongLinkMessage = (RemoteLongLinkMessage) GsonProtectorUtils.fromJson(new Gson(), str, RemoteLongLinkMessage.class);
                if (remoteLongLinkMessage != null && !TextUtils.isEmpty(remoteLongLinkMessage.getExtraStr())) {
                    remoteLongLinkMessage.setMExtra((LongLinkMsgExtra) GsonProtectorUtils.fromJson(new Gson(), remoteLongLinkMessage.getExtraStr(), LongLinkMsgExtra.class));
                }
                return remoteLongLinkMessage;
            }

            @Override // X.InterfaceC1842370xw0
            public final void LJIIL(int i, String content) {
                InterfaceC1126030fIc toastService;
                C1126060fIf c1126060fIfLIZ;
                Intrinsics.checkNotNullParameter(content, "content");
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null && (toastService = iGoldBoosterServiceLIZ.getToastService()) != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                    c1126060fIfLIZ.LIZJ(i, content);
                }
            }

            @Override // X.InterfaceC1842370xw0
            public final void LIZIZ(int i, long j, String path, String errTips) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(errTips, "errTips");
                C21032085r.LIZ(i, j, path, errTips);
            }

            @Override // X.InterfaceC1842370xw0
            public final View LIZ(Context context, String[] strArr, Integer num, Function1<? super Integer, Unit> callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
                if (strArr == null) {
                    strArr = new String[]{"wechat", "qq", "weibo", "copy"};
                }
                return interfaceC1844340xzBLJFF.LIZ(context, strArr, num, callback);
            }

            @Override // X.InterfaceC1842370xw0
            public final Observable LJIILIIL(String str, String str2, String str3, Integer num, String str4, String str5) {
                Observable observableLJJIIJ = C1855070yGU.LIZIZ.LJFF().LJJIIJ(str, true, str2, str3, num, str4, str5, 1);
                if (observableLJJIIJ != null) {
                    return observableLJJIIJ.map(new AFunctionS482S0100000_51((Function1) AFLambdaS394S0000000_36.get$arr$(1), 0));
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Re();
        return C1856810yJI.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Uf();
        return C1743980vNJ.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Oe();
        return new InterfaceC560390Lre() { // from class: X.19PL
            /* JADX WARN: Type inference failed for: r0v3, types: [X.19PM] */
            @Override // X.InterfaceC560390Lre
            public final C19PM LIZ(ViewGroup container) {
                Intrinsics.checkNotNullParameter(container, "container");
                IHotSpotFeedService.Companion.getClass();
                final C19PN c19pnCreateHotSpotTopWidget = C1331610keC.LIZIZ.createHotSpotTopWidget(container);
                return new InterfaceC1732730v5A() { // from class: X.19PM
                    @Override // X.InterfaceC1732730v5A
                    public final void bind(String str) {
                        c19pnCreateHotSpotTopWidget.LLZIL(0, str);
                    }
                };
            }

            @Override // X.InterfaceC560390Lre
            public final void launchTrendingBoard(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                IHotSpotFeedService.Companion.getClass();
                C1331610keC.LIZIZ.launchTrendingBoard(context, intent);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().kg();
        return C2200241Ax9.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().qg();
        return new InterfaceC1860550yPK() { // from class: X.154E
            @Override // X.InterfaceC1860550yPK
            public final void init() {
                JSONObject jSONObject = HLGImRainBubbleFor2023SpringFestival.LIZ;
                IMLog2.LJIIJ(IMModuleTag.INIT, "ImHuoLongGuo start init ", null);
                ILuckyDogCommonSettingsService settingsService = LuckyDogSDK.getSettingsService();
                if (settingsService != null) {
                    settingsService.registerUpdateSettingFinishHandler(ILuckyDogCommonSettingsService.Channel.DYNAMIC, (IUpdateSettingFinishListener) HLGImRainBubbleFor2023SpringFestival.LIZLLL.getValue());
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HLGImRainBubbleFor2023SpringFestival_init");
                transmitHandler.postDelayed(new Runnable() { // from class: X.02Vc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        HLGImRainBubbleFor2023SpringFestival.LIZ(0, "init");
                    }
                }, 2000L);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().xe();
        return new C1IS9() { // from class: X.1IS5
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().hg();
        return new C1IS8() { // from class: X.1IS6
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().cf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().te();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().of();
        return new InterfaceC1740150vH8() { // from class: X.1AUN
            @Override // X.InterfaceC1740150vH8
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1740150vH8
            public final boolean LJFF() {
                return C1AVY.b.LJIILL(C1740940vIP.LIZIZ()).LJ();
            }

            @Override // X.InterfaceC1740150vH8
            public final void LJ(Context context, String enterFrom, String enterScene) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterScene, "enterScene");
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", enterFrom);
                bundle.putString("enter_method", "click_avatar_emoji_costume");
                bundle.putString("enter_scene", enterScene);
                C1AUM c1aum = C1AUM.LIZIZ;
                User userLIZJ = C10W6.LIZJ();
                Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
                c1aum.LJI(context, userLIZJ, bundle);
            }

            @Override // X.InterfaceC1740150vH8
            public final void LIZIZ(Context context, ArrayList topRecommend, TopRecommendUserModel topRecommendUserModel, String enterFrom) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(topRecommend, "topRecommend");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topRecommend, 10));
                Iterator it = topRecommend.iterator();
                while (it.hasNext()) {
                    InterfaceC1850940y9p interfaceC1850940y9p = (InterfaceC1850940y9p) it.next();
                    Intrinsics.checkNotNull(interfaceC1850940y9p, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel");
                    arrayList.add(interfaceC1850940y9p);
                }
                C1AUM.LIZIZ.LIZIZ(context, new ArrayList<>(arrayList), topRecommendUserModel, enterFrom);
            }

            @Override // X.InterfaceC1740150vH8
            public final void LIZJ(Context context, Bundle bundle, String uid, String secUid, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                MentionFeedServiceImpl.LIZ().LIZJ(context, bundle, uid, secUid, i);
            }

            @Override // X.InterfaceC1740150vH8
            public final void LIZ(Context context, String enterFrom, String enterMethod, String str, User currentUser, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(currentUser, "currentUser");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                C1AUM.LIZIZ.LIZ(context, enterFrom, enterMethod, str, currentUser, z);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().gg();
        return new InterfaceC1840290xse() { // from class: X.15nz
            @Override // X.InterfaceC1840290xse
            public final boolean LIZ(String str, boolean z) {
                ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIILJJIL(JXPraiseTriggerScene.SHARE);
                return false;
            }

            @Override // X.InterfaceC1840290xse
            public final void LIZIZ(String enterFrom, String groupId, String authorId) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(authorId, "authorId");
                ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJII(JXPraiseTriggerScene.SHARE, enterFrom, groupId, authorId);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().yf();
        return new InterfaceC1848870y6U() { // from class: X.19cm
            @Override // X.InterfaceC1848870y6U
            public final void LIZ(JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                C19258610Fx routeParams = C1AI0.LIZIZ.getRouteParams();
                C280180Arl.LIZJ("previous_enter_from", routeParams.b, jsonObject);
                C280180Arl.LIZJ("previous_enter_method", routeParams.c, jsonObject);
                C280180Arl.LIZJ("from_group_id", routeParams.d, jsonObject);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Sf();
        return new InterfaceC1864200yVD() { // from class: X.14Ku
            @Override // X.InterfaceC1864200yVD
            public final int LIZ() {
                return C0IE6.LIZIZ;
            }

            @Override // X.InterfaceC1864200yVD
            public final void LIZIZ() throws IllegalAccessException, InstantiationException {
                Lego lego = Lego.INSTANCE;
                lego.addProvider(X2CSessionListFragmentInflate.class, new X2CSessionListFragmentInflate());
                lego.addProvider(X2CSessionListFragmentHeadViewInflate.class, new X2CSessionListFragmentHeadViewInflate());
                lego.addProvider(X2CSessionListViewHolderInflate.class, new X2CSessionListViewHolderInflate());
                Lego.Transaction transaction = lego.transaction();
                transaction.addInflate(X2CSessionListFragmentInflate.class);
                transaction.addInflate(X2CSessionListFragmentHeadViewInflate.class);
                transaction.addInflate(X2CSessionListViewHolderInflate.class);
                transaction.commit();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().Ze();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Hf();
        return new InterfaceC1738470vEQ() { // from class: X.0tgH
            @Override // X.InterfaceC1738470vEQ
            public final boolean LIZ() {
                IListenAwemeService iListenAwemeServiceLJIILIIL = ListenAwemeServiceImpl.LJIILIIL();
                if (iListenAwemeServiceLJIILIIL != null) {
                    return iListenAwemeServiceLJIILIIL.LIZ();
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Be();
        return C205163159q.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Le();
        return new InterfaceC1325790kUo() { // from class: X.1I86
            @Override // X.InterfaceC1325790kUo
            public final boolean hasLivePermission() {
                return LiveOuterService.LLLLLLIL().LJJI().LIZIZ();
            }

            @Override // X.InterfaceC1325790kUo
            public final void LIZIZ(final C1I88 callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                LiveOuterService.LLLLLLIL().LJJI().LIZJ(new InterfaceC2322331Foa() { // from class: X.1I87
                    @Override // X.InterfaceC2322331Foa
                    public final void onFailed(Throwable th) {
                        callback.onFailed();
                    }

                    @Override // X.InterfaceC2322331Foa
                    public final void onSuccess(boolean z) {
                        callback.onSuccess();
                    }
                });
            }

            @Override // X.InterfaceC1325790kUo
            public final boolean LLIIII(Context context, String str) {
                return LiveOuterService.LLLLLLIL().getLive().handleSchema(context, Uri.parse(str));
            }

            @Override // X.InterfaceC1325790kUo
            public final void LIZ(Context context, User user) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(user, "user");
                Bundle bundle = new Bundle();
                bundle.putString("live.intent.extra.ENTER_TYPE", "click");
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                C923160a1P c923160a1P = new C923160a1P(context, user);
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = "urge_update_page";
                abstractC922680a0d.LJFF = "click_head";
                abstractC922680a0d.LJII = bundle;
                c937470aOU.LIZJ(c923160a1P);
            }

            @Override // X.InterfaceC1325790kUo
            public final void LIZJ(Context context, String str, String str2, String str3, String str4, final Function0 action1Listener, final Function0 action2Listener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(action1Listener, "action1Listener");
                Intrinsics.checkNotNullParameter(action2Listener, "action2Listener");
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = str;
                c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.1I3d
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        action1Listener.invoke();
                    }
                };
                C1263404qD c1263404qD2 = new C1263404qD();
                c1263404qD2.LIZIZ = str2;
                c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.1I3e
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        action2Listener.invoke();
                    }
                };
                ArrayList arrayList = new ArrayList();
                arrayList.add(c1263404qD);
                arrayList.add(c1263404qD2);
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZIZ = str3;
                c1872707Fa.LIZJ = str4;
                c1872707Fa.LJFF = arrayList;
                c1872707Fa.LIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Yf();
        return new InterfaceC21443918pG() { // from class: X.1BgB
            @Override // X.InterfaceC21443918pG
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21443918pG
            public final void LIZJ() {
            }

            @Override // X.InterfaceC21443918pG
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC21443918pG
            public final void LJ() {
            }

            @Override // X.InterfaceC21443918pG
            public final boolean enableBoe() {
                return LocalTest.get().enableBoe();
            }

            @Override // X.InterfaceC21443918pG
            public final boolean enablePpe() {
                return LocalTest.get().enablePpe();
            }

            @Override // X.InterfaceC21443918pG
            public final String getPpeLane() {
                return LocalTest.get().getPpeLane();
            }

            @Override // X.InterfaceC21443918pG
            public final boolean LJFF(FragmentActivity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return LocalTest.get().isOscarRun(context);
            }

            @Override // X.InterfaceC21443918pG
            public final void LIZ(Context context, String msg) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).sendLarkMsg(context, "acb策略树解析", msg);
            }

            @Override // X.InterfaceC21443918pG
            public final void showMainThreadDBDebug(Context context, Throwable throwable, String title) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(title, "title");
                LocalTest.get().getIMDBDebugService().showMainThreadDB(context, throwable, title);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().pg();
        return new InterfaceC557320Lmh() { // from class: X.0vMr
            @Override // X.InterfaceC557320Lmh
            public final void LIZ(Context context, BaseContent locationContent, String str) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(locationContent, "locationContent");
                ShareLocationContent location = (ShareLocationContent) locationContent;
                Intrinsics.checkNotNullParameter(location, "location");
                Intent intent = new Intent(context, (Class<?>) LocationDetailActivity.class);
                intent.putExtra("latitude", location.getLatitude());
                intent.putExtra("longitude", location.getLongitude());
                intent.putExtra("poi_id", location.getAwemePoiId());
                intent.putExtra("poi_name", location.getPoiName());
                intent.putExtra("poi_address", location.getPoiAddress());
                intent.putExtra("enter_method", str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }

            @Override // X.InterfaceC557320Lmh
            public final void LIZIZ(Context context, String conversationId, String avatarUrl, HashMap<String, String> map) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
                Intent intent = new Intent(context, (Class<?>) LocationSendActivity.class);
                intent.putExtra("conversation_id", conversationId);
                intent.putExtra("avatar_url", avatarUrl);
                intent.putExtra("send_msg_log_params", map);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().logger();
        return new InterfaceC1750510vXq() { // from class: X.12bD
            @Override // X.InterfaceC1750510vXq
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1750510vXq
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1750510vXq
            public final void LIZ(final Throwable th) {
                if (ImLogInstanceSetting.LIZ()) {
                    ((ExecutorService) IMLogInstance.LIZ.getValue()).execute(new Runnable() { // from class: X.12bE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String stackTraceString = StackTraceUtils.getStackTraceString(th);
                            Lazy lazy = IMLogInstance.LIZ;
                            Intrinsics.checkNotNull(stackTraceString);
                            IMLogInstance.LIZ(6, null, stackTraceString);
                        }
                    });
                } else {
                    CrashlyticsWrapper.logException(th);
                }
            }

            @Override // X.InterfaceC1750510vXq
            public final void log(final String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (ImLogInstanceSetting.LIZ()) {
                    Lazy lazy = IMLogInstance.LIZ;
                    ((ExecutorService) IMLogInstance.LIZ.getValue()).execute(new Runnable() { // from class: X.12bC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lazy lazy2 = IMLogInstance.LIZ;
                            IMLogInstance.LIZ(3, null, msg);
                        }
                    });
                } else {
                    CrashlyticsWrapper.log(msg);
                }
            }

            @Override // X.InterfaceC1750510vXq
            public final void log(final int i, final String tag, final String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (ImLogInstanceSetting.LIZ()) {
                    Lazy lazy = IMLogInstance.LIZ;
                    ((ExecutorService) IMLogInstance.LIZ.getValue()).execute(new Runnable() { // from class: X.12bB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lazy lazy2 = IMLogInstance.LIZ;
                            IMLogInstance.LIZ(i, tag, msg);
                        }
                    });
                } else {
                    CrashlyticsWrapper.log(i, tag, msg);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().map();
        return MapAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Se();
        return new InterfaceC1389020m8n() { // from class: X.0m8m
            @Override // X.InterfaceC1389020m8n
            public final FlashbackIconType LIZ() {
                FlashbackIconType flashbackIconType = FlashbackIconType.LIZJ;
                flashbackIconType.getClass();
                ALog.i("MemoLog", "FlashbackIconType <getIcon> new icon type");
                return flashbackIconType;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Pf();
        return new InterfaceC1721890ung() { // from class: X.16bB
            @Override // X.InterfaceC1721890ung
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1721890ung
            public final void preloadMiniApp(String str) {
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                if (str == null) {
                    str = "";
                }
                service.preloadMiniApp(str);
            }

            @Override // X.InterfaceC1721890ung
            public final boolean LJFF(String str) {
                if (!((Boolean) ActionBarMiniAppUnionSettings.LIZ.getValue()).booleanValue() || str == null || str.length() == 0) {
                    return false;
                }
                String path = Uri.parse(str).getPath();
                if (!Intrinsics.areEqual(path, "microapp") && !Intrinsics.areEqual(path, "openplatform")) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1721890ung
            public final boolean LIZLLL(Context context, String str) {
                Intrinsics.checkNotNullParameter(context, "context");
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                if (str == null) {
                    str = "";
                }
                return service.openMiniApp(context, str, (ExtraParams) null);
            }

            @Override // X.InterfaceC1721890ung
            public final ActionBarMiniSchemaCommonChannel LJ(InterfaceC1721960unn inputPanelParams, InterfaceC1721950unm actionbarNetDataConfig) {
                Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
                Intrinsics.checkNotNullParameter(actionbarNetDataConfig, "actionbarNetDataConfig");
                ActionBarMiniSchemaCommonChannel actionBarMiniSchemaCommonChannel = new ActionBarMiniSchemaCommonChannel((InputPanelParams) inputPanelParams);
                actionBarMiniSchemaCommonChannel.LJIIJ = ((C1721850unc) actionbarNetDataConfig).LJIJJLI;
                return actionBarMiniSchemaCommonChannel;
            }

            @Override // X.InterfaceC1721890ung
            public final boolean openMiniApp(Context context, String str) {
                Intrinsics.checkNotNullParameter(context, "context");
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                if (str == null) {
                    str = "";
                }
                return service.openMiniApp(context, str, new ExtraParams());
            }

            @Override // X.InterfaceC1721890ung
            public final void LJI(AbstractC1722200uoB abstractC1722200uoB, InterfaceC559030LpS interfaceC559030LpS) {
                ActionBarMiniSchemaCommonChannel actionBarMiniSchemaCommonChannel;
                String queryParameter;
                if ((abstractC1722200uoB instanceof ActionBarMiniSchemaCommonChannel) && (actionBarMiniSchemaCommonChannel = (ActionBarMiniSchemaCommonChannel) abstractC1722200uoB) != null) {
                    EventMapBuilder eventMapBuilder = (EventMapBuilder) interfaceC559030LpS.LJIJ();
                    String strLJIILL = actionBarMiniSchemaCommonChannel.LJIILL();
                    if (strLJIILL != null && strLJIILL.length() > 0 && (queryParameter = Uri.parse(strLJIILL).getQueryParameter("microapp_params")) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(queryParameter);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                                if (eventMapBuilder != null) {
                                    eventMapBuilder.appendParam(next, string);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.pa.cha1.act57", "apmicoml", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1721890ung
            public final void LIZ(Context context, String str, JSONObject res) {
                String schema;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(res, "res");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
                builder.startPageAndQuery("pages/index/index", res);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    schema = schemaInfoBuild.toSchema();
                } else {
                    schema = null;
                }
                openMiniApp(context, schema);
            }

            @Override // X.InterfaceC1721890ung
            public final void LIZJ(Context context, String schema, SessionInfo sessionInfo) {
                String schema2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                SchemaInfo.Builder builder = new SchemaInfo.Builder(Uri.parse(schema));
                String queryParameter = Uri.parse(schema).getQueryParameter("conversation_id");
                if (queryParameter != null && queryParameter.length() > 0) {
                    builder.bdpLogField("conversation_id", sessionInfo.getConversationId());
                }
                String enterFromForMob = sessionInfo.getEnterFromForMob();
                if (enterFromForMob == null) {
                    enterFromForMob = "";
                }
                builder.bdpLogField("im_chat_enter_from", enterFromForMob);
                builder.bdpLogField("previous_page", sessionInfo.getPreviousPage());
                Map<String, String> logExtras = sessionInfo.getLogExtras();
                if (logExtras != null) {
                    for (Map.Entry<String, String> entry : logExtras.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        builder.bdpLogField(key, value);
                    }
                }
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    schema2 = schemaInfoBuild.toSchema();
                } else {
                    schema2 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("newSchema_target:");
                sb.append(schema2);
                IMLog.i(StringBuilderCache.release(sb));
                openMiniApp(context, schema2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Ue();
        return new InterfaceC1748800vV5() { // from class: X.1CcA
            @Override // X.InterfaceC1748800vV5
            public final void LIZ(Activity activity, String appId, Map map, final C1749420vW5 listener) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(map, "map");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MiniGameServiceProxy.inst().getService().showAuthorizeDialog(activity, (Collection<String>) CollectionsKt__CollectionsJVMKt.listOf("scope.groupTag"), appId, "group", (Map<String, Object>) map, false, new OnMiniGameAuthorizeEventListener() { // from class: X.1Cc7
                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public final void onDialogShow() {
                        listener.onDialogShow();
                    }

                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public final void onDialogProtocolClick(String str) {
                        OnMiniGameAuthorizeEventListener.DefaultImpls.onDialogProtocolClick(this, str);
                    }

                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public final void onDialogClick(int i) {
                        listener.onDialogClick(i);
                    }

                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public void onDialogMobEvent(String str, JSONObject jSONObject) {
                        OnMiniGameAuthorizeEventListener.DefaultImpls.onDialogMobEvent(this, str, jSONObject);
                    }

                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public final void onAuthorizeFail(int i, String str) {
                        listener.onAuthorizeFail(i, str);
                    }

                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public final void onAuthorizeRejectResult(int i, String str) {
                        listener.LIZ();
                    }

                    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
                    public final void onAuthorizeSuccess(boolean z, Map<String, Boolean> authResult) {
                        Intrinsics.checkNotNullParameter(authResult, "authResult");
                        listener.onAuthorizeSuccess(z, authResult);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Te();
        return new InterfaceC1854600yFj() { // from class: X.15p2
            @Override // X.InterfaceC1854600yFj
            public final void LIZ(String str, String str2, String str3, Bundle bundle, HashMap<String, String> map, MixStruct mixStruct) {
                MixEventExportExtensionKt.LIZLLL(str, str2, str3, bundle, map, mixStruct);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().mobEvent();
        return new InterfaceC1866720yZH() { // from class: X.16LU
            @Override // X.InterfaceC1866720yZH
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1866720yZH
            public final String LIZLLL() {
                return DeviceidManager.INSTANCE.tryGetInstallId();
            }

            @Override // X.InterfaceC1866720yZH
            public final String LJII() {
                return DeviceidManager.INSTANCE.tryGetDeviceId();
            }

            @Override // X.InterfaceC1866720yZH
            public final Observable<String> LJIIL() {
                return DeviceidManager.INSTANCE.getDiviceIdChangedOb();
            }

            @Override // X.InterfaceC1866720yZH
            public final ExecutorService LIZ() {
                ExecutorService executorService = MobClickHelper.getExecutorService();
                Intrinsics.checkNotNullExpressionValue(executorService, "getExecutorService(...)");
                return executorService;
            }

            @Override // X.InterfaceC1866720yZH
            public final C1849320y7D LJI() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                return new C1849320y7D(eventMapBuilderNewBuilder);
            }

            @Override // X.InterfaceC1866720yZH
            public final C1854620yFl LJIIJJI() {
                MobClick mobClickObtain = MobClick.obtain();
                Intrinsics.checkNotNullExpressionValue(mobClickObtain, "obtain(...)");
                return new C1854620yFl(mobClickObtain);
            }

            @Override // X.InterfaceC1866720yZH
            public final C205096157b LJIILIIL() {
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder, "newBuilder(...)");
                return new C205096157b(eventJsonBuilderNewBuilder);
            }

            @Override // X.InterfaceC1866720yZH
            public final boolean needDropEventBySampling(String str) {
                return MobClickHelper.needDropEventBySampling(str);
            }

            @Override // X.InterfaceC1866720yZH
            public final C1849320y7D LJ(Object builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new C1849320y7D((EventMapBuilder) builder);
            }

            @Override // X.InterfaceC1866720yZH
            public void onEvent(InterfaceC1754020vdV mobClick) {
                Intrinsics.checkNotNullParameter(mobClick, "mobClick");
                MobClickHelper.onEvent((MobClick) mobClick.LJIJ());
            }

            @Override // X.InterfaceC1866720yZH
            public void onEventV3(String str) {
                TrackerAttributionWrapper.LIZLLL(str, "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3", "(Ljava/lang/String;)V", "0");
            }

            @Override // X.InterfaceC1866720yZH
            public final void LJIIIZ(String str, Map<String, String> map) {
                TrackerAttributionWrapper.LIZJ(str, "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "mobClickCombiner_onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0", map);
            }

            @Override // X.InterfaceC1866720yZH
            public final void LJIJJLI(String str, Bundle bundle) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, bundle, "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3", "(Ljava/lang/String;Landroid/os/Bundle;)V", "0");
            }

            @Override // X.InterfaceC1866720yZH
            public final void onEventV3(String str, Map<String, String> map) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }

            @Override // X.InterfaceC1866720yZH
            public final void onEventV3(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }

            @Override // X.InterfaceC1866720yZH
            public final void LJFF(String str, Map<String, String> map, List<String> list) {
                TrackerAttributionWrapper.LJII(str, map, list, "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3WithTrackSources", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "0");
            }

            @Override // X.InterfaceC1866720yZH
            public final void LJIILJJIL(String str, JSONObject jSONObject, List<String> list) {
                try {
                    if (C777760UWd.LIZ() || C01JC.LIZ()) {
                        jSONObject = AppLogNewUtils.copyJson(jSONObject);
                        if (jSONObject != null) {
                            if (C777760UWd.LIZ() && !jSONObject.has(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)) {
                                jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, "com.im.platform.basic.MobEventAbilityImpl");
                            }
                            if (C01JC.LIZ()) {
                                if (!jSONObject.has("event_origin_class_name")) {
                                    jSONObject.putOpt("event_origin_class_name", "com.im.platform.basic.MobEventAbilityImpl");
                                }
                                if (!jSONObject.has("event_fun_name")) {
                                    jSONObject.putOpt("event_fun_name", "onEventV3WithTrackSources");
                                }
                                if (!jSONObject.has("event_fun_descriptor")) {
                                    jSONObject.putOpt("event_fun_descriptor", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/util/List;)V");
                                }
                                if (!jSONObject.has("event_fun_is_static")) {
                                    jSONObject.putOpt("event_fun_is_static", "0");
                                }
                            }
                            if (C777750UWc.LIZ() && !jSONObject.has("opt_json_copy_xyz")) {
                                jSONObject.putOpt("opt_json_copy_xyz", 1);
                            }
                        } else {
                            jSONObject = null;
                        }
                    }
                    MobClickHelper.onEventV3WithTrackSources(str, jSONObject, list);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3wtrasou1", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3WithTrackSources json");
                }
            }

            @Override // X.InterfaceC1866720yZH
            public final void LJIIIIZZ(Context context, JSONObject jSONObject, String str, String str2) {
                TrackerAttributionWrapper.LJI("share_video", jSONObject, C03BC.LIZIZ(C1079320e5H.LIZIZ(context, str, str2)), "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3WithContext", "(Ljava/lang/String;Lorg/json/JSONObject;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }

            @Override // X.InterfaceC1866720yZH
            public final void LJIIJ(Context context, String str, Map map, String str2) {
                TrackerAttributionWrapper.LJFF("share_video_success", map, C03BC.LIZIZ(C1079320e5H.LIZIZ(context, str, str2)), "com.im.platform.basic.MobEventAbilityImpl", "com.im.platform.basic.MobEventAbilityImpl", "onEventV3WithContext", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
            }

            @Override // X.InterfaceC1866720yZH
            public void onEvent(String str, String str2, String str3, long j) {
                MobClickHelper.onEvent(C1740710vI2.LIZJ(), str, str2, str3, j);
            }

            @Override // X.InterfaceC1866720yZH
            public final void LIZIZ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i, boolean z) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                C1287130jUS.LIZIZ(serviceName, jSONObject, jSONObject2, jSONObject3, i, z);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Tf();
        return MomentAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Ve();
        return new InterfaceC1844110xyo() { // from class: X.19dz
            @Override // X.InterfaceC1844110xyo
            public final void LJ() {
            }

            @Override // X.InterfaceC1844110xyo
            public final void LJFF() {
            }

            @Override // X.InterfaceC1844110xyo
            public final boolean LIZ(Aweme aweme) {
                return C2401111IsM.LIZIZ.LLLLLILLIL().LIZ(aweme);
            }

            @Override // X.InterfaceC1844110xyo
            public final String LIZLLL(Aweme aweme, TokenCert tokenCert) {
                return C2401111IsM.LIZIZ.LLLLLILLIL().LIZLLL(aweme, tokenCert);
            }

            @Override // X.InterfaceC1844110xyo
            public final void LIZJ(String str, Aweme aweme, int i) {
                C2401111IsM.LIZIZ.LIZJ(str, aweme, i);
            }

            @Override // X.InterfaceC1844110xyo
            public final void LIZIZ(Aweme aweme, String str, String eventName, Function2<? super String, ? super String, Unit> addFunForEach) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
                C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(aweme, str, eventName, addFunForEach);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().network();
        return C2248391Csc.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().pad();
        return new InterfaceC1751310vZ8() { // from class: X.1DE2
            @Override // X.InterfaceC1751310vZ8
            public final void LJIILLIIL() {
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LIZJ() {
                return C1683230tnK.LIZIZ.LIZJ();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LIZLLL() {
                return C1683230tnK.LIZIZ.LIZLLL();
            }

            @Override // X.InterfaceC1751310vZ8
            public final void LJ() {
                C1683230tnK.LIZIZ.LJ();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LJFF() {
                return IPadCommonServiceDelegate.INSTANCE.LJFF();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LJII() {
                return IPadCommonServiceDelegate.INSTANCE.LJII();
            }

            @Override // X.InterfaceC1751310vZ8
            public final void LJIIIZ() {
                C1683230tnK.LIZIZ.LJIIIZ();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LJIIJJI() {
                return IPadCommonServiceDelegate.INSTANCE.LJIIZILJ();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean isFold() {
                return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean isFoldDevice() {
                return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean isPad() {
                return IPadCommonServiceDelegate.INSTANCE.isPad();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LIZ() {
                return IMProxy.get().getMessageService().LIZ();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LIZIZ() {
                return PadCommonServiceImpl.LIZJ().LIZIZ();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LJI() {
                return PadCustomViewServiceImpl.LIZIZ().LJI();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean isInPadLandscapeMode() {
                return PadCommonServiceImpl.LIZJ().isInPadLandscapeMode();
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LJIIJ(BottomSheetDialog bottomSheetDialog) {
                return bottomSheetDialog instanceof InterfaceC2256521DDr;
            }

            @Override // X.InterfaceC1751310vZ8
            public final boolean LJIILJJIL(IMPadComponent adapter) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                return C2256571DDw.LIZIZ.LJIILL(LJIIZILJ(adapter));
            }

            @Override // X.InterfaceC1751310vZ8
            public final void executeOperationInPadMode(Function0<Unit> operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                PadCommonServiceImpl.LIZJ().executeOperationInPadMode(operation);
            }

            @Override // X.InterfaceC1751310vZ8
            public final void LJIIL(IMPadComponent padAdapterDialogComponent) {
                Intrinsics.checkNotNullParameter(padAdapterDialogComponent, "padAdapterDialogComponent");
                IPadBusinessLegacyService iPadBusinessLegacyServiceLJIIJ = PadBusinessLegacyServiceImpl.LJIIJ();
                InterfaceC2256481DDn interfaceC2256481DDnLJIIZILJ = LJIIZILJ(padAdapterDialogComponent);
                padAdapterDialogComponent.getPointer();
                C0WQC c0wqc = new C0WQC(interfaceC2256481DDnLJIIZILJ, padAdapterDialogComponent);
                padAdapterDialogComponent.setHandle(c0wqc);
                iPadBusinessLegacyServiceLJIIJ.LJII(c0wqc);
            }

            @Override // X.InterfaceC1751310vZ8
            public final void LJIILL(IMPadComponent padAdapterDialogComponent) {
                C0WQC c0wqc;
                Intrinsics.checkNotNullParameter(padAdapterDialogComponent, "padAdapterDialogComponent");
                Object handle = padAdapterDialogComponent.getHandle();
                if ((handle instanceof C0WQC) && (c0wqc = (C0WQC) handle) != null) {
                    PadBusinessLegacyServiceImpl.LJIIJ().LIZIZ(c0wqc);
                }
            }

            public static InterfaceC2256481DDn LJIIZILJ(final IMPadComponent iMPadComponent) {
                int i = C1844960y0B.LIZ[iMPadComponent.type().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    return new C1DE8(iMPadComponent) { // from class: X.1DE5
                                        public final IMPadComponent a;

                                        @Override // X.InterfaceC2256481DDn
                                        public final void executePadAdaptOperation() {
                                            this.a.executePadAdaptOperation();
                                        }

                                        @Override // X.C1DE8
                                        public final PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
                                            return this.a.getPadBubbleAnchorConfig();
                                        }

                                        @Override // X.InterfaceC2256481DDn
                                        public final C2256591DDy getPadAdaptDialogConfig() {
                                            return C1DEB.LIZ(this.a.getPadAdaptDialogConfig());
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(iMPadComponent, "delegate");
                                            this.a = iMPadComponent;
                                        }
                                    };
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return new InterfaceC2256511DDq(iMPadComponent) { // from class: X.1DE3
                                public final IMPadComponent a;

                                @Override // X.InterfaceC2256481DDn
                                public final void executePadAdaptOperation() {
                                    this.a.executePadAdaptOperation();
                                }

                                @Override // X.InterfaceC2256481DDn
                                public final C2256591DDy getPadAdaptDialogConfig() {
                                    return C1DEB.LIZ(this.a.getPadAdaptDialogConfig());
                                }

                                {
                                    Intrinsics.checkNotNullParameter(iMPadComponent, "delegate");
                                    this.a = iMPadComponent;
                                }

                                @Override // X.InterfaceC2256511DDq
                                public final int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
                                    Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
                                    return this.a.getPadAdaptMaxHeight(currentPageSize.getWidth(), currentPageSize.getHeight());
                                }
                            };
                        }
                        return new InterfaceC2256521DDr(iMPadComponent) { // from class: X.1DE4
                            public final IMPadComponent a;

                            @Override // X.InterfaceC2256481DDn
                            public final void executePadAdaptOperation() {
                                this.a.executePadAdaptOperation();
                            }

                            @Override // X.InterfaceC2256521DDr
                            public final boolean isNeedTopBar() {
                                return this.a.isNeedTopBar();
                            }

                            @Override // X.InterfaceC2256481DDn
                            public final C2256591DDy getPadAdaptDialogConfig() {
                                return C1DEB.LIZ(this.a.getPadAdaptDialogConfig());
                            }

                            @Override // X.InterfaceC2256511DDq
                            public final int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
                                Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
                                return -1;
                            }

                            {
                                Intrinsics.checkNotNullParameter(iMPadComponent, "delegate");
                                this.a = iMPadComponent;
                            }
                        };
                    }
                    return new C1D8O(iMPadComponent) { // from class: X.1DE6
                        public final IMPadComponent a;

                        @Override // X.InterfaceC2256481DDn
                        public final void executePadAdaptOperation() {
                            this.a.executePadAdaptOperation();
                        }

                        @Override // X.C1D8O
                        public final float getPadAdaptContentPaddingTop() {
                            return this.a.getPadAdaptContentPaddingTop();
                        }

                        @Override // X.InterfaceC2256481DDn
                        public final C2256591DDy getPadAdaptDialogConfig() {
                            return C1DEB.LIZ(this.a.getPadAdaptDialogConfig());
                        }

                        {
                            Intrinsics.checkNotNullParameter(iMPadComponent, "delegate");
                            this.a = iMPadComponent;
                        }
                    };
                }
                return new InterfaceC2256481DDn(iMPadComponent) { // from class: X.1DE7
                    public final IMPadComponent a;

                    @Override // X.InterfaceC2256481DDn
                    public final void executePadAdaptOperation() {
                        this.a.executePadAdaptOperation();
                    }

                    @Override // X.InterfaceC2256481DDn
                    public final C2256591DDy getPadAdaptDialogConfig() {
                        return C1DEB.LIZ(this.a.getPadAdaptDialogConfig());
                    }

                    {
                        Intrinsics.checkNotNullParameter(iMPadComponent, "delegate");
                        this.a = iMPadComponent;
                    }
                };
            }

            @Override // X.InterfaceC1751310vZ8
            public final int LJIIIIZZ(int i, boolean z) {
                return PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i, z);
            }

            @Override // X.InterfaceC1751310vZ8
            public final BottomSheetDialog LJIILIIL(IMPadComponent padAdapterAdapter, Context context, int i) {
                Intrinsics.checkNotNullParameter(padAdapterAdapter, "padAdapterAdapter");
                Intrinsics.checkNotNullParameter(context, "context");
                return PadCustomViewServiceImpl.LIZIZ().LJIIJ(LJIIZILJ(padAdapterAdapter), context, i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ag();
        return PerfOptAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().Wf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Ce();
        return new InterfaceC1743600vMh() { // from class: X.0tCg
            @Override // X.InterfaceC1743600vMh
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1743600vMh
            public final boolean LIZ() {
                return PhotosService.LIZIZ.LIZ();
            }

            @Override // X.InterfaceC1743600vMh
            public final boolean isNoteRemoveExperimentEnable() {
                return PhotosService.LIZIZ.LJJJ().isNoteRemoveExperimentEnable();
            }

            @Override // X.InterfaceC1743600vMh
            public final List<ImageUrlStruct> filterImageClips(Aweme aweme) {
                return PhotosService.LIZIZ.LJJJ().filterImageClips(aweme);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().dg();
        return PitayaAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Lf();
        return new InterfaceC1842430xw6() { // from class: X.0t2x
            @Override // X.InterfaceC1842430xw6
            public final void LIZ(Aweme aweme, String str) {
                PlayableServiceImpl.LJIIIIZZ().LIZ(aweme, str, "IM_inner");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().player();
        return new InterfaceC1752760vbT() { // from class: X.1FOY
            @Override // X.InterfaceC1752760vbT
            public final void LIZ() {
                PlayerJatoHelper.onStartActivity();
            }

            @Override // X.InterfaceC1752760vbT
            public final void LJIIIZ() {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            }

            @Override // X.InterfaceC1752760vbT
            public final boolean isPlaying() {
                return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
            }

            @Override // X.InterfaceC1752760vbT
            public final void tryResumePlay() {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().plugin();
        return PluginAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Vf();
        return new InterfaceC1854590yFi() { // from class: X.1676
            @Override // X.InterfaceC1854590yFi
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1854590yFi
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1854590yFi
            public final void LJII() {
            }

            @Override // X.InterfaceC1854590yFi
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1854590yFi
            public final String LJFF() {
                return PoiServiceImpl.LLJJJJLIIL().LJFF();
            }

            @Override // X.InterfaceC1854590yFi
            public final boolean LIZ(String str) {
                return PoiServiceImpl.LLJJJJLIIL().LIZ(str);
            }

            @Override // X.InterfaceC1854590yFi
            public final void LJ(String str) {
                if (str == null) {
                    str = "";
                }
                EventBusWrapper.post(new C1083730eCO(str));
            }

            @Override // X.InterfaceC1854590yFi
            public final void LJIIIIZZ(int i, String str, Function1<? super String, Unit> function1) {
                PoiServiceImpl.LLJJJJLIIL().LJIIIIZZ(i, str, function1);
            }

            @Override // X.InterfaceC1854590yFi
            public final void LJI(Bundle extras, SharePackage sharePackage, JSONObject jsonObject) throws JSONException {
                String string;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(extras, "extras");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"poi_inner_poi_enter_page", "poi_inner_poi_enter_method", "poi_inner_personal_enter_page", "poi_inner_poi_enter_method"})) {
                    Bundle extras2 = sharePackage.getExtras();
                    if (extras2 != null && (string = extras2.getString(str)) != null && StringExtKt.isNotNullOrEmpty(string)) {
                        jsonObject.put(str, string);
                    }
                }
                IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
                Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(sharePackage);
                if (iPoiMobServiceLJJIJIL != null) {
                    iPoiMobServiceLJJIJIL.LJJI(extras, jsonObject);
                    iPoiMobServiceLJJIJIL.LJJIIZI(jsonObject, awemeExtractAwemeFromSharePackage);
                    iPoiMobServiceLJJIJIL.LIZLLL(jsonObject, awemeExtractAwemeFromSharePackage);
                }
            }

            @Override // X.InterfaceC1854590yFi
            public final void LIZIZ(AnonymousClass1677 poi, String chatType, String groupType, String privateType, String groupOwnerType) {
                Intrinsics.checkNotNullParameter(poi, "poi");
                Intrinsics.checkNotNullParameter(chatType, "chatType");
                Intrinsics.checkNotNullParameter(groupType, "groupType");
                Intrinsics.checkNotNullParameter(privateType, "privateType");
                Intrinsics.checkNotNullParameter(groupOwnerType, "groupOwnerType");
                C207643167a c207643167a = new C207643167a();
                c207643167a.LJII = poi.LIZ;
                c207643167a.LJJI = poi.LIZIZ;
                c207643167a.LJI = poi.LIZJ;
                c207643167a.LJJIFFI = poi.LIZLLL;
                c207643167a.LJJJJJL = poi.LJ;
                c207643167a.LJIILIIL = poi.LJFF;
                c207643167a.LJIILJJIL = poi.LJI;
                c207643167a.LJJJI = poi.LJII;
                c207643167a.LJJJJIZL = poi.LJIIIIZZ;
                c207643167a.LLIIL = poi.LJIIIZ;
                c207643167a.LIZJ = poi.LJIIJ;
                c207643167a.LJJIJL = chatType;
                c207643167a.LJJIZ = groupType;
                c207643167a.LJJIL = privateType;
                c207643167a.LJJIJLIJ = groupOwnerType;
                PoiBundle poiBundleLJI = c207643167a.LJI();
                C16ET c16etLIZ = C1726060uuP.LIZ("//poi/detail", "share_aweme_shoot");
                c16etLIZ.LIZJ.putExtra("poi_bundle", poiBundleLJI);
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().bg();
        return new InterfaceC1732920v5T() { // from class: X.1D8h
            @Override // X.InterfaceC1732920v5T
            public final boolean needChangeMutualFollowText() {
                return PrivacyPermissionService.LIZIZ.LJIILJJIL().needChangeMutualFollowText();
            }

            @Override // X.InterfaceC1732920v5T
            public final boolean LIZ(Aweme aweme) {
                return PrivacyPermissionService.LIZIZ.LIZ(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final boolean LIZJ(Aweme aweme) {
                return C2255111D8g.LIZIZ.LIZJ(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final String LIZLLL(Aweme aweme) {
                return PrivacyPermissionService.LIZIZ.LIZLLL(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final boolean LJFF(Aweme aweme) {
                return PrivacyPermissionService.LIZIZ.LJFF(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final String LJI(Aweme aweme) {
                return PrivacyPermissionService.LIZIZ.LJI(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final boolean LJII(Aweme aweme) {
                return PrivacyPermissionService.LIZIZ.LJII(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final boolean LJIIIIZZ(Aweme aweme) {
                return PrivacyPermissionService.LIZIZ.LJIIJJI(aweme);
            }

            @Override // X.InterfaceC1732920v5T
            public final String LIZIZ(User user) {
                return AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user);
            }

            @Override // X.InterfaceC1732920v5T
            public final String LJ(String nickName) {
                Intrinsics.checkNotNullParameter(nickName, "nickName");
                C2255131D8i c2255131D8i = new C2255131D8i();
                c2255131D8i.LIZIZ = nickName;
                return c2255131D8i.LIZIZ(new C777270UUg(null, 2));
            }

            @Override // X.InterfaceC1732920v5T
            public final String LJIIJ(String nickName) {
                Intrinsics.checkNotNullParameter(nickName, "nickName");
                C2255131D8i c2255131D8i = new C2255131D8i();
                c2255131D8i.LIZIZ = nickName;
                return c2255131D8i.LIZIZ(new C777270UUg(null, 163));
            }

            @Override // X.InterfaceC1732920v5T
            public final void LJIIIZ(Aweme aweme, List<? extends IIMContact> contactList, Function0<Unit> nextAction) {
                Intrinsics.checkNotNullParameter(contactList, "contactList");
                Intrinsics.checkNotNullParameter(nextAction, "nextAction");
                TypeIntrinsics.asMutableList(contactList);
                C2255111D8g.LIZIZ.LJI(new C1D8Q(aweme, contactList, nextAction));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ze();
        return C2201211Ayi.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().xf();
        return new InterfaceC1724670usA() { // from class: X.1IS3
            @Override // X.InterfaceC1724670usA
            public final void LIZ() {
            }

            @Override // X.InterfaceC1724670usA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1724670usA
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1724670usA
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1724670usA
            public final void LJ() {
            }

            @Override // X.InterfaceC1724670usA
            public final void LJFF() {
            }

            @Override // X.InterfaceC1724670usA
            public final void LJI() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().pf();
        return new InterfaceC1866140yYL() { // from class: X.0yYE
            @Override // X.InterfaceC1866140yYL
            public final C1866680yZD LIZ() {
                if (EnterpriseModeManager.LIZJ()) {
                    return new C1866680yZD() { // from class: X.0yZB
                        @Override // X.C1866680yZD, X.InterfaceC1866130yYK
                        public final boolean LIZJ(View fragmentRootView, LifecycleOwner lifecycleOwner) {
                            Intrinsics.checkNotNullParameter(fragmentRootView, "fragmentRootView");
                            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                            boolean zLIZJ = super.LIZJ(fragmentRootView, lifecycleOwner);
                            PullExtendLayout pullExtendLayout = this.a;
                            if (pullExtendLayout != null) {
                                pullExtendLayout.setPullExtendEnabled(false);
                            }
                            return zLIZJ;
                        }
                    };
                }
                if (!IMNewTitleBarRefactorExp.LIZ() && PlatformAbility.LIZIZ.getFriends().isExperimentOn()) {
                    return new C1866680yZD() { // from class: X.0yZA
                        public static final /* synthetic */ int c = 0;

                        @Override // X.C1866680yZD, X.InterfaceC1866130yYK
                        public final boolean LIZJ(View fragmentRootView, LifecycleOwner lifecycleOwner) {
                            LayoutInflater layoutInflater;
                            Intrinsics.checkNotNullParameter(fragmentRootView, "fragmentRootView");
                            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                            boolean zLIZJ = super.LIZJ(fragmentRootView, lifecycleOwner);
                            Context context = fragmentRootView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            final TitleLayoutApi titleLayoutApi = (TitleLayoutApi) RipsDslKt.getRipsService(context, TitleLayoutApi.class, RipsScene.SessionList);
                            InterfaceC1853260yDZ interfaceC1853260yDZLJJJI = MomentService.INSTANCE.LJJJI();
                            C1866670yZC c1866670yZC = new C1866670yZC(lifecycleOwner, this.a);
                            c1866670yZC.LIZLLL = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.rml);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.a06);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.scg);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.xvq);
                            if (titleLayoutApi != null && titleLayoutApi.enableSwitch()) {
                                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.y_s_res_0x7f0aa4e5);
                                c1866670yZC.LIZJ = viewStub;
                                if (viewStub != null) {
                                    layoutInflater = viewStub.getLayoutInflater();
                                } else {
                                    layoutInflater = null;
                                }
                                C834830WiE c834830WiE = new C834830WiE(fragmentRootView.getContext(), layoutInflater);
                                ViewStub viewStub2 = c1866670yZC.LIZJ;
                                if (viewStub2 != null) {
                                    viewStub2.setLayoutInflater(c834830WiE);
                                }
                                c1866670yZC.LJ = new InterfaceC2244621CmX() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullCloseFriendController$bindCloseFriendsConfig$1
                                    @Override // X.InterfaceC2244621CmX
                                    public final void onStartPull() {
                                        TitleLayoutApi titleLayoutApi2 = titleLayoutApi;
                                        if (titleLayoutApi2 != null) {
                                            titleLayoutApi2.onStartPull();
                                        }
                                    }

                                    @Override // X.InterfaceC2244621CmX
                                    public final void onStopPull() {
                                        TitleLayoutApi titleLayoutApi2 = titleLayoutApi;
                                        if (titleLayoutApi2 != null) {
                                            titleLayoutApi2.onStopPull();
                                        }
                                    }

                                    @Override // X.InterfaceC2244621CmX
                                    public final Function0<Boolean> LIZ() {
                                        return AFLambdaS334S0000000_36.get$arr$(593);
                                    }

                                    @Override // X.InterfaceC2244621CmX
                                    public final void LIZIZ() {
                                        PlatformAbility.LIZIZ.getCommonFeed().LIZJ();
                                    }

                                    @Override // X.InterfaceC2244621CmX
                                    public final boolean LIZJ(boolean z) {
                                        TitleLayoutApi titleLayoutApi2 = titleLayoutApi;
                                        if (titleLayoutApi2 == null || !titleLayoutApi2.switchTitleLayoutVisible(z)) {
                                            return false;
                                        }
                                        return true;
                                    }
                                };
                            }
                            interfaceC1853260yDZLJJJI.LJII().LIZ(c1866670yZC);
                            return zLIZJ;
                        }
                    };
                }
                if (!PlatformAbility.LIZIZ.getMoment().LJIIIZ()) {
                    return new TabSpecActController();
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().lg();
        return new InterfaceC1854610yFk() { // from class: X.115z
            @Override // X.InterfaceC1854610yFk
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1854610yFk
            public final void LJ() {
            }

            @Override // X.InterfaceC1854610yFk
            public final void LJFF() {
            }

            @Override // X.InterfaceC1854610yFk
            public final String LIZ() {
                return RelationService.INSTANCE.qrService().LIZ();
            }

            @Override // X.InterfaceC1854610yFk
            public final String LIZIZ() {
                return RelationService.INSTANCE.qrService().LIZIZ();
            }

            @Override // X.InterfaceC1854610yFk
            public final boolean LIZJ() {
                return RelationService.INSTANCE.qrService().LIZJ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Qe();
        return new InterfaceC1822650xQC() { // from class: X.1Cpw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1822650xQC
            public final boolean isInMainFeed() {
                Activity currentActivity = NotificationManager.LIZ().getCurrentActivity();
                if (MainActivityTabServiceImpl.LJI().LIZLLL(currentActivity) && currentActivity != 0) {
                    ActivityResultCaller curFragment = ((IMainActivity) currentActivity).getCurFragment();
                    if (curFragment instanceof InterfaceC2209291BSa) {
                        C1B2O c1b2oU2 = ((InterfaceC2209291BSa) curFragment).u2();
                        Intrinsics.checkNotNullExpressionValue(c1b2oU2, "getFeedFragment(...)");
                        return c1b2oU2 instanceof InterfaceC1676750tcs;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ve();
        return new InterfaceC1839040xqd() { // from class: X.15ny
            @Override // X.InterfaceC1839040xqd
            public final void LIZ() {
            }

            @Override // X.InterfaceC1839040xqd
            public final void LJI() {
            }

            @Override // X.InterfaceC1839040xqd
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1839040xqd
            public final boolean LIZLLL(String str) {
                URI uri;
                String host;
                String path;
                if (str == null || str.length() == 0) {
                    return true;
                }
                try {
                    uri = new URI(str);
                    try {
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.reflow.ReflowAbilityImpl", "isInvalidShareUrl", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        if (uri != null) {
                            host = uri.getHost();
                            if (host == null) {
                            }
                        }
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    uri = null;
                }
                host = uri.getHost();
                if ((host == null && host.length() != 0) || (uri != null && (path = uri.getPath()) != null && path.length() != 0)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1839040xqd
            public final void LJFF(String str) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("support_backflow_self", true);
                bundle.putString("reflowtime", "im");
                bundle.putBoolean("backflow_check_isdeeplink", false);
                bundle.putBoolean("backflow_check_iscanshow", false);
                ArrayList arrayList = new ArrayList();
                arrayList.add("group_chat");
                arrayList.add("feed_share_room");
                bundle.putStringArrayList("support_backflow_type", new ArrayList<>(arrayList));
                bundle.putBoolean("support_read_clipboard", false);
                bundle.putString("backflow_check_clipmassage", str);
                bundle.putString("enter_from", "chat");
                ShareProxyService.shareService().runBackFlow(bundle, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
            @Override // X.InterfaceC1839040xqd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(android.content.Context r8, java.lang.String r9, com.ss.android.ugc.aweme.sharer.ui.SharePackage r10, kotlin.jvm.functions.Function1 r11) {
                /*
                    r7 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "groupId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    com.im.platform.PlatformAbility r4 = com.im.platform.PlatformAbility.LIZIZ
                    com.im.platform.aweme.ug.IShareAbility r0 = r4.getShare()
                    com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.extractAwemeFromSharePackage(r10)
                    java.lang.String r2 = ""
                    if (r6 == 0) goto Lbf
                    java.lang.String r0 = r6.getShareUrl()
                    if (r0 == 0) goto Lbf
                    android.net.Uri r0 = android.net.Uri.parse(r0)
                    if (r0 == 0) goto Lbf
                    android.net.Uri$Builder r3 = r0.buildUpon()
                    if (r3 == 0) goto Lbf
                    java.lang.String r1 = "share_scene"
                    java.lang.String r0 = "aweme_im_create_video_share"
                    com.bytedance.ies.hunter.utils.HunterUtilsKt.addQueryParameter(r3, r1, r0)
                    java.lang.String r1 = "schema_type"
                    java.lang.String r0 = "42"
                    com.bytedance.ies.hunter.utils.HunterUtilsKt.addQueryParameter(r3, r1, r0)
                    java.lang.String r0 = "group_number"
                    com.bytedance.ies.hunter.utils.HunterUtilsKt.addQueryParameter(r3, r0, r9)
                    X.0vPb r0 = r4.getAccount()
                    java.lang.String r1 = r0.getCurSecUserId()
                    java.lang.String r0 = "im_group_sec_uid"
                    com.bytedance.ies.hunter.utils.HunterUtilsKt.addQueryParameter(r3, r0, r1)
                    android.net.Uri r0 = r3.build()
                    if (r0 == 0) goto Lbf
                    java.lang.String r1 = r0.toString()
                    if (r1 == 0) goto Lbf
                L5b:
                    com.ss.android.ugc.aweme.share.service.IShareUtilService r3 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
                    X.15nv r4 = new X.15nv
                    r4.<init>()
                    r0 = 42
                    r4.LJFF = r0
                    r4.LIZ = r1
                    r0 = -1
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r4.LJIIIZ = r0
                    r5 = 0
                    if (r6 == 0) goto L80
                    com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r6.getShareInfo()
                    if (r0 == 0) goto L80
                    java.lang.String r0 = r0.getShareLinkDesc()
                    if (r0 != 0) goto L81
                L80:
                    r0 = r2
                L81:
                    r4.LJIIIIZZ = r0
                    com.ss.android.ugc.aweme.service.IShortHostService r0 = com.ss.android.ugc.aweme.share.DefaultShortHostServiceImpl.LIZ()
                    java.lang.String r1 = r0.belong()
                    java.lang.String r0 = "belong"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r4.LIZLLL = r1
                    r0 = 0
                    r4.LJIILIIL = r0
                    if (r10 == 0) goto L9b
                    java.lang.String r5 = r10.getIdentifier()
                L9b:
                    r4.LJIILLIIL = r5
                    if (r10 == 0) goto Lae
                    android.os.Bundle r1 = r10.getExtras()
                    if (r1 == 0) goto Lae
                    java.lang.String r0 = "enter_from"
                    java.lang.String r0 = r1.getString(r0)
                    if (r0 == 0) goto Lae
                    r2 = r0
                Lae:
                    r4.LJIIZILJ = r2
                    com.ss.android.ugc.aweme.share.config.ShareLinkConfig r2 = new com.ss.android.ugc.aweme.share.config.ShareLinkConfig
                    r2.<init>(r4)
                    kotlin.jvm.internal.ALambdaS885S0100000_1 r1 = new kotlin.jvm.internal.ALambdaS885S0100000_1
                    r0 = 2
                    r1.<init>(r11, r0)
                    r3.LJJIIJ(r2, r8, r1)
                    return
                Lbf:
                    r1 = r2
                    goto L5b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20671515ny.LJII(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.sharer.ui.SharePackage, kotlin.jvm.functions.Function1):void");
            }

            @Override // X.InterfaceC1839040xqd
            public final void LIZIZ(Context context, String scene, String groupId, String str, AContinuationS681S0100000_36 continuation) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                C1094660eU1 c1094660eU1 = new C1094660eU1();
                c1094660eU1.LIZIZ = false;
                c1094660eU1.LIZJ = false;
                c1094660eU1.LJII = 42;
                c1094660eU1.LJFF = true;
                c1094660eU1.LJIIIIZZ = new CommandMessageV2(groupId, new HashMap(), scene);
                c1094660eU1.LJIIJJI = String.valueOf(str);
                c1094660eU1.LJIIIZ = "copy";
                C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
                ShareCommandManager.LIZLLL(c1094720eU7, context, new C1847370y44(continuation, c1094720eU7));
            }

            @Override // X.InterfaceC1839040xqd
            public final void LIZJ(Context context, List listDesc, String schema, String groupId, String str, AContinuationS681S0100000_36 continuation) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(listDesc, "listDesc");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                C1094660eU1 c1094660eU1 = new C1094660eU1();
                c1094660eU1.LIZIZ = false;
                c1094660eU1.LJII = 42;
                c1094660eU1.LIZ = listDesc;
                c1094660eU1.LJFF = true;
                c1094660eU1.LJIIIIZZ = new CommandMessageV1(groupId, new HashMap(), schema);
                c1094660eU1.LJIIJJI = str;
                c1094660eU1.LJIIIZ = "copy";
                C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
                ShareCommandManager.LIZLLL(c1094720eU7, context, new C1847370y44(continuation, c1094720eU7));
            }

            @Override // X.InterfaceC1839040xqd
            public final void LJ(final Context context, String shareScene, String objectId, Map<String, String> map, final int i, final int i2, final String channelKey, final Function0<Unit> onShow, final Function0<Unit> onFail) {
                String str;
                String json;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(shareScene, "shareScene");
                Intrinsics.checkNotNullParameter(objectId, "objectId");
                Intrinsics.checkNotNullParameter(map, "map");
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                Intrinsics.checkNotNullParameter(onShow, "onShow");
                Intrinsics.checkNotNullParameter(onFail, "onFail");
                final String str2 = "private";
                try {
                    json = GsonUtil.toJson(map);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ui.IncentiveChatOutSiteShareHelper", "shareCommandForIncentive", "java/lang/Exception", ProfileManager.VERSION);
                    if (i2 == ShareScene.PRIVATE.getValue()) {
                        str = "private";
                    } else {
                        str = "group";
                    }
                    C1847250y3s.LJ(-1, null, "token", str, "fetch_token", "parse extrasParam fail");
                    json = "";
                }
                C1094660eU1 c1094660eU1 = new C1094660eU1();
                c1094660eU1.LJII = 59;
                c1094660eU1.LJIIIIZZ = new CommandMessageV2(objectId, new HashMap(), shareScene);
                c1094660eU1.LJIIIZ = shareScene;
                c1094660eU1.LJFF = true;
                c1094660eU1.LIZLLL = channelKey;
                c1094660eU1.LJIIJJI = json;
                C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
                HashMap map2 = new HashMap();
                map2.put("enter_from", "chat");
                map2.put("schema_type", 59);
                C1093370eRw.LIZIZ(map2);
                IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                if (iShareUtilServiceLJJJLIIL != null) {
                    if (i2 != ShareScene.PRIVATE.getValue()) {
                        str2 = "group";
                    }
                    iShareUtilServiceLJJJLIIL.LJJIJIL(c1094720eU7, context, new C1094630eTy() { // from class: X.0y42
                        @Override // X.C1094630eTy
                        public final void LIZJ(String desc) {
                            Intrinsics.checkNotNullParameter(desc, "desc");
                            onShow.invoke();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("share success, shareType=");
                            sb.append(i);
                            sb.append(", dialogType=");
                            sb.append(i2);
                            IMLog.i("", StringBuilderCache.release(sb));
                            if (i == 3) {
                                if (i2 == ShareScene.PRIVATE.getValue()) {
                                    Context context2 = context;
                                    IncentiveChatOutSiteShareHelper.LIZ(context2, context2.getString(R.string.__res_0x7f11371c));
                                } else {
                                    Context context3 = context;
                                    String strLJFF = C1844750xzq.LIZ().LJFF();
                                    if (strLJFF == null) {
                                        strLJFF = "建群并复制口令成功，去粘贴给朋友吧";
                                    }
                                    IncentiveChatOutSiteShareHelper.LIZ(context3, strLJFF);
                                }
                            } else {
                                InterfaceC1854760yFz interfaceC1854760yFzUi = C1855070yGU.LIZIZ.ui();
                                Context context4 = context;
                                interfaceC1854760yFzUi.LIZ(context4, i, i2, new C1847450y4C(channelKey, context4));
                            }
                            EventBusWrapper.post(new Object() { // from class: X.0y43
                            });
                            boolean z = false;
                            C1847250y3s.LJ(0, null, "token", str2, "fetch_token", "");
                            if (i2 == ShareScene.PRIVATE.getValue()) {
                                z = true;
                            }
                            C1847250y3s.LJI(z);
                        }

                        @Override // X.C1094630eTy
                        public final void LIZ(C1094720eU7 config, Context context2) {
                            Intrinsics.checkNotNullParameter(config, "config");
                            Intrinsics.checkNotNullParameter(context2, "context");
                            onFail.invoke();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("share fail, shareType=");
                            sb.append(i);
                            sb.append(", dialogType=");
                            sb.append(i2);
                            IMLog.i("getOnShareCallback", StringBuilderCache.release(sb));
                            C1847250y3s.LJ(-1, null, "token", str2, "fetch_token", "generate command fail");
                        }
                    });
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Jf();
        return RelationAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().LIZIZ();
        return new InterfaceC1727990uxW() { // from class: X.15uv
            @Override // X.InterfaceC1727990uxW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1727990uxW
            public final void LJFF() {
            }

            @Override // X.InterfaceC1727990uxW
            public final boolean LIZLLL() {
                return C013D.LIZ;
            }

            @Override // X.InterfaceC1727990uxW
            public final boolean LJ() {
                return ((Boolean) AdSearchXScreenEnterIMAddQuery.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC1727990uxW
            public final void initByteSyncSdk() {
                IByteSyncInitService iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin = ByteSyncInitServiceImpl.createIByteSyncInitServicebyMonsterPlugin(false);
                if (iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin != null) {
                    iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin.initByteSyncSdk();
                }
            }

            @Override // X.InterfaceC1727990uxW
            public final boolean LJLLILLLL() {
                Hive.INSTANCE.getClass();
                ISearchService iSearchService = (ISearchService) Hive.LIZIZ(ISearchService.class);
                if (iSearchService != null) {
                    return iSearchService.LJLLILLLL();
                }
                return false;
            }

            @Override // X.InterfaceC1727990uxW
            public final boolean LJLLJ(Activity activity) {
                return activity instanceof InterfaceC1181330gjo;
            }

            @Override // X.InterfaceC1727990uxW
            public final void LIZ(boolean z) {
                String str;
                if (z) {
                    str = "pause";
                } else {
                    str = "play";
                }
                Hive.INSTANCE.getClass();
                ISearchService iSearchService = (ISearchService) Hive.LIZIZ(ISearchService.class);
                if (iSearchService != null) {
                    iSearchService.y(str);
                }
            }

            @Override // X.InterfaceC1727990uxW
            public final void LIZIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                String strLIZIZ = C20437514rK.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_enter_from", "message")));
                C16ET c16etLIZ = C1726060uuP.LIZ("//search", "integrated_search_jump");
                c16etLIZ.LIZJ.putExtra("enter_from", "message");
                c16etLIZ.LIZJ.putExtra("keyword", key);
                c16etLIZ.LIZJ.putExtra("needBack2Origin", ProfileManager.VERSION);
                c16etLIZ.LIZJ.putExtra("entrance_log", strLIZIZ);
                c16etLIZ.LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().se();
        return new InterfaceC1838080xp5() { // from class: X.1Cyj
            @Override // X.InterfaceC1838080xp5
            public final boolean LIZ() {
                return AntiAddictionServiceImpl.LIZIZ().LIZ();
            }

            @Override // X.InterfaceC1838080xp5
            public final boolean isEnableShowTeenageTip() {
                return ComplianceServiceProvider.teenModeService().isEnableShowTeenageTip(R.string.__res_0x7f118a7c);
            }

            @Override // X.InterfaceC1838080xp5
            public final boolean isGuestMode() {
                return ComplianceServiceProvider.businessService().isGuestMode();
            }

            @Override // X.InterfaceC1838080xp5
            public final boolean isPersonalRecommendOn() {
                return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
            }

            @Override // X.InterfaceC1838080xp5
            public final boolean isTeenModeON() {
                return ComplianceServiceProvider.teenModeService().isTeenModeON();
            }

            @Override // X.InterfaceC1838080xp5
            public final void LIZLLL() {
                C1851000y9v listener = C1851000y9v.a;
                Intrinsics.checkNotNullParameter(listener, "listener");
                ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(new C1853270yDa(listener));
            }

            @Override // X.InterfaceC1838080xp5
            public final void LJFF(InterfaceC1850980y9t listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(new C1853270yDa(listener));
            }

            @Override // X.InterfaceC1838080xp5
            public final void LJII(C1837030xnO statusListener) {
                Intrinsics.checkNotNullParameter(statusListener, "statusListener");
                ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener(new C2252251Cyq(statusListener));
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [X.19Ju] */
            @Override // X.InterfaceC1838080xp5
            public final C21561919Ju LJIIIIZZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
                Intrinsics.checkNotNullParameter(c0l19CreateRequestPermissionPopup, "<this>");
                return new InterfaceC1838150xpC() { // from class: X.19Ju
                    public final C0L19 LIZ;

                    @Override // X.C15EJ
                    public final Object LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1838150xpC
                    public final void LIZJ() {
                        this.LIZIZ.LIZJ();
                    }

                    @Override // X.InterfaceC1838150xpC
                    public final void LJII() {
                        this.LIZIZ.LJII();
                    }

                    {
                        this.LIZ = this.LIZIZ;
                    }
                };
            }

            @Override // X.InterfaceC1838080xp5
            public final void LJI(Function0 shareCallback) {
                Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
                ComplianceServiceProvider.settingsService().LIZJ("SearchShareListAdapter ActionListener");
                ComplianceServiceProvider.parentalService().checkBeforeShareByIM(new C858660XfZ(TokenEnum.PARENT_PLATFORM_IM_SHARE_CHECK).LIZJ(), shareCallback);
            }

            @Override // X.InterfaceC1838080xp5
            public final void LIZIZ(Activity activity, Uri.Builder uriBuilder) {
                Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
                ComplianceServiceProvider.reportService().LJIILIIL(activity, uriBuilder);
            }

            @Override // X.InterfaceC1838080xp5
            public final void LJ(InterfaceC2252341Cyz statusListener, boolean z) {
                Intrinsics.checkNotNullParameter(statusListener, "statusListener");
                ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new C2252251Cyq(statusListener), z);
            }

            @Override // X.InterfaceC1838080xp5
            public final void LIZJ(int i, Context context, String successText) {
                Intrinsics.checkNotNullParameter(successText, "successText");
                AntiAddictionServiceImpl.LIZIZ().LIZJ(i, context, successText);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().settings();
        return new InterfaceC1856270yIQ() { // from class: X.15hv
            @Override // X.InterfaceC1856270yIQ
            public final void LJI() {
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJII() {
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC1856270yIQ
            public final C0W5I LIZLLL() {
                return IMPushSettingRepo.LIZIZ();
            }

            @Override // X.InterfaceC1856270yIQ
            public final String getHasHelpDeskEntranceSettingsUrl() {
                return C2397761Imx.LIZIZ.getHasHelpDeskEntranceSettingsUrl();
            }

            @Override // X.InterfaceC1856270yIQ
            public final PushSettings LIZ() {
                return C2397761Imx.LIZIZ.getPushSettingsManager().LIZ();
            }

            @Override // X.InterfaceC1856270yIQ
            public final boolean LJIIIZ() {
                return Intrinsics.areEqual(C3275018s.LIZIZ.isPrivacySettingNewStyle(), Boolean.TRUE);
            }

            @Override // X.InterfaceC1856270yIQ
            public final boolean LJIILJJIL() {
                C1865640yXX c1865640yXX = C1865630yXW.LIZ;
                if (C1865630yXW.LJ && C768902se.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1856270yIQ
            public final int getCurrentUserFollowDisableIronFansStatus() {
                return PrivacyServiceImpl.LJJII().LJIIJJI().LJIIIIZZ().getCurrentUserFollowDisableIronFansStatus();
            }

            @Override // X.InterfaceC1856270yIQ
            public final BottomSheetDialogFragment getEnableImGuideBottomSheet(ChatPermission chatPermission) {
                return C2397761Imx.LIZIZ.getEnableImGuideBottomSheet(chatPermission);
            }

            @Override // X.InterfaceC1856270yIQ
            public final Observable<BaseResponse> LIZIZ(ChatPermission chatPermission) {
                Intrinsics.checkNotNullParameter(chatPermission, "chatPermission");
                return AnonymousClass1164.LIZIZ.LJIIJJI().LJ(chatPermission);
            }

            @Override // X.InterfaceC1856270yIQ
            public final int LJFF(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return C855730Xaq.LIZJ.LIZ(0, key);
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJ(final C1856280yIR callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                C2397761Imx.LIZIZ.getPushSettingsManager().LJFF(new C0W5X() { // from class: X.15hw
                    @Override // X.C0W5X
                    public final boolean S() {
                        callback.S();
                        return false;
                    }

                    @Override // X.C0W5X
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        callback.onFailed(e);
                    }

                    @Override // X.C0W5X
                    public final void onSuccess(PushSettings settings) {
                        Intrinsics.checkNotNullParameter(settings, "settings");
                        callback.onSuccess(settings);
                    }
                });
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LIZJ(FragmentManager fragmentManager, Function1<? super Boolean, Unit> function1) {
                C2397761Imx.LIZIZ.getPushSettingsManager().LIZJ(fragmentManager, function1);
            }

            @Override // X.InterfaceC1856270yIQ
            public final BaseResponse setPushSettingItem(String field, int i) {
                Intrinsics.checkNotNullParameter(field, "field");
                return C2397761Imx.LIZIZ.setPushSettingItem(field, i);
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJIIL(String source, final InterfaceC20634415hz interfaceC20634415hz) {
                C0W5X c0w5x;
                Intrinsics.checkNotNullParameter(source, "source");
                if (interfaceC20634415hz == null) {
                    c0w5x = null;
                } else {
                    c0w5x = new C0W5X() { // from class: X.15hx
                        @Override // X.C0W5X
                        public final boolean S() {
                            return false;
                        }

                        @Override // X.C0W5X
                        public final void onFailed(Exception e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            InterfaceC20634415hz interfaceC20634415hz2 = interfaceC20634415hz;
                            if (interfaceC20634415hz2 != null) {
                                interfaceC20634415hz2.onFailed(e);
                            }
                        }

                        @Override // X.C0W5X
                        public final void onSuccess(PushSettings settings) {
                            Intrinsics.checkNotNullParameter(settings, "settings");
                            InterfaceC20634415hz interfaceC20634415hz2 = interfaceC20634415hz;
                            if (interfaceC20634415hz2 != null) {
                                interfaceC20634415hz2.onSuccess(settings);
                            }
                        }
                    };
                }
                C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(c0w5x, false, false, source);
            }

            @Override // X.InterfaceC1856270yIQ
            public final void LJIILIIL(PushSettings settings, String from) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                Intrinsics.checkNotNullParameter(from, "from");
                SingleScheduler singleScheduler = IMPushSettingRepo.LIZ;
                C1865640yXX c1865640yXX = C1865630yXW.LIZ;
                if ((C1121790fBm.LIZ || !C1865630yXW.LIZIZ.LIZ()) && !PlatformAbility.LIZIZ.getSettings().LJIILJJIL()) {
                    return;
                }
                if (C192600ht.LIZ) {
                    C0W5I c0w5i = new C0W5I(Integer.valueOf(settings.LLJLILLLLZIIL()), Integer.valueOf(settings.LLJLIL()), Integer.valueOf(settings.LLJLL()), Integer.valueOf(settings.LLJZIJLIL()), Integer.valueOf(settings.LLJLLL()));
                    ((LiveData) IMPushSettingRepo.LIZJ.getValue()).postValue(c0w5i);
                    IMPushSettingRepo.LIZLLL(c0w5i, from);
                } else {
                    C0W5I c0w5i2 = new C0W5I(Integer.valueOf(settings.LLJLILLLLZIIL()), Integer.valueOf(settings.LLJLIL()), Integer.valueOf(settings.LLJLL()), Integer.valueOf(settings.LLLZIL()), Integer.valueOf(settings.LLJLLL()));
                    ((LiveData) IMPushSettingRepo.LIZJ.getValue()).postValue(c0w5i2);
                    IMPushSettingRepo.LIZLLL(c0w5i2, from);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return PlatformAbility.LIZIZ.LIZ().share();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().pe();
        return new InterfaceC569980MGz() { // from class: X.1Cp7
            @Override // X.InterfaceC569980MGz
            public final void LIZIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                IMShootTogetherCardDetailDialog.Companion.getClass();
                C557770LnQ.LIZIZ(message, "chat", "click_group_photo_card", 0);
            }

            @Override // X.InterfaceC569980MGz
            public final void LIZ(List<Message> list, int i, ReceiveMsgExtra extra) {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
                    STFinishNoticeHelper.a.getClass();
                    STFinishNoticeHelper.LJIIJJI(list, i, extra);
                } else {
                    STFinishNoticeHelper.a.getClass();
                    STFinishNoticeHelper.LJIIJ(list, i, extra);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().df();
        return ShoppingAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Of();
        return new InterfaceC576910MdC() { // from class: X.0yOu
            @Override // X.InterfaceC576910MdC
            public final int LIZJ(String birthday) {
                Intrinsics.checkNotNullParameter(birthday, "birthday");
                return C452930Hii.LIZ(birthday);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().ng();
        return C205123158c.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Cf();
        return new InterfaceC1865910yXy() { // from class: X.1CoB
            @Override // X.InterfaceC1865910yXy
            public final void LIZ() {
                SpecActServiceImpl.LJIILJJIL().LIZ();
            }

            public static long LIZIZ() {
                long jLongValue;
                Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
                if (lLIZIZ != null) {
                    jLongValue = lLIZIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                return (System.currentTimeMillis() + jLongValue) / 1000;
            }

            @Override // X.InterfaceC1865910yXy
            public final long getServerTime() {
                if (((Boolean) ABIMActTimeIMockEnableSetting.LIZ.getValue()).booleanValue()) {
                    long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                    if (serverTime <= 0) {
                        if (((Boolean) ABIMActTimeLogReportSetting.LIZ.getValue()).booleanValue()) {
                            String str = C1848800y6N.LIZ;
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJIJJLI(serverTime, "actServerTime");
                            C1866710yZG.LJFF("im_get_act_time_error", c1849320y7D.builder());
                        }
                        if (((Boolean) ABIMActTimeFixSetting.LIZ.getValue()).booleanValue()) {
                            return LIZIZ();
                        }
                        return serverTime;
                    }
                    return serverTime;
                }
                return LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().storage();
        return new InterfaceC1919650zwe() { // from class: X.1Br3
            @Override // X.InterfaceC1919650zwe
            public final long getFirstInstallAppTime() {
                return FileCacheManagerServiceImpl.LJIIJ().LIZ();
            }

            @Override // X.InterfaceC1919650zwe
            public final boolean isDeepCleanDowngrade() {
                return FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().bf();
        return new InterfaceC1351420lA9() { // from class: X.0lA8
            @Override // X.InterfaceC1351420lA9
            public final void LIZ(View view, LifecycleOwner lifeCycleOwner) {
                Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
                Intrinsics.checkNotNullParameter(view, "view");
                CommentWatermarkService.LIZ.getClass();
                CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.smooth_watermark, lifeCycleOwner, view);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().fg();
        return new InterfaceC1722610uoq() { // from class: X.0xog
            @Override // X.InterfaceC1722610uoq
            public final void LJJIJIL() {
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJIL() {
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJJJ() {
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJJL() {
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJLIIL() {
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LIZ() {
                return RtcChatCallHelper.LJII();
            }

            @Override // X.InterfaceC1722610uoq
            public final int LIZIZ() {
                return RtcChatCallHelper.LJ();
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJI() {
                return RtcChatCallHelper.LIZIZ();
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJIIJJI() {
                return RtcChatCallHelper.LJI();
            }

            @Override // X.InterfaceC1722610uoq
            public final CallingInviteFiendBottomSheetFragmentV2 LJJIJ() {
                return new CallingInviteFiendBottomSheetFragmentV2();
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0ues] */
            @Override // X.InterfaceC1722610uoq
            public final C1716430ues LJJJJLL() {
                return new AbstractC1715550udS<Boolean>() { // from class: X.0ues
                    public static boolean LIZIZ;

                    @Override // X.AbstractC1715550udS
                    public final String LIZIZ() {
                        return "rtc_action";
                    }

                    @Override // X.AbstractC1715550udS
                    public final boolean LIZLLL(Conversation conversation, Boolean bool, PreloadScene scene) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        return !LIZIZ;
                    }

                    @Override // X.AbstractC1715550udS
                    public final Boolean LIZJ(Conversation conversation, Boolean bool, PreloadScene scene) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                            return null;
                        }
                        LIZIZ = true;
                        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                        if (xrtcProxy != null) {
                            xrtcProxy.LJJJJI(1, null, AFLambdaS392S0000000_34.get$arr$(251));
                        } else {
                            IMLog.i("RtcChatCallHelper", "checkShowChatCallEntrance rtcProxy null");
                        }
                        return Boolean.TRUE;
                    }
                };
            }

            @Override // X.InterfaceC1722610uoq
            public final C396920FaZ LJJJJZ() {
                return new C396920FaZ();
            }

            @Override // X.InterfaceC1722610uoq
            public final CallingInviteFiendPureFragment LJJJLL() {
                return new CallingInviteFiendPureFragment();
            }

            @Override // X.InterfaceC1722610uoq
            public final CallingInviteFiendLandScapeFragmentV2 LJJJZ() {
                return new CallingInviteFiendLandScapeFragmentV2();
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJII() {
                return XrtcProxyServiceImpl.LJJIJ().LJII();
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJIIIZ() {
                return XrtcProxyServiceImpl.LJJIJ().LJIIIZ();
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean isInAvCall() {
                IXrtcProxyService iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ();
                if (iXrtcProxyServiceLJJIJ != null && iXrtcProxyServiceLJJIJ.isInAvCall()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJIIIIZZ() {
                IIMXRtcProxy xrtcProxy;
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && xrtcProxy.LJIIIIZZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJJJ() {
                Hive.INSTANCE.getClass();
                IXrtcAbService iXrtcAbService = (IXrtcAbService) Hive.LIZIZ(IXrtcAbService.class);
                if (iXrtcAbService != null) {
                    return iXrtcAbService.LIZ();
                }
                return false;
            }

            @Override // X.InterfaceC1722610uoq
            public final int LJIIL() {
                IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy == null) {
                    return 0;
                }
                xrtcProxy.LJIIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupVideoLimit: roomId: ");
                sb.append(100);
                IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
                return 100;
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJIILIIL() {
                IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy == null) {
                    return false;
                }
                xrtcProxy.LJIILIIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getVideoButtonVisible: roomId: ");
                sb.append(true);
                IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
                return true;
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJJIJLIJ(Fragment fragment) {
                if (fragment == null) {
                    return false;
                }
                return fragment instanceof CallingInviteFiendBottomSheetFragmentV2;
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJJJJ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "//im/invoke_voip", false, 2, (Object) null);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJLZIJ(long j) {
                EventBus.getDefault().post(new C1722590uoo(j));
            }

            @Override // X.InterfaceC1722610uoq
            public final RtcChatCallHelper.CallingCheckParams LJJL(SessionInfo sessionInfo) {
                RtcChatCallHelper.CallingCheckParams.Companion.getClass();
                return C1733870v70.LIZ(sessionInfo);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJIIJ(HashMap<String, String> dict, Function1<Object, Unit> onResult) {
                Intrinsics.checkNotNullParameter(dict, "dict");
                Intrinsics.checkNotNullParameter(onResult, "onResult");
                XrtcProxyServiceImpl.LJJIJ().LJIIJ(dict, onResult);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJIILL(int i, boolean z) {
                IIMXRtcProxy xrtcProxy;
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
                    xrtcProxy.LJIILL(i, z);
                }
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJIJL(Context context, JumpRingToneParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (context == null) {
                    return;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//setting/chat");
                smartRouteBuildRoute.withParam("jump_to_ring_tone_set_param", params);
                smartRouteBuildRoute.open();
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJJLI(long j, List imUidList) {
                Intrinsics.checkNotNullParameter(imUidList, "imUidList");
                RtcChatCallHelper.LJFF(j, imUidList, null, "inner_push", "friend_online_call_remind", null);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJJI(Context context, JumpRingToneParams params) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(params, "params");
                Hive.INSTANCE.getClass();
                IXrRingToneService iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class);
                if (iXrRingToneService != null) {
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    iXrRingToneService.LIZJ(fragmentActivity, params, true);
                }
            }

            @Override // X.InterfaceC1722610uoq
            public final CallingInviteFriendAdapterV2 LJJJJIZL(LifecycleOwner owner, InterfaceC396580Fa1 interfaceC396580Fa1) {
                String string;
                int iIntValue;
                IIMXRtcProxy xrtcProxy;
                Integer numLJJII;
                Bundle bundle;
                Intrinsics.checkNotNullParameter(owner, "owner");
                EnterRelationParams enterRelationParams = (EnterRelationParams) interfaceC396580Fa1;
                if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null) {
                    string = bundle.getString("calling_id");
                } else {
                    string = null;
                }
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && (numLJJII = xrtcProxy.LJJII(string)) != null) {
                    iIntValue = numLJJII.intValue();
                } else {
                    iIntValue = 6;
                }
                return new CallingInviteFriendAdapterV2(owner, iIntValue - 1, enterRelationParams);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJIILLIIL(String str, Long l, boolean z) {
                XrtcProxyServiceImpl.LJJIJ().LJIILLIIL(str, l, z);
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJJJI(String str, String str2, String str3) {
                return RtcChatCallHelper.LIZ(str, str2, str3);
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJJJJJL(String str, String str2, String str3) {
                return RtcChatCallHelper.LIZJ(str, str2, str3);
            }

            @Override // X.InterfaceC1722610uoq
            public final boolean LJJIJIIJI(String schema, String str, String str2) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                VoipSchema.Companion.getClass();
                return C1837840xoh.LIZ(schema, str, str2);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJIJIIJIL(InterfaceC1705040uMV interfaceC1705040uMV, int i, final Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                RtcChatCallHelper.LIZLLL((SessionInfo) interfaceC1705040uMV, i, new com.ss.android.ugc.aweme.im.service.callbacks.Callback() { // from class: X.038Q
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) {
                        Function1<Boolean, Unit> function1 = callback;
                        Intrinsics.checkNotNull(obj);
                        function1.invoke(obj);
                    }
                });
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJJJZI(StartIMSingleCallParams startIMSingleCallParams, InterfaceC1722510uog interfaceC1722510uog, Function2 function2) {
                Intrinsics.checkNotNullParameter(startIMSingleCallParams, "startIMSingleCallParams");
                RtcChatCallHelper.LJIIIZ(startIMSingleCallParams, (RtcChatCallHelper.CallingCheckParams) interfaceC1722510uog, function2);
            }

            @Override // X.InterfaceC1722610uoq
            public final C1726120uuV LJJIL(String conversationId, FragmentActivity activity, LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                return new C1726120uuV(conversationId, activity, lifecycleOwner);
            }

            @Override // X.InterfaceC1722610uoq
            public final void LJJIIZI(Long l, long j, StartIMGroupFeedShareParams startIMGroupFeedShareParams, String clickFrom, Function1 callback) {
                IIMXRtcProxy xrtcProxy;
                Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("selectAndInvokeGroupCall: roomId:");
                sb.append(l);
                sb.append(", conversationId:");
                sb.append(j);
                IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
                    xrtcProxy.LJJIIZI(l, j, startIMGroupFeedShareParams, clickFrom, callback);
                }
            }

            @Override // X.InterfaceC1722610uoq
            public final void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement traceInfo, JsonElement callInfo, JsonElement individual) {
                IIMXRtcProxy xrtcProxy;
                Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
                Intrinsics.checkNotNullParameter(callInfo, "callInfo");
                Intrinsics.checkNotNullParameter(individual, "individual");
                if (PlatformAbility.LIZIZ.getAccount().LJI()) {
                    IMLog.e("XrtcAwemeServiceAbilityImpl", "oversea user ban handleVoipCmd");
                    return;
                }
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null) {
                    xrtcProxy = proxy.getXrtcProxy();
                } else {
                    xrtcProxy = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RtcChatCallHelper, handleVoipCmd, roomId=");
                sb.append(j);
                sb.append(", sequenceId=");
                sb.append(j2);
                sb.append(", rtcProxy=");
                sb.append(xrtcProxy);
                IMLog.LIZIZ("XRTC_IM_CMD", StringBuilderCache.release(sb));
                if (xrtcProxy == null) {
                    return;
                }
                xrtcProxy.handleVoipCmd(j, j2, j3, j4, i, z, j5, traceInfo, callInfo, individual);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        PlatformAbility.LIZIZ.LIZ().Xe();
        return new InterfaceC20554715Ok() { // from class: X.15iy
            @Override // X.InterfaceC20554715Ok
            public final boolean LIZIZ() {
                return MuteModeService.LIZIZ.LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        return new C1I4U(serialExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return new C1I4U(iOExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return (C1IJX) DiamondUserPortraitSetting.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return (C1IJX) DiamondUserPortraitSetting.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Integer.valueOf(FeedHighPerfModeExp.LIZ().getDegradeLimitPosition());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Integer.valueOf(FeedHighPerfModeExp.LIZ().getDegradeMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(FeedHighPerfModeExp.LIZ().getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(FeedHighPerfModeExp.LIZ().getEnableAllVV());
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ArraysKt___ArraysKt.toHashSet(FeedHighPerfModeExp.LIZ().getHighPerfModuleBlackList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ArraysKt___ArraysKt.toHashSet(FeedHighPerfModeExp.LIZ().getHighPerfModuleWhiteList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(FeedHighPerfModeExp.LIZ().getJustFirstFetch());
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Integer.valueOf(SearchThreadPriorityExperiment.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Integer.valueOf(SearchThreadPriorityExperiment.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return SettingsManager.getInstance().getStringValue("im_un_read_group_owner_msg_fallback_setting", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        TrafficErrorManager trafficErrorManager = TrafficErrorManager.LIZ;
        return new C2220321BoR(TrafficErrorManager.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return new C637302Tw("search_feedback_tips", new C1IQU());
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return (C2382161I6x) AlbumAutoFilmLoadingUiConfig.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return (C2382161I6x) AlbumAutoFilmLoadingUiConfig.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        return new C1I4U(serialExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return new C1I4U(iOExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AnchorExplainCardContextService", "on explain card create");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AnchorExplainCardContextService", "on explain card start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C268930AZc.LIZJ("AnchorExplainCardContextService", "on explain card destroy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "storage_clean_by_available_storage_client", ClientExpManager.storage_clean_by_available_storage_client()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        DBCostReportConfig dBCostReportConfig = (DBCostReportConfig) SettingsManager.getInstance().getValueSafely("im_sdk_db_cost_event_need_stack_settings", DBCostReportConfig.class, DbCostMonitorNeedStackTagWhiteListInternal.DEFAULT);
        if (dBCostReportConfig == null) {
            return DbCostMonitorNeedStackTagWhiteListInternal.INSTANCE.getDEFAULT();
        }
        return dBCostReportConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        DBCostReportConfig dBCostReportConfig = (DBCostReportConfig) SettingsManager.getInstance().getValueSafely("im_sdk_db_report_config", DBCostReportConfig.class, IMSdkDBReportSettings.DEFAULT);
        if (dBCostReportConfig == null) {
            return IMSdkDBReportSettings.INSTANCE.getDEFAULT();
        }
        return dBCostReportConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        int iLIZJ = C818850VxY.LIZ.LIZ().LIZ().LIZJ();
        if (iLIZJ != 2) {
            if (iLIZJ != 3) {
                return null;
            }
            return C2371171HlA.LJ;
        }
        return C2371181HlB.LJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        String strLIZ = ((C2376581Htt) NewUserAgeConfirmSetting.LIZIZ.getValue()).LIZ();
        if (strLIZ == null) {
            return "已满 14 岁";
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        String strLIZIZ = ((C2376581Htt) NewUserAgeConfirmSetting.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            return "根据相关法律法规要求，未成年人使用互联网服务应征得监护人同意及提供身份认证";
        }
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        String strLIZJ = ((C2376581Htt) NewUserAgeConfirmSetting.LIZIZ.getValue()).LIZJ();
        if (strLIZJ == null) {
            return "认证不成功";
        }
        return strLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        String strLIZLLL = ((C2376581Htt) NewUserAgeConfirmSetting.LIZIZ.getValue()).LIZLLL();
        if (strLIZLLL == null) {
            return "未满 14 岁";
        }
        return strLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        String strLJ = ((C2376581Htt) NewUserAgeConfirmSetting.LIZIZ.getValue()).LJ();
        if (strLJ == null) {
            return "请确认是否满14岁";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2376581Htt c2376581Htt = NewUserAgeConfirmSetting.LIZ;
        C2376581Htt c2376581Htt2 = (C2376581Htt) aBManager.getValueSafely(true, "nonage_verify_pop_config", 31744, C2376581Htt.class, c2376581Htt);
        if (c2376581Htt2 == null) {
            C2376581Htt c2376581Htt3 = NewUserAgeConfirmSetting.LIZ;
            return c2376581Htt;
        }
        return c2376581Htt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareRecommendTextSettings.ShareRecommendTextConfig shareRecommendTextConfig = ShareRecommendTextSettings.LIZ;
        ShareRecommendTextSettings.ShareRecommendTextConfig shareRecommendTextConfig2 = (ShareRecommendTextSettings.ShareRecommendTextConfig) settingsManager.getValueSafely("afd_share_recommend_text_config", ShareRecommendTextSettings.ShareRecommendTextConfig.class, shareRecommendTextConfig);
        if (shareRecommendTextConfig2 == null) {
            ShareRecommendTextSettings.ShareRecommendTextConfig shareRecommendTextConfig3 = ShareRecommendTextSettings.LIZ;
            return shareRecommendTextConfig;
        }
        return shareRecommendTextConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1IJX c1ijx = DiamondUserPortraitSetting.LIZ;
        C1IJX c1ijx2 = (C1IJX) settingsManager.getValueSafely("diamond_user_portrait_config", C1IJX.class, c1ijx);
        if (c1ijx2 == null) {
            C1IJX c1ijx3 = DiamondUserPortraitSetting.LIZ;
            return c1ijx;
        }
        return c1ijx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z = true;
        if (((C2370421Hjx) C2HotLaunchFakeQuitRefreshExp.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Double.valueOf(((C2370421Hjx) C2HotLaunchFakeQuitRefreshExp.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2370421Hjx c2370421Hjx = C2HotLaunchFakeQuitRefreshExp.LIZ;
        C2370421Hjx c2370421Hjx2 = (C2370421Hjx) aBManager.getValueSafely(true, "c2_hot_launch_fake_quit_refresh_exp", 31744, C2370421Hjx.class, c2370421Hjx);
        if (c2370421Hjx2 == null) {
            C2370421Hjx c2370421Hjx3 = C2HotLaunchFakeQuitRefreshExp.LIZ;
            return c2370421Hjx;
        }
        return c2370421Hjx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z = true;
        if (((C2370431Hjy) C2HotLaunchRefreshExp.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Double.valueOf(((C2370431Hjy) C2HotLaunchRefreshExp.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2370431Hjy c2370431Hjy = C2HotLaunchRefreshExp.LIZ;
        C2370431Hjy c2370431Hjy2 = (C2370431Hjy) aBManager.getValueSafely(true, "c2_hot_launch_refresh_exp", 31744, C2370431Hjy.class, c2370431Hjy);
        if (c2370431Hjy2 == null) {
            C2370431Hjy c2370431Hjy3 = C2HotLaunchRefreshExp.LIZ;
            return c2370431Hjy;
        }
        return c2370431Hjy2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z = true;
        if (((C2387441IRf) C2TabChangeRefreshExp.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Double.valueOf(((C2387441IRf) C2TabChangeRefreshExp.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2387441IRf c2387441IRf = C2TabChangeRefreshExp.LIZ;
        C2387441IRf c2387441IRf2 = (C2387441IRf) aBManager.getValueSafely(true, "c2_tab_change_refresh_exp", 31744, C2387441IRf.class, c2387441IRf);
        if (c2387441IRf2 == null) {
            C2387441IRf c2387441IRf3 = C2TabChangeRefreshExp.LIZ;
            return c2387441IRf;
        }
        return c2387441IRf2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            return iExternalService.closeFriendsExternalService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            return iExternalService.closeFriendsExternalService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            return iExternalService.closeFriendsExternalService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            return iExternalService.closeFriendsExternalService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            return iExternalService.closeFriendsExternalService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FeedAnchorDegradeConfig feedAnchorDegradeConfig = (FeedAnchorDegradeConfig) ABManager.getInstance().getValueSafely(true, "aweme_feed_anchor_enable_exp", 31744, FeedAnchorDegradeConfig.class, AwemeFeedAnchorEnabledExp.LIZ);
        if (feedAnchorDegradeConfig == null) {
            return new FeedAnchorDegradeConfig();
        }
        return feedAnchorDegradeConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        FeedAnchorDegradeConfig feedAnchorDegradeConfig = AwemeFeedAnchorEnabledExp.LIZ;
        return ArraysKt___ArraysKt.toHashSet(((FeedAnchorDegradeConfig) AwemeFeedAnchorEnabledExp.LIZIZ.getValue()).getEnabledAnchors());
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ArraysKt___ArraysKt.toHashSet(((BizDegradeModuleConfig) AwemeQuickModuleDegradeExp.LIZIZ.getValue()).getAnchorDegradeModules());
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ArraysKt___ArraysKt.toHashSet(((BizDegradeModuleConfig) AwemeQuickModuleDegradeExp.LIZIZ.getValue()).getBottomActionDegradeModules());
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return ArraysKt___ArraysKt.toHashSet(((BizDegradeModuleConfig) AwemeQuickModuleDegradeExp.LIZIZ.getValue()).getBottomBarDegradeModules());
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        BizDegradeModuleConfig bizDegradeModuleConfig = (BizDegradeModuleConfig) ABManager.getInstance().getValueSafely(true, "aweme_module_degrade_exp", 31744, BizDegradeModuleConfig.class, AwemeQuickModuleDegradeExp.LIZ);
        if (bizDegradeModuleConfig == null) {
            return new BizDegradeModuleConfig();
        }
        return bizDegradeModuleConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z;
        if (SearchThreadPriorityExperiment.LIZ().LIZLLL() != SearchThreadPriorityExperiment.LIZ.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z;
        if (SearchThreadPriorityExperiment.LIZ().LJ() != SearchThreadPriorityExperiment.LIZ.LJ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2371531Hlk c2371531Hlk = SearchThreadPriorityExperiment.LIZ;
        C2371531Hlk c2371531Hlk2 = (C2371531Hlk) aBManager.getValueSafely(true, "search_thread_priority_exp", 31744, C2371531Hlk.class, c2371531Hlk);
        if (c2371531Hlk2 == null) {
            C2371531Hlk c2371531Hlk3 = SearchThreadPriorityExperiment.LIZ;
            return c2371531Hlk;
        }
        return c2371531Hlk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C1276530jDM c1276530jDM = LowInteractiveDex2OatPythiaAB.LIZ;
        C1276530jDM c1276530jDM2 = (C1276530jDM) aBManager.getValueSafely(true, "low_interactive_dex2oat_pythia_ab", 31744, C1276530jDM.class, c1276530jDM);
        if (c1276530jDM2 == null) {
            C1276530jDM c1276530jDM3 = LowInteractiveDex2OatPythiaAB.LIZ;
            return c1276530jDM;
        }
        return c1276530jDM2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C1IB5 c1ib5 = LowInteractiveParamAB.LIZ;
        C1IB5 c1ib52 = (C1IB5) aBManager.getValueSafely(true, "low_interactive_param_ab", 31744, C1IB5.class, c1ib5);
        if (c1ib52 == null) {
            C1IB5 c1ib53 = LowInteractiveParamAB.LIZ;
            return c1ib5;
        }
        return c1ib52;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return (C1IRY) ABManager.getInstance().getValueSafely(true, "gc_detail_info_signal", 31744, C1IRY.class, GcDetailInfoSignalAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2385331IJc c2385331IJc = SearchImageShrinkExperiment.LIZ;
        C2385331IJc c2385331IJc2 = (C2385331IJc) aBManager.getValueSafely(true, "image_shrink_config", 31744, C2385331IJc.class, c2385331IJc);
        if (c2385331IJc2 == null) {
            C2385331IJc c2385331IJc3 = SearchImageShrinkExperiment.LIZ;
            return c2385331IJc;
        }
        return c2385331IJc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        BAudioKitADMConfig bAudioKitADMConfig = new BAudioKitADMConfig();
        bAudioKitADMConfig.context = AppContextManager.INSTANCE.getApplicationContext();
        bAudioKitADMConfig.setCaptureConfig(new BAudioKitADMConfig.BAudioKitCaptureConfig());
        bAudioKitADMConfig.setPlaybackConfig(new BAudioKitADMConfig.BAudioKitPlaybackConfig());
        return bAudioKitADMConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        BAudioKitAudioInputStreamConfig bAudioKitAudioInputStreamConfig = new BAudioKitAudioInputStreamConfig();
        BAudioKitAudioEncodeConfig bAudioKitAudioEncodeConfig = bAudioKitAudioInputStreamConfig.outputFormat;
        bAudioKitAudioEncodeConfig.codecType = BAudioKitAudioCodecType.AAC;
        bAudioKitAudioEncodeConfig.channelNumber = BAudioKitChannelNumber.CHANNEL_MONO;
        bAudioKitAudioEncodeConfig.sampleRate = BAudioKitSampleRate.SAMPLE_RATE_44100;
        bAudioKitAudioEncodeConfig.bitrateBps = 96000;
        return bAudioKitAudioInputStreamConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        BAudioKitAudioInputStreamConfig bAudioKitAudioInputStreamConfig = new BAudioKitAudioInputStreamConfig();
        BAudioKitAudioEncodeConfig bAudioKitAudioEncodeConfig = bAudioKitAudioInputStreamConfig.outputFormat;
        bAudioKitAudioEncodeConfig.codecType = BAudioKitAudioCodecType.RAW;
        bAudioKitAudioEncodeConfig.channelNumber = BAudioKitChannelNumber.CHANNEL_MONO;
        bAudioKitAudioEncodeConfig.sampleRate = BAudioKitSampleRate.SAMPLE_RATE_44100;
        bAudioKitAudioEncodeConfig.bitrateBps = 96000;
        return bAudioKitAudioInputStreamConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z;
        if (IMUnReadGroupOwnerMsgOptFallback.INSTANCE.getFALLBACK_KEY().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2382181I6z c2382181I6z = ImLogInstanceSetting.LIZ;
        C2382181I6z c2382181I6z2 = (C2382181I6z) settingsManager.getValueSafely("im_log_instance_config", C2382181I6z.class, c2382181I6z);
        if (c2382181I6z2 == null) {
            C2382181I6z c2382181I6z3 = ImLogInstanceSetting.LIZ;
            return c2382181I6z;
        }
        return c2382181I6z2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C1I1T c1i1t = ExitReasonAB.LIZ;
        C1I1T c1i1t2 = (C1I1T) aBManager.getValueSafely(true, "exit_reason_config", 31744, C1I1T.class, c1i1t);
        if (c1i1t2 == null) {
            C1I1T c1i1t3 = ExitReasonAB.LIZ;
            return c1i1t;
        }
        return c1i1t2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return (C2387421IRd) ABManager.getInstance().getValueSafely(true, "gc_watcher_forest_ab", 31744, C2387421IRd.class, ForestWatcherAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "post_page_enable_use_new_preview_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z = false;
        if (SearchMaskMobConfig.LIZIZ() && SearchMaskMobConfig.LJFF().LJFF() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z = false;
        if (SearchMaskMobConfig.LIZIZ() && SearchMaskMobConfig.LJFF().LJFF() != 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C1ILZ c1ilz = SearchMaskMobConfig.LIZIZ;
        C1ILZ c1ilz2 = (C1ILZ) aBManager.getValueSafely(true, "search_mask_mob_config", 31744, C1ILZ.class, c1ilz);
        if (c1ilz2 == null) {
            List<String> list = SearchMaskMobConfig.LIZ;
            return c1ilz;
        }
        return c1ilz2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(((C1IQU) ((C637302Tw) SearchFeedbackTips.LIZ.getValue()).value()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2382161I6x c2382161I6x = AlbumAutoFilmLoadingUiConfig.LIZ;
        C2382161I6x c2382161I6x2 = (C2382161I6x) settingsManager.getValueSafely("tools_album_auto_film_loading_ui_config", C2382161I6x.class, c2382161I6x);
        if (c2382161I6x2 == null) {
            C2382161I6x c2382161I6x3 = AlbumAutoFilmLoadingUiConfig.LIZ;
            return c2382161I6x;
        }
        return c2382161I6x2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        ABManager aBManager = ABManager.getInstance();
        C2370501Hk5 c2370501Hk5 = HpVideoTopShadowConfig.LIZJ;
        C2370501Hk5 c2370501Hk52 = (C2370501Hk5) aBManager.getValueSafely(true, "hp_video_top_shadow_config", 31744, C2370501Hk5.class, c2370501Hk5);
        if (c2370501Hk52 != null) {
            return c2370501Hk52;
        }
        return c2370501Hk5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02ET
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_boot_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_boot_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02EU
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "player_jato_main_activity_start_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_main_activity_start_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ;
        C14PS c14ps = (C14PS) PlayerJatoExp.LIZ.getValue();
        if (c14ps != null && (c1gmkLIZ = c14ps.LIZ()) != null && c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZIZ;
        C14PS c14ps = (C14PS) PlayerJatoExp.LIZ.getValue();
        if (c14ps != null && (c1gmkLIZIZ = c14ps.LIZIZ()) != null && c1gmkLIZIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02EX
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_receiver_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_receiver_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02Ea
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_start_activity_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_start_activity_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02Eb
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_start_service_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_start_service_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02EW
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_pager_scroll_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_pager_scroll_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C1GMK c1gmkLIZ = C1GML.LIZ(new C02ER() { // from class: X.02Ec
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "keva_player_jato_view_scroll_config";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Long abValue() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_view_scroll_config", 31744, 0L));
            }
        }.getValue().longValue());
        if (c1gmkLIZ.LJII()) {
            PlayerJatoHelper.INSTANCE.onJatoBoostConfig(c1gmkLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Long.valueOf(((DonationFrequencyController.Config) DonationFrequencyController.LIZIZ.getValue()).getFirstStageFrequencyLimit());
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Long.valueOf(((DonationFrequencyController.Config) DonationFrequencyController.LIZIZ.getValue()).getFirstStageInterval());
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Boolean.valueOf(((DonationFrequencyController.Config) DonationFrequencyController.LIZIZ.getValue()).getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Long.valueOf(((DonationFrequencyController.Config) DonationFrequencyController.LIZIZ.getValue()).getSecondStageFrequencyLimit());
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return Long.valueOf(((DonationFrequencyController.Config) DonationFrequencyController.LIZIZ.getValue()).getSecondStageInterval());
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        JSONObject navigtionBarConfig = CustomNavigtionBarConfigHelper.INSTANCE.getNavigtionBarConfig();
        if (navigtionBarConfig != null) {
            return navigtionBarConfig.optJSONObject("mpIds");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        JSONObject navigtionBarConfig = CustomNavigtionBarConfigHelper.INSTANCE.getNavigtionBarConfig();
        if (navigtionBarConfig != null) {
            return navigtionBarConfig.optJSONObject("mpScenes");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        JSONObject customNavigtionBarConfig = CustomNavigtionBarConfigHelper.INSTANCE.getCustomNavigtionBarConfig();
        if (customNavigtionBarConfig != null) {
            return customNavigtionBarConfig.optJSONObject("common");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        JSONObject customNavigtionBarConfig = CustomNavigtionBarConfigHelper.INSTANCE.getCustomNavigtionBarConfig();
        if (customNavigtionBarConfig != null) {
            return Integer.valueOf(customNavigtionBarConfig.optInt("priority"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        String strLIZJ = SearchThreadPriorityExperiment.LIZ().LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            return StringsKt__StringsKt.split$default((CharSequence) SearchThreadPriorityExperiment.LIZ().LIZJ(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        C2396861IlV c2396861IlV;
        try {
            c2396861IlV = (C2396861IlV) SettingsManager.getInstance().getValueSafely("im_group_chat_incentive_msg_card_config", C2396861IlV.class, IMIncentiveCardSettings.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.set1.IMIncentiveCardSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        if (c2396861IlV == null) {
            return IMIncentiveCardSettings.LIZ;
        }
        return c2396861IlV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        try {
            ABManager aBManager = ABManager.getInstance();
            JingXuanAppLogForceFlushConfig jingXuanAppLogForceFlushConfig = JingXuanAppLogForceFlushExp.LIZ;
            JingXuanAppLogForceFlushConfig jingXuanAppLogForceFlushConfig2 = (JingXuanAppLogForceFlushConfig) aBManager.getValueSafely(true, "ml_video_app_log_force_flush_enable", 31744, JingXuanAppLogForceFlushConfig.class, jingXuanAppLogForceFlushConfig);
            if (jingXuanAppLogForceFlushConfig2 == null) {
                JingXuanAppLogForceFlushConfig jingXuanAppLogForceFlushConfig3 = JingXuanAppLogForceFlushExp.LIZ;
                return jingXuanAppLogForceFlushConfig;
            }
            return jingXuanAppLogForceFlushConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ex.jin1.JingXuanAppLogForceFlushExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            JingXuanAppLogForceFlushConfig jingXuanAppLogForceFlushConfig4 = JingXuanAppLogForceFlushExp.LIZ;
            return JingXuanAppLogForceFlushExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        boolean z;
        if (SearchFeedbackTips.LIZ() && ((C1IQU) ((C637302Tw) SearchFeedbackTips.LIZ.getValue()).value()).LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        DonationFrequencyController.Config config = (DonationFrequencyController.Config) ABManager.getInstance().getValueSafely(true, "xiaoyi_opt_frequency_control", 31744, DonationFrequencyController.Config.class, DonationFrequencyController.LIZ);
        if (config == null) {
            return new DonationFrequencyController.Config(false, 172800000L, 86400000L, 604800000L, 172800000L);
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        CustomNavigtionBarConfigHelper customNavigtionBarConfigHelper = CustomNavigtionBarConfigHelper.INSTANCE;
        JSONObject navigtionBarConfig = customNavigtionBarConfigHelper.getNavigtionBarConfig();
        if (navigtionBarConfig != null && navigtionBarConfig.has("default")) {
            JSONObject navigtionBarConfig2 = customNavigtionBarConfigHelper.getNavigtionBarConfig();
            if (navigtionBarConfig2 != null) {
                return Integer.valueOf(navigtionBarConfig2.optInt("default"));
            }
            return null;
        }
        return 2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        try {
            return (C1IRX) SettingsManager.getInstance().getValueSafely("im_deeplink_white_list", C1IRX.class, IMRouteSettings.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.dee.IMRouteSettings$data$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get IMDeepLinkData failed, ");
            sb.append(Log.getStackTraceString(th));
            IMLog.LIZ(StringBuilderCache.release(sb));
            return new C1IRX(CollectionsKt__CollectionsKt.emptyList(), true, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_person_detail", "sky_eye", "vs_live", "top_recommend", "song_group_float_bar", "fans_group_dynamic_area", "create_new_group", "add_group_command", "game_station", "game_in_station", "creator_batch_management_invite", "red_packet_detail", "push_enter_chat", "share_web"}));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        Keva keva = ScreenInBurnManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("POSTION_$");
        sb.append(ScreenInBurnManager.LIZLLL);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L) + 1800000;
        long[] jArr = ScreenInBurnManager.LIZJ;
        int i = ScreenInBurnManager.LIZLLL;
        jArr[i] = jArr[i] + j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("POSTION_$");
        sb2.append(ScreenInBurnManager.LIZLLL);
        keva.storeLong(StringBuilderCache.release(sb2), j);
        int iLIZIZ = ScreenInBurnManager.LIZIZ();
        InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ = C2209831BUc.LJIIIZ();
        if (interfaceC2254961D7rLJIIIZ != null) {
            interfaceC2254961D7rLJIIIZ.lw0(iLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52) {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kEdit_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/combination-all.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kHSL_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/hsl.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kMaskTriangle_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/triangle.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kMaskHeart_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/heart.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kMaskCircle_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/circle.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kMaskRect_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/rect.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kMaskStar_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/star.zip"), TuplesKt.to(NLEImageSwigJNI.FixedResourceIds_kSmartImageMatting_get(), "https://tosv.byted.org/obj/nle/nleimage_embedded_resources/xt_brush_cutout_recognition.zip"));
    }
}
