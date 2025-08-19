package com.ss.android.ugc.aweme.favorites.api;

import X.C19253410Dx;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class FavoritesFolderApi$maintainFavorites$2$1 extends FunctionReferenceImpl implements Function2<Boolean, Throwable, Unit> {
    public FavoritesFolderApi$maintainFavorites$2$1(Object obj) {
        super(2, obj, C19253410Dx.class, "reportFolderCreate", "reportFolderCreate(ZLjava/lang/Throwable;)V", 0);
    }

    public final void invoke(boolean z, Throwable th) {
        C19253410Dx.LJFF(th, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th) {
        invoke(bool.booleanValue(), th);
        return Unit.INSTANCE;
    }
}
