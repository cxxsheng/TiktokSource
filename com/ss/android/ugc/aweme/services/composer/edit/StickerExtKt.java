package com.ss.android.ugc.aweme.services.composer.edit;

import X.C09E0;
import X.C410370FwG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonIOException;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.sticker.data.BaseTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import com.ss.ugc.aweme.sticker.MentionStickerConfig;
import com.ss.ugc.aweme.sticker.PoiStickerConfig;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StickerExtKt {
    public static final InteractStickerStruct toInteractStickerStruct(PoiStickerConfig poiStickerConfig) {
        float fIntValue;
        Intrinsics.checkNotNullParameter(poiStickerConfig, "<this>");
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(1);
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        normalTrackTimeStamp.setRotation(poiStickerConfig.getBasic().getLocation().getRotation());
        normalTrackTimeStamp.setScale(Float.valueOf(poiStickerConfig.getBasic().getLocation().getScale()));
        normalTrackTimeStamp.setX(poiStickerConfig.getBasic().getLocation().getX());
        normalTrackTimeStamp.setY(poiStickerConfig.getBasic().getLocation().getY());
        Integer startTime = poiStickerConfig.getBasic().getStartTime();
        float fIntValue2 = 0.0f;
        if (startTime != null) {
            fIntValue = startTime.intValue();
        } else {
            fIntValue = 0.0f;
        }
        normalTrackTimeStamp.setStartTime(fIntValue);
        Integer endTime = poiStickerConfig.getBasic().getEndTime();
        if (endTime != null) {
            fIntValue2 = endTime.intValue();
        }
        normalTrackTimeStamp.setEndTime(fIntValue2);
        linkedList.add(normalTrackTimeStamp);
        setTrackTimeStamps(interactStickerStruct, linkedList);
        PoiStruct poiStruct = new PoiStruct();
        poiStruct.poiId = poiStickerConfig.getPoiId();
        poiStruct.poiName = poiStickerConfig.getPoiName();
        poiStruct.setEffectIds(poiStickerConfig.getStyleEffectIds());
        interactStickerStruct.setPoiStruct(poiStruct);
        return interactStickerStruct;
    }

    public static final InteractStickerStruct toInteractStickerStruct(HashtagStickerConfig hashtagStickerConfig) {
        float fIntValue;
        Intrinsics.checkNotNullParameter(hashtagStickerConfig, "<this>");
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(9);
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        normalTrackTimeStamp.setRotation(hashtagStickerConfig.getBasic().getLocation().getRotation());
        normalTrackTimeStamp.setScale(Float.valueOf(hashtagStickerConfig.getBasic().getLocation().getScale()));
        normalTrackTimeStamp.setX(hashtagStickerConfig.getBasic().getLocation().getX());
        normalTrackTimeStamp.setY(hashtagStickerConfig.getBasic().getLocation().getY());
        Integer startTime = hashtagStickerConfig.getBasic().getStartTime();
        float fIntValue2 = 0.0f;
        if (startTime != null) {
            fIntValue = startTime.intValue();
        } else {
            fIntValue = 0.0f;
        }
        normalTrackTimeStamp.setStartTime(fIntValue);
        Integer endTime = hashtagStickerConfig.getBasic().getEndTime();
        if (endTime != null) {
            fIntValue2 = endTime.intValue();
        }
        normalTrackTimeStamp.setEndTime(fIntValue2);
        linkedList.add(normalTrackTimeStamp);
        setTrackTimeStamps(interactStickerStruct, linkedList);
        HashtagStruct hashtagStruct = new HashtagStruct();
        hashtagStruct.setHashtagName(hashtagStickerConfig.getName());
        interactStickerStruct.setHashtagInfo(hashtagStruct);
        return interactStickerStruct;
    }

    public static final InteractStickerStruct toInteractStickerStruct(MentionStickerConfig mentionStickerConfig) {
        float fIntValue;
        Intrinsics.checkNotNullParameter(mentionStickerConfig, "<this>");
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(8);
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        normalTrackTimeStamp.setRotation(mentionStickerConfig.getBasic().getLocation().getRotation());
        normalTrackTimeStamp.setScale(Float.valueOf(mentionStickerConfig.getBasic().getLocation().getScale()));
        normalTrackTimeStamp.setX(mentionStickerConfig.getBasic().getLocation().getX());
        normalTrackTimeStamp.setY(mentionStickerConfig.getBasic().getLocation().getY());
        Integer startTime = mentionStickerConfig.getBasic().getStartTime();
        float fIntValue2 = 0.0f;
        if (startTime != null) {
            fIntValue = startTime.intValue();
        } else {
            fIntValue = 0.0f;
        }
        normalTrackTimeStamp.setStartTime(fIntValue);
        Integer endTime = mentionStickerConfig.getBasic().getEndTime();
        if (endTime != null) {
            fIntValue2 = endTime.intValue();
        }
        normalTrackTimeStamp.setEndTime(fIntValue2);
        linkedList.add(normalTrackTimeStamp);
        setTrackTimeStamps(interactStickerStruct, linkedList);
        MentionStruct mentionStruct = new MentionStruct();
        mentionStruct.setUserId(mentionStickerConfig.getUser().getUserId());
        mentionStruct.setSecUid(mentionStickerConfig.getUser().getSecUserId());
        mentionStruct.setUsername(mentionStickerConfig.getUser().getNickname());
        mentionStruct.setFollowStatus(mentionStickerConfig.getUser().getFollowStatus());
        interactStickerStruct.setMentionInfo(mentionStruct);
        return interactStickerStruct;
    }

    public static final void setTrackTimeStamps(InteractStickerStruct struct, List<? extends BaseTrackTimeStamp> listData) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(listData, "listData");
        if (C410370FwG.LIZ(listData)) {
            struct.setTrackList("");
            return;
        }
        try {
            struct.setTrackList(GsonProtectorUtils.toJson(C09E0.LIZ(), listData));
        } catch (JsonIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.edi.StickerExtKt", "setratista14", "com/google/gson/JsonIOException", ProfileManager.VERSION);
        }
    }
}
