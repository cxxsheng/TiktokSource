package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class InteractStickerPublishModel extends StickerPublishModel {
    public final InteractStickerStruct interactStickerStruct;

    public final InteractStickerStruct getInteractStickerStruct() {
        return this.interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractStickerPublishModel(StickerItemModel stickerItemModel, InteractStickerStruct interactStickerStruct) {
        super(stickerItemModel);
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        this.interactStickerStruct = interactStickerStruct;
    }
}
