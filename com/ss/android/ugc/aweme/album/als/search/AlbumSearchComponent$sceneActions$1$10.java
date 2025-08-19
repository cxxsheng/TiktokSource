package com.ss.android.ugc.aweme.album.als.search;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AlbumSearchComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public AlbumSearchComponent$sceneActions$1$10(Object obj) {
        super(1, obj, AlbumSearchComponent.class, "changeCategoryRecommendTag", "changeCategoryRecommendTag(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        return Boolean.valueOf(((AlbumSearchComponent) this.receiver).t0(str));
    }
}
