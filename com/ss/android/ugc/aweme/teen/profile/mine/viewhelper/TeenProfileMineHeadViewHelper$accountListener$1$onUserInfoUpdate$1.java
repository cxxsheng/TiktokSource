package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenProfileMineHeadViewHelper$accountListener$1$onUserInfoUpdate$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public TeenProfileMineHeadViewHelper$accountListener$1$onUserInfoUpdate$1(Object obj) {
        super(1, obj, TeenProfileMineHeadViewHelper.class, "handleAlbumCollect", "handleAlbumCollect(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((TeenProfileMineHeadViewHelper) this.receiver).LJFF(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
