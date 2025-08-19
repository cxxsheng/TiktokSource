package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorBottomBarComponentV2$sceneActions$1$2 extends AdaptedFunctionReference implements Function1<BottomBarMenu, Unit> {
    public ADVEditorBottomBarComponentV2$sceneActions$1$2(Object obj) {
        super(1, obj, ADVEditorBottomBarComponentV2.class, "changeMenu", "changeMenu(Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/bottombar/BottomBarMenu;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BottomBarMenu bottomBarMenu) {
        invoke2(bottomBarMenu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BottomBarMenu bottomBarMenu) {
        ((ADVEditorBottomBarComponentV2) this.receiver).Pr(bottomBarMenu, null);
    }
}
