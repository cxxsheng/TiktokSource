package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class StickerPublishModel implements Serializable {
    public final StickerItemModel stickerItemModel;

    public final StickerItemModel getStickerItemModel() {
        return this.stickerItemModel;
    }

    public StickerPublishModel(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        this.stickerItemModel = stickerItemModel;
    }
}
