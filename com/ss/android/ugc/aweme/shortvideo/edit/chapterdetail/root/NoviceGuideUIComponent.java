package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root;

import X.C1257704pI;
import X.C959600ayB;
import X.InterfaceC2275431Dv8;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NoviceGuideUIComponent extends UISlotComponent<InterfaceC2275431Dv8, NoviceGuideScene, C959600ayB, C1257704pI> implements InterfaceC2275431Dv8, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Function0<C959600ayB> b;
    public final Function0<C1257704pI> c;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C959600ayB> getDefaultStates() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1257704pI> getSceneActions() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<NoviceGuideScene> getSceneInstance() {
        return new ALambdaS880S0100000_49(this, 206);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!Keva.getRepo("create_chapter").getBoolean("has_show_guide", false)) {
            postState(AFLambdaS408S0000000_49.get$arr$(48));
            Keva.getRepo("create_chapter").storeBoolean("has_show_guide", true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoviceGuideUIComponent(ChapterParentScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = AFLambdaS347S0000000_49.get$arr$(157);
        this.c = new ALambdaS880S0100000_49(this, 205);
    }
}
