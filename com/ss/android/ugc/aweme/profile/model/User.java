package com.ss.android.ugc.aweme.profile.model;

import X.C09E0;
import X.C404380Fmb;
import X.C445510HSg;
import X.InterfaceC1844670xzi;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.comment.model.FastComments;
import com.ss.android.ugc.aweme.commerce.BizAccountInfo;
import com.ss.android.ugc.aweme.commerce.CommerceInfo;
import com.ss.android.ugc.aweme.commerce.CooperationCodeInfo;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.exp.LiveAwemeRoomJsonCacheExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImToPigeonInfoStruct;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.StorySunRoofStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.RoomData;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.poi.model.LifeCommerceStruct;
import com.ss.android.ugc.aweme.search.SubTag;
import com.ss.android.ugc.aweme.search.UserTag;
import com.ss.android.ugc.aweme.teen.TeenAuthorVerify;
import com.ss.android.ugc.aweme.utils.BooleanAsIntAdapter;
import com.ss.android.ugc.aweme.utils.IntAsBooleanAdapter;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.aweme.ActivityStruct;
import com.ss.ugc.aweme.DouplusToastStruct;
import com.ss.ugc.aweme.FollowGuideStruct;
import com.ss.ugc.aweme.HintBar;
import com.ss.ugc.aweme.MateRelationStructData;
import com.ss.ugc.aweme.PrivateRelationStruct;
import com.ss.ugc.aweme.ProfileInfoStruct;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;
import com.ss.ugc.aweme.RFansGroupInfo;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import com.ss.ugc.aweme.SimpleUserStruct;
import com.ss.ugc.aweme.UserSelectExtraStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import com.ss.ugc.aweme.YummeUserStatisticsStruct;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* loaded from: classes33.dex */
public class User implements Serializable, Cloneable, InterfaceC1844670xzi, Parcelable {
    public static final long NEW_BUSINESS_ACCOUNT = 54;
    public static final int UNLIVE = 0;

    @SerializedName("accept_private_policy")
    public boolean acceptPrivatePolicy;

    @SerializedName("account_cert_info")
    public String accountCertInfo;
    public transient UserCertInfo accountCertInfoStruct;

    @SerializedName("account_info_url")
    public String accountInfoUrl;

    @SerializedName("account_region")
    public String accountRegion;

    @SerializedName("account_type")
    public int accountType;

    @SerializedName("activity")
    public ActivityStruct activity;

    @SerializedName("ad_cover_title")
    public AdCoverTitle adCoverTitle;

    @SerializedName("ad_cover_url")
    public List<UrlModel> adCoverUrl;

    @SerializedName("ad_order_id")
    public String adOrderId;

    @SerializedName("age")
    public int age;

    @SerializedName("im_age_stage")
    public long ageStage;

    @SerializedName("ai_cmt_exposure")
    public int aiCmtExposure;

    @SerializedName("ai_profile_info")
    public AIProfileInfo aiProfileInfo;

    @SerializedName("ai_single_chat")
    public int aiSingleChat;

    @SerializedName("album_collection_count")
    public int albumCollectionCount;

    @SerializedName("allow_share")
    public Boolean allowShare;

    @SerializedName("allowStatus")
    public int allowStatus;

    @SerializedName("anchor_schedule_guide_txt")
    public String anchorScheduleGuideTxt;

    @SerializedName("apple_account")
    public Integer appleAccount;

    @SerializedName("author_source_type")
    public int authorSourceType;

    @SerializedName("authority_status")
    public long authorityStatus;

    @SerializedName("auto_mix_count")
    public int autoMixCount;

    @SerializedName("avatar_168x168")
    public UrlModel avatar168x168;

    @SerializedName("avatar_300x300")
    public UrlModel avatar300x300;

    @SerializedName("avatar_decoration")
    public AvatarDecoration avatarDecoration;

    @SerializedName("avatar_decoration_id")
    public Long avatarDecorationId;

    @SerializedName("avatar_is_digged")
    public boolean avatarIsDigged;

    @SerializedName("avatar_larger")
    public UrlModel avatarLarger;

    @SerializedName("avatar_medium")
    public UrlModel avatarMedium;

    @SerializedName("avatar_pendant_larger")
    public UrlModel avatarPendantLarger;

    @SerializedName("avatar_pendant_medium")
    public UrlModel avatarPendantMedium;

    @SerializedName("avatar_pendant_thumb")
    public UrlModel avatarPendantThumb;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("avatar_update_reminder")
    public boolean avatarUpdateReminder;

    @SerializedName("avatar_uri")
    public String avatarUri;

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("video_icon")
    public UrlModel avatarVideoUri;

    @SerializedName("aweme_count")
    public int awemeCount;

    @SerializedName("aweme_count_correction_threshold")
    public int awemeCountCorrectionThreshold;

    @SerializedName("aweme_cover")
    public UserAwemeCover awemeCover;

    @SerializedName("aweme_hotsoon_auth")
    public int awemeHotsoonAuth;

    @SerializedName("aweme_hotsoon_auth_relation")
    public int awemeHotsoonAuthRelation;
    public transient List<Aweme> awemeList;

    @SerializedName("ban_user_functions")
    public List<Integer> banUserFunctions;

    @SerializedName("banner_display_frequency")
    public int bannerDisplayFrequency;

    @SerializedName("bind_phone")
    public String bindPhone;

    @SerializedName("bio_email")
    public String bioEmail;

    @SerializedName("bio_location")
    public String bioLocation;

    @SerializedName("bio_permission")
    public UserBioPermission bioPermission;

    @SerializedName("bio_phone")
    public String bioPhone;

    @SerializedName("bio_secure_url")
    public String bioSecureUrl;

    @SerializedName("bio_url")
    public String bioUrl;

    @SerializedName("birthday")
    public String birthday;

    @SerializedName("birthday_hide_level")
    public int birthdayHideLevel;

    @SerializedName("biz_account_info")
    public BizAccountInfo bizAccountInfo;

    @SerializedName("brand_info")
    public BlueVBrandInfo brandInfo;
    public transient int buttonType;

    @SerializedName("cache_for_profile")
    public boolean cacheForProfile;
    public volatile transient int cacheRawDataHash;

    @SerializedName("can_create_group_with_public_ability")
    public Integer canCreatePublicGroup;

    @SerializedName("can_modify_school_info")
    public boolean canModifySchoolInfo;

    @SerializedName("can_set_geofencing")
    public boolean canSetGeoFencing;

    @SerializedName("can_set_item_cover")
    public boolean canSetVideoCover;

    @SerializedName("follow_guide")
    public boolean canShowFollowGuide;

    @SerializedName("can_show_group_card")
    public int canShowGroupCardInProfile;

    @SerializedName("cancel_type")
    public int cancelType;

    @SerializedName("card_entries")
    public List<CardEntry> cardEntries;

    @SerializedName("card_entries_info")
    public CardEntiesInfo cardEntriesInfo;

    @SerializedName("card_entries_info_v3")
    public ExpandCardInfo cardEntriesInfoV3;

    @SerializedName("card_entries_not_display")
    public List<CardEntry> cardEntriesNotDisplay;

    @SerializedName("service_component_tool_bar")
    public CardEntryControlsTipsInfo cardEntryControlsTipsInfo;

    @SerializedName("card_sort_priority")
    public List<Integer> cardSortPriority;

    @SerializedName("category")
    public String category;

    @SerializedName("cf_checkin_days")
    public Integer cfCheckinDays;

    @SerializedName("cf_list")
    public List<String> cfList;

    @SerializedName("challenge_guider")
    public ChallengeGuider challengeGuider;

    @SerializedName("cha_list")
    public List<Challenge> challengeList;

    @SerializedName("location")
    public String city;

    @SerializedName("city")
    public String cityName;

    @SerializedName("clean_following_reason")
    public String cleanFollowingTypes;

    @SerializedName("close_follow_list_guide")
    public boolean closeFollowListGuide;

    @SerializedName("close_friend_type")
    public int closeFriendType;

    @SerializedName("co_allow_list_type")
    public int coAllowLisType;

    @SerializedName("collect_count")
    public int collectCount;

    @SerializedName("college_name")
    public String collegeName;

    @SerializedName("comment_filter_status")
    public int commentFilterStatus;

    @SerializedName("comment_group_share_block")
    public boolean commentGroupShareBlock;

    @SerializedName("comment_rune_count_limit")
    public int commentInputCountLimit;

    @SerializedName("comment_input_guide")
    public String commentInputGuide;

    @SerializedName("comment_common_data")
    public String commentServerUserData;

    @SerializedName("comment_setting")
    public int commentSetting;

    @SerializedName("commerce_bubble")
    public CommerceBubbleStruct commerceBubbleStruct;

    @SerializedName("commerce_info")
    public CommerceInfo commerceInfo;

    @SerializedName("commerce_permissions")
    public CommercePermissionStruct commercePermission;

    @SerializedName("commerce_user_info")
    public CommerceUserInfo commerceUserInfo;

    @SerializedName("commerce_user_level")
    public int commerceUserLevel;

    @SerializedName("common_interest")
    public List<Integer> commonInterest;

    @SerializedName("constellation")
    public int constellation;

    @SerializedName("contact_name")
    public String contactName;

    @SerializedName("content_paid_record")
    public int contentPaidRecord;

    @SerializedName("cooperation_show_for_c")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public CooperationCodeInfo cooperationCodeInfo;

    @SerializedName("count_status")
    public int countStatus;

    @SerializedName("country")
    public String country;

    @SerializedName("cover_colour")
    public String coverColour;

    @SerializedName("cover_and_head_image_info")
    public CoverAndHeadImageInfo coverInfo;

    @SerializedName("cover_url")
    public List<UrlModel> coverUrls;

    @SerializedName("craftsman_rank_tag_v1")
    public CraftsmanRankStruct craftsmanRankStruct;

    @SerializedName("create_time")
    public Long createTime;

    @SerializedName("creator_level")
    public Integer creatorLevel;

    @SerializedName("creator_tag_list")
    public List<CreatorTag> creatorTagList;

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("cv_level")
    public String cvLevel;

    @SerializedName("disable_operate_offline_info")
    public boolean disableOperateOfflineInfo;

    @SerializedName("disable_set_remark_name")
    public boolean disableSetRemarkName;

    @SerializedName("display_common_relation_type")
    public int displayCommonRelationType;

    @SerializedName("display_wvalantine_activity_entry")
    public boolean displayWvalantineActivityEntry;

    @SerializedName("district")
    public String district;

    @SerializedName("dog_card_info")
    public DogCardInfoStruct dogCardInfo;

    @SerializedName("dongtai_count")
    public int dongtai_count;

    @SerializedName("dou_plus_share_location")
    public int douPlusShareLocation;

    @SerializedName("douplus_toast")
    public DouplusToastStruct douplusToast;

    @SerializedName("douplus_user_type")
    public int douplusUserType;

    @SerializedName("download_prompt_ts")
    public Long downloadPromptTs;

    @SerializedName("download_setting")
    public int downloadSetting;

    @SerializedName("duet_setting")
    public int duetSetting;

    @SerializedName("dx_upgraded")
    public int dxUpgradedType;

    @SerializedName("dx_visible_set_permission")
    public int dxVisibleSetPermission;

    @SerializedName("dynamic_cover")
    public UserAwemeCover dynamicCover;

    @SerializedName("dynamic_display_frequency")
    public int dynamicDisplayFrequency;

    @SerializedName("cover_jump_url")
    public String eCoverJumpUrl;
    public String ecSchemaBusiness;
    public String ecSchemaEvent;

    @SerializedName("ecom_entrance_schema")
    public String ecomEntranceSchema;

    @SerializedName("ecom_im_schema")
    public String ecomImSchema;

    @SerializedName("education")
    public int education;

    @SerializedName("effect_detail")
    public EffectArtistDetail effectArtistDetail;

    @SerializedName("elfemoji_status")
    public int elfEmojiStatus;

    @SerializedName("email")
    public String email;

    @SerializedName("emotional_friends_count")
    public int emotionalFriendsCount;

    @SerializedName("enable_ai_clone")
    public int enableAiClone;

    @SerializedName("can_modify_hometown_info")
    public boolean enableChangeHometown;

    @SerializedName("enable_comment_protection_mode")
    public int enableCommentProtectionModeSetting;

    @SerializedName("enable_inner_live")
    public boolean enableInnerLive;

    @SerializedName("enable_wish")
    public boolean enableWish;

    @SerializedName("endorsement_info_list")
    public List<EndorsementInfo> endorsementInfoList;

    @SerializedName("enroll_year")
    public String enrollYear;

    @SerializedName("ent_show_info")
    public EntShowProfile entShowProfile;

    @SerializedName("enterprise_user_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public EnterpriseUserInfo enterpriseUserInfo;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("familiar_confidence")
    public int familiarConfidence;

    @SerializedName("familiar_visitor_user")
    public List<SimpleUserStruct> familiarVisitorUser;

    @SerializedName("mplatform_followers_count")
    public int fansCount;

    @SerializedName("mplatform_followers_count_str")
    public String fansCountStr;

    @SerializedName("fast_comment_texts")
    public FastComments fastComments;

    @SerializedName("favorite_on_item_permission")
    public int favoriteOnItemPermission;

    @SerializedName("favoriting_count")
    public int favoritingCount;

    @SerializedName("fb_expire_time")
    public long fbExpireTime;

    @SerializedName("follow_button_type")
    public int followButtonType;

    @SerializedName("follow_list_information_struct")
    public FollowListInformationStruct followListInfoStruct;

    @SerializedName("follow_list_shop_url")
    public String followListShopUrl;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follow_status_err_code")
    public int followStatusErrCode;

    @SerializedName("follow_verify_status")
    public int followVerifyStatus;

    @SerializedName("follower_count")
    public int followerCount;

    @SerializedName("follower_count_str")
    public String followerCountStr;

    @SerializedName("followers_detail")
    public List<FollowerDetail> followerDetailList;

    @SerializedName("follower_list_secondary_information_struct")
    public List<FollowerListSecondaryInformationStruct> followerListSecondaryInfoStruct;

    @SerializedName("follower_request_status")
    public int followerReqStatus;

    @SerializedName("follower_status")
    public int followerStatus;

    @SerializedName("following_count")
    public int followingCount;

    @SerializedName("following_list_entrance_info")
    public FollowingListEntranceInfoStruct followingListEntranceInfoStruct;

    @SerializedName("following_list_secondary_information_struct")
    public FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct;

    @SerializedName("force_private_account")
    public boolean forcePrivateAccount;

    @SerializedName("format_data")
    public String formatData;
    public boolean formatDataHasParsed;

    @SerializedName("friend_count")
    public int friendCount;

    @SerializedName("friend_recommend_cnt")
    public int friendRecommendCnt;

    @SerializedName("gender")
    public int gender;

    @SerializedName("geofencing")
    public List<String> geofencing;

    @SerializedName("google_account")
    public String googleAccount;

    @SerializedName("group_ability")
    public Map<String, String> groupShowConfig;

    @SerializedName("has_email")
    public boolean hasEmail;

    @SerializedName("ever_over_1k_follower")
    public boolean hasEverOver1KFans;

    @SerializedName("has_facebook_token")
    public boolean hasFacebookToken;

    @SerializedName("has_activity_medal")
    public boolean hasMedal;

    @SerializedName("has_membership")
    public boolean hasMemberShip;

    @SerializedName("has_orders")
    public boolean hasOrders;

    @SerializedName("has_story")
    public boolean hasStory;

    @SerializedName("has_subscription")
    public boolean hasSubscription;

    @SerializedName("has_twitter_token")
    public boolean hasTwitterToken;

    @SerializedName("has_unread_story")
    public Boolean hasUnreadStory;

    @SerializedName("has_virtual_avatar")
    public boolean hasVirtualAvatar;

    @SerializedName("has_youtube_token")
    public boolean hasYoutubeToken;

    @SerializedName("heat_flow_info")
    public HeatFlowInfo heatFlowInfo;

    @SerializedName("help_desk_info")
    public HelpDeskInfo helpDeskInfo;

    @SerializedName("hide_location")
    public boolean hideCity;

    @SerializedName("hide_following_follower_list")
    public int hideFollowingFollowerList;

    @SerializedName("hide_rec_follow_button")
    public boolean hideRecFollowButton;

    @SerializedName("hide_request_update")
    public int hideRequestUpdate;

    @SerializedName("hide_search")
    public boolean hideSearch;

    @SerializedName("hide_shoot_button")
    public boolean hideShootButton;

    @SerializedName("hide_total_favorited")
    public int hideTotalFavorited;

    @SerializedName("risk_notice_info")
    public HintBar hintBar;

    @SerializedName("homepage_bottom_toast")
    public List<HomePageBottomToast> homepageBottomToast;

    @SerializedName("hometown_fellowship")
    public String hometownFellowship;

    @SerializedName("hometown")
    public HometownStruct hometownStruct;

    @SerializedName("hometown_visible")
    public int hometownVisible;

    @SerializedName("honor_info")
    public HonorStruct honorStruct;

    @SerializedName("identity_labels")
    public List<IdentityTagInfo> identityTagList;

    @SerializedName("im_bubble_exp")
    public long imBubbleExp;

    @SerializedName("im_bubble_id")
    public long imBubbleId;

    @SerializedName("im_bubble_source")
    public int imBubbleSource;

    @SerializedName("im_button_text")
    public String imButtonText;

    @SerializedName("im_examination_info")
    public String imExaminationList;

    @SerializedName("im_to_pigeon_info")
    public ImToPigeonInfoStruct imToPigeonInfo;

    @SerializedName("image_send_exempt")
    public boolean imageExempt;

    @SerializedName("infringement_report_remind_info")
    public InfringementReportRemindInfo infringementReportRemindInfo;

    @SerializedName("inner_live_type")
    public String innerLiveType;

    @SerializedName("ins_id")
    public String insId;

    @SerializedName("interest_group_label")
    public String interestGroupLabel;

    @SerializedName("interest_group_status")
    public int interestGroupUserStatus;

    @SerializedName("interest_tags")
    public List<InterestTag> interestTags;

    @SerializedName("ip_location")
    public String ipLocation;

    @SerializedName("is_activity_user")
    public boolean isActivityUser;

    @SerializedName("is_ad_fake")
    public boolean isAdFake;

    @SerializedName("avatar_auditing")
    public boolean isAvatarAuditing;

    @SerializedName("is_ban")
    public Boolean isBaned;

    @SerializedName("is_binded_weibo")
    public boolean isBindedWeibo;

    @SerializedName("is_block")
    public boolean isBlock;

    @SerializedName("is_blocked")
    public boolean isBlocked;

    @SerializedName("is_blocked_v2")
    public Boolean isBlockedV2;

    @SerializedName("is_blocking_v2")
    public Boolean isBlockingV2;

    @SerializedName("is_cache")
    public boolean isCache;

    @SerializedName("has_card_edit_page_entrance")
    public int isCardEditPageEnable;

    @SerializedName("is_clonex_special_allow_user")
    public boolean isClonexSpecialAllowUser;

    @SerializedName("is_cf")
    public int isCloseFriend;

    @SerializedName("content_language_already_popup")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int isContentLanguageDialogShown;

    @SerializedName("has_insights")
    public boolean isCreater;

    @SerializedName("is_discipline_member")
    public boolean isDisciplineMember;

    @SerializedName("is_dou_manager")
    public boolean isDouManager;

    @SerializedName("is_ecom_shop_guide")
    public boolean isEcomShopGuide;

    @SerializedName("is_effect_artist")
    public boolean isEffectArtist;

    @SerializedName("is_email_verified")
    public boolean isEmailVerified;
    public boolean isFamiliar;

    @SerializedName("is_fans_tool_basic_mode")
    public int isFansToolBasicMode;

    @SerializedName("is_flowcard_member")
    public boolean isFlowcardMember;

    @SerializedName("follow_as_subscription")
    public int isFollowAsSubscription;

    @SerializedName("is_minor")
    public boolean isMinor;

    @SerializedName("is_mirror")
    public Boolean isMirror;

    @SerializedName("is_mix_user")
    public boolean isMixUser;
    public boolean isNewRecommend;

    @SerializedName("is_not_show")
    public boolean isNotShow;

    @SerializedName("douplus_old_user")
    public boolean isOldDouplusUser;

    @SerializedName("is_im_oversea_user")
    public int isOverSeaUser;

    @SerializedName("is_phone_binded")
    public boolean isPhoneBinded;

    @SerializedName("is_pro_account")
    public boolean isProAccount;

    @SerializedName("profile_is_digged")
    public boolean isProfileDigged;

    @SerializedName("is_risk_comment_user")
    public boolean isRiskCommentUser;

    @SerializedName("is_series_user")
    public Boolean isSeriesUser;

    @SerializedName("is_sharing_profile_user")
    public int isSharingProfileUser;

    @SerializedName("is_show_fans_lucky_draw")
    public int isShowFansLuckyDraw;

    @SerializedName("is_star")
    public boolean isStar;

    @SerializedName("is_subscribe_member")
    public Boolean isSubscribeMember;

    @SerializedName("im_subscription_publisher")
    public int isSubscriptionPublisher;

    @SerializedName("sync_to_toutiao")
    public int isSyncToutiao;

    @SerializedName("is_teen_user")
    public boolean isTeenUser;

    @SerializedName("is_top")
    public boolean isTop;

    @SerializedName("is_verified")
    public Boolean isVerified;

    @SerializedName("is_yumme_follow")
    public boolean isYummeFollow;

    @SerializedName("iso_country_code")
    public String isoCountryCode;

    @SerializedName("job_information")
    public JobInformation jobInformation;

    @SerializedName("language")
    public String language;

    @SerializedName("last_active_time")
    public long lastActiveTime;

    @SerializedName("latest_order_time")
    public Long latestOrderTime;

    @SerializedName("new_story_cover")
    public List<UrlModel> latestStoryCover;

    @SerializedName("life_commerce")
    public LifeCommerceStruct lifeCommerce;

    @SerializedName("is_life_style")
    public boolean lifeStyle;

    @SerializedName("link_item_list")
    public List<LinkAreaInfo> linkAreaInfoList;

    @SerializedName("live_agreement")
    public int liveAgreement;

    @SerializedName("live_agreement_time")
    public Integer liveAgreementTime;

    @SerializedName("anchor_info")
    public LiveAnchorInfo liveAnchorInfo;

    @SerializedName("live_card_type")
    public String liveCardType;

    @SerializedName("live_commerce")
    public boolean liveCommerce;

    @SerializedName("live_high_value")
    public int liveHighValue;

    @SerializedName("live_status")
    public long liveStatus;

    @SerializedName("local_ads_user_entry")
    public int localAdsUserEntry;

    @SerializedName("local_ads_user_identity")
    public int localAdsUserIdentity;

    @SerializedName("local_ads_user_tag")
    public boolean localAdsUserTag;

    @SerializedName("login_platform")
    public int loginPlatform;

    @SerializedName("lvideo_profile")
    public LongVideoStruct longVideoStruct;
    public int mAtType;

    @SerializedName("authentication_info")
    public AuthenticationInfo mAuthenticationInfo;

    @SerializedName("general_permission")
    public GeneralPermission mGeneralPermission;

    @SerializedName("hot_list")
    public HotListStruct mHotListStruct;

    @SerializedName("is_gov_media_vip")
    public boolean mIsGovMediaVip;
    public HashMap<String, String> mMobParams;
    public RecLargeCardUserExtra mRecLargeCardUserExtra;
    public boolean mRoomDataResolved;
    public RoomData mRoomDataStruct;

    @SerializedName("show_recommend_user_card")
    public boolean mShowRecommendUserCard;

    @SerializedName("user_emotion_profile")
    public UserEmotionProfile mUserEmotionProfile;

    @SerializedName("mate_add_permission")
    public int mateAddPermission;

    @SerializedName("mate_count")
    public int mateCount;

    @SerializedName("mate_relation")
    public MateRelationStructData mateRelation;

    @SerializedName("max_follower_count")
    public int maxFansCount;

    @SerializedName("max_aweme_follower_count")
    public int maxFollowerCount;

    @SerializedName("mcn_name")
    public String mcnName;

    @SerializedName("media_comment_count")
    public int mediaCommentCount;

    @SerializedName("minor_aweme_count")
    public int minorAwemeCount;

    @SerializedName("minor_block_status")
    public int minorBlockStatus;

    @SerializedName("minor_head_audit_status")
    public int minorHeadAuditStatus;

    @SerializedName("minor_mode")
    public boolean minorMode;

    @SerializedName("minor_search_tag")
    public Boolean minorSearchTag;

    @SerializedName("minor_subscribe_status")
    public int minorSubscribeStatus;

    @SerializedName("minor_subscribed_count")
    public int minorSubscribedCount;

    @SerializedName("minor_subscribing_count")
    public int minorSubscribingCount;

    @SerializedName("minor_verify")
    public TeenAuthorVerify minorVerify;

    @SerializedName("mix_count")
    public int mixCount;

    @SerializedName("mix_create_permission")
    public int mixCreatePermission;

    @SerializedName("mkey")
    public String mkey;

    @SerializedName("enable_mobile_search_setting")
    public boolean mobileSearchVisible;

    @SerializedName("module_diff_conf")
    public ModuleDiffConf moduleDiffConf;

    @SerializedName("moment_tab_count")
    public int momentTabCount;

    @SerializedName("avatar_mask_medium")
    public UrlModel mosaicAvatar;

    @SerializedName("music_compliance_account")
    public int musicComplianceAccount;

    @SerializedName("name_field")
    public String nameField;

    @SerializedName("need_addr_card")
    public boolean needAddrCard;

    @SerializedName("need_points")
    public List<NeedPointStruct> needPoints;

    @SerializedName("need_private_aweme_count")
    public int needPrivateAwemeCount;

    @SerializedName("need_recommend")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int needRecommend;
    public transient boolean needShowContactName;

    @SerializedName("negative_social_user_type")
    public int negativeSocialUserType;

    @SerializedName("negative_tag")
    public int negativeTag;

    @SerializedName("neiguang_shield")
    public int neiguangShield;

    @SerializedName("awemehts_greet_info")
    public String newAwemeHtsGreetInfo;

    @SerializedName("new_awemehts_greet_count")
    public int newAwemehtsGreetCount;

    @SerializedName("new_friend_count")
    public int newFriendCount;

    @SerializedName("new_friend_type")
    public int newFriendType;

    @SerializedName("new_visitor_count")
    public int newVisitorCount;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("nickname_update_reminder")
    public boolean nicknameUpdateReminder;

    @SerializedName("no_recommend_user")
    public boolean noRecommendUser;

    @SerializedName("normal_top_comment_permission")
    public int normalTopCommentPermission;

    @SerializedName("not_seen_item_id_list")
    public List<Long> notSeenItemIdList;

    @SerializedName("not_seen_item_id_list_v2")
    public List<String> notSeenItemIdListV2;

    @SerializedName("not_show_base_tag")
    public boolean notShowBaseTag;

    @SerializedName("notify_private_account")
    public int notifyPrivateAccount;
    public FormatData nowFormatData;

    @SerializedName("now_icon")
    public int nowIcon;

    @SerializedName("offline_info_list")
    public List<OfflineInfo> offlineInfoList;

    @SerializedName("online_status")
    public int onlineStatus;

    @SerializedName("open_insight_time")
    public Long openInsightTime;

    @SerializedName("original_musician")
    public OriginalMusician originalMusician;

    @SerializedName("personal_tag_list")
    public List<PersonalTagStruct> personalTagList;

    @SerializedName("pigeon_daren_status")
    public String pigeonDarenStatus;

    @SerializedName("pigeon_daren_warn_tag")
    public String pigeonDarenWarnTag;

    @SerializedName("platform_sync_info")
    public List<PlatformInfo> platformInfos;

    @SerializedName("play_count")
    public long playCount;

    @SerializedName("post_default_download_setting")
    public boolean postDefaultDownloadSetting;

    @SerializedName("post_filter_info")
    public PostFilterInfo postFilterInfo;

    @SerializedName("pr_exempt")
    public Integer prExempt;

    @SerializedName("prevent_download")
    public boolean preventDownload;

    @SerializedName("private_account_review_reminder")
    public boolean privateAccountReviewReminder;

    @SerializedName("private_aweme_count")
    public int privateAwemeCount;

    @SerializedName("private_combine")
    public int privateCombine;

    @SerializedName("private_relation_list")
    public List<PrivateRelationStruct> privateRelationList;

    @SerializedName("pro_account_tcm_red_dot")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int proAccountTcmRedDot;

    @SerializedName("profile_completion")
    public float profileCompletion;

    @SerializedName("profile_component_disabled")
    public List<String> profileComponentDisabled;

    @SerializedName("component_info")
    public ProfileComponentInfo profileComponentInfo;

    @SerializedName("show_mate_list_entry")
    public int profileFriendsEntranceType;

    @SerializedName("profile_info")
    public ProfileInfoStruct profileInfoStruct;

    @SerializedName("profile_mob_params")
    public List<ProfileMobBean> profileMobParams;

    @SerializedName("new_follower_notice")
    public ProfileNewFollowerNotice profileNewFollowerNotice;

    @SerializedName("profile_notice_frequency")
    public int profileNoticeFrequency;

    @SerializedName("profile_pv")
    public long profilePv;

    @SerializedName("profile_rank_label")
    public ProfileRankLabel profileRankLabel;

    @SerializedName("profile_remind")
    public ProfileRemindInfo profileRemindInfo;

    @SerializedName("role_id")
    public String profileRoleId;

    @SerializedName("profile_story")
    public ProfileStoryStruct profileStoryStruct;

    @SerializedName("profile_tab_info")
    public ProfileTabInfoStruct profileTabInfoStruct;

    @SerializedName("profile_upstair_shop_entrance")
    public ProfileUpstairsShopEntrance profileUpstairsShopEntrance;

    @SerializedName("province")
    public String province;

    @SerializedName("public_collects_count")
    public int publicCollectsCount;

    @SerializedName("publish_landing_tab")
    @PublishLandingTab
    public int publishLandingTab;

    @SerializedName("punish_remind_info")
    public PublishRemindInfo publishRemindInfo;

    @SerializedName("publish_tips_move_up")
    public int publishTipsMoveUp;

    @SerializedName("quick_shop_info")
    public QuickShopInfo quickShopInfo;

    @SerializedName("r_fans_group_info")
    public RFansGroupInfo rFansGroupInfo;

    @SerializedName("reach_module_label_order")
    public Integer reachModuleLabelOrder;

    @SerializedName("react_setting")
    public Integer reactSetting;

    @SerializedName("im_realname_rebind")
    public int realNameRebind;

    @SerializedName("recommend_mix_count")
    public int recMixCount;

    @SerializedName("rec_type")
    public String recType;

    @SerializedName("rec_user_recall_type")
    public String recUserRecallType;

    @SerializedName("rec_age_stage")
    @UserAgeStageByRecommend
    public int recommendAgeStage;

    @SerializedName("item_list")
    public List<RecommendAwemeItem> recommendAwemeItems;

    @SerializedName("recommend_icon_type")
    public int recommendIconType;

    @SerializedName("recommend_reason")
    public String recommendReason;

    @SerializedName("recommend_reason_data")
    public RecommendReasonData recommendReasonData;

    @SerializedName("recommend_reason_relation")
    public String recommendReasonRelation;

    @SerializedName("recommend_score")
    public double recommendScore;

    @SerializedName("recommend_template")
    public RecommendTemplateStruct recommendTemplate;

    @SerializedName("profile_record_params")
    public String recordEnterPersonalPageParams;

    @SerializedName("reflow_page_gid")
    public Long reflowPageGid;

    @SerializedName("reflow_page_uid")
    public Long reflowPageUid;

    @SerializedName("region")
    public String region;

    @SerializedName("register_from")
    public String registerFrom;

    @SerializedName("registerStatus")
    public int registerStatus;

    @SerializedName("register_time")
    public long registerTime;
    public RelationClientStruct relationClientStruct;

    @SerializedName("relation_label")
    public String relationLabel;

    @SerializedName("relation_reason_extra")
    public RelationReasonExtraStruct relationReasonExtraStruct;

    @SerializedName("relation_ship")
    public String relationShip;

    @SerializedName("relation_tab_order_enum")
    public int relationTabOrder;

    @SerializedName("relative_users")
    public List<RelationLabelUser> relativeUserInfos;

    @SerializedName("remark_name")
    public String remarkName;

    @SerializedName("repined_count_strategy")
    public int repinedCountStrategy;

    @SerializedName("forward_count")
    public int repostCount;
    public String reqLogId;

    @SerializedName("rid")
    public String requestId;

    @SerializedName("risk_notice_text")
    public String riskNoticeText;

    @SerializedName("im_primary_role_id")
    public long roleId;

    @SerializedName("im_role_ids")
    public List<Long> roleIds;

    @SerializedName("role_tag")
    public String roleTag;
    public volatile transient IRoom room;

    @SerializedName("room_cover")
    public UrlModel roomCover;

    @SerializedName("room_data")
    public String roomData;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("room_id_str")
    public String roomIdStr;
    public transient boolean roomIsManualSet;
    public Boolean roomParsed;

    @SerializedName("room_type_tag")
    public String roomTypeTag;

    @SerializedName("school_auth")
    public int schoolAuth;

    @SerializedName("school_authed_type")
    public int schoolAuthedType;

    @SerializedName("school_category")
    public long schoolCategory;

    @SerializedName("school_id")
    public String schoolId;

    @SerializedName("school_visible")
    public int schoolInfoShowRange;

    @SerializedName("school_name")
    public String schoolName;

    @SerializedName("school_poi_id")
    public String schoolPoiId;

    @SerializedName("school_reverse")
    public boolean schoolReverse;

    @SerializedName("school_type")
    public int schoolType;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public int secret;

    @SerializedName("select_data_centor_permission")
    public int selectDataCentorPermission;

    @SerializedName("series_count")
    public int seriesCount;

    @SerializedName("server_feature_for_client_ai")
    public String serverFeatureForClientAi;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("share_qrcode_uri")
    public String shareQrcodeUri;

    @SerializedName("shield_comment_notice")
    public int shieldCommentNotice;

    @SerializedName("shield_digg_notice")
    public int shieldDiggNotice;

    @SerializedName("shield_follow_notice")
    public int shieldFollowNotice;

    @SerializedName("shop_micro_app")
    public String shopMicroApp;

    @SerializedName("short_id")
    public String shortId;

    @SerializedName("show_mentioned_settings")
    public Boolean shouldShowMentionSettingsEntrance;

    @SerializedName("should_write_impr")
    public boolean shouldWriteImpr;

    @SerializedName("show_artist_playlist")
    public int showArtistPlaylist;

    @SerializedName("show_avatar_decoration_entrance")
    public boolean showAvatarDecorationEntrance;

    @SerializedName("show_effect_list")
    public boolean showEffectList;

    @SerializedName("show_empty_profile")
    public boolean showEmptyProfile;

    @SerializedName("show_favorite_list")
    public boolean showFavoriteList;

    @SerializedName("show_favorite_list_on_item")
    public boolean showFavoriteListOnItem;

    @SerializedName("show_following_follower_banner")
    public int showFollowFansBanner;

    @SerializedName("show_gender_strategy")
    public int showGenderStrategy;

    @SerializedName("show_image_bubble")
    public boolean showImageBubble;

    @SerializedName("show_local_rec_logo")
    public boolean showLocalRecLogo;

    @SerializedName("show_located_banner")
    public int showLocatedBanner;

    @SerializedName("message_chat_entry")
    public boolean showMessageButton;

    @SerializedName("show_musician_card")
    public int showMusicianCard;

    @SerializedName("show_musician_card_in_sidebar")
    public Integer showMusicianCardInSidebar;

    @SerializedName("show_nearby_active")
    public boolean showNearbyActive;

    @SerializedName("show_privacy_banner")
    public int showPrivacyBanner;

    @SerializedName("show_relation_banner")
    public int showRelationBanner;

    @SerializedName("show_secret_banner")
    public int showSecretBanner;

    @SerializedName("show_special_follow_button")
    public int showSpecialFollowButton;

    @SerializedName("show_subscription")
    public boolean showSubscription;

    @SerializedName("show_tel_book_banner")
    public int showTelBookBanner;

    @SerializedName("show_user_ban_dialog")
    public boolean showUserBanDialog;

    @SerializedName("signature")
    public String signature;

    @SerializedName("signature_display_lines")
    public Integer signatureDisplayLines;

    @SerializedName("signature_extra")
    public List<TextExtraStruct> signatureExtraList;

    @SerializedName("signature_language")
    public String signatureLanguage;
    public volatile transient Object slimRoom;

    @SerializedName("social_negative_user")
    public int socialNegativeUser;

    @SerializedName("social_real_relation_type")
    public int socialRealRelationType;

    @SerializedName("special_follow_status")
    public int specialFollowStatus;

    @SerializedName("special_lock")
    public Integer specialLock;

    @SerializedName("special_people_labels")
    public List<String> specialPeopleLabels;

    @SerializedName("special_state_info")
    public UserSpecialStateStruct specialStateInfo;

    @SerializedName("sprint_support_user_info")
    public HotSearchSprintStruct sprintSupportUserInfo;

    @SerializedName("star_activity_entrance")
    public StarActivityEntrance starActivityEntrance;

    @SerializedName("star_billboard_info")
    public StarBillBoardInfoStruct starBillboardInfo;

    @SerializedName("star_billboard_rank")
    public int starBillboardRank;

    @SerializedName("star_use_new_download")
    public boolean starUseNewDownload;

    @SerializedName("status")
    public Integer status;

    @SerializedName("stitch_setting")
    public Integer stitchSetting;

    @SerializedName("life_story_block")
    public StoryBlockInfo storyBlockInfo;

    @SerializedName("story_count")
    public int storyCount;

    @SerializedName("story_expired_guide")
    @JsonAdapter(IntAsBooleanAdapter.class)
    public boolean storyExpiredGuide;

    @SerializedName("story_open")
    public boolean storyOpen;

    @SerializedName("story_subtab_version")
    public int storySubtabVersion;

    @SerializedName("dormer_group")
    public StorySunRoofStruct storySunRoofStruct;

    @SerializedName("story_tab_empty")
    public boolean storyTabEmpty;

    @SerializedName("story_tab_hint")
    public int storyTabHint;

    @SerializedName("sub_tag")
    public SubTag subTag;

    @SerializedName("tab_settings")
    public TabSetting tabSetting;

    @SerializedName("profile_tab_type")
    public int tabType;

    @SerializedName("task_token")
    public String taskToken;

    @SerializedName("minor_collection_count")
    public int teenCollectionCount;

    @SerializedName("template_count")
    public int templateCount;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @SerializedName("theme_colors")
    public ThemeColors themeColors;

    @SerializedName("third_name")
    public String thirdName;

    @SerializedName("top_follow_unread")
    public TopFollowUnreadStruct topFollowUnreadStruct;

    @SerializedName("total_favorited")
    public long totalFavorited;

    @SerializedName("total_favorited_correction_threshold")
    public int totalFavoritedCorrectionThreshold;

    @SerializedName("total_favorited_new")
    public long totalFavoritedNew;

    @SerializedName("total_favorited_str")
    public String totalFavoritedStr;

    @SerializedName("tw_expire_time")
    public long twExpireTime;

    @SerializedName("twitter_id")
    public String twitterId;

    @SerializedName("twitter_name")
    public String twitterName;

    @SerializedName("type_label")
    public List<Long> typeLabels;

    @SerializedName("ug_follow_guide")
    public FollowGuideStruct ugFollowGuide;

    @SerializedName("uid")
    public String uid;

    @SerializedName("video_unread_info")
    public UnReadVideoInfo unReadVideoInfo;

    @SerializedName("unique_id")
    public String uniqueId;

    @SerializedName("unique_id_update_reminder")
    public boolean uniqueIdUpdateReminder;

    @SerializedName("unique_id_modify_time")
    public long unique_id_modify_time;
    public transient String updateUserFrom;

    @SerializedName("urge_detail")
    public UrgeStruct urgeDetail;

    @SerializedName("user_rip_entry")
    public UserRipEntryStruct useRipEntry;

    @SerializedName("author_admire_info")
    public UserAdmireInfo userAdmireInfo;

    @SerializedName("user_age")
    public Integer userAge;

    @SerializedName("user_canceled")
    public boolean userCancelled;

    @SerializedName("user_center_adjustment")
    public UserCenterAdjustment userCenterAdjustment;

    @SerializedName("user_deleted")
    public boolean userDeleted;
    public transient String userDisplayName;

    @SerializedName("user_had_local_ads")
    public boolean userHadLocalAds;

    @SerializedName("pay_grade")
    public UserHonor userHonor;

    @SerializedName("user_mode")
    public int userMode;

    @SerializedName("user_not_see")
    public int userNotSee;

    @SerializedName("user_not_show")
    public int userNotShow;

    @SerializedName("user_period")
    public int userPeriod;
    public Map<String, UserPermissionStruct> userPermission;

    @SerializedName("user_permissions")
    public List<UserPermissionStruct> userPermissionStructList;

    @SerializedName("official_cooperation")
    public UserProfileCooperationStruct userProfileCooperationStruct;

    @SerializedName("profile_show")
    public UserProfileShowStruct userProfileShowStruct;

    @SerializedName("user_profile_weight")
    public Map<String, Integer> userProfileWeight;

    @SerializedName("user_rate")
    public int userRate;

    @SerializedName("user_rate_remind_info")
    public UserRateRemindInfo userRateRemindInfo;

    @SerializedName("user_select_extra")
    public UserSelectExtraStruct userSelectExtra;

    @SerializedName("user_story_count")
    public int userStoryCount;

    @SerializedName("user_tag")
    public UserTag userTag;

    @SerializedName("data_label_list")
    public List<UserTagInfo> userTagInfoList;

    @SerializedName("user_type")
    public int userType;

    @SerializedName("user_virtual_character")
    public UserVirtualCharacterStruct userVirtualCharacter;

    @SerializedName("user_virtual_emotion")
    public UserVirtualEmotionStruct userVirtualEmotion;

    @SerializedName("user_wish")
    public Integer userWish;
    public transient Map<String, Object> valueContainer;

    @SerializedName("vcd_schema_url")
    public String vcdSchemaUrl;

    @SerializedName("verification_badge_type")
    public int verificationBadgeType;

    @SerializedName("verification_type")
    public int verificationType;

    @SerializedName("verify_info")
    public String verifyInfo;

    @SerializedName(alternate = {"live_verify"}, value = "realname_verify_status")
    public int verifyStatus;

    @SerializedName("video_cover")
    public VideoCover videoCover;

    @SerializedName("video_icon_virtual_URI")
    public String videoIconVirtualUri;

    @SerializedName("vs_personal")
    public VSStruct vsPersonal;

    @SerializedName("vxe_tag")
    public int vxeTag;

    @SerializedName("watch_status")
    @JsonAdapter(IntAsBooleanAdapter.class)
    public boolean watchStatus;

    @SerializedName("webcast_sp_info")
    public WebcastSpInfo webcastSpInfo;

    @SerializedName("weibo_name")
    public String weiboNickname;

    @SerializedName("weibo_schema")
    public String weiboSchema;

    @SerializedName("weibo_url")
    public String weiboUrl;

    @SerializedName("weibo_verify")
    public String weiboVerify;

    @SerializedName("white_cover_url")
    public List<UrlModel> whiteCoverUrl;

    @SerializedName("with_commerce_enterprise_tab_entry")
    public boolean withCommerceEnterpriseTabEntry;

    @SerializedName("with_commerce_entry")
    public boolean withCommerceEntry;

    @SerializedName("with_commerce_newbie_task")
    public boolean withCommerceNewbieTask;

    @SerializedName("with_dou_entry")
    public boolean withDouEntry;

    @SerializedName("with_douplus_entry")
    public boolean withDouplusEntry;

    @SerializedName("with_ecp_entry")
    public int withEcpEntry;

    @SerializedName("with_fusion_shop_entry")
    public boolean withFusionShopEntry;

    @SerializedName("with_item_commerce_entry")
    public boolean withItemCommerceEntry;

    @SerializedName("with_luban_entry")
    public boolean withLubanEntry;

    @SerializedName("with_new_goods")
    public boolean withNewGoods;

    @SerializedName("with_shop_entry")
    public boolean withShopEntry;

    @SerializedName("with_star_atlas_entry")
    public boolean withStarAtlasEntry;

    @SerializedName("with_stick_entry")
    public Boolean withStickEntry;

    @SerializedName("wx_tag")
    public int wxTag;

    @SerializedName("xg_user_id")
    public long xgUserId;

    @SerializedName("xmas_unlock_count")
    public int xmasUnlockCount;

    @SerializedName("youtube_last_refresh_time")
    public long youTubeLastRefreshTime;

    @SerializedName("youtube_refresh_token")
    public String youTubeRefreshToken;

    @SerializedName("youtube_channel_id")
    public String youtubeChannelId;

    @SerializedName("youtube_channel_title")
    public String youtubeChannelTitle;

    @SerializedName("youtube_expire_time")
    public long youtubeExpireTime;

    @SerializedName("yumme_statistics_info")
    public YummeUserStatisticsStruct yummeStatisticsInfo;

    @SerializedName("zero_post_user_task")
    public ZeroPostUserTask zeroPostUserTask;
    public static final Parcelable.Creator<User> CREATOR = new C445510HSg(User.class);
    public static final ProtoAdapter<User> ADAPTER = new ProtobufUserStructV2Adapter();

    public interface AccountType {
    }

    public interface FollowLabelType {
    }

    public interface ProfileTabType {
        public static final int DYNAMIC = 1;
    }

    public interface ShowArtistListType {
    }

    public interface ShowPrivateTabType {
    }

    /* loaded from: classes54.dex */
    public interface VerificationType {
    }

    public interface VerifyStatus {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uid);
        parcel.writeString(this.secUid);
        parcel.writeParcelable(this.mAuthenticationInfo, i);
        parcel.writeInt(this.profileFriendsEntranceType);
        parcel.writeInt(this.relationTabOrder);
        parcel.writeParcelable(this.followingListSecondaryInfoStruct, i);
        parcel.writeTypedList(this.followerListSecondaryInfoStruct);
        parcel.writeParcelable(this.followListInfoStruct, i);
        parcel.writeString(this.followListShopUrl);
        parcel.writeParcelable(this.followingListEntranceInfoStruct, i);
        parcel.writeByte(this.mShowRecommendUserCard ? (byte) 1 : (byte) 0);
        parcel.writeString(this.contactName);
        parcel.writeInt(this.vxeTag);
        parcel.writeByte(this.nicknameUpdateReminder ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.avatarUpdateReminder ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAvatarAuditing ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.nowIcon);
        parcel.writeByte(this.uniqueIdUpdateReminder ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableSetRemarkName ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.favoriteOnItemPermission);
        parcel.writeMap(this.userProfileWeight);
        parcel.writeInt(this.dynamicDisplayFrequency);
        parcel.writeInt(this.bannerDisplayFrequency);
        parcel.writeInt(this.profileNoticeFrequency);
        parcel.writeByte(this.withCommerceEnterpriseTabEntry ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.liveAnchorInfo, i);
        parcel.writeString(this.ecomEntranceSchema);
        parcel.writeParcelable(this.topFollowUnreadStruct, i);
        parcel.writeString(this.anchorScheduleGuideTxt);
        parcel.writeByte(this.isDouManager ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRiskCommentUser ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commentInputGuide);
        parcel.writeParcelable(this.helpDeskInfo, i);
        parcel.writeParcelable(this.commerceUserInfo, i);
        parcel.writeString(this.shortId);
        parcel.writeParcelable(this.relationReasonExtraStruct, i);
        parcel.writeString(this.nickname);
        parcel.writeByte(this.showNearbyActive ? (byte) 1 : (byte) 0);
        parcel.writeString(this.remarkName);
        parcel.writeInt(this.gender);
        parcel.writeInt(this.showGenderStrategy);
        parcel.writeString(this.signature);
        parcel.writeString(this.riskNoticeText);
        parcel.writeString(this.ecSchemaBusiness);
        parcel.writeString(this.ecSchemaEvent);
        if (this.shouldShowMentionSettingsEntrance == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.shouldShowMentionSettingsEntrance.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeTypedList(this.signatureExtraList);
        parcel.writeStringList(this.specialPeopleLabels);
        parcel.writeString(this.birthday);
        parcel.writeParcelable(this.cardEntryControlsTipsInfo, i);
        parcel.writeInt(this.birthdayHideLevel);
        parcel.writeParcelable(this.avatarLarger, i);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeParcelable(this.avatarMedium, i);
        parcel.writeParcelable(this.avatarPendantLarger, i);
        parcel.writeParcelable(this.avatarPendantThumb, i);
        parcel.writeParcelable(this.avatarPendantMedium, i);
        parcel.writeString(this.avatarUrl);
        parcel.writeParcelable(this.avatarVideoUri, i);
        parcel.writeParcelable(this.mosaicAvatar, i);
        parcel.writeInt(this.allowStatus);
        parcel.writeParcelable(this.lifeCommerce, i);
        parcel.writeInt(this.followStatus);
        parcel.writeInt(this.followerStatus);
        parcel.writeString(this.relationLabel);
        parcel.writeByte(this.showMessageButton ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canShowFollowGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.relationShip);
        parcel.writeByte(this.watchStatus ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.awemeCount);
        parcel.writeInt(this.momentTabCount);
        parcel.writeInt(this.mixCreatePermission);
        parcel.writeInt(this.mixCount);
        parcel.writeInt(this.autoMixCount);
        parcel.writeInt(this.recMixCount);
        parcel.writeString(this.recommendReason);
        parcel.writeParcelable(this.relationClientStruct, i);
        parcel.writeInt(this.followVerifyStatus);
        parcel.writeString(this.pigeonDarenStatus);
        parcel.writeString(this.pigeonDarenWarnTag);
        parcel.writeInt(this.maxFansCount);
        parcel.writeByte(this.imageExempt ? (byte) 1 : (byte) 0);
        parcel.writeString(this.roleTag);
        parcel.writeInt(this.repostCount);
        parcel.writeInt(this.followingCount);
        parcel.writeInt(this.followerCount);
        parcel.writeString(this.followerCountStr);
        parcel.writeInt(this.maxFollowerCount);
        parcel.writeByte(this.hasEverOver1KFans ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.unReadVideoInfo, i);
        parcel.writeParcelable(this.storySunRoofStruct, i);
        parcel.writeInt(this.collectCount);
        parcel.writeInt(this.friendCount);
        parcel.writeInt(this.mateCount);
        parcel.writeLong(this.totalFavorited);
        parcel.writeString(this.totalFavoritedStr);
        parcel.writeInt(this.hideTotalFavorited);
        parcel.writeInt(this.favoritingCount);
        parcel.writeString(this.imButtonText);
        parcel.writeParcelable(this.imToPigeonInfo, i);
        parcel.writeInt(this.storyCount);
        parcel.writeInt(this.registerStatus);
        parcel.writeString(this.thirdName);
        parcel.writeByte(this.hideSearch ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.newAwemehtsGreetCount);
        parcel.writeString(this.newAwemeHtsGreetInfo);
        parcel.writeInt(this.isShowFansLuckyDraw);
        parcel.writeByte(this.showFavoriteListOnItem ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.verificationType);
        parcel.writeString(this.recommendReasonRelation);
        parcel.writeInt(this.displayCommonRelationType);
        parcel.writeParcelable(this.mHotListStruct, i);
        parcel.writeByte(this.canSetGeoFencing ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mAtType);
        parcel.writeInt(this.constellation);
        parcel.writeString(this.ipLocation);
        parcel.writeString(this.mcnName);
        parcel.writeString(this.city);
        parcel.writeString(this.country);
        parcel.writeString(this.province);
        parcel.writeString(this.cityName);
        parcel.writeString(this.district);
        parcel.writeParcelable(this.useRipEntry, i);
        parcel.writeTypedList(this.personalTagList);
        parcel.writeTypedList(this.endorsementInfoList);
        parcel.writeTypedList(this.userTagInfoList);
        parcel.writeByte(this.privateAccountReviewReminder ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.starBillboardInfo, i);
        parcel.writeParcelable(this.brandInfo, i);
        parcel.writeParcelable(this.dogCardInfo, i);
        parcel.writeParcelable(this.profileRankLabel, i);
        parcel.writeString(this.isoCountryCode);
        parcel.writeInt(this.showMusicianCard);
        if (this.showMusicianCardInSidebar == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showMusicianCardInSidebar.intValue());
        }
        parcel.writeTypedList(this.coverUrls);
        parcel.writeString(this.coverColour);
        parcel.writeTypedList(this.whiteCoverUrl);
        parcel.writeParcelable(this.coverInfo, i);
        parcel.writeParcelable(this.themeColors, i);
        parcel.writeString(this.weiboVerify);
        parcel.writeString(this.taskToken);
        parcel.writeInt(this.douPlusShareLocation);
        parcel.writeInt(this.education);
        parcel.writeByte(this.canModifySchoolInfo ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.schoolInfoShowRange);
        parcel.writeByte(this.hasStory ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.userStoryCount);
        if (this.hasUnreadStory == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasUnreadStory.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeTypedList(this.latestStoryCover);
        parcel.writeParcelable(this.storyBlockInfo, i);
        parcel.writeByte(this.isMixUser ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.wxTag);
        parcel.writeParcelable(this.mGeneralPermission, i);
        if (this.latestOrderTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.latestOrderTime.longValue());
        }
        parcel.writeInt(this.followButtonType);
        parcel.writeList(this.roleIds);
        parcel.writeLong(this.roleId);
        parcel.writeString(this.profileRoleId);
        parcel.writeParcelable(this.profileRemindInfo, i);
        parcel.writeLong(this.playCount);
        parcel.writeParcelable(this.vsPersonal, i);
        parcel.writeParcelable(this.longVideoStruct, i);
        parcel.writeParcelable(this.entShowProfile, i);
        parcel.writeInt(this.newFriendType);
        parcel.writeByte(this.withLubanEntry ? (byte) 1 : (byte) 0);
        parcel.writeString(this.bioUrl);
        parcel.writeString(this.bioSecureUrl);
        parcel.writeString(this.bioEmail);
        parcel.writeString(this.bioPhone);
        parcel.writeString(this.bioLocation);
        parcel.writeParcelable(this.bioPermission, i);
        parcel.writeInt(this.accountType);
        parcel.writeString(this.category);
        parcel.writeString(this.cleanFollowingTypes);
        parcel.writeParcelable(this.recommendTemplate, i);
        parcel.writeString(this.email);
        parcel.writeByte(this.isEmailVerified ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.youTubeLastRefreshTime);
        parcel.writeString(this.youTubeRefreshToken);
        parcel.writeByte(this.isActivityUser ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.privateAwemeCount);
        parcel.writeInt(this.followerReqStatus);
        parcel.writeLong(this.profilePv);
        parcel.writeFloat(this.profileCompletion);
        parcel.writeByte(this.shouldWriteImpr ? (byte) 1 : (byte) 0);
        parcel.writeString(this.recType);
        parcel.writeByte(this.showUserBanDialog ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commentServerUserData);
        parcel.writeInt(this.showSecretBanner);
        parcel.writeInt(this.countStatus);
        parcel.writeInt(this.userNotShow);
        parcel.writeInt(this.canShowGroupCardInProfile);
        parcel.writeInt(this.withEcpEntry);
        parcel.writeInt(this.userNotSee);
        parcel.writeLong(this.liveStatus);
        parcel.writeInt(this.interestGroupUserStatus);
        parcel.writeString(this.interestGroupLabel);
        parcel.writeInt(this.liveHighValue);
        parcel.writeByte(this.isCache ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.familiarVisitorUser);
        parcel.writeParcelable(this.profileComponentInfo, i);
        parcel.writeInt(this.negativeSocialUserType);
        parcel.writeInt(this.isOverSeaUser);
        parcel.writeString(this.customVerify);
        parcel.writeString(this.uniqueId);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeParcelable(this.challengeGuider, i);
        parcel.writeString(this.bindPhone);
        parcel.writeByte(this.hasEmail ? (byte) 1 : (byte) 0);
        if (this.createTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.createTime.longValue());
        }
        parcel.writeInt(this.needRecommend);
        parcel.writeByte(this.storyOpen ? (byte) 1 : (byte) 0);
        parcel.writeString(this.requestId);
        parcel.writeLong(this.roomId);
        parcel.writeString(this.roomIdStr);
        parcel.writeString(this.roomData);
        if (this.roomParsed == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.roomParsed.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.roomTypeTag);
        parcel.writeByte(this.hideShootButton ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.verifyStatus);
        parcel.writeParcelable(this.roomCover, i);
        parcel.writeLong(this.authorityStatus);
        parcel.writeParcelable(this.publishRemindInfo, i);
        if (this.isBaned == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isBaned.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.userDeleted ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showEmptyProfile ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.specialStateInfo, i);
        parcel.writeString(this.verifyInfo);
        parcel.writeByte(this.withCommerceEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withShopEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withNewGoods ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.originalMusician, i);
        parcel.writeByte(this.hasMedal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.starUseNewDownload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.enterpriseVerifyReason);
        parcel.writeTypedList(this.offlineInfoList);
        parcel.writeTypedList(this.identityTagList);
        parcel.writeParcelable(this.userProfileShowStruct, i);
        parcel.writeParcelable(this.userProfileCooperationStruct, i);
        parcel.writeByte(this.disableOperateOfflineInfo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.notShowBaseTag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.noRecommendUser ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.userPermissionStructList);
        parcel.writeMap(this.userPermission);
        parcel.writeByte(this.isAdFake ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.fansCount);
        parcel.writeString(this.fansCountStr);
        parcel.writeTypedList(this.followerDetailList);
        parcel.writeInt(this.hideRequestUpdate);
        parcel.writeByte(this.schoolReverse ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.profileComponentDisabled);
        parcel.writeInt(this.isSyncToutiao);
        parcel.writeTypedList(this.platformInfos);
        parcel.writeTypedList(this.cardEntries);
        parcel.writeParcelable(this.cardEntriesInfo, i);
        parcel.writeParcelable(this.cardEntriesInfoV3, i);
        parcel.writeTypedList(this.cardEntriesNotDisplay);
        parcel.writeInt(this.isCardEditPageEnable);
        parcel.writeList(this.cardSortPriority);
        parcel.writeInt(this.newVisitorCount);
        parcel.writeInt(this.liveAgreement);
        parcel.writeInt(this.xmasUnlockCount);
        parcel.writeByte(this.liveCommerce ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasOrders ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withFusionShopEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withCommerceNewbieTask ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withItemCommerceEntry ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.loginPlatform);
        parcel.writeByte(this.userCancelled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.cancelType);
        parcel.writeInt(this.neiguangShield);
        parcel.writeLong(this.registerTime);
        parcel.writeInt(this.userMode);
        parcel.writeParcelable(this.fastComments, i);
        parcel.writeInt(this.userPeriod);
        parcel.writeByte(this.isFlowcardMember ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.tabType);
        parcel.writeParcelable(this.profileTabInfoStruct, i);
        parcel.writeTypedList(this.profileMobParams);
        parcel.writeInt(this.repinedCountStrategy);
        parcel.writeTypedList(this.relativeUserInfos);
        parcel.writeString(this.reqLogId);
        parcel.writeString(this.accountRegion);
        parcel.writeParcelable(this.commerceInfo, i);
        parcel.writeTypedList(this.linkAreaInfoList);
        parcel.writeParcelable(this.enterpriseUserInfo, i);
        parcel.writeParcelable(this.cooperationCodeInfo, i);
        parcel.writeParcelable(this.bizAccountInfo, i);
        parcel.writeInt(this.commerceUserLevel);
        parcel.writeInt(this.dongtai_count);
        parcel.writeByte(this.isCreater ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.recommendScore);
        parcel.writeInt(this.musicComplianceAccount);
        parcel.writeByte(this.storyExpiredGuide ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.profileStoryStruct, i);
        parcel.writeInt(this.negativeTag);
        parcel.writeString(this.serverFeatureForClientAi);
        parcel.writeString(this.imExaminationList);
        parcel.writeParcelable(this.commerceBubbleStruct, i);
        parcel.writeMap(this.mMobParams);
        parcel.writeByte(this.isBlock ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isBlocked ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.userHonor, i);
        parcel.writeByte(this.isNewRecommend ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPhoneBinded ? (byte) 1 : (byte) 0);
        parcel.writeString(this.weiboNickname);
        parcel.writeByte(this.isBindedWeibo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.weiboUrl);
        parcel.writeString(this.weiboSchema);
        parcel.writeString(this.schoolName);
        parcel.writeString(this.schoolId);
        parcel.writeLong(this.schoolCategory);
        parcel.writeString(this.schoolPoiId);
        parcel.writeInt(this.schoolType);
        parcel.writeString(this.collegeName);
        parcel.writeString(this.enrollYear);
        parcel.writeInt(this.secret);
        parcel.writeParcelable(this.hometownStruct, i);
        parcel.writeByte(this.enableChangeHometown ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.hometownVisible);
        parcel.writeString(this.hometownFellowship);
        parcel.writeInt(this.contentPaidRecord);
        parcel.writeInt(this.starBillboardRank);
        parcel.writeLong(this.ageStage);
        parcel.writeInt(this.commentFilterStatus);
        parcel.writeInt(this.notifyPrivateAccount);
        parcel.writeByte(this.isMinor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.minorMode ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.age);
        if (this.userAge == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.userAge.intValue());
        }
        parcel.writeByte(this.forcePrivateAccount ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.unique_id_modify_time);
        parcel.writeByte(this.showImageBubble ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsGovMediaVip ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEffectArtist ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.effectArtistDetail, i);
        parcel.writeParcelable(this.commercePermission, i);
        parcel.writeInt(this.hideFollowingFollowerList);
        parcel.writeParcelable(this.zeroPostUserTask, i);
        parcel.writeParcelable(this.heatFlowInfo, i);
        parcel.writeInt(this.totalFavoritedCorrectionThreshold);
        parcel.writeInt(this.awemeCountCorrectionThreshold);
        parcel.writeByte(this.hideCity ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasFacebookToken ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasTwitterToken ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.fbExpireTime);
        parcel.writeLong(this.twExpireTime);
        parcel.writeByte(this.hasYoutubeToken ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.youtubeExpireTime);
        parcel.writeInt(this.shieldFollowNotice);
        parcel.writeInt(this.shieldDiggNotice);
        parcel.writeInt(this.shieldCommentNotice);
        parcel.writeString(this.twitterId);
        parcel.writeString(this.twitterName);
        parcel.writeString(this.insId);
        parcel.writeString(this.googleAccount);
        parcel.writeString(this.youtubeChannelId);
        parcel.writeString(this.youtubeChannelTitle);
        parcel.writeByte(this.isDisciplineMember ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preventDownload ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withDouEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withDouplusEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOldDouplusUser ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isStar ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.starActivityEntrance, i);
        parcel.writeByte(this.acceptPrivatePolicy ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.commentSetting);
        parcel.writeInt(this.duetSetting);
        parcel.writeInt(this.downloadSetting);
        parcel.writeString(this.region);
        parcel.writeString(this.language);
        parcel.writeInt(this.verificationBadgeType);
        parcel.writeByte(this.showSubscription ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasSubscription ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.onlineStatus);
        parcel.writeLong(this.lastActiveTime);
        parcel.writeInt(this.templateCount);
        parcel.writeInt(this.publicCollectsCount);
        parcel.writeParcelable(this.moduleDiffConf, i);
        parcel.writeByte(this.withStarAtlasEntry ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.avatarDecoration, i);
        parcel.writeByte(this.showAvatarDecorationEntrance ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.recommendAwemeItems);
        parcel.writeTypedList(this.adCoverUrl);
        parcel.writeParcelable(this.adCoverTitle, i);
        parcel.writeString(this.adOrderId);
        parcel.writeParcelable(this.honorStruct, i);
        parcel.writeString(this.signatureLanguage);
        parcel.writeByte(this.displayWvalantineActivityEntry ? (byte) 1 : (byte) 0);
        parcel.writeString(this.shopMicroApp);
        parcel.writeParcelable(this.sprintSupportUserInfo, i);
        parcel.writeTypedList(this.challengeList);
        parcel.writeParcelable(this.quickShopInfo, i);
        parcel.writeByte(this.isProAccount ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isContentLanguageDialogShown);
        parcel.writeParcelable(this.tabSetting, i);
        parcel.writeParcelable(this.awemeCover, i);
        parcel.writeParcelable(this.dynamicCover, i);
        parcel.writeByte(this.canSetVideoCover ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.profileUpstairsShopEntrance, i);
        parcel.writeString(this.registerFrom);
        parcel.writeInt(this.awemeHotsoonAuth);
        parcel.writeInt(this.awemeHotsoonAuthRelation);
        parcel.writeInt(this.userRate);
        parcel.writeParcelable(this.userRateRemindInfo, i);
        parcel.writeParcelable(this.infringementReportRemindInfo, i);
        parcel.writeParcelable(this.urgeDetail, i);
        parcel.writeByte(this.postDefaultDownloadSetting ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.needPoints);
        parcel.writeParcelable(this.videoCover, i);
        parcel.writeString(this.nameField);
        parcel.writeString(this.vcdSchemaUrl);
        parcel.writeList(this.typeLabels);
        parcel.writeTypedList(this.homepageBottomToast);
        parcel.writeByte(this.needAddrCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showEffectList ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showFavoriteList ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showArtistPlaylist);
        parcel.writeInt(this.normalTopCommentPermission);
        parcel.writeInt(this.proAccountTcmRedDot);
        parcel.writeByte(this.lifeStyle ? (byte) 1 : (byte) 0);
        if (this.isVerified == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isVerified.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.specialLock == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.specialLock.intValue());
        }
        parcel.writeParcelable(this.activity, i);
        parcel.writeStringList(this.geofencing);
        if (this.appleAccount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.appleAccount.intValue());
        }
        if (this.liveAgreementTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.liveAgreementTime.intValue());
        }
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        parcel.writeString(this.avatarUri);
        if (this.reflowPageGid == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.reflowPageGid.longValue());
        }
        if (this.reflowPageUid == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.reflowPageUid.longValue());
        }
        if (this.downloadPromptTs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.downloadPromptTs.longValue());
        }
        if (this.reactSetting == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.reactSetting.intValue());
        }
        parcel.writeString(this.videoIconVirtualUri);
        parcel.writeString(this.shareQrcodeUri);
        parcel.writeParcelable(this.douplusToast, i);
        parcel.writeString(this.cvLevel);
        if (this.creatorLevel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.creatorLevel.intValue());
        }
        if (this.isMirror == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isMirror.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.prExempt == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.prExempt.intValue());
        }
        if (this.avatarDecorationId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.avatarDecorationId.longValue());
        }
        parcel.writeParcelable(this.rFansGroupInfo, i);
        parcel.writeParcelable(this.avatar168x168, i);
        parcel.writeParcelable(this.avatar300x300, i);
        if (this.openInsightTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.openInsightTime.longValue());
        }
        if (this.withStickEntry == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.withStickEntry.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.stitchSetting == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.stitchSetting.intValue());
        }
        parcel.writeInt(this.schoolAuth);
        parcel.writeInt(this.showPrivacyBanner);
        parcel.writeInt(this.showRelationBanner);
        parcel.writeInt(this.showTelBookBanner);
        parcel.writeInt(this.showFollowFansBanner);
        parcel.writeParcelable(this.jobInformation, i);
        parcel.writeByte(this.enableWish ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showLocatedBanner);
        parcel.writeInt(this.isFollowAsSubscription);
        parcel.writeInt(this.isSubscriptionPublisher);
        parcel.writeParcelable(this.mRoomDataStruct, i);
        parcel.writeByte(this.mRoomDataResolved ? (byte) 1 : (byte) 0);
        if (this.signatureDisplayLines == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.signatureDisplayLines.intValue());
        }
        parcel.writeByte(this.isFamiliar ? (byte) 1 : (byte) 0);
        if (this.isSeriesUser == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isSeriesUser.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.seriesCount);
        parcel.writeInt(this.mediaCommentCount);
        parcel.writeInt(this.friendRecommendCnt);
        parcel.writeInt(this.recommendAgeStage);
        parcel.writeByte(this.isTop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isTeenUser ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.albumCollectionCount);
        parcel.writeInt(this.minorSubscribedCount);
        parcel.writeInt(this.minorSubscribeStatus);
        parcel.writeInt(this.minorAwemeCount);
        parcel.writeInt(this.minorSubscribingCount);
        parcel.writeInt(this.teenCollectionCount);
        parcel.writeTypedList(this.interestTags);
        parcel.writeInt(this.minorBlockStatus);
        parcel.writeInt(this.minorHeadAuditStatus);
        parcel.writeParcelable(this.minorVerify, i);
        parcel.writeParcelable(this.mUserEmotionProfile, i);
        parcel.writeInt(this.authorSourceType);
        if (this.minorSearchTag == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.minorSearchTag.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.publishLandingTab);
        parcel.writeParcelable(this.mRecLargeCardUserExtra, i);
        parcel.writeString(this.eCoverJumpUrl);
        if (this.allowShare == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.allowShare.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.ecomImSchema);
        parcel.writeParcelable(this.subTag, i);
        parcel.writeParcelable(this.userTag, i);
        parcel.writeInt(this.newFriendCount);
        parcel.writeParcelable(this.userAdmireInfo, i);
        parcel.writeInt(this.recommendIconType);
        parcel.writeByte(this.closeFollowListGuide ? (byte) 1 : (byte) 0);
        parcel.writeList(this.commonInterest);
        parcel.writeInt(this.isCloseFriend);
        parcel.writeByte(this.avatarIsDigged ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isNotShow ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.imBubbleId);
        parcel.writeInt(this.imBubbleSource);
        parcel.writeLong(this.imBubbleExp);
        parcel.writeList(this.notSeenItemIdList);
        parcel.writeStringList(this.notSeenItemIdListV2);
        parcel.writeInt(this.isFansToolBasicMode);
        parcel.writeString(this.mkey);
        if (this.isBlockingV2 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isBlockingV2.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isBlockedV2 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isBlockedV2.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.commentInputCountLimit);
        parcel.writeParcelable(this.webcastSpInfo, i);
        parcel.writeInt(this.isSharingProfileUser);
        parcel.writeInt(this.closeFriendType);
        if (this.userWish == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.userWish.intValue());
        }
        parcel.writeInt(this.realNameRebind);
        parcel.writeStringList(this.cfList);
        parcel.writeLong(this.totalFavoritedNew);
        parcel.writeByte(this.isProfileDigged ? (byte) 1 : (byte) 0);
        parcel.writeString(this.accountInfoUrl);
        parcel.writeInt(this.aiSingleChat);
        parcel.writeParcelable(this.recommendReasonData, i);
        parcel.writeParcelable(this.userVirtualCharacter, i);
        parcel.writeParcelable(this.userVirtualEmotion, i);
        parcel.writeByte(this.isClonexSpecialAllowUser ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.emotionalFriendsCount);
        parcel.writeByte(this.hasVirtualAvatar ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.elfEmojiStatus);
        parcel.writeTypedList(this.textExtra);
        parcel.writeParcelable(this.postFilterInfo, i);
        parcel.writeParcelable(this.userCenterAdjustment, i);
        parcel.writeByte(this.isEcomShopGuide ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.ugFollowGuide, i);
        parcel.writeByte(this.localAdsUserTag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showLocalRecLogo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.userHadLocalAds ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.localAdsUserEntry);
        parcel.writeParcelable(this.yummeStatisticsInfo, i);
        parcel.writeInt(this.userType);
        parcel.writeByte(this.cacheForProfile ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.hintBar, i);
        parcel.writeParcelable(this.profileInfoStruct, i);
        parcel.writeString(this.recordEnterPersonalPageParams);
        parcel.writeInt(this.enableAiClone);
        parcel.writeInt(this.aiCmtExposure);
        parcel.writeParcelable(this.aiProfileInfo, i);
        parcel.writeInt(this.schoolAuthedType);
        parcel.writeInt(this.specialFollowStatus);
        parcel.writeInt(this.showSpecialFollowButton);
        parcel.writeParcelable(this.craftsmanRankStruct, i);
        parcel.writeList(this.banUserFunctions);
        parcel.writeByte(this.commentGroupShareBlock ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.coAllowLisType);
        parcel.writeInt(this.followStatusErrCode);
        parcel.writeByte(this.isYummeFollow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasMemberShip ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableInnerLive ? (byte) 1 : (byte) 0);
        parcel.writeString(this.innerLiveType);
        parcel.writeString(this.liveCardType);
        parcel.writeInt(this.dxUpgradedType);
        parcel.writeTypedList(this.creatorTagList);
        parcel.writeInt(this.dxVisibleSetPermission);
        parcel.writeLong(this.xgUserId);
        parcel.writeByte(this.mobileSearchVisible ? (byte) 1 : (byte) 0);
        parcel.writeString(this.formatData);
        parcel.writeParcelable(this.nowFormatData, i);
        parcel.writeByte(this.formatDataHasParsed ? (byte) 1 : (byte) 0);
        if (this.isSubscribeMember == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isSubscribeMember.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeByte(this.hideRecFollowButton ? (byte) 1 : (byte) 0);
        parcel.writeString(this.recUserRecallType);
        if (this.cfCheckinDays == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cfCheckinDays.intValue());
        }
        parcel.writeString(this.accountCertInfo);
        parcel.writeTypedList(this.privateRelationList);
        parcel.writeParcelable(this.mateRelation, i);
        parcel.writeInt(this.familiarConfidence);
        parcel.writeByte(this.storyTabEmpty ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.storyTabHint);
        parcel.writeInt(this.storySubtabVersion);
        if (this.canCreatePublicGroup == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.canCreatePublicGroup.intValue());
        }
        parcel.writeMap(this.groupShowConfig);
        parcel.writeInt(this.localAdsUserIdentity);
        parcel.writeInt(this.enableCommentProtectionModeSetting);
        parcel.writeParcelable(this.userSelectExtra, i);
        if (this.reachModuleLabelOrder == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.reachModuleLabelOrder.intValue());
        }
        parcel.writeInt(this.mateAddPermission);
        parcel.writeInt(this.socialNegativeUser);
        parcel.writeInt(this.selectDataCentorPermission);
        parcel.writeInt(this.privateCombine);
        parcel.writeInt(this.publishTipsMoveUp);
        parcel.writeInt(this.needPrivateAwemeCount);
        parcel.writeInt(this.socialRealRelationType);
        parcel.writeParcelable(this.profileNewFollowerNotice, i);
        parcel.writeInt(this.douplusUserType);
    }

    public boolean avatarUpdateReminder() {
        return this.avatarUpdateReminder;
    }

    public boolean canShowLocalRecLogo() {
        return this.showLocalRecLogo;
    }

    public String getAccountInfoUrl() {
        return this.accountInfoUrl;
    }

    public String getAccountRegion() {
        return this.accountRegion;
    }

    public int getAccountType() {
        return this.accountType;
    }

    public AdCoverTitle getAdCoverTitle() {
        return this.adCoverTitle;
    }

    public List<UrlModel> getAdCoverUrl() {
        return this.adCoverUrl;
    }

    public String getAdOrderId() {
        return this.adOrderId;
    }

    public int getAge() {
        return this.age;
    }

    public long getAgeStage() {
        return this.ageStage;
    }

    public int getAiCmtExposure() {
        return this.aiCmtExposure;
    }

    public AIProfileInfo getAiProfileInfo() {
        return this.aiProfileInfo;
    }

    public int getAiSingleChat() {
        return this.aiSingleChat;
    }

    public int getAlbumCollectionCount() {
        return this.albumCollectionCount;
    }

    public int getAllowStatus() {
        return this.allowStatus;
    }

    public String getAnchorScheduleGuideTxt() {
        return this.anchorScheduleGuideTxt;
    }

    public int getAtType() {
        return this.mAtType;
    }

    public int getAuthorSourceType() {
        return this.authorSourceType;
    }

    public List<CreatorTag> getAuthorTagList() {
        return this.creatorTagList;
    }

    public long getAuthorityStatus() {
        return this.authorityStatus;
    }

    public int getAutoMixCount() {
        return this.autoMixCount;
    }

    public AvatarDecoration getAvatarDecoration() {
        return this.avatarDecoration;
    }

    public boolean getAvatarIsDigged() {
        return this.avatarIsDigged;
    }

    public UrlModel getAvatarLarger() {
        return this.avatarLarger;
    }

    public UrlModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public UrlModel getAvatarPendantLarger() {
        return this.avatarPendantLarger;
    }

    public UrlModel getAvatarPendantMedium() {
        return this.avatarPendantMedium;
    }

    public UrlModel getAvatarPendantThumb() {
        return this.avatarPendantThumb;
    }

    public UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public UrlModel getAvatarVideoUri() {
        return this.avatarVideoUri;
    }

    public int getAwemeCount() {
        return this.awemeCount;
    }

    public int getAwemeCountCorrectionThreshold() {
        return this.awemeCountCorrectionThreshold;
    }

    public UserAwemeCover getAwemeCover() {
        return this.awemeCover;
    }

    public int getAwemeHotsoonAuth() {
        return this.awemeHotsoonAuth;
    }

    public int getAwemeHotsoonAuthRelation() {
        return this.awemeHotsoonAuthRelation;
    }

    public List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public List<Integer> getBanUserFunctions() {
        return this.banUserFunctions;
    }

    public String getBindPhone() {
        return this.bindPhone;
    }

    public String getBioEmail() {
        return this.bioEmail;
    }

    public String getBioLocation() {
        return this.bioLocation;
    }

    public UserBioPermission getBioPermission() {
        return this.bioPermission;
    }

    public String getBioPhone() {
        return this.bioPhone;
    }

    public String getBioSecureUrl() {
        return this.bioSecureUrl;
    }

    public String getBioUrl() {
        return this.bioUrl;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public int getBirthdayHideLevel() {
        return this.birthdayHideLevel;
    }

    public BizAccountInfo getBizAccountInfo() {
        return this.bizAccountInfo;
    }

    public BlueVBrandInfo getBrandInfo() {
        return this.brandInfo;
    }

    public int getButtonType() {
        return this.buttonType;
    }

    public boolean getCanSetVideoCover() {
        return this.canSetVideoCover;
    }

    public int getCancelType() {
        return this.cancelType;
    }

    public CardEntryControlsTipsInfo getCardEntryControlsTipsInfo() {
        return this.cardEntryControlsTipsInfo;
    }

    public String getCategory() {
        return this.category;
    }

    public ChallengeGuider getChallengeGuider() {
        return this.challengeGuider;
    }

    public List<Challenge> getChallengeList() {
        return this.challengeList;
    }

    public String getCity() {
        return this.city;
    }

    public String getCityName() {
        return this.cityName;
    }

    public String getCleanFollowingTypes() {
        return this.cleanFollowingTypes;
    }

    public boolean getCloseFollowListGuide() {
        return this.closeFollowListGuide;
    }

    public int getCloseFriendType() {
        return this.closeFriendType;
    }

    public int getCollectCount() {
        return this.collectCount;
    }

    public String getCollegeName() {
        return this.collegeName;
    }

    public int getCommentFilterStatus() {
        return this.commentFilterStatus;
    }

    public String getCommentInputGuide() {
        return this.commentInputGuide;
    }

    public int getCommentSetting() {
        return this.commentSetting;
    }

    public CommerceBubbleStruct getCommerceBubbleStruct() {
        return this.commerceBubbleStruct;
    }

    public CommerceInfo getCommerceInfo() {
        return this.commerceInfo;
    }

    public CommercePermissionStruct getCommercePermission() {
        return this.commercePermission;
    }

    public CommerceUserInfo getCommerceUserInfo() {
        return this.commerceUserInfo;
    }

    public int getCommerceUserLevel() {
        return this.commerceUserLevel;
    }

    public int getConstellation() {
        return this.constellation;
    }

    public String getContactName() {
        return this.contactName;
    }

    public int getContentPaidRecord() {
        return this.contentPaidRecord;
    }

    public CooperationCodeInfo getCooperationCodeInfo() {
        return this.cooperationCodeInfo;
    }

    public String getCountry() {
        return this.country;
    }

    public String getCoverColour() {
        return this.coverColour;
    }

    public CoverAndHeadImageInfo getCoverInfo() {
        return this.coverInfo;
    }

    public List<UrlModel> getCoverUrls() {
        return this.coverUrls;
    }

    public CraftsmanRankStruct getCraftsmanRankStruct() {
        return this.craftsmanRankStruct;
    }

    public String getCustomVerify() {
        return this.customVerify;
    }

    public int getDisplayCommonRelationType() {
        return this.displayCommonRelationType;
    }

    public String getDistrict() {
        return this.district;
    }

    public DogCardInfoStruct getDogCardInfo() {
        return this.dogCardInfo;
    }

    public int getDongtaiCount() {
        return this.dongtai_count;
    }

    public boolean getDouManager() {
        return this.isDouManager;
    }

    public int getDouPlusShareLocation() {
        return this.douPlusShareLocation;
    }

    public int getDownloadSetting() {
        return this.downloadSetting;
    }

    public int getDuetSetting() {
        return this.duetSetting;
    }

    public int getDxUpgradedType() {
        return this.dxUpgradedType;
    }

    public UserAwemeCover getDynamicCover() {
        return this.dynamicCover;
    }

    public String getECoverJumpUrl() {
        return this.eCoverJumpUrl;
    }

    public String getEcomEntranceSchema() {
        return this.ecomEntranceSchema;
    }

    public int getEducation() {
        return this.education;
    }

    public EffectArtistDetail getEffectArtistDetail() {
        return this.effectArtistDetail;
    }

    public int getElfEmojiStatus() {
        return this.elfEmojiStatus;
    }

    public String getEmail() {
        return this.email;
    }

    public int getEmotionalFriendsCount() {
        return this.emotionalFriendsCount;
    }

    public int getEnableAiCloneStatus() {
        return this.enableAiClone;
    }

    public String getEnrollYear() {
        return this.enrollYear;
    }

    public EnterpriseUserInfo getEnterpriseUserInfo() {
        return this.enterpriseUserInfo;
    }

    public String getEnterpriseVerifyReason() {
        return this.enterpriseVerifyReason;
    }

    public int getFamiliarConfidence() {
        return this.familiarConfidence;
    }

    public int getFansCount() {
        return this.fansCount;
    }

    public String getFansCountStr() {
        return this.fansCountStr;
    }

    public FastComments getFastComments() {
        return this.fastComments;
    }

    public int getFavoriteOnItemPermission() {
        return this.favoriteOnItemPermission;
    }

    public int getFavoritingCount() {
        return this.favoritingCount;
    }

    public long getFbExpireTime() {
        return this.fbExpireTime;
    }

    public int getFollowBtnType() {
        return this.followButtonType;
    }

    public FollowListInformationStruct getFollowListInfoStruct() {
        return this.followListInfoStruct;
    }

    public String getFollowListShopUrl() {
        return this.followListShopUrl;
    }

    public int getFollowStatus() {
        return this.followStatus;
    }

    public int getFollowStatusErrCode() {
        return this.followStatusErrCode;
    }

    public int getFollowVerifyStatus() {
        return this.followVerifyStatus;
    }

    public int getFollowerCount() {
        return this.followerCount;
    }

    public String getFollowerCountStr() {
        return this.followerCountStr;
    }

    public List<FollowerDetail> getFollowerDetailList() {
        return this.followerDetailList;
    }

    public List<FollowerListSecondaryInformationStruct> getFollowerListSecondaryInfoStruct() {
        return this.followerListSecondaryInfoStruct;
    }

    public int getFollowerReqStatus() {
        return this.followerReqStatus;
    }

    public int getFollowerStatus() {
        return this.followerStatus;
    }

    public int getFollowingCount() {
        return this.followingCount;
    }

    public FollowingListEntranceInfoStruct getFollowingListEntranceInfoStruct() {
        return this.followingListEntranceInfoStruct;
    }

    public FollowingListSecondaryInformationStruct getFollowingListSecondaryInfoStruct() {
        return this.followingListSecondaryInfoStruct;
    }

    public int getFriendCount() {
        return this.friendCount;
    }

    public int getGender() {
        return this.gender;
    }

    public GeneralPermission getGeneralPermission() {
        return this.mGeneralPermission;
    }

    public String getGoogleAccount() {
        return this.googleAccount;
    }

    public long getHandleModified() {
        return this.unique_id_modify_time;
    }

    public boolean getHasSubscription() {
        return this.hasSubscription;
    }

    public boolean getHasVirtualAvatar() {
        return this.hasVirtualAvatar;
    }

    public HeatFlowInfo getHeatFlowInfo() {
        return this.heatFlowInfo;
    }

    public HelpDeskInfo getHelpDeskInfo() {
        return this.helpDeskInfo;
    }

    public int getHideFollowingFollowerList() {
        return this.hideFollowingFollowerList;
    }

    public int getHideRequestUpdate() {
        return this.hideRequestUpdate;
    }

    public HintBar getHintBar() {
        return this.hintBar;
    }

    public List<HomePageBottomToast> getHomepageBottomToast() {
        return this.homepageBottomToast;
    }

    public String getHometownFellowship() {
        return this.hometownFellowship;
    }

    public HometownStruct getHometownStruct() {
        return this.hometownStruct;
    }

    public int getHometownVisible() {
        return this.hometownVisible;
    }

    public HonorStruct getHonorStruct() {
        return this.honorStruct;
    }

    public List<IdentityTagInfo> getIdentityTagList() {
        return this.identityTagList;
    }

    public long getImBubbleExp() {
        return this.imBubbleExp;
    }

    public long getImBubbleId() {
        return this.imBubbleId;
    }

    public int getImBubbleSource() {
        return this.imBubbleSource;
    }

    public String getImButtonText() {
        return this.imButtonText;
    }

    public String getImExaminationList() {
        return this.imExaminationList;
    }

    public InfringementReportRemindInfo getInfringementReportRemindInfo() {
        return this.infringementReportRemindInfo;
    }

    public String getInnerLiveType() {
        return this.innerLiveType;
    }

    public String getInsId() {
        return this.insId;
    }

    public String getIpLocation() {
        return this.ipLocation;
    }

    public int getIsCloseFriend() {
        return this.isCloseFriend;
    }

    public boolean getIsCreater() {
        return this.isCreater;
    }

    public boolean getIsEcomShopGuide() {
        return this.isEcomShopGuide;
    }

    public int getIsFansToolBasicMode() {
        return this.isFansToolBasicMode;
    }

    public boolean getIsNotShow() {
        return this.isNotShow;
    }

    public boolean getIsOldDouPlusUser() {
        return this.isOldDouplusUser;
    }

    public boolean getIsProfileDigged() {
        return this.isProfileDigged;
    }

    public int getIsShowFansLuckyDraw() {
        return this.isShowFansLuckyDraw;
    }

    public boolean getIsTop() {
        return this.isTop;
    }

    public String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    public JobInformation getJobInformation() {
        return this.jobInformation;
    }

    public String getLanguage() {
        return this.language;
    }

    public List<UrlModel> getLatestStoryCover() {
        return this.latestStoryCover;
    }

    public LifeCommerceStruct getLifeCommerce() {
        return this.lifeCommerce;
    }

    public List<LinkAreaInfo> getLinkAreaInfoList() {
        return this.linkAreaInfoList;
    }

    public int getLiveAgreement() {
        return this.liveAgreement;
    }

    public LiveAnchorInfo getLiveAnchorInfo() {
        return this.liveAnchorInfo;
    }

    public String getLiveCardType() {
        return this.liveCardType;
    }

    public int getLocalAdsUserEntry() {
        return this.localAdsUserEntry;
    }

    public boolean getLocalAdsUserTag() {
        return this.localAdsUserTag;
    }

    public int getLoginPlatform() {
        return this.loginPlatform;
    }

    public LongVideoStruct getLongVideoStruct() {
        return this.longVideoStruct;
    }

    public int getMateAddPermission() {
        return this.mateAddPermission;
    }

    public int getMateCount() {
        return this.mateCount;
    }

    public MateRelationStructData getMateRelation() {
        return this.mateRelation;
    }

    public int getMaxFansCount() {
        return this.maxFansCount;
    }

    public int getMaxFollowerCount() {
        return this.maxFollowerCount;
    }

    public String getMcnName() {
        return this.mcnName;
    }

    public int getMinorAwemeCount() {
        return this.minorAwemeCount;
    }

    public int getMinorBlockStatus() {
        return this.minorBlockStatus;
    }

    public int getMinorHeadAuditStatus() {
        return this.minorHeadAuditStatus;
    }

    public int getMinorSubscribeStatus() {
        return this.minorSubscribeStatus;
    }

    public int getMinorSubscribedCount() {
        return this.minorSubscribedCount;
    }

    public int getMinorSubscribingCount() {
        return this.minorSubscribingCount;
    }

    public int getMixCount() {
        return this.mixCount;
    }

    public int getMixCreatePermission() {
        return this.mixCreatePermission;
    }

    public HashMap<String, String> getMobParams() {
        return this.mMobParams;
    }

    public boolean getMobileSearchVisible() {
        return this.mobileSearchVisible;
    }

    public ModuleDiffConf getModuleDiffConf() {
        return this.moduleDiffConf;
    }

    public int getMomentTabCount() {
        return this.momentTabCount;
    }

    public UrlModel getMosaicAvatar() {
        return this.mosaicAvatar;
    }

    public int getMusicComplianceAccount() {
        return this.musicComplianceAccount;
    }

    public String getNameField() {
        return this.nameField;
    }

    public boolean getNearbyActive() {
        return this.showNearbyActive;
    }

    public List<NeedPointStruct> getNeedPoints() {
        return this.needPoints;
    }

    public int getNegativeSocialUserType() {
        return this.negativeSocialUserType;
    }

    public int getNegativeTag() {
        return this.negativeTag;
    }

    public int getNeiguangShield() {
        return this.neiguangShield;
    }

    public String getNewAwemeHtsGreetInfo() {
        return this.newAwemeHtsGreetInfo;
    }

    public int getNewAwemehtsGreetCount() {
        return this.newAwemehtsGreetCount;
    }

    public int getNewFriendCount() {
        return this.newFriendCount;
    }

    public int getNewFriendType() {
        return this.newFriendType;
    }

    @Override // X.InterfaceC1844670xzi
    public String getNickname() {
        return this.nickname;
    }

    public List<Long> getNotSeenItemIdList() {
        return this.notSeenItemIdList;
    }

    public List<String> getNotSeenItemIdListV2() {
        return this.notSeenItemIdListV2;
    }

    public int getNotifyPrivateAccount() {
        return this.notifyPrivateAccount;
    }

    public int getNowIcon() {
        return this.nowIcon;
    }

    public List<OfflineInfo> getOfflineInfoList() {
        return this.offlineInfoList;
    }

    public OriginalMusician getOriginalMusician() {
        return this.originalMusician;
    }

    public List<PersonalTagStruct> getPersonalTagList() {
        return this.personalTagList;
    }

    public String getPigeonDarenStatus() {
        return this.pigeonDarenStatus;
    }

    public String getPigeonDarenWarnTag() {
        return this.pigeonDarenWarnTag;
    }

    public List<PlatformInfo> getPlatformInfos() {
        return this.platformInfos;
    }

    public PostFilterInfo getPostFilterInfo() {
        return this.postFilterInfo;
    }

    public int getPrivateAwemeCount() {
        return this.privateAwemeCount;
    }

    public float getProfileCompletion() {
        return this.profileCompletion;
    }

    public List<String> getProfileDisabledComponents() {
        return this.profileComponentDisabled;
    }

    public ProfileInfoStruct getProfileInfoStruct() {
        return this.profileInfoStruct;
    }

    public List<ProfileMobBean> getProfileMobParams() {
        return this.profileMobParams;
    }

    public long getProfilePv() {
        return this.profilePv;
    }

    public ProfileRankLabel getProfileRankLabel() {
        return this.profileRankLabel;
    }

    public ProfileRemindInfo getProfileRemindInfo() {
        return this.profileRemindInfo;
    }

    public String getProfileRoleId() {
        return this.profileRoleId;
    }

    public ProfileStoryStruct getProfileStoryStruct() {
        return this.profileStoryStruct;
    }

    public ProfileTabInfoStruct getProfileTabInfoStruct() {
        return this.profileTabInfoStruct;
    }

    public ProfileUpstairsShopEntrance getProfileUpstairsShopEntrance() {
        return this.profileUpstairsShopEntrance;
    }

    public String getProvince() {
        return this.province;
    }

    public int getPublishLandingTab() {
        return this.publishLandingTab;
    }

    public QuickShopInfo getQuickShopInfo() {
        return this.quickShopInfo;
    }

    public int getRealNameRebind() {
        return this.realNameRebind;
    }

    public RecLargeCardUserExtra getRecLargeCardUserExtra() {
        return this.mRecLargeCardUserExtra;
    }

    public int getRecMixCount() {
        return this.recMixCount;
    }

    public String getRecType() {
        return this.recType;
    }

    public List<RecommendAwemeItem> getRecommendAwemeItems() {
        return this.recommendAwemeItems;
    }

    public int getRecommendIconType() {
        return this.recommendIconType;
    }

    public String getRecommendReason() {
        return this.recommendReason;
    }

    public RecommendReasonData getRecommendReasonData() {
        return this.recommendReasonData;
    }

    public String getRecommendReasonRelation() {
        return this.recommendReasonRelation;
    }

    public double getRecommendScore() {
        return this.recommendScore;
    }

    public String getRecordEnterPersonalPageParams() {
        return this.recordEnterPersonalPageParams;
    }

    public String getRegion() {
        return this.region;
    }

    public String getRegisterFrom() {
        return this.registerFrom;
    }

    public int getRegisterStatus() {
        return this.registerStatus;
    }

    public long getRegisterTime() {
        return this.registerTime;
    }

    public String getRelationLabel() {
        return this.relationLabel;
    }

    public RelationReasonExtraStruct getRelationReasonExtraStruct() {
        return this.relationReasonExtraStruct;
    }

    public String getRelationShip() {
        return this.relationShip;
    }

    public List<RelationLabelUser> getRelativeUserInfos() {
        return this.relativeUserInfos;
    }

    @Override // X.InterfaceC1844670xzi
    public String getRemarkName() {
        return this.remarkName;
    }

    public int getRepinedCountStrategy() {
        return this.repinedCountStrategy;
    }

    public int getRepostCount() {
        return this.repostCount;
    }

    public String getReqLogId() {
        return this.reqLogId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRiskNoticeText() {
        return this.riskNoticeText;
    }

    public long getRoleId() {
        return this.roleId;
    }

    public List<Long> getRoleIds() {
        return this.roleIds;
    }

    public String getRoleTag() {
        return this.roleTag;
    }

    public boolean getRoomDataResolved() {
        return this.mRoomDataResolved;
    }

    public RoomData getRoomDataStruct() {
        return this.mRoomDataStruct;
    }

    public String getRoomTypeTag() {
        return this.roomTypeTag;
    }

    public String getRooomData() {
        return this.roomData;
    }

    public int getSchoolAuth() {
        return this.schoolAuth;
    }

    public int getSchoolAuthedType() {
        return this.schoolAuthedType;
    }

    public long getSchoolCategory() {
        return this.schoolCategory;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public int getSchoolInfoShowRange() {
        return this.schoolInfoShowRange;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getSchoolPoiId() {
        return this.schoolPoiId;
    }

    public int getSchoolType() {
        return this.schoolType;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public String getServerFeatureForClientAi() {
        return this.serverFeatureForClientAi;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public int getShieldCommentNotice() {
        return this.shieldCommentNotice;
    }

    public int getShieldDiggNotice() {
        return this.shieldDiggNotice;
    }

    public int getShieldFollowNotice() {
        return this.shieldFollowNotice;
    }

    public String getShopMicroApp() {
        return this.shopMicroApp;
    }

    public String getShortId() {
        return this.shortId;
    }

    public Boolean getShouldShowMentionSettingsEntrance() {
        return this.shouldShowMentionSettingsEntrance;
    }

    public int getShowArtistPlaylist() {
        return this.showArtistPlaylist;
    }

    public int getShowFollowFansBanner() {
        return this.showFollowFansBanner;
    }

    public int getShowGenderStrategy() {
        return this.showGenderStrategy;
    }

    public int getShowLocatedBanner() {
        return this.showLocatedBanner;
    }

    public int getShowMusicianCard() {
        return this.showMusicianCard;
    }

    public Integer getShowMusicianCardInSidebar() {
        return this.showMusicianCardInSidebar;
    }

    public int getShowPrivacyBanner() {
        return this.showPrivacyBanner;
    }

    public int getShowRelationBanner() {
        return this.showRelationBanner;
    }

    public boolean getShowSubscription() {
        return this.showSubscription;
    }

    public int getShowTelBookBanner() {
        return this.showTelBookBanner;
    }

    public String getSignature() {
        return this.signature;
    }

    public List<TextExtraStruct> getSignatureExtraList() {
        return this.signatureExtraList;
    }

    public String getSignatureLanguage() {
        return this.signatureLanguage;
    }

    public Object getSlimRoom() {
        return this.slimRoom;
    }

    public int getSocialNegativeUser() {
        return this.socialNegativeUser;
    }

    public int getSocialRealRelationType() {
        return this.socialRealRelationType;
    }

    public int getSpecialFollowStatus() {
        return this.specialFollowStatus;
    }

    public List<String> getSpecialPeopleLabels() {
        return this.specialPeopleLabels;
    }

    public HotSearchSprintStruct getSprintSupportUserInfo() {
        return this.sprintSupportUserInfo;
    }

    public StarActivityEntrance getStarActivityEntrance() {
        return this.starActivityEntrance;
    }

    public StarBillBoardInfoStruct getStarBillboardInfo() {
        return this.starBillboardInfo;
    }

    public int getStarBillboardRank() {
        return this.starBillboardRank;
    }

    public StoryBlockInfo getStoryBlockInfo() {
        return this.storyBlockInfo;
    }

    public int getStoryCount() {
        return this.storyCount;
    }

    public boolean getStoryExpiredGuide() {
        return this.storyExpiredGuide;
    }

    public StorySunRoofStruct getStorySunRoofStruct() {
        return this.storySunRoofStruct;
    }

    public SubTag getSubTag() {
        return this.subTag;
    }

    public TabSetting getTabSetting() {
        return this.tabSetting;
    }

    public int getTabType() {
        return this.tabType;
    }

    public String getTaskToken() {
        return this.taskToken;
    }

    public TeenAuthorVerify getTeenAuthorVerifyInfo() {
        return this.minorVerify;
    }

    public List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public ThemeColors getThemeColors() {
        return this.themeColors;
    }

    public String getThirdName() {
        return this.thirdName;
    }

    public TopFollowUnreadStruct getTopFollowUnreadStruct() {
        return this.topFollowUnreadStruct;
    }

    public long getTotalFavorited() {
        return this.totalFavorited;
    }

    public int getTotalFavoritedCorrectionThreshold() {
        return this.totalFavoritedCorrectionThreshold;
    }

    public String getTotalFavoritedStr() {
        return this.totalFavoritedStr;
    }

    public long getTwExpireTime() {
        return this.twExpireTime;
    }

    public String getTwitterId() {
        return this.twitterId;
    }

    public String getTwitterName() {
        return this.twitterName;
    }

    public List<Long> getTypeLabels() {
        return this.typeLabels;
    }

    public FollowGuideStruct getUgFollowGuide() {
        return this.ugFollowGuide;
    }

    public String getUid() {
        return this.uid;
    }

    public UnReadVideoInfo getUnReadVideoInfo() {
        return this.unReadVideoInfo;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public String getUpdateUserFrom() {
        return this.updateUserFrom;
    }

    public UrgeStruct getUrgeDetail() {
        return this.urgeDetail;
    }

    public UserRipEntryStruct getUseRipEntry() {
        return this.useRipEntry;
    }

    public UserAdmireInfo getUserAdmireInfo() {
        return this.userAdmireInfo;
    }

    public Integer getUserAge() {
        return this.userAge;
    }

    public UserCenterAdjustment getUserCenterAdjustment() {
        return this.userCenterAdjustment;
    }

    public String getUserDisplayName() {
        return this.userDisplayName;
    }

    public UserEmotionProfile getUserEmotionProfile() {
        return this.mUserEmotionProfile;
    }

    public boolean getUserHadLocalAds() {
        return this.userHadLocalAds;
    }

    public UserHonor getUserHonor() {
        return this.userHonor;
    }

    public int getUserMode() {
        return this.userMode;
    }

    public int getUserNotSee() {
        return this.userNotSee;
    }

    public int getUserNotShow() {
        return this.userNotShow;
    }

    public int getUserPeriod() {
        return this.userPeriod;
    }

    public List<UserPermissionStruct> getUserPermissionStructList() {
        return this.userPermissionStructList;
    }

    public UserProfileCooperationStruct getUserProfileCooperationStruct() {
        return this.userProfileCooperationStruct;
    }

    public UserProfileShowStruct getUserProfileShowStruct() {
        return this.userProfileShowStruct;
    }

    public int getUserRate() {
        return this.userRate;
    }

    public UserRateRemindInfo getUserRateRemindInfo() {
        return this.userRateRemindInfo;
    }

    public int getUserStoryCount() {
        return this.userStoryCount;
    }

    public UserTag getUserTag() {
        return this.userTag;
    }

    public int getUserType() {
        return this.userType;
    }

    public int getVerificationBadgeType() {
        return this.verificationBadgeType;
    }

    public int getVerificationType() {
        return this.verificationType;
    }

    public String getVerifyInfo() {
        return this.verifyInfo;
    }

    public int getVerifyStatusInMT() {
        return this.verifyStatus;
    }

    public VideoCover getVideoCover() {
        return this.videoCover;
    }

    public VSStruct getVsPersonal() {
        return this.vsPersonal;
    }

    public int getVxeTag() {
        return this.vxeTag;
    }

    public boolean getWatchwStatus() {
        return this.watchStatus;
    }

    public WebcastSpInfo getWebcastSpInfo() {
        return this.webcastSpInfo;
    }

    public String getWeiboNickname() {
        return this.weiboNickname;
    }

    public String getWeiboSchema() {
        return this.weiboSchema;
    }

    public String getWeiboUrl() {
        return this.weiboUrl;
    }

    public String getWeiboVerify() {
        return this.weiboVerify;
    }

    public List<UrlModel> getWhiteCoverUrl() {
        return this.whiteCoverUrl;
    }

    public int getWithEcpEntry() {
        return this.withEcpEntry;
    }

    public boolean getWithLubanEntry() {
        return this.withLubanEntry;
    }

    public int getWxTag() {
        return this.wxTag;
    }

    public long getXgUserId() {
        return this.xgUserId;
    }

    public int getXmasUnlockCount() {
        return this.xmasUnlockCount;
    }

    public long getYouTubeLastRefreshTime() {
        return this.youTubeLastRefreshTime;
    }

    public String getYouTubeRefreshToken() {
        return this.youTubeRefreshToken;
    }

    public String getYoutubeChannelId() {
        return this.youtubeChannelId;
    }

    public String getYoutubeChannelTitle() {
        return this.youtubeChannelTitle;
    }

    public long getYoutubeExpireTime() {
        return this.youtubeExpireTime;
    }

    public ZeroPostUserTask getZeroPostUserTask() {
        return this.zeroPostUserTask;
    }

    public HotListStruct getmHotListStruct() {
        return this.mHotListStruct;
    }

    public boolean hasMedal() {
        return this.hasMedal;
    }

    public boolean isAcceptPrivatePolicy() {
        return this.acceptPrivatePolicy;
    }

    public boolean isActivityUser() {
        return this.isActivityUser;
    }

    public boolean isAdFake() {
        return this.isAdFake;
    }

    public boolean isAvatarAuditing() {
        return this.isAvatarAuditing;
    }

    public boolean isBindedWeibo() {
        return this.isBindedWeibo;
    }

    public boolean isBlock() {
        return this.isBlock;
    }

    public boolean isBlocked() {
        return this.isBlocked;
    }

    public boolean isCacheForProfile() {
        return this.cacheForProfile;
    }

    public boolean isCanModifySchoolInfo() {
        return this.canModifySchoolInfo;
    }

    public boolean isCanSetGeoFencing() {
        return this.canSetGeoFencing;
    }

    public boolean isCanShowFollowGuide() {
        return this.canShowFollowGuide;
    }

    public boolean isDefaultShowRecommendUserCard() {
        return this.mShowRecommendUserCard;
    }

    public boolean isDisableOperateOfflineInfo() {
        return this.disableOperateOfflineInfo;
    }

    public boolean isDisableSetRemarkName() {
        return this.disableSetRemarkName;
    }

    public boolean isDisciplineMember() {
        return this.isDisciplineMember;
    }

    public boolean isDisplayWvalantineActivityEntry() {
        return this.displayWvalantineActivityEntry;
    }

    public boolean isEffectArtist() {
        return this.isEffectArtist;
    }

    public boolean isEmailVerified() {
        return this.isEmailVerified;
    }

    public boolean isEnableChangeHometown() {
        return this.enableChangeHometown;
    }

    public boolean isEnableInnerLive() {
        return this.enableInnerLive;
    }

    public boolean isEnableWish() {
        return this.enableWish;
    }

    public boolean isFamiliar() {
        return this.isFamiliar;
    }

    public boolean isFlowcardMember() {
        return this.isFlowcardMember;
    }

    public int isFollowAsSubscription() {
        return this.isFollowAsSubscription;
    }

    public boolean isForcePrivateAccount() {
        return this.forcePrivateAccount;
    }

    public boolean isGovMediaVip() {
        return this.mIsGovMediaVip;
    }

    public boolean isHasEmail() {
        return this.hasEmail;
    }

    public boolean isHasEverOver1KFans() {
        return this.hasEverOver1KFans;
    }

    public boolean isHasFacebookToken() {
        return this.hasFacebookToken;
    }

    public boolean isHasMemberShip() {
        return this.hasMemberShip;
    }

    public boolean isHasOrders() {
        return this.hasOrders;
    }

    public boolean isHasStory() {
        return this.hasStory;
    }

    public boolean isHasTwitterToken() {
        return this.hasTwitterToken;
    }

    public Boolean isHasUnreadStory() {
        return this.hasUnreadStory;
    }

    public boolean isHasYoutubeToken() {
        return this.hasYoutubeToken;
    }

    public boolean isHideCity() {
        return this.hideCity;
    }

    public boolean isHideSearch() {
        return this.hideSearch;
    }

    public boolean isHideShootButton() {
        return this.hideShootButton;
    }

    public boolean isImageExempt() {
        return this.imageExempt;
    }

    public boolean isLifeStyle() {
        return this.lifeStyle;
    }

    public boolean isLiveCommerce() {
        return this.liveCommerce;
    }

    public boolean isMinor() {
        return this.isMinor;
    }

    public boolean isMinorMode() {
        return this.minorMode;
    }

    public boolean isNeedAddrCard() {
        return this.needAddrCard;
    }

    public boolean isNewRecommend() {
        return this.isNewRecommend;
    }

    public boolean isNoRecommendUser() {
        return this.noRecommendUser;
    }

    public boolean isNotShowBaseTag() {
        return this.notShowBaseTag;
    }

    public boolean isPhoneBinded() {
        return this.isPhoneBinded;
    }

    public boolean isPostDefaultDownloadSetting() {
        return this.postDefaultDownloadSetting;
    }

    public boolean isPreventDownload() {
        return this.preventDownload;
    }

    public boolean isPrivateAccountReviewReminder() {
        return this.privateAccountReviewReminder;
    }

    public boolean isProAccount() {
        return this.isProAccount;
    }

    public boolean isRiskCommentUser() {
        return this.isRiskCommentUser;
    }

    public boolean isSchoolReverse() {
        return this.schoolReverse;
    }

    public int isSharingProfileUser() {
        return this.isSharingProfileUser;
    }

    public boolean isShould_write_impr() {
        return this.shouldWriteImpr;
    }

    public boolean isShowAvatarDecorationEntrance() {
        return this.showAvatarDecorationEntrance;
    }

    public boolean isShowEffectList() {
        return this.showEffectList;
    }

    public boolean isShowFavoriteList() {
        return this.showFavoriteList;
    }

    public boolean isShowFavoriteListOnItem() {
        return this.showFavoriteListOnItem;
    }

    public boolean isShowImageBubble() {
        return this.showImageBubble;
    }

    public boolean isShowMessageButton() {
        return this.showMessageButton;
    }

    public boolean isStar() {
        return this.isStar;
    }

    public boolean isStarUseNewDownload() {
        return this.starUseNewDownload;
    }

    public boolean isStoryOpen() {
        return this.storyOpen;
    }

    public int isSubscriptionPublisher() {
        return this.isSubscriptionPublisher;
    }

    public boolean isUserCancelled() {
        return this.userCancelled;
    }

    public boolean isWithCommerceEnterpriseTabEntry() {
        return this.withCommerceEnterpriseTabEntry;
    }

    public boolean isWithCommerceEntry() {
        return this.withCommerceEntry;
    }

    public boolean isWithCommerceNewbieTask() {
        return this.withCommerceNewbieTask;
    }

    public boolean isWithDouEntry() {
        return this.withDouEntry;
    }

    public boolean isWithDouplusEntry() {
        return this.withDouplusEntry;
    }

    public boolean isWithFusionShopEntry() {
        return this.withFusionShopEntry;
    }

    public boolean isWithItemCommerceEntry() {
        return this.withItemCommerceEntry;
    }

    public boolean isWithNewGoods() {
        return this.withNewGoods;
    }

    public boolean isWithShopEntry() {
        return this.withShopEntry;
    }

    public boolean isWithStarAtlasEntry() {
        return this.withStarAtlasEntry;
    }

    public boolean nicknameUpdateReminder() {
        return this.nicknameUpdateReminder;
    }

    public boolean uniqueIdUpdateReminder() {
        return this.uniqueIdUpdateReminder;
    }

    public User(Parcel parcel) {
        Boolean bool = Boolean.FALSE;
        this.shouldShowMentionSettingsEntrance = bool;
        this.birthdayHideLevel = 0;
        this.showMessageButton = true;
        this.mixCreatePermission = 0;
        this.mixCount = 0;
        this.autoMixCount = 0;
        this.recMixCount = 0;
        this.relationClientStruct = null;
        this.showFavoriteListOnItem = true;
        this.privateAccountReviewReminder = false;
        this.hasUnreadStory = null;
        this.isMixUser = true;
        this.roomParsed = bool;
        this.accountCertInfoStruct = null;
        this.disableOperateOfflineInfo = false;
        this.notShowBaseTag = false;
        this.noRecommendUser = false;
        this.userMode = -1;
        this.negativeTag = 0;
        this.awemeList = null;
        this.buttonType = 0;
        this.slimRoom = null;
        this.room = null;
        this.cacheRawDataHash = 0;
        this.roomIsManualSet = false;
        this.withDouEntry = true;
        this.showSubscription = false;
        this.hasSubscription = false;
        this.showAvatarDecorationEntrance = false;
        this.awemeHotsoonAuth = -1;
        this.userDisplayName = "";
        this.showPrivacyBanner = 0;
        this.showRelationBanner = 0;
        this.showTelBookBanner = 0;
        this.showFollowFansBanner = 0;
        this.enableWish = false;
        this.showLocatedBanner = 0;
        this.isFamiliar = false;
        this.isSeriesUser = Boolean.TRUE;
        this.seriesCount = 0;
        this.mediaCommentCount = 0;
        this.friendRecommendCnt = 0;
        this.recommendAgeStage = 0;
        this.isTop = false;
        this.isTeenUser = false;
        this.albumCollectionCount = 0;
        this.minorSubscribedCount = 0;
        this.minorSubscribeStatus = 0;
        this.minorAwemeCount = 0;
        this.minorSubscribingCount = 0;
        this.teenCollectionCount = 0;
        this.minorBlockStatus = 0;
        this.minorHeadAuditStatus = 1;
        this.authorSourceType = 1;
        this.minorSearchTag = bool;
        this.publishLandingTab = 0;
        this.recommendIconType = 0;
        this.isFansToolBasicMode = 0;
        this.updateUserFrom = null;
        this.realNameRebind = 0;
        this.aiSingleChat = 0;
        this.localAdsUserEntry = 0;
        this.userType = 0;
        this.enableAiClone = 0;
        this.aiCmtExposure = 0;
        this.specialFollowStatus = -1;
        this.nowFormatData = FormatData.transformStrToFormatData(this.formatData);
        this.formatDataHasParsed = false;
        this.isSubscribeMember = bool;
        this.cfCheckinDays = null;
        this.canCreatePublicGroup = null;
        this.groupShowConfig = null;
        this.socialRealRelationType = 0;
        this.uid = parcel.readString();
        this.secUid = parcel.readString();
        this.mAuthenticationInfo = (AuthenticationInfo) parcel.readParcelable(AuthenticationInfo.class.getClassLoader());
        this.profileFriendsEntranceType = parcel.readInt();
        this.relationTabOrder = parcel.readInt();
        this.followingListSecondaryInfoStruct = (FollowingListSecondaryInformationStruct) parcel.readParcelable(FollowingListSecondaryInformationStruct.class.getClassLoader());
        this.followerListSecondaryInfoStruct = parcel.createTypedArrayList(FollowerListSecondaryInformationStruct.CREATOR);
        this.followListInfoStruct = (FollowListInformationStruct) parcel.readParcelable(FollowListInformationStruct.class.getClassLoader());
        this.followListShopUrl = parcel.readString();
        this.followingListEntranceInfoStruct = (FollowingListEntranceInfoStruct) parcel.readParcelable(FollowingListEntranceInfoStruct.class.getClassLoader());
        this.mShowRecommendUserCard = parcel.readByte() != 0;
        this.contactName = parcel.readString();
        this.vxeTag = parcel.readInt();
        this.nicknameUpdateReminder = parcel.readByte() != 0;
        this.avatarUpdateReminder = parcel.readByte() != 0;
        this.isAvatarAuditing = parcel.readByte() != 0;
        this.nowIcon = parcel.readInt();
        this.uniqueIdUpdateReminder = parcel.readByte() != 0;
        this.disableSetRemarkName = parcel.readByte() != 0;
        this.favoriteOnItemPermission = parcel.readInt();
        this.userProfileWeight = parcel.readHashMap(User.class.getClassLoader());
        this.dynamicDisplayFrequency = parcel.readInt();
        this.bannerDisplayFrequency = parcel.readInt();
        this.profileNoticeFrequency = parcel.readInt();
        this.withCommerceEnterpriseTabEntry = parcel.readByte() != 0;
        this.liveAnchorInfo = (LiveAnchorInfo) parcel.readParcelable(LiveAnchorInfo.class.getClassLoader());
        this.ecomEntranceSchema = parcel.readString();
        this.topFollowUnreadStruct = (TopFollowUnreadStruct) parcel.readParcelable(TopFollowUnreadStruct.class.getClassLoader());
        this.anchorScheduleGuideTxt = parcel.readString();
        this.isDouManager = parcel.readByte() != 0;
        this.isRiskCommentUser = parcel.readByte() != 0;
        this.commentInputGuide = parcel.readString();
        this.helpDeskInfo = (HelpDeskInfo) parcel.readParcelable(HelpDeskInfo.class.getClassLoader());
        this.commerceUserInfo = (CommerceUserInfo) parcel.readParcelable(CommerceUserInfo.class.getClassLoader());
        this.shortId = parcel.readString();
        this.relationReasonExtraStruct = (RelationReasonExtraStruct) parcel.readParcelable(RelationReasonExtraStruct.class.getClassLoader());
        this.nickname = parcel.readString();
        this.showNearbyActive = parcel.readByte() != 0;
        this.remarkName = parcel.readString();
        this.gender = parcel.readInt();
        this.showGenderStrategy = parcel.readInt();
        this.signature = parcel.readString();
        this.riskNoticeText = parcel.readString();
        this.ecSchemaBusiness = parcel.readString();
        this.ecSchemaEvent = parcel.readString();
        if (parcel.readByte() == 0) {
            this.shouldShowMentionSettingsEntrance = null;
        } else {
            this.shouldShowMentionSettingsEntrance = Boolean.valueOf(parcel.readByte() != 0);
        }
        Parcelable.Creator<TextExtraStruct> creator = TextExtraStruct.CREATOR;
        this.signatureExtraList = parcel.createTypedArrayList(creator);
        this.specialPeopleLabels = parcel.createStringArrayList();
        this.birthday = parcel.readString();
        this.cardEntryControlsTipsInfo = (CardEntryControlsTipsInfo) parcel.readParcelable(CardEntryControlsTipsInfo.class.getClassLoader());
        this.birthdayHideLevel = parcel.readInt();
        this.avatarLarger = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarPendantLarger = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarPendantThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarPendantMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarUrl = parcel.readString();
        this.avatarVideoUri = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.mosaicAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.allowStatus = parcel.readInt();
        this.lifeCommerce = (LifeCommerceStruct) parcel.readParcelable(LifeCommerceStruct.class.getClassLoader());
        this.followStatus = parcel.readInt();
        this.followerStatus = parcel.readInt();
        this.relationLabel = parcel.readString();
        this.showMessageButton = parcel.readByte() != 0;
        this.canShowFollowGuide = parcel.readByte() != 0;
        this.relationShip = parcel.readString();
        this.watchStatus = parcel.readByte() != 0;
        this.awemeCount = parcel.readInt();
        this.momentTabCount = parcel.readInt();
        this.mixCreatePermission = parcel.readInt();
        this.mixCount = parcel.readInt();
        this.autoMixCount = parcel.readInt();
        this.recMixCount = parcel.readInt();
        this.recommendReason = parcel.readString();
        this.relationClientStruct = (RelationClientStruct) parcel.readParcelable(RelationClientStruct.class.getClassLoader());
        this.followVerifyStatus = parcel.readInt();
        this.pigeonDarenStatus = parcel.readString();
        this.pigeonDarenWarnTag = parcel.readString();
        this.maxFansCount = parcel.readInt();
        this.imageExempt = parcel.readByte() != 0;
        this.roleTag = parcel.readString();
        this.repostCount = parcel.readInt();
        this.followingCount = parcel.readInt();
        this.followerCount = parcel.readInt();
        this.followerCountStr = parcel.readString();
        this.maxFollowerCount = parcel.readInt();
        this.hasEverOver1KFans = parcel.readByte() != 0;
        this.unReadVideoInfo = (UnReadVideoInfo) parcel.readParcelable(UnReadVideoInfo.class.getClassLoader());
        this.storySunRoofStruct = (StorySunRoofStruct) parcel.readParcelable(StorySunRoofStruct.class.getClassLoader());
        this.collectCount = parcel.readInt();
        this.friendCount = parcel.readInt();
        this.mateCount = parcel.readInt();
        this.totalFavorited = parcel.readLong();
        this.totalFavoritedStr = parcel.readString();
        this.hideTotalFavorited = parcel.readInt();
        this.favoritingCount = parcel.readInt();
        this.imButtonText = parcel.readString();
        this.imToPigeonInfo = (ImToPigeonInfoStruct) parcel.readParcelable(ImToPigeonInfoStruct.class.getClassLoader());
        this.storyCount = parcel.readInt();
        this.registerStatus = parcel.readInt();
        this.thirdName = parcel.readString();
        this.hideSearch = parcel.readByte() != 0;
        this.newAwemehtsGreetCount = parcel.readInt();
        this.newAwemeHtsGreetInfo = parcel.readString();
        this.isShowFansLuckyDraw = parcel.readInt();
        this.showFavoriteListOnItem = parcel.readByte() != 0;
        this.verificationType = parcel.readInt();
        this.recommendReasonRelation = parcel.readString();
        this.displayCommonRelationType = parcel.readInt();
        this.mHotListStruct = (HotListStruct) parcel.readParcelable(HotListStruct.class.getClassLoader());
        this.canSetGeoFencing = parcel.readByte() != 0;
        this.mAtType = parcel.readInt();
        this.constellation = parcel.readInt();
        this.ipLocation = parcel.readString();
        this.mcnName = parcel.readString();
        this.city = parcel.readString();
        this.country = parcel.readString();
        this.province = parcel.readString();
        this.cityName = parcel.readString();
        this.district = parcel.readString();
        this.useRipEntry = (UserRipEntryStruct) parcel.readParcelable(UserRipEntryStruct.class.getClassLoader());
        this.personalTagList = parcel.createTypedArrayList(PersonalTagStruct.CREATOR);
        this.endorsementInfoList = parcel.createTypedArrayList(EndorsementInfo.CREATOR);
        this.userTagInfoList = parcel.createTypedArrayList(UserTagInfo.CREATOR);
        this.privateAccountReviewReminder = parcel.readByte() != 0;
        this.starBillboardInfo = (StarBillBoardInfoStruct) parcel.readParcelable(StarBillBoardInfoStruct.class.getClassLoader());
        this.brandInfo = (BlueVBrandInfo) parcel.readParcelable(BlueVBrandInfo.class.getClassLoader());
        this.dogCardInfo = (DogCardInfoStruct) parcel.readParcelable(DogCardInfoStruct.class.getClassLoader());
        this.profileRankLabel = (ProfileRankLabel) parcel.readParcelable(ProfileRankLabel.class.getClassLoader());
        this.isoCountryCode = parcel.readString();
        this.showMusicianCard = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.showMusicianCardInSidebar = null;
        } else {
            this.showMusicianCardInSidebar = Integer.valueOf(parcel.readInt());
        }
        Parcelable.Creator<UrlModel> creator2 = UrlModel.CREATOR;
        this.coverUrls = parcel.createTypedArrayList(creator2);
        this.coverColour = parcel.readString();
        this.whiteCoverUrl = parcel.createTypedArrayList(creator2);
        this.coverInfo = (CoverAndHeadImageInfo) parcel.readParcelable(CoverAndHeadImageInfo.class.getClassLoader());
        this.themeColors = (ThemeColors) parcel.readParcelable(ThemeColors.class.getClassLoader());
        this.weiboVerify = parcel.readString();
        this.taskToken = parcel.readString();
        this.douPlusShareLocation = parcel.readInt();
        this.education = parcel.readInt();
        this.canModifySchoolInfo = parcel.readByte() != 0;
        this.schoolInfoShowRange = parcel.readInt();
        this.hasStory = parcel.readByte() != 0;
        this.userStoryCount = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.hasUnreadStory = null;
        } else {
            this.hasUnreadStory = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.latestStoryCover = parcel.createTypedArrayList(creator2);
        this.storyBlockInfo = (StoryBlockInfo) parcel.readParcelable(StoryBlockInfo.class.getClassLoader());
        this.isMixUser = parcel.readByte() != 0;
        this.wxTag = parcel.readInt();
        this.mGeneralPermission = (GeneralPermission) parcel.readParcelable(GeneralPermission.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.latestOrderTime = null;
        } else {
            this.latestOrderTime = Long.valueOf(parcel.readLong());
        }
        this.followButtonType = parcel.readInt();
        this.roleIds = parcel.readArrayList(User.class.getClassLoader());
        this.roleId = parcel.readLong();
        this.profileRoleId = parcel.readString();
        this.profileRemindInfo = (ProfileRemindInfo) parcel.readParcelable(ProfileRemindInfo.class.getClassLoader());
        this.playCount = parcel.readLong();
        this.vsPersonal = (VSStruct) parcel.readParcelable(VSStruct.class.getClassLoader());
        this.longVideoStruct = (LongVideoStruct) parcel.readParcelable(LongVideoStruct.class.getClassLoader());
        this.entShowProfile = (EntShowProfile) parcel.readParcelable(EntShowProfile.class.getClassLoader());
        this.newFriendType = parcel.readInt();
        this.withLubanEntry = parcel.readByte() != 0;
        this.bioUrl = parcel.readString();
        this.bioSecureUrl = parcel.readString();
        this.bioEmail = parcel.readString();
        this.bioPhone = parcel.readString();
        this.bioLocation = parcel.readString();
        this.bioPermission = (UserBioPermission) parcel.readParcelable(UserBioPermission.class.getClassLoader());
        this.accountType = parcel.readInt();
        this.category = parcel.readString();
        this.cleanFollowingTypes = parcel.readString();
        this.recommendTemplate = (RecommendTemplateStruct) parcel.readParcelable(RecommendTemplateStruct.class.getClassLoader());
        this.email = parcel.readString();
        this.isEmailVerified = parcel.readByte() != 0;
        this.youTubeLastRefreshTime = parcel.readLong();
        this.youTubeRefreshToken = parcel.readString();
        this.isActivityUser = parcel.readByte() != 0;
        this.privateAwemeCount = parcel.readInt();
        this.followerReqStatus = parcel.readInt();
        this.profilePv = parcel.readLong();
        this.profileCompletion = parcel.readFloat();
        this.shouldWriteImpr = parcel.readByte() != 0;
        this.recType = parcel.readString();
        this.showUserBanDialog = parcel.readByte() != 0;
        this.commentServerUserData = parcel.readString();
        this.showSecretBanner = parcel.readInt();
        this.countStatus = parcel.readInt();
        this.userNotShow = parcel.readInt();
        this.canShowGroupCardInProfile = parcel.readInt();
        this.withEcpEntry = parcel.readInt();
        this.userNotSee = parcel.readInt();
        this.liveStatus = parcel.readLong();
        this.interestGroupUserStatus = parcel.readInt();
        this.interestGroupLabel = parcel.readString();
        this.liveHighValue = parcel.readInt();
        this.isCache = parcel.readByte() != 0;
        this.familiarVisitorUser = parcel.createTypedArrayList(SimpleUserStruct.CREATOR);
        this.profileComponentInfo = (ProfileComponentInfo) parcel.readParcelable(ProfileComponentInfo.class.getClassLoader());
        this.negativeSocialUserType = parcel.readInt();
        this.isOverSeaUser = parcel.readInt();
        this.customVerify = parcel.readString();
        this.uniqueId = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.challengeGuider = (ChallengeGuider) parcel.readParcelable(ChallengeGuider.class.getClassLoader());
        this.bindPhone = parcel.readString();
        this.hasEmail = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.createTime = null;
        } else {
            this.createTime = Long.valueOf(parcel.readLong());
        }
        this.needRecommend = parcel.readInt();
        this.storyOpen = parcel.readByte() != 0;
        this.requestId = parcel.readString();
        this.roomId = parcel.readLong();
        this.roomIdStr = parcel.readString();
        this.roomData = parcel.readString();
        if (parcel.readByte() == 0) {
            this.roomParsed = null;
        } else {
            this.roomParsed = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.roomTypeTag = parcel.readString();
        this.hideShootButton = parcel.readByte() != 0;
        this.verifyStatus = parcel.readInt();
        this.roomCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.authorityStatus = parcel.readLong();
        this.publishRemindInfo = (PublishRemindInfo) parcel.readParcelable(PublishRemindInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isBaned = null;
        } else {
            this.isBaned = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.userDeleted = parcel.readByte() != 0;
        this.showEmptyProfile = parcel.readByte() != 0;
        this.specialStateInfo = (UserSpecialStateStruct) parcel.readParcelable(UserSpecialStateStruct.class.getClassLoader());
        this.verifyInfo = parcel.readString();
        this.withCommerceEntry = parcel.readByte() != 0;
        this.withShopEntry = parcel.readByte() != 0;
        this.withNewGoods = parcel.readByte() != 0;
        this.originalMusician = (OriginalMusician) parcel.readParcelable(OriginalMusician.class.getClassLoader());
        this.hasMedal = parcel.readByte() != 0;
        this.starUseNewDownload = parcel.readByte() != 0;
        this.enterpriseVerifyReason = parcel.readString();
        this.offlineInfoList = parcel.createTypedArrayList(OfflineInfo.CREATOR);
        this.identityTagList = parcel.createTypedArrayList(IdentityTagInfo.CREATOR);
        this.userProfileShowStruct = (UserProfileShowStruct) parcel.readParcelable(UserProfileShowStruct.class.getClassLoader());
        this.userProfileCooperationStruct = (UserProfileCooperationStruct) parcel.readParcelable(UserProfileCooperationStruct.class.getClassLoader());
        this.disableOperateOfflineInfo = parcel.readByte() != 0;
        this.notShowBaseTag = parcel.readByte() != 0;
        this.noRecommendUser = parcel.readByte() != 0;
        this.userPermissionStructList = parcel.createTypedArrayList(UserPermissionStruct.CREATOR);
        this.userPermission = parcel.readHashMap(User.class.getClassLoader());
        this.isAdFake = parcel.readByte() != 0;
        this.fansCount = parcel.readInt();
        this.fansCountStr = parcel.readString();
        this.followerDetailList = parcel.createTypedArrayList(FollowerDetail.CREATOR);
        this.hideRequestUpdate = parcel.readInt();
        this.schoolReverse = parcel.readByte() != 0;
        this.profileComponentDisabled = parcel.createStringArrayList();
        this.isSyncToutiao = parcel.readInt();
        this.platformInfos = parcel.createTypedArrayList(PlatformInfo.CREATOR);
        Parcelable.Creator<CardEntry> creator3 = CardEntry.CREATOR;
        this.cardEntries = parcel.createTypedArrayList(creator3);
        this.cardEntriesInfo = (CardEntiesInfo) parcel.readParcelable(CardEntiesInfo.class.getClassLoader());
        this.cardEntriesInfoV3 = (ExpandCardInfo) parcel.readParcelable(ExpandCardInfo.class.getClassLoader());
        this.cardEntriesNotDisplay = parcel.createTypedArrayList(creator3);
        this.isCardEditPageEnable = parcel.readInt();
        this.cardSortPriority = parcel.readArrayList(User.class.getClassLoader());
        this.newVisitorCount = parcel.readInt();
        this.liveAgreement = parcel.readInt();
        this.xmasUnlockCount = parcel.readInt();
        this.liveCommerce = parcel.readByte() != 0;
        this.hasOrders = parcel.readByte() != 0;
        this.withFusionShopEntry = parcel.readByte() != 0;
        this.withCommerceNewbieTask = parcel.readByte() != 0;
        this.withItemCommerceEntry = parcel.readByte() != 0;
        this.loginPlatform = parcel.readInt();
        this.userCancelled = parcel.readByte() != 0;
        this.cancelType = parcel.readInt();
        this.neiguangShield = parcel.readInt();
        this.registerTime = parcel.readLong();
        this.userMode = parcel.readInt();
        this.fastComments = (FastComments) parcel.readParcelable(FastComments.class.getClassLoader());
        this.userPeriod = parcel.readInt();
        this.isFlowcardMember = parcel.readByte() != 0;
        this.tabType = parcel.readInt();
        this.profileTabInfoStruct = (ProfileTabInfoStruct) parcel.readParcelable(ProfileTabInfoStruct.class.getClassLoader());
        this.profileMobParams = parcel.createTypedArrayList(ProfileMobBean.CREATOR);
        this.repinedCountStrategy = parcel.readInt();
        this.relativeUserInfos = parcel.createTypedArrayList(RelationLabelUser.CREATOR);
        this.reqLogId = parcel.readString();
        this.accountRegion = parcel.readString();
        this.commerceInfo = (CommerceInfo) parcel.readParcelable(CommerceInfo.class.getClassLoader());
        this.linkAreaInfoList = parcel.createTypedArrayList(LinkAreaInfo.CREATOR);
        this.enterpriseUserInfo = (EnterpriseUserInfo) parcel.readParcelable(EnterpriseUserInfo.class.getClassLoader());
        this.cooperationCodeInfo = (CooperationCodeInfo) parcel.readParcelable(CooperationCodeInfo.class.getClassLoader());
        this.bizAccountInfo = (BizAccountInfo) parcel.readParcelable(BizAccountInfo.class.getClassLoader());
        this.commerceUserLevel = parcel.readInt();
        this.dongtai_count = parcel.readInt();
        this.isCreater = parcel.readByte() != 0;
        this.recommendScore = parcel.readDouble();
        this.musicComplianceAccount = parcel.readInt();
        this.storyExpiredGuide = parcel.readByte() != 0;
        this.profileStoryStruct = (ProfileStoryStruct) parcel.readParcelable(ProfileStoryStruct.class.getClassLoader());
        this.negativeTag = parcel.readInt();
        this.serverFeatureForClientAi = parcel.readString();
        this.imExaminationList = parcel.readString();
        this.commerceBubbleStruct = (CommerceBubbleStruct) parcel.readParcelable(CommerceBubbleStruct.class.getClassLoader());
        this.mMobParams = parcel.readHashMap(User.class.getClassLoader());
        this.isBlock = parcel.readByte() != 0;
        this.isBlocked = parcel.readByte() != 0;
        this.userHonor = (UserHonor) parcel.readParcelable(UserHonor.class.getClassLoader());
        this.isNewRecommend = parcel.readByte() != 0;
        this.isPhoneBinded = parcel.readByte() != 0;
        this.weiboNickname = parcel.readString();
        this.isBindedWeibo = parcel.readByte() != 0;
        this.weiboUrl = parcel.readString();
        this.weiboSchema = parcel.readString();
        this.schoolName = parcel.readString();
        this.schoolId = parcel.readString();
        this.schoolCategory = parcel.readLong();
        this.schoolPoiId = parcel.readString();
        this.schoolType = parcel.readInt();
        this.collegeName = parcel.readString();
        this.enrollYear = parcel.readString();
        this.secret = parcel.readInt();
        this.hometownStruct = (HometownStruct) parcel.readParcelable(HometownStruct.class.getClassLoader());
        this.enableChangeHometown = parcel.readByte() != 0;
        this.hometownVisible = parcel.readInt();
        this.hometownFellowship = parcel.readString();
        this.contentPaidRecord = parcel.readInt();
        this.starBillboardRank = parcel.readInt();
        this.ageStage = parcel.readLong();
        this.commentFilterStatus = parcel.readInt();
        this.notifyPrivateAccount = parcel.readInt();
        this.isMinor = parcel.readByte() != 0;
        this.minorMode = parcel.readByte() != 0;
        this.age = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.userAge = null;
        } else {
            this.userAge = Integer.valueOf(parcel.readInt());
        }
        this.forcePrivateAccount = parcel.readByte() != 0;
        this.unique_id_modify_time = parcel.readLong();
        this.showImageBubble = parcel.readByte() != 0;
        this.mIsGovMediaVip = parcel.readByte() != 0;
        this.isEffectArtist = parcel.readByte() != 0;
        this.effectArtistDetail = (EffectArtistDetail) parcel.readParcelable(EffectArtistDetail.class.getClassLoader());
        this.commercePermission = (CommercePermissionStruct) parcel.readParcelable(CommercePermissionStruct.class.getClassLoader());
        this.hideFollowingFollowerList = parcel.readInt();
        this.zeroPostUserTask = (ZeroPostUserTask) parcel.readParcelable(ZeroPostUserTask.class.getClassLoader());
        this.heatFlowInfo = (HeatFlowInfo) parcel.readParcelable(HeatFlowInfo.class.getClassLoader());
        this.totalFavoritedCorrectionThreshold = parcel.readInt();
        this.awemeCountCorrectionThreshold = parcel.readInt();
        this.hideCity = parcel.readByte() != 0;
        this.hasFacebookToken = parcel.readByte() != 0;
        this.hasTwitterToken = parcel.readByte() != 0;
        this.fbExpireTime = parcel.readLong();
        this.twExpireTime = parcel.readLong();
        this.hasYoutubeToken = parcel.readByte() != 0;
        this.youtubeExpireTime = parcel.readLong();
        this.shieldFollowNotice = parcel.readInt();
        this.shieldDiggNotice = parcel.readInt();
        this.shieldCommentNotice = parcel.readInt();
        this.twitterId = parcel.readString();
        this.twitterName = parcel.readString();
        this.insId = parcel.readString();
        this.googleAccount = parcel.readString();
        this.youtubeChannelId = parcel.readString();
        this.youtubeChannelTitle = parcel.readString();
        this.isDisciplineMember = parcel.readByte() != 0;
        this.preventDownload = parcel.readByte() != 0;
        this.withDouEntry = parcel.readByte() != 0;
        this.withDouplusEntry = parcel.readByte() != 0;
        this.isOldDouplusUser = parcel.readByte() != 0;
        this.isStar = parcel.readByte() != 0;
        this.starActivityEntrance = (StarActivityEntrance) parcel.readParcelable(StarActivityEntrance.class.getClassLoader());
        this.acceptPrivatePolicy = parcel.readByte() != 0;
        this.commentSetting = parcel.readInt();
        this.duetSetting = parcel.readInt();
        this.downloadSetting = parcel.readInt();
        this.region = parcel.readString();
        this.language = parcel.readString();
        this.verificationBadgeType = parcel.readInt();
        this.showSubscription = parcel.readByte() != 0;
        this.hasSubscription = parcel.readByte() != 0;
        this.onlineStatus = parcel.readInt();
        this.lastActiveTime = parcel.readLong();
        this.templateCount = parcel.readInt();
        this.publicCollectsCount = parcel.readInt();
        this.moduleDiffConf = (ModuleDiffConf) parcel.readParcelable(ModuleDiffConf.class.getClassLoader());
        this.withStarAtlasEntry = parcel.readByte() != 0;
        this.avatarDecoration = (AvatarDecoration) parcel.readParcelable(AvatarDecoration.class.getClassLoader());
        this.showAvatarDecorationEntrance = parcel.readByte() != 0;
        this.recommendAwemeItems = parcel.createTypedArrayList(RecommendAwemeItem.CREATOR);
        this.adCoverUrl = parcel.createTypedArrayList(creator2);
        this.adCoverTitle = (AdCoverTitle) parcel.readParcelable(AdCoverTitle.class.getClassLoader());
        this.adOrderId = parcel.readString();
        this.honorStruct = (HonorStruct) parcel.readParcelable(HonorStruct.class.getClassLoader());
        this.signatureLanguage = parcel.readString();
        this.displayWvalantineActivityEntry = parcel.readByte() != 0;
        this.shopMicroApp = parcel.readString();
        this.sprintSupportUserInfo = (HotSearchSprintStruct) parcel.readParcelable(HotSearchSprintStruct.class.getClassLoader());
        this.challengeList = parcel.createTypedArrayList(Challenge.CREATOR);
        this.quickShopInfo = (QuickShopInfo) parcel.readParcelable(QuickShopInfo.class.getClassLoader());
        this.isProAccount = parcel.readByte() != 0;
        this.isContentLanguageDialogShown = parcel.readInt();
        this.tabSetting = (TabSetting) parcel.readParcelable(TabSetting.class.getClassLoader());
        this.awemeCover = (UserAwemeCover) parcel.readParcelable(UserAwemeCover.class.getClassLoader());
        this.dynamicCover = (UserAwemeCover) parcel.readParcelable(UserAwemeCover.class.getClassLoader());
        this.canSetVideoCover = parcel.readByte() != 0;
        this.profileUpstairsShopEntrance = (ProfileUpstairsShopEntrance) parcel.readParcelable(ProfileUpstairsShopEntrance.class.getClassLoader());
        this.registerFrom = parcel.readString();
        this.awemeHotsoonAuth = parcel.readInt();
        this.awemeHotsoonAuthRelation = parcel.readInt();
        this.userRate = parcel.readInt();
        this.userRateRemindInfo = (UserRateRemindInfo) parcel.readParcelable(UserRateRemindInfo.class.getClassLoader());
        this.infringementReportRemindInfo = (InfringementReportRemindInfo) parcel.readParcelable(InfringementReportRemindInfo.class.getClassLoader());
        this.urgeDetail = (UrgeStruct) parcel.readParcelable(UrgeStruct.class.getClassLoader());
        this.postDefaultDownloadSetting = parcel.readByte() != 0;
        this.needPoints = parcel.createTypedArrayList(NeedPointStruct.CREATOR);
        this.videoCover = (VideoCover) parcel.readParcelable(VideoCover.class.getClassLoader());
        this.nameField = parcel.readString();
        this.vcdSchemaUrl = parcel.readString();
        this.typeLabels = parcel.readArrayList(User.class.getClassLoader());
        this.homepageBottomToast = parcel.createTypedArrayList(HomePageBottomToast.CREATOR);
        this.needAddrCard = parcel.readByte() != 0;
        this.showEffectList = parcel.readByte() != 0;
        this.showFavoriteList = parcel.readByte() != 0;
        this.showArtistPlaylist = parcel.readInt();
        this.normalTopCommentPermission = parcel.readInt();
        this.proAccountTcmRedDot = parcel.readInt();
        this.lifeStyle = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.isVerified = null;
        } else {
            this.isVerified = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.specialLock = null;
        } else {
            this.specialLock = Integer.valueOf(parcel.readInt());
        }
        this.activity = (ActivityStruct) parcel.readParcelable(ActivityStruct.class.getClassLoader());
        this.geofencing = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            this.appleAccount = null;
        } else {
            this.appleAccount = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.liveAgreementTime = null;
        } else {
            this.liveAgreementTime = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        this.avatarUri = parcel.readString();
        if (parcel.readByte() == 0) {
            this.reflowPageGid = null;
        } else {
            this.reflowPageGid = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.reflowPageUid = null;
        } else {
            this.reflowPageUid = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.downloadPromptTs = null;
        } else {
            this.downloadPromptTs = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.reactSetting = null;
        } else {
            this.reactSetting = Integer.valueOf(parcel.readInt());
        }
        this.videoIconVirtualUri = parcel.readString();
        this.shareQrcodeUri = parcel.readString();
        this.douplusToast = (DouplusToastStruct) parcel.readParcelable(DouplusToastStruct.class.getClassLoader());
        this.cvLevel = parcel.readString();
        if (parcel.readByte() == 0) {
            this.creatorLevel = null;
        } else {
            this.creatorLevel = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.isMirror = null;
        } else {
            this.isMirror = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.prExempt = null;
        } else {
            this.prExempt = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.avatarDecorationId = null;
        } else {
            this.avatarDecorationId = Long.valueOf(parcel.readLong());
        }
        this.rFansGroupInfo = (RFansGroupInfo) parcel.readParcelable(RFansGroupInfo.class.getClassLoader());
        this.avatar168x168 = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatar300x300 = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.openInsightTime = null;
        } else {
            this.openInsightTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.withStickEntry = null;
        } else {
            this.withStickEntry = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.stitchSetting = null;
        } else {
            this.stitchSetting = Integer.valueOf(parcel.readInt());
        }
        this.schoolAuth = parcel.readInt();
        this.showPrivacyBanner = parcel.readInt();
        this.showRelationBanner = parcel.readInt();
        this.showTelBookBanner = parcel.readInt();
        this.showFollowFansBanner = parcel.readInt();
        this.jobInformation = (JobInformation) parcel.readParcelable(JobInformation.class.getClassLoader());
        this.enableWish = parcel.readByte() != 0;
        this.showLocatedBanner = parcel.readInt();
        this.isFollowAsSubscription = parcel.readInt();
        this.isSubscriptionPublisher = parcel.readInt();
        this.mRoomDataStruct = (RoomData) parcel.readParcelable(RoomData.class.getClassLoader());
        this.mRoomDataResolved = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.signatureDisplayLines = null;
        } else {
            this.signatureDisplayLines = Integer.valueOf(parcel.readInt());
        }
        this.isFamiliar = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.isSeriesUser = null;
        } else {
            this.isSeriesUser = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.seriesCount = parcel.readInt();
        this.mediaCommentCount = parcel.readInt();
        this.friendRecommendCnt = parcel.readInt();
        this.recommendAgeStage = parcel.readInt();
        this.isTop = parcel.readByte() != 0;
        this.isTeenUser = parcel.readByte() != 0;
        this.albumCollectionCount = parcel.readInt();
        this.minorSubscribedCount = parcel.readInt();
        this.minorSubscribeStatus = parcel.readInt();
        this.minorAwemeCount = parcel.readInt();
        this.minorSubscribingCount = parcel.readInt();
        this.teenCollectionCount = parcel.readInt();
        this.interestTags = parcel.createTypedArrayList(InterestTag.CREATOR);
        this.minorBlockStatus = parcel.readInt();
        this.minorHeadAuditStatus = parcel.readInt();
        this.minorVerify = (TeenAuthorVerify) parcel.readParcelable(TeenAuthorVerify.class.getClassLoader());
        this.mUserEmotionProfile = (UserEmotionProfile) parcel.readParcelable(UserEmotionProfile.class.getClassLoader());
        this.authorSourceType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.minorSearchTag = null;
        } else {
            this.minorSearchTag = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.publishLandingTab = parcel.readInt();
        this.mRecLargeCardUserExtra = (RecLargeCardUserExtra) parcel.readParcelable(RecLargeCardUserExtra.class.getClassLoader());
        this.eCoverJumpUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.allowShare = null;
        } else {
            this.allowShare = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.ecomImSchema = parcel.readString();
        this.subTag = (SubTag) parcel.readParcelable(SubTag.class.getClassLoader());
        this.userTag = (UserTag) parcel.readParcelable(UserTag.class.getClassLoader());
        this.newFriendCount = parcel.readInt();
        this.userAdmireInfo = (UserAdmireInfo) parcel.readParcelable(UserAdmireInfo.class.getClassLoader());
        this.recommendIconType = parcel.readInt();
        this.closeFollowListGuide = parcel.readByte() != 0;
        this.commonInterest = parcel.readArrayList(User.class.getClassLoader());
        this.isCloseFriend = parcel.readInt();
        this.avatarIsDigged = parcel.readByte() != 0;
        this.isNotShow = parcel.readByte() != 0;
        this.imBubbleId = parcel.readLong();
        this.imBubbleSource = parcel.readInt();
        this.imBubbleExp = parcel.readLong();
        this.notSeenItemIdList = parcel.readArrayList(User.class.getClassLoader());
        this.notSeenItemIdListV2 = parcel.createStringArrayList();
        this.isFansToolBasicMode = parcel.readInt();
        this.mkey = parcel.readString();
        if (parcel.readByte() == 0) {
            this.isBlockingV2 = null;
        } else {
            this.isBlockingV2 = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.isBlockedV2 = null;
        } else {
            this.isBlockedV2 = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.commentInputCountLimit = parcel.readInt();
        this.webcastSpInfo = (WebcastSpInfo) parcel.readParcelable(WebcastSpInfo.class.getClassLoader());
        this.isSharingProfileUser = parcel.readInt();
        this.closeFriendType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.userWish = null;
        } else {
            this.userWish = Integer.valueOf(parcel.readInt());
        }
        this.realNameRebind = parcel.readInt();
        this.cfList = parcel.createStringArrayList();
        this.totalFavoritedNew = parcel.readLong();
        this.isProfileDigged = parcel.readByte() != 0;
        this.accountInfoUrl = parcel.readString();
        this.aiSingleChat = parcel.readInt();
        this.recommendReasonData = (RecommendReasonData) parcel.readParcelable(RecommendReasonData.class.getClassLoader());
        this.userVirtualCharacter = (UserVirtualCharacterStruct) parcel.readParcelable(UserVirtualCharacterStruct.class.getClassLoader());
        this.userVirtualEmotion = (UserVirtualEmotionStruct) parcel.readParcelable(UserVirtualEmotionStruct.class.getClassLoader());
        this.isClonexSpecialAllowUser = parcel.readByte() != 0;
        this.emotionalFriendsCount = parcel.readInt();
        this.hasVirtualAvatar = parcel.readByte() != 0;
        this.elfEmojiStatus = parcel.readInt();
        this.textExtra = parcel.createTypedArrayList(creator);
        this.postFilterInfo = (PostFilterInfo) parcel.readParcelable(PostFilterInfo.class.getClassLoader());
        this.userCenterAdjustment = (UserCenterAdjustment) parcel.readParcelable(UserCenterAdjustment.class.getClassLoader());
        this.isEcomShopGuide = parcel.readByte() != 0;
        this.ugFollowGuide = (FollowGuideStruct) parcel.readParcelable(FollowGuideStruct.class.getClassLoader());
        this.localAdsUserTag = parcel.readByte() != 0;
        this.showLocalRecLogo = parcel.readByte() != 0;
        this.userHadLocalAds = parcel.readByte() != 0;
        this.localAdsUserEntry = parcel.readInt();
        this.yummeStatisticsInfo = (YummeUserStatisticsStruct) parcel.readParcelable(YummeUserStatisticsStruct.class.getClassLoader());
        this.userType = parcel.readInt();
        this.cacheForProfile = parcel.readByte() != 0;
        this.hintBar = (HintBar) parcel.readParcelable(HintBar.class.getClassLoader());
        this.profileInfoStruct = (ProfileInfoStruct) parcel.readParcelable(ProfileInfoStruct.class.getClassLoader());
        this.recordEnterPersonalPageParams = parcel.readString();
        this.enableAiClone = parcel.readInt();
        this.aiCmtExposure = parcel.readInt();
        this.aiProfileInfo = (AIProfileInfo) parcel.readParcelable(AIProfileInfo.class.getClassLoader());
        this.schoolAuthedType = parcel.readInt();
        this.specialFollowStatus = parcel.readInt();
        this.showSpecialFollowButton = parcel.readInt();
        this.craftsmanRankStruct = (CraftsmanRankStruct) parcel.readParcelable(CraftsmanRankStruct.class.getClassLoader());
        this.banUserFunctions = parcel.readArrayList(User.class.getClassLoader());
        this.commentGroupShareBlock = parcel.readByte() != 0;
        this.coAllowLisType = parcel.readInt();
        this.followStatusErrCode = parcel.readInt();
        this.isYummeFollow = parcel.readByte() != 0;
        this.hasMemberShip = parcel.readByte() != 0;
        this.enableInnerLive = parcel.readByte() != 0;
        this.innerLiveType = parcel.readString();
        this.liveCardType = parcel.readString();
        this.dxUpgradedType = parcel.readInt();
        this.creatorTagList = parcel.createTypedArrayList(CreatorTag.CREATOR);
        this.dxVisibleSetPermission = parcel.readInt();
        this.xgUserId = parcel.readLong();
        this.mobileSearchVisible = parcel.readByte() != 0;
        this.formatData = parcel.readString();
        this.nowFormatData = (FormatData) parcel.readParcelable(FormatData.class.getClassLoader());
        this.formatDataHasParsed = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            this.isSubscribeMember = null;
        } else {
            this.isSubscribeMember = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.hideRecFollowButton = parcel.readByte() != 0;
        this.recUserRecallType = parcel.readString();
        if (parcel.readByte() == 0) {
            this.cfCheckinDays = null;
        } else {
            this.cfCheckinDays = Integer.valueOf(parcel.readInt());
        }
        this.accountCertInfo = parcel.readString();
        this.privateRelationList = parcel.createTypedArrayList(PrivateRelationStruct.CREATOR);
        this.mateRelation = (MateRelationStructData) parcel.readParcelable(MateRelationStructData.class.getClassLoader());
        this.familiarConfidence = parcel.readInt();
        this.storyTabEmpty = parcel.readByte() != 0;
        this.storyTabHint = parcel.readInt();
        this.storySubtabVersion = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.canCreatePublicGroup = null;
        } else {
            this.canCreatePublicGroup = Integer.valueOf(parcel.readInt());
        }
        this.groupShowConfig = parcel.readHashMap(User.class.getClassLoader());
        this.localAdsUserIdentity = parcel.readInt();
        this.enableCommentProtectionModeSetting = parcel.readInt();
        this.userSelectExtra = (UserSelectExtraStruct) parcel.readParcelable(UserSelectExtraStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.reachModuleLabelOrder = null;
        } else {
            this.reachModuleLabelOrder = Integer.valueOf(parcel.readInt());
        }
        this.mateAddPermission = parcel.readInt();
        this.socialNegativeUser = parcel.readInt();
        this.selectDataCentorPermission = parcel.readInt();
        this.privateCombine = parcel.readInt();
        this.publishTipsMoveUp = parcel.readInt();
        this.needPrivateAwemeCount = parcel.readInt();
        this.socialRealRelationType = parcel.readInt();
        this.profileNewFollowerNotice = (ProfileNewFollowerNotice) parcel.readParcelable(ProfileNewFollowerNotice.class.getClassLoader());
        this.douplusUserType = parcel.readInt();
    }

    public FormatData formatData() {
        return FormatData.transformStrToFormatData(this.formatData);
    }

    public Boolean getIsMixUser() {
        return Boolean.valueOf(this.isMixUser);
    }

    public boolean getIsSyncToutiao() {
        if (this.isSyncToutiao == 1) {
            return true;
        }
        return false;
    }

    public boolean getMinorSearchTag() {
        return this.minorSearchTag.booleanValue();
    }

    public boolean hasSignLiveAgreement() {
        if (this.liveAgreement == 1) {
            return true;
        }
        return false;
    }

    public boolean isContentLanguageDialogShown() {
        if (this.isContentLanguageDialogShown == 1) {
            return true;
        }
        return false;
    }

    public boolean isDxVisibleSetPermission() {
        if (this.dxVisibleSetPermission == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnableAiClone() {
        if (this.enableAiClone == 1) {
            return true;
        }
        return false;
    }

    public boolean isFacebookExpire() {
        return checkExpire(this.fbExpireTime);
    }

    public boolean isHasHelpDeskEntrance() {
        if (this.helpDeskInfo != null) {
            return true;
        }
        return false;
    }

    public boolean isHideTotalFavorited() {
        if (this.hideTotalFavorited == 1) {
            return true;
        }
        return false;
    }

    public boolean isNeedRecommend() {
        if (this.needRecommend == 1) {
            return true;
        }
        return false;
    }

    public boolean isNormalTopCommentPermissionGranted() {
        if (this.normalTopCommentPermission == 1) {
            return true;
        }
        return false;
    }

    public boolean isOverseaNewUser() {
        if (this.isOverSeaUser == 1) {
            return true;
        }
        return false;
    }

    public boolean isSecret() {
        if (this.secret == 1) {
            return true;
        }
        return false;
    }

    public boolean isShowSpecialFollowButton() {
        if (this.showSpecialFollowButton == 1) {
            return true;
        }
        return false;
    }

    public boolean isTwitterExpire() {
        return checkExpire(this.twExpireTime);
    }

    public boolean isYoutubeExpire() {
        return checkExpire(this.youtubeExpireTime);
    }

    public boolean canChangedXGPermission() {
        if (this.dxUpgradedType == 1 && !isSecret()) {
            return true;
        }
        return false;
    }

    public boolean getAdAuthorization() {
        CommerceUserInfo commerceUserInfo = this.commerceUserInfo;
        if (commerceUserInfo == null) {
            return false;
        }
        return commerceUserInfo.adAuthorization;
    }

    public boolean getCanCreatePublicGroup() {
        Integer num = this.canCreatePublicGroup;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public int getCloseFriendsCount() {
        List<String> list = this.cfList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getCreateTime() {
        Long l = this.createTime;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public String getImPigeonSchema() {
        ImToPigeonInfoStruct imToPigeonInfoStruct = this.imToPigeonInfo;
        if (imToPigeonInfoStruct != null) {
            return imToPigeonInfoStruct.getImPigeonSchema();
        }
        return "";
    }

    public String getImPigeonText() {
        ImToPigeonInfoStruct imToPigeonInfoStruct = this.imToPigeonInfo;
        if (imToPigeonInfoStruct != null) {
            return imToPigeonInfoStruct.getImPigeonText();
        }
        return "";
    }

    public String getImPigeonUserType() {
        ImToPigeonInfoStruct imToPigeonInfoStruct = this.imToPigeonInfo;
        if (imToPigeonInfoStruct != null) {
            return imToPigeonInfoStruct.getImPigeonUserType();
        }
        return "";
    }

    public long getLatestOrderTime() {
        Long l = this.latestOrderTime;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public boolean getOnlyCreateServiceGroup() {
        Integer num = this.canCreatePublicGroup;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public RelationClientStruct getRelationClientStruct() {
        if (this.relationClientStruct == null) {
            this.relationClientStruct = new RelationClientStruct();
        }
        return this.relationClientStruct;
    }

    public int getUnReadVideoCount() {
        UnReadVideoInfo unReadVideoInfo = this.unReadVideoInfo;
        if (unReadVideoInfo == null) {
            return 0;
        }
        return unReadVideoInfo.getUnReadCount();
    }

    public Map<String, Object> getValueContainer() {
        if (this.valueContainer == null) {
            this.valueContainer = new HashMap();
        }
        return this.valueContainer;
    }

    public boolean hasAdEntry() {
        CommerceUserInfo commerceUserInfo = this.commerceUserInfo;
        if (commerceUserInfo != null && commerceUserInfo.hasAdEntry) {
            return true;
        }
        return false;
    }

    public boolean isCanReward() {
        UserAdmireInfo userAdmireInfo = this.userAdmireInfo;
        if (userAdmireInfo != null && userAdmireInfo.getAuthorCanReward() == 1) {
            return true;
        }
        return false;
    }

    public boolean isFullUser() {
        if (getUserType() == 0) {
            return true;
        }
        return false;
    }

    public boolean isLive() {
        if (this.roomId != 0) {
            return true;
        }
        return false;
    }

    public boolean isUserEnterprise() {
        return !TextUtils.isEmpty(this.enterpriseVerifyReason);
    }

    public boolean shouldShowDouShopIcon() {
        if (this.withEcpEntry == 2) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public User m949clone() {
        try {
            return (User) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.User", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public UrlModel getDefaultAdCoverUrl() {
        if (C404380Fmb.LIZLLL(this.adCoverUrl)) {
            return null;
        }
        return this.adCoverUrl.get(0);
    }

    public String getLiveUid() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live");
        sb.append(this.uid);
        return StringBuilderCache.release(sb);
    }

    public FormatData getNowFormatData() {
        if (!this.formatDataHasParsed) {
            this.nowFormatData = FormatData.transformStrToFormatData(this.formatData);
            this.formatDataHasParsed = true;
        }
        return this.nowFormatData;
    }

    public Long getUnReadLastTime() {
        UnReadVideoInfo unReadVideoInfo = this.unReadVideoInfo;
        if (unReadVideoInfo == null) {
            return 0L;
        }
        return Long.valueOf(unReadVideoInfo.getLatestUnreadVideoCreatedTime());
    }

    public boolean isBusinessAccount() {
        Integer numIsBizAccount;
        UserCertInfo accountCertInfoStruct = getAccountCertInfoStruct();
        if (accountCertInfoStruct == null || (numIsBizAccount = accountCertInfoStruct.isBizAccount()) == null || numIsBizAccount.intValue() != 1) {
            return false;
        }
        return true;
    }

    public boolean isCanShowRewardTab() {
        UserAdmireInfo userAdmireInfo = this.userAdmireInfo;
        if (userAdmireInfo == null || userAdmireInfo.getAuthorCanReward() != 1 || this.userAdmireInfo.getRewardNoticeType() != 2) {
            return false;
        }
        return true;
    }

    public boolean isNewBusinessAccount() {
        List<Long> roleIds = getRoleIds();
        if (roleIds == null) {
            return false;
        }
        return roleIds.contains(54L);
    }

    public boolean isSecondStage() {
        List<CreatorTag> authorTagList = getAuthorTagList();
        if (authorTagList != null) {
            Iterator<CreatorTag> it = authorTagList.iterator();
            while (it.hasNext()) {
                if (it.next().getTagType() == 1) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean isUserMusician() {
        if (!TextUtils.isEmpty(this.enterpriseVerifyReason) && this.verificationType == 2) {
            return true;
        }
        return false;
    }

    public boolean isUserVerified() {
        if (TextUtils.isEmpty(this.customVerify) && TextUtils.isEmpty(this.weiboVerify)) {
            return false;
        }
        return true;
    }

    public UserCertInfo getAccountCertInfoStruct() {
        if (this.accountCertInfoStruct == null) {
            try {
                this.accountCertInfoStruct = (UserCertInfo) GsonProtectorUtils.fromJson(C09E0.LIZ(), this.accountCertInfo, UserCertInfo.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.User", "getAccountCertInfoStruct", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                this.accountCertInfoStruct = null;
            }
        }
        return this.accountCertInfoStruct;
    }

    public Map<String, UserPermissionStruct> getUserPermission() {
        if (this.userPermission == null && this.userPermissionStructList != null) {
            this.userPermission = new HashMap();
            for (UserPermissionStruct userPermissionStruct : this.userPermissionStructList) {
                this.userPermission.put(userPermissionStruct.key, userPermissionStruct);
            }
        }
        return this.userPermission;
    }

    public IRoom getRoom() {
        Lazy lazy = LiveAwemeRoomJsonCacheExp.LIZ;
        if (((Boolean) LiveAwemeRoomJsonCacheExp.LIZ.getValue()).booleanValue()) {
            try {
                IRoom iRoom = this.room;
                if (iRoom != null) {
                    String str = this.roomData;
                    int i = this.cacheRawDataHash;
                    if (str != null && i == str.hashCode()) {
                        return iRoom;
                    }
                } else {
                    String str2 = this.roomData;
                    if (!TextUtils.isEmpty(str2)) {
                        IRoom iRoom2 = (IRoom) C09E0.LIZ().fromJson(str2, Room.class);
                        setRoom(iRoom2);
                        this.cacheRawDataHash = str2.hashCode();
                        return iRoom2;
                    }
                }
                return this.room;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.User", "getRoom", "java/lang/Exception", ProfileManager.VERSION);
                return this.room;
            }
        }
        return this.room;
    }

    public User() {
        Boolean bool = Boolean.FALSE;
        this.shouldShowMentionSettingsEntrance = bool;
        this.birthdayHideLevel = 0;
        this.showMessageButton = true;
        this.mixCreatePermission = 0;
        this.mixCount = 0;
        this.autoMixCount = 0;
        this.recMixCount = 0;
        this.relationClientStruct = null;
        this.showFavoriteListOnItem = true;
        this.privateAccountReviewReminder = false;
        this.hasUnreadStory = null;
        this.isMixUser = true;
        this.roomParsed = bool;
        this.accountCertInfoStruct = null;
        this.disableOperateOfflineInfo = false;
        this.notShowBaseTag = false;
        this.noRecommendUser = false;
        this.userMode = -1;
        this.negativeTag = 0;
        this.awemeList = null;
        this.buttonType = 0;
        this.slimRoom = null;
        this.room = null;
        this.cacheRawDataHash = 0;
        this.roomIsManualSet = false;
        this.withDouEntry = true;
        this.showSubscription = false;
        this.hasSubscription = false;
        this.showAvatarDecorationEntrance = false;
        this.awemeHotsoonAuth = -1;
        this.userDisplayName = "";
        this.showPrivacyBanner = 0;
        this.showRelationBanner = 0;
        this.showTelBookBanner = 0;
        this.showFollowFansBanner = 0;
        this.enableWish = false;
        this.showLocatedBanner = 0;
        this.isFamiliar = false;
        this.isSeriesUser = Boolean.TRUE;
        this.seriesCount = 0;
        this.mediaCommentCount = 0;
        this.friendRecommendCnt = 0;
        this.recommendAgeStage = 0;
        this.isTop = false;
        this.isTeenUser = false;
        this.albumCollectionCount = 0;
        this.minorSubscribedCount = 0;
        this.minorSubscribeStatus = 0;
        this.minorAwemeCount = 0;
        this.minorSubscribingCount = 0;
        this.teenCollectionCount = 0;
        this.minorBlockStatus = 0;
        this.minorHeadAuditStatus = 1;
        this.authorSourceType = 1;
        this.minorSearchTag = bool;
        this.publishLandingTab = 0;
        this.recommendIconType = 0;
        this.isFansToolBasicMode = 0;
        this.updateUserFrom = null;
        this.realNameRebind = 0;
        this.aiSingleChat = 0;
        this.localAdsUserEntry = 0;
        this.userType = 0;
        this.enableAiClone = 0;
        this.aiCmtExposure = 0;
        this.specialFollowStatus = -1;
        this.nowFormatData = FormatData.transformStrToFormatData(this.formatData);
        this.formatDataHasParsed = false;
        this.isSubscribeMember = bool;
        this.cfCheckinDays = null;
        this.canCreatePublicGroup = null;
        this.groupShowConfig = null;
        this.socialRealRelationType = 0;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        String str = this.uid;
        int iHashCode27 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.shortId;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.nickname;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.remarkName;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (((i3 + iHashCode4) * 31) + this.gender) * 31;
        String str5 = this.signature;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        List<TextExtraStruct> list = this.signatureExtraList;
        if (list != null) {
            iHashCode6 = list.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str6 = this.birthday;
        if (str6 != null) {
            iHashCode7 = str6.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        UrlModel urlModel = this.avatarLarger;
        if (urlModel != null) {
            iHashCode8 = urlModel.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        UrlModel urlModel2 = this.avatarThumb;
        if (urlModel2 != null) {
            iHashCode9 = urlModel2.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        UrlModel urlModel3 = this.avatarMedium;
        if (urlModel3 != null) {
            iHashCode10 = urlModel3.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i10 = (i9 + iHashCode10) * 31;
        UrlModel urlModel4 = this.avatarVideoUri;
        if (urlModel4 != null) {
            iHashCode11 = urlModel4.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i11 = (i10 + iHashCode11) * 31;
        UrlModel urlModel5 = this.mosaicAvatar;
        if (urlModel5 != null) {
            iHashCode12 = urlModel5.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i12 = (((((((((((((((((((((((((i11 + iHashCode12) * 31) + this.allowStatus) * 31) + this.followStatus) * 31) + this.followerStatus) * 31) + (this.watchStatus ? 1 : 0)) * 31) + this.awemeCount) * 31) + this.momentTabCount) * 31) + this.mixCreatePermission) * 31) + this.followingCount) * 31) + this.followerCount) * 31) + this.collectCount) * 31) + this.friendCount) * 31) + this.favoritingCount) * 31;
        String str7 = this.imButtonText;
        if (str7 != null) {
            iHashCode13 = str7.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i13 = (((i12 + iHashCode13) * 31) + this.registerStatus) * 31;
        String str8 = this.thirdName;
        if (str8 != null) {
            iHashCode14 = str8.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i14 = (((((((((i13 + iHashCode14) * 31) + (this.hideSearch ? 1 : 0)) * 31) + (this.showFavoriteListOnItem ? 1 : 0)) * 31) + this.mAtType) * 31) + this.constellation) * 31;
        String str9 = this.city;
        if (str9 != null) {
            iHashCode15 = str9.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int i15 = (i14 + iHashCode15) * 31;
        String str10 = this.weiboVerify;
        if (str10 != null) {
            iHashCode16 = str10.hashCode();
        } else {
            iHashCode16 = 0;
        }
        int i16 = (i15 + iHashCode16) * 31;
        String str11 = this.customVerify;
        if (str11 != null) {
            iHashCode17 = str11.hashCode();
        } else {
            iHashCode17 = 0;
        }
        int i17 = (i16 + iHashCode17) * 31;
        String str12 = this.uniqueId;
        if (str12 != null) {
            iHashCode18 = str12.hashCode();
        } else {
            iHashCode18 = 0;
        }
        int i18 = (i17 + iHashCode18) * 31;
        ShareInfo shareInfo = this.shareInfo;
        if (shareInfo != null) {
            iHashCode19 = shareInfo.hashCode();
        } else {
            iHashCode19 = 0;
        }
        int i19 = (i18 + iHashCode19) * 31;
        ChallengeGuider challengeGuider = this.challengeGuider;
        if (challengeGuider != null) {
            iHashCode20 = challengeGuider.hashCode();
        } else {
            iHashCode20 = 0;
        }
        int i20 = (i19 + iHashCode20) * 31;
        String str13 = this.bindPhone;
        if (str13 != null) {
            iHashCode21 = str13.hashCode();
        } else {
            iHashCode21 = 0;
        }
        int i21 = (((i20 + iHashCode21) * 31) + (this.hasEmail ? 1 : 0)) * 31;
        Long l = this.createTime;
        if (l != null) {
            iHashCode22 = l.hashCode();
        } else {
            iHashCode22 = 0;
        }
        int i22 = (((((((((((((((((i21 + iHashCode22) * 31) + this.needRecommend) * 31) + (this.hideCity ? 1 : 0)) * 31) + this.secret) * 31) + (this.preventDownload ? 1 : 0)) * 31) + (this.showImageBubble ? 1 : 0)) * 31) + this.commentSetting) * 31) + this.duetSetting) * 31) + this.downloadSetting) * 31;
        String str14 = this.region;
        if (str14 != null) {
            iHashCode23 = str14.hashCode();
        } else {
            iHashCode23 = 0;
        }
        int i23 = (i22 + iHashCode23) * 31;
        String str15 = this.language;
        if (str15 != null) {
            iHashCode24 = str15.hashCode();
        } else {
            iHashCode24 = 0;
        }
        int i24 = (i23 + iHashCode24) * 31;
        String str16 = this.roomTypeTag;
        if (str16 != null) {
            iHashCode25 = str16.hashCode();
        } else {
            iHashCode25 = 0;
        }
        int i25 = (((i24 + iHashCode25) * 31) + this.userStoryCount) * 31;
        Long l2 = this.latestOrderTime;
        if (l2 != null) {
            iHashCode26 = l2.hashCode();
        } else {
            iHashCode26 = 0;
        }
        int i26 = (i25 + iHashCode26) * 31;
        ProfileStoryStruct profileStoryStruct = this.profileStoryStruct;
        if (profileStoryStruct != null) {
            iHashCode27 = profileStoryStruct.hashCode();
        }
        return ((((((((((((((((((((((i26 + iHashCode27) * 31) + this.userNotSee) * 31) + this.newFriendType) * 31) + this.albumCollectionCount) * 31) + this.minorSubscribedCount) * 31) + this.teenCollectionCount) * 31) + this.minorSubscribeStatus) * 31) + this.minorAwemeCount) * 31) + this.minorSubscribingCount) * 31) + this.minorBlockStatus) * 31) + this.minorHeadAuditStatus) * 31) + (this.minorSearchTag.booleanValue() ? 1 : 0);
    }

    public void setAcceptPrivatePolicy(boolean z) {
        this.acceptPrivatePolicy = z;
    }

    public void setAccountCertInfoStruct(UserCertInfo userCertInfo) {
        this.accountCertInfoStruct = userCertInfo;
    }

    public void setAccountRegion(String str) {
        this.accountRegion = str;
    }

    public void setAccountType(int i) {
        this.accountType = i;
    }

    public void setActivityUser(boolean z) {
        this.isActivityUser = z;
    }

    public void setAdCoverTitle(AdCoverTitle adCoverTitle) {
        this.adCoverTitle = adCoverTitle;
    }

    public void setAdCoverUrl(List<UrlModel> list) {
        this.adCoverUrl = list;
    }

    public void setAdFake(boolean z) {
        this.isAdFake = z;
    }

    public void setAdOrderId(String str) {
        this.adOrderId = str;
    }

    public void setAge(int i) {
        this.age = i;
    }

    public void setAgeStage(long j) {
        this.ageStage = j;
    }

    public void setAiCmtExposure(int i) {
        this.aiCmtExposure = i;
    }

    public void setAiProfileInfo(AIProfileInfo aIProfileInfo) {
        this.aiProfileInfo = aIProfileInfo;
    }

    public void setAlbumCollectionCount(int i) {
        this.albumCollectionCount = i;
    }

    public void setAllowStatus(int i) {
        this.allowStatus = i;
    }

    public void setAnchorScheduleGuideTxt(String str) {
        this.anchorScheduleGuideTxt = str;
    }

    public void setAtType(int i) {
        this.mAtType = i;
    }

    public void setAuthorSourceType(int i) {
        this.authorSourceType = i;
    }

    public void setAuthorityStatus(long j) {
        this.authorityStatus = j;
    }

    public void setAvatarAuditing(boolean z) {
        this.isAvatarAuditing = z;
    }

    public void setAvatarDecoration(AvatarDecoration avatarDecoration) {
        this.avatarDecoration = avatarDecoration;
    }

    public void setAvatarLarger(UrlModel urlModel) {
        this.avatarLarger = urlModel;
    }

    public void setAvatarMedium(UrlModel urlModel) {
        this.avatarMedium = urlModel;
    }

    public void setAvatarPendantLarger(UrlModel urlModel) {
        this.avatarPendantLarger = urlModel;
    }

    public void setAvatarPendantMedium(UrlModel urlModel) {
        this.avatarPendantMedium = urlModel;
    }

    public void setAvatarPendantThumb(UrlModel urlModel) {
        this.avatarPendantThumb = urlModel;
    }

    public void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public void setAvatarUpdateReminder(boolean z) {
        this.avatarUpdateReminder = z;
    }

    public void setAvatarVideoUri(UrlModel urlModel) {
        this.avatarVideoUri = urlModel;
    }

    public void setAwemeCount(int i) {
        this.awemeCount = i;
    }

    public void setAwemeCountCorrectionThreshold(int i) {
        this.awemeCountCorrectionThreshold = i;
    }

    public void setAwemeCover(UserAwemeCover userAwemeCover) {
        this.awemeCover = userAwemeCover;
    }

    public void setAwemeHotsoonAuth(int i) {
        this.awemeHotsoonAuth = i;
    }

    public void setAwemeHotsoonAuthRelation(int i) {
        this.awemeHotsoonAuthRelation = i;
    }

    public void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public void setBanUserFunctions(List<Integer> list) {
        this.banUserFunctions = list;
    }

    public void setBindPhone(String str) {
        this.bindPhone = str;
    }

    public void setBindedWeibo(boolean z) {
        this.isBindedWeibo = z;
    }

    public void setBioEmail(String str) {
        this.bioEmail = str;
    }

    public void setBioLocation(String str) {
        this.bioLocation = str;
    }

    public void setBioPermission(UserBioPermission userBioPermission) {
        this.bioPermission = userBioPermission;
    }

    public void setBioPhone(String str) {
        this.bioPhone = str;
    }

    public void setBioSecureUrl(String str) {
        this.bioSecureUrl = str;
    }

    public void setBioUrl(String str) {
        this.bioUrl = str;
    }

    public void setBirthday(String str) {
        this.birthday = str;
    }

    public void setBirthdayHideLevel(int i) {
        this.birthdayHideLevel = i;
    }

    public void setBizAccountInfo(BizAccountInfo bizAccountInfo) {
        this.bizAccountInfo = bizAccountInfo;
    }

    public void setBlock(boolean z) {
        this.isBlock = z;
    }

    public void setBlocked(boolean z) {
        this.isBlocked = z;
    }

    public void setBrandInfo(BlueVBrandInfo blueVBrandInfo) {
        this.brandInfo = blueVBrandInfo;
    }

    public void setBroadcasterRoomId(long j) {
        this.roomId = j;
    }

    public void setButtonType(int i) {
        this.buttonType = i;
    }

    public void setCacheForProfile(boolean z) {
        this.cacheForProfile = z;
    }

    public void setCanModifySchoolInfo(boolean z) {
        this.canModifySchoolInfo = z;
    }

    public void setCanShowFollowGuide(boolean z) {
        this.canShowFollowGuide = z;
    }

    public void setCancelType(int i) {
        this.cancelType = i;
    }

    public void setCardEntryControlsTipsInfo(CardEntryControlsTipsInfo cardEntryControlsTipsInfo) {
        this.cardEntryControlsTipsInfo = cardEntryControlsTipsInfo;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setChallengeGuider(ChallengeGuider challengeGuider) {
        this.challengeGuider = challengeGuider;
    }

    public void setChallengeList(List<Challenge> list) {
        this.challengeList = list;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public void setCloseFollowListGuide(boolean z) {
        this.closeFollowListGuide = z;
    }

    public void setCloseFriendType(int i) {
        this.closeFriendType = i;
    }

    public void setCollectCount(int i) {
        this.collectCount = i;
    }

    public void setCollegeName(String str) {
        this.collegeName = str;
    }

    public void setCommentFilterStatus(int i) {
        this.commentFilterStatus = i;
    }

    public void setCommentInputGuide(String str) {
        this.commentInputGuide = str;
    }

    public void setCommentSetting(int i) {
        this.commentSetting = i;
    }

    public void setCommerceInfo(CommerceInfo commerceInfo) {
        this.commerceInfo = commerceInfo;
    }

    public void setCommerceUserLevel(int i) {
        this.commerceUserLevel = i;
    }

    public void setConstellation(int i) {
        this.constellation = i;
    }

    public void setContactName(String str) {
        this.contactName = str;
    }

    public void setContentLanguageDialogShown(boolean z) {
        this.isContentLanguageDialogShown = z ? 1 : 0;
    }

    public void setContentPaidRecord(int i) {
        this.contentPaidRecord = i;
    }

    public void setCooperationCodeInfo(CooperationCodeInfo cooperationCodeInfo) {
        this.cooperationCodeInfo = cooperationCodeInfo;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCoverColour(String str) {
        this.coverColour = str;
    }

    public void setCoverInfo(CoverAndHeadImageInfo coverAndHeadImageInfo) {
        this.coverInfo = coverAndHeadImageInfo;
    }

    public void setCoverUrls(List<UrlModel> list) {
        this.coverUrls = list;
    }

    public void setCreateTime(Long l) {
        this.createTime = l;
    }

    public void setCustomVerify(String str) {
        this.customVerify = str;
    }

    public void setDisableOperateOfflineInfo(boolean z) {
        this.disableOperateOfflineInfo = z;
    }

    public void setDisableSetRemarkName(boolean z) {
        this.disableSetRemarkName = z;
    }

    public void setDisciplineMember(boolean z) {
        this.isDisciplineMember = z;
    }

    public void setDisplayCommonRelationType(int i) {
        this.displayCommonRelationType = i;
    }

    public void setDisplayWvalantineActivityEntry(boolean z) {
        this.displayWvalantineActivityEntry = z;
    }

    public void setDistrict(String str) {
        this.district = str;
    }

    public void setDongtaiCount(int i) {
        this.dongtai_count = i;
    }

    public void setDouManager(boolean z) {
        this.isDouManager = z;
    }

    public void setDouPlusShareLocation(int i) {
        this.douPlusShareLocation = i;
    }

    public void setDownloadSetting(int i) {
        this.downloadSetting = i;
    }

    public void setDuetSetting(int i) {
        this.duetSetting = i;
    }

    public void setDynamicCover(UserAwemeCover userAwemeCover) {
        this.dynamicCover = userAwemeCover;
    }

    public void setEcomEntranceSchema(String str) {
        this.ecomEntranceSchema = str;
    }

    public void setEducation(int i) {
        this.education = i;
    }

    public void setEffectArtist(boolean z) {
        this.isEffectArtist = z;
    }

    public void setEffectArtistDetail(EffectArtistDetail effectArtistDetail) {
        this.effectArtistDetail = effectArtistDetail;
    }

    public void setElfEmojiStatus(int i) {
        this.elfEmojiStatus = i;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setEmailVerified(boolean z) {
        this.isEmailVerified = z;
    }

    public void setEnableChangeHometown(boolean z) {
        this.enableChangeHometown = z;
    }

    public void setEnableInnerLive(boolean z) {
        this.enableInnerLive = z;
    }

    public void setEnableWish(boolean z) {
        this.enableWish = z;
    }

    public void setEnrollYear(String str) {
        this.enrollYear = str;
    }

    public void setEnterpriseUserInfo(EnterpriseUserInfo enterpriseUserInfo) {
        this.enterpriseUserInfo = enterpriseUserInfo;
    }

    public void setEnterpriseVerifyReason(String str) {
        this.enterpriseVerifyReason = str;
    }

    public void setFamiliar(boolean z) {
        this.isFamiliar = z;
    }

    public void setFamiliarConfidence(int i) {
        this.familiarConfidence = i;
    }

    public void setFansCount(int i) {
        this.fansCount = i;
    }

    public void setFastComments(FastComments fastComments) {
        this.fastComments = fastComments;
    }

    public void setFavoriteOnItemPermission(int i) {
        this.favoriteOnItemPermission = i;
    }

    public void setFavoritingCount(int i) {
        this.favoritingCount = i;
    }

    public void setFbExpireTime(long j) {
        this.fbExpireTime = j;
    }

    public void setFlowcardMember(boolean z) {
        this.isFlowcardMember = z;
    }

    public void setFollowBtnType(int i) {
        this.followButtonType = i;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setFollowStatusErrCode(int i) {
        this.followStatusErrCode = i;
    }

    public void setFollowVerifyStatus(int i) {
        this.followVerifyStatus = i;
    }

    public void setFollowerCount(int i) {
        this.followerCount = i;
    }

    public void setFollowerDetailList(List<FollowerDetail> list) {
        this.followerDetailList = list;
    }

    public void setFollowerReqStatus(int i) {
        this.followerReqStatus = i;
    }

    public void setFollowerStatus(int i) {
        this.followerStatus = i;
    }

    public void setFollowingCount(int i) {
        this.followingCount = i;
    }

    public void setForcePrivateAccount(boolean z) {
        this.forcePrivateAccount = z;
    }

    public void setFriendCount(int i) {
        this.friendCount = i;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public void setGoogleAccount(String str) {
        this.googleAccount = str;
    }

    public void setHandleModified(long j) {
        this.unique_id_modify_time = j;
    }

    public void setHasEmail(boolean z) {
        this.hasEmail = z;
    }

    public void setHasEverOver1KFans(boolean z) {
        this.hasEverOver1KFans = z;
    }

    public void setHasFacebookToken(boolean z) {
        this.hasFacebookToken = z;
    }

    public void setHasMedal(boolean z) {
        this.hasMedal = z;
    }

    public void setHasOrders(boolean z) {
        this.hasOrders = z;
    }

    public void setHasStory(boolean z) {
        this.hasStory = z;
    }

    public void setHasSubscription(boolean z) {
        this.hasSubscription = z;
    }

    public void setHasTwitterToken(boolean z) {
        this.hasTwitterToken = z;
    }

    public void setHasYoutubeToken(boolean z) {
        this.hasYoutubeToken = z;
    }

    public void setHideCity(boolean z) {
        this.hideCity = z;
    }

    public void setHideFollowingFollowerList(int i) {
        this.hideFollowingFollowerList = i;
    }

    public void setHideSearch(boolean z) {
        this.hideSearch = z;
    }

    public void setHideShootButton(boolean z) {
        this.hideShootButton = z;
    }

    public void setHintBar(HintBar hintBar) {
        this.hintBar = hintBar;
    }

    public void setHometownFellowship(String str) {
        this.hometownFellowship = str;
    }

    public void setHometownStruct(HometownStruct hometownStruct) {
        this.hometownStruct = hometownStruct;
    }

    public void setHometownVisible(int i) {
        this.hometownVisible = i;
    }

    public void setHonorStruct(HonorStruct honorStruct) {
        this.honorStruct = honorStruct;
    }

    public void setIdentityTagList(List<IdentityTagInfo> list) {
        this.identityTagList = list;
    }

    public void setImBubbleExp(long j) {
        this.imBubbleExp = j;
    }

    public void setImBubbleId(long j) {
        this.imBubbleId = j;
    }

    public void setImBubbleSource(int i) {
        this.imBubbleSource = i;
    }

    public void setImButtonText(String str) {
        this.imButtonText = str;
    }

    public void setImToPigeonInfoStruct(ImToPigeonInfoStruct imToPigeonInfoStruct) {
        this.imToPigeonInfo = imToPigeonInfoStruct;
    }

    public void setImageExempt(boolean z) {
        this.imageExempt = z;
    }

    public void setInfringementReportRemindInfo(InfringementReportRemindInfo infringementReportRemindInfo) {
        this.infringementReportRemindInfo = infringementReportRemindInfo;
    }

    public void setInnerLiveType(String str) {
        this.innerLiveType = str;
    }

    public void setInsId(String str) {
        this.insId = str;
    }

    public void setIpLocation(String str) {
        this.ipLocation = str;
    }

    public void setIsCloseFriend(int i) {
        this.isCloseFriend = i;
    }

    public void setIsCreater(boolean z) {
        this.isCreater = z;
    }

    public void setIsFansToolBasicMode(int i) {
        this.isFansToolBasicMode = i;
    }

    public void setIsFollowAsSubscription(int i) {
        this.isFollowAsSubscription = i;
    }

    public void setIsGovMediaVip(boolean z) {
        this.mIsGovMediaVip = z;
    }

    public void setIsNotShow(boolean z) {
        this.isNotShow = z;
    }

    public void setIsOldDouplusUser(boolean z) {
        this.isOldDouplusUser = z;
    }

    public void setIsShowFansLuckyDraw(int i) {
        this.isShowFansLuckyDraw = i;
    }

    public void setIsSubscriptionPublisher(int i) {
        this.isSubscriptionPublisher = i;
    }

    public void setIsSyncToutiao(int i) {
        this.isSyncToutiao = i;
    }

    public void setIsTop(boolean z) {
        this.isTop = z;
    }

    public void setIsoCountryCode(String str) {
        this.isoCountryCode = str;
    }

    public void setJobInformation(JobInformation jobInformation) {
        this.jobInformation = jobInformation;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setLatestOrderTime(Long l) {
        this.latestOrderTime = l;
    }

    public void setLatestStoryCover(List<UrlModel> list) {
        this.latestStoryCover = list;
    }

    public void setLifeCommerce(LifeCommerceStruct lifeCommerceStruct) {
        this.lifeCommerce = lifeCommerceStruct;
    }

    public void setLifeStyle(boolean z) {
        this.lifeStyle = z;
    }

    public void setLiveAgreement(int i) {
        this.liveAgreement = i;
    }

    public void setLiveAnchorInfo(LiveAnchorInfo liveAnchorInfo) {
        this.liveAnchorInfo = liveAnchorInfo;
    }

    public void setLiveCardType(String str) {
        this.liveCardType = str;
    }

    public void setLoginPlatform(int i) {
        this.loginPlatform = i;
    }

    public void setMateAddPermission(int i) {
        this.mateAddPermission = i;
    }

    public void setMateCount(int i) {
        this.mateCount = i;
    }

    public void setMateRelation(MateRelationStructData mateRelationStructData) {
        this.mateRelation = mateRelationStructData;
    }

    public void setMaxFansCount(int i) {
        this.maxFansCount = i;
    }

    public void setMaxFollowerCount(int i) {
        this.maxFollowerCount = i;
    }

    public void setMcnName(String str) {
        this.mcnName = str;
    }

    public void setMinor(boolean z) {
        this.isMinor = z;
    }

    public void setMinorAwemeCount(int i) {
        this.minorAwemeCount = i;
    }

    public void setMinorBlockStatus(int i) {
        this.minorBlockStatus = i;
    }

    public void setMinorHeadAuditStatus(int i) {
        this.minorHeadAuditStatus = i;
    }

    public void setMinorMode(boolean z) {
        this.minorMode = z;
    }

    public void setMinorSubscribeStatus(int i) {
        this.minorSubscribeStatus = i;
    }

    public void setMinorSubscribedCount(int i) {
        this.minorSubscribedCount = i;
    }

    public void setMinorSubscribingCount(int i) {
        this.minorSubscribingCount = i;
    }

    public int setMixCount(int i) {
        this.mixCount = i;
        return i;
    }

    public void setMobileSearchVisible(boolean z) {
        this.mobileSearchVisible = z;
    }

    public void setModuleDiffConf(ModuleDiffConf moduleDiffConf) {
        this.moduleDiffConf = moduleDiffConf;
    }

    public void setMomentTabCount(int i) {
        this.momentTabCount = i;
    }

    public void setMosaicAvatar(UrlModel urlModel) {
        this.mosaicAvatar = urlModel;
    }

    public void setMusicComplianceAccount(int i) {
        this.musicComplianceAccount = i;
    }

    public void setNameField(String str) {
        this.nameField = str;
    }

    public void setNearbyActive(boolean z) {
        this.showNearbyActive = z;
    }

    public void setNeedAddrCard(boolean z) {
        this.needAddrCard = z;
    }

    public void setNeedPoints(List<NeedPointStruct> list) {
        this.needPoints = list;
    }

    public void setNeedRecommend(boolean z) {
        this.needRecommend = z ? 1 : 0;
    }

    public void setNegativeSocialUserType(int i) {
        this.negativeSocialUserType = i;
    }

    public void setNegativeTag(int i) {
        this.negativeTag = i;
    }

    public void setNeiguangShield(int i) {
        this.neiguangShield = i;
    }

    public void setNewAwemehtsGreetCount(int i) {
        this.newAwemehtsGreetCount = i;
    }

    public void setNewFriendCount(int i) {
        this.newFriendCount = i;
    }

    public void setNewFriendType(int i) {
        this.newFriendType = i;
    }

    public void setNewRecommend(boolean z) {
        this.isNewRecommend = z;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setNicknameUpdateReminder(boolean z) {
        this.nicknameUpdateReminder = z;
    }

    public void setNoRecommendUser(boolean z) {
        this.noRecommendUser = z;
    }

    public void setNormalTopCommentPermission(int i) {
        this.normalTopCommentPermission = i;
    }

    public void setNotSeenItemIdList(List<Long> list) {
        this.notSeenItemIdList = list;
    }

    public void setNotSeenItemIdListV2(List<String> list) {
        this.notSeenItemIdListV2 = list;
    }

    public void setNotShowBaseTag(boolean z) {
        this.notShowBaseTag = z;
    }

    public void setNotifyPrivateAccount(int i) {
        this.notifyPrivateAccount = i;
    }

    public void setNowFormatData(FormatData formatData) {
        this.nowFormatData = formatData;
    }

    public void setOfflineInfoList(List<OfflineInfo> list) {
        this.offlineInfoList = list;
    }

    public void setOriginalMusician(OriginalMusician originalMusician) {
        this.originalMusician = originalMusician;
    }

    public void setPersonalTagList(List<PersonalTagStruct> list) {
        this.personalTagList = list;
    }

    public void setPhoneBinded(boolean z) {
        this.isPhoneBinded = z;
    }

    public void setPlatformInfos(List<PlatformInfo> list) {
        this.platformInfos = list;
    }

    public void setPostDefaultDownloadSetting(boolean z) {
        this.postDefaultDownloadSetting = z;
    }

    public void setPreventDownload(boolean z) {
        this.preventDownload = z;
    }

    public void setPrivateAwemeCount(int i) {
        this.privateAwemeCount = i;
    }

    public void setProfileCompletion(float f) {
        this.profileCompletion = f;
    }

    public void setProfileInfoStruct(ProfileInfoStruct profileInfoStruct) {
        this.profileInfoStruct = profileInfoStruct;
    }

    public void setProfileMobParams(List<ProfileMobBean> list) {
        this.profileMobParams = list;
    }

    public void setProfileStoryStruct(ProfileStoryStruct profileStoryStruct) {
        this.profileStoryStruct = profileStoryStruct;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public void setQuickShopInfo(QuickShopInfo quickShopInfo) {
        this.quickShopInfo = quickShopInfo;
    }

    public void setRecLargeCardUserExtra(RecLargeCardUserExtra recLargeCardUserExtra) {
        this.mRecLargeCardUserExtra = recLargeCardUserExtra;
    }

    public void setRecMixCount(int i) {
        this.recMixCount = i;
    }

    public void setRecType(String str) {
        this.recType = str;
    }

    public void setRecommendAwemeItems(List<RecommendAwemeItem> list) {
        this.recommendAwemeItems = list;
    }

    public void setRecommendIconType(int i) {
        this.recommendIconType = i;
    }

    public void setRecommendReason(String str) {
        this.recommendReason = str;
    }

    public void setRecommendReasonData(RecommendReasonData recommendReasonData) {
        this.recommendReasonData = recommendReasonData;
    }

    public void setRecommendReasonRelation(String str) {
        this.recommendReasonRelation = str;
    }

    public void setRecommendScore(double d) {
        this.recommendScore = d;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRegisterFrom(String str) {
        this.registerFrom = str;
    }

    public void setRegisterStatus(int i) {
        this.registerStatus = i;
    }

    public void setRegisterTime(long j) {
        this.registerTime = j;
    }

    public void setRelationLabel(String str) {
        this.relationLabel = str;
    }

    public void setRelativeUserInfos(List<RelationLabelUser> list) {
        this.relativeUserInfos = list;
    }

    public void setRemarkName(String str) {
        this.remarkName = str;
    }

    public void setRepinedCountStrategy(int i) {
        this.repinedCountStrategy = i;
    }

    public void setRepostCount(int i) {
        this.repostCount = i;
    }

    public void setReqLogId(String str) {
        this.reqLogId = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setRiskCommentUser(boolean z) {
        this.isRiskCommentUser = z;
    }

    public void setRiskNoticeText(String str) {
        this.riskNoticeText = str;
    }

    public void setRoleId(long j) {
        this.roleId = j;
    }

    public void setRoleIds(List<Long> list) {
        this.roleIds = list;
    }

    public void setRoleTag(String str) {
        this.roleTag = str;
    }

    public void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public void setRoomData(String str) {
        this.roomData = str;
    }

    public void setRoomDataResolved(boolean z) {
        this.mRoomDataResolved = z;
    }

    public void setSchoolAuth(int i) {
        this.schoolAuth = i;
    }

    public void setSchoolAuthedType(int i) {
        this.schoolAuthedType = i;
    }

    public void setSchoolCategory(long j) {
        this.schoolCategory = j;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public void setSchoolInfoShowRange(int i) {
        this.schoolInfoShowRange = i;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public void setSchoolPoiId(String str) {
        this.schoolPoiId = str;
    }

    public void setSchoolType(int i) {
        this.schoolType = i;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setSecret(boolean z) {
        this.secret = z ? 1 : 0;
    }

    public void setServerFeatureForClientAi(String str) {
        this.serverFeatureForClientAi = str;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setSharingProfileUser(int i) {
        this.isSharingProfileUser = i;
    }

    public void setShieldCommentNotice(int i) {
        this.shieldCommentNotice = i;
    }

    public void setShieldDiggNotice(int i) {
        this.shieldDiggNotice = i;
    }

    public void setShieldFollowNotice(int i) {
        this.shieldFollowNotice = i;
    }

    public void setShortId(String str) {
        this.shortId = str;
    }

    public void setShouldShowMentionSettingsEntrance(Boolean bool) {
        this.shouldShowMentionSettingsEntrance = bool;
    }

    public void setShould_write_impr(boolean z) {
        this.shouldWriteImpr = z;
    }

    public void setShowArtistPlaylist(int i) {
        this.showArtistPlaylist = i;
    }

    public void setShowEffectList(boolean z) {
        this.showEffectList = z;
    }

    public void setShowFavoriteList(boolean z) {
        this.showFavoriteList = z;
    }

    public void setShowFavoriteListOnItem(boolean z) {
        this.showFavoriteListOnItem = z;
    }

    public void setShowFollowFansBanner(int i) {
        this.showFollowFansBanner = i;
    }

    public void setShowGenderStrategy(int i) {
        this.showGenderStrategy = i;
    }

    public void setShowImageBubble(boolean z) {
        this.showImageBubble = z;
    }

    public void setShowLocatedBanner(int i) {
        this.showLocatedBanner = i;
    }

    public void setShowMessageButton(boolean z) {
        this.showMessageButton = z;
    }

    public void setShowMusicianCard(int i) {
        this.showMusicianCard = i;
    }

    public void setShowPrivacyBanner(int i) {
        this.showPrivacyBanner = i;
    }

    public void setShowRelationBanner(int i) {
        this.showRelationBanner = i;
    }

    public void setShowSubscription(boolean z) {
        this.showSubscription = z;
    }

    public void setShowTelBookBanner(int i) {
        this.showTelBookBanner = i;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setSignatureExtraList(List<TextExtraStruct> list) {
        this.signatureExtraList = list;
    }

    public void setSignatureLanguage(String str) {
        this.signatureLanguage = str;
    }

    public void setSlimRoom(Object obj) {
        this.slimRoom = obj;
    }

    public void setSocialNegativeUser(int i) {
        this.socialNegativeUser = i;
    }

    public void setSocialRealRelationType(int i) {
        this.socialRealRelationType = i;
    }

    public void setSpecialFollowStatus(int i) {
        this.specialFollowStatus = i;
    }

    public void setSpecialPeopleLabels(List<String> list) {
        this.specialPeopleLabels = list;
    }

    public void setSprintSupportUserInfo(HotSearchSprintStruct hotSearchSprintStruct) {
        this.sprintSupportUserInfo = hotSearchSprintStruct;
    }

    public void setStar(boolean z) {
        this.isStar = z;
    }

    public void setStarActivityEntrance(StarActivityEntrance starActivityEntrance) {
        this.starActivityEntrance = starActivityEntrance;
    }

    public void setStarBillboardInfo(StarBillBoardInfoStruct starBillBoardInfoStruct) {
        this.starBillboardInfo = starBillBoardInfoStruct;
    }

    public void setStarBillboardRank(int i) {
        this.starBillboardRank = i;
    }

    public void setStarUseNewDownload(boolean z) {
        this.starUseNewDownload = z;
    }

    public void setStoryBlockInfo(StoryBlockInfo storyBlockInfo) {
        this.storyBlockInfo = storyBlockInfo;
    }

    public void setStoryCount(int i) {
        this.storyCount = i;
    }

    public void setStoryExpiredGuide(boolean z) {
        this.storyExpiredGuide = z;
    }

    public void setStoryOpen(boolean z) {
        this.storyOpen = z;
    }

    public void setStorySunRoofStruct(StorySunRoofStruct storySunRoofStruct) {
        this.storySunRoofStruct = storySunRoofStruct;
    }

    public void setSubTag(SubTag subTag) {
        this.subTag = subTag;
    }

    public void setTabSetting(TabSetting tabSetting) {
        this.tabSetting = tabSetting;
    }

    public void setTabType(int i) {
        this.tabType = i;
    }

    public void setTaskToken(String str) {
        this.taskToken = str;
    }

    public void setTeenAuthorVerifyInfo(TeenAuthorVerify teenAuthorVerify) {
        this.minorVerify = teenAuthorVerify;
    }

    public void setThemeColors(ThemeColors themeColors) {
        this.themeColors = themeColors;
    }

    public void setThirdName(String str) {
        this.thirdName = str;
    }

    public void setTopFollowUnreadStruct(TopFollowUnreadStruct topFollowUnreadStruct) {
        this.topFollowUnreadStruct = topFollowUnreadStruct;
    }

    public void setTotalFavorited(long j) {
        this.totalFavorited = j;
    }

    public void setTotalFavoritedCorrectionThreshold(int i) {
        this.totalFavoritedCorrectionThreshold = i;
    }

    public void setTwExpireTime(long j) {
        this.twExpireTime = j;
    }

    public void setTwitterId(String str) {
        this.twitterId = str;
    }

    public void setTwitterName(String str) {
        this.twitterName = str;
    }

    public void setTypeLabels(List<Long> list) {
        this.typeLabels = list;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUnReadVideoInfo(UnReadVideoInfo unReadVideoInfo) {
        this.unReadVideoInfo = unReadVideoInfo;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public void setUniqueIdUpdateReminder(boolean z) {
        this.uniqueIdUpdateReminder = z;
    }

    public void setUpdateUserFrom(String str) {
        this.updateUserFrom = str;
    }

    public void setUrgeDetail(UrgeStruct urgeStruct) {
        this.urgeDetail = urgeStruct;
    }

    public void setUseRipEntry(UserRipEntryStruct userRipEntryStruct) {
        this.useRipEntry = userRipEntryStruct;
    }

    public void setUserAdmireInfo(UserAdmireInfo userAdmireInfo) {
        this.userAdmireInfo = userAdmireInfo;
    }

    public void setUserCancelled(boolean z) {
        this.userCancelled = z;
    }

    public void setUserDisplayName(String str) {
        this.userDisplayName = str;
    }

    public void setUserHonor(UserHonor userHonor) {
        this.userHonor = userHonor;
    }

    public void setUserMode(int i) {
        this.userMode = i;
    }

    public void setUserNotSee(int i) {
        this.userNotSee = i;
    }

    public void setUserNotShow(int i) {
        this.userNotShow = i;
    }

    public void setUserPeriod(int i) {
        this.userPeriod = i;
    }

    public void setUserPermissionStructList(List<UserPermissionStruct> list) {
        this.userPermissionStructList = list;
    }

    public void setUserProfileCooperationStruct(UserProfileCooperationStruct userProfileCooperationStruct) {
        this.userProfileCooperationStruct = userProfileCooperationStruct;
    }

    public void setUserProfileShowStruct(UserProfileShowStruct userProfileShowStruct) {
        this.userProfileShowStruct = userProfileShowStruct;
    }

    public void setUserRate(int i) {
        this.userRate = i;
    }

    public void setUserRateRemindInfo(UserRateRemindInfo userRateRemindInfo) {
        this.userRateRemindInfo = userRateRemindInfo;
    }

    public void setUserStoryCount(int i) {
        this.userStoryCount = i;
    }

    public void setUserTag(UserTag userTag) {
        this.userTag = userTag;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public void setValueContainer(Map<String, Object> map) {
        this.valueContainer = map;
    }

    public void setVerificationType(int i) {
        this.verificationType = i;
    }

    public void setVerifyInfo(String str) {
        this.verifyInfo = str;
    }

    public void setVerifyStatus(int i) {
        this.verifyStatus = i;
    }

    public void setVideoCover(VideoCover videoCover) {
        this.videoCover = videoCover;
    }

    public void setVxeTag(int i) {
        this.vxeTag = i;
    }

    public void setWatchStatus(boolean z) {
        this.watchStatus = z;
    }

    public void setWebcastSpInfo(WebcastSpInfo webcastSpInfo) {
        this.webcastSpInfo = webcastSpInfo;
    }

    public void setWeiboNickname(String str) {
        this.weiboNickname = str;
    }

    public void setWeiboSchema(String str) {
        this.weiboSchema = str;
    }

    public void setWeiboUrl(String str) {
        this.weiboUrl = str;
    }

    public void setWeiboVerify(String str) {
        this.weiboVerify = str;
    }

    public void setWhiteCoverUrl(List<UrlModel> list) {
        this.whiteCoverUrl = list;
    }

    public void setWithCommerceEnterpriseTabEntry(boolean z) {
        this.withCommerceEnterpriseTabEntry = z;
    }

    public void setWithCommerceEntry(boolean z) {
        this.withCommerceEntry = z;
    }

    public void setWithCommerceNewbieTask(boolean z) {
        this.withCommerceNewbieTask = z;
    }

    public void setWithDouEntry(boolean z) {
        this.withDouEntry = z;
    }

    public void setWithDouplusEntry(boolean z) {
        this.withDouplusEntry = z;
    }

    public void setWithFusionShopEntry(boolean z) {
        this.withFusionShopEntry = z;
    }

    public void setWithItemCommerceEntry(boolean z) {
        this.withItemCommerceEntry = z;
    }

    public void setWithLubanEntry(boolean z) {
        this.withLubanEntry = z;
    }

    public void setWithNewGoods(boolean z) {
        this.withNewGoods = z;
    }

    public void setWithShopEntry(boolean z) {
        this.withShopEntry = z;
    }

    public void setWxTag(int i) {
        this.wxTag = i;
    }

    public void setXmasUnlockCount(int i) {
        this.xmasUnlockCount = i;
    }

    public void setYouTubeLastRefreshTime(long j) {
        this.youTubeLastRefreshTime = j;
    }

    public void setYouTubeRefreshToken(String str) {
        this.youTubeRefreshToken = str;
    }

    public void setYoutubeChannelId(String str) {
        this.youtubeChannelId = str;
    }

    public void setYoutubeChannelTitle(String str) {
        this.youtubeChannelTitle = str;
    }

    public void setYoutubeExpireTime(long j) {
        this.youtubeExpireTime = j;
    }

    public void setZeroPostUserTask(ZeroPostUserTask zeroPostUserTask) {
        this.zeroPostUserTask = zeroPostUserTask;
    }

    public void setmHotListStruct(HotListStruct hotListStruct) {
        this.mHotListStruct = hotListStruct;
    }

    public void setHasUnreadStory(boolean z) {
        this.hasUnreadStory = Boolean.valueOf(z);
    }

    public void setMinorSearchTag(boolean z) {
        this.minorSearchTag = Boolean.valueOf(z);
    }

    public void setRoomDataStruct(RoomData roomData) {
        this.mRoomDataStruct = roomData;
        setRoomDataResolved(true);
    }

    public void setShowMusicianCardInSidebar(int i) {
        this.showMusicianCardInSidebar = Integer.valueOf(i);
    }

    public void setUnReadVideoCount(int i) {
        UnReadVideoInfo unReadVideoInfo = this.unReadVideoInfo;
        if (unReadVideoInfo != null) {
            unReadVideoInfo.setUnReadCount(i);
        }
    }

    public void setUserAge(int i) {
        this.userAge = Integer.valueOf(i);
    }

    public void setAdAuthorization(boolean z) {
        if (this.commerceUserInfo == null) {
            this.commerceUserInfo = new CommerceUserInfo();
        }
        this.commerceUserInfo.adAuthorization = z;
    }

    private boolean checkExpire(long j) {
        if ((System.currentTimeMillis() / 1000) - j > 0) {
            return true;
        }
        return false;
    }

    public PlatformInfo getPlatformInfo(String str) {
        List<PlatformInfo> list;
        if (!TextUtils.isEmpty(str) && (list = this.platformInfos) != null) {
            for (PlatformInfo platformInfo : list) {
                if (str.equals(platformInfo.getPatformName())) {
                    return platformInfo;
                }
            }
            return null;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User user = (User) obj;
        if (this.gender != user.gender || this.allowStatus != user.allowStatus || this.followStatus != user.followStatus || this.followerStatus != user.followerStatus || this.watchStatus != user.watchStatus || this.awemeCount != user.awemeCount || this.momentTabCount != user.momentTabCount || this.mixCreatePermission != user.mixCreatePermission || this.followingCount != user.followingCount || this.followerCount != user.followerCount || this.maxFollowerCount != user.maxFollowerCount || this.maxFansCount != user.maxFansCount || this.collectCount != user.collectCount || this.friendCount != user.friendCount || this.totalFavorited != user.totalFavorited || this.favoritingCount != user.favoritingCount || this.imButtonText != user.imButtonText || this.registerStatus != user.registerStatus || this.hideSearch != user.hideSearch || this.showFavoriteListOnItem != user.showFavoriteListOnItem || this.mAtType != user.mAtType || this.constellation != user.constellation || this.needRecommend != user.needRecommend || this.hideCity != user.hideCity || this.secret != user.secret || this.userStoryCount != user.userStoryCount) {
            return false;
        }
        String str = this.uid;
        if (str != null) {
            if (!str.equals(user.uid)) {
                return false;
            }
        } else if (user.uid != null) {
            return false;
        }
        String str2 = this.shortId;
        if (str2 != null) {
            if (!str2.equals(user.shortId)) {
                return false;
            }
        } else if (user.shortId != null) {
            return false;
        }
        String str3 = this.nickname;
        if (str3 != null) {
            if (!str3.equals(user.nickname)) {
                return false;
            }
        } else if (user.nickname != null) {
            return false;
        }
        String str4 = this.remarkName;
        if (str4 != null) {
            if (!str4.equals(user.remarkName)) {
                return false;
            }
        } else if (user.remarkName != null) {
            return false;
        }
        String str5 = this.signature;
        if (str5 != null) {
            if (!str5.equals(user.signature)) {
                return false;
            }
        } else if (user.signature != null) {
            return false;
        }
        List<TextExtraStruct> list = this.signatureExtraList;
        if (list != null) {
            if (!list.equals(user.signatureExtraList)) {
                return false;
            }
        } else if (user.signatureExtraList != null) {
            return false;
        }
        String str6 = this.birthday;
        if (str6 != null) {
            if (!str6.equals(user.birthday)) {
                return false;
            }
        } else if (user.birthday != null) {
            return false;
        }
        if (this.birthdayHideLevel != user.birthdayHideLevel) {
            return false;
        }
        UrlModel urlModel = this.avatarLarger;
        if (urlModel != null) {
            if (!urlModel.equals(user.avatarLarger)) {
                return false;
            }
        } else if (user.avatarLarger != null) {
            return false;
        }
        UrlModel urlModel2 = this.avatarThumb;
        if (urlModel2 != null) {
            if (!urlModel2.equals(user.avatarThumb)) {
                return false;
            }
        } else if (user.avatarThumb != null) {
            return false;
        }
        UrlModel urlModel3 = this.avatarMedium;
        if (urlModel3 != null) {
            if (!urlModel3.equals(user.avatarMedium)) {
                return false;
            }
        } else if (user.avatarMedium != null) {
            return false;
        }
        UrlModel urlModel4 = this.avatarVideoUri;
        if (urlModel4 != null) {
            if (!urlModel4.equals(user.avatarVideoUri)) {
                return false;
            }
        } else if (user.avatarVideoUri != null) {
            return false;
        }
        UrlModel urlModel5 = this.mosaicAvatar;
        if (urlModel5 != null) {
            if (!urlModel5.equals(user.mosaicAvatar)) {
                return false;
            }
        } else if (user.mosaicAvatar != null) {
            return false;
        }
        String str7 = this.thirdName;
        if (str7 != null) {
            if (!str7.equals(user.thirdName)) {
                return false;
            }
        } else if (user.thirdName != null) {
            return false;
        }
        String str8 = this.city;
        if (str8 != null) {
            if (!str8.equals(user.city)) {
                return false;
            }
        } else if (user.city != null) {
            return false;
        }
        String str9 = this.weiboVerify;
        if (str9 != null) {
            if (!str9.equals(user.weiboVerify)) {
                return false;
            }
        } else if (user.weiboVerify != null) {
            return false;
        }
        String str10 = this.customVerify;
        if (str10 != null) {
            if (!str10.equals(user.customVerify)) {
                return false;
            }
        } else if (user.customVerify != null) {
            return false;
        }
        String str11 = this.uniqueId;
        if (str11 != null) {
            if (!str11.equals(user.uniqueId)) {
                return false;
            }
        } else if (user.uniqueId != null) {
            return false;
        }
        ShareInfo shareInfo = this.shareInfo;
        if (shareInfo != null) {
            if (!shareInfo.equals(user.shareInfo)) {
                return false;
            }
        } else if (user.shareInfo != null) {
            return false;
        }
        ChallengeGuider challengeGuider = this.challengeGuider;
        if (challengeGuider != null) {
            if (!challengeGuider.equals(user.challengeGuider)) {
                return false;
            }
        } else if (user.challengeGuider != null) {
            return false;
        }
        Long l = this.createTime;
        if (l != null) {
            if (!l.equals(user.createTime)) {
                return false;
            }
        } else if (user.createTime != null) {
            return false;
        }
        if (this.starUseNewDownload != user.starUseNewDownload || this.preventDownload != user.preventDownload || this.showImageBubble != user.showImageBubble || this.acceptPrivatePolicy != user.acceptPrivatePolicy || this.commentSetting != user.commentSetting || this.duetSetting != user.duetSetting || this.hasEmail != user.hasEmail || this.mIsGovMediaVip != user.mIsGovMediaVip || this.downloadSetting != user.downloadSetting) {
            return false;
        }
        String str12 = this.region;
        if (str12 != null) {
            if (!str12.equals(user.region)) {
                return false;
            }
        } else if (user.region != null) {
            return false;
        }
        String str13 = this.language;
        if (str13 != null) {
            if (!str13.equals(user.language)) {
                return false;
            }
        } else if (user.language != null) {
            return false;
        }
        String str14 = this.roomTypeTag;
        if (str14 != null) {
            if (!str14.equals(user.roomTypeTag)) {
                return false;
            }
        } else if (user.roomTypeTag != null) {
            return false;
        }
        Long l2 = this.latestOrderTime;
        if (l2 != null) {
            if (!l2.equals(user.latestOrderTime)) {
                return false;
            }
        } else if (user.latestOrderTime != null) {
            return false;
        }
        ProfileStoryStruct profileStoryStruct = this.profileStoryStruct;
        if (profileStoryStruct != null) {
            if (!profileStoryStruct.equals(user.profileStoryStruct)) {
                return false;
            }
        } else if (user.profileStoryStruct != null) {
            return false;
        }
        if (this.userNotSee != user.userNotSee || this.newFriendType != user.newFriendType || this.albumCollectionCount != user.albumCollectionCount || this.minorSubscribedCount != user.minorSubscribedCount || this.minorSubscribeStatus != user.minorSubscribeStatus || this.minorAwemeCount != user.minorAwemeCount || this.minorSubscribingCount != user.minorSubscribingCount || this.minorBlockStatus != user.minorBlockStatus || this.minorHeadAuditStatus != user.minorHeadAuditStatus || this.minorSearchTag != user.minorSearchTag || this.teenCollectionCount != user.teenCollectionCount || this.newFriendCount != user.newFriendCount) {
            return false;
        }
        String str15 = this.bindPhone;
        String str16 = user.bindPhone;
        if (str15 != null) {
            return str15.equals(str16);
        }
        if (str16 == null) {
            return true;
        }
        return false;
    }

    public void appendMobParam(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (this.mMobParams == null) {
                this.mMobParams = new HashMap<>();
            }
            this.mMobParams.put(str, str2);
        }
    }
}
