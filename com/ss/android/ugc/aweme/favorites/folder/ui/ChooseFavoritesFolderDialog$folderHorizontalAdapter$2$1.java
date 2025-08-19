package com.ss.android.ugc.aweme.favorites.folder.ui;

import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class ChooseFavoritesFolderDialog$folderHorizontalAdapter$2$1 extends FunctionReferenceImpl implements Function2<FavoritesFolderInfo, Integer, Unit> {
    public ChooseFavoritesFolderDialog$folderHorizontalAdapter$2$1(Object obj) {
        super(2, obj, ChooseFavoritesFolderDialog.class, "addToFavorites", "addToFavorites(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(FavoritesFolderInfo favoritesFolderInfo, Integer num) {
        invoke(favoritesFolderInfo, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(FavoritesFolderInfo p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ChooseFavoritesFolderDialog) this.receiver).addToFavorites(p0, i);
    }
}
