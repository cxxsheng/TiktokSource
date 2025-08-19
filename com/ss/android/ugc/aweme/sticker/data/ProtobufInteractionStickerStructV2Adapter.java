package com.ss.android.ugc.aweme.sticker.data;

import X.C1675770tbI;
import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.ugc.aweme.AppointmentStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.GrootInteractionStickerStruct;
import com.ss.ugc.aweme.ImGroupStickerStruct;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import com.ss.ugc.aweme.MusicStickerStruct;
import com.ss.ugc.aweme.QuestionStickerStruct;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import com.ss.ugc.aweme.ScanInteractionStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.util.List;

/* loaded from: classes28.dex */
public final class ProtobufInteractionStickerStructV2Adapter extends ProtoAdapter<InteractStickerStruct> {
    public ProtobufInteractionStickerStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, InteractStickerStruct.class);
    }

    public AppointmentStickerStruct appointment_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.appointmentInfo;
    }

    public String attr(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.attr;
    }

    public String clip_key(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.clipKey;
    }

    public String extra(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.extra;
    }

    public FlashMobInfoStruct flash_mob_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.flashMobInfo;
    }

    public GrootInteractionStickerStruct groot_interaction(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.grootInteraction;
    }

    public HashtagStruct hashtag_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.hashtagInfo;
    }

    public ImGroupStickerStruct im_group_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.imGroupInfo;
    }

    public Integer image_index(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.imageIndex;
    }

    public LiveNoticeStruct live_preview_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.liveNoticeStruct;
    }

    public LiveShareInfoStruct live_share_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.liveShareInfo;
    }

    public MentionStruct mention_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.mentionInfo;
    }

    public MusicStickerStruct music_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.musicInfo;
    }

    public PoiStruct poi_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.poiStruct;
    }

    public VideoShareInfoStruct post_share_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.postShareInfo;
    }

    public QuestionStickerStruct question_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.questionInfo;
    }

    public ReplyToAwemeStruct reply_to_aweme(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.replyToAweme;
    }

    public ReplyToCommentStruct reply_to_comment(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.replyToComment;
    }

    public ScanInteractionStruct scan_interaction(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.scanInteraction;
    }

    public String sticker_config(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.stickerConfig;
    }

    public TagInteractionStickerStruct tag_interaction(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.tagInteraction;
    }

    public String text_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.mTextStruct;
    }

    public List<TextInteractionStickerStruct> text_interaction(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.textInteraction;
    }

    public String track_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.trackList;
    }

    public VideoShareInfoStruct video_share_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.videoShareInfo;
    }

    public VoteStruct vote_info(InteractStickerStruct interactStickerStruct) {
        return interactStickerStruct.voteStruct;
    }

    public Integer clip_scope(InteractStickerStruct interactStickerStruct) {
        return Integer.valueOf(interactStickerStruct.clipScope);
    }

    public Integer index(InteractStickerStruct interactStickerStruct) {
        return Integer.valueOf(interactStickerStruct.index);
    }

    public Integer type(InteractStickerStruct interactStickerStruct) {
        return Integer.valueOf(interactStickerStruct.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(InteractStickerStruct interactStickerStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, type(interactStickerStruct)) + protoAdapter.encodedSizeWithTag(2, index(interactStickerStruct)) + PoiStruct.ADAPTER.encodedSizeWithTag(3, poi_info(interactStickerStruct));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, track_info(interactStickerStruct)) + protoAdapter2.encodedSizeWithTag(5, attr(interactStickerStruct)) + VoteStruct.ADAPTER.encodedSizeWithTag(6, vote_info(interactStickerStruct)) + protoAdapter2.encodedSizeWithTag(7, text_info(interactStickerStruct)) + MentionStruct.ADAPTER.encodedSizeWithTag(8, mention_info(interactStickerStruct)) + HashtagStruct.ADAPTER.encodedSizeWithTag(9, hashtag_info(interactStickerStruct)) + LiveNoticeStruct.ADAPTER.encodedSizeWithTag(10, live_preview_info(interactStickerStruct)) + TextInteractionStickerStruct.ADAPTER.asRepeated().encodedSizeWithTag(11, text_interaction(interactStickerStruct));
        ProtoAdapter<VideoShareInfoStruct> protoAdapter3 = VideoShareInfoStruct.ADAPTER;
        return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(12, video_share_info(interactStickerStruct)) + GrootInteractionStickerStruct.ADAPTER.encodedSizeWithTag(13, groot_interaction(interactStickerStruct)) + ReplyToAwemeStruct.ADAPTER.encodedSizeWithTag(14, reply_to_aweme(interactStickerStruct)) + TagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(15, tag_interaction(interactStickerStruct)) + protoAdapter.encodedSizeWithTag(16, image_index(interactStickerStruct)) + ReplyToCommentStruct.ADAPTER.encodedSizeWithTag(17, reply_to_comment(interactStickerStruct)) + protoAdapter2.encodedSizeWithTag(18, sticker_config(interactStickerStruct)) + ScanInteractionStruct.ADAPTER.encodedSizeWithTag(19, scan_interaction(interactStickerStruct)) + protoAdapter3.encodedSizeWithTag(20, post_share_info(interactStickerStruct)) + FlashMobInfoStruct.ADAPTER.encodedSizeWithTag(21, flash_mob_info(interactStickerStruct)) + LiveShareInfoStruct.ADAPTER.encodedSizeWithTag(22, live_share_info(interactStickerStruct)) + QuestionStickerStruct.ADAPTER.encodedSizeWithTag(23, question_info(interactStickerStruct)) + protoAdapter.encodedSizeWithTag(24, clip_scope(interactStickerStruct)) + protoAdapter2.encodedSizeWithTag(25, clip_key(interactStickerStruct)) + MusicStickerStruct.ADAPTER.encodedSizeWithTag(26, music_info(interactStickerStruct)) + ImGroupStickerStruct.ADAPTER.encodedSizeWithTag(27, im_group_info(interactStickerStruct)) + AppointmentStickerStruct.ADAPTER.encodedSizeWithTag(28, appointment_info(interactStickerStruct)) + protoAdapter2.encodedSizeWithTag(29, extra(interactStickerStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public InteractStickerStruct decode(ProtoReader protoReader) {
        C1675770tbI c1675770tbI = new C1675770tbI();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1675770tbI.LIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        c1675770tbI.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        c1675770tbI.LIZJ = PoiStruct.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        c1675770tbI.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c1675770tbI.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c1675770tbI.LJFF = VoteStruct.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        c1675770tbI.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        c1675770tbI.LJII = MentionStruct.ADAPTER.decode(protoReader);
                        break;
                    case 9:
                        c1675770tbI.LJIIIIZZ = HashtagStruct.ADAPTER.decode(protoReader);
                        break;
                    case 10:
                        c1675770tbI.LJIIIZ = LiveNoticeStruct.ADAPTER.decode(protoReader);
                        break;
                    case 11:
                        c1675770tbI.LJIIJ.add(TextInteractionStickerStruct.ADAPTER.decode(protoReader));
                        break;
                    case 12:
                        c1675770tbI.LJIIJJI = VideoShareInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case 13:
                        c1675770tbI.LJIIL = GrootInteractionStickerStruct.ADAPTER.decode(protoReader);
                        break;
                    case 14:
                        c1675770tbI.LJIILIIL = ReplyToAwemeStruct.ADAPTER.decode(protoReader);
                        break;
                    case 15:
                        c1675770tbI.LJIILJJIL = TagInteractionStickerStruct.ADAPTER.decode(protoReader);
                        break;
                    case 16:
                        c1675770tbI.LJIILL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        c1675770tbI.LJIILLIIL = ReplyToCommentStruct.ADAPTER.decode(protoReader);
                        break;
                    case 18:
                        c1675770tbI.LJIIZILJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 19:
                        c1675770tbI.LJIJ = ScanInteractionStruct.ADAPTER.decode(protoReader);
                        break;
                    case 20:
                        c1675770tbI.LJIJI = VideoShareInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case 21:
                        c1675770tbI.LJIJJ = FlashMobInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        c1675770tbI.LJIJJLI = LiveShareInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        c1675770tbI.LJIL = QuestionStickerStruct.ADAPTER.decode(protoReader);
                        break;
                    case 24:
                        c1675770tbI.LJJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        c1675770tbI.LJJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 26:
                        c1675770tbI.LJJIFFI = MusicStickerStruct.ADAPTER.decode(protoReader);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        c1675770tbI.LJJII = ImGroupStickerStruct.ADAPTER.decode(protoReader);
                        break;
                    case 28:
                        c1675770tbI.LJJIII = AppointmentStickerStruct.ADAPTER.decode(protoReader);
                        break;
                    case 29:
                        c1675770tbI.LJJIIJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
                Integer num = c1675770tbI.LIZ;
                if (num != null) {
                    interactStickerStruct.type = num.intValue();
                }
                Integer num2 = c1675770tbI.LIZIZ;
                if (num2 != null) {
                    interactStickerStruct.index = num2.intValue();
                }
                PoiStruct poiStruct = c1675770tbI.LIZJ;
                if (poiStruct != null) {
                    interactStickerStruct.poiStruct = poiStruct;
                }
                String str = c1675770tbI.LIZLLL;
                if (str != null) {
                    interactStickerStruct.trackList = str;
                }
                String str2 = c1675770tbI.LJ;
                if (str2 != null) {
                    interactStickerStruct.attr = str2;
                }
                VoteStruct voteStruct = c1675770tbI.LJFF;
                if (voteStruct != null) {
                    interactStickerStruct.voteStruct = voteStruct;
                }
                String str3 = c1675770tbI.LJI;
                if (str3 != null) {
                    interactStickerStruct.mTextStruct = str3;
                }
                MentionStruct mentionStruct = c1675770tbI.LJII;
                if (mentionStruct != null) {
                    interactStickerStruct.mentionInfo = mentionStruct;
                }
                HashtagStruct hashtagStruct = c1675770tbI.LJIIIIZZ;
                if (hashtagStruct != null) {
                    interactStickerStruct.hashtagInfo = hashtagStruct;
                }
                LiveNoticeStruct liveNoticeStruct = c1675770tbI.LJIIIZ;
                if (liveNoticeStruct != null) {
                    interactStickerStruct.liveNoticeStruct = liveNoticeStruct;
                }
                List<TextInteractionStickerStruct> list = c1675770tbI.LJIIJ;
                if (list != null) {
                    interactStickerStruct.textInteraction = list;
                }
                VideoShareInfoStruct videoShareInfoStruct = c1675770tbI.LJIIJJI;
                if (videoShareInfoStruct != null) {
                    interactStickerStruct.videoShareInfo = videoShareInfoStruct;
                }
                GrootInteractionStickerStruct grootInteractionStickerStruct = c1675770tbI.LJIIL;
                if (grootInteractionStickerStruct != null) {
                    interactStickerStruct.grootInteraction = grootInteractionStickerStruct;
                }
                ReplyToAwemeStruct replyToAwemeStruct = c1675770tbI.LJIILIIL;
                if (replyToAwemeStruct != null) {
                    interactStickerStruct.replyToAweme = replyToAwemeStruct;
                }
                TagInteractionStickerStruct tagInteractionStickerStruct = c1675770tbI.LJIILJJIL;
                if (tagInteractionStickerStruct != null) {
                    interactStickerStruct.tagInteraction = tagInteractionStickerStruct;
                }
                Integer num3 = c1675770tbI.LJIILL;
                if (num3 != null) {
                    interactStickerStruct.imageIndex = num3;
                }
                ReplyToCommentStruct replyToCommentStruct = c1675770tbI.LJIILLIIL;
                if (replyToCommentStruct != null) {
                    interactStickerStruct.replyToComment = replyToCommentStruct;
                }
                String str4 = c1675770tbI.LJIIZILJ;
                if (str4 != null) {
                    interactStickerStruct.stickerConfig = str4;
                }
                ScanInteractionStruct scanInteractionStruct = c1675770tbI.LJIJ;
                if (scanInteractionStruct != null) {
                    interactStickerStruct.scanInteraction = scanInteractionStruct;
                }
                VideoShareInfoStruct videoShareInfoStruct2 = c1675770tbI.LJIJI;
                if (videoShareInfoStruct2 != null) {
                    interactStickerStruct.postShareInfo = videoShareInfoStruct2;
                }
                FlashMobInfoStruct flashMobInfoStruct = c1675770tbI.LJIJJ;
                if (flashMobInfoStruct != null) {
                    interactStickerStruct.flashMobInfo = flashMobInfoStruct;
                }
                LiveShareInfoStruct liveShareInfoStruct = c1675770tbI.LJIJJLI;
                if (liveShareInfoStruct != null) {
                    interactStickerStruct.liveShareInfo = liveShareInfoStruct;
                }
                QuestionStickerStruct questionStickerStruct = c1675770tbI.LJIL;
                if (questionStickerStruct != null) {
                    interactStickerStruct.questionInfo = questionStickerStruct;
                }
                Integer num4 = c1675770tbI.LJJ;
                if (num4 != null) {
                    interactStickerStruct.clipScope = num4.intValue();
                }
                String str5 = c1675770tbI.LJJI;
                if (str5 != null) {
                    interactStickerStruct.clipKey = str5;
                }
                MusicStickerStruct musicStickerStruct = c1675770tbI.LJJIFFI;
                if (musicStickerStruct != null) {
                    interactStickerStruct.musicInfo = musicStickerStruct;
                }
                ImGroupStickerStruct imGroupStickerStruct = c1675770tbI.LJJII;
                if (imGroupStickerStruct != null) {
                    interactStickerStruct.imGroupInfo = imGroupStickerStruct;
                }
                AppointmentStickerStruct appointmentStickerStruct = c1675770tbI.LJJIII;
                if (appointmentStickerStruct != null) {
                    interactStickerStruct.appointmentInfo = appointmentStickerStruct;
                }
                String str6 = c1675770tbI.LJJIIJ;
                if (str6 != null) {
                    interactStickerStruct.extra = str6;
                }
                return interactStickerStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, InteractStickerStruct interactStickerStruct) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, type(interactStickerStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, index(interactStickerStruct));
        PoiStruct.ADAPTER.encodeWithTag(protoWriter, 3, poi_info(interactStickerStruct));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 4, track_info(interactStickerStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, attr(interactStickerStruct));
        VoteStruct.ADAPTER.encodeWithTag(protoWriter, 6, vote_info(interactStickerStruct));
        protoAdapter2.encodeWithTag(protoWriter, 7, text_info(interactStickerStruct));
        MentionStruct.ADAPTER.encodeWithTag(protoWriter, 8, mention_info(interactStickerStruct));
        HashtagStruct.ADAPTER.encodeWithTag(protoWriter, 9, hashtag_info(interactStickerStruct));
        LiveNoticeStruct.ADAPTER.encodeWithTag(protoWriter, 10, live_preview_info(interactStickerStruct));
        TextInteractionStickerStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, text_interaction(interactStickerStruct));
        ProtoAdapter<VideoShareInfoStruct> protoAdapter3 = VideoShareInfoStruct.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 12, video_share_info(interactStickerStruct));
        GrootInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 13, groot_interaction(interactStickerStruct));
        ReplyToAwemeStruct.ADAPTER.encodeWithTag(protoWriter, 14, reply_to_aweme(interactStickerStruct));
        TagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 15, tag_interaction(interactStickerStruct));
        protoAdapter.encodeWithTag(protoWriter, 16, image_index(interactStickerStruct));
        ReplyToCommentStruct.ADAPTER.encodeWithTag(protoWriter, 17, reply_to_comment(interactStickerStruct));
        protoAdapter2.encodeWithTag(protoWriter, 18, sticker_config(interactStickerStruct));
        ScanInteractionStruct.ADAPTER.encodeWithTag(protoWriter, 19, scan_interaction(interactStickerStruct));
        protoAdapter3.encodeWithTag(protoWriter, 20, post_share_info(interactStickerStruct));
        FlashMobInfoStruct.ADAPTER.encodeWithTag(protoWriter, 21, flash_mob_info(interactStickerStruct));
        LiveShareInfoStruct.ADAPTER.encodeWithTag(protoWriter, 22, live_share_info(interactStickerStruct));
        QuestionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 23, question_info(interactStickerStruct));
        protoAdapter.encodeWithTag(protoWriter, 24, clip_scope(interactStickerStruct));
        protoAdapter2.encodeWithTag(protoWriter, 25, clip_key(interactStickerStruct));
        MusicStickerStruct.ADAPTER.encodeWithTag(protoWriter, 26, music_info(interactStickerStruct));
        ImGroupStickerStruct.ADAPTER.encodeWithTag(protoWriter, 27, im_group_info(interactStickerStruct));
        AppointmentStickerStruct.ADAPTER.encodeWithTag(protoWriter, 28, appointment_info(interactStickerStruct));
        protoAdapter2.encodeWithTag(protoWriter, 29, extra(interactStickerStruct));
    }
}
