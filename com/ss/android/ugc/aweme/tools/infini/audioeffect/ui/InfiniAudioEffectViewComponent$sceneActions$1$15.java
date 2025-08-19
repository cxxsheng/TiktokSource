package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SJL;
import com.bytedance.als.ui.UIStateComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.categorypanel.InfiniVcCategoryPageMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$15(Object obj) {
        super(1, obj, InfiniAudioEffectViewComponent.class, "unFavoriteEffectLocal", "unFavoriteEffectLocal(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Iterable, java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, java.util.ArrayList] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = ((C0SJL) uIStateComponent.getState()).LIZLLL;
        objectRef.element = r0;
        String name = "";
        for (Effect effect : r0) {
            if (Intrinsics.areEqual(effect.getEffectId(), p0)) {
                name = effect.getName();
            }
        }
        Iterable iterable = (Iterable) objectRef.element;
        ?? arrayList = new ArrayList();
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(((Effect) obj).getEffectId(), p0)) {
                arrayList.add(obj);
            }
            i = i2;
        }
        objectRef.element = arrayList;
        uIStateComponent.setState(new ALambdaS901S0100000_17(objectRef, (Ref.ObjectRef<String[]>) 412));
        InfiniVcCategoryPageMobHelper.LIZIZ(p0, name, ((C0SJL) uIStateComponent.getState()).LJ, ((C0SJL) uIStateComponent.getState()).LJFF);
    }
}
