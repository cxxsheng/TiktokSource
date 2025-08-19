package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.ugc.aweme.AwemeLiteButtonStruct;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;

/* loaded from: classes49.dex */
public final class ProtobufAwemeLiteStructV2Adapter extends ProtoAdapter<AwemeLiteStruct> {

    public static final class ProtoBuilder {
        public AwemeLiteInteractionStruct aweme_lite_interaction_info;
        public AwemeLiteButtonStruct button;
        public Boolean can_done_lite_video_interaction;
        public Boolean can_done_share_private_chat_task;
        public String coin_tab_source;
        public AwemeLiteFeedFissionStruct feed_fission;
        public Boolean has_interaction_gift_tab;
        public Integer is_lite_comment_inspire_a;
        public Integer is_lite_red_pack_item;
        public Boolean is_lite_video_interaction_item;
        public AwemeLiteButtonStruct music_cover_button;
        public Integer red_pack_user_status;
        public Boolean show_coin_tab;
        public Boolean show_interaction_gift_tab;
        public String social_libra_info;
        public String task_token;
    }

    public ProtobufAwemeLiteStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeLiteStruct.class);
    }

    public AwemeLiteInteractionStruct aweme_lite_interaction_info(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.awemeLiteInteractionInfo;
    }

    public AwemeLiteButtonStruct button(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.button;
    }

    public Boolean can_done_share_private_chat_task(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.canDoneSharePrivateChatTask;
    }

    public String coin_tab_source(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.coinTabSource;
    }

    public AwemeLiteFeedFissionStruct feed_fission(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.feedFission;
    }

    public AwemeLiteButtonStruct music_cover_button(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.musicCoverButton;
    }

    public String social_libra_info(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.socialLibraInfo;
    }

    public String task_token(AwemeLiteStruct awemeLiteStruct) {
        return awemeLiteStruct.taskToken;
    }

    public Boolean can_done_lite_video_interaction(AwemeLiteStruct awemeLiteStruct) {
        return Boolean.valueOf(awemeLiteStruct.canDoneLiteVideoInteraction);
    }

    public Boolean has_interaction_gift_tab(AwemeLiteStruct awemeLiteStruct) {
        return Boolean.valueOf(awemeLiteStruct.hasInteractionGiftTab);
    }

    public Integer is_lite_comment_inspire_a(AwemeLiteStruct awemeLiteStruct) {
        return Integer.valueOf(awemeLiteStruct.isLiteCommentInspireA);
    }

    public Integer is_lite_red_pack_item(AwemeLiteStruct awemeLiteStruct) {
        return Integer.valueOf(awemeLiteStruct.isLiteRedPackItem);
    }

    public Boolean is_lite_video_interaction_item(AwemeLiteStruct awemeLiteStruct) {
        return Boolean.valueOf(awemeLiteStruct.isLiteVideoInteractionItem);
    }

    public Integer red_pack_user_status(AwemeLiteStruct awemeLiteStruct) {
        return Integer.valueOf(awemeLiteStruct.redPackUserStatus);
    }

    public Boolean show_coin_tab(AwemeLiteStruct awemeLiteStruct) {
        return Boolean.valueOf(awemeLiteStruct.showCoinTab);
    }

    public Boolean show_interaction_gift_tab(AwemeLiteStruct awemeLiteStruct) {
        return Boolean.valueOf(awemeLiteStruct.showInteractionGiftTab);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeLiteStruct awemeLiteStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, is_lite_red_pack_item(awemeLiteStruct));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, can_done_share_private_chat_task(awemeLiteStruct)) + protoAdapter2.encodedSizeWithTag(3, can_done_lite_video_interaction(awemeLiteStruct)) + protoAdapter2.encodedSizeWithTag(4, is_lite_video_interaction_item(awemeLiteStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, task_token(awemeLiteStruct)) + protoAdapter.encodedSizeWithTag(6, red_pack_user_status(awemeLiteStruct));
        ProtoAdapter<AwemeLiteButtonStruct> protoAdapter4 = AwemeLiteButtonStruct.ADAPTER;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(7, button(awemeLiteStruct)) + protoAdapter2.encodedSizeWithTag(8, show_coin_tab(awemeLiteStruct)) + protoAdapter3.encodedSizeWithTag(9, coin_tab_source(awemeLiteStruct)) + protoAdapter3.encodedSizeWithTag(10, social_libra_info(awemeLiteStruct)) + protoAdapter2.encodedSizeWithTag(11, has_interaction_gift_tab(awemeLiteStruct)) + protoAdapter2.encodedSizeWithTag(12, show_interaction_gift_tab(awemeLiteStruct)) + protoAdapter4.encodedSizeWithTag(13, music_cover_button(awemeLiteStruct)) + AwemeLiteInteractionStruct.ADAPTER.encodedSizeWithTag(14, aweme_lite_interaction_info(awemeLiteStruct)) + protoAdapter.encodedSizeWithTag(15, is_lite_comment_inspire_a(awemeLiteStruct)) + AwemeLiteFeedFissionStruct.ADAPTER.encodedSizeWithTag(16, feed_fission(awemeLiteStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeLiteStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.is_lite_red_pack_item = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.can_done_share_private_chat_task = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.can_done_lite_video_interaction = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.is_lite_video_interaction_item = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.task_token = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.red_pack_user_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.button = AwemeLiteButtonStruct.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.show_coin_tab = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.coin_tab_source = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.social_libra_info = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.has_interaction_gift_tab = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.show_interaction_gift_tab = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.music_cover_button = AwemeLiteButtonStruct.ADAPTER.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.aweme_lite_interaction_info = AwemeLiteInteractionStruct.ADAPTER.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.is_lite_comment_inspire_a = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.feed_fission = AwemeLiteFeedFissionStruct.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeLiteStruct awemeLiteStruct = new AwemeLiteStruct();
                Integer num = protoBuilder.is_lite_red_pack_item;
                if (num != null) {
                    awemeLiteStruct.isLiteRedPackItem = num.intValue();
                }
                Boolean bool = protoBuilder.can_done_share_private_chat_task;
                if (bool != null) {
                    awemeLiteStruct.canDoneSharePrivateChatTask = bool;
                }
                Boolean bool2 = protoBuilder.can_done_lite_video_interaction;
                if (bool2 != null) {
                    awemeLiteStruct.canDoneLiteVideoInteraction = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.is_lite_video_interaction_item;
                if (bool3 != null) {
                    awemeLiteStruct.isLiteVideoInteractionItem = bool3.booleanValue();
                }
                String str = protoBuilder.task_token;
                if (str != null) {
                    awemeLiteStruct.taskToken = str;
                }
                Integer num2 = protoBuilder.red_pack_user_status;
                if (num2 != null) {
                    awemeLiteStruct.redPackUserStatus = num2.intValue();
                }
                AwemeLiteButtonStruct awemeLiteButtonStruct = protoBuilder.button;
                if (awemeLiteButtonStruct != null) {
                    awemeLiteStruct.button = awemeLiteButtonStruct;
                }
                Boolean bool4 = protoBuilder.show_coin_tab;
                if (bool4 != null) {
                    awemeLiteStruct.showCoinTab = bool4.booleanValue();
                }
                String str2 = protoBuilder.coin_tab_source;
                if (str2 != null) {
                    awemeLiteStruct.coinTabSource = str2;
                }
                String str3 = protoBuilder.social_libra_info;
                if (str3 != null) {
                    awemeLiteStruct.socialLibraInfo = str3;
                }
                Boolean bool5 = protoBuilder.has_interaction_gift_tab;
                if (bool5 != null) {
                    awemeLiteStruct.hasInteractionGiftTab = bool5.booleanValue();
                }
                Boolean bool6 = protoBuilder.show_interaction_gift_tab;
                if (bool6 != null) {
                    awemeLiteStruct.showInteractionGiftTab = bool6.booleanValue();
                }
                AwemeLiteButtonStruct awemeLiteButtonStruct2 = protoBuilder.music_cover_button;
                if (awemeLiteButtonStruct2 != null) {
                    awemeLiteStruct.musicCoverButton = awemeLiteButtonStruct2;
                }
                AwemeLiteInteractionStruct awemeLiteInteractionStruct = protoBuilder.aweme_lite_interaction_info;
                if (awemeLiteInteractionStruct != null) {
                    awemeLiteStruct.awemeLiteInteractionInfo = awemeLiteInteractionStruct;
                }
                Integer num3 = protoBuilder.is_lite_comment_inspire_a;
                if (num3 != null) {
                    awemeLiteStruct.isLiteCommentInspireA = num3.intValue();
                }
                AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct = protoBuilder.feed_fission;
                if (awemeLiteFeedFissionStruct != null) {
                    awemeLiteStruct.feedFission = awemeLiteFeedFissionStruct;
                }
                return awemeLiteStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeLiteStruct awemeLiteStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, is_lite_red_pack_item(awemeLiteStruct));
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        protoAdapter2.encodeWithTag(protoWriter, 2, can_done_share_private_chat_task(awemeLiteStruct));
        protoAdapter2.encodeWithTag(protoWriter, 3, can_done_lite_video_interaction(awemeLiteStruct));
        protoAdapter2.encodeWithTag(protoWriter, 4, is_lite_video_interaction_item(awemeLiteStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        protoAdapter3.encodeWithTag(protoWriter, 5, task_token(awemeLiteStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, red_pack_user_status(awemeLiteStruct));
        ProtoAdapter<AwemeLiteButtonStruct> protoAdapter4 = AwemeLiteButtonStruct.ADAPTER;
        protoAdapter4.encodeWithTag(protoWriter, 7, button(awemeLiteStruct));
        protoAdapter2.encodeWithTag(protoWriter, 8, show_coin_tab(awemeLiteStruct));
        protoAdapter3.encodeWithTag(protoWriter, 9, coin_tab_source(awemeLiteStruct));
        protoAdapter3.encodeWithTag(protoWriter, 10, social_libra_info(awemeLiteStruct));
        protoAdapter2.encodeWithTag(protoWriter, 11, has_interaction_gift_tab(awemeLiteStruct));
        protoAdapter2.encodeWithTag(protoWriter, 12, show_interaction_gift_tab(awemeLiteStruct));
        protoAdapter4.encodeWithTag(protoWriter, 13, music_cover_button(awemeLiteStruct));
        AwemeLiteInteractionStruct.ADAPTER.encodeWithTag(protoWriter, 14, aweme_lite_interaction_info(awemeLiteStruct));
        protoAdapter.encodeWithTag(protoWriter, 15, is_lite_comment_inspire_a(awemeLiteStruct));
        AwemeLiteFeedFissionStruct.ADAPTER.encodeWithTag(protoWriter, 16, feed_fission(awemeLiteStruct));
    }
}
