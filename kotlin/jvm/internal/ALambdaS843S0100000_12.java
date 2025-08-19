package kotlin.jvm.internal;

import O.O;
import X.AbstractC524520Kat;
import X.C0FQE;
import X.C0G9K;
import X.C0G9M;
import X.C0I88;
import X.C0JX2;
import X.C0K54;
import X.C0K55;
import X.C0K9S;
import X.C0KJ3;
import X.C0KVA;
import X.C0KX1;
import X.C0L1B;
import X.C0LCN;
import X.C0LEE;
import X.C0LEP;
import X.C0LFF;
import X.C0LFR;
import X.C0LFS;
import X.C0LG2;
import X.C0LG6;
import X.C0LGA;
import X.C0LGG;
import X.C0LHN;
import X.C0LHO;
import X.C0LHX;
import X.C0R9T;
import X.C0SDQ;
import X.C0W6I;
import X.C0XAQ;
import X.C1277380jEj;
import X.C1311870k8M;
import X.C1373670lk2;
import X.C1374810lls;
import X.C1711860uXV;
import X.C1745020vOz;
import X.C1751090vYm;
import X.C1751110vYo;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1859830yOA;
import X.C1860610yPQ;
import X.C1861660yR7;
import X.C1861990yRe;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C1868270ybm;
import X.C19404610p7;
import X.C1G59;
import X.C20553215Nv;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C229100nm;
import X.C2317371Fga;
import X.C319960CZj;
import X.C407860FsD;
import X.C418110GKw;
import X.C422830GbG;
import X.C444680HPb;
import X.C499840JcB;
import X.C501040Je7;
import X.C501180JeL;
import X.C502030Jfi;
import X.C503960Jip;
import X.C504630Jju;
import X.C504990JkU;
import X.C505440JlD;
import X.C505950Jm2;
import X.C510500JtN;
import X.C524010Ka4;
import X.C524630Kb4;
import X.C525890Kd6;
import X.C525900Kd7;
import X.C526060KdN;
import X.C527610Kfs;
import X.C528780Khl;
import X.C528800Khn;
import X.C529970Kjg;
import X.C534330Kqi;
import X.C534620KrB;
import X.C534630KrC;
import X.C534660KrF;
import X.C534880Krb;
import X.C534890Krc;
import X.C534900Krd;
import X.C534910Kre;
import X.C534920Krf;
import X.C535900KtF;
import X.C536350Kty;
import X.C536610KuO;
import X.C537720KwB;
import X.C538300Kx7;
import X.C539090KyO;
import X.C539330Kym;
import X.C540860L2z;
import X.C543730LEa;
import X.C543820LEj;
import X.C544110LFm;
import X.C544140LFp;
import X.C544210LFw;
import X.C544440LGt;
import X.C544600LHj;
import X.C544770LIa;
import X.C544780LIb;
import X.C544890LIm;
import X.C550501yW;
import X.C567980M9h;
import X.C683860QlJ;
import X.C693502gU;
import X.C706770RhA;
import X.C709450RlU;
import X.C739390Ssg;
import X.C748080TFz;
import X.C755690Tds;
import X.C884030YfO;
import X.C947440aeZ;
import X.C948430agA;
import X.C971970bI8;
import X.C979510bUI;
import X.HandlerC285110Azi;
import X.InterfaceC1149120ftr;
import X.InterfaceC1512505pI;
import X.InterfaceC1745160vPD;
import X.InterfaceC21457118rO;
import X.InterfaceC524000Ka3;
import X.InterfaceC527700Kg1;
import X.InterfaceC528970Ki4;
import X.InterfaceC532020Kmz;
import X.InterfaceC532120Kn9;
import X.InterfaceC533870Kpy;
import X.InterfaceC534120KqN;
import X.InterfaceC541490L5k;
import X.InterfaceC672920QKx;
import X.InterfaceC679930Qey;
import Y.ACallableS399S0100000_12;
import Y.AContinuationS663S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bd.im.model.IReaderViewProxy;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment;
import com.bytedance.android.xr.ringtone.ui.select.page.viewholder.XrRingToneNormalViewHolder;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.classroom.classroom_base.tools.constant.ClassroomDirs;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.rifle.xbridge.utils.features.XPickVideosFeature;
import com.bytedance.ies.android.rifle.xbridge.utils.features.XTakeVideoFeature;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MaterialDownloadController;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.similaradvert.AdSimilarAdvertView;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter;
import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent;
import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2;
import com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3;
import com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi;
import com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2;
import com.ss.android.ugc.aweme.album.check.LocalVideoLegalChecker;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.closefriends.dialog.CloseFriendsExplanationPanel;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XFeFirstScreenMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XHideSearchLoading;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XJumpToHotSpotSubTabMethod;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBridgeCropActivity;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistTextEditActivity;
import com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult;
import com.ss.android.ugc.aweme.external.ability.OpenPhotoNextServiceImpl;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.fe.method.upload.VideoUploadFeature;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.homepage.experiment.BrightTextConfig;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processGuestResponse$2$1$1$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processGuestResponse$2$1$2$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileAbnormalFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileCannotOpenFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.business.publish.MsgPublishMonitor;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.creama.TopIMNavigationBarView;
import com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService;
import com.ss.android.ugc.aweme.im.document.proxy.DocumentProxyServiceImpl;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanActivity;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanViewModel;
import com.ss.android.ugc.aweme.im.filescan.model.EnterFileDownloadAndScanParams;
import com.ss.android.ugc.aweme.im.live.IMChatProxy;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBelongErrorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.SongGroupRefreshTask;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.UserActiveRefreshTask;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellSession;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchViewHolder;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.LineProgressBarView;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.ml.train.ByteNNVerifier;
import com.ss.android.ugc.aweme.motivate.ui.SearchAdMotivateActivity;
import com.ss.android.ugc.aweme.motivate.viewmodel.SearchAdMotivateViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.openability.CommonAbilityActivity;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.commonability.CommonCardMob;
import com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHtmlHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.manager.OneActionCheck;
import com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareRespHelper;
import com.ss.android.ugc.aweme.openplatform.share.ShareSDKFrom;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.ui.AuthCustomProfileActivity;
import com.ss.android.ugc.aweme.openplatform.utils.ChooseMediaHelper;
import com.ss.android.ugc.aweme.openplatform.utils.MediaContentHelper;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.ChooseAvatarMethod;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.HideNavigationBarRightButtonMethod;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.OpenJumpProfileMethod;
import com.ss.android.ugc.aweme.opensdk.OpenCameraActivity;
import com.ss.android.ugc.aweme.openshare.ShareToContactsActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.custom_view.PadGameSkyViewNew;
import com.ss.android.ugc.aweme.poi.content.photo.PoiPhotoBottomTabModule;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.search.component.ui.input.panel.v2.ShootExecutorV2;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.external.ISocialExpressService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate;
import com.ss.android.ugc.aweme.services.social.closefriends.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EnterFrom;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ui.WhoCanSeeMyLikeListActivity;
import com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity;
import com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.shootmode.social.SocialCameraModeComponent;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniCoverCompiler;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniPublishVideoCoverProducer;
import com.ss.android.ugc.aweme.shortvideo.ui.scan.VideoScanScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.PrivateListActivity;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.social.images.ImageJumpHelper;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.handler.EffectPicTaskHandler;
import com.ss.android.ugc.aweme.sticker.handler.EffectUGCDataHandler;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.task.SyntheticImageTask;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultGeneralFragment;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$4;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$5;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$6;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$7;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$8;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateMediaInfoHandler$searchList$2$9;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$10;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$11;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$12;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$13;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$14;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$15;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$16;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$17;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$18;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$19;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$4;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$5;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$6;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$7;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$8;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplatePOIInfoHandler$searchList$2$9;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$customMappingPath$2$1$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$searchList$2$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler$searchList$2$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$day$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$day$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$day$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$l$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$l$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$l$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$4;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$5;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$month$6;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$10;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$11;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$12;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$13;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$4;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$5;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$6;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$7;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$8;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$time$9;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$week$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$week$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$week$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$week$4;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$week$5;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$week$6;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$year$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$year$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateTimeInfoHandler$searchList$2$year$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$customMappingPath$2$1$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$searchList$2$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$searchList$2$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$2;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$3;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$4;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler$searchList$2$5;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import com.ss.android.ugc.dynamic.network.BaseResponse;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.ui.DynamicPublishActivity;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.exview.ExTextView;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.compile.StickerCompileComponent;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ALambdaS843S0100000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C499840JcB c499840JcB, int i) {
        super(0);
        this.$t = i;
        this.l0 = c499840JcB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C501040Je7 c501040Je7, int i) {
        super(0);
        this.$t = i;
        this.l0 = c501040Je7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C502030Jfi c502030Jfi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c502030Jfi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C0KX1 c0kx1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0kx1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C524010Ka4 c524010Ka4, int i) {
        super(0);
        this.$t = i;
        this.l0 = c524010Ka4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AbstractC524520Kat abstractC524520Kat, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC524520Kat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(InterfaceC528970Ki4 interfaceC528970Ki4, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC528970Ki4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C536610KuO c536610KuO, int i) {
        super(0);
        this.$t = i;
        this.l0 = c536610KuO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C538300Kx7 c538300Kx7, int i) {
        super(0);
        this.$t = i;
        this.l0 = c538300Kx7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C539330Kym c539330Kym, int i) {
        super(0);
        this.$t = i;
        this.l0 = c539330Kym;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C0LFF c0lff, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0lff;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C0LHN c0lhn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0lhn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C567980M9h c567980M9h, int i) {
        super(0);
        this.$t = i;
        this.l0 = c567980M9h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(InterfaceC672920QKx interfaceC672920QKx, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC672920QKx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C0R9T c0r9t, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0r9t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C0XAQ c0xaq, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0xaq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C1751090vYm c1751090vYm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1751090vYm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(C1751110vYo c1751110vYo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1751110vYo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FragmentManager fragmentManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(Task task, Task<Unit> task2) {
        super(0);
        this.$t = task2;
        this.l0 = task;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(TaskCompletionSource taskCompletionSource, TaskCompletionSource<Boolean> taskCompletionSource2) {
        super(0);
        this.$t = taskCompletionSource2;
        this.l0 = taskCompletionSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(NowCameraFragment nowCameraFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(WindowPrefetchJobKey windowPrefetchJobKey, WindowPrefetchJobKey<T> windowPrefetchJobKey2) {
        super(0);
        this.$t = windowPrefetchJobKey2;
        this.l0 = windowPrefetchJobKey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FullScreenOpenPanel fullScreenOpenPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = fullScreenOpenPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(LiveJsbAbilityContextXBridge3Impl liveJsbAbilityContextXBridge3Impl, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveJsbAbilityContextXBridge3Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XrRingToneBasePageFragment xrRingToneBasePageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrRingToneBasePageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XPickVideosFeature xPickVideosFeature, int i) {
        super(0);
        this.$t = i;
        this.l0 = xPickVideosFeature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MaterialDownloadController materialDownloadController, int i) {
        super(0);
        this.$t = i;
        this.l0 = materialDownloadController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(CompletionBlock completionBlock, CompletionBlock<Object> completionBlock2) {
        super(0);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Message message, int i) {
        super(0);
        this.$t = i;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l0 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IMGuessFacialFragment iMGuessFacialFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(NearbyC2RefreshHandler nearbyC2RefreshHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = nearbyC2RefreshHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IBDXBridgeContext iBDXBridgeContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBDXBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock completionBlock, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<C0K9S> completionBlock2) {
        super(0);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(JsonParseException jsonParseException, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsonParseException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AdSimilarAdvertView adSimilarAdvertView, int i) {
        super(0);
        this.$t = i;
        this.l0 = adSimilarAdvertView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lightningBottomRecordGuideActionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = albumLivePhotoLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi, int i) {
        super(0);
        this.$t = i;
        this.l0 = downgradeAlbumLivePhotoApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MediaCheckHelper mediaCheckHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaCheckHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(LyricChooseMusicFragment lyricChooseMusicFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = lyricChooseMusicFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XFeFirstScreenMethod xFeFirstScreenMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = xFeFirstScreenMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XHideSearchLoading xHideSearchLoading, int i) {
        super(0);
        this.$t = i;
        this.l0 = xHideSearchLoading;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XJumpToHotSpotSubTabMethod xJumpToHotSpotSubTabMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = xJumpToHotSpotSubTabMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(JSBridgeCropActivity jSBridgeCropActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSBridgeCropActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MusicPlaylistTextEditActivity musicPlaylistTextEditActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicPlaylistTextEditActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(RecordStickerAdaptComponent recordStickerAdaptComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = recordStickerAdaptComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(F2FFragmentV2 f2FFragmentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = f2FFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FavoritesListSubFragment favoritesListSubFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = favoritesListSubFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ImageChooseUploadActivity imageChooseUploadActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageChooseUploadActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(VideoUploadFeature videoUploadFeature, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoUploadFeature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(GeneralPostServiceImpl generalPostServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = generalPostServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(BrightTextConfig brightTextConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = brightTextConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(HotSpotDetailPageFragment hotSpotDetailPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = hotSpotDetailPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ShowImCameraAnimHelper showImCameraAnimHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = showImCameraAnimHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MemoryManagerImpl memoryManagerImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = memoryManagerImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FacialGameCellLogic facialGameCellLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = facialGameCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FacialResultCellLogic facialResultCellLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = facialResultCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IMFacialRequestViewModel iMFacialRequestViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMFacialRequestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FileAbnormalFragment fileAbnormalFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileAbnormalFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FileCannotOpenFragment fileCannotOpenFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileCannotOpenFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FileDownloadFragment fileDownloadFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileDownloadFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FilePreviewFragment filePreviewFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = filePreviewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MsgPublishPreviewFragment msgPublishPreviewFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = msgPublishPreviewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ChatRecoverMsgActivity chatRecoverMsgActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = chatRecoverMsgActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ImPictureSwitchCameraActivity imPictureSwitchCameraActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = imPictureSwitchCameraActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FileDownloadAndScanActivity fileDownloadAndScanActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileDownloadAndScanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FileDownloadAndScanViewModel fileDownloadAndScanViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileDownloadAndScanViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IMChatProxy iMChatProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMChatProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EffectPanelData effectPanelData, int i) {
        super(0);
        this.$t = i;
        this.l0 = effectPanelData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(FoldSessionListLogic foldSessionListLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = foldSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(LabelTabSessionListLogic labelTabSessionListLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = labelTabSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SessionListLogic sessionListLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = sessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SongGroupRefreshTask songGroupRefreshTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = songGroupRefreshTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(UserActiveRefreshTask userActiveRefreshTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = userActiveRefreshTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(WorkBenchCellSession workBenchCellSession, int i) {
        super(0);
        this.$t = i;
        this.l0 = workBenchCellSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(WorkBenchViewHolder workBenchViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = workBenchViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(WorkBenchConversationFragment workBenchConversationFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = workBenchConversationFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcAlbumComponent ecAlbumComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecAlbumComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcAssetDownloadComponent ecAssetDownloadComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecAssetDownloadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcAssetUploadComponent ecAssetUploadComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecAssetUploadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcPublishComponent ecPublishComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecPublishComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcAssetListScene ecAssetListScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecAssetListScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcAssetListSceneAdapter ecAssetListSceneAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecAssetListSceneAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EcAssetPreviewScene ecAssetPreviewScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecAssetPreviewScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ByteNNVerifier byteNNVerifier, int i) {
        super(0);
        this.$t = i;
        this.l0 = byteNNVerifier;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SearchAdMotivateActivity searchAdMotivateActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchAdMotivateActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CommonAbilityActivity commonAbilityActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonAbilityActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ProductionViewModel productionViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = productionViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CommonCardMob commonCardMob, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonCardMob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AuthIMMessageHandler authIMMessageHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = authIMMessageHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IMShareHtmlHandler iMShareHtmlHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMShareHtmlHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IMShareJoinGroupHandler iMShareJoinGroupHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMShareJoinGroupHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(OneActionCheck oneActionCheck, int i) {
        super(0);
        this.$t = i;
        this.l0 = oneActionCheck;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ShareDataWrapService shareDataWrapService, int i) {
        super(0);
        this.$t = i;
        this.l0 = shareDataWrapService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ShareRespHelper.ThirdShareError thirdShareError, int i) {
        super(0);
        this.$t = i;
        this.l0 = thirdShareError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(OpenShareResult openShareResult, int i) {
        super(0);
        this.$t = i;
        this.l0 = openShareResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AuthCustomProfileActivity authCustomProfileActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = authCustomProfileActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ChooseAvatarMethod chooseAvatarMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = chooseAvatarMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(HideNavigationBarRightButtonMethod hideNavigationBarRightButtonMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = hideNavigationBarRightButtonMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(OpenJumpProfileMethod openJumpProfileMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = openJumpProfileMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(OpenCameraActivity openCameraActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = openCameraActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ShareToContactsActivity shareToContactsActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = shareToContactsActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AVExternalServiceImpl aVExternalServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = aVExternalServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(PadGameSkyViewNew padGameSkyViewNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = padGameSkyViewNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(PoiPhotoBottomTabModule poiPhotoBottomTabModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = poiPhotoBottomTabModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(PoiImageEditingRootScene poiImageEditingRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = poiImageEditingRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CropActivity cropActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = cropActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IMRecognizeSenseRecordComponent iMRecognizeSenseRecordComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMRecognizeSenseRecordComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ShootExecutor shootExecutor, int i) {
        super(0);
        this.$t = i;
        this.l0 = shootExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ShootExecutorV2 shootExecutorV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = shootExecutorV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AsyncAVService asyncAVService, int i) {
        super(0);
        this.$t = i;
        this.l0 = asyncAVService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IExternalService iExternalService, int i) {
        super(0);
        this.$t = i;
        this.l0 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance, int i) {
        super(0);
        this.$t = i;
        this.l0 = saveVideoToLocalPublishEntrance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IComposerService iComposerService, int i) {
        super(0);
        this.$t = i;
        this.l0 = iComposerService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(InfiniIMShareModel infiniIMShareModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniIMShareModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(IAVInfoService.IGetInfoCallback iGetInfoCallback, IAVInfoService.IGetInfoCallback<List<MusicModel>> iGetInfoCallback2) {
        super(0);
        this.$t = iGetInfoCallback2;
        this.l0 = iGetInfoCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IAVProcessService.CompiledCallBack compiledCallBack, int i) {
        super(0);
        this.$t = i;
        this.l0 = compiledCallBack;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(IAVProcessService.ICommentCompileListener iCommentCompileListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = iCommentCompileListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(IAVProcessService.IProcessCallback iProcessCallback, IAVProcessService.IProcessCallback<Integer> iProcessCallback2) {
        super(0);
        this.$t = iProcessCallback2;
        this.l0 = iProcessCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(WhoCanSeeMyLikeListActivity whoCanSeeMyLikeListActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = whoCanSeeMyLikeListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(OpenPlatformShareRealActivity openPlatformShareRealActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = openPlatformShareRealActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SystemShareNewActivity systemShareNewActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = systemShareNewActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(AlbumPreMusicComponent albumPreMusicComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = albumPreMusicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(RecordRatioComponentV2 recordRatioComponentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = recordRatioComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SocialCameraModeComponent socialCameraModeComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = socialCameraModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(VideoRecordScene videoRecordScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoRecordScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniPublishVideoCoverProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(VideoScanScene videoScanScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoScanScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XBizEvent xBizEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = xBizEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ComposerServiceImpl composerServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = composerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(PrivateListActivity privateListActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = privateListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MusicVideoEditGenerator musicVideoEditGenerator, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicVideoEditGenerator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(BaseCameraComposerLauncher baseCameraComposerLauncher, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseCameraComposerLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EffectPicTaskHandler effectPicTaskHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = effectPicTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EffectUGCDataHandler effectUGCDataHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = effectUGCDataHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(StickerPropDetailFragment stickerPropDetailFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = stickerPropDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(HalfStickerPropDetailFragment halfStickerPropDetailFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = halfStickerPropDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SyntheticImageTask syntheticImageTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = syntheticImageTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(TeenHeaderDetailActivity teenHeaderDetailActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenHeaderDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(TeenSearchResultGeneralFragment teenSearchResultGeneralFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenSearchResultGeneralFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(SimpleImageTemplateComponent simpleImageTemplateComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = simpleImageTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateBaseCustomInfoProvider.LocationNetworkApi.LocationResponse locationResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = locationResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse locationResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = locationResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateMediaInfoHandler cKTemplateMediaInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cKTemplateMediaInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplatePOIInfoHandler cKTemplatePOIInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cKTemplatePOIInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateSocialInfoHandler cKTemplateSocialInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cKTemplateSocialInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateTimeInfoHandler cKTemplateTimeInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cKTemplateTimeInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateUserInfoHandler cKTemplateUserInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cKTemplateUserInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateWeatherInfoHandler.WeatherNetworkApi.WeatherResponse weatherResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = weatherResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateWeatherInfoHandler cKTemplateWeatherInfoHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cKTemplateWeatherInfoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(InfiniNextComponent infiniNextComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniNextComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(GoodsDetailDialogFragment goodsDetailDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsDetailDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ImCameraFragment imCameraFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = imCameraFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(BaseResponse baseResponse, BaseResponse<JsonObject> baseResponse2) {
        super(0);
        this.$t = baseResponse2;
        this.l0 = baseResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(DynamicVideoRecordActivity dynamicVideoRecordActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = dynamicVideoRecordActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = vEFileDownloadListenerWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(EditRootScene editRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = editRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(VEImagePublishEditPresenter vEImagePublishEditPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = vEImagePublishEditPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(KeyBoardToolbarScene keyBoardToolbarScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = keyBoardToolbarScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(StickerCompileComponent stickerCompileComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = stickerCompileComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(ObservableEmitter observableEmitter, ObservableEmitter<String> observableEmitter2) {
        super(0);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Map map, int i) {
        super(0);
        this.$t = i;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(Continuation continuation, Continuation<? super Unit> continuation2) {
        super(0);
        this.$t = continuation2;
        this.l0 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(Function0 function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(Function3 function3, Function3<? super String, ? super String, ? super Integer, Unit> function32) {
        super(0);
        this.$t = function32;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<Object> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS843S0100000_12(CancellableContinuation cancellableContinuation, CancellableContinuation<? super Boolean> cancellableContinuation2) {
        super(0);
        this.$t = cancellableContinuation2;
        this.l0 = cancellableContinuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS843S0100000_12 aLambdaS843S0100000_12) throws Throwable {
        throw ((Throwable) aLambdaS843S0100000_12.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS843S0100000_12 aLambdaS843S0100000_12) throws Throwable {
        throw ((Throwable) aLambdaS843S0100000_12.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS843S0100000_12 aLambdaS843S0100000_12) throws Throwable {
        throw ((Throwable) aLambdaS843S0100000_12.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (Function1) aLambdaS843S0100000_12.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (Map) aLambdaS843S0100000_12.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (Map) aLambdaS843S0100000_12.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function0) aLambdaS843S0100000_12.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        MemoryManagerImpl memoryManagerImpl = (MemoryManagerImpl) aLambdaS843S0100000_12.l0;
        return new C529970Kjg(memoryManagerImpl, memoryManagerImpl.LIZ, memoryManagerImpl.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C0K55.LIZ(((FacialGameCellLogic) aLambdaS843S0100000_12.l0).getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C0K54.LIZ(((FacialGameCellLogic) aLambdaS843S0100000_12.l0).getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C0K54.LIZ(((FacialResultCellLogic) aLambdaS843S0100000_12.l0).getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((IMFacialRequestViewModel) aLambdaS843S0100000_12.l0).a.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Integer.valueOf(((WindowPrefetchJobKey) aLambdaS843S0100000_12.l0).genHashCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ExtensionsKt.LIZLLL((CancellableContinuation) aLambdaS843S0100000_12.l0, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ExtensionsKt.LIZLLL((CancellableContinuation) aLambdaS843S0100000_12.l0, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((ChatRecoverMsgActivity) aLambdaS843S0100000_12.l0).f10554t);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((ChatRecoverMsgActivity) aLambdaS843S0100000_12.l0).f10554t);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (View) ((Function0) aLambdaS843S0100000_12.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Function0 function0 = (Function0) aLambdaS843S0100000_12.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Function0 function0 = (Function0) aLambdaS843S0100000_12.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ExTextView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.gd3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DmtTextView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.im7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (RemoteImageView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.im8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DmtTextView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.im_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (LinearLayout) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.ltu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DmtTextView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.si5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ExTextView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.sjr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (LinearLayout) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.uho);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (RecyclerView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.uii);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ProgressBar) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.ges);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DmtTextView) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.get);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ImTextTitleBar) ((FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0)._$_findCachedViewById(R.id.title_bar);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((FileDownloadAndScanViewModel) aLambdaS843S0100000_12.l0).el1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final IBDXBridgeContext iBDXBridgeContext = ((LiveJsbAbilityContextXBridge3Impl) aLambdaS843S0100000_12.l0).LIZ;
        return new Object(iBDXBridgeContext) { // from class: X.0KEO
            public final IBDXBridgeContext LIZ;

            {
                Intrinsics.checkNotNullParameter(iBDXBridgeContext, "xBridge3Context");
                this.LIZ = iBDXBridgeContext;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String message = ((Throwable) aLambdaS843S0100000_12.l0).getMessage();
        if (message == null) {
            return "";
        }
        return message;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((FoldSessionListLogic) aLambdaS843S0100000_12.l0).refreshUi();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return ((WorkBenchSessionInteract) aLambdaS843S0100000_12.l0).LJIJJLI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return ((WorkBenchSessionInteract) aLambdaS843S0100000_12.l0).LJIJJLI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        WorkBenchCellSession workBenchCellSession = ((WorkBenchViewHolder) aLambdaS843S0100000_12.l0).h;
        if (workBenchCellSession != null) {
            return workBenchCellSession.LJJJJZI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        WorkBenchCellSession workBenchCellSession = ((WorkBenchViewHolder) aLambdaS843S0100000_12.l0).h;
        if (workBenchCellSession != null) {
            return workBenchCellSession.LJJJJZI();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.dy6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.uyx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.uyy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.uyz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function0) aLambdaS843S0100000_12.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((EcAssetDownloadComponent) aLambdaS843S0100000_12.l0).cancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((EcAssetDownloadComponent) aLambdaS843S0100000_12.l0).u0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C501180JeL.LIZ("EcAssetUploadComponent [pause] success");
        ((EcAssetUploadComponent) aLambdaS843S0100000_12.l0).f11198m = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C501180JeL.LIZ("EcAssetUploadComponent [retry] success");
        ((EcAssetUploadComponent) aLambdaS843S0100000_12.l0).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return new LocalVideoLegalChecker(((EcPublishComponent) aLambdaS843S0100000_12.l0).d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.a5i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.agk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.agl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.agm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.agp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.agj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.agn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS843S0100000_12.l0, R.id.ago);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EcAssetListScene) aLambdaS843S0100000_12.l0).LLLILZ(), R.id.ag__res_0x7f0a07b6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJLLIL().GU();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJLIL().retry();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJLIL().cancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return LayoutInflater.from(((EcAssetListSceneAdapter) aLambdaS843S0100000_12.l0).o);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((ICloudAlbumPermissionCallback) aLambdaS843S0100000_12.l0).onSyncFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C0K55.LIZ((IMGuessFacialFragment) aLambdaS843S0100000_12.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CommonAbilityActivity commonAbilityActivity = (CommonAbilityActivity) aLambdaS843S0100000_12.l0;
        commonAbilityActivity.privacyPolicyDialog = null;
        commonAbilityActivity.initData();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        C544600LHj c544600LHj = ((ProductionViewModel) aLambdaS843S0100000_12.l0).c;
        if (c544600LHj == null || (str = c544600LHj.LIZLLL) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Long.valueOf(((CommonCardMob) aLambdaS843S0100000_12.l0).LIZ.LJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str = ((AuthIMMessageHandler) aLambdaS843S0100000_12.l0).LIZ.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String strLIZIZ = ((IMShareHtmlHandler) aLambdaS843S0100000_12.l0).LJIIIZ.LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        C544890LIm c544890LIm = ((C0LHN) aLambdaS843S0100000_12.l0).LIZLLL;
        if (c544890LIm == null || (str = c544890LIm.LJ) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Keva.getRepo(((OneActionCheck) aLambdaS843S0100000_12.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ChooseMediaHelper.LIZLLL((Activity) aLambdaS843S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ChooseMediaHelper.LJ((Activity) aLambdaS843S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        List<String> list = Utils.LIZ;
        return Utils.LJI(((ShareDataWrapService) aLambdaS843S0100000_12.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function1) aLambdaS843S0100000_12.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ChooseMediaHelper.LIZLLL((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ChooseMediaHelper.LJ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C535900KtF.LJ(((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).b, "ChooseAvatarDialog cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aLambdaS843S0100000_12.l0, 0, null, null, 6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final OpenCameraActivity openCameraActivity = (OpenCameraActivity) aLambdaS843S0100000_12.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LGn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                OpenCameraActivity openCameraActivity2 = openCameraActivity;
                openCameraActivity2.privacyPolicyDialog = null;
                openCameraActivity2.startRecordNew();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ShareToContactsActivity shareToContactsActivity = (ShareToContactsActivity) aLambdaS843S0100000_12.l0;
        shareToContactsActivity.privacyPolicyDialog = null;
        shareToContactsActivity.initData();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AVExternalServiceImpl) aLambdaS843S0100000_12.l0).LIZJ();
        return new OpenPhotoNextServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AVExternalServiceImpl) aLambdaS843S0100000_12.l0).LIZJ();
        return new ISocialExpressService() { // from class: X.0L4P
            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final Pair<Integer, Integer> getScreenSize() {
                C2317371Fga.LJIILJJIL.LIZ();
                Integer numValueOf = Integer.valueOf(C2382801I9j.LIZ);
                C2317371Fga.LJIILJJIL.LIZ();
                return new Pair<>(numValueOf, Integer.valueOf(C2382801I9j.LIZIZ));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final String getShootDir() {
                return C2268221DjV.LIZ().LIZ().getFileProvider().LJI("");
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final String generatePhotoPath(String creationId) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                String strLIZIZ = new C0KYC(creationId).LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                return strLIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final String generateRandomUploadFramePhotoPath(String creationId) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                String strLIZJ = new C0KYC(creationId).LIZJ();
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "generateRandomUploadFramePhotoPath(...)");
                return strLIZJ;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final Pair<String, String> getWenYueXinFontType(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String string = context.getString(R.string.__res_0x7f11083f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return TuplesKt.to(string, "934316");
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final void mobOnCloseFriendsEntryClicked(CloseFriendsMobParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String str = C1770500w45.LIZ;
                String from = params.getEnterFrom();
                Intrinsics.checkNotNullParameter(from, "from");
                C1770500w45.LIZ = from;
                C1770500w45.LIZJ = params.getEnterCloseFriendsMills();
                String str2 = C1771950w6Q.LIZ;
                String from2 = params.getEnterFrom();
                Intrinsics.checkNotNullParameter(from2, "from");
                C1771950w6Q.LIZIZ = from2;
                C1771950w6Q.LIZ = from2;
                long enterCloseFriendsMills = params.getEnterCloseFriendsMills();
                C1771950w6Q.LIZJ = true;
                C1771950w6Q.LIZLLL.LIZ = 0;
                C1771950w6Q.LJ = enterCloseFriendsMills;
                C1771950w6Q.LJFF = true;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final Observable<Intent> buildEnterEditPageIntent(FragmentActivity context, C0JXD c0jxd) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(null, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(null, "params");
                C0L4Q c0l4q = new C0L4Q() { // from class: X.0L4R
                };
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(null, "param");
                ShortVideoContext shortVideoContext = new ShortVideoContext(new CameraComponentModel());
                shortVideoContext.LJJJJZI(UUID.randomUUID().toString());
                String str = shortVideoContext.F;
                String strLIZIZ = new C0KYC(str).LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                c0l4q.LIZ = strLIZIZ;
                if (c0l4q.LIZIZ == null) {
                    Intrinsics.checkNotNullExpressionValue(new C0KYC(str).LIZJ(), "generateRandomUploadFramePhotoPath(...)");
                    throw null;
                }
                throw null;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final Object serviceGenerateVideoCover(String str, Bitmap.Config config, Continuation<? super Bitmap> continuation) {
                return C427970GjY.LIZ(str, config, continuation);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final String saveToSystemAlbumFile(String str, String str2, boolean z) {
                if (z) {
                    return C1893040zFj.LJFF(16, str, str2, true, false, null);
                }
                return C1893040zFj.LJFF(17, str, str2, false, false, null);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
            public final void jumpToImageEditingPage(Activity activity, String imageResourcesStr, String enterFrom, String shootWay, String str, String str2, String str3, User user, List<? extends AVChallenge> list, boolean z, boolean z2, String str4, int i, String str5, boolean z3, String str6, String str7) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(imageResourcesStr, "imageResourcesStr");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                new ImageJumpHelper().LIZIZ(activity, imageResourcesStr, enterFrom, shootWay, str, str2, str3, user, list, z, z2, str4, i, str5, z3, str6, str7);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AVExternalServiceImpl) aLambdaS843S0100000_12.l0).LIZJ();
        return new StoryServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CompletionBlock.DefaultImpls.onFailure$default((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS843S0100000_12.l0, -2, null, null, 6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CompletionBlock.DefaultImpls.onFailure$default((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS843S0100000_12.l0, -3, null, null, 6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((CropActivity) aLambdaS843S0100000_12.l0).H);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((CropActivity) aLambdaS843S0100000_12.l0).G);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((CropActivity) aLambdaS843S0100000_12.l0).G);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str = (String) ((Function0) aLambdaS843S0100000_12.l0).invoke();
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C0KJ3.LIZ((FragmentActivity) aLambdaS843S0100000_12.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((C0R9T) aLambdaS843S0100000_12.l0).LJIIIIZZ.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C0W6I c0w6i = new C0W6I();
        c0w6i.LJJ((WhoCanSeeMyLikeListActivity) aLambdaS843S0100000_12.l0);
        return c0w6i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str = (String) ((Function0) aLambdaS843S0100000_12.l0).invoke();
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (FrameLayout) ((OpenPlatformShareRealActivity) aLambdaS843S0100000_12.l0).findViewById(R.id.ez4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        OpenPlatformShareRealActivity openPlatformShareRealActivity = (OpenPlatformShareRealActivity) aLambdaS843S0100000_12.l0;
        openPlatformShareRealActivity.d = null;
        openPlatformShareRealActivity.Y3();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        OpenPlatformShareRealActivity openPlatformShareRealActivity = (OpenPlatformShareRealActivity) aLambdaS843S0100000_12.l0;
        openPlatformShareRealActivity.d = null;
        openPlatformShareRealActivity.Y3();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CreationDslKt.creation(new ALambdaS896S0100000_12((SocialCameraModeComponent) aLambdaS843S0100000_12.l0, 822));
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DuxImageView) ((PrivateListActivity) aLambdaS843S0100000_12.l0).findViewById(R.id.bj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Function1 function1 = (Function1) aLambdaS843S0100000_12.l0;
        if (function1 != null) {
            function1.invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Intent) aLambdaS843S0100000_12.l0).putExtra("extra_interact_area_silent_publish", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return EffectPlatformExtension.LIZIZ(((MusicVideoEditGenerator) aLambdaS843S0100000_12.l0).LIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Integer.valueOf(((BaseCameraComposerLauncher) aLambdaS843S0100000_12.l0).hashCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Continuation continuation = (Continuation) aLambdaS843S0100000_12.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return ((EffectUGCDataHandler) aLambdaS843S0100000_12.l0).f.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((StickerPropDetailFragment) aLambdaS843S0100000_12.l0).downloadSticker(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((IComposerService) aLambdaS843S0100000_12.l0).unRegisterFlowControlCallback("IMShootTogetherFlowControlCallback");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((C538300Kx7) aLambdaS843S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$35(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return ((Function0) aLambdaS843S0100000_12.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return ((C539330Kym) aLambdaS843S0100000_12.l0).getPhotoPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((TaskCompletionSource) aLambdaS843S0100000_12.l0).trySetResult(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity activity = ((ImCameraFragment) aLambdaS843S0100000_12.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return ((DynamicPublishActivity) aLambdaS843S0100000_12.l0).getIntent().getStringExtra("dynamic_publish_end_activity_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function0) aLambdaS843S0100000_12.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((DynamicVideoRecordActivity) aLambdaS843S0100000_12.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function0) aLambdaS843S0100000_12.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Long.valueOf(((C501040Je7) aLambdaS843S0100000_12.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((InterfaceC528970Ki4) aLambdaS843S0100000_12.l0).LIZ(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((InterfaceC528970Ki4) aLambdaS843S0100000_12.l0).onFailure();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((InterfaceC528970Ki4) aLambdaS843S0100000_12.l0).onFailure();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return BtmExtKt.toMap((JSONObject) aLambdaS843S0100000_12.l0).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((InterfaceC528970Ki4) aLambdaS843S0100000_12.l0).onFailure();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        InterfaceC672920QKx interfaceC672920QKx = (InterfaceC672920QKx) aLambdaS843S0100000_12.l0;
        if (interfaceC672920QKx != null) {
            return interfaceC672920QKx.LJII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((InterfaceC528970Ki4) aLambdaS843S0100000_12.l0).onFailure();
        return Unit.INSTANCE;
    }

    public static final Object invoke$61(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Function0 function0 = (Function0) aLambdaS843S0100000_12.l0;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Dialog dialog = ((MomentMemoryManager) aLambdaS843S0100000_12.l0).LIZIZ;
        if (dialog != null) {
            dialog.hide();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((C567980M9h) aLambdaS843S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        LoadingDialog loadingDialog = new LoadingDialog((MusicPlaylistTextEditActivity) aLambdaS843S0100000_12.l0);
        loadingDialog.setCancelable(false);
        return loadingDialog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return EffectPlatformExtension.LIZIZ(C2274291DtI.LJ((RecordStickerAdaptComponent) aLambdaS843S0100000_12.l0), true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS843S0100000_12.l0;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AbstractC524520Kat) aLambdaS843S0100000_12.l0).LIZ(InternalCheckErrResult.NOT_LOGIN);
        return Unit.INSTANCE;
    }

    public static final Object invoke$88(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return DmtToast.makeNeutralToast(((FavoritesListSubFragment) aLambdaS843S0100000_12.l0).getContext(), R.string.__res_0x7f116154);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String stackTraceString = Log.getStackTraceString((Exception) aLambdaS843S0100000_12.l0);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        return stackTraceString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final ShowImCameraAnimHelper showImCameraAnimHelper = (ShowImCameraAnimHelper) aLambdaS843S0100000_12.l0;
        return new InterfaceC534120KqN(showImCameraAnimHelper) { // from class: X.0Kjz
            public final WeakReference<ShowImCameraAnimHelper> a;

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRecallMessage(Message message) {
                C529980Kjh.LJIILIIL(this, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onUpdateMessage(List list, int i) {
                C529980Kjh.LJIJ(this, list, i);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            {
                Intrinsics.checkNotNullParameter(showImCameraAnimHelper, "showHelper");
                this.a = new WeakReference<>(showImCameraAnimHelper);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                ShowImCameraAnimHelper showImCameraAnimHelper2 = this.a.get();
                if (showImCameraAnimHelper2 != null) {
                    showImCameraAnimHelper2.LJJIIJ = true;
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
                ShowImCameraAnimHelper showImCameraAnimHelper2;
                Long lValueOf;
                Message messageLJIIL;
                if (message == null || (showImCameraAnimHelper2 = this.a.get()) == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGetModifyPropertyMsg:");
                sb.append(message.getMsgId());
                sb.append(", ");
                Message messageLJIIL2 = showImCameraAnimHelper2.LIZIZ.LJIIL();
                if (messageLJIIL2 != null) {
                    lValueOf = Long.valueOf(messageLJIIL2.getMsgId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(", ");
                sb.append(showImCameraAnimHelper2.LJJIIJ);
                IMLog.i(StringBuilderCache.release(sb));
                if (showImCameraAnimHelper2.LJJIIJ && (messageLJIIL = showImCameraAnimHelper2.LIZIZ.LJIIL()) != null && message.getMsgId() == messageLJIIL.getMsgId()) {
                    showImCameraAnimHelper2.LJIIIIZZ(message, true);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final C1751090vYm c1751090vYm = (C1751090vYm) aLambdaS843S0100000_12.l0;
        return new InterfaceC534120KqN() { // from class: X.0Kk9
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onUpdateMessage(List list, int i) {
                C529980Kjh.LJIJ(this, list, i);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onRecallMessage(Message message) {
                if (message == null) {
                    return;
                }
                ((ArrayList) c1751090vYm.LJIIIZ).add(Long.valueOf(message.getMsgId()));
                Message message2 = c1751090vYm.LJ;
                if (message2 != null && message.getMsgId() == message2.getMsgId()) {
                    c1751090vYm.LJI("onRecallMessage", false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final C1751110vYo c1751110vYo = (C1751110vYo) aLambdaS843S0100000_12.l0;
        return new InterfaceC534120KqN() { // from class: X.0Kjr
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onUpdateMessage(List list, int i) {
                C529980Kjh.LJIJ(this, list, i);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onRecallMessage(Message message) {
                if (message == null) {
                    return;
                }
                ((ArrayList) c1751110vYo.LJIIIZ).add(Long.valueOf(message.getMsgId()));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function3) aLambdaS843S0100000_12.l0).invoke(null, null, Integer.valueOf(SelectGroupChatStatus.CANCEL.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        boolean zBooleanValue;
        Boolean boolLIZ;
        C948430agA c948430agA = (C948430agA) ((Function0) aLambdaS843S0100000_12.l0).invoke();
        if (c948430agA != null && (boolLIZ = c948430agA.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C693502gU.LIZ("downloadAndDecryptPic", new ALambdaS843S0100000_12((FacialGameCellLogic) aLambdaS843S0100000_12.l0, 102));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String string;
        Bundle arguments = ((FileAbnormalFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            string = arguments.getString("key_file_abnormal_tip");
        } else {
            string = null;
        }
        Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Serializable serializable;
        Bundle arguments = ((FileAbnormalFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("key_file_content");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent");
        return (FileContent) serializable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Serializable serializable;
        Bundle arguments = ((FileCannotOpenFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("key_file_content");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent");
        return (FileContent) serializable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String string;
        Bundle arguments = ((FileCannotOpenFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            string = arguments.getString("key_file_path");
        } else {
            string = null;
        }
        Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FileDownloader fileDownloader = FileDownloader.LIZ;
        Message message = (Message) ((FileDownloadFragment) aLambdaS843S0100000_12.l0).d.getValue();
        fileDownloader.getClass();
        return StateFlowKt.MutableStateFlow(FileDownloader.LJ(message, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Serializable serializable;
        Bundle arguments = ((FileDownloadFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("key_file_content");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent");
        return (FileContent) serializable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Serializable serializable;
        Bundle arguments = ((FileDownloadFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable(PushMessageHelper.KEY_MESSAGE);
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.bytedance.im.core.model.Message");
        return (Message) serializable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Serializable serializable;
        Bundle arguments = ((FilePreviewFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("key_file_content");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent");
        return (FileContent) serializable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String string;
        Bundle arguments = ((FilePreviewFragment) aLambdaS843S0100000_12.l0).getArguments();
        if (arguments != null) {
            string = arguments.getString("key_file_path");
        } else {
            string = null;
        }
        Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int size;
        MsgPublishPreviewFragment msgPublishPreviewFragment = (MsgPublishPreviewFragment) aLambdaS843S0100000_12.l0;
        SessionInfo sessionInfo = msgPublishPreviewFragment.e;
        List<Message> list = msgPublishPreviewFragment.f;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return new MsgPublishMonitor(size, sessionInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Long.valueOf(((FullScreenOpenPanel) aLambdaS843S0100000_12.l0).getIntent().getLongExtra("room_id", 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = (ImPictureSwitchCameraActivity) aLambdaS843S0100000_12.l0;
        TopIMNavigationBarView topIMNavigationBarView = imPictureSwitchCameraActivity.D;
        if (topIMNavigationBarView != null) {
            TimonTransmit.android_view_View_postDelayed(topIMNavigationBarView, new Runnable() { // from class: X.0Jjq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!imPictureSwitchCameraActivity.isDestroyed()) {
                        IMLog2.LIZ(IMModuleTag.GROUP_PFP, "onSwitchStart finish", null);
                        imPictureSwitchCameraActivity.finish();
                    }
                }
            }, 300L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Integer.valueOf(((FullScreenOpenPanel) aLambdaS843S0100000_12.l0).getIntent().getIntExtra("token", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FileDownloadAndScanActivity fileDownloadAndScanActivity = (FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0;
        fileDownloadAndScanActivity.s = false;
        C1745020vOz.LJIIIIZZ(fileDownloadAndScanActivity, "加载失败，请稍后重试", 0, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity activity = ((IMChatProxy) aLambdaS843S0100000_12.l0).LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (IMLiveStatusViewModel) ViewModelProviders.of(activity).get(IMLiveStatusViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = (Context) aLambdaS843S0100000_12.l0;
        String string = context.getString(R.string.__res_0x7f113f8b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        toastUtils.showToast(context, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = (Context) aLambdaS843S0100000_12.l0;
        String string = context.getString(R.string.__res_0x7f113f8b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        toastUtils.showToast(context, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = (Context) aLambdaS843S0100000_12.l0;
        String string = context.getString(R.string.__res_0x7f113f8b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        toastUtils.showToast(context, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = (Context) aLambdaS843S0100000_12.l0;
        String string = context.getString(R.string.__res_0x7f113f8b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        toastUtils.showToast(context, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = (Context) aLambdaS843S0100000_12.l0;
        String string = context.getString(R.string.__res_0x7f113f8b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        toastUtils.showToast(context, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = (Context) aLambdaS843S0100000_12.l0;
        String string = context.getString(R.string.__res_0x7f113f8b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        toastUtils.showToast(context, string, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("LabelTabSessionListLogic_onResume", true);
        LabelTabSessionListLogic.onRefreshUI$default((LabelTabSessionListLogic) aLambdaS843S0100000_12.l0, null, true, false, traceLog, 1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DmtStatusView dmtStatusView = ((WorkBenchConversationFragment) aLambdaS843S0100000_12.l0).g;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
        dmtStatusView.showLoading();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InnerPushManager$checkAssembleNotification$1_invoke_handler");
        final TraceLog traceLog = (TraceLog) aLambdaS843S0100000_12.l0;
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager$checkAssembleNotification$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InnerPushManager.INSTANCE.showAssembleInnerPush(traceLog);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createStrategy error:");
        sb.append((Exception) aLambdaS843S0100000_12.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C501180JeL.LIZ("EcAssetUploadComponent [cancel] cancel");
        ((EcAssetUploadComponent) aLambdaS843S0100000_12.l0).QD(EcTaskStatus.IDLE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C501180JeL.LIZ("EcAssetUploadComponent [pause] success");
        ((EcAssetUploadComponent) aLambdaS843S0100000_12.l0).QD(EcTaskStatus.PAUSED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C501180JeL.LIZ("EcAssetUploadComponent [resumeNetworkTasks] success");
        ((EcAssetUploadComponent) aLambdaS843S0100000_12.l0).QD(EcTaskStatus.RUNNING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        XTakeVideoFeature xTakeVideoFeature = (XTakeVideoFeature) aLambdaS843S0100000_12.l0;
        xTakeVideoFeature.getClass();
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        Activity activity = xTakeVideoFeature.LIZ.get();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 800);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        EcPublishComponent ecPublishComponent = (EcPublishComponent) aLambdaS843S0100000_12.l0;
        return new MediaCheckHelper(ecPublishComponent.d, (AvAlbumModel) ecPublishComponent.k.getValue(), ((EcPublishComponent) aLambdaS843S0100000_12.l0).d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivityRequireActivity = ((NowCameraFragment) aLambdaS843S0100000_12.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (C505950Jm2) ViewModelProviders.of(fragmentActivityRequireActivity).get(C505950Jm2.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EcAssetListScene) aLambdaS843S0100000_12.l0).LLL(), R.id.r3p);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        EcMob.LJJIIZI(3);
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aLambdaS843S0100000_12.l0;
        ecAssetListScene.LLJJL().Oj0(new ALambdaS896S0100000_12(ecAssetListScene, 531));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        EcMob.LJJII();
        ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJJL().delete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EcAssetListScene) aLambdaS843S0100000_12.l0).LLLILZ(), R.id.ag_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS843S0100000_12.l0;
        iMGuessFacialFragment.getClass();
        NoticeSessionUtilsKt.runOnMain(iMGuessFacialFragment, new ALambdaS843S0100000_12(iMGuessFacialFragment, 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EcAssetListScene) aLambdaS843S0100000_12.l0).LLLILZ(), R.id.ag__res_0x7f0a07b7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (LineProgressBarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EcAssetListScene) aLambdaS843S0100000_12.l0).LLLILZ(), R.id.aha);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EcAssetListScene) aLambdaS843S0100000_12.l0).LLLILZ(), R.id.ahb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        if (((CancellableContinuation) aLambdaS843S0100000_12.l0).isActive()) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS843S0100000_12.l0;
            C0LCN c0lcn = new C0LCN(null, false);
            Result.m1866constructorimpl(c0lcn);
            cancellableContinuation.resumeWith(c0lcn);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create order failed, trowable:");
        sb.append((Throwable) aLambdaS843S0100000_12.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create order failed, trowable:");
        sb.append((Throwable) aLambdaS843S0100000_12.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IVEPluginService iVEPluginServiceVePluginService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iVEPluginServiceVePluginService = orNull.vePluginService()) != null) {
            return iVEPluginServiceVePluginService.getToolsByteNNVerifier(((ByteNNVerifier) aLambdaS843S0100000_12.l0).LIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (SearchAdMotivateViewModel) new ViewModelProvider((SearchAdMotivateActivity) aLambdaS843S0100000_12.l0).get(SearchAdMotivateViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Bundle bundle;
        C544600LHj c544600LHj = ((ProductionViewModel) aLambdaS843S0100000_12.l0).c;
        if (c544600LHj != null && (bundle = c544600LHj.extras) != null) {
            return Integer.valueOf(bundle.getInt("custom_max_video_count"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Bundle bundle;
        String string;
        C544600LHj c544600LHj = ((ProductionViewModel) aLambdaS843S0100000_12.l0).c;
        if (c544600LHj == null || (bundle = c544600LHj.extras) == null || (string = bundle.getString("show_card_type")) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CommonCardMob commonCardMob = (CommonCardMob) aLambdaS843S0100000_12.l0;
        long jLongValue = commonCardMob.LIZ.LJII;
        if (jLongValue == 0) {
            jLongValue = ((Number) commonCardMob.LIZIZ.getValue()).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C0LFS c0lfs;
        C544140LFp c544140LFp = ((C0LHN) aLambdaS843S0100000_12.l0).LIZ;
        if (c544140LFp != null) {
            c0lfs = c544140LFp.LIZ;
        } else {
            c0lfs = null;
        }
        if (!(c0lfs instanceof C544770LIa)) {
            return null;
        }
        return (C544770LIa) c0lfs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C693502gU.LIZ("IMGuessFacialFragment-showDeleteView", new ALambdaS879S0100000_48((IMGuessFacialFragment) aLambdaS843S0100000_12.l0, 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int iIntValue = ((Number) ((IMShareJoinGroupHandler) aLambdaS843S0100000_12.l0).LJIILJJIL.getValue()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                return "INVALID_SCOPE";
            }
            return "skip_scope";
        }
        return "mlbb.group.info";
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C0LFS c0lfs;
        C544140LFp c544140LFp = ((C0LHN) aLambdaS843S0100000_12.l0).LIZ;
        if (c544140LFp != null) {
            c0lfs = c544140LFp.LIZ;
        } else {
            c0lfs = null;
        }
        if (!(c0lfs instanceof C544780LIb)) {
            return null;
        }
        return (C544780LIb) c0lfs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(!((Boolean) ((C0LFF) aLambdaS843S0100000_12.l0).LJIILLIIL.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return new MetricManager(((C0LFF) aLambdaS843S0100000_12.l0).LIZLLL(), "aweme_share_action", "openplatform_share_duration", AFLambdaS365S0000000_12.get$arr$(544), "open_share", true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        boolean z;
        String string;
        Bundle extras = ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ.getExtras();
        if (extras != null && (string = extras.getString("_aweme_open_sdk_params_image_album_to_single_video")) != null) {
            z = Boolean.parseBoolean(string);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((ShareDataWrapService) aLambdaS843S0100000_12.l0).LIZ.abTestService().isTarotSupportFileProvider());
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Boolean.valueOf(((ShareDataWrapService) aLambdaS843S0100000_12.l0).LIZ.abilityService().infoService().enableAdapterAndroidR());
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        List<String> list = Utils.LIZ;
        return Integer.valueOf(Utils.LJFF(((ShareRespHelper.ThirdShareError) aLambdaS843S0100000_12.l0).LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int i = ((ShareRespHelper.ThirdShareError) aLambdaS843S0100000_12.l0).LIZ;
        if (i < 20000 || (i > 20041 && (i < 21001 || i > 21003))) {
            i = 20037;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String strLIZJ;
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS843S0100000_12.l0;
        int i = openShareResult.LIZ;
        String str = openShareResult.LIZIZ;
        C0LGG c0lgg = openShareResult.LJ;
        if (c0lgg != null) {
            strLIZJ = c0lgg.LIZJ();
        } else {
            strLIZJ = null;
        }
        return new ShareRespHelper.ThirdShareError(i, str, strLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String stringExtra = ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).getIntent().getStringExtra("client_key");
        if (stringExtra == null) {
            return "";
        }
        return stringExtra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String stringExtra = ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).getIntent().getStringExtra("client_name");
        if (stringExtra == null) {
            return "";
        }
        return stringExtra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Integer.valueOf(((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).getIntent().getIntExtra("client_type", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String stringExtra = ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).getIntent().getStringExtra("enter_method");
        if (stringExtra == null) {
            return "";
        }
        return stringExtra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String path;
        File fileLIZ = C537720KwB.LIZ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0);
        if (fileLIZ == null || (path = fileLIZ.getPath()) == null) {
            return "";
        }
        return path;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String stringExtra = ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).getIntent().getStringExtra("panel_type");
        if (stringExtra == null) {
            return "";
        }
        return stringExtra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Activity activity;
        File fileLIZ;
        String path;
        Context context = ((ChooseAvatarMethod) aLambdaS843S0100000_12.l0).getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (fileLIZ = C537720KwB.LIZ(activity)) == null || (path = fileLIZ.getPath()) == null) {
            return "";
        }
        return path;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createStrategy error:");
        sb.append((Exception) aLambdaS843S0100000_12.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) ((NearbyC2RefreshHandler) aLambdaS843S0100000_12.l0).LIZJ.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((ObservableEmitter) aLambdaS843S0100000_12.l0).onError(new Throwable("上传视频异常"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((ObservableEmitter) aLambdaS843S0100000_12.l0).onError(new Throwable("上传图片异常"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((PoiPhotoBottomTabModule) aLambdaS843S0100000_12.l0).getClass();
        CreativeMonitorExperiment.LJII("poi_comment_shoot_transfer_edit_status", AFLambdaS365S0000000_12.get$arr$(594));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Object objLJII = ((PoiImageEditingRootScene) aLambdaS843S0100000_12.l0).a.LJII(null, C709450RlU.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        return (C709450RlU) objLJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AsyncAVService) aLambdaS843S0100000_12.l0).uiService().recordService().setAllowCameraReopen(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C422830GbG.LIZ(((ShootExecutorV2) aLambdaS843S0100000_12.l0).LIZ, new IFlowResultCallback() { // from class: X.0KNn
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "AiCameraLauncher.CallbackTag";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                RecordPhotoResult recordPhotoResult;
                RecordPhotoResult recordPhotoResult2;
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                String localPath = null;
                if (flowPage == FlowPage.CAMERA) {
                    if (Intrinsics.areEqual(actionTag, "ImageSearchRecordPhotoFlowConfig")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImageSearchRecordPhotoFlowConfig: ");
                        sb.append(z);
                        sb.append(' ');
                        if ((iFlowResult instanceof RecordPhotoResult) && (recordPhotoResult2 = (RecordPhotoResult) iFlowResult) != null) {
                            localPath = recordPhotoResult2.getLocalPath();
                        }
                        sb.append(localPath);
                        StringBuilderCache.release(sb);
                        return;
                    }
                    return;
                }
                if (flowPage != FlowPage.ALBUM || !Intrinsics.areEqual(actionTag, "SingleFileFlowControlNextService")) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AlbumFlowConfig: ");
                sb2.append(z);
                sb2.append(' ');
                if ((iFlowResult instanceof RecordPhotoResult) && (recordPhotoResult = (RecordPhotoResult) iFlowResult) != null) {
                    localPath = recordPhotoResult.getLocalPath();
                }
                sb2.append(localPath);
                StringBuilderCache.release(sb2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBcmConfig parse error, throwable: ");
        sb.append(((JsonParseException) aLambdaS843S0100000_12.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DmtStatusView dmtStatusView = (DmtStatusView) ((OpenPlatformShareRealActivity) aLambdaS843S0100000_12.l0).findViewById(R.id.uje);
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
        return dmtStatusView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi((AlbumPreMusicComponent) aLambdaS843S0100000_12.l0);
        QmiHandler.setName2(handlerC285110Azi, "AlbumPreMusicComponent$uiHandler$2_invoke");
        return handlerC285110Azi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        T t2 = ((Ref.ObjectRef) aLambdaS843S0100000_12.l0).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS843S0100000_12.l0).element = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi((VideoRecordScene) aLambdaS843S0100000_12.l0);
        QmiHandler.setName2(handlerC285110Azi, "VideoRecordScene$mSafeHandler$2_invoke");
        return handlerC285110Azi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        InfiniCoverCompiler infiniCoverCompiler = ((InfiniPublishVideoCoverProducer) aLambdaS843S0100000_12.l0).LJIJ;
        if (infiniCoverCompiler != null) {
            infiniCoverCompiler.destroy();
        }
        ((InfiniPublishVideoCoverProducer) aLambdaS843S0100000_12.l0).LJIJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi((VideoScanScene) aLambdaS843S0100000_12.l0);
        QmiHandler.setName2(handlerC285110Azi, "VideoScanScene$mSafeHandler$2_invoke");
        return handlerC285110Azi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS843S0100000_12.l0;
        if (composerServiceImpl.LIZLLL) {
            composerServiceImpl.LJIILLIIL(ActivityStack.getTopActivity());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS843S0100000_12.l0;
        if (composerServiceImpl.LIZLLL) {
            composerServiceImpl.LJIILLIIL(ActivityStack.getTopActivity());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        IExternalMiscService miscService;
        InfiniIMShareModel infiniIMShareModel = (InfiniIMShareModel) aLambdaS843S0100000_12.l0;
        if (infiniIMShareModel != null && infiniIMShareModel.isSocialEffect() && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (miscService = iIMServiceCreateIIMServicebyMonsterPlugin.getMiscService()) != null) {
            miscService.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AsyncAVService) aLambdaS843S0100000_12.l0).uiService().recordService().setAllowCameraReopen(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CanvasExtra extra;
        CanvasVideoData canvasVideoDataLJIJJ = ((AwemeDraft) aLambdaS843S0100000_12.l0).LJIJJ();
        boolean z = false;
        if (canvasVideoDataLJIJJ != null && (extra = canvasVideoDataLJIJJ.getExtra()) != null && extra.getStreamEdit()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi((SimpleImageTemplateComponent) aLambdaS843S0100000_12.l0);
        QmiHandler.setName2(handlerC285110Azi, "SimpleImageTemplateComponent$uiHandler$2_invoke");
        return handlerC285110Azi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (C971970bI8) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, ((CKTemplateSocialInfoHandler.SocialNetworkApi.SocialNetworkResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI(), C971970bI8.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CKTemplateSocialInfoHandler cKTemplateSocialInfoHandler = (CKTemplateSocialInfoHandler) aLambdaS843S0100000_12.l0;
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("n", new CKTemplateSocialInfoHandler$customMappingPath$2$1$1(cKTemplateSocialInfoHandler, null));
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CKTemplateUserInfoHandler cKTemplateUserInfoHandler = (CKTemplateUserInfoHandler) aLambdaS843S0100000_12.l0;
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("n", new CKTemplateUserInfoHandler$customMappingPath$2$1$1(cKTemplateUserInfoHandler, null));
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (C534660KrF) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, ((CKTemplateWeatherInfoHandler.WeatherNetworkApi.WeatherResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI(), C534660KrF.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS843S0100000_12.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11658b));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS843S0100000_12.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f117745));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C683860QlJ.f2040m = true;
        InterfaceC679930Qey interfaceC679930Qey = ((C539330Kym) aLambdaS843S0100000_12.l0).n;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        ((C539330Kym) aLambdaS843S0100000_12.l0).n = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C539330Kym c539330Kym = (C539330Kym) aLambdaS843S0100000_12.l0;
        View view = c539330Kym.e;
        if (view != null) {
            C1373670lk2.LIZLLL(view, new ALambdaS843S0100000_12(c539330Kym, 356));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (InterfaceC533870Kpy) ((C539330Kym) aLambdaS843S0100000_12.l0).getDiContainer().LJII(null, InterfaceC533870Kpy.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AsyncAVService) aLambdaS843S0100000_12.l0).uiService().recordService().setAllowCameraReopen(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(((CreationData) aLambdaS843S0100000_12.l0).getEditContextModel().getCreationId(), DraftResourceType.STICKER);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (C979510bUI) ViewModelProviders.of(((GoodsDetailDialogFragment) aLambdaS843S0100000_12.l0).requireActivity()).get(C979510bUI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DynamicPublishActivity dynamicPublishActivity = (DynamicPublishActivity) aLambdaS843S0100000_12.l0;
        String stringExtra = dynamicPublishActivity.getIntent().getStringExtra("dynamic_activity_id");
        if (stringExtra == null) {
            return dynamicPublishActivity.getIntent().getStringExtra("dynamic_record_activity_id");
        }
        return stringExtra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (ActivityInfoApi.ActivityInfo) ((DynamicVideoRecordActivity) aLambdaS843S0100000_12.l0).getIntent().getParcelableExtra("activity_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((ObservableEmitter) aLambdaS843S0100000_12.l0).onNext("");
        ((ObservableEmitter) aLambdaS843S0100000_12.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Integer.valueOf(((DynamicVideoRecordActivity) aLambdaS843S0100000_12.l0).getIntent().getIntExtra("dynamic_record_scene", -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), ((BaseResponse) aLambdaS843S0100000_12.l0).getShowMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), ((BaseResponse) aLambdaS843S0100000_12.l0).getShowMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((VEFileDownloadListenerWrapper) aLambdaS843S0100000_12.l0).LJI.setValue(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS843S0100000_12.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f1186e3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS843S0100000_12.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f1186e3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(((VEImagePublishEditPresenter) aLambdaS843S0100000_12.l0).LIZ);
        QmiHandler.setName2(handlerC285110Azi, "VEImagePublishEditPresenter$safeHandler$1_invoke");
        return handlerC285110Azi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Function1<List<C0SDQ>, Unit> function1 = ((C502030Jfi) aLambdaS843S0100000_12.l0).LIZJ;
        if (function1 != null) {
            function1.invoke(new ArrayList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((KeyBoardToolbarScene) aLambdaS843S0100000_12.l0).XG0();
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS896S0100000_12((KeyBoardToolbarScene) aLambdaS843S0100000_12.l0, 1122));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(((StickerCompileComponent) aLambdaS843S0100000_12.l0).s0().getEditContextModel().getCreationId(), DraftResourceType.STICKER);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBcmConfig parse error, throwable: ");
        sb.append(((Throwable) aLambdaS843S0100000_12.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AsyncAVService) aLambdaS843S0100000_12.l0).uiService().recordService().setAllowCameraReopen(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AsyncAVService) aLambdaS843S0100000_12.l0).uiService().recordService().setAllowCameraReopen(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context = ((MediaCheckHelper) aLambdaS843S0100000_12.l0).LIZ;
        CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f116834));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context = ((MediaCheckHelper) aLambdaS843S0100000_12.l0).LIZ;
        CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f116712));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context = ((MediaCheckHelper) aLambdaS843S0100000_12.l0).LIZ;
        CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f113b85));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((AsyncAVService) aLambdaS843S0100000_12.l0).uiService().recordService().setAllowCameraReopen(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS843S0100000_12.l0).onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(C0K9S.class), "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String string = ((View) aLambdaS843S0100000_12.l0).getContext().getString(R.string.__res_0x7f11235f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String string = ((View) aLambdaS843S0100000_12.l0).getContext().getString(R.string.__res_0x7f112361);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function1) aLambdaS843S0100000_12.l0).invoke(AFLambdaS365S0000000_12.get$arr$(5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ComponentActivity componentActivity;
        Context context = ((View) aLambdaS843S0100000_12.l0).getContext();
        if (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null) {
            return null;
        }
        return (SearchNewGoldTaskViewModel) new ViewModelProvider(componentActivity).get(SearchNewGoldTaskViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (Context) C524630Kb4.LIZ(((XFeFirstScreenMethod) aLambdaS843S0100000_12.l0).getContextProviderFactory(), Context.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (Context) C524630Kb4.LIZ(((XHideSearchLoading) aLambdaS843S0100000_12.l0).getContextProviderFactory(), Context.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivity = (FragmentActivity) ((XJumpToHotSpotSubTabMethod) aLambdaS843S0100000_12.l0).e.getValue();
        if (fragmentActivity != null) {
            return (C884030YfO) ViewModelProviders.of(fragmentActivity).get(C884030YfO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((C499840JcB) aLambdaS843S0100000_12.l0).LIZIZ.invoke(AFLambdaS365S0000000_12.get$arr$(7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context;
        XContextProviderFactory contextProviderFactory = ((XJumpToHotSpotSubTabMethod) aLambdaS843S0100000_12.l0).getContextProviderFactory();
        if (contextProviderFactory != null) {
            context = (Context) contextProviderFactory.provideInstance(Context.class);
        } else {
            context = null;
        }
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (C539090KyO) ViewModelProviders.of((JSBridgeCropActivity) aLambdaS843S0100000_12.l0).get(C539090KyO.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return (C540860L2z) ViewModelProviders.of((MusicPlaylistTextEditActivity) aLambdaS843S0100000_12.l0).get(C540860L2z.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS843S0100000_12.l0;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(new ArrayList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS843S0100000_12.l0;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(new ArrayList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS843S0100000_12.l0;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(-6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS843S0100000_12.l0;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(-3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        T t2 = ((Ref.ObjectRef) aLambdaS843S0100000_12.l0).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS843S0100000_12.l0).element = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVProcessService.CompiledCallBack compiledCallBack = (IAVProcessService.CompiledCallBack) aLambdaS843S0100000_12.l0;
        if (compiledCallBack != null) {
            compiledCallBack.onCompiledError(new Throwable());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default((IAVProcessService.ICommentCompileListener) aLambdaS843S0100000_12.l0, false, 0, "Internal error", null, 0, 0.0f, 58, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVProcessService.IProcessCallback iProcessCallback = (IAVProcessService.IProcessCallback) aLambdaS843S0100000_12.l0;
        if (iProcessCallback != null) {
            iProcessCallback.finish(-1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IAVProcessService.IProcessCallback iProcessCallback = (IAVProcessService.IProcessCallback) aLambdaS843S0100000_12.l0;
        if (iProcessCallback != null) {
            iProcessCallback.finish(-1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivityRequireActivity = ((F2FFragmentV2) aLambdaS843S0100000_12.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (C505440JlD) new ViewModelProvider(fragmentActivityRequireActivity).get(C505440JlD.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DmtLoadingDialog dmtLoadingDialog = ((ImageChooseUploadActivity) aLambdaS843S0100000_12.l0).a;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
        }
        ((ImageChooseUploadActivity) aLambdaS843S0100000_12.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((Function1) aLambdaS843S0100000_12.l0).invoke(AFLambdaS365S0000000_12.get$arr$(10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        InterfaceC679930Qey interfaceC679930Qey = ((GeneralPostServiceImpl) aLambdaS843S0100000_12.l0).LIZIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        ((GeneralPostServiceImpl) aLambdaS843S0100000_12.l0).LIZIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        try {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((BrightTextConfig) aLambdaS843S0100000_12.l0).LIZJ()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.BrightTextConfig$darkModeTextShadowColor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Window window;
        FragmentActivity activity = ((HotSpotDetailPageFragment) aLambdaS843S0100000_12.l0).getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String mergeFaceEffectId;
        InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
        Context context = (Context) aLambdaS843S0100000_12.l0;
        FacialGuessShootInfo facialGuessShootInfo = SpringFacialSettings.LIZ().getFacialGuessShootInfo();
        if (facialGuessShootInfo == null || (mergeFaceEffectId = facialGuessShootInfo.getMergeFaceEffectId()) == null) {
            mergeFaceEffectId = "92915514";
        }
        avTools.LJJJIL(context, mergeFaceEffectId, AFLambdaS365S0000000_12.get$arr$(344));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int size;
        MsgPublishPreviewFragment msgPublishPreviewFragment = (MsgPublishPreviewFragment) aLambdaS843S0100000_12.l0;
        SessionInfo sessionInfo = msgPublishPreviewFragment.e;
        List<Message> list = msgPublishPreviewFragment.f;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return new C1711860uXV(size, sessionInfo, ((MsgPublishPreviewFragment) aLambdaS843S0100000_12.l0).KV(), ((MsgPublishPreviewFragment) aLambdaS843S0100000_12.l0).getEnterFrom(), ((MsgPublishPreviewFragment) aLambdaS843S0100000_12.l0).NV(), ((MsgPublishPreviewFragment) aLambdaS843S0100000_12.l0).f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Lazy lazy = IMOnceViewMsgHelper.LIZ;
        return IMOnceViewMsgHelper.LJ((Message) aLambdaS843S0100000_12.l0).map(new AFunctionS445S0100000_12((Function1) new ALambdaS888S0100000_4((Message) aLambdaS843S0100000_12.l0, 271), 16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IBulletContainer iBulletContainer;
        IKitViewService kitView;
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) ((IBDXBridgeContext) aLambdaS843S0100000_12.l0).getService(ContextProviderFactory.class);
        if (contextProviderFactory == null || (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) == null || (kitView = iBulletContainer.getKitView()) == null) {
            return null;
        }
        return kitView.realView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS843S0100000_12.l0;
        int iIntValue = 0;
        if (!fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
            SessionListUserActiveViewModel sessionListUserActiveViewModelLIZ = C504990JkU.LIZ(fragmentActivity);
            NextLiveData<Integer> nextLiveDataZk1 = sessionListUserActiveViewModelLIZ.Zk1();
            Integer value = sessionListUserActiveViewModelLIZ.Zk1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            nextLiveDataZk1.setValue(Integer.valueOf(iIntValue + 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((FoldSessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ((FoldSessionListLogic) aLambdaS843S0100000_12.l0).setState(new ALambdaS896S0100000_12(CollectionsKt___CollectionsKt.sortedWith(collectionValues, C1861660yR7.a), (List<String>) 439));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((FoldSessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ((FoldSessionListLogic) aLambdaS843S0100000_12.l0).setState(new ALambdaS896S0100000_12(CollectionsKt___CollectionsKt.sortedWith(collectionValues, C1861660yR7.a), (List<String>) 441));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C0KX1 c0kx1 = (C0KX1) aLambdaS843S0100000_12.l0;
        c0kx1.getClass();
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("video/*");
        Activity activity = c0kx1.LIZIZ.get();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 700);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((LabelTabSessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((SessionInteract) it.next()).LJIIL();
        }
        LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS843S0100000_12.l0;
        NoticeSessionUtilsKt.runOnMain(labelTabSessionListLogic, new ALambdaS843S0100000_12(labelTabSessionListLogic, BalanceExecutionNormalLow.ID));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0kiK, X.0xZI, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final XrRingToneBasePageFragment xrRingToneBasePageFragment = (XrRingToneBasePageFragment) aLambdaS843S0100000_12.l0;
        final XrRingToneMediatorViewModel xrRingToneMediatorViewModel = (XrRingToneMediatorViewModel) xrRingToneBasePageFragment.o.getValue();
        final ?? r3 = new BaseAdapter<T>(xrRingToneBasePageFragment, xrRingToneMediatorViewModel) { // from class: X.0xZI
            public final LifecycleOwner x;
            public final XrRingToneMediatorViewModel y;

            {
                Intrinsics.checkNotNullParameter(xrRingToneBasePageFragment, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(xrRingToneMediatorViewModel, "viewModel");
                this.x = xrRingToneBasePageFragment;
                this.y = xrRingToneMediatorViewModel;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                float f = XrRingToneNormalViewHolder.l;
                LifecycleOwner lifeCycleOwner = this.x;
                XrRingToneMediatorViewModel viewModel = this.y;
                Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4564, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new XrRingToneNormalViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, lifeCycleOwner, viewModel);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                Music music;
                XrRingToneNormalViewHolder xrRingToneNormalViewHolder;
                long id;
                boolean z;
                Number numberValueOf;
                int i2;
                int i3;
                int i4;
                T t2 = this.mItems.get(i);
                if ((t2 instanceof Music) && (music = (Music) t2) != null && (viewHolder instanceof XrRingToneNormalViewHolder) && (xrRingToneNormalViewHolder = (XrRingToneNormalViewHolder) viewHolder) != null) {
                    xrRingToneNormalViewHolder.i = music;
                    RemoteImageView remoteImageView = xrRingToneNormalViewHolder.b;
                    boolean z2 = false;
                    if (remoteImageView != null) {
                        Drawable drawable = ContextCompat.getDrawable(remoteImageView.getContext(), R.drawable.__res_0x7f08758b);
                        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
                        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                        frescoLoadParams.LJJIJIIJIL = scaleType;
                        frescoLoadParams.setUrlModel(music.getCoverMedium());
                        frescoLoadParams.LJJIIJ = drawable;
                        frescoLoadParams.LJJIIZ = drawable;
                        frescoLoadParams.LJJIIJZLJL = scaleType;
                        frescoLoadParams.LJJIIZI = scaleType;
                        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                        if (layoutParams != null) {
                            i3 = layoutParams.height;
                        } else {
                            i3 = 0;
                        }
                        frescoLoadParams.LJI = i3;
                        ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
                        if (layoutParams2 != null) {
                            i4 = layoutParams2.width;
                        } else {
                            i4 = 0;
                        }
                        frescoLoadParams.LJFF = i4;
                        frescoLoadParams.setCallerId("XrRingToneRecommendViewHolder");
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                    }
                    DuxTextView duxTextView = xrRingToneNormalViewHolder.d;
                    if (duxTextView != null) {
                        duxTextView.setText(music.getMusicName());
                    }
                    String authorName = music.getAuthorName();
                    if (authorName == null) {
                        authorName = "";
                    }
                    int duration = music.getDuration();
                    if (duration > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(authorName);
                        sb.append(" · ");
                        sb.append(C0UTN.LIZIZ(duration));
                        authorName = StringBuilderCache.release(sb);
                    }
                    if (authorName.length() == 0) {
                        DuxTextView duxTextView2 = xrRingToneNormalViewHolder.e;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(8);
                        }
                    } else {
                        DuxTextView duxTextView3 = xrRingToneNormalViewHolder.e;
                        if (duxTextView3 != null) {
                            duxTextView3.setVisibility(0);
                        }
                        DuxTextView duxTextView4 = xrRingToneNormalViewHolder.e;
                        if (duxTextView4 != null) {
                            duxTextView4.setText(authorName);
                        }
                    }
                    Music value = xrRingToneNormalViewHolder.a.f.getValue();
                    if (value != null) {
                        id = value.getId();
                    } else {
                        id = -1;
                    }
                    if (id == music.getId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    DuxTextView duxTextView5 = xrRingToneNormalViewHolder.h;
                    if (duxTextView5 != null) {
                        duxTextView5.setSelected(z);
                        if (duxTextView5.isSelected()) {
                            i2 = R.string.__res_0x7f11bb40;
                        } else {
                            i2 = R.string.__res_0x7f11bb3f;
                        }
                        duxTextView5.setText(i2);
                    }
                    xrRingToneNormalViewHolder.h2(music.isCollected());
                    long id2 = music.getId();
                    Music music2 = (Music) xrRingToneNormalViewHolder.a.h.getValue();
                    if (music2 != null) {
                        numberValueOf = Long.valueOf(music2.getId());
                    } else {
                        numberValueOf = -1;
                    }
                    if ((numberValueOf instanceof Long) && id2 == numberValueOf.longValue()) {
                        z2 = true;
                    }
                    xrRingToneNormalViewHolder.i2(z2);
                }
            }
        };
        final XrRingToneBasePageFragment xrRingToneBasePageFragment2 = (XrRingToneBasePageFragment) aLambdaS843S0100000_12.l0;
        r3.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(xrRingToneBasePageFragment2.requireContext(), R.color.__res_0x7f06254a);
        r3.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(xrRingToneBasePageFragment2.requireContext(), R.color.__res_0x7f06254a);
        r3.o = new InterfaceC1512505pI() { // from class: X.0L0o
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                showLoadMoreLoading();
                xrRingToneBasePageFragment2.vV().loadMore();
            }
        };
        return r3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        CloudAlbumManager cloudAlbumManager = CloudAlbumManager.LIZ;
        Activity activity = (Activity) aLambdaS843S0100000_12.l0;
        EnterFrom enter = EnterFrom.LOCAL_ALBUM;
        cloudAlbumManager.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enter, "enter");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, enter, 155));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        EcAlbumComponent.j.getClass();
        sb.append(EcAlbumComponent.l);
        sb.append(" [delete]: success");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        EcAlbumComponent ecAlbumComponent = (EcAlbumComponent) aLambdaS843S0100000_12.l0;
        ((EcAssetListViewModel) ecAlbumComponent.d.getValue(ecAlbumComponent, EcAlbumComponent.k[0])).Zk1();
        EcMob.LJJIII(0, null, ((EcAlbumComponent) aLambdaS843S0100000_12.l0).s0().LIZIZ, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        XPickVideosFeature xPickVideosFeature = (XPickVideosFeature) aLambdaS843S0100000_12.l0;
        xPickVideosFeature.getClass();
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        Activity activity = xPickVideosFeature.LIZ.get();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 700);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        EcAlbumComponent.j.getClass();
        sb.append(EcAlbumComponent.l);
        sb.append(" [modifyCover]: success");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        CreativeStyleToastFactory.LIZJ(((EcAlbumComponent) aLambdaS843S0100000_12.l0).c, C739390Ssg.LIZJ(R.string.__res_0x7f111518));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        AvAlbumModel avAlbumModel = new AvAlbumModel(-1);
        EcPublishComponent ecPublishComponent = (EcPublishComponent) aLambdaS843S0100000_12.l0;
        avAlbumModel.Z = ecPublishComponent.If0().getImageRatio();
        avAlbumModel.x1 = ecPublishComponent.If0().getVideoMinDuration();
        avAlbumModel.y1 = ecPublishComponent.If0().getVideoMaxDuration();
        return avAlbumModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return Integer.valueOf((C706770RhA.LJIIIZ(((View) aLambdaS843S0100000_12.l0).getContext()) - (((int) UIUtils.dip2Px(((View) aLambdaS843S0100000_12.l0).getContext(), 1.0f)) * 2)) / 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return new EcAssetListSceneAdapter(((EcAssetListScene) aLambdaS843S0100000_12.l0).getActivity(), ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLLILZLLLI(), ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJJL(), ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJLLIL(), ((EcAssetListScene) aLambdaS843S0100000_12.l0).LLJJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        EcAssetPreviewScene ecAssetPreviewScene = (EcAssetPreviewScene) aLambdaS843S0100000_12.l0;
        Object obj = ((ArrayList) ecAssetPreviewScene.g).get(ecAssetPreviewScene.e);
        EcAssetPreviewScene ecAssetPreviewScene2 = (EcAssetPreviewScene) aLambdaS843S0100000_12.l0;
        ((InterfaceC527700Kg1) ecAssetPreviewScene2.o.getValue(ecAssetPreviewScene2, EcAssetPreviewScene.B[5])).s70(CollectionsKt__CollectionsJVMKt.listOf(new C528800Khn((C528780Khl) obj, 0, 2)), new C527610Kfs(NitaOptAB.OPEN_ALL), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        ArrayList<String> stringArrayList = ((Bundle) aLambdaS843S0100000_12.l0).getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH");
        if (stringArrayList != null && stringArrayList.size() == 1) {
            Lazy<MediaContentHelper> lazy = MediaContentHelper.LIZJ;
            MediaContentHelper mediaContentHelperLIZ = C543820LEj.LIZ();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            String str2 = stringArrayList.get(0);
            if (str2 == null) {
                str2 = "";
            }
            if (mediaContentHelperLIZ.LIZIZ(applicationContext, C537720KwB.LIZJ(str2)) && (str = stringArrayList.get(0)) != null) {
                return str;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int iLIZLLL;
        if (((IMShareJoinGroupHandler) aLambdaS843S0100000_12.l0).LJIIIZ.LIZLLL() == 0) {
            if (ArraysKt___ArraysKt.contains(C0LHX.LJFF, ((IMShareJoinGroupHandler) aLambdaS843S0100000_12.l0).LJIIIZ.LIZIZ())) {
                iLIZLLL = 0;
            } else {
                iLIZLLL = -1;
            }
        } else {
            iLIZLLL = ((IMShareJoinGroupHandler) aLambdaS843S0100000_12.l0).LJIIIZ.LIZLLL();
        }
        return Integer.valueOf(iLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String path;
        File fileLIZ = C537720KwB.LIZ((Activity) aLambdaS843S0100000_12.l0);
        if (fileLIZ == null || (path = fileLIZ.getPath()) == null) {
            path = "";
        }
        if (TextUtils.isEmpty(path)) {
            DmtToast.makeNegativeToast((Activity) aLambdaS843S0100000_12.l0, "SD卡不可用").show();
            CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
        }
        C535900KtF.LJ("IOpenplatformService", "ChooseAvatarDialog click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        try {
            Gson gsonLIZJ = ((C0LFF) aLambdaS843S0100000_12.l0).LIZJ();
            ShareContext shareContextLJII = ((C0LFF) aLambdaS843S0100000_12.l0).LJII();
            if (shareContextLJII != null) {
                str = shareContextLJII.mMicroAppInfo;
            } else {
                str = null;
            }
            return (C0LEP) gsonLIZJ.fromJson(str, C0LEP.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ShareData$originMicroAppModel$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String string;
        Bundle extras;
        Intent intent = ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ;
        if (intent != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("open_share_sdk_from");
        } else {
            string = null;
        }
        ShareSDKFrom shareSDKFrom = ShareSDKFrom.OPEN_RECORD;
        if (!Intrinsics.areEqual(string, shareSDKFrom.getType())) {
            ShareSDKFrom shareSDKFrom2 = ShareSDKFrom.OPEN_SYSTEM_IM;
            if (!Intrinsics.areEqual(string, shareSDKFrom2.getType())) {
                return ShareSDKFrom.OPEN_SHARE;
            }
            return shareSDKFrom2;
        }
        return shareSDKFrom;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int i = ((C0LFF) aLambdaS843S0100000_12.l0).LJFF & 61440;
        if (i != 4096) {
            if (i != 8192) {
                if (i != 12288) {
                    return "";
                }
                return "h5_share";
            }
            return "sdk_share";
        }
        return "system_share";
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113a6c, AFLambdaS417S0000000_4.get$arr$(98));
        duxAlertDialogBuilder.title(R.string.__res_0x7f1164ee);
        duxAlertDialogBuilder.message(R.string.__res_0x7f1164ef);
        duxAlertDialogBuilder.cancelable(false);
        return duxAlertDialogBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String path;
        File fileLIZ = C537720KwB.LIZ((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0);
        if (fileLIZ == null || (path = fileLIZ.getPath()) == null) {
            path = "";
        }
        if (TextUtils.isEmpty(path)) {
            DmtToast.makeNegativeToast((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0, "SD卡不可用").show();
            CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
        }
        C535900KtF.LJ(((AuthCustomProfileActivity) aLambdaS843S0100000_12.l0).b, "ChooseAvatarDialog click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context;
        ContextProviderFactory contextProviderFactory;
        HideNavigationBarRightButtonMethod hideNavigationBarRightButtonMethod = (HideNavigationBarRightButtonMethod) aLambdaS843S0100000_12.l0;
        XContextProviderFactory contextProviderFactory2 = hideNavigationBarRightButtonMethod.getContextProviderFactory();
        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
            XContextProviderFactory contextProviderFactory3 = hideNavigationBarRightButtonMethod.getContextProviderFactory();
            if (contextProviderFactory3 != null) {
                context = (Context) contextProviderFactory3.provideInstance(Context.class);
            } else {
                context = null;
            }
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        return (Activity) context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context;
        ContextProviderFactory contextProviderFactory;
        OpenJumpProfileMethod openJumpProfileMethod = (OpenJumpProfileMethod) aLambdaS843S0100000_12.l0;
        XContextProviderFactory contextProviderFactory2 = openJumpProfileMethod.getContextProviderFactory();
        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
            XContextProviderFactory contextProviderFactory3 = openJumpProfileMethod.getContextProviderFactory();
            if (contextProviderFactory3 != null) {
                context = (Context) contextProviderFactory3.provideInstance(Context.class);
            } else {
                context = null;
            }
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        return (Activity) context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        QRSaveModule qRSaveModule = (QRSaveModule) aLambdaS843S0100000_12.l0;
        qRSaveModule.getClass();
        C19404610p7.LIZ("clickSave");
        Activity activity = qRSaveModule.LIZIZ;
        if (activity != null) {
            ((InterfaceC532120Kn9) qRSaveModule.LJFF.getValue()).LIZIZ(activity, new ALambdaS567S0200000_42(qRSaveModule, activity, 44));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        if (((Task) aLambdaS843S0100000_12.l0).isFaulted()) {
            Exception error = ((Task) aLambdaS843S0100000_12.l0).getError();
            CrashlyticsWrapper.log(6, "creative-tools", error.getMessage());
            Intrinsics.checkNotNull(error);
            CrashlyticsWrapper.log(6, "creative-tools", C444680HPb.LIZIZ(error));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return new ShareCallbackMob((C0LHN) ((SystemShareNewActivity) aLambdaS843S0100000_12.l0).u.getValue(), ((SystemShareNewActivity) aLambdaS843S0100000_12.l0).getShareLaunchTime(), ((SystemShareNewActivity) aLambdaS843S0100000_12.l0).getShareLaunchTime(), ((SystemShareNewActivity) aLambdaS843S0100000_12.l0).l);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Iterator<Function0<Unit>> it = ((RecordRatioComponentV2) aLambdaS843S0100000_12.l0).o.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((ArrayList) ((RecordRatioComponentV2) aLambdaS843S0100000_12.l0).o).clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String name;
        C0JX2 c0jx2 = (C0JX2) ((EffectPicTaskHandler) aLambdaS843S0100000_12.l0).k.getValue();
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        String str = AsyncAIEffectUtils.LIZIZ;
        EffectPicTaskHandler effectPicTaskHandler = (EffectPicTaskHandler) aLambdaS843S0100000_12.l0;
        Intent intentLIZJ = AsyncAIEffectUtils.LIZJ(effectPicTaskHandler.h, effectPicTaskHandler.b, effectPicTaskHandler.f);
        String str2 = AsyncAIEffectUtils.LIZJ;
        Effect effect = ((EffectPicTaskHandler) aLambdaS843S0100000_12.l0).h;
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        c0jx2.startAIGCTask(str, intentLIZJ, str2, name);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        IExternalService orNull;
        IEffectFetchService effectFetchService;
        ArrayList<String> stickerIdList = ((StickerPropDetailFragment) aLambdaS843S0100000_12.l0).getStickerIdList();
        if (stickerIdList != null && !stickerIdList.isEmpty() && (str = ((StickerPropDetailFragment) aLambdaS843S0100000_12.l0).z) != null && (orNull = IExternalService.Companion.getOrNull()) != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
            effectFetchService.preDownloadEffectUGC((String) CollectionsKt___CollectionsKt.getOrNull(stickerIdList, 0), str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ThreadExtensionKt.LIZIZ(new ALambdaS843S0100000_12((StickerPropDetailFragment) aLambdaS843S0100000_12.l0, 325));
        ((StickerPropDetailFragment) aLambdaS843S0100000_12.l0).getClass();
        AwemeAdRankUtilsKt.LIZJ(AFLambdaS309S0000000_12.get$arr$(470));
        StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS843S0100000_12.l0;
        stickerPropDetailFragment.getClass();
        ThreadExtensionKt.LIZIZ(new ALambdaS843S0100000_12(stickerPropDetailFragment, 324));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        IExternalService orNull;
        IEffectFetchService effectFetchService;
        ArrayList<String> stickerIdList = ((HalfStickerPropDetailFragment) aLambdaS843S0100000_12.l0).getStickerIdList();
        if (stickerIdList != null && !stickerIdList.isEmpty() && (str = ((HalfStickerPropDetailFragment) aLambdaS843S0100000_12.l0).effectSocialData) != null && (orNull = IExternalService.Companion.getOrNull()) != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
            effectFetchService.preDownloadEffectUGC((String) CollectionsKt___CollectionsKt.getOrNull(stickerIdList, 0), str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        SyntheticImageTask syntheticImageTask = (SyntheticImageTask) aLambdaS843S0100000_12.l0;
        Function1<List<String>, Unit> function1 = syntheticImageTask.f.LIZLLL;
        if (function1 != null) {
            List<Pair<C0SDQ, Integer>> list = syntheticImageTask.k;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0SDQ) ((Pair) it.next()).getFirst()).LIZ);
            }
            function1.invoke(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity fragmentActivityLJIIJ;
        Context context = ((View) aLambdaS843S0100000_12.l0).getContext();
        ViewModel viewModel = null;
        if (context == null || (fragmentActivityLJIIJ = UiExtKt.LJIIJ(context)) == null) {
            return null;
        }
        try {
            viewModel = new ViewModelProvider(fragmentActivityLJIIJ).get((Class<ViewModel>) C1311870k8M.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.not.mes.BasicNoticeViewHolder$viewModel$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (C1311870k8M) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Task.callInBackground(new ACallableS399S0100000_12((TeenHeaderDetailActivity) aLambdaS843S0100000_12.l0, 39)).continueWith(new AContinuationS663S0100000_12((TeenHeaderDetailActivity) aLambdaS843S0100000_12.l0, 28), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FragmentActivity activity = ((TeenSearchResultGeneralFragment) aLambdaS843S0100000_12.l0).getActivity();
        ViewModel viewModel = null;
        if (activity == null) {
            return null;
        }
        try {
            viewModel = new ViewModelProvider(activity).get((Class<ViewModel>) TeenSearchViewModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.fra.TeenSearchResultGeneralFragment$searchViewModel$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (TeenSearchViewModel) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[push] ");
        sb.append(((XBizEvent) aLambdaS843S0100000_12.l0).getClass().getSimpleName());
        sb.append(':');
        sb.append(GsonUtil.toJson((XBizEvent) aLambdaS843S0100000_12.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumed message ");
        sb.append(((XBizEvent) aLambdaS843S0100000_12.l0).getClass().getSimpleName());
        sb.append(' ');
        sb.append(GsonUtil.toJson((XBizEvent) aLambdaS843S0100000_12.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("nn", new CKTemplateSocialInfoHandler$searchList$2$1((CKTemplateSocialInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("n", new CKTemplateSocialInfoHandler$searchList$2$2((CKTemplateSocialInfoHandler) aLambdaS843S0100000_12.l0, null))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("nn", new CKTemplateUserInfoHandler$searchList$2$1((CKTemplateUserInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("n", new CKTemplateUserInfoHandler$searchList$2$2((CKTemplateUserInfoHandler) aLambdaS843S0100000_12.l0, null))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        InterfaceC679930Qey interfaceC679930Qey = ((C539330Kym) aLambdaS843S0100000_12.l0).n;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        C539330Kym c539330Kym = (C539330Kym) aLambdaS843S0100000_12.l0;
        Context context = c539330Kym.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1535, new CreativeStyleProgressBuilder());
        interfaceC679930QeyLIZ.show();
        c539330Kym.n = interfaceC679930QeyLIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Activity activityLJ = C2274291DtI.LJ((InfiniNextComponent) aLambdaS843S0100000_12.l0);
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = C2274291DtI.LJ((InfiniNextComponent) aLambdaS843S0100000_12.l0).getResources().getString(R.string.__res_0x7f116cb7);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1303, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        return interfaceC679930QeyLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().loadPrivacySettingFromKeva(((EditRootScene) aLambdaS843S0100000_12.l0).LLLLIILL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        boolean zBooleanValue;
        InterfaceC541490L5k callback = ((AdSimilarAdvertView) aLambdaS843S0100000_12.l0).getCallback();
        if (callback != null) {
            Boolean bool = ((AdSimilarAdvertView) aLambdaS843S0100000_12.l0).n.get(0);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            callback.LIZLLL(0, zBooleanValue);
        }
        InterfaceC541490L5k callback2 = ((AdSimilarAdvertView) aLambdaS843S0100000_12.l0).getCallback();
        if (callback2 != null) {
            callback2.onShowEnd();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        ((LyricChooseMusicFragment) aLambdaS843S0100000_12.l0).FV().setFocusable(true);
        ((LyricChooseMusicFragment) aLambdaS843S0100000_12.l0).FV().setFocusableInTouchMode(true);
        ((LyricChooseMusicFragment) aLambdaS843S0100000_12.l0).FV().requestFocus();
        EditText editTextFV = ((LyricChooseMusicFragment) aLambdaS843S0100000_12.l0).FV();
        final LyricChooseMusicFragment lyricChooseMusicFragment = (LyricChooseMusicFragment) aLambdaS843S0100000_12.l0;
        TimonTransmit.android_view_View_postDelayed(editTextFV, new Runnable() { // from class: X.1DN6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                Object systemService = lyricChooseMusicFragment.FV().getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(lyricChooseMusicFragment.FV(), 0);
                lyricChooseMusicFragment.SV(false);
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = lyricChooseMusicFragment.x;
                if (searchMusicIntermediateWrapper != null) {
                    searchMusicIntermediateWrapper.LJ();
                }
            }
        }, 300L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder((Activity) aLambdaS843S0100000_12.l0);
        duxAlertDialogBuilder.message(ResUtilKt.getString(R.string.__res_0x7f112e60));
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, ResUtilKt.getString(R.string.__res_0x7f112e5a), (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.positiveButton(ResUtilKt.getString(R.string.__res_0x7f112e5f), new ALambdaS949S0100000_12((Activity) aLambdaS843S0100000_12.l0, 14));
        duxAlertDialogBuilder.show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Context context = (Context) aLambdaS843S0100000_12.l0;
        if ((context instanceof FragmentActivity) && !((Activity) context).isDestroyed()) {
            return (C884030YfO) ViewModelProviders.of((FragmentActivity) ((Context) aLambdaS843S0100000_12.l0)).get(C884030YfO.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        if (TextUtils.isEmpty(((C536610KuO) aLambdaS843S0100000_12.l0).LIZLLL)) {
            DmtToast.makeNegativeToast(((C536610KuO) aLambdaS843S0100000_12.l0).LIZ, R.string.__res_0x7f1177ce).show();
            CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        VideoUploadFeature videoUploadFeature = (VideoUploadFeature) aLambdaS843S0100000_12.l0;
        videoUploadFeature.getClass();
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        Activity activity = videoUploadFeature.a.get();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 800);
        } else {
            videoUploadFeature.LIZIZ(0, "uploadFailed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DanmakuExtraStruct extra;
        String logo;
        C0XAQ c0xaq = (C0XAQ) aLambdaS843S0100000_12.l0;
        if (c0xaq.LIZ != 0 || ((extra = c0xaq.LIZJ.getExtra()) != null && (logo = extra.getLogo()) != null && logo.length() > 0)) {
            IConLoader iConLoader = IConLoader.LIZJ;
            final IConLoader iConLoader2 = IConLoader.LIZJ;
            final C0XAQ data = (C0XAQ) aLambdaS843S0100000_12.l0;
            iConLoader2.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            return new InterfaceC532020Kmz() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftIconLoad$1
                @Override // X.InterfaceC532020Kmz
                public final Object LIZ(Continuation<? super Bitmap> continuation) {
                    String logo2;
                    Object objCreateFailure;
                    C0XAQ c0xaq2 = data;
                    if (c0xaq2.LIZ != 0) {
                        return BitmapFactory.decodeResource(AppContextManager.INSTANCE.getApplicationContext().getResources(), data.LIZ);
                    }
                    IConLoader iConLoader3 = iConLoader2;
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                    DanmakuExtraStruct extra2 = c0xaq2.LIZJ.getExtra();
                    Object obj = null;
                    if (extra2 != null) {
                        logo2 = extra2.getLogo();
                    } else {
                        logo2 = null;
                    }
                    Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader$leftIconLoad$1$load$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                            Bitmap it = bitmap;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Continuation<Bitmap> continuation2 = safeContinuation;
                            Result.m1866constructorimpl(it);
                            continuation2.resumeWith(it);
                            return Unit.INSTANCE;
                        }
                    };
                    ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(c0xaq2, (C0XAQ) safeContinuation, (Continuation<? super Bitmap>) 32);
                    iConLoader3.getClass();
                    if (logo2 == null) {
                        aLambdaS537S0200000_12.invoke();
                    } else {
                        try {
                            objCreateFailure = Uri.parse(logo2);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dan.ul.com10.ico8", "lobitwca", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj = objCreateFailure;
                        }
                        iConLoader3.LIZIZ((Uri) obj, true, function1, aLambdaS537S0200000_12);
                    }
                    Object orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    return orThrow;
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        try {
            return Float.valueOf(Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((BrightTextConfig) aLambdaS843S0100000_12.l0).LIZLLL())) / 255.0f);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.BrightTextConfig$unselectedTextAlpha$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C504630Jju c504630JjuLJJLJ;
        C0KVA c0kvaLIZJ;
        IMFacialPicDownloadViewModel2 downloadViewModel;
        C504630Jju c504630JjuLJJLJ2;
        C0KVA c0kvaLIZ;
        IMFacialPicDownloadViewModel2 downloadViewModel2;
        IMFacialPicDownloadViewModel2 downloadViewModel3 = ((FacialGameCellLogic) aLambdaS843S0100000_12.l0).getDownloadViewModel();
        if (downloadViewModel3 != null) {
            downloadViewModel3.Yk1();
        }
        RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse = ((FacialGameCellLogic) aLambdaS843S0100000_12.l0).response;
        if (recognizeSenseExerciseGetResponse != null && (c504630JjuLJJLJ2 = recognizeSenseExerciseGetResponse.LJJLJ()) != null && (c0kvaLIZ = c504630JjuLJJLJ2.LIZ()) != null && (downloadViewModel2 = ((FacialGameCellLogic) aLambdaS843S0100000_12.l0).getDownloadViewModel()) != null) {
            downloadViewModel2.Zk1(c0kvaLIZ, (FacialGameCellLogic$processGuestResponse$2$1$1$1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processGuestResponse$2$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "game card processGuestResponse downloadAndDecryptPic 1", null);
                    return Unit.INSTANCE;
                }
            });
        }
        RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse2 = ((FacialGameCellLogic) aLambdaS843S0100000_12.l0).response;
        if (recognizeSenseExerciseGetResponse2 != null && (c504630JjuLJJLJ = recognizeSenseExerciseGetResponse2.LJJLJ()) != null && (c0kvaLIZJ = c504630JjuLJJLJ.LIZJ()) != null && (downloadViewModel = ((FacialGameCellLogic) aLambdaS843S0100000_12.l0).getDownloadViewModel()) != null) {
            downloadViewModel.Zk1(c0kvaLIZJ, (FacialGameCellLogic$processGuestResponse$2$1$2$1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic$processGuestResponse$2$1$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "game card processGuestResponse downloadAndDecryptPic 2", null);
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        EnterFileDownloadAndScanParams enterFileDownloadAndScanParams = ((FileDownloadAndScanViewModel) aLambdaS843S0100000_12.l0).a;
        String uri = enterFileDownloadAndScanParams.getUri();
        boolean z = true;
        if (uri.length() == 0) {
            uri = enterFileDownloadAndScanParams.getUrl();
        }
        String strHexDigest = Md5Utils.hexDigest(uri);
        AhaUtil.Companion.getClass();
        String strLIZIZ = C536350Kty.LIZIZ(enterFileDownloadAndScanParams.getUrl());
        if (strLIZIZ.length() <= 0) {
            z = false;
        }
        if (z) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLIZIZ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (C0L1B.LIZ(lowerCase)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strHexDigest);
                sb.append('.');
                sb.append(strLIZIZ);
                return StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strHexDigest);
        sb2.append('.');
        sb2.append(enterFileDownloadAndScanParams.getSuffix());
        return StringBuilderCache.release(sb2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Integer numValueOf;
        List<C503960Jip> effectList;
        String panelTitle;
        List<C503960Jip> effectList2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/vm, start fetch list by disk, return size = ");
        EffectPanelData effectPanelData = (EffectPanelData) aLambdaS843S0100000_12.l0;
        UrlModel topBackground = null;
        if (effectPanelData != null && (effectList2 = effectPanelData.getEffectList()) != null) {
            numValueOf = Integer.valueOf(effectList2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        MutableLiveData<EffectPanelData> mutableLiveData2 = EffectListStore.LIZ;
        EffectPanelData effectPanelData2 = (EffectPanelData) aLambdaS843S0100000_12.l0;
        if (effectPanelData2 != null) {
            effectList = effectPanelData2.getEffectList();
        } else {
            effectList = null;
        }
        EffectPanelData effectPanelData3 = (EffectPanelData) aLambdaS843S0100000_12.l0;
        if (effectPanelData3 != null) {
            panelTitle = effectPanelData3.getPanelTitle();
        } else {
            panelTitle = null;
        }
        EffectPanelData effectPanelData4 = (EffectPanelData) aLambdaS843S0100000_12.l0;
        if (effectPanelData4 != null) {
            topBackground = effectPanelData4.getTopBackground();
        }
        mutableLiveData2.setValue(new EffectPanelData(effectList, panelTitle, topBackground, Boolean.FALSE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Conversation conversation;
        if (((Boolean) ImBelongErrorReportSettings.LJ.getValue()).booleanValue() && (conversation = (Conversation) aLambdaS843S0100000_12.l0) != null) {
            final String strLIZ = C0FQE.LIZ();
            if (!ConversationExtKt.LJLLLLLL(conversation, strLIZ)) {
                IMModuleTag iMModuleTag = IMModuleTag.BELONG_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Wrong messages from conversation: ");
                sb.append(conversation.getConversationId());
                sb.append("  scene: session_show!");
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                final String conversationId = conversation.getConversationId();
                final int conversationType = conversation.getConversationType();
                new Object(strLIZ, conversationId, conversationType) { // from class: X.0CYB
                    public final String LIZ;
                    public final String LIZIZ;
                    public final int LIZJ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0CYB)) {
                            return false;
                        }
                        C0CYB c0cyb = (C0CYB) obj;
                        return Intrinsics.areEqual(this.LIZ, c0cyb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyb.LIZIZ) && this.LIZJ == c0cyb.LIZJ;
                    }

                    public final int hashCode() {
                        String str = this.LIZ;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        String str2 = this.LIZIZ;
                        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
                    }

                    public final String toString() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ChatCellErrBelongParams(curUid=");
                        sb2.append(this.LIZ);
                        sb2.append(", conversationId=");
                        sb2.append(this.LIZIZ);
                        sb2.append(", chatType=");
                        sb2.append(this.LIZJ);
                        sb2.append(')');
                        return StringBuilderCache.release(sb2);
                    }

                    {
                        this.LIZ = strLIZ;
                        this.LIZIZ = conversationId;
                        this.LIZJ = conversationType;
                    }
                };
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("conv_type", String.valueOf(conversationType));
                c1849320y7D.LJJIFFI("conv_ids", conversationId);
                c1849320y7D.LJJIFFI("account_curr_id", strLIZ);
                C1866710yZG.LJFF("im_conv_belong_error", c1849320y7D.builder());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((LabelTabSessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof GroupSessionInteract) {
                arrayList.add(obj);
            }
        }
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("songGroupLiveViewModelUpdate", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_observeViewModel groupLiveInfo change", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("size", Integer.valueOf(arrayList.size()))));
        ((LabelTabSessionListLogic) aLambdaS843S0100000_12.l0).batchRefresh(arrayList, "songGroupLiveViewModelUpdate", traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_workbench_delete_time", ((WorkBenchSessionInteract) aLambdaS843S0100000_12.l0).h);
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("WorkBenchSessionInteract_delete_op", true);
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        String str = ((WorkBenchSessionInteract) aLambdaS843S0100000_12.l0).a;
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJFF(str, traceLog);
        C1865790yXm.LJIL(0);
        C1861990yRe.LJFF().LJIIJJI(0);
        SessionPageEventUtils.LJIILJJIL("workbench_delete_click", AFLambdaS309S0000000_12.get$arr$(253), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((SongGroupRefreshTask) aLambdaS843S0100000_12.l0).c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof GroupSessionInteract) {
                arrayList.add(obj);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("songGroupLiveViewModel start refresh request with ");
        sb.append(arrayList.size());
        sb.append(" items");
        NoticeSessionUtilsKt.LIZLLL("ripsSession/batchRefresh", StringBuilderCache.release(sb));
        ((SongGroupRefreshTask) aLambdaS843S0100000_12.l0).a.batchRefresh(arrayList, "songGroupLiveViewModel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        if (((WorkBenchCellSession) aLambdaS843S0100000_12.l0).LJIILL() > 0) {
            ((WorkBenchCellSession) aLambdaS843S0100000_12.l0).LJJJJIZL(0);
            C1754050vdY.LJ().LIZ.storeBoolean("key_workbench_is_stick", false);
        } else {
            ((WorkBenchCellSession) aLambdaS843S0100000_12.l0).LJJJJIZL(50);
            C1754050vdY.LJ().LIZ.storeBoolean("key_workbench_is_stick", true);
        }
        SessionPageEventUtils.LJIILJJIL("workbench_top_click", AFLambdaS309S0000000_12.get$arr$(276), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        try {
            Application applicationLIZJ = ((MaterialDownloadController) aLambdaS843S0100000_12.l0).LIZJ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZJ, "<get-application>(...)");
            File fileLIZIZ = ClassroomDirs.LIZIZ(applicationLIZJ);
            Application applicationLIZJ2 = ((MaterialDownloadController) aLambdaS843S0100000_12.l0).LIZJ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZJ2, "<get-application>(...)");
            return C1277380jEj.LIZLLL(fileLIZIZ, ClassroomDirs.LIZJ(applicationLIZJ2), ((MaterialDownloadController) aLambdaS843S0100000_12.l0).LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.cla3.br.fil39.MaterialDownloadController$diskLruManager$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ClassroomFileDownloadControlMethod.companion -> DisLruManager open failed with exception: ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "log_tag_material", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String notExistDialogTitle;
        String notExistDialogBtnText;
        FacialGuessShootInfo facialGuessShootInfo = SpringFacialSettings.LIZ().getFacialGuessShootInfo();
        FragmentActivity fragmentActivityRequireActivity = ((IMGuessFacialFragment) aLambdaS843S0100000_12.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivityRequireActivity);
        if (facialGuessShootInfo != null) {
            notExistDialogTitle = facialGuessShootInfo.getNotExistDialogTitle();
        } else {
            notExistDialogTitle = null;
        }
        duxAlertDialogBuilder.title(notExistDialogTitle);
        duxAlertDialogBuilder.horizontalButton();
        if (facialGuessShootInfo == null || (notExistDialogBtnText = facialGuessShootInfo.getNotExistDialogBtnText()) == null) {
            notExistDialogBtnText = "我知道了";
        }
        duxAlertDialogBuilder.positiveButton(notExistDialogBtnText, new ALambdaS939S0100000_2((IMGuessFacialFragment) aLambdaS843S0100000_12.l0, 18));
        duxAlertDialogBuilder.show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        if (((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ() != 8192) {
            return "original";
        }
        String str = ((C0LFF) aLambdaS843S0100000_12.l0).LJ;
        if (!Intrinsics.areEqual(str, "aw889s25wozf8s7e") && !Intrinsics.areEqual(str, "aw7c4z4ej0o3efzd")) {
            if (!Intrinsics.areEqual(str, "awli4y4n2of8jsz1") && !Intrinsics.areEqual(str, "awputikpi6ubuvj7")) {
                if (!CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new String[]{"awqno95odfi884jh", "awbojmysanphc8b0"}), str)) {
                    return "original";
                }
                return "retouch_sync";
            }
            return "beautyme_sync";
        }
        return "lv_sync";
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        FullScreenFeedFragment feedFragment = ((PadGameSkyViewNew) aLambdaS843S0100000_12.l0).getFeedFragment();
        if (feedFragment != null) {
            PadGameSkyViewNew padGameSkyViewNew = (PadGameSkyViewNew) aLambdaS843S0100000_12.l0;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            final Application application = (Application) applicationContext;
            C0G9K c0g9k = (C0G9K) new ViewModelProvider(feedFragment, new ViewModelProvider.Factory(application) { // from class: X.0GoQ
                public final Application a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                {
                    Intrinsics.checkNotNullParameter(application, "mApplication");
                    this.a = application;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    if (modelClass.isAssignableFrom(C0G9K.class)) {
                        return new C0G9K(this.a);
                    }
                    throw new IllegalArgumentException("Unknown ViewModel class");
                }
            }).get(C0G9K.class);
            MutableLiveData<C0G9M> mutableLiveData = c0g9k.b;
            Object context = padGameSkyViewNew.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) context, new C510500JtN(new ALambdaS922S0100000_38(padGameSkyViewNew, 622)));
            MutableLiveData<C407860FsD> mutableLiveData2 = c0g9k.c;
            Object context2 = padGameSkyViewNew.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData2.observe((LifecycleOwner) context2, new C510500JtN(new ALambdaS922S0100000_38(padGameSkyViewNew, 623)));
            padGameSkyViewNew.padGameSLViewModel = c0g9k;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Object objLJII = ((PoiImageEditingRootScene) aLambdaS843S0100000_12.l0).a.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) objLJII;
        List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
        Iterator<T> it = imageAlbumItems.iterator();
        while (it.hasNext()) {
            arrayList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getFilePath());
        }
        return videoPublishEditModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        final C755690Tds<SynthetiseResult> c755690TdsCreateVideoSynthesisFuture$default = IShortVideoFutureDelegate.DefaultImpls.createVideoSynthesisFuture$default(new C748080TFz(), ((SaveVideoToLocalPublishEntrance) aLambdaS843S0100000_12.l0).getModel(), null, 2, null);
        Intrinsics.checkNotNullExpressionValue(c755690TdsCreateVideoSynthesisFuture$default, "createVideoSynthesisFuture$default(...)");
        ((SaveVideoToLocalPublishEntrance) aLambdaS843S0100000_12.l0).showDialogCancelBtn(c755690TdsCreateVideoSynthesisFuture$default);
        final SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance = (SaveVideoToLocalPublishEntrance) aLambdaS843S0100000_12.l0;
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance$doVideoSynthetic$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SaveVideoToLocalPublishEntrance.ISaveVideoToLocalListener iSaveVideoToLocalListener = saveVideoToLocalPublishEntrance.saveVideoToLocalListener;
                if (iSaveVideoToLocalListener != null) {
                    iSaveVideoToLocalListener.onProgress(c755690TdsCreateVideoSynthesisFuture$default.h.get());
                }
            }
        };
        Executor executor = Task.UI_THREAD_EXECUTOR;
        synchronized (c755690TdsCreateVideoSynthesisFuture$default) {
            c755690TdsCreateVideoSynthesisFuture$default.i.put(runnable, executor);
            if (c755690TdsCreateVideoSynthesisFuture$default.h.get() > 0) {
                executor.execute(runnable);
            }
        }
        final SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance2 = (SaveVideoToLocalPublishEntrance) aLambdaS843S0100000_12.l0;
        c755690TdsCreateVideoSynthesisFuture$default.LIZLLL(Task.BACKGROUND_EXECUTOR, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance$doVideoSynthetic$1$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                saveVideoToLocalPublishEntrance2.onCompileComplete();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$335(kotlin.jvm.internal.ALambdaS843S0100000_12 r2) {
        /*
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r1 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r1
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r1.LJJL()
            r2 = 1
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r1.LJJL()
            java.util.List r0 = r0.getImageAlbumItems()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r1.LJJL()
            java.util.List r1 = r0.getImageAlbumItems()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L36
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L36
        L30:
            r2 = 0
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L36:
            java.util.Iterator r1 = r1.iterator()
        L3a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = (com.ss.android.ugc.aweme.images.ImageEditBean) r0
            com.ss.android.ugc.aweme.images.ImageStickerInfo r0 = r0.getStickerInfo()
            java.util.ArrayList r0 = r0.getStickers()
            int r0 = r0.size()
            if (r0 <= 0) goto L3a
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS843S0100000_12.invoke$335(kotlin.jvm.internal.ALambdaS843S0100000_12):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("c", new CKTemplateWeatherInfoHandler$searchList$2$1((CKTemplateWeatherInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("f", new CKTemplateWeatherInfoHandler$searchList$2$2((CKTemplateWeatherInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("w", new CKTemplateWeatherInfoHandler$searchList$2$3((CKTemplateWeatherInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("sunrise", new CKTemplateWeatherInfoHandler$searchList$2$4((CKTemplateWeatherInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("sunset", new CKTemplateWeatherInfoHandler$searchList$2$5((CKTemplateWeatherInfoHandler) aLambdaS843S0100000_12.l0, null))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        JsonObject jsonObject;
        Integer numValueOf;
        Object valueSafely = SettingsManager.getInstance().getValueSafely("guide_button_config", JsonObject.class, null);
        if ((valueSafely instanceof JsonObject) && (jsonObject = (JsonObject) valueSafely) != null) {
            Aweme aweme = ((LightningBottomRecordGuideActionPresenter) aLambdaS843S0100000_12.l0).j;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getGuideBtnType());
            } else {
                numValueOf = null;
            }
            JsonElement jsonElement = jsonObject.get(String.valueOf(numValueOf));
            if (jsonElement != null) {
                try {
                    return (C1374810lls) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), jsonElement, C1374810lls.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.sto2.pre.LightningBottomRecordGuideActionPresenter$config$2", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LJFF(LifecycleKt.getCoroutineScope(((DowngradeAlbumLivePhotoApi) aLambdaS843S0100000_12.l0).getLifecycle()));
        DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi = (DowngradeAlbumLivePhotoApi) aLambdaS843S0100000_12.l0;
        MutableLiveData<C526060KdN> mutableLiveData = ((ChooseMediaViewModel) downgradeAlbumLivePhotoApi.b.getValue(downgradeAlbumLivePhotoApi, DowngradeAlbumLivePhotoApi.h[0])).f8571m;
        DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi2 = (DowngradeAlbumLivePhotoApi) aLambdaS843S0100000_12.l0;
        mutableLiveData.observe(downgradeAlbumLivePhotoApi2, new C525900Kd7(new ALambdaS896S0100000_12(downgradeAlbumLivePhotoApi2, 110)));
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(((DowngradeAlbumLivePhotoApi) aLambdaS843S0100000_12.l0).getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2((DowngradeAlbumLivePhotoApi) aLambdaS843S0100000_12.l0, null), 2, null);
        return 2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        DialogFragment closeFriendsExplanationPanel;
        FragmentManager fragmentManager = (FragmentManager) aLambdaS843S0100000_12.l0;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("CloseFriendsExplanationPanel");
        if (fragmentFindFragmentByTag instanceof CloseFriendsExplanationPanel) {
            closeFriendsExplanationPanel = (DialogFragment) fragmentFindFragmentByTag;
        } else {
            closeFriendsExplanationPanel = null;
        }
        if (closeFriendsExplanationPanel == null) {
            closeFriendsExplanationPanel = new CloseFriendsExplanationPanel();
        }
        try {
            if (!closeFriendsExplanationPanel.isAdded()) {
                closeFriendsExplanationPanel.show(fragmentManager, "CloseFriendsExplanationPanel");
                return closeFriendsExplanationPanel;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.di.clo53", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String strC = O.C("CloseFriendsExplanationPanel, e: ", e.getMessage());
            SocialLog socialLog = SocialLog.LIZ;
            SocialLog.LJ(6, "cf_select_panel", strC, e);
        }
        return closeFriendsExplanationPanel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS843S0100000_12 aLambdaS843S0100000_12) throws NumberFormatException {
        Activity ownerActivity;
        String adFrom;
        String rit;
        String creatorID;
        final C524010Ka4 c524010Ka4 = (C524010Ka4) aLambdaS843S0100000_12.l0;
        IBDXBridgeContext iBDXBridgeContext = c524010Ka4.f;
        Activity ownerActivity2 = null;
        if (iBDXBridgeContext != null) {
            ownerActivity = iBDXBridgeContext.getOwnerActivity();
        } else {
            ownerActivity = null;
        }
        int i = 0;
        if (ownerActivity == null) {
            c524010Ka4.LIZIZ(0, "no context");
        } else {
            IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
            IBDXBridgeContext iBDXBridgeContext2 = c524010Ka4.f;
            if (iBDXBridgeContext2 != null) {
                ownerActivity2 = iBDXBridgeContext2.getOwnerActivity();
            }
            Intrinsics.checkNotNull(ownerActivity2);
            InterfaceC524000Ka3 interfaceC524000Ka3 = c524010Ka4.e;
            String str = "";
            if (interfaceC524000Ka3 == null || (adFrom = interfaceC524000Ka3.getAdFrom()) == null) {
                adFrom = "";
            }
            InterfaceC524000Ka3 interfaceC524000Ka32 = c524010Ka4.e;
            if (interfaceC524000Ka32 != null && (creatorID = interfaceC524000Ka32.getCreatorID()) != null) {
                str = creatorID;
            }
            InterfaceC524000Ka3 interfaceC524000Ka33 = c524010Ka4.e;
            if (interfaceC524000Ka33 != null && (rit = interfaceC524000Ka33.getRit()) != null) {
                i = Integer.parseInt(rit);
            }
            iRewardedAdSdkServiceLIZ.showRewardVideoAdV2(ownerActivity2, adFrom, str, i, c524010Ka4.d, new InterfaceC21457118rO() { // from class: X.0Ka5
                @Override // X.InterfaceC21457118rO
                public final void LIZIZ(int i2, int i3) {
                }

                @Override // X.InterfaceC21457118rO
                public final void onClose() {
                }

                @Override // X.InterfaceC21457118rO
                public final void onSuccess() {
                }

                @Override // X.InterfaceC21457118rO
                public final void LIZ(final C12CW params) throws JSONException {
                    Intrinsics.checkNotNullParameter(params, "params");
                    c524010Ka4.i = System.currentTimeMillis();
                    final C524010Ka4 c524010Ka42 = c524010Ka4;
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<InterfaceC516350K6s> completionBlock = c524010Ka42.g;
                    if (completionBlock != null) {
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, new InterfaceC516350K6s(params, c524010Ka42) { // from class: X.0Ka6
                            public Number LIZ = 1;
                            public Map<String, ? extends Object> LIZIZ;
                            public final Map<String, Object> LIZJ;

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final Map<String, Object> convert() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC516350K6s
                            public final Map<String, Object> getInfo() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC516350K6s
                            public final Number getRewardStatus() {
                                return this.LIZ;
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                            public final JSONObject toJSON() {
                                return ECHybridGsonUtilKt.toJSONObject(this.LIZJ);
                            }

                            @Override // X.InterfaceC516350K6s
                            public final void setInfo(Map<String, ? extends Object> map) {
                                this.LIZIZ = map;
                            }

                            @Override // X.InterfaceC516350K6s
                            public final void setRewardStatus(Number number) {
                                this.LIZ = number;
                            }

                            {
                                this.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("watched_time", Integer.valueOf(params.LIZ)));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                this.LIZJ = linkedHashMap;
                                if (params.LIZJ > 0) {
                                    linkedHashMap.put("rewardStatus", 1);
                                } else {
                                    linkedHashMap.put("rewardStatus", 0);
                                }
                                linkedHashMap.put("info", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("watched_time", Integer.valueOf(params.LIZ))));
                                linkedHashMap.put("loadSuccessTime", Long.valueOf(c524010Ka42.i));
                            }
                        }, null, 2, null);
                    }
                    C524010Ka4 c524010Ka43 = c524010Ka4;
                    JSONObject jSONObjectLIZ = c524010Ka43.LIZ();
                    jSONObjectLIZ.put("status", 1);
                    jSONObjectLIZ.put("loadSuccessTime", c524010Ka43.i);
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_video_ad_event", jSONObjectLIZ, "com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.EcMallOpenAdRewardMethod", "com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.EcMallOpenAdRewardMethod", "reportSuccess", "()V", "0");
                }

                @Override // X.InterfaceC21457118rO
                public final void onError(int i2, String str2, JSONObject jSONObject) {
                    C524010Ka4 c524010Ka42 = c524010Ka4;
                    if (str2 == null) {
                        str2 = "IRewardedVideoAdShowListener onError";
                    }
                    c524010Ka42.LIZIZ(i2, str2);
                }
            }, new InterfaceC1149120ftr() { // from class: X.0Ka7
                @Override // X.InterfaceC1149120ftr
                public final void LIZ(C19761912Dm c19761912Dm, int i2, C19862512gm callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }

                @Override // X.InterfaceC1149120ftr
                public final void LIZIZ(int i2, C18PW callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                }
            }, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        try {
            CreativeMonitorExperiment.LJII("flashback_status_check", new ALambdaS896S0100000_12((IExternalService) aLambdaS843S0100000_12.l0, 299));
            ((IExternalService) aLambdaS843S0100000_12.l0).memoriesService().privateService().getRemotePrivateFlashEntrance();
            ((IExternalService) aLambdaS843S0100000_12.l0).memoriesService().themeVideoService().cleanOutdatedData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.MemoriesPrefetchTask$run$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILIIL(C418110GKw.LIZIZ, O.C("MemoriesPrefetchTask error. ", e.getMessage()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        IDocumentProxyService iDocumentProxyServiceLIZIZ;
        final FileDownloadAndScanActivity fileDownloadAndScanActivity = (FileDownloadAndScanActivity) aLambdaS843S0100000_12.l0;
        fileDownloadAndScanActivity.s = false;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDocumentProxyService.class, false);
        if (serviceFromMap != null) {
            iDocumentProxyServiceLIZIZ = (IDocumentProxyService) serviceFromMap;
        } else {
            iDocumentProxyServiceLIZIZ = DocumentProxyServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iDocumentProxyServiceLIZIZ, "getService(...)");
        IReaderViewProxy iReaderViewProxyCreateReaderView = iDocumentProxyServiceLIZIZ.createReaderView(fileDownloadAndScanActivity);
        if (iReaderViewProxyCreateReaderView == null) {
            Logger.throwException(new RuntimeException("createReaderView failed"));
        } else {
            fileDownloadAndScanActivity.j = iReaderViewProxyCreateReaderView;
            iReaderViewProxyCreateReaderView.setListener(new IReaderViewProxy.Listener() { // from class: X.0Ktu
                @Override // com.bd.im.model.IReaderViewProxy.Listener
                public final void onInfo(int i, Bundle bundle) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInfo what:");
                    sb.append(i);
                    sb.append(" data:");
                    sb.append(bundle);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                }

                @Override // com.bd.im.model.IReaderViewProxy.Listener
                public final void onError(int i, Bundle bundle) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError what:");
                    sb.append(i);
                    sb.append(" data:");
                    sb.append(bundle);
                    sb.append(' ');
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    fileDownloadAndScanActivity.h4().f.postValue(5);
                }

                @Override // com.bd.im.model.IReaderViewProxy.Listener
                public final void onReport(String str, JSONObject jSONObject) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReport event:");
                    sb.append(str);
                    sb.append(" params:");
                    sb.append(jSONObject);
                    sb.append(' ');
                    IMLog.LIZ(StringBuilderCache.release(sb));
                }
            });
            iReaderViewProxyCreateReaderView.setHeaderTabView((RecyclerView) fileDownloadAndScanActivity.h.getValue());
            ((ViewGroup) fileDownloadAndScanActivity.g.getValue()).addView(iReaderViewProxyCreateReaderView.getRealView(), -1, -1);
            Integer value = fileDownloadAndScanActivity.h4().f.getValue();
            if (value != null && value.intValue() == 6) {
                fileDownloadAndScanActivity.Y3();
                String path = fileDownloadAndScanActivity.h4().Yk1().getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                IReaderViewProxy.DefaultImpls.openBook$default(iReaderViewProxyCreateReaderView, path, null, null, 6, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((LabelTabSessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMSessionInteract iMSessionInteract = (IMSessionInteract) next;
            if (iMSessionInteract.LJJI() != iMSessionInteract.LJIIJ().LJIIJJI() || !Intrinsics.areEqual(iMSessionInteract.LJIJJ().LIZ().LIZIZ(), iMSessionInteract.LJIIJ().getContent().LIZIZ())) {
                arrayList2.add(next);
            }
        }
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("userActiveViewModelUpdate", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_observeViewModel activeStatusUpdate change", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("size", Integer.valueOf(arrayList2.size()))));
        ((LabelTabSessionListLogic) aLambdaS843S0100000_12.l0).batchRefresh(arrayList2, "userActiveViewModelUpdate", traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((SessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof SingleSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            SingleSessionInteract sessionInteract = (SingleSessionInteract) next;
            Intrinsics.checkNotNullParameter(sessionInteract, "sessionInteract");
            IMUser iMUser = sessionInteract.LJIJJ().LJJIFFI;
            if (iMUser != null && iMUser.getFollowStatus() == 2 && C20553215Nv.LIZIZ.LJIJJ(sessionInteract.LJIJI().getConversationId()) != StreakState.LIGHT_DOWN) {
                arrayList2.add(next);
            }
        }
        Collection<SessionInteract> collectionValues2 = ((SessionListLogic) aLambdaS843S0100000_12.l0).getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collectionValues2) {
            if (obj2 instanceof GroupSessionInteract) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            IMSessionInteract sessionInteract2 = (IMSessionInteract) next2;
            Intrinsics.checkNotNullParameter(sessionInteract2, "sessionInteract");
            if (C20553215Nv.LIZIZ.LJIJJ(sessionInteract2.LJIJI().getConversationId()) != StreakState.LIGHT_DOWN) {
                arrayList4.add(next2);
            }
        }
        SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS843S0100000_12.l0;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.addAll(arrayList2);
        arrayList5.addAll(arrayList4);
        sessionListLogic.batchRefresh(arrayList5, "onFireSwitchUpdate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Collection<SessionInteract> collectionValues = ((UserActiveRefreshTask) aLambdaS843S0100000_12.l0).c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMSessionInteract iMSessionInteract = (IMSessionInteract) next;
            if (iMSessionInteract.LJJI() == iMSessionInteract.LJIIJ().LJIIJJI() && Intrinsics.areEqual(iMSessionInteract.LJIJJ().LIZ().LIZIZ(), iMSessionInteract.LJIIJ().getContent().LIZIZ())) {
                C1860610yPQ.LIZ.getClass();
                if (C1860610yPQ.LJFF(iMSessionInteract)) {
                }
            }
            arrayList2.add(next);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userActiveViewModel start refresh request with ");
        sb.append(arrayList2.size());
        sb.append(" items");
        NoticeSessionUtilsKt.LIZLLL("ripsSession/batchRefresh", StringBuilderCache.release(sb));
        ((UserActiveRefreshTask) aLambdaS843S0100000_12.l0).a.batchRefresh(arrayList2, "userActiveViewModel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        C0LG2 c0lg2LJ;
        C0LGA c0lgaLJI;
        C0LG6 c0lg6LJ;
        Map<String, Boolean> mapLIZ;
        Boolean bool;
        if (((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ() == 4096) {
            C543730LEa c543730LEa = ((C0LFF) aLambdaS843S0100000_12.l0).LJJIJLIJ;
            if (c543730LEa != null && (c0lg2LJ = c543730LEa.LJ()) != null && (c0lgaLJI = c0lg2LJ.LJI()) != null && (c0lg6LJ = c0lgaLJI.LJ()) != null && (mapLIZ = c0lg6LJ.LIZ()) != null && (bool = mapLIZ.get("hashtag")) != null && bool.booleanValue() && ((C0LFF) aLambdaS843S0100000_12.l0).LJII() != null) {
                ShareContext shareContextLJII = ((C0LFF) aLambdaS843S0100000_12.l0).LJII();
                Intrinsics.checkNotNull(shareContextLJII);
                if (!CollectionUtils.isEmpty(shareContextLJII.getHashTags())) {
                    ArrayList arrayList = new ArrayList();
                    ShareContext shareContextLJII2 = ((C0LFF) aLambdaS843S0100000_12.l0).LJII();
                    Intrinsics.checkNotNull(shareContextLJII2);
                    int size = shareContextLJII2.getHashTags().size();
                    for (int i = 0; i < size; i++) {
                        AVChallenge aVChallenge = new AVChallenge();
                        ShareContext shareContextLJII3 = ((C0LFF) aLambdaS843S0100000_12.l0).LJII();
                        Intrinsics.checkNotNull(shareContextLJII3);
                        aVChallenge.challengeName = shareContextLJII3.getHashTags().get(i);
                        arrayList.add(aVChallenge);
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0LG3] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.aweme.openplatform.share.handler.from.ShareFromH5Handler] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0LFv] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler] */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareMixHandler] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0LD9] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0LDQ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareImageHandler] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0LDG] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0LDF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$245(kotlin.jvm.internal.ALambdaS843S0100000_12 r5) {
        /*
            com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl r3 = new com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl
            r3.<init>()
            java.lang.Object r0 = r5.l0
            X.0LFF r0 = (X.C0LFF) r0
            int r0 = r0.LJFF
            r1 = r0 & 255(0xff, float:3.57E-43)
            r4 = 2
            r2 = 1
            if (r1 == r2) goto L7f
            if (r1 == r4) goto L79
            r0 = 3
            if (r1 == r0) goto L73
            r0 = 4
            if (r1 == r0) goto L6d
            r0 = 5
            if (r1 == r0) goto L67
            r0 = 7
            if (r1 != r0) goto L25
            X.0LDG r0 = new X.0LDG
            r0.<init>(r3)
        L24:
            r3 = r0
        L25:
            java.lang.Object r0 = r5.l0
            X.0LFF r0 = (X.C0LFF) r0
            int r1 = r0.LIZIZ()
            r0 = 4096(0x1000, float:5.74E-42)
            if (r1 == r0) goto L61
            r0 = 8192(0x2000, float:1.14794E-41)
            if (r1 == r0) goto L5b
            r0 = 12288(0x3000, float:1.7219E-41)
            if (r1 == r0) goto L55
            r0 = 16384(0x4000, float:2.2959E-41)
            if (r1 != r0) goto L43
            X.0LFv r0 = new X.0LFv
            r0.<init>(r3)
        L42:
            r3 = r0
        L43:
            java.lang.Object r0 = r5.l0
            X.0LFF r0 = (X.C0LFF) r0
            int r0 = r0.LJIJJLI
            r0 = r0 & 15
            if (r0 == r2) goto L86
            if (r0 != r4) goto L85
            X.0LD7 r0 = new X.0LD7
            r0.<init>(r3)
            return r0
        L55:
            com.ss.android.ugc.aweme.openplatform.share.handler.from.ShareFromH5Handler r0 = new com.ss.android.ugc.aweme.openplatform.share.handler.from.ShareFromH5Handler
            r0.<init>(r3)
            goto L42
        L5b:
            X.0LG3 r0 = new X.0LG3
            r0.<init>(r3)
            goto L42
        L61:
            X.0LDF r0 = new X.0LDF
            r0.<init>(r3)
            goto L42
        L67:
            X.0LDQ r0 = new X.0LDQ
            r0.<init>(r3)
            goto L24
        L6d:
            X.0LD9 r0 = new X.0LD9
            r0.<init>(r3)
            goto L24
        L73:
            com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareMixHandler r0 = new com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareMixHandler
            r0.<init>(r3)
            goto L24
        L79:
            com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler r0 = new com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler
            r0.<init>(r3)
            goto L24
        L7f:
            com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareImageHandler r0 = new com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareImageHandler
            r0.<init>(r3)
            goto L24
        L85:
            return r3
        L86:
            X.0LD6 r0 = new X.0LD6
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS843S0100000_12.invoke$245(kotlin.jvm.internal.ALambdaS843S0100000_12):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        long jCurrentTimeMillis;
        Bundle extras = ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getIntent().getExtras();
        long shareLaunchTime = 0;
        if (extras != null && extras.getLong("_aweme_open_sdk_params_sdk_launch_time", 0L) > 0) {
            Bundle extras2 = ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getIntent().getExtras();
            if (extras2 != null) {
                shareLaunchTime = extras2.getLong("_aweme_open_sdk_params_sdk_launch_time", 0L);
            }
        } else {
            shareLaunchTime = ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getShareLaunchTime();
        }
        ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getIntent().putExtra("_aweme_open_sdk_params_sdk_launch_time", shareLaunchTime);
        ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getIntent().putExtra("_aweme_open_sdk_parmas_share_start_time_from_dy", ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getShareLaunchTime());
        ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getIntent().putExtra("_aweme_open_sdk_params_cold_start", C0LHO.LIZ());
        ((OpenCameraActivity) aLambdaS843S0100000_12.l0).getIntent().putExtra("open_share_sdk_from", ShareSDKFrom.OPEN_RECORD.getType());
        OpenCameraActivity openCameraActivity = (OpenCameraActivity) aLambdaS843S0100000_12.l0;
        C544440LGt.LIZLLL(openCameraActivity, openCameraActivity.getIntent());
        OpenCameraActivity openCameraActivity2 = (OpenCameraActivity) aLambdaS843S0100000_12.l0;
        Intent intent = openCameraActivity2.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        Long l = ((OpenCameraActivity) aLambdaS843S0100000_12.l0).launchTime;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        C0LFF c0lff = new C0LFF(openCameraActivity2, intent, null, jCurrentTimeMillis, true, 4);
        List<String> list = Utils.LIZ;
        Utils.LIZIZ(c0lff.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("creation_id", c0lff.LIZLLL()), TuplesKt.to("open_platform_share_from", "sdk"), TuplesKt.to("open_land_page_type", "shoot_page")));
        return c0lff;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$291(kotlin.jvm.internal.ALambdaS843S0100000_12 r11) {
        /*
            java.lang.Object r9 = r11.l0
            com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent r9 = (com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent) r9
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r9.e
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            r4 = 0
            if (r0 == 0) goto Le4
            com.ss.ugc.aweme.creation.BizData r1 = r0.getBizData()
        Lf:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataCompat
            if (r0 == 0) goto Le1
            com.ss.android.ugc.aweme.services.composer.common.BizDataCompat r1 = (com.ss.android.ugc.aweme.services.composer.common.BizDataCompat) r1
            if (r1 == 0) goto Le1
            java.util.Map r1 = r1.getComposerPassData()
            if (r1 == 0) goto Le1
            com.ss.android.ugc.aweme.services.composer.common.PassDataType r0 = com.ss.android.ugc.aweme.services.composer.common.PassDataType.IM_SHARE
            java.lang.Object r8 = r1.get(r0)
            com.ss.android.ugc.aweme.services.composer.common.ComposerPassData r8 = (com.ss.android.ugc.aweme.services.composer.common.ComposerPassData) r8
        L25:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel r8 = (com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel) r8
            if (r8 == 0) goto Lde
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r8.getPreloadEffect()
        L31:
            java.lang.String r3 = X.C243000q1.LIZ()
            java.lang.String r6 = " has cache"
            java.lang.String r5 = "preloadEffect "
            r7 = 1
            r10 = 0
            if (r1 == 0) goto Lc2
            kotlin.Lazy r0 = r9.f
            java.lang.Object r0 = r0.getValue()
            X.0GDR r0 = (X.C0GDR) r0
            if (r0 == 0) goto Lc2
            boolean r0 = r0.LJIJJ(r1)
            if (r0 != r7) goto Lc2
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r3)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger.LIZIZ(r0)
        L61:
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent r0 = (com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent) r0
            kotlin.Lazy r0 = r0.i
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.FacialGuessShootInfo r0 = (com.ss.android.ugc.aweme.im.FacialGuessShootInfo) r0
            java.lang.String r8 = r0.getSplitFaceEffectId()
            if (r8 != 0) goto L75
            java.lang.String r8 = ""
        L75:
            r0 = 620(0x26c, float:8.69E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r3 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r3 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r3
            X.0GU1 r2 = X.C542590L9q.LIZIZ()
            java.util.HashMap<java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = X.C542590L9q.LIZ
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r0.get(r8)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            if (r0 == 0) goto Lb1
            boolean r0 = r2.LJIJJ(r0)
            if (r0 == 0) goto Lb1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r8)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger.LIZIZ(r0)
            if (r3 == 0) goto Lae
            java.lang.String r0 = "success"
            r3.invoke(r0)
        Lae:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb1:
            java.lang.String[] r0 = new java.lang.String[r7]
            r0[r10] = r8
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            X.0L9z r0 = new X.0L9z
            r0.<init>()
            r2.LIZ(r1, r4, r0)
            goto Lae
        Lc2:
            kotlin.Lazy r0 = r9.f
            java.lang.Object r2 = r0.getValue()
            X.0GU1 r2 = (X.C0GU1) r2
            if (r2 == 0) goto L61
            java.lang.String[] r0 = new java.lang.String[r7]
            r0[r10] = r3
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            X.0LA0 r0 = new X.0LA0
            r0.<init>()
            r2.LIZ(r1, r4, r0)
            goto L61
        Ldd:
            r8 = r4
        Lde:
            r1 = r4
            goto L31
        Le1:
            r8 = r4
            goto L25
        Le4:
            r1 = r4
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS843S0100000_12.invoke$291(kotlin.jvm.internal.ALambdaS843S0100000_12):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS843S0100000_12 aLambdaS843S0100000_12) throws IOException {
        if (C229100nm.LIZ) {
            C422830GbG.LIZ(((ShootExecutor) aLambdaS843S0100000_12.l0).LIZ, new IFlowResultCallback() { // from class: X.0KNm
                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final String getCallbackTag() {
                    return "AiCameraLauncher.CallbackTag";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                    RecordPhotoResult recordPhotoResult;
                    RecordPhotoResult recordPhotoResult2;
                    Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                    Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                    Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                    String localPath = null;
                    if (flowPage == FlowPage.CAMERA) {
                        if (Intrinsics.areEqual(actionTag, "ImageSearchRecordPhotoFlowConfig")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ImageSearchRecordPhotoFlowConfig: ");
                            sb.append(z);
                            sb.append(' ');
                            if ((iFlowResult instanceof RecordPhotoResult) && (recordPhotoResult2 = (RecordPhotoResult) iFlowResult) != null) {
                                localPath = recordPhotoResult2.getLocalPath();
                            }
                            sb.append(localPath);
                            StringBuilderCache.release(sb);
                            return;
                        }
                        return;
                    }
                    if (flowPage != FlowPage.ALBUM || !Intrinsics.areEqual(actionTag, "SingleFileFlowControlNextService")) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AlbumFlowConfig: ");
                    sb2.append(z);
                    sb2.append(' ');
                    if ((iFlowResult instanceof RecordPhotoResult) && (recordPhotoResult = (RecordPhotoResult) iFlowResult) != null) {
                        localPath = recordPhotoResult.getLocalPath();
                    }
                    sb2.append(localPath);
                    StringBuilderCache.release(sb2);
                }
            });
        } else {
            ShootExecutor shootExecutor = (ShootExecutor) aLambdaS843S0100000_12.l0;
            ActivityResultLauncher<Intent> activityResultLauncher = shootExecutor.LIZIZ;
            if (activityResultLauncher != null) {
                shootExecutor.LIZJ = null;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(appContextManager.getApplicationContext(), Environment.DIRECTORY_DCIM);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), Environment.DIRECTORY_DCIM);
                }
                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "douyin_ai_camera");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, "search_ai_shoot.jpg");
                try {
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.inp.pa.ShootExecutor", "ccamint2", "java/lang/Exception", ProfileManager.VERSION);
                }
                shootExecutor.LIZJ = file2.getAbsolutePath();
                Uri uriLIZ = C0I88.LIZ(shootExecutor.LIZ, file2);
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("output", uriLIZ);
                activityResultLauncher.launch(intent);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "ai_chat");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_enter_pic_shoot_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor$handleGotoCamera$gotoCamera$1", "invoke", "()V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("aN", new CKTemplateMediaInfoHandler$searchList$2$1((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("a", new CKTemplateMediaInfoHandler$searchList$2$2((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("iN", new CKTemplateMediaInfoHandler$searchList$2$3((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("i", new CKTemplateMediaInfoHandler$searchList$2$4((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("sN", new CKTemplateMediaInfoHandler$searchList$2$5((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("s", new CKTemplateMediaInfoHandler$searchList$2$6((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("fN", new CKTemplateMediaInfoHandler$searchList$2$7((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("f", new CKTemplateMediaInfoHandler$searchList$2$8((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("e", new CKTemplateMediaInfoHandler$searchList$2$9((CKTemplateMediaInfoHandler) aLambdaS843S0100000_12.l0, null))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String str;
        IMRecognizeSenseEntryData recognizeSenseData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("confirm button click face check status: ");
        sb.append(((C539330Kym) aLambdaS843S0100000_12.l0).k);
        IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb));
        if (CreationReviewerExtKt.y(((C539330Kym) aLambdaS843S0100000_12.l0).getCreationData())) {
            str = "upload";
        } else {
            str = "shoot";
        }
        Integer num = ((C539330Kym) aLambdaS843S0100000_12.l0).k;
        if (num != null) {
            Function0<? extends Object> function0 = null;
            IMRecognizeSenseEntryData recognizeSenseData2 = null;
            if (num.intValue() == 1) {
                InfiniIMShareModel imShareModel = ((C539330Kym) aLambdaS843S0100000_12.l0).getCreationData().getImShareModel();
                if (imShareModel != null) {
                    recognizeSenseData2 = imShareModel.getRecognizeSenseData();
                }
                IMRecognizeSenseLogger.LIZJ(recognizeSenseData2, "re_shoot", str, false);
                Context context = ((C539330Kym) aLambdaS843S0100000_12.l0).getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).finish();
            } else {
                Integer num2 = ((C539330Kym) aLambdaS843S0100000_12.l0).k;
                if (num2 != null && num2.intValue() == 2) {
                    C539330Kym c539330Kym = (C539330Kym) aLambdaS843S0100000_12.l0;
                    c539330Kym.getClass();
                    MapModeKtxKt.runOnUiThread(c539330Kym, 0L, new ALambdaS843S0100000_12(c539330Kym, 359));
                    InterfaceC533870Kpy recognizeSenseApi = ((C539330Kym) aLambdaS843S0100000_12.l0).getRecognizeSenseApi();
                    if (recognizeSenseApi != null) {
                        recognizeSenseApi.vF0(((C539330Kym) aLambdaS843S0100000_12.l0).getImagePath());
                    }
                } else {
                    InfiniIMShareModel imShareModel2 = ((C539330Kym) aLambdaS843S0100000_12.l0).getCreationData().getImShareModel();
                    if (imShareModel2 != null) {
                        recognizeSenseData = imShareModel2.getRecognizeSenseData();
                    } else {
                        recognizeSenseData = null;
                    }
                    IMRecognizeSenseLogger.LIZJ(recognizeSenseData, "question_generate", str, true);
                    Function0<? extends Object> function02 = ((C539330Kym) aLambdaS843S0100000_12.l0).l;
                    if (function02 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nextStep");
                    } else {
                        function0 = function02;
                    }
                    function0.invoke();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        Ref.IntRef intRef = new Ref.IntRef();
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LJFF(LifecycleKt.getCoroutineScope(((AlbumLivePhotoLogicComponent) aLambdaS843S0100000_12.l0).getLifecycle()));
        intRef.element++;
        MutableLiveData<C526060KdN> mutableLiveData = ((AlbumLivePhotoLogicComponent) aLambdaS843S0100000_12.l0).t0().f8571m;
        AlbumLivePhotoLogicComponent albumLivePhotoLogicComponent = (AlbumLivePhotoLogicComponent) aLambdaS843S0100000_12.l0;
        mutableLiveData.observe(albumLivePhotoLogicComponent, new C525890Kd6(new ALambdaS896S0100000_12(albumLivePhotoLogicComponent, 108)));
        C1868270ybm.LIZJ.LJIIJJI("AlbumLivePhotoApi", "start fetchEffect");
        intRef.element++;
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(((AlbumLivePhotoLogicComponent) aLambdaS843S0100000_12.l0).getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$2(intRef, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(((AlbumLivePhotoLogicComponent) aLambdaS843S0100000_12.l0).getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumLivePhotoLogicComponent$initLivePhotoBlock$2$3((AlbumLivePhotoLogicComponent) aLambdaS843S0100000_12.l0, null), 2, null);
        return Integer.valueOf(intRef.element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        int iLIZIZ;
        ShareContext shareContext;
        String str;
        String string;
        int i;
        String string2;
        Integer intOrNull;
        String string3;
        String string4;
        String string5;
        try {
            iLIZIZ = ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ShareData$shareContext$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iLIZIZ != 4096) {
            if (iLIZIZ != 8192) {
                if (iLIZIZ != 12288) {
                    if (iLIZIZ != 16384) {
                        return null;
                    }
                } else {
                    C0LFF c0lff = (C0LFF) aLambdaS843S0100000_12.l0;
                    if (c0lff.LJ != null) {
                        Bundle extras = c0lff.LIZIZ.getExtras();
                        if (extras == null) {
                            extras = new Bundle();
                        }
                        ShareContext shareContext2 = new ShareContext(extras);
                        C0LFF c0lff2 = (C0LFF) aLambdaS843S0100000_12.l0;
                        shareContext2.mClientKey = c0lff2.LJ;
                        Bundle extras2 = c0lff2.LIZIZ.getExtras();
                        if (extras2 != null) {
                            string = extras2.getString("state");
                        } else {
                            string = null;
                        }
                        shareContext2.mState = string;
                        Bundle extras3 = c0lff2.LIZIZ.getExtras();
                        if (extras3 != null && (string5 = extras3.getString("hashtag_list")) != null) {
                            try {
                                shareContext2.setHashTags((ArrayList) C550501yW.LIZ(new JSONArray(string5)));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.sha.ShareData$shareContext$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        Bundle extras4 = c0lff2.LIZIZ.getExtras();
                        if (extras4 != null && (string4 = extras4.getString("micro_app_info")) != null) {
                            try {
                                if (!TextUtils.isEmpty(((C0LEP) c0lff2.LIZJ().fromJson(string4, C0LEP.class)).LIZ())) {
                                    shareContext2.mMicroAppInfo = string4;
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.sha.ShareData$shareContext$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                C535900KtF.LJ("SHARE_ShareData", "h5 parse micro_app_info fail");
                            }
                        }
                        Bundle extras5 = c0lff2.LIZIZ.getExtras();
                        if (extras5 != null && (string3 = extras5.getString("anchor_info")) != null) {
                            try {
                                if (!C544210LFw.LIZ(((C544110LFm) c0lff2.LIZJ().fromJson(string3, C544110LFm.class)).LIZ)) {
                                    C535900KtF.LJ("SHARE_ShareData", "锚点（" + string3 + "）信息被移除");
                                    shareContext2.mAnchorInfo = "";
                                } else {
                                    shareContext2.mAnchorInfo = string3;
                                }
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.o.sha.ShareData$shareContext$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                C535900KtF.LJ("SHARE_ShareData", "h5 parse anchor_info fail");
                            }
                        }
                        shareContext2.mExtras = c0lff2.LIZIZ.getStringExtra(MiPushMessage.KEY_EXTRA);
                        Bundle extras6 = c0lff2.LIZIZ.getExtras();
                        if (extras6 != null && (string2 = extras6.getString("share_to_publish")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string2)) != null && intOrNull.intValue() == 1) {
                            i = 2;
                        } else {
                            i = 0;
                        }
                        shareContext2.mTargetSceneType = i;
                        shareContext2.mNeedShowDialog = false;
                        return shareContext2;
                    }
                    return null;
                }
            }
            Intent intent = ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ;
            Intrinsics.checkNotNullParameter(intent, "intent");
            Bundle extras7 = intent.getExtras();
            if (extras7 != null && !TextUtils.isEmpty(extras7.getString("_aweme_open_sdk_params_client_key"))) {
                shareContext = new ShareContext(extras7);
                str = shareContext.mAnchorInfo;
            } else {
                shareContext = null;
                str = null;
            }
            PublishExtensionModel publishExtensionModelFromString = PublishExtensionModel.fromString(str);
            if (!C544210LFw.LIZ(publishExtensionModelFromString.anchorBusinessType)) {
                C535900KtF.LJ("SHARE_ShareData", "锚点（" + publishExtensionModelFromString + "）信息被移除");
                if (shareContext != null) {
                    shareContext.mAnchorInfo = "";
                    return shareContext;
                }
            }
            return shareContext;
        }
        Intent intent2 = ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ;
        Intrinsics.checkNotNullParameter(intent2, "intent");
        Bundle extras8 = intent2.getExtras();
        if (extras8 == null) {
            return null;
        }
        extras8.putString("_open_platform_content_json", GsonUtil.toJson(new C0LFR("system_share")));
        ShareContext shareContext3 = new ShareContext(extras8);
        shareContext3.mMicroAppInfo = null;
        shareContext3.mAnchorInfo = null;
        return shareContext3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        JSONObject jSONObject;
        boolean z;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        ShareContext shareContextLJII;
        String str;
        if (((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ() != 8192 && ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ() != 16384 && ((C0LFF) aLambdaS843S0100000_12.l0).LIZIZ() != 12288) {
            return "system_upload";
        }
        String strOptString6 = null;
        try {
            shareContextLJII = ((C0LFF) aLambdaS843S0100000_12.l0).LJII();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ShareData$shootWay$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZJ("SHARE_ShareData", "resolve shareContext extras error", null);
        }
        if (shareContextLJII != null && (str = shareContextLJII.mExtras) != null) {
            jSONObject = new JSONObject(str);
        } else {
            jSONObject = null;
        }
        ShareConfigBean shareConfigBean = C0LEE.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean2 = C0LEE.LIZ;
        ShareConfigBean shareConfigBean3 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean2);
        if (shareConfigBean3 == null) {
            shareConfigBean3 = shareConfigBean2;
        }
        List<String> readShootWayFromExtraClientKeyList = shareConfigBean3.getReadShootWayFromExtraClientKeyList();
        if (readShootWayFromExtraClientKeyList == null) {
            readShootWayFromExtraClientKeyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (CollectionsKt___CollectionsKt.contains(readShootWayFromExtraClientKeyList, ((C0LFF) aLambdaS843S0100000_12.l0).LJ)) {
            if (jSONObject != null) {
                strOptString4 = jSONObject.optString("shoot_way");
            } else {
                strOptString4 = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString4)) {
                if (jSONObject != null && (strOptString5 = jSONObject.optString("shoot_way")) != null) {
                    return strOptString5;
                }
                return "third_party";
            }
        }
        String str2 = ((C0LFF) aLambdaS843S0100000_12.l0).LJ;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1976121535:
                    if (str2.equals("awli4y4n2of8jsz1")) {
                        return "beautyme_sync";
                    }
                    break;
                case -1583150968:
                    if (str2.equals("awbojmysanphc8b0")) {
                        return "retouch_sync";
                    }
                    break;
                case -475692960:
                    if (str2.equals("aw889s25wozf8s7e")) {
                        return "lv_sync";
                    }
                    break;
                case 609661954:
                    if (str2.equals("awqno95odfi884jh")) {
                        return "retouch_sync";
                    }
                    break;
                case 676043645:
                    if (str2.equals("awputikpi6ubuvj7")) {
                        return "beautyme_sync";
                    }
                    break;
                case 1382194030:
                    if (str2.equals("aw7c4z4ej0o3efzd")) {
                        if (jSONObject != null) {
                            strOptString2 = jSONObject.optString("share_from");
                        } else {
                            strOptString2 = null;
                        }
                        if (!Intrinsics.areEqual(strOptString2, "vicut_export_dialog_click_share") || jSONObject == null || (strOptString3 = jSONObject.optString("shoot_way", null)) == null) {
                            return "lv_sync";
                        }
                        return strOptString3;
                    }
                    break;
            }
        }
        String str3 = ((C0LFF) aLambdaS843S0100000_12.l0).LJ;
        boolean z2 = false;
        if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ShareConfigBean shareConfigBean4 = (ShareConfigBean) SettingsManager.getInstance().getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean2);
            if (shareConfigBean4 != null) {
                shareConfigBean2 = shareConfigBean4;
            }
            String[] lunaClientKey = shareConfigBean2.getLunaClientKey();
            if (lunaClientKey == null) {
                lunaClientKey = new String[]{"awqcjhzz0qmqvi7i"};
            }
            if (ArraysKt___ArraysKt.contains(lunaClientKey, str3)) {
                z2 = true;
            }
        }
        if (z2) {
            return "luna";
        }
        if (jSONObject != null) {
            strOptString6 = jSONObject.optString("shoot_way");
        }
        if (StringUtilsKt.isNonNullOrEmpty(strOptString6) && jSONObject != null && (strOptString = jSONObject.optString("shoot_way")) != null) {
            return strOptString;
        }
        return "third_party";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$303(kotlin.jvm.internal.ALambdaS843S0100000_12 r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS843S0100000_12.invoke$303(kotlin.jvm.internal.ALambdaS843S0100000_12):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String strLIZJ;
        String strLIZ;
        String strLIZJ2;
        String strLIZ2;
        String strLIZ3;
        String strLIZIZ;
        String strLIZJ3;
        String strLIZIZ2;
        String strLIZ4;
        String strLIZIZ3;
        String strLIZJ4;
        String strLIZIZ4;
        String strLIZ5;
        String strLIZIZ5;
        String strLIZJ5;
        C534900Krd c534900Krd;
        C534900Krd c534900Krd2;
        C534900Krd c534900Krd3;
        C534880Krb c534880Krb = ((CKTemplateBaseCustomInfoProvider.LocationNetworkApi.LocationResponse) aLambdaS843S0100000_12.l0).a;
        String strLIZLLL = null;
        if (c534880Krb == null) {
            return null;
        }
        C534900Krd c534900KrdLIZIZ = c534880Krb.LIZIZ();
        if (c534900KrdLIZIZ != null) {
            strLIZJ = c534900KrdLIZIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        C534900Krd c534900KrdLIZIZ2 = c534880Krb.LIZIZ();
        if (c534900KrdLIZIZ2 != null) {
            strLIZ = c534900KrdLIZIZ2.LIZ();
        } else {
            strLIZ = null;
        }
        C534630KrC c534630KrC = new C534630KrC(strLIZJ, strLIZ, 10);
        List<C534900Krd> listLJ = c534880Krb.LJ();
        if (listLJ != null && (c534900Krd3 = (C534900Krd) CollectionsKt___CollectionsKt.firstOrNull((List) listLJ)) != null) {
            strLIZJ2 = c534900Krd3.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        C534890Krc c534890KrcLIZLLL = c534880Krb.LIZLLL();
        if (c534890KrcLIZLLL != null) {
            strLIZ2 = c534890KrcLIZLLL.LIZ();
        } else {
            strLIZ2 = null;
        }
        List<C534900Krd> listLJ2 = c534880Krb.LJ();
        if (listLJ2 != null && (c534900Krd2 = (C534900Krd) CollectionsKt___CollectionsKt.firstOrNull((List) listLJ2)) != null) {
            strLIZ3 = c534900Krd2.LIZ();
        } else {
            strLIZ3 = null;
        }
        List<C534900Krd> listLJ3 = c534880Krb.LJ();
        if (listLJ3 != null && (c534900Krd = (C534900Krd) CollectionsKt___CollectionsKt.firstOrNull((List) listLJ3)) != null) {
            strLIZIZ = c534900Krd.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C534630KrC c534630KrC2 = new C534630KrC(strLIZJ2, strLIZ2, strLIZ3, strLIZIZ);
        C534900Krd c534900KrdLIZ = c534880Krb.LIZ();
        if (c534900KrdLIZ != null) {
            strLIZJ3 = c534900KrdLIZ.LIZJ();
        } else {
            strLIZJ3 = null;
        }
        C534890Krc c534890KrcLIZLLL2 = c534880Krb.LIZLLL();
        if (c534890KrcLIZLLL2 != null) {
            strLIZIZ2 = c534890KrcLIZLLL2.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        C534900Krd c534900KrdLIZ2 = c534880Krb.LIZ();
        if (c534900KrdLIZ2 != null) {
            strLIZ4 = c534900KrdLIZ2.LIZ();
        } else {
            strLIZ4 = null;
        }
        C534900Krd c534900KrdLIZ3 = c534880Krb.LIZ();
        if (c534900KrdLIZ3 != null) {
            strLIZIZ3 = c534900KrdLIZ3.LIZIZ();
        } else {
            strLIZIZ3 = null;
        }
        C534630KrC c534630KrC3 = new C534630KrC(strLIZJ3, strLIZIZ2, strLIZ4, strLIZIZ3);
        C534900Krd c534900KrdLIZJ = c534880Krb.LIZJ();
        if (c534900KrdLIZJ == null || (strLIZJ4 = c534900KrdLIZJ.LIZJ()) == null || strLIZJ4.length() <= 0) {
            C534900Krd c534900KrdLIZ4 = c534880Krb.LIZ();
            if (c534900KrdLIZ4 != null) {
                strLIZJ4 = c534900KrdLIZ4.LIZJ();
            } else {
                strLIZJ4 = null;
            }
        }
        C534890Krc c534890KrcLIZLLL3 = c534880Krb.LIZLLL();
        if (c534890KrcLIZLLL3 == null || (strLIZIZ4 = c534890KrcLIZLLL3.LIZLLL()) == null || strLIZIZ4.length() <= 0) {
            C534890Krc c534890KrcLIZLLL4 = c534880Krb.LIZLLL();
            if (c534890KrcLIZLLL4 != null) {
                strLIZIZ4 = c534890KrcLIZLLL4.LIZIZ();
            } else {
                strLIZIZ4 = null;
            }
        }
        C534900Krd c534900KrdLIZJ2 = c534880Krb.LIZJ();
        if (c534900KrdLIZJ2 == null || (strLIZ5 = c534900KrdLIZJ2.LIZ()) == null || strLIZ5.length() <= 0) {
            C534900Krd c534900KrdLIZ5 = c534880Krb.LIZ();
            if (c534900KrdLIZ5 != null) {
                strLIZ5 = c534900KrdLIZ5.LIZ();
            } else {
                strLIZ5 = null;
            }
        }
        C534900Krd c534900KrdLIZJ3 = c534880Krb.LIZJ();
        if (c534900KrdLIZJ3 == null || (strLIZIZ5 = c534900KrdLIZJ3.LIZIZ()) == null || strLIZIZ5.length() <= 0) {
            C534900Krd c534900KrdLIZ6 = c534880Krb.LIZ();
            if (c534900KrdLIZ6 != null) {
                strLIZIZ5 = c534900KrdLIZ6.LIZIZ();
            } else {
                strLIZIZ5 = null;
            }
        }
        C534630KrC c534630KrC4 = new C534630KrC(strLIZJ4, strLIZIZ4, strLIZ5, strLIZIZ5);
        C534890Krc c534890KrcLIZLLL5 = c534880Krb.LIZLLL();
        if (c534890KrcLIZLLL5 == null || (strLIZJ5 = c534890KrcLIZLLL5.LIZJ()) == null || strLIZJ5.length() <= 0) {
            C534890Krc c534890KrcLIZLLL6 = c534880Krb.LIZLLL();
            if (c534890KrcLIZLLL6 != null) {
                strLIZLLL = c534890KrcLIZLLL6.LIZLLL();
            }
            strLIZJ5 = strLIZLLL;
        }
        return new C534620KrB(c534630KrC, c534630KrC2, c534630KrC3, c534630KrC4, strLIZJ5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        String strLIZJ;
        String strLIZ;
        String strLIZJ2;
        String strLIZ2;
        String strLIZ3;
        String strLIZIZ;
        String strLIZJ3;
        String strLIZIZ2;
        String strLIZ4;
        String strLIZIZ3;
        String strLIZJ4;
        String strLIZIZ4;
        String strLIZ5;
        String strLIZIZ5;
        String strLIZJ5;
        C534920Krf c534920Krf;
        C534920Krf c534920Krf2;
        C534920Krf c534920Krf3;
        C534920Krf c534920KrfLJJLIIIJLLLLLLLZ = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLLLLLLLZ();
        if (c534920KrfLJJLIIIJLLLLLLLZ != null) {
            strLIZJ = c534920KrfLJJLIIIJLLLLLLLZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        C534920Krf c534920KrfLJJLIIIJLLLLLLLZ2 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLLLLLLLZ();
        if (c534920KrfLJJLIIIJLLLLLLLZ2 != null) {
            strLIZ = c534920KrfLJJLIIIJLLLLLLLZ2.LIZ();
        } else {
            strLIZ = null;
        }
        C534630KrC c534630KrC = new C534630KrC(strLIZJ, strLIZ, 10);
        List<C534920Krf> listLJJLL = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLL();
        if (listLJJLL != null && (c534920Krf3 = (C534920Krf) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLL)) != null) {
            strLIZJ2 = c534920Krf3.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        C534910Kre c534910KreLJJLJ = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLJ();
        if (c534910KreLJJLJ != null) {
            strLIZ2 = c534910KreLJJLJ.LIZ();
        } else {
            strLIZ2 = null;
        }
        List<C534920Krf> listLJJLL2 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLL();
        if (listLJJLL2 != null && (c534920Krf2 = (C534920Krf) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLL2)) != null) {
            strLIZ3 = c534920Krf2.LIZ();
        } else {
            strLIZ3 = null;
        }
        List<C534920Krf> listLJJLL3 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLL();
        if (listLJJLL3 != null && (c534920Krf = (C534920Krf) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLL3)) != null) {
            strLIZIZ = c534920Krf.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C534630KrC c534630KrC2 = new C534630KrC(strLIZJ2, strLIZ2, strLIZ3, strLIZIZ);
        C534920Krf c534920KrfLJJLIIIJLJLI = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI();
        if (c534920KrfLJJLIIIJLJLI != null) {
            strLIZJ3 = c534920KrfLJJLIIIJLJLI.LIZJ();
        } else {
            strLIZJ3 = null;
        }
        C534910Kre c534910KreLJJLJ2 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLJ();
        if (c534910KreLJJLJ2 != null) {
            strLIZIZ2 = c534910KreLJJLJ2.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        C534920Krf c534920KrfLJJLIIIJLJLI2 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI();
        if (c534920KrfLJJLIIIJLJLI2 != null) {
            strLIZ4 = c534920KrfLJJLIIIJLJLI2.LIZ();
        } else {
            strLIZ4 = null;
        }
        C534920Krf c534920KrfLJJLIIIJLJLI3 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI();
        if (c534920KrfLJJLIIIJLJLI3 != null) {
            strLIZIZ3 = c534920KrfLJJLIIIJLJLI3.LIZIZ();
        } else {
            strLIZIZ3 = null;
        }
        C534630KrC c534630KrC3 = new C534630KrC(strLIZJ3, strLIZIZ2, strLIZ4, strLIZIZ3);
        C534920Krf c534920KrfLJJLIIJ = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIJ();
        if (c534920KrfLJJLIIJ == null || (strLIZJ4 = c534920KrfLJJLIIJ.LIZJ()) == null || strLIZJ4.length() <= 0) {
            C534920Krf c534920KrfLJJLIIIJLJLI4 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI();
            if (c534920KrfLJJLIIIJLJLI4 != null) {
                strLIZJ4 = c534920KrfLJJLIIIJLJLI4.LIZJ();
            } else {
                strLIZJ4 = null;
            }
        }
        C534910Kre c534910KreLJJLJ3 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLJ();
        if (c534910KreLJJLJ3 == null || (strLIZIZ4 = c534910KreLJJLJ3.LIZJ()) == null || strLIZIZ4.length() <= 0) {
            C534910Kre c534910KreLJJLJ4 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLJ();
            if (c534910KreLJJLJ4 != null) {
                strLIZIZ4 = c534910KreLJJLJ4.LIZIZ();
            } else {
                strLIZIZ4 = null;
            }
        }
        C534920Krf c534920KrfLJJLIIJ2 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIJ();
        if (c534920KrfLJJLIIJ2 == null || (strLIZ5 = c534920KrfLJJLIIJ2.LIZ()) == null || strLIZ5.length() <= 0) {
            C534920Krf c534920KrfLJJLIIIJLJLI5 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI();
            if (c534920KrfLJJLIIIJLJLI5 != null) {
                strLIZ5 = c534920KrfLJJLIIIJLJLI5.LIZ();
            } else {
                strLIZ5 = null;
            }
        }
        C534920Krf c534920KrfLJJLIIJ3 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIJ();
        if (c534920KrfLJJLIIJ3 == null || (strLIZIZ5 = c534920KrfLJJLIIJ3.LIZIZ()) == null || strLIZIZ5.length() <= 0) {
            C534920Krf c534920KrfLJJLIIIJLJLI6 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLIIIJLJLI();
            if (c534920KrfLJJLIIIJLJLI6 != null) {
                strLIZIZ5 = c534920KrfLJJLIIIJLJLI6.LIZIZ();
            } else {
                strLIZIZ5 = null;
            }
        }
        C534630KrC c534630KrC4 = new C534630KrC(strLIZJ4, strLIZIZ4, strLIZ5, strLIZIZ5);
        C319960CZj c319960CZjLJJLJLI = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLJLI();
        if (c319960CZjLJJLJLI == null || (strLIZJ5 = c319960CZjLJJLJLI.LIZ()) == null || strLIZJ5.length() <= 0) {
            C534910Kre c534910KreLJJLJ5 = ((CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.LocationResponse) aLambdaS843S0100000_12.l0).LJJLJ();
            if (c534910KreLJJLJ5 != null) {
                strLIZJ5 = c534910KreLJJLJ5.LIZJ();
            } else {
                strLIZJ5 = null;
            }
        }
        return new C534620KrB(c534630KrC, c534630KrC2, c534630KrC3, c534630KrC4, strLIZJ5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("CE", new CKTemplatePOIInfoHandler$searchList$2$1((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("C", new CKTemplatePOIInfoHandler$searchList$2$2((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("dE", new CKTemplatePOIInfoHandler$searchList$2$3((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("dF", new CKTemplatePOIInfoHandler$searchList$2$4((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("d", new CKTemplatePOIInfoHandler$searchList$2$5((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("cE", new CKTemplatePOIInfoHandler$searchList$2$6((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("cF", new CKTemplatePOIInfoHandler$searchList$2$7((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("c", new CKTemplatePOIInfoHandler$searchList$2$8((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("pE", new CKTemplatePOIInfoHandler$searchList$2$9((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("pF", new CKTemplatePOIInfoHandler$searchList$2$10((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("p", new CKTemplatePOIInfoHandler$searchList$2$11((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("s", new CKTemplatePOIInfoHandler$searchList$2$12((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("o", new CKTemplatePOIInfoHandler$searchList$2$13((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("latlongF", new CKTemplatePOIInfoHandler$searchList$2$14((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("latlong", new CKTemplatePOIInfoHandler$searchList$2$15((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("longF", new CKTemplatePOIInfoHandler$searchList$2$16((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("latF", new CKTemplatePOIInfoHandler$searchList$2$17((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("long", new CKTemplatePOIInfoHandler$searchList$2$18((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("lat", new CKTemplatePOIInfoHandler$searchList$2$19((CKTemplatePOIInfoHandler) aLambdaS843S0100000_12.l0, null))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS843S0100000_12 aLambdaS843S0100000_12) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("yyyyC", new CKTemplateTimeInfoHandler$searchList$2$year$1((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("yyyy", new CKTemplateTimeInfoHandler$searchList$2$year$2((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("yy", new CKTemplateTimeInfoHandler$searchList$2$year$3((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null))});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("MMMMU", new CKTemplateTimeInfoHandler$searchList$2$month$1((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("MMMM", new CKTemplateTimeInfoHandler$searchList$2$month$2((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("MMMU", new CKTemplateTimeInfoHandler$searchList$2$month$3((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("MMM", new CKTemplateTimeInfoHandler$searchList$2$month$4((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("MM", new CKTemplateTimeInfoHandler$searchList$2$month$5((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("M", new CKTemplateTimeInfoHandler$searchList$2$month$6((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null))});
        List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("ddd", new CKTemplateTimeInfoHandler$searchList$2$day$1((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("dd", new CKTemplateTimeInfoHandler$searchList$2$day$2((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("d", new CKTemplateTimeInfoHandler$searchList$2$day$3((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null))});
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) listListOf2), (Iterable) listListOf3), (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("wwwwU", new CKTemplateTimeInfoHandler$searchList$2$week$1((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("wwww", new CKTemplateTimeInfoHandler$searchList$2$week$2((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("wwwU", new CKTemplateTimeInfoHandler$searchList$2$week$3((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("www", new CKTemplateTimeInfoHandler$searchList$2$week$4((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("ww", new CKTemplateTimeInfoHandler$searchList$2$week$5((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("w", new CKTemplateTimeInfoHandler$searchList$2$week$6((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null))})), (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("hh", new CKTemplateTimeInfoHandler$searchList$2$time$1((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("h", new CKTemplateTimeInfoHandler$searchList$2$time$2((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("HHC", new CKTemplateTimeInfoHandler$searchList$2$time$3((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("HH", new CKTemplateTimeInfoHandler$searchList$2$time$4((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("H", new CKTemplateTimeInfoHandler$searchList$2$time$5((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("mmC", new CKTemplateTimeInfoHandler$searchList$2$time$6((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("mm", new CKTemplateTimeInfoHandler$searchList$2$time$7((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("m", new CKTemplateTimeInfoHandler$searchList$2$time$8((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("ss", new CKTemplateTimeInfoHandler$searchList$2$time$9((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("s", new CKTemplateTimeInfoHandler$searchList$2$time$10((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("pC", new CKTemplateTimeInfoHandler$searchList$2$time$11((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("p", new CKTemplateTimeInfoHandler$searchList$2$time$12((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("P", new CKTemplateTimeInfoHandler$searchList$2$time$13((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null))})), (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new C534330Kqi[]{new C534330Kqi("Lymd", new CKTemplateTimeInfoHandler$searchList$2$l$1((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("Ly", new CKTemplateTimeInfoHandler$searchList$2$l$2((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null)), new C534330Kqi("Lmd", new CKTemplateTimeInfoHandler$searchList$2$l$3((CKTemplateTimeInfoHandler) aLambdaS843S0100000_12.l0, null))}));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(MomentMemoryManager momentMemoryManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentMemoryManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(XTakeVideoFeature xTakeVideoFeature, int i) {
        super(0);
        this.$t = i;
        this.l0 = xTakeVideoFeature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(DynamicPublishActivity dynamicPublishActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = dynamicPublishActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(WorkBenchSessionInteract workBenchSessionInteract, int i) {
        super(0);
        this.$t = i;
        this.l0 = workBenchSessionInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(ICloudAlbumPermissionCallback iCloudAlbumPermissionCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = iCloudAlbumPermissionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(CKTemplateSocialInfoHandler.SocialNetworkApi.SocialNetworkResponse socialNetworkResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = socialNetworkResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS843S0100000_12(QRSaveModule qRSaveModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = qRSaveModule;
    }
}
