package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.aweme.EditAwemeBarInfo;

/* loaded from: classes44.dex */
public final class ProtobufAwemeStatusStructV2Adapter extends ProtoAdapter<AwemeStatus> {

    public static final class ProtoBuilder {
        public Boolean allow_comment;
        public Boolean allow_friend_recommend;
        public Boolean allow_friend_recommend_guide;
        public Boolean allow_self_recommend_to_friend;
        public Boolean allow_share;
        public EditAwemeBarInfo aweme_edit_info;
        public String aweme_id;
        public Integer delete_status;
        public Integer dont_share_status;
        public Integer downgrade_user_status;
        public Integer download_status;
        public Integer enable_soft_delete;
        public Boolean in_reviewing;
        public Boolean is_delete;
        public Boolean is_private;
        public Boolean is_prohibited;
        public Long item_version;
        public Long listen_video_status;
        public Integer part_see;
        public Integer privacy_panel_version;
        public Integer private_status;
        public Integer reviewed;
        public Boolean reviewed_friend_see;
        public Boolean self_see;
        public Long soft_expire_time;
        public Integer user_status;
        public Integer user_status_filtered;
        public Integer video_hide_search;
        public Boolean with_fusion_goods;
        public Boolean with_goods;
        public Boolean yumme_hit_n1;
    }

    public ProtobufAwemeStatusStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeStatus.class);
    }

    public EditAwemeBarInfo aweme_edit_info(AwemeStatus awemeStatus) {
        return awemeStatus.awemeEditInfo;
    }

    public String aweme_id(AwemeStatus awemeStatus) {
        return awemeStatus.awemeId;
    }

    public Integer downgrade_user_status(AwemeStatus awemeStatus) {
        return awemeStatus.downgradeUserStatus;
    }

    public Boolean is_private(AwemeStatus awemeStatus) {
        return awemeStatus.isPrivate;
    }

    public Boolean reviewed_friend_see(AwemeStatus awemeStatus) {
        return awemeStatus.reviewedFriendSee;
    }

    public Boolean with_goods(AwemeStatus awemeStatus) {
        return awemeStatus.withGoods;
    }

    public Boolean allow_comment(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.allowComment);
    }

    public Boolean allow_friend_recommend(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.allowFriendRecommend);
    }

    public Boolean allow_friend_recommend_guide(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.allowFriendRecommendGuide);
    }

    public Boolean allow_self_recommend_to_friend(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.allowSelfRecommendToFriend);
    }

    public Boolean allow_share(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.allowShare);
    }

    public Integer delete_status(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.deleteStatus);
    }

    public Integer dont_share_status(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.excludeStatus);
    }

    public Integer download_status(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.downloadStatus);
    }

    public Integer enable_soft_delete(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.enableSoftDelete);
    }

    public Boolean in_reviewing(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.inReviewing);
    }

    public Boolean is_delete(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.isDelete);
    }

    public Boolean is_prohibited(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.isProhibited);
    }

    public Long item_version(AwemeStatus awemeStatus) {
        return Long.valueOf(awemeStatus.itemVersion);
    }

    public Long listen_video_status(AwemeStatus awemeStatus) {
        return Long.valueOf(awemeStatus.listenVideoStatus);
    }

    public Integer part_see(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.partSee);
    }

    public Integer privacy_panel_version(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.privacyPanelVersion);
    }

    public Integer private_status(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.privateStatus);
    }

    public Integer reviewed(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.reviewed);
    }

    public Boolean self_see(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.selfSee);
    }

    public Long soft_expire_time(AwemeStatus awemeStatus) {
        return Long.valueOf(awemeStatus.softExpireTime);
    }

    public Integer user_status(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.userStatus);
    }

    public Integer user_status_filtered(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.userStatusFiltered);
    }

    public Integer video_hide_search(AwemeStatus awemeStatus) {
        return Integer.valueOf(awemeStatus.allowRecommend);
    }

    public Boolean with_fusion_goods(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.withFusionGoods);
    }

    public Boolean yumme_hit_n1(AwemeStatus awemeStatus) {
        return Boolean.valueOf(awemeStatus.yummeHitN1);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeStatus awemeStatus) {
        int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, aweme_id(awemeStatus));
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, is_delete(awemeStatus)) + protoAdapter.encodedSizeWithTag(3, allow_share(awemeStatus)) + protoAdapter.encodedSizeWithTag(4, allow_comment(awemeStatus)) + protoAdapter.encodedSizeWithTag(5, is_private(awemeStatus)) + protoAdapter.encodedSizeWithTag(6, with_goods(awemeStatus));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(7, private_status(awemeStatus)) + protoAdapter.encodedSizeWithTag(8, with_fusion_goods(awemeStatus)) + protoAdapter.encodedSizeWithTag(9, in_reviewing(awemeStatus)) + protoAdapter2.encodedSizeWithTag(10, reviewed(awemeStatus)) + protoAdapter.encodedSizeWithTag(11, self_see(awemeStatus)) + protoAdapter.encodedSizeWithTag(12, is_prohibited(awemeStatus)) + protoAdapter2.encodedSizeWithTag(13, download_status(awemeStatus)) + protoAdapter2.encodedSizeWithTag(14, dont_share_status(awemeStatus)) + protoAdapter2.encodedSizeWithTag(15, video_hide_search(awemeStatus)) + EditAwemeBarInfo.ADAPTER.encodedSizeWithTag(16, aweme_edit_info(awemeStatus)) + protoAdapter.encodedSizeWithTag(17, reviewed_friend_see(awemeStatus)) + protoAdapter2.encodedSizeWithTag(18, part_see(awemeStatus));
        ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
        return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(19, item_version(awemeStatus)) + protoAdapter3.encodedSizeWithTag(20, listen_video_status(awemeStatus)) + protoAdapter.encodedSizeWithTag(21, allow_friend_recommend(awemeStatus)) + protoAdapter.encodedSizeWithTag(22, allow_self_recommend_to_friend(awemeStatus)) + protoAdapter.encodedSizeWithTag(23, allow_friend_recommend_guide(awemeStatus)) + protoAdapter.encodedSizeWithTag(24, yumme_hit_n1(awemeStatus)) + protoAdapter2.encodedSizeWithTag(25, user_status(awemeStatus)) + protoAdapter2.encodedSizeWithTag(26, user_status_filtered(awemeStatus)) + protoAdapter2.encodedSizeWithTag(27, privacy_panel_version(awemeStatus)) + protoAdapter2.encodedSizeWithTag(28, downgrade_user_status(awemeStatus)) + protoAdapter2.encodedSizeWithTag(29, delete_status(awemeStatus)) + protoAdapter3.encodedSizeWithTag(31, soft_expire_time(awemeStatus)) + protoAdapter2.encodedSizeWithTag(32, enable_soft_delete(awemeStatus));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeStatus decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.aweme_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.is_delete = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.allow_share = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.allow_comment = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.is_private = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.with_goods = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.private_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.with_fusion_goods = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.in_reviewing = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.reviewed = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.self_see = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.is_prohibited = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.download_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.dont_share_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.video_hide_search = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.aweme_edit_info = EditAwemeBarInfo.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.reviewed_friend_see = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.part_see = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.item_version = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 20:
                        protoBuilder.listen_video_status = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.allow_friend_recommend = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.allow_self_recommend_to_friend = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        protoBuilder.allow_friend_recommend_guide = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 24:
                        protoBuilder.yumme_hit_n1 = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        protoBuilder.user_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 26:
                        protoBuilder.user_status_filtered = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        protoBuilder.privacy_panel_version = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 28:
                        protoBuilder.downgrade_user_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 29:
                        protoBuilder.delete_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 30:
                    default:
                        protoReader.skip();
                        break;
                    case 31:
                        protoBuilder.soft_expire_time = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 32:
                        protoBuilder.enable_soft_delete = ProtoAdapter.INT32.decode(protoReader);
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeStatus awemeStatus = new AwemeStatus();
                String str = protoBuilder.aweme_id;
                if (str != null) {
                    awemeStatus.awemeId = str;
                }
                Boolean bool = protoBuilder.is_delete;
                if (bool != null) {
                    awemeStatus.isDelete = bool.booleanValue();
                }
                Boolean bool2 = protoBuilder.allow_share;
                if (bool2 != null) {
                    awemeStatus.allowShare = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.allow_comment;
                if (bool3 != null) {
                    awemeStatus.allowComment = bool3.booleanValue();
                }
                Boolean bool4 = protoBuilder.is_private;
                if (bool4 != null) {
                    awemeStatus.isPrivate = bool4;
                }
                Boolean bool5 = protoBuilder.with_goods;
                if (bool5 != null) {
                    awemeStatus.withGoods = bool5;
                }
                Integer num = protoBuilder.private_status;
                if (num != null) {
                    awemeStatus.privateStatus = num.intValue();
                }
                Boolean bool6 = protoBuilder.with_fusion_goods;
                if (bool6 != null) {
                    awemeStatus.withFusionGoods = bool6.booleanValue();
                }
                Boolean bool7 = protoBuilder.in_reviewing;
                if (bool7 != null) {
                    awemeStatus.inReviewing = bool7.booleanValue();
                }
                Integer num2 = protoBuilder.reviewed;
                if (num2 != null) {
                    awemeStatus.reviewed = num2.intValue();
                }
                Boolean bool8 = protoBuilder.self_see;
                if (bool8 != null) {
                    awemeStatus.selfSee = bool8.booleanValue();
                }
                Boolean bool9 = protoBuilder.is_prohibited;
                if (bool9 != null) {
                    awemeStatus.isProhibited = bool9.booleanValue();
                }
                Integer num3 = protoBuilder.download_status;
                if (num3 != null) {
                    awemeStatus.downloadStatus = num3.intValue();
                }
                Integer num4 = protoBuilder.dont_share_status;
                if (num4 != null) {
                    awemeStatus.excludeStatus = num4.intValue();
                }
                Integer num5 = protoBuilder.video_hide_search;
                if (num5 != null) {
                    awemeStatus.allowRecommend = num5.intValue();
                }
                EditAwemeBarInfo editAwemeBarInfo = protoBuilder.aweme_edit_info;
                if (editAwemeBarInfo != null) {
                    awemeStatus.awemeEditInfo = editAwemeBarInfo;
                }
                Boolean bool10 = protoBuilder.reviewed_friend_see;
                if (bool10 != null) {
                    awemeStatus.reviewedFriendSee = bool10;
                }
                Integer num6 = protoBuilder.part_see;
                if (num6 != null) {
                    awemeStatus.partSee = num6.intValue();
                }
                Long l = protoBuilder.item_version;
                if (l != null) {
                    awemeStatus.itemVersion = l.longValue();
                }
                Long l2 = protoBuilder.listen_video_status;
                if (l2 != null) {
                    awemeStatus.listenVideoStatus = l2.longValue();
                }
                Boolean bool11 = protoBuilder.allow_friend_recommend;
                if (bool11 != null) {
                    awemeStatus.allowFriendRecommend = bool11.booleanValue();
                }
                Boolean bool12 = protoBuilder.allow_self_recommend_to_friend;
                if (bool12 != null) {
                    awemeStatus.allowSelfRecommendToFriend = bool12.booleanValue();
                }
                Boolean bool13 = protoBuilder.allow_friend_recommend_guide;
                if (bool13 != null) {
                    awemeStatus.allowFriendRecommendGuide = bool13.booleanValue();
                }
                Boolean bool14 = protoBuilder.yumme_hit_n1;
                if (bool14 != null) {
                    awemeStatus.yummeHitN1 = bool14.booleanValue();
                }
                Integer num7 = protoBuilder.user_status;
                if (num7 != null) {
                    awemeStatus.userStatus = num7.intValue();
                }
                Integer num8 = protoBuilder.user_status_filtered;
                if (num8 != null) {
                    awemeStatus.userStatusFiltered = num8.intValue();
                }
                Integer num9 = protoBuilder.privacy_panel_version;
                if (num9 != null) {
                    awemeStatus.privacyPanelVersion = num9.intValue();
                }
                Integer num10 = protoBuilder.downgrade_user_status;
                if (num10 != null) {
                    awemeStatus.downgradeUserStatus = num10;
                }
                Integer num11 = protoBuilder.delete_status;
                if (num11 != null) {
                    awemeStatus.deleteStatus = num11.intValue();
                }
                Long l3 = protoBuilder.soft_expire_time;
                if (l3 != null) {
                    awemeStatus.softExpireTime = l3.longValue();
                }
                Integer num12 = protoBuilder.enable_soft_delete;
                if (num12 != null) {
                    awemeStatus.enableSoftDelete = num12.intValue();
                }
                return awemeStatus;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeStatus awemeStatus) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aweme_id(awemeStatus));
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 2, is_delete(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 3, allow_share(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 4, allow_comment(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 5, is_private(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 6, with_goods(awemeStatus));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 7, private_status(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 8, with_fusion_goods(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 9, in_reviewing(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 10, reviewed(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 11, self_see(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 12, is_prohibited(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 13, download_status(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 14, dont_share_status(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 15, video_hide_search(awemeStatus));
        EditAwemeBarInfo.ADAPTER.encodeWithTag(protoWriter, 16, aweme_edit_info(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 17, reviewed_friend_see(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 18, part_see(awemeStatus));
        ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
        protoAdapter3.encodeWithTag(protoWriter, 19, item_version(awemeStatus));
        protoAdapter3.encodeWithTag(protoWriter, 20, listen_video_status(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 21, allow_friend_recommend(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 22, allow_self_recommend_to_friend(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 23, allow_friend_recommend_guide(awemeStatus));
        protoAdapter.encodeWithTag(protoWriter, 24, yumme_hit_n1(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 25, user_status(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 26, user_status_filtered(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 27, privacy_panel_version(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 28, downgrade_user_status(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 29, delete_status(awemeStatus));
        protoAdapter3.encodeWithTag(protoWriter, 31, soft_expire_time(awemeStatus));
        protoAdapter2.encodeWithTag(protoWriter, 32, enable_soft_delete(awemeStatus));
    }
}
