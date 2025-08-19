package com.ss.android.ugc.aweme.share;

import X.AbstractC1069140dor;
import X.AbstractC20650215kX;
import X.AbstractC20650415kZ;
import X.C1081320e8V;
import X.C1083510eC2;
import X.C1084000eCp;
import X.C1084050eCu;
import X.C1084080eCx;
import X.C1085560eFL;
import X.C1086170eGK;
import X.C1086800eHL;
import X.C1086910eHW;
import X.C1086920eHX;
import X.C1086990eHe;
import X.C1089850eMG;
import X.C1089860eMH;
import X.C1090320eN1;
import X.C1090860eNt;
import X.C1092900eRB;
import X.C1092940eRF;
import X.C1093380eRx;
import X.C1093390eRy;
import X.C1093580eSH;
import X.C1094220eTJ;
import X.C1094410eTc;
import X.C1094630eTy;
import X.C1094660eU1;
import X.C1094700eU5;
import X.C1094720eU7;
import X.C10W6;
import X.C1390260mAn;
import X.C14NT;
import X.C1667410tNo;
import X.C181900gA;
import X.C1848780y6L;
import X.C1994307ko;
import X.C20647515k6;
import X.C20648415kF;
import X.C20651215kh;
import X.C20662215mT;
import X.C20664215mn;
import X.C20672815oB;
import X.C20673715oK;
import X.C20677715oy;
import X.C20678015p1;
import X.C20682815pn;
import X.C20682915po;
import X.C20683015pp;
import X.C20683815px;
import X.C20722815wF;
import X.C21629419e5;
import X.C21629519e6;
import X.C562730LvQ;
import X.C8398039t;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import X.InterfaceC1340650ksm;
import X.InterfaceC1342010kuy;
import X.InterfaceC1350750l94;
import X.InterfaceC1992507kW;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.backflow.ShowCommandDialogParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.experiment.RemoveLongPressPanelFavoriteBtnExperiment;
import com.ss.android.ugc.aweme.experiment.RemoveShareAndNewLongPressPanelFavoriteBtnExperiment;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareGroupParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.IPlayletMonitorUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletMonitorUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.refactor.douyin.feed.share.video.ShareCacheRegisterTask;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.ImSharePanelController;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.miniapp.MiniAppShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppShareToDailyChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MiniAppCopyLinkChannel;
import com.ss.android.ugc.aweme.requesttask.idle.FetchShareSettingRequest;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.setting.model.WebShareModeOrder;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.commentpanel.CommentQQChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentQZoneChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentWeChatChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentWechatMomentChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.CommentWeiboChannelModel;
import com.ss.android.ugc.aweme.share.commentpanel.OutSideModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.fe.method.AwemeIdShareChannel;
import com.ss.android.ugc.aweme.share.improve.UniversalConfigKt;
import com.ss.android.ugc.aweme.share.improve.channel.DouYinGroupPswChannelV2;
import com.ss.android.ugc.aweme.share.improve.channel.GroupTokenShareChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.CollectionFolderSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.PlayLetSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.StickerSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.TrendsSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.ChallengeShareQrCodeParams;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanel;
import com.ss.android.ugc.aweme.share.utils.CommandAndUrlZipperKt;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.panelv2.SharePanelConfigV2;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.TrendsInfo;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareServiceImpl implements ShareService {
    public static volatile ShareServiceImpl LIZ;

    public static ShareServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ShareServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final String getChannelForIncentive(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "weibo" : "qq" : "weixin";
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean getMuteDownloadForJapanExperiment() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isUsingSocialActionsPanel() {
        return C1083510eC2.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final LegoRequest getFetchShareSettingRequest() {
        return new FetchShareSettingRequest();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getMicroQQShareChannel() {
        return new QQChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getMicroQQZoneShareChannel() {
        return new QzoneChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getMicroShareToStoryChannel() {
        return new MicroAppShareToDailyChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getMicroWeChatMomentsShareChannel() {
        return new WechatMomentChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getMicroWeChatShareChannel() {
        return new WechatChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final LegoTask getShareCacheRegisterTask() {
        return new ShareCacheRegisterTask();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean sharePanelMessageButtonTransformStyle() {
        return C1083510eC2.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean sharePanelSupportMultiSelectContacts() {
        return C1083510eC2.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isCanShow() {
        return CommandServiceImpl.LIZJ().isCanShow();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isRemoveLongPressPanelFavoriteBtn() {
        return ((Boolean) RemoveLongPressPanelFavoriteBtnExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isRemoveShareAndNewLongPressPanelFavoriteBtn() {
        return ((Boolean) RemoveShareAndNewLongPressPanelFavoriteBtnExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isShowingShareCommandDialog() {
        return CommandServiceImpl.LIZJ().isShowingShareCommandDialog();
    }

    public static ShareService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareService.class, false);
        if (serviceFromMap != null) {
            return (ShareService) serviceFromMap;
        }
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean allowEditAweme() {
        C1085560eFL.LIZ.getClass();
        if (ABManager.getInstance().getIntValue(true, "tools_reedit_publish_video_style", 31744, 3) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final SheetAction getSaveLocalSheetAction(Map<String, String> map) {
        return new C1090320eN1(map);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final Object getShareAwemeMethod(final IESJsBridge iESJsBridge) {
        return new BaseCommonJavaMethod(iESJsBridge) { // from class: X.119A
            public static final /* synthetic */ int a = 0;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) {
                final Activity activityLIZIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                final String strOptString = params.optString("itemId");
                final String strOptString2 = params.optString("enter_from");
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                final int iOptInt = params.optInt("hideContacts");
                final List list = (List) GsonProtectorUtils.fromJson(new Gson(), params.optString("shareChannels"), new TypeToken<List<? extends WebShareMode>>() { // from class: X.101H
                }.getType());
                Context context = this.mContextRef.get();
                if (context != null && (activityLIZIZ = C1280360jJX.LIZIZ(context)) != null) {
                    Task.callInBackground(new Callable() { // from class: X.024S
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DetailFeedManager.LIZLLL(strOptString, "");
                        }
                    }).continueWith(new Continuation() { // from class: X.15nM
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            if (!task.isFaulted() && task.getResult() != null) {
                                AwemeService.LJIJI().LLIIIZ((Aweme) task.getResult());
                                Object result = task.getResult();
                                Intrinsics.checkNotNull(result);
                                Aweme aweme = (Aweme) result;
                                SharePackage aweme2 = ShareProxyService.shareService().parseAweme(activityLIZIZ, aweme, 0, strOptString2, "");
                                SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
                                boolean z = false;
                                if (aweme.getAwemeControl().canShare()) {
                                    ShareDependService.LIZ.getClass();
                                    C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(aweme2, strOptString2, -1, null));
                                }
                                builder.addChannel(C20667815nN.LIZ(new WechatChannel(), aweme, aweme2, strOptString2, list));
                                builder.addChannel(C20667815nN.LIZ(new WechatMomentChannel(), aweme, aweme2, strOptString2, list));
                                builder.addChannel(C20667815nN.LIZ(new QQChannel(), aweme, aweme2, strOptString2, list));
                                builder.addChannel(C20667815nN.LIZ(new QzoneChannel(), aweme, aweme2, strOptString2, list));
                                builder.addChannel(C20667815nN.LIZ(new WeiboChannel(activityLIZIZ, null, 2, null), aweme, aweme2, strOptString2, list));
                                builder.shareTitle(R.string.__res_0x7f1181c2);
                                builder.cancelTitle(R.string.__res_0x7f110cca);
                                builder.sharePackage(aweme2);
                                builder.channelComparator(new WebShareModeOrder(list));
                                if (iOptInt != 1) {
                                    z = true;
                                }
                                builder.supportIm(z);
                                ShareDependService.LIZ.getClass();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activityLIZIZ, builder.build(), -1));
                            }
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isInterceptShare(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void setIsCanShow(boolean z) {
        CommandServiceImpl.LIZJ().setIsCanShow(z);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void setIsDeepLink(boolean z) {
        CommandServiceImpl.LIZJ().setIsDeepLink(z);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean allowCommand(Aweme aweme) {
        if (aweme != null) {
            return !aweme.isAwemeFromXiGua();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean checkValidSMSInviteCode(String str) {
        return CommandServiceImpl.LIZJ().checkValidSMSInviteCode(str);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void clearClip(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CommandServiceImpl.LIZJ().clearClip(context);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final String getLongUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return CommandServiceImpl.LIZJ().getLongUrl(url);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final String getMicroActualCode(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return CommandServiceImpl.LIZJ().getMicroActualCode(uri);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getMicroCopyLinkChannel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new MiniAppCopyLinkChannel(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    @Deprecated(message = "This method is deprecated. Use newMethod() instead.", replaceWith = @ReplaceWith(expression = "isCommandDialogShowing()", imports = {}))
    public final boolean isShareCommandActivity(Activity activity) {
        return CommandServiceImpl.LIZJ().isShareCommandActivity(activity);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void removeBackFlowCallBack(String reflowTime) {
        Intrinsics.checkNotNullParameter(reflowTime, "reflowTime");
        CommandServiceImpl.LIZJ().removeBackFlowCallBack(reflowTime);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void tryToShowCommandDialog(ShowCommandDialogParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CommandServiceImpl.LIZJ().tryToShowCommandDialog(params);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void forceIgnoreCheckAfterImgSave(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        CommandServiceImpl.LIZJ().saveImgFileName(AppContextManager.INSTANCE.getApplicationContext(), command);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final int getChannelIconKeyResId(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "weibo")) {
            return R.drawable.__res_0x7f085a38;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean isCommandDialogShowing(Activity activity) {
        if (!CommandServiceImpl.LIZJ().isShareCommandActivity(activity) && !CommandServiceImpl.LIZJ().LJJIIJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean canShareVideoToWechat(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!new WechatChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext()) || C1390260mAn.LJII(C1390260mAn.LJI(aweme), 32) || !aweme.getAwemeControl().canShare()) {
            return false;
        }
        C1094220eTJ.LIZ.getClass();
        if (C1086910eHW.LIZJ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final List<AbstractC1069140dor> getCommentOutsideChannelModel(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new OutSideModel[]{new CommentWeChatChannelModel(), new CommentWechatMomentChannelModel(), new CommentQQChannelModel(), new CommentQZoneChannelModel(), new CommentWeiboChannelModel()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((AbstractC1069140dor) obj).LJI()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final SharePackage getSharePackageFromScene(C1090860eNt scene) {
        String string;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Set<Integer> set = AwemeSharePackage.b;
        AwemeSharePackage awemeSharePackageLJIIIIZZ = AwemeSharePackage.Companion.LJIIIIZZ(scene.LIZIZ, scene.LIZ, scene.LJFF, scene.LIZLLL, scene.LJ, scene.LJII);
        Bundle bundle = scene.LJII;
        String str = "douyin";
        if (bundle != null && (string = bundle.getString("video_source", "douyin")) != null) {
            str = string;
        }
        awemeSharePackageLJIIIIZZ.getExtras().putString(ExtraKey.videoSource.getValue(), str);
        awemeSharePackageLJIIIIZZ.getExtras().putInt(ExtraKey.pageType.getValue(), scene.LJFF);
        C1093580eSH.LIZIZ.LJFF().LIZJ();
        awemeSharePackageLJIIIIZZ.getExtras().putString(ExtraKey.forwardPageType.getValue(), "list");
        awemeSharePackageLJIIIIZZ.getExtras().putBoolean(ExtraKey.privateType.getValue(), C1667410tNo.LJ(scene.LIZIZ));
        awemeSharePackageLJIIIIZZ.getExtras().putString(ExtraKey.enterFrom.getValue(), scene.LIZLLL);
        Bundle extras = awemeSharePackageLJIIIIZZ.getExtras();
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = scene.LIZ;
        c562730LvQ.getClass();
        String scene2 = C562730LvQ.LIZ(context).getScene();
        String str2 = "";
        if (scene2 == null) {
            scene2 = "";
        }
        extras.putString(Scene.SCENE_SERVICE, scene2);
        Bundle extras2 = awemeSharePackageLJIIIIZZ.getExtras();
        String previousPage = C562730LvQ.LIZ(scene.LIZ).getPreviousPage();
        if (previousPage != null) {
            str2 = previousPage;
        }
        extras2.putString("fresh_previous_page", str2);
        awemeSharePackageLJIIIIZZ.getExtras().putString("process_id", UUID.randomUUID().toString());
        return awemeSharePackageLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final Dialog showSocialActionsPanel(C1090860eNt scene) {
        SocialActionsPanel socialActionsPanelLIZ;
        int i;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1086800eHL.LIZ.getClass();
        boolean zAreEqual = Intrinsics.areEqual(scene.LIZLLL, "inside_flashback");
        int i2 = R.style.__res_0x7f12072e;
        if (zAreEqual) {
            if (Intrinsics.areEqual(scene.LJ, "long_press")) {
                LongPressPanelLauncher.LIZIZ(scene.LIZ, scene.LIZ(), LongPressPanelOccasion.EXTRA_PAST_MEMORY);
                return null;
            }
            C1084080eCx c1084080eCx = SocialActionsPanel.Companion;
            Context context = scene.LIZ;
            C1084050eCu c1084050eCuLIZ = C1086800eHL.LIZ(scene);
            c1084080eCx.getClass();
            socialActionsPanelLIZ = C1084080eCx.LIZ(context, c1084050eCuLIZ, R.style.__res_0x7f12072e);
        } else if (Intrinsics.areEqual(scene.LJ, "long_press")) {
            if (C1083510eC2.LIZ()) {
                Bundle bundle = scene.LJII;
                if (bundle != null && (i = bundle.getInt("dialog_style")) > 0) {
                    i2 = i;
                }
                C1084080eCx c1084080eCx2 = SocialActionsPanel.Companion;
                Context context2 = scene.LIZ;
                C1084050eCu c1084050eCuLIZ2 = C1086800eHL.LIZ(scene);
                c1084080eCx2.getClass();
                socialActionsPanelLIZ = C1084080eCx.LIZ(context2, c1084050eCuLIZ2, i2);
            } else {
                LongPressPanelLauncher.LIZIZ(scene.LIZ, scene.LIZ(), LongPressPanelOccasion.EXTRA_PREVIEW_CARD);
                return null;
            }
        } else {
            C1084080eCx c1084080eCx3 = SocialActionsPanel.Companion;
            Context context3 = scene.LIZ;
            C1084050eCu c1084050eCuLIZ3 = C1086800eHL.LIZ(scene);
            c1084080eCx3.getClass();
            socialActionsPanelLIZ = C1084080eCx.LIZ(context3, c1084050eCuLIZ3, R.style.__res_0x7f12072e);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(socialActionsPanelLIZ);
        return socialActionsPanelLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareProfile(C20683015pp param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        final String str2 = "";
        if (C181900gA.LIZ()) {
            boolean z = UserSharePackage.b;
            Activity activity = param.LIZ;
            User user = param.LIZIZ;
            List<? extends Aweme> list = param.LJ;
            boolean z2 = param.LIZJ;
            String str3 = param.LJI;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = param.LJFF;
            if (str4 != null) {
                str2 = str4;
            }
            UserSharePackage.Companion.LIZLLL(activity, user, list, z2, str3, str2, param.LJII, param.LJIIIIZZ, param.LJIIIZ);
            return;
        }
        boolean z3 = UserSharePackage.b;
        Activity activity2 = param.LIZ;
        final User user2 = param.LIZIZ;
        List<? extends Aweme> list2 = param.LJ;
        boolean z4 = param.LIZJ;
        final String str5 = param.LJI;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = param.LJFF;
        if (str6 != null) {
            str2 = str6;
        }
        String str7 = param.LJII;
        final HashMap<String, String> map = param.LJIIIIZZ;
        Bundle bundle = param.LJIIIZ;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        if (user2 == null || user2.getShareInfo() == null) {
            return;
        }
        UserSharePackage userSharePackageLIZJ = UserSharePackage.Companion.LIZJ(user2, activity2, list2, str7, map, bundle);
        IExternalShareService shareService = IMProxy.get().getShareService();
        SharePanelScene sharePanelScene = SharePanelScene.USER_CARD_SHARE_PANEL;
        if (shareService.LJIILJJIL(sharePanelScene.getScene())) {
            userSharePackageLIZJ.getExtras().putString("panel_name", "share_2row_panel");
            if (user2.getShareInfo() == null) {
                return;
            }
            final C1848780y6L c1848780y6L = new C1848780y6L(user2, str5, z4, str2, map);
            C1089850eMG c1089850eMG = new C1089850eMG();
            c1089850eMG.LIZIZ(sharePanelScene.getScene());
            c1089850eMG.LIZJ = true;
            c1089850eMG.LIZIZ = userSharePackageLIZJ;
            ArrayList arrayList = new ArrayList();
            if (c1848780y6L.LIZJ) {
                arrayList.add(ShareFunctionKey.QR_CODE.getFunctionKey());
            }
            c1089850eMG.LJFF = arrayList;
            c1089850eMG.LJ = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.share.config.producer.UserShareConfigProducer$getShareCallback$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z5) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z5);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str8, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str8, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list3) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list3);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list3) {
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list3);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list3) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list3);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z5) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z5, IMContact iMContact, String str8) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z5, iMContact, str8);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list3, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list3, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle2) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String channelKey, boolean z5, SharePackage sharePackage, Context context) {
                    String str8;
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("share_person");
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    mobClickHelperV3$TrickEvent.LJ("platform", channelKey, c8398039t);
                    mobClickHelperV3$TrickEvent.LJ("target_id", c1848780y6L.LIZ.getUid(), c8398039t);
                    mobClickHelperV3$TrickEvent.LJ("share_mode", "normal_share", c8398039t);
                    String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
                    if (strLJFF != null) {
                        mobClickHelperV3$TrickEvent.LJIJJLI("life_share_ext", strLJFF);
                    }
                    if (!TextUtils.isEmpty(c1848780y6L.LIZIZ) && !TextUtils.isEmpty(c1848780y6L.LIZLLL)) {
                        mobClickHelperV3$TrickEvent.LJ("enter_from", "qr_code_detail", InterfaceC1992507kW.LIZIZ);
                        mobClickHelperV3$TrickEvent.LJ("previous_page", c1848780y6L.LIZIZ, c8398039t);
                        mobClickHelperV3$TrickEvent.LJ("qr_code_style", c1848780y6L.LIZLLL, c8398039t);
                        mobClickHelperV3$TrickEvent.LJIJJLI("share_mode", "token");
                    } else {
                        if (C10W6.LJIL(c1848780y6L.LIZ)) {
                            str8 = "personal_homepage";
                        } else {
                            str8 = "others_homepage";
                        }
                        mobClickHelperV3$TrickEvent.LJIJJLI("enter_from", str8);
                    }
                    HashMap<String, String> map2 = c1848780y6L.LJ;
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            mobClickHelperV3$TrickEvent.LJIJJLI(entry.getKey(), entry.getValue());
                        }
                    }
                    boolean z6 = UserSharePackage.b;
                    UserSharePackage.Companion.LIZ(mobClickHelperV3$TrickEvent, sharePackage, c1848780y6L.LIZ);
                    mobClickHelperV3$TrickEvent.post();
                }
            };
            c1089850eMG.LIZLLL = false;
            c1089850eMG.LJIIJ = 4;
            c1089850eMG.LJIJ = user2;
            c1089850eMG.LJJIFFI = true;
            C1089860eMH c1089860eMHLIZ = c1089850eMG.LIZ();
            IExternalShareService shareService2 = IMProxy.get().getShareService();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shareService2.openSharePanel((FragmentActivity) activity2, c1089860eMHLIZ);
            return;
        }
        userSharePackageLIZJ.getExtras().putString("panel_name", "share_3row_panel");
        if (C10W6.LJIL(user2)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        ShareDependService.LIZ.getClass();
        C20662215mT c20662215mT = null;
        Object[] objArr = 0;
        C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(userSharePackageLIZJ, str, -1, null));
        UniversalConfigKt.injectUniversal(builder, activity2);
        builder.addChannel(UserSharePackage.Companion.LIZIZ(new WechatMomentChannel(), user2, userSharePackageLIZJ));
        builder.addChannel(UserSharePackage.Companion.LIZIZ(new WechatChannel(), user2, userSharePackageLIZJ));
        builder.addChannel(UserSharePackage.Companion.LIZIZ(new QQChannel(), user2, userSharePackageLIZJ));
        builder.addChannel(UserSharePackage.Companion.LIZIZ(new QzoneChannel(), user2, userSharePackageLIZJ));
        builder.addChannel(UserSharePackage.Companion.LIZIZ(new WeiboChannel(activity2, null, 2, null), user2, userSharePackageLIZJ));
        int i = 12;
        int i2 = 4;
        builder.addSheetAction(new BaseCopyAction(4, str, true));
        if (!z4) {
            builder.addSheetAction(new QrCodeSharePlatformAction(i2, userSharePackageLIZJ, c20662215mT, objArr == true ? 1 : 0, i));
        }
        builder.sharePackage(userSharePackageLIZJ);
        builder.setSchemeType(4);
        builder.listener(new C1094410eTc() { // from class: X.0y6M
            @Override // X.C1094410eTc, X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                String str8;
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("share_person");
                String strKey = action.key();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent.LJ("platform", strKey, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("target_id", user2.getUid(), c8398039t);
                mobClickHelperV3$TrickEvent.LJ("share_mode", "normal_share", c8398039t);
                String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
                if (strLJFF != null) {
                    mobClickHelperV3$TrickEvent.LJIJJLI("life_share_ext", strLJFF);
                }
                if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str2)) {
                    mobClickHelperV3$TrickEvent.LJ("enter_from", "qr_code_detail", InterfaceC1992507kW.LIZIZ);
                    mobClickHelperV3$TrickEvent.LJ("previous_page", str5, c8398039t);
                    mobClickHelperV3$TrickEvent.LJ("qr_code_style", str2, c8398039t);
                    mobClickHelperV3$TrickEvent.LJIJJLI("share_mode", "normal_share");
                } else {
                    if (C10W6.LJIL(user2)) {
                        str8 = "personal_homepage";
                    } else {
                        str8 = "others_homepage";
                    }
                    mobClickHelperV3$TrickEvent.LJIJJLI("enter_from", str8);
                }
                HashMap<String, String> map2 = map;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        mobClickHelperV3$TrickEvent.LJIJJLI(entry.getKey(), entry.getValue());
                    }
                }
                boolean z5 = UserSharePackage.b;
                UserSharePackage.Companion.LIZ(mobClickHelperV3$TrickEvent, sharePackage, user2);
                mobClickHelperV3$TrickEvent.post();
            }

            @Override // X.C1094410eTc, X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z5, SharePackage sharePackage, Context context) {
                String str8;
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("share_person");
                String strKey = channel.key();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent.LJ("platform", strKey, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("target_id", user2.getUid(), c8398039t);
                mobClickHelperV3$TrickEvent.LJ("share_mode", "normal_share", c8398039t);
                String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
                if (strLJFF != null) {
                    mobClickHelperV3$TrickEvent.LJIJJLI("life_share_ext", strLJFF);
                }
                if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str2)) {
                    mobClickHelperV3$TrickEvent.LJ("enter_from", "qr_code_detail", InterfaceC1992507kW.LIZIZ);
                    mobClickHelperV3$TrickEvent.LJ("previous_page", str5, c8398039t);
                    mobClickHelperV3$TrickEvent.LJ("qr_code_style", str2, c8398039t);
                    mobClickHelperV3$TrickEvent.LJIJJLI("share_mode", "token");
                } else {
                    if (C10W6.LJIL(user2)) {
                        str8 = "personal_homepage";
                    } else {
                        str8 = "others_homepage";
                    }
                    mobClickHelperV3$TrickEvent.LJIJJLI("enter_from", str8);
                }
                HashMap<String, String> map2 = map;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        mobClickHelperV3$TrickEvent.LJIJJLI(entry.getKey(), entry.getValue());
                    }
                }
                boolean z6 = UserSharePackage.b;
                UserSharePackage.Companion.LIZ(mobClickHelperV3$TrickEvent, sharePackage, user2);
                mobClickHelperV3$TrickEvent.post();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity2, builder.build(), -1));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final QModel getSocialView(final boolean z, final boolean z2) {
        return new SharePanelModel(z, z2) { // from class: X.0eIb
            /* JADX WARN: Illegal instructions before constructor call */
            {
                QPresenter qPresenterLJII;
                if (z) {
                    qPresenterLJII = ShareFeedImpl.LJJI().LJII();
                } else {
                    qPresenterLJII = new QPresenter() { // from class: X.0eIa
                        public ShareChannelModel a;
                        public InterfaceC1089280eLL b;
                        public ImSharePanelController c;
                        public C1069070dok d;
                        public C1086920eHX e;
                        public View f;
                        public boolean g;

                        public final C1086920eHX U() {
                            C1086920eHX c1086920eHX = this.e;
                            if (c1086920eHX != null) {
                                return c1086920eHX;
                            }
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                        public final void onUnBind() {
                            if (this.g) {
                                SharePanelBottomOfTitleViewTag tag = U().LJIILLIIL;
                                Intrinsics.checkNotNullParameter(tag, "tag");
                                Map<SharePanelBottomOfTitleViewTag, View> map = C1070150dqU.LIZ;
                                if (map.containsKey(tag)) {
                                    map.remove(tag);
                                }
                            }
                            super.onUnBind();
                        }

                        public final InterfaceC1094210eTI T(ShareChannelModel shareChannelModel) {
                            Intrinsics.checkNotNullParameter(shareChannelModel, "<this>");
                            if (ShareFeedImpl.LJJI().LJIILLIIL(shareChannelModel)) {
                                shareChannelModel.LJJIII();
                                return shareChannelModel.q;
                            }
                            if (shareChannelModel instanceof AdapterChannelModel) {
                                AdapterChannelModel adapterChannelModel = (AdapterChannelModel) shareChannelModel;
                                if (adapterChannelModel.w) {
                                    return adapterChannelModel.v;
                                }
                                return null;
                            }
                            return null;
                        }

                        public static void W(View view) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x5f);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x5d);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4u);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4t);
                            ViewGroup.LayoutParams layoutParams = null;
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id.sr_);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1__res_0x7f0a17f9);
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f0826ad);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            }
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            layoutParams2.topMargin = UnitUtils.dp2px(2.0d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 8) {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                                return;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                        }

                        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                        public final void onBind(QModel qModel) {
                            boolean z3;
                            InterfaceC1094210eTI interfaceC1094210eTIT;
                            ImChannel imChannel;
                            IIMService iIMServiceLJIILLIIL;
                            ShareChannelModel shareChannelModel;
                            InterfaceC1094210eTI interfaceC1094210eTIT2;
                            ImChannel imChannel2;
                            InterfaceC1094210eTI interfaceC1094210eTIT3;
                            Object obj;
                            ImChannel imChannel3;
                            IIMService iIMServiceLJIILLIIL2;
                            if (qModel != null && (qModel instanceof SharePanelModel)) {
                                SharePanelModel sharePanelModel = (SharePanelModel) qModel;
                                View view = sharePanelModel.g;
                                Dialog dialog = sharePanelModel.e;
                                this.d = (C1069070dok) qModel;
                                if (view != null && dialog != null) {
                                    C1086920eHX c1086920eHXLJIIJ = sharePanelModel.LJIIJ();
                                    Intrinsics.checkNotNullParameter(c1086920eHXLJIIJ, "<set-?>");
                                    this.e = c1086920eHXLJIIJ;
                                    if (U() == null) {
                                        return;
                                    }
                                    this.g = true;
                                    this.f = C1070150dqU.LIZ(U().LJIILLIIL, U().LJFF, getQContext().context(), dialog, true);
                                    List<ShareChannelModel> listEmptyList = U().LJIIZILJ.get("channels");
                                    if (listEmptyList == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : listEmptyList) {
                                        if (Intrinsics.areEqual(((AbstractC1069140dor) obj2).LJIIJ().getValue(), ImChannel.k)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    if (arrayList.size() == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    InterfaceC1093990eSw interfaceC1093990eSw = null;
                                    if (z3) {
                                        this.a = (ShareChannelModel) arrayList.get(0);
                                    }
                                    if (this.a != null && (iIMServiceLJIILLIIL2 = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && iIMServiceLJIILLIIL2.isImReduction()) {
                                        this.a = null;
                                    }
                                    if (U().LIZLLL && U().LJI) {
                                        V(dialog, view);
                                        W(view);
                                    } else if (U().LJI && (iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && !iIMServiceLJIILLIIL.isImReduction() && (shareChannelModel = this.a) != null && T(shareChannelModel) != null) {
                                        V(dialog, view);
                                        ShareChannelModel shareChannelModel2 = this.a;
                                        if (shareChannelModel2 != null) {
                                            interfaceC1094210eTIT2 = T(shareChannelModel2);
                                        } else {
                                            interfaceC1094210eTIT2 = null;
                                        }
                                        if ((interfaceC1094210eTIT2 instanceof ImChannel) && (imChannel2 = (ImChannel) interfaceC1094210eTIT2) != null) {
                                            imChannel2.e = this.b;
                                        }
                                        W(view);
                                    } else {
                                        ShareChannelModel shareChannelModel3 = this.a;
                                        if (shareChannelModel3 != null) {
                                            interfaceC1094210eTIT = T(shareChannelModel3);
                                        } else {
                                            interfaceC1094210eTIT = null;
                                        }
                                        if ((interfaceC1094210eTIT instanceof ImChannel) && (imChannel = (ImChannel) interfaceC1094210eTIT) != null) {
                                            imChannel.i = false;
                                        }
                                        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
                                        String string = U().LJFF.getExtras().getString("enter_from");
                                        if (string == null) {
                                            string = "";
                                        }
                                        c1847680y4Z.LIZJ(2, string, true, "not_meet_basic_conditions", null, null);
                                    }
                                    if (FeedLiveShareServiceImpl.LJIIL().LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
                                        InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
                                        ShareChannelModel shareChannelModel4 = this.a;
                                        if (shareChannelModel4 != null) {
                                            interfaceC1094210eTIT3 = T(shareChannelModel4);
                                        } else {
                                            interfaceC1094210eTIT3 = null;
                                        }
                                        if ((interfaceC1094210eTIT3 instanceof ImChannel) && (imChannel3 = (ImChannel) interfaceC1094210eTIT3) != null) {
                                            obj = imChannel3.e;
                                        } else {
                                            obj = null;
                                        }
                                        if (obj instanceof InterfaceC1093990eSw) {
                                            interfaceC1093990eSw = (InterfaceC1093990eSw) obj;
                                        }
                                        interfaceC1668290tPELJII.LLJLILLLLZIIL(interfaceC1093990eSw);
                                    }
                                }
                            }
                        }

                        public final void V(Dialog dialog, View view) {
                            boolean z3;
                            IExternalShareService shareService;
                            String str;
                            CommonShareDialogPanel commonShareDialogPanel;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            Context context = getQContext().context();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x42);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4t);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4z);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            this.c = new ImSharePanelController(new C1093950eSs(context, dialog, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, U().LJFF, U().LJIIIIZZ, null, U().LJII), this.d);
                            Context context2 = getQContext().context();
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x5f);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x3o);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x40);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                            SharePackage sharePackage = U().LJFF;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x2j);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                            U().getClass();
                            C1846530y2i c1846530y2i = new C1846530y2i((Activity) context2, sharePackage, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, false, (MeasureLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, null, 1, null, this.f, (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4t), U().LJIILIIL, 128);
                            C1846510y2g c1846510y2gLLIIIILZ = null;
                            if (c1846530y2i.LIZ()) {
                                Window window = dialog.getWindow();
                                if (window != null) {
                                    window.setSoftInputMode(48);
                                }
                                if ((dialog instanceof CommonShareDialogPanel) && (commonShareDialogPanel = (CommonShareDialogPanel) dialog) != null) {
                                    commonShareDialogPanel.setInputMode(48);
                                }
                            }
                            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                            SharePackage sharePackage2 = c1846530y2i.LIZIZ;
                            if (sharePackage2 instanceof AwemeSharePackage) {
                                if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(((AwemeSharePackage) sharePackage2).a)) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                sharePackage2.setLocal(str);
                                sharePackage2.setDistanceKm(iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(((AwemeSharePackage) sharePackage2).a, TokenCert.Companion.with("bpea-nearby_common_share_dialog_two_init_im_share_get_mob_distance_from_cache")));
                            }
                            C1069070dok c1069070dok = this.d;
                            if (c1069070dok != null) {
                                z3 = c1069070dok.c;
                            } else {
                                z3 = false;
                            }
                            IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                            if (iIMServiceLJIILLIIL != null && (shareService = iIMServiceLJIILLIIL.getShareService()) != null) {
                                ImSharePanelController imSharePanelController = this.c;
                                Intrinsics.checkNotNull(imSharePanelController);
                                c1846510y2gLLIIIILZ = shareService.LLIIIILZ(c1846530y2i, imSharePanelController, z3);
                            }
                            this.b = c1846510y2gLLIIIILZ;
                        }
                    };
                }
                super(0, qPresenterLJII, z2, 1);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final Object getLongUrlSync(String str, kotlin.coroutines.Continuation<? super String> continuation) {
        return CommandServiceImpl.LIZJ().getLongUrlSync(str, continuation);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1340650ksm getReuseMvThemeHelper(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LJIIL(context, i, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void handleSmsInviteCode(String str, String clipStr) {
        Intrinsics.checkNotNullParameter(clipStr, "clipStr");
        CommandServiceImpl.LIZJ().handleSmsInviteCode(str, clipStr);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI provideAwemeShareChannel(String awemeId, InterfaceC1094210eTI originChannel) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(originChannel, "originChannel");
        return new AwemeIdShareChannel(awemeId, originChannel);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean runBackFlow(Bundle params, InterfaceC1350750l94 interfaceC1350750l94) {
        Intrinsics.checkNotNullParameter(params, "params");
        return CommandServiceImpl.LIZJ().LJJ(params, interfaceC1350750l94);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void setSupportImChannel(InterfaceC1094210eTI channel, boolean z) {
        ImChannel imChannel;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if ((channel instanceof ImChannel) && (imChannel = (ImChannel) channel) != null) {
            imChannel.i = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean allowSave(Activity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (aweme == null) {
            return false;
        }
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1093380eRx c1093380eRx = new C1093380eRx(aweme, "长按打开分享面板实验-下载功能");
        c1093380eRx.LIZLLL = false;
        return c20722815wF.LIZ(new C1093390eRy(c1093380eRx));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1342010kuy getReuseStickerHelper(Context context, String shootWay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, shootWay, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getUserQQShareChannel(SharePackage sharePackage, User user) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean z = UserSharePackage.b;
        return UserSharePackage.Companion.LIZIZ(new QQChannel(), user, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getUserQQZoneShareChannel(SharePackage sharePackage, User user) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean z = UserSharePackage.b;
        return UserSharePackage.Companion.LIZIZ(new QzoneChannel(), user, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getUserWeChatMomentsShareChannel(SharePackage sharePackage, User user) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean z = UserSharePackage.b;
        return UserSharePackage.Companion.LIZIZ(new WechatMomentChannel(), user, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getUserWeChatShareChannel(SharePackage sharePackage, User user) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean z = UserSharePackage.b;
        return UserSharePackage.Companion.LIZIZ(new WechatChannel(), user, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean handleLiveSchema(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (TTLiveService.getLiveService() == null) {
            return false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(context, uri);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final UrlModel getAwemeCover(Context context, Aweme aweme) {
        ImageInfo imageInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Set<Integer> set = AwemeSharePackage.b;
        if (aweme != null) {
            if (aweme.isImage()) {
                List<ImageInfo> imageInfos = aweme.getImageInfos();
                if (imageInfos != null && (imageInfo = (ImageInfo) CollectionsKt___CollectionsKt.first((List) imageInfos)) != null) {
                    return imageInfo.getLabelLarge();
                }
                return null;
            }
            if (aweme.isProductCard()) {
                Video video = aweme.getVideo();
                if (video != null) {
                    return video.getOriginCover();
                }
                return null;
            }
            ShareDependService.LIZ.getClass();
            Video videoLIZIZ = C1081320e8V.LIZ().LIZIZ(context, aweme);
            if (C21629519e6.LJJJIL(aweme)) {
                if (videoLIZIZ != null) {
                    return videoLIZIZ.getCover();
                }
                return null;
            }
            if (videoLIZIZ != null) {
                UrlModel cover = videoLIZIZ.getCover();
                if (cover != null) {
                    return cover;
                }
                return videoLIZIZ.getOriginCover();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final List<InterfaceC1094210eTI> getPublishChannelList(Activity activity, SharePackage sharePackage) {
        AwemeSharePackage awemeSharePackage;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        boolean z = sharePackage.getExtras().getBoolean("ShowAvatarPendant", false);
        boolean z2 = sharePackage.getExtras().getBoolean("BanPublishShareToast", false);
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null && (aweme = awemeSharePackage.a) != null) {
            if (!C1094700eU5.LIZ(aweme, z, z2)) {
                return new ArrayList();
            }
            UgPublishShareServiceImpl.LJFF().LIZIZ();
            return new ArrayList();
        }
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void startCommandShare(C1084000eCp params, String toastContent) {
        ShareInfo shareInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        Context context = params.LJIIJJI;
        String str = params.LJI;
        if (str == null) {
            str = "copy";
        }
        int intValue = ABManager.getInstance().getIntValue(true, "auto_copy", 31744, 3);
        if ((intValue == 1 || intValue == 3) && params.LJIILIIL) {
            Intrinsics.checkNotNull(context);
            SharePackage sharePackage = params.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(sharePackage, "sharePackage");
            Observable<Command> observableLIZ = CommandAndUrlZipperKt.LIZ(context, sharePackage, str);
            if (observableLIZ == null) {
                return;
            }
            Serializable serializableLIZIZ = params.LJIIJ.LIZIZ("share_info");
            if ((serializableLIZIZ instanceof ShareInfo) && (shareInfo = (ShareInfo) serializableLIZIZ) != null) {
                String strLIZJ = params.LJIIJ.LIZJ("desc");
                if (strLIZJ.length() == 0 && (strLIZJ = shareInfo.getShareTitle()) == null) {
                    strLIZJ = "";
                }
                ShareDownloadExtensionsKt.LJ(context, observableLIZ, strLIZJ, str, toastContent);
                return;
            }
            return;
        }
        ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(str), context);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareCollectionFolder(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C181900gA.LIZ()) {
            C20673715oK.LIZ(bundle).LJFF(activity);
            return;
        }
        CollectionFolderSharePackage collectionFolderSharePackageLIZ = C20673715oK.LIZ(bundle);
        ShareDependService.LIZ.getClass();
        ShareDependService shareDependServiceLIZ = C1081320e8V.LIZ();
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        builder.m965setSchemeType(44);
        builder.setSharePackage(collectionFolderSharePackageLIZ);
        builder.setShareTitle(R.string.__res_0x7f1181c2);
        builder.setCancelTitle(R.string.__res_0x7f110cca);
        builder.addChannel(new ImChannel(4, collectionFolderSharePackageLIZ, "", 0));
        builder.addChannel(collectionFolderSharePackageLIZ.LJ(new WechatChannel()));
        builder.addChannel(collectionFolderSharePackageLIZ.LJ(new WechatMomentChannel()));
        builder.addChannel(collectionFolderSharePackageLIZ.LJ(new QQChannel()));
        builder.addChannel(collectionFolderSharePackageLIZ.LJ(new QzoneChannel()));
        builder.addChannel(collectionFolderSharePackageLIZ.LJ(new WeiboChannel(activity, null, 2, null)));
        if (collectionFolderSharePackageLIZ.getExtras().getBoolean("report_enable", false) && CollectionFolderSharePackage.LIZLLL()) {
            builder.addSheetAction(new C20677715oy());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareDependServiceLIZ.LJIIIIZZ(activity, builder.build(), -1));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void injectUniversalConfig(SharePanelConfig.Builder builder, Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        UniversalConfigKt.injectUniversal(builder, activity);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getUserWeiboShareChannel(SharePackage sharePackage, User user, Activity activity) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z = UserSharePackage.b;
        return UserSharePackage.Companion.LIZIZ(new WeiboChannel(activity, null, 2, null), user, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareFsRoom(Activity activity, ShareParams live, C14NT callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveSharePackage.Companion.LJIIIIZZ(activity, live, callback);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void miniAppQrCodeShareDoShare(Activity context, final SharePackage sharePackage, final OnMicroShareEventListener onMicroShareEventListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (C20683815px.LIZ) {
            ALog.i("MiniAppQrCodeShare", "current is showing, not need show again");
            return;
        }
        MiniAppShareQrCodeParams miniAppShareQrCodeParams = MiniAppShareQrCodeParams.INSTANCE;
        QrShowInfo qrShowInfoLJIIL = miniAppShareQrCodeParams.LJIIL(context, sharePackage);
        C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: X.15lD
            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return MiniAppShareQrCodeParams.INSTANCE.LJIILJJIL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return MiniAppShareQrCodeParams.INSTANCE.LJIILL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                MiniAppShareQrCodeParams miniAppShareQrCodeParams2 = MiniAppShareQrCodeParams.INSTANCE;
                SharePackage sharePackage2 = sharePackage;
                final OnMicroShareEventListener onMicroShareEventListener2 = onMicroShareEventListener;
                miniAppShareQrCodeParams2.LJJ(config, new C1090390eN8() { // from class: X.15pq
                    @Override // X.C1090390eN8
                    public final void LIZ() {
                        OnMicroShareEventListener onMicroShareEventListener3 = onMicroShareEventListener2;
                        if (onMicroShareEventListener3 != null) {
                            onMicroShareEventListener3.onCancel("{}");
                        }
                        OnMicroShareEventListener onMicroShareEventListener4 = onMicroShareEventListener2;
                        if (onMicroShareEventListener4 != null) {
                            onMicroShareEventListener4.onDialogClick("screenshot_qrcode", "cancel");
                        }
                        ALog.i("MiniAppQrCodeShare", "onCancel");
                    }

                    @Override // X.C1090390eN8
                    public final void LIZJ() {
                        OnMicroShareEventListener onMicroShareEventListener3 = onMicroShareEventListener2;
                        if (onMicroShareEventListener3 != null) {
                            onMicroShareEventListener3.onDialogShow("screenshot_qrcode");
                        }
                        C20683815px.LIZ = true;
                        ALog.i("MiniAppQrCodeShare", "onDialogShow");
                    }

                    @Override // X.C1090390eN8
                    public final void LIZLLL() {
                        OnMicroShareEventListener onMicroShareEventListener3 = onMicroShareEventListener2;
                        if (onMicroShareEventListener3 != null) {
                            onMicroShareEventListener3.onDialogHide("screenshot_qrcode");
                        }
                        C20683815px.LIZ = false;
                        ALog.i("MiniAppQrCodeShare", "onDialogUnShow");
                    }

                    @Override // X.C1090390eN8
                    public final void LIZIZ(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        if (Intrinsics.areEqual(key, "save_local")) {
                            key = "album";
                        }
                        OnMicroShareEventListener onMicroShareEventListener3 = onMicroShareEventListener2;
                        if (onMicroShareEventListener3 != null) {
                            onMicroShareEventListener3.onDialogClick("screenshot_qrcode", key);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onChannelClick, key = ");
                        sb.append(key);
                        ALog.i("MiniAppQrCodeShare", StringBuilderCache.release(sb));
                    }

                    @Override // X.C1090390eN8
                    public final void LJ(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        OnMicroShareEventListener onMicroShareEventListener3 = onMicroShareEventListener2;
                        if (onMicroShareEventListener3 != null) {
                            onMicroShareEventListener3.onSuccess("{}");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFinish, key = ");
                        sb.append(key);
                        ALog.i("MiniAppQrCodeShare", StringBuilderCache.release(sb));
                    }
                }, sharePackage2);
            }
        });
        c20651215kh.LIZIZ = 12;
        c20651215kh.LIZIZ(miniAppShareQrCodeParams.LJIIIIZZ(sharePackage));
        c20651215kh.LIZLLL(miniAppShareQrCodeParams.LJIIJ(sharePackage));
        c20651215kh.LIZJ(qrShowInfoLJIIL);
        c20651215kh.LIZ(context);
        c20651215kh.LJI = 1;
        c20651215kh.LJIIJ = sharePackage.getIdentifier();
        c20651215kh.LJIIJJI = sharePackage.getExtras().getString("enter_from");
        final ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        ShareQrCodeManager.LIZIZ(shareQrcodeConfig, new AbstractC20650215kX() { // from class: X.0eTo
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                MiniAppShareQrCodeParams.INSTANCE.LJIJJLI(shareQrcodeConfig, i, z, sharePackage);
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                MiniAppShareQrCodeParams.INSTANCE.LJIL(shareQrcodeConfig, i, z, sharePackage);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final boolean openSocialActionsPanel(Aweme aweme, String enterMethod, Bundle extras) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(extras, "extras");
        boolean zEquals = extras.getString("event_type", "").equals("inside_flashback");
        if (PadCustomViewServiceImpl.LIZIZ().LJI() && !Intrinsics.areEqual(enterMethod, "long_press") && !zEquals) {
            z = false;
        } else {
            z = true;
        }
        if (((!Intrinsics.areEqual(enterMethod, "long_press") || !C1083510eC2.LIZ()) && !zEquals) || extras.getBoolean("is_dsp", false) || extras.getInt("screen_orientation", 0) == 1 || aweme.isMeteor() || aweme.isMusicVideo() || !z) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final InterfaceC1094210eTI getGroupTokenShareChannel(SharePackage sharePackage, String conversationId, int i, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (!(sharePackage instanceof GroupSharePackage)) {
            return null;
        }
        return new GroupTokenShareChannel((GroupSharePackage) sharePackage, new DouYinGroupPswChannelV2(), conversationId, i, mobParams);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void genShareCode(Context ctx, Bundle bundle, Object obj, Object obj2) {
        InterfaceC1094210eTI wechatChannel;
        String string;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (obj instanceof ShareParams) {
            LiveSharePackage liveSharePackageLJII = LiveSharePackage.Companion.LJII((ShareParams) obj, ctx);
            int i = liveSharePackageLJII.e;
            if (bundle != null && (string = bundle.getString("channel")) != null && string.hashCode() == 1543191865 && string.equals("wechat_moment")) {
                wechatChannel = new WechatMomentChannel();
            } else {
                wechatChannel = new WechatChannel();
            }
            new CommandSharePlatformChannel(i, liveSharePackageLJII, wechatChannel, new C20662215mT(obj2), 16).LJI(ctx, liveSharePackageLJII.selectContent(wechatChannel));
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareDspMusic(Activity activity, Music music, C1094410eTc listener, Bundle bundle) {
        String str;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (music != null) {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("dsp_music");
            String mid = music.getMid();
            if (mid == null) {
                mid = "";
            }
            builder.LIZIZ = mid;
            MusicSharePackage musicSharePackage = new MusicSharePackage(builder, music);
            Bundle extras = musicSharePackage.getExtras();
            extras.putString("schema_type", "3");
            extras.putString("panel_name", "share_3row_panel");
            extras.putString("app_name", activity.getString(R.string.app_name));
            UrlModel coverThumb = music.getCoverThumb();
            if (coverThumb == null || (urlList = coverThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            extras.putString("thumb_url", str);
            extras.putSerializable("video_cover", music.getCoverMedium());
            extras.putSerializable("music_cover", music.getCoverMedium());
            extras.putSerializable("cover_thumb", music.getCoverThumb());
            extras.putString("music_id", music.getMid());
            if (bundle != null) {
                string = bundle.getString("process_id");
            } else {
                string = null;
            }
            extras.putString("process_id", string);
            extras.putString("music_name", music.getMusicName());
            extras.putString("music_author_name", music.getAuthorName());
            if (bundle != null) {
                string2 = bundle.getString("from_group_id");
            } else {
                string2 = null;
            }
            extras.putString("from_group_id", string2);
            if (bundle != null) {
                string3 = bundle.getString("event_type", "");
            } else {
                string3 = null;
            }
            extras.putString("enter_from", string3);
            if (bundle != null) {
                z = bundle.getBoolean("is_dsp", false);
            } else {
                z = false;
            }
            extras.putBoolean("is_dsp", z);
            if (bundle != null) {
                z2 = bundle.getBoolean("is_dsp_music", false);
            } else {
                z2 = false;
            }
            extras.putBoolean("is_dsp_music", z2);
            if (bundle != null && bundle.getBoolean("show_success_toast")) {
                extras.putBoolean("show_success_toast", true);
                extras.putBoolean("hideToast", true);
            }
            SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
            if (bundle != null && bundle.getBoolean("share_to_daily")) {
                String string4 = bundle.getString("event_type", "");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                C20664215mn.LIZ(builder2, new ShareToDailyChannel(musicSharePackage, string4));
            }
            ShareDependService.LIZ.getClass();
            C20664215mn.LIZ(builder2, C1081320e8V.LIZ().LJJJI(musicSharePackage, "", -1, null));
            UniversalConfigKt.injectUniversal(builder2, activity);
            BusinessComponentServiceUtils.getLabService().getClass();
            ((IMusicDislikeService) LocalTest.get().getInnerLabService(IMusicDislikeService.class)).LIZLLL(builder2);
            builder2.sharePackage(musicSharePackage);
            builder2.setSchemeType(3);
            builder2.listener(listener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder2.build(), -1));
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareMix(Activity activity, MixStruct mixStruct, List<? extends Aweme> list, String enterFrom, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C20672815oB.LIZIZ(activity, mixStruct, list, enterFrom, bundle);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final SharePackage parseAweme(Context context, Aweme aweme, int i, String str, String str2) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Set<Integer> set = AwemeSharePackage.b;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        return AwemeSharePackage.Companion.LJIIIIZZ(aweme, context, i, str3, str4, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void sharePrivateAfterPublishDialog(Activity activity, Aweme aweme, int i, boolean z, Function1<? super CanShowPopupWindow, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sharePrivateAfterPublishDialog(activity, aweme, i, z, callback, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void sharePlaylet(Activity activity, final SeriesStructV2 seriesStructV2, List<? extends Aweme> list, final String enterFrom, final String previousPage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        if (C181900gA.LIZ()) {
            PlayLetSharePackage.Companion.LIZJ(activity, seriesStructV2, list, enterFrom, previousPage);
            return;
        }
        if (seriesStructV2 == null) {
            return;
        }
        PlayLetSharePackage playLetSharePackageLIZIZ = PlayLetSharePackage.Companion.LIZIZ(activity, seriesStructV2, list, enterFrom, previousPage);
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        ShareDependService.LIZ.getClass();
        C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(playLetSharePackageLIZIZ, enterFrom, -1, null));
        ShareProxyService.shareService().injectUniversalConfig(builder, activity, true);
        builder.addChannel(PlayLetSharePackage.Companion.LIZ(new WechatMomentChannel(), seriesStructV2, playLetSharePackageLIZIZ));
        builder.addChannel(PlayLetSharePackage.Companion.LIZ(new WechatChannel(), seriesStructV2, playLetSharePackageLIZIZ));
        builder.addChannel(PlayLetSharePackage.Companion.LIZ(new QQChannel(), seriesStructV2, playLetSharePackageLIZIZ));
        builder.addChannel(PlayLetSharePackage.Companion.LIZ(new QzoneChannel(), seriesStructV2, playLetSharePackageLIZIZ));
        String uid = null;
        builder.addChannel(PlayLetSharePackage.Companion.LIZ(new WeiboChannel(activity, null, 2, null), seriesStructV2, playLetSharePackageLIZIZ));
        builder.sharePackage(playLetSharePackageLIZIZ);
        builder.addSheetAction(new BaseCopyAction(43, "", true));
        builder.addSheetAction(new QrCodeSharePlatformAction(43, playLetSharePackageLIZIZ, null, 0 == true ? 1 : 0, 12));
        User user = seriesStructV2.author;
        if (user != null) {
            uid = user.getUid();
        }
        if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
            builder.addSheetAction(new C20678015p1(seriesStructV2));
        }
        builder.listener(new C1094410eTc() { // from class: X.15pA
            @Override // X.C1094410eTc, X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                IPlayletMonitorUtilService iPlayletMonitorUtilServiceLIZLLL;
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                PlayletServiceProvider.INSTANCE.getClass();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletMonitorUtilService.class, false);
                if (serviceFromMap != null) {
                    iPlayletMonitorUtilServiceLIZLLL = (IPlayletMonitorUtilService) serviceFromMap;
                } else {
                    iPlayletMonitorUtilServiceLIZLLL = PlayletMonitorUtilService.LIZLLL();
                }
                Intrinsics.checkNotNullExpressionValue(iPlayletMonitorUtilServiceLIZLLL, "getService(...)");
                SeriesStructV2 seriesStructV22 = seriesStructV2;
                iPlayletMonitorUtilServiceLIZLLL.LIZJ(seriesStructV22.seriesId, seriesStructV22.author.getUid(), previousPage, enterFrom, channel.key());
            }
        });
        builder.setSchemeType(43);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder.build(), -1));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareSticker(Activity activity, NewFaceStickerBean newFaceStickerBean, String str, List<? extends Aweme> list, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StickerSharePackage.Companion.LIZ(activity, newFaceStickerBean, str, list, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final LinkDefaultSharePackage shareMiniLunaPackage(Context context, String itemType, Aweme aweme, String str, C1092940eRF lunaPageInfo, IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(lunaPageInfo, "lunaPageInfo");
        return C1092900eRB.LIZIZ(context, itemType, aweme, str, lunaPageInfo, iImShareCallback);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareTrendsFromTrendsDetailPage(String str, Activity activity, TrendsInfo trendsInfo, UrlModel urlModel, String str2, InterfaceC1084240eDD listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TrendsSharePackage.Companion.LIZ(str, activity, trendsInfo, urlModel, str2, listener);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final Dialog shareAweme(Activity activity, Fragment fragment, Aweme aweme, boolean z, InterfaceC2238708j8<C21629419e5> eventListener, Bundle extras) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new C20682815pn(activity, fragment, aweme, eventListener, extras).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareAwemeToDaily(Aweme aweme, Activity activity, int i, String enterFrom, String enterMethod, Bundle extras) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Set<Integer> set = AwemeSharePackage.b;
        AwemeSharePackage awemeSharePackageLJFF = AwemeSharePackage.Companion.LJFF(aweme, activity, i, enterFrom, enterMethod, extras);
        String string = awemeSharePackageLJFF.getExtras().getString(ExtraKey.enterFrom.getValue(), enterFrom);
        ShareChannelService shareChannelServiceLJI = ShareChannelImpl.LJI();
        Intrinsics.checkNotNull(string);
        GrDownloadForbiddenChannel grDownloadForbiddenChannelLIZIZ = shareChannelServiceLJI.LIZIZ(aweme, awemeSharePackageLJFF, string);
        if (grDownloadForbiddenChannelLIZIZ != null) {
            grDownloadForbiddenChannelLIZIZ.LJI(activity, awemeSharePackageLJFF.selectContent(grDownloadForbiddenChannelLIZIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // com.ss.android.ugc.aweme.share.ShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sharePrivateAfterPublishDialog(final android.app.Activity r3, final com.ss.android.ugc.aweme.feed.model.Aweme r4, int r5, final boolean r6, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow, kotlin.Unit> r7, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r8) {
        /*
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List r0 = r4.getImageInfos()
            if (r0 == 0) goto L3c
            java.util.List r0 = r4.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L3c
            r1 = 1
        L23:
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 != 0) goto L31
            if (r1 == 0) goto L3e
        L31:
            X.0JZR r1 = new X.0JZR
            r1.<init>()
            r0 = 150(0x96, float:2.1E-43)
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(r1, r0)
            return
        L3c:
            r1 = 0
            goto L23
        L3e:
            if (r8 == 0) goto L48
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r0)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareServiceImpl.sharePrivateAfterPublishDialog(android.app.Activity, com.ss.android.ugc.aweme.feed.model.Aweme, int, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final SharePanelConfigV2 shareAwemeConfig(Activity activity, Fragment fragment, Aweme aweme, boolean z, InterfaceC2238708j8<C21629419e5> eventListener, Bundle extras) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C20682815pn c20682815pn = new C20682815pn(activity, fragment, aweme, eventListener, extras);
        if (CoinShareManagerServiceImpl.LJJIJLIJ().LIZ()) {
            c20682815pn.LJ.putBoolean("key_share_im_relation_select_activity_need_callback", true);
        }
        Set<Integer> set = AwemeSharePackage.b;
        Aweme aweme2 = c20682815pn.LIZJ;
        Activity activity2 = c20682815pn.LIZ;
        int i = c20682815pn.LJFF;
        String eventType = c20682815pn.LJI;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        String enterMethod = c20682815pn.LJII;
        Intrinsics.checkNotNullExpressionValue(enterMethod, "enterMethod");
        AwemeSharePackage awemeSharePackageLJFF = AwemeSharePackage.Companion.LJFF(aweme2, activity2, i, eventType, enterMethod, c20682815pn.LJ);
        C1086990eHe c1086990eHe = new C1086990eHe(c20682815pn.LIZLLL, new C20682915po(c20682815pn));
        C20648415kF.LJFF("share_getShare_config_time");
        C1086920eHX c1086920eHXLJIL = ShareFeedImpl.LJJI().LJIL(c20682815pn.LIZ, c20682815pn.LIZIZ, c20682815pn.LIZJ, c1086990eHe, awemeSharePackageLJFF, c20682815pn.LJ, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", c20682815pn.LJII);
        jSONObject.put("dialog_type", "socialpanel");
        C20648415kF.LJ("share_getShare_config_time", jSONObject);
        return c1086920eHXLJIL;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final Dialog shareWithoutChannel(Activity activity, Fragment fragment, Aweme aweme, boolean z, InterfaceC2238708j8<C21629419e5> eventListener, Bundle extras) {
        int iLJIILJJIL;
        int iLJJIII;
        int i;
        IExternalExperimentService experimentService;
        IExternalContactService contactService;
        IExternalContactService contactService2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(extras, "extras");
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && iIMServiceLJIILLIIL.isImReduction()) {
            return null;
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (contactService2 = iIMService.getContactService()) != null) {
            iLJIILJJIL = contactService2.LJIILJJIL("ShareServiceImpl-checkShowIM-1");
        } else {
            iLJIILJJIL = 0;
        }
        IIMService iIMService2 = IMProxy.get();
        if (iIMService2 != null && (contactService = iIMService2.getContactService()) != null) {
            iLJJIII = contactService.LJJIII("ShareServiceImpl-checkShowIM-2");
        } else {
            iLJJIII = 0;
        }
        RelationService relationService = RelationService.INSTANCE;
        if (!relationService.sharePanelEntryService().LJIIJ() && !relationService.sharePanelEntryService().LJI()) {
            IIMService iIMService3 = IMProxy.get();
            if (iIMService3 != null && (experimentService = iIMService3.getExperimentService()) != null) {
                experimentService.LJJIFFI();
                i = 25;
            } else {
                i = 0;
            }
            if (iLJIILJJIL <= i && iLJJIII <= 0) {
                return null;
            }
        }
        extras.putBoolean("ban_all_channel", true);
        return new C20682815pn(activity, fragment, aweme, eventListener, extras).LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareMusic(Activity activity, Music music, C1094410eTc listener, List<? extends Aweme> list, String str, String str2, InterfaceC1084240eDD interfaceC1084240eDD) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (music != null && music.getShareInfo() != null) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            MusicSharePackage musicSharePackageLIZIZ = MusicSharePackage.Companion.LIZIZ(music, activity, list, str, str2);
            SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
            MusicServiceV2Impl.LIZJ().LJJIIJ();
            ShareDependService.LIZ.getClass();
            C20662215mT c20662215mT = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(musicSharePackageLIZIZ, "", -1, null));
            UniversalConfigKt.injectUniversal(builder, activity);
            builder.addChannel(MusicSharePackage.Companion.LIZ(new WechatMomentChannel(), music, musicSharePackageLIZIZ));
            builder.addChannel(MusicSharePackage.Companion.LIZ(new WechatChannel(), music, musicSharePackageLIZIZ));
            builder.addChannel(MusicSharePackage.Companion.LIZ(new QQChannel(), music, musicSharePackageLIZIZ));
            builder.addChannel(MusicSharePackage.Companion.LIZ(new QzoneChannel(), music, musicSharePackageLIZIZ));
            builder.addChannel(MusicSharePackage.Companion.LIZ(new WeiboChannel(activity, null, 2, null), music, musicSharePackageLIZIZ));
            if (!Intrinsics.areEqual(music.getOwnerId(), AccountProxyService.userService().getCurUserId())) {
                builder.addSheetAction(new C1086170eGK(music));
            }
            int i = 3;
            builder.addSheetAction(new LinkSharePlatformAction(i, musicSharePackageLIZIZ, c20662215mT, objArr3 == true ? 1 : 0, 12));
            builder.addSheetAction(new QrCodeSharePlatformAction(i, musicSharePackageLIZIZ, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 8));
            BusinessComponentServiceUtils.getLabService().getClass();
            ((IMusicDislikeService) LocalTest.get().getInnerLabService(IMusicDislikeService.class)).LIZLLL(builder);
            builder.sharePackage(musicSharePackageLIZIZ);
            builder.setSchemeType(3);
            builder.listener(listener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder.build(), -1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0210  */
    @Override // com.ss.android.ugc.aweme.share.ShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void shareTemplate(android.app.Activity r19, com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem r20, java.lang.String r21, int r22, java.lang.String r23, java.lang.Boolean r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareServiceImpl.shareTemplate(android.app.Activity, com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem, java.lang.String, int, java.lang.String, java.lang.Boolean, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final Dialog shareMiniLuna(FragmentActivity activity, Fragment fragment, String itemType, Aweme aweme, String str, C1092940eRF lunaPageInfo, InterfaceC1084240eDD interfaceC1084240eDD, IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(lunaPageInfo, "lunaPageInfo");
        return C1092900eRB.LIZJ(activity, fragment, itemType, aweme, str, lunaPageInfo, interfaceC1084240eDD, iImShareCallback);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void generateSubtitleSpannable(TextView textView, Context context, int i, String label, String type, String tag, String reward, String extraDesc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(extraDesc, "extraDesc");
        if (textView != null) {
            C20647515k6.LJFF(textView, context, i, label, type, tag, reward, extraDesc);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareChallenge(Activity activity, final Challenge challenge, List<? extends Aweme> list, String str, boolean z, final String requestId, String str2, String fromGroupId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        if (C181900gA.LIZ()) {
            Intrinsics.checkNotNull(requestId);
            ChallengeSharePackage.Companion.LJ(activity, challenge, list, requestId, fromGroupId);
            return;
        }
        Intrinsics.checkNotNull(requestId);
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (challenge == null || challenge.getShareInfo() == null) {
            return;
        }
        ChallengeSharePackage challengeSharePackageLIZJ = ChallengeSharePackage.Companion.LIZJ(activity, challenge, fromGroupId, list);
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        UniversalConfigKt.injectUniversal(builder, activity);
        ShareDependService.LIZ.getClass();
        C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(challengeSharePackageLIZJ, "", -1, null));
        builder.addChannel(ChallengeSharePackage.Companion.LIZ(new WechatMomentChannel(), challenge, fromGroupId, challengeSharePackageLIZJ));
        builder.addChannel(ChallengeSharePackage.Companion.LIZ(new WechatChannel(), challenge, fromGroupId, challengeSharePackageLIZJ));
        builder.addChannel(ChallengeSharePackage.Companion.LIZ(new QzoneChannel(), challenge, fromGroupId, challengeSharePackageLIZJ));
        builder.addChannel(ChallengeSharePackage.Companion.LIZ(new QQChannel(), challenge, fromGroupId, challengeSharePackageLIZJ));
        builder.addChannel(ChallengeSharePackage.Companion.LIZ(new WeiboChannel(activity, null, 2, null), challenge, fromGroupId, challengeSharePackageLIZJ));
        builder.addSheetAction(new BaseCopyAction(ChallengeSharePackage.Companion.LIZLLL(challenge), "challenge", true));
        builder.addSheetAction(new QrCodeSharePlatformAction(ChallengeSharePackage.Companion.LIZLLL(challenge), challengeSharePackageLIZJ, null, ChallengeShareQrCodeParams.INSTANCE));
        builder.sharePackage(challengeSharePackageLIZJ);
        builder.setSchemeType(ChallengeSharePackage.Companion.LIZLLL(challenge));
        builder.listener(new C1094410eTc() { // from class: X.0eTa
            @Override // X.C1094410eTc, X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                if (C1085920eFv.LIZIZ(action)) {
                    ChallengeSharePackage.Companion.LIZIZ(challenge, action.key(), true, context, requestId);
                }
            }

            @Override // X.C1094410eTc, X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z2, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                ChallengeSharePackage.Companion.LIZIZ(challenge, channel.key(), z2, context, requestId);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder.build(), -1));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareEmojiResource(Activity activity, long j, String displayName, String showIconUrl, String enterFrom, String authorId, String scene, String chatType, String desc) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(showIconUrl, "showIconUrl");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(desc, "desc");
        EmojiResourceSharePackage.Companion.LIZIZ(activity, j, displayName, showIconUrl, enterFrom, authorId, scene, chatType, desc);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareToWechat(Aweme aweme, final Context context, String shareScene, String eventType, String enterMethod, String extraParams, Map<String, String> extras, final Function0<Unit> onSuccess, final Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareScene, "shareScene");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Set<Integer> set = AwemeSharePackage.b;
        AwemeSharePackage awemeSharePackageLJFF = AwemeSharePackage.Companion.LJFF(aweme, context, 0, eventType, enterMethod, new Bundle());
        for (Map.Entry<String, String> entry : extras.entrySet()) {
            awemeSharePackageLJFF.getExtras().putString(entry.getKey(), entry.getValue());
        }
        C1094660eU1 c1094660eU1 = new C1094660eU1();
        c1094660eU1.LJII = CommandServiceImpl.LIZJ().LIZIZ(aweme);
        CommandMessage commandMessage = VideoShareCommandParams.INSTANCE.LJIIJ(awemeSharePackageLJFF);
        Intrinsics.checkNotNullParameter(commandMessage, "commandMessage");
        c1094660eU1.LJIIIIZZ = commandMessage;
        c1094660eU1.LJIIIZ = shareScene;
        c1094660eU1.LJFF = true;
        c1094660eU1.LJIIJJI = extraParams;
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        c1094660eU1.LIZ(CollectionsKt__CollectionsJVMKt.listOf(desc));
        c1094660eU1.LJIILJJIL = awemeSharePackageLJFF.getIdentifier();
        c1094660eU1.LJIIL = awemeSharePackageLJFF.getExtras().getString("enter_from");
        ShareCommandManager.LIZLLL(new C1094720eU7(c1094660eU1), context, new C1094630eTy() { // from class: X.15o0
            @Override // X.C1094630eTy
            public final void LIZJ(String desc2) {
                Intrinsics.checkNotNullParameter(desc2, "desc");
                onSuccess.invoke();
                ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem("weixin"), context, C20657915lm.LIZ(), true);
            }

            @Override // X.C1094630eTy
            public final void LIZ(C1094720eU7 config, Context context2) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(context2, "context");
                super.LIZ(config, context2);
                onFail.invoke();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareGroup(Activity activity, String str, String str2, MobParams mobParams, boolean z, String str3, String str4, boolean z2, String str5, ShareGroupParams shareGroupParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GroupSharePackage.Companion.LIZIZ(activity, str, str2, mobParams, z, str3, str4, z2, str5, shareGroupParams);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareMusicFromMusicDetailPage(Activity activity, Music music, C1094410eTc listener, List<? extends Aweme> list, String str, String str2, boolean z, InterfaceC1084240eDD interfaceC1084240eDD, String str3, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MusicSharePackage.Companion.LIZJ(activity, music, listener, list, str, str2, str3, function0);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareService
    public final void shareProfile(Handler handler, Activity activity, User user, List<? extends Aweme> list, boolean z, String previousPage, String qrCodeStyle, String str, HashMap<String, String> map, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(qrCodeStyle, "qrCodeStyle");
        C20683015pp c20683015pp = new C20683015pp(activity, user, z);
        c20683015pp.LJ = list;
        c20683015pp.LIZLLL = handler;
        c20683015pp.LJI = previousPage;
        c20683015pp.LJFF = qrCodeStyle;
        c20683015pp.LJII = str;
        c20683015pp.LJIIIIZZ = map;
        c20683015pp.LJIIIZ = bundle;
        shareProfile(c20683015pp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cc  */
    @Override // com.ss.android.ugc.aweme.share.ShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void shareLongVideo(android.app.Activity r21, com.ss.android.ugc.aweme.feed.model.Aweme r22, com.ss.ugc.aweme.LVideoBriefStruct r23, com.ss.ugc.aweme.EpisodeInfoStructNew r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.util.Map<java.lang.String, java.lang.Object> r29, com.ss.android.ugc.aweme.im.service.callbacks.Callback<com.ss.android.ugc.aweme.im.service.model.RelationPanelData> r30) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareServiceImpl.shareLongVideo(android.app.Activity, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.ugc.aweme.LVideoBriefStruct, com.ss.ugc.aweme.EpisodeInfoStructNew, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, com.ss.android.ugc.aweme.im.service.callbacks.Callback):void");
    }
}
