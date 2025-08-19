package com.ss.android.ugc.aweme.feed.search_picture.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("album_picture_search_title")
/* loaded from: classes.dex */
public final class AlbumPictureSearchTitleSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AlbumPictureSearchTitleSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.search_picture.ab.AlbumPictureSearchTitleSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "album_picture_search_title", 31744, "图片搜索");
            if (stringValue == null) {
                return "图片搜索";
            }
            return stringValue;
        }
    });
}
