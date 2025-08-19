package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.aweme.ChimeVideoInfo;
import com.ss.ugc.aweme.ClientCacheStrategy;
import com.ss.ugc.aweme.HotsoonInfoFeed;
import com.ss.ugc.aweme.PlacerDebugFilterInfo;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import com.ss.ugc.aweme.RelatedXiguaGuideStruct;
import java.util.List;

/* loaded from: classes44.dex */
public final class Protobufaweme_v2_feed_responseAdapter extends ProtoAdapter<FeedItemList> {

    public static final class ProtoBuilder {
        public String DebugInfo;
        public Integer block_code;
        public String cache_item_ids;
        public ClientCacheStrategy client_cache_strategy;
        public String content_sdk_filter_items;
        public Boolean disable_adjust_for_cache;
        public Boolean enable_client_ads_strategy;
        public Boolean enable_re_rank;
        public Boolean enable_splash_show;
        public Extra extra;
        public String extra_info;
        public String first_item_ids;
        public HotSearchGuideWord guide_word;
        public Integer has_more;
        public Integer home_model;
        public HotsoonInfoFeed hotsoon_info_feed;
        public LogPbBean log_pb;
        public Long max_cursor;
        public Long min_cursor;
        public Integer offset;
        public String page_id;
        public String pitaya_features;
        public Integer pitaya_type;
        public Integer rec_follow_unread_cnt;
        public Integer refresh_clear;
        public RelatedFeedExtraStruct related_feed_extra;
        public Integer related_item_diversion_style;
        public Integer related_item_diversion_type;
        public RelatedXiguaGuideStruct related_xigua_guide_info;
        public String remain_item_ids;
        public String rid;
        public String sati_param_for_card;
        public String sati_param_for_pitaya;
        public Integer status_code;
        public String status_msg;
        public List<Aweme> aweme_list = Internal.newMutableList();
        public List<Aweme> preload_ads = Internal.newMutableList();
        public List<Aweme> preload_awemes = Internal.newMutableList();
        public List<PlacerDebugFilterInfo> filter_infos = Internal.newMutableList();
        public List<ChimeVideoInfo> chime_video_list = Internal.newMutableList();
    }

    public Protobufaweme_v2_feed_responseAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, FeedItemList.class);
    }

    public String DebugInfo(FeedItemList feedItemList) {
        return feedItemList.debuginfo;
    }

    public List<Aweme> aweme_list(FeedItemList feedItemList) {
        return feedItemList.items;
    }

    public String cache_item_ids(FeedItemList feedItemList) {
        return feedItemList.cacheItemIds;
    }

    public List<ChimeVideoInfo> chime_video_list(FeedItemList feedItemList) {
        return feedItemList.chimeVideoList;
    }

    public ClientCacheStrategy client_cache_strategy(FeedItemList feedItemList) {
        return feedItemList.clientCacheStrategy;
    }

    public String content_sdk_filter_items(FeedItemList feedItemList) {
        return feedItemList.contentSdkFilterItems;
    }

    public Boolean disable_adjust_for_cache(FeedItemList feedItemList) {
        return feedItemList.disableAdjustForCache;
    }

    public Boolean enable_client_ads_strategy(FeedItemList feedItemList) {
        return feedItemList.enableClientAdsStrategy;
    }

    public Boolean enable_splash_show(FeedItemList feedItemList) {
        return feedItemList.enableSplashShow;
    }

    public Extra extra(FeedItemList feedItemList) {
        return feedItemList.extra;
    }

    public String extra_info(FeedItemList feedItemList) {
        return feedItemList.extraInfo;
    }

    public List<PlacerDebugFilterInfo> filter_infos(FeedItemList feedItemList) {
        return feedItemList.filterInfos;
    }

    public String first_item_ids(FeedItemList feedItemList) {
        return feedItemList.firstItemIds;
    }

    public HotSearchGuideWord guide_word(FeedItemList feedItemList) {
        return feedItemList.hotSearchGuideWord;
    }

    public Integer home_model(FeedItemList feedItemList) {
        return feedItemList.homeModel;
    }

    public HotsoonInfoFeed hotsoon_info_feed(FeedItemList feedItemList) {
        return feedItemList.hotsoonInfoFeed;
    }

    public LogPbBean log_pb(FeedItemList feedItemList) {
        return feedItemList.logPb;
    }

    public String page_id(FeedItemList feedItemList) {
        return feedItemList.pageId;
    }

    public String pitaya_features(FeedItemList feedItemList) {
        return feedItemList.pitayaFeatures;
    }

    public List<Aweme> preload_ads(FeedItemList feedItemList) {
        return feedItemList.preloadAds;
    }

    public List<Aweme> preload_awemes(FeedItemList feedItemList) {
        return feedItemList.preloadAwemes;
    }

    public RelatedFeedExtraStruct related_feed_extra(FeedItemList feedItemList) {
        return feedItemList.relatedFeedExtra;
    }

    public RelatedXiguaGuideStruct related_xigua_guide_info(FeedItemList feedItemList) {
        return feedItemList.relatedXiguaGuideInfo;
    }

    public String remain_item_ids(FeedItemList feedItemList) {
        return feedItemList.remainItemIds;
    }

    public String rid(FeedItemList feedItemList) {
        return feedItemList.requestId;
    }

    public String sati_param_for_card(FeedItemList feedItemList) {
        return feedItemList.satiParamForCard;
    }

    public String sati_param_for_pitaya(FeedItemList feedItemList) {
        return feedItemList.satiParamForPitaya;
    }

    public String status_msg(FeedItemList feedItemList) {
        return feedItemList.status_msg;
    }

    public Integer block_code(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.blockCode);
    }

    public Boolean enable_re_rank(FeedItemList feedItemList) {
        return Boolean.valueOf(feedItemList.enableReRank);
    }

    public Integer has_more(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.hasMore);
    }

    public Long max_cursor(FeedItemList feedItemList) {
        return Long.valueOf(feedItemList.maxCursor);
    }

    public Long min_cursor(FeedItemList feedItemList) {
        return Long.valueOf(feedItemList.minCursor);
    }

    public Integer offset(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.offset);
    }

    public Integer pitaya_type(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.pitayaType);
    }

    public Integer rec_follow_unread_cnt(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.recFollowUnreadCnt);
    }

    public Integer refresh_clear(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.refreshClear);
    }

    public Integer related_item_diversion_style(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.relatedItemDiversionStyle);
    }

    public Integer related_item_diversion_type(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.relatedItemDiversionType);
    }

    public Integer status_code(FeedItemList feedItemList) {
        return Integer.valueOf(feedItemList.status_code);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(FeedItemList feedItemList) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, status_code(feedItemList));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, min_cursor(feedItemList)) + protoAdapter2.encodedSizeWithTag(3, max_cursor(feedItemList)) + protoAdapter.encodedSizeWithTag(4, has_more(feedItemList));
        ProtoAdapter<Aweme> protoAdapter3 = Aweme.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.asRepeated().encodedSizeWithTag(5, aweme_list(feedItemList));
        ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(6, rid(feedItemList)) + protoAdapter.encodedSizeWithTag(7, home_model(feedItemList)) + protoAdapter.encodedSizeWithTag(8, refresh_clear(feedItemList)) + Extra.ADAPTER.encodedSizeWithTag(9, extra(feedItemList)) + LogPbBean.ADAPTER.encodedSizeWithTag(10, log_pb(feedItemList)) + protoAdapter4.encodedSizeWithTag(11, DebugInfo(feedItemList)) + HotSearchGuideWord.ADAPTER.encodedSizeWithTag(12, guide_word(feedItemList)) + protoAdapter3.asRepeated().encodedSizeWithTag(13, preload_ads(feedItemList)) + protoAdapter4.encodedSizeWithTag(14, status_msg(feedItemList)) + protoAdapter.encodedSizeWithTag(15, block_code(feedItemList)) + protoAdapter3.asRepeated().encodedSizeWithTag(16, preload_awemes(feedItemList));
        ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag4 + protoAdapter5.encodedSizeWithTag(17, enable_re_rank(feedItemList)) + protoAdapter5.encodedSizeWithTag(18, disable_adjust_for_cache(feedItemList)) + protoAdapter.encodedSizeWithTag(19, pitaya_type(feedItemList)) + protoAdapter4.encodedSizeWithTag(20, pitaya_features(feedItemList)) + protoAdapter5.encodedSizeWithTag(21, enable_splash_show(feedItemList)) + protoAdapter5.encodedSizeWithTag(22, enable_client_ads_strategy(feedItemList)) + protoAdapter.encodedSizeWithTag(23, rec_follow_unread_cnt(feedItemList)) + protoAdapter4.encodedSizeWithTag(24, sati_param_for_pitaya(feedItemList)) + protoAdapter4.encodedSizeWithTag(25, extra_info(feedItemList)) + RelatedXiguaGuideStruct.ADAPTER.encodedSizeWithTag(26, related_xigua_guide_info(feedItemList)) + protoAdapter4.encodedSizeWithTag(27, content_sdk_filter_items(feedItemList)) + PlacerDebugFilterInfo.ADAPTER.asRepeated().encodedSizeWithTag(28, filter_infos(feedItemList)) + RelatedFeedExtraStruct.ADAPTER.encodedSizeWithTag(29, related_feed_extra(feedItemList)) + HotsoonInfoFeed.ADAPTER.encodedSizeWithTag(30, hotsoon_info_feed(feedItemList)) + protoAdapter.encodedSizeWithTag(31, related_item_diversion_type(feedItemList)) + protoAdapter.encodedSizeWithTag(32, related_item_diversion_style(feedItemList)) + ClientCacheStrategy.ADAPTER.encodedSizeWithTag(33, client_cache_strategy(feedItemList)) + ChimeVideoInfo.ADAPTER.asRepeated().encodedSizeWithTag(34, chime_video_list(feedItemList)) + protoAdapter4.encodedSizeWithTag(35, sati_param_for_card(feedItemList)) + protoAdapter4.encodedSizeWithTag(36, cache_item_ids(feedItemList)) + protoAdapter4.encodedSizeWithTag(37, remain_item_ids(feedItemList)) + protoAdapter4.encodedSizeWithTag(38, first_item_ids(feedItemList)) + protoAdapter4.encodedSizeWithTag(39, page_id(feedItemList)) + protoAdapter.encodedSizeWithTag(40, offset(feedItemList));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public FeedItemList decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.status_code = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.min_cursor = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.max_cursor = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.has_more = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.aweme_list.add(Aweme.ADAPTER.decode(protoReader));
                        break;
                    case 6:
                        protoBuilder.rid = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.home_model = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.refresh_clear = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.extra = Extra.ADAPTER.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.log_pb = LogPbBean.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.DebugInfo = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.guide_word = HotSearchGuideWord.ADAPTER.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.preload_ads.add(Aweme.ADAPTER.decode(protoReader));
                        break;
                    case 14:
                        protoBuilder.status_msg = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.block_code = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.preload_awemes.add(Aweme.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.enable_re_rank = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.disable_adjust_for_cache = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.pitaya_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 20:
                        protoBuilder.pitaya_features = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.enable_splash_show = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.enable_client_ads_strategy = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        protoBuilder.rec_follow_unread_cnt = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 24:
                        protoBuilder.sati_param_for_pitaya = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        protoBuilder.extra_info = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 26:
                        protoBuilder.related_xigua_guide_info = RelatedXiguaGuideStruct.ADAPTER.decode(protoReader);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        protoBuilder.content_sdk_filter_items = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 28:
                        protoBuilder.filter_infos.add(PlacerDebugFilterInfo.ADAPTER.decode(protoReader));
                        break;
                    case 29:
                        protoBuilder.related_feed_extra = RelatedFeedExtraStruct.ADAPTER.decode(protoReader);
                        break;
                    case 30:
                        protoBuilder.hotsoon_info_feed = HotsoonInfoFeed.ADAPTER.decode(protoReader);
                        break;
                    case 31:
                        protoBuilder.related_item_diversion_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 32:
                        protoBuilder.related_item_diversion_style = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        protoBuilder.client_cache_strategy = ClientCacheStrategy.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        protoBuilder.chime_video_list.add(ChimeVideoInfo.ADAPTER.decode(protoReader));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        protoBuilder.sati_param_for_card = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        protoBuilder.cache_item_ids = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        protoBuilder.remain_item_ids = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        protoBuilder.first_item_ids = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        protoBuilder.page_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 40:
                        protoBuilder.offset = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                FeedItemList feedItemList = new FeedItemList();
                Integer num = protoBuilder.status_code;
                if (num != null) {
                    feedItemList.status_code = num.intValue();
                }
                Long l = protoBuilder.min_cursor;
                if (l != null) {
                    feedItemList.minCursor = l.longValue();
                }
                Long l2 = protoBuilder.max_cursor;
                if (l2 != null) {
                    feedItemList.maxCursor = l2.longValue();
                }
                Integer num2 = protoBuilder.has_more;
                if (num2 != null) {
                    feedItemList.hasMore = num2.intValue();
                }
                List<Aweme> list = protoBuilder.aweme_list;
                if (list != null) {
                    feedItemList.items = list;
                }
                String str = protoBuilder.rid;
                if (str != null) {
                    feedItemList.requestId = str;
                }
                Integer num3 = protoBuilder.home_model;
                if (num3 != null) {
                    feedItemList.homeModel = num3;
                }
                Integer num4 = protoBuilder.refresh_clear;
                if (num4 != null) {
                    feedItemList.refreshClear = num4.intValue();
                }
                Extra extra = protoBuilder.extra;
                if (extra != null) {
                    feedItemList.extra = extra;
                }
                LogPbBean logPbBean = protoBuilder.log_pb;
                if (logPbBean != null) {
                    feedItemList.logPb = logPbBean;
                }
                String str2 = protoBuilder.DebugInfo;
                if (str2 != null) {
                    feedItemList.debuginfo = str2;
                }
                HotSearchGuideWord hotSearchGuideWord = protoBuilder.guide_word;
                if (hotSearchGuideWord != null) {
                    feedItemList.hotSearchGuideWord = hotSearchGuideWord;
                }
                List<Aweme> list2 = protoBuilder.preload_ads;
                if (list2 != null) {
                    feedItemList.preloadAds = list2;
                }
                String str3 = protoBuilder.status_msg;
                if (str3 != null) {
                    feedItemList.status_msg = str3;
                }
                Integer num5 = protoBuilder.block_code;
                if (num5 != null) {
                    feedItemList.blockCode = num5.intValue();
                }
                List<Aweme> list3 = protoBuilder.preload_awemes;
                if (list3 != null) {
                    feedItemList.preloadAwemes = list3;
                }
                Boolean bool = protoBuilder.enable_re_rank;
                if (bool != null) {
                    feedItemList.enableReRank = bool.booleanValue();
                }
                Boolean bool2 = protoBuilder.disable_adjust_for_cache;
                if (bool2 != null) {
                    feedItemList.disableAdjustForCache = bool2;
                }
                Integer num6 = protoBuilder.pitaya_type;
                if (num6 != null) {
                    feedItemList.pitayaType = num6.intValue();
                }
                String str4 = protoBuilder.pitaya_features;
                if (str4 != null) {
                    feedItemList.pitayaFeatures = str4;
                }
                Boolean bool3 = protoBuilder.enable_splash_show;
                if (bool3 != null) {
                    feedItemList.enableSplashShow = bool3;
                }
                Boolean bool4 = protoBuilder.enable_client_ads_strategy;
                if (bool4 != null) {
                    feedItemList.enableClientAdsStrategy = bool4;
                }
                Integer num7 = protoBuilder.rec_follow_unread_cnt;
                if (num7 != null) {
                    feedItemList.recFollowUnreadCnt = num7.intValue();
                }
                String str5 = protoBuilder.sati_param_for_pitaya;
                if (str5 != null) {
                    feedItemList.satiParamForPitaya = str5;
                }
                String str6 = protoBuilder.extra_info;
                if (str6 != null) {
                    feedItemList.extraInfo = str6;
                }
                RelatedXiguaGuideStruct relatedXiguaGuideStruct = protoBuilder.related_xigua_guide_info;
                if (relatedXiguaGuideStruct != null) {
                    feedItemList.relatedXiguaGuideInfo = relatedXiguaGuideStruct;
                }
                String str7 = protoBuilder.content_sdk_filter_items;
                if (str7 != null) {
                    feedItemList.contentSdkFilterItems = str7;
                }
                List<PlacerDebugFilterInfo> list4 = protoBuilder.filter_infos;
                if (list4 != null) {
                    feedItemList.filterInfos = list4;
                }
                RelatedFeedExtraStruct relatedFeedExtraStruct = protoBuilder.related_feed_extra;
                if (relatedFeedExtraStruct != null) {
                    feedItemList.relatedFeedExtra = relatedFeedExtraStruct;
                }
                HotsoonInfoFeed hotsoonInfoFeed = protoBuilder.hotsoon_info_feed;
                if (hotsoonInfoFeed != null) {
                    feedItemList.hotsoonInfoFeed = hotsoonInfoFeed;
                }
                Integer num8 = protoBuilder.related_item_diversion_type;
                if (num8 != null) {
                    feedItemList.relatedItemDiversionType = num8.intValue();
                }
                Integer num9 = protoBuilder.related_item_diversion_style;
                if (num9 != null) {
                    feedItemList.relatedItemDiversionStyle = num9.intValue();
                }
                ClientCacheStrategy clientCacheStrategy = protoBuilder.client_cache_strategy;
                if (clientCacheStrategy != null) {
                    feedItemList.clientCacheStrategy = clientCacheStrategy;
                }
                List<ChimeVideoInfo> list5 = protoBuilder.chime_video_list;
                if (list5 != null) {
                    feedItemList.chimeVideoList = list5;
                }
                String str8 = protoBuilder.sati_param_for_card;
                if (str8 != null) {
                    feedItemList.satiParamForCard = str8;
                }
                String str9 = protoBuilder.cache_item_ids;
                if (str9 != null) {
                    feedItemList.cacheItemIds = str9;
                }
                String str10 = protoBuilder.remain_item_ids;
                if (str10 != null) {
                    feedItemList.remainItemIds = str10;
                }
                String str11 = protoBuilder.first_item_ids;
                if (str11 != null) {
                    feedItemList.firstItemIds = str11;
                }
                String str12 = protoBuilder.page_id;
                if (str12 != null) {
                    feedItemList.pageId = str12;
                }
                Integer num10 = protoBuilder.offset;
                if (num10 != null) {
                    feedItemList.offset = num10.intValue();
                }
                return feedItemList;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, FeedItemList feedItemList) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, status_code(feedItemList));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 2, min_cursor(feedItemList));
        protoAdapter2.encodeWithTag(protoWriter, 3, max_cursor(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 4, has_more(feedItemList));
        ProtoAdapter<Aweme> protoAdapter3 = Aweme.ADAPTER;
        protoAdapter3.asRepeated().encodeWithTag(protoWriter, 5, aweme_list(feedItemList));
        ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
        protoAdapter4.encodeWithTag(protoWriter, 6, rid(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 7, home_model(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 8, refresh_clear(feedItemList));
        Extra.ADAPTER.encodeWithTag(protoWriter, 9, extra(feedItemList));
        LogPbBean.ADAPTER.encodeWithTag(protoWriter, 10, log_pb(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 11, DebugInfo(feedItemList));
        HotSearchGuideWord.ADAPTER.encodeWithTag(protoWriter, 12, guide_word(feedItemList));
        protoAdapter3.asRepeated().encodeWithTag(protoWriter, 13, preload_ads(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 14, status_msg(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 15, block_code(feedItemList));
        protoAdapter3.asRepeated().encodeWithTag(protoWriter, 16, preload_awemes(feedItemList));
        ProtoAdapter<Boolean> protoAdapter5 = ProtoAdapter.BOOL;
        protoAdapter5.encodeWithTag(protoWriter, 17, enable_re_rank(feedItemList));
        protoAdapter5.encodeWithTag(protoWriter, 18, disable_adjust_for_cache(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 19, pitaya_type(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 20, pitaya_features(feedItemList));
        protoAdapter5.encodeWithTag(protoWriter, 21, enable_splash_show(feedItemList));
        protoAdapter5.encodeWithTag(protoWriter, 22, enable_client_ads_strategy(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 23, rec_follow_unread_cnt(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 24, sati_param_for_pitaya(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 25, extra_info(feedItemList));
        RelatedXiguaGuideStruct.ADAPTER.encodeWithTag(protoWriter, 26, related_xigua_guide_info(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 27, content_sdk_filter_items(feedItemList));
        PlacerDebugFilterInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 28, filter_infos(feedItemList));
        RelatedFeedExtraStruct.ADAPTER.encodeWithTag(protoWriter, 29, related_feed_extra(feedItemList));
        HotsoonInfoFeed.ADAPTER.encodeWithTag(protoWriter, 30, hotsoon_info_feed(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 31, related_item_diversion_type(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 32, related_item_diversion_style(feedItemList));
        ClientCacheStrategy.ADAPTER.encodeWithTag(protoWriter, 33, client_cache_strategy(feedItemList));
        ChimeVideoInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 34, chime_video_list(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 35, sati_param_for_card(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 36, cache_item_ids(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 37, remain_item_ids(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 38, first_item_ids(feedItemList));
        protoAdapter4.encodeWithTag(protoWriter, 39, page_id(feedItemList));
        protoAdapter.encodeWithTag(protoWriter, 40, offset(feedItemList));
    }
}
