package com.ss.android.ugc.aweme.album.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("album_ai_creation_lora_hint_text")
/* loaded from: classes.dex */
public final class AlbumAICreationLoraHintText {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AlbumAICreationLoraHintText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.album.settings.AlbumAICreationLoraHintText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "album_ai_creation_lora_hint_text", 31744, "选择 3-10 张清晰的人脸照片，数量越多效果越好");
        }
    });

    @JvmStatic
    public static final String LIZ() {
        Lazy lazy = LIZ;
        String str = (String) lazy.getValue();
        if (str != null && str.length() != 0) {
            String str2 = (String) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-value>(...)");
            return str2;
        }
        return "选择 3-10 张清晰的人脸照片，数量越多效果越好";
    }
}
