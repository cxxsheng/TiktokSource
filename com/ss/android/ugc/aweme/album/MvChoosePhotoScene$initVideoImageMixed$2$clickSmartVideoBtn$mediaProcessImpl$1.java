package com.ss.android.ugc.aweme.album;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class MvChoosePhotoScene$initVideoImageMixed$2$clickSmartVideoBtn$mediaProcessImpl$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public MvChoosePhotoScene$initVideoImageMixed$2$clickSmartVideoBtn$mediaProcessImpl$1(Object obj) {
        super(1, obj, MvChoosePhotoScene.class, "performanceMobAlbumNext", "performanceMobAlbumNext(I)V", 0);
    }

    public final void invoke(int i) {
        ((MvChoosePhotoScene) this.receiver).performanceMobAlbumNext(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
