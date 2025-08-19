package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$13 extends FunctionReferenceImpl implements Function1<GenericEffectPanelModel, Boolean> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$13(Object obj) {
        super(1, obj, C1826230xVy.class, "isEffectDownloading", "isEffectDownloading(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GenericEffectPanelModel p0) {
        boolean zContains;
        String modelId;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.getClass();
        String effectId = p0.getEffectId();
        if (effectId == null) {
            zContains = false;
        } else {
            Set<Effect> set = c1826230xVy.y;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            for (Effect effect : set) {
                if (effect != null) {
                    modelId = GenericEffectPanelModelKt.getModelId(effect);
                } else {
                    modelId = null;
                }
                arrayList.add(modelId);
            }
            zContains = arrayList.contains(effectId);
        }
        return Boolean.valueOf(zContains);
    }
}
