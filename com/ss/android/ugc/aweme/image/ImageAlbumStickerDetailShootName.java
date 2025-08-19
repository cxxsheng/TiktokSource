package com.ss.android.ugc.aweme.image;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("create_image_album_note_detail_shoot_name")
/* loaded from: classes.dex */
public final class ImageAlbumStickerDetailShootName {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImageAlbumStickerDetailShootName$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.image.ImageAlbumStickerDetailShootName$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "create_image_album_note_detail_shoot_name", 31744, "用同款");
            if (stringValue == null) {
                return "用同款";
            }
            return stringValue;
        }
    });
}
