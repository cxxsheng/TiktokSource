package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AIProfilePortraitHomepageScene$initObserver$4$loraWallPagerAdapter$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AIProfilePortraitHomepageScene$initObserver$4$loraWallPagerAdapter$1(Object obj) {
        super(1, obj, AIProfilePortraitHomepageScene.class, "onClickLoraWall", "onClickLoraWall(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AIProfilePortraitHomepageScene) this.receiver).LLJJL(p0);
    }
}
