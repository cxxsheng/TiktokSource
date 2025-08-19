package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GVC;
import X.C0GY5;
import X.C421110GWk;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationAddKeywordsPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<List<? extends String>, Unit> {
    public AICreationAddKeywordsPanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, AICreationAddKeywordsPanelComponent.class, "clickFinish", "clickFinish(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke2((List<String>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<String> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AICreationAddKeywordsPanelComponent aICreationAddKeywordsPanelComponent = (AICreationAddKeywordsPanelComponent) this.receiver;
        aICreationAddKeywordsPanelComponent.getClass();
        AIGCMobUtils.LJJJLIIL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(p0, 10));
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            arrayList.add(new C421110GWk(AICreationArtStyleKeywordType.CUSTOMIZED, (String) it.next()));
        }
        ((C0GVC) aICreationAddKeywordsPanelComponent.e.getValue(aICreationAddKeywordsPanelComponent, AICreationAddKeywordsPanelComponent.g[0])).Ro0(aICreationAddKeywordsPanelComponent.getState().LIZIZ, arrayList);
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(aICreationAddKeywordsPanelComponent.a);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.onBackPressed();
        }
    }
}
