package com.ss.android.ugc.aweme.utils.flashmob;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.composer.edit.StickerExtKt;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerEditType;
import com.ss.ugc.aweme.sticker.QuickFlashStickerStyleType;
import com.ss.ugc.aweme.sticker.QuickFlashStickerUri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FlashMobStickerUtils {
    public static final FlashMobStickerUtils INSTANCE = new FlashMobStickerUtils();

    public final InteractStickerStruct createFlashMobStructByQuickConfig(QuickFlashStickerConfig quickFlashStickerConfig) {
        String str;
        long jLongValue;
        NormalizedLocation location;
        Intrinsics.checkNotNullParameter(quickFlashStickerConfig, "quickFlashStickerConfig");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = quickFlashStickerConfig.getUserInfos().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            QuickFlashStickerUri quickFlashStickerUri = (QuickFlashStickerUri) it.next();
            UrlModel urlModel = new UrlModel();
            int height = quickFlashStickerUri.getHeight();
            if (height == null) {
                height = 0;
            }
            urlModel.setHeight(height);
            int width = quickFlashStickerUri.getWidth();
            if (width == null) {
                width = 0;
            }
            urlModel.setWidth(width);
            String userUri = quickFlashStickerUri.getUserUri();
            if (userUri != null) {
                str = userUri;
            }
            urlModel.setUri(str);
            urlModel.setUrlList(quickFlashStickerUri.getUrlList());
            arrayList.add(urlModel);
        }
        FlashMobInfoStruct flashMobInfoStruct = new FlashMobInfoStruct();
        if (quickFlashStickerConfig.getFlashStyleType() == QuickFlashStickerStyleType.QUICKFLASHSTICKERSTYLETYPE_MEMORY) {
            flashMobInfoStruct.type = 2;
        }
        if (quickFlashStickerConfig.getFlashEditType() == QuickFlashStickerEditType.QUICKFLASHSTICKEREDITTYPE_NO_EDIT) {
            flashMobInfoStruct.setStickerEditType(true);
        }
        String stickerId = quickFlashStickerConfig.getStickerId();
        if (stickerId != null) {
            str = stickerId;
        }
        flashMobInfoStruct.id = str;
        Long creatorUid = quickFlashStickerConfig.getCreatorUid();
        if (creatorUid != null) {
            jLongValue = creatorUid.longValue();
        } else {
            jLongValue = 0;
        }
        flashMobInfoStruct.creatorUid = jLongValue;
        if (!arrayList.isEmpty()) {
            flashMobInfoStruct.userAvatarList = arrayList;
        }
        flashMobInfoStruct.text = quickFlashStickerConfig.getTextInfo();
        flashMobInfoStruct.isUseMusic = quickFlashStickerConfig.isUseMusic();
        flashMobInfoStruct.speakId = quickFlashStickerConfig.getSpeakId();
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setTextStruct(quickFlashStickerConfig.getTextInfo());
        interactStickerStruct.setType(24);
        interactStickerStruct.setIndex(24);
        interactStickerStruct.setIsFollowEntry(1);
        interactStickerStruct.flashMobInfo = flashMobInfoStruct;
        BasicConfig basic = quickFlashStickerConfig.getBasic();
        if (basic != null && (location = basic.getLocation()) != null) {
            LinkedList linkedList = new LinkedList();
            NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
            normalTrackTimeStamp.setRotation(location.getRotation());
            normalTrackTimeStamp.setScale(Float.valueOf(location.getScale()));
            linkedList.add(normalTrackTimeStamp);
            StickerExtKt.setTrackTimeStamps(interactStickerStruct, linkedList);
        }
        return interactStickerStruct;
    }

    public final boolean isSameHashTagWithFlashTitle(List<TextExtraStruct> textExtra, String flashMobTitle) {
        String hashTagName;
        Intrinsics.checkNotNullParameter(textExtra, "textExtra");
        Intrinsics.checkNotNullParameter(flashMobTitle, "flashMobTitle");
        for (TextExtraStruct textExtraStruct : textExtra) {
            if (flashMobTitle.length() > 0) {
                String hashTagName2 = null;
                if (textExtraStruct != null) {
                    hashTagName = textExtraStruct.getHashTagName();
                } else {
                    hashTagName = null;
                }
                if (StringExtKt.isNotNullOrEmpty(hashTagName)) {
                    if (textExtraStruct != null) {
                        hashTagName2 = textExtraStruct.getHashTagName();
                    }
                    if (TextUtils.equals(hashTagName2, flashMobTitle)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }
}
