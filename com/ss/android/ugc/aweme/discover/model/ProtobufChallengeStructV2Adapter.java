package com.ss.android.ugc.aweme.discover.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ChallengeTemplate;
import java.util.List;

/* loaded from: classes22.dex */
public final class ProtobufChallengeStructV2Adapter extends ProtoAdapter<Challenge> {

    public static final class ProtoBuilder {
        public Boolean allow_upload_cover;
        public ChallengeAnnouncement announcement_info;
        public User author;
        public UrlModel background_image_url;
        public ChallengeTransform button;
        public CategoryCoverStruct category_cover_info;
        public String cha_name;
        public String cid;
        public Integer collect_stat;
        public Integer content_type;
        public UrlModel cover_item;
        public String cover_photo;
        public String desc;
        public ChallengeDisclaimer disclaimer;
        public String hashtag_profile;
        public String inspire_id;
        public Integer is_challenge;
        public Boolean is_commerce;
        public Integer is_hot_search;
        public Boolean is_pgcshow;
        public String link_action;
        public String link_text;
        public Integer link_type;
        public Integer module_type;
        public String profile_tag;
        public Integer publish_type;
        public String schema;
        public String search_schema;
        public ShareInfo share_info;
        public String sticker_id;
        public Integer sub_type;
        public Integer type;
        public ChallengeTemplate ugc_template;
        public String use_count_desc;
        public Integer user_count;
        public Long view_count;
        public List<Music> connect_music = Internal.newMutableList();
        public List<String> cha_attrs = Internal.newMutableList();
    }

    public ProtobufChallengeStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Challenge.class);
    }

    public ChallengeAnnouncement announcement_info(Challenge challenge) {
        return challenge.challengeAnnouncement;
    }

    public User author(Challenge challenge) {
        return challenge.author;
    }

    public UrlModel background_image_url(Challenge challenge) {
        return challenge.backgroundImageUrl;
    }

    public ChallengeTransform button(Challenge challenge) {
        return challenge.transfrom;
    }

    public CategoryCoverStruct category_cover_info(Challenge challenge) {
        return challenge.categoryCover;
    }

    public List<String> cha_attrs(Challenge challenge) {
        return challenge.attrs;
    }

    public String cha_name(Challenge challenge) {
        return challenge.challengeName;
    }

    public String cid(Challenge challenge) {
        return challenge.cid;
    }

    public List<Music> connect_music(Challenge challenge) {
        return challenge.connectMusics;
    }

    public UrlModel cover_item(Challenge challenge) {
        return challenge.coverItem;
    }

    public String cover_photo(Challenge challenge) {
        return challenge.challengeBgUrl;
    }

    public String desc(Challenge challenge) {
        return challenge.desc;
    }

    public ChallengeDisclaimer disclaimer(Challenge challenge) {
        return challenge.challengeDisclaimer;
    }

    public String hashtag_profile(Challenge challenge) {
        return challenge.challengeProfileUrl;
    }

    public String inspire_id(Challenge challenge) {
        return challenge.inspireId;
    }

    public String link_action(Challenge challenge) {
        return challenge.linkAction;
    }

    public String link_text(Challenge challenge) {
        return challenge.linkText;
    }

    public String profile_tag(Challenge challenge) {
        return challenge.profileTagUrl;
    }

    public String schema(Challenge challenge) {
        return challenge.schema;
    }

    public String search_schema(Challenge challenge) {
        return challenge.searchSchema;
    }

    public ShareInfo share_info(Challenge challenge) {
        return challenge.shareInfo;
    }

    public String sticker_id(Challenge challenge) {
        return challenge.stickerId;
    }

    public ChallengeTemplate ugc_template(Challenge challenge) {
        return challenge.ugcTemplate;
    }

    public String use_count_desc(Challenge challenge) {
        return challenge.useCountDesc;
    }

    public Boolean allow_upload_cover(Challenge challenge) {
        return Boolean.valueOf(challenge.allowUploadCover);
    }

    public Integer collect_stat(Challenge challenge) {
        return Integer.valueOf(challenge.collectStatus);
    }

    public Integer content_type(Challenge challenge) {
        return Integer.valueOf(challenge.contentType);
    }

    public Integer is_challenge(Challenge challenge) {
        return Integer.valueOf(challenge.isChallenge);
    }

    public Boolean is_commerce(Challenge challenge) {
        return Boolean.valueOf(challenge.isCommerceAndValid);
    }

    public Integer is_hot_search(Challenge challenge) {
        return Integer.valueOf(challenge.isHotSearch);
    }

    public Boolean is_pgcshow(Challenge challenge) {
        return Boolean.valueOf(challenge.pgcshow);
    }

    public Integer link_type(Challenge challenge) {
        return Integer.valueOf(challenge.linkType);
    }

    public Integer module_type(Challenge challenge) {
        return Integer.valueOf(challenge.moduleType);
    }

    public Integer publish_type(Challenge challenge) {
        return Integer.valueOf(challenge.publishType);
    }

    public Integer sub_type(Challenge challenge) {
        return Integer.valueOf(challenge.subType);
    }

    public Integer type(Challenge challenge) {
        return Integer.valueOf(challenge.type);
    }

    public Integer user_count(Challenge challenge) {
        return Integer.valueOf(challenge.userCount);
    }

    public Long view_count(Challenge challenge) {
        return Long.valueOf(challenge.viewCount);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Challenge challenge) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, cid(challenge)) + protoAdapter.encodedSizeWithTag(2, cha_name(challenge)) + protoAdapter.encodedSizeWithTag(3, desc(challenge)) + protoAdapter.encodedSizeWithTag(4, schema(challenge)) + User.ADAPTER.encodedSizeWithTag(5, author(challenge));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, user_count(challenge)) + ShareInfo.ADAPTER.encodedSizeWithTag(7, share_info(challenge)) + Music.ADAPTER.asRepeated().encodedSizeWithTag(8, connect_music(challenge)) + protoAdapter2.encodedSizeWithTag(9, type(challenge)) + protoAdapter.encodedSizeWithTag(10, use_count_desc(challenge)) + protoAdapter2.encodedSizeWithTag(11, sub_type(challenge));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(12, background_image_url(challenge)) + protoAdapter.encodedSizeWithTag(13, sticker_id(challenge)) + protoAdapter.encodedSizeWithTag(14, link_text(challenge)) + protoAdapter.encodedSizeWithTag(15, link_action(challenge));
        ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(16, is_pgcshow(challenge)) + protoAdapter2.encodedSizeWithTag(17, collect_stat(challenge)) + protoAdapter3.encodedSizeWithTag(18, cover_item(challenge)) + protoAdapter2.encodedSizeWithTag(19, is_challenge(challenge)) + ProtoAdapter.INT64.encodedSizeWithTag(20, view_count(challenge)) + ChallengeDisclaimer.ADAPTER.encodedSizeWithTag(21, disclaimer(challenge)) + protoAdapter4.encodedSizeWithTag(22, allow_upload_cover(challenge)) + protoAdapter4.encodedSizeWithTag(23, is_commerce(challenge)) + CategoryCoverStruct.ADAPTER.encodedSizeWithTag(24, category_cover_info(challenge)) + protoAdapter.encodedSizeWithTag(25, hashtag_profile(challenge)) + protoAdapter.encodedSizeWithTag(26, cover_photo(challenge)) + protoAdapter2.encodedSizeWithTag(27, is_hot_search(challenge)) + protoAdapter2.encodedSizeWithTag(28, link_type(challenge)) + ChallengeAnnouncement.ADAPTER.encodedSizeWithTag(29, announcement_info(challenge)) + protoAdapter2.encodedSizeWithTag(30, content_type(challenge)) + protoAdapter2.encodedSizeWithTag(31, module_type(challenge)) + protoAdapter.encodedSizeWithTag(32, profile_tag(challenge)) + protoAdapter.asRepeated().encodedSizeWithTag(33, cha_attrs(challenge)) + ChallengeTransform.ADAPTER.encodedSizeWithTag(34, button(challenge)) + protoAdapter.encodedSizeWithTag(69, search_schema(challenge)) + protoAdapter.encodedSizeWithTag(71, inspire_id(challenge)) + ChallengeTemplate.ADAPTER.encodedSizeWithTag(74, ugc_template(challenge)) + protoAdapter2.encodedSizeWithTag(75, publish_type(challenge));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Challenge decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 69) {
                    if (iNextTag != 71) {
                        if (iNextTag != 74) {
                            if (iNextTag != 75) {
                                switch (iNextTag) {
                                    case 1:
                                        protoBuilder.cid = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 2:
                                        protoBuilder.cha_name = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 3:
                                        protoBuilder.desc = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 4:
                                        protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 5:
                                        protoBuilder.author = User.ADAPTER.decode(protoReader);
                                        break;
                                    case 6:
                                        protoBuilder.user_count = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 7:
                                        protoBuilder.share_info = ShareInfo.ADAPTER.decode(protoReader);
                                        break;
                                    case 8:
                                        protoBuilder.connect_music.add(Music.ADAPTER.decode(protoReader));
                                        break;
                                    case 9:
                                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 10:
                                        protoBuilder.use_count_desc = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 11:
                                        protoBuilder.sub_type = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 12:
                                        protoBuilder.background_image_url = UrlModel.ADAPTER.decode(protoReader);
                                        break;
                                    case 13:
                                        protoBuilder.sticker_id = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 14:
                                        protoBuilder.link_text = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 15:
                                        protoBuilder.link_action = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 16:
                                        protoBuilder.is_pgcshow = ProtoAdapter.BOOL.decode(protoReader);
                                        break;
                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                        protoBuilder.collect_stat = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 18:
                                        protoBuilder.cover_item = UrlModel.ADAPTER.decode(protoReader);
                                        break;
                                    case 19:
                                        protoBuilder.is_challenge = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 20:
                                        protoBuilder.view_count = ProtoAdapter.INT64.decode(protoReader);
                                        break;
                                    case 21:
                                        protoBuilder.disclaimer = ChallengeDisclaimer.ADAPTER.decode(protoReader);
                                        break;
                                    case MotionEventCompat.AXIS_GAS /* 22 */:
                                        protoBuilder.allow_upload_cover = ProtoAdapter.BOOL.decode(protoReader);
                                        break;
                                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                        protoBuilder.is_commerce = ProtoAdapter.BOOL.decode(protoReader);
                                        break;
                                    case 24:
                                        protoBuilder.category_cover_info = CategoryCoverStruct.ADAPTER.decode(protoReader);
                                        break;
                                    case MotionEventCompat.AXIS_TILT /* 25 */:
                                        protoBuilder.hashtag_profile = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case 26:
                                        protoBuilder.cover_photo = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                        protoBuilder.is_hot_search = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 28:
                                        protoBuilder.link_type = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 29:
                                        protoBuilder.announcement_info = ChallengeAnnouncement.ADAPTER.decode(protoReader);
                                        break;
                                    case 30:
                                        protoBuilder.content_type = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 31:
                                        protoBuilder.module_type = ProtoAdapter.INT32.decode(protoReader);
                                        break;
                                    case 32:
                                        protoBuilder.profile_tag = ProtoAdapter.STRING.decode(protoReader);
                                        break;
                                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                        protoBuilder.cha_attrs.add(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                        protoBuilder.button = ChallengeTransform.ADAPTER.decode(protoReader);
                                        break;
                                    default:
                                        protoReader.skip();
                                        break;
                                }
                            } else {
                                protoBuilder.publish_type = ProtoAdapter.INT32.decode(protoReader);
                            }
                        } else {
                            protoBuilder.ugc_template = ChallengeTemplate.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.inspire_id = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.search_schema = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                Challenge challenge = new Challenge();
                String str = protoBuilder.cid;
                if (str != null) {
                    challenge.cid = str;
                }
                String str2 = protoBuilder.cha_name;
                if (str2 != null) {
                    challenge.challengeName = str2;
                }
                String str3 = protoBuilder.desc;
                if (str3 != null) {
                    challenge.desc = str3;
                }
                String str4 = protoBuilder.schema;
                if (str4 != null) {
                    challenge.schema = str4;
                }
                User user = protoBuilder.author;
                if (user != null) {
                    challenge.author = user;
                }
                Integer num = protoBuilder.user_count;
                if (num != null) {
                    challenge.userCount = num.intValue();
                }
                ShareInfo shareInfo = protoBuilder.share_info;
                if (shareInfo != null) {
                    challenge.shareInfo = shareInfo;
                }
                List<Music> list = protoBuilder.connect_music;
                if (list != null) {
                    challenge.connectMusics = list;
                }
                Integer num2 = protoBuilder.type;
                if (num2 != null) {
                    challenge.type = num2.intValue();
                }
                String str5 = protoBuilder.use_count_desc;
                if (str5 != null) {
                    challenge.useCountDesc = str5;
                }
                Integer num3 = protoBuilder.sub_type;
                if (num3 != null) {
                    challenge.subType = num3.intValue();
                }
                UrlModel urlModel = protoBuilder.background_image_url;
                if (urlModel != null) {
                    challenge.backgroundImageUrl = urlModel;
                }
                String str6 = protoBuilder.sticker_id;
                if (str6 != null) {
                    challenge.stickerId = str6;
                }
                String str7 = protoBuilder.link_text;
                if (str7 != null) {
                    challenge.linkText = str7;
                }
                String str8 = protoBuilder.link_action;
                if (str8 != null) {
                    challenge.linkAction = str8;
                }
                Boolean bool = protoBuilder.is_pgcshow;
                if (bool != null) {
                    challenge.pgcshow = bool.booleanValue();
                }
                Integer num4 = protoBuilder.collect_stat;
                if (num4 != null) {
                    challenge.collectStatus = num4.intValue();
                }
                UrlModel urlModel2 = protoBuilder.cover_item;
                if (urlModel2 != null) {
                    challenge.coverItem = urlModel2;
                }
                Integer num5 = protoBuilder.is_challenge;
                if (num5 != null) {
                    challenge.isChallenge = num5.intValue();
                }
                Long l = protoBuilder.view_count;
                if (l != null) {
                    challenge.viewCount = l.longValue();
                }
                ChallengeDisclaimer challengeDisclaimer = protoBuilder.disclaimer;
                if (challengeDisclaimer != null) {
                    challenge.challengeDisclaimer = challengeDisclaimer;
                }
                Boolean bool2 = protoBuilder.allow_upload_cover;
                if (bool2 != null) {
                    challenge.allowUploadCover = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.is_commerce;
                if (bool3 != null) {
                    challenge.isCommerceAndValid = bool3.booleanValue();
                }
                CategoryCoverStruct categoryCoverStruct = protoBuilder.category_cover_info;
                if (categoryCoverStruct != null) {
                    challenge.categoryCover = categoryCoverStruct;
                }
                String str9 = protoBuilder.hashtag_profile;
                if (str9 != null) {
                    challenge.challengeProfileUrl = str9;
                }
                String str10 = protoBuilder.cover_photo;
                if (str10 != null) {
                    challenge.challengeBgUrl = str10;
                }
                Integer num6 = protoBuilder.is_hot_search;
                if (num6 != null) {
                    challenge.isHotSearch = num6.intValue();
                }
                Integer num7 = protoBuilder.link_type;
                if (num7 != null) {
                    challenge.linkType = num7.intValue();
                }
                ChallengeAnnouncement challengeAnnouncement = protoBuilder.announcement_info;
                if (challengeAnnouncement != null) {
                    challenge.challengeAnnouncement = challengeAnnouncement;
                }
                Integer num8 = protoBuilder.content_type;
                if (num8 != null) {
                    challenge.contentType = num8.intValue();
                }
                Integer num9 = protoBuilder.module_type;
                if (num9 != null) {
                    challenge.moduleType = num9.intValue();
                }
                String str11 = protoBuilder.profile_tag;
                if (str11 != null) {
                    challenge.profileTagUrl = str11;
                }
                List<String> list2 = protoBuilder.cha_attrs;
                if (list2 != null) {
                    challenge.attrs = list2;
                }
                ChallengeTransform challengeTransform = protoBuilder.button;
                if (challengeTransform != null) {
                    challenge.transfrom = challengeTransform;
                }
                String str12 = protoBuilder.search_schema;
                if (str12 != null) {
                    challenge.searchSchema = str12;
                }
                String str13 = protoBuilder.inspire_id;
                if (str13 != null) {
                    challenge.inspireId = str13;
                }
                ChallengeTemplate challengeTemplate = protoBuilder.ugc_template;
                if (challengeTemplate != null) {
                    challenge.ugcTemplate = challengeTemplate;
                }
                Integer num10 = protoBuilder.publish_type;
                if (num10 != null) {
                    challenge.publishType = num10.intValue();
                }
                return challenge;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Challenge challenge) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, cid(challenge));
        protoAdapter.encodeWithTag(protoWriter, 2, cha_name(challenge));
        protoAdapter.encodeWithTag(protoWriter, 3, desc(challenge));
        protoAdapter.encodeWithTag(protoWriter, 4, schema(challenge));
        User.ADAPTER.encodeWithTag(protoWriter, 5, author(challenge));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 6, user_count(challenge));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 7, share_info(challenge));
        Music.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, connect_music(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 9, type(challenge));
        protoAdapter.encodeWithTag(protoWriter, 10, use_count_desc(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 11, sub_type(challenge));
        ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 12, background_image_url(challenge));
        protoAdapter.encodeWithTag(protoWriter, 13, sticker_id(challenge));
        protoAdapter.encodeWithTag(protoWriter, 14, link_text(challenge));
        protoAdapter.encodeWithTag(protoWriter, 15, link_action(challenge));
        ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
        protoAdapter4.encodeWithTag(protoWriter, 16, is_pgcshow(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 17, collect_stat(challenge));
        protoAdapter3.encodeWithTag(protoWriter, 18, cover_item(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 19, is_challenge(challenge));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 20, view_count(challenge));
        ChallengeDisclaimer.ADAPTER.encodeWithTag(protoWriter, 21, disclaimer(challenge));
        protoAdapter4.encodeWithTag(protoWriter, 22, allow_upload_cover(challenge));
        protoAdapter4.encodeWithTag(protoWriter, 23, is_commerce(challenge));
        CategoryCoverStruct.ADAPTER.encodeWithTag(protoWriter, 24, category_cover_info(challenge));
        protoAdapter.encodeWithTag(protoWriter, 25, hashtag_profile(challenge));
        protoAdapter.encodeWithTag(protoWriter, 26, cover_photo(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 27, is_hot_search(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 28, link_type(challenge));
        ChallengeAnnouncement.ADAPTER.encodeWithTag(protoWriter, 29, announcement_info(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 30, content_type(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 31, module_type(challenge));
        protoAdapter.encodeWithTag(protoWriter, 32, profile_tag(challenge));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 33, cha_attrs(challenge));
        ChallengeTransform.ADAPTER.encodeWithTag(protoWriter, 34, button(challenge));
        protoAdapter.encodeWithTag(protoWriter, 69, search_schema(challenge));
        protoAdapter.encodeWithTag(protoWriter, 71, inspire_id(challenge));
        ChallengeTemplate.ADAPTER.encodeWithTag(protoWriter, 74, ugc_template(challenge));
        protoAdapter2.encodeWithTag(protoWriter, 75, publish_type(challenge));
    }
}
