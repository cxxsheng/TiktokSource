package com.ss.android.ugc.aweme.favorites.api;

import X.C19253410Dx;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class FavoritesFolderApi$maintainFavorites$2$3 extends FunctionReferenceImpl implements Function2<Boolean, Throwable, Unit> {
    public FavoritesFolderApi$maintainFavorites$2$3(Object obj) {
        super(2, obj, C19253410Dx.class, "reportFolderModify", "reportFolderModify(ZLjava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th) {
        invoke(bool.booleanValue(), th);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Throwable th) {
        C19253410Dx.LIZ.getClass();
        MonitorUtils.monitorEvent("collects_update", C19253410Dx.LIZ(th, z), null, C19253410Dx.LIZJ(th));
    }
}
