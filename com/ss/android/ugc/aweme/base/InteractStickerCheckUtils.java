package com.ss.android.ugc.aweme.base;

import X.C1338500kpJ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;

/* loaded from: classes22.dex */
public final class InteractStickerCheckUtils {
    public static final InteractStickerCheckUtils INSTANCE = new InteractStickerCheckUtils();

    public final void mobFlashMobApiHashtagCheck(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("text_list_error", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flash_mob_api_hashtag_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "mobFlashMobApiHashtagCheck", "(Z)V", "0");
    }

    public static C1338500kpJ LIZ(InteractStickerStruct interactStickerStruct) {
        boolean z;
        boolean z2;
        boolean z3;
        String textStruct;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str = null;
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            str = flashMobInfoStruct2.id;
        }
        boolean z4 = true;
        if (str == null) {
            z = true;
        } else {
            z = false;
        }
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && flashMobInfoStruct.text != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (interactStickerStruct != null && interactStickerStruct.getTextStruct() != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (interactStickerStruct == null || (textStruct = interactStickerStruct.getTextStruct()) == null || textStruct.length() <= 20) {
            z4 = false;
        }
        return new C1338500kpJ(z, z2, z3, z4);
    }
}
