package com.ss.ugc.aweme;

import X.C1700050uES;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes28.dex */
public final class ProtobufSeriesStructV2Adapter extends ProtoAdapter<SeriesStructV2> {
    public ProtobufSeriesStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SeriesStructV2.class);
    }

    public List<SeriesPlayerStruct> actors(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.actors;
    }

    public AdSettingInfo ad_setting_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.adSettingInfo;
    }

    public AdShowStrategy ad_show_strategy(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.adShowStrategy;
    }

    public User author(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.author;
    }

    public MixChargeStruct charge_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.chargeInfo;
    }

    public ChargeStrategyStruct charge_strategy(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.chargeStrategy;
    }

    public String cover_label(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.coverLabel;
    }

    public UrlModel cover_url(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.coverUrl;
    }

    public CustomCoverLabelStruct custom_cover_label(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.customCoverLabel;
    }

    public UrlModel dark_icon_url(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.darkIconUrl;
    }

    public String desc(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.desc;
    }

    public Integer disable_display_bar(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.disableDisplayBar;
    }

    public Integer disable_display_bar_inner(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.disableDisplayBarInner;
    }

    public EntVIPDataStruct ent_vip_data(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.entVipData;
    }

    public String extra(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.extra;
    }

    public FeedContinuePlayBlockStrategy feed_continue_play_block_strategy(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.feedContinuePlayBlockStrategy;
    }

    public UrlModel icon_url(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.iconUrl;
    }

    public UrlModel light_icon_url(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.lightIconUrl;
    }

    public String log_extra(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.logExtra;
    }

    public MarketingExposureInfo marketing_exposure_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.marketingExposureInfo;
    }

    public List<Long> paid_episodes(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.paidEpisodes;
    }

    public SeriesLimitFreeConfig platform_limit_free_config(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.platformLimitFreeConfig;
    }

    public EntPreAccessDataStruct pre_access_data(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.preAccessData;
    }

    public ReCreationMatchedStartPlayInfo re_creation_matched_start_play_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.reCreationMatchedStartPlayInfo;
    }

    public String real_name(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.realName;
    }

    public SeriesRightsInfo rights_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.rightsInfo;
    }

    public SeriesAwemeRecommendEntranceStruct series_aweme_recommend_entrance(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesAwemeRecommendEntrance;
    }

    public SeriesBarTagInfo series_bar_tag_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesBarTagInfo;
    }

    public SeriesCommentTopBar series_comment_top_bar(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesCommentTopBar;
    }

    public List<SeriesContentStruct> series_content_types_new(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesContentTypesNew;
    }

    public SeriesIcpStruct series_icp(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesIcp;
    }

    public String series_id(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesId;
    }

    public SeriesInteractive series_interactive(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesInteractive;
    }

    public String series_name(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesName;
    }

    public List<Integer> series_paid_type_list(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesPaidTypeList;
    }

    public SeriesRankInfoStruct series_rank_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesRankInfo;
    }

    public Integer series_type(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesType;
    }

    public SeriesUIConfig series_ui_config(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.seriesUiConfig;
    }

    public ShareInfo share_info(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.shareInfo;
    }

    public SeriesStatsStruct stats(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.stats;
    }

    public SeriesStatusStruct status(SeriesStructV2 seriesStructV2) {
        return seriesStructV2.status;
    }

    public Integer content_sub_type(SeriesStructV2 seriesStructV2) {
        return Integer.valueOf(seriesStructV2.contentSubType);
    }

    public Boolean enable_use_new_ent_data(SeriesStructV2 seriesStructV2) {
        return Boolean.valueOf(seriesStructV2.enableUseNewEntData);
    }

    public Integer is_iaa(SeriesStructV2 seriesStructV2) {
        return Integer.valueOf(seriesStructV2.isIaa);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SeriesStructV2 decode(ProtoReader protoReader) {
        C1700050uES c1700050uES = new C1700050uES();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 59) {
                    if (iNextTag != 65) {
                        if (iNextTag != 61) {
                            if (iNextTag != 62) {
                                switch (iNextTag) {
                                    case 1:
                                        c1700050uES.LIZ = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 2:
                                        c1700050uES.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 3:
                                        c1700050uES.LIZJ = UrlModel.ADAPTER.decode(protoReader);
                                        break;
                                    case 4:
                                        c1700050uES.LIZLLL = UrlModel.ADAPTER.decode(protoReader);
                                        break;
                                    case 5:
                                        c1700050uES.LJ = SeriesStatusStruct.ADAPTER.decode(protoReader);
                                        break;
                                    case 6:
                                        c1700050uES.LJFF = SeriesStatsStruct.ADAPTER.decode(protoReader);
                                        break;
                                    case 7:
                                        c1700050uES.LJI = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 8:
                                        c1700050uES.LJII = User.ADAPTER.decode(protoReader);
                                        break;
                                    case 9:
                                        c1700050uES.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 10:
                                        c1700050uES.LJIIIZ = ShareInfo.ADAPTER.decode(protoReader);
                                        break;
                                    case 11:
                                        c1700050uES.LJIIJ = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 12:
                                        c1700050uES.LJIIJJI = ChargeStrategyStruct.ADAPTER.decode(protoReader);
                                        break;
                                    case 13:
                                        c1700050uES.LJIIL = MixChargeStruct.ADAPTER.decode(protoReader);
                                        break;
                                    case 14:
                                        c1700050uES.LJIILIIL = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 15:
                                        c1700050uES.LJIILJJIL = SeriesIcpStruct.ADAPTER.decode(protoReader);
                                        break;
                                    case 16:
                                        c1700050uES.LJIILL = EntVIPDataStruct.ADAPTER.decode(protoReader);
                                        break;
                                    default:
                                        switch (iNextTag) {
                                            case 18:
                                                c1700050uES.LJIILLIIL = ProtoAdapter.STRING.decode(protoReader);
                                                break;
                                            case 19:
                                                c1700050uES.LJIIZILJ = EntPreAccessDataStruct.ADAPTER.decode(protoReader);
                                                break;
                                            case 20:
                                                c1700050uES.LJIJ = ProtoAdapter.STRING.decode(protoReader);
                                                break;
                                            case 21:
                                                c1700050uES.LJIJI = SeriesUIConfig.ADAPTER.decode(protoReader);
                                                break;
                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                c1700050uES.LJIJJ.add(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                c1700050uES.LJIJJLI = AdSettingInfo.ADAPTER.decode(protoReader);
                                                break;
                                            case 24:
                                                c1700050uES.LJIL.add(ProtoAdapter.INT64.decode(protoReader));
                                                break;
                                            default:
                                                switch (iNextTag) {
                                                    case 26:
                                                        c1700050uES.LJJ = ReCreationMatchedStartPlayInfo.ADAPTER.decode(protoReader);
                                                        break;
                                                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                        c1700050uES.LJJI = SeriesBarTagInfo.ADAPTER.decode(protoReader);
                                                        break;
                                                    case 28:
                                                        c1700050uES.LJJIFFI = MarketingExposureInfo.ADAPTER.decode(protoReader);
                                                        break;
                                                    case 29:
                                                        c1700050uES.LJJII = SeriesAwemeRecommendEntranceStruct.ADAPTER.decode(protoReader);
                                                        break;
                                                    case 30:
                                                        c1700050uES.LJJIII = CustomCoverLabelStruct.ADAPTER.decode(protoReader);
                                                        break;
                                                    case 31:
                                                        c1700050uES.LJJIIJ = SeriesCommentTopBar.ADAPTER.decode(protoReader);
                                                        break;
                                                    case 32:
                                                        c1700050uES.LJJIIJZLJL = FeedContinuePlayBlockStrategy.ADAPTER.decode(protoReader);
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                        c1700050uES.LJJIIZ = SeriesLimitFreeConfig.ADAPTER.decode(protoReader);
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                        c1700050uES.LJJIIZI.add(SeriesContentStruct.ADAPTER.decode(protoReader));
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                                        c1700050uES.LJJIJ = ProtoAdapter.STRING.decode(protoReader);
                                                        break;
                                                    default:
                                                        switch (iNextTag) {
                                                            case 51:
                                                                c1700050uES.LJJIJIIJI = SeriesRightsInfo.ADAPTER.decode(protoReader);
                                                                break;
                                                            case 52:
                                                                c1700050uES.LJJIJIIJIL = ProtoAdapter.BOOL.decode(protoReader);
                                                                break;
                                                            case 53:
                                                                c1700050uES.LJJIJIL = ProtoAdapter.INT32.decode(protoReader);
                                                                break;
                                                            case 54:
                                                                c1700050uES.LJJIJL = SeriesInteractive.ADAPTER.decode(protoReader);
                                                                break;
                                                            case 55:
                                                                c1700050uES.LJJIJLIJ = UrlModel.ADAPTER.decode(protoReader);
                                                                break;
                                                            case 56:
                                                                c1700050uES.LJJIL = ProtoAdapter.INT32.decode(protoReader);
                                                                break;
                                                            case 57:
                                                                c1700050uES.LJJIZ = ProtoAdapter.INT32.decode(protoReader);
                                                                break;
                                                            default:
                                                                protoReader.skip();
                                                                break;
                                                        }
                                                }
                                        }
                                }
                            } else {
                                c1700050uES.LJJJIL.add(SeriesPlayerStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            c1700050uES.LJJJI = SeriesRankInfoStruct.ADAPTER.decode(protoReader);
                        }
                    } else {
                        c1700050uES.LJJJJ = AdShowStrategy.ADAPTER.decode(protoReader);
                    }
                } else {
                    c1700050uES.LJJJ = UrlModel.ADAPTER.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                SeriesStructV2 seriesStructV2 = new SeriesStructV2();
                String str = c1700050uES.LIZ;
                if (str != null) {
                    seriesStructV2.seriesId = str;
                }
                String str2 = c1700050uES.LIZIZ;
                if (str2 != null) {
                    seriesStructV2.seriesName = str2;
                }
                UrlModel urlModel = c1700050uES.LIZJ;
                if (urlModel != null) {
                    seriesStructV2.coverUrl = urlModel;
                }
                UrlModel urlModel2 = c1700050uES.LIZLLL;
                if (urlModel2 != null) {
                    seriesStructV2.iconUrl = urlModel2;
                }
                SeriesStatusStruct seriesStatusStruct = c1700050uES.LJ;
                if (seriesStatusStruct != null) {
                    seriesStructV2.status = seriesStatusStruct;
                }
                SeriesStatsStruct seriesStatsStruct = c1700050uES.LJFF;
                if (seriesStatsStruct != null) {
                    seriesStructV2.stats = seriesStatsStruct;
                }
                String str3 = c1700050uES.LJI;
                if (str3 != null) {
                    seriesStructV2.desc = str3;
                }
                User user = c1700050uES.LJII;
                if (user != null) {
                    seriesStructV2.author = user;
                }
                String str4 = c1700050uES.LJIIIIZZ;
                if (str4 != null) {
                    seriesStructV2.extra = str4;
                }
                ShareInfo shareInfo = c1700050uES.LJIIIZ;
                if (shareInfo != null) {
                    seriesStructV2.shareInfo = shareInfo;
                }
                Integer num = c1700050uES.LJIIJ;
                if (num != null) {
                    seriesStructV2.seriesType = num;
                }
                ChargeStrategyStruct chargeStrategyStruct = c1700050uES.LJIIJJI;
                if (chargeStrategyStruct != null) {
                    seriesStructV2.chargeStrategy = chargeStrategyStruct;
                }
                MixChargeStruct mixChargeStruct = c1700050uES.LJIIL;
                if (mixChargeStruct != null) {
                    seriesStructV2.chargeInfo = mixChargeStruct;
                }
                Integer num2 = c1700050uES.LJIILIIL;
                if (num2 != null) {
                    seriesStructV2.isIaa = num2.intValue();
                }
                SeriesIcpStruct seriesIcpStruct = c1700050uES.LJIILJJIL;
                if (seriesIcpStruct != null) {
                    seriesStructV2.seriesIcp = seriesIcpStruct;
                }
                EntVIPDataStruct entVIPDataStruct = c1700050uES.LJIILL;
                if (entVIPDataStruct != null) {
                    seriesStructV2.entVipData = entVIPDataStruct;
                }
                String str5 = c1700050uES.LJIILLIIL;
                if (str5 != null) {
                    seriesStructV2.coverLabel = str5;
                }
                EntPreAccessDataStruct entPreAccessDataStruct = c1700050uES.LJIIZILJ;
                if (entPreAccessDataStruct != null) {
                    seriesStructV2.preAccessData = entPreAccessDataStruct;
                }
                String str6 = c1700050uES.LJIJ;
                if (str6 != null) {
                    seriesStructV2.logExtra = str6;
                }
                SeriesUIConfig seriesUIConfig = c1700050uES.LJIJI;
                if (seriesUIConfig != null) {
                    seriesStructV2.seriesUiConfig = seriesUIConfig;
                }
                List<Integer> list = c1700050uES.LJIJJ;
                if (list != null) {
                    seriesStructV2.seriesPaidTypeList = list;
                }
                AdSettingInfo adSettingInfo = c1700050uES.LJIJJLI;
                if (adSettingInfo != null) {
                    seriesStructV2.adSettingInfo = adSettingInfo;
                }
                List<Long> list2 = c1700050uES.LJIL;
                if (list2 != null) {
                    seriesStructV2.paidEpisodes = list2;
                }
                ReCreationMatchedStartPlayInfo reCreationMatchedStartPlayInfo = c1700050uES.LJJ;
                if (reCreationMatchedStartPlayInfo != null) {
                    seriesStructV2.reCreationMatchedStartPlayInfo = reCreationMatchedStartPlayInfo;
                }
                SeriesBarTagInfo seriesBarTagInfo = c1700050uES.LJJI;
                if (seriesBarTagInfo != null) {
                    seriesStructV2.seriesBarTagInfo = seriesBarTagInfo;
                }
                MarketingExposureInfo marketingExposureInfo = c1700050uES.LJJIFFI;
                if (marketingExposureInfo != null) {
                    seriesStructV2.marketingExposureInfo = marketingExposureInfo;
                }
                SeriesAwemeRecommendEntranceStruct seriesAwemeRecommendEntranceStruct = c1700050uES.LJJII;
                if (seriesAwemeRecommendEntranceStruct != null) {
                    seriesStructV2.seriesAwemeRecommendEntrance = seriesAwemeRecommendEntranceStruct;
                }
                CustomCoverLabelStruct customCoverLabelStruct = c1700050uES.LJJIII;
                if (customCoverLabelStruct != null) {
                    seriesStructV2.customCoverLabel = customCoverLabelStruct;
                }
                SeriesCommentTopBar seriesCommentTopBar = c1700050uES.LJJIIJ;
                if (seriesCommentTopBar != null) {
                    seriesStructV2.seriesCommentTopBar = seriesCommentTopBar;
                }
                FeedContinuePlayBlockStrategy feedContinuePlayBlockStrategy = c1700050uES.LJJIIJZLJL;
                if (feedContinuePlayBlockStrategy != null) {
                    seriesStructV2.feedContinuePlayBlockStrategy = feedContinuePlayBlockStrategy;
                }
                SeriesLimitFreeConfig seriesLimitFreeConfig = c1700050uES.LJJIIZ;
                if (seriesLimitFreeConfig != null) {
                    seriesStructV2.platformLimitFreeConfig = seriesLimitFreeConfig;
                }
                List<SeriesContentStruct> list3 = c1700050uES.LJJIIZI;
                if (list3 != null) {
                    seriesStructV2.seriesContentTypesNew = list3;
                }
                String str7 = c1700050uES.LJJIJ;
                if (str7 != null) {
                    seriesStructV2.realName = str7;
                }
                SeriesRightsInfo seriesRightsInfo = c1700050uES.LJJIJIIJI;
                if (seriesRightsInfo != null) {
                    seriesStructV2.rightsInfo = seriesRightsInfo;
                }
                Boolean bool = c1700050uES.LJJIJIIJIL;
                if (bool != null) {
                    seriesStructV2.enableUseNewEntData = bool.booleanValue();
                }
                Integer num3 = c1700050uES.LJJIJIL;
                if (num3 != null) {
                    seriesStructV2.contentSubType = num3.intValue();
                }
                SeriesInteractive seriesInteractive = c1700050uES.LJJIJL;
                if (seriesInteractive != null) {
                    seriesStructV2.seriesInteractive = seriesInteractive;
                }
                UrlModel urlModel3 = c1700050uES.LJJIJLIJ;
                if (urlModel3 != null) {
                    seriesStructV2.darkIconUrl = urlModel3;
                }
                Integer num4 = c1700050uES.LJJIL;
                if (num4 != null) {
                    seriesStructV2.disableDisplayBar = num4;
                }
                Integer num5 = c1700050uES.LJJIZ;
                if (num5 != null) {
                    seriesStructV2.disableDisplayBarInner = num5;
                }
                UrlModel urlModel4 = c1700050uES.LJJJ;
                if (urlModel4 != null) {
                    seriesStructV2.lightIconUrl = urlModel4;
                }
                SeriesRankInfoStruct seriesRankInfoStruct = c1700050uES.LJJJI;
                if (seriesRankInfoStruct != null) {
                    seriesStructV2.seriesRankInfo = seriesRankInfoStruct;
                }
                List<SeriesPlayerStruct> list4 = c1700050uES.LJJJIL;
                if (list4 != null) {
                    seriesStructV2.actors = list4;
                }
                AdShowStrategy adShowStrategy = c1700050uES.LJJJJ;
                if (adShowStrategy != null) {
                    seriesStructV2.adShowStrategy = adShowStrategy;
                }
                return seriesStructV2;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SeriesStructV2 seriesStructV2) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, series_id(seriesStructV2)) + protoAdapter.encodedSizeWithTag(2, series_name(seriesStructV2));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, cover_url(seriesStructV2)) + protoAdapter2.encodedSizeWithTag(4, icon_url(seriesStructV2)) + SeriesStatusStruct.ADAPTER.encodedSizeWithTag(5, status(seriesStructV2)) + SeriesStatsStruct.ADAPTER.encodedSizeWithTag(6, stats(seriesStructV2)) + protoAdapter.encodedSizeWithTag(7, desc(seriesStructV2)) + User.ADAPTER.encodedSizeWithTag(8, author(seriesStructV2)) + protoAdapter.encodedSizeWithTag(9, extra(seriesStructV2)) + ShareInfo.ADAPTER.encodedSizeWithTag(10, share_info(seriesStructV2));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(11, series_type(seriesStructV2)) + ChargeStrategyStruct.ADAPTER.encodedSizeWithTag(12, charge_strategy(seriesStructV2)) + MixChargeStruct.ADAPTER.encodedSizeWithTag(13, charge_info(seriesStructV2)) + protoAdapter3.encodedSizeWithTag(14, is_iaa(seriesStructV2)) + SeriesIcpStruct.ADAPTER.encodedSizeWithTag(15, series_icp(seriesStructV2)) + EntVIPDataStruct.ADAPTER.encodedSizeWithTag(16, ent_vip_data(seriesStructV2)) + protoAdapter.encodedSizeWithTag(18, cover_label(seriesStructV2)) + EntPreAccessDataStruct.ADAPTER.encodedSizeWithTag(19, pre_access_data(seriesStructV2)) + protoAdapter.encodedSizeWithTag(20, log_extra(seriesStructV2)) + SeriesUIConfig.ADAPTER.encodedSizeWithTag(21, series_ui_config(seriesStructV2)) + protoAdapter3.asRepeated().encodedSizeWithTag(22, series_paid_type_list(seriesStructV2)) + AdSettingInfo.ADAPTER.encodedSizeWithTag(23, ad_setting_info(seriesStructV2)) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(24, paid_episodes(seriesStructV2)) + ReCreationMatchedStartPlayInfo.ADAPTER.encodedSizeWithTag(26, re_creation_matched_start_play_info(seriesStructV2)) + SeriesBarTagInfo.ADAPTER.encodedSizeWithTag(27, series_bar_tag_info(seriesStructV2)) + MarketingExposureInfo.ADAPTER.encodedSizeWithTag(28, marketing_exposure_info(seriesStructV2)) + SeriesAwemeRecommendEntranceStruct.ADAPTER.encodedSizeWithTag(29, series_aweme_recommend_entrance(seriesStructV2)) + CustomCoverLabelStruct.ADAPTER.encodedSizeWithTag(30, custom_cover_label(seriesStructV2)) + SeriesCommentTopBar.ADAPTER.encodedSizeWithTag(31, series_comment_top_bar(seriesStructV2)) + FeedContinuePlayBlockStrategy.ADAPTER.encodedSizeWithTag(32, feed_continue_play_block_strategy(seriesStructV2)) + SeriesLimitFreeConfig.ADAPTER.encodedSizeWithTag(33, platform_limit_free_config(seriesStructV2)) + SeriesContentStruct.ADAPTER.asRepeated().encodedSizeWithTag(34, series_content_types_new(seriesStructV2)) + protoAdapter.encodedSizeWithTag(35, real_name(seriesStructV2)) + SeriesRightsInfo.ADAPTER.encodedSizeWithTag(51, rights_info(seriesStructV2)) + ProtoAdapter.BOOL.encodedSizeWithTag(52, enable_use_new_ent_data(seriesStructV2)) + protoAdapter3.encodedSizeWithTag(53, content_sub_type(seriesStructV2)) + SeriesInteractive.ADAPTER.encodedSizeWithTag(54, series_interactive(seriesStructV2)) + protoAdapter2.encodedSizeWithTag(55, dark_icon_url(seriesStructV2)) + protoAdapter3.encodedSizeWithTag(56, disable_display_bar(seriesStructV2)) + protoAdapter3.encodedSizeWithTag(57, disable_display_bar_inner(seriesStructV2)) + protoAdapter2.encodedSizeWithTag(59, light_icon_url(seriesStructV2)) + SeriesRankInfoStruct.ADAPTER.encodedSizeWithTag(61, series_rank_info(seriesStructV2)) + SeriesPlayerStruct.ADAPTER.asRepeated().encodedSizeWithTag(62, actors(seriesStructV2)) + AdShowStrategy.ADAPTER.encodedSizeWithTag(65, ad_show_strategy(seriesStructV2));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SeriesStructV2 seriesStructV2) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, series_id(seriesStructV2));
        protoAdapter.encodeWithTag(protoWriter, 2, series_name(seriesStructV2));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 3, cover_url(seriesStructV2));
        protoAdapter2.encodeWithTag(protoWriter, 4, icon_url(seriesStructV2));
        SeriesStatusStruct.ADAPTER.encodeWithTag(protoWriter, 5, status(seriesStructV2));
        SeriesStatsStruct.ADAPTER.encodeWithTag(protoWriter, 6, stats(seriesStructV2));
        protoAdapter.encodeWithTag(protoWriter, 7, desc(seriesStructV2));
        User.ADAPTER.encodeWithTag(protoWriter, 8, author(seriesStructV2));
        protoAdapter.encodeWithTag(protoWriter, 9, extra(seriesStructV2));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 10, share_info(seriesStructV2));
        ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
        protoAdapter3.encodeWithTag(protoWriter, 11, series_type(seriesStructV2));
        ChargeStrategyStruct.ADAPTER.encodeWithTag(protoWriter, 12, charge_strategy(seriesStructV2));
        MixChargeStruct.ADAPTER.encodeWithTag(protoWriter, 13, charge_info(seriesStructV2));
        protoAdapter3.encodeWithTag(protoWriter, 14, is_iaa(seriesStructV2));
        SeriesIcpStruct.ADAPTER.encodeWithTag(protoWriter, 15, series_icp(seriesStructV2));
        EntVIPDataStruct.ADAPTER.encodeWithTag(protoWriter, 16, ent_vip_data(seriesStructV2));
        protoAdapter.encodeWithTag(protoWriter, 18, cover_label(seriesStructV2));
        EntPreAccessDataStruct.ADAPTER.encodeWithTag(protoWriter, 19, pre_access_data(seriesStructV2));
        protoAdapter.encodeWithTag(protoWriter, 20, log_extra(seriesStructV2));
        SeriesUIConfig.ADAPTER.encodeWithTag(protoWriter, 21, series_ui_config(seriesStructV2));
        protoAdapter3.asRepeated().encodeWithTag(protoWriter, 22, series_paid_type_list(seriesStructV2));
        AdSettingInfo.ADAPTER.encodeWithTag(protoWriter, 23, ad_setting_info(seriesStructV2));
        ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 24, paid_episodes(seriesStructV2));
        ReCreationMatchedStartPlayInfo.ADAPTER.encodeWithTag(protoWriter, 26, re_creation_matched_start_play_info(seriesStructV2));
        SeriesBarTagInfo.ADAPTER.encodeWithTag(protoWriter, 27, series_bar_tag_info(seriesStructV2));
        MarketingExposureInfo.ADAPTER.encodeWithTag(protoWriter, 28, marketing_exposure_info(seriesStructV2));
        SeriesAwemeRecommendEntranceStruct.ADAPTER.encodeWithTag(protoWriter, 29, series_aweme_recommend_entrance(seriesStructV2));
        CustomCoverLabelStruct.ADAPTER.encodeWithTag(protoWriter, 30, custom_cover_label(seriesStructV2));
        SeriesCommentTopBar.ADAPTER.encodeWithTag(protoWriter, 31, series_comment_top_bar(seriesStructV2));
        FeedContinuePlayBlockStrategy.ADAPTER.encodeWithTag(protoWriter, 32, feed_continue_play_block_strategy(seriesStructV2));
        SeriesLimitFreeConfig.ADAPTER.encodeWithTag(protoWriter, 33, platform_limit_free_config(seriesStructV2));
        SeriesContentStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 34, series_content_types_new(seriesStructV2));
        protoAdapter.encodeWithTag(protoWriter, 35, real_name(seriesStructV2));
        SeriesRightsInfo.ADAPTER.encodeWithTag(protoWriter, 51, rights_info(seriesStructV2));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 52, enable_use_new_ent_data(seriesStructV2));
        protoAdapter3.encodeWithTag(protoWriter, 53, content_sub_type(seriesStructV2));
        SeriesInteractive.ADAPTER.encodeWithTag(protoWriter, 54, series_interactive(seriesStructV2));
        protoAdapter2.encodeWithTag(protoWriter, 55, dark_icon_url(seriesStructV2));
        protoAdapter3.encodeWithTag(protoWriter, 56, disable_display_bar(seriesStructV2));
        protoAdapter3.encodeWithTag(protoWriter, 57, disable_display_bar_inner(seriesStructV2));
        protoAdapter2.encodeWithTag(protoWriter, 59, light_icon_url(seriesStructV2));
        SeriesRankInfoStruct.ADAPTER.encodeWithTag(protoWriter, 61, series_rank_info(seriesStructV2));
        SeriesPlayerStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 62, actors(seriesStructV2));
        AdShowStrategy.ADAPTER.encodeWithTag(protoWriter, 65, ad_show_strategy(seriesStructV2));
    }
}
