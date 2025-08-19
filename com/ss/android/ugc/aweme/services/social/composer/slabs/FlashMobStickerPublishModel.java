package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FlashMobStickerPublishModel extends InteractStickerPublishModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobStickerPublishModel(StickerItemModel stickerItemModel, InteractStickerStruct interactStickerStruct) {
        super(stickerItemModel, interactStickerStruct);
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
    }
}
