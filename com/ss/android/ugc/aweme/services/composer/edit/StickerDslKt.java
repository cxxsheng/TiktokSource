package com.ss.android.ugc.aweme.services.composer.edit;

import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import com.ss.ugc.aweme.sticker.StickerAlign;
import com.ss.ugc.aweme.sticker.StickersConfig;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import com.ss.ugc.aweme.sticker.TextStickerExtra;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StickerDslKt {
    public static final StickerAlign toStickerAlign(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return StickerAlign.ALIGN_CENTER;
                }
                return StickerAlign.ALIGN_RIGHT;
            }
            return StickerAlign.ALIGN_CENTER;
        }
        return StickerAlign.ALIGN_LEFT;
    }

    public static final StickersConfigCompat toCompact(StickersConfig stickersConfig) {
        Intrinsics.checkNotNullParameter(stickersConfig, "<this>");
        StickersConfigCompat stickersConfigCompat = new StickersConfigCompat();
        stickersConfigCompat.setInfoSticker(stickersConfig.getInfoSticker());
        stickersConfigCompat.setTextSticker(stickersConfig.getTextSticker());
        stickersConfigCompat.setHashtagSticker(stickersConfig.getHashtagSticker());
        stickersConfigCompat.setMentionSticker(stickersConfig.getMentionSticker());
        stickersConfigCompat.setCustomSticker(stickersConfig.getCustomSticker());
        stickersConfigCompat.setPoiSticker(stickersConfig.getPoiSticker());
        stickersConfigCompat.setLyricSticker(stickersConfig.getLyricSticker());
        return stickersConfigCompat;
    }

    public static final BasicConfigCompat toCompact(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<this>");
        BasicConfigCompat basicConfigCompat = new BasicConfigCompat();
        basicConfigCompat.setLocation(basicConfig.getLocation());
        GestureSupport gestureSupport = basicConfig.getGestureSupport();
        if (gestureSupport == null) {
            gestureSupport = new GestureSupport(true, true, true, true, 1, null, null);
        }
        basicConfigCompat.setGestureSupport(gestureSupport);
        basicConfigCompat.setDeletable(basicConfig.getDeletable());
        basicConfigCompat.setEditable(basicConfig.getEditable());
        String group = basicConfig.getGroup();
        if (group == null) {
            group = "";
        }
        basicConfigCompat.setGroup(group);
        basicConfigCompat.setMinimumScale(basicConfig.getMinimumScale());
        basicConfigCompat.setLayerIndex(basicConfig.getLayerIndex());
        basicConfigCompat.setStartTime(basicConfig.getStartTime());
        basicConfigCompat.setEndTime(basicConfig.getEndTime());
        basicConfigCompat.setStickeroffsetfromcanvas(basicConfig.getStickeroffsetfromcanvas());
        NormalizedSize normalizedSize = basicConfig.getNormalizedSize();
        if (normalizedSize == null) {
            normalizedSize = new NormalizedSize(-1.0f, -1.0f);
        }
        basicConfigCompat.setNormalizedSize(normalizedSize);
        return basicConfigCompat;
    }

    public static final TextStickerConfigCompat toCompact(TextStickerConfig textStickerConfig) {
        float fontSize;
        Intrinsics.checkNotNullParameter(textStickerConfig, "<this>");
        TextStickerConfigCompat textStickerConfigCompat = new TextStickerConfigCompat(toCompact(textStickerConfig.getBasic()));
        textStickerConfigCompat.setText(textStickerConfig.getText());
        textStickerConfigCompat.setTextStyle(textStickerConfig.getTextStyle());
        textStickerConfigCompat.setColor(textStickerConfig.getColor());
        textStickerConfigCompat.setBorderColor(textStickerConfig.getBorderColor());
        textStickerConfigCompat.setFontName(textStickerConfig.getFontName());
        if (textStickerConfig.getFontSize() == 0.0f) {
            fontSize = 24.0f;
        } else {
            fontSize = textStickerConfig.getFontSize();
        }
        textStickerConfigCompat.setFontSize(fontSize);
        List<TextStickerExtra> extraInfos = textStickerConfig.getExtraInfos();
        if (extraInfos == null) {
            extraInfos = new ArrayList<>();
        }
        textStickerConfigCompat.setExtraInfos(extraInfos);
        textStickerConfigCompat.setAlpha(textStickerConfig.getAlpha());
        StickerAlign align = textStickerConfig.getAlign();
        if (align == null) {
            align = StickerAlign.ALIGN_CENTER;
        }
        textStickerConfigCompat.setAlign(align);
        Boolean boolIsInteract = textStickerConfig.isInteract();
        if (boolIsInteract == null) {
            boolIsInteract = Boolean.TRUE;
        }
        textStickerConfigCompat.setInteract(boolIsInteract);
        return textStickerConfigCompat;
    }
}
