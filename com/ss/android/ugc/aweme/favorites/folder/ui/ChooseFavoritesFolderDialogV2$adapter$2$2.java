package com.ss.android.ugc.aweme.favorites.folder.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class ChooseFavoritesFolderDialogV2$adapter$2$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ChooseFavoritesFolderDialogV2$adapter$2$2(Object obj) {
        super(1, obj, ChooseFavoritesFolderDialogV2.class, "createFavouriteFolder", "createFavouriteFolder(I)V", 0);
    }

    public final void invoke(int i) {
        ((ChooseFavoritesFolderDialogV2) this.receiver).createFavouriteFolder(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
