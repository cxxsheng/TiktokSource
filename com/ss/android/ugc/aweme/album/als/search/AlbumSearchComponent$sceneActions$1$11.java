package com.ss.android.ugc.aweme.album.als.search;

import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public /* synthetic */ class AlbumSearchComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<String, String> {
    public AlbumSearchComponent$sceneActions$1$11(Object obj) {
        super(1, obj, AlbumSearchComponent.class, "categoryTagNameProcessor", "categoryTagNameProcessor(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String str) {
        AlbumSearchTagModel albumSearchTagModel;
        String entiretyCategoryName;
        AvAlbumModel avAlbumModelZ0 = ((AlbumSearchComponent) this.receiver).z0();
        if (avAlbumModelZ0 != null) {
            albumSearchTagModel = avAlbumModelZ0.g5;
        } else {
            albumSearchTagModel = null;
        }
        if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel) && albumSearchTagModel != null && (entiretyCategoryName = albumSearchTagModel.getEntiretyCategoryName()) != null && !StringsKt__StringsKt.isBlank(entiretyCategoryName) && Intrinsics.areEqual(str, "全部")) {
            if (albumSearchTagModel == null) {
                return null;
            }
            return albumSearchTagModel.getEntiretyCategoryName();
        }
        return str;
    }
}
