package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SJL;
import com.bytedance.als.ui.UIStateComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.categorypanel.InfiniVcCategoryPageMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$16 extends FunctionReferenceImpl implements Function2<String, List<? extends Effect>, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$16(Object obj) {
        super(2, obj, InfiniAudioEffectViewComponent.class, "favoriteEffectLocal", "favoriteEffectLocal(Ljava/lang/String;Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends Effect> list) {
        invoke2(str, list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, List<? extends Effect> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        String name = "";
        for (Effect effect : p1) {
            if (Intrinsics.areEqual(effect.getEffectId(), p0)) {
                name = effect.getName();
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C0SJL) uIStateComponent.getState()).LIZLLL);
                if (mutableList != null) {
                    mutableList.add(0, effect);
                }
                uIStateComponent.setState(new ALambdaS901S0100000_17(mutableList, (List<String>) 410));
            }
        }
        InfiniVcCategoryPageMobHelper.LIZ(p0, name, ((C0SJL) uIStateComponent.getState()).LJ, ((C0SJL) uIStateComponent.getState()).LJFF);
    }
}
