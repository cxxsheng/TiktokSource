package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$12 extends AdaptedFunctionReference implements Function1<String, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$12(Object obj) {
        super(1, obj, InfiniMusicPanelComponent.class, "saveCheckPointNormalEditorThrottle", "saveCheckPointNormalEditorThrottle(Ljava/lang/String;ZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniMusicPanelComponent.h1((InfiniMusicPanelComponent) this.receiver, p0, false, 6);
    }
}
