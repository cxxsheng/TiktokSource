package com.bytedance.kmp.aweme;

import X.C0EP1;
import X.C962070b2A;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class InteractionStickerStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIIJZLJL = {null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EP1.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final PoiStructV2 LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final VoteStructV2 LJFF;
    public final String LJI;
    public final MentionStickerStructV2 LJII;
    public final HashTagStickerStructV2 LJIIIIZZ;
    public final LivePreviewStructV2 LJIIIZ;
    public final List<TextInteractionStickerStructV2> LJIIJ;
    public final VideoShareInfoStructV2 LJIIJJI;
    public final GrootInteractionStickerStructV2 LJIIL;
    public final ReplyToAwemeStructV2 LJIILIIL;
    public final TagInteractionStickerStructV2 LJIILJJIL;
    public final Integer LJIILL;
    public final ReplyToCommentStructV2 LJIILLIIL;
    public final String LJIIZILJ;
    public final ScanInteractionStructV2 LJIJ;
    public final VideoShareInfoStructV2 LJIJI;
    public final FlashMobInfoStructV2 LJIJJ;
    public final LiveShareInfoStructV2 LJIJJLI;
    public final QuestionStickerStructV2 LJIL;
    public final Integer LJJ;
    public final String LJJI;
    public final MusicStickerStructV2 LJJIFFI;
    public final ImGroupStickerStructV2 LJJII;
    public final AppointmentStickerStructV2 LJJIII;
    public final String LJJIIJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<InteractionStickerStructV2> serializer() {
            return C962070b2A.LIZ;
        }
    }

    public InteractionStickerStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJIFFI = null;
        this.LJJII = null;
        this.LJJIII = null;
        this.LJJIIJ = null;
    }

    public InteractionStickerStructV2(int i, Integer num, Integer num2, PoiStructV2 poiStructV2, String str, String str2, VoteStructV2 voteStructV2, String str3, MentionStickerStructV2 mentionStickerStructV2, HashTagStickerStructV2 hashTagStickerStructV2, LivePreviewStructV2 livePreviewStructV2, List list, VideoShareInfoStructV2 videoShareInfoStructV2, GrootInteractionStickerStructV2 grootInteractionStickerStructV2, ReplyToAwemeStructV2 replyToAwemeStructV2, TagInteractionStickerStructV2 tagInteractionStickerStructV2, Integer num3, ReplyToCommentStructV2 replyToCommentStructV2, String str4, ScanInteractionStructV2 scanInteractionStructV2, VideoShareInfoStructV2 videoShareInfoStructV22, FlashMobInfoStructV2 flashMobInfoStructV2, LiveShareInfoStructV2 liveShareInfoStructV2, QuestionStickerStructV2 questionStickerStructV2, Integer num4, String str5, MusicStickerStructV2 musicStickerStructV2, ImGroupStickerStructV2 imGroupStickerStructV2, AppointmentStickerStructV2 appointmentStickerStructV2, String str6) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C962070b2A.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = poiStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = voteStructV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = mentionStickerStructV2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = hashTagStickerStructV2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = livePreviewStructV2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = videoShareInfoStructV2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = grootInteractionStickerStructV2;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = replyToAwemeStructV2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = tagInteractionStickerStructV2;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = num3;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = replyToCommentStructV2;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str4;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = scanInteractionStructV2;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = videoShareInfoStructV22;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = flashMobInfoStructV2;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = liveShareInfoStructV2;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = questionStickerStructV2;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = num4;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str5;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = musicStickerStructV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = imGroupStickerStructV2;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = appointmentStickerStructV2;
        }
        if ((i & 268435456) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = str6;
        }
    }
}
