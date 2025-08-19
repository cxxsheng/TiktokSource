package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_ai_creation_album_hint")
/* loaded from: classes.dex */
public final class AICreationAlbumHint {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AICreationAlbumHint$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.AICreationAlbumHint$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tools_ai_creation_album_hint", 31744, "上传无遮挡的清晰人像效果更佳");
        }
    });

    public static final String LIZ() {
        return (String) LIZ.getValue();
    }
}
