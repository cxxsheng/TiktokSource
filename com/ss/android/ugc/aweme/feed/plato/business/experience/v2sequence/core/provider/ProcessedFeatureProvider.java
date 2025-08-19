package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider;

import X.AbstractC886003Rn;
import X.C03QK;
import X.C03QN;
import X.InterfaceC885603Rj;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.SceneSelectConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProcessedFeatureProvider extends AbstractC886003Rn<Object> {
    public final ProcessedFeatureProviderConfig b;
    public List<String> c;
    public final C03QK d;
    public final List<OperatorConfig> e;
    public final String f;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.d;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.f;
    }

    @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
    public final List<OperatorConfig> LJIIIIZZ() {
        return this.b.getMergeOperator();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.03QK] */
    public ProcessedFeatureProvider(ProcessedFeatureProviderConfig config) {
        List<String> mutableList;
        List<String> absoluteScene;
        SceneSelectConfig sceneConfig;
        List<String> absoluteScene2;
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        SceneSelectConfig sceneConfig2 = config.getSceneConfig();
        if (sceneConfig2 != null && (absoluteScene = sceneConfig2.getAbsoluteScene()) != null && (!absoluteScene.isEmpty()) && (sceneConfig = config.getSceneConfig()) != null && (absoluteScene2 = sceneConfig.getAbsoluteScene()) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) absoluteScene2);
        } else {
            mutableList = null;
        }
        this.c = mutableList;
        this.d = new InterfaceC885603Rj() { // from class: X.03QK
            @Override // X.InterfaceC885603Rj
            public final List<String> getScenes() {
                return this.LIZ.c;
            }
        };
        this.e = config.getFeatureOperator();
        this.f = config.getFeatureKey();
    }

    public final void LJIIIZ(List<String> list) {
        List<String> reduceScene;
        List<String> absoluteScene;
        if (list != null && !list.isEmpty()) {
            SceneSelectConfig sceneConfig = this.b.getSceneConfig();
            if (sceneConfig != null && (absoluteScene = sceneConfig.getAbsoluteScene()) != null && (!absoluteScene.isEmpty())) {
                return;
            }
            SceneSelectConfig sceneConfig2 = this.b.getSceneConfig();
            if (sceneConfig2 != null && sceneConfig2.getPlusScene() != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                arrayList.addAll(this.b.getSceneConfig().getPlusScene());
                this.c = arrayList;
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            SceneSelectConfig sceneConfig3 = this.b.getSceneConfig();
            if (sceneConfig3 != null && (reduceScene = sceneConfig3.getReduceScene()) != null) {
                for (String str : reduceScene) {
                    if (Intrinsics.areEqual(str, ".")) {
                        CollectionsKt__MutableCollectionsKt.removeLastOrNull(arrayList2);
                    } else {
                        C03QN.LIZ(arrayList2, new ALambdaS52S1000000_1(str, 7));
                    }
                }
            }
            this.c = arrayList2;
        }
    }
}
