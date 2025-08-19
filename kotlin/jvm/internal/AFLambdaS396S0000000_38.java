package kotlin.jvm.internal;

import O.O;
import X.AbstractC19245310Au;
import X.AbstractC851310XLa;
import X.C01B5;
import X.C039I;
import X.C03V0;
import X.C09I5;
import X.C0KKY;
import X.C0LBU;
import X.C0LKR;
import X.C0MC9;
import X.C0REC;
import X.C0XLY;
import X.C100S;
import X.C101Q;
import X.C102Q;
import X.C103M;
import X.C103N;
import X.C10A0;
import X.C10FL;
import X.C10FP;
import X.C10GH;
import X.C10H8;
import X.C111O;
import X.C112I;
import X.C112O;
import X.C112T;
import X.C112U;
import X.C113H;
import X.C114F;
import X.C119Z;
import X.C16NA;
import X.C1758310vkQ;
import X.C1918590zuw;
import X.C1919060zvh;
import X.C1921040zyt;
import X.C1921050zyu;
import X.C192272103v;
import X.C192430109x;
import X.C19252710Dq;
import X.C19252810Dr;
import X.C19252910Ds;
import X.C19253410Dx;
import X.C19278910Ns;
import X.C19279110Nu;
import X.C19279210Nv;
import X.C19286010Ql;
import X.C19306510Yi;
import X.C19311510a6;
import X.C19326910ca;
import X.C19342910fA;
import X.C19367510j8;
import X.C19368810jL;
import X.C19369610jT;
import X.C19369710jU;
import X.C19369810jV;
import X.C19372510jw;
import X.C19386510mC;
import X.C19386610mD;
import X.C19389610mh;
import X.C19425310sS;
import X.C19425510sU;
import X.C19440310us;
import X.C19440410ut;
import X.C19456110xQ;
import X.C19456210xR;
import X.C19460910yC;
import X.C194760111n;
import X.C194761111o;
import X.C194762111p;
import X.C194763111q;
import X.C194764111r;
import X.C194773112a;
import X.C194774112b;
import X.C194777112e;
import X.C194924117v;
import X.C19511411Fd;
import X.C1ADL;
import X.C2227308hI;
import X.C2240821CgP;
import X.C2252381Cz3;
import X.C2264311DdC;
import X.C3192015n;
import X.C378970Emi;
import X.C395360FVj;
import X.C414070G5i;
import X.C415510GAw;
import X.C444930HQa;
import X.C536460Ku9;
import X.C692702gM;
import X.C768310TyE;
import X.C901003Xh;
import X.C970150bFC;
import X.InterfaceC1641950sik;
import X.InterfaceC21314718Ms;
import android.app.Activity;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.model.VideoResponse;
import com.bytedance.jedi.arch.State;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bean.SyncScene;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.collection.collectfolder.RecommendCollectionFolderResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.frequency.KevaStorageImpl;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.contact.service.ContactPermissionListenerManager;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesApi;
import com.ss.android.ugc.aweme.digg.model.LikeUsersResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.favorites.folder.fanslike.FavoriteFansLikeKevaHelper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterFansLikeVideoFavored;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterVideoFavoredLikeOnline;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.model.FollowingCleanResp;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.following.model.FollowingListFiltersResp;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.storage.entity.FollowerBasicUser;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.friends.viewmodel.ShownDataType;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMFloatModeExt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.repo.MateReportResponse;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.metrics.RecommendUserEvent;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper;
import com.ss.android.ugc.aweme.playlet.guide_dialog.PlayletTabGuideUtil;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.model.SeriesPopupStruct;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.groupbuy.TabInfoApi;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlMediaSourceDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.FeatureAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.MultiMode;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.BasicCameraMediaTypeDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraBeautyDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraCountDownDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraCustomStorageDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraEffectDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraFilterDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraFlashDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraMobDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraMusicDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraMusicTabsDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraRatioDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraScanDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraSettingsDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraSpeedDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabModeDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraZoomDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureLivePhotoDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraBasicDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraPosition;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusicTabs;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraSettingsTabs;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureAIEnhanceDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureAIImageExpandDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureChangeCanvasBgDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAICreationDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAITextDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAddImageDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAdvanceEditorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAutoAnchorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAutoCaptionDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorAutoPlayDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorBackgroundDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorBeautyDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorBrushDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorClickForbidEnterTextPanelDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorCustomStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorDraftDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorEditVolumeDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorEffectDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorFilterDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorFlashMobStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorHDRDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorHashTagStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorImageAdjustDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorInfoStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorLyricStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorMentionStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorMusicDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorMusicTabsDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorPinchDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorPlayControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorPoiStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorProgressBarDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorPublishCoverDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorQuickSaveDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorSettingsDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorShareDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorSocialTextDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorStickerCommonDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorTagDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorTextStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorThumbsDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorTitleBarDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorToolbarDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorToolsClientAIDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorUnifyTrimCropDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorVoiceChangeDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorVoteStickerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureGenericTemplateDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureUploadImageDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageBasicEditorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PagePerformanceEditorCompatDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorImagePreviewWindowSizeStrategy;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbarUIConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEraseSourceInfoTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.StickerComponentInitAttachTiming;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.TextStickerClickAction;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.TextStickerPanelCancelStyle;
import com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreviewDSL;
import com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreviewFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishActionBarDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishAtFriendDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishCheckPointDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishCoverDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishDataPreFetchDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishEditDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishFlashMobDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishHashTagDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishMusicDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishShareDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishTitleTemplateDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublishDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublishFeatureDSL;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ImAlbumSupportLivePhotoExperiment;
import com.ss.android.ugc.aweme.setting.ImBrushDefaultColorConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.social.camera.config.base.DefaultFeatureConfigCreator;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraDelayLoadComponentExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraNotesModeExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordTabNameSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordTabTextSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordZoomSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraSkipPrepareEditorResourceExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraTextSupportUploadImageExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextImmediatelyInitStickerComponentSetting;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextModeEditPlaceholderSetting;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.LikeUserList;
import com.ss.android.ugc.aweme.socialrelation.model.SRException;
import com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootConfig;
import com.ss.android.ugc.aweme.userview.AddMateComponentComposer;
import com.ss.android.ugc.aweme.userview.RecommendNegativeComponentComposer;
import com.ss.android.ugc.aweme.userview.UserAvatarComponentComposer;
import com.ss.android.ugc.aweme.userview.UserNameComponentComposer;
import com.ss.android.ugc.aweme.userview.UserRemarkEditComponentComposer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes33.dex */
public class AFLambdaS396S0000000_38 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(856);
    public final int $t;

    public static AFLambdaS396S0000000_38 get$arr$(int i) {
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = (AFLambdaS396S0000000_38) arr$.get(i);
        if (aFLambdaS396S0000000_38 != null) {
            return aFLambdaS396S0000000_38;
        }
        arr$.compareAndSet(i, null, new AFLambdaS396S0000000_38(i));
        return (AFLambdaS396S0000000_38) arr$.get(i);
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
            case 455:
                return invoke$455(this, obj);
            case 456:
                return invoke$456(this, obj);
            case 457:
                return invoke$457(this, obj);
            case 458:
                return invoke$458(this, obj);
            case 459:
                return invoke$459(this, obj);
            case 460:
                return invoke$460(this, obj);
            case 461:
                return invoke$461(this, obj);
            case 462:
                return invoke$462(this, obj);
            case 463:
                return invoke$463(this, obj);
            case 464:
                return invoke$464(this, obj);
            case 465:
                return invoke$465(this, obj);
            case 466:
                return invoke$466(this, obj);
            case 467:
                return invoke$467(this, obj);
            case 468:
                return invoke$468(this, obj);
            case 469:
                return invoke$469(this, obj);
            case 470:
                return invoke$470(this, obj);
            case 471:
                return invoke$471(this, obj);
            case 472:
                return invoke$472(this, obj);
            case 473:
                return invoke$473(this, obj);
            case 474:
                return invoke$474(this, obj);
            case 475:
                return invoke$475(this, obj);
            case 476:
                return invoke$476(this, obj);
            case 477:
                return invoke$477(this, obj);
            case 478:
                return invoke$478(this, obj);
            case 479:
                return invoke$479(this, obj);
            case 480:
                return invoke$480(this, obj);
            case 481:
                return invoke$481(this, obj);
            case 482:
                return invoke$482(this, obj);
            case 483:
                return invoke$483(this, obj);
            case 484:
                return invoke$484(this, obj);
            case 485:
                return invoke$485(this, obj);
            case 486:
                return invoke$486(this, obj);
            case 487:
                return invoke$487(this, obj);
            case 488:
                return invoke$488(this, obj);
            case 489:
                return invoke$489(this, obj);
            case 490:
                return invoke$490(this, obj);
            case 491:
                return invoke$491(this, obj);
            case 492:
                return invoke$492(this, obj);
            case 493:
                return invoke$493(this, obj);
            case 494:
                return invoke$494(this, obj);
            case 495:
                return invoke$495(this, obj);
            case 496:
                return invoke$496(this, obj);
            case 497:
                return invoke$497(this, obj);
            case 498:
                return invoke$498(this, obj);
            case 499:
                return invoke$499(this, obj);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj);
            case 501:
                return invoke$501(this, obj);
            case 502:
                return invoke$502(this, obj);
            case 503:
                return invoke$503(this, obj);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this, obj);
            case 505:
                return invoke$505(this, obj);
            case 506:
                return invoke$506(this, obj);
            case 507:
                return invoke$507(this, obj);
            case 508:
                return invoke$508(this, obj);
            case 509:
                return invoke$509(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this, obj);
            case 512:
                return invoke$512(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this, obj);
            case 515:
                return invoke$515(this, obj);
            case 516:
                return invoke$516(this, obj);
            case 517:
                return invoke$517(this, obj);
            case 518:
                return invoke$518(this, obj);
            case 519:
                return invoke$519(this, obj);
            case 520:
                return invoke$520(this, obj);
            case 521:
                return invoke$521(this, obj);
            case 522:
                return invoke$522(this, obj);
            case 523:
                return invoke$523(this, obj);
            case 524:
                return invoke$524(this, obj);
            case 525:
                return invoke$525(this, obj);
            case 526:
                return invoke$526(this, obj);
            case 527:
                return invoke$527(this, obj);
            case 528:
                return invoke$528(this, obj);
            case 529:
                return invoke$529(this, obj);
            case 530:
                return invoke$530(this, obj);
            case 531:
                return invoke$531(this, obj);
            case 532:
                return invoke$532(this, obj);
            case 533:
                return invoke$533(this, obj);
            case 534:
                return invoke$534(this, obj);
            case 535:
                return invoke$535(this, obj);
            case 536:
                return invoke$536(this, obj);
            case 537:
                return invoke$537(this, obj);
            case 538:
                return invoke$538(this, obj);
            case 539:
                return invoke$539(this, obj);
            case 540:
                return invoke$540(this, obj);
            case 541:
                return invoke$541(this, obj);
            case 542:
                return invoke$542(this, obj);
            case 543:
                return invoke$543(this, obj);
            case 544:
                return invoke$544(this, obj);
            case 545:
                return invoke$545(this, obj);
            case 546:
                return invoke$546(this, obj);
            case 547:
                return invoke$547(this, obj);
            case 548:
                return invoke$548(this, obj);
            case 549:
                return invoke$549(this, obj);
            case 550:
                return invoke$550(this, obj);
            case 551:
                return invoke$551(this, obj);
            case 552:
                return invoke$552(this, obj);
            case 553:
                return invoke$553(this, obj);
            case 554:
                return invoke$554(this, obj);
            case 555:
                return invoke$555(this, obj);
            case 556:
                return invoke$556(this, obj);
            case 557:
                return invoke$557(this, obj);
            case 558:
                return invoke$558(this, obj);
            case 559:
                return invoke$559(this, obj);
            case 560:
                return invoke$560(this, obj);
            case 561:
                return invoke$561(this, obj);
            case 562:
                return invoke$562(this, obj);
            case 563:
                return invoke$563(this, obj);
            case 564:
                return invoke$564(this, obj);
            case 565:
                return invoke$565(this, obj);
            case 566:
                return invoke$566(this, obj);
            case 567:
                return invoke$567(this, obj);
            case 568:
                return invoke$568(this, obj);
            case 569:
                return invoke$569(this, obj);
            case 570:
                return invoke$570(this, obj);
            case 571:
                return invoke$571(this, obj);
            case 572:
                return invoke$572(this, obj);
            case 573:
                return invoke$573(this, obj);
            case 574:
                return invoke$574(this, obj);
            case 575:
                return invoke$575(this, obj);
            case 576:
                return invoke$576(this, obj);
            case 577:
                return invoke$577(this, obj);
            case 578:
                return invoke$578(this, obj);
            case 579:
                return invoke$579(this, obj);
            case 580:
                return invoke$580(this, obj);
            case 581:
                return invoke$581(this, obj);
            case 582:
                return invoke$582(this, obj);
            case 583:
                return invoke$583(this, obj);
            case 584:
                return invoke$584(this, obj);
            case 585:
                return invoke$585(this, obj);
            case 586:
                return invoke$586(this, obj);
            case 587:
                return invoke$587(this, obj);
            case 588:
                return invoke$588(this, obj);
            case 589:
                return invoke$589(this, obj);
            case 590:
                return invoke$590(this, obj);
            case 591:
                return invoke$591(this, obj);
            case 592:
                return invoke$592(this, obj);
            case 593:
                return invoke$593(this, obj);
            case 594:
                return invoke$594(this, obj);
            case 595:
                return invoke$595(this, obj);
            case 596:
                return invoke$596(this, obj);
            case 597:
                return invoke$597(this, obj);
            case 598:
                return invoke$598(this, obj);
            case 599:
                return invoke$599(this, obj);
            case 600:
                return invoke$600(this, obj);
            case 601:
                return invoke$601(this, obj);
            case 602:
                return invoke$602(this, obj);
            case 603:
                return invoke$603(this, obj);
            case 604:
                return invoke$604(this, obj);
            case 605:
                return invoke$605(this, obj);
            case 606:
                return invoke$606(this, obj);
            case 607:
                return invoke$607(this, obj);
            case 608:
                return invoke$608(this, obj);
            case 609:
                return invoke$609(this, obj);
            case 610:
                return invoke$610(this, obj);
            case 611:
                return invoke$611(this, obj);
            case 612:
                return invoke$612(this, obj);
            case 613:
                return invoke$613(this, obj);
            case 614:
                return invoke$614(this, obj);
            case 615:
                return invoke$615(this, obj);
            case 616:
                return invoke$616(this, obj);
            case 617:
                return invoke$617(this, obj);
            case 618:
                return invoke$618(this, obj);
            case 619:
                return invoke$619(this, obj);
            case 620:
                return invoke$620(this, obj);
            case 621:
                return invoke$621(this, obj);
            case 622:
                return invoke$622(this, obj);
            case 623:
                return invoke$623(this, obj);
            case 624:
                return invoke$624(this, obj);
            case 625:
                return invoke$625(this, obj);
            case 626:
                return invoke$626(this, obj);
            case 627:
                return invoke$627(this, obj);
            case 628:
                return invoke$628(this, obj);
            case 629:
                return invoke$629(this, obj);
            case 630:
                return invoke$630(this, obj);
            case 631:
                return invoke$631(this, obj);
            case 632:
                return invoke$632(this, obj);
            case 633:
                return invoke$633(this, obj);
            case 634:
                return invoke$634(this, obj);
            case 635:
                return invoke$635(this, obj);
            case 636:
                return invoke$636(this, obj);
            case 637:
                return invoke$637(this, obj);
            case 638:
                return invoke$638(this, obj);
            case 639:
                return invoke$639(this, obj);
            case 640:
                return invoke$640(this, obj);
            case 641:
                return invoke$641(this, obj);
            case 642:
                return invoke$642(this, obj);
            case 643:
                return invoke$643(this, obj);
            case 644:
                return invoke$644(this, obj);
            case 645:
                return invoke$645(this, obj);
            case 646:
                return invoke$646(this, obj);
            case 647:
                return invoke$647(this, obj);
            case 648:
                return invoke$648(this, obj);
            case 649:
                return invoke$649(this, obj);
            case 650:
                return invoke$650(this, obj);
            case 651:
                return invoke$651(this, obj);
            case 652:
                return invoke$652(this, obj);
            case 653:
                return invoke$653(this, obj);
            case 654:
                return invoke$654(this, obj);
            case 655:
                return invoke$655(this, obj);
            case 656:
                return invoke$656(this, obj);
            case 657:
                return invoke$657(this, obj);
            case 658:
                return invoke$658(this, obj);
            case 659:
                return invoke$659(this, obj);
            case 660:
                return invoke$660(this, obj);
            case 661:
                return invoke$661(this, obj);
            case 662:
                return invoke$662(this, obj);
            case 663:
                return invoke$663(this, obj);
            case 664:
                return invoke$664(this, obj);
            case 665:
                return invoke$665(this, obj);
            case 666:
                return invoke$666(this, obj);
            case 667:
                return invoke$667(this, obj);
            case 668:
                return invoke$668(this, obj);
            case 669:
                return invoke$669(this, obj);
            case 670:
                return invoke$670(this, obj);
            case 671:
                return invoke$671(this, obj);
            case 672:
                return invoke$672(this, obj);
            case 673:
                return invoke$673(this, obj);
            case 674:
                return invoke$674(this, obj);
            case 675:
                return invoke$675(this, obj);
            case 676:
                return invoke$676(this, obj);
            case 677:
                return invoke$677(this, obj);
            case 678:
                return invoke$678(this, obj);
            case 679:
                return invoke$679(this, obj);
            case 680:
                return invoke$680(this, obj);
            case 681:
                return invoke$681(this, obj);
            case 682:
                return invoke$682(this, obj);
            case 683:
                return invoke$683(this, obj);
            case 684:
                return invoke$684(this, obj);
            case 685:
                return invoke$685(this, obj);
            case 686:
                return invoke$686(this, obj);
            case 687:
                return invoke$687(this, obj);
            case 688:
                return invoke$688(this, obj);
            case 689:
                return invoke$689(this, obj);
            case 690:
                return invoke$690(this, obj);
            case 691:
                return invoke$691(this, obj);
            case 692:
                return invoke$692(this, obj);
            case 693:
                return invoke$693(this, obj);
            case 694:
                return invoke$694(this, obj);
            case 695:
                return invoke$695(this, obj);
            case 696:
                return invoke$696(this, obj);
            case 697:
                return invoke$697(this, obj);
            case 698:
                return invoke$698(this, obj);
            case 699:
                return invoke$699(this, obj);
            case 700:
                return invoke$700(this, obj);
            case 701:
                return invoke$701(this, obj);
            case 702:
                return invoke$702(this, obj);
            case 703:
                return invoke$703(this, obj);
            case 704:
                return invoke$704(this, obj);
            case 705:
                return invoke$705(this, obj);
            case 706:
                return invoke$706(this, obj);
            case 707:
                return invoke$707(this, obj);
            case 708:
                return invoke$708(this, obj);
            case 709:
                return invoke$709(this, obj);
            case 710:
                return invoke$710(this, obj);
            case 711:
                return invoke$711(this, obj);
            case 712:
                return invoke$712(this, obj);
            case 713:
                return invoke$713(this, obj);
            case 714:
                return invoke$714(this, obj);
            case 715:
                return invoke$715(this, obj);
            case 716:
                return invoke$716(this, obj);
            case 717:
                return invoke$717(this, obj);
            case 718:
                return invoke$718(this, obj);
            case 719:
                return invoke$719(this, obj);
            case OpenOptimizeTakePhotoMaxW.OPTION_W /* 720 */:
                return invoke$720(this, obj);
            case 721:
                return invoke$721(this, obj);
            case 722:
                return invoke$722(this, obj);
            case 723:
                return invoke$723(this, obj);
            case 724:
                return invoke$724(this, obj);
            case 725:
                return invoke$725(this, obj);
            case 726:
                return invoke$726(this, obj);
            case 727:
                return invoke$727(this, obj);
            case 728:
                return invoke$728(this, obj);
            case 729:
                return invoke$729(this, obj);
            case 730:
                return invoke$730(this, obj);
            case 731:
                return invoke$731(this, obj);
            case 732:
                return invoke$732(this, obj);
            case 733:
                return invoke$733(this, obj);
            case 734:
                return invoke$734(this, obj);
            case 735:
                return invoke$735(this, obj);
            case 736:
                return invoke$736(this, obj);
            case 737:
                return invoke$737(this, obj);
            case 738:
                return invoke$738(this, obj);
            case 739:
                return invoke$739(this, obj);
            case 740:
                return invoke$740(this, obj);
            case 741:
                return invoke$741(this, obj);
            case 742:
                return invoke$742(this, obj);
            case 743:
                return invoke$743(this, obj);
            case 744:
                return invoke$744(this, obj);
            case 745:
                return invoke$745(this, obj);
            case 746:
                return invoke$746(this, obj);
            case 747:
                return invoke$747(this, obj);
            case 748:
                return invoke$748(this, obj);
            case 749:
                return invoke$749(this, obj);
            case 750:
                return invoke$750(this, obj);
            case 751:
                return invoke$751(this, obj);
            case 752:
                return invoke$752(this, obj);
            case 753:
                return invoke$753(this, obj);
            case 754:
                return invoke$754(this, obj);
            case 755:
                return invoke$755(this, obj);
            case 756:
                return invoke$756(this, obj);
            case 757:
                return invoke$757(this, obj);
            case 758:
                return invoke$758(this, obj);
            case 759:
                return invoke$759(this, obj);
            case 760:
                return invoke$760(this, obj);
            case 761:
                return invoke$761(this, obj);
            case 762:
                return invoke$762(this, obj);
            case 763:
                return invoke$763(this, obj);
            case 764:
                return invoke$764(this, obj);
            case 765:
                return invoke$765(this, obj);
            case 766:
                return invoke$766(this, obj);
            case 767:
                return invoke$767(this, obj);
            case CameraPositionConfigMaxFrameSize.DEFAULT /* 768 */:
                return invoke$768(this, obj);
            case 769:
                return invoke$769(this, obj);
            case 770:
                return invoke$770(this, obj);
            case 771:
                return invoke$771(this, obj);
            case 772:
                return invoke$772(this, obj);
            case 773:
                return invoke$773(this, obj);
            case 774:
                return invoke$774(this, obj);
            case 775:
                return invoke$775(this, obj);
            case 776:
                return invoke$776(this, obj);
            case 777:
                return invoke$777(this, obj);
            case 778:
                return invoke$778(this, obj);
            case 779:
                return invoke$779(this, obj);
            case 780:
                return invoke$780(this, obj);
            case 781:
                return invoke$781(this, obj);
            case 782:
                return invoke$782(this, obj);
            case 783:
                return invoke$783(this, obj);
            case 784:
                return invoke$784(this, obj);
            case 785:
                return invoke$785(this, obj);
            case 786:
                return invoke$786(this, obj);
            case 787:
                return invoke$787(this, obj);
            case 788:
                return invoke$788(this, obj);
            case 789:
                return invoke$789(this, obj);
            case 790:
                return invoke$790(this, obj);
            case 791:
                return invoke$791(this, obj);
            case 792:
                return invoke$792(this, obj);
            case 793:
                return invoke$793(this, obj);
            case 794:
                return invoke$794(this, obj);
            case 795:
                return invoke$795(this, obj);
            case 796:
                return invoke$796(this, obj);
            case 797:
                return invoke$797(this, obj);
            case 798:
                return invoke$798(this, obj);
            case 799:
                return invoke$799(this, obj);
            case 800:
                return invoke$800(this, obj);
            case 801:
                return invoke$801(this, obj);
            case 802:
                return invoke$802(this, obj);
            case 803:
                return invoke$803(this, obj);
            case 804:
                return invoke$804(this, obj);
            case 805:
                return invoke$805(this, obj);
            case 806:
                return invoke$806(this, obj);
            case 807:
                return invoke$807(this, obj);
            case 808:
                return invoke$808(this, obj);
            case 809:
                return invoke$809(this, obj);
            case 810:
                return invoke$810(this, obj);
            case 811:
                return invoke$811(this, obj);
            case 812:
                return invoke$812(this, obj);
            case 813:
                return invoke$813(this, obj);
            case 814:
                return invoke$814(this, obj);
            case 815:
                return invoke$815(this, obj);
            case 816:
                return invoke$816(this, obj);
            case 817:
                return invoke$817(this, obj);
            case 818:
                return invoke$818(this, obj);
            case 819:
                return invoke$819(this, obj);
            case 820:
                return invoke$820(this, obj);
            case 821:
                return invoke$821(this, obj);
            case 822:
                return invoke$822(this, obj);
            case 823:
                return invoke$823(this, obj);
            case 824:
                return invoke$824(this, obj);
            case 825:
                return invoke$825(this, obj);
            case 826:
                return invoke$826(this, obj);
            case 827:
                return invoke$827(this, obj);
            case 828:
                return invoke$828(this, obj);
            case 829:
                return invoke$829(this, obj);
            case 830:
                return invoke$830(this, obj);
            case 831:
                return invoke$831(this, obj);
            case 832:
                return invoke$832(this, obj);
            case 833:
                return invoke$833(this, obj);
            case 834:
                return invoke$834(this, obj);
            case 835:
                return invoke$835(this, obj);
            case 836:
                return invoke$836(this, obj);
            case 837:
                return invoke$837(this, obj);
            case 838:
                return invoke$838(this, obj);
            case 839:
                return invoke$839(this, obj);
            case 840:
                return invoke$840(this, obj);
            case 841:
                return invoke$841(this, obj);
            case 842:
                return invoke$842(this, obj);
            case 843:
                return invoke$843(this, obj);
            case 844:
                return invoke$844(this, obj);
            case 845:
                return invoke$845(this, obj);
            case 846:
                return invoke$846(this, obj);
            case 847:
                return invoke$847(this, obj);
            case 848:
                return invoke$848(this, obj);
            case 849:
                return invoke$849(this, obj);
            case 850:
                return invoke$850(this, obj);
            case 851:
                return invoke$851(this, obj);
            case 852:
                return invoke$852(this, obj);
            case 853:
                return invoke$853(this, obj);
            case 854:
                return invoke$854(this, obj);
            case 855:
                return invoke$855(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS396S0000000_38(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        User update = (User) obj;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        LikeUsersResponse it = (LikeUsersResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return C2240821CgP.LIZIZ((BaseNotice) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAdvanceEditorDSL advanceEditor = (FeatureEditorAdvanceEditorDSL) obj;
        Intrinsics.checkNotNullParameter(advanceEditor, "$this$advanceEditor");
        advanceEditor.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraZoomDSL zoom = (FeatureCameraZoomDSL) obj;
        Intrinsics.checkNotNullParameter(zoom, "$this$zoom");
        zoom.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        User user = (User) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        return C19286010Ql.LIZ(user);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("from_cf_invite_adapter", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Boolean.valueOf(item instanceof C19425510sU);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Boolean.valueOf(item instanceof C19425310sS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab(UGCMonitor.TYPE_VIDEO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureLivePhotoDSL livePhoto = (FeatureLivePhotoDSL) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPinchDSL pinch = (FeatureEditorPinchDSL) obj;
        Intrinsics.checkNotNullParameter(pinch, "$this$pinch");
        pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerCommonDSL common = (FeatureEditorStickerCommonDSL) obj;
        Intrinsics.checkNotNullParameter(common, "$this$common");
        common.setEnableSetDuration(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEraseSourceInfoTemplate eraseSourceInfo = (FeatureEraseSourceInfoTemplate) obj;
        Intrinsics.checkNotNullParameter(eraseSourceInfo, "$this$eraseSourceInfo");
        eraseSourceInfo.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorImagePreviewWindowSizeStrategy imagePreviewWindowSizeStrategy = (FeatureEditorImagePreviewWindowSizeStrategy) obj;
        Intrinsics.checkNotNullParameter(imagePreviewWindowSizeStrategy, "$this$imagePreviewWindowSizeStrategy");
        imagePreviewWindowSizeStrategy.setUsage(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorCustomStickerDSL customSticker = (FeatureEditorCustomStickerDSL) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        customSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C102Q.LIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C102Q.LIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        StepQuickChooseCollectByLongPress.LJFF.getClass();
        StepQuickChooseCollectByLongPress.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ALog.i("RelationFeedServiceImpl", "reportImpressMateRecommendVideo success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ALog.e("RelationFeedServiceImpl", "reportImpressMateRecommendVideo fail", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ALog.i("FamiliarFollowActionPresenter", "reportImpressMateRecommendVideo success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ALog.e("FamiliarFollowActionPresenter", "reportImpressMateRecommendVideo fail", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C112I) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19460910yC send = (C19460910yC) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJIIJ++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19460910yC send = (C19460910yC) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJIIJ++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C112I) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194763111q setPayloadState = (C194763111q) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return new C194763111q(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C444930HQa.LIZJ("bookComment", "input", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194762111p setPayloadState = (C194762111p) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return new C194762111p(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194761111o setPayloadState = (C194761111o) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return new C194761111o(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FollowingCleanResp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FollowingListFiltersResp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194760111n setPayloadState = (C194760111n) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        return new C194760111n(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C111O(0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C111O(0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ViewGroup.LayoutParams applyLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(applyLayoutParams, "$this$applyLayoutParams");
        applyLayoutParams.width = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194773112a reduce = (C194773112a) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194773112a.LIZ(reduce, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194773112a reduce = (C194773112a) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194773112a.LIZ(reduce, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194773112a reduce = (C194773112a) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194773112a.LIZ(reduce, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        EventMapBuilder mobFriendsLoad = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobFriendsLoad, "$this$mobFriendsLoad");
        mobFriendsLoad.appendParam("count", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C112U setFamiliarFriendCount = (C112U) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendCount, "$this$setFamiliarFriendCount");
        return C112U.LIZ(setFamiliarFriendCount, null, null, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194773112a setLoadingState = (C194773112a) obj;
        Intrinsics.checkNotNullParameter(setLoadingState, "$this$setLoadingState");
        return C194773112a.LIZ(setLoadingState, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        tag.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoiceChangeDSL voiceChange = (FeatureEditorVoiceChangeDSL) obj;
        Intrinsics.checkNotNullParameter(voiceChange, "$this$voiceChange");
        voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPoiStickerDSL poiSticker = (FeatureEditorPoiStickerDSL) obj;
        Intrinsics.checkNotNullParameter(poiSticker, "$this$poiSticker");
        poiSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        hashTagSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMentionStickerDSL mentionSticker = (FeatureEditorMentionStickerDSL) obj;
        Intrinsics.checkNotNullParameter(mentionSticker, "$this$mentionSticker");
        mentionSticker.setEnable(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorLyricStickerDSL lyricSticker = (FeatureEditorLyricStickerDSL) obj;
        Intrinsics.checkNotNullParameter(lyricSticker, "$this$lyricSticker");
        lyricSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFlashMobStickerDSL flashMobSticker = (FeatureEditorFlashMobStickerDSL) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "$this$flashMobSticker");
        flashMobSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setDisableAddBtn(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setCanAddResources(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraScanDSL scan = (FeatureCameraScanDSL) obj;
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        scan.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        SocialLog socialLog = SocialLog.LIZ;
        SocialLog.LJ(6, "MateObd", "report show error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFlashMobStickerDSL flashMobSticker = (FeatureEditorFlashMobStickerDSL) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "$this$flashMobSticker");
        flashMobSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraScanDSL scan = (FeatureCameraScanDSL) obj;
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        scan.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEraseSourceInfoTemplate eraseSourceInfo = (FeatureEraseSourceInfoTemplate) obj;
        Intrinsics.checkNotNullParameter(eraseSourceInfo, "$this$eraseSourceInfo");
        eraseSourceInfo.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab(UGCMonitor.TYPE_PHOTO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbstractC19245310Au(it) { // from class: X.109u
            public final Function0<C10BG> j;
            public ConstraintLayout k;
            public DmtTextView l;

            /* renamed from: m, reason: collision with root package name */
            public AppCompatImageView f3876m;
            public ConstraintLayout n;
            public ConstraintLayout o;
            public volatile boolean p;

            @Override // X.AbstractC19245310Au
            public final Function0<C10BG> h2() {
                return this.j;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(R.layout.__res_0x7f0d205d, it, null);
                Intrinsics.checkNotNullParameter(it, "parent");
                this.j = null;
            }

            @Override // X.AbstractC19245310Au
            public final void l2(C192426109t holderData) {
                Aweme aweme;
                AwemeStatistics statistics;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(holderData, "holderData");
                if (!this.p) {
                    View view = this.itemView;
                    this.k = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svx);
                    this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svz);
                    this.f3876m = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svy);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swd);
                    this.n = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv3);
                    this.o = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv4);
                    this.p = true;
                }
                super.l2(holderData);
                DmtTextView dmtTextView = this.l;
                if (dmtTextView != null) {
                    Object objLIZJ = holderData.LIZ.LIZJ();
                    if ((objLIZJ instanceof Aweme) && (aweme = (Aweme) objLIZJ) != null && (statistics = aweme.getStatistics()) != null && (strLIZLLL = C19245610Ax.LIZLLL(statistics.getDiggCount())) != null && strLIZLLL.length() > 0) {
                        dmtTextView.setText(strLIZLLL);
                        ViewExtensionsKt.LJIIIIZZ(dmtTextView);
                        ConstraintLayout constraintLayout = this.k;
                        if (constraintLayout != null) {
                            ViewExtensionsKt.LJIIIIZZ(constraintLayout);
                        }
                        AppCompatImageView appCompatImageView = this.f3876m;
                        if (appCompatImageView != null) {
                            appCompatImageView.setImageResource(R.drawable.__res_0x7f082d00);
                            ViewExtensionsKt.LJIIIIZZ(appCompatImageView);
                        }
                    }
                }
            }

            @Override // X.AbstractC19245310Au
            public final void k2(C19244810Ap data, PadChannelSectionType sectionType) {
                Aweme aweme;
                ChanFeedVideoStruct chanFeedVideoStruct;
                Video video;
                UrlModel cover;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(sectionType, "sectionType");
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su5);
                if (smartImageView != null) {
                    if (data.LJII() == PadChannelCardDataType.AWEME.getValue()) {
                        Object objLIZJ = data.LIZJ();
                        if ((objLIZJ instanceof Aweme) && (aweme = (Aweme) objLIZJ) != null && (((chanFeedVideoStruct = aweme.chanFeedVideo) != null && (cover = chanFeedVideoStruct.smallCardUrl) != null) || ((video = aweme.getVideo()) != null && (cover = video.getCover()) != null))) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                            lightenImageRequestBuilderLoad.intoImageView(smartImageView);
                            C09BV.LIZ(lightenImageRequestBuilderLoad, smartImageView, data);
                            return;
                        }
                        C109X.LIZIZ("PadLVHistoryVH", "no cover info passed!!");
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error data type: ");
                    sb.append(data.LJII());
                    C109X.LIZIZ("PadLVHistoryVH", StringBuilderCache.release(sb));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
            @Override // X.AbstractC19245310Au
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void m2(X.C19244810Ap r7, X.C19245410Av r8, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "interactType"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
                    r0.getClass()
                    com.bytedance.dux.window.bean.BreakPointClass r4 = com.bytedance.dux.window.DuxWindowAdaptManager.LJIIIZ()
                    r0 = 0
                    float r2 = com.bytedance.dux.window.DuxWindowAdaptManager.LJFF(r0)
                    X.109z r0 = X.C192432109z.LIZJ
                    int r1 = X.C192428109v.LIZ(r4)
                    X.109z r0 = X.C192432109z.LJII
                    java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = r0.LIZIZ
                    java.lang.Object r0 = r0.get(r1)
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    java.lang.Object r0 = r0.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r1 = r0.intValue()
                    X.109V r3 = r7.LIZLLL()
                    if (r3 == 0) goto L99
                    float r5 = (float) r1
                    float r5 = r5 * r2
                    r2 = 1
                    int r1 = r1 - r2
                    X.0VsG r0 = r4.LIZIZ
                    int r0 = r0.LIZIZ
                    int r1 = r1 * r0
                    float r0 = (float) r1
                    float r5 = r5 + r0
                    java.util.ArrayList r1 = r3.LIZIZ()
                    if (r1 == 0) goto L9d
                    java.lang.Integer r0 = X.C814990VrK.LIZ()
                    if (r0 == 0) goto L53
                    int r2 = r0.intValue()
                L53:
                    java.lang.Object r0 = r1.get(r2)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L9d
                    int r1 = r0.intValue()
                L5f:
                    int r0 = r1 + 1
                    int r0 = r0 * 12
                    float r0 = X.C085A.LIZIZ(r0)
                    float r5 = r5 - r0
                    float r0 = (float) r1
                    float r5 = r5 / r0
                    java.lang.Float r0 = r3.LIZJ()
                    if (r0 == 0) goto L9a
                    float r4 = r0.floatValue()
                L74:
                    float r4 = r4 * r5
                    r1 = 0
                    int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L99
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L99
                    androidx.constraintlayout.widget.ConstraintLayout r2 = r6.n
                    if (r2 == 0) goto L8b
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
                    r0 = -1
                    r1.<init>(r0, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
                L8b:
                    androidx.constraintlayout.widget.ConstraintLayout r3 = r6.o
                    if (r3 == 0) goto L99
                    androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
                    int r1 = (int) r5
                    int r0 = (int) r4
                    r2.<init>(r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
                L99:
                    return
                L9a:
                    r4 = 1061158912(0x3f400000, float:0.75)
                    goto L74
                L9d:
                    r1 = 2
                    goto L5f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C192427109u.m2(X.10Ap, X.10Av, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C192430109x(it, 0, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C192430109x(it, 2, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab("all");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoiceChangeDSL voiceChange = (FeatureEditorVoiceChangeDSL) obj;
        Intrinsics.checkNotNullParameter(voiceChange, "$this$voiceChange");
        voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPinchDSL pinch = (FeatureEditorPinchDSL) obj;
        Intrinsics.checkNotNullParameter(pinch, "$this$pinch");
        pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBackgroundDSL background = (FeatureEditorBackgroundDSL) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorDraftDSL editorDraft = (FeatureEditorDraftDSL) obj;
        Intrinsics.checkNotNullParameter(editorDraft, "$this$editorDraft");
        editorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorImageAdjustDSL imageAdjust = (FeatureEditorImageAdjustDSL) obj;
        Intrinsics.checkNotNullParameter(imageAdjust, "$this$imageAdjust");
        imageAdjust.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        tag.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorEffectDSL effect = (FeatureEditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoCaptionDSL autoCaption = (FeatureEditorAutoCaptionDSL) obj;
        Intrinsics.checkNotNullParameter(autoCaption, "$this$autoCaption");
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoiceChangeDSL voiceChange = (FeatureEditorVoiceChangeDSL) obj;
        Intrinsics.checkNotNullParameter(voiceChange, "$this$voiceChange");
        voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPinchDSL pinch = (FeatureEditorPinchDSL) obj;
        Intrinsics.checkNotNullParameter(pinch, "$this$pinch");
        pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBackgroundDSL background = (FeatureEditorBackgroundDSL) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorDraftDSL editorDraft = (FeatureEditorDraftDSL) obj;
        Intrinsics.checkNotNullParameter(editorDraft, "$this$editorDraft");
        editorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorImageAdjustDSL imageAdjust = (FeatureEditorImageAdjustDSL) obj;
        Intrinsics.checkNotNullParameter(imageAdjust, "$this$imageAdjust");
        imageAdjust.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoCaptionDSL autoCaption = (FeatureEditorAutoCaptionDSL) obj;
        Intrinsics.checkNotNullParameter(autoCaption, "$this$autoCaption");
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoiceChangeDSL voiceChange = (FeatureEditorVoiceChangeDSL) obj;
        Intrinsics.checkNotNullParameter(voiceChange, "$this$voiceChange");
        voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPinchDSL pinch = (FeatureEditorPinchDSL) obj;
        Intrinsics.checkNotNullParameter(pinch, "$this$pinch");
        pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBackgroundDSL background = (FeatureEditorBackgroundDSL) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorDraftDSL editorDraft = (FeatureEditorDraftDSL) obj;
        Intrinsics.checkNotNullParameter(editorDraft, "$this$editorDraft");
        editorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorCustomStickerDSL customSticker = (FeatureEditorCustomStickerDSL) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        customSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        hashTagSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorImageAdjustDSL imageAdjust = (FeatureEditorImageAdjustDSL) obj;
        Intrinsics.checkNotNullParameter(imageAdjust, "$this$imageAdjust");
        imageAdjust.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        tag.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorEffectDSL effect = (FeatureEditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoCaptionDSL autoCaption = (FeatureEditorAutoCaptionDSL) obj;
        Intrinsics.checkNotNullParameter(autoCaption, "$this$autoCaption");
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab("all");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraScanDSL scan = (FeatureCameraScanDSL) obj;
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        scan.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoCaptionDSL autoCaption = (FeatureEditorAutoCaptionDSL) obj;
        Intrinsics.checkNotNullParameter(autoCaption, "$this$autoCaption");
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoiceChangeDSL voiceChange = (FeatureEditorVoiceChangeDSL) obj;
        Intrinsics.checkNotNullParameter(voiceChange, "$this$voiceChange");
        voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPinchDSL pinch = (FeatureEditorPinchDSL) obj;
        Intrinsics.checkNotNullParameter(pinch, "$this$pinch");
        pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBackgroundDSL background = (FeatureEditorBackgroundDSL) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorDraftDSL editorDraft = (FeatureEditorDraftDSL) obj;
        Intrinsics.checkNotNullParameter(editorDraft, "$this$editorDraft");
        editorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorImageAdjustDSL imageAdjust = (FeatureEditorImageAdjustDSL) obj;
        Intrinsics.checkNotNullParameter(imageAdjust, "$this$imageAdjust");
        imageAdjust.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        tag.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorEffectDSL effect = (FeatureEditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        EnsureManager.ensureNotReachHere("music_get_artist_task_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        advanceSettings.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C415510GAw it = (C415510GAw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        CardEntry it = (CardEntry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.type);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraScanDSL scan = (FeatureCameraScanDSL) obj;
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        scan.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        CardEntry it = (CardEntry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.title;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19326910ca) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        User user = (User) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        return C19286010Ql.LIZ(user);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((EnterPersonalDetailEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((FollowUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab("all");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendUserEvent) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103N it = (C103N) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19311510a6 it = (C19311510a6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19511411Fd) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        DuxPopupNotice.Builder show = (DuxPopupNotice.Builder) obj;
        Intrinsics.checkNotNullParameter(show, "$this$show");
        show.setDuration(5000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFlashDSL flash = (FeatureCameraFlashDSL) obj;
        Intrinsics.checkNotNullParameter(flash, "$this$flash");
        flash.setTorchMode(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPublishCoverDSL publishCover = (FeatureEditorPublishCoverDSL) obj;
        Intrinsics.checkNotNullParameter(publishCover, "$this$publishCover");
        publishCover.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        IMLog.i("mateReport success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBackgroundDSL background = (FeatureEditorBackgroundDSL) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPlayControlDSL playControl = (FeatureEditorPlayControlDSL) obj;
        Intrinsics.checkNotNullParameter(playControl, "$this$playControl");
        playControl.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        tag.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoCaptionDSL autoCaption = (FeatureEditorAutoCaptionDSL) obj;
        Intrinsics.checkNotNullParameter(autoCaption, "$this$autoCaption");
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoPlayDSL autoPlay = (FeatureEditorAutoPlayDSL) obj;
        Intrinsics.checkNotNullParameter(autoPlay, "$this$autoPlay");
        autoPlay.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setTextColor(-16496243);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraScanDSL scan = (FeatureCameraScanDSL) obj;
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        scan.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSettingsDSL settings = (FeatureEditorSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPoiStickerDSL poiSticker = (FeatureEditorPoiStickerDSL) obj;
        Intrinsics.checkNotNullParameter(poiSticker, "$this$poiSticker");
        poiSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        hashTagSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMentionStickerDSL mentionSticker = (FeatureEditorMentionStickerDSL) obj;
        Intrinsics.checkNotNullParameter(mentionSticker, "$this$mentionSticker");
        mentionSticker.setEnable(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFlashMobStickerDSL flashMobSticker = (FeatureEditorFlashMobStickerDSL) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "$this$flashMobSticker");
        flashMobSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoteStickerDSL voteSticker = (FeatureEditorVoteStickerDSL) obj;
        Intrinsics.checkNotNullParameter(voteSticker, "$this$voteSticker");
        voteSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorEffectDSL effect = (FeatureEditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPinchDSL pinch = (FeatureEditorPinchDSL) obj;
        Intrinsics.checkNotNullParameter(pinch, "$this$pinch");
        pinch.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBackgroundDSL background = (FeatureEditorBackgroundDSL) obj;
        Intrinsics.checkNotNullParameter(background, "$this$background");
        background.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAITextDSL aiText = (FeatureEditorAITextDSL) obj;
        Intrinsics.checkNotNullParameter(aiText, "$this$aiText");
        aiText.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAddImageDSL addImage = (FeatureEditorAddImageDSL) obj;
        Intrinsics.checkNotNullParameter(addImage, "$this$addImage");
        addImage.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureGenericTemplateDSL genericTemplate = (FeatureGenericTemplateDSL) obj;
        Intrinsics.checkNotNullParameter(genericTemplate, "$this$genericTemplate");
        genericTemplate.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPlayControlDSL playControl = (FeatureEditorPlayControlDSL) obj;
        Intrinsics.checkNotNullParameter(playControl, "$this$playControl");
        playControl.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBeautyDSL beauty = (FeatureEditorBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorImageAdjustDSL imageAdjust = (FeatureEditorImageAdjustDSL) obj;
        Intrinsics.checkNotNullParameter(imageAdjust, "$this$imageAdjust");
        imageAdjust.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAdvanceEditorDSL advanceEditor = (FeatureEditorAdvanceEditorDSL) obj;
        Intrinsics.checkNotNullParameter(advanceEditor, "$this$advanceEditor");
        advanceEditor.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPublishCoverDSL publishCover = (FeatureEditorPublishCoverDSL) obj;
        Intrinsics.checkNotNullParameter(publishCover, "$this$publishCover");
        publishCover.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAICreationDSL aiCreation = (FeatureEditorAICreationDSL) obj;
        Intrinsics.checkNotNullParameter(aiCreation, "$this$aiCreation");
        aiCreation.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorEditVolumeDSL editVolume = (FeatureEditorEditVolumeDSL) obj;
        Intrinsics.checkNotNullParameter(editVolume, "$this$editVolume");
        editVolume.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorDraftDSL editorDraft = (FeatureEditorDraftDSL) obj;
        Intrinsics.checkNotNullParameter(editorDraft, "$this$editorDraft");
        editorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        hashTagSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPoiStickerDSL poiSticker = (FeatureEditorPoiStickerDSL) obj;
        Intrinsics.checkNotNullParameter(poiSticker, "$this$poiSticker");
        poiSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorLyricStickerDSL lyricSticker = (FeatureEditorLyricStickerDSL) obj;
        Intrinsics.checkNotNullParameter(lyricSticker, "$this$lyricSticker");
        lyricSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoteStickerDSL voteSticker = (FeatureEditorVoteStickerDSL) obj;
        Intrinsics.checkNotNullParameter(voteSticker, "$this$voteSticker");
        voteSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMentionStickerDSL mentionSticker = (FeatureEditorMentionStickerDSL) obj;
        Intrinsics.checkNotNullParameter(mentionSticker, "$this$mentionSticker");
        mentionSticker.setEnable(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorCustomStickerDSL customSticker = (FeatureEditorCustomStickerDSL) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        customSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFlashMobStickerDSL flashMobSticker = (FeatureEditorFlashMobStickerDSL) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "$this$flashMobSticker");
        flashMobSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolsClientAIDSL toolsClientAi = (FeatureEditorToolsClientAIDSL) obj;
        Intrinsics.checkNotNullParameter(toolsClientAi, "$this$toolsClientAi");
        toolsClientAi.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorClickForbidEnterTextPanelDSL clickForbidEnterTextPanel = (FeatureEditorClickForbidEnterTextPanelDSL) obj;
        Intrinsics.checkNotNullParameter(clickForbidEnterTextPanel, "$this$clickForbidEnterTextPanel");
        clickForbidEnterTextPanel.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEraseSourceInfoTemplate eraseSourceInfo = (FeatureEraseSourceInfoTemplate) obj;
        Intrinsics.checkNotNullParameter(eraseSourceInfo, "$this$eraseSourceInfo");
        eraseSourceInfo.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAIImageExpandDSL aiImageExpand = (FeatureAIImageExpandDSL) obj;
        Intrinsics.checkNotNullParameter(aiImageExpand, "$this$aiImageExpand");
        aiImageExpand.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAIEnhanceDSL aiEnhance = (FeatureAIEnhanceDSL) obj;
        Intrinsics.checkNotNullParameter(aiEnhance, "$this$aiEnhance");
        aiEnhance.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTagDSL tag = (FeatureEditorTagDSL) obj;
        Intrinsics.checkNotNullParameter(tag, "$this$tag");
        tag.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoCaptionDSL autoCaption = (FeatureEditorAutoCaptionDSL) obj;
        Intrinsics.checkNotNullParameter(autoCaption, "$this$autoCaption");
        autoCaption.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoPlayDSL autoPlay = (FeatureEditorAutoPlayDSL) obj;
        Intrinsics.checkNotNullParameter(autoPlay, "$this$autoPlay");
        autoPlay.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoiceChangeDSL voiceChange = (FeatureEditorVoiceChangeDSL) obj;
        Intrinsics.checkNotNullParameter(voiceChange, "$this$voiceChange");
        voiceChange.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorProgressBarDSL progressBar = (FeatureEditorProgressBarDSL) obj;
        Intrinsics.checkNotNullParameter(progressBar, "$this$progressBar");
        progressBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePerformanceEditorCompatDSL performance = (PagePerformanceEditorCompatDSL) obj;
        Intrinsics.checkNotNullParameter(performance, "$this$performance");
        performance.setEnablePrepareResource(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePreviewFeatureDSL feature = (PagePreviewFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishFlashMobDSL flashMob = (FeaturePublishFlashMobDSL) obj;
        Intrinsics.checkNotNullParameter(flashMob, "$this$flashMob");
        flashMob.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishMusicDSL music = (FeaturePublishMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishShareDSL share = (FeaturePublishShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishAtFriendDSL atFriend = (FeaturePublishAtFriendDSL) obj;
        Intrinsics.checkNotNullParameter(atFriend, "$this$atFriend");
        atFriend.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishHashTagDSL hashTag = (FeaturePublishHashTagDSL) obj;
        Intrinsics.checkNotNullParameter(hashTag, "$this$hashTag");
        hashTag.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishTitleTemplateDSL titleTemplate = (FeaturePublishTitleTemplateDSL) obj;
        Intrinsics.checkNotNullParameter(titleTemplate, "$this$titleTemplate");
        titleTemplate.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishDataPreFetchDSL dataPrefetch = (FeaturePublishDataPreFetchDSL) obj;
        Intrinsics.checkNotNullParameter(dataPrefetch, "$this$dataPrefetch");
        dataPrefetch.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishCheckPointDSL checkPoint = (FeaturePublishCheckPointDSL) obj;
        Intrinsics.checkNotNullParameter(checkPoint, "$this$checkPoint");
        checkPoint.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorShareDSL share = (FeatureEditorShareDSL) obj;
        Intrinsics.checkNotNullParameter(share, "$this$share");
        share.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFlashMobStickerDSL flashMobSticker = (FeatureEditorFlashMobStickerDSL) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "$this$flashMobSticker");
        flashMobSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        hashTagSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPoiStickerDSL poiSticker = (FeatureEditorPoiStickerDSL) obj;
        Intrinsics.checkNotNullParameter(poiSticker, "$this$poiSticker");
        poiSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorLyricStickerDSL lyricSticker = (FeatureEditorLyricStickerDSL) obj;
        Intrinsics.checkNotNullParameter(lyricSticker, "$this$lyricSticker");
        lyricSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorVoteStickerDSL voteSticker = (FeatureEditorVoteStickerDSL) obj;
        Intrinsics.checkNotNullParameter(voteSticker, "$this$voteSticker");
        voteSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMentionStickerDSL mentionSticker = (FeatureEditorMentionStickerDSL) obj;
        Intrinsics.checkNotNullParameter(mentionSticker, "$this$mentionSticker");
        mentionSticker.setEnable(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorCustomStickerDSL customSticker = (FeatureEditorCustomStickerDSL) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        customSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorSocialTextDSL socialText = (FeatureEditorSocialTextDSL) obj;
        Intrinsics.checkNotNullParameter(socialText, "$this$socialText");
        socialText.setEnableSocialTextMode(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureChangeCanvasBgDSL changeCanvasBg = (FeatureChangeCanvasBgDSL) obj;
        Intrinsics.checkNotNullParameter(changeCanvasBg, "$this$changeCanvasBg");
        changeCanvasBg.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorDraftDSL editorDraft = (FeatureEditorDraftDSL) obj;
        Intrinsics.checkNotNullParameter(editorDraft, "$this$editorDraft");
        editorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        User user = (User) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        return C19286010Ql.LIZ(user);
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C103M it = (C103M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCountDownDSL countDown = (FeatureCameraCountDownDSL) obj;
        Intrinsics.checkNotNullParameter(countDown, "$this$countDown");
        countDown.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureLivePhotoDSL livePhoto = (FeatureLivePhotoDSL) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraScanDSL scan = (FeatureCameraScanDSL) obj;
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        scan.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSpeedDSL speed = (FeatureCameraSpeedDSL) obj;
        Intrinsics.checkNotNullParameter(speed, "$this$speed");
        speed.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAdvanceEditorDSL advanceEditor = (FeatureEditorAdvanceEditorDSL) obj;
        Intrinsics.checkNotNullParameter(advanceEditor, "$this$advanceEditor");
        advanceEditor.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAICreationDSL aiCreation = (FeatureEditorAICreationDSL) obj;
        Intrinsics.checkNotNullParameter(aiCreation, "$this$aiCreation");
        aiCreation.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEraseSourceInfoTemplate eraseSourceInfo = (FeatureEraseSourceInfoTemplate) obj;
        Intrinsics.checkNotNullParameter(eraseSourceInfo, "$this$eraseSourceInfo");
        eraseSourceInfo.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerCommonDSL common = (FeatureEditorStickerCommonDSL) obj;
        Intrinsics.checkNotNullParameter(common, "$this$common");
        common.setEnableSetDuration(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorCustomStickerDSL customSticker = (FeatureEditorCustomStickerDSL) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        customSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPoiStickerDSL poiSticker = (FeatureEditorPoiStickerDSL) obj;
        Intrinsics.checkNotNullParameter(poiSticker, "$this$poiSticker");
        poiSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHashTagStickerDSL hashTagSticker = (FeatureEditorHashTagStickerDSL) obj;
        Intrinsics.checkNotNullParameter(hashTagSticker, "$this$hashTagSticker");
        hashTagSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMentionStickerDSL mentionSticker = (FeatureEditorMentionStickerDSL) obj;
        Intrinsics.checkNotNullParameter(mentionSticker, "$this$mentionSticker");
        mentionSticker.setEnable(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorLyricStickerDSL lyricSticker = (FeatureEditorLyricStickerDSL) obj;
        Intrinsics.checkNotNullParameter(lyricSticker, "$this$lyricSticker");
        lyricSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFlashMobStickerDSL flashMobSticker = (FeatureEditorFlashMobStickerDSL) obj;
        Intrinsics.checkNotNullParameter(flashMobSticker, "$this$flashMobSticker");
        flashMobSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorEffectDSL effect = (FeatureEditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorPlayControlDSL playControl = (FeatureEditorPlayControlDSL) obj;
        Intrinsics.checkNotNullParameter(playControl, "$this$playControl");
        playControl.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerCommonDSL common = (FeatureEditorStickerCommonDSL) obj;
        Intrinsics.checkNotNullParameter(common, "$this$common");
        common.setEnableSetDuration(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAITextDSL aiText = (FeatureEditorAITextDSL) obj;
        Intrinsics.checkNotNullParameter(aiText, "$this$aiText");
        aiText.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoPlayDSL autoPlay = (FeatureEditorAutoPlayDSL) obj;
        Intrinsics.checkNotNullParameter(autoPlay, "$this$autoPlay");
        autoPlay.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFilterDSL filter = (FeatureCameraFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorFilterDSL filter = (FeatureEditorFilterDSL) obj;
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorHDRDSL hdr = (FeatureEditorHDRDSL) obj;
        Intrinsics.checkNotNullParameter(hdr, "$this$hdr");
        hdr.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTitleBarDSL titleBar = (FeatureEditorTitleBarDSL) obj;
        Intrinsics.checkNotNullParameter(titleBar, "$this$titleBar");
        titleBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19342910fA) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19367510j8) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((AddMateComponentComposer.UIComposer) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19368810jL) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19369810jV) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((RecommendNegativeComponentComposer.UIComposer) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19369610jT) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((UserAvatarComponentComposer.UIComposer) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19369710jU) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((UserNameComponentComposer.UIComposer) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((C19372510jw) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((UserRemarkEditComponentComposer.UIComposer) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Intrinsics.checkNotNullParameter((UserNameComponentComposer) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraEffectDSL effect = (FeatureCameraEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraAlbumDSL album = (FeatureCameraAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraFlashDSL flash = (FeatureCameraFlashDSL) obj;
        Intrinsics.checkNotNullParameter(flash, "$this$flash");
        flash.setTorchMode(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(99));
        basic.setBlockEditFinish(Boolean.TRUE);
        basic.setSegment(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        advanceSettings.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, enableMode, null, enableMode, null, null, enableMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.camera(get$arr$(107));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String nickname;
        FriendList it = (FriendList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        User user = it.getUser();
        if (user != null && (nickname = user.getNickname()) != null) {
            return nickname;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(120));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureLivePhotoDSL livePhoto = (FeatureLivePhotoDSL) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        livePhoto.setRememberLast(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCustomStorageDSL customStorage = (FeatureCameraCustomStorageDSL) obj;
        Intrinsics.checkNotNullParameter(customStorage, "$this$customStorage");
        customStorage.setRepoName("comment_shoot");
        customStorage.setItems(CollectionsKt__CollectionsJVMKt.listOf(CameraSettingsKey.LivePhotoDefaultOpen));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        textSticker.setEnableTextRead(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = true;
        build.LIZLLL = true;
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.feature(get$arr$(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        unifyTrimCrop.setAddOnlyPhoto(Boolean.TRUE);
        unifyTrimCrop.setCanAddResources(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        toolbar.setForceContentDescUnder(bool);
        toolbar.setForceAllTextNotDisappear(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        textSticker.setEnableTextRead(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ContactPermissionDelegate.LIZ.getClass();
            Keva keva = C102Q.LIZ;
            C19440310us.LJ(true);
            C102Q.LIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C03V0 it = (C03V0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ArrayList) ContactPermissionListenerManager.LIZIZ).remove(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(250));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.100R, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ?? r2 = new Object() { // from class: X.100R

            @SerializedName("selected_topic_id")
            public long LIZ = -1;

            public final void LIZ(long j) {
                this.LIZ = j;
            }
        };
        r2.LIZ(it.longValue());
        return r2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(159));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(BalanceExecutionNormalLow.ID));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable th = (Throwable) obj;
        C19253410Dx.LIZ.getClass();
        MonitorUtils.monitorEvent("collects_cover_cutting", C19253410Dx.LIZ(th, false), null, C19253410Dx.LIZJ(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable th = (Throwable) obj;
        C19253410Dx.LIZ.getClass();
        MonitorUtils.monitorEvent("get_collects_data_list", C19253410Dx.LIZ(th, false), null, C19253410Dx.LIZJ(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeedItemList it = (FeedItemList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code != 0) {
            return Observable.error(C19252710Dq.LIZ(it));
        }
        return Observable.just(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable th = (Throwable) obj;
        C19253410Dx.LIZ.getClass();
        MonitorUtils.monitorEvent("get_favorites_video_list", C19253410Dx.LIZ(th, false), null, C19253410Dx.LIZJ(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19252810Dr it = (C19252810Dr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.just(new C970150bFC(it.LJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        UserAvatarComponentComposer userAvatarComponent = (UserAvatarComponentComposer) obj;
        Intrinsics.checkNotNullParameter(userAvatarComponent, "$this$userAvatarComponent");
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(userAvatarComponent, 341);
        userAvatarComponent.getClass();
        userAvatarComponent.LIZLLL = aLambdaS922S0100000_38;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZIZ = true;
        build.LIZLLL = true;
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZJ = true;
        build.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZJ = true;
        build.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable th = (Throwable) obj;
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        Intrinsics.checkNotNull(th);
        RelationListPreLoadData.LJIIIIZZ = new C0XLY(th);
        CountDownLatch countDownLatch = RelationListPreLoadData.LJIIJ;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Throwable th = (Throwable) obj;
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        Intrinsics.checkNotNull(th);
        RelationListPreLoadData.LIZ = new C0XLY(th);
        CountDownLatch countDownLatch = RelationListPreLoadData.LIZJ;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZIZ = true;
        build.LIZJ = true;
        build.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZIZ = true;
        build.LIZJ = true;
        build.LIZLLL = true;
        String value = SyncScene.FOLLOWING_LIST_REFRESH.getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        build.LJFF = value;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = true;
        build.LIZJ = true;
        build.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, null, 0L, false, false, false, false, false, true, false, null, null, 1919);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, null, 0L, false, false, false, false, false, false, true, null, null, 1791);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        UserAvatarComponentComposer userAvatarComponent = (UserAvatarComponentComposer) obj;
        Intrinsics.checkNotNullParameter(userAvatarComponent, "$this$userAvatarComponent");
        AFLambdaS336S0000000_38 init = AFLambdaS336S0000000_38.get$arr$(325);
        userAvatarComponent.getClass();
        Intrinsics.checkNotNullParameter(init, "init");
        userAvatarComponent.LIZIZ = init;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194764111r setListState = (C194764111r) obj;
        Intrinsics.checkNotNullParameter(setListState, "$this$setListState");
        return C194764111r.LIZ(setListState, CollectionsKt__CollectionsKt.emptyList(), false, false, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, null, 0L, false, false, false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), null, 1535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(reduce, "", 0L, false, false, false, false, false, false, false, null, CollectionsKt__CollectionsKt.emptyList(), 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C112T setFamiliarFriendsState = (C112T) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendsState, "$this$setFamiliarFriendsState");
        return C112T.LIZ(setFamiliarFriendsState, ShownDataType.SHOWN_DATA_TYPE_NORMAL, 0, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        boolean z;
        C1ADL it = (C1ADL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C10FP c10fp = it.LIZ;
        if ((c10fp instanceof C10FL) && c10fp.LIZ() == RequestType.INIT) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C112U setFamiliarFriendCount = (C112U) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendCount, "$this$setFamiliarFriendCount");
        return C112U.LIZ(setFamiliarFriendCount, FriendSearchHint.LIZ(setFamiliarFriendCount.LIZ, "0"), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        List l = (List) obj;
        Intrinsics.checkNotNullParameter(l, "l");
        List<FriendList> listLIZ = C100S.LIZ(l);
        Iterator<FriendList> it = listLIZ.iterator();
        while (it.hasNext()) {
            it.next().usedForRecent = true;
        }
        return listLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        Boolean bool = Boolean.TRUE;
        mediaSource.setVideo(bool);
        mediaSource.setPhoto(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        mediaType.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.TRUE;
        feature.setAddLivePhotoTab(bool);
        feature.setEnableLivePhoto(bool);
        feature.setMultiMode(MultiMode.MULTI_MODE_DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.feature(get$arr$(268));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(26));
        basic.setEnableActivityResultCallback(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(269));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        UserAvatarComponentComposer userAvatarComponent = (UserAvatarComponentComposer) obj;
        Intrinsics.checkNotNullParameter(userAvatarComponent, "$this$userAvatarComponent");
        AFLambdaS336S0000000_38 init = AFLambdaS336S0000000_38.get$arr$(435);
        userAvatarComponent.getClass();
        Intrinsics.checkNotNullParameter(init, "init");
        userAvatarComponent.LIZIZ = init;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        UserAvatarComponentComposer userAvatarComponent = (UserAvatarComponentComposer) obj;
        Intrinsics.checkNotNullParameter(userAvatarComponent, "$this$userAvatarComponent");
        AFLambdaS336S0000000_38 init = AFLambdaS336S0000000_38.get$arr$(438);
        userAvatarComponent.getClass();
        Intrinsics.checkNotNullParameter(init, "init");
        userAvatarComponent.LIZIZ = init;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        MateReportResponse mateReportResponse = (MateReportResponse) obj;
        Intrinsics.checkNotNull(mateReportResponse);
        C2264311DdC.LIZIZ.LJIIJJI().LIZIZ(new ALambdaS922S0100000_38(mateReportResponse, 600));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.flashMobSticker(get$arr$(281));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.feature(get$arr$(285));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        music.setEnable(enableMode);
        music.setEnableSearch(Boolean.TRUE);
        music.setTabs(new FeatureCameraMusicTabs(null, enableMode, enableMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        Boolean bool = Boolean.TRUE;
        mediaSource.setVideo(bool);
        mediaSource.setPhoto(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, EnableMode.ENABLEMOEE_FORCE_CLOSE, null, enableMode, null, null, enableMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(528));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(297));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(298));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.infoSticker(get$arr$(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(29));
        selectControl.setMinCount(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        unifyTrimCrop.setCanAddResources(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.textSticker(get$arr$(303));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(306));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(307));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(30));
        basic.setEnableActivityResultCallback(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(308));
        album.feature(get$arr$(309));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(310));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C692702gM c692702gM = (C692702gM) obj;
        if (c692702gM.LIZ instanceof AppMonitor.IHomeActivity) {
            PadLandingTaskHelper padLandingTaskHelper = PadLandingTaskHelper.LIZ;
            new WeakReference(c692702gM.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(31));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, enableMode, null, enableMode, null, null, enableMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        Boolean bool = Boolean.TRUE;
        mediaType.setPhoto(bool);
        mediaType.setVideo(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(33));
        basic.setPosition(BasicCameraPosition.BasicCameraBack);
        basic.setClickPhotoLongVideo(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, enableMode, null, enableMode, null, null, enableMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        Boolean bool = Boolean.TRUE;
        toolbar.setForceAllTextNotDisappear(bool);
        toolbar.setForceContentDescUnder(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(get$arr$(413));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        if (((TabInfoApi.TabInfoResp) obj).isAhead()) {
            CollectCategoryViewModel.b.getClass();
            CollectCategoryViewModel.Companion.LIZLLL(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(421));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(422));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(423));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(424));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C395360FVj.LIZ(new ALambdaS869S0100000_38(it, (Function0<Unit>) 593));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        boolean zIsHideLikeTab;
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TabSetting tabSetting = it.getTabSetting();
        if (tabSetting != null) {
            zIsHideLikeTab = tabSetting.isHideLikeTab();
        } else {
            zIsHideLikeTab = false;
        }
        return Boolean.valueOf(!zIsHideLikeTab);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(432));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(433));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(434));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(435));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecUserUser.Companion.getClass();
        return C1918590zuw.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(476));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(47));
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(479));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(485));
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(486));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(487));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.camera(get$arr$(484));
        featureConfig.album(get$arr$(488));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(48));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(491));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(49));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        textSticker.setEnableHashTag(bool);
        textSticker.setEnableTextRead(bool);
        textSticker.setEnableMentionTag(bool);
        textSticker.setEnableMaskStyle(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.textSticker(get$arr$(503));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.FALSE;
        textSticker.setEnableTextRead(bool);
        textSticker.setEnableHashTag(bool);
        textSticker.setEnableMentionTag(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.TRUE);
        mediaType.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(get$arr$(518));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(51));
        basic.setPosition(BasicCameraPosition.BasicCameraPositionFront);
        basic.setClickPhotoLongVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(get$arr$(519));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        DuxBasicPanel duxBasicPanel;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxBasicPanel duxBasicPanel2 = NotSeeHimPostPanel.LIZIZ;
        if (duxBasicPanel2 != null && duxBasicPanel2.isVisible() && (duxBasicPanel = NotSeeHimPostPanel.LIZIZ) != null) {
            duxBasicPanel.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setEnableLivePhoto(bool);
        feature.setAddLivePhotoTab(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setAddLivePhotoTab(bool);
        feature.setEnableLivePhoto(bool);
        feature.setMultiMode(MultiMode.MULTI_MODE_DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(526));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(527));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setEnableLivePhoto(bool);
        feature.setAddLivePhotoTab(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(528));
        album.feature(get$arr$(529));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(530));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setAddLivePhotoTab(bool);
        feature.setEnableLivePhoto(bool);
        feature.setMultiMode(MultiMode.MULTI_MODE_DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(534));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(535));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(536));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(537));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        EnableMode enableMode2 = EnableMode.ENABLEMOEE_WITH_STATUS;
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(enableMode, null, null, enableMode2, null, null, enableMode2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setEnableLivePhoto(bool);
        feature.setAddLivePhotoTab(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(693));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(694));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(544));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(545));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(546));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(547));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.TRUE);
        mediaSource.setPhoto(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(550));
        selectControl.setMaxVideoCount(1);
        selectControl.setMaxCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(551));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(552));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        mediaType.setPhoto(Boolean.FALSE);
        mediaType.setVideo(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        new ALambdaS922S0100000_38(album, 879).invoke(DefaultFeatureConfigCreator.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(576));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, enableMode, null, enableMode, null, enableMode, enableMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Map<String, String> mapLIZ;
        FeatureCameraMobDSL mob = (FeatureCameraMobDSL) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        C0LBU c0lbuMobService = C2252381Cz3.LIZIZ.mobService();
        if (c0lbuMobService != null) {
            mapLIZ = c0lbuMobService.LIZ();
        } else {
            mapLIZ = null;
        }
        mob.setItems(mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicTabsDSL tabs = (FeatureCameraMusicTabsDSL) obj;
        Intrinsics.checkNotNullParameter(tabs, "$this$tabs");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        tabs.setEnableCollection(enableMode);
        tabs.setEnableRecentUse(enableMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        music.setEnableSearch(Boolean.TRUE);
        music.tabs(get$arr$(590));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraBeautyDSL beauty = (FeatureCameraBeautyDSL) obj;
        Intrinsics.checkNotNullParameter(beauty, "$this$beauty");
        beauty.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        beauty.setPanel("social-camera-beauty");
        beauty.setForceComposerNewSource(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureLivePhotoDSL livePhoto = (FeatureLivePhotoDSL) obj;
        Intrinsics.checkNotNullParameter(livePhoto, "$this$livePhoto");
        livePhoto.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        livePhoto.setRememberLast(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        Boolean bool = Boolean.FALSE;
        mediaType.setPhoto(bool);
        mediaType.setVideo(Boolean.TRUE);
        mediaType.setAlbum(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(50));
        featureConfig.camera(get$arr$(59));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicTabsDSL tabs = (FeatureEditorMusicTabsDSL) obj;
        Intrinsics.checkNotNullParameter(tabs, "$this$tabs");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        tabs.setEnableCollection(enableMode);
        tabs.setEnableRecentUse(enableMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(61));
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        music.setEnableSearch(Boolean.TRUE);
        music.tabs(get$arr$(610));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        textSticker.setEnableTextRead(bool);
        textSticker.setEnableHashTag(bool);
        textSticker.setEnableMentionTag(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        infoSticker.setEnableDynamicSticker(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(62));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorAutoAnchorDSL editorAutoAnchor = (FeatureEditorAutoAnchorDSL) obj;
        Intrinsics.checkNotNullParameter(editorAutoAnchor, "$this$editorAutoAnchor");
        editorAutoAnchor.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        editorAutoAnchor.setEnableToPublish(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(63));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePreviewDSL preview = (PagePreviewDSL) obj;
        Intrinsics.checkNotNullParameter(preview, "$this$preview");
        preview.setComponentLoadMode(ComponentLoadMode.INCREASE);
        preview.feature(get$arr$(648));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishActionBarDSL actionBar = (FeaturePublishActionBarDSL) obj;
        Intrinsics.checkNotNullParameter(actionBar, "$this$actionBar");
        actionBar.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        actionBar.setCustomEditingStyle("social_publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishCoverDSL cover = (FeaturePublishCoverDSL) obj;
        Intrinsics.checkNotNullParameter(cover, "$this$cover");
        cover.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        cover.setEditCover(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeaturePublishEditDSL edit = (FeaturePublishEditDSL) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        edit.setEnableEditTitle(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        edit.setContentHint("说点什么...");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(65));
        basic.setPosition(BasicCameraPosition.BasicCameraPositionFront);
        basic.setClickPhotoLongVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePublishDSL publish = (PagePublishDSL) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.setComponentLoadMode(ComponentLoadMode.INCREASE);
        publish.feature(get$arr$(661));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.mob(get$arr$(664));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.feature(get$arr$(665));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicTabsDSL tabs = (FeatureEditorMusicTabsDSL) obj;
        Intrinsics.checkNotNullParameter(tabs, "$this$tabs");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        tabs.setEnableCollection(enableMode);
        tabs.setEnableRecentUse(enableMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        infoSticker.setEnableDynamicSticker(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        quickSave.setDisableNewShare(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(68));
        basic.setPosition(BasicCameraPosition.BasicCameraPositionFront);
        basic.setClickPhotoLongVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCustomStorageDSL customStorage = (FeatureCameraCustomStorageDSL) obj;
        Intrinsics.checkNotNullParameter(customStorage, "$this$customStorage");
        customStorage.setRepoName("social_camera_repo");
        customStorage.setItems(CollectionsKt__CollectionsJVMKt.listOf(CameraSettingsKey.TextStickerColor));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePublishFeatureDSL feature = (PagePublishFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.settings(AFLambdaS375S0000000_18.get$arr$(166));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePublishDSL publish = (PagePublishDSL) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.feature(get$arr$(692));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(773));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(774));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        Set<String> set = C536460Ku9.LIZ;
        album.basic(get$arr$(704));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        Set<String> set = C536460Ku9.LIZ;
        album.basic(get$arr$(704));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(703));
        basic.setEnableActivityResultCallback(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZLLL = true;
        build.LIZ = true;
        build.LIZIZ = true;
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = true;
        build.LIZ = true;
        build.LIZLLL = true;
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19342910fA build = (C19342910fA) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = true;
        build.LIZ = true;
        build.LIZLLL = true;
        build.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        UserAvatarComponentComposer userAvatarComponent = (UserAvatarComponentComposer) obj;
        Intrinsics.checkNotNullParameter(userAvatarComponent, "$this$userAvatarComponent");
        AFLambdaS336S0000000_38 init = AFLambdaS336S0000000_38.get$arr$(712);
        userAvatarComponent.getClass();
        Intrinsics.checkNotNullParameter(init, "init");
        userAvatarComponent.LIZIZ = init;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.beauty(get$arr$(70));
        feature.setDisableCameraGl(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setPosition(BasicCameraPosition.BasicCameraPositionFront);
        basic.mediaType(get$arr$(716));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.sticker(get$arr$(719));
        feature.toolbar(get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(get$arr$(721));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        music.setDisableStartPreplay(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        brush.setDefaultColor(Integer.valueOf(ImBrushDefaultColorConfig.INSTANCE.getConfigDefaultColor()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.FALSE);
        toolbar.setLazyLoad(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setEnableLivePhoto(bool);
        feature.setAddLivePhotoTab(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable((EnableMode) IMShootConfig.LIZLLL.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageBasicEditorDSL basic = (PageBasicEditorDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setEnableAnim(true);
        basic.setEnterAnim(0);
        basic.setExitAnim(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(AFLambdaS365S0000000_12.get$arr$(833));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(757));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        unifyTrimCrop.setAddOnlyPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(75));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        textSticker.setEnableTextRead(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorThumbsDSL thumbs = (FeatureEditorThumbsDSL) obj;
        Intrinsics.checkNotNullParameter(thumbs, "$this$thumbs");
        thumbs.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        thumbs.setFold(false);
        thumbs.setDisableAddBtn(false);
        thumbs.setEnableDragFold(false);
        thumbs.setAddOnlyPhoto(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(76));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(769));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setComponentLoadMode(ComponentLoadMode.INCREASE);
        album.basic(get$arr$(770));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setPosition(BasicCameraPosition.BasicCameraPositionFront);
        basic.mediaType(get$arr$(772));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraRatioDSL ratio = (FeatureCameraRatioDSL) obj;
        Intrinsics.checkNotNullParameter(ratio, "$this$ratio");
        ratio.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        ratio.setForceToolbarInVisible(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.FALSE;
        feature.setEnableLivePhoto(bool);
        feature.setAddLivePhotoTab(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        textSticker.setEnableTextRead(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorInfoStickerDSL infoSticker = (FeatureEditorInfoStickerDSL) obj;
        Intrinsics.checkNotNullParameter(infoSticker, "$this$infoSticker");
        infoSticker.setEnable((EnableMode) IMShootConfig.LIZLLL.getValue());
        infoSticker.setEnableDynamicSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorBrushDSL brush = (FeatureEditorBrushDSL) obj;
        Intrinsics.checkNotNullParameter(brush, "$this$brush");
        brush.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        brush.setDefaultColor(Integer.valueOf(ImBrushDefaultColorConfig.INSTANCE.getConfigDefaultColor()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorUnifyTrimCropDSL unifyTrimCrop = (FeatureEditorUnifyTrimCropDSL) obj;
        Intrinsics.checkNotNullParameter(unifyTrimCrop, "$this$unifyTrimCrop");
        unifyTrimCrop.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        unifyTrimCrop.setAddOnlyPhoto(Boolean.TRUE);
        unifyTrimCrop.setCanAddResources(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(77));
        album.feature(get$arr$(78));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(792));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(793));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(794));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(795));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(79));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraTabModeDSL subMode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(subMode, "$this$subMode");
        subMode.setModeId(CameraShootMode.SHOOT_MODE_PHOTO.getLabel());
        subMode.setName("照片");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraTabModeDSL subMode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(subMode, "$this$subMode");
        subMode.setModeId(CameraShootMode.SHOOT_MODE_QUICK.getLabel());
        subMode.setName("视频");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.titleBar(get$arr$(804));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(807));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(808));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(809));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab(UGCMonitor.TYPE_VIDEO);
        feature.setSupportDirectPublishFromAlbum(true);
        feature.setShowStyleWithJX(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.feature(get$arr$(811));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(812));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(815));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(816));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(817));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(819));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(820));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(821));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(822));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(824));
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(825));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(826));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(827));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.FALSE;
        textSticker.setEnableTextRead(bool);
        textSticker.setEnableHashTag(bool);
        textSticker.setEnableMentionTag(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(82));
        basic.setEnableActivityResultCallback(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerCommonDSL common = (FeatureEditorStickerCommonDSL) obj;
        Intrinsics.checkNotNullParameter(common, "$this$common");
        Boolean bool = Boolean.FALSE;
        common.setEnabelDragFeedComponent(bool);
        common.setEnableSetDuration(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setEnableLivePhoto(Boolean.valueOf(AlbumSupportLivePhoto.LIZ()));
        feature.setAddLivePhotoTab(Boolean.valueOf(AlbumSupportLivePhoto.LIZ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setEnableLivePhoto(Boolean.valueOf(AlbumSupportLivePhoto.LIZ()));
        feature.setAddLivePhotoTab(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.FALSE);
        mediaSource.setVideo(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(1);
        selectControl.setMaxCount(1);
        selectControl.mediaSource(get$arr$(836));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(837));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setInitTab(UGCMonitor.TYPE_VIDEO);
        feature.setEnableAlbumBottomDocker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(83));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(838));
        album.feature(get$arr$(839));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(get$arr$(840));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setPhoto(Boolean.TRUE);
        mediaSource.setVideo(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.feature(get$arr$(86));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(88));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlMediaSourceDSL mediaSource = (BasicAlbumSelectControlMediaSourceDSL) obj;
        Intrinsics.checkNotNullParameter(mediaSource, "$this$mediaSource");
        mediaSource.setVideo(Boolean.FALSE);
        mediaSource.setPhoto(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(94));
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumDSL basic = (BasicAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.selectControl(get$arr$(95));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(get$arr$(96));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.camera(get$arr$(93));
        featureConfig.album(get$arr$(97));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicCameraMediaTypeDSL mediaType = (BasicCameraMediaTypeDSL) obj;
        Intrinsics.checkNotNullParameter(mediaType, "$this$mediaType");
        Boolean bool = Boolean.TRUE;
        mediaType.setPhoto(bool);
        mediaType.setVideo(bool);
        mediaType.setAlbum(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(get$arr$(100));
        camera.feature(get$arr$(106));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        MateReportResponse mateReportResponse = (MateReportResponse) obj;
        CompositeDisposable compositeDisposable = C039I.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update obd from report response: isShowCfCommentObd=");
        sb.append(mateReportResponse.LJJLJ());
        StringBuilderCache.release(sb);
        Boolean boolLJJLJ = mateReportResponse.LJJLJ();
        if (boolLJJLJ != null) {
            C039I.LIZ().storeBoolean("key_obd_show_comment", boolLJJLJ.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.customSticker(get$arr$(140));
        sticker.infoSticker(get$arr$(141));
        sticker.textSticker(get$arr$(142));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String repo = (String) obj;
        Intrinsics.checkNotNullParameter(repo, "repo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provide keva ");
        sb.append(repo);
        RelationLog.i("beat_init", StringBuilderCache.release(sb));
        return new KevaStorageImpl(repo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Unit unit;
        InterfaceC1641950sik interfaceC1641950sik = (InterfaceC1641950sik) obj;
        if (interfaceC1641950sik == null) {
            unit = null;
        } else {
            try {
                interfaceC1641950sik.dispose();
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.mis.KTExtendKt$asWeakDisposable$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19252810Dr it = (C19252810Dr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLJIIIZ = it.LJIIIZ();
        if (numLJIIIZ != null && numLJIIIZ.intValue() == 0) {
            if (it.LIZ() == null) {
                return Observable.error(new FavoritesFolderException(-1, "cropped cover url is null", null));
            }
            FavoritesFolderInfo.UrlStruct urlStructLIZ = it.LIZ();
            Intrinsics.checkNotNull(urlStructLIZ);
            return Observable.just(urlStructLIZ);
        }
        return Observable.error(C19252710Dq.LIZIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FStepAfterFansLikeVideoFavored#getRecommendFolderList() err=");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        StepAfterFansLikeVideoFavored.LJFF.LIZIZ.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        StepAfterVideoFavoredLikeOnline.LJFF.getClass();
        StepAfterVideoFavoredLikeOnline.LJII.LJ();
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        C10H8.LJIIIZ((String) StepAfterVideoFavoredLikeOnline.LJI.getValue(), C19252910Ds.LIZ().LJIJJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get folder error: ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log("FStepChooseFavorites", StringBuilderCache.release(sb));
        StepChooseFavorites.LJFF.getClass();
        StepChooseFavorites.LJIIIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) ((C970150bFC) obj).LIZ;
        if (favoritesFolderInfo != null && favoritesFolderInfo.isExisted()) {
            StepQuickChooseCollectByLongPress.LJFF.getClass();
            DmtToast.makeNeutralToast(C10GH.LIZ(), "不支持重复加入收藏夹").show();
        } else {
            FavoritesApiWrapper.LIZIZ(0, 4).subscribe();
            StepQuickChooseCollectByLongPress.LJFF.LIZ.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(new C19440410ut(CommonUtilsKt.LIZLLL(cursor.getString(0)), CommonUtilsKt.LIZLLL(cursor.getString(1)), CommonUtilsKt.LIZLLL(cursor.getString(2))));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String string;
        CrashlyticsWrapper.log("QuickPopupWindow", "#invoke, request folders error");
        StepQuickChooseCollectByLongPress.LJFF.getClass();
        Activity activityLIZ = C10GH.LIZ();
        Activity activityLIZ2 = C10GH.LIZ();
        if (activityLIZ2 != null) {
            string = activityLIZ2.getString(R.string.__res_0x7f116154);
        } else {
            string = null;
        }
        DmtToast.makeNeutralToast(activityLIZ, string).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        NewUserCount newUserCount = (NewUserCount) obj;
        if (newUserCount.getCount() >= 0) {
            C119Z c119z = C119Z.LIZ;
            if (C119Z.LJII() <= 0) {
                EventBusWrapper.post(new C19386510mC(newUserCount.getCount()));
                C19386610mD.LIZ.LIZIZ(newUserCount.getCount(), newUserCount.getUsersJsonString());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String str;
        FollowerItemList followerItemList = (FollowerItemList) obj;
        Intrinsics.checkNotNullParameter(followerItemList, "followerItemList");
        if (!C112O.LIZJ.getDisableFindMeCheck()) {
            C114F c114f = C114F.LIZIZ;
            List<User> items = followerItemList.getItems();
            BaseResponse.ServerTimeExtra serverTimeExtra = followerItemList.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c114f.LIZIZ(items, new C1758310vkQ(2, str));
        }
        return followerItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String str;
        FollowingItemList followingItemList = (FollowingItemList) obj;
        Intrinsics.checkNotNullParameter(followingItemList, "followingItemList");
        if (!C112O.LIZJ.getDisableFindMeCheck()) {
            C114F c114f = C114F.LIZIZ;
            List<User> items = followingItemList.getItems();
            BaseResponse.ServerTimeExtra serverTimeExtra = followingItemList.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c114f.LIZIZ(items, new C1758310vkQ(2, str));
        }
        return followingItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        User user = (User) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        ArrayList arrayList = new ArrayList();
        if (!C3192015n.LIZ) {
            arrayList.add(C19456210xR.class);
        }
        if (RelationService.INSTANCE.remarkNameService().LIZ(user)) {
            arrayList.add(C19456110xQ.class);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C414070G5i c414070G5iLJJLIIIJLJLI;
        C09I5 c09i5 = (C09I5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoInfo: ");
        Intrinsics.checkNotNull(c09i5);
        VideoResponse videoResponse = (VideoResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
        if (videoResponse != null) {
            c414070G5iLJJLIIIJLJLI = videoResponse.LJJLIIIJLJLI();
        } else {
            c414070G5iLJJLIIIJLJLI = null;
        }
        sb.append(c414070G5iLJJLIIIJLJLI);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        SRException it = (SRException) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadByCache, fail ");
        sb.append(it.getMessage());
        RelationLog.i("friend_list_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object first = it.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        Object second = it.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        Object third = it.getThird();
        Intrinsics.checkNotNullExpressionValue(third, "<get-third>(...)");
        return new C113H((List) first, (List) second, (List) third, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        SRException it = (SRException) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadByCache, fail ");
        sb.append(it.getMessage());
        RelationLog.i("mutual_list_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        if (C192272103v.LJII <= 0) {
            C192272103v.LJII = System.currentTimeMillis();
        }
        C192272103v.LJIIJJI--;
        C192272103v.LJIIIIZZ = System.currentTimeMillis();
        C192272103v.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(255));
        Boolean bool = Boolean.TRUE;
        basic.setClickPhotoLongVideo(bool);
        basic.setClickPhotoLongVideoShowMicButton(bool);
        basic.setPosition(BasicCameraPosition.BasicCameraBack);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        music.setEnable(enableMode);
        music.setEnableSearch(Boolean.TRUE);
        FeatureCameraMusicTabs featureCameraMusicTabs = new FeatureCameraMusicTabs(null, null, null);
        featureCameraMusicTabs.setEnableRecommend(enableMode);
        featureCameraMusicTabs.setEnableCollection(enableMode);
        featureCameraMusicTabs.setEnableRecentUse(enableMode);
        music.setTabs(featureCameraMusicTabs);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(25));
        selectControl.setMinCount(0);
        selectControl.setMaxCount(10);
        selectControl.setMaxPhotoCount(10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19278910Ns c19278910Ns = (C19278910Ns) obj;
        Intrinsics.checkNotNullParameter(c19278910Ns, "<this>");
        C101Q c101q = new C101Q(CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(44)), Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(44)))));
        c19278910Ns.getClass();
        c19278910Ns.LIZIZ = c101q;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String str;
        RecentFriendModel it = (RecentFriendModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C112O.LIZJ.getDisableUserListCheck()) {
            C114F c114f = C114F.LIZIZ;
            List<User> users = it.getUsers();
            BaseResponse.ServerTimeExtra serverTimeExtra = it.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c114f.LIZ(users, new C1758310vkQ(3, str));
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.sticker(get$arr$(282));
        feature.filter(get$arr$(283));
        feature.settings(get$arr$(284));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        float f = 12;
        return new C10A0(((Number) obj).intValue(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), AFLambdaS336S0000000_38.get$arr$(465));
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        float f = 12;
        return new C10A0(((Number) obj).intValue(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), AFLambdaS336S0000000_38.get$arr$(466));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadBackGuideConfigData, request error: ");
        sb.append((Throwable) obj);
        ALog.e("PlayletTabGuideUtil", StringBuilderCache.release(sb));
        Disposable disposable = PlayletTabGuideUtil.backDialogDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletTabGuideUtil.backDialogDisposable = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadCollectGuideConfigData, request error: ");
        sb.append((Throwable) obj);
        ALog.e("PlayletTabGuideUtil", StringBuilderCache.release(sb));
        Disposable disposable = PlayletTabGuideUtil.collectDialogDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletTabGuideUtil.collectDialogDisposable = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.advanceSettings(get$arr$(325));
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(136));
        feature.beauty(get$arr$(326));
        feature.filter(get$arr$(327));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.infoSticker(get$arr$(373));
        sticker.customSticker(get$arr$(374));
        sticker.textSticker(get$arr$(375));
        sticker.hashTagSticker(get$arr$(376));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.advanceEditor(get$arr$(0));
        feature.unifyTrimCrop(get$arr$(1));
        feature.sticker(get$arr$(3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String str;
        PartSeeListBean it = (PartSeeListBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C112O.LIZJ.getDisableUserListCheck()) {
            C114F c114f = C114F.LIZIZ;
            List<User> userList = it.getUserList();
            BaseResponse.ServerTimeExtra serverTimeExtra = it.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c114f.LIZ(userList, new C1758310vkQ(2, str));
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String str;
        PartSeeListBean it = (PartSeeListBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C112O.LIZJ.getDisableUserListCheck()) {
            C114F c114f = C114F.LIZIZ;
            List<User> userList = it.getUserList();
            BaseResponse.ServerTimeExtra serverTimeExtra = it.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c114f.LIZ(userList, new C1758310vkQ(2, str));
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(437));
        basic.setMaxDuration(Float.valueOf(15.0f));
        basic.setPosition(BasicCameraPosition.BasicCameraPositionFront);
        Boolean bool = Boolean.TRUE;
        basic.setClickPhotoLongVideo(bool);
        basic.setShowClickPhotoLongVideoHint(bool);
        basic.setClickPhotoLongVideoShowMicButton(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.effect(get$arr$(439));
        feature.beauty(get$arr$(440));
        feature.album(get$arr$(441));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("effect_record_enter_from_album"));
        camera.basic(get$arr$(438));
        camera.feature(get$arr$(442));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap map = new HashMap();
        map.put("item_source", "card");
        it.putSerializable("feed_param_log_extra", map);
        HashMap map2 = new HashMap();
        map2.put("relation_post_aweme_scene", "rec_user_list");
        it.putSerializable("feed_param_extra", map2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String str;
        RecommendList it = (RecommendList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C112O.LIZJ.getDisableUserListCheck()) {
            C114F c114f = C114F.LIZIZ;
            List<User> userList = it.getUserList();
            BaseResponse.ServerTimeExtra serverTimeExtra = it.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            c114f.LIZ(userList, new C1758310vkQ(1, str));
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(get$arr$(34));
        camera.feature(get$arr$(44));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        RecommendList it = (RecommendList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        List<User> userList = it.getUserList();
        Intrinsics.checkNotNullExpressionValue(userList, "getUserList(...)");
        for (User user : userList) {
            C1918590zuw c1918590zuw = RecUserUser.Companion;
            Intrinsics.checkNotNull(user);
            c1918590zuw.getClass();
            arrayList.add(C1918590zuw.LIZ(user));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(475));
        selectControl.setMinCount(0);
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.album(get$arr$(481));
        feature.flash(get$arr$(482));
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(152));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(get$arr$(480));
        camera.feature(get$arr$(483));
        camera.setCustomDockBarTag(CollectionsKt__CollectionsKt.mutableListOf("ImageSearchRecordComponent"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(490));
        selectControl.setMinCount(0);
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        Boolean bool = Boolean.FALSE;
        toolbar.setAutoFold(bool);
        toolbar.setConfigUI(CollectionsKt__CollectionsKt.mutableListOf(new FeatureEditorToolbarUIConfig("effect", bool, null)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        music.setDisableMusicBeatEntrance(bool);
        if (SettingsManager.getInstance().getBooleanValue("search_ai_publish_music_search", true)) {
            music.setEnableSearch(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.textSticker(get$arr$(506));
        sticker.infoSticker(get$arr$(507));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setMaxDuration(Float.valueOf(48.0f));
        basic.mediaType(get$arr$(554));
        basic.setPosition(BasicCameraPosition.BasicCameraBack);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraMusicDSL music = (FeatureCameraMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        music.setEnable(enableMode);
        music.setEnableSearch(Boolean.TRUE);
        FeatureCameraMusicTabs featureCameraMusicTabs = new FeatureCameraMusicTabs(null, null, null);
        featureCameraMusicTabs.setEnableRecommend(enableMode);
        featureCameraMusicTabs.setEnableCollection(enableMode);
        featureCameraMusicTabs.setEnableRecentUse(enableMode);
        music.setTabs(featureCameraMusicTabs);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(get$arr$(555));
        camera.feature(get$arr$(565));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.settings(get$arr$(567));
        feature.share(get$arr$(568));
        feature.sticker(get$arr$(574));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraBasicDSL basic = (PageCameraBasicDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.mediaType(get$arr$(578));
        Boolean bool = Boolean.TRUE;
        basic.setClickPhotoLongVideo(bool);
        basic.setClickPhotoLongVideoShowMicButton(bool);
        if (!C2252381Cz3.LIZIZ.LIZJ().enable()) {
            basic.setClickPhotoLongVideoHintShowDuration(2000L);
            basic.setShowClickPhotoLongVideoHint(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCustomStorageDSL customStorage = (FeatureCameraCustomStorageDSL) obj;
        Intrinsics.checkNotNullParameter(customStorage, "$this$customStorage");
        customStorage.setRepoName("social_camera_repo");
        customStorage.setItems(CollectionsKt__CollectionsKt.listOf((Object[]) new CameraSettingsKey[]{CameraSettingsKey.RecordCameraPosition, CameraSettingsKey.LivePhotoDefaultOpen, CameraSettingsKey.RecordRatio, CameraSettingsKey.RecordMaxDuration}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraTabModeDSL subMode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(subMode, "$this$subMode");
        subMode.setModeId(CameraShootMode.SHOOT_MODE_PHOTO.getLabel());
        subMode.setName(((C1921050zyu) SocialCameraRecordTabNameSettings.LIZIZ.getValue()).LIZJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String strLJ;
        IABTestService iABTestServiceAbTestService;
        FeatureCameraTabModeDSL subMode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(subMode, "$this$subMode");
        subMode.setModeId(CameraShootMode.SHOOT_MODE_QUICK.getLabel());
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iABTestServiceAbTestService = orNull.abTestService()) == null || (strLJ = iABTestServiceAbTestService.getQuickShootTabName()) == null) {
            strLJ = ((C1921050zyu) SocialCameraRecordTabNameSettings.LIZIZ.getValue()).LJ();
        }
        subMode.setName(strLJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String strLIZLLL;
        IABTestService iABTestServiceAbTestService;
        FeatureCameraTabModeDSL subMode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(subMode, "$this$subMode");
        subMode.setModeId(CameraShootMode.SHOOT_MODE_STORY_TEXT.getLabel());
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iABTestServiceAbTestService = orNull.abTestService()) == null || (strLIZLLL = iABTestServiceAbTestService.getTextTabName()) == null) {
            strLIZLLL = ((C1921050zyu) SocialCameraRecordTabNameSettings.LIZIZ.getValue()).LIZLLL();
        }
        subMode.setName(strLIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraTabModeDSL subMode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(subMode, "$this$subMode");
        subMode.setModeId(CameraShootMode.SHOOT_MODE_LIVE.getLabel());
        subMode.setName(((C1921050zyu) SocialCameraRecordTabNameSettings.LIZIZ.getValue()).LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("note_record_enter_from_album"));
        camera.basic(get$arr$(52));
        camera.feature(get$arr$(58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        float fLIZ;
        FeatureCameraRatioDSL ratio = (FeatureCameraRatioDSL) obj;
        Intrinsics.checkNotNullParameter(ratio, "$this$ratio");
        ratio.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        ratio.setSupport1to1(bool);
        ratio.setNoZoom(bool);
        ratio.setRememberLast(bool);
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJ()) {
            fLIZ = 0.0f;
        } else {
            fLIZ = C901003Xh.LIZ(12.0f);
        }
        ratio.setRatioPreviewRadius(Float.valueOf(fLIZ));
        ratio.setUserTargetRatio(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraZoomDSL zoom = (FeatureCameraZoomDSL) obj;
        Intrinsics.checkNotNullParameter(zoom, "$this$zoom");
        zoom.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Lazy lazy = SocialCameraRecordZoomSettings.LIZ;
        zoom.setDefaultZoom(Float.valueOf(((Number) SocialCameraRecordZoomSettings.LIZ.getValue()).floatValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Integer numLIZ;
        List<String> listLIZJ;
        List<String> listLIZIZ;
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        C0REC c0recLIZ = C768310TyE.LIZ();
        if (c0recLIZ != null) {
            numLIZ = c0recLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        toolbar.setExposedCount(numLIZ);
        C0REC c0recLIZ2 = C768310TyE.LIZ();
        if (c0recLIZ2 == null || (listLIZJ = c0recLIZ2.LIZJ()) == null) {
            listLIZJ = C768310TyE.LIZ;
        }
        toolbar.setPositionAndEnableList(listLIZJ);
        C0REC c0recLIZ3 = C768310TyE.LIZ();
        if (c0recLIZ3 == null || (listLIZIZ = c0recLIZ3.LIZIZ()) == null) {
            listLIZIZ = C768310TyE.LIZIZ;
        }
        toolbar.setPermanentSectionConfig(listLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.setForceUseIncreaseMode(Boolean.TRUE);
        editor.feature(get$arr$(645));
        if (((Boolean) SocialCameraSkipPrepareEditorResourceExp.LIZ.getValue()).booleanValue()) {
            editor.performance(get$arr$(646));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Map<String, String> mapEmptyMap;
        FeatureCameraMobDSL mob = (FeatureCameraMobDSL) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0LBU c0lbuMobService = C2252381Cz3.LIZIZ.mobService();
        if (c0lbuMobService == null || (mapEmptyMap = c0lbuMobService.LIZ()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        linkedHashMap.put("text_complete_enter_from", "origin_text");
        mob.setItems(linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.setPageCamera(featureConfig.camera(get$arr$(666)));
        featureConfig.setPageEditor(featureConfig.editor(AFLambdaS365S0000000_12.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT)));
        featureConfig.setPagePublish(featureConfig.publish(get$arr$(693)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        int i;
        PageBasicEditorDSL basic = (PageBasicEditorDSL) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setEnableAnim(true);
        basic.setEnterAnim(0);
        if (C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
            i = R.anim.slide_out_right;
        } else {
            i = R.anim.__res_0x7f0103eb;
        }
        basic.setExitAnim(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorMusicDSL music = (FeatureEditorMusicDSL) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        music.setEnableSearch(bool);
        music.tabs(get$arr$(669));
        music.setAutoLoadMusicOnStickerAdd(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerCommonDSL common = (FeatureEditorStickerCommonDSL) obj;
        Intrinsics.checkNotNullParameter(common, "$this$common");
        Lazy lazy = SocialTextImmediatelyInitStickerComponentSetting.LIZ;
        if (((Boolean) SocialTextImmediatelyInitStickerComponentSetting.LIZ.getValue()).booleanValue() && C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
            common.setInitAttachTiming(Integer.valueOf(StickerComponentInitAttachTiming.IMMEDIATE.getValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        EnableMode enableMode;
        FeatureUploadImageDSL uploadImage = (FeatureUploadImageDSL) obj;
        Intrinsics.checkNotNullParameter(uploadImage, "$this$uploadImage");
        if (((Boolean) SocialCameraTextSupportUploadImageExp.LIZ.getValue()).booleanValue() && ((Boolean) SocialCameraNotesModeExp.LIZ.getValue()).booleanValue()) {
            enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        } else {
            enableMode = EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        uploadImage.setEnable(enableMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(702));
        selectControl.setMinCount(0);
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxVideoCount(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        LikeUserList resp = (LikeUserList) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<User> userList = resp.getUserList();
        if (userList == null) {
            userList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean hasMore = resp.getHasMore();
        return TuplesKt.to(userList, new C16NA(resp.getMaxTime(), resp.getMinTime(), hasMore, resp.getTotal(), resp.LJJLIIIJLLLLLLLZ(), 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        LikeUserList resp = (LikeUserList) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<User> userList = resp.getUserList();
        if (userList == null) {
            userList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean hasMore = resp.getHasMore();
        return TuplesKt.to(userList, new C16NA(resp.getMaxTime(), resp.getMinTime(), hasMore, resp.getTotal(), resp.LJJLIIIJLLLLLLLZ(), 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("aicreation_record_hint_component"));
        camera.basic(get$arr$(69));
        camera.feature(get$arr$(71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        FeatureCameraSettingsTabs featureCameraSettingsTabs = new FeatureCameraSettingsTabs(null, null, null, null, null, null, null);
        featureCameraSettingsTabs.setMultiRatio(enableMode);
        featureCameraSettingsTabs.setMaxDuration(enableMode);
        featureCameraSettingsTabs.setVolumeRecord(enableMode);
        featureCameraSettingsTabs.setMultiCamZoom(enableMode);
        featureCameraSettingsTabs.setGrid(enableMode);
        advanceSettings.setTabs(featureCameraSettingsTabs);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCustomStorageDSL customStorage = (FeatureCameraCustomStorageDSL) obj;
        Intrinsics.checkNotNullParameter(customStorage, "$this$customStorage");
        customStorage.setRepoName("im_camera_repo_name");
        customStorage.setItems(CollectionsKt__CollectionsKt.listOf((Object[]) new CameraSettingsKey[]{CameraSettingsKey.RecordMaxDuration, CameraSettingsKey.RecordVolumeKeyRecord, CameraSettingsKey.RecordRatio, CameraSettingsKey.RecordNetSetting, CameraSettingsKey.RecordMultiCameraZoom}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setEnableAllTab(true);
        if (ImAlbumSupportLivePhotoExperiment.INSTANCE.isOpt() && C0KKY.LIZ()) {
            Boolean bool = Boolean.TRUE;
            feature.setAddLivePhotoTab(bool);
            feature.setEnableLivePhoto(bool);
        }
        feature.setResetVolume(Boolean.FALSE);
        feature.setDisableAlbumPunishedPrompt(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Lazy lazy = IMShootConfig.LIZ;
        textSticker.setEnableTextRead(Boolean.valueOf(((Boolean) IMShootConfig.LJ.getValue()).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.textSticker(get$arr$(760));
        sticker.common(get$arr$(761));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        FeatureCameraSettingsTabs featureCameraSettingsTabs = new FeatureCameraSettingsTabs(null, null, null, null, null, null, null);
        featureCameraSettingsTabs.setMultiRatio(enableMode);
        featureCameraSettingsTabs.setMaxDuration(enableMode);
        featureCameraSettingsTabs.setVolumeRecord(enableMode);
        featureCameraSettingsTabs.setMultiCamZoom(enableMode);
        featureCameraSettingsTabs.setGrid(enableMode);
        advanceSettings.setTabs(featureCameraSettingsTabs);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraCustomStorageDSL customStorage = (FeatureCameraCustomStorageDSL) obj;
        Intrinsics.checkNotNullParameter(customStorage, "$this$customStorage");
        customStorage.setRepoName("im_camera_repo_name");
        customStorage.setItems(CollectionsKt__CollectionsKt.listOf((Object[]) new CameraSettingsKey[]{CameraSettingsKey.RecordMaxDuration, CameraSettingsKey.RecordVolumeKeyRecord, CameraSettingsKey.RecordRatio, CameraSettingsKey.RecordNetSetting, CameraSettingsKey.RecordMultiCameraZoom}));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_WITH_STATUS);
        sticker.textSticker(get$arr$(780));
        sticker.infoSticker(get$arr$(781));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinPhotoCount(1);
        selectControl.setMaxPhotoCount(35);
        selectControl.mediaSource(get$arr$(806));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinPhotoCount(1);
        selectControl.setMaxPhotoCount(1);
        selectControl.setMinCount(1);
        selectControl.setMaxCount(1);
        selectControl.mediaSource(get$arr$(814));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(get$arr$(81));
        selectControl.setMinCount(0);
        selectControl.setMaxCount(1);
        selectControl.setMaxPhotoCount(1);
        selectControl.setMaxVideoCount(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.textSticker(get$arr$(829));
        sticker.common(get$arr$(830));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setConfigUI(CollectionsKt__CollectionsKt.mutableListOf(new FeatureEditorToolbarUIConfig("live_photo", Boolean.FALSE, null)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setClearFirstFrameUltraBmp(Boolean.TRUE);
        if (feature.getToolBar() != null) {
            FeatureEditorToolbar toolBar = feature.getToolBar();
            if (toolBar != null) {
                toolBar.setConfigUI(CollectionsKt__CollectionsKt.mutableListOf(new FeatureEditorToolbarUIConfig("live_photo", Boolean.FALSE, null)));
            }
        } else {
            feature.toolbar(get$arr$(85));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.album(get$arr$(90));
        feature.flash(get$arr$(91));
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(get$arr$(89));
        camera.feature(get$arr$(92));
        camera.setCustomDockBarTag(CollectionsKt__CollectionsKt.mutableListOf("ImageSearchRecordComponent"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.countDown(get$arr$(101));
        feature.beauty(get$arr$(102));
        feature.filter(get$arr$(103));
        feature.advanceSettings(get$arr$(104));
        feature.speed(get$arr$(105));
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(51));
        feature.setDisableCameraGl(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        SocialFamiliarSettingData update = (SocialFamiliarSettingData) obj;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy(update.statusCode, update.activitySettings, update.needTips, update.statusMsg, update.sk2Onboard, update.isCompleteMateObd, update.isShowStoryObd, update.isShowPopObd, update.isShowMateObd, update.isShowMatePublishObd, update.isShowPopRecommendObd, update.cfBizAccountDemotionTime, update.isShowCfCommentObd, update.isCfStoryNewStyle, update.isCompleteCfObd, update.isMomentTabMigrated, update.momentMigrationType, update.isMomentStoryAssetsMigrated, Boolean.TRUE, update.momentStoryMerge, update.socialBrandMapping);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.brush(get$arr$(130));
        feature.unifyTrimCrop(get$arr$(131));
        feature.eraseSourceInfo(get$arr$(132));
        feature.imagePreviewWindowSizeStrategy(get$arr$(133));
        feature.titleBar(get$arr$(134));
        feature.toolbar(AFLambdaS382S0000000_24.get$arr$(63));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Keva keva = C102Q.LIZ;
        ContactPermissionDelegate.LIZ.getClass();
        boolean z = false;
        if (ContactPermissionDelegate.LIZLLL() && AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            String str = "";
            if (curUserId == null) {
                curUserId = "";
            }
            if (!TextUtils.isEmpty(curUserId)) {
                Keva keva2 = C102Q.LIZ;
                String curUserId2 = AccountProxyService.userService().getCurUserId();
                if (curUserId2 != null) {
                    str = curUserId2;
                }
                if (keva2.getBoolean(str, false)) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$149(kotlin.jvm.internal.AFLambdaS396S0000000_38 r4, java.lang.Object r5) {
        /*
            X.115m r5 = (X.C194863115m) r5
            if (r5 == 0) goto L43
            java.lang.String r5 = r5.LIZ()
        L8:
            X.10b0 r0 = X.C19317110b0.LIZ
            r0.getClass()
            X.10b1 r0 = X.C19317110b0.LIZ()
            boolean r0 = r0.LIZLLL()
            r4 = 1
            if (r0 == 0) goto L3c
            if (r5 == 0) goto L41
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L41
            kotlin.text.Regex r3 = new kotlin.text.Regex
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "contact_name_filter_regex"
            java.lang.String r0 = "外卖|快递|申通|中通|圆通|韵达|京东|顺丰|水电|hr|HR|猎头|中介|销售"
            java.lang.String r1 = r2.getStringValue(r1, r0)
            java.lang.String r0 = "getStringValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.<init>(r1)
            boolean r0 = r3.containsMatchIn(r5)
            if (r0 != 0) goto L41
        L3c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L41:
            r4 = 0
            goto L3c
        L43:
            r5 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS396S0000000_38.invoke$149(kotlin.jvm.internal.AFLambdaS396S0000000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        ArrayList arrayList;
        SyncContactFriendNamesApi.SetFriendRemarksResponse resp = (SyncContactFriendNamesApi.SetFriendRemarksResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<String> listLJJLIIIJLLLLLLLZ = resp.LJJLIIIJLLLLLLLZ();
        ArrayList arrayList2 = null;
        if (listLJJLIIIJLLLLLLLZ != null) {
            arrayList = new ArrayList();
            for (Object obj2 : listLJJLIIIJLLLLLLLZ) {
                if (StringExtKt.isNotNullOrEmpty((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        resp.LJJLJ(arrayList);
        List<String> listLJJLIIIJLJLI = resp.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            arrayList2 = new ArrayList();
            for (Object obj3 : listLJJLIIIJLJLI) {
                if (StringExtKt.isNotNullOrEmpty((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
        }
        resp.LJJLIIJ(arrayList2);
        return resp;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$175(kotlin.jvm.internal.AFLambdaS396S0000000_38 r0, java.lang.Object r1) {
        /*
            X.10Dr r1 = (X.C19252810Dr) r1
            java.util.List r0 = r1.LJFF()
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L19
        Le:
            com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJFF
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJIIIIZZ()
            if (r0 == 0) goto L27
        L19:
            int r0 = r1.LJI()
            if (r0 != 0) goto L34
            X.10GE r0 = X.C19252910Ds.LIZ()
            boolean r0 = r0.LJIILLIIL
            if (r0 == 0) goto L34
        L27:
            com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJFF
            r0.getClass()
            X.10GH r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJI
            r0.LJ()
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L34:
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp.LJ
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJFF
            r0.getClass()
            java.lang.Runnable r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJIIJ
            if (r0 == 0) goto L31
            r0.run()
            goto L31
        L45:
            com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJFF
            r0.getClass()
            com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites.LJIIIZ()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS396S0000000_38.invoke$175(kotlin.jvm.internal.AFLambdaS396S0000000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$178(kotlin.jvm.internal.AFLambdaS396S0000000_38 r1, java.lang.Object r2) {
        /*
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException r2 = (com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException) r2
            java.lang.String r0 = r2.getErrorMsg()
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress.LJFF
            r0.getClass()
            android.app.Activity r1 = X.C10GH.LIZ()
            java.lang.String r0 = r2.getErrorMsg()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress r0 = com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress.LJFF
            r0.getClass()
            android.app.Activity r2 = X.C10GH.LIZ()
            android.app.Activity r1 = X.C10GH.LIZ()
            if (r1 == 0) goto L47
            r0 = 2131845460(0x7f116154, float:1.9324342E38)
            java.lang.String r0 = r1.getString(r0)
        L3f:
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
            r0.show()
            goto L26
        L47:
            r0 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS396S0000000_38.invoke$178(kotlin.jvm.internal.AFLambdaS396S0000000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$205(kotlin.jvm.internal.AFLambdaS396S0000000_38 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.profile.model.User r3 = (com.ss.android.ugc.aweme.profile.model.User) r3
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService> r0 = com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService r0 = (com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService) r0
            r3.getRegisterFrom()
            r0.LJII()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r0 = X.C19456010xP.LIZIZ(r3)
            if (r0 == 0) goto L29
            java.lang.Class<X.10xL> r0 = X.C19455610xL.class
            r2.add(r0)
        L29:
            boolean r0 = X.C19456010xP.LIZ(r3)
            if (r0 == 0) goto L34
            java.lang.Class<com.ss.android.ugc.aweme.following.ui.moreOption.option.SpecialFollowOption> r0 = com.ss.android.ugc.aweme.following.ui.moreOption.option.SpecialFollowOption.class
            r2.add(r0)
        L34:
            boolean r1 = X.C3192015n.LIZ
            if (r1 != 0) goto L5a
            boolean r0 = X.C1115400f1T.LIZIZ()
            if (r0 != 0) goto L5a
            java.lang.Class<com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption> r0 = com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption.class
            r2.add(r0)
        L43:
            java.lang.Class<X.10xR> r0 = X.C19456210xR.class
            r2.add(r0)
        L48:
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10Xu r0 = r0.remarkNameService()
            boolean r0 = r0.LIZ(r3)
            if (r0 == 0) goto L59
            java.lang.Class<X.10xQ> r0 = X.C19456110xQ.class
            r2.add(r0)
        L59:
            return r2
        L5a:
            boolean r0 = r3.isTop
            if (r0 == 0) goto L63
            java.lang.Class<com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption> r0 = com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption.class
            r2.add(r0)
        L63:
            r0 = r1 ^ 1
            if (r0 == 0) goto L48
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS396S0000000_38.invoke$205(kotlin.jvm.internal.AFLambdaS396S0000000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$206(kotlin.jvm.internal.AFLambdaS396S0000000_38 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.profile.model.User r3 = (com.ss.android.ugc.aweme.profile.model.User) r3
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r0 = X.C19456010xP.LIZIZ(r3)
            if (r0 == 0) goto L17
            java.lang.Class<X.10xL> r0 = X.C19455610xL.class
            r2.add(r0)
        L17:
            boolean r0 = X.C19456010xP.LIZ(r3)
            if (r0 == 0) goto L22
            java.lang.Class<com.ss.android.ugc.aweme.following.ui.moreOption.option.SpecialFollowOption> r0 = com.ss.android.ugc.aweme.following.ui.moreOption.option.SpecialFollowOption.class
            r2.add(r0)
        L22:
            boolean r1 = X.C3192015n.LIZ
            if (r1 != 0) goto L48
            boolean r0 = X.C1115400f1T.LIZIZ()
            if (r0 != 0) goto L48
            java.lang.Class<com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption> r0 = com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption.class
            r2.add(r0)
        L31:
            java.lang.Class<X.10xR> r0 = X.C19456210xR.class
            r2.add(r0)
        L36:
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10Xu r0 = r0.remarkNameService()
            boolean r0 = r0.LIZ(r3)
            if (r0 == 0) goto L47
            java.lang.Class<X.10xQ> r0 = X.C19456110xQ.class
            r2.add(r0)
        L47:
            return r2
        L48:
            boolean r0 = r3.isTop
            if (r0 == 0) goto L51
            java.lang.Class<com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption> r0 = com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption.class
            r2.add(r0)
        L51:
            r0 = r1 ^ 1
            if (r0 == 0) goto L36
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS396S0000000_38.invoke$206(kotlin.jvm.internal.AFLambdaS396S0000000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        long jLongValue;
        FamiliarUserList familiarUserList = (FamiliarUserList) obj;
        List<User> userList = familiarUserList.getUserList();
        if (userList != null) {
            Iterator<T> it = userList.iterator();
            while (it.hasNext()) {
                ((User) it.next()).newFriendType = 1;
            }
        }
        List<String> listLJJLIIIJLLLLLLLZ = familiarUserList.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends().doOnNext: familiar/list 接口获取到 uids.size=");
        sb.append(listLJJLIIIJLLLLLLLZ.size());
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        FriendListFileCache.LIZ(listLJJLIIIJLLLLLLLZ);
        C19306510Yi c19306510Yi = C19306510Yi.LIZ;
        Long lLJJZ = familiarUserList.LJJZ();
        if (lLJJZ != null) {
            jLongValue = lLJJZ.longValue();
        } else {
            jLongValue = 0;
        }
        C19306510Yi.LJII(jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        List<FriendList> listEmptyList;
        long jLongValue;
        boolean zBooleanValue;
        List<User> userList;
        FamiliarUserList resp = (FamiliarUserList) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<User> userList2 = resp.getUserList();
        if (userList2 != null) {
            listEmptyList = C100S.LIZ(userList2);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean hasMore = resp.getHasMore();
        int cursor = resp.getCursor();
        int iLJJLIIJ = resp.LJJLIIJ();
        int iLJJLJ = resp.LJJLJ();
        Long lLJJZ = resp.LJJZ();
        if (lLJJZ != null || ((userList = resp.getUserList()) != null && (lLJJZ = Long.valueOf(userList.size())) != null)) {
            jLongValue = lLJJZ.longValue();
        } else {
            jLongValue = 0;
        }
        Boolean boolLJJZZI = resp.LJJZZI();
        if (boolLJJZZI != null) {
            zBooleanValue = boolLJJZZI.booleanValue();
        } else {
            zBooleanValue = false;
        }
        List<String> listLJJLIIIJLLLLLLLZ = resp.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLJJLIIIJLJLI = resp.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLJJLL = resp.LJJLL();
        if (listLJJLL == null) {
            listLJJLL = CollectionsKt__CollectionsKt.emptyList();
        }
        return TuplesKt.to(listEmptyList, new C194774112b(hasMore, cursor, iLJJLIIJ, iLJJLJ, jLongValue, zBooleanValue, listLJJLIIIJLLLLLLLZ, listLJJLIIIJLJLI, listLJJLL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        List<FriendList> listEmptyList;
        FamiliarUserList resp = (FamiliarUserList) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<User> userList = resp.getUserList();
        if (userList != null) {
            listEmptyList = C100S.LIZ(userList);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean hasMore = resp.getHasMore();
        int cursor = resp.getCursor();
        int iLJJLIIJ = resp.LJJLIIJ();
        int iLJJLJ = resp.LJJLJ();
        String strLJJLJLI = resp.LJJLJLI();
        long j = 0;
        boolean z = false;
        List list = null;
        List<String> listLJJLL = resp.LJJLL();
        if (listLJJLL == null) {
            listLJJLL = CollectionsKt__CollectionsKt.emptyList();
        }
        return TuplesKt.to(listEmptyList, new C194774112b(hasMore, cursor, iLJJLIIJ, iLJJLJ, strLJJLJLI, j, z, list, list, listLJJLL, 480));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.poiSticker(get$arr$(246));
        sticker.hashTagSticker(get$arr$(247));
        sticker.mentionSticker(get$arr$(248));
        sticker.lyricSticker(get$arr$(249));
        sticker.flashMobSticker(get$arr$(250));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(241));
        feature.share(get$arr$(242));
        feature.tag(get$arr$(243));
        feature.settings(get$arr$(244));
        feature.voiceChange(get$arr$(245));
        feature.sticker(get$arr$(251));
        feature.thumbs(get$arr$(252));
        feature.unifyTrimCrop(get$arr$(253));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, null, null, null, null, null, null));
        FeatureCameraSettingsTabs tabs = advanceSettings.getTabs();
        if (tabs != null) {
            tabs.setMultiRatio(enableMode);
        }
        FeatureCameraSettingsTabs tabs2 = advanceSettings.getTabs();
        if (tabs2 != null) {
            tabs2.setFrontCameraMirror(enableMode);
        }
        FeatureCameraSettingsTabs tabs3 = advanceSettings.getTabs();
        if (tabs3 != null) {
            tabs3.setGrid(enableMode);
        }
        FeatureCameraSettingsTabs tabs4 = advanceSettings.getTabs();
        if (tabs4 != null) {
            tabs4.setMaxDuration(enableMode);
        }
        FeatureCameraSettingsTabs tabs5 = advanceSettings.getTabs();
        if (tabs5 != null) {
            tabs5.setMultiCamZoom(enableMode);
        }
        FeatureCameraSettingsTabs tabs6 = advanceSettings.getTabs();
        if (tabs6 != null) {
            tabs6.setPhotoSave(enableMode);
        }
        FeatureCameraSettingsTabs tabs7 = advanceSettings.getTabs();
        if (tabs7 != null) {
            tabs7.setVolumeRecord(enableMode);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19278910Ns c19278910Ns = (C19278910Ns) obj;
        Intrinsics.checkNotNullParameter(c19278910Ns, "<this>");
        C19279110Nu c19279110Nu = C19279110Nu.LIZ;
        c19278910Ns.getClass();
        Intrinsics.checkNotNullParameter(c19279110Nu, "<set-?>");
        c19278910Ns.LIZ = c19279110Nu;
        c19278910Ns.LIZJ = DuxUnitExtensionKt.LJIIIIZZ(12);
        c19278910Ns.LIZLLL = DuxUnitExtensionKt.LJIIIIZZ(12);
        Pair pair = TuplesKt.to(Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(32)), Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(32)));
        c19278910Ns.LIZIZ = new C101Q(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{pair, pair}));
        c19278910Ns.LJ = DuxUnitExtensionKt.LJIIIIZZ(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        C19278910Ns c19278910Ns = (C19278910Ns) obj;
        Intrinsics.checkNotNullParameter(c19278910Ns, "<this>");
        C19279210Nv c19279210Nv = C19279210Nv.LIZ;
        c19278910Ns.getClass();
        Intrinsics.checkNotNullParameter(c19279210Nv, "<set-?>");
        c19278910Ns.LIZ = c19279210Nv;
        c19278910Ns.LIZJ = DuxUnitExtensionKt.LJIIIIZZ(30);
        c19278910Ns.LIZLLL = DuxUnitExtensionKt.LJIIIIZZ(-26);
        c19278910Ns.LIZIZ = new C101Q(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(44)), Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(44))), TuplesKt.to(Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(18)), Integer.valueOf(DuxUnitExtensionKt.LJIIIIZZ(18)))}));
        c19278910Ns.LJ = DuxUnitExtensionKt.LJIIIIZZ(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(287));
        feature.album(get$arr$(288));
        feature.effect(get$arr$(289));
        feature.beauty(get$arr$(290));
        feature.filter(get$arr$(291));
        feature.speed(get$arr$(292));
        feature.countDown(get$arr$(293));
        feature.advanceSettings(get$arr$(294));
        feature.scan(get$arr$(295));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.beauty(get$arr$(387));
        feature.filter(get$arr$(388));
        feature.speed(get$arr$(389));
        feature.countDown(get$arr$(390));
        feature.advanceSettings(get$arr$(391));
        feature.scan(get$arr$(392));
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(139));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(35));
        feature.album(get$arr$(36));
        feature.effect(get$arr$(37));
        feature.beauty(get$arr$(38));
        feature.filter(get$arr$(39));
        feature.speed(get$arr$(40));
        feature.countDown(get$arr$(41));
        feature.advanceSettings(get$arr$(42));
        feature.scan(get$arr$(43));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(509));
        feature.tag(get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        feature.autoCaption(get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        feature.toolbar(get$arr$(512));
        feature.autoPlay(get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        feature.progressBar(get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        feature.quickSave(get$arr$(515));
        feature.unifyTrimCrop(get$arr$(516));
        feature.thumbs(get$arr$(517));
        feature.sticker(get$arr$(508));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraSettingsDSL advanceSettings = (FeatureCameraSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(advanceSettings, "$this$advanceSettings");
        EnableMode enableMode = EnableMode.ENABLEMOEE_FORCE_OPEN;
        advanceSettings.setEnable(enableMode);
        advanceSettings.setTabs(new FeatureCameraSettingsTabs(null, null, null, null, null, null, null));
        FeatureCameraSettingsTabs tabs = advanceSettings.getTabs();
        if (tabs != null) {
            tabs.setMultiRatio(enableMode);
        }
        FeatureCameraSettingsTabs tabs2 = advanceSettings.getTabs();
        if (tabs2 != null) {
            tabs2.setFrontCameraMirror(enableMode);
        }
        FeatureCameraSettingsTabs tabs3 = advanceSettings.getTabs();
        if (tabs3 != null) {
            tabs3.setGrid(enableMode);
        }
        FeatureCameraSettingsTabs tabs4 = advanceSettings.getTabs();
        if (tabs4 != null) {
            tabs4.setMaxDuration(EnableMode.ENABLEMOEE_FORCE_CLOSE);
        }
        FeatureCameraSettingsTabs tabs5 = advanceSettings.getTabs();
        if (tabs5 != null) {
            tabs5.setMultiCamZoom(enableMode);
        }
        FeatureCameraSettingsTabs tabs6 = advanceSettings.getTabs();
        if (tabs6 != null) {
            tabs6.setPhotoSave(enableMode);
        }
        FeatureCameraSettingsTabs tabs7 = advanceSettings.getTabs();
        if (tabs7 != null) {
            tabs7.setVolumeRecord(enableMode);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(556));
        feature.album(get$arr$(557));
        feature.effect(get$arr$(558));
        feature.beauty(get$arr$(559));
        feature.filter(get$arr$(560));
        feature.speed(get$arr$(561));
        feature.countDown(get$arr$(562));
        feature.advanceSettings(get$arr$(563));
        feature.scan(get$arr$(564));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.poiSticker(get$arr$(569));
        sticker.hashTagSticker(get$arr$(570));
        sticker.mentionSticker(get$arr$(571));
        sticker.flashMobSticker(get$arr$(572));
        sticker.voteSticker(get$arr$(573));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.beauty(get$arr$(53));
        feature.advanceSettings(get$arr$(54));
        feature.countDown(get$arr$(55));
        feature.filter(get$arr$(56));
        feature.album(get$arr$(57));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureCameraTabModeDSL mode = (FeatureCameraTabModeDSL) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setModeId(CameraShootMode.SHOOT_MODE_STORY.getLabel());
        mode.setName((String) SocialCameraRecordTabTextSettings.LIZ.getValue());
        String defaultSubLandingMode = C1921040zyt.LIZ().getDefaultSubLandingMode();
        if (defaultSubLandingMode == null) {
            defaultSubLandingMode = C1921040zyt.LIZJ;
        }
        mode.setLandingSubModeId(defaultSubLandingMode);
        mode.subMode(get$arr$(582));
        if (C2252381Cz3.LIZIZ.LIZJ().enable()) {
            mode.subMode(get$arr$(583));
            mode.subMode(get$arr$(584));
        }
        if (C01B5.LIZ() == 1 || C01B5.LIZ() == 2) {
            mode.subMode(get$arr$(585));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        camera.basic(get$arr$(579));
        camera.feature(get$arr$(597));
        camera.setCustomTag(CollectionsKt__CollectionsJVMKt.listOf("social_camera_custom_component"));
        if (((Boolean) SocialCameraDelayLoadComponentExp.LIZ.getValue()).booleanValue()) {
            camera.performance(AFLambdaS371S0000000_16.get$arr$(341));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        boolean z;
        IABTestService iABTestServiceAbTestService;
        IABTestService iABTestServiceAbTestService2;
        FeatureEditorQuickSaveDSL quickSave = (FeatureEditorQuickSaveDSL) obj;
        Intrinsics.checkNotNullParameter(quickSave, "$this$quickSave");
        quickSave.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull = companion.getOrNull();
        boolean z2 = false;
        if (orNull != null && (iABTestServiceAbTestService2 = orNull.abTestService()) != null && iABTestServiceAbTestService2.getSaveLocalOptV2Ui()) {
            z = true;
        } else {
            z = false;
        }
        quickSave.setDisableNewShare(Boolean.valueOf(!z));
        IExternalService orNull2 = companion.getOrNull();
        if (orNull2 != null && (iABTestServiceAbTestService = orNull2.abTestService()) != null && iABTestServiceAbTestService.getSaveLocalOptV2Ui()) {
            z2 = true;
        }
        quickSave.setSocialCamera(Boolean.valueOf(z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.textSticker(get$arr$(622));
        sticker.infoSticker(get$arr$(623));
        sticker.hashTagSticker(get$arr$(624));
        sticker.poiSticker(get$arr$(625));
        sticker.lyricSticker(get$arr$(626));
        sticker.voteSticker(get$arr$(627));
        sticker.mentionSticker(get$arr$(628));
        sticker.customSticker(get$arr$(629));
        sticker.flashMobSticker(get$arr$(630));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.setPageAlbum(CreationDslKt.featureConfig(get$arr$(577)).getPageAlbum());
        featureConfig.setPageCamera(featureConfig.camera(get$arr$(598)));
        featureConfig.setPageEditor(featureConfig.editor(get$arr$(647)));
        featureConfig.setPagePublish(featureConfig.publish(get$arr$(662)));
        featureConfig.setPagePreview(featureConfig.preview(get$arr$(649)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorTextStickerDSL textSticker = (FeatureEditorTextStickerDSL) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        Boolean bool = Boolean.TRUE;
        textSticker.setEnableTextRead(bool);
        Boolean bool2 = Boolean.FALSE;
        textSticker.setEnableHashTag(bool2);
        textSticker.setEnableMentionTag(bool);
        textSticker.setEnableMaskStyle(bool);
        Lazy lazy = SocialTextModeEditPlaceholderSetting.LIZ;
        textSticker.setEmptyInputHint((String) SocialTextModeEditPlaceholderSetting.LIZ.getValue());
        textSticker.setShowBgGreyMask(bool2);
        textSticker.setTextPanelCancelStyle(Integer.valueOf(TextStickerPanelCancelStyle.BACK_ICON.getValue()));
        if (C2252381Cz3.LIZIZ.LIZIZ().LIZLLL()) {
            textSticker.setEditTextDefaultTextSizeInDp(24);
            textSticker.setTextSizeBarAttachLeft(bool);
            textSticker.setTextStickerClickAction(Integer.valueOf(TextStickerClickAction.EnterEditMode.getValue()));
            textSticker.setTextStickerPanelItems(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"KEYBOARD", "FONT", "STYLE"}));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.common(get$arr$(673));
        sticker.textSticker(get$arr$(674));
        sticker.infoSticker(get$arr$(675));
        sticker.hashTagSticker(get$arr$(676));
        sticker.poiSticker(get$arr$(677));
        sticker.lyricSticker(get$arr$(678));
        sticker.voteSticker(get$arr$(679));
        sticker.mentionSticker(get$arr$(680));
        sticker.customSticker(get$arr$(681));
        sticker.flashMobSticker(get$arr$(672));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setAutoFold(Boolean.FALSE);
        toolbar.setExposedCount(5);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("share", "text", "sticker", "upload_image", "change_canvas_bg");
        if (C2252381Cz3.LIZIZ.LIZIZ().LJII()) {
            listMutableListOf.remove("text");
        }
        toolbar.setPositionAndEnableList(CollectionsKt___CollectionsKt.toList(listMutableListOf));
        toolbar.setPermanentSectionConfig(CollectionsKt___CollectionsKt.toList(listMutableListOf));
        toolbar.changeCanvasBg(get$arr$(685));
        toolbar.uploadImage(get$arr$(686));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(670));
        feature.share(get$arr$(671));
        feature.sticker(get$arr$(682));
        feature.titleBar(get$arr$(683));
        feature.socialText(get$arr$(684));
        feature.toolbar(get$arr$(687));
        feature.quickSave(get$arr$(688));
        feature.editorDraft(get$arr$(689));
        feature.customStorage(get$arr$(690));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) throws Exception {
        Collection mutableList;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LocalBasicUserStorage localBasicUserStorage = LocalBasicUserStorage.LIZ;
        List<FollowerBasicUser> all = LocalBasicUserStorage.LJI().getAll();
        if (all == null) {
            mutableList = new ArrayList();
        } else {
            for (LocalBasicUser localBasicUser : all) {
                if (!TextUtils.isEmpty(localBasicUser.getAvatarThumbStr())) {
                    try {
                        localBasicUser.setAvatarThumb((UrlModel) GsonProvider.CC.get().getGson().fromJson(localBasicUser.getAvatarThumbStr(), UrlModel.class));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "husavurmod", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new Exception(O.C("handleUserAvatarUrlModel error: ", th.getMessage()));
                    }
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) all);
        }
        it.addAll(mutableList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FeatureEditorStickerDSL sticker = (FeatureEditorStickerDSL) obj;
        Intrinsics.checkNotNullParameter(sticker, "$this$sticker");
        sticker.common(get$arr$(742));
        sticker.customSticker(get$arr$(743));
        sticker.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        sticker.infoSticker(get$arr$(744));
        sticker.textSticker(get$arr$(745));
        sticker.poiSticker(get$arr$(746));
        sticker.hashTagSticker(get$arr$(747));
        sticker.mentionSticker(get$arr$(748));
        sticker.lyricSticker(get$arr$(749));
        sticker.flashMobSticker(get$arr$(750));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.sticker(get$arr$(782));
        feature.filter(get$arr$(783));
        feature.quickSave(get$arr$(784));
        feature.hdr(get$arr$(785));
        feature.brush(get$arr$(786));
        feature.unifyTrimCrop(get$arr$(787));
        feature.toolbar(get$arr$(788));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        SocialFamiliarSettingData update = (SocialFamiliarSettingData) obj;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.copy(update.statusCode, update.activitySettings, update.needTips, update.statusMsg, update.sk2Onboard, update.isCompleteMateObd, update.isShowStoryObd, update.isShowPopObd, update.isShowMateObd, update.isShowMatePublishObd, update.isShowPopRecommendObd, update.cfBizAccountDemotionTime, update.isShowCfCommentObd, update.isCfStoryNewStyle, update.isCompleteCfObd, update.isMomentTabMigrated, update.momentMigrationType, Boolean.TRUE, update.isStoryVisitListBubbleShown, update.momentStoryMerge, update.socialBrandMapping);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        List<Long> listLIZJ;
        C19252810Dr it = (C19252810Dr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "long_press_button") || Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "more_folder") || Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "favourite_folder_add_btn")) && C19252910Ds.LIZ().LIZLLL.size() == 1 && (listLIZJ = it.LIZJ()) != null && listLIZJ.contains(Long.valueOf(Long.parseLong(C19252910Ds.LIZ().LIZLLL.get(0))))) {
            FavoritesFolderInfo favoritesFolderInfoLJ = it.LJ();
            if (favoritesFolderInfoLJ == null) {
                favoritesFolderInfoLJ = new FavoritesFolderInfo();
                favoritesFolderInfoLJ.setExisted(true);
            }
            return Observable.just(new C970150bFC(favoritesFolderInfoLJ));
        }
        return Observable.just(new C970150bFC(it.LJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        int iIntValue;
        MateReportResponse mateReportResponse = (MateReportResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update obd from setting: isCompleteMateObd=");
        sb.append(mateReportResponse.LJJLIIIJLJLI());
        sb.append(", isShowMateObd=");
        sb.append(mateReportResponse.LJJLJLI());
        sb.append(", isShowStoryObd=");
        sb.append(mateReportResponse.LJJZZIII());
        sb.append(", isShowPopObd=");
        sb.append(mateReportResponse.LJJZ());
        sb.append(", isShowMatePublishObd=");
        sb.append(mateReportResponse.LJJLL());
        sb.append(", isShowPopRecommendObd=");
        sb.append(mateReportResponse.LJJZZI());
        C19389610mh.LIZ(StringBuilderCache.release(sb));
        Lazy lazy = MateObdStateUtils.LIZ;
        Integer numLJJLIIIJLJLI = mateReportResponse.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI != null) {
            iIntValue = numLJJLIIIJLJLI.intValue();
        } else {
            iIntValue = 3;
        }
        MateObdStateUtils.LJFF(iIntValue);
        Keva kevaLIZIZ = MateObdStateUtils.LIZIZ();
        Boolean boolLJJLJLI = mateReportResponse.LJJLJLI();
        if (boolLJJLJLI != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_tab", boolLJJLJLI.booleanValue());
        }
        Boolean boolLJJZZIII = mateReportResponse.LJJZZIII();
        if (boolLJJZZIII != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_moment", boolLJJZZIII.booleanValue());
        }
        Boolean boolLJJZ = mateReportResponse.LJJZ();
        if (boolLJJZ != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_profile", boolLJJZ.booleanValue());
        }
        Boolean boolLJJLL = mateReportResponse.LJJLL();
        if (boolLJJLL != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_publish", boolLJJLL.booleanValue());
        }
        Boolean boolLJJZZI = mateReportResponse.LJJZZI();
        if (boolLJJZZI != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_rec_user_card", boolLJJZZI.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Disposable disposable;
        String bizInfo;
        String bizInfo2;
        String str;
        List<String> urlList;
        PlayletTabPopupResponse playletTabPopupResponse = (PlayletTabPopupResponse) obj;
        try {
            try {
                SeriesPopupStruct popupInfo = playletTabPopupResponse.getPopupInfo();
                if (popupInfo != null) {
                    bizInfo = popupInfo.getBizInfo();
                } else {
                    bizInfo = null;
                }
                if (!TextUtils.isEmpty(bizInfo)) {
                    Gson gson = GsonUtil.getGson();
                    SeriesPopupStruct popupInfo2 = playletTabPopupResponse.getPopupInfo();
                    if (popupInfo2 != null) {
                        bizInfo2 = popupInfo2.getBizInfo();
                    } else {
                        bizInfo2 = null;
                    }
                    C1919060zvh c1919060zvh = (C1919060zvh) gson.fromJson(bizInfo2, C1919060zvh.class);
                    PlayletTabGuideUtil.backGuideDialogConfigData = c1919060zvh;
                    UrlModel urlModelLIZIZ = c1919060zvh.LIZIZ();
                    if (urlModelLIZIZ != null && (urlList = urlModelLIZIZ.getUrlList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
                    } else {
                        str = null;
                    }
                    FrescoHelper.LJIJJ(str, null);
                } else {
                    ALog.e("PlayletTabGuideUtil", "preloadBackGuideConfigData, bizInfo is null");
                }
                disposable = PlayletTabGuideUtil.backDialogDisposable;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.guide_dialog.PlayletTabGuideUtil$preloadBackGuideConfigData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PlayletTabGuideUtil", O.C("preloadBackGuideConfigData, bizInfo toJson error: ", e.getMessage()));
                disposable = PlayletTabGuideUtil.backDialogDisposable;
                if (disposable != null) {
                }
            }
            if (disposable != null) {
                disposable.dispose();
            }
            PlayletTabGuideUtil.backDialogDisposable = null;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Disposable disposable2 = PlayletTabGuideUtil.backDialogDisposable;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            PlayletTabGuideUtil.backDialogDisposable = null;
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Disposable disposable;
        String bizInfo;
        String bizInfo2;
        String str;
        List<String> urlList;
        PlayletTabPopupResponse playletTabPopupResponse = (PlayletTabPopupResponse) obj;
        try {
            try {
                SeriesPopupStruct popupInfo = playletTabPopupResponse.getPopupInfo();
                if (popupInfo != null) {
                    bizInfo = popupInfo.getBizInfo();
                } else {
                    bizInfo = null;
                }
                if (!TextUtils.isEmpty(bizInfo)) {
                    Gson gson = GsonUtil.getGson();
                    SeriesPopupStruct popupInfo2 = playletTabPopupResponse.getPopupInfo();
                    if (popupInfo2 != null) {
                        bizInfo2 = popupInfo2.getBizInfo();
                    } else {
                        bizInfo2 = null;
                    }
                    C1919060zvh c1919060zvh = (C1919060zvh) gson.fromJson(bizInfo2, C1919060zvh.class);
                    PlayletTabGuideUtil.collectGuideDialogConfigData = c1919060zvh;
                    UrlModel urlModelLIZIZ = c1919060zvh.LIZIZ();
                    if (urlModelLIZIZ != null && (urlList = urlModelLIZIZ.getUrlList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
                    } else {
                        str = null;
                    }
                    FrescoHelper.LJIJJ(str, null);
                } else {
                    ALog.e("PlayletTabGuideUtil", "preloadCollectGuideConfigData, bizInfo is null");
                }
                disposable = PlayletTabGuideUtil.collectDialogDisposable;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.guide_dialog.PlayletTabGuideUtil$preloadCollectGuideConfigData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PlayletTabGuideUtil", O.C("preloadCollectGuideConfigData, bizInfo toJson error: ", e.getMessage()));
                disposable = PlayletTabGuideUtil.collectDialogDisposable;
                if (disposable != null) {
                }
            }
            if (disposable != null) {
                disposable.dispose();
            }
            PlayletTabGuideUtil.collectDialogDisposable = null;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Disposable disposable2 = PlayletTabGuideUtil.collectDialogDisposable;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            PlayletTabGuideUtil.collectDialogDisposable = null;
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(339));
        feature.sticker(get$arr$(340));
        feature.filter(get$arr$(341));
        feature.quickSave(get$arr$(342));
        feature.imageAdjust(get$arr$(343));
        feature.tag(get$arr$(344));
        feature.hdr(get$arr$(345));
        feature.effect(get$arr$(346));
        feature.autoCaption(get$arr$(347));
        feature.voiceChange(get$arr$(329));
        feature.settings(get$arr$(330));
        feature.share(get$arr$(331));
        feature.unifyTrimCrop(get$arr$(332));
        feature.pinch(get$arr$(333));
        feature.background(get$arr$(334));
        feature.editorDraft(get$arr$(335));
        feature.thumbs(get$arr$(336));
        feature.progressBar(get$arr$(337));
        feature.brush(get$arr$(338));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.music(get$arr$(372));
        feature.sticker(get$arr$(377));
        feature.filter(get$arr$(378));
        feature.quickSave(get$arr$(379));
        feature.imageAdjust(get$arr$(380));
        feature.tag(get$arr$(381));
        feature.hdr(get$arr$(382));
        feature.effect(get$arr$(383));
        feature.autoCaption(get$arr$(384));
        feature.voiceChange(get$arr$(363));
        feature.settings(get$arr$(364));
        feature.share(get$arr$(365));
        feature.unifyTrimCrop(get$arr$(366));
        feature.pinch(get$arr$(367));
        feature.background(get$arr$(368));
        feature.editorDraft(get$arr$(369));
        feature.thumbs(get$arr$(370));
        feature.progressBar(get$arr$(371));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.toolbar(get$arr$(404));
        feature.music(get$arr$(405));
        feature.sticker(get$arr$(406));
        feature.filter(get$arr$(407));
        feature.quickSave(get$arr$(408));
        feature.imageAdjust(get$arr$(409));
        feature.tag(get$arr$(410));
        feature.hdr(get$arr$(411));
        feature.effect(get$arr$(412));
        feature.autoCaption(get$arr$(394));
        feature.voiceChange(get$arr$(395));
        feature.settings(get$arr$(396));
        feature.share(get$arr$(397));
        feature.unifyTrimCrop(get$arr$(398));
        feature.pinch(get$arr$(399));
        feature.background(get$arr$(400));
        feature.editorDraft(get$arr$(401));
        feature.thumbs(get$arr$(402));
        feature.progressBar(get$arr$(403));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        Map<String, List<String>> subModeSortedMap;
        List<String> listEmptyList;
        FeatureCameraTabDSL tab = (FeatureCameraTabDSL) obj;
        Intrinsics.checkNotNullParameter(tab, "$this$tab");
        String defaultParentLandingMode = C1921040zyt.LIZ().getDefaultParentLandingMode();
        if (defaultParentLandingMode == null) {
            defaultParentLandingMode = C1921040zyt.LIZLLL;
        }
        tab.setLandingModeId(defaultParentLandingMode);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> parentModeSortedList = C1921040zyt.LIZ().getParentModeSortedList();
        if (parentModeSortedList != null && !parentModeSortedList.isEmpty() && (subModeSortedMap = C1921040zyt.LIZ().getSubModeSortedMap()) != null && !subModeSortedMap.isEmpty()) {
            List<String> parentModeSortedList2 = C1921040zyt.LIZ().getParentModeSortedList();
            if (parentModeSortedList2 != null) {
                for (Object obj2 : parentModeSortedList2) {
                    Map<String, List<String>> subModeSortedMap2 = C1921040zyt.LIZ().getSubModeSortedMap();
                    if (subModeSortedMap2 == null || (listEmptyList = subModeSortedMap2.get(obj2)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    linkedHashMap.put(obj2, listEmptyList);
                }
            }
        } else {
            for (Object obj3 : C1921040zyt.LIZ) {
                List<String> listEmptyList2 = C1921040zyt.LIZIZ.get(obj3);
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedHashMap.put(obj3, listEmptyList2);
            }
        }
        tab.setModeSortMap(linkedHashMap);
        tab.mode(get$arr$(586));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageCameraFeatureDSL feature = (PageCameraFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setRotateContent(Boolean.TRUE);
        feature.album(get$arr$(589));
        feature.music(get$arr$(591));
        feature.effect(AFLambdaS371S0000000_16.get$arr$(339));
        feature.beauty(get$arr$(592));
        feature.filter(AFLambdaS371S0000000_16.get$arr$(340));
        feature.livePhoto(get$arr$(593));
        feature.ratio(get$arr$(594));
        feature.zoom(get$arr$(595));
        feature.countDown(get$arr$(596));
        feature.advanceSettings(get$arr$(580));
        feature.customStorage(get$arr$(581));
        feature.toolbar(AFLambdaS371S0000000_16.get$arr$(338));
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        if (c2252381Cz3.LIZJ().enable() || c2252381Cz3.LIZIZ().LJI()) {
            feature.tab(get$arr$(587));
        }
        feature.mob(get$arr$(588));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PagePublishFeatureDSL feature = (PagePublishFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.actionBar(get$arr$(653));
        feature.cover(get$arr$(654));
        feature.edit(get$arr$(655));
        feature.settings(AFLambdaS375S0000000_18.get$arr$(164));
        feature.atFriend(get$arr$(656));
        feature.hashTag(get$arr$(657));
        feature.titleTemplate(get$arr$(658));
        feature.dataPrefetch(get$arr$(659));
        feature.checkPoint(get$arr$(660));
        feature.flashMob(get$arr$(650));
        feature.music(get$arr$(651));
        feature.share(get$arr$(652));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        String uid;
        String secUid;
        C194924117v param = (C194924117v) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addedClickRightBtnListener called with param: ");
        sb.append(param);
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
        View view = param.LIZ;
        C378970Emi c378970Emi = param.LIZIZ;
        MateApplyViewModel mateApplyViewModel = param.LIZJ;
        if (c378970Emi.LJIIIZ()) {
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            User userLJIIIIZZ = c378970Emi.LJIIIIZZ();
            if (userLJIIIIZZ != null) {
                uid = userLJIIIIZZ.getUid();
            } else {
                uid = null;
            }
            c0lkr.LIZIZ = uid;
            User userLJIIIIZZ2 = c378970Emi.LJIIIIZZ();
            if (userLJIIIIZZ2 != null) {
                secUid = userLJIIIIZZ2.getSecUid();
            } else {
                secUid = null;
            }
            c0lkr.LIZJ = secUid;
            c0lkr.LJI = "friend_application_list";
            String uid2 = null;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setNeedHalfScreen(true);
            businessExtra.setHalfScreenHeightRate(0.9f);
            IMFloatModeExt iMFloatModeExt = new IMFloatModeExt();
            iMFloatModeExt.setFloatPageHeightBias(0.9f);
            businessExtra.setFloatModeExt(iMFloatModeExt);
            if (IMProxy.get().getExperimentService().LLIILZL()) {
                businessExtra.setOpenSayHello(true);
            }
            c0lkr.LJIIIIZZ = businessExtra;
            IMProxy.get().getConversationService().LJIILL(view.getContext(), c0lkr.LIZ(), null);
            IMateApplyStateHandlerKt.LIZJ(c378970Emi.LJFF(), mateApplyViewModel, AFLambdaS360S0000000_8.get$arr$(260));
            BuildersKt__Builders_commonKt.launch$default(IMateApplyStateHandlerKt.LIZJ, null, null, new IMateApplyStateHandlerKt$addedClickRightBtnListener$1$1$2(c378970Emi, null), 3, null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "friend_application_list");
            eventMapBuilderNewBuilder.appendParam("to_status", "add_pass");
            eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_familiar");
            User userLJIIIIZZ3 = param.LIZIZ.LJIIIIZZ();
            if (userLJIIIIZZ3 != null) {
                uid2 = userLJIIIIZZ3.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_greet_emoji_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt", "com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt$addedClickRightBtnListener$1", "invoke", "(Lcom/ss/android/ugc/aweme/mate/apply/statehandler/OnClickRightBtnParam;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        PageEditorFeatureDSL feature = (PageEditorFeatureDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.share(get$arr$(609));
        feature.music(get$arr$(621));
        feature.sticker(get$arr$(638));
        feature.tag(get$arr$(639));
        feature.hdr(get$arr$(640));
        feature.autoCaption(get$arr$(641));
        feature.autoPlay(get$arr$(642));
        feature.voiceChange(get$arr$(643));
        feature.progressBar(get$arr$(644));
        feature.effect(get$arr$(599));
        feature.unifyTrimCrop(get$arr$(600));
        feature.pinch(get$arr$(601));
        feature.background(get$arr$(602));
        feature.thumbs(get$arr$(603));
        feature.aiText(get$arr$(604));
        feature.brush(get$arr$(605));
        feature.addImage(get$arr$(606));
        feature.genericTemplate(get$arr$(607));
        feature.playControl(get$arr$(608));
        feature.filter(get$arr$(611));
        feature.beauty(get$arr$(612));
        feature.quickSave(get$arr$(613));
        feature.imageAdjust(get$arr$(614));
        feature.titleBar(get$arr$(615));
        feature.advanceEditor(get$arr$(616));
        feature.publishCover(get$arr$(617));
        feature.aiCreation(get$arr$(618));
        feature.editVolume(get$arr$(619));
        feature.editorDraft(get$arr$(620));
        feature.toolbar(get$arr$(631));
        feature.toolsClientAi(get$arr$(632));
        feature.clickForbidEnterTextPanel(get$arr$(633));
        feature.editorAutoAnchor(get$arr$(634));
        feature.eraseSourceInfo(get$arr$(635));
        feature.aiImageExpand(get$arr$(636));
        feature.aiEnhance(get$arr$(637));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS396S0000000_38 aFLambdaS396S0000000_38, Object obj) {
        FragmentActivity fragmentActivity;
        Object next;
        UrlModel resetCover;
        Object objFirstOrNull;
        String string;
        String str;
        List<C0MC9> listLJJLIIIJLJLI = ((RecommendCollectionFolderResponse) obj).LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
            StepAfterFansLikeVideoFavored.LJI = false;
            StepAfterFansLikeVideoFavored stepAfterFansLikeVideoFavored = StepAfterFansLikeVideoFavored.LJFF;
            Activity activityLIZ = C10GH.LIZ();
            UrlModel cover = null;
            Object[] objArr = 0;
            if (activityLIZ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLIZ;
            } else {
                fragmentActivity = null;
            }
            int i2 = 6;
            if (fragmentActivity == null) {
                CrashlyticsWrapper.log(6, "FStepAfterFansLikeVideoFavored", "create popView failed because the context is null");
            } else {
                Iterator<T> it = listLJJLIIIJLJLI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C0MC9) next).LIZ() != null) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0MC9 c0mc9 = (C0MC9) next;
                if (c0mc9 != null) {
                    Aweme awemeLIZ = c0mc9.LIZ();
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivity, new NoticeBiz() { // from class: X.10Je
                    });
                    DuxImageView duxImageView = new DuxImageView(fragmentActivity, objArr == true ? 1 : 0, i2, i);
                    if (awemeLIZ == null) {
                        builder.setBackground(new ColorDrawable(ResUtilKt.getColor(R.color.transparent)));
                    } else {
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        CircleOptions circleOptionsBuild = builderNewBuilder.build();
                        Video video = awemeLIZ.getVideo();
                        if (video != null && (resetCover = video.getResetCover()) != null) {
                            cover = resetCover;
                        } else {
                            Video video2 = awemeLIZ.getVideo();
                            if (video2 != null) {
                                cover = video2.getCover();
                            }
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                        lightenImageRequestBuilderLoad.circle(circleOptionsBuild);
                        lightenImageRequestBuilderLoad.placeholder(R.color.BGInput);
                        lightenImageRequestBuilderLoad.intoImageView(duxImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 37, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    String strLIZJ = c0mc9.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    duxImageView.setContentDescription(O.C("推荐创建", strLIZJ, "收藏夹"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new View.OnClickListener() { // from class: X.04ga
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1203704ga.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1203704ga viewOnClickListenerC1203704ga, View view) {
                            String simpleName;
                            viewOnClickListenerC1203704ga.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1203704ga.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ste.StepAfterFansLikeVideoFavored$createPopView$1$1", "com_ss_android_ugc_aweme_favorites_folder_step_StepAfterFansLikeVideoFavored$createPopView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    builder.setLeftView(duxImageView);
                    builder.setLeftTextAttrs(new ALambdaS261S0300000_38(c0mc9, builder, fragmentActivity, 5));
                    builder.setRightIconAttrs(new ALambdaS886S0100000_2(builder, 207));
                    builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.10HW
                        @Override // X.InterfaceC21314718Ms
                        public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                            C1460505gu.LIZ(duxPopupNotice, hideReason);
                        }

                        @Override // X.InterfaceC21314718Ms
                        public final void LIZ(DuxPopupNotice obj2, DuxPopupNotice.HideReason reason) {
                            Intrinsics.checkNotNullParameter(obj2, "obj");
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            if (reason == DuxPopupNotice.HideReason.HIDE_MANUAL && !StepAfterFansLikeVideoFavored.LJI) {
                                FavoriteFansLikeKevaHelper.LIZ().storeLong(FavoriteFansLikeKevaHelper.LIZJ("dismiss_snackbar_timestamp"), System.currentTimeMillis());
                            }
                        }
                    });
                    builder.setOutsideTouchable(true);
                    DuxPopupNotice duxPopupNoticeBuild = builder.build();
                    if (duxPopupNoticeBuild != null) {
                        duxPopupNoticeBuild.show();
                        boolean z = C19252910Ds.LIZ().LJIJJ;
                        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
                        if (aweme == null || (objFirstOrNull = aweme.getAid()) == null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) C19252910Ds.LIZ().LIZLLL);
                        }
                        if (aweme == null || (string = aweme.getAuthorUid()) == null) {
                            string = C19252910Ds.LIZ().LJIIZILJ.getString("author_id");
                        }
                        CommonFeedServiceImpl.LJJJ().LJJIIZ();
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("enter_from", C19252910Ds.LIZ().LIZIZ);
                        pairArr[1] = TuplesKt.to("group_id", objFirstOrNull);
                        pairArr[2] = TuplesKt.to("author_id", string);
                        pairArr[3] = TuplesKt.to("toast_type", "fanstong_favourite");
                        pairArr[4] = TuplesKt.to("is_recommend_collection", "0");
                        if (!z) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        pairArr[5] = TuplesKt.to("have_fav_folder", str);
                        pairArr[6] = TuplesKt.to("is_recommend_add", "0");
                        pairArr[7] = TuplesKt.to("tag_name", "");
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        Map<String, String> mapLJIIL = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIL(aweme, C19252910Ds.LIZ().LIZIZ);
                        Intrinsics.checkNotNullExpressionValue(mapLJIIL, "getEntertainmentVideoCollectMobParams(...)");
                        mapMutableMapOf.putAll(mapLJIIL);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onNewCollectedGuideAddNoticeShow", "(Ljava/lang/String;Z)V", ProfileManager.VERSION);
                    }
                }
            }
            StepAfterFansLikeVideoFavored.LJFF.LIZIZ.LJ();
        } else {
            StepAfterFansLikeVideoFavored.LJFF.LIZIZ.LJ();
        }
        return Unit.INSTANCE;
    }
}
