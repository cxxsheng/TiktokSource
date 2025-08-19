package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core;

import X.C559630LqQ;
import X.C576700Mcr;
import X.C576770Mcy;
import X.C577270Mdm;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public abstract class SireFactory {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SireFactory[] $VALUES;
    public static final SireFactory AUDIO;
    public static final SireFactory DEFAULT;
    public static final SireFactory DEFAULT_2;
    public static final SireFactory DEFAULT_2_CLICK;
    public static final SireFactory EMOJI;
    public static final SireFactory EXCHANGE_REDPACKET;
    public static final SireFactory EXTERNAL_REF_FEED;
    public static final SireFactory EXTERNAL_REF_MATE_APPLY;
    public static final SireFactory EXTERNAL_REF_MATE_APPLY_2;
    public static final SireFactory FACIAL_GUESS;
    public static final SireFactory FIRE_GO;
    public static final SireFactory INVALID;
    public static final SireFactory INVALID_2;
    public static final SireFactory MARKDOWN;
    public static final SireFactory MEDIA;
    public static final SireFactory MEDIA_STORY;
    public static final SireFactory NEW_SHOOT_TOGETHER;
    public static final SireFactory RED_PACKET_NORMAL;
    public static final SireFactory REF_FEED;
    public static final SireFactory SHARE_MERGE;
    public static final SireFactory SHARE_MERGE_TEXT;
    public static final SireFactory SHARE_USER_CARD_UI_NEW_STYLE;
    public static final SireFactory SHOOT_TOGETHER;
    public static final SireFactory TEXT;
    public static final SireFactory TEXT_2;

    public SireFactory() {
        throw null;
    }

    public static EnumEntries<SireFactory> getEntries() {
        return $ENTRIES;
    }

    public SireFactory downgradeSireFactory() {
        return this;
    }

    public abstract SireCellType masterpiece(RefMsgHint refMsgHint);

    public boolean needDowngrade(RefMsgHint msgRefHint) {
        Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
        return false;
    }

    public final boolean canUseNewStyle() {
        return ImRefMsgUIOptExp.LIZ();
    }

    public static SireFactory[] values() {
        return (SireFactory[]) $VALUES.clone();
    }

    static {
        SireFactory sireFactory = new SireFactory("DEFAULT", 0) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.DEFAULT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.DEFAULT_2;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return false;
                }
                Message currentMsg = msgRefHint.getCurrentMsg();
                if (currentMsg != null && (numValueOf = Integer.valueOf(currentMsg.getMsgType())) != null && (numValueOf.intValue() == 7 || numValueOf.intValue() == 104)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    if (msgRefHint.getRefMsgType() == 87) {
                        return SireCellType.SHARE_DSP_MUSIC_INFO_UI_NEW_STYLE;
                    }
                    if (msgRefHint.getRefMsgType() == 154) {
                        return SireCellType.SHARE_CHAPTER_UI_NEW_STYLE;
                    }
                    if (msgRefHint.getRefMsgType() == 22) {
                        return SireCellType.SHARE_SIMPLE_MUSIC_INFO_UI_NEW_STYLE;
                    }
                    if (msgRefHint.getRefMsgType() == 24) {
                        return SireCellType.SHARE_MINI_APP_UI_NEW_STYLE;
                    }
                    if (msgRefHint.getRefMsgType() != 502 && msgRefHint.getRefMsgType() != 20) {
                        if (msgRefHint.getRefMsgType() == 167) {
                            return SireCellType.COMMENT_PAGE_SHARE_UI_NEW_STYLE;
                        }
                        if (msgRefHint.getRefMsgType() == 105) {
                            return SireCellType.COMMENT_SHARE_SHARE_UI_NEW_STYLE;
                        }
                        if (msgRefHint.getRefMsgType() == 110) {
                            return SireCellType.BULLET_UI_NEW_STYLE;
                        }
                        if (msgRefHint.getRefMsgType() == 21) {
                            return SireCellType.SHARE_LIVE_UI_NEW_STYLE;
                        }
                        if (msgRefHint.getRefMsgType() == 150) {
                            return SireCellType.FILE_UI_NEW_STYLE;
                        }
                        if (msgRefHint.getRefMsgType() != 135 && msgRefHint.getRefMsgType() != 149 && msgRefHint.getRefMsgType() != 151) {
                            return SireCellType.DEFAULT_UI_NEW_STYLE;
                        }
                        return SireCellType.TRANSFER_UI_NEW_STYLE;
                    }
                    return SireCellType.SHARE_LOCATION_UI_NEW_STYLE;
                }
                return SireCellType.DEFAULT;
            }
        };
        DEFAULT = sireFactory;
        SireFactory sireFactory2 = new SireFactory("DEFAULT_2", 1) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.DEFAULT_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.DEFAULT_2;
            }
        };
        DEFAULT_2 = sireFactory2;
        SireFactory sireFactory3 = new SireFactory("DEFAULT_2_CLICK", 2) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.DEFAULT_2_CLICK
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.DEFAULT_2_CLICK;
            }
        };
        DEFAULT_2_CLICK = sireFactory3;
        SireFactory sireFactory4 = new SireFactory("INVALID", 3) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.INVALID
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.INVALID_2;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.INVALID;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Integer numValueOf;
                int refMsgType;
                int refMsgType2;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return true;
                }
                if (msgRefHint.getInvalidReason() == RefMsgHint.InvalidReason.HIDE_HISTORY_REF_MSG && ((refMsgType2 = msgRefHint.getRefMsgType()) == 110 || refMsgType2 == 136 || refMsgType2 == 149)) {
                    return false;
                }
                Message currentMsg = msgRefHint.getCurrentMsg();
                Integer numValueOf2 = null;
                if (currentMsg == null || (numValueOf = Integer.valueOf(currentMsg.getMsgType())) == null || (numValueOf.intValue() != 7 && numValueOf.intValue() != 104)) {
                    return true;
                }
                C576700Mcr.LIZ.getClass();
                if (C576700Mcr.LIZLLL(msgRefHint) != null) {
                    return false;
                }
                BaseContent refMsgContent = msgRefHint.getRefMsgContent();
                if (refMsgContent != null) {
                    numValueOf2 = Integer.valueOf(refMsgContent.getType());
                }
                if (C576700Mcr.LJFF(msgRefHint, C576770Mcy.LIZIZ(msgRefHint, numValueOf2)) && (refMsgType = msgRefHint.getRefMsgType()) != 7 && refMsgType != 83 && refMsgType != 104 && refMsgType != 152 && refMsgType != 24 && refMsgType != 25 && refMsgType != 91 && refMsgType != 92) {
                    return true;
                }
                return false;
            }
        };
        INVALID = sireFactory4;
        SireFactory sireFactory5 = new SireFactory("INVALID_2", 4) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.INVALID_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.INVALID_2_UI_NEW_STYLE;
                }
                return SireCellType.INVALID_2;
            }
        };
        INVALID_2 = sireFactory5;
        SireFactory sireFactory6 = new SireFactory("TEXT", 5) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.TEXT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.TEXT_2;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (C577270Mdm.LJFF(msgRefHint)) {
                    if (canUseNewStyle()) {
                        return SireCellType.TEXT_FOLD_UI_NEW_STYLE;
                    }
                    return SireCellType.TEXT_FOLD;
                }
                if (canUseNewStyle()) {
                    return SireCellType.TEXT_UI_NEW_STYLE;
                }
                return SireCellType.TEXT;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Message currentMsg;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                Message currentMsg2 = msgRefHint.getCurrentMsg();
                if (currentMsg2 != null) {
                    currentMsg2.getMsgType();
                }
                if (canUseNewStyle() || (currentMsg = msgRefHint.getCurrentMsg()) == null || (numValueOf = Integer.valueOf(currentMsg.getMsgType())) == null) {
                    return false;
                }
                if (numValueOf.intValue() != 17 && numValueOf.intValue() != 501 && numValueOf.intValue() != 109 && numValueOf.intValue() != 5 && numValueOf.intValue() != 27 && numValueOf.intValue() != 30 && numValueOf.intValue() != 91 && numValueOf.intValue() != 92) {
                    if (numValueOf.intValue() != 110) {
                        return false;
                    }
                    return msgRefHint.isBulletWithAwemeMedia();
                }
                return true;
            }
        };
        TEXT = sireFactory6;
        SireFactory sireFactory7 = new SireFactory("TEXT_2", 6) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.TEXT_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (C577270Mdm.LJFF(msgRefHint)) {
                    return SireCellType.TEXT_2_FOLD;
                }
                return SireCellType.TEXT_2;
            }
        };
        TEXT_2 = sireFactory7;
        SireFactory sireFactory8 = new SireFactory("MEDIA", 7) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.MEDIA
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.TEXT;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                Message currentMsg = msgRefHint.getCurrentMsg();
                if (currentMsg == null || msgRefHint.generateCoverUrlModelWrapper(currentMsg, null) == null) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (C577270Mdm.LJFF(msgRefHint)) {
                    if (canUseNewStyle()) {
                        return SireCellType.MEDIA_FOLD_UI_NEW_STYLE;
                    }
                    return SireCellType.MEDIA_FOLD;
                }
                if (canUseNewStyle()) {
                    return SireCellType.MEDIA_UI_NEW_STYLE;
                }
                return SireCellType.MEDIA;
            }
        };
        MEDIA = sireFactory8;
        SireFactory sireFactory9 = new SireFactory("SHOOT_TOGETHER", 8) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.SHOOT_TOGETHER
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.NEW_SHOOT_TOGETHER_UI_NEW_STYLE;
                }
                return SireCellType.SHOOT_TOGETHER;
            }
        };
        SHOOT_TOGETHER = sireFactory9;
        SireFactory sireFactory10 = new SireFactory("NEW_SHOOT_TOGETHER", 9) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.NEW_SHOOT_TOGETHER
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.NEW_SHOOT_TOGETHER_UI_NEW_STYLE;
                }
                return SireCellType.NEW_SHOOT_TOGETHER;
            }
        };
        NEW_SHOOT_TOGETHER = sireFactory10;
        SireFactory sireFactory11 = new SireFactory("EXCHANGE_REDPACKET", 10) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.EXCHANGE_REDPACKET
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.RED_PACKET_UI_NEW_STYLE;
                }
                return SireCellType.EXCHANGE_REDPACKET;
            }
        };
        EXCHANGE_REDPACKET = sireFactory11;
        SireFactory sireFactory12 = new SireFactory("MEDIA_STORY", 11) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.MEDIA_STORY
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.TEXT;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                Message currentMsg = msgRefHint.getCurrentMsg();
                if (currentMsg == null || msgRefHint.generateCoverUrlModelWrapper(currentMsg, null) == null) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (C577270Mdm.LJFF(msgRefHint)) {
                    if (canUseNewStyle()) {
                        return SireCellType.STORY_MEDIA_FOLD_UI_NEW_STYLE;
                    }
                    return SireCellType.STORY_MEDIA_FOLD;
                }
                if (canUseNewStyle()) {
                    return SireCellType.STORY_MEDIA_UI_NEW_STYLE;
                }
                return SireCellType.STORY_MEDIA;
            }
        };
        MEDIA_STORY = sireFactory12;
        SireFactory sireFactory13 = new SireFactory("AUDIO", 12) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.AUDIO
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.AUDIO_UI_NEW_STYLE;
                }
                return SireCellType.AUDIO;
            }
        };
        AUDIO = sireFactory13;
        SireFactory sireFactory14 = new SireFactory("EMOJI", 13) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.EMOJI
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.EMOJI_UI_NEW_STYLE;
                }
                return SireCellType.EMOJI;
            }
        };
        EMOJI = sireFactory14;
        SireFactory sireFactory15 = new SireFactory("RED_PACKET_NORMAL", 14) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.RED_PACKET_NORMAL
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.DEFAULT;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.RED_PACKET_UI_NEW_STYLE;
                }
                return SireCellType.FIRE_GO;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                BaseRedPacketContent baseRedPacketContent;
                String coverId;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return false;
                }
                BaseContent refMsgContent = msgRefHint.getRefMsgContent();
                if ((refMsgContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) refMsgContent) != null && (coverId = baseRedPacketContent.getCoverId()) != null && coverId.length() != 0) {
                    return false;
                }
                return true;
            }
        };
        RED_PACKET_NORMAL = sireFactory15;
        SireFactory sireFactory16 = new SireFactory("REF_FEED", 15) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.REF_FEED
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                BaseContent refMsgContent = msgRefHint.getRefMsgContent();
                if (refMsgContent != null && (numValueOf = Integer.valueOf(refMsgContent.getType())) != null && (numValueOf.intValue() == 8309 || numValueOf.intValue() == 8308)) {
                    return SireCellType.SHARED_ALBUM;
                }
                return SireCellType.REF_FEED;
            }
        };
        REF_FEED = sireFactory16;
        SireFactory sireFactory17 = new SireFactory("EXTERNAL_REF_FEED", 16) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.EXTERNAL_REF_FEED
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.EXTERNAL_REF_FEED;
            }
        };
        EXTERNAL_REF_FEED = sireFactory17;
        SireFactory sireFactory18 = new SireFactory("EXTERNAL_REF_MATE_APPLY", 17) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.EXTERNAL_REF_MATE_APPLY
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.EXTERNAL_REF_MATE_APPLY_2;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.EXTERNAL_REF_MATE_APPLY;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                Message currentMsg = msgRefHint.getCurrentMsg();
                if (currentMsg != null && (numValueOf = Integer.valueOf(currentMsg.getMsgType())) != null) {
                    if (numValueOf.intValue() != 17 && numValueOf.intValue() != 501 && numValueOf.intValue() != 109 && numValueOf.intValue() != 5 && numValueOf.intValue() != 27 && numValueOf.intValue() != 30 && numValueOf.intValue() != 91 && numValueOf.intValue() != 92) {
                        if (numValueOf.intValue() == 110) {
                            return msgRefHint.isBulletWithAwemeMedia();
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
        };
        EXTERNAL_REF_MATE_APPLY = sireFactory18;
        SireFactory sireFactory19 = new SireFactory("EXTERNAL_REF_MATE_APPLY_2", 18) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.EXTERNAL_REF_MATE_APPLY_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.EXTERNAL_REF_MATE_APPLY_2;
            }
        };
        EXTERNAL_REF_MATE_APPLY_2 = sireFactory19;
        SireFactory sireFactory20 = new SireFactory("SHARE_MERGE", 19) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.SHARE_MERGE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.SHARE_MERGE;
            }
        };
        SHARE_MERGE = sireFactory20;
        SireFactory sireFactory21 = new SireFactory("SHARE_MERGE_TEXT", 20) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.SHARE_MERGE_TEXT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireFactory downgradeSireFactory() {
                return SireFactory.SHARE_MERGE;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.SHARE_MERGE_TEXT_UI_NEW_STYLE;
                }
                return SireCellType.SHARE_MERGE_TEXT;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public boolean needDowngrade(RefMsgHint msgRefHint) {
                Message currentMsg;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle() || (currentMsg = msgRefHint.getCurrentMsg()) == null || (numValueOf = Integer.valueOf(currentMsg.getMsgType())) == null) {
                    return false;
                }
                if (numValueOf.intValue() != 17 && numValueOf.intValue() != 501 && numValueOf.intValue() != 109 && numValueOf.intValue() != 5 && numValueOf.intValue() != 27 && numValueOf.intValue() != 30 && numValueOf.intValue() != 91 && numValueOf.intValue() != 92) {
                    return false;
                }
                return true;
            }
        };
        SHARE_MERGE_TEXT = sireFactory21;
        SireFactory sireFactory22 = new SireFactory("SHARE_USER_CARD_UI_NEW_STYLE", 21) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.SHARE_USER_CARD_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.SHARE_USER_CARD_UI_NEW_STYLE;
            }
        };
        SHARE_USER_CARD_UI_NEW_STYLE = sireFactory22;
        SireFactory sireFactory23 = new SireFactory("MARKDOWN", 22) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.MARKDOWN
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.MARKDOWN;
            }
        };
        MARKDOWN = sireFactory23;
        SireFactory sireFactory24 = new SireFactory("FACIAL_GUESS", 23) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.FACIAL_GUESS
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                if (canUseNewStyle()) {
                    return SireCellType.FACIAL_GUESS_UI_NEW_STYLE;
                }
                return SireCellType.FACIAL_GUESS;
            }
        };
        FACIAL_GUESS = sireFactory24;
        SireFactory sireFactory25 = new SireFactory("FIRE_GO", 24) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory.FIRE_GO
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireFactory
            public SireCellType masterpiece(RefMsgHint msgRefHint) {
                Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
                return SireCellType.FIRE_GO;
            }
        };
        FIRE_GO = sireFactory25;
        SireFactory[] sireFactoryArr = {sireFactory, sireFactory2, sireFactory3, sireFactory4, sireFactory5, sireFactory6, sireFactory7, sireFactory8, sireFactory9, sireFactory10, sireFactory11, sireFactory12, sireFactory13, sireFactory14, sireFactory15, sireFactory16, sireFactory17, sireFactory18, sireFactory19, sireFactory20, sireFactory21, sireFactory22, sireFactory23, sireFactory24, sireFactory25};
        $VALUES = sireFactoryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sireFactoryArr);
    }

    public static SireFactory valueOf(String str) {
        return (SireFactory) Enum.valueOf(SireFactory.class, str);
    }

    public final SireCellType produce(RefMsgHint msgRefHint) {
        Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
        SireFactory sireFactory = this;
        while (true) {
            if (!sireFactory.needDowngrade(msgRefHint)) {
                break;
            }
            SireFactory sireFactoryDowngradeSireFactory = sireFactory.downgradeSireFactory();
            if (sireFactory == sireFactoryDowngradeSireFactory) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sireFactory);
                sb.append(" need downgrade, but downgradeSireFactory returns itself");
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                break;
            }
            sireFactory = sireFactoryDowngradeSireFactory;
        }
        return sireFactory.masterpiece(msgRefHint);
    }

    public SireFactory(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
