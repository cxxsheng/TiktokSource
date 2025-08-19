package com.ss.android.ugc.aweme.feed.model;

import X.C405150Fnq;
import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commerce.model.PromotionOtherInfo;
import com.ss.android.ugc.aweme.commercialize.model.CommerceStickerInfo;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutTagInfo;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.tc.TcBonus;
import com.ss.android.ugc.aweme.feed.model.livesplash.LiveAwesomeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.search.VisionSearch;
import com.ss.android.ugc.aweme.feed.model.xigua.XiGuaTaskStruct;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import com.ss.ugc.aweme.AddicStruct;
import com.ss.ugc.aweme.AdmireAuth;
import com.ss.ugc.aweme.AiSearchStruct;
import com.ss.ugc.aweme.AncestorInfoStruct;
import com.ss.ugc.aweme.AnimatedImageStruct;
import com.ss.ugc.aweme.ArticleInfoStruct;
import com.ss.ugc.aweme.AuthorAbInfoStruct;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.AwemeAnchorListStruct;
import com.ss.ugc.aweme.AwemeGDAdStruct;
import com.ss.ugc.aweme.AwemeListenStruct;
import com.ss.ugc.aweme.BookBarStruct;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.ChanFeedExtraStruct;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterData;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.CircleTipStruct;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.ClipPagingStruct;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.CommentStruct;
import com.ss.ugc.aweme.CommentWordsRecommendStruct;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.ComponentControlInfo;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.CoverImprData;
import com.ss.ugc.aweme.CrowdPayControllerInfo;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.DebugLabel;
import com.ss.ugc.aweme.DiaryStruct;
import com.ss.ugc.aweme.DiggLottie;
import com.ss.ugc.aweme.DislikeDimensionStruct;
import com.ss.ugc.aweme.DislikeDynamicReasonList;
import com.ss.ugc.aweme.DislikeStructOpt;
import com.ss.ugc.aweme.DistributeCircleStruct;
import com.ss.ugc.aweme.DouyinPCHighlight;
import com.ss.ugc.aweme.DouyinSelectRelatedStruct;
import com.ss.ugc.aweme.EcoSystemSurveyInfo;
import com.ss.ugc.aweme.EcomNonCartComponentStruct;
import com.ss.ugc.aweme.EcomVideoBizInfo;
import com.ss.ugc.aweme.EffectGuideStruct;
import com.ss.ugc.aweme.EntPaidTouchPointInfo;
import com.ss.ugc.aweme.EntVideoDetailStruct;
import com.ss.ugc.aweme.EnterpriseImStruct;
import com.ss.ugc.aweme.EntertainmentLogExtraStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.FamiliarActivityStruct;
import com.ss.ugc.aweme.FastReplyData;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.FeedComponentCtrl;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import com.ss.ugc.aweme.FeedDiversitySurvey;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.FeedFlowControllerInfo;
import com.ss.ugc.aweme.FollowShootClipInfo;
import com.ss.ugc.aweme.FollowUnreadStuct;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FromNearbyBarStruct;
import com.ss.ugc.aweme.GalileoPadTextcropStruct;
import com.ss.ugc.aweme.GameTagSetStruct;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.GofeedBizStruct;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.GrootBottomBarInfo;
import com.ss.ugc.aweme.GuideBtnStruct;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.HotCommentStruct;
import com.ss.ugc.aweme.HotsoonInfoAweme;
import com.ss.ugc.aweme.HotspotAnchorStruct;
import com.ss.ugc.aweme.IMShareStruct;
import com.ss.ugc.aweme.IMShortcutShareInfo;
import com.ss.ugc.aweme.ImMsgPost;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.ImageCommentStruct;
import com.ss.ugc.aweme.ImageGearedStruct;
import com.ss.ugc.aweme.ImageInsCreationInfo;
import com.ss.ugc.aweme.ImageRelatedCardStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.ImpressionStruct;
import com.ss.ugc.aweme.InteractBarStruct;
import com.ss.ugc.aweme.InteractCardStruct;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEpisodeInfo;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.ItemProductRelatedInfoStruct;
import com.ss.ugc.aweme.ItemSmartEmojiStruct;
import com.ss.ugc.aweme.ItemWarnNotificationStruct;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import com.ss.ugc.aweme.KnowledgeBar;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LifeAnchorShowExtra;
import com.ss.ugc.aweme.LifePoiCommentTopBarStruct;
import com.ss.ugc.aweme.LightWeightSurveyInfo;
import com.ss.ugc.aweme.LiveAppointmentDetail;
import com.ss.ugc.aweme.LiveFeedbackCard;
import com.ss.ugc.aweme.LynxCardStruct;
import com.ss.ugc.aweme.MetaInfoStruct;
import com.ss.ugc.aweme.MusicCardInfo;
import com.ss.ugc.aweme.MusicEditButton;
import com.ss.ugc.aweme.MusicPromoteCommentAnchorStruct;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import com.ss.ugc.aweme.NewFaceStickerStruct;
import com.ss.ugc.aweme.NovelCommentBarInfo;
import com.ss.ugc.aweme.NowPostInfo;
import com.ss.ugc.aweme.OpenPlatformStruct;
import com.ss.ugc.aweme.OriginalAudioStruct;
import com.ss.ugc.aweme.PauseModalInfo;
import com.ss.ugc.aweme.PhotoSearchEntrance;
import com.ss.ugc.aweme.PoiDcardStruct;
import com.ss.ugc.aweme.PoiFootprintStruct;
import com.ss.ugc.aweme.PreAggregationStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.PromotionStruct;
import com.ss.ugc.aweme.PublishPlusAlienation;
import com.ss.ugc.aweme.PushPermissionButtonStruct;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.ss.ugc.aweme.RapidRedPacketStruct;
import com.ss.ugc.aweme.ReadingBarStruct;
import com.ss.ugc.aweme.RecWordStruct;
import com.ss.ugc.aweme.RecommendChapterInfo;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import com.ss.ugc.aweme.RedPacketStruct;
import com.ss.ugc.aweme.RelatedCollectsInfoStruct;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import com.ss.ugc.aweme.RelatedRecom;
import com.ss.ugc.aweme.RelatedSearchBarStruct;
import com.ss.ugc.aweme.RelatedVideoExtraStruct;
import com.ss.ugc.aweme.RelatedVideoInfo;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.RelatedXiguaGuideStruct;
import com.ss.ugc.aweme.RelevantLive;
import com.ss.ugc.aweme.RemindIconStruct;
import com.ss.ugc.aweme.SelectAiBarInfo;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import com.ss.ugc.aweme.SelectModelCoverStruct;
import com.ss.ugc.aweme.SelectUGBarInfo;
import com.ss.ugc.aweme.SeriesBasicInfo;
import com.ss.ugc.aweme.SeriesHighlight;
import com.ss.ugc.aweme.SeriesItemPaidInfoStruct;
import com.ss.ugc.aweme.SeriesMaterialInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUgTaskStruct;
import com.ss.ugc.aweme.SharePostInfo;
import com.ss.ugc.aweme.ShareRiskWarningStruct;
import com.ss.ugc.aweme.ShareTask;
import com.ss.ugc.aweme.ShowFollowButton;
import com.ss.ugc.aweme.SicilyCarouselBarInfoStruct;
import com.ss.ugc.aweme.SicilyCommentBar;
import com.ss.ugc.aweme.SocialTagStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import com.ss.ugc.aweme.SuggestWords;
import com.ss.ugc.aweme.TC21InteractiveVideoStruct;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;
import com.ss.ugc.aweme.TcrMatchSeriesInfo;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMusicInfo;
import com.ss.ugc.aweme.UgcTrendsGameInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import com.ss.ugc.aweme.UniversalFeedPopSurveyInfo;
import com.ss.ugc.aweme.VPAInfoStruct;
import com.ss.ugc.aweme.VSBarStruct;
import com.ss.ugc.aweme.VSearchTagStruct;
import com.ss.ugc.aweme.VideoGameDataChannelConfigStruct;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import com.ss.ugc.aweme.VideoInteractInfo;
import com.ss.ugc.aweme.VideoNodeInfoStruct;
import com.ss.ugc.aweme.VideoSafetyControl;
import com.ss.ugc.aweme.VideoTagStruct;
import com.ss.ugc.aweme.VisualSearchStructV3;
import com.ss.ugc.aweme.WannaInterButtonStruct;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import com.ss.ugc.aweme.WatchLaterRecommendTipsStruct;
import com.ss.ugc.aweme.WebSelectInfoStruct;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import com.ss.ugc.aweme.YummeMixInfo;
import com.ss.ugc.aweme.YummeRecReason;
import com.ss.ugc.aweme.YummeStatisticsStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ProtobufAwemeStructV2Adapter extends ProtoAdapter<Aweme> {
    public static final Map<Integer, ProtoAdapter> adapterMap = new HashMap();

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Aweme aweme) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, aweme_id(aweme)) + protoAdapter.encodedSizeWithTag(2, desc(aweme));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, create_time(aweme)) + User.ADAPTER.encodedSizeWithTag(4, author(aweme));
        ProtoAdapter<Music> protoAdapter3 = Music.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, music(aweme)) + Challenge.ADAPTER.asRepeated().encodedSizeWithTag(6, cha_list(aweme)) + Video.ADAPTER.encodedSizeWithTag(7, video(aweme)) + protoAdapter.encodedSizeWithTag(8, share_url(aweme));
        ProtoAdapter<Integer> protoAdapter4 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(9, user_digged(aweme)) + AwemeStatistics.ADAPTER.encodedSizeWithTag(10, statistics(aweme)) + AwemeStatus.ADAPTER.encodedSizeWithTag(11, status(aweme)) + protoAdapter.encodedSizeWithTag(12, extra(aweme)) + protoAdapter4.encodedSizeWithTag(13, rate(aweme)) + TextExtraStruct.ADAPTER.asRepeated().encodedSizeWithTag(14, text_extra(aweme));
        ProtoAdapter<UrlModel> protoAdapter5 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag5 = iEncodedSizeWithTag4 + protoAdapter5.encodedSizeWithTag(15, label_large(aweme)) + protoAdapter5.encodedSizeWithTag(16, label_thumb(aweme)) + protoAdapter4.encodedSizeWithTag(17, is_top(aweme)) + protoAdapter5.encodedSizeWithTag(18, label_top(aweme)) + ShareInfo.ADAPTER.encodedSizeWithTag(19, share_info(aweme)) + protoAdapter5.encodedSizeWithTag(20, label_origin_author(aweme)) + protoAdapter.encodedSizeWithTag(21, distance(aweme)) + protoAdapter5.encodedSizeWithTag(22, label_music_starter(aweme)) + protoAdapter5.encodedSizeWithTag(23, label_private(aweme)) + AwemeLabelModel.ADAPTER.asRepeated().encodedSizeWithTag(24, video_labels(aweme));
        ProtoAdapter<Boolean> protoAdapter6 = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag6 = iEncodedSizeWithTag5 + protoAdapter6.encodedSizeWithTag(25, is_vr(aweme)) + protoAdapter.encodedSizeWithTag(26, landing_page(aweme)) + protoAdapter6.encodedSizeWithTag(27, is_ads(aweme)) + PoiStruct.ADAPTER.encodedSizeWithTag(28, poi_info(aweme)) + protoAdapter4.encodedSizeWithTag(29, duration(aweme)) + protoAdapter4.encodedSizeWithTag(30, aweme_type(aweme)) + AwemeGDAdStruct.ADAPTER.encodedSizeWithTag(31, gd_ad(aweme));
        ProtoAdapter<RelationDynamicLabel> protoAdapter7 = RelationDynamicLabel.ADAPTER;
        int iEncodedSizeWithTag7 = iEncodedSizeWithTag6 + protoAdapter7.encodedSizeWithTag(32, relation_label(aweme)) + RedPacketStruct.ADAPTER.encodedSizeWithTag(33, red_packet(aweme)) + protoAdapter6.encodedSizeWithTag(34, is_fantasy(aweme)) + protoAdapter6.encodedSizeWithTag(35, cmt_swt(aweme)) + ImageInfo.ADAPTER.asRepeated().encodedSizeWithTag(36, image_infos(aweme)) + AwemeRiskModel.ADAPTER.encodedSizeWithTag(37, risk_infos(aweme)) + protoAdapter6.encodedSizeWithTag(38, is_relieve(aweme)) + protoAdapter5.encodedSizeWithTag(39, label_friend(aweme)) + protoAdapter.encodedSizeWithTag(40, sort_label(aweme));
        ProtoAdapter<Position> protoAdapter8 = Position.ADAPTER;
        int iEncodedSizeWithTag8 = iEncodedSizeWithTag7 + protoAdapter8.asRepeated().encodedSizeWithTag(41, position(aweme)) + protoAdapter8.asRepeated().encodedSizeWithTag(42, uniqid_position(aweme));
        ProtoAdapter<CommentStruct> protoAdapter9 = CommentStruct.ADAPTER;
        int iEncodedSizeWithTag9 = iEncodedSizeWithTag8 + protoAdapter9.asRepeated().encodedSizeWithTag(43, comment_list(aweme)) + protoAdapter2.encodedSizeWithTag(44, author_user_id(aweme)) + protoAdapter4.encodedSizeWithTag(45, bodydance_score(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(46, geofencing(aweme)) + protoAdapter4.encodedSizeWithTag(47, is_hash_tag(aweme)) + protoAdapter6.encodedSizeWithTag(48, is_pgcshow(aweme)) + protoAdapter.encodedSizeWithTag(49, region(aweme));
        ProtoAdapter<AwemeTextLabelModel> protoAdapter10 = AwemeTextLabelModel.ADAPTER;
        int iEncodedSizeWithTag10 = iEncodedSizeWithTag9 + protoAdapter10.asRepeated().encodedSizeWithTag(50, video_text(aweme)) + protoAdapter4.encodedSizeWithTag(51, vr_type(aweme)) + SpecialSticker.ADAPTER.encodedSizeWithTag(52, sp_sticker(aweme)) + protoAdapter.encodedSizeWithTag(53, ad_schedule(aweme)) + protoAdapter4.encodedSizeWithTag(54, collect_stat(aweme)) + protoAdapter10.asRepeated().encodedSizeWithTag(55, label_top_text(aweme)) + PromotionStruct.ADAPTER.asRepeated().encodedSizeWithTag(56, promotions(aweme)) + protoAdapter.encodedSizeWithTag(57, stickers(aweme));
        ProtoAdapter<Aweme> protoAdapter11 = Aweme.ADAPTER;
        int iEncodedSizeWithTag11 = iEncodedSizeWithTag10 + protoAdapter11.encodedSizeWithTag(58, forward_item(aweme)) + protoAdapter.encodedSizeWithTag(59, forward_comment_id(aweme)) + protoAdapter.encodedSizeWithTag(60, segment_longitudes(aweme)) + protoAdapter.encodedSizeWithTag(61, segment_latitudes(aweme)) + protoAdapter.encodedSizeWithTag(62, forward_item_id(aweme)) + protoAdapter.encodedSizeWithTag(63, group_id(aweme)) + protoAdapter.encodedSizeWithTag(64, pre_forward_id(aweme)) + protoAdapter6.encodedSizeWithTag(65, prevent_download(aweme)) + protoAdapter8.asRepeated().encodedSizeWithTag(66, nickname_position(aweme)) + protoAdapter8.asRepeated().encodedSizeWithTag(67, challenge_position(aweme)) + protoAdapter4.encodedSizeWithTag(68, item_comment_settings(aweme)) + DescendantsModel.ADAPTER.encodedSizeWithTag(69, descendants(aweme)) + protoAdapter.encodedSizeWithTag(70, raw_ad_data(aweme)) + GameInfo.ADAPTER.encodedSizeWithTag(71, game_info(aweme)) + MicroAppInfo.ADAPTER.encodedSizeWithTag(72, micro_app_info(aweme)) + protoAdapter6.encodedSizeWithTag(73, with_promotional_music(aweme)) + protoAdapter.encodedSizeWithTag(74, link_ad_data(aweme)) + XiGuaTaskStruct.ADAPTER.encodedSizeWithTag(75, xigua_task(aweme));
        ProtoAdapter<CommerceActivityStruct> protoAdapter12 = CommerceActivityStruct.ADAPTER;
        int iEncodedSizeWithTag12 = iEncodedSizeWithTag11 + protoAdapter12.encodedSizeWithTag(76, gesture_red_packet(aweme)) + protoAdapter12.encodedSizeWithTag(77, activity_pendant(aweme)) + NewFaceStickerStruct.ADAPTER.encodedSizeWithTag(78, sticker_detail(aweme)) + LongVideo.ADAPTER.asRepeated().encodedSizeWithTag(79, long_video(aweme)) + protoAdapter4.encodedSizeWithTag(80, item_duet(aweme)) + protoAdapter4.encodedSizeWithTag(81, item_react(aweme));
        ProtoAdapter<HotSearchInfo> protoAdapter13 = HotSearchInfo.ADAPTER;
        int iEncodedSizeWithTag13 = iEncodedSizeWithTag12 + protoAdapter13.encodedSizeWithTag(82, hot_info(aweme)) + protoAdapter2.encodedSizeWithTag(83, star_atlas_order_id(aweme)) + protoAdapter.encodedSizeWithTag(84, label_music_starter_text(aweme)) + protoAdapter6.encodedSizeWithTag(85, without_watermark(aweme)) + Preload.ADAPTER.encodedSizeWithTag(86, preload(aweme)) + protoAdapter.encodedSizeWithTag(87, star_recommend_tag(aweme)) + protoAdapter.encodedSizeWithTag(88, ad_order_id(aweme)) + protoAdapter.encodedSizeWithTag(89, open_platform_name(aweme)) + AwemeStarAtlas.ADAPTER.encodedSizeWithTag(90, star_atlas_info(aweme)) + protoAdapter.encodedSizeWithTag(91, desc_language(aweme)) + FloatingCardInfo.ADAPTER.encodedSizeWithTag(92, floating_card_content(aweme)) + InteractStickerStruct.ADAPTER.asRepeated().encodedSizeWithTag(93, interaction_stickers(aweme)) + OpenPlatformStruct.ADAPTER.encodedSizeWithTag(94, open_platform_info(aweme)) + protoAdapter4.encodedSizeWithTag(95, ad_link_type(aweme)) + protoAdapter4.encodedSizeWithTag(96, take_down_reason(aweme)) + protoAdapter.encodedSizeWithTag(97, take_down_desc(aweme)) + protoAdapter.encodedSizeWithTag(98, simple_promotions(aweme)) + protoAdapter.encodedSizeWithTag(99, misc_info(aweme)) + PromotionOtherInfo.ADAPTER.encodedSizeWithTag(100, promotion_other_info(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(101, origin_comment_ids(aweme)) + CommerceConfigData.ADAPTER.asRepeated().encodedSizeWithTag(102, commerce_config_data(aweme)) + CommerceStickerInfo.ADAPTER.encodedSizeWithTag(103, commerce_sticker_info(aweme)) + protoAdapter6.encodedSizeWithTag(104, enable_top_view(aweme)) + protoAdapter4.encodedSizeWithTag(105, distribute_type(aweme)) + VideoControl.ADAPTER.encodedSizeWithTag(106, video_control(aweme)) + protoAdapter4.encodedSizeWithTag(107, is_effect_designer(aweme)) + protoAdapter4.encodedSizeWithTag(108, ad_aweme_source(aweme)) + AwemeControl.ADAPTER.encodedSizeWithTag(109, aweme_control(aweme)) + protoAdapter6.encodedSizeWithTag(110, has_vs_entry(aweme)) + Anchor.ADAPTER.encodedSizeWithTag(111, anchor(aweme)) + RelationLabelNew.ADAPTER.encodedSizeWithTag(112, feed_relation_label(aweme)) + MixStruct.ADAPTER.encodedSizeWithTag(113, mix_info(aweme)) + protoAdapter.encodedSizeWithTag(114, simple_shop_seeding(aweme)) + HotListStruct.ADAPTER.encodedSizeWithTag(115, hot_list(aweme)) + AwemeCommerceStruct.ADAPTER.encodedSizeWithTag(116, commerce_info(aweme)) + AwemeNationalTask.ADAPTER.encodedSizeWithTag(117, national_task_info(aweme)) + BannerTip.ADAPTER.encodedSizeWithTag(118, banner_tip(aweme));
        ProtoAdapter<AwemeACLShare> protoAdapter14 = AwemeACLShare.ADAPTER;
        int iEncodedSizeWithTag14 = iEncodedSizeWithTag13 + protoAdapter14.encodedSizeWithTag(119, acl_info(aweme)) + AnchorInfo.ADAPTER.encodedSizeWithTag(com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE, anchor_info(aweme)) + VPAInfoStruct.ADAPTER.encodedSizeWithTag(122, vpa_info(aweme)) + LiveAwesomeSplashInfo.ADAPTER.encodedSizeWithTag(123, cny_info(aweme)) + protoAdapter6.encodedSizeWithTag(124, is_familiar(aweme)) + protoAdapter6.encodedSizeWithTag(125, need_vs_entry(aweme)) + RoomFeedCellStruct.ADAPTER.encodedSizeWithTag(126, cell_room(aweme)) + protoAdapter.encodedSizeWithTag(NitaOptAB.OPEN_ALL, live_reason(aweme)) + protoAdapter.encodedSizeWithTag(128, video_feed_tag(aweme)) + VideoMaskInfo.ADAPTER.encodedSizeWithTag(129, mask_info(aweme)) + LinkMatch.ADAPTER.encodedSizeWithTag(130, link_match(aweme)) + VideoReplyStruct.ADAPTER.encodedSizeWithTag(131, video_reply_info(aweme)) + AnchorCommonStruct.ADAPTER.asRepeated().encodedSizeWithTag(132, anchors(aweme)) + AwemeHybridLabelModel.ADAPTER.asRepeated().encodedSizeWithTag(133, hybrid_label(aweme)) + AwemeRelationRecommendModel.ADAPTER.encodedSizeWithTag(134, relation_recommend_info(aweme)) + UserProfileInitInfo.ADAPTER.encodedSizeWithTag(135, user_profile_init_info(aweme)) + protoAdapter6.encodedSizeWithTag(136, with_survey(aweme)) + protoAdapter13.encodedSizeWithTag(137, dou_discount_mix_info(aweme)) + protoAdapter14.encodedSizeWithTag(138, aweme_acl(aweme)) + AwemeActivity.ADAPTER.encodedSizeWithTag(139, activity(aweme)) + StoryGroupStruct.ADAPTER.encodedSizeWithTag(140, story_group(aweme)) + protoAdapter4.encodedSizeWithTag(141, is_story(aweme)) + VisionSearch.ADAPTER.encodedSizeWithTag(142, vs_entry(aweme)) + protoAdapter4.encodedSizeWithTag(143, item_stitch(aweme)) + CloudGameStruct.ADAPTER.encodedSizeWithTag(144, cloud_game(aweme)) + ShareTask.ADAPTER.encodedSizeWithTag(145, share_task(aweme)) + RapidRedPacketStruct.ADAPTER.encodedSizeWithTag(146, rapid_red_packet(aweme)) + protoAdapter6.encodedSizeWithTag(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, show_sticker_guide(aweme)) + protoAdapter4.encodedSizeWithTag(148, story_ttl(aweme)) + protoAdapter6.encodedSizeWithTag(149, is_horizontal(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(150, geofencing_regions(aweme)) + protoAdapter.encodedSizeWithTag(151, city(aweme)) + protoAdapter4.encodedSizeWithTag(152, follow_up_type(aweme)) + protoAdapter.encodedSizeWithTag(153, live_type(aweme)) + protoAdapter6.encodedSizeWithTag(154, hide_mix_entry(aweme)) + protoAdapter4.encodedSizeWithTag(155, media_simid(aweme)) + protoAdapter2.encodedSizeWithTag(156, media_similar_id(aweme)) + protoAdapter4.encodedSizeWithTag(157, is_text_mode(aweme)) + protoAdapter.encodedSizeWithTag(158, story_ttl_label(aweme)) + protoAdapter6.encodedSizeWithTag(159, is_first_video(aweme)) + HotSearchEntity.ADAPTER.encodedSizeWithTag(BalanceExecutionNormalLow.ID, cell_hotsearch_data(aweme)) + NearbyCircleTipStruct.ADAPTER.encodedSizeWithTag(161, nearby_circle_tip_info(aweme)) + protoAdapter4.encodedSizeWithTag(162, nearby_level(aweme)) + TcBonus.ADAPTER.encodedSizeWithTag(163, bonus(aweme)) + VisualSearch.ADAPTER.encodedSizeWithTag(164, visual_search(aweme)) + TCVideoRedPacketStruct.ADAPTER.encodedSizeWithTag(165, video_red_packet_info(aweme)) + protoAdapter4.encodedSizeWithTag(166, guide_btn_type(aweme)) + protoAdapter6.encodedSizeWithTag(167, is_in_scope(aweme)) + TC21InteractiveVideoStruct.ADAPTER.encodedSizeWithTag(168, tc21_light_up(aweme));
        ProtoAdapter<ReadingBarStruct> protoAdapter15 = ReadingBarStruct.ADAPTER;
        int iEncodedSizeWithTag15 = iEncodedSizeWithTag14 + protoAdapter15.encodedSizeWithTag(169, toutiao_reading_bar(aweme)) + VideoSafetyControl.ADAPTER.encodedSizeWithTag(170, video_safety_check_control(aweme)) + VSEpisodeStruct.ADAPTER.encodedSizeWithTag(171, variety_video(aweme)) + VSBarStruct.ADAPTER.encodedSizeWithTag(172, vs_bar(aweme)) + protoAdapter6.encodedSizeWithTag(173, is_creator(aweme));
        ProtoAdapter<XiguaRelatedBarStruct> protoAdapter16 = XiguaRelatedBarStruct.ADAPTER;
        int iEncodedSizeWithTag16 = iEncodedSizeWithTag15 + protoAdapter16.encodedSizeWithTag(174, xigua_related_bar(aweme)) + AncestorInfoStruct.ADAPTER.encodedSizeWithTag(175, ancestor_info(aweme)) + FamiliarActivityStruct.ADAPTER.encodedSizeWithTag(176, familiar_activity(aweme));
        ProtoAdapter<EffectGuideStruct> protoAdapter17 = EffectGuideStruct.ADAPTER;
        int iEncodedSizeWithTag17 = iEncodedSizeWithTag16 + protoAdapter17.encodedSizeWithTag(179, effect_guide(aweme));
        ProtoAdapter<ImageUrlStruct> protoAdapter18 = ImageUrlStruct.ADAPTER;
        int iEncodedSizeWithTag18 = iEncodedSizeWithTag17 + protoAdapter18.asRepeated().encodedSizeWithTag(180, images(aweme)) + PoiBizStruct.ADAPTER.encodedSizeWithTag(181, poi_biz(aweme)) + protoAdapter6.encodedSizeWithTag(182, need_mark_friend(aweme)) + QuestionnaireStruct.ADAPTER.encodedSizeWithTag(183, questionnaire(aweme)) + protoAdapter4.encodedSizeWithTag(184, horizontal_type(aweme)) + FakeHorizontalStruct.ADAPTER.encodedSizeWithTag(185, fake_horizontal_info(aweme)) + protoAdapter.encodedSizeWithTag(186, duet_origin_item_id(aweme)) + protoAdapter.encodedSizeWithTag(187, guide_btn_text(aweme)) + protoAdapter6.encodedSizeWithTag(188, is_karaoke(aweme)) + RelatedSearchBarStruct.ADAPTER.encodedSizeWithTag(189, related_search_bar(aweme)) + AwemeLiteStruct.ADAPTER.encodedSizeWithTag(com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE, lite_info(aweme)) + ImpressionStruct.ADAPTER.encodedSizeWithTag(191, impression_data(aweme)) + protoAdapter.encodedSizeWithTag(193, guide_btn_schema(aweme)) + protoAdapter.encodedSizeWithTag(194, guide_btn_config(aweme)) + protoAdapter6.encodedSizeWithTag(195, is_force_placed(aweme)) + SeriesStructV2.ADAPTER.encodedSizeWithTag(196, series_info(aweme)) + protoAdapter4.encodedSizeWithTag(197, story_source_type(aweme)) + protoAdapter.encodedSizeWithTag(198, share_from(aweme)) + protoAdapter4.encodedSizeWithTag(199, item_share(aweme)) + CircleTipStruct.ADAPTER.encodedSizeWithTag(CameraPositionSearchWaitTime.DEFAULT, circle_info(aweme)) + protoAdapter4.encodedSizeWithTag(201, is_meteor(aweme)) + protoAdapter4.encodedSizeWithTag(202, has_viewed(aweme)) + GrootBottomBarInfo.ADAPTER.encodedSizeWithTag(203, groot_bottom_bar_info(aweme)) + RecommendTemplateStruct.ADAPTER.encodedSizeWithTag(204, recommend_template(aweme)) + ShowFollowButton.ADAPTER.encodedSizeWithTag(205, show_follow_button(aweme)) + protoAdapter.encodedSizeWithTag(206, geohash(aweme)) + protoAdapter.encodedSizeWithTag(207, digg_btn_type(aweme)) + protoAdapter.encodedSizeWithTag(208, quick_comment_type(aweme)) + protoAdapter.encodedSizeWithTag(209, libfinsert_task_id(aweme)) + PoiFootprintStruct.ADAPTER.encodedSizeWithTag(210, poi_footprint_info(aweme)) + protoAdapter4.encodedSizeWithTag(211, vs_distribute_type(aweme)) + protoAdapter.encodedSizeWithTag(212, story_section_id(aweme)) + FeedDiversitySurvey.ADAPTER.encodedSizeWithTag(213, feed_diversity_survey(aweme)) + protoAdapter6.encodedSizeWithTag(215, show_social_tag_arraw(aweme)) + RelatedRecom.ADAPTER.encodedSizeWithTag(216, related_recom(aweme));
        ProtoAdapter<GuideBtnStruct> protoAdapter19 = GuideBtnStruct.ADAPTER;
        int iEncodedSizeWithTag19 = iEncodedSizeWithTag18 + protoAdapter19.encodedSizeWithTag(217, guide_btn(aweme)) + SuggestWords.ADAPTER.encodedSizeWithTag(218, suggest_words(aweme)) + SocialTagStruct.ADAPTER.asRepeated().encodedSizeWithTag(219, social_tag_list(aweme)) + protoAdapter.encodedSizeWithTag(220, item_pitaya_param(aweme)) + protoAdapter11.encodedSizeWithTag(221, shared_item(aweme)) + protoAdapter.encodedSizeWithTag(222, boost_history_id(aweme)) + protoAdapter11.encodedSizeWithTag(223, duet_origin_item(aweme)) + protoAdapter6.encodedSizeWithTag(224, duet_aggregate_in_music_tab(aweme)) + protoAdapter6.encodedSizeWithTag(225, is_duet_sing(aweme)) + protoAdapter.encodedSizeWithTag(226, fullscreen_strategy(aweme)) + CommentPermissionInfo.ADAPTER.encodedSizeWithTag(227, comment_permission_info(aweme)) + protoAdapter.encodedSizeWithTag(228, web_raw_data(aweme)) + protoAdapter4.encodedSizeWithTag(229, no_selected_music(aweme)) + protoAdapter.encodedSizeWithTag(230, addic_info(aweme)) + protoAdapter18.asRepeated().encodedSizeWithTag(231, original_images(aweme)) + LiveFeedbackCard.ADAPTER.encodedSizeWithTag(232, live_feedback_card(aweme)) + StandardBarInfoStruct.ADAPTER.asRepeated().encodedSizeWithTag(233, standard_bar_info_list(aweme)) + protoAdapter4.encodedSizeWithTag(234, is_multi_content(aweme)) + protoAdapter4.encodedSizeWithTag(235, category_da(aweme)) + NearbyBubbleStruct.ADAPTER.encodedSizeWithTag(236, nearby_tab_bubble(aweme)) + protoAdapter6.encodedSizeWithTag(237, show_music_collect_button(aweme)) + FeedEventCardInfo.ADAPTER.encodedSizeWithTag(238, feed_event_card_info(aweme)) + protoAdapter.encodedSizeWithTag(239, extra_info(aweme)) + ImageGearedStruct.ADAPTER.asRepeated().encodedSizeWithTag(ReportExperiment.MASK_REPORT, img_bitrate(aweme)) + protoAdapter.encodedSizeWithTag(241, music_display_mapping_title(aweme)) + AdmireAuth.ADAPTER.encodedSizeWithTag(242, admire_auth(aweme)) + protoAdapter.encodedSizeWithTag(243, press_panel_info(aweme)) + RelevantLive.ADAPTER.encodedSizeWithTag(244, relevant_live(aweme)) + protoAdapter4.encodedSizeWithTag(245, external_video_type(aweme)) + DiggLottie.ADAPTER.encodedSizeWithTag(246, digg_lottie(aweme)) + RelatedMusicAnchorStruct.ADAPTER.encodedSizeWithTag(247, related_music_anchor(aweme)) + ImageAlbumMusicInfo.ADAPTER.encodedSizeWithTag(248, image_album_music_info(aweme)) + VideoTagStruct.ADAPTER.asRepeated().encodedSizeWithTag(249, video_tag(aweme)) + protoAdapter4.encodedSizeWithTag(250, recall_type(aweme)) + KnowledgeBar.ADAPTER.encodedSizeWithTag(251, knowledge_bar(aweme)) + protoAdapter15.encodedSizeWithTag(252, comment_toutiao_reading_bar(aweme)) + ItemProductRelatedInfoStruct.ADAPTER.encodedSizeWithTag(253, item_product_related_info(aweme)) + HotCommentStruct.ADAPTER.encodedSizeWithTag(254, hot_comment(aweme)) + protoAdapter4.asRepeated().encodedSizeWithTag(255, music_guidance_tag_list(aweme)) + protoAdapter16.encodedSizeWithTag(256, comment_xigua_related_bar(aweme)) + protoAdapter4.encodedSizeWithTag(257, story_ttl_minute(aweme)) + ChapterInfo.ADAPTER.asRepeated().encodedSizeWithTag(258, chapter_list(aweme)) + protoAdapter6.encodedSizeWithTag(259, is_study_content(aweme)) + FromNearbyBarStruct.ADAPTER.encodedSizeWithTag(260, from_nearby_bar(aweme)) + OriginalAudioStruct.ADAPTER.encodedSizeWithTag(261, original_audio(aweme)) + protoAdapter2.encodedSizeWithTag(262, user_digged_emoji(aweme)) + FeedComponentCtrl.ADAPTER.encodedSizeWithTag(263, feed_component_crtl(aweme)) + DiaryStruct.ADAPTER.encodedSizeWithTag(264, video_diary_info(aweme)) + FeedComponentHideCtrl.ADAPTER.encodedSizeWithTag(265, feed_component_hide_ctrl(aweme)) + protoAdapter.encodedSizeWithTag(266, component_info(aweme)) + DislikeDynamicReasonList.ADAPTER.encodedSizeWithTag(277, dislike_reason_list(aweme)) + VideoNodeInfoStruct.ADAPTER.encodedSizeWithTag(278, video_node_info(aweme)) + protoAdapter.encodedSizeWithTag(279, ip_attribution(aweme)) + protoAdapter.encodedSizeWithTag(280, xigua_extra_info(aweme)) + protoAdapter6.encodedSizeWithTag(281, is_origin_text(aweme)) + CooperationInfoStruct.ADAPTER.encodedSizeWithTag(282, cooperation_info(aweme)) + protoAdapter4.encodedSizeWithTag(283, show_collect_hint(aweme)) + FeedCommentConfigStruct.ADAPTER.encodedSizeWithTag(284, feed_comment_config(aweme)) + RecommendReasonData.ADAPTER.encodedSizeWithTag(285, recommend_reason_data(aweme)) + protoAdapter6.encodedSizeWithTag(286, is_image_beat(aweme)) + MusicPromoteCommentAnchorStruct.ADAPTER.encodedSizeWithTag(287, music_promote_comment_anchor(aweme)) + RelatedVideoStruct.ADAPTER.encodedSizeWithTag(288, related_video(aweme)) + AddicStruct.ADAPTER.encodedSizeWithTag(289, addic_data(aweme)) + CFGroupStruct.ADAPTER.encodedSizeWithTag(290, cf_group(aweme)) + protoAdapter4.encodedSizeWithTag(291, cf_item_type(aweme)) + DislikeDimensionStruct.ADAPTER.asRepeated().encodedSizeWithTag(292, dislike_dimension_list(aweme)) + PhotoSearchEntrance.ADAPTER.encodedSizeWithTag(293, photo_search_entrance(aweme)) + protoAdapter2.encodedSizeWithTag(294, listen_video_status(aweme)) + DanmakuControlStruct.ADAPTER.encodedSizeWithTag(295, danmaku_control(aweme)) + protoAdapter11.asRepeated().encodedSizeWithTag(296, ad_candidates(aweme)) + protoAdapter6.encodedSizeWithTag(297, is_life_item(aweme)) + protoAdapter.encodedSizeWithTag(298, main_arch_common(aweme)) + LVideoBriefStruct.ADAPTER.encodedSizeWithTag(299, lvideo_brief(aweme)) + FollowUnreadStuct.ADAPTER.encodedSizeWithTag(300, follow_unread_entrance(aweme)) + protoAdapter.encodedSizeWithTag(301, component_info_v2(aweme)) + protoAdapter.encodedSizeWithTag(302, common_bar_info(aweme)) + protoAdapter6.encodedSizeWithTag(303, fast_comment(aweme)) + ItemWarnNotificationStruct.ADAPTER.encodedSizeWithTag(304, item_warn_notification(aweme)) + protoAdapter.encodedSizeWithTag(305, preview_title(aweme)) + protoAdapter4.encodedSizeWithTag(306, preview_video_status(aweme)) + protoAdapter4.encodedSizeWithTag(307, has_related_rec(aweme)) + protoAdapter4.encodedSizeWithTag(308, now_post_type(aweme)) + NowPostInfo.ADAPTER.encodedSizeWithTag(309, now_post_info(aweme)) + JumpTabInfoStruct.ADAPTER.asRepeated().encodedSizeWithTag(310, jump_tab_info_list(aweme)) + ShareRiskWarningStruct.ADAPTER.encodedSizeWithTag(311, share_risk_warning(aweme)) + RemindIconStruct.ADAPTER.encodedSizeWithTag(312, remind_icon(aweme)) + GuideSceneInfo.ADAPTER.encodedSizeWithTag(313, guide_scene_info(aweme)) + ClipPagingStruct.ADAPTER.encodedSizeWithTag(314, clip_paging(aweme)) + AnimatedImageStruct.ADAPTER.encodedSizeWithTag(315, animated_image_info(aweme)) + VSearchTagStruct.ADAPTER.encodedSizeWithTag(316, vtag_search(aweme)) + YummeStatisticsStruct.ADAPTER.encodedSizeWithTag(317, yumme_statistics_info(aweme)) + protoAdapter4.encodedSizeWithTag(318, item_mask_status(aweme)) + protoAdapter6.encodedSizeWithTag(319, show_mix_collect_hint(aweme)) + PushPermissionButtonStruct.ADAPTER.encodedSizeWithTag(320, push_permission_button(aweme)) + protoAdapter2.encodedSizeWithTag(321, author_mask_tag(aweme)) + protoAdapter4.encodedSizeWithTag(322, user_cert_label(aweme)) + SeriesItemPaidInfoStruct.ADAPTER.encodedSizeWithTag(323, series_paid_info(aweme)) + protoAdapter6.encodedSizeWithTag(324, from_placer_insert(aweme));
        ProtoAdapter<CommerceLabelStruct> protoAdapter20 = CommerceLabelStruct.ADAPTER;
        int iEncodedSizeWithTag20 = iEncodedSizeWithTag19 + protoAdapter20.asRepeated().encodedSizeWithTag(325, commerce_top_labels(aweme)) + protoAdapter20.encodedSizeWithTag(326, commerce_below_label(aweme)) + LightWeightSurveyInfo.ADAPTER.encodedSizeWithTag(327, light_weight_survey_info(aweme)) + BookBarStruct.ADAPTER.encodedSizeWithTag(328, book_bar(aweme)) + protoAdapter4.encodedSizeWithTag(329, user_recommend_status(aweme)) + protoAdapter6.encodedSizeWithTag(330, is_share_post(aweme)) + protoAdapter.encodedSizeWithTag(331, highlights_content_id(aweme)) + protoAdapter4.encodedSizeWithTag(332, is_new_text_mode(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(333, related_suggest_word(aweme)) + SelectAiBarInfo.ADAPTER.encodedSizeWithTag(334, select_ai_bar(aweme)) + protoAdapter4.encodedSizeWithTag(335, select_anchor_expanded_content(aweme)) + DouyinPCHighlight.ADAPTER.encodedSizeWithTag(336, douyin_p_c_highlight(aweme)) + CoverImprData.ADAPTER.encodedSizeWithTag(337, cover_impr_data(aweme)) + protoAdapter4.encodedSizeWithTag(338, is_dynamic_template(aweme)) + protoAdapter.encodedSizeWithTag(339, dynamic_template_transition_path(aweme)) + protoAdapter6.encodedSizeWithTag(340, is_music_backup(aweme)) + protoAdapter4.encodedSizeWithTag(343, douplus_user_type(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(341, interest_points(aweme)) + protoAdapter.encodedSizeWithTag(342, web_operation_info(aweme)) + protoAdapter2.encodedSizeWithTag(344, caption_template_id(aweme)) + protoAdapter.encodedSizeWithTag(345, ai_memory_info(aweme)) + WebSelectInfoStruct.ADAPTER.encodedSizeWithTag(346, web_select_info(aweme)) + FollowShootClipInfo.ADAPTER.encodedSizeWithTag(347, follow_shoot_clip_info(aweme)) + EntertainmentVideoPaidWay.ADAPTER.encodedSizeWithTag(365, entertainment_video_paid_way(aweme)) + DebugLabel.ADAPTER.encodedSizeWithTag(366, debug_label(aweme)) + ClaInfo.ADAPTER.encodedSizeWithTag(367, cla_info(aweme)) + protoAdapter4.encodedSizeWithTag(368, is_live_photo(aweme)) + SeriesUgTaskStruct.ADAPTER.encodedSizeWithTag(369, series_ug_task(aweme)) + protoAdapter.encodedSizeWithTag(370, entertainment_recommend_info(aweme)) + EntVideoDetailStruct.ADAPTER.encodedSizeWithTag(371, ent_video_detail(aweme)) + PauseModalInfo.ADAPTER.encodedSizeWithTag(373, pause_modal_info(aweme)) + ImMsgPost.ADAPTER.encodedSizeWithTag(374, im_msg_post(aweme)) + VideoInsertionAdConfig.ADAPTER.encodedSizeWithTag(377, insertion_ad_config(aweme)) + SeriesBasicInfo.ADAPTER.encodedSizeWithTag(378, series_basic_info(aweme)) + HangoutTagInfo.ADAPTER.encodedSizeWithTag(379, wanna_tag(aweme)) + RelatedCollectsInfoStruct.ADAPTER.encodedSizeWithTag(380, related_collects_info(aweme)) + protoAdapter4.encodedSizeWithTag(381, has_business_prop(aweme)) + RelatedXiguaGuideStruct.ADAPTER.encodedSizeWithTag(382, related_xigua_guide(aweme)) + ImageCommentStruct.ADAPTER.encodedSizeWithTag(383, image_comment(aweme)) + PreAggregationStruct.ADAPTER.encodedSizeWithTag(384, pre_aggregation_info(aweme)) + VisualSearchStructV3.ADAPTER.encodedSizeWithTag(385, visual_search_info(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(386, tts_id_list(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(387, ref_tts_id_list(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(388, voice_modify_id_list(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(389, ref_voice_modify_id_list(aweme)) + protoAdapter.encodedSizeWithTag(390, authentication_token(aweme)) + AwemeListenStruct.ADAPTER.encodedSizeWithTag(391, aweme_listen_struct(aweme)) + ArticleInfoStruct.ADAPTER.encodedSizeWithTag(392, article_info(aweme)) + protoAdapter6.encodedSizeWithTag(393, is_item_rounded_corner(aweme)) + protoAdapter4.encodedSizeWithTag(394, shoot_camera_source(aweme)) + RelatedVideoExtraStruct.ADAPTER.encodedSizeWithTag(395, related_video_extra(aweme)) + VideoGameDataChannelConfigStruct.ADAPTER.encodedSizeWithTag(396, video_game_data_channel_config(aweme)) + PoiDcardStruct.ADAPTER.encodedSizeWithTag(397, poi_dcard_struct(aweme)) + protoAdapter4.encodedSizeWithTag(398, has_ecom_goods_card(aweme)) + DislikeStructOpt.ADAPTER.asRepeated().encodedSizeWithTag(399, dislike_dimension_list_v2(aweme)) + FallCardStruct.ADAPTER.encodedSizeWithTag(400, fall_card_struct(aweme)) + AwemeAnchorListStruct.ADAPTER.encodedSizeWithTag(401, anchor_list(aweme)) + protoAdapter.encodedSizeWithTag(402, eco_system_question(aweme)) + EcoSystemSurveyInfo.ADAPTER.encodedSizeWithTag(403, eco_system_survey_info(aweme)) + protoAdapter.encodedSizeWithTag(404, link_digg_data(aweme)) + HotsoonInfoAweme.ADAPTER.encodedSizeWithTag(405, hotsoon_info_aweme(aweme)) + protoAdapter19.encodedSizeWithTag(406, guide_btn_dump(aweme)) + ImageRelatedCardStruct.ADAPTER.encodedSizeWithTag(407, image_related_card(aweme)) + DistributeCircleStruct.ADAPTER.encodedSizeWithTag(408, distribute_circle(aweme)) + protoAdapter.encodedSizeWithTag(409, video_ecom_product_info(aweme)) + ProtoAdapter.DOUBLE.encodedSizeWithTag(410, low_active_recommend_share_score_rate(aweme)) + AuthorAbInfoStruct.ADAPTER.encodedSizeWithTag(411, author_ab_info(aweme)) + IMShareStruct.ADAPTER.encodedSizeWithTag(412, im_share(aweme)) + protoAdapter.encodedSizeWithTag(413, ecom_video_business_params(aweme)) + CommentWordsRecommendStruct.ADAPTER.encodedSizeWithTag(414, comment_words_recommend(aweme)) + protoAdapter17.encodedSizeWithTag(415, effect_guide_v2(aweme)) + protoAdapter4.encodedSizeWithTag(416, is_gov_media_feed_component_ctrl(aweme)) + protoAdapter4.encodedSizeWithTag(417, image_crop_ctrl(aweme)) + YummeRecReason.ADAPTER.asRepeated().encodedSizeWithTag(418, yumme_recreason(aweme)) + protoAdapter4.encodedSizeWithTag(419, is_high_share_rate_feed(aweme)) + protoAdapter6.encodedSizeWithTag(420, is_slides(aweme)) + protoAdapter4.encodedSizeWithTag(421, is_slides_beat(aweme)) + protoAdapter4.asRepeated().encodedSizeWithTag(422, slides_music_beats(aweme)) + SpecialImageStruct.ADAPTER.encodedSizeWithTag(423, special_image_info(aweme)) + protoAdapter4.encodedSizeWithTag(424, media_type(aweme)) + YummeMixInfo.ADAPTER.encodedSizeWithTag(425, yumme_mix_info(aweme)) + ItemSmartEmojiStruct.ADAPTER.asRepeated().encodedSizeWithTag(426, reply_smart_emojis(aweme)) + protoAdapter.encodedSizeWithTag(427, host_raw_data(aweme)) + protoAdapter6.encodedSizeWithTag(428, is_host(aweme)) + protoAdapter.encodedSizeWithTag(429, item_expand_data(aweme)) + protoAdapter6.encodedSizeWithTag(430, dark_watermark_effect(aweme)) + ChanFeedVideoStruct.ADAPTER.encodedSizeWithTag(431, chan_feed_video(aweme)) + protoAdapter2.encodedSizeWithTag(432, activity_video_type(aweme)) + LiveAppointmentDetail.ADAPTER.encodedSizeWithTag(433, live_appointment_info(aweme)) + AwemeAigcStruct.ADAPTER.encodedSizeWithTag(434, aigc_info(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(435, create_scale_type(aweme)) + protoAdapter4.encodedSizeWithTag(436, is_im_shared_uid_rec(aweme)) + protoAdapter2.asRepeated().encodedSizeWithTag(437, im_shared_uid_list(aweme)) + protoAdapter.encodedSizeWithTag(438, raw_comment_data(aweme)) + protoAdapter6.encodedSizeWithTag(439, is_image_beat_loop(aweme)) + protoAdapter6.encodedSizeWithTag(440, enable_affinity_fast_comment(aweme)) + protoAdapter.encodedSizeWithTag(441, collect_wait2see_btn_text(aweme)) + EcomVideoBizInfo.ADAPTER.encodedSizeWithTag(442, ecom_video_info(aweme)) + WatchLaterInfoStruct.ADAPTER.encodedSizeWithTag(443, watch_later_info(aweme)) + com.ss.ugc.aweme.PlayProgressStruct.ADAPTER.encodedSizeWithTag(444, play_progress(aweme)) + protoAdapter6.encodedSizeWithTag(445, is_chime_video(aweme)) + protoAdapter.encodedSizeWithTag(446, chime_info(aweme)) + VideoInteractInfo.ADAPTER.encodedSizeWithTag(447, video_interact_info(aweme)) + protoAdapter6.encodedSizeWithTag(448, guide_btn_can_share_to_group(aweme)) + protoAdapter4.encodedSizeWithTag(449, feed_label_show(aweme)) + protoAdapter4.encodedSizeWithTag(450, feed_button_show(aweme)) + protoAdapter.encodedSizeWithTag(451, video_ecom_search_card_info(aweme)) + UniversalFeedPopSurveyInfo.ADAPTER.encodedSizeWithTag(452, universal_feed_pop_survey_info(aweme)) + EnterpriseImStruct.ADAPTER.encodedSizeWithTag(453, enterprise_im_info(aweme)) + SelectEpisodeButtonStruct.ADAPTER.encodedSizeWithTag(454, select_episode_button(aweme)) + protoAdapter.encodedSizeWithTag(455, favour_rp_no(aweme)) + NearbyVideoAttribute.ADAPTER.encodedSizeWithTag(456, nearby_video_attribute(aweme)) + ContentChargeStruct.ADAPTER.encodedSizeWithTag(457, charge_info(aweme)) + EntertainmentProductStruct.ADAPTER.encodedSizeWithTag(458, entertainment_product_info(aweme)) + protoAdapter.encodedSizeWithTag(459, caption(aweme)) + protoAdapter.encodedSizeWithTag(460, item_title(aweme)) + ChanFeedLiveStruct.ADAPTER.encodedSizeWithTag(461, chan_feed_live(aweme)) + protoAdapter.encodedSizeWithTag(462, flash_mob_speak_id(aweme)) + protoAdapter6.encodedSizeWithTag(463, is_use_music(aweme)) + protoAdapter4.encodedSizeWithTag(464, is_share_btn_recall(aweme)) + protoAdapter4.encodedSizeWithTag(465, share_btn_recall_type(aweme)) + protoAdapter.encodedSizeWithTag(466, share_rec_extra(aweme)) + CrowdPayControllerInfo.ADAPTER.encodedSizeWithTag(467, crowd_pay_controller_info(aweme)) + protoAdapter2.encodedSizeWithTag(468, original(aweme)) + FastReplyData.ADAPTER.encodedSizeWithTag(469, fast_reply_data(aweme)) + FeedFlowControllerInfo.ADAPTER.encodedSizeWithTag(470, feed_flow_controller_info(aweme)) + protoAdapter4.encodedSizeWithTag(471, chapter_type(aweme)) + ChanFeedExtraStruct.ADAPTER.encodedSizeWithTag(472, chan_feed_extra(aweme)) + protoAdapter4.encodedSizeWithTag(473, publish_way(aweme)) + protoAdapter4.encodedSizeWithTag(474, search_hashtag_line_breaking(aweme)) + RecWordStruct.ADAPTER.encodedSizeWithTag(475, rec_word_struct(aweme)) + protoAdapter.encodedSizeWithTag(476, cf_text_notes(aweme)) + protoAdapter2.encodedSizeWithTag(477, cf_text_ttl(aweme)) + XiGuaBaseInfo.ADAPTER.encodedSizeWithTag(478, xigua_base_info(aweme)) + protoAdapter6.encodedSizeWithTag(479, is_auto_play(aweme)) + protoAdapter6.encodedSizeWithTag(480, mark_largely_following(aweme)) + MusicCardInfo.ADAPTER.encodedSizeWithTag(481, music_card_info(aweme)) + protoAdapter2.encodedSizeWithTag(482, multi_images_auto_play_state(aweme)) + GeneralLabelStruct.ADAPTER.encodedSizeWithTag(483, general_label(aweme)) + protoAdapter4.encodedSizeWithTag(484, chapter_gen_type(aweme)) + protoAdapter.encodedSizeWithTag(485, comment_common_data(aweme)) + FriendRecommendInfoStruct.ADAPTER.encodedSizeWithTag(486, friend_recommend_info(aweme)) + WannaInterButtonStruct.ADAPTER.encodedSizeWithTag(487, wanna_inter_button(aweme)) + protoAdapter6.encodedSizeWithTag(488, is_avoid_gold_pendant(aweme)) + AdChargeConfig.ADAPTER.encodedSizeWithTag(489, ad_charge_config(aweme)) + protoAdapter6.encodedSizeWithTag(490, is_recent_friend_item(aweme)) + protoAdapter7.asRepeated().encodedSizeWithTag(491, relation_labels(aweme)) + protoAdapter.encodedSizeWithTag(492, resp_from(aweme)) + ImageInsCreationInfo.ADAPTER.encodedSizeWithTag(493, image_ins_creation_info(aweme)) + protoAdapter6.encodedSizeWithTag(494, enable_comment_sticker_rec(aweme)) + protoAdapter4.encodedSizeWithTag(495, incentive_item_type(aweme)) + protoAdapter4.encodedSizeWithTag(496, has_image_sticker(aweme)) + WatchLaterRecommendTipsStruct.ADAPTER.encodedSizeWithTag(497, watch_later_recommend_tips(aweme)) + protoAdapter11.encodedSizeWithTag(498, convert_aweme(aweme)) + protoAdapter4.encodedSizeWithTag(499, video_share_edit_status(aweme)) + protoAdapter4.encodedSizeWithTag(LivePhotoEditExperiments.DEFAULT, has_image_template(aweme)) + TrendsInfo.ADAPTER.asRepeated().encodedSizeWithTag(501, trends_infos(aweme)) + UnifiedMusicGroupStruct.ADAPTER.encodedSizeWithTag(502, unified_music_group(aweme)) + protoAdapter5.encodedSizeWithTag(503, medium_ai_cover_small(aweme)) + protoAdapter6.encodedSizeWithTag(com.vivo.push.BuildConfig.VERSION_CODE, hit_n1_strategy(aweme)) + protoAdapter6.encodedSizeWithTag(999, is_set_bff_val(aweme)) + InteractBarStruct.ADAPTER.encodedSizeWithTag(1000, interact_bar(aweme)) + protoAdapter4.encodedSizeWithTag(1001, is_24_story(aweme)) + IMShortcutShareInfo.ADAPTER.encodedSizeWithTag(1002, im_shortcut_share_info(aweme)) + RecommendChapterInfo.ADAPTER.encodedSizeWithTag(1003, recommend_chapter_info(aweme)) + protoAdapter.encodedSizeWithTag(1004, chapter_abstract(aweme)) + protoAdapter4.encodedSizeWithTag(1005, chapter_review_status(aweme)) + protoAdapter.asRepeated().encodedSizeWithTag(1006, share_rank_sec_uid_list(aweme)) + LVideoAdChargeInfo.ADAPTER.encodedSizeWithTag(1007, lvideo_ad_charge_config(aweme)) + AdChargePassiveUnlockConfig.ADAPTER.encodedSizeWithTag(1008, ad_charge_passive_unlock_config(aweme)) + CommonBtnStruct.ADAPTER.encodedSizeWithTag(1009, common_button(aweme)) + protoAdapter4.encodedSizeWithTag(1010, is_friend_panel(aweme)) + LifeAnchorShowExtra.ADAPTER.encodedSizeWithTag(1011, life_anchor_show_extra(aweme));
        ProtoAdapter<HotspotAnchorStruct> protoAdapter21 = HotspotAnchorStruct.ADAPTER;
        return iEncodedSizeWithTag20 + protoAdapter21.encodedSizeWithTag(1012, hotspot_comment_entrance(aweme)) + protoAdapter4.encodedSizeWithTag(1013, friend_interaction(aweme)) + protoAdapter4.encodedSizeWithTag(1014, ai_clone_switch(aweme)) + protoAdapter4.encodedSizeWithTag(1015, image_item_quality_level(aweme)) + NovelCommentBarInfo.ADAPTER.encodedSizeWithTag(1016, novel_comment_bar_info(aweme)) + ItemEpisodeInfo.ADAPTER.encodedSizeWithTag(1017, item_episode_info(aweme)) + InteractCardStruct.ADAPTER.encodedSizeWithTag(1018, interact_card(aweme)) + EntertainmentUIConfig.ADAPTER.encodedSizeWithTag(1019, entertainment_ui_config(aweme)) + ItemEntVIPChargeInfo.ADAPTER.encodedSizeWithTag(1020, ent_vip_charge_info(aweme)) + ItemEntRightInfo.ADAPTER.encodedSizeWithTag(1021, ent_right_info(aweme)) + protoAdapter4.encodedSizeWithTag(1022, cert_label_style(aweme)) + protoAdapter.encodedSizeWithTag(1023, smart_emoji_extra(aweme)) + protoAdapter4.encodedSizeWithTag(1024, pc_guide_channel_id(aweme)) + ChapterBarColorInfo.ADAPTER.asRepeated().encodedSizeWithTag(1025, chapter_bar_color(aweme)) + LifePoiCommentTopBarStruct.ADAPTER.encodedSizeWithTag(1026, life_comment_top_bar_info(aweme)) + protoAdapter11.encodedSizeWithTag(1027, share_post_origin_item(aweme)) + protoAdapter9.encodedSizeWithTag(1028, share_post_origin_comment(aweme)) + SharePostInfo.ADAPTER.encodedSizeWithTag(1029, share_post_info(aweme)) + CommonAnchorStruct.ADAPTER.encodedSizeWithTag(1030, common_anchor(aweme)) + ItemPreAccessChargeInfo.ADAPTER.encodedSizeWithTag(1031, pre_access_charge_info(aweme)) + protoAdapter6.encodedSizeWithTag(1032, hide_recommend_reason(aweme)) + protoAdapter4.encodedSizeWithTag(1033, flash_mob_trends(aweme)) + protoAdapter4.encodedSizeWithTag(1034, has_trends(aweme)) + EntertainmentLogExtraStruct.ADAPTER.encodedSizeWithTag(1035, ent_log_extra(aweme)) + protoAdapter.encodedSizeWithTag(1036, triangle_share_list_rank_map(aweme)) + protoAdapter21.encodedSizeWithTag(1037, hotspot_latest_progress_entrance(aweme)) + SeriesHighlight.ADAPTER.encodedSizeWithTag(1038, series_highlight(aweme)) + protoAdapter.encodedSizeWithTag(1039, aweme_type_tags(aweme)) + protoAdapter.encodedSizeWithTag(1040, origin_duet_resource_uri(aweme)) + GrantByStrategyConfig.ADAPTER.encodedSizeWithTag(1041, grant_by_strategy_config(aweme)) + protoAdapter6.encodedSizeWithTag(1042, show_add_mate_btn(aweme)) + DouyinSelectRelatedStruct.ADAPTER.encodedSizeWithTag(1043, douyin_select_related_struct(aweme)) + SicilyCommentBar.ADAPTER.encodedSizeWithTag(1044, sicily_comment_bar(aweme)) + protoAdapter6.encodedSizeWithTag(1045, can_cache_to_local(aweme)) + protoAdapter4.encodedSizeWithTag(1046, comment_protection_mode(aweme)) + TrendsMusicInfo.ADAPTER.encodedSizeWithTag(1047, trends_top_music(aweme)) + MvInfo.ADAPTER.asRepeated().encodedSizeWithTag(1048, mv_info(aweme)) + PublishPlusAlienation.ADAPTER.encodedSizeWithTag(1049, publish_plus_alienation(aweme)) + protoAdapter6.encodedSizeWithTag(1050, recommend_mate(aweme)) + LynxCardStruct.ADAPTER.encodedSizeWithTag(1051, lynx_card_struct(aweme)) + protoAdapter4.encodedSizeWithTag(1052, original_anchor_type(aweme)) + GofeedBizStruct.ADAPTER.encodedSizeWithTag(1053, gofeed_biz_fields(aweme)) + GameTagSetStruct.ADAPTER.encodedSizeWithTag(1054, game_tag_info(aweme)) + MusicEditButton.ADAPTER.encodedSizeWithTag(1055, music_edit_button(aweme)) + ComponentControlInfo.ADAPTER.encodedSizeWithTag(1056, component_control(aweme)) + protoAdapter.encodedSizeWithTag(1057, effect_social_data(aweme)) + protoAdapter.encodedSizeWithTag(1058, channel_track_param(aweme)) + protoAdapter4.encodedSizeWithTag(1059, disable_comment_chunk(aweme)) + protoAdapter4.encodedSizeWithTag(1060, test_for_breaker(aweme)) + protoAdapter.encodedSizeWithTag(1061, test_for_breaker_str(aweme)) + FriendInteractionInfoStruct.ADAPTER.encodedSizeWithTag(1062, interactive_info(aweme)) + SeriesMaterialInfo.ADAPTER.encodedSizeWithTag(1063, series_material_info(aweme)) + SeriesPlayDetailInfo.ADAPTER.encodedSizeWithTag(1064, series_play_info(aweme)) + protoAdapter6.encodedSizeWithTag(1065, avoid_feed_pendant(aweme)) + protoAdapter.encodedSizeWithTag(1066, trends_event_track(aweme)) + protoAdapter4.encodedSizeWithTag(1067, cf_can_comment(aweme)) + protoAdapter4.encodedSizeWithTag(1068, is_new_share(aweme)) + protoAdapter.encodedSizeWithTag(1069, shoot_way(aweme)) + EntPaidTouchPointInfo.ADAPTER.encodedSizeWithTag(1070, ent_paid_touch_point_info(aweme)) + SelectModelCoverStruct.ADAPTER.encodedSizeWithTag(1071, select_model_cover(aweme)) + protoAdapter.encodedSizeWithTag(1072, live_sort_info(aweme)) + RelatedVideoInfo.ADAPTER.encodedSizeWithTag(1073, related_video_info(aweme)) + protoAdapter4.encodedSizeWithTag(1074, is_stranger_story(aweme)) + ChapterData.ADAPTER.encodedSizeWithTag(1075, chapter_data(aweme)) + TcrMatchSeriesInfo.ADAPTER.encodedSizeWithTag(1076, tcr_match_series_info(aweme)) + AiSearchStruct.ADAPTER.encodedSizeWithTag(1077, ai_search_struct(aweme)) + protoAdapter.encodedSizeWithTag(1078, follow_material_info(aweme)) + SelectUGBarInfo.ADAPTER.encodedSizeWithTag(1079, select_ug_bar(aweme)) + protoAdapter4.encodedSizeWithTag(1080, is_avatar_live(aweme)) + protoAdapter.encodedSizeWithTag(1081, avatar_info(aweme)) + SicilyCarouselBarInfoStruct.ADAPTER.encodedSizeWithTag(1082, sicily_carousel_bar_info(aweme)) + EcomNonCartComponentStruct.ADAPTER.encodedSizeWithTag(1083, ecom_non_cart_component_struct(aweme)) + protoAdapter4.encodedSizeWithTag(1084, entertainment_video_type(aweme)) + PreviewConfig.ADAPTER.encodedSizeWithTag(1086, entertainment_preview_config(aweme)) + GalileoPadTextcropStruct.ADAPTER.encodedSizeWithTag(1087, galileo_pad_textcrop(aweme)) + protoAdapter.encodedSizeWithTag(1088, ecom_video_sample_info(aweme)) + UgcTrendsGameInfo.ADAPTER.encodedSizeWithTag(1089, ugc_trends_game_info(aweme)) + MetaInfoStruct.ADAPTER.encodedSizeWithTag(1090, meta_info(aweme)) + protoAdapter4.encodedSizeWithTag(1091, is_moment_story(aweme)) + protoAdapter4.encodedSizeWithTag(1092, is_moment_history(aweme)) + protoAdapter4.encodedSizeWithTag(1093, cf_assets_type(aweme)) + protoAdapter4.encodedSizeWithTag(1094, story_disable_comment(aweme)) + protoAdapter3.encodedSizeWithTag(1095, key_clip(aweme)) + protoAdapter.encodedSizeWithTag(2001, fingerprint(aweme)) + protoAdapter6.encodedSizeWithTag(2002, is_brief(aweme));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Aweme aweme) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, aweme_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 2, desc(aweme));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 3, create_time(aweme));
        User.ADAPTER.encodeWithTag(protoWriter, 4, author(aweme));
        ProtoAdapter<Music> protoAdapter3 = Music.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 5, music(aweme));
        Challenge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, cha_list(aweme));
        Video.ADAPTER.encodeWithTag(protoWriter, 7, video(aweme));
        protoAdapter.encodeWithTag(protoWriter, 8, share_url(aweme));
        ProtoAdapter<Integer> protoAdapter4 = ProtoAdapter.INT32;
        protoAdapter4.encodeWithTag(protoWriter, 9, user_digged(aweme));
        AwemeStatistics.ADAPTER.encodeWithTag(protoWriter, 10, statistics(aweme));
        AwemeStatus.ADAPTER.encodeWithTag(protoWriter, 11, status(aweme));
        protoAdapter.encodeWithTag(protoWriter, 12, extra(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 13, rate(aweme));
        TextExtraStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 14, text_extra(aweme));
        ProtoAdapter<UrlModel> protoAdapter5 = UrlModel.ADAPTER;
        protoAdapter5.encodeWithTag(protoWriter, 15, label_large(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 16, label_thumb(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 17, is_top(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 18, label_top(aweme));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 19, share_info(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 20, label_origin_author(aweme));
        protoAdapter.encodeWithTag(protoWriter, 21, distance(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 22, label_music_starter(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 23, label_private(aweme));
        AwemeLabelModel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 24, video_labels(aweme));
        ProtoAdapter<Boolean> protoAdapter6 = ProtoAdapter.BOOL;
        protoAdapter6.encodeWithTag(protoWriter, 25, is_vr(aweme));
        protoAdapter.encodeWithTag(protoWriter, 26, landing_page(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 27, is_ads(aweme));
        PoiStruct.ADAPTER.encodeWithTag(protoWriter, 28, poi_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 29, duration(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 30, aweme_type(aweme));
        AwemeGDAdStruct.ADAPTER.encodeWithTag(protoWriter, 31, gd_ad(aweme));
        ProtoAdapter<RelationDynamicLabel> protoAdapter7 = RelationDynamicLabel.ADAPTER;
        protoAdapter7.encodeWithTag(protoWriter, 32, relation_label(aweme));
        RedPacketStruct.ADAPTER.encodeWithTag(protoWriter, 33, red_packet(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 34, is_fantasy(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 35, cmt_swt(aweme));
        ImageInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 36, image_infos(aweme));
        AwemeRiskModel.ADAPTER.encodeWithTag(protoWriter, 37, risk_infos(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 38, is_relieve(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 39, label_friend(aweme));
        protoAdapter.encodeWithTag(protoWriter, 40, sort_label(aweme));
        ProtoAdapter<Position> protoAdapter8 = Position.ADAPTER;
        protoAdapter8.asRepeated().encodeWithTag(protoWriter, 41, position(aweme));
        protoAdapter8.asRepeated().encodeWithTag(protoWriter, 42, uniqid_position(aweme));
        ProtoAdapter<CommentStruct> protoAdapter9 = CommentStruct.ADAPTER;
        protoAdapter9.asRepeated().encodeWithTag(protoWriter, 43, comment_list(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 44, author_user_id(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 45, bodydance_score(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 46, geofencing(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 47, is_hash_tag(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 48, is_pgcshow(aweme));
        protoAdapter.encodeWithTag(protoWriter, 49, region(aweme));
        ProtoAdapter<AwemeTextLabelModel> protoAdapter10 = AwemeTextLabelModel.ADAPTER;
        protoAdapter10.asRepeated().encodeWithTag(protoWriter, 50, video_text(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 51, vr_type(aweme));
        SpecialSticker.ADAPTER.encodeWithTag(protoWriter, 52, sp_sticker(aweme));
        protoAdapter.encodeWithTag(protoWriter, 53, ad_schedule(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 54, collect_stat(aweme));
        protoAdapter10.asRepeated().encodeWithTag(protoWriter, 55, label_top_text(aweme));
        PromotionStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 56, promotions(aweme));
        protoAdapter.encodeWithTag(protoWriter, 57, stickers(aweme));
        ProtoAdapter<Aweme> protoAdapter11 = Aweme.ADAPTER;
        protoAdapter11.encodeWithTag(protoWriter, 58, forward_item(aweme));
        protoAdapter.encodeWithTag(protoWriter, 59, forward_comment_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 60, segment_longitudes(aweme));
        protoAdapter.encodeWithTag(protoWriter, 61, segment_latitudes(aweme));
        protoAdapter.encodeWithTag(protoWriter, 62, forward_item_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 63, group_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 64, pre_forward_id(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 65, prevent_download(aweme));
        protoAdapter8.asRepeated().encodeWithTag(protoWriter, 66, nickname_position(aweme));
        protoAdapter8.asRepeated().encodeWithTag(protoWriter, 67, challenge_position(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 68, item_comment_settings(aweme));
        DescendantsModel.ADAPTER.encodeWithTag(protoWriter, 69, descendants(aweme));
        protoAdapter.encodeWithTag(protoWriter, 70, raw_ad_data(aweme));
        GameInfo.ADAPTER.encodeWithTag(protoWriter, 71, game_info(aweme));
        MicroAppInfo.ADAPTER.encodeWithTag(protoWriter, 72, micro_app_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 73, with_promotional_music(aweme));
        protoAdapter.encodeWithTag(protoWriter, 74, link_ad_data(aweme));
        XiGuaTaskStruct.ADAPTER.encodeWithTag(protoWriter, 75, xigua_task(aweme));
        ProtoAdapter<CommerceActivityStruct> protoAdapter12 = CommerceActivityStruct.ADAPTER;
        protoAdapter12.encodeWithTag(protoWriter, 76, gesture_red_packet(aweme));
        protoAdapter12.encodeWithTag(protoWriter, 77, activity_pendant(aweme));
        NewFaceStickerStruct.ADAPTER.encodeWithTag(protoWriter, 78, sticker_detail(aweme));
        LongVideo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 79, long_video(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 80, item_duet(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 81, item_react(aweme));
        ProtoAdapter<HotSearchInfo> protoAdapter13 = HotSearchInfo.ADAPTER;
        protoAdapter13.encodeWithTag(protoWriter, 82, hot_info(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 83, star_atlas_order_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 84, label_music_starter_text(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 85, without_watermark(aweme));
        Preload.ADAPTER.encodeWithTag(protoWriter, 86, preload(aweme));
        protoAdapter.encodeWithTag(protoWriter, 87, star_recommend_tag(aweme));
        protoAdapter.encodeWithTag(protoWriter, 88, ad_order_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 89, open_platform_name(aweme));
        AwemeStarAtlas.ADAPTER.encodeWithTag(protoWriter, 90, star_atlas_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 91, desc_language(aweme));
        FloatingCardInfo.ADAPTER.encodeWithTag(protoWriter, 92, floating_card_content(aweme));
        InteractStickerStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 93, interaction_stickers(aweme));
        OpenPlatformStruct.ADAPTER.encodeWithTag(protoWriter, 94, open_platform_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 95, ad_link_type(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 96, take_down_reason(aweme));
        protoAdapter.encodeWithTag(protoWriter, 97, take_down_desc(aweme));
        protoAdapter.encodeWithTag(protoWriter, 98, simple_promotions(aweme));
        protoAdapter.encodeWithTag(protoWriter, 99, misc_info(aweme));
        PromotionOtherInfo.ADAPTER.encodeWithTag(protoWriter, 100, promotion_other_info(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 101, origin_comment_ids(aweme));
        CommerceConfigData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 102, commerce_config_data(aweme));
        CommerceStickerInfo.ADAPTER.encodeWithTag(protoWriter, 103, commerce_sticker_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 104, enable_top_view(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 105, distribute_type(aweme));
        VideoControl.ADAPTER.encodeWithTag(protoWriter, 106, video_control(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 107, is_effect_designer(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 108, ad_aweme_source(aweme));
        AwemeControl.ADAPTER.encodeWithTag(protoWriter, 109, aweme_control(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 110, has_vs_entry(aweme));
        Anchor.ADAPTER.encodeWithTag(protoWriter, 111, anchor(aweme));
        RelationLabelNew.ADAPTER.encodeWithTag(protoWriter, 112, feed_relation_label(aweme));
        MixStruct.ADAPTER.encodeWithTag(protoWriter, 113, mix_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 114, simple_shop_seeding(aweme));
        HotListStruct.ADAPTER.encodeWithTag(protoWriter, 115, hot_list(aweme));
        AwemeCommerceStruct.ADAPTER.encodeWithTag(protoWriter, 116, commerce_info(aweme));
        AwemeNationalTask.ADAPTER.encodeWithTag(protoWriter, 117, national_task_info(aweme));
        BannerTip.ADAPTER.encodeWithTag(protoWriter, 118, banner_tip(aweme));
        ProtoAdapter<AwemeACLShare> protoAdapter14 = AwemeACLShare.ADAPTER;
        protoAdapter14.encodeWithTag(protoWriter, 119, acl_info(aweme));
        AnchorInfo.ADAPTER.encodeWithTag(protoWriter, com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE, anchor_info(aweme));
        VPAInfoStruct.ADAPTER.encodeWithTag(protoWriter, 122, vpa_info(aweme));
        LiveAwesomeSplashInfo.ADAPTER.encodeWithTag(protoWriter, 123, cny_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 124, is_familiar(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 125, need_vs_entry(aweme));
        RoomFeedCellStruct.ADAPTER.encodeWithTag(protoWriter, 126, cell_room(aweme));
        protoAdapter.encodeWithTag(protoWriter, NitaOptAB.OPEN_ALL, live_reason(aweme));
        protoAdapter.encodeWithTag(protoWriter, 128, video_feed_tag(aweme));
        VideoMaskInfo.ADAPTER.encodeWithTag(protoWriter, 129, mask_info(aweme));
        LinkMatch.ADAPTER.encodeWithTag(protoWriter, 130, link_match(aweme));
        VideoReplyStruct.ADAPTER.encodeWithTag(protoWriter, 131, video_reply_info(aweme));
        AnchorCommonStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 132, anchors(aweme));
        AwemeHybridLabelModel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 133, hybrid_label(aweme));
        AwemeRelationRecommendModel.ADAPTER.encodeWithTag(protoWriter, 134, relation_recommend_info(aweme));
        UserProfileInitInfo.ADAPTER.encodeWithTag(protoWriter, 135, user_profile_init_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 136, with_survey(aweme));
        protoAdapter13.encodeWithTag(protoWriter, 137, dou_discount_mix_info(aweme));
        protoAdapter14.encodeWithTag(protoWriter, 138, aweme_acl(aweme));
        AwemeActivity.ADAPTER.encodeWithTag(protoWriter, 139, activity(aweme));
        StoryGroupStruct.ADAPTER.encodeWithTag(protoWriter, 140, story_group(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 141, is_story(aweme));
        VisionSearch.ADAPTER.encodeWithTag(protoWriter, 142, vs_entry(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 143, item_stitch(aweme));
        CloudGameStruct.ADAPTER.encodeWithTag(protoWriter, 144, cloud_game(aweme));
        ShareTask.ADAPTER.encodeWithTag(protoWriter, 145, share_task(aweme));
        RapidRedPacketStruct.ADAPTER.encodeWithTag(protoWriter, 146, rapid_red_packet(aweme));
        protoAdapter6.encodeWithTag(protoWriter, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, show_sticker_guide(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 148, story_ttl(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 149, is_horizontal(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 150, geofencing_regions(aweme));
        protoAdapter.encodeWithTag(protoWriter, 151, city(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 152, follow_up_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 153, live_type(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 154, hide_mix_entry(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 155, media_simid(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 156, media_similar_id(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 157, is_text_mode(aweme));
        protoAdapter.encodeWithTag(protoWriter, 158, story_ttl_label(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 159, is_first_video(aweme));
        HotSearchEntity.ADAPTER.encodeWithTag(protoWriter, BalanceExecutionNormalLow.ID, cell_hotsearch_data(aweme));
        NearbyCircleTipStruct.ADAPTER.encodeWithTag(protoWriter, 161, nearby_circle_tip_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 162, nearby_level(aweme));
        TcBonus.ADAPTER.encodeWithTag(protoWriter, 163, bonus(aweme));
        VisualSearch.ADAPTER.encodeWithTag(protoWriter, 164, visual_search(aweme));
        TCVideoRedPacketStruct.ADAPTER.encodeWithTag(protoWriter, 165, video_red_packet_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 166, guide_btn_type(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 167, is_in_scope(aweme));
        TC21InteractiveVideoStruct.ADAPTER.encodeWithTag(protoWriter, 168, tc21_light_up(aweme));
        ProtoAdapter<ReadingBarStruct> protoAdapter15 = ReadingBarStruct.ADAPTER;
        protoAdapter15.encodeWithTag(protoWriter, 169, toutiao_reading_bar(aweme));
        VideoSafetyControl.ADAPTER.encodeWithTag(protoWriter, 170, video_safety_check_control(aweme));
        VSEpisodeStruct.ADAPTER.encodeWithTag(protoWriter, 171, variety_video(aweme));
        VSBarStruct.ADAPTER.encodeWithTag(protoWriter, 172, vs_bar(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 173, is_creator(aweme));
        ProtoAdapter<XiguaRelatedBarStruct> protoAdapter16 = XiguaRelatedBarStruct.ADAPTER;
        protoAdapter16.encodeWithTag(protoWriter, 174, xigua_related_bar(aweme));
        AncestorInfoStruct.ADAPTER.encodeWithTag(protoWriter, 175, ancestor_info(aweme));
        FamiliarActivityStruct.ADAPTER.encodeWithTag(protoWriter, 176, familiar_activity(aweme));
        ProtoAdapter<EffectGuideStruct> protoAdapter17 = EffectGuideStruct.ADAPTER;
        protoAdapter17.encodeWithTag(protoWriter, 179, effect_guide(aweme));
        ProtoAdapter<ImageUrlStruct> protoAdapter18 = ImageUrlStruct.ADAPTER;
        protoAdapter18.asRepeated().encodeWithTag(protoWriter, 180, images(aweme));
        PoiBizStruct.ADAPTER.encodeWithTag(protoWriter, 181, poi_biz(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 182, need_mark_friend(aweme));
        QuestionnaireStruct.ADAPTER.encodeWithTag(protoWriter, 183, questionnaire(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 184, horizontal_type(aweme));
        FakeHorizontalStruct.ADAPTER.encodeWithTag(protoWriter, 185, fake_horizontal_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 186, duet_origin_item_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 187, guide_btn_text(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 188, is_karaoke(aweme));
        RelatedSearchBarStruct.ADAPTER.encodeWithTag(protoWriter, 189, related_search_bar(aweme));
        AwemeLiteStruct.ADAPTER.encodeWithTag(protoWriter, com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE, lite_info(aweme));
        ImpressionStruct.ADAPTER.encodeWithTag(protoWriter, 191, impression_data(aweme));
        protoAdapter.encodeWithTag(protoWriter, 193, guide_btn_schema(aweme));
        protoAdapter.encodeWithTag(protoWriter, 194, guide_btn_config(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 195, is_force_placed(aweme));
        SeriesStructV2.ADAPTER.encodeWithTag(protoWriter, 196, series_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 197, story_source_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 198, share_from(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 199, item_share(aweme));
        CircleTipStruct.ADAPTER.encodeWithTag(protoWriter, CameraPositionSearchWaitTime.DEFAULT, circle_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 201, is_meteor(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 202, has_viewed(aweme));
        GrootBottomBarInfo.ADAPTER.encodeWithTag(protoWriter, 203, groot_bottom_bar_info(aweme));
        RecommendTemplateStruct.ADAPTER.encodeWithTag(protoWriter, 204, recommend_template(aweme));
        ShowFollowButton.ADAPTER.encodeWithTag(protoWriter, 205, show_follow_button(aweme));
        protoAdapter.encodeWithTag(protoWriter, 206, geohash(aweme));
        protoAdapter.encodeWithTag(protoWriter, 207, digg_btn_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 208, quick_comment_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 209, libfinsert_task_id(aweme));
        PoiFootprintStruct.ADAPTER.encodeWithTag(protoWriter, 210, poi_footprint_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 211, vs_distribute_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 212, story_section_id(aweme));
        FeedDiversitySurvey.ADAPTER.encodeWithTag(protoWriter, 213, feed_diversity_survey(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 215, show_social_tag_arraw(aweme));
        RelatedRecom.ADAPTER.encodeWithTag(protoWriter, 216, related_recom(aweme));
        ProtoAdapter<GuideBtnStruct> protoAdapter19 = GuideBtnStruct.ADAPTER;
        protoAdapter19.encodeWithTag(protoWriter, 217, guide_btn(aweme));
        SuggestWords.ADAPTER.encodeWithTag(protoWriter, 218, suggest_words(aweme));
        SocialTagStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 219, social_tag_list(aweme));
        protoAdapter.encodeWithTag(protoWriter, 220, item_pitaya_param(aweme));
        protoAdapter11.encodeWithTag(protoWriter, 221, shared_item(aweme));
        protoAdapter.encodeWithTag(protoWriter, 222, boost_history_id(aweme));
        protoAdapter11.encodeWithTag(protoWriter, 223, duet_origin_item(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 224, duet_aggregate_in_music_tab(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 225, is_duet_sing(aweme));
        protoAdapter.encodeWithTag(protoWriter, 226, fullscreen_strategy(aweme));
        CommentPermissionInfo.ADAPTER.encodeWithTag(protoWriter, 227, comment_permission_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 228, web_raw_data(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 229, no_selected_music(aweme));
        protoAdapter.encodeWithTag(protoWriter, 230, addic_info(aweme));
        protoAdapter18.asRepeated().encodeWithTag(protoWriter, 231, original_images(aweme));
        LiveFeedbackCard.ADAPTER.encodeWithTag(protoWriter, 232, live_feedback_card(aweme));
        StandardBarInfoStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 233, standard_bar_info_list(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 234, is_multi_content(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 235, category_da(aweme));
        NearbyBubbleStruct.ADAPTER.encodeWithTag(protoWriter, 236, nearby_tab_bubble(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 237, show_music_collect_button(aweme));
        FeedEventCardInfo.ADAPTER.encodeWithTag(protoWriter, 238, feed_event_card_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 239, extra_info(aweme));
        ImageGearedStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, ReportExperiment.MASK_REPORT, img_bitrate(aweme));
        protoAdapter.encodeWithTag(protoWriter, 241, music_display_mapping_title(aweme));
        AdmireAuth.ADAPTER.encodeWithTag(protoWriter, 242, admire_auth(aweme));
        protoAdapter.encodeWithTag(protoWriter, 243, press_panel_info(aweme));
        RelevantLive.ADAPTER.encodeWithTag(protoWriter, 244, relevant_live(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 245, external_video_type(aweme));
        DiggLottie.ADAPTER.encodeWithTag(protoWriter, 246, digg_lottie(aweme));
        RelatedMusicAnchorStruct.ADAPTER.encodeWithTag(protoWriter, 247, related_music_anchor(aweme));
        ImageAlbumMusicInfo.ADAPTER.encodeWithTag(protoWriter, 248, image_album_music_info(aweme));
        VideoTagStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 249, video_tag(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 250, recall_type(aweme));
        KnowledgeBar.ADAPTER.encodeWithTag(protoWriter, 251, knowledge_bar(aweme));
        protoAdapter15.encodeWithTag(protoWriter, 252, comment_toutiao_reading_bar(aweme));
        ItemProductRelatedInfoStruct.ADAPTER.encodeWithTag(protoWriter, 253, item_product_related_info(aweme));
        HotCommentStruct.ADAPTER.encodeWithTag(protoWriter, 254, hot_comment(aweme));
        protoAdapter4.asRepeated().encodeWithTag(protoWriter, 255, music_guidance_tag_list(aweme));
        protoAdapter16.encodeWithTag(protoWriter, 256, comment_xigua_related_bar(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 257, story_ttl_minute(aweme));
        ChapterInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 258, chapter_list(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 259, is_study_content(aweme));
        FromNearbyBarStruct.ADAPTER.encodeWithTag(protoWriter, 260, from_nearby_bar(aweme));
        OriginalAudioStruct.ADAPTER.encodeWithTag(protoWriter, 261, original_audio(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 262, user_digged_emoji(aweme));
        FeedComponentCtrl.ADAPTER.encodeWithTag(protoWriter, 263, feed_component_crtl(aweme));
        DiaryStruct.ADAPTER.encodeWithTag(protoWriter, 264, video_diary_info(aweme));
        FeedComponentHideCtrl.ADAPTER.encodeWithTag(protoWriter, 265, feed_component_hide_ctrl(aweme));
        protoAdapter.encodeWithTag(protoWriter, 266, component_info(aweme));
        DislikeDynamicReasonList.ADAPTER.encodeWithTag(protoWriter, 277, dislike_reason_list(aweme));
        VideoNodeInfoStruct.ADAPTER.encodeWithTag(protoWriter, 278, video_node_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 279, ip_attribution(aweme));
        protoAdapter.encodeWithTag(protoWriter, 280, xigua_extra_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 281, is_origin_text(aweme));
        CooperationInfoStruct.ADAPTER.encodeWithTag(protoWriter, 282, cooperation_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 283, show_collect_hint(aweme));
        FeedCommentConfigStruct.ADAPTER.encodeWithTag(protoWriter, 284, feed_comment_config(aweme));
        RecommendReasonData.ADAPTER.encodeWithTag(protoWriter, 285, recommend_reason_data(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 286, is_image_beat(aweme));
        MusicPromoteCommentAnchorStruct.ADAPTER.encodeWithTag(protoWriter, 287, music_promote_comment_anchor(aweme));
        RelatedVideoStruct.ADAPTER.encodeWithTag(protoWriter, 288, related_video(aweme));
        AddicStruct.ADAPTER.encodeWithTag(protoWriter, 289, addic_data(aweme));
        CFGroupStruct.ADAPTER.encodeWithTag(protoWriter, 290, cf_group(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 291, cf_item_type(aweme));
        DislikeDimensionStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 292, dislike_dimension_list(aweme));
        PhotoSearchEntrance.ADAPTER.encodeWithTag(protoWriter, 293, photo_search_entrance(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 294, listen_video_status(aweme));
        DanmakuControlStruct.ADAPTER.encodeWithTag(protoWriter, 295, danmaku_control(aweme));
        protoAdapter11.asRepeated().encodeWithTag(protoWriter, 296, ad_candidates(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 297, is_life_item(aweme));
        protoAdapter.encodeWithTag(protoWriter, 298, main_arch_common(aweme));
        LVideoBriefStruct.ADAPTER.encodeWithTag(protoWriter, 299, lvideo_brief(aweme));
        FollowUnreadStuct.ADAPTER.encodeWithTag(protoWriter, 300, follow_unread_entrance(aweme));
        protoAdapter.encodeWithTag(protoWriter, 301, component_info_v2(aweme));
        protoAdapter.encodeWithTag(protoWriter, 302, common_bar_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 303, fast_comment(aweme));
        ItemWarnNotificationStruct.ADAPTER.encodeWithTag(protoWriter, 304, item_warn_notification(aweme));
        protoAdapter.encodeWithTag(protoWriter, 305, preview_title(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 306, preview_video_status(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 307, has_related_rec(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 308, now_post_type(aweme));
        NowPostInfo.ADAPTER.encodeWithTag(protoWriter, 309, now_post_info(aweme));
        JumpTabInfoStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 310, jump_tab_info_list(aweme));
        ShareRiskWarningStruct.ADAPTER.encodeWithTag(protoWriter, 311, share_risk_warning(aweme));
        RemindIconStruct.ADAPTER.encodeWithTag(protoWriter, 312, remind_icon(aweme));
        GuideSceneInfo.ADAPTER.encodeWithTag(protoWriter, 313, guide_scene_info(aweme));
        ClipPagingStruct.ADAPTER.encodeWithTag(protoWriter, 314, clip_paging(aweme));
        AnimatedImageStruct.ADAPTER.encodeWithTag(protoWriter, 315, animated_image_info(aweme));
        VSearchTagStruct.ADAPTER.encodeWithTag(protoWriter, 316, vtag_search(aweme));
        YummeStatisticsStruct.ADAPTER.encodeWithTag(protoWriter, 317, yumme_statistics_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 318, item_mask_status(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 319, show_mix_collect_hint(aweme));
        PushPermissionButtonStruct.ADAPTER.encodeWithTag(protoWriter, 320, push_permission_button(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 321, author_mask_tag(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 322, user_cert_label(aweme));
        SeriesItemPaidInfoStruct.ADAPTER.encodeWithTag(protoWriter, 323, series_paid_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 324, from_placer_insert(aweme));
        ProtoAdapter<CommerceLabelStruct> protoAdapter20 = CommerceLabelStruct.ADAPTER;
        protoAdapter20.asRepeated().encodeWithTag(protoWriter, 325, commerce_top_labels(aweme));
        protoAdapter20.encodeWithTag(protoWriter, 326, commerce_below_label(aweme));
        LightWeightSurveyInfo.ADAPTER.encodeWithTag(protoWriter, 327, light_weight_survey_info(aweme));
        BookBarStruct.ADAPTER.encodeWithTag(protoWriter, 328, book_bar(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 329, user_recommend_status(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 330, is_share_post(aweme));
        protoAdapter.encodeWithTag(protoWriter, 331, highlights_content_id(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 332, is_new_text_mode(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 333, related_suggest_word(aweme));
        SelectAiBarInfo.ADAPTER.encodeWithTag(protoWriter, 334, select_ai_bar(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 335, select_anchor_expanded_content(aweme));
        DouyinPCHighlight.ADAPTER.encodeWithTag(protoWriter, 336, douyin_p_c_highlight(aweme));
        CoverImprData.ADAPTER.encodeWithTag(protoWriter, 337, cover_impr_data(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 338, is_dynamic_template(aweme));
        protoAdapter.encodeWithTag(protoWriter, 339, dynamic_template_transition_path(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 340, is_music_backup(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 343, douplus_user_type(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 341, interest_points(aweme));
        protoAdapter.encodeWithTag(protoWriter, 342, web_operation_info(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 344, caption_template_id(aweme));
        protoAdapter.encodeWithTag(protoWriter, 345, ai_memory_info(aweme));
        WebSelectInfoStruct.ADAPTER.encodeWithTag(protoWriter, 346, web_select_info(aweme));
        FollowShootClipInfo.ADAPTER.encodeWithTag(protoWriter, 347, follow_shoot_clip_info(aweme));
        EntertainmentVideoPaidWay.ADAPTER.encodeWithTag(protoWriter, 365, entertainment_video_paid_way(aweme));
        DebugLabel.ADAPTER.encodeWithTag(protoWriter, 366, debug_label(aweme));
        ClaInfo.ADAPTER.encodeWithTag(protoWriter, 367, cla_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 368, is_live_photo(aweme));
        SeriesUgTaskStruct.ADAPTER.encodeWithTag(protoWriter, 369, series_ug_task(aweme));
        protoAdapter.encodeWithTag(protoWriter, 370, entertainment_recommend_info(aweme));
        EntVideoDetailStruct.ADAPTER.encodeWithTag(protoWriter, 371, ent_video_detail(aweme));
        PauseModalInfo.ADAPTER.encodeWithTag(protoWriter, 373, pause_modal_info(aweme));
        ImMsgPost.ADAPTER.encodeWithTag(protoWriter, 374, im_msg_post(aweme));
        VideoInsertionAdConfig.ADAPTER.encodeWithTag(protoWriter, 377, insertion_ad_config(aweme));
        SeriesBasicInfo.ADAPTER.encodeWithTag(protoWriter, 378, series_basic_info(aweme));
        HangoutTagInfo.ADAPTER.encodeWithTag(protoWriter, 379, wanna_tag(aweme));
        RelatedCollectsInfoStruct.ADAPTER.encodeWithTag(protoWriter, 380, related_collects_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 381, has_business_prop(aweme));
        RelatedXiguaGuideStruct.ADAPTER.encodeWithTag(protoWriter, 382, related_xigua_guide(aweme));
        ImageCommentStruct.ADAPTER.encodeWithTag(protoWriter, 383, image_comment(aweme));
        PreAggregationStruct.ADAPTER.encodeWithTag(protoWriter, 384, pre_aggregation_info(aweme));
        VisualSearchStructV3.ADAPTER.encodeWithTag(protoWriter, 385, visual_search_info(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 386, tts_id_list(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 387, ref_tts_id_list(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 388, voice_modify_id_list(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 389, ref_voice_modify_id_list(aweme));
        protoAdapter.encodeWithTag(protoWriter, 390, authentication_token(aweme));
        AwemeListenStruct.ADAPTER.encodeWithTag(protoWriter, 391, aweme_listen_struct(aweme));
        ArticleInfoStruct.ADAPTER.encodeWithTag(protoWriter, 392, article_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 393, is_item_rounded_corner(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 394, shoot_camera_source(aweme));
        RelatedVideoExtraStruct.ADAPTER.encodeWithTag(protoWriter, 395, related_video_extra(aweme));
        VideoGameDataChannelConfigStruct.ADAPTER.encodeWithTag(protoWriter, 396, video_game_data_channel_config(aweme));
        PoiDcardStruct.ADAPTER.encodeWithTag(protoWriter, 397, poi_dcard_struct(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 398, has_ecom_goods_card(aweme));
        DislikeStructOpt.ADAPTER.asRepeated().encodeWithTag(protoWriter, 399, dislike_dimension_list_v2(aweme));
        FallCardStruct.ADAPTER.encodeWithTag(protoWriter, 400, fall_card_struct(aweme));
        AwemeAnchorListStruct.ADAPTER.encodeWithTag(protoWriter, 401, anchor_list(aweme));
        protoAdapter.encodeWithTag(protoWriter, 402, eco_system_question(aweme));
        EcoSystemSurveyInfo.ADAPTER.encodeWithTag(protoWriter, 403, eco_system_survey_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 404, link_digg_data(aweme));
        HotsoonInfoAweme.ADAPTER.encodeWithTag(protoWriter, 405, hotsoon_info_aweme(aweme));
        protoAdapter19.encodeWithTag(protoWriter, 406, guide_btn_dump(aweme));
        ImageRelatedCardStruct.ADAPTER.encodeWithTag(protoWriter, 407, image_related_card(aweme));
        DistributeCircleStruct.ADAPTER.encodeWithTag(protoWriter, 408, distribute_circle(aweme));
        protoAdapter.encodeWithTag(protoWriter, 409, video_ecom_product_info(aweme));
        ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 410, low_active_recommend_share_score_rate(aweme));
        AuthorAbInfoStruct.ADAPTER.encodeWithTag(protoWriter, 411, author_ab_info(aweme));
        IMShareStruct.ADAPTER.encodeWithTag(protoWriter, 412, im_share(aweme));
        protoAdapter.encodeWithTag(protoWriter, 413, ecom_video_business_params(aweme));
        CommentWordsRecommendStruct.ADAPTER.encodeWithTag(protoWriter, 414, comment_words_recommend(aweme));
        protoAdapter17.encodeWithTag(protoWriter, 415, effect_guide_v2(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 416, is_gov_media_feed_component_ctrl(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 417, image_crop_ctrl(aweme));
        YummeRecReason.ADAPTER.asRepeated().encodeWithTag(protoWriter, 418, yumme_recreason(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 419, is_high_share_rate_feed(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 420, is_slides(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 421, is_slides_beat(aweme));
        protoAdapter4.asRepeated().encodeWithTag(protoWriter, 422, slides_music_beats(aweme));
        SpecialImageStruct.ADAPTER.encodeWithTag(protoWriter, 423, special_image_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 424, media_type(aweme));
        YummeMixInfo.ADAPTER.encodeWithTag(protoWriter, 425, yumme_mix_info(aweme));
        ItemSmartEmojiStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 426, reply_smart_emojis(aweme));
        protoAdapter.encodeWithTag(protoWriter, 427, host_raw_data(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 428, is_host(aweme));
        protoAdapter.encodeWithTag(protoWriter, 429, item_expand_data(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 430, dark_watermark_effect(aweme));
        ChanFeedVideoStruct.ADAPTER.encodeWithTag(protoWriter, 431, chan_feed_video(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 432, activity_video_type(aweme));
        LiveAppointmentDetail.ADAPTER.encodeWithTag(protoWriter, 433, live_appointment_info(aweme));
        AwemeAigcStruct.ADAPTER.encodeWithTag(protoWriter, 434, aigc_info(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 435, create_scale_type(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 436, is_im_shared_uid_rec(aweme));
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 437, im_shared_uid_list(aweme));
        protoAdapter.encodeWithTag(protoWriter, 438, raw_comment_data(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 439, is_image_beat_loop(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 440, enable_affinity_fast_comment(aweme));
        protoAdapter.encodeWithTag(protoWriter, 441, collect_wait2see_btn_text(aweme));
        EcomVideoBizInfo.ADAPTER.encodeWithTag(protoWriter, 442, ecom_video_info(aweme));
        WatchLaterInfoStruct.ADAPTER.encodeWithTag(protoWriter, 443, watch_later_info(aweme));
        com.ss.ugc.aweme.PlayProgressStruct.ADAPTER.encodeWithTag(protoWriter, 444, play_progress(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 445, is_chime_video(aweme));
        protoAdapter.encodeWithTag(protoWriter, 446, chime_info(aweme));
        VideoInteractInfo.ADAPTER.encodeWithTag(protoWriter, 447, video_interact_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 448, guide_btn_can_share_to_group(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 449, feed_label_show(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 450, feed_button_show(aweme));
        protoAdapter.encodeWithTag(protoWriter, 451, video_ecom_search_card_info(aweme));
        UniversalFeedPopSurveyInfo.ADAPTER.encodeWithTag(protoWriter, 452, universal_feed_pop_survey_info(aweme));
        EnterpriseImStruct.ADAPTER.encodeWithTag(protoWriter, 453, enterprise_im_info(aweme));
        SelectEpisodeButtonStruct.ADAPTER.encodeWithTag(protoWriter, 454, select_episode_button(aweme));
        protoAdapter.encodeWithTag(protoWriter, 455, favour_rp_no(aweme));
        NearbyVideoAttribute.ADAPTER.encodeWithTag(protoWriter, 456, nearby_video_attribute(aweme));
        ContentChargeStruct.ADAPTER.encodeWithTag(protoWriter, 457, charge_info(aweme));
        EntertainmentProductStruct.ADAPTER.encodeWithTag(protoWriter, 458, entertainment_product_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 459, caption(aweme));
        protoAdapter.encodeWithTag(protoWriter, 460, item_title(aweme));
        ChanFeedLiveStruct.ADAPTER.encodeWithTag(protoWriter, 461, chan_feed_live(aweme));
        protoAdapter.encodeWithTag(protoWriter, 462, flash_mob_speak_id(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 463, is_use_music(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 464, is_share_btn_recall(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 465, share_btn_recall_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 466, share_rec_extra(aweme));
        CrowdPayControllerInfo.ADAPTER.encodeWithTag(protoWriter, 467, crowd_pay_controller_info(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 468, original(aweme));
        FastReplyData.ADAPTER.encodeWithTag(protoWriter, 469, fast_reply_data(aweme));
        FeedFlowControllerInfo.ADAPTER.encodeWithTag(protoWriter, 470, feed_flow_controller_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 471, chapter_type(aweme));
        ChanFeedExtraStruct.ADAPTER.encodeWithTag(protoWriter, 472, chan_feed_extra(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 473, publish_way(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 474, search_hashtag_line_breaking(aweme));
        RecWordStruct.ADAPTER.encodeWithTag(protoWriter, 475, rec_word_struct(aweme));
        protoAdapter.encodeWithTag(protoWriter, 476, cf_text_notes(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 477, cf_text_ttl(aweme));
        XiGuaBaseInfo.ADAPTER.encodeWithTag(protoWriter, 478, xigua_base_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 479, is_auto_play(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 480, mark_largely_following(aweme));
        MusicCardInfo.ADAPTER.encodeWithTag(protoWriter, 481, music_card_info(aweme));
        protoAdapter2.encodeWithTag(protoWriter, 482, multi_images_auto_play_state(aweme));
        GeneralLabelStruct.ADAPTER.encodeWithTag(protoWriter, 483, general_label(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 484, chapter_gen_type(aweme));
        protoAdapter.encodeWithTag(protoWriter, 485, comment_common_data(aweme));
        FriendRecommendInfoStruct.ADAPTER.encodeWithTag(protoWriter, 486, friend_recommend_info(aweme));
        WannaInterButtonStruct.ADAPTER.encodeWithTag(protoWriter, 487, wanna_inter_button(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 488, is_avoid_gold_pendant(aweme));
        AdChargeConfig.ADAPTER.encodeWithTag(protoWriter, 489, ad_charge_config(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 490, is_recent_friend_item(aweme));
        protoAdapter7.asRepeated().encodeWithTag(protoWriter, 491, relation_labels(aweme));
        protoAdapter.encodeWithTag(protoWriter, 492, resp_from(aweme));
        ImageInsCreationInfo.ADAPTER.encodeWithTag(protoWriter, 493, image_ins_creation_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 494, enable_comment_sticker_rec(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 495, incentive_item_type(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 496, has_image_sticker(aweme));
        WatchLaterRecommendTipsStruct.ADAPTER.encodeWithTag(protoWriter, 497, watch_later_recommend_tips(aweme));
        protoAdapter11.encodeWithTag(protoWriter, 498, convert_aweme(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 499, video_share_edit_status(aweme));
        protoAdapter4.encodeWithTag(protoWriter, LivePhotoEditExperiments.DEFAULT, has_image_template(aweme));
        TrendsInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 501, trends_infos(aweme));
        UnifiedMusicGroupStruct.ADAPTER.encodeWithTag(protoWriter, 502, unified_music_group(aweme));
        protoAdapter5.encodeWithTag(protoWriter, 503, medium_ai_cover_small(aweme));
        protoAdapter6.encodeWithTag(protoWriter, com.vivo.push.BuildConfig.VERSION_CODE, hit_n1_strategy(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 999, is_set_bff_val(aweme));
        InteractBarStruct.ADAPTER.encodeWithTag(protoWriter, 1000, interact_bar(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1001, is_24_story(aweme));
        IMShortcutShareInfo.ADAPTER.encodeWithTag(protoWriter, 1002, im_shortcut_share_info(aweme));
        RecommendChapterInfo.ADAPTER.encodeWithTag(protoWriter, 1003, recommend_chapter_info(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1004, chapter_abstract(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1005, chapter_review_status(aweme));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 1006, share_rank_sec_uid_list(aweme));
        LVideoAdChargeInfo.ADAPTER.encodeWithTag(protoWriter, 1007, lvideo_ad_charge_config(aweme));
        AdChargePassiveUnlockConfig.ADAPTER.encodeWithTag(protoWriter, 1008, ad_charge_passive_unlock_config(aweme));
        CommonBtnStruct.ADAPTER.encodeWithTag(protoWriter, 1009, common_button(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1010, is_friend_panel(aweme));
        LifeAnchorShowExtra.ADAPTER.encodeWithTag(protoWriter, 1011, life_anchor_show_extra(aweme));
        ProtoAdapter<HotspotAnchorStruct> protoAdapter21 = HotspotAnchorStruct.ADAPTER;
        protoAdapter21.encodeWithTag(protoWriter, 1012, hotspot_comment_entrance(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1013, friend_interaction(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1014, ai_clone_switch(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1015, image_item_quality_level(aweme));
        NovelCommentBarInfo.ADAPTER.encodeWithTag(protoWriter, 1016, novel_comment_bar_info(aweme));
        ItemEpisodeInfo.ADAPTER.encodeWithTag(protoWriter, 1017, item_episode_info(aweme));
        InteractCardStruct.ADAPTER.encodeWithTag(protoWriter, 1018, interact_card(aweme));
        EntertainmentUIConfig.ADAPTER.encodeWithTag(protoWriter, 1019, entertainment_ui_config(aweme));
        ItemEntVIPChargeInfo.ADAPTER.encodeWithTag(protoWriter, 1020, ent_vip_charge_info(aweme));
        ItemEntRightInfo.ADAPTER.encodeWithTag(protoWriter, 1021, ent_right_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1022, cert_label_style(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1023, smart_emoji_extra(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1024, pc_guide_channel_id(aweme));
        ChapterBarColorInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1025, chapter_bar_color(aweme));
        LifePoiCommentTopBarStruct.ADAPTER.encodeWithTag(protoWriter, 1026, life_comment_top_bar_info(aweme));
        protoAdapter11.encodeWithTag(protoWriter, 1027, share_post_origin_item(aweme));
        protoAdapter9.encodeWithTag(protoWriter, 1028, share_post_origin_comment(aweme));
        SharePostInfo.ADAPTER.encodeWithTag(protoWriter, 1029, share_post_info(aweme));
        CommonAnchorStruct.ADAPTER.encodeWithTag(protoWriter, 1030, common_anchor(aweme));
        ItemPreAccessChargeInfo.ADAPTER.encodeWithTag(protoWriter, 1031, pre_access_charge_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 1032, hide_recommend_reason(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1033, flash_mob_trends(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1034, has_trends(aweme));
        EntertainmentLogExtraStruct.ADAPTER.encodeWithTag(protoWriter, 1035, ent_log_extra(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1036, triangle_share_list_rank_map(aweme));
        protoAdapter21.encodeWithTag(protoWriter, 1037, hotspot_latest_progress_entrance(aweme));
        SeriesHighlight.ADAPTER.encodeWithTag(protoWriter, 1038, series_highlight(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1039, aweme_type_tags(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1040, origin_duet_resource_uri(aweme));
        GrantByStrategyConfig.ADAPTER.encodeWithTag(protoWriter, 1041, grant_by_strategy_config(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 1042, show_add_mate_btn(aweme));
        DouyinSelectRelatedStruct.ADAPTER.encodeWithTag(protoWriter, 1043, douyin_select_related_struct(aweme));
        SicilyCommentBar.ADAPTER.encodeWithTag(protoWriter, 1044, sicily_comment_bar(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 1045, can_cache_to_local(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1046, comment_protection_mode(aweme));
        TrendsMusicInfo.ADAPTER.encodeWithTag(protoWriter, 1047, trends_top_music(aweme));
        MvInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1048, mv_info(aweme));
        PublishPlusAlienation.ADAPTER.encodeWithTag(protoWriter, 1049, publish_plus_alienation(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 1050, recommend_mate(aweme));
        LynxCardStruct.ADAPTER.encodeWithTag(protoWriter, 1051, lynx_card_struct(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1052, original_anchor_type(aweme));
        GofeedBizStruct.ADAPTER.encodeWithTag(protoWriter, 1053, gofeed_biz_fields(aweme));
        GameTagSetStruct.ADAPTER.encodeWithTag(protoWriter, 1054, game_tag_info(aweme));
        MusicEditButton.ADAPTER.encodeWithTag(protoWriter, 1055, music_edit_button(aweme));
        ComponentControlInfo.ADAPTER.encodeWithTag(protoWriter, 1056, component_control(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1057, effect_social_data(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1058, channel_track_param(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1059, disable_comment_chunk(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1060, test_for_breaker(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1061, test_for_breaker_str(aweme));
        FriendInteractionInfoStruct.ADAPTER.encodeWithTag(protoWriter, 1062, interactive_info(aweme));
        SeriesMaterialInfo.ADAPTER.encodeWithTag(protoWriter, 1063, series_material_info(aweme));
        SeriesPlayDetailInfo.ADAPTER.encodeWithTag(protoWriter, 1064, series_play_info(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 1065, avoid_feed_pendant(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1066, trends_event_track(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1067, cf_can_comment(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1068, is_new_share(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1069, shoot_way(aweme));
        EntPaidTouchPointInfo.ADAPTER.encodeWithTag(protoWriter, 1070, ent_paid_touch_point_info(aweme));
        SelectModelCoverStruct.ADAPTER.encodeWithTag(protoWriter, 1071, select_model_cover(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1072, live_sort_info(aweme));
        RelatedVideoInfo.ADAPTER.encodeWithTag(protoWriter, 1073, related_video_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1074, is_stranger_story(aweme));
        ChapterData.ADAPTER.encodeWithTag(protoWriter, 1075, chapter_data(aweme));
        TcrMatchSeriesInfo.ADAPTER.encodeWithTag(protoWriter, 1076, tcr_match_series_info(aweme));
        AiSearchStruct.ADAPTER.encodeWithTag(protoWriter, 1077, ai_search_struct(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1078, follow_material_info(aweme));
        SelectUGBarInfo.ADAPTER.encodeWithTag(protoWriter, 1079, select_ug_bar(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1080, is_avatar_live(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1081, avatar_info(aweme));
        SicilyCarouselBarInfoStruct.ADAPTER.encodeWithTag(protoWriter, 1082, sicily_carousel_bar_info(aweme));
        EcomNonCartComponentStruct.ADAPTER.encodeWithTag(protoWriter, 1083, ecom_non_cart_component_struct(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1084, entertainment_video_type(aweme));
        PreviewConfig.ADAPTER.encodeWithTag(protoWriter, 1086, entertainment_preview_config(aweme));
        GalileoPadTextcropStruct.ADAPTER.encodeWithTag(protoWriter, 1087, galileo_pad_textcrop(aweme));
        protoAdapter.encodeWithTag(protoWriter, 1088, ecom_video_sample_info(aweme));
        UgcTrendsGameInfo.ADAPTER.encodeWithTag(protoWriter, 1089, ugc_trends_game_info(aweme));
        MetaInfoStruct.ADAPTER.encodeWithTag(protoWriter, 1090, meta_info(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1091, is_moment_story(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1092, is_moment_history(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1093, cf_assets_type(aweme));
        protoAdapter4.encodeWithTag(protoWriter, 1094, story_disable_comment(aweme));
        protoAdapter3.encodeWithTag(protoWriter, 1095, key_clip(aweme));
        protoAdapter.encodeWithTag(protoWriter, 2001, fingerprint(aweme));
        protoAdapter6.encodeWithTag(protoWriter, 2002, is_brief(aweme));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Aweme decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                protoReader.endMessage(jBeginMessage);
                return protoBuilder.LJJJI();
            }
            if (iNextTag == 373) {
                protoBuilder.t1(PauseModalInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 374) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.LJJIJ(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 2:
                        protoBuilder.LJZL(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 3:
                        protoBuilder.LJLLLL(ProtoAdapter.INT64.decode(protoReader));
                        break;
                    case 4:
                        protoBuilder.LJJI(User.ADAPTER.decode(protoReader));
                        break;
                    case 5:
                        protoBuilder.X0(Music.ADAPTER.decode(protoReader));
                        break;
                    case 6:
                        protoBuilder.cha_list.add(Challenge.ADAPTER.decode(protoReader));
                        break;
                    case 7:
                        protoBuilder.O3(Video.ADAPTER.decode(protoReader));
                        break;
                    case 8:
                        protoBuilder.N2(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 9:
                        protoBuilder.J3(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 10:
                        protoBuilder.j3(AwemeStatistics.ADAPTER.decode(protoReader));
                        break;
                    case 11:
                        protoBuilder.k3(AwemeStatus.ADAPTER.decode(protoReader));
                        break;
                    case 12:
                        protoBuilder.LLJJIJIIJIL(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 13:
                        protoBuilder.Q1(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 14:
                        protoBuilder.text_extra.add(TextExtraStruct.ADAPTER.decode(protoReader));
                        break;
                    case 15:
                        protoBuilder.l0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 16:
                        protoBuilder.q0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.T(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 18:
                        protoBuilder.r0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 19:
                        protoBuilder.G2(ShareInfo.ADAPTER.decode(protoReader));
                        break;
                    case 20:
                        protoBuilder.o0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 21:
                        protoBuilder.LLFZ(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.m0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        protoBuilder.p0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 24:
                        protoBuilder.video_labels.add(AwemeLabelModel.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        protoBuilder.V(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 26:
                        protoBuilder.s0(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        protoBuilder.LLZZLLIL(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 28:
                        protoBuilder.A1(PoiStruct.ADAPTER.decode(protoReader));
                        break;
                    case 29:
                        protoBuilder.LLIIJLIL(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 30:
                        protoBuilder.LJJIJIIJIL(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 31:
                        protoBuilder.LLLJL(AwemeGDAdStruct.ADAPTER.decode(protoReader));
                        break;
                    case 32:
                        protoBuilder.j2(RelationDynamicLabel.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        protoBuilder.Z1(RedPacketStruct.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        protoBuilder.i(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        protoBuilder.LJJLL(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        protoBuilder.image_infos.add(ImageInfo.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        protoBuilder.o2(AwemeRiskModel.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        protoBuilder.J(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        protoBuilder.k0(UrlModel.ADAPTER.decode(protoReader));
                        break;
                    case 40:
                        protoBuilder.d3(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        protoBuilder.position.add(Position.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        protoBuilder.uniqid_position.add(Position.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        protoBuilder.comment_list.add(CommentStruct.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                        protoBuilder.LJJIII(ProtoAdapter.INT64.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                        protoBuilder.LJJIJLIJ(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                        protoBuilder.geofencing.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                        protoBuilder.n(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 48:
                        protoBuilder.H(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 49:
                        protoBuilder.a2(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 50:
                        protoBuilder.video_text.add(AwemeTextLabelModel.ADAPTER.decode(protoReader));
                        break;
                    case 51:
                        protoBuilder.e4(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 52:
                        protoBuilder.e3(SpecialSticker.ADAPTER.decode(protoReader));
                        break;
                    case 53:
                        protoBuilder.LJIIIZ(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 54:
                        protoBuilder.LJJZZI(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 55:
                        protoBuilder.label_top_text.add(AwemeTextLabelModel.ADAPTER.decode(protoReader));
                        break;
                    case 56:
                        protoBuilder.promotions.add(PromotionStruct.ADAPTER.decode(protoReader));
                        break;
                    case 57:
                        protoBuilder.m3(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 58:
                        protoBuilder.LLLIIIL(Aweme.ADAPTER.decode(protoReader));
                        break;
                    case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                        protoBuilder.LLLIIIIL(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 60:
                        protoBuilder.r2(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 61:
                        protoBuilder.q2(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case BaseNotice.CREATOR /* 62 */:
                        protoBuilder.LLLIIL(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                        protoBuilder.LLLLIL(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 64:
                        protoBuilder.D1(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 65:
                        protoBuilder.G1(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 66:
                        protoBuilder.nickname_position.add(Position.ADAPTER.decode(protoReader));
                        break;
                    case 67:
                        protoBuilder.challenge_position.add(Position.ADAPTER.decode(protoReader));
                        break;
                    case 68:
                        protoBuilder.W(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 69:
                        protoBuilder.LLD(DescendantsModel.ADAPTER.decode(protoReader));
                        break;
                    case 70:
                        protoBuilder.R1(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 71:
                        protoBuilder.LLLJ(GameInfo.ADAPTER.decode(protoReader));
                        break;
                    case 72:
                        protoBuilder.T0(MicroAppInfo.ADAPTER.decode(protoReader));
                        break;
                    case 73:
                        protoBuilder.q4(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 74:
                        protoBuilder.x0(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 75:
                        protoBuilder.w4(XiGuaTaskStruct.ADAPTER.decode(protoReader));
                        break;
                    case 76:
                        protoBuilder.LLLLIIIILLL(CommerceActivityStruct.ADAPTER.decode(protoReader));
                        break;
                    case 77:
                        protoBuilder.LIZJ(CommerceActivityStruct.ADAPTER.decode(protoReader));
                        break;
                    case 78:
                        protoBuilder.l3(NewFaceStickerStruct.ADAPTER.decode(protoReader));
                        break;
                    case 79:
                        protoBuilder.long_video.add(LongVideo.ADAPTER.decode(protoReader));
                        break;
                    case 80:
                        protoBuilder.X(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 81:
                        protoBuilder.d0(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 82:
                        protoBuilder.LLLLZLL(HotSearchInfo.ADAPTER.decode(protoReader));
                        break;
                    case 83:
                        protoBuilder.h3(ProtoAdapter.INT64.decode(protoReader));
                        break;
                    case 84:
                        protoBuilder.n0(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 85:
                        protoBuilder.s4(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 86:
                        protoBuilder.E1(Preload.ADAPTER.decode(protoReader));
                        break;
                    case 87:
                        protoBuilder.i3(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 88:
                        protoBuilder.LJIIIIZZ(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 89:
                        protoBuilder.o1(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 90:
                        protoBuilder.g3(AwemeStarAtlas.ADAPTER.decode(protoReader));
                        break;
                    case 91:
                        protoBuilder.LL(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 92:
                        protoBuilder.LLLFFI(FloatingCardInfo.ADAPTER.decode(protoReader));
                        break;
                    case 93:
                        protoBuilder.interaction_stickers.add(InteractStickerStruct.ADAPTER.decode(protoReader));
                        break;
                    case 94:
                        protoBuilder.n1(OpenPlatformStruct.ADAPTER.decode(protoReader));
                        break;
                    case 95:
                        protoBuilder.LJII(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case BalanceExecutionNormalHighType0.ID /* 96 */:
                        protoBuilder.w3(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 97:
                        protoBuilder.v3(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 98:
                        protoBuilder.a3(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 99:
                        protoBuilder.U0(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 100:
                        protoBuilder.J1(PromotionOtherInfo.ADAPTER.decode(protoReader));
                        break;
                    case 101:
                        protoBuilder.origin_comment_ids.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 102:
                        protoBuilder.commerce_config_data.add(CommerceConfigData.ADAPTER.decode(protoReader));
                        break;
                    case 103:
                        protoBuilder.LJLJJL(CommerceStickerInfo.ADAPTER.decode(protoReader));
                        break;
                    case 104:
                        protoBuilder.LLILZIL(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 105:
                        protoBuilder.LLIFFJFJJ(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 106:
                        protoBuilder.P3(VideoControl.ADAPTER.decode(protoReader));
                        break;
                    case 107:
                        protoBuilder.g(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 108:
                        protoBuilder.LJ(ProtoAdapter.INT32.decode(protoReader));
                        break;
                    case 109:
                        protoBuilder.LJJIIZI(AwemeControl.ADAPTER.decode(protoReader));
                        break;
                    case 110:
                        protoBuilder.LLLLLLZ(ProtoAdapter.BOOL.decode(protoReader));
                        break;
                    case 111:
                        protoBuilder.LJIJ(Anchor.ADAPTER.decode(protoReader));
                        break;
                    case 112:
                        protoBuilder.LLJZIJLIL(RelationLabelNew.ADAPTER.decode(protoReader));
                        break;
                    case 113:
                        protoBuilder.V0(MixStruct.ADAPTER.decode(protoReader));
                        break;
                    case 114:
                        protoBuilder.b3(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 115:
                        protoBuilder.LLLLZLLIL(HotListStruct.ADAPTER.decode(protoReader));
                        break;
                    case 116:
                        protoBuilder.LJLJJI(AwemeCommerceStruct.ADAPTER.decode(protoReader));
                        break;
                    case 117:
                        protoBuilder.c1(AwemeNationalTask.ADAPTER.decode(protoReader));
                        break;
                    case 118:
                        protoBuilder.LJJIJL(BannerTip.ADAPTER.decode(protoReader));
                        break;
                    case 119:
                        protoBuilder.LIZ(AwemeACLShare.ADAPTER.decode(protoReader));
                        break;
                    default:
                        switch (iNextTag) {
                            case com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE /* 121 */:
                                protoBuilder.LJIJI(AnchorInfo.ADAPTER.decode(protoReader));
                                break;
                            case 122:
                                protoBuilder.d4(VPAInfoStruct.ADAPTER.decode(protoReader));
                                break;
                            case 123:
                                protoBuilder.LJJZ(LiveAwesomeSplashInfo.ADAPTER.decode(protoReader));
                                break;
                            case 124:
                                protoBuilder.h(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 125:
                                protoBuilder.i1(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 126:
                                protoBuilder.LJJJJJL(RoomFeedCellStruct.ADAPTER.decode(protoReader));
                                break;
                            case NitaOptAB.OPEN_ALL /* 127 */:
                                protoBuilder.E0(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 128:
                                protoBuilder.T3(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 129:
                                protoBuilder.N0(VideoMaskInfo.ADAPTER.decode(protoReader));
                                break;
                            case 130:
                                protoBuilder.z0(LinkMatch.ADAPTER.decode(protoReader));
                                break;
                            case 131:
                                protoBuilder.Y3(VideoReplyStruct.ADAPTER.decode(protoReader));
                                break;
                            case 132:
                                protoBuilder.anchors.add(AnchorCommonStruct.ADAPTER.decode(protoReader));
                                break;
                            case 133:
                                protoBuilder.hybrid_label.add(AwemeHybridLabelModel.ADAPTER.decode(protoReader));
                                break;
                            case 134:
                                protoBuilder.k2(AwemeRelationRecommendModel.ADAPTER.decode(protoReader));
                                break;
                            case 135:
                                protoBuilder.L3(UserProfileInitInfo.ADAPTER.decode(protoReader));
                                break;
                            case 136:
                                protoBuilder.r4(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 137:
                                protoBuilder.LLII(HotSearchInfo.ADAPTER.decode(protoReader));
                                break;
                            case 138:
                                protoBuilder.LJJIIZ(AwemeACLShare.ADAPTER.decode(protoReader));
                                break;
                            case 139:
                                protoBuilder.LIZIZ(AwemeActivity.ADAPTER.decode(protoReader));
                                break;
                            case 140:
                                protoBuilder.o3(StoryGroupStruct.ADAPTER.decode(protoReader));
                                break;
                            case 141:
                                protoBuilder.P(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 142:
                                protoBuilder.h4(VisionSearch.ADAPTER.decode(protoReader));
                                break;
                            case 143:
                                protoBuilder.f0(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 144:
                                protoBuilder.LJJLJLI(CloudGameStruct.ADAPTER.decode(protoReader));
                                break;
                            case 145:
                                protoBuilder.M2(ShareTask.ADAPTER.decode(protoReader));
                                break;
                            case 146:
                                protoBuilder.P1(RapidRedPacketStruct.ADAPTER.decode(protoReader));
                                break;
                            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                                protoBuilder.X2(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 148:
                                protoBuilder.r3(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 149:
                                protoBuilder.p(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 150:
                                protoBuilder.geofencing_regions.add(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 151:
                                protoBuilder.LJJLIIJ(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 152:
                                protoBuilder.LLLIIII(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 153:
                                protoBuilder.G0(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 154:
                                protoBuilder.LLLLLLZZ(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 155:
                                protoBuilder.O0(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 156:
                                protoBuilder.P0(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 157:
                                protoBuilder.S(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 158:
                                protoBuilder.s3(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 159:
                                protoBuilder.j(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case BalanceExecutionNormalLow.ID /* 160 */:
                                protoBuilder.LJJJJJ(HotSearchEntity.ADAPTER.decode(protoReader));
                                break;
                            case 161:
                                protoBuilder.d1(NearbyCircleTipStruct.ADAPTER.decode(protoReader));
                                break;
                            case 162:
                                protoBuilder.e1(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 163:
                                protoBuilder.LJJIL(TcBonus.ADAPTER.decode(protoReader));
                                break;
                            case 164:
                                protoBuilder.b4(VisualSearch.ADAPTER.decode(protoReader));
                                break;
                            case 165:
                                protoBuilder.X3(TCVideoRedPacketStruct.ADAPTER.decode(protoReader));
                                break;
                            case 166:
                                protoBuilder.LLLLLJIL(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 167:
                                protoBuilder.u(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 168:
                                protoBuilder.x3(TC21InteractiveVideoStruct.ADAPTER.decode(protoReader));
                                break;
                            case 169:
                                protoBuilder.B3(ReadingBarStruct.ADAPTER.decode(protoReader));
                                break;
                            case 170:
                                protoBuilder.Z3(VideoSafetyControl.ADAPTER.decode(protoReader));
                                break;
                            case 171:
                                protoBuilder.N3(VSEpisodeStruct.ADAPTER.decode(protoReader));
                                break;
                            case 172:
                                protoBuilder.f4(VSBarStruct.ADAPTER.decode(protoReader));
                                break;
                            case 173:
                                protoBuilder.d(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 174:
                                protoBuilder.v4(XiguaRelatedBarStruct.ADAPTER.decode(protoReader));
                                break;
                            case 175:
                                protoBuilder.LJIIZILJ(AncestorInfoStruct.ADAPTER.decode(protoReader));
                                break;
                            case 176:
                                protoBuilder.LLJJJJ(FamiliarActivityStruct.ADAPTER.decode(protoReader));
                                break;
                            default:
                                switch (iNextTag) {
                                    case 179:
                                        protoBuilder.LLILL(EffectGuideStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case 180:
                                        protoBuilder.images.add(ImageUrlStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case 181:
                                        protoBuilder.x1(PoiBizStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case 182:
                                        protoBuilder.h1(ProtoAdapter.BOOL.decode(protoReader));
                                        break;
                                    case 183:
                                        protoBuilder.N1(QuestionnaireStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case 184:
                                        protoBuilder.LLLLZ(ProtoAdapter.INT32.decode(protoReader));
                                        break;
                                    case 185:
                                        protoBuilder.LLJJJ(FakeHorizontalStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case 186:
                                        protoBuilder.LLIIJI(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 187:
                                        protoBuilder.LLLLLILLIL(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 188:
                                        protoBuilder.w(ProtoAdapter.BOOL.decode(protoReader));
                                        break;
                                    case 189:
                                        protoBuilder.e2(RelatedSearchBarStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                                        protoBuilder.B0(AwemeLiteStruct.ADAPTER.decode(protoReader));
                                        break;
                                    case 191:
                                        protoBuilder.LLZILL(ImpressionStruct.ADAPTER.decode(protoReader));
                                        break;
                                    default:
                                        switch (iNextTag) {
                                            case 193:
                                                protoBuilder.LLLLLIL(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 194:
                                                protoBuilder.LLLLJI(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 195:
                                                protoBuilder.k(ProtoAdapter.BOOL.decode(protoReader));
                                                break;
                                            case 196:
                                                protoBuilder.z2(SeriesStructV2.ADAPTER.decode(protoReader));
                                                break;
                                            case 197:
                                                protoBuilder.q3(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case 198:
                                                protoBuilder.F2(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 199:
                                                protoBuilder.e0(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                                                protoBuilder.LJJLIIIJLLLLLLLZ(CircleTipStruct.ADAPTER.decode(protoReader));
                                                break;
                                            case 201:
                                                protoBuilder.z(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case 202:
                                                protoBuilder.LLLLLLLZIL(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case 203:
                                                protoBuilder.LLLLIILLL(GrootBottomBarInfo.ADAPTER.decode(protoReader));
                                                break;
                                            case 204:
                                                protoBuilder.Y1(RecommendTemplateStruct.ADAPTER.decode(protoReader));
                                                break;
                                            case 205:
                                                protoBuilder.T2(ShowFollowButton.ADAPTER.decode(protoReader));
                                                break;
                                            case 206:
                                                protoBuilder.LLLLII(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 207:
                                                protoBuilder.LLF(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 208:
                                                protoBuilder.O1(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 209:
                                                protoBuilder.t0(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 210:
                                                protoBuilder.z1(PoiFootprintStruct.ADAPTER.decode(protoReader));
                                                break;
                                            case 211:
                                                protoBuilder.g4(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case 212:
                                                protoBuilder.p3(ProtoAdapter.STRING.decode(protoReader));
                                                break;
                                            case 213:
                                                protoBuilder.LLJLL(FeedDiversitySurvey.ADAPTER.decode(protoReader));
                                                break;
                                            default:
                                                switch (iNextTag) {
                                                    case 215:
                                                        protoBuilder.W2(ProtoAdapter.BOOL.decode(protoReader));
                                                        break;
                                                    case 216:
                                                        protoBuilder.d2(RelatedRecom.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 217:
                                                        protoBuilder.LLLLILI(GuideBtnStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 218:
                                                        protoBuilder.u3(SuggestWords.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 219:
                                                        protoBuilder.social_tag_list.add(SocialTagStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 220:
                                                        protoBuilder.b0(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 221:
                                                        protoBuilder.O2(Aweme.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 222:
                                                        protoBuilder.LJJJ(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 223:
                                                        protoBuilder.LLIIIZ(Aweme.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 224:
                                                        protoBuilder.LLIIIL(ProtoAdapter.BOOL.decode(protoReader));
                                                        break;
                                                    case 225:
                                                        protoBuilder.e(ProtoAdapter.BOOL.decode(protoReader));
                                                        break;
                                                    case 226:
                                                        protoBuilder.LLLILZLLLI(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 227:
                                                        protoBuilder.LJLI(CommentPermissionInfo.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 228:
                                                        protoBuilder.o4(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 229:
                                                        protoBuilder.j1(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 230:
                                                        protoBuilder.LJIIJJI(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 231:
                                                        protoBuilder.original_images.add(ImageUrlStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 232:
                                                        protoBuilder.D0(LiveFeedbackCard.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 233:
                                                        protoBuilder.standard_bar_info_list.add(StandardBarInfoStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 234:
                                                        protoBuilder.C(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 235:
                                                        protoBuilder.LJJJJIZL(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 236:
                                                        protoBuilder.f1(NearbyBubbleStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 237:
                                                        protoBuilder.V2(ProtoAdapter.BOOL.decode(protoReader));
                                                        break;
                                                    case 238:
                                                        protoBuilder.LLJLLIL(FeedEventCardInfo.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 239:
                                                        protoBuilder.LLJJIJIL(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case ReportExperiment.MASK_REPORT /* 240 */:
                                                        protoBuilder.img_bitrate.add(ImageGearedStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 241:
                                                        protoBuilder.Z0(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 242:
                                                        protoBuilder.LJIIL(AdmireAuth.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 243:
                                                        protoBuilder.F1(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    case 244:
                                                        protoBuilder.l2(RelevantLive.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 245:
                                                        protoBuilder.LLJJIJI(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 246:
                                                        protoBuilder.LLFF(DiggLottie.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 247:
                                                        protoBuilder.c2(RelatedMusicAnchorStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 248:
                                                        protoBuilder.LLLZLL(ImageAlbumMusicInfo.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 249:
                                                        protoBuilder.video_tag.add(VideoTagStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 250:
                                                        protoBuilder.U1(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 251:
                                                        protoBuilder.j0(KnowledgeBar.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 252:
                                                        protoBuilder.LJLIIL(ReadingBarStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 253:
                                                        protoBuilder.c0(ItemProductRelatedInfoStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 254:
                                                        protoBuilder.LLLLZIL(HotCommentStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 255:
                                                        protoBuilder.music_guidance_tag_list.add(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 256:
                                                        protoBuilder.LJLILLLLZI(XiguaRelatedBarStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 257:
                                                        protoBuilder.t3(ProtoAdapter.INT32.decode(protoReader));
                                                        break;
                                                    case 258:
                                                        protoBuilder.chapter_list.add(ChapterInfo.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 259:
                                                        protoBuilder.R(ProtoAdapter.BOOL.decode(protoReader));
                                                        break;
                                                    case 260:
                                                        protoBuilder.LLLILZ(FromNearbyBarStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 261:
                                                        protoBuilder.s1(OriginalAudioStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 262:
                                                        protoBuilder.K3(ProtoAdapter.INT64.decode(protoReader));
                                                        break;
                                                    case 263:
                                                        protoBuilder.LLJLIL(FeedComponentCtrl.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 264:
                                                        protoBuilder.Q3(DiaryStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 265:
                                                        protoBuilder.LLJLILLLLZIIL(FeedComponentHideCtrl.ADAPTER.decode(protoReader));
                                                        break;
                                                    case 266:
                                                        protoBuilder.LJLL(ProtoAdapter.STRING.decode(protoReader));
                                                        break;
                                                    default:
                                                        switch (iNextTag) {
                                                            case 277:
                                                                protoBuilder.LLFII(DislikeDynamicReasonList.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 278:
                                                                protoBuilder.W3(VideoNodeInfoStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 279:
                                                                protoBuilder.LLZZ(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 280:
                                                                protoBuilder.u4(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 281:
                                                                protoBuilder.G(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 282:
                                                                protoBuilder.LJLLJ(CooperationInfoStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 283:
                                                                protoBuilder.S2(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 284:
                                                                protoBuilder.LLJL(FeedCommentConfigStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 285:
                                                                protoBuilder.X1(RecommendReasonData.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 286:
                                                                protoBuilder.s(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 287:
                                                                protoBuilder.b1(MusicPromoteCommentAnchorStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 288:
                                                                protoBuilder.f2(RelatedVideoStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 289:
                                                                protoBuilder.LJIIJ(AddicStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 290:
                                                                protoBuilder.LJJJJZ(CFGroupStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 291:
                                                                protoBuilder.LJJJJZI(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 292:
                                                                protoBuilder.dislike_dimension_list.add(DislikeDimensionStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 293:
                                                                protoBuilder.v1(PhotoSearchEntrance.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 294:
                                                                protoBuilder.A0(ProtoAdapter.INT64.decode(protoReader));
                                                                break;
                                                            case 295:
                                                                protoBuilder.LJLZ(DanmakuControlStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 296:
                                                                protoBuilder.ad_candidates.add(Aweme.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 297:
                                                                protoBuilder.x(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 298:
                                                                protoBuilder.L0(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 299:
                                                                protoBuilder.J0(LVideoBriefStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 300:
                                                                protoBuilder.LLLII(FollowUnreadStuct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 301:
                                                                protoBuilder.LJLLI(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 302:
                                                                protoBuilder.LJLJL(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 303:
                                                                protoBuilder.LLJJJJJIL(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 304:
                                                                protoBuilder.h0(ItemWarnNotificationStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 305:
                                                                protoBuilder.H1(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 306:
                                                                protoBuilder.I1(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 307:
                                                                protoBuilder.LLLLLLLLL(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 308:
                                                                protoBuilder.m1(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 309:
                                                                protoBuilder.l1(NowPostInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 310:
                                                                protoBuilder.jump_tab_info_list.add(JumpTabInfoStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 311:
                                                                protoBuilder.L2(ShareRiskWarningStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 312:
                                                                protoBuilder.m2(RemindIconStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 313:
                                                                protoBuilder.LLLLLJLJLL(GuideSceneInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 314:
                                                                protoBuilder.LJJLJ(ClipPagingStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 315:
                                                                protoBuilder.LJIJJLI(AnimatedImageStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 316:
                                                                protoBuilder.i4(VSearchTagStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 317:
                                                                protoBuilder.y4(YummeStatisticsStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 318:
                                                                protoBuilder.a0(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 319:
                                                                protoBuilder.U2(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 320:
                                                                protoBuilder.M1(PushPermissionButtonStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 321:
                                                                protoBuilder.LJJII(ProtoAdapter.INT64.decode(protoReader));
                                                                break;
                                                            case 322:
                                                                protoBuilder.I3(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 323:
                                                                protoBuilder.B2(SeriesItemPaidInfoStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 324:
                                                                protoBuilder.LLLILZJ(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 325:
                                                                protoBuilder.commerce_top_labels.add(CommerceLabelStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 326:
                                                                protoBuilder.LJLJI(CommerceLabelStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 327:
                                                                protoBuilder.w0(LightWeightSurveyInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 328:
                                                                protoBuilder.LJJIZ(BookBarStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 329:
                                                                protoBuilder.M3(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 330:
                                                                protoBuilder.M(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 331:
                                                                protoBuilder.LLLLLZIL(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 332:
                                                                protoBuilder.F(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 333:
                                                                protoBuilder.related_suggest_word.add(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 334:
                                                                protoBuilder.s2(SelectAiBarInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 335:
                                                                protoBuilder.t2(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 336:
                                                                protoBuilder.LLIIIILZ(DouyinPCHighlight.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 337:
                                                                protoBuilder.LJLLL(CoverImprData.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 338:
                                                                protoBuilder.f(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 339:
                                                                protoBuilder.LLIIL(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 340:
                                                                protoBuilder.D(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 341:
                                                                protoBuilder.interest_points.add(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 342:
                                                                protoBuilder.n4(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 343:
                                                                protoBuilder.LLIIII(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 344:
                                                                protoBuilder.LJJJJI(ProtoAdapter.INT64.decode(protoReader));
                                                                break;
                                                            case 345:
                                                                protoBuilder.LJIILJJIL(ProtoAdapter.STRING.decode(protoReader));
                                                                break;
                                                            case 346:
                                                                protoBuilder.p4(WebSelectInfoStruct.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 347:
                                                                protoBuilder.LLLI(FollowShootClipInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            default:
                                                                switch (iNextTag) {
                                                                    case 365:
                                                                        protoBuilder.LLJJI(EntertainmentVideoPaidWay.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    case 366:
                                                                        protoBuilder.LJZI(DebugLabel.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    case 367:
                                                                        protoBuilder.LJJLIL(ClaInfo.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    case 368:
                                                                        protoBuilder.y(ProtoAdapter.INT32.decode(protoReader));
                                                                        break;
                                                                    case 369:
                                                                        protoBuilder.D2(SeriesUgTaskStruct.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    case 370:
                                                                        protoBuilder.LLJILLL(ProtoAdapter.STRING.decode(protoReader));
                                                                        break;
                                                                    case 371:
                                                                        protoBuilder.LLJ(EntVideoDetailStruct.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    default:
                                                                        if (iNextTag == 2001) {
                                                                            protoBuilder.LLL(ProtoAdapter.STRING.decode(protoReader));
                                                                            break;
                                                                        } else if (iNextTag != 2002) {
                                                                            switch (iNextTag) {
                                                                                case 377:
                                                                                    protoBuilder.LLZLI(VideoInsertionAdConfig.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 378:
                                                                                    protoBuilder.x2(SeriesBasicInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 379:
                                                                                    protoBuilder.k4(HangoutTagInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 380:
                                                                                    protoBuilder.b2(RelatedCollectsInfoStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 381:
                                                                                    protoBuilder.LLLLLL(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 382:
                                                                                    protoBuilder.i2(RelatedXiguaGuideStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 383:
                                                                                    protoBuilder.LLLZLZ(ImageCommentStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 384:
                                                                                    protoBuilder.C1(PreAggregationStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 385:
                                                                                    protoBuilder.c4(VisualSearchStructV3.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 386:
                                                                                    protoBuilder.tts_id_list.add(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 387:
                                                                                    protoBuilder.ref_tts_id_list.add(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 388:
                                                                                    protoBuilder.voice_modify_id_list.add(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 389:
                                                                                    protoBuilder.ref_voice_modify_id_list.add(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 390:
                                                                                    protoBuilder.LJJ(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 391:
                                                                                    protoBuilder.LJJIJIIJI(AwemeListenStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 392:
                                                                                    protoBuilder.LJIL(ArticleInfoStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 393:
                                                                                    protoBuilder.v(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 394:
                                                                                    protoBuilder.P2(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 395:
                                                                                    protoBuilder.g2(RelatedVideoExtraStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 396:
                                                                                    protoBuilder.U3(VideoGameDataChannelConfigStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 397:
                                                                                    protoBuilder.y1(PoiDcardStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 398:
                                                                                    protoBuilder.LLLLLLIL(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 399:
                                                                                    protoBuilder.dislike_dimension_list_v2.add(DislikeStructOpt.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 400:
                                                                                    protoBuilder.LLJJJIL(FallCardStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 401:
                                                                                    protoBuilder.LJIJJ(AwemeAnchorListStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 402:
                                                                                    protoBuilder.LLIILII(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 403:
                                                                                    protoBuilder.LLIILZL(EcoSystemSurveyInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 404:
                                                                                    protoBuilder.y0(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 405:
                                                                                    protoBuilder.LLLLZLLLI(HotsoonInfoAweme.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 406:
                                                                                    protoBuilder.LLLLL(GuideBtnStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 407:
                                                                                    protoBuilder.LLZIL(ImageRelatedCardStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 408:
                                                                                    protoBuilder.LLI(DistributeCircleStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 409:
                                                                                    protoBuilder.R3(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 410:
                                                                                    protoBuilder.H0(ProtoAdapter.DOUBLE.decode(protoReader));
                                                                                    break;
                                                                                case 411:
                                                                                    protoBuilder.LJJIFFI(AuthorAbInfoStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 412:
                                                                                    protoBuilder.LLLZIL(IMShareStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 413:
                                                                                    protoBuilder.LLIL(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 414:
                                                                                    protoBuilder.LJLIL(CommentWordsRecommendStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 415:
                                                                                    protoBuilder.LLILLIZIL(EffectGuideStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 416:
                                                                                    protoBuilder.m(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 417:
                                                                                    protoBuilder.LLLZZ(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 418:
                                                                                    protoBuilder.yumme_recreason.add(YummeRecReason.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 419:
                                                                                    protoBuilder.o(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 420:
                                                                                    protoBuilder.N(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 421:
                                                                                    protoBuilder.O(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 422:
                                                                                    protoBuilder.slides_music_beats.add(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 423:
                                                                                    protoBuilder.f3(SpecialImageStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 424:
                                                                                    protoBuilder.Q0(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 425:
                                                                                    protoBuilder.x4(YummeMixInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 426:
                                                                                    protoBuilder.reply_smart_emojis.add(ItemSmartEmojiStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 427:
                                                                                    protoBuilder.LLLLZI(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 428:
                                                                                    protoBuilder.q(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 429:
                                                                                    protoBuilder.Z(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 430:
                                                                                    protoBuilder.LJZ(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 431:
                                                                                    protoBuilder.LJJL(ChanFeedVideoStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 432:
                                                                                    protoBuilder.LIZLLL(ProtoAdapter.INT64.decode(protoReader));
                                                                                    break;
                                                                                case 433:
                                                                                    protoBuilder.C0(LiveAppointmentDetail.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 434:
                                                                                    protoBuilder.LJIILLIIL(AwemeAigcStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 435:
                                                                                    protoBuilder.create_scale_type.add(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 436:
                                                                                    protoBuilder.r(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 437:
                                                                                    protoBuilder.im_shared_uid_list.add(ProtoAdapter.INT64.decode(protoReader));
                                                                                    break;
                                                                                case 438:
                                                                                    protoBuilder.S1(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 439:
                                                                                    protoBuilder.t(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 440:
                                                                                    protoBuilder.LLILLL(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 441:
                                                                                    protoBuilder.LJJZZIII(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 442:
                                                                                    protoBuilder.LLILII(EcomVideoBizInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 443:
                                                                                    protoBuilder.l4(WatchLaterInfoStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 444:
                                                                                    protoBuilder.w1(com.ss.ugc.aweme.PlayProgressStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 445:
                                                                                    protoBuilder.c(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 446:
                                                                                    protoBuilder.LJJLIIIJLJLI(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 447:
                                                                                    protoBuilder.V3(VideoInteractInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 448:
                                                                                    protoBuilder.LLLLJ(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 449:
                                                                                    protoBuilder.LLJZ(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 450:
                                                                                    protoBuilder.LLJJLIIIJLLLLLLLZ(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 451:
                                                                                    protoBuilder.S3(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 452:
                                                                                    protoBuilder.H3(UniversalFeedPopSurveyInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 453:
                                                                                    protoBuilder.LLJIJIL(EnterpriseImStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 454:
                                                                                    protoBuilder.u2(SelectEpisodeButtonStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 455:
                                                                                    protoBuilder.LLJJL(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 456:
                                                                                    protoBuilder.g1(NearbyVideoAttribute.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 457:
                                                                                    protoBuilder.LJJLIIIJL(ContentChargeStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 458:
                                                                                    protoBuilder.LLJILJILJ(EntertainmentProductStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 459:
                                                                                    protoBuilder.LJJJJ(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 460:
                                                                                    protoBuilder.g0(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 461:
                                                                                    protoBuilder.LJJJZ(ChanFeedLiveStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 462:
                                                                                    protoBuilder.LLLF(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 463:
                                                                                    protoBuilder.U(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 464:
                                                                                    protoBuilder.L(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 465:
                                                                                    protoBuilder.E2(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 466:
                                                                                    protoBuilder.K2(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 467:
                                                                                    protoBuilder.LJLLLLLL(CrowdPayControllerInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 468:
                                                                                    protoBuilder.q1(ProtoAdapter.INT64.decode(protoReader));
                                                                                    break;
                                                                                case 469:
                                                                                    protoBuilder.LLJJJJLIIL(FastReplyData.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 470:
                                                                                    protoBuilder.LLJLLL(FeedFlowControllerInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 471:
                                                                                    protoBuilder.LJJLIIIJJIZ(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 472:
                                                                                    protoBuilder.LJJJLZIJ(ChanFeedExtraStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 473:
                                                                                    protoBuilder.L1(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 474:
                                                                                    protoBuilder.p2(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 475:
                                                                                    protoBuilder.T1(RecWordStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 476:
                                                                                    protoBuilder.LJJJLIIL(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 477:
                                                                                    protoBuilder.LJJJLL(ProtoAdapter.INT64.decode(protoReader));
                                                                                    break;
                                                                                case 478:
                                                                                    protoBuilder.t4(XiGuaBaseInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 479:
                                                                                    protoBuilder.LLZZZIL(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 480:
                                                                                    protoBuilder.M0(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 481:
                                                                                    protoBuilder.Y0(MusicCardInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 482:
                                                                                    protoBuilder.W0(ProtoAdapter.INT64.decode(protoReader));
                                                                                    break;
                                                                                case 483:
                                                                                    protoBuilder.LLLL(GeneralLabelStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 484:
                                                                                    protoBuilder.LJJLIIIJILLIZJL(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 485:
                                                                                    protoBuilder.LJL(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 486:
                                                                                    protoBuilder.LLLIL(FriendRecommendInfoStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 487:
                                                                                    protoBuilder.j4(WannaInterButtonStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 488:
                                                                                    protoBuilder.a(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 489:
                                                                                    protoBuilder.LJFF(AdChargeConfig.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 490:
                                                                                    protoBuilder.I(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 491:
                                                                                    protoBuilder.relation_labels.add(RelationDynamicLabel.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 492:
                                                                                    protoBuilder.n2(ProtoAdapter.STRING.decode(protoReader));
                                                                                    break;
                                                                                case 493:
                                                                                    protoBuilder.LLLZZIL(ImageInsCreationInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 494:
                                                                                    protoBuilder.LLILZ(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                case 495:
                                                                                    protoBuilder.LLZL(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 496:
                                                                                    protoBuilder.LLLLLLJ(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 497:
                                                                                    protoBuilder.m4(WatchLaterRecommendTipsStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 498:
                                                                                    protoBuilder.LJLLILLLL(Aweme.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 499:
                                                                                    protoBuilder.a4(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case LivePhotoEditExperiments.DEFAULT /* 500 */:
                                                                                    protoBuilder.LLLLLLL(ProtoAdapter.INT32.decode(protoReader));
                                                                                    break;
                                                                                case 501:
                                                                                    protoBuilder.trends_infos.add(TrendsInfo.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 502:
                                                                                    protoBuilder.G3(UnifiedMusicGroupStruct.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case 503:
                                                                                    protoBuilder.R0(UrlModel.ADAPTER.decode(protoReader));
                                                                                    break;
                                                                                case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                                                                                    protoBuilder.LLLLLZL(ProtoAdapter.BOOL.decode(protoReader));
                                                                                    break;
                                                                                default:
                                                                                    switch (iNextTag) {
                                                                                        case 1086:
                                                                                            protoBuilder.LLJILJIL(PreviewConfig.ADAPTER.decode(protoReader));
                                                                                            break;
                                                                                        case 1087:
                                                                                            protoBuilder.LLLIZZ(GalileoPadTextcropStruct.ADAPTER.decode(protoReader));
                                                                                            break;
                                                                                        case 1088:
                                                                                            protoBuilder.LLILIL(ProtoAdapter.STRING.decode(protoReader));
                                                                                            break;
                                                                                        case 1089:
                                                                                            protoBuilder.F3(UgcTrendsGameInfo.ADAPTER.decode(protoReader));
                                                                                            break;
                                                                                        case 1090:
                                                                                            protoBuilder.S0(MetaInfoStruct.ADAPTER.decode(protoReader));
                                                                                            break;
                                                                                        case 1091:
                                                                                            protoBuilder.B(ProtoAdapter.INT32.decode(protoReader));
                                                                                            break;
                                                                                        case 1092:
                                                                                            protoBuilder.A(ProtoAdapter.INT32.decode(protoReader));
                                                                                            break;
                                                                                        case 1093:
                                                                                            protoBuilder.LJJJJLI(ProtoAdapter.INT32.decode(protoReader));
                                                                                            break;
                                                                                        case 1094:
                                                                                            protoBuilder.n3(ProtoAdapter.INT32.decode(protoReader));
                                                                                            break;
                                                                                        case 1095:
                                                                                            protoBuilder.i0(Music.ADAPTER.decode(protoReader));
                                                                                            break;
                                                                                        default:
                                                                                            switch (iNextTag) {
                                                                                                case 999:
                                                                                                    protoBuilder.K(ProtoAdapter.BOOL.decode(protoReader));
                                                                                                    break;
                                                                                                case 1000:
                                                                                                    protoBuilder.LLZLL(InteractBarStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1001:
                                                                                                    protoBuilder.LLZZJLIL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1002:
                                                                                                    protoBuilder.LLLZL(IMShortcutShareInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1003:
                                                                                                    protoBuilder.V1(RecommendChapterInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1004:
                                                                                                    protoBuilder.LJJLIIIIJ(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1005:
                                                                                                    protoBuilder.LJJLIIIJJI(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1006:
                                                                                                    protoBuilder.share_rank_sec_uid_list.add(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1007:
                                                                                                    protoBuilder.I0(LVideoAdChargeInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1008:
                                                                                                    protoBuilder.LJI(AdChargePassiveUnlockConfig.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1009:
                                                                                                    protoBuilder.LJLJLJ(CommonBtnStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1010:
                                                                                                    protoBuilder.l(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1011:
                                                                                                    protoBuilder.u0(LifeAnchorShowExtra.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1012:
                                                                                                    protoBuilder.LLLZ(HotspotAnchorStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1013:
                                                                                                    protoBuilder.LLLIILIL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1014:
                                                                                                    protoBuilder.LJIILIIL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1015:
                                                                                                    protoBuilder.LLZ(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1016:
                                                                                                    protoBuilder.k1(NovelCommentBarInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1017:
                                                                                                    protoBuilder.Y(ItemEpisodeInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1018:
                                                                                                    protoBuilder.LLZLLIL(InteractCardStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1019:
                                                                                                    protoBuilder.LLJJ(EntertainmentUIConfig.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1020:
                                                                                                    protoBuilder.LLJI(ItemEntVIPChargeInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1021:
                                                                                                    protoBuilder.LLIZLLLIL(ItemEntRightInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1022:
                                                                                                    protoBuilder.LJJJJL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1023:
                                                                                                    protoBuilder.c3(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1024:
                                                                                                    protoBuilder.u1(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1025:
                                                                                                    protoBuilder.chapter_bar_color.add(ChapterBarColorInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1026:
                                                                                                    protoBuilder.v0(LifePoiCommentTopBarStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1027:
                                                                                                    protoBuilder.J2(Aweme.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1028:
                                                                                                    protoBuilder.I2(CommentStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1029:
                                                                                                    protoBuilder.H2(SharePostInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1030:
                                                                                                    protoBuilder.LJLJJLL(CommonAnchorStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1031:
                                                                                                    protoBuilder.B1(ItemPreAccessChargeInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1032:
                                                                                                    protoBuilder.LLLLLZ(ProtoAdapter.BOOL.decode(protoReader));
                                                                                                    break;
                                                                                                case 1033:
                                                                                                    protoBuilder.LLLFF(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1034:
                                                                                                    protoBuilder.LLLLLLLLLL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1035:
                                                                                                    protoBuilder.LLILZLL(EntertainmentLogExtraStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1036:
                                                                                                    protoBuilder.E3(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1037:
                                                                                                    protoBuilder.LLLZI(HotspotAnchorStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1038:
                                                                                                    protoBuilder.y2(SeriesHighlight.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1039:
                                                                                                    protoBuilder.LJJIJIL(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1040:
                                                                                                    protoBuilder.p1(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1041:
                                                                                                    protoBuilder.LLLLIILL(GrantByStrategyConfig.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1042:
                                                                                                    protoBuilder.R2(ProtoAdapter.BOOL.decode(protoReader));
                                                                                                    break;
                                                                                                case 1043:
                                                                                                    protoBuilder.LLIIIJ(DouyinSelectRelatedStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1044:
                                                                                                    protoBuilder.Z2(SicilyCommentBar.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1045:
                                                                                                    protoBuilder.LJJJIL(ProtoAdapter.BOOL.decode(protoReader));
                                                                                                    break;
                                                                                                case 1046:
                                                                                                    protoBuilder.LJLIIIL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1047:
                                                                                                    protoBuilder.D3(TrendsMusicInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1048:
                                                                                                    protoBuilder.mv_info.add(MvInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1049:
                                                                                                    protoBuilder.K1(PublishPlusAlienation.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1050:
                                                                                                    protoBuilder.W1(ProtoAdapter.BOOL.decode(protoReader));
                                                                                                    break;
                                                                                                case 1051:
                                                                                                    protoBuilder.K0(LynxCardStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1052:
                                                                                                    protoBuilder.r1(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1053:
                                                                                                    protoBuilder.LLLLIIL(GofeedBizStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1054:
                                                                                                    protoBuilder.LLLJIL(GameTagSetStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1055:
                                                                                                    protoBuilder.a1(MusicEditButton.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1056:
                                                                                                    protoBuilder.LJLJLLL(ComponentControlInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1057:
                                                                                                    protoBuilder.LLILLJJLI(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1058:
                                                                                                    protoBuilder.LJJLI(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1059:
                                                                                                    protoBuilder.LLFFF(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1060:
                                                                                                    protoBuilder.z3(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1061:
                                                                                                    protoBuilder.A3(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1062:
                                                                                                    protoBuilder.LLZLLLL(FriendInteractionInfoStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1063:
                                                                                                    protoBuilder.A2(SeriesMaterialInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1064:
                                                                                                    protoBuilder.C2(SeriesPlayDetailInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1065:
                                                                                                    protoBuilder.LJJIIJZLJL(ProtoAdapter.BOOL.decode(protoReader));
                                                                                                    break;
                                                                                                case 1066:
                                                                                                    protoBuilder.C3(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1067:
                                                                                                    protoBuilder.LJJJJLL(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1068:
                                                                                                    protoBuilder.E(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1069:
                                                                                                    protoBuilder.Q2(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1070:
                                                                                                    protoBuilder.LLIZ(EntPaidTouchPointInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1071:
                                                                                                    protoBuilder.v2(SelectModelCoverStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1072:
                                                                                                    protoBuilder.F0(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1073:
                                                                                                    protoBuilder.h2(RelatedVideoInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1074:
                                                                                                    protoBuilder.Q(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1075:
                                                                                                    protoBuilder.LJJLIIIJ(ChapterData.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1076:
                                                                                                    protoBuilder.y3(TcrMatchSeriesInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1077:
                                                                                                    protoBuilder.LJIILL(AiSearchStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1078:
                                                                                                    protoBuilder.LLLFZ(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1079:
                                                                                                    protoBuilder.w2(SelectUGBarInfo.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1080:
                                                                                                    protoBuilder.LLZZZZ(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                case 1081:
                                                                                                    protoBuilder.LJJIIJ(ProtoAdapter.STRING.decode(protoReader));
                                                                                                    break;
                                                                                                case 1082:
                                                                                                    protoBuilder.Y2(SicilyCarouselBarInfoStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1083:
                                                                                                    protoBuilder.LLIIZ(EcomNonCartComponentStruct.ADAPTER.decode(protoReader));
                                                                                                    break;
                                                                                                case 1084:
                                                                                                    protoBuilder.LLJJIII(ProtoAdapter.INT32.decode(protoReader));
                                                                                                    break;
                                                                                                default:
                                                                                                    protoReader.skip();
                                                                                                    break;
                                                                                            }
                                                                                    }
                                                                            }
                                                                        } else {
                                                                            protoBuilder.b(ProtoAdapter.BOOL.decode(protoReader));
                                                                            break;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
            } else {
                protoBuilder.LLLZIIL(ImMsgPost.ADAPTER.decode(protoReader));
            }
        }
    }

    public static final class ProtoBuilder {
        public AwemeACLShare acl_info;
        public AwemeActivity activity;
        public CommerceActivityStruct activity_pendant;
        public Long activity_video_type;
        public Integer ad_aweme_source;
        public AdChargeConfig ad_charge_config;
        public AdChargePassiveUnlockConfig ad_charge_passive_unlock_config;
        public Integer ad_link_type;
        public String ad_order_id;
        public String ad_schedule;
        public AddicStruct addic_data;
        public String addic_info;
        public AdmireAuth admire_auth;
        public Integer ai_clone_switch;
        public String ai_memory_info;
        public AiSearchStruct ai_search_struct;
        public AwemeAigcStruct aigc_info;
        public AncestorInfoStruct ancestor_info;
        public Anchor anchor;
        public AnchorInfo anchor_info;
        public AwemeAnchorListStruct anchor_list;
        public AnimatedImageStruct animated_image_info;
        public ArticleInfoStruct article_info;
        public String authentication_token;
        public User author;
        public AuthorAbInfoStruct author_ab_info;
        public Long author_mask_tag;
        public Long author_user_id;
        public String avatar_info;
        public Boolean avoid_feed_pendant;
        public AwemeACLShare aweme_acl;
        public AwemeControl aweme_control;
        public String aweme_id;
        public AwemeListenStruct aweme_listen_struct;
        public Integer aweme_type;
        public String aweme_type_tags;
        public BannerTip banner_tip;
        public Integer bodydance_score;
        public TcBonus bonus;
        public BookBarStruct book_bar;
        public String boost_history_id;
        public Boolean can_cache_to_local;
        public String caption;
        public Long caption_template_id;
        public Integer category_da;
        public HotSearchEntity cell_hotsearch_data;
        public RoomFeedCellStruct cell_room;
        public Integer cert_label_style;
        public Integer cf_assets_type;
        public Integer cf_can_comment;
        public CFGroupStruct cf_group;
        public Integer cf_item_type;
        public String cf_text_notes;
        public Long cf_text_ttl;
        public ChanFeedExtraStruct chan_feed_extra;
        public ChanFeedLiveStruct chan_feed_live;
        public ChanFeedVideoStruct chan_feed_video;
        public String channel_track_param;
        public String chapter_abstract;
        public ChapterData chapter_data;
        public Integer chapter_gen_type;
        public Integer chapter_review_status;
        public Integer chapter_type;
        public ContentChargeStruct charge_info;
        public String chime_info;
        public CircleTipStruct circle_info;
        public String city;
        public ClaInfo cla_info;
        public ClipPagingStruct clip_paging;
        public CloudGameStruct cloud_game;
        public Boolean cmt_swt;
        public LiveAwesomeSplashInfo cny_info;
        public Integer collect_stat;
        public String collect_wait2see_btn_text;
        public String comment_common_data;
        public CommentPermissionInfo comment_permission_info;
        public Integer comment_protection_mode;
        public ReadingBarStruct comment_toutiao_reading_bar;
        public CommentWordsRecommendStruct comment_words_recommend;
        public XiguaRelatedBarStruct comment_xigua_related_bar;
        public CommerceLabelStruct commerce_below_label;
        public AwemeCommerceStruct commerce_info;
        public CommerceStickerInfo commerce_sticker_info;
        public CommonAnchorStruct common_anchor;
        public String common_bar_info;
        public CommonBtnStruct common_button;
        public ComponentControlInfo component_control;
        public String component_info;
        public String component_info_v2;
        public Aweme convert_aweme;
        public CooperationInfoStruct cooperation_info;
        public CoverImprData cover_impr_data;
        public Long create_time;
        public CrowdPayControllerInfo crowd_pay_controller_info;
        public DanmakuControlStruct danmaku_control;
        public Boolean dark_watermark_effect;
        public DebugLabel debug_label;
        public String desc;
        public String desc_language;
        public DescendantsModel descendants;
        public String digg_btn_type;
        public DiggLottie digg_lottie;
        public Integer disable_comment_chunk;
        public DislikeDynamicReasonList dislike_reason_list;
        public String distance;
        public DistributeCircleStruct distribute_circle;
        public Integer distribute_type;
        public HotSearchInfo dou_discount_mix_info;
        public Integer douplus_user_type;
        public DouyinPCHighlight douyin_p_c_highlight;
        public DouyinSelectRelatedStruct douyin_select_related_struct;
        public Boolean duet_aggregate_in_music_tab;
        public Aweme duet_origin_item;
        public String duet_origin_item_id;
        public Integer duration;
        public String dynamic_template_transition_path;
        public String eco_system_question;
        public EcoSystemSurveyInfo eco_system_survey_info;
        public EcomNonCartComponentStruct ecom_non_cart_component_struct;
        public String ecom_video_business_params;
        public EcomVideoBizInfo ecom_video_info;
        public String ecom_video_sample_info;
        public EffectGuideStruct effect_guide;
        public EffectGuideStruct effect_guide_v2;
        public String effect_social_data;
        public Boolean enable_affinity_fast_comment;
        public Boolean enable_comment_sticker_rec;
        public Boolean enable_top_view;
        public EntertainmentLogExtraStruct ent_log_extra;
        public EntPaidTouchPointInfo ent_paid_touch_point_info;
        public ItemEntRightInfo ent_right_info;
        public EntVideoDetailStruct ent_video_detail;
        public ItemEntVIPChargeInfo ent_vip_charge_info;
        public EnterpriseImStruct enterprise_im_info;
        public PreviewConfig entertainment_preview_config;
        public EntertainmentProductStruct entertainment_product_info;
        public String entertainment_recommend_info;
        public EntertainmentUIConfig entertainment_ui_config;
        public EntertainmentVideoPaidWay entertainment_video_paid_way;
        public Integer entertainment_video_type;
        public Integer external_video_type;
        public String extra;
        public String extra_info;
        public FakeHorizontalStruct fake_horizontal_info;
        public FallCardStruct fall_card_struct;
        public FamiliarActivityStruct familiar_activity;
        public Boolean fast_comment;
        public FastReplyData fast_reply_data;
        public String favour_rp_no;
        public Integer feed_button_show;
        public FeedCommentConfigStruct feed_comment_config;
        public FeedComponentCtrl feed_component_crtl;
        public FeedComponentHideCtrl feed_component_hide_ctrl;
        public FeedDiversitySurvey feed_diversity_survey;
        public FeedEventCardInfo feed_event_card_info;
        public FeedFlowControllerInfo feed_flow_controller_info;
        public Integer feed_label_show;
        public RelationLabelNew feed_relation_label;
        public String fingerprint;
        public String flash_mob_speak_id;
        public Integer flash_mob_trends;
        public FloatingCardInfo floating_card_content;
        public String follow_material_info;
        public FollowShootClipInfo follow_shoot_clip_info;
        public FollowUnreadStuct follow_unread_entrance;
        public Integer follow_up_type;
        public String forward_comment_id;
        public Aweme forward_item;
        public String forward_item_id;
        public Integer friend_interaction;
        public FriendRecommendInfoStruct friend_recommend_info;
        public FromNearbyBarStruct from_nearby_bar;
        public Boolean from_placer_insert;
        public String fullscreen_strategy;
        public GalileoPadTextcropStruct galileo_pad_textcrop;
        public GameInfo game_info;
        public GameTagSetStruct game_tag_info;
        public AwemeGDAdStruct gd_ad;
        public GeneralLabelStruct general_label;
        public String geohash;
        public CommerceActivityStruct gesture_red_packet;
        public GofeedBizStruct gofeed_biz_fields;
        public GrantByStrategyConfig grant_by_strategy_config;
        public GrootBottomBarInfo groot_bottom_bar_info;
        public String group_id;
        public GuideBtnStruct guide_btn;
        public Boolean guide_btn_can_share_to_group;
        public String guide_btn_config;
        public GuideBtnStruct guide_btn_dump;
        public String guide_btn_schema;
        public String guide_btn_text;
        public Integer guide_btn_type;
        public GuideSceneInfo guide_scene_info;
        public Integer has_business_prop;
        public Integer has_ecom_goods_card;
        public Integer has_image_sticker;
        public Integer has_image_template;
        public Integer has_related_rec;
        public Integer has_trends;
        public Integer has_viewed;
        public Boolean has_vs_entry;
        public Boolean hide_mix_entry;
        public Boolean hide_recommend_reason;
        public String highlights_content_id;
        public Boolean hit_n1_strategy;
        public Integer horizontal_type;
        public String host_raw_data;
        public HotCommentStruct hot_comment;
        public HotSearchInfo hot_info;
        public HotListStruct hot_list;
        public HotsoonInfoAweme hotsoon_info_aweme;
        public HotspotAnchorStruct hotspot_comment_entrance;
        public HotspotAnchorStruct hotspot_latest_progress_entrance;
        public ImMsgPost im_msg_post;
        public IMShareStruct im_share;
        public IMShortcutShareInfo im_shortcut_share_info;
        public ImageAlbumMusicInfo image_album_music_info;
        public ImageCommentStruct image_comment;
        public Integer image_crop_ctrl;
        public ImageInsCreationInfo image_ins_creation_info;
        public Integer image_item_quality_level;
        public ImageRelatedCardStruct image_related_card;
        public ImpressionStruct impression_data;
        public Integer incentive_item_type;
        public VideoInsertionAdConfig insertion_ad_config;
        public InteractBarStruct interact_bar;
        public InteractCardStruct interact_card;
        public FriendInteractionInfoStruct interactive_info;
        public String ip_attribution;
        public Integer is_24_story;
        public Boolean is_ads;
        public Boolean is_auto_play;
        public Integer is_avatar_live;
        public Boolean is_avoid_gold_pendant;
        public Boolean is_brief;
        public Boolean is_chime_video;
        public Boolean is_creator;
        public Boolean is_duet_sing;
        public Integer is_dynamic_template;
        public Integer is_effect_designer;
        public Boolean is_familiar;
        public Boolean is_fantasy;
        public Boolean is_first_video;
        public Boolean is_force_placed;
        public Integer is_friend_panel;
        public Integer is_gov_media_feed_component_ctrl;
        public Integer is_hash_tag;
        public Integer is_high_share_rate_feed;
        public Boolean is_horizontal;
        public Boolean is_host;
        public Integer is_im_shared_uid_rec;
        public Boolean is_image_beat;
        public Boolean is_image_beat_loop;
        public Boolean is_in_scope;
        public Boolean is_item_rounded_corner;
        public Boolean is_karaoke;
        public Boolean is_life_item;
        public Integer is_live_photo;
        public Integer is_meteor;
        public Integer is_moment_history;
        public Integer is_moment_story;
        public Integer is_multi_content;
        public Boolean is_music_backup;
        public Integer is_new_share;
        public Integer is_new_text_mode;
        public Boolean is_origin_text;
        public Boolean is_pgcshow;
        public Boolean is_recent_friend_item;
        public Boolean is_relieve;
        public Boolean is_set_bff_val;
        public Integer is_share_btn_recall;
        public Boolean is_share_post;
        public Boolean is_slides;
        public Integer is_slides_beat;
        public Integer is_story;
        public Integer is_stranger_story;
        public Boolean is_study_content;
        public Integer is_text_mode;
        public Integer is_top;
        public Boolean is_use_music;
        public Boolean is_vr;
        public Integer item_comment_settings;
        public Integer item_duet;
        public ItemEpisodeInfo item_episode_info;
        public String item_expand_data;
        public Integer item_mask_status;
        public String item_pitaya_param;
        public ItemProductRelatedInfoStruct item_product_related_info;
        public Integer item_react;
        public Integer item_share;
        public Integer item_stitch;
        public String item_title;
        public ItemWarnNotificationStruct item_warn_notification;
        public Music key_clip;
        public KnowledgeBar knowledge_bar;
        public UrlModel label_friend;
        public UrlModel label_large;
        public UrlModel label_music_starter;
        public String label_music_starter_text;
        public UrlModel label_origin_author;
        public UrlModel label_private;
        public UrlModel label_thumb;
        public UrlModel label_top;
        public String landing_page;
        public String libfinsert_task_id;
        public LifeAnchorShowExtra life_anchor_show_extra;
        public LifePoiCommentTopBarStruct life_comment_top_bar_info;
        public LightWeightSurveyInfo light_weight_survey_info;
        public String link_ad_data;
        public String link_digg_data;
        public LinkMatch link_match;
        public Long listen_video_status;
        public AwemeLiteStruct lite_info;
        public LiveAppointmentDetail live_appointment_info;
        public LiveFeedbackCard live_feedback_card;
        public String live_reason;
        public String live_sort_info;
        public String live_type;
        public Double low_active_recommend_share_score_rate;
        public LVideoAdChargeInfo lvideo_ad_charge_config;
        public LVideoBriefStruct lvideo_brief;
        public LynxCardStruct lynx_card_struct;
        public String main_arch_common;
        public Boolean mark_largely_following;
        public VideoMaskInfo mask_info;
        public Integer media_simid;
        public Long media_similar_id;
        public Integer media_type;
        public UrlModel medium_ai_cover_small;
        public MetaInfoStruct meta_info;
        public MicroAppInfo micro_app_info;
        public String misc_info;
        public MixStruct mix_info;
        public Long multi_images_auto_play_state;
        public Music music;
        public MusicCardInfo music_card_info;
        public String music_display_mapping_title;
        public MusicEditButton music_edit_button;
        public MusicPromoteCommentAnchorStruct music_promote_comment_anchor;
        public AwemeNationalTask national_task_info;
        public NearbyCircleTipStruct nearby_circle_tip_info;
        public Integer nearby_level;
        public NearbyBubbleStruct nearby_tab_bubble;
        public NearbyVideoAttribute nearby_video_attribute;
        public Boolean need_mark_friend;
        public Boolean need_vs_entry;
        public Integer no_selected_music;
        public NovelCommentBarInfo novel_comment_bar_info;
        public NowPostInfo now_post_info;
        public Integer now_post_type;
        public OpenPlatformStruct open_platform_info;
        public String open_platform_name;
        public String origin_duet_resource_uri;
        public Long original;
        public Integer original_anchor_type;
        public OriginalAudioStruct original_audio;
        public PauseModalInfo pause_modal_info;
        public Integer pc_guide_channel_id;
        public PhotoSearchEntrance photo_search_entrance;
        public com.ss.ugc.aweme.PlayProgressStruct play_progress;
        public PoiBizStruct poi_biz;
        public PoiDcardStruct poi_dcard_struct;
        public PoiFootprintStruct poi_footprint_info;
        public PoiStruct poi_info;
        public ItemPreAccessChargeInfo pre_access_charge_info;
        public PreAggregationStruct pre_aggregation_info;
        public String pre_forward_id;
        public Preload preload;
        public String press_panel_info;
        public Boolean prevent_download;
        public String preview_title;
        public Integer preview_video_status;
        public PromotionOtherInfo promotion_other_info;
        public PublishPlusAlienation publish_plus_alienation;
        public Integer publish_way;
        public PushPermissionButtonStruct push_permission_button;
        public QuestionnaireStruct questionnaire;
        public String quick_comment_type;
        public RapidRedPacketStruct rapid_red_packet;
        public Integer rate;
        public String raw_ad_data;
        public String raw_comment_data;
        public RecWordStruct rec_word_struct;
        public Integer recall_type;
        public RecommendChapterInfo recommend_chapter_info;
        public Boolean recommend_mate;
        public RecommendReasonData recommend_reason_data;
        public RecommendTemplateStruct recommend_template;
        public RedPacketStruct red_packet;
        public String region;
        public RelatedCollectsInfoStruct related_collects_info;
        public RelatedMusicAnchorStruct related_music_anchor;
        public RelatedRecom related_recom;
        public RelatedSearchBarStruct related_search_bar;
        public RelatedVideoStruct related_video;
        public RelatedVideoExtraStruct related_video_extra;
        public RelatedVideoInfo related_video_info;
        public RelatedXiguaGuideStruct related_xigua_guide;
        public RelationDynamicLabel relation_label;
        public AwemeRelationRecommendModel relation_recommend_info;
        public RelevantLive relevant_live;
        public RemindIconStruct remind_icon;
        public String resp_from;
        public AwemeRiskModel risk_infos;
        public Integer search_hashtag_line_breaking;
        public String segment_latitudes;
        public String segment_longitudes;
        public SelectAiBarInfo select_ai_bar;
        public Integer select_anchor_expanded_content;
        public SelectEpisodeButtonStruct select_episode_button;
        public SelectModelCoverStruct select_model_cover;
        public SelectUGBarInfo select_ug_bar;
        public SeriesBasicInfo series_basic_info;
        public SeriesHighlight series_highlight;
        public SeriesStructV2 series_info;
        public SeriesMaterialInfo series_material_info;
        public SeriesItemPaidInfoStruct series_paid_info;
        public SeriesPlayDetailInfo series_play_info;
        public SeriesUgTaskStruct series_ug_task;
        public Integer share_btn_recall_type;
        public String share_from;
        public ShareInfo share_info;
        public SharePostInfo share_post_info;
        public CommentStruct share_post_origin_comment;
        public Aweme share_post_origin_item;
        public String share_rec_extra;
        public ShareRiskWarningStruct share_risk_warning;
        public ShareTask share_task;
        public String share_url;
        public Aweme shared_item;
        public Integer shoot_camera_source;
        public String shoot_way;
        public Boolean show_add_mate_btn;
        public Integer show_collect_hint;
        public ShowFollowButton show_follow_button;
        public Boolean show_mix_collect_hint;
        public Boolean show_music_collect_button;
        public Boolean show_social_tag_arraw;
        public Boolean show_sticker_guide;
        public SicilyCarouselBarInfoStruct sicily_carousel_bar_info;
        public SicilyCommentBar sicily_comment_bar;
        public String simple_promotions;
        public String simple_shop_seeding;
        public String smart_emoji_extra;
        public String sort_label;
        public SpecialSticker sp_sticker;
        public SpecialImageStruct special_image_info;
        public AwemeStarAtlas star_atlas_info;
        public Long star_atlas_order_id;
        public String star_recommend_tag;
        public AwemeStatistics statistics;
        public AwemeStatus status;
        public NewFaceStickerStruct sticker_detail;
        public String stickers;
        public Integer story_disable_comment;
        public StoryGroupStruct story_group;
        public String story_section_id;
        public Integer story_source_type;
        public Integer story_ttl;
        public String story_ttl_label;
        public Integer story_ttl_minute;
        public SuggestWords suggest_words;
        public String take_down_desc;
        public Integer take_down_reason;
        public TC21InteractiveVideoStruct tc21_light_up;
        public TcrMatchSeriesInfo tcr_match_series_info;
        public Integer test_for_breaker;
        public String test_for_breaker_str;
        public ReadingBarStruct toutiao_reading_bar;
        public String trends_event_track;
        public TrendsMusicInfo trends_top_music;
        public String triangle_share_list_rank_map;
        public UgcTrendsGameInfo ugc_trends_game_info;
        public UnifiedMusicGroupStruct unified_music_group;
        public UniversalFeedPopSurveyInfo universal_feed_pop_survey_info;
        public Integer user_cert_label;
        public Integer user_digged;
        public Long user_digged_emoji;
        public UserProfileInitInfo user_profile_init_info;
        public Integer user_recommend_status;
        public VSEpisodeStruct variety_video;
        public Video video;
        public VideoControl video_control;
        public DiaryStruct video_diary_info;
        public String video_ecom_product_info;
        public String video_ecom_search_card_info;
        public String video_feed_tag;
        public VideoGameDataChannelConfigStruct video_game_data_channel_config;
        public VideoInteractInfo video_interact_info;
        public VideoNodeInfoStruct video_node_info;
        public TCVideoRedPacketStruct video_red_packet_info;
        public VideoReplyStruct video_reply_info;
        public VideoSafetyControl video_safety_check_control;
        public Integer video_share_edit_status;
        public VisualSearch visual_search;
        public VisualSearchStructV3 visual_search_info;
        public VPAInfoStruct vpa_info;
        public Integer vr_type;
        public VSBarStruct vs_bar;
        public Integer vs_distribute_type;
        public VisionSearch vs_entry;
        public VSearchTagStruct vtag_search;
        public WannaInterButtonStruct wanna_inter_button;
        public HangoutTagInfo wanna_tag;
        public WatchLaterInfoStruct watch_later_info;
        public WatchLaterRecommendTipsStruct watch_later_recommend_tips;
        public String web_operation_info;
        public String web_raw_data;
        public WebSelectInfoStruct web_select_info;
        public Boolean with_promotional_music;
        public Boolean with_survey;
        public Boolean without_watermark;
        public XiGuaBaseInfo xigua_base_info;
        public String xigua_extra_info;
        public XiguaRelatedBarStruct xigua_related_bar;
        public XiGuaTaskStruct xigua_task;
        public YummeMixInfo yumme_mix_info;
        public YummeStatisticsStruct yumme_statistics_info;
        public final Map<String, Object> map = new ConcurrentHashMap();
        public List<Challenge> cha_list = Internal.newMutableList();
        public List<TextExtraStruct> text_extra = Internal.newMutableList();
        public List<AwemeLabelModel> video_labels = Internal.newMutableList();
        public List<ImageInfo> image_infos = Internal.newMutableList();
        public List<Position> position = Internal.newMutableList();
        public List<Position> uniqid_position = Internal.newMutableList();
        public List<CommentStruct> comment_list = Internal.newMutableList();
        public List<String> geofencing = Internal.newMutableList();
        public List<AwemeTextLabelModel> video_text = Internal.newMutableList();
        public List<AwemeTextLabelModel> label_top_text = Internal.newMutableList();
        public List<PromotionStruct> promotions = Internal.newMutableList();
        public List<Position> nickname_position = Internal.newMutableList();
        public List<Position> challenge_position = Internal.newMutableList();
        public List<LongVideo> long_video = Internal.newMutableList();
        public List<InteractStickerStruct> interaction_stickers = Internal.newMutableList();
        public List<String> origin_comment_ids = Internal.newMutableList();
        public List<CommerceConfigData> commerce_config_data = Internal.newMutableList();
        public List<AnchorCommonStruct> anchors = Internal.newMutableList();
        public List<AwemeHybridLabelModel> hybrid_label = Internal.newMutableList();
        public List<String> geofencing_regions = Internal.newMutableList();
        public List<ImageUrlStruct> images = Internal.newMutableList();
        public List<SocialTagStruct> social_tag_list = Internal.newMutableList();
        public List<ImageUrlStruct> original_images = Internal.newMutableList();
        public List<StandardBarInfoStruct> standard_bar_info_list = Internal.newMutableList();
        public List<ImageGearedStruct> img_bitrate = Internal.newMutableList();
        public List<VideoTagStruct> video_tag = Internal.newMutableList();
        public List<Integer> music_guidance_tag_list = Internal.newMutableList();
        public List<ChapterInfo> chapter_list = Internal.newMutableList();
        public List<DislikeDimensionStruct> dislike_dimension_list = Internal.newMutableList();
        public List<Aweme> ad_candidates = Internal.newMutableList();
        public List<JumpTabInfoStruct> jump_tab_info_list = Internal.newMutableList();
        public List<CommerceLabelStruct> commerce_top_labels = Internal.newMutableList();
        public List<String> related_suggest_word = Internal.newMutableList();
        public List<String> interest_points = Internal.newMutableList();
        public List<String> tts_id_list = Internal.newMutableList();
        public List<String> ref_tts_id_list = Internal.newMutableList();
        public List<String> voice_modify_id_list = Internal.newMutableList();
        public List<String> ref_voice_modify_id_list = Internal.newMutableList();
        public List<DislikeStructOpt> dislike_dimension_list_v2 = Internal.newMutableList();
        public List<YummeRecReason> yumme_recreason = Internal.newMutableList();
        public List<Integer> slides_music_beats = Internal.newMutableList();
        public List<ItemSmartEmojiStruct> reply_smart_emojis = Internal.newMutableList();
        public List<String> create_scale_type = Internal.newMutableList();
        public List<Long> im_shared_uid_list = Internal.newMutableList();
        public List<RelationDynamicLabel> relation_labels = Internal.newMutableList();
        public List<TrendsInfo> trends_infos = Internal.newMutableList();
        public List<String> share_rank_sec_uid_list = Internal.newMutableList();
        public List<ChapterBarColorInfo> chapter_bar_color = Internal.newMutableList();
        public List<MvInfo> mv_info = Internal.newMutableList();

        public final Aweme LJJJI() {
            Object objFromJson;
            Aweme aweme = new Aweme();
            String str = this.aweme_id;
            if (str != null) {
                aweme.aid = str;
            }
            String str2 = this.desc;
            if (str2 != null) {
                aweme.desc = str2;
            }
            Long l = this.create_time;
            if (l != null) {
                aweme.createTime = l.longValue();
            }
            User user = this.author;
            if (user != null) {
                aweme.author = user;
            }
            Music music = this.music;
            if (music != null) {
                aweme.music = music;
            }
            List<Challenge> list = this.cha_list;
            if (list != null) {
                aweme.challengeList = list;
            }
            Video video = this.video;
            if (video != null) {
                aweme.video = video;
            }
            String str3 = this.share_url;
            if (str3 != null) {
                aweme.shareUrl = str3;
            }
            Integer num = this.user_digged;
            if (num != null) {
                aweme.userDigg = num.intValue();
            }
            AwemeStatistics awemeStatistics = this.statistics;
            if (awemeStatistics != null) {
                aweme.statistics = awemeStatistics;
            }
            AwemeStatus awemeStatus = this.status;
            if (awemeStatus != null) {
                aweme.status = awemeStatus;
            }
            String str4 = this.extra;
            if (str4 != null) {
                aweme.extra = str4;
            }
            Integer num2 = this.rate;
            if (num2 != null) {
                aweme.rate = num2.intValue();
            }
            List<TextExtraStruct> list2 = this.text_extra;
            if (list2 != null) {
                aweme.textExtra = list2;
            }
            UrlModel urlModel = this.label_large;
            if (urlModel != null) {
                aweme.labelLarge = urlModel;
            }
            UrlModel urlModel2 = this.label_thumb;
            if (urlModel2 != null) {
                aweme.labelThumb = urlModel2;
            }
            Integer num3 = this.is_top;
            if (num3 != null) {
                aweme.isTop = num3.intValue();
            }
            UrlModel urlModel3 = this.label_top;
            if (urlModel3 != null) {
                aweme.labelTop = urlModel3;
            }
            ShareInfo shareInfo = this.share_info;
            if (shareInfo != null) {
                aweme.shareInfo = shareInfo;
            }
            UrlModel urlModel4 = this.label_origin_author;
            if (urlModel4 != null) {
                aweme.originAuthor = urlModel4;
            }
            String str5 = this.distance;
            if (str5 != null) {
                aweme.distance = str5;
            }
            UrlModel urlModel5 = this.label_music_starter;
            if (urlModel5 != null) {
                aweme.musicStarter = urlModel5;
            }
            UrlModel urlModel6 = this.label_private;
            if (urlModel6 != null) {
                aweme.labelPrivate = urlModel6;
            }
            List<AwemeLabelModel> list3 = this.video_labels;
            if (list3 != null) {
                aweme.videoLabels = list3;
            }
            Boolean bool = this.is_vr;
            if (bool != null) {
                aweme.isVr = bool.booleanValue();
            }
            String str6 = this.landing_page;
            if (str6 != null) {
                aweme.landingPage = str6;
            }
            Boolean bool2 = this.is_ads;
            if (bool2 != null) {
                aweme.isAd = bool2.booleanValue();
            }
            PoiStruct poiStruct = this.poi_info;
            if (poiStruct != null) {
                aweme.poiStruct = poiStruct;
            }
            Integer num4 = this.duration;
            if (num4 != null) {
                aweme.duration = num4;
            }
            Integer num5 = this.aweme_type;
            if (num5 != null) {
                aweme.awemeType = num5.intValue();
            }
            AwemeGDAdStruct awemeGDAdStruct = this.gd_ad;
            if (awemeGDAdStruct != null) {
                aweme.gdAd = awemeGDAdStruct;
            }
            RelationDynamicLabel relationDynamicLabel = this.relation_label;
            if (relationDynamicLabel != null) {
                aweme.relationLabel = relationDynamicLabel;
            }
            RedPacketStruct redPacketStruct = this.red_packet;
            if (redPacketStruct != null) {
                aweme.redPacket = redPacketStruct;
            }
            Boolean bool3 = this.is_fantasy;
            if (bool3 != null) {
                aweme.isFantasy = bool3.booleanValue();
            }
            Boolean bool4 = this.cmt_swt;
            if (bool4 != null) {
                aweme.cmtSwt = bool4.booleanValue();
            }
            List<ImageInfo> list4 = this.image_infos;
            if (list4 != null) {
                aweme.imageInfos = list4;
            }
            AwemeRiskModel awemeRiskModel = this.risk_infos;
            if (awemeRiskModel != null) {
                aweme.awemeRiskModel = awemeRiskModel;
            }
            Boolean bool5 = this.is_relieve;
            if (bool5 != null) {
                aweme.isRelieve = bool5.booleanValue();
            }
            UrlModel urlModel7 = this.label_friend;
            if (urlModel7 != null) {
                aweme.labelFriend = urlModel7;
            }
            String str7 = this.sort_label;
            if (str7 != null) {
                aweme.sortLabel = str7;
            }
            List<Position> list5 = this.position;
            if (list5 != null) {
                aweme.position = list5;
            }
            List<Position> list6 = this.uniqid_position;
            if (list6 != null) {
                aweme.uniqidPosition = list6;
            }
            List<CommentStruct> list7 = this.comment_list;
            if (list7 != null) {
                aweme.commentList = list7;
            }
            Long l2 = this.author_user_id;
            if (l2 != null) {
                aweme.authorUserId = l2;
            }
            Integer num6 = this.bodydance_score;
            if (num6 != null) {
                aweme.bodydanceScore = num6;
            }
            List<String> list8 = this.geofencing;
            if (list8 != null) {
                aweme.geofencing = list8;
            }
            Integer num7 = this.is_hash_tag;
            if (num7 != null) {
                aweme.isHashTag = num7.intValue();
            }
            Boolean bool6 = this.is_pgcshow;
            if (bool6 != null) {
                aweme.isPgcShow = bool6.booleanValue();
            }
            String str8 = this.region;
            if (str8 != null) {
                aweme.region = str8;
            }
            List<AwemeTextLabelModel> list9 = this.video_text;
            if (list9 != null) {
                aweme.textVideoLabels = list9;
            }
            Integer num8 = this.vr_type;
            if (num8 != null) {
                aweme.vrType = num8;
            }
            SpecialSticker specialSticker = this.sp_sticker;
            if (specialSticker != null) {
                aweme.specialSticker = specialSticker;
            }
            String str9 = this.ad_schedule;
            if (str9 != null) {
                aweme.adSchedule = str9;
            }
            Integer num9 = this.collect_stat;
            if (num9 != null) {
                aweme.collectStatus = num9.intValue();
            }
            List<AwemeTextLabelModel> list10 = this.label_top_text;
            if (list10 != null) {
                aweme.textTopLabels = list10;
            }
            List<PromotionStruct> list11 = this.promotions;
            if (list11 != null) {
                aweme.promotions = list11;
            }
            String str10 = this.stickers;
            if (str10 != null) {
                aweme.stickerIDs = str10;
            }
            Aweme aweme2 = this.forward_item;
            if (aweme2 != null) {
                aweme.forwardItem = aweme2;
            }
            String str11 = this.forward_comment_id;
            if (str11 != null) {
                aweme.forwardCommentId = str11;
            }
            String str12 = this.segment_longitudes;
            if (str12 != null) {
                aweme.segmentLongitudes = str12;
            }
            String str13 = this.segment_latitudes;
            if (str13 != null) {
                aweme.segmentLatitudes = str13;
            }
            String str14 = this.forward_item_id;
            if (str14 != null) {
                aweme.forwardItemId = str14;
            }
            String str15 = this.group_id;
            if (str15 != null) {
                aweme.groupId = str15;
            }
            String str16 = this.pre_forward_id;
            if (str16 != null) {
                aweme.preForwardId = str16;
            }
            Boolean bool7 = this.prevent_download;
            if (bool7 != null) {
                aweme.preventDownload = bool7.booleanValue();
            }
            List<Position> list12 = this.nickname_position;
            if (list12 != null) {
                aweme.nicknamePosition = list12;
            }
            List<Position> list13 = this.challenge_position;
            if (list13 != null) {
                aweme.challengePosition = list13;
            }
            Integer num10 = this.item_comment_settings;
            if (num10 != null) {
                aweme.commentSetting = num10.intValue();
            }
            DescendantsModel descendantsModel = this.descendants;
            if (descendantsModel != null) {
                aweme.descendantsModel = descendantsModel;
            }
            if (this.raw_ad_data != null && (objFromJson = GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.raw_ad_data, (Class<Object>) AwemeRawAd.class)) != null) {
                this.map.put("awemeRawAd", objFromJson);
                ((AwemeRawAd) objFromJson).convertAwemeRawAd();
            }
            GameInfo gameInfo = this.game_info;
            if (gameInfo != null) {
                aweme.gameInfo = gameInfo;
            }
            MicroAppInfo microAppInfo = this.micro_app_info;
            if (microAppInfo != null) {
                aweme.microAppInfo = microAppInfo;
            }
            Boolean bool8 = this.with_promotional_music;
            if (bool8 != null) {
                aweme.withPromotionalMusic = bool8.booleanValue();
            }
            if (this.link_ad_data != null) {
                aweme.linkAdData = (LinkData) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.link_ad_data, LinkData.class);
            }
            XiGuaTaskStruct xiGuaTaskStruct = this.xigua_task;
            if (xiGuaTaskStruct != null) {
                aweme.xiGuaTask = xiGuaTaskStruct;
            }
            CommerceActivityStruct commerceActivityStruct = this.gesture_red_packet;
            if (commerceActivityStruct != null) {
                aweme.gestureRedPacket = commerceActivityStruct;
            }
            CommerceActivityStruct commerceActivityStruct2 = this.activity_pendant;
            if (commerceActivityStruct2 != null) {
                aweme.activityPendant = commerceActivityStruct2;
            }
            NewFaceStickerStruct newFaceStickerStruct = this.sticker_detail;
            if (newFaceStickerStruct != null) {
                aweme.stickerDetail = newFaceStickerStruct;
            }
            List<LongVideo> list14 = this.long_video;
            if (list14 != null) {
                aweme.longVideos = list14;
            }
            Integer num11 = this.item_duet;
            if (num11 != null) {
                aweme.duetSetting = num11.intValue();
            }
            Integer num12 = this.item_react;
            if (num12 != null) {
                aweme.reactSetting = num12.intValue();
            }
            HotSearchInfo hotSearchInfo = this.hot_info;
            if (hotSearchInfo != null) {
                aweme.hotSearchInfo = hotSearchInfo;
            }
            Long l3 = this.star_atlas_order_id;
            if (l3 != null) {
                aweme.starAtlasOrderId = l3.longValue();
            }
            String str17 = this.label_music_starter_text;
            if (str17 != null) {
                aweme.mLabelMusicStarterText = str17;
            }
            Boolean bool9 = this.without_watermark;
            if (bool9 != null) {
                aweme.downloadWithoutWatermark = bool9.booleanValue();
            }
            Preload preload = this.preload;
            if (preload != null) {
                aweme.preload = preload;
            }
            String str18 = this.star_recommend_tag;
            if (str18 != null) {
                aweme.starRecommendTag = str18;
            }
            String str19 = this.ad_order_id;
            if (str19 != null) {
                aweme.adOrderId = str19;
            }
            String str20 = this.open_platform_name;
            if (str20 != null) {
                aweme.openPlatformName = str20;
            }
            AwemeStarAtlas awemeStarAtlas = this.star_atlas_info;
            if (awemeStarAtlas != null) {
                aweme.starAtlasInfo = awemeStarAtlas;
            }
            String str21 = this.desc_language;
            if (str21 != null) {
                aweme.descLanguage = str21;
            }
            FloatingCardInfo floatingCardInfo = this.floating_card_content;
            if (floatingCardInfo != null) {
                aweme.floatingCardInfo = floatingCardInfo;
            }
            List<InteractStickerStruct> list15 = this.interaction_stickers;
            if (list15 != null) {
                aweme.interactStickerStructs = list15;
            }
            OpenPlatformStruct openPlatformStruct = this.open_platform_info;
            if (openPlatformStruct != null) {
                aweme.openPlatformInfo = openPlatformStruct;
            }
            Integer num13 = this.ad_link_type;
            if (num13 != null) {
                aweme.adLinkType = num13.intValue();
            }
            Integer num14 = this.take_down_reason;
            if (num14 != null) {
                aweme.takeDownReason = num14.intValue();
            }
            String str22 = this.take_down_desc;
            if (str22 != null) {
                aweme.takeDownDesc = str22;
            }
            String str23 = this.simple_promotions;
            if (str23 != null) {
                aweme.simplePromotions = str23;
            }
            String str24 = this.misc_info;
            if (str24 != null) {
                aweme.uploadMiscInfoStructStr = str24;
            }
            PromotionOtherInfo promotionOtherInfo = this.promotion_other_info;
            if (promotionOtherInfo != null) {
                aweme.promotionOtherInfo = promotionOtherInfo;
            }
            List<String> list16 = this.origin_comment_ids;
            if (list16 != null) {
                aweme.originCommentIds = list16;
            }
            List<CommerceConfigData> list17 = this.commerce_config_data;
            if (list17 != null) {
                aweme.commerceConfigDataList = list17;
            }
            CommerceStickerInfo commerceStickerInfo = this.commerce_sticker_info;
            if (commerceStickerInfo != null) {
                aweme.commerceStickerInfo = commerceStickerInfo;
            }
            Boolean bool10 = this.enable_top_view;
            if (bool10 != null) {
                aweme.enableTopView = bool10.booleanValue();
            }
            Integer num15 = this.distribute_type;
            if (num15 != null) {
                aweme.distributeType = num15.intValue();
            }
            VideoControl videoControl = this.video_control;
            if (videoControl != null) {
                aweme.videoControl = videoControl;
            }
            Integer num16 = this.is_effect_designer;
            if (num16 != null) {
                aweme.isEffectDesigner = num16.intValue();
            }
            Integer num17 = this.ad_aweme_source;
            if (num17 != null) {
                aweme.adAwemeSource = num17.intValue();
            }
            AwemeControl awemeControl = this.aweme_control;
            if (awemeControl != null) {
                aweme.awemeControl = awemeControl;
            }
            Boolean bool11 = this.has_vs_entry;
            if (bool11 != null) {
                aweme.hasVisionSearchEntry = bool11.booleanValue();
            }
            Anchor anchor = this.anchor;
            if (anchor != null) {
                aweme.anchor = anchor;
            }
            RelationLabelNew relationLabelNew = this.feed_relation_label;
            if (relationLabelNew != null) {
                aweme.feedRelationLabel = relationLabelNew;
            }
            MixStruct mixStruct = this.mix_info;
            if (mixStruct != null) {
                aweme.mixInfo = mixStruct;
            }
            String str25 = this.simple_shop_seeding;
            if (str25 != null) {
                aweme.simpleShopSeeding = str25;
            }
            HotListStruct hotListStruct = this.hot_list;
            if (hotListStruct != null) {
                aweme.hotListStruct = hotListStruct;
            }
            AwemeCommerceStruct awemeCommerceStruct = this.commerce_info;
            if (awemeCommerceStruct != null) {
                aweme.mCommerceVideoAuthInfo = awemeCommerceStruct;
            }
            AwemeNationalTask awemeNationalTask = this.national_task_info;
            if (awemeNationalTask != null) {
                aweme.awemeNationalTask = awemeNationalTask;
            }
            BannerTip bannerTip = this.banner_tip;
            if (bannerTip != null) {
                aweme.bannerTip = bannerTip;
            }
            AwemeACLShare awemeACLShare = this.acl_info;
            if (awemeACLShare != null) {
                aweme.aclInfo = awemeACLShare;
            }
            AnchorInfo anchorInfo = this.anchor_info;
            if (anchorInfo != null) {
                aweme.anchorInfo = anchorInfo;
            }
            VPAInfoStruct vPAInfoStruct = this.vpa_info;
            if (vPAInfoStruct != null) {
                aweme.vpaInfo = vPAInfoStruct;
            }
            LiveAwesomeSplashInfo liveAwesomeSplashInfo = this.cny_info;
            if (liveAwesomeSplashInfo != null) {
                aweme.mLiveAwesomeSplashInfo = liveAwesomeSplashInfo;
            }
            Boolean bool12 = this.is_familiar;
            if (bool12 != null) {
                aweme.isFamiliar = bool12.booleanValue();
            }
            Boolean bool13 = this.need_vs_entry;
            if (bool13 != null) {
                aweme.needVisionSearchEntry = bool13.booleanValue();
            }
            RoomFeedCellStruct roomFeedCellStruct = this.cell_room;
            if (roomFeedCellStruct != null) {
                aweme.mRoomFeedCellStruct = roomFeedCellStruct;
            }
            String str26 = this.live_reason;
            if (str26 != null) {
                aweme.liveReaSon = str26;
            }
            String str27 = this.video_feed_tag;
            if (str27 != null) {
                aweme.videoFeedTag = str27;
            }
            VideoMaskInfo videoMaskInfo = this.mask_info;
            if (videoMaskInfo != null) {
                aweme.videoMaskInfo = videoMaskInfo;
            }
            LinkMatch linkMatch = this.link_match;
            if (linkMatch != null) {
                aweme.linkMatch = linkMatch;
            }
            VideoReplyStruct videoReplyStruct = this.video_reply_info;
            if (videoReplyStruct != null) {
                aweme.videoReplyStruct = videoReplyStruct;
            }
            List<AnchorCommonStruct> list18 = this.anchors;
            if (list18 != null) {
                aweme.anchors = list18;
            }
            List<AwemeHybridLabelModel> list19 = this.hybrid_label;
            if (list19 != null) {
                aweme.hybridLabels = list19;
            }
            AwemeRelationRecommendModel awemeRelationRecommendModel = this.relation_recommend_info;
            if (awemeRelationRecommendModel != null) {
                aweme.relationRecommendInfo = awemeRelationRecommendModel;
            }
            UserProfileInitInfo userProfileInitInfo = this.user_profile_init_info;
            if (userProfileInitInfo != null) {
                aweme.userProfileInitInfo = userProfileInitInfo;
            }
            Boolean bool14 = this.with_survey;
            if (bool14 != null) {
                aweme.withSurvey = bool14;
            }
            HotSearchInfo hotSearchInfo2 = this.dou_discount_mix_info;
            if (hotSearchInfo2 != null) {
                aweme.douDiscountMixInfo = hotSearchInfo2;
            }
            AwemeACLShare awemeACLShare2 = this.aweme_acl;
            if (awemeACLShare2 != null) {
                aweme.awemeACLShareInfo = awemeACLShare2;
            }
            AwemeActivity awemeActivity = this.activity;
            if (awemeActivity != null) {
                aweme.activity = awemeActivity;
            }
            StoryGroupStruct storyGroupStruct = this.story_group;
            if (storyGroupStruct != null) {
                aweme.storyGroup = storyGroupStruct;
            }
            Integer num18 = this.is_story;
            if (num18 != null) {
                aweme.isStory = num18.intValue();
            }
            VisionSearch visionSearch = this.vs_entry;
            if (visionSearch != null) {
                aweme.visionSearch = visionSearch;
            }
            Integer num19 = this.item_stitch;
            if (num19 != null) {
                aweme.itemStitch = num19;
            }
            CloudGameStruct cloudGameStruct = this.cloud_game;
            if (cloudGameStruct != null) {
                aweme.cloudGame = cloudGameStruct;
            }
            ShareTask shareTask = this.share_task;
            if (shareTask != null) {
                aweme.shareTask = shareTask;
            }
            RapidRedPacketStruct rapidRedPacketStruct = this.rapid_red_packet;
            if (rapidRedPacketStruct != null) {
                aweme.rapidRedPacket = rapidRedPacketStruct;
            }
            Boolean bool15 = this.show_sticker_guide;
            if (bool15 != null) {
                aweme.showStickerGuide = bool15.booleanValue();
            }
            Integer num20 = this.story_ttl;
            if (num20 != null) {
                aweme.storyTtl = num20.intValue();
            }
            Boolean bool16 = this.is_horizontal;
            if (bool16 != null) {
                aweme.isHorizontal = bool16.booleanValue();
            }
            List<String> list20 = this.geofencing_regions;
            if (list20 != null) {
                aweme.geofencingRegions = list20;
            }
            String str28 = this.city;
            if (str28 != null) {
                aweme.city = str28;
            }
            Integer num21 = this.follow_up_type;
            if (num21 != null) {
                aweme.followUpType = num21;
            }
            String str29 = this.live_type;
            if (str29 != null) {
                aweme.liveType = str29;
            }
            Boolean bool17 = this.hide_mix_entry;
            if (bool17 != null) {
                aweme.hideMixEntry = bool17.booleanValue();
            }
            Integer num22 = this.media_simid;
            if (num22 != null) {
                aweme.mediaSimid = num22;
            }
            Long l4 = this.media_similar_id;
            if (l4 != null) {
                aweme.mediaSimilarId = l4;
            }
            Integer num23 = this.is_text_mode;
            if (num23 != null) {
                aweme.isTextMode = num23;
            }
            String str30 = this.story_ttl_label;
            if (str30 != null) {
                aweme.storyTtlLabel = str30;
            }
            Boolean bool18 = this.is_first_video;
            if (bool18 != null) {
                aweme.isFirstVideo = bool18.booleanValue();
            }
            HotSearchEntity hotSearchEntity = this.cell_hotsearch_data;
            if (hotSearchEntity != null) {
                aweme.cellHotSpotData = hotSearchEntity;
            }
            NearbyCircleTipStruct nearbyCircleTipStruct = this.nearby_circle_tip_info;
            if (nearbyCircleTipStruct != null) {
                aweme.nearbyCircleTip = nearbyCircleTipStruct;
            }
            Integer num24 = this.nearby_level;
            if (num24 != null) {
                aweme.nearbyLevel = num24.intValue();
            }
            TcBonus tcBonus = this.bonus;
            if (tcBonus != null) {
                aweme.bonus = tcBonus;
            }
            VisualSearch visualSearch = this.visual_search;
            if (visualSearch != null) {
                aweme.visualSearchSameStyleProduct = visualSearch;
            }
            TCVideoRedPacketStruct tCVideoRedPacketStruct = this.video_red_packet_info;
            if (tCVideoRedPacketStruct != null) {
                aweme.videoRedPacketInfo = tCVideoRedPacketStruct;
            }
            Integer num25 = this.guide_btn_type;
            if (num25 != null) {
                aweme.guideBtnType = num25.intValue();
            }
            Boolean bool19 = this.is_in_scope;
            if (bool19 != null) {
                aweme.isInScope = bool19;
            }
            TC21InteractiveVideoStruct tC21InteractiveVideoStruct = this.tc21_light_up;
            if (tC21InteractiveVideoStruct != null) {
                aweme.tc21LightUp = tC21InteractiveVideoStruct;
            }
            ReadingBarStruct readingBarStruct = this.toutiao_reading_bar;
            if (readingBarStruct != null) {
                aweme.toutiaoReadingBar = readingBarStruct;
            }
            VideoSafetyControl videoSafetyControl = this.video_safety_check_control;
            if (videoSafetyControl != null) {
                aweme.videoSafetyCheckControl = videoSafetyControl;
            }
            VSEpisodeStruct vSEpisodeStruct = this.variety_video;
            if (vSEpisodeStruct != null) {
                aweme.episodeStruct = vSEpisodeStruct;
            }
            VSBarStruct vSBarStruct = this.vs_bar;
            if (vSBarStruct != null) {
                aweme.vsBar = vSBarStruct;
            }
            Boolean bool20 = this.is_creator;
            if (bool20 != null) {
                aweme.isCreator = bool20;
            }
            XiguaRelatedBarStruct xiguaRelatedBarStruct = this.xigua_related_bar;
            if (xiguaRelatedBarStruct != null) {
                aweme.xiguaRelatedBar = xiguaRelatedBarStruct;
            }
            AncestorInfoStruct ancestorInfoStruct = this.ancestor_info;
            if (ancestorInfoStruct != null) {
                aweme.ancestorInfo = ancestorInfoStruct;
            }
            FamiliarActivityStruct familiarActivityStruct = this.familiar_activity;
            if (familiarActivityStruct != null) {
                aweme.familiarActivity = familiarActivityStruct;
            }
            EffectGuideStruct effectGuideStruct = this.effect_guide;
            if (effectGuideStruct != null) {
                aweme.effectGuide = effectGuideStruct;
            }
            List<ImageUrlStruct> list21 = this.images;
            if (list21 != null) {
                aweme.images = list21;
            }
            PoiBizStruct poiBizStruct = this.poi_biz;
            if (poiBizStruct != null) {
                aweme.poiBizStruct = poiBizStruct;
            }
            Boolean bool21 = this.need_mark_friend;
            if (bool21 != null) {
                aweme.needMarkFriend = bool21.booleanValue();
            }
            QuestionnaireStruct questionnaireStruct = this.questionnaire;
            if (questionnaireStruct != null) {
                aweme.questionnaire = questionnaireStruct;
            }
            Integer num26 = this.horizontal_type;
            if (num26 != null) {
                aweme.horizontalType = num26;
            }
            FakeHorizontalStruct fakeHorizontalStruct = this.fake_horizontal_info;
            if (fakeHorizontalStruct != null) {
                aweme.fakeHorizontalInfo = fakeHorizontalStruct;
            }
            String str31 = this.duet_origin_item_id;
            if (str31 != null) {
                aweme.duetOriginItemId = str31;
            }
            String str32 = this.guide_btn_text;
            if (str32 != null) {
                aweme.guideBtnText = str32;
            }
            Boolean bool22 = this.is_karaoke;
            if (bool22 != null) {
                aweme.isKaraoke = bool22;
            }
            RelatedSearchBarStruct relatedSearchBarStruct = this.related_search_bar;
            if (relatedSearchBarStruct != null) {
                aweme.relatedSearchBar = relatedSearchBarStruct;
            }
            AwemeLiteStruct awemeLiteStruct = this.lite_info;
            if (awemeLiteStruct != null) {
                aweme.liteInfo = awemeLiteStruct;
            }
            ImpressionStruct impressionStruct = this.impression_data;
            if (impressionStruct != null) {
                aweme.impressionData = impressionStruct;
            }
            String str33 = this.guide_btn_schema;
            if (str33 != null) {
                aweme.guideBtnSchema = str33;
            }
            String str34 = this.guide_btn_config;
            if (str34 != null) {
                aweme.guideBtnConfig = str34;
            }
            Boolean bool23 = this.is_force_placed;
            if (bool23 != null) {
                aweme.isForcePlaced = bool23.booleanValue();
            }
            SeriesStructV2 seriesStructV2 = this.series_info;
            if (seriesStructV2 != null) {
                aweme.seriesInfo = seriesStructV2;
            }
            Integer num27 = this.story_source_type;
            if (num27 != null) {
                aweme.storySourceType = num27;
            }
            String str35 = this.share_from;
            if (str35 != null) {
                aweme.shareFrom = str35;
            }
            Integer num28 = this.item_share;
            if (num28 != null) {
                aweme.itemShare = num28;
            }
            CircleTipStruct circleTipStruct = this.circle_info;
            if (circleTipStruct != null) {
                aweme.circleInfo = circleTipStruct;
            }
            Integer num29 = this.is_meteor;
            if (num29 != null) {
                aweme.isMeteor = num29.intValue();
            }
            Integer num30 = this.has_viewed;
            if (num30 != null) {
                aweme.hasViewed = num30.intValue();
            }
            GrootBottomBarInfo grootBottomBarInfo = this.groot_bottom_bar_info;
            if (grootBottomBarInfo != null) {
                aweme.grootBottomBarInfo = grootBottomBarInfo;
            }
            RecommendTemplateStruct recommendTemplateStruct = this.recommend_template;
            if (recommendTemplateStruct != null) {
                aweme.recommendTemplate = recommendTemplateStruct;
            }
            ShowFollowButton showFollowButton = this.show_follow_button;
            if (showFollowButton != null) {
                aweme.showFollowButton = showFollowButton;
            }
            String str36 = this.geohash;
            if (str36 != null) {
                aweme.geohash = str36;
            }
            String str37 = this.digg_btn_type;
            if (str37 != null) {
                aweme.diggBtnType = str37;
            }
            String str38 = this.quick_comment_type;
            if (str38 != null) {
                aweme.quickCommentType = str38;
            }
            String str39 = this.libfinsert_task_id;
            if (str39 != null) {
                aweme.libfinsertTaskId = str39;
            }
            PoiFootprintStruct poiFootprintStruct = this.poi_footprint_info;
            if (poiFootprintStruct != null) {
                aweme.poiFootprintInfo = poiFootprintStruct;
            }
            Integer num31 = this.vs_distribute_type;
            if (num31 != null) {
                aweme.vsDistributeType = num31.intValue();
            }
            String str40 = this.story_section_id;
            if (str40 != null) {
                aweme.storySectionId = str40;
            }
            FeedDiversitySurvey feedDiversitySurvey = this.feed_diversity_survey;
            if (feedDiversitySurvey != null) {
                aweme.feedDiversitySurvey = feedDiversitySurvey;
            }
            Boolean bool24 = this.show_social_tag_arraw;
            if (bool24 != null) {
                aweme.showSocialTagArraw = bool24;
            }
            RelatedRecom relatedRecom = this.related_recom;
            if (relatedRecom != null) {
                aweme.relatedRecom = relatedRecom;
            }
            GuideBtnStruct guideBtnStruct = this.guide_btn;
            if (guideBtnStruct != null) {
                aweme.guideBtn = guideBtnStruct;
            }
            SuggestWords suggestWords = this.suggest_words;
            if (suggestWords != null) {
                aweme.suggestWords = suggestWords;
            }
            List<SocialTagStruct> list22 = this.social_tag_list;
            if (list22 != null) {
                aweme.socialTagList = list22;
            }
            String str41 = this.item_pitaya_param;
            if (str41 != null) {
                aweme.itemPitayaParam = str41;
            }
            Aweme aweme3 = this.shared_item;
            if (aweme3 != null) {
                aweme.sharedItem = aweme3;
            }
            String str42 = this.boost_history_id;
            if (str42 != null) {
                aweme.boostHistoryId = str42;
            }
            Aweme aweme4 = this.duet_origin_item;
            if (aweme4 != null) {
                aweme.duetOriginItem = aweme4;
            }
            Boolean bool25 = this.duet_aggregate_in_music_tab;
            if (bool25 != null) {
                aweme.duetAggregateInMusicTab = bool25;
            }
            Boolean bool26 = this.is_duet_sing;
            if (bool26 != null) {
                aweme.isDuetSing = bool26;
            }
            String str43 = this.fullscreen_strategy;
            if (str43 != null) {
                aweme.fullscreenStrategy = str43;
            }
            CommentPermissionInfo commentPermissionInfo = this.comment_permission_info;
            if (commentPermissionInfo != null) {
                aweme.commentPermissionInfo = commentPermissionInfo;
            }
            String str44 = this.web_raw_data;
            if (str44 != null) {
                aweme.webRawData = str44;
            }
            Integer num32 = this.no_selected_music;
            if (num32 != null) {
                aweme.noSelectedMusic = num32;
            }
            String str45 = this.addic_info;
            if (str45 != null) {
                aweme.addicInfo = str45;
            }
            List<ImageUrlStruct> list23 = this.original_images;
            if (list23 != null) {
                aweme.originalImages = list23;
            }
            LiveFeedbackCard liveFeedbackCard = this.live_feedback_card;
            if (liveFeedbackCard != null) {
                aweme.liveFeedbackCard = liveFeedbackCard;
            }
            List<StandardBarInfoStruct> list24 = this.standard_bar_info_list;
            if (list24 != null) {
                aweme.standardBarInfoList = list24;
            }
            Integer num33 = this.is_multi_content;
            if (num33 != null) {
                aweme.isMultiContent = num33;
            }
            Integer num34 = this.category_da;
            if (num34 != null) {
                aweme.categoryDa = num34;
            }
            NearbyBubbleStruct nearbyBubbleStruct = this.nearby_tab_bubble;
            if (nearbyBubbleStruct != null) {
                aweme.nearbyTabBubble = nearbyBubbleStruct;
            }
            Boolean bool27 = this.show_music_collect_button;
            if (bool27 != null) {
                aweme.showMusicCollectButton = bool27;
            }
            FeedEventCardInfo feedEventCardInfo = this.feed_event_card_info;
            if (feedEventCardInfo != null) {
                aweme.feedEventCardInfo = feedEventCardInfo;
            }
            String str46 = this.extra_info;
            if (str46 != null) {
                aweme.extraInfo = str46;
            }
            List<ImageGearedStruct> list25 = this.img_bitrate;
            if (list25 != null) {
                aweme.imgBitrate = list25;
            }
            String str47 = this.music_display_mapping_title;
            if (str47 != null) {
                aweme.musicDisplayMappingTitle = str47;
            }
            AdmireAuth admireAuth = this.admire_auth;
            if (admireAuth != null) {
                aweme.admireAuth = admireAuth;
            }
            String str48 = this.press_panel_info;
            if (str48 != null) {
                aweme.pressPanelInfo = str48;
            }
            RelevantLive relevantLive = this.relevant_live;
            if (relevantLive != null) {
                aweme.relevantLive = relevantLive;
            }
            Integer num35 = this.external_video_type;
            if (num35 != null) {
                aweme.externalType = num35.intValue();
            }
            DiggLottie diggLottie = this.digg_lottie;
            if (diggLottie != null) {
                aweme.diggLottie = diggLottie;
            }
            RelatedMusicAnchorStruct relatedMusicAnchorStruct = this.related_music_anchor;
            if (relatedMusicAnchorStruct != null) {
                aweme.relatedMusicAnchor = relatedMusicAnchorStruct;
            }
            ImageAlbumMusicInfo imageAlbumMusicInfo = this.image_album_music_info;
            if (imageAlbumMusicInfo != null) {
                aweme.imageAlbumMusicInfo = imageAlbumMusicInfo;
            }
            List<VideoTagStruct> list26 = this.video_tag;
            if (list26 != null) {
                aweme.videoTag = list26;
            }
            Integer num36 = this.recall_type;
            if (num36 != null) {
                aweme.recallType = num36.intValue();
            }
            KnowledgeBar knowledgeBar = this.knowledge_bar;
            if (knowledgeBar != null) {
                aweme.knowledgeBar = knowledgeBar;
            }
            ReadingBarStruct readingBarStruct2 = this.comment_toutiao_reading_bar;
            if (readingBarStruct2 != null) {
                aweme.commentToutiaoReadingBar = readingBarStruct2;
            }
            ItemProductRelatedInfoStruct itemProductRelatedInfoStruct = this.item_product_related_info;
            if (itemProductRelatedInfoStruct != null) {
                aweme.itemProductRelatedInfo = itemProductRelatedInfoStruct;
            }
            HotCommentStruct hotCommentStruct = this.hot_comment;
            if (hotCommentStruct != null) {
                aweme.hotComment = hotCommentStruct;
            }
            List<Integer> list27 = this.music_guidance_tag_list;
            if (list27 != null) {
                aweme.musicGuidanceTagList = list27;
            }
            XiguaRelatedBarStruct xiguaRelatedBarStruct2 = this.comment_xigua_related_bar;
            if (xiguaRelatedBarStruct2 != null) {
                aweme.commentXiguaRelatedBar = xiguaRelatedBarStruct2;
            }
            Integer num37 = this.story_ttl_minute;
            if (num37 != null) {
                aweme.storyTtlMinute = num37.intValue();
            }
            List<ChapterInfo> list28 = this.chapter_list;
            if (list28 != null) {
                aweme.chapterList = list28;
            }
            Boolean bool28 = this.is_study_content;
            if (bool28 != null) {
                aweme.isStudyContent = bool28.booleanValue();
            }
            FromNearbyBarStruct fromNearbyBarStruct = this.from_nearby_bar;
            if (fromNearbyBarStruct != null) {
                aweme.fromNearbyBar = fromNearbyBarStruct;
            }
            OriginalAudioStruct originalAudioStruct = this.original_audio;
            if (originalAudioStruct != null) {
                aweme.originalAudio = originalAudioStruct;
            }
            Long l5 = this.user_digged_emoji;
            if (l5 != null) {
                aweme.userDiggedEmoji = l5.longValue();
            }
            FeedComponentCtrl feedComponentCtrl = this.feed_component_crtl;
            if (feedComponentCtrl != null) {
                aweme.feedComponentCrtl = feedComponentCtrl;
            }
            DiaryStruct diaryStruct = this.video_diary_info;
            if (diaryStruct != null) {
                aweme.videoDiaryInfo = diaryStruct;
            }
            FeedComponentHideCtrl feedComponentHideCtrl = this.feed_component_hide_ctrl;
            if (feedComponentHideCtrl != null) {
                aweme.feedComponentHideCtrl = feedComponentHideCtrl;
            }
            if (this.component_info != null) {
                aweme.componentInfo = (ComponentInfo) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.component_info, ComponentInfo.class);
            }
            DislikeDynamicReasonList dislikeDynamicReasonList = this.dislike_reason_list;
            if (dislikeDynamicReasonList != null) {
                aweme.dislikeReasonList = dislikeDynamicReasonList;
            }
            VideoNodeInfoStruct videoNodeInfoStruct = this.video_node_info;
            if (videoNodeInfoStruct != null) {
                aweme.videoNodeInfo = videoNodeInfoStruct;
            }
            String str49 = this.ip_attribution;
            if (str49 != null) {
                aweme.ipAttribution = str49;
            }
            String str50 = this.xigua_extra_info;
            if (str50 != null) {
                aweme.xiguaExtraInfo = str50;
            }
            Boolean bool29 = this.is_origin_text;
            if (bool29 != null) {
                aweme.isOriginText = bool29.booleanValue();
            }
            CooperationInfoStruct cooperationInfoStruct = this.cooperation_info;
            if (cooperationInfoStruct != null) {
                aweme.cooperationInfo = cooperationInfoStruct;
            }
            Integer num38 = this.show_collect_hint;
            if (num38 != null) {
                aweme.showCollectHint = num38.intValue();
            }
            FeedCommentConfigStruct feedCommentConfigStruct = this.feed_comment_config;
            if (feedCommentConfigStruct != null) {
                aweme.feedCommentConfig = feedCommentConfigStruct;
            }
            RecommendReasonData recommendReasonData = this.recommend_reason_data;
            if (recommendReasonData != null) {
                aweme.recommendReasonData = recommendReasonData;
            }
            Boolean bool30 = this.is_image_beat;
            if (bool30 != null) {
                aweme.isImageBeat = bool30.booleanValue();
            }
            MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct = this.music_promote_comment_anchor;
            if (musicPromoteCommentAnchorStruct != null) {
                aweme.musicPromoteCommentAnchor = musicPromoteCommentAnchorStruct;
            }
            RelatedVideoStruct relatedVideoStruct = this.related_video;
            if (relatedVideoStruct != null) {
                aweme.relatedVideo = relatedVideoStruct;
            }
            AddicStruct addicStruct = this.addic_data;
            if (addicStruct != null) {
                aweme.addicData = addicStruct;
            }
            CFGroupStruct cFGroupStruct = this.cf_group;
            if (cFGroupStruct != null) {
                aweme.cfGroup = cFGroupStruct;
            }
            Integer num39 = this.cf_item_type;
            if (num39 != null) {
                aweme.cfItemType = num39.intValue();
            }
            List<DislikeDimensionStruct> list29 = this.dislike_dimension_list;
            if (list29 != null) {
                aweme.dislikeDimensionList = list29;
            }
            PhotoSearchEntrance photoSearchEntrance = this.photo_search_entrance;
            if (photoSearchEntrance != null) {
                aweme.photoSearchEntrance = photoSearchEntrance;
            }
            Long l6 = this.listen_video_status;
            if (l6 != null) {
                aweme.listenVideoStatus = l6.longValue();
            }
            DanmakuControlStruct danmakuControlStruct = this.danmaku_control;
            if (danmakuControlStruct != null) {
                aweme.danmakuControl = danmakuControlStruct;
            }
            List<Aweme> list30 = this.ad_candidates;
            if (list30 != null) {
                aweme.adCandidatesList = list30;
            }
            Boolean bool31 = this.is_life_item;
            if (bool31 != null) {
                aweme.isLifeItem = bool31.booleanValue();
            }
            if (this.main_arch_common != null) {
                aweme.mainArchCommon = (MainArchCommon) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.main_arch_common, MainArchCommon.class);
            }
            LVideoBriefStruct lVideoBriefStruct = this.lvideo_brief;
            if (lVideoBriefStruct != null) {
                aweme.lvideoBrief = lVideoBriefStruct;
            }
            FollowUnreadStuct followUnreadStuct = this.follow_unread_entrance;
            if (followUnreadStuct != null) {
                aweme.followUnreadEntrance = followUnreadStuct;
            }
            if (this.component_info_v2 != null) {
                aweme.componentInfoV2 = (ComponentInfo) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.component_info_v2, ComponentInfo.class);
            }
            if (this.common_bar_info != null) {
                aweme.commonBarInfo = (List) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.common_bar_info, new TypeToken<List<BottomBarInfo>>() { // from class: com.ss.android.ugc.aweme.feed.model.ProtobufAwemeStructV2Adapter.ProtoBuilder.1
                }.getType());
            }
            Boolean bool32 = this.fast_comment;
            if (bool32 != null) {
                aweme.fastComment = bool32.booleanValue();
            }
            ItemWarnNotificationStruct itemWarnNotificationStruct = this.item_warn_notification;
            if (itemWarnNotificationStruct != null) {
                aweme.itemWarnNotification = itemWarnNotificationStruct;
            }
            String str51 = this.preview_title;
            if (str51 != null) {
                aweme.previewTitle = str51;
            }
            Integer num40 = this.preview_video_status;
            if (num40 != null) {
                aweme.previewVideoStatus = num40.intValue();
            }
            Integer num41 = this.has_related_rec;
            if (num41 != null) {
                aweme.hasRelatedRec = num41.intValue();
            }
            Integer num42 = this.now_post_type;
            if (num42 != null) {
                aweme.nowPostType = num42.intValue();
            }
            NowPostInfo nowPostInfo = this.now_post_info;
            if (nowPostInfo != null) {
                aweme.nowPostInfo = nowPostInfo;
            }
            List<JumpTabInfoStruct> list31 = this.jump_tab_info_list;
            if (list31 != null) {
                aweme.jumpTabInfoList = list31;
            }
            ShareRiskWarningStruct shareRiskWarningStruct = this.share_risk_warning;
            if (shareRiskWarningStruct != null) {
                aweme.shareRiskWarning = shareRiskWarningStruct;
            }
            RemindIconStruct remindIconStruct = this.remind_icon;
            if (remindIconStruct != null) {
                aweme.remindIcon = remindIconStruct;
            }
            GuideSceneInfo guideSceneInfo = this.guide_scene_info;
            if (guideSceneInfo != null) {
                aweme.guideSceneInfo = guideSceneInfo;
            }
            ClipPagingStruct clipPagingStruct = this.clip_paging;
            if (clipPagingStruct != null) {
                aweme.clipPaging = clipPagingStruct;
            }
            AnimatedImageStruct animatedImageStruct = this.animated_image_info;
            if (animatedImageStruct != null) {
                aweme.animatedImageInfo = animatedImageStruct;
            }
            VSearchTagStruct vSearchTagStruct = this.vtag_search;
            if (vSearchTagStruct != null) {
                aweme.vtagSearch = vSearchTagStruct;
            }
            YummeStatisticsStruct yummeStatisticsStruct = this.yumme_statistics_info;
            if (yummeStatisticsStruct != null) {
                aweme.yummeStatisticsInfo = yummeStatisticsStruct;
            }
            Integer num43 = this.item_mask_status;
            if (num43 != null) {
                aweme.itemMaskStatus = num43.intValue();
            }
            Boolean bool33 = this.show_mix_collect_hint;
            if (bool33 != null) {
                aweme.showMixCollectHint = bool33.booleanValue();
            }
            PushPermissionButtonStruct pushPermissionButtonStruct = this.push_permission_button;
            if (pushPermissionButtonStruct != null) {
                aweme.pushPermissionButton = pushPermissionButtonStruct;
            }
            Long l7 = this.author_mask_tag;
            if (l7 != null) {
                aweme.authorMaskTag = l7.longValue();
            }
            Integer num44 = this.user_cert_label;
            if (num44 != null) {
                aweme.userCertLabel = num44.intValue();
            }
            SeriesItemPaidInfoStruct seriesItemPaidInfoStruct = this.series_paid_info;
            if (seriesItemPaidInfoStruct != null) {
                aweme.seriesPaidInfo = seriesItemPaidInfoStruct;
            }
            Boolean bool34 = this.from_placer_insert;
            if (bool34 != null) {
                aweme.fromPlacerInsert = bool34.booleanValue();
            }
            List<CommerceLabelStruct> list32 = this.commerce_top_labels;
            if (list32 != null) {
                aweme.commerceTopLabels = list32;
            }
            CommerceLabelStruct commerceLabelStruct = this.commerce_below_label;
            if (commerceLabelStruct != null) {
                aweme.commerceBelowLabel = commerceLabelStruct;
            }
            LightWeightSurveyInfo lightWeightSurveyInfo = this.light_weight_survey_info;
            if (lightWeightSurveyInfo != null) {
                aweme.lightWeightSurveyInfo = lightWeightSurveyInfo;
            }
            BookBarStruct bookBarStruct = this.book_bar;
            if (bookBarStruct != null) {
                aweme.bookBar = bookBarStruct;
            }
            Integer num45 = this.user_recommend_status;
            if (num45 != null) {
                aweme.userRecommendStatus = num45;
            }
            Boolean bool35 = this.is_share_post;
            if (bool35 != null) {
                aweme.isSharePost = bool35.booleanValue();
            }
            String str52 = this.highlights_content_id;
            if (str52 != null) {
                aweme.highlightsContentId = str52;
            }
            Integer num46 = this.is_new_text_mode;
            if (num46 != null) {
                aweme.isNewTextMode = num46.intValue();
            }
            List<String> list33 = this.related_suggest_word;
            if (list33 != null) {
                aweme.relatedSuggestWord = list33;
            }
            SelectAiBarInfo selectAiBarInfo = this.select_ai_bar;
            if (selectAiBarInfo != null) {
                aweme.selectAiBar = selectAiBarInfo;
            }
            Integer num47 = this.select_anchor_expanded_content;
            if (num47 != null) {
                aweme.selectAnchorExpandedContent = num47.intValue();
            }
            DouyinPCHighlight douyinPCHighlight = this.douyin_p_c_highlight;
            if (douyinPCHighlight != null) {
                aweme.douyinPCHighlight = douyinPCHighlight;
            }
            CoverImprData coverImprData = this.cover_impr_data;
            if (coverImprData != null) {
                aweme.coverImprData = coverImprData;
            }
            Integer num48 = this.is_dynamic_template;
            if (num48 != null) {
                aweme.isDynamicTemplate = num48.intValue();
            }
            String str53 = this.dynamic_template_transition_path;
            if (str53 != null) {
                aweme.dynamicTemplateTransitionPath = str53;
            }
            Boolean bool36 = this.is_music_backup;
            if (bool36 != null) {
                aweme.isMusicBackup = bool36.booleanValue();
            }
            Integer num49 = this.douplus_user_type;
            if (num49 != null) {
                aweme.douplusUserType = num49.intValue();
            }
            List<String> list34 = this.interest_points;
            if (list34 != null) {
                aweme.interestPoints = list34;
            }
            String str54 = this.web_operation_info;
            if (str54 != null) {
                aweme.webOperationInfo = str54;
            }
            Long l8 = this.caption_template_id;
            if (l8 != null) {
                aweme.captionTemplateId = l8.longValue();
            }
            String str55 = this.ai_memory_info;
            if (str55 != null) {
                aweme.aiMemoryInfo = str55;
            }
            WebSelectInfoStruct webSelectInfoStruct = this.web_select_info;
            if (webSelectInfoStruct != null) {
                aweme.webSelectInfo = webSelectInfoStruct;
            }
            FollowShootClipInfo followShootClipInfo = this.follow_shoot_clip_info;
            if (followShootClipInfo != null) {
                aweme.followShootClipInfo = followShootClipInfo;
            }
            EntertainmentVideoPaidWay entertainmentVideoPaidWay = this.entertainment_video_paid_way;
            if (entertainmentVideoPaidWay != null) {
                aweme.entertainmentVideoPaidWay = entertainmentVideoPaidWay;
            }
            DebugLabel debugLabel = this.debug_label;
            if (debugLabel != null) {
                aweme.debugLabel = debugLabel;
            }
            ClaInfo claInfo = this.cla_info;
            if (claInfo != null) {
                aweme.claInfo = claInfo;
            }
            Integer num50 = this.is_live_photo;
            if (num50 != null) {
                aweme.isLivePhoto = num50.intValue();
            }
            SeriesUgTaskStruct seriesUgTaskStruct = this.series_ug_task;
            if (seriesUgTaskStruct != null) {
                aweme.seriesUgTask = seriesUgTaskStruct;
            }
            String str56 = this.entertainment_recommend_info;
            if (str56 != null) {
                aweme.entertainmentRecommendInfo = str56;
            }
            EntVideoDetailStruct entVideoDetailStruct = this.ent_video_detail;
            if (entVideoDetailStruct != null) {
                aweme.entVideoDetail = entVideoDetailStruct;
            }
            PauseModalInfo pauseModalInfo = this.pause_modal_info;
            if (pauseModalInfo != null) {
                aweme.pauseModalInfo = pauseModalInfo;
            }
            ImMsgPost imMsgPost = this.im_msg_post;
            if (imMsgPost != null) {
                aweme.imMsgPost = imMsgPost;
            }
            VideoInsertionAdConfig videoInsertionAdConfig = this.insertion_ad_config;
            if (videoInsertionAdConfig != null) {
                aweme.insertionAdConfig = videoInsertionAdConfig;
            }
            SeriesBasicInfo seriesBasicInfo = this.series_basic_info;
            if (seriesBasicInfo != null) {
                aweme.seriesBasicInfo = seriesBasicInfo;
            }
            HangoutTagInfo hangoutTagInfo = this.wanna_tag;
            if (hangoutTagInfo != null) {
                aweme.hangoutTagInfo = hangoutTagInfo;
            }
            RelatedCollectsInfoStruct relatedCollectsInfoStruct = this.related_collects_info;
            if (relatedCollectsInfoStruct != null) {
                aweme.relatedCollectsInfo = relatedCollectsInfoStruct;
            }
            Integer num51 = this.has_business_prop;
            if (num51 != null) {
                aweme.hasBusinessProp = num51.intValue();
            }
            RelatedXiguaGuideStruct relatedXiguaGuideStruct = this.related_xigua_guide;
            if (relatedXiguaGuideStruct != null) {
                aweme.relatedXiguaGuide = relatedXiguaGuideStruct;
            }
            ImageCommentStruct imageCommentStruct = this.image_comment;
            if (imageCommentStruct != null) {
                aweme.imageComment = imageCommentStruct;
            }
            PreAggregationStruct preAggregationStruct = this.pre_aggregation_info;
            if (preAggregationStruct != null) {
                aweme.preAggregationInfo = preAggregationStruct;
            }
            VisualSearchStructV3 visualSearchStructV3 = this.visual_search_info;
            if (visualSearchStructV3 != null) {
                aweme.visualSearchInfo = visualSearchStructV3;
            }
            List<String> list35 = this.tts_id_list;
            if (list35 != null) {
                aweme.ttsIdList = list35;
            }
            List<String> list36 = this.ref_tts_id_list;
            if (list36 != null) {
                aweme.refTtsIdList = list36;
            }
            List<String> list37 = this.voice_modify_id_list;
            if (list37 != null) {
                aweme.voiceModifyIdList = list37;
            }
            List<String> list38 = this.ref_voice_modify_id_list;
            if (list38 != null) {
                aweme.refVoiceModifyIdList = list38;
            }
            String str57 = this.authentication_token;
            if (str57 != null) {
                aweme.authenticationToken = str57;
            }
            AwemeListenStruct awemeListenStruct = this.aweme_listen_struct;
            if (awemeListenStruct != null) {
                aweme.awemeListenStruct = awemeListenStruct;
            }
            ArticleInfoStruct articleInfoStruct = this.article_info;
            if (articleInfoStruct != null) {
                aweme.articleInfo = articleInfoStruct;
            }
            Boolean bool37 = this.is_item_rounded_corner;
            if (bool37 != null) {
                aweme.isItemRoundedCorner = bool37.booleanValue();
            }
            Integer num52 = this.shoot_camera_source;
            if (num52 != null) {
                aweme.shootCameraSource = num52.intValue();
            }
            RelatedVideoExtraStruct relatedVideoExtraStruct = this.related_video_extra;
            if (relatedVideoExtraStruct != null) {
                aweme.relatedVideoExtra = relatedVideoExtraStruct;
            }
            VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct = this.video_game_data_channel_config;
            if (videoGameDataChannelConfigStruct != null) {
                aweme.videoGameDataChannelConfig = videoGameDataChannelConfigStruct;
            }
            PoiDcardStruct poiDcardStruct = this.poi_dcard_struct;
            if (poiDcardStruct != null) {
                aweme.poiDcardStruct = poiDcardStruct;
            }
            Integer num53 = this.has_ecom_goods_card;
            if (num53 != null) {
                aweme.hasEcomGoodsCard = num53.intValue();
            }
            List<DislikeStructOpt> list39 = this.dislike_dimension_list_v2;
            if (list39 != null) {
                aweme.dislikeDimensionListV2 = list39;
            }
            FallCardStruct fallCardStruct = this.fall_card_struct;
            if (fallCardStruct != null) {
                aweme.fallCardStruct = fallCardStruct;
            }
            AwemeAnchorListStruct awemeAnchorListStruct = this.anchor_list;
            if (awemeAnchorListStruct != null) {
                aweme.anchorList = awemeAnchorListStruct;
            }
            String str58 = this.eco_system_question;
            if (str58 != null) {
                aweme.ecoSystemQuestion = str58;
            }
            EcoSystemSurveyInfo ecoSystemSurveyInfo = this.eco_system_survey_info;
            if (ecoSystemSurveyInfo != null) {
                aweme.ecoSystemSurveyInfo = ecoSystemSurveyInfo;
            }
            if (this.link_digg_data != null) {
                aweme.linkDiggData = (LinkDiggData) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), this.link_digg_data, LinkDiggData.class);
            }
            HotsoonInfoAweme hotsoonInfoAweme = this.hotsoon_info_aweme;
            if (hotsoonInfoAweme != null) {
                aweme.hotsoonInfoAweme = hotsoonInfoAweme;
            }
            GuideBtnStruct guideBtnStruct2 = this.guide_btn_dump;
            if (guideBtnStruct2 != null) {
                aweme.guideBtnDump = guideBtnStruct2;
            }
            ImageRelatedCardStruct imageRelatedCardStruct = this.image_related_card;
            if (imageRelatedCardStruct != null) {
                aweme.imageRelatedCard = imageRelatedCardStruct;
            }
            DistributeCircleStruct distributeCircleStruct = this.distribute_circle;
            if (distributeCircleStruct != null) {
                aweme.distributeCircle = distributeCircleStruct;
            }
            String str59 = this.video_ecom_product_info;
            if (str59 != null) {
                aweme.videoEcomProductInfo = str59;
            }
            Double d = this.low_active_recommend_share_score_rate;
            if (d != null) {
                aweme.lowActiveRecommendShareScoreRate = d.doubleValue();
            }
            AuthorAbInfoStruct authorAbInfoStruct = this.author_ab_info;
            if (authorAbInfoStruct != null) {
                aweme.authorAbInfo = authorAbInfoStruct;
            }
            IMShareStruct iMShareStruct = this.im_share;
            if (iMShareStruct != null) {
                aweme.imShare = iMShareStruct;
            }
            String str60 = this.ecom_video_business_params;
            if (str60 != null) {
                aweme.ecomVideoBusinessParams = str60;
            }
            CommentWordsRecommendStruct commentWordsRecommendStruct = this.comment_words_recommend;
            if (commentWordsRecommendStruct != null) {
                aweme.commentWordsRecommend = commentWordsRecommendStruct;
            }
            EffectGuideStruct effectGuideStruct2 = this.effect_guide_v2;
            if (effectGuideStruct2 != null) {
                aweme.effectGuideV2 = effectGuideStruct2;
            }
            Integer num54 = this.is_gov_media_feed_component_ctrl;
            if (num54 != null) {
                aweme.isGovMediaFeedComponentCtrl = num54.intValue();
            }
            Integer num55 = this.image_crop_ctrl;
            if (num55 != null) {
                aweme.imageCropCtrl = num55.intValue();
            }
            List<YummeRecReason> list40 = this.yumme_recreason;
            if (list40 != null) {
                aweme.yummeRecreason = list40;
            }
            Integer num56 = this.is_high_share_rate_feed;
            if (num56 != null) {
                aweme.isHighShareRateFeed = num56.intValue();
            }
            Boolean bool38 = this.is_slides;
            if (bool38 != null) {
                aweme.isSlides = bool38.booleanValue();
            }
            Integer num57 = this.is_slides_beat;
            if (num57 != null) {
                aweme.isSlidesBeat = num57.intValue();
            }
            List<Integer> list41 = this.slides_music_beats;
            if (list41 != null) {
                aweme.slidesMusicBeats = list41;
            }
            SpecialImageStruct specialImageStruct = this.special_image_info;
            if (specialImageStruct != null) {
                aweme.specialImageInfo = specialImageStruct;
            }
            Integer num58 = this.media_type;
            if (num58 != null) {
                aweme.mediaType = num58.intValue();
            }
            YummeMixInfo yummeMixInfo = this.yumme_mix_info;
            if (yummeMixInfo != null) {
                aweme.yummeMixInfo = yummeMixInfo;
            }
            List<ItemSmartEmojiStruct> list42 = this.reply_smart_emojis;
            if (list42 != null) {
                aweme.replySmartEmojis = list42;
            }
            String str61 = this.host_raw_data;
            if (str61 != null) {
                aweme.hostRawData = str61;
            }
            Boolean bool39 = this.is_host;
            if (bool39 != null) {
                aweme.isHost = bool39.booleanValue();
            }
            String str62 = this.item_expand_data;
            if (str62 != null) {
                aweme.itemExpandData = str62;
            }
            Boolean bool40 = this.dark_watermark_effect;
            if (bool40 != null) {
                aweme.darkWatermarkEffect = bool40.booleanValue();
            }
            ChanFeedVideoStruct chanFeedVideoStruct = this.chan_feed_video;
            if (chanFeedVideoStruct != null) {
                aweme.chanFeedVideo = chanFeedVideoStruct;
            }
            Long l9 = this.activity_video_type;
            if (l9 != null) {
                aweme.activityVideoType = l9.longValue();
            }
            LiveAppointmentDetail liveAppointmentDetail = this.live_appointment_info;
            if (liveAppointmentDetail != null) {
                aweme.liveAppointmentInfo = liveAppointmentDetail;
            }
            AwemeAigcStruct awemeAigcStruct = this.aigc_info;
            if (awemeAigcStruct != null) {
                aweme.aigcInfo = awemeAigcStruct;
            }
            List<String> list43 = this.create_scale_type;
            if (list43 != null) {
                aweme.createScaleType = list43;
            }
            Integer num59 = this.is_im_shared_uid_rec;
            if (num59 != null) {
                aweme.isImSharedUidRec = num59.intValue();
            }
            List<Long> list44 = this.im_shared_uid_list;
            if (list44 != null) {
                aweme.imSharedUidList = list44;
            }
            String str63 = this.raw_comment_data;
            if (str63 != null) {
                aweme.rawCommentData = str63;
            }
            Boolean bool41 = this.is_image_beat_loop;
            if (bool41 != null) {
                aweme.isImageBeatLoop = bool41.booleanValue();
            }
            Boolean bool42 = this.enable_affinity_fast_comment;
            if (bool42 != null) {
                aweme.enableAffinityFastComment = bool42.booleanValue();
            }
            String str64 = this.collect_wait2see_btn_text;
            if (str64 != null) {
                aweme.collectWait2seeBtnText = str64;
            }
            EcomVideoBizInfo ecomVideoBizInfo = this.ecom_video_info;
            if (ecomVideoBizInfo != null) {
                aweme.ecomVideoInfo = ecomVideoBizInfo;
            }
            WatchLaterInfoStruct watchLaterInfoStruct = this.watch_later_info;
            if (watchLaterInfoStruct != null) {
                aweme.watchLaterInfo = watchLaterInfoStruct;
            }
            com.ss.ugc.aweme.PlayProgressStruct playProgressStruct = this.play_progress;
            if (playProgressStruct != null) {
                aweme.playProgress = playProgressStruct;
            }
            Boolean bool43 = this.is_chime_video;
            if (bool43 != null) {
                aweme.isChimeVideo = bool43.booleanValue();
            }
            String str65 = this.chime_info;
            if (str65 != null) {
                aweme.chimeInfo = str65;
            }
            VideoInteractInfo videoInteractInfo = this.video_interact_info;
            if (videoInteractInfo != null) {
                aweme.videoInteractInfo = videoInteractInfo;
            }
            Boolean bool44 = this.guide_btn_can_share_to_group;
            if (bool44 != null) {
                aweme.guideBtnCanShareToGroup = bool44.booleanValue();
            }
            Integer num60 = this.feed_label_show;
            if (num60 != null) {
                aweme.feedLabelShow = num60.intValue();
            }
            Integer num61 = this.feed_button_show;
            if (num61 != null) {
                aweme.feedButtonShow = num61.intValue();
            }
            String str66 = this.video_ecom_search_card_info;
            if (str66 != null) {
                aweme.videoEcomSearchCardInfo = str66;
            }
            UniversalFeedPopSurveyInfo universalFeedPopSurveyInfo = this.universal_feed_pop_survey_info;
            if (universalFeedPopSurveyInfo != null) {
                aweme.universalFeedPopSurveyInfo = universalFeedPopSurveyInfo;
            }
            EnterpriseImStruct enterpriseImStruct = this.enterprise_im_info;
            if (enterpriseImStruct != null) {
                aweme.enterpriseImInfo = enterpriseImStruct;
            }
            SelectEpisodeButtonStruct selectEpisodeButtonStruct = this.select_episode_button;
            if (selectEpisodeButtonStruct != null) {
                aweme.selectEpisodeButton = selectEpisodeButtonStruct;
            }
            String str67 = this.favour_rp_no;
            if (str67 != null) {
                aweme.favourRpNo = str67;
            }
            NearbyVideoAttribute nearbyVideoAttribute = this.nearby_video_attribute;
            if (nearbyVideoAttribute != null) {
                aweme.nearbyVideoAttribute = nearbyVideoAttribute;
            }
            ContentChargeStruct contentChargeStruct = this.charge_info;
            if (contentChargeStruct != null) {
                aweme.chargeInfo = contentChargeStruct;
            }
            EntertainmentProductStruct entertainmentProductStruct = this.entertainment_product_info;
            if (entertainmentProductStruct != null) {
                aweme.entertainmentProductInfo = entertainmentProductStruct;
            }
            String str68 = this.caption;
            if (str68 != null) {
                aweme.caption = str68;
            }
            String str69 = this.item_title;
            if (str69 != null) {
                aweme.itemTitle = str69;
            }
            ChanFeedLiveStruct chanFeedLiveStruct = this.chan_feed_live;
            if (chanFeedLiveStruct != null) {
                aweme.chanFeedLive = chanFeedLiveStruct;
            }
            String str70 = this.flash_mob_speak_id;
            if (str70 != null) {
                aweme.flashMobSpeakId = str70;
            }
            Boolean bool45 = this.is_use_music;
            if (bool45 != null) {
                aweme.isUseMusic = bool45.booleanValue();
            }
            Integer num62 = this.is_share_btn_recall;
            if (num62 != null) {
                aweme.isShareBtnRecall = num62.intValue();
            }
            Integer num63 = this.share_btn_recall_type;
            if (num63 != null) {
                aweme.shareBtnRecallType = num63.intValue();
            }
            String str71 = this.share_rec_extra;
            if (str71 != null) {
                aweme.shareRecExtra = str71;
            }
            CrowdPayControllerInfo crowdPayControllerInfo = this.crowd_pay_controller_info;
            if (crowdPayControllerInfo != null) {
                aweme.crowdPayControllerInfo = crowdPayControllerInfo;
            }
            Long l10 = this.original;
            if (l10 != null) {
                aweme.original = l10.longValue();
            }
            FastReplyData fastReplyData = this.fast_reply_data;
            if (fastReplyData != null) {
                aweme.fastReplyData = fastReplyData;
            }
            FeedFlowControllerInfo feedFlowControllerInfo = this.feed_flow_controller_info;
            if (feedFlowControllerInfo != null) {
                aweme.feedFlowControllerInfo = feedFlowControllerInfo;
            }
            Integer num64 = this.chapter_type;
            if (num64 != null) {
                aweme.chapterType = num64.intValue();
            }
            ChanFeedExtraStruct chanFeedExtraStruct = this.chan_feed_extra;
            if (chanFeedExtraStruct != null) {
                aweme.chanFeedExtra = chanFeedExtraStruct;
            }
            Integer num65 = this.publish_way;
            if (num65 != null) {
                aweme.publishWay = num65.intValue();
            }
            Integer num66 = this.search_hashtag_line_breaking;
            if (num66 != null) {
                aweme.searchHashtagLineBreaking = num66.intValue();
            }
            RecWordStruct recWordStruct = this.rec_word_struct;
            if (recWordStruct != null) {
                aweme.recWordStruct = recWordStruct;
            }
            String str72 = this.cf_text_notes;
            if (str72 != null) {
                aweme.cfTextNotes = str72;
            }
            Long l11 = this.cf_text_ttl;
            if (l11 != null) {
                aweme.cfTextTtl = l11.longValue();
            }
            XiGuaBaseInfo xiGuaBaseInfo = this.xigua_base_info;
            if (xiGuaBaseInfo != null) {
                aweme.xiguaBaseInfo = xiGuaBaseInfo;
            }
            Boolean bool46 = this.is_auto_play;
            if (bool46 != null) {
                aweme.isAutoPlay = bool46.booleanValue();
            }
            Boolean bool47 = this.mark_largely_following;
            if (bool47 != null) {
                aweme.markLargelyFollowing = bool47.booleanValue();
            }
            MusicCardInfo musicCardInfo = this.music_card_info;
            if (musicCardInfo != null) {
                aweme.musicCardInfo = musicCardInfo;
            }
            Long l12 = this.multi_images_auto_play_state;
            if (l12 != null) {
                aweme.multiImagesAutoPlayState = l12.longValue();
            }
            GeneralLabelStruct generalLabelStruct = this.general_label;
            if (generalLabelStruct != null) {
                aweme.generalLabel = generalLabelStruct;
            }
            Integer num67 = this.chapter_gen_type;
            if (num67 != null) {
                aweme.chapterGenType = num67.intValue();
            }
            String str73 = this.comment_common_data;
            if (str73 != null) {
                aweme.commentCommonData = str73;
            }
            FriendRecommendInfoStruct friendRecommendInfoStruct = this.friend_recommend_info;
            if (friendRecommendInfoStruct != null) {
                aweme.friendRecommendInfo = friendRecommendInfoStruct;
            }
            WannaInterButtonStruct wannaInterButtonStruct = this.wanna_inter_button;
            if (wannaInterButtonStruct != null) {
                aweme.wannaInterButton = wannaInterButtonStruct;
            }
            Boolean bool48 = this.is_avoid_gold_pendant;
            if (bool48 != null) {
                aweme.isAvoidGoldPendant = bool48.booleanValue();
            }
            AdChargeConfig adChargeConfig = this.ad_charge_config;
            if (adChargeConfig != null) {
                aweme.adChargeConfig = adChargeConfig;
            }
            Boolean bool49 = this.is_recent_friend_item;
            if (bool49 != null) {
                aweme.isRecentFriendItem = bool49.booleanValue();
            }
            List<RelationDynamicLabel> list45 = this.relation_labels;
            if (list45 != null) {
                aweme.relationLabels = list45;
            }
            String str74 = this.resp_from;
            if (str74 != null) {
                aweme.respFrom = str74;
            }
            ImageInsCreationInfo imageInsCreationInfo = this.image_ins_creation_info;
            if (imageInsCreationInfo != null) {
                aweme.imageInsCreationInfo = imageInsCreationInfo;
            }
            Boolean bool50 = this.enable_comment_sticker_rec;
            if (bool50 != null) {
                aweme.enableCommentStickerRec = bool50.booleanValue();
            }
            Integer num68 = this.incentive_item_type;
            if (num68 != null) {
                aweme.incentiveItemType = num68.intValue();
            }
            Integer num69 = this.has_image_sticker;
            if (num69 != null) {
                aweme.hasImageSticker = num69.intValue();
            }
            WatchLaterRecommendTipsStruct watchLaterRecommendTipsStruct = this.watch_later_recommend_tips;
            if (watchLaterRecommendTipsStruct != null) {
                aweme.watchLaterRecommendTips = watchLaterRecommendTipsStruct;
            }
            Aweme aweme5 = this.convert_aweme;
            if (aweme5 != null) {
                aweme.convertAweme = aweme5;
            }
            Integer num70 = this.video_share_edit_status;
            if (num70 != null) {
                aweme.videoShareEditStatus = num70.intValue();
            }
            Integer num71 = this.has_image_template;
            if (num71 != null) {
                aweme.hasImageTemplate = num71.intValue();
            }
            List<TrendsInfo> list46 = this.trends_infos;
            if (list46 != null) {
                aweme.trendsInfos = list46;
            }
            UnifiedMusicGroupStruct unifiedMusicGroupStruct = this.unified_music_group;
            if (unifiedMusicGroupStruct != null) {
                aweme.unifiedMusicGroup = unifiedMusicGroupStruct;
            }
            UrlModel urlModel8 = this.medium_ai_cover_small;
            if (urlModel8 != null) {
                aweme.mediumAiCoverSmall = urlModel8;
            }
            Boolean bool51 = this.hit_n1_strategy;
            if (bool51 != null) {
                aweme.hitN1Strategy = bool51.booleanValue();
            }
            Boolean bool52 = this.is_set_bff_val;
            if (bool52 != null) {
                aweme.isSetBffVal = bool52.booleanValue();
            }
            InteractBarStruct interactBarStruct = this.interact_bar;
            if (interactBarStruct != null) {
                aweme.interactBar = interactBarStruct;
            }
            Integer num72 = this.is_24_story;
            if (num72 != null) {
                aweme.is24Story = num72.intValue();
            }
            IMShortcutShareInfo iMShortcutShareInfo = this.im_shortcut_share_info;
            if (iMShortcutShareInfo != null) {
                aweme.imShortcutShareInfo = iMShortcutShareInfo;
            }
            RecommendChapterInfo recommendChapterInfo = this.recommend_chapter_info;
            if (recommendChapterInfo != null) {
                aweme.recommendChapterInfo = recommendChapterInfo;
            }
            String str75 = this.chapter_abstract;
            if (str75 != null) {
                aweme.chapterAbstract = str75;
            }
            Integer num73 = this.chapter_review_status;
            if (num73 != null) {
                aweme.chapterReviewStatus = num73.intValue();
            }
            List<String> list47 = this.share_rank_sec_uid_list;
            if (list47 != null) {
                aweme.shareRankSecUidList = list47;
            }
            LVideoAdChargeInfo lVideoAdChargeInfo = this.lvideo_ad_charge_config;
            if (lVideoAdChargeInfo != null) {
                aweme.lvideoAdChargeConfig = lVideoAdChargeInfo;
            }
            AdChargePassiveUnlockConfig adChargePassiveUnlockConfig = this.ad_charge_passive_unlock_config;
            if (adChargePassiveUnlockConfig != null) {
                aweme.adChargePassiveUnlockConfig = adChargePassiveUnlockConfig;
            }
            CommonBtnStruct commonBtnStruct = this.common_button;
            if (commonBtnStruct != null) {
                aweme.commonButton = commonBtnStruct;
            }
            Integer num74 = this.is_friend_panel;
            if (num74 != null) {
                aweme.isFriendPanel = num74.intValue();
            }
            LifeAnchorShowExtra lifeAnchorShowExtra = this.life_anchor_show_extra;
            if (lifeAnchorShowExtra != null) {
                aweme.lifeAnchorShowExtra = lifeAnchorShowExtra;
            }
            HotspotAnchorStruct hotspotAnchorStruct = this.hotspot_comment_entrance;
            if (hotspotAnchorStruct != null) {
                aweme.hotspotCommentEntrance = hotspotAnchorStruct;
            }
            Integer num75 = this.friend_interaction;
            if (num75 != null) {
                aweme.friendInteraction = num75.intValue();
            }
            Integer num76 = this.ai_clone_switch;
            if (num76 != null) {
                aweme.aiCloneSwitch = num76.intValue();
            }
            Integer num77 = this.image_item_quality_level;
            if (num77 != null) {
                aweme.imageItemQualityLevel = num77.intValue();
            }
            NovelCommentBarInfo novelCommentBarInfo = this.novel_comment_bar_info;
            if (novelCommentBarInfo != null) {
                aweme.novelCommentBarInfo = novelCommentBarInfo;
            }
            ItemEpisodeInfo itemEpisodeInfo = this.item_episode_info;
            if (itemEpisodeInfo != null) {
                aweme.itemEpisodeInfo = itemEpisodeInfo;
            }
            InteractCardStruct interactCardStruct = this.interact_card;
            if (interactCardStruct != null) {
                aweme.interactCard = interactCardStruct;
            }
            EntertainmentUIConfig entertainmentUIConfig = this.entertainment_ui_config;
            if (entertainmentUIConfig != null) {
                aweme.entertainmentUiConfig = entertainmentUIConfig;
            }
            ItemEntVIPChargeInfo itemEntVIPChargeInfo = this.ent_vip_charge_info;
            if (itemEntVIPChargeInfo != null) {
                aweme.entVipChargeInfo = itemEntVIPChargeInfo;
            }
            ItemEntRightInfo itemEntRightInfo = this.ent_right_info;
            if (itemEntRightInfo != null) {
                aweme.entRightInfo = itemEntRightInfo;
            }
            Integer num78 = this.cert_label_style;
            if (num78 != null) {
                aweme.certLabelStyle = num78.intValue();
            }
            String str76 = this.smart_emoji_extra;
            if (str76 != null) {
                aweme.smartEmojiExtra = str76;
            }
            Integer num79 = this.pc_guide_channel_id;
            if (num79 != null) {
                aweme.pcGuideChannelId = num79.intValue();
            }
            List<ChapterBarColorInfo> list48 = this.chapter_bar_color;
            if (list48 != null) {
                aweme.chapterBarColor = list48;
            }
            LifePoiCommentTopBarStruct lifePoiCommentTopBarStruct = this.life_comment_top_bar_info;
            if (lifePoiCommentTopBarStruct != null) {
                aweme.lifeCommentTopBarInfo = lifePoiCommentTopBarStruct;
            }
            Aweme aweme6 = this.share_post_origin_item;
            if (aweme6 != null) {
                aweme.sharePostOriginItem = aweme6;
            }
            CommentStruct commentStruct = this.share_post_origin_comment;
            if (commentStruct != null) {
                aweme.sharePostOriginComment = commentStruct;
            }
            SharePostInfo sharePostInfo = this.share_post_info;
            if (sharePostInfo != null) {
                aweme.sharePostInfo = sharePostInfo;
            }
            CommonAnchorStruct commonAnchorStruct = this.common_anchor;
            if (commonAnchorStruct != null) {
                aweme.commonAnchor = commonAnchorStruct;
            }
            ItemPreAccessChargeInfo itemPreAccessChargeInfo = this.pre_access_charge_info;
            if (itemPreAccessChargeInfo != null) {
                aweme.preAccessChargeInfo = itemPreAccessChargeInfo;
            }
            Boolean bool53 = this.hide_recommend_reason;
            if (bool53 != null) {
                aweme.hideRecommendReason = bool53.booleanValue();
            }
            Integer num80 = this.flash_mob_trends;
            if (num80 != null) {
                aweme.flashMobTrends = num80.intValue();
            }
            Integer num81 = this.has_trends;
            if (num81 != null) {
                aweme.hasTrends = num81.intValue();
            }
            EntertainmentLogExtraStruct entertainmentLogExtraStruct = this.ent_log_extra;
            if (entertainmentLogExtraStruct != null) {
                aweme.entLogExtra = entertainmentLogExtraStruct;
            }
            String str77 = this.triangle_share_list_rank_map;
            if (str77 != null) {
                aweme.triangleShareListRankMap = str77;
            }
            HotspotAnchorStruct hotspotAnchorStruct2 = this.hotspot_latest_progress_entrance;
            if (hotspotAnchorStruct2 != null) {
                aweme.hotspotLatestProgressEntrance = hotspotAnchorStruct2;
            }
            SeriesHighlight seriesHighlight = this.series_highlight;
            if (seriesHighlight != null) {
                aweme.seriesHighlight = seriesHighlight;
            }
            String str78 = this.aweme_type_tags;
            if (str78 != null) {
                aweme.awemeTypeTags = str78;
            }
            String str79 = this.origin_duet_resource_uri;
            if (str79 != null) {
                aweme.originDuetResourceUri = str79;
            }
            GrantByStrategyConfig grantByStrategyConfig = this.grant_by_strategy_config;
            if (grantByStrategyConfig != null) {
                aweme.grantByStrategyConfig = grantByStrategyConfig;
            }
            Boolean bool54 = this.show_add_mate_btn;
            if (bool54 != null) {
                aweme.showAddMateBtn = bool54.booleanValue();
            }
            DouyinSelectRelatedStruct douyinSelectRelatedStruct = this.douyin_select_related_struct;
            if (douyinSelectRelatedStruct != null) {
                aweme.douyinSelectRelatedStruct = douyinSelectRelatedStruct;
            }
            SicilyCommentBar sicilyCommentBar = this.sicily_comment_bar;
            if (sicilyCommentBar != null) {
                aweme.sicilyCommentBar = sicilyCommentBar;
            }
            Boolean bool55 = this.can_cache_to_local;
            if (bool55 != null) {
                aweme.canCacheToLocal = bool55.booleanValue();
            }
            Integer num82 = this.comment_protection_mode;
            if (num82 != null) {
                aweme.commentProtectionMode = num82.intValue();
            }
            TrendsMusicInfo trendsMusicInfo = this.trends_top_music;
            if (trendsMusicInfo != null) {
                aweme.trendsTopMusic = trendsMusicInfo;
            }
            List<MvInfo> list49 = this.mv_info;
            if (list49 != null) {
                aweme.mvInfo = list49;
            }
            PublishPlusAlienation publishPlusAlienation = this.publish_plus_alienation;
            if (publishPlusAlienation != null) {
                aweme.publishPlusAlienation = publishPlusAlienation;
            }
            Boolean bool56 = this.recommend_mate;
            if (bool56 != null) {
                aweme.recommendMate = bool56.booleanValue();
            }
            LynxCardStruct lynxCardStruct = this.lynx_card_struct;
            if (lynxCardStruct != null) {
                aweme.lynxCardStruct = lynxCardStruct;
            }
            Integer num83 = this.original_anchor_type;
            if (num83 != null) {
                aweme.originalAnchorType = num83.intValue();
            }
            GofeedBizStruct gofeedBizStruct = this.gofeed_biz_fields;
            if (gofeedBizStruct != null) {
                aweme.gofeedBizFields = gofeedBizStruct;
            }
            GameTagSetStruct gameTagSetStruct = this.game_tag_info;
            if (gameTagSetStruct != null) {
                aweme.gameTagInfo = gameTagSetStruct;
            }
            MusicEditButton musicEditButton = this.music_edit_button;
            if (musicEditButton != null) {
                aweme.musicEditButton = musicEditButton;
            }
            ComponentControlInfo componentControlInfo = this.component_control;
            if (componentControlInfo != null) {
                aweme.componentControl = componentControlInfo;
            }
            String str80 = this.effect_social_data;
            if (str80 != null) {
                aweme.effectSocialData = str80;
            }
            String str81 = this.channel_track_param;
            if (str81 != null) {
                aweme.channelTrackParam = str81;
            }
            Integer num84 = this.disable_comment_chunk;
            if (num84 != null) {
                aweme.disableCommentChunk = num84.intValue();
            }
            Integer num85 = this.test_for_breaker;
            if (num85 != null) {
                aweme.testForBreaker = num85.intValue();
            }
            String str82 = this.test_for_breaker_str;
            if (str82 != null) {
                aweme.testForBreakerStr = str82;
            }
            FriendInteractionInfoStruct friendInteractionInfoStruct = this.interactive_info;
            if (friendInteractionInfoStruct != null) {
                aweme.interactiveInfo = friendInteractionInfoStruct;
            }
            SeriesMaterialInfo seriesMaterialInfo = this.series_material_info;
            if (seriesMaterialInfo != null) {
                aweme.seriesMaterialInfo = seriesMaterialInfo;
            }
            SeriesPlayDetailInfo seriesPlayDetailInfo = this.series_play_info;
            if (seriesPlayDetailInfo != null) {
                aweme.seriesPlayInfo = seriesPlayDetailInfo;
            }
            Boolean bool57 = this.avoid_feed_pendant;
            if (bool57 != null) {
                aweme.avoidFeedPendant = bool57.booleanValue();
            }
            String str83 = this.trends_event_track;
            if (str83 != null) {
                aweme.trendsEventTrack = str83;
            }
            Integer num86 = this.cf_can_comment;
            if (num86 != null) {
                aweme.cfCanComment = num86.intValue();
            }
            Integer num87 = this.is_new_share;
            if (num87 != null) {
                aweme.isNewShare = num87.intValue();
            }
            String str84 = this.shoot_way;
            if (str84 != null) {
                aweme.shootWay = str84;
            }
            EntPaidTouchPointInfo entPaidTouchPointInfo = this.ent_paid_touch_point_info;
            if (entPaidTouchPointInfo != null) {
                aweme.entPaidTouchPointInfo = entPaidTouchPointInfo;
            }
            SelectModelCoverStruct selectModelCoverStruct = this.select_model_cover;
            if (selectModelCoverStruct != null) {
                aweme.selectModelCover = selectModelCoverStruct;
            }
            String str85 = this.live_sort_info;
            if (str85 != null) {
                aweme.liveSortInfo = str85;
            }
            RelatedVideoInfo relatedVideoInfo = this.related_video_info;
            if (relatedVideoInfo != null) {
                aweme.relatedVideoInfo = relatedVideoInfo;
            }
            Integer num88 = this.is_stranger_story;
            if (num88 != null) {
                aweme.isStrangerStory = num88.intValue();
            }
            ChapterData chapterData = this.chapter_data;
            if (chapterData != null) {
                aweme.chapterData = chapterData;
            }
            TcrMatchSeriesInfo tcrMatchSeriesInfo = this.tcr_match_series_info;
            if (tcrMatchSeriesInfo != null) {
                aweme.tcrMatchSeriesInfo = tcrMatchSeriesInfo;
            }
            AiSearchStruct aiSearchStruct = this.ai_search_struct;
            if (aiSearchStruct != null) {
                aweme.aiSearchStruct = aiSearchStruct;
            }
            String str86 = this.follow_material_info;
            if (str86 != null) {
                aweme.followMaterialInfo = str86;
            }
            SelectUGBarInfo selectUGBarInfo = this.select_ug_bar;
            if (selectUGBarInfo != null) {
                aweme.selectUgBar = selectUGBarInfo;
            }
            Integer num89 = this.is_avatar_live;
            if (num89 != null) {
                aweme.isAvatarLive = num89.intValue();
            }
            String str87 = this.avatar_info;
            if (str87 != null) {
                aweme.avatarInfo = str87;
            }
            SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct = this.sicily_carousel_bar_info;
            if (sicilyCarouselBarInfoStruct != null) {
                aweme.sicilyCarouselBarInfo = sicilyCarouselBarInfoStruct;
            }
            EcomNonCartComponentStruct ecomNonCartComponentStruct = this.ecom_non_cart_component_struct;
            if (ecomNonCartComponentStruct != null) {
                aweme.ecomNonCartComponentStruct = ecomNonCartComponentStruct;
            }
            Integer num90 = this.entertainment_video_type;
            if (num90 != null) {
                aweme.entertainmentVideoType = num90.intValue();
            }
            PreviewConfig previewConfig = this.entertainment_preview_config;
            if (previewConfig != null) {
                aweme.entertainmentPreviewConfig = previewConfig;
            }
            GalileoPadTextcropStruct galileoPadTextcropStruct = this.galileo_pad_textcrop;
            if (galileoPadTextcropStruct != null) {
                aweme.galileoPadTextcrop = galileoPadTextcropStruct;
            }
            String str88 = this.ecom_video_sample_info;
            if (str88 != null) {
                aweme.ecomVideoSampleInfo = str88;
            }
            UgcTrendsGameInfo ugcTrendsGameInfo = this.ugc_trends_game_info;
            if (ugcTrendsGameInfo != null) {
                aweme.ugcTrendsGameInfo = ugcTrendsGameInfo;
            }
            MetaInfoStruct metaInfoStruct = this.meta_info;
            if (metaInfoStruct != null) {
                aweme.metaInfo = metaInfoStruct;
            }
            Integer num91 = this.is_moment_story;
            if (num91 != null) {
                aweme.isMomentStory = num91.intValue();
            }
            Integer num92 = this.is_moment_history;
            if (num92 != null) {
                aweme.isMomentHistory = num92.intValue();
            }
            Integer num93 = this.cf_assets_type;
            if (num93 != null) {
                aweme.cfAssetsType = num93.intValue();
            }
            Integer num94 = this.story_disable_comment;
            if (num94 != null) {
                aweme.storyDisableComment = num94.intValue();
            }
            Music music2 = this.key_clip;
            if (music2 != null) {
                aweme.keyClip = music2;
            }
            String str89 = this.fingerprint;
            if (str89 != null) {
                aweme.fp = str89;
            }
            Boolean bool58 = this.is_brief;
            if (bool58 != null) {
                aweme.isBrief = bool58.booleanValue();
            }
            aweme.setContainer(this.map);
            aweme.setInitContainer();
            return aweme;
        }

        public final void A(Integer num) {
            this.is_moment_history = num;
        }

        public final void A0(Long l) {
            this.listen_video_status = l;
        }

        public final void A1(PoiStruct poiStruct) {
            this.poi_info = poiStruct;
        }

        public final void A2(SeriesMaterialInfo seriesMaterialInfo) {
            this.series_material_info = seriesMaterialInfo;
        }

        public final void A3(String str) {
            this.test_for_breaker_str = str;
        }

        public final void B(Integer num) {
            this.is_moment_story = num;
        }

        public final void B0(AwemeLiteStruct awemeLiteStruct) {
            this.lite_info = awemeLiteStruct;
        }

        public final void B1(ItemPreAccessChargeInfo itemPreAccessChargeInfo) {
            this.pre_access_charge_info = itemPreAccessChargeInfo;
        }

        public final void B2(SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
            this.series_paid_info = seriesItemPaidInfoStruct;
        }

        public final void B3(ReadingBarStruct readingBarStruct) {
            this.toutiao_reading_bar = readingBarStruct;
        }

        public final void C(Integer num) {
            this.is_multi_content = num;
        }

        public final void C0(LiveAppointmentDetail liveAppointmentDetail) {
            this.live_appointment_info = liveAppointmentDetail;
        }

        public final void C1(PreAggregationStruct preAggregationStruct) {
            this.pre_aggregation_info = preAggregationStruct;
        }

        public final void C2(SeriesPlayDetailInfo seriesPlayDetailInfo) {
            this.series_play_info = seriesPlayDetailInfo;
        }

        public final void C3(String str) {
            this.trends_event_track = str;
        }

        public final void D(Boolean bool) {
            this.is_music_backup = bool;
        }

        public final void D0(LiveFeedbackCard liveFeedbackCard) {
            this.live_feedback_card = liveFeedbackCard;
        }

        public final void D1(String str) {
            this.pre_forward_id = str;
        }

        public final void D2(SeriesUgTaskStruct seriesUgTaskStruct) {
            this.series_ug_task = seriesUgTaskStruct;
        }

        public final void D3(TrendsMusicInfo trendsMusicInfo) {
            this.trends_top_music = trendsMusicInfo;
        }

        public final void E(Integer num) {
            this.is_new_share = num;
        }

        public final void E0(String str) {
            this.live_reason = str;
        }

        public final void E1(Preload preload) {
            this.preload = preload;
        }

        public final void E2(Integer num) {
            this.share_btn_recall_type = num;
        }

        public final void E3(String str) {
            this.triangle_share_list_rank_map = str;
        }

        public final void F(Integer num) {
            this.is_new_text_mode = num;
        }

        public final void F0(String str) {
            this.live_sort_info = str;
        }

        public final void F1(String str) {
            this.press_panel_info = str;
        }

        public final void F2(String str) {
            this.share_from = str;
        }

        public final void F3(UgcTrendsGameInfo ugcTrendsGameInfo) {
            this.ugc_trends_game_info = ugcTrendsGameInfo;
        }

        public final void G(Boolean bool) {
            this.is_origin_text = bool;
        }

        public final void G0(String str) {
            this.live_type = str;
        }

        public final void G1(Boolean bool) {
            this.prevent_download = bool;
        }

        public final void G2(ShareInfo shareInfo) {
            this.share_info = shareInfo;
        }

        public final void G3(UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
            this.unified_music_group = unifiedMusicGroupStruct;
        }

        public final void H(Boolean bool) {
            this.is_pgcshow = bool;
        }

        public final void H0(Double d) {
            this.low_active_recommend_share_score_rate = d;
        }

        public final void H1(String str) {
            this.preview_title = str;
        }

        public final void H2(SharePostInfo sharePostInfo) {
            this.share_post_info = sharePostInfo;
        }

        public final void H3(UniversalFeedPopSurveyInfo universalFeedPopSurveyInfo) {
            this.universal_feed_pop_survey_info = universalFeedPopSurveyInfo;
        }

        public final void I(Boolean bool) {
            this.is_recent_friend_item = bool;
        }

        public final void I0(LVideoAdChargeInfo lVideoAdChargeInfo) {
            this.lvideo_ad_charge_config = lVideoAdChargeInfo;
        }

        public final void I1(Integer num) {
            this.preview_video_status = num;
        }

        public final void I2(CommentStruct commentStruct) {
            this.share_post_origin_comment = commentStruct;
        }

        public final void I3(Integer num) {
            this.user_cert_label = num;
        }

        public final void J(Boolean bool) {
            this.is_relieve = bool;
        }

        public final void J0(LVideoBriefStruct lVideoBriefStruct) {
            this.lvideo_brief = lVideoBriefStruct;
        }

        public final void J1(PromotionOtherInfo promotionOtherInfo) {
            this.promotion_other_info = promotionOtherInfo;
        }

        public final void J2(Aweme aweme) {
            this.share_post_origin_item = aweme;
        }

        public final void J3(Integer num) {
            this.user_digged = num;
        }

        public final void K(Boolean bool) {
            this.is_set_bff_val = bool;
        }

        public final void K0(LynxCardStruct lynxCardStruct) {
            this.lynx_card_struct = lynxCardStruct;
        }

        public final void K1(PublishPlusAlienation publishPlusAlienation) {
            this.publish_plus_alienation = publishPlusAlienation;
        }

        public final void K2(String str) {
            this.share_rec_extra = str;
        }

        public final void K3(Long l) {
            this.user_digged_emoji = l;
        }

        public final void L(Integer num) {
            this.is_share_btn_recall = num;
        }

        public final void L0(String str) {
            this.main_arch_common = str;
        }

        public final void L1(Integer num) {
            this.publish_way = num;
        }

        public final void L2(ShareRiskWarningStruct shareRiskWarningStruct) {
            this.share_risk_warning = shareRiskWarningStruct;
        }

        public final void L3(UserProfileInitInfo userProfileInitInfo) {
            this.user_profile_init_info = userProfileInitInfo;
        }

        public final void LIZ(AwemeACLShare awemeACLShare) {
            this.acl_info = awemeACLShare;
        }

        public final void LIZIZ(AwemeActivity awemeActivity) {
            this.activity = awemeActivity;
        }

        public final void LIZJ(CommerceActivityStruct commerceActivityStruct) {
            this.activity_pendant = commerceActivityStruct;
        }

        public final void LIZLLL(Long l) {
            this.activity_video_type = l;
        }

        public final void LJ(Integer num) {
            this.ad_aweme_source = num;
        }

        public final void LJFF(AdChargeConfig adChargeConfig) {
            this.ad_charge_config = adChargeConfig;
        }

        public final void LJI(AdChargePassiveUnlockConfig adChargePassiveUnlockConfig) {
            this.ad_charge_passive_unlock_config = adChargePassiveUnlockConfig;
        }

        public final void LJII(Integer num) {
            this.ad_link_type = num;
        }

        public final void LJIIIIZZ(String str) {
            this.ad_order_id = str;
        }

        public final void LJIIIZ(String str) {
            this.ad_schedule = str;
        }

        public final void LJIIJ(AddicStruct addicStruct) {
            this.addic_data = addicStruct;
        }

        public final void LJIIJJI(String str) {
            this.addic_info = str;
        }

        public final void LJIIL(AdmireAuth admireAuth) {
            this.admire_auth = admireAuth;
        }

        public final void LJIILIIL(Integer num) {
            this.ai_clone_switch = num;
        }

        public final void LJIILJJIL(String str) {
            this.ai_memory_info = str;
        }

        public final void LJIILL(AiSearchStruct aiSearchStruct) {
            this.ai_search_struct = aiSearchStruct;
        }

        public final void LJIILLIIL(AwemeAigcStruct awemeAigcStruct) {
            this.aigc_info = awemeAigcStruct;
        }

        public final void LJIIZILJ(AncestorInfoStruct ancestorInfoStruct) {
            this.ancestor_info = ancestorInfoStruct;
        }

        public final void LJIJ(Anchor anchor) {
            this.anchor = anchor;
        }

        public final void LJIJI(AnchorInfo anchorInfo) {
            this.anchor_info = anchorInfo;
        }

        public final void LJIJJ(AwemeAnchorListStruct awemeAnchorListStruct) {
            this.anchor_list = awemeAnchorListStruct;
        }

        public final void LJIJJLI(AnimatedImageStruct animatedImageStruct) {
            this.animated_image_info = animatedImageStruct;
        }

        public final void LJIL(ArticleInfoStruct articleInfoStruct) {
            this.article_info = articleInfoStruct;
        }

        public final void LJJ(String str) {
            this.authentication_token = str;
        }

        public final void LJJI(User user) {
            this.author = user;
        }

        public final void LJJIFFI(AuthorAbInfoStruct authorAbInfoStruct) {
            this.author_ab_info = authorAbInfoStruct;
        }

        public final void LJJII(Long l) {
            this.author_mask_tag = l;
        }

        public final void LJJIII(Long l) {
            this.author_user_id = l;
        }

        public final void LJJIIJ(String str) {
            this.avatar_info = str;
        }

        public final void LJJIIJZLJL(Boolean bool) {
            this.avoid_feed_pendant = bool;
        }

        public final void LJJIIZ(AwemeACLShare awemeACLShare) {
            this.aweme_acl = awemeACLShare;
        }

        public final void LJJIIZI(AwemeControl awemeControl) {
            this.aweme_control = awemeControl;
        }

        public final void LJJIJ(String str) {
            this.aweme_id = str;
        }

        public final void LJJIJIIJI(AwemeListenStruct awemeListenStruct) {
            this.aweme_listen_struct = awemeListenStruct;
        }

        public final void LJJIJIIJIL(Integer num) {
            this.aweme_type = num;
        }

        public final void LJJIJIL(String str) {
            this.aweme_type_tags = str;
        }

        public final void LJJIJL(BannerTip bannerTip) {
            this.banner_tip = bannerTip;
        }

        public final void LJJIJLIJ(Integer num) {
            this.bodydance_score = num;
        }

        public final void LJJIL(TcBonus tcBonus) {
            this.bonus = tcBonus;
        }

        public final void LJJIZ(BookBarStruct bookBarStruct) {
            this.book_bar = bookBarStruct;
        }

        public final void LJJJ(String str) {
            this.boost_history_id = str;
        }

        public final void LJJJIL(Boolean bool) {
            this.can_cache_to_local = bool;
        }

        public final void LJJJJ(String str) {
            this.caption = str;
        }

        public final void LJJJJI(Long l) {
            this.caption_template_id = l;
        }

        public final void LJJJJIZL(Integer num) {
            this.category_da = num;
        }

        public final void LJJJJJ(HotSearchEntity hotSearchEntity) {
            this.cell_hotsearch_data = hotSearchEntity;
        }

        public final void LJJJJJL(RoomFeedCellStruct roomFeedCellStruct) {
            this.cell_room = roomFeedCellStruct;
        }

        public final void LJJJJL(Integer num) {
            this.cert_label_style = num;
        }

        public final void LJJJJLI(Integer num) {
            this.cf_assets_type = num;
        }

        public final void LJJJJLL(Integer num) {
            this.cf_can_comment = num;
        }

        public final void LJJJJZ(CFGroupStruct cFGroupStruct) {
            this.cf_group = cFGroupStruct;
        }

        public final void LJJJJZI(Integer num) {
            this.cf_item_type = num;
        }

        public final void LJJJLIIL(String str) {
            this.cf_text_notes = str;
        }

        public final void LJJJLL(Long l) {
            this.cf_text_ttl = l;
        }

        public final void LJJJLZIJ(ChanFeedExtraStruct chanFeedExtraStruct) {
            this.chan_feed_extra = chanFeedExtraStruct;
        }

        public final void LJJJZ(ChanFeedLiveStruct chanFeedLiveStruct) {
            this.chan_feed_live = chanFeedLiveStruct;
        }

        public final void LJJL(ChanFeedVideoStruct chanFeedVideoStruct) {
            this.chan_feed_video = chanFeedVideoStruct;
        }

        public final void LJJLI(String str) {
            this.channel_track_param = str;
        }

        public final void LJJLIIIIJ(String str) {
            this.chapter_abstract = str;
        }

        public final void LJJLIIIJ(ChapterData chapterData) {
            this.chapter_data = chapterData;
        }

        public final void LJJLIIIJILLIZJL(Integer num) {
            this.chapter_gen_type = num;
        }

        public final void LJJLIIIJJI(Integer num) {
            this.chapter_review_status = num;
        }

        public final void LJJLIIIJJIZ(Integer num) {
            this.chapter_type = num;
        }

        public final void LJJLIIIJL(ContentChargeStruct contentChargeStruct) {
            this.charge_info = contentChargeStruct;
        }

        public final void LJJLIIIJLJLI(String str) {
            this.chime_info = str;
        }

        public final void LJJLIIIJLLLLLLLZ(CircleTipStruct circleTipStruct) {
            this.circle_info = circleTipStruct;
        }

        public final void LJJLIIJ(String str) {
            this.city = str;
        }

        public final void LJJLIL(ClaInfo claInfo) {
            this.cla_info = claInfo;
        }

        public final void LJJLJ(ClipPagingStruct clipPagingStruct) {
            this.clip_paging = clipPagingStruct;
        }

        public final void LJJLJLI(CloudGameStruct cloudGameStruct) {
            this.cloud_game = cloudGameStruct;
        }

        public final void LJJLL(Boolean bool) {
            this.cmt_swt = bool;
        }

        public final void LJJZ(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
            this.cny_info = liveAwesomeSplashInfo;
        }

        public final void LJJZZI(Integer num) {
            this.collect_stat = num;
        }

        public final void LJJZZIII(String str) {
            this.collect_wait2see_btn_text = str;
        }

        public final void LJL(String str) {
            this.comment_common_data = str;
        }

        public final void LJLI(CommentPermissionInfo commentPermissionInfo) {
            this.comment_permission_info = commentPermissionInfo;
        }

        public final void LJLIIIL(Integer num) {
            this.comment_protection_mode = num;
        }

        public final void LJLIIL(ReadingBarStruct readingBarStruct) {
            this.comment_toutiao_reading_bar = readingBarStruct;
        }

        public final void LJLIL(CommentWordsRecommendStruct commentWordsRecommendStruct) {
            this.comment_words_recommend = commentWordsRecommendStruct;
        }

        public final void LJLILLLLZI(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            this.comment_xigua_related_bar = xiguaRelatedBarStruct;
        }

        public final void LJLJI(CommerceLabelStruct commerceLabelStruct) {
            this.commerce_below_label = commerceLabelStruct;
        }

        public final void LJLJJI(AwemeCommerceStruct awemeCommerceStruct) {
            this.commerce_info = awemeCommerceStruct;
        }

        public final void LJLJJL(CommerceStickerInfo commerceStickerInfo) {
            this.commerce_sticker_info = commerceStickerInfo;
        }

        public final void LJLJJLL(CommonAnchorStruct commonAnchorStruct) {
            this.common_anchor = commonAnchorStruct;
        }

        public final void LJLJL(String str) {
            this.common_bar_info = str;
        }

        public final void LJLJLJ(CommonBtnStruct commonBtnStruct) {
            this.common_button = commonBtnStruct;
        }

        public final void LJLJLLL(ComponentControlInfo componentControlInfo) {
            this.component_control = componentControlInfo;
        }

        public final void LJLL(String str) {
            this.component_info = str;
        }

        public final void LJLLI(String str) {
            this.component_info_v2 = str;
        }

        public final void LJLLILLLL(Aweme aweme) {
            this.convert_aweme = aweme;
        }

        public final void LJLLJ(CooperationInfoStruct cooperationInfoStruct) {
            this.cooperation_info = cooperationInfoStruct;
        }

        public final void LJLLL(CoverImprData coverImprData) {
            this.cover_impr_data = coverImprData;
        }

        public final void LJLLLL(Long l) {
            this.create_time = l;
        }

        public final void LJLLLLLL(CrowdPayControllerInfo crowdPayControllerInfo) {
            this.crowd_pay_controller_info = crowdPayControllerInfo;
        }

        public final void LJLZ(DanmakuControlStruct danmakuControlStruct) {
            this.danmaku_control = danmakuControlStruct;
        }

        public final void LJZ(Boolean bool) {
            this.dark_watermark_effect = bool;
        }

        public final void LJZI(DebugLabel debugLabel) {
            this.debug_label = debugLabel;
        }

        public final void LJZL(String str) {
            this.desc = str;
        }

        public final void LL(String str) {
            this.desc_language = str;
        }

        public final void LLD(DescendantsModel descendantsModel) {
            this.descendants = descendantsModel;
        }

        public final void LLF(String str) {
            this.digg_btn_type = str;
        }

        public final void LLFF(DiggLottie diggLottie) {
            this.digg_lottie = diggLottie;
        }

        public final void LLFFF(Integer num) {
            this.disable_comment_chunk = num;
        }

        public final void LLFII(DislikeDynamicReasonList dislikeDynamicReasonList) {
            this.dislike_reason_list = dislikeDynamicReasonList;
        }

        public final void LLFZ(String str) {
            this.distance = str;
        }

        public final void LLI(DistributeCircleStruct distributeCircleStruct) {
            this.distribute_circle = distributeCircleStruct;
        }

        public final void LLIFFJFJJ(Integer num) {
            this.distribute_type = num;
        }

        public final void LLII(HotSearchInfo hotSearchInfo) {
            this.dou_discount_mix_info = hotSearchInfo;
        }

        public final void LLIIII(Integer num) {
            this.douplus_user_type = num;
        }

        public final void LLIIIILZ(DouyinPCHighlight douyinPCHighlight) {
            this.douyin_p_c_highlight = douyinPCHighlight;
        }

        public final void LLIIIJ(DouyinSelectRelatedStruct douyinSelectRelatedStruct) {
            this.douyin_select_related_struct = douyinSelectRelatedStruct;
        }

        public final void LLIIIL(Boolean bool) {
            this.duet_aggregate_in_music_tab = bool;
        }

        public final void LLIIIZ(Aweme aweme) {
            this.duet_origin_item = aweme;
        }

        public final void LLIIJI(String str) {
            this.duet_origin_item_id = str;
        }

        public final void LLIIJLIL(Integer num) {
            this.duration = num;
        }

        public final void LLIIL(String str) {
            this.dynamic_template_transition_path = str;
        }

        public final void LLIILII(String str) {
            this.eco_system_question = str;
        }

        public final void LLIILZL(EcoSystemSurveyInfo ecoSystemSurveyInfo) {
            this.eco_system_survey_info = ecoSystemSurveyInfo;
        }

        public final void LLIIZ(EcomNonCartComponentStruct ecomNonCartComponentStruct) {
            this.ecom_non_cart_component_struct = ecomNonCartComponentStruct;
        }

        public final void LLIL(String str) {
            this.ecom_video_business_params = str;
        }

        public final void LLILII(EcomVideoBizInfo ecomVideoBizInfo) {
            this.ecom_video_info = ecomVideoBizInfo;
        }

        public final void LLILIL(String str) {
            this.ecom_video_sample_info = str;
        }

        public final void LLILL(EffectGuideStruct effectGuideStruct) {
            this.effect_guide = effectGuideStruct;
        }

        public final void LLILLIZIL(EffectGuideStruct effectGuideStruct) {
            this.effect_guide_v2 = effectGuideStruct;
        }

        public final void LLILLJJLI(String str) {
            this.effect_social_data = str;
        }

        public final void LLILLL(Boolean bool) {
            this.enable_affinity_fast_comment = bool;
        }

        public final void LLILZ(Boolean bool) {
            this.enable_comment_sticker_rec = bool;
        }

        public final void LLILZIL(Boolean bool) {
            this.enable_top_view = bool;
        }

        public final void LLILZLL(EntertainmentLogExtraStruct entertainmentLogExtraStruct) {
            this.ent_log_extra = entertainmentLogExtraStruct;
        }

        public final void LLIZ(EntPaidTouchPointInfo entPaidTouchPointInfo) {
            this.ent_paid_touch_point_info = entPaidTouchPointInfo;
        }

        public final void LLIZLLLIL(ItemEntRightInfo itemEntRightInfo) {
            this.ent_right_info = itemEntRightInfo;
        }

        public final void LLJ(EntVideoDetailStruct entVideoDetailStruct) {
            this.ent_video_detail = entVideoDetailStruct;
        }

        public final void LLJI(ItemEntVIPChargeInfo itemEntVIPChargeInfo) {
            this.ent_vip_charge_info = itemEntVIPChargeInfo;
        }

        public final void LLJIJIL(EnterpriseImStruct enterpriseImStruct) {
            this.enterprise_im_info = enterpriseImStruct;
        }

        public final void LLJILJIL(PreviewConfig previewConfig) {
            this.entertainment_preview_config = previewConfig;
        }

        public final void LLJILJILJ(EntertainmentProductStruct entertainmentProductStruct) {
            this.entertainment_product_info = entertainmentProductStruct;
        }

        public final void LLJILLL(String str) {
            this.entertainment_recommend_info = str;
        }

        public final void LLJJ(EntertainmentUIConfig entertainmentUIConfig) {
            this.entertainment_ui_config = entertainmentUIConfig;
        }

        public final void LLJJI(EntertainmentVideoPaidWay entertainmentVideoPaidWay) {
            this.entertainment_video_paid_way = entertainmentVideoPaidWay;
        }

        public final void LLJJIII(Integer num) {
            this.entertainment_video_type = num;
        }

        public final void LLJJIJI(Integer num) {
            this.external_video_type = num;
        }

        public final void LLJJIJIIJIL(String str) {
            this.extra = str;
        }

        public final void LLJJIJIL(String str) {
            this.extra_info = str;
        }

        public final void LLJJJ(FakeHorizontalStruct fakeHorizontalStruct) {
            this.fake_horizontal_info = fakeHorizontalStruct;
        }

        public final void LLJJJIL(FallCardStruct fallCardStruct) {
            this.fall_card_struct = fallCardStruct;
        }

        public final void LLJJJJ(FamiliarActivityStruct familiarActivityStruct) {
            this.familiar_activity = familiarActivityStruct;
        }

        public final void LLJJJJJIL(Boolean bool) {
            this.fast_comment = bool;
        }

        public final void LLJJJJLIIL(FastReplyData fastReplyData) {
            this.fast_reply_data = fastReplyData;
        }

        public final void LLJJL(String str) {
            this.favour_rp_no = str;
        }

        public final void LLJJLIIIJLLLLLLLZ(Integer num) {
            this.feed_button_show = num;
        }

        public final void LLJL(FeedCommentConfigStruct feedCommentConfigStruct) {
            this.feed_comment_config = feedCommentConfigStruct;
        }

        public final void LLJLIL(FeedComponentCtrl feedComponentCtrl) {
            this.feed_component_crtl = feedComponentCtrl;
        }

        public final void LLJLILLLLZIIL(FeedComponentHideCtrl feedComponentHideCtrl) {
            this.feed_component_hide_ctrl = feedComponentHideCtrl;
        }

        public final void LLJLL(FeedDiversitySurvey feedDiversitySurvey) {
            this.feed_diversity_survey = feedDiversitySurvey;
        }

        public final void LLJLLIL(FeedEventCardInfo feedEventCardInfo) {
            this.feed_event_card_info = feedEventCardInfo;
        }

        public final void LLJLLL(FeedFlowControllerInfo feedFlowControllerInfo) {
            this.feed_flow_controller_info = feedFlowControllerInfo;
        }

        public final void LLJZ(Integer num) {
            this.feed_label_show = num;
        }

        public final void LLJZIJLIL(RelationLabelNew relationLabelNew) {
            this.feed_relation_label = relationLabelNew;
        }

        public final void LLL(String str) {
            this.fingerprint = str;
        }

        public final void LLLF(String str) {
            this.flash_mob_speak_id = str;
        }

        public final void LLLFF(Integer num) {
            this.flash_mob_trends = num;
        }

        public final void LLLFFI(FloatingCardInfo floatingCardInfo) {
            this.floating_card_content = floatingCardInfo;
        }

        public final void LLLFZ(String str) {
            this.follow_material_info = str;
        }

        public final void LLLI(FollowShootClipInfo followShootClipInfo) {
            this.follow_shoot_clip_info = followShootClipInfo;
        }

        public final void LLLII(FollowUnreadStuct followUnreadStuct) {
            this.follow_unread_entrance = followUnreadStuct;
        }

        public final void LLLIIII(Integer num) {
            this.follow_up_type = num;
        }

        public final void LLLIIIIL(String str) {
            this.forward_comment_id = str;
        }

        public final void LLLIIIL(Aweme aweme) {
            this.forward_item = aweme;
        }

        public final void LLLIIL(String str) {
            this.forward_item_id = str;
        }

        public final void LLLIILIL(Integer num) {
            this.friend_interaction = num;
        }

        public final void LLLIL(FriendRecommendInfoStruct friendRecommendInfoStruct) {
            this.friend_recommend_info = friendRecommendInfoStruct;
        }

        public final void LLLILZ(FromNearbyBarStruct fromNearbyBarStruct) {
            this.from_nearby_bar = fromNearbyBarStruct;
        }

        public final void LLLILZJ(Boolean bool) {
            this.from_placer_insert = bool;
        }

        public final void LLLILZLLLI(String str) {
            this.fullscreen_strategy = str;
        }

        public final void LLLIZZ(GalileoPadTextcropStruct galileoPadTextcropStruct) {
            this.galileo_pad_textcrop = galileoPadTextcropStruct;
        }

        public final void LLLJ(GameInfo gameInfo) {
            this.game_info = gameInfo;
        }

        public final void LLLJIL(GameTagSetStruct gameTagSetStruct) {
            this.game_tag_info = gameTagSetStruct;
        }

        public final void LLLJL(AwemeGDAdStruct awemeGDAdStruct) {
            this.gd_ad = awemeGDAdStruct;
        }

        public final void LLLL(GeneralLabelStruct generalLabelStruct) {
            this.general_label = generalLabelStruct;
        }

        public final void LLLLII(String str) {
            this.geohash = str;
        }

        public final void LLLLIIIILLL(CommerceActivityStruct commerceActivityStruct) {
            this.gesture_red_packet = commerceActivityStruct;
        }

        public final void LLLLIIL(GofeedBizStruct gofeedBizStruct) {
            this.gofeed_biz_fields = gofeedBizStruct;
        }

        public final void LLLLIILL(GrantByStrategyConfig grantByStrategyConfig) {
            this.grant_by_strategy_config = grantByStrategyConfig;
        }

        public final void LLLLIILLL(GrootBottomBarInfo grootBottomBarInfo) {
            this.groot_bottom_bar_info = grootBottomBarInfo;
        }

        public final void LLLLIL(String str) {
            this.group_id = str;
        }

        public final void LLLLILI(GuideBtnStruct guideBtnStruct) {
            this.guide_btn = guideBtnStruct;
        }

        public final void LLLLJ(Boolean bool) {
            this.guide_btn_can_share_to_group = bool;
        }

        public final void LLLLJI(String str) {
            this.guide_btn_config = str;
        }

        public final void LLLLL(GuideBtnStruct guideBtnStruct) {
            this.guide_btn_dump = guideBtnStruct;
        }

        public final void LLLLLIL(String str) {
            this.guide_btn_schema = str;
        }

        public final void LLLLLILLIL(String str) {
            this.guide_btn_text = str;
        }

        public final void LLLLLJIL(Integer num) {
            this.guide_btn_type = num;
        }

        public final void LLLLLJLJLL(GuideSceneInfo guideSceneInfo) {
            this.guide_scene_info = guideSceneInfo;
        }

        public final void LLLLLL(Integer num) {
            this.has_business_prop = num;
        }

        public final void LLLLLLIL(Integer num) {
            this.has_ecom_goods_card = num;
        }

        public final void LLLLLLJ(Integer num) {
            this.has_image_sticker = num;
        }

        public final void LLLLLLL(Integer num) {
            this.has_image_template = num;
        }

        public final void LLLLLLLLL(Integer num) {
            this.has_related_rec = num;
        }

        public final void LLLLLLLLLL(Integer num) {
            this.has_trends = num;
        }

        public final void LLLLLLLZIL(Integer num) {
            this.has_viewed = num;
        }

        public final void LLLLLLZ(Boolean bool) {
            this.has_vs_entry = bool;
        }

        public final void LLLLLLZZ(Boolean bool) {
            this.hide_mix_entry = bool;
        }

        public final void LLLLLZ(Boolean bool) {
            this.hide_recommend_reason = bool;
        }

        public final void LLLLLZIL(String str) {
            this.highlights_content_id = str;
        }

        public final void LLLLLZL(Boolean bool) {
            this.hit_n1_strategy = bool;
        }

        public final void LLLLZ(Integer num) {
            this.horizontal_type = num;
        }

        public final void LLLLZI(String str) {
            this.host_raw_data = str;
        }

        public final void LLLLZIL(HotCommentStruct hotCommentStruct) {
            this.hot_comment = hotCommentStruct;
        }

        public final void LLLLZLL(HotSearchInfo hotSearchInfo) {
            this.hot_info = hotSearchInfo;
        }

        public final void LLLLZLLIL(HotListStruct hotListStruct) {
            this.hot_list = hotListStruct;
        }

        public final void LLLLZLLLI(HotsoonInfoAweme hotsoonInfoAweme) {
            this.hotsoon_info_aweme = hotsoonInfoAweme;
        }

        public final void LLLZ(HotspotAnchorStruct hotspotAnchorStruct) {
            this.hotspot_comment_entrance = hotspotAnchorStruct;
        }

        public final void LLLZI(HotspotAnchorStruct hotspotAnchorStruct) {
            this.hotspot_latest_progress_entrance = hotspotAnchorStruct;
        }

        public final void LLLZIIL(ImMsgPost imMsgPost) {
            this.im_msg_post = imMsgPost;
        }

        public final void LLLZIL(IMShareStruct iMShareStruct) {
            this.im_share = iMShareStruct;
        }

        public final void LLLZL(IMShortcutShareInfo iMShortcutShareInfo) {
            this.im_shortcut_share_info = iMShortcutShareInfo;
        }

        public final void LLLZLL(ImageAlbumMusicInfo imageAlbumMusicInfo) {
            this.image_album_music_info = imageAlbumMusicInfo;
        }

        public final void LLLZLZ(ImageCommentStruct imageCommentStruct) {
            this.image_comment = imageCommentStruct;
        }

        public final void LLLZZ(Integer num) {
            this.image_crop_ctrl = num;
        }

        public final void LLLZZIL(ImageInsCreationInfo imageInsCreationInfo) {
            this.image_ins_creation_info = imageInsCreationInfo;
        }

        public final void LLZ(Integer num) {
            this.image_item_quality_level = num;
        }

        public final void LLZIL(ImageRelatedCardStruct imageRelatedCardStruct) {
            this.image_related_card = imageRelatedCardStruct;
        }

        public final void LLZILL(ImpressionStruct impressionStruct) {
            this.impression_data = impressionStruct;
        }

        public final void LLZL(Integer num) {
            this.incentive_item_type = num;
        }

        public final void LLZLI(VideoInsertionAdConfig videoInsertionAdConfig) {
            this.insertion_ad_config = videoInsertionAdConfig;
        }

        public final void LLZLL(InteractBarStruct interactBarStruct) {
            this.interact_bar = interactBarStruct;
        }

        public final void LLZLLIL(InteractCardStruct interactCardStruct) {
            this.interact_card = interactCardStruct;
        }

        public final void LLZLLLL(FriendInteractionInfoStruct friendInteractionInfoStruct) {
            this.interactive_info = friendInteractionInfoStruct;
        }

        public final void LLZZ(String str) {
            this.ip_attribution = str;
        }

        public final void LLZZJLIL(Integer num) {
            this.is_24_story = num;
        }

        public final void LLZZLLIL(Boolean bool) {
            this.is_ads = bool;
        }

        public final void LLZZZIL(Boolean bool) {
            this.is_auto_play = bool;
        }

        public final void LLZZZZ(Integer num) {
            this.is_avatar_live = num;
        }

        public final void M(Boolean bool) {
            this.is_share_post = bool;
        }

        public final void M0(Boolean bool) {
            this.mark_largely_following = bool;
        }

        public final void M1(PushPermissionButtonStruct pushPermissionButtonStruct) {
            this.push_permission_button = pushPermissionButtonStruct;
        }

        public final void M2(ShareTask shareTask) {
            this.share_task = shareTask;
        }

        public final void M3(Integer num) {
            this.user_recommend_status = num;
        }

        public final void N(Boolean bool) {
            this.is_slides = bool;
        }

        public final void N0(VideoMaskInfo videoMaskInfo) {
            this.mask_info = videoMaskInfo;
        }

        public final void N1(QuestionnaireStruct questionnaireStruct) {
            this.questionnaire = questionnaireStruct;
        }

        public final void N2(String str) {
            this.share_url = str;
        }

        public final void N3(VSEpisodeStruct vSEpisodeStruct) {
            this.variety_video = vSEpisodeStruct;
        }

        public final void O(Integer num) {
            this.is_slides_beat = num;
        }

        public final void O0(Integer num) {
            this.media_simid = num;
        }

        public final void O1(String str) {
            this.quick_comment_type = str;
        }

        public final void O2(Aweme aweme) {
            this.shared_item = aweme;
        }

        public final void O3(Video video) {
            this.video = video;
        }

        public final void P(Integer num) {
            this.is_story = num;
        }

        public final void P0(Long l) {
            this.media_similar_id = l;
        }

        public final void P1(RapidRedPacketStruct rapidRedPacketStruct) {
            this.rapid_red_packet = rapidRedPacketStruct;
        }

        public final void P2(Integer num) {
            this.shoot_camera_source = num;
        }

        public final void P3(VideoControl videoControl) {
            this.video_control = videoControl;
        }

        public final void Q(Integer num) {
            this.is_stranger_story = num;
        }

        public final void Q0(Integer num) {
            this.media_type = num;
        }

        public final void Q1(Integer num) {
            this.rate = num;
        }

        public final void Q2(String str) {
            this.shoot_way = str;
        }

        public final void Q3(DiaryStruct diaryStruct) {
            this.video_diary_info = diaryStruct;
        }

        public final void R(Boolean bool) {
            this.is_study_content = bool;
        }

        public final void R0(UrlModel urlModel) {
            this.medium_ai_cover_small = urlModel;
        }

        public final void R1(String str) {
            this.raw_ad_data = str;
        }

        public final void R2(Boolean bool) {
            this.show_add_mate_btn = bool;
        }

        public final void R3(String str) {
            this.video_ecom_product_info = str;
        }

        public final void S(Integer num) {
            this.is_text_mode = num;
        }

        public final void S0(MetaInfoStruct metaInfoStruct) {
            this.meta_info = metaInfoStruct;
        }

        public final void S1(String str) {
            this.raw_comment_data = str;
        }

        public final void S2(Integer num) {
            this.show_collect_hint = num;
        }

        public final void S3(String str) {
            this.video_ecom_search_card_info = str;
        }

        public final void T(Integer num) {
            this.is_top = num;
        }

        public final void T0(MicroAppInfo microAppInfo) {
            this.micro_app_info = microAppInfo;
        }

        public final void T1(RecWordStruct recWordStruct) {
            this.rec_word_struct = recWordStruct;
        }

        public final void T2(ShowFollowButton showFollowButton) {
            this.show_follow_button = showFollowButton;
        }

        public final void T3(String str) {
            this.video_feed_tag = str;
        }

        public final void U(Boolean bool) {
            this.is_use_music = bool;
        }

        public final void U0(String str) {
            this.misc_info = str;
        }

        public final void U1(Integer num) {
            this.recall_type = num;
        }

        public final void U2(Boolean bool) {
            this.show_mix_collect_hint = bool;
        }

        public final void U3(VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct) {
            this.video_game_data_channel_config = videoGameDataChannelConfigStruct;
        }

        public final void V(Boolean bool) {
            this.is_vr = bool;
        }

        public final void V0(MixStruct mixStruct) {
            this.mix_info = mixStruct;
        }

        public final void V1(RecommendChapterInfo recommendChapterInfo) {
            this.recommend_chapter_info = recommendChapterInfo;
        }

        public final void V2(Boolean bool) {
            this.show_music_collect_button = bool;
        }

        public final void V3(VideoInteractInfo videoInteractInfo) {
            this.video_interact_info = videoInteractInfo;
        }

        public final void W(Integer num) {
            this.item_comment_settings = num;
        }

        public final void W0(Long l) {
            this.multi_images_auto_play_state = l;
        }

        public final void W1(Boolean bool) {
            this.recommend_mate = bool;
        }

        public final void W2(Boolean bool) {
            this.show_social_tag_arraw = bool;
        }

        public final void W3(VideoNodeInfoStruct videoNodeInfoStruct) {
            this.video_node_info = videoNodeInfoStruct;
        }

        public final void X(Integer num) {
            this.item_duet = num;
        }

        public final void X0(Music music) {
            this.music = music;
        }

        public final void X1(RecommendReasonData recommendReasonData) {
            this.recommend_reason_data = recommendReasonData;
        }

        public final void X2(Boolean bool) {
            this.show_sticker_guide = bool;
        }

        public final void X3(TCVideoRedPacketStruct tCVideoRedPacketStruct) {
            this.video_red_packet_info = tCVideoRedPacketStruct;
        }

        public final void Y(ItemEpisodeInfo itemEpisodeInfo) {
            this.item_episode_info = itemEpisodeInfo;
        }

        public final void Y0(MusicCardInfo musicCardInfo) {
            this.music_card_info = musicCardInfo;
        }

        public final void Y1(RecommendTemplateStruct recommendTemplateStruct) {
            this.recommend_template = recommendTemplateStruct;
        }

        public final void Y2(SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct) {
            this.sicily_carousel_bar_info = sicilyCarouselBarInfoStruct;
        }

        public final void Y3(VideoReplyStruct videoReplyStruct) {
            this.video_reply_info = videoReplyStruct;
        }

        public final void Z(String str) {
            this.item_expand_data = str;
        }

        public final void Z0(String str) {
            this.music_display_mapping_title = str;
        }

        public final void Z1(RedPacketStruct redPacketStruct) {
            this.red_packet = redPacketStruct;
        }

        public final void Z2(SicilyCommentBar sicilyCommentBar) {
            this.sicily_comment_bar = sicilyCommentBar;
        }

        public final void Z3(VideoSafetyControl videoSafetyControl) {
            this.video_safety_check_control = videoSafetyControl;
        }

        public final void a(Boolean bool) {
            this.is_avoid_gold_pendant = bool;
        }

        public final void a0(Integer num) {
            this.item_mask_status = num;
        }

        public final void a1(MusicEditButton musicEditButton) {
            this.music_edit_button = musicEditButton;
        }

        public final void a2(String str) {
            this.region = str;
        }

        public final void a3(String str) {
            this.simple_promotions = str;
        }

        public final void a4(Integer num) {
            this.video_share_edit_status = num;
        }

        public final void b(Boolean bool) {
            this.is_brief = bool;
        }

        public final void b0(String str) {
            this.item_pitaya_param = str;
        }

        public final void b1(MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct) {
            this.music_promote_comment_anchor = musicPromoteCommentAnchorStruct;
        }

        public final void b2(RelatedCollectsInfoStruct relatedCollectsInfoStruct) {
            this.related_collects_info = relatedCollectsInfoStruct;
        }

        public final void b3(String str) {
            this.simple_shop_seeding = str;
        }

        public final void b4(VisualSearch visualSearch) {
            this.visual_search = visualSearch;
        }

        public final void c(Boolean bool) {
            this.is_chime_video = bool;
        }

        public final void c0(ItemProductRelatedInfoStruct itemProductRelatedInfoStruct) {
            this.item_product_related_info = itemProductRelatedInfoStruct;
        }

        public final void c1(AwemeNationalTask awemeNationalTask) {
            this.national_task_info = awemeNationalTask;
        }

        public final void c2(RelatedMusicAnchorStruct relatedMusicAnchorStruct) {
            this.related_music_anchor = relatedMusicAnchorStruct;
        }

        public final void c3(String str) {
            this.smart_emoji_extra = str;
        }

        public final void c4(VisualSearchStructV3 visualSearchStructV3) {
            this.visual_search_info = visualSearchStructV3;
        }

        public final void d(Boolean bool) {
            this.is_creator = bool;
        }

        public final void d0(Integer num) {
            this.item_react = num;
        }

        public final void d1(NearbyCircleTipStruct nearbyCircleTipStruct) {
            this.nearby_circle_tip_info = nearbyCircleTipStruct;
        }

        public final void d2(RelatedRecom relatedRecom) {
            this.related_recom = relatedRecom;
        }

        public final void d3(String str) {
            this.sort_label = str;
        }

        public final void d4(VPAInfoStruct vPAInfoStruct) {
            this.vpa_info = vPAInfoStruct;
        }

        public final void e(Boolean bool) {
            this.is_duet_sing = bool;
        }

        public final void e0(Integer num) {
            this.item_share = num;
        }

        public final void e1(Integer num) {
            this.nearby_level = num;
        }

        public final void e2(RelatedSearchBarStruct relatedSearchBarStruct) {
            this.related_search_bar = relatedSearchBarStruct;
        }

        public final void e3(SpecialSticker specialSticker) {
            this.sp_sticker = specialSticker;
        }

        public final void e4(Integer num) {
            this.vr_type = num;
        }

        public final void f(Integer num) {
            this.is_dynamic_template = num;
        }

        public final void f0(Integer num) {
            this.item_stitch = num;
        }

        public final void f1(NearbyBubbleStruct nearbyBubbleStruct) {
            this.nearby_tab_bubble = nearbyBubbleStruct;
        }

        public final void f2(RelatedVideoStruct relatedVideoStruct) {
            this.related_video = relatedVideoStruct;
        }

        public final void f3(SpecialImageStruct specialImageStruct) {
            this.special_image_info = specialImageStruct;
        }

        public final void f4(VSBarStruct vSBarStruct) {
            this.vs_bar = vSBarStruct;
        }

        public final void g(Integer num) {
            this.is_effect_designer = num;
        }

        public final void g0(String str) {
            this.item_title = str;
        }

        public final void g1(NearbyVideoAttribute nearbyVideoAttribute) {
            this.nearby_video_attribute = nearbyVideoAttribute;
        }

        public final void g2(RelatedVideoExtraStruct relatedVideoExtraStruct) {
            this.related_video_extra = relatedVideoExtraStruct;
        }

        public final void g3(AwemeStarAtlas awemeStarAtlas) {
            this.star_atlas_info = awemeStarAtlas;
        }

        public final void g4(Integer num) {
            this.vs_distribute_type = num;
        }

        public final void h(Boolean bool) {
            this.is_familiar = bool;
        }

        public final void h0(ItemWarnNotificationStruct itemWarnNotificationStruct) {
            this.item_warn_notification = itemWarnNotificationStruct;
        }

        public final void h1(Boolean bool) {
            this.need_mark_friend = bool;
        }

        public final void h2(RelatedVideoInfo relatedVideoInfo) {
            this.related_video_info = relatedVideoInfo;
        }

        public final void h3(Long l) {
            this.star_atlas_order_id = l;
        }

        public final void h4(VisionSearch visionSearch) {
            this.vs_entry = visionSearch;
        }

        public final void i(Boolean bool) {
            this.is_fantasy = bool;
        }

        public final void i0(Music music) {
            this.key_clip = music;
        }

        public final void i1(Boolean bool) {
            this.need_vs_entry = bool;
        }

        public final void i2(RelatedXiguaGuideStruct relatedXiguaGuideStruct) {
            this.related_xigua_guide = relatedXiguaGuideStruct;
        }

        public final void i3(String str) {
            this.star_recommend_tag = str;
        }

        public final void i4(VSearchTagStruct vSearchTagStruct) {
            this.vtag_search = vSearchTagStruct;
        }

        public final void j(Boolean bool) {
            this.is_first_video = bool;
        }

        public final void j0(KnowledgeBar knowledgeBar) {
            this.knowledge_bar = knowledgeBar;
        }

        public final void j1(Integer num) {
            this.no_selected_music = num;
        }

        public final void j2(RelationDynamicLabel relationDynamicLabel) {
            this.relation_label = relationDynamicLabel;
        }

        public final void j3(AwemeStatistics awemeStatistics) {
            this.statistics = awemeStatistics;
        }

        public final void j4(WannaInterButtonStruct wannaInterButtonStruct) {
            this.wanna_inter_button = wannaInterButtonStruct;
        }

        public final void k(Boolean bool) {
            this.is_force_placed = bool;
        }

        public final void k0(UrlModel urlModel) {
            this.label_friend = urlModel;
        }

        public final void k1(NovelCommentBarInfo novelCommentBarInfo) {
            this.novel_comment_bar_info = novelCommentBarInfo;
        }

        public final void k2(AwemeRelationRecommendModel awemeRelationRecommendModel) {
            this.relation_recommend_info = awemeRelationRecommendModel;
        }

        public final void k3(AwemeStatus awemeStatus) {
            this.status = awemeStatus;
        }

        public final void k4(HangoutTagInfo hangoutTagInfo) {
            this.wanna_tag = hangoutTagInfo;
        }

        public final void l(Integer num) {
            this.is_friend_panel = num;
        }

        public final void l0(UrlModel urlModel) {
            this.label_large = urlModel;
        }

        public final void l1(NowPostInfo nowPostInfo) {
            this.now_post_info = nowPostInfo;
        }

        public final void l2(RelevantLive relevantLive) {
            this.relevant_live = relevantLive;
        }

        public final void l3(NewFaceStickerStruct newFaceStickerStruct) {
            this.sticker_detail = newFaceStickerStruct;
        }

        public final void l4(WatchLaterInfoStruct watchLaterInfoStruct) {
            this.watch_later_info = watchLaterInfoStruct;
        }

        public final void m(Integer num) {
            this.is_gov_media_feed_component_ctrl = num;
        }

        public final void m0(UrlModel urlModel) {
            this.label_music_starter = urlModel;
        }

        public final void m1(Integer num) {
            this.now_post_type = num;
        }

        public final void m2(RemindIconStruct remindIconStruct) {
            this.remind_icon = remindIconStruct;
        }

        public final void m3(String str) {
            this.stickers = str;
        }

        public final void m4(WatchLaterRecommendTipsStruct watchLaterRecommendTipsStruct) {
            this.watch_later_recommend_tips = watchLaterRecommendTipsStruct;
        }

        public final void n(Integer num) {
            this.is_hash_tag = num;
        }

        public final void n0(String str) {
            this.label_music_starter_text = str;
        }

        public final void n1(OpenPlatformStruct openPlatformStruct) {
            this.open_platform_info = openPlatformStruct;
        }

        public final void n2(String str) {
            this.resp_from = str;
        }

        public final void n3(Integer num) {
            this.story_disable_comment = num;
        }

        public final void n4(String str) {
            this.web_operation_info = str;
        }

        public final void o(Integer num) {
            this.is_high_share_rate_feed = num;
        }

        public final void o0(UrlModel urlModel) {
            this.label_origin_author = urlModel;
        }

        public final void o1(String str) {
            this.open_platform_name = str;
        }

        public final void o2(AwemeRiskModel awemeRiskModel) {
            this.risk_infos = awemeRiskModel;
        }

        public final void o3(StoryGroupStruct storyGroupStruct) {
            this.story_group = storyGroupStruct;
        }

        public final void o4(String str) {
            this.web_raw_data = str;
        }

        public final void p(Boolean bool) {
            this.is_horizontal = bool;
        }

        public final void p0(UrlModel urlModel) {
            this.label_private = urlModel;
        }

        public final void p1(String str) {
            this.origin_duet_resource_uri = str;
        }

        public final void p2(Integer num) {
            this.search_hashtag_line_breaking = num;
        }

        public final void p3(String str) {
            this.story_section_id = str;
        }

        public final void p4(WebSelectInfoStruct webSelectInfoStruct) {
            this.web_select_info = webSelectInfoStruct;
        }

        public final void q(Boolean bool) {
            this.is_host = bool;
        }

        public final void q0(UrlModel urlModel) {
            this.label_thumb = urlModel;
        }

        public final void q1(Long l) {
            this.original = l;
        }

        public final void q2(String str) {
            this.segment_latitudes = str;
        }

        public final void q3(Integer num) {
            this.story_source_type = num;
        }

        public final void q4(Boolean bool) {
            this.with_promotional_music = bool;
        }

        public final void r(Integer num) {
            this.is_im_shared_uid_rec = num;
        }

        public final void r0(UrlModel urlModel) {
            this.label_top = urlModel;
        }

        public final void r1(Integer num) {
            this.original_anchor_type = num;
        }

        public final void r2(String str) {
            this.segment_longitudes = str;
        }

        public final void r3(Integer num) {
            this.story_ttl = num;
        }

        public final void r4(Boolean bool) {
            this.with_survey = bool;
        }

        public final void s(Boolean bool) {
            this.is_image_beat = bool;
        }

        public final void s0(String str) {
            this.landing_page = str;
        }

        public final void s1(OriginalAudioStruct originalAudioStruct) {
            this.original_audio = originalAudioStruct;
        }

        public final void s2(SelectAiBarInfo selectAiBarInfo) {
            this.select_ai_bar = selectAiBarInfo;
        }

        public final void s3(String str) {
            this.story_ttl_label = str;
        }

        public final void s4(Boolean bool) {
            this.without_watermark = bool;
        }

        public final void t(Boolean bool) {
            this.is_image_beat_loop = bool;
        }

        public final void t0(String str) {
            this.libfinsert_task_id = str;
        }

        public final void t1(PauseModalInfo pauseModalInfo) {
            this.pause_modal_info = pauseModalInfo;
        }

        public final void t2(Integer num) {
            this.select_anchor_expanded_content = num;
        }

        public final void t3(Integer num) {
            this.story_ttl_minute = num;
        }

        public final void t4(XiGuaBaseInfo xiGuaBaseInfo) {
            this.xigua_base_info = xiGuaBaseInfo;
        }

        public final void u(Boolean bool) {
            this.is_in_scope = bool;
        }

        public final void u0(LifeAnchorShowExtra lifeAnchorShowExtra) {
            this.life_anchor_show_extra = lifeAnchorShowExtra;
        }

        public final void u1(Integer num) {
            this.pc_guide_channel_id = num;
        }

        public final void u2(SelectEpisodeButtonStruct selectEpisodeButtonStruct) {
            this.select_episode_button = selectEpisodeButtonStruct;
        }

        public final void u3(SuggestWords suggestWords) {
            this.suggest_words = suggestWords;
        }

        public final void u4(String str) {
            this.xigua_extra_info = str;
        }

        public final void v(Boolean bool) {
            this.is_item_rounded_corner = bool;
        }

        public final void v0(LifePoiCommentTopBarStruct lifePoiCommentTopBarStruct) {
            this.life_comment_top_bar_info = lifePoiCommentTopBarStruct;
        }

        public final void v1(PhotoSearchEntrance photoSearchEntrance) {
            this.photo_search_entrance = photoSearchEntrance;
        }

        public final void v2(SelectModelCoverStruct selectModelCoverStruct) {
            this.select_model_cover = selectModelCoverStruct;
        }

        public final void v3(String str) {
            this.take_down_desc = str;
        }

        public final void v4(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            this.xigua_related_bar = xiguaRelatedBarStruct;
        }

        public final void w(Boolean bool) {
            this.is_karaoke = bool;
        }

        public final void w0(LightWeightSurveyInfo lightWeightSurveyInfo) {
            this.light_weight_survey_info = lightWeightSurveyInfo;
        }

        public final void w1(com.ss.ugc.aweme.PlayProgressStruct playProgressStruct) {
            this.play_progress = playProgressStruct;
        }

        public final void w2(SelectUGBarInfo selectUGBarInfo) {
            this.select_ug_bar = selectUGBarInfo;
        }

        public final void w3(Integer num) {
            this.take_down_reason = num;
        }

        public final void w4(XiGuaTaskStruct xiGuaTaskStruct) {
            this.xigua_task = xiGuaTaskStruct;
        }

        public final void x(Boolean bool) {
            this.is_life_item = bool;
        }

        public final void x0(String str) {
            this.link_ad_data = str;
        }

        public final void x1(PoiBizStruct poiBizStruct) {
            this.poi_biz = poiBizStruct;
        }

        public final void x2(SeriesBasicInfo seriesBasicInfo) {
            this.series_basic_info = seriesBasicInfo;
        }

        public final void x3(TC21InteractiveVideoStruct tC21InteractiveVideoStruct) {
            this.tc21_light_up = tC21InteractiveVideoStruct;
        }

        public final void x4(YummeMixInfo yummeMixInfo) {
            this.yumme_mix_info = yummeMixInfo;
        }

        public final void y(Integer num) {
            this.is_live_photo = num;
        }

        public final void y0(String str) {
            this.link_digg_data = str;
        }

        public final void y1(PoiDcardStruct poiDcardStruct) {
            this.poi_dcard_struct = poiDcardStruct;
        }

        public final void y2(SeriesHighlight seriesHighlight) {
            this.series_highlight = seriesHighlight;
        }

        public final void y3(TcrMatchSeriesInfo tcrMatchSeriesInfo) {
            this.tcr_match_series_info = tcrMatchSeriesInfo;
        }

        public final void y4(YummeStatisticsStruct yummeStatisticsStruct) {
            this.yumme_statistics_info = yummeStatisticsStruct;
        }

        public final void z(Integer num) {
            this.is_meteor = num;
        }

        public final void z0(LinkMatch linkMatch) {
            this.link_match = linkMatch;
        }

        public final void z1(PoiFootprintStruct poiFootprintStruct) {
            this.poi_footprint_info = poiFootprintStruct;
        }

        public final void z2(SeriesStructV2 seriesStructV2) {
            this.series_info = seriesStructV2;
        }

        public final void z3(Integer num) {
            this.test_for_breaker = num;
        }
    }

    public ProtobufAwemeStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Aweme.class);
    }

    public AwemeACLShare acl_info(Aweme aweme) {
        return aweme.aclInfo;
    }

    public AwemeActivity activity(Aweme aweme) {
        return aweme.activity;
    }

    public CommerceActivityStruct activity_pendant(Aweme aweme) {
        return aweme.activityPendant;
    }

    public List<Aweme> ad_candidates(Aweme aweme) {
        return aweme.adCandidatesList;
    }

    public AdChargeConfig ad_charge_config(Aweme aweme) {
        return aweme.adChargeConfig;
    }

    public AdChargePassiveUnlockConfig ad_charge_passive_unlock_config(Aweme aweme) {
        return aweme.adChargePassiveUnlockConfig;
    }

    public String ad_order_id(Aweme aweme) {
        return aweme.adOrderId;
    }

    public String ad_schedule(Aweme aweme) {
        return aweme.adSchedule;
    }

    public AddicStruct addic_data(Aweme aweme) {
        return aweme.addicData;
    }

    public String addic_info(Aweme aweme) {
        return aweme.addicInfo;
    }

    public AdmireAuth admire_auth(Aweme aweme) {
        return aweme.admireAuth;
    }

    public String ai_memory_info(Aweme aweme) {
        return aweme.aiMemoryInfo;
    }

    public AiSearchStruct ai_search_struct(Aweme aweme) {
        return aweme.aiSearchStruct;
    }

    public AwemeAigcStruct aigc_info(Aweme aweme) {
        return aweme.aigcInfo;
    }

    public AncestorInfoStruct ancestor_info(Aweme aweme) {
        return aweme.ancestorInfo;
    }

    public Anchor anchor(Aweme aweme) {
        return aweme.anchor;
    }

    public AnchorInfo anchor_info(Aweme aweme) {
        return aweme.anchorInfo;
    }

    public AwemeAnchorListStruct anchor_list(Aweme aweme) {
        return aweme.anchorList;
    }

    public List<AnchorCommonStruct> anchors(Aweme aweme) {
        return aweme.anchors;
    }

    public AnimatedImageStruct animated_image_info(Aweme aweme) {
        return aweme.animatedImageInfo;
    }

    public ArticleInfoStruct article_info(Aweme aweme) {
        return aweme.articleInfo;
    }

    public String authentication_token(Aweme aweme) {
        return aweme.authenticationToken;
    }

    public User author(Aweme aweme) {
        return aweme.author;
    }

    public AuthorAbInfoStruct author_ab_info(Aweme aweme) {
        return aweme.authorAbInfo;
    }

    public Long author_user_id(Aweme aweme) {
        return aweme.authorUserId;
    }

    public String avatar_info(Aweme aweme) {
        return aweme.avatarInfo;
    }

    public AwemeACLShare aweme_acl(Aweme aweme) {
        return aweme.awemeACLShareInfo;
    }

    public AwemeControl aweme_control(Aweme aweme) {
        return aweme.awemeControl;
    }

    public String aweme_id(Aweme aweme) {
        return aweme.aid;
    }

    public AwemeListenStruct aweme_listen_struct(Aweme aweme) {
        return aweme.awemeListenStruct;
    }

    public String aweme_type_tags(Aweme aweme) {
        return aweme.awemeTypeTags;
    }

    public BannerTip banner_tip(Aweme aweme) {
        return aweme.bannerTip;
    }

    public Integer bodydance_score(Aweme aweme) {
        return aweme.bodydanceScore;
    }

    public TcBonus bonus(Aweme aweme) {
        return aweme.bonus;
    }

    public BookBarStruct book_bar(Aweme aweme) {
        return aweme.bookBar;
    }

    public String boost_history_id(Aweme aweme) {
        return aweme.boostHistoryId;
    }

    public String caption(Aweme aweme) {
        return aweme.caption;
    }

    public Integer category_da(Aweme aweme) {
        return aweme.categoryDa;
    }

    public HotSearchEntity cell_hotsearch_data(Aweme aweme) {
        return aweme.cellHotSpotData;
    }

    public RoomFeedCellStruct cell_room(Aweme aweme) {
        return aweme.mRoomFeedCellStruct;
    }

    public CFGroupStruct cf_group(Aweme aweme) {
        return aweme.cfGroup;
    }

    public String cf_text_notes(Aweme aweme) {
        return aweme.cfTextNotes;
    }

    public List<Challenge> cha_list(Aweme aweme) {
        return aweme.challengeList;
    }

    public List<Position> challenge_position(Aweme aweme) {
        return aweme.challengePosition;
    }

    public ChanFeedExtraStruct chan_feed_extra(Aweme aweme) {
        return aweme.chanFeedExtra;
    }

    public ChanFeedLiveStruct chan_feed_live(Aweme aweme) {
        return aweme.chanFeedLive;
    }

    public ChanFeedVideoStruct chan_feed_video(Aweme aweme) {
        return aweme.chanFeedVideo;
    }

    public String channel_track_param(Aweme aweme) {
        return aweme.channelTrackParam;
    }

    public String chapter_abstract(Aweme aweme) {
        return aweme.chapterAbstract;
    }

    public List<ChapterBarColorInfo> chapter_bar_color(Aweme aweme) {
        return aweme.chapterBarColor;
    }

    public ChapterData chapter_data(Aweme aweme) {
        return aweme.chapterData;
    }

    public List<ChapterInfo> chapter_list(Aweme aweme) {
        return aweme.chapterList;
    }

    public ContentChargeStruct charge_info(Aweme aweme) {
        return aweme.chargeInfo;
    }

    public String chime_info(Aweme aweme) {
        return aweme.chimeInfo;
    }

    public CircleTipStruct circle_info(Aweme aweme) {
        return aweme.circleInfo;
    }

    public String city(Aweme aweme) {
        return aweme.city;
    }

    public ClaInfo cla_info(Aweme aweme) {
        return aweme.claInfo;
    }

    public ClipPagingStruct clip_paging(Aweme aweme) {
        return aweme.clipPaging;
    }

    public CloudGameStruct cloud_game(Aweme aweme) {
        return aweme.cloudGame;
    }

    public LiveAwesomeSplashInfo cny_info(Aweme aweme) {
        return aweme.mLiveAwesomeSplashInfo;
    }

    public String collect_wait2see_btn_text(Aweme aweme) {
        return aweme.collectWait2seeBtnText;
    }

    public String comment_common_data(Aweme aweme) {
        return aweme.commentCommonData;
    }

    public List<CommentStruct> comment_list(Aweme aweme) {
        return aweme.commentList;
    }

    public CommentPermissionInfo comment_permission_info(Aweme aweme) {
        return aweme.commentPermissionInfo;
    }

    public ReadingBarStruct comment_toutiao_reading_bar(Aweme aweme) {
        return aweme.commentToutiaoReadingBar;
    }

    public CommentWordsRecommendStruct comment_words_recommend(Aweme aweme) {
        return aweme.commentWordsRecommend;
    }

    public XiguaRelatedBarStruct comment_xigua_related_bar(Aweme aweme) {
        return aweme.commentXiguaRelatedBar;
    }

    public CommerceLabelStruct commerce_below_label(Aweme aweme) {
        return aweme.commerceBelowLabel;
    }

    public List<CommerceConfigData> commerce_config_data(Aweme aweme) {
        return aweme.commerceConfigDataList;
    }

    public AwemeCommerceStruct commerce_info(Aweme aweme) {
        return aweme.mCommerceVideoAuthInfo;
    }

    public CommerceStickerInfo commerce_sticker_info(Aweme aweme) {
        return aweme.commerceStickerInfo;
    }

    public List<CommerceLabelStruct> commerce_top_labels(Aweme aweme) {
        return aweme.commerceTopLabels;
    }

    public CommonAnchorStruct common_anchor(Aweme aweme) {
        return aweme.commonAnchor;
    }

    public CommonBtnStruct common_button(Aweme aweme) {
        return aweme.commonButton;
    }

    public ComponentControlInfo component_control(Aweme aweme) {
        return aweme.componentControl;
    }

    public Aweme convert_aweme(Aweme aweme) {
        return aweme.convertAweme;
    }

    public CooperationInfoStruct cooperation_info(Aweme aweme) {
        return aweme.cooperationInfo;
    }

    public CoverImprData cover_impr_data(Aweme aweme) {
        return aweme.coverImprData;
    }

    public List<String> create_scale_type(Aweme aweme) {
        return aweme.createScaleType;
    }

    public CrowdPayControllerInfo crowd_pay_controller_info(Aweme aweme) {
        return aweme.crowdPayControllerInfo;
    }

    public DanmakuControlStruct danmaku_control(Aweme aweme) {
        return aweme.danmakuControl;
    }

    public DebugLabel debug_label(Aweme aweme) {
        return aweme.debugLabel;
    }

    public String desc(Aweme aweme) {
        return aweme.desc;
    }

    public String desc_language(Aweme aweme) {
        return aweme.descLanguage;
    }

    public DescendantsModel descendants(Aweme aweme) {
        return aweme.descendantsModel;
    }

    public String digg_btn_type(Aweme aweme) {
        return aweme.diggBtnType;
    }

    public DiggLottie digg_lottie(Aweme aweme) {
        return aweme.diggLottie;
    }

    public List<DislikeDimensionStruct> dislike_dimension_list(Aweme aweme) {
        return aweme.dislikeDimensionList;
    }

    public List<DislikeStructOpt> dislike_dimension_list_v2(Aweme aweme) {
        return aweme.dislikeDimensionListV2;
    }

    public DislikeDynamicReasonList dislike_reason_list(Aweme aweme) {
        return aweme.dislikeReasonList;
    }

    public String distance(Aweme aweme) {
        return aweme.distance;
    }

    public DistributeCircleStruct distribute_circle(Aweme aweme) {
        return aweme.distributeCircle;
    }

    public HotSearchInfo dou_discount_mix_info(Aweme aweme) {
        return aweme.douDiscountMixInfo;
    }

    public DouyinPCHighlight douyin_p_c_highlight(Aweme aweme) {
        return aweme.douyinPCHighlight;
    }

    public DouyinSelectRelatedStruct douyin_select_related_struct(Aweme aweme) {
        return aweme.douyinSelectRelatedStruct;
    }

    public Boolean duet_aggregate_in_music_tab(Aweme aweme) {
        return aweme.duetAggregateInMusicTab;
    }

    public Aweme duet_origin_item(Aweme aweme) {
        return aweme.duetOriginItem;
    }

    public String duet_origin_item_id(Aweme aweme) {
        return aweme.duetOriginItemId;
    }

    public Integer duration(Aweme aweme) {
        return aweme.duration;
    }

    public String dynamic_template_transition_path(Aweme aweme) {
        return aweme.dynamicTemplateTransitionPath;
    }

    public String eco_system_question(Aweme aweme) {
        return aweme.ecoSystemQuestion;
    }

    public EcoSystemSurveyInfo eco_system_survey_info(Aweme aweme) {
        return aweme.ecoSystemSurveyInfo;
    }

    public EcomNonCartComponentStruct ecom_non_cart_component_struct(Aweme aweme) {
        return aweme.ecomNonCartComponentStruct;
    }

    public String ecom_video_business_params(Aweme aweme) {
        return aweme.ecomVideoBusinessParams;
    }

    public EcomVideoBizInfo ecom_video_info(Aweme aweme) {
        return aweme.ecomVideoInfo;
    }

    public String ecom_video_sample_info(Aweme aweme) {
        return aweme.ecomVideoSampleInfo;
    }

    public EffectGuideStruct effect_guide(Aweme aweme) {
        return aweme.effectGuide;
    }

    public EffectGuideStruct effect_guide_v2(Aweme aweme) {
        return aweme.effectGuideV2;
    }

    public String effect_social_data(Aweme aweme) {
        return aweme.effectSocialData;
    }

    public EntertainmentLogExtraStruct ent_log_extra(Aweme aweme) {
        return aweme.entLogExtra;
    }

    public EntPaidTouchPointInfo ent_paid_touch_point_info(Aweme aweme) {
        return aweme.entPaidTouchPointInfo;
    }

    public ItemEntRightInfo ent_right_info(Aweme aweme) {
        return aweme.entRightInfo;
    }

    public EntVideoDetailStruct ent_video_detail(Aweme aweme) {
        return aweme.entVideoDetail;
    }

    public ItemEntVIPChargeInfo ent_vip_charge_info(Aweme aweme) {
        return aweme.entVipChargeInfo;
    }

    public EnterpriseImStruct enterprise_im_info(Aweme aweme) {
        return aweme.enterpriseImInfo;
    }

    public PreviewConfig entertainment_preview_config(Aweme aweme) {
        return aweme.entertainmentPreviewConfig;
    }

    public EntertainmentProductStruct entertainment_product_info(Aweme aweme) {
        return aweme.entertainmentProductInfo;
    }

    public String entertainment_recommend_info(Aweme aweme) {
        return aweme.entertainmentRecommendInfo;
    }

    public EntertainmentUIConfig entertainment_ui_config(Aweme aweme) {
        return aweme.entertainmentUiConfig;
    }

    public EntertainmentVideoPaidWay entertainment_video_paid_way(Aweme aweme) {
        return aweme.entertainmentVideoPaidWay;
    }

    public String extra(Aweme aweme) {
        return aweme.extra;
    }

    public String extra_info(Aweme aweme) {
        return aweme.extraInfo;
    }

    public FakeHorizontalStruct fake_horizontal_info(Aweme aweme) {
        return aweme.fakeHorizontalInfo;
    }

    public FallCardStruct fall_card_struct(Aweme aweme) {
        return aweme.fallCardStruct;
    }

    public FamiliarActivityStruct familiar_activity(Aweme aweme) {
        return aweme.familiarActivity;
    }

    public FastReplyData fast_reply_data(Aweme aweme) {
        return aweme.fastReplyData;
    }

    public String favour_rp_no(Aweme aweme) {
        return aweme.favourRpNo;
    }

    public FeedCommentConfigStruct feed_comment_config(Aweme aweme) {
        return aweme.feedCommentConfig;
    }

    public FeedComponentCtrl feed_component_crtl(Aweme aweme) {
        return aweme.feedComponentCrtl;
    }

    public FeedComponentHideCtrl feed_component_hide_ctrl(Aweme aweme) {
        return aweme.feedComponentHideCtrl;
    }

    public FeedDiversitySurvey feed_diversity_survey(Aweme aweme) {
        return aweme.feedDiversitySurvey;
    }

    public FeedEventCardInfo feed_event_card_info(Aweme aweme) {
        return aweme.feedEventCardInfo;
    }

    public FeedFlowControllerInfo feed_flow_controller_info(Aweme aweme) {
        return aweme.feedFlowControllerInfo;
    }

    public RelationLabelNew feed_relation_label(Aweme aweme) {
        return aweme.feedRelationLabel;
    }

    public String fingerprint(Aweme aweme) {
        return aweme.fp;
    }

    public String flash_mob_speak_id(Aweme aweme) {
        return aweme.flashMobSpeakId;
    }

    public FloatingCardInfo floating_card_content(Aweme aweme) {
        return aweme.floatingCardInfo;
    }

    public String follow_material_info(Aweme aweme) {
        return aweme.followMaterialInfo;
    }

    public FollowShootClipInfo follow_shoot_clip_info(Aweme aweme) {
        return aweme.followShootClipInfo;
    }

    public FollowUnreadStuct follow_unread_entrance(Aweme aweme) {
        return aweme.followUnreadEntrance;
    }

    public Integer follow_up_type(Aweme aweme) {
        return aweme.followUpType;
    }

    public String forward_comment_id(Aweme aweme) {
        return aweme.forwardCommentId;
    }

    public Aweme forward_item(Aweme aweme) {
        return aweme.forwardItem;
    }

    public String forward_item_id(Aweme aweme) {
        return aweme.forwardItemId;
    }

    public FriendRecommendInfoStruct friend_recommend_info(Aweme aweme) {
        return aweme.friendRecommendInfo;
    }

    public FromNearbyBarStruct from_nearby_bar(Aweme aweme) {
        return aweme.fromNearbyBar;
    }

    public String fullscreen_strategy(Aweme aweme) {
        return aweme.fullscreenStrategy;
    }

    public GalileoPadTextcropStruct galileo_pad_textcrop(Aweme aweme) {
        return aweme.galileoPadTextcrop;
    }

    public GameInfo game_info(Aweme aweme) {
        return aweme.gameInfo;
    }

    public GameTagSetStruct game_tag_info(Aweme aweme) {
        return aweme.gameTagInfo;
    }

    public AwemeGDAdStruct gd_ad(Aweme aweme) {
        return aweme.gdAd;
    }

    public GeneralLabelStruct general_label(Aweme aweme) {
        return aweme.generalLabel;
    }

    public List<String> geofencing(Aweme aweme) {
        return aweme.geofencing;
    }

    public List<String> geofencing_regions(Aweme aweme) {
        return aweme.geofencingRegions;
    }

    public String geohash(Aweme aweme) {
        return aweme.geohash;
    }

    public CommerceActivityStruct gesture_red_packet(Aweme aweme) {
        return aweme.gestureRedPacket;
    }

    public GofeedBizStruct gofeed_biz_fields(Aweme aweme) {
        return aweme.gofeedBizFields;
    }

    public GrantByStrategyConfig grant_by_strategy_config(Aweme aweme) {
        return aweme.grantByStrategyConfig;
    }

    public GrootBottomBarInfo groot_bottom_bar_info(Aweme aweme) {
        return aweme.grootBottomBarInfo;
    }

    public String group_id(Aweme aweme) {
        return aweme.groupId;
    }

    public GuideBtnStruct guide_btn(Aweme aweme) {
        return aweme.guideBtn;
    }

    public String guide_btn_config(Aweme aweme) {
        return aweme.guideBtnConfig;
    }

    public GuideBtnStruct guide_btn_dump(Aweme aweme) {
        return aweme.guideBtnDump;
    }

    public String guide_btn_schema(Aweme aweme) {
        return aweme.guideBtnSchema;
    }

    public String guide_btn_text(Aweme aweme) {
        return aweme.guideBtnText;
    }

    public GuideSceneInfo guide_scene_info(Aweme aweme) {
        return aweme.guideSceneInfo;
    }

    public String highlights_content_id(Aweme aweme) {
        return aweme.highlightsContentId;
    }

    public Integer horizontal_type(Aweme aweme) {
        return aweme.horizontalType;
    }

    public String host_raw_data(Aweme aweme) {
        return aweme.hostRawData;
    }

    public HotCommentStruct hot_comment(Aweme aweme) {
        return aweme.hotComment;
    }

    public HotSearchInfo hot_info(Aweme aweme) {
        return aweme.hotSearchInfo;
    }

    public HotListStruct hot_list(Aweme aweme) {
        return aweme.hotListStruct;
    }

    public HotsoonInfoAweme hotsoon_info_aweme(Aweme aweme) {
        return aweme.hotsoonInfoAweme;
    }

    public HotspotAnchorStruct hotspot_comment_entrance(Aweme aweme) {
        return aweme.hotspotCommentEntrance;
    }

    public HotspotAnchorStruct hotspot_latest_progress_entrance(Aweme aweme) {
        return aweme.hotspotLatestProgressEntrance;
    }

    public List<AwemeHybridLabelModel> hybrid_label(Aweme aweme) {
        return aweme.hybridLabels;
    }

    public ImMsgPost im_msg_post(Aweme aweme) {
        return aweme.imMsgPost;
    }

    public IMShareStruct im_share(Aweme aweme) {
        return aweme.imShare;
    }

    public List<Long> im_shared_uid_list(Aweme aweme) {
        return aweme.imSharedUidList;
    }

    public IMShortcutShareInfo im_shortcut_share_info(Aweme aweme) {
        return aweme.imShortcutShareInfo;
    }

    public ImageAlbumMusicInfo image_album_music_info(Aweme aweme) {
        return aweme.imageAlbumMusicInfo;
    }

    public ImageCommentStruct image_comment(Aweme aweme) {
        return aweme.imageComment;
    }

    public List<ImageInfo> image_infos(Aweme aweme) {
        return aweme.imageInfos;
    }

    public ImageInsCreationInfo image_ins_creation_info(Aweme aweme) {
        return aweme.imageInsCreationInfo;
    }

    public ImageRelatedCardStruct image_related_card(Aweme aweme) {
        return aweme.imageRelatedCard;
    }

    public List<ImageUrlStruct> images(Aweme aweme) {
        return aweme.images;
    }

    public List<ImageGearedStruct> img_bitrate(Aweme aweme) {
        return aweme.imgBitrate;
    }

    public ImpressionStruct impression_data(Aweme aweme) {
        return aweme.impressionData;
    }

    public VideoInsertionAdConfig insertion_ad_config(Aweme aweme) {
        return aweme.insertionAdConfig;
    }

    public InteractBarStruct interact_bar(Aweme aweme) {
        return aweme.interactBar;
    }

    public InteractCardStruct interact_card(Aweme aweme) {
        return aweme.interactCard;
    }

    public List<InteractStickerStruct> interaction_stickers(Aweme aweme) {
        return aweme.interactStickerStructs;
    }

    public FriendInteractionInfoStruct interactive_info(Aweme aweme) {
        return aweme.interactiveInfo;
    }

    public List<String> interest_points(Aweme aweme) {
        return aweme.interestPoints;
    }

    public String ip_attribution(Aweme aweme) {
        return aweme.ipAttribution;
    }

    public Boolean is_creator(Aweme aweme) {
        return aweme.isCreator;
    }

    public Boolean is_duet_sing(Aweme aweme) {
        return aweme.isDuetSing;
    }

    public Boolean is_in_scope(Aweme aweme) {
        return aweme.isInScope;
    }

    public Boolean is_karaoke(Aweme aweme) {
        return aweme.isKaraoke;
    }

    public Integer is_multi_content(Aweme aweme) {
        return aweme.isMultiContent;
    }

    public Integer is_text_mode(Aweme aweme) {
        return aweme.isTextMode;
    }

    public ItemEpisodeInfo item_episode_info(Aweme aweme) {
        return aweme.itemEpisodeInfo;
    }

    public String item_expand_data(Aweme aweme) {
        return aweme.itemExpandData;
    }

    public String item_pitaya_param(Aweme aweme) {
        return aweme.itemPitayaParam;
    }

    public ItemProductRelatedInfoStruct item_product_related_info(Aweme aweme) {
        return aweme.itemProductRelatedInfo;
    }

    public Integer item_share(Aweme aweme) {
        return aweme.itemShare;
    }

    public Integer item_stitch(Aweme aweme) {
        return aweme.itemStitch;
    }

    public String item_title(Aweme aweme) {
        return aweme.itemTitle;
    }

    public ItemWarnNotificationStruct item_warn_notification(Aweme aweme) {
        return aweme.itemWarnNotification;
    }

    public List<JumpTabInfoStruct> jump_tab_info_list(Aweme aweme) {
        return aweme.jumpTabInfoList;
    }

    public Music key_clip(Aweme aweme) {
        return aweme.keyClip;
    }

    public KnowledgeBar knowledge_bar(Aweme aweme) {
        return aweme.knowledgeBar;
    }

    public UrlModel label_friend(Aweme aweme) {
        return aweme.labelFriend;
    }

    public UrlModel label_large(Aweme aweme) {
        return aweme.labelLarge;
    }

    public UrlModel label_music_starter(Aweme aweme) {
        return aweme.musicStarter;
    }

    public String label_music_starter_text(Aweme aweme) {
        return aweme.mLabelMusicStarterText;
    }

    public UrlModel label_origin_author(Aweme aweme) {
        return aweme.originAuthor;
    }

    public UrlModel label_private(Aweme aweme) {
        return aweme.labelPrivate;
    }

    public UrlModel label_thumb(Aweme aweme) {
        return aweme.labelThumb;
    }

    public UrlModel label_top(Aweme aweme) {
        return aweme.labelTop;
    }

    public List<AwemeTextLabelModel> label_top_text(Aweme aweme) {
        return aweme.textTopLabels;
    }

    public String landing_page(Aweme aweme) {
        return aweme.landingPage;
    }

    public String libfinsert_task_id(Aweme aweme) {
        return aweme.libfinsertTaskId;
    }

    public LifeAnchorShowExtra life_anchor_show_extra(Aweme aweme) {
        return aweme.lifeAnchorShowExtra;
    }

    public LifePoiCommentTopBarStruct life_comment_top_bar_info(Aweme aweme) {
        return aweme.lifeCommentTopBarInfo;
    }

    public LightWeightSurveyInfo light_weight_survey_info(Aweme aweme) {
        return aweme.lightWeightSurveyInfo;
    }

    public LinkMatch link_match(Aweme aweme) {
        return aweme.linkMatch;
    }

    public AwemeLiteStruct lite_info(Aweme aweme) {
        return aweme.liteInfo;
    }

    public LiveAppointmentDetail live_appointment_info(Aweme aweme) {
        return aweme.liveAppointmentInfo;
    }

    public LiveFeedbackCard live_feedback_card(Aweme aweme) {
        return aweme.liveFeedbackCard;
    }

    public String live_reason(Aweme aweme) {
        return aweme.liveReaSon;
    }

    public String live_sort_info(Aweme aweme) {
        return aweme.liveSortInfo;
    }

    public String live_type(Aweme aweme) {
        return aweme.liveType;
    }

    public List<LongVideo> long_video(Aweme aweme) {
        return aweme.longVideos;
    }

    public LVideoAdChargeInfo lvideo_ad_charge_config(Aweme aweme) {
        return aweme.lvideoAdChargeConfig;
    }

    public LVideoBriefStruct lvideo_brief(Aweme aweme) {
        return aweme.lvideoBrief;
    }

    public LynxCardStruct lynx_card_struct(Aweme aweme) {
        return aweme.lynxCardStruct;
    }

    public VideoMaskInfo mask_info(Aweme aweme) {
        return aweme.videoMaskInfo;
    }

    public Integer media_simid(Aweme aweme) {
        return aweme.mediaSimid;
    }

    public Long media_similar_id(Aweme aweme) {
        return aweme.mediaSimilarId;
    }

    public UrlModel medium_ai_cover_small(Aweme aweme) {
        return aweme.mediumAiCoverSmall;
    }

    public MetaInfoStruct meta_info(Aweme aweme) {
        return aweme.metaInfo;
    }

    public MicroAppInfo micro_app_info(Aweme aweme) {
        return aweme.microAppInfo;
    }

    public String misc_info(Aweme aweme) {
        return aweme.uploadMiscInfoStructStr;
    }

    public MixStruct mix_info(Aweme aweme) {
        return aweme.mixInfo;
    }

    public Music music(Aweme aweme) {
        return aweme.music;
    }

    public MusicCardInfo music_card_info(Aweme aweme) {
        return aweme.musicCardInfo;
    }

    public String music_display_mapping_title(Aweme aweme) {
        return aweme.musicDisplayMappingTitle;
    }

    public MusicEditButton music_edit_button(Aweme aweme) {
        return aweme.musicEditButton;
    }

    public List<Integer> music_guidance_tag_list(Aweme aweme) {
        return aweme.musicGuidanceTagList;
    }

    public MusicPromoteCommentAnchorStruct music_promote_comment_anchor(Aweme aweme) {
        return aweme.musicPromoteCommentAnchor;
    }

    public List<MvInfo> mv_info(Aweme aweme) {
        return aweme.mvInfo;
    }

    public AwemeNationalTask national_task_info(Aweme aweme) {
        return aweme.awemeNationalTask;
    }

    public NearbyCircleTipStruct nearby_circle_tip_info(Aweme aweme) {
        return aweme.nearbyCircleTip;
    }

    public NearbyBubbleStruct nearby_tab_bubble(Aweme aweme) {
        return aweme.nearbyTabBubble;
    }

    public NearbyVideoAttribute nearby_video_attribute(Aweme aweme) {
        return aweme.nearbyVideoAttribute;
    }

    public List<Position> nickname_position(Aweme aweme) {
        return aweme.nicknamePosition;
    }

    public Integer no_selected_music(Aweme aweme) {
        return aweme.noSelectedMusic;
    }

    public NovelCommentBarInfo novel_comment_bar_info(Aweme aweme) {
        return aweme.novelCommentBarInfo;
    }

    public NowPostInfo now_post_info(Aweme aweme) {
        return aweme.nowPostInfo;
    }

    public OpenPlatformStruct open_platform_info(Aweme aweme) {
        return aweme.openPlatformInfo;
    }

    public String open_platform_name(Aweme aweme) {
        return aweme.openPlatformName;
    }

    public List<String> origin_comment_ids(Aweme aweme) {
        return aweme.originCommentIds;
    }

    public String origin_duet_resource_uri(Aweme aweme) {
        return aweme.originDuetResourceUri;
    }

    public OriginalAudioStruct original_audio(Aweme aweme) {
        return aweme.originalAudio;
    }

    public List<ImageUrlStruct> original_images(Aweme aweme) {
        return aweme.originalImages;
    }

    public PauseModalInfo pause_modal_info(Aweme aweme) {
        return aweme.pauseModalInfo;
    }

    public PhotoSearchEntrance photo_search_entrance(Aweme aweme) {
        return aweme.photoSearchEntrance;
    }

    public com.ss.ugc.aweme.PlayProgressStruct play_progress(Aweme aweme) {
        return aweme.playProgress;
    }

    public PoiBizStruct poi_biz(Aweme aweme) {
        return aweme.poiBizStruct;
    }

    public PoiDcardStruct poi_dcard_struct(Aweme aweme) {
        return aweme.poiDcardStruct;
    }

    public PoiFootprintStruct poi_footprint_info(Aweme aweme) {
        return aweme.poiFootprintInfo;
    }

    public PoiStruct poi_info(Aweme aweme) {
        return aweme.poiStruct;
    }

    public List<Position> position(Aweme aweme) {
        return aweme.position;
    }

    public ItemPreAccessChargeInfo pre_access_charge_info(Aweme aweme) {
        return aweme.preAccessChargeInfo;
    }

    public PreAggregationStruct pre_aggregation_info(Aweme aweme) {
        return aweme.preAggregationInfo;
    }

    public String pre_forward_id(Aweme aweme) {
        return aweme.preForwardId;
    }

    public Preload preload(Aweme aweme) {
        return aweme.preload;
    }

    public String press_panel_info(Aweme aweme) {
        return aweme.pressPanelInfo;
    }

    public String preview_title(Aweme aweme) {
        return aweme.previewTitle;
    }

    public PromotionOtherInfo promotion_other_info(Aweme aweme) {
        return aweme.promotionOtherInfo;
    }

    public List<PromotionStruct> promotions(Aweme aweme) {
        return aweme.promotions;
    }

    public PublishPlusAlienation publish_plus_alienation(Aweme aweme) {
        return aweme.publishPlusAlienation;
    }

    public PushPermissionButtonStruct push_permission_button(Aweme aweme) {
        return aweme.pushPermissionButton;
    }

    public QuestionnaireStruct questionnaire(Aweme aweme) {
        return aweme.questionnaire;
    }

    public String quick_comment_type(Aweme aweme) {
        return aweme.quickCommentType;
    }

    public RapidRedPacketStruct rapid_red_packet(Aweme aweme) {
        return aweme.rapidRedPacket;
    }

    public String raw_comment_data(Aweme aweme) {
        return aweme.rawCommentData;
    }

    public RecWordStruct rec_word_struct(Aweme aweme) {
        return aweme.recWordStruct;
    }

    public RecommendChapterInfo recommend_chapter_info(Aweme aweme) {
        return aweme.recommendChapterInfo;
    }

    public RecommendReasonData recommend_reason_data(Aweme aweme) {
        return aweme.recommendReasonData;
    }

    public RecommendTemplateStruct recommend_template(Aweme aweme) {
        return aweme.recommendTemplate;
    }

    public RedPacketStruct red_packet(Aweme aweme) {
        return aweme.redPacket;
    }

    public List<String> ref_tts_id_list(Aweme aweme) {
        return aweme.refTtsIdList;
    }

    public List<String> ref_voice_modify_id_list(Aweme aweme) {
        return aweme.refVoiceModifyIdList;
    }

    public String region(Aweme aweme) {
        return aweme.region;
    }

    public RelatedCollectsInfoStruct related_collects_info(Aweme aweme) {
        return aweme.relatedCollectsInfo;
    }

    public RelatedMusicAnchorStruct related_music_anchor(Aweme aweme) {
        return aweme.relatedMusicAnchor;
    }

    public RelatedRecom related_recom(Aweme aweme) {
        return aweme.relatedRecom;
    }

    public RelatedSearchBarStruct related_search_bar(Aweme aweme) {
        return aweme.relatedSearchBar;
    }

    public List<String> related_suggest_word(Aweme aweme) {
        return aweme.relatedSuggestWord;
    }

    public RelatedVideoStruct related_video(Aweme aweme) {
        return aweme.relatedVideo;
    }

    public RelatedVideoExtraStruct related_video_extra(Aweme aweme) {
        return aweme.relatedVideoExtra;
    }

    public RelatedVideoInfo related_video_info(Aweme aweme) {
        return aweme.relatedVideoInfo;
    }

    public RelatedXiguaGuideStruct related_xigua_guide(Aweme aweme) {
        return aweme.relatedXiguaGuide;
    }

    public RelationDynamicLabel relation_label(Aweme aweme) {
        return aweme.relationLabel;
    }

    public List<RelationDynamicLabel> relation_labels(Aweme aweme) {
        return aweme.relationLabels;
    }

    public AwemeRelationRecommendModel relation_recommend_info(Aweme aweme) {
        return aweme.relationRecommendInfo;
    }

    public RelevantLive relevant_live(Aweme aweme) {
        return aweme.relevantLive;
    }

    public RemindIconStruct remind_icon(Aweme aweme) {
        return aweme.remindIcon;
    }

    public List<ItemSmartEmojiStruct> reply_smart_emojis(Aweme aweme) {
        return aweme.replySmartEmojis;
    }

    public String resp_from(Aweme aweme) {
        return aweme.respFrom;
    }

    public AwemeRiskModel risk_infos(Aweme aweme) {
        return aweme.awemeRiskModel;
    }

    public String segment_latitudes(Aweme aweme) {
        return aweme.segmentLatitudes;
    }

    public String segment_longitudes(Aweme aweme) {
        return aweme.segmentLongitudes;
    }

    public SelectAiBarInfo select_ai_bar(Aweme aweme) {
        return aweme.selectAiBar;
    }

    public SelectEpisodeButtonStruct select_episode_button(Aweme aweme) {
        return aweme.selectEpisodeButton;
    }

    public SelectModelCoverStruct select_model_cover(Aweme aweme) {
        return aweme.selectModelCover;
    }

    public SelectUGBarInfo select_ug_bar(Aweme aweme) {
        return aweme.selectUgBar;
    }

    public SeriesBasicInfo series_basic_info(Aweme aweme) {
        return aweme.seriesBasicInfo;
    }

    public SeriesHighlight series_highlight(Aweme aweme) {
        return aweme.seriesHighlight;
    }

    public SeriesStructV2 series_info(Aweme aweme) {
        return aweme.seriesInfo;
    }

    public SeriesMaterialInfo series_material_info(Aweme aweme) {
        return aweme.seriesMaterialInfo;
    }

    public SeriesItemPaidInfoStruct series_paid_info(Aweme aweme) {
        return aweme.seriesPaidInfo;
    }

    public SeriesPlayDetailInfo series_play_info(Aweme aweme) {
        return aweme.seriesPlayInfo;
    }

    public SeriesUgTaskStruct series_ug_task(Aweme aweme) {
        return aweme.seriesUgTask;
    }

    public String share_from(Aweme aweme) {
        return aweme.shareFrom;
    }

    public ShareInfo share_info(Aweme aweme) {
        return aweme.shareInfo;
    }

    public SharePostInfo share_post_info(Aweme aweme) {
        return aweme.sharePostInfo;
    }

    public CommentStruct share_post_origin_comment(Aweme aweme) {
        return aweme.sharePostOriginComment;
    }

    public Aweme share_post_origin_item(Aweme aweme) {
        return aweme.sharePostOriginItem;
    }

    public List<String> share_rank_sec_uid_list(Aweme aweme) {
        return aweme.shareRankSecUidList;
    }

    public String share_rec_extra(Aweme aweme) {
        return aweme.shareRecExtra;
    }

    public ShareRiskWarningStruct share_risk_warning(Aweme aweme) {
        return aweme.shareRiskWarning;
    }

    public ShareTask share_task(Aweme aweme) {
        return aweme.shareTask;
    }

    public String share_url(Aweme aweme) {
        return aweme.shareUrl;
    }

    public Aweme shared_item(Aweme aweme) {
        return aweme.sharedItem;
    }

    public String shoot_way(Aweme aweme) {
        return aweme.shootWay;
    }

    public ShowFollowButton show_follow_button(Aweme aweme) {
        return aweme.showFollowButton;
    }

    public Boolean show_music_collect_button(Aweme aweme) {
        return aweme.showMusicCollectButton;
    }

    public Boolean show_social_tag_arraw(Aweme aweme) {
        return aweme.showSocialTagArraw;
    }

    public SicilyCarouselBarInfoStruct sicily_carousel_bar_info(Aweme aweme) {
        return aweme.sicilyCarouselBarInfo;
    }

    public SicilyCommentBar sicily_comment_bar(Aweme aweme) {
        return aweme.sicilyCommentBar;
    }

    public String simple_promotions(Aweme aweme) {
        return aweme.simplePromotions;
    }

    public String simple_shop_seeding(Aweme aweme) {
        return aweme.simpleShopSeeding;
    }

    public List<Integer> slides_music_beats(Aweme aweme) {
        return aweme.slidesMusicBeats;
    }

    public String smart_emoji_extra(Aweme aweme) {
        return aweme.smartEmojiExtra;
    }

    public List<SocialTagStruct> social_tag_list(Aweme aweme) {
        return aweme.socialTagList;
    }

    public String sort_label(Aweme aweme) {
        return aweme.sortLabel;
    }

    public SpecialSticker sp_sticker(Aweme aweme) {
        return aweme.specialSticker;
    }

    public SpecialImageStruct special_image_info(Aweme aweme) {
        return aweme.specialImageInfo;
    }

    public List<StandardBarInfoStruct> standard_bar_info_list(Aweme aweme) {
        return aweme.standardBarInfoList;
    }

    public AwemeStarAtlas star_atlas_info(Aweme aweme) {
        return aweme.starAtlasInfo;
    }

    public String star_recommend_tag(Aweme aweme) {
        return aweme.starRecommendTag;
    }

    public AwemeStatistics statistics(Aweme aweme) {
        return aweme.statistics;
    }

    public AwemeStatus status(Aweme aweme) {
        return aweme.status;
    }

    public NewFaceStickerStruct sticker_detail(Aweme aweme) {
        return aweme.stickerDetail;
    }

    public String stickers(Aweme aweme) {
        return aweme.stickerIDs;
    }

    public StoryGroupStruct story_group(Aweme aweme) {
        return aweme.storyGroup;
    }

    public String story_section_id(Aweme aweme) {
        return aweme.storySectionId;
    }

    public Integer story_source_type(Aweme aweme) {
        return aweme.storySourceType;
    }

    public String story_ttl_label(Aweme aweme) {
        return aweme.storyTtlLabel;
    }

    public SuggestWords suggest_words(Aweme aweme) {
        return aweme.suggestWords;
    }

    public String take_down_desc(Aweme aweme) {
        return aweme.takeDownDesc;
    }

    public TC21InteractiveVideoStruct tc21_light_up(Aweme aweme) {
        return aweme.tc21LightUp;
    }

    public TcrMatchSeriesInfo tcr_match_series_info(Aweme aweme) {
        return aweme.tcrMatchSeriesInfo;
    }

    public String test_for_breaker_str(Aweme aweme) {
        return aweme.testForBreakerStr;
    }

    public List<TextExtraStruct> text_extra(Aweme aweme) {
        return aweme.textExtra;
    }

    public ReadingBarStruct toutiao_reading_bar(Aweme aweme) {
        return aweme.toutiaoReadingBar;
    }

    public String trends_event_track(Aweme aweme) {
        return aweme.trendsEventTrack;
    }

    public List<TrendsInfo> trends_infos(Aweme aweme) {
        return aweme.trendsInfos;
    }

    public TrendsMusicInfo trends_top_music(Aweme aweme) {
        return aweme.trendsTopMusic;
    }

    public String triangle_share_list_rank_map(Aweme aweme) {
        return aweme.triangleShareListRankMap;
    }

    public List<String> tts_id_list(Aweme aweme) {
        return aweme.ttsIdList;
    }

    public UgcTrendsGameInfo ugc_trends_game_info(Aweme aweme) {
        return aweme.ugcTrendsGameInfo;
    }

    public UnifiedMusicGroupStruct unified_music_group(Aweme aweme) {
        return aweme.unifiedMusicGroup;
    }

    public List<Position> uniqid_position(Aweme aweme) {
        return aweme.uniqidPosition;
    }

    public UniversalFeedPopSurveyInfo universal_feed_pop_survey_info(Aweme aweme) {
        return aweme.universalFeedPopSurveyInfo;
    }

    public UserProfileInitInfo user_profile_init_info(Aweme aweme) {
        return aweme.userProfileInitInfo;
    }

    public Integer user_recommend_status(Aweme aweme) {
        return aweme.userRecommendStatus;
    }

    public VSEpisodeStruct variety_video(Aweme aweme) {
        return aweme.episodeStruct;
    }

    public Video video(Aweme aweme) {
        return aweme.video;
    }

    public VideoControl video_control(Aweme aweme) {
        return aweme.videoControl;
    }

    public DiaryStruct video_diary_info(Aweme aweme) {
        return aweme.videoDiaryInfo;
    }

    public String video_ecom_product_info(Aweme aweme) {
        return aweme.videoEcomProductInfo;
    }

    public String video_ecom_search_card_info(Aweme aweme) {
        return aweme.videoEcomSearchCardInfo;
    }

    public String video_feed_tag(Aweme aweme) {
        return aweme.videoFeedTag;
    }

    public VideoGameDataChannelConfigStruct video_game_data_channel_config(Aweme aweme) {
        return aweme.videoGameDataChannelConfig;
    }

    public VideoInteractInfo video_interact_info(Aweme aweme) {
        return aweme.videoInteractInfo;
    }

    public List<AwemeLabelModel> video_labels(Aweme aweme) {
        return aweme.videoLabels;
    }

    public VideoNodeInfoStruct video_node_info(Aweme aweme) {
        return aweme.videoNodeInfo;
    }

    public TCVideoRedPacketStruct video_red_packet_info(Aweme aweme) {
        return aweme.videoRedPacketInfo;
    }

    public VideoReplyStruct video_reply_info(Aweme aweme) {
        return aweme.videoReplyStruct;
    }

    public VideoSafetyControl video_safety_check_control(Aweme aweme) {
        return aweme.videoSafetyCheckControl;
    }

    public List<VideoTagStruct> video_tag(Aweme aweme) {
        return aweme.videoTag;
    }

    public List<AwemeTextLabelModel> video_text(Aweme aweme) {
        return aweme.textVideoLabels;
    }

    public VisualSearch visual_search(Aweme aweme) {
        return aweme.visualSearchSameStyleProduct;
    }

    public VisualSearchStructV3 visual_search_info(Aweme aweme) {
        return aweme.visualSearchInfo;
    }

    public List<String> voice_modify_id_list(Aweme aweme) {
        return aweme.voiceModifyIdList;
    }

    public VPAInfoStruct vpa_info(Aweme aweme) {
        return aweme.vpaInfo;
    }

    public Integer vr_type(Aweme aweme) {
        return aweme.vrType;
    }

    public VSBarStruct vs_bar(Aweme aweme) {
        return aweme.vsBar;
    }

    public VisionSearch vs_entry(Aweme aweme) {
        return aweme.visionSearch;
    }

    public VSearchTagStruct vtag_search(Aweme aweme) {
        return aweme.vtagSearch;
    }

    public WannaInterButtonStruct wanna_inter_button(Aweme aweme) {
        return aweme.wannaInterButton;
    }

    public HangoutTagInfo wanna_tag(Aweme aweme) {
        return aweme.hangoutTagInfo;
    }

    public WatchLaterInfoStruct watch_later_info(Aweme aweme) {
        return aweme.watchLaterInfo;
    }

    public WatchLaterRecommendTipsStruct watch_later_recommend_tips(Aweme aweme) {
        return aweme.watchLaterRecommendTips;
    }

    public String web_operation_info(Aweme aweme) {
        return aweme.webOperationInfo;
    }

    public String web_raw_data(Aweme aweme) {
        return aweme.webRawData;
    }

    public WebSelectInfoStruct web_select_info(Aweme aweme) {
        return aweme.webSelectInfo;
    }

    public Boolean with_survey(Aweme aweme) {
        return aweme.withSurvey;
    }

    public XiGuaBaseInfo xigua_base_info(Aweme aweme) {
        return aweme.xiguaBaseInfo;
    }

    public String xigua_extra_info(Aweme aweme) {
        return aweme.xiguaExtraInfo;
    }

    public XiguaRelatedBarStruct xigua_related_bar(Aweme aweme) {
        return aweme.xiguaRelatedBar;
    }

    public XiGuaTaskStruct xigua_task(Aweme aweme) {
        return aweme.xiGuaTask;
    }

    public YummeMixInfo yumme_mix_info(Aweme aweme) {
        return aweme.yummeMixInfo;
    }

    public List<YummeRecReason> yumme_recreason(Aweme aweme) {
        return aweme.yummeRecreason;
    }

    public YummeStatisticsStruct yumme_statistics_info(Aweme aweme) {
        return aweme.yummeStatisticsInfo;
    }

    public Long activity_video_type(Aweme aweme) {
        return Long.valueOf(aweme.activityVideoType);
    }

    public Integer ad_aweme_source(Aweme aweme) {
        return Integer.valueOf(aweme.adAwemeSource);
    }

    public Integer ad_link_type(Aweme aweme) {
        return Integer.valueOf(aweme.adLinkType);
    }

    public Integer ai_clone_switch(Aweme aweme) {
        return Integer.valueOf(aweme.aiCloneSwitch);
    }

    public Long author_mask_tag(Aweme aweme) {
        return Long.valueOf(aweme.authorMaskTag);
    }

    public Boolean avoid_feed_pendant(Aweme aweme) {
        return Boolean.valueOf(aweme.avoidFeedPendant);
    }

    public Integer aweme_type(Aweme aweme) {
        return Integer.valueOf(aweme.awemeType);
    }

    public Boolean can_cache_to_local(Aweme aweme) {
        return Boolean.valueOf(aweme.canCacheToLocal);
    }

    public Long caption_template_id(Aweme aweme) {
        return Long.valueOf(aweme.captionTemplateId);
    }

    public Integer cert_label_style(Aweme aweme) {
        return Integer.valueOf(aweme.certLabelStyle);
    }

    public Integer cf_assets_type(Aweme aweme) {
        return Integer.valueOf(aweme.cfAssetsType);
    }

    public Integer cf_can_comment(Aweme aweme) {
        return Integer.valueOf(aweme.cfCanComment);
    }

    public Integer cf_item_type(Aweme aweme) {
        return Integer.valueOf(aweme.cfItemType);
    }

    public Long cf_text_ttl(Aweme aweme) {
        return Long.valueOf(aweme.cfTextTtl);
    }

    public Integer chapter_gen_type(Aweme aweme) {
        return Integer.valueOf(aweme.chapterGenType);
    }

    public Integer chapter_review_status(Aweme aweme) {
        return Integer.valueOf(aweme.chapterReviewStatus);
    }

    public Integer chapter_type(Aweme aweme) {
        return Integer.valueOf(aweme.chapterType);
    }

    public Boolean cmt_swt(Aweme aweme) {
        return Boolean.valueOf(aweme.cmtSwt);
    }

    public Integer collect_stat(Aweme aweme) {
        return Integer.valueOf(aweme.collectStatus);
    }

    public Integer comment_protection_mode(Aweme aweme) {
        return Integer.valueOf(aweme.commentProtectionMode);
    }

    public Long create_time(Aweme aweme) {
        return Long.valueOf(aweme.createTime);
    }

    public Boolean dark_watermark_effect(Aweme aweme) {
        return Boolean.valueOf(aweme.darkWatermarkEffect);
    }

    public Integer disable_comment_chunk(Aweme aweme) {
        return Integer.valueOf(aweme.disableCommentChunk);
    }

    public Integer distribute_type(Aweme aweme) {
        return Integer.valueOf(aweme.distributeType);
    }

    public Integer douplus_user_type(Aweme aweme) {
        return Integer.valueOf(aweme.douplusUserType);
    }

    public Boolean enable_affinity_fast_comment(Aweme aweme) {
        return Boolean.valueOf(aweme.enableAffinityFastComment);
    }

    public Boolean enable_comment_sticker_rec(Aweme aweme) {
        return Boolean.valueOf(aweme.enableCommentStickerRec);
    }

    public Boolean enable_top_view(Aweme aweme) {
        return Boolean.valueOf(aweme.enableTopView);
    }

    public Integer entertainment_video_type(Aweme aweme) {
        return Integer.valueOf(aweme.entertainmentVideoType);
    }

    public Integer external_video_type(Aweme aweme) {
        return Integer.valueOf(aweme.externalType);
    }

    public Boolean fast_comment(Aweme aweme) {
        return Boolean.valueOf(aweme.fastComment);
    }

    public Integer feed_button_show(Aweme aweme) {
        return Integer.valueOf(aweme.feedButtonShow);
    }

    public Integer feed_label_show(Aweme aweme) {
        return Integer.valueOf(aweme.feedLabelShow);
    }

    public Integer flash_mob_trends(Aweme aweme) {
        return Integer.valueOf(aweme.flashMobTrends);
    }

    public Integer friend_interaction(Aweme aweme) {
        return Integer.valueOf(aweme.friendInteraction);
    }

    public Boolean from_placer_insert(Aweme aweme) {
        return Boolean.valueOf(aweme.fromPlacerInsert);
    }

    public Boolean guide_btn_can_share_to_group(Aweme aweme) {
        return Boolean.valueOf(aweme.guideBtnCanShareToGroup);
    }

    public Integer guide_btn_type(Aweme aweme) {
        return Integer.valueOf(aweme.guideBtnType);
    }

    public Integer has_business_prop(Aweme aweme) {
        return Integer.valueOf(aweme.hasBusinessProp);
    }

    public Integer has_ecom_goods_card(Aweme aweme) {
        return Integer.valueOf(aweme.hasEcomGoodsCard);
    }

    public Integer has_image_sticker(Aweme aweme) {
        return Integer.valueOf(aweme.hasImageSticker);
    }

    public Integer has_image_template(Aweme aweme) {
        return Integer.valueOf(aweme.hasImageTemplate);
    }

    public Integer has_related_rec(Aweme aweme) {
        return Integer.valueOf(aweme.hasRelatedRec);
    }

    public Integer has_trends(Aweme aweme) {
        return Integer.valueOf(aweme.hasTrends);
    }

    public Integer has_viewed(Aweme aweme) {
        return Integer.valueOf(aweme.hasViewed);
    }

    public Boolean has_vs_entry(Aweme aweme) {
        return Boolean.valueOf(aweme.hasVisionSearchEntry);
    }

    public Boolean hide_mix_entry(Aweme aweme) {
        return Boolean.valueOf(aweme.hideMixEntry);
    }

    public Boolean hide_recommend_reason(Aweme aweme) {
        return Boolean.valueOf(aweme.hideRecommendReason);
    }

    public Boolean hit_n1_strategy(Aweme aweme) {
        return Boolean.valueOf(aweme.hitN1Strategy);
    }

    public Integer image_crop_ctrl(Aweme aweme) {
        return Integer.valueOf(aweme.imageCropCtrl);
    }

    public Integer image_item_quality_level(Aweme aweme) {
        return Integer.valueOf(aweme.imageItemQualityLevel);
    }

    public Integer incentive_item_type(Aweme aweme) {
        return Integer.valueOf(aweme.incentiveItemType);
    }

    public Integer is_24_story(Aweme aweme) {
        return Integer.valueOf(aweme.is24Story);
    }

    public Boolean is_ads(Aweme aweme) {
        return Boolean.valueOf(aweme.isAd);
    }

    public Boolean is_auto_play(Aweme aweme) {
        return Boolean.valueOf(aweme.isAutoPlay);
    }

    public Integer is_avatar_live(Aweme aweme) {
        return Integer.valueOf(aweme.isAvatarLive);
    }

    public Boolean is_avoid_gold_pendant(Aweme aweme) {
        return Boolean.valueOf(aweme.isAvoidGoldPendant);
    }

    public Boolean is_brief(Aweme aweme) {
        return Boolean.valueOf(aweme.isBrief);
    }

    public Boolean is_chime_video(Aweme aweme) {
        return Boolean.valueOf(aweme.isChimeVideo);
    }

    public Integer is_dynamic_template(Aweme aweme) {
        return Integer.valueOf(aweme.isDynamicTemplate);
    }

    public Integer is_effect_designer(Aweme aweme) {
        return Integer.valueOf(aweme.isEffectDesigner);
    }

    public Boolean is_familiar(Aweme aweme) {
        return Boolean.valueOf(aweme.isFamiliar);
    }

    public Boolean is_fantasy(Aweme aweme) {
        return Boolean.valueOf(aweme.isFantasy);
    }

    public Boolean is_first_video(Aweme aweme) {
        return Boolean.valueOf(aweme.isFirstVideo);
    }

    public Boolean is_force_placed(Aweme aweme) {
        return Boolean.valueOf(aweme.isForcePlaced);
    }

    public Integer is_friend_panel(Aweme aweme) {
        return Integer.valueOf(aweme.isFriendPanel);
    }

    public Integer is_gov_media_feed_component_ctrl(Aweme aweme) {
        return Integer.valueOf(aweme.isGovMediaFeedComponentCtrl);
    }

    public Integer is_hash_tag(Aweme aweme) {
        return Integer.valueOf(aweme.isHashTag);
    }

    public Integer is_high_share_rate_feed(Aweme aweme) {
        return Integer.valueOf(aweme.isHighShareRateFeed);
    }

    public Boolean is_horizontal(Aweme aweme) {
        return Boolean.valueOf(aweme.isHorizontal);
    }

    public Boolean is_host(Aweme aweme) {
        return Boolean.valueOf(aweme.isHost);
    }

    public Integer is_im_shared_uid_rec(Aweme aweme) {
        return Integer.valueOf(aweme.isImSharedUidRec);
    }

    public Boolean is_image_beat(Aweme aweme) {
        return Boolean.valueOf(aweme.isImageBeat);
    }

    public Boolean is_image_beat_loop(Aweme aweme) {
        return Boolean.valueOf(aweme.isImageBeatLoop);
    }

    public Boolean is_item_rounded_corner(Aweme aweme) {
        return Boolean.valueOf(aweme.isItemRoundedCorner);
    }

    public Boolean is_life_item(Aweme aweme) {
        return Boolean.valueOf(aweme.isLifeItem);
    }

    public Integer is_live_photo(Aweme aweme) {
        return Integer.valueOf(aweme.isLivePhoto);
    }

    public Integer is_meteor(Aweme aweme) {
        return Integer.valueOf(aweme.isMeteor);
    }

    public Integer is_moment_history(Aweme aweme) {
        return Integer.valueOf(aweme.isMomentHistory);
    }

    public Integer is_moment_story(Aweme aweme) {
        return Integer.valueOf(aweme.isMomentStory);
    }

    public Boolean is_music_backup(Aweme aweme) {
        return Boolean.valueOf(aweme.isMusicBackup);
    }

    public Integer is_new_share(Aweme aweme) {
        return Integer.valueOf(aweme.isNewShare);
    }

    public Integer is_new_text_mode(Aweme aweme) {
        return Integer.valueOf(aweme.isNewTextMode);
    }

    public Boolean is_origin_text(Aweme aweme) {
        return Boolean.valueOf(aweme.isOriginText);
    }

    public Boolean is_pgcshow(Aweme aweme) {
        return Boolean.valueOf(aweme.isPgcShow);
    }

    public Boolean is_recent_friend_item(Aweme aweme) {
        return Boolean.valueOf(aweme.isRecentFriendItem);
    }

    public Boolean is_relieve(Aweme aweme) {
        return Boolean.valueOf(aweme.isRelieve);
    }

    public Boolean is_set_bff_val(Aweme aweme) {
        return Boolean.valueOf(aweme.isSetBffVal);
    }

    public Integer is_share_btn_recall(Aweme aweme) {
        return Integer.valueOf(aweme.isShareBtnRecall);
    }

    public Boolean is_share_post(Aweme aweme) {
        return Boolean.valueOf(aweme.isSharePost);
    }

    public Boolean is_slides(Aweme aweme) {
        return Boolean.valueOf(aweme.isSlides);
    }

    public Integer is_slides_beat(Aweme aweme) {
        return Integer.valueOf(aweme.isSlidesBeat);
    }

    public Integer is_story(Aweme aweme) {
        return Integer.valueOf(aweme.isStory);
    }

    public Integer is_stranger_story(Aweme aweme) {
        return Integer.valueOf(aweme.isStrangerStory);
    }

    public Boolean is_study_content(Aweme aweme) {
        return Boolean.valueOf(aweme.isStudyContent);
    }

    public Integer is_top(Aweme aweme) {
        return Integer.valueOf(aweme.isTop);
    }

    public Boolean is_use_music(Aweme aweme) {
        return Boolean.valueOf(aweme.isUseMusic);
    }

    public Boolean is_vr(Aweme aweme) {
        return Boolean.valueOf(aweme.isVr);
    }

    public Integer item_comment_settings(Aweme aweme) {
        return Integer.valueOf(aweme.commentSetting);
    }

    public Integer item_duet(Aweme aweme) {
        return Integer.valueOf(aweme.duetSetting);
    }

    public Integer item_mask_status(Aweme aweme) {
        return Integer.valueOf(aweme.itemMaskStatus);
    }

    public Integer item_react(Aweme aweme) {
        return Integer.valueOf(aweme.reactSetting);
    }

    public Long listen_video_status(Aweme aweme) {
        return Long.valueOf(aweme.listenVideoStatus);
    }

    public Double low_active_recommend_share_score_rate(Aweme aweme) {
        return Double.valueOf(aweme.lowActiveRecommendShareScoreRate);
    }

    public Boolean mark_largely_following(Aweme aweme) {
        return Boolean.valueOf(aweme.markLargelyFollowing);
    }

    public Integer media_type(Aweme aweme) {
        return Integer.valueOf(aweme.mediaType);
    }

    public Long multi_images_auto_play_state(Aweme aweme) {
        return Long.valueOf(aweme.multiImagesAutoPlayState);
    }

    public Integer nearby_level(Aweme aweme) {
        return Integer.valueOf(aweme.nearbyLevel);
    }

    public Boolean need_mark_friend(Aweme aweme) {
        return Boolean.valueOf(aweme.needMarkFriend);
    }

    public Boolean need_vs_entry(Aweme aweme) {
        return Boolean.valueOf(aweme.needVisionSearchEntry);
    }

    public Integer now_post_type(Aweme aweme) {
        return Integer.valueOf(aweme.nowPostType);
    }

    public Long original(Aweme aweme) {
        return Long.valueOf(aweme.original);
    }

    public Integer original_anchor_type(Aweme aweme) {
        return Integer.valueOf(aweme.originalAnchorType);
    }

    public Integer pc_guide_channel_id(Aweme aweme) {
        return Integer.valueOf(aweme.pcGuideChannelId);
    }

    public Boolean prevent_download(Aweme aweme) {
        return Boolean.valueOf(aweme.preventDownload);
    }

    public Integer preview_video_status(Aweme aweme) {
        return Integer.valueOf(aweme.previewVideoStatus);
    }

    public Integer publish_way(Aweme aweme) {
        return Integer.valueOf(aweme.publishWay);
    }

    public Integer rate(Aweme aweme) {
        return Integer.valueOf(aweme.rate);
    }

    public Integer recall_type(Aweme aweme) {
        return Integer.valueOf(aweme.recallType);
    }

    public Boolean recommend_mate(Aweme aweme) {
        return Boolean.valueOf(aweme.recommendMate);
    }

    public Integer search_hashtag_line_breaking(Aweme aweme) {
        return Integer.valueOf(aweme.searchHashtagLineBreaking);
    }

    public Integer select_anchor_expanded_content(Aweme aweme) {
        return Integer.valueOf(aweme.selectAnchorExpandedContent);
    }

    public Integer share_btn_recall_type(Aweme aweme) {
        return Integer.valueOf(aweme.shareBtnRecallType);
    }

    public Integer shoot_camera_source(Aweme aweme) {
        return Integer.valueOf(aweme.shootCameraSource);
    }

    public Boolean show_add_mate_btn(Aweme aweme) {
        return Boolean.valueOf(aweme.showAddMateBtn);
    }

    public Integer show_collect_hint(Aweme aweme) {
        return Integer.valueOf(aweme.showCollectHint);
    }

    public Boolean show_mix_collect_hint(Aweme aweme) {
        return Boolean.valueOf(aweme.showMixCollectHint);
    }

    public Boolean show_sticker_guide(Aweme aweme) {
        return Boolean.valueOf(aweme.showStickerGuide);
    }

    public Long star_atlas_order_id(Aweme aweme) {
        return Long.valueOf(aweme.starAtlasOrderId);
    }

    public Integer story_disable_comment(Aweme aweme) {
        return Integer.valueOf(aweme.storyDisableComment);
    }

    public Integer story_ttl(Aweme aweme) {
        return Integer.valueOf(aweme.storyTtl);
    }

    public Integer story_ttl_minute(Aweme aweme) {
        return Integer.valueOf(aweme.storyTtlMinute);
    }

    public Integer take_down_reason(Aweme aweme) {
        return Integer.valueOf(aweme.takeDownReason);
    }

    public Integer test_for_breaker(Aweme aweme) {
        return Integer.valueOf(aweme.testForBreaker);
    }

    public Integer user_cert_label(Aweme aweme) {
        return Integer.valueOf(aweme.userCertLabel);
    }

    public Integer user_digged(Aweme aweme) {
        return Integer.valueOf(aweme.userDigg);
    }

    public Long user_digged_emoji(Aweme aweme) {
        return Long.valueOf(aweme.userDiggedEmoji);
    }

    public Integer video_share_edit_status(Aweme aweme) {
        return Integer.valueOf(aweme.videoShareEditStatus);
    }

    public Integer vs_distribute_type(Aweme aweme) {
        return Integer.valueOf(aweme.vsDistributeType);
    }

    public Boolean with_promotional_music(Aweme aweme) {
        return Boolean.valueOf(aweme.withPromotionalMusic);
    }

    public Boolean without_watermark(Aweme aweme) {
        return Boolean.valueOf(aweme.downloadWithoutWatermark);
    }

    public String common_bar_info(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme.commonBarInfo);
    }

    public String component_info(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme.componentInfo);
    }

    public String component_info_v2(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme.componentInfoV2);
    }

    public String link_ad_data(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme.linkAdData);
    }

    public String link_digg_data(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme.linkDiggData);
    }

    public String main_arch_common(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), aweme.mainArchCommon);
    }

    public String raw_ad_data(Aweme aweme) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), C405150Fnq.LIZ(aweme));
    }
}
