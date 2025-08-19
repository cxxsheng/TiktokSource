package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GV3;
import X.C0GV4;
import X.C421110GWk;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<C421110GWk, Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, AICreationCreatePanelComponent.class, "selectKeyword", "selectKeyword(Lcom/ss/android/ugc/aweme/aicreation/bean/AICreationArtStyleKeyword;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C421110GWk c421110GWk) {
        invoke2(c421110GWk);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C421110GWk p0) {
        String str;
        C0GV3 c0gv3;
        Effect effect;
        Intrinsics.checkNotNullParameter(p0, "p0");
        AICreationCreatePanelComponent aICreationCreatePanelComponent = (AICreationCreatePanelComponent) this.receiver;
        MutableLiveData<List<C421110GWk>> mutableLiveData = aICreationCreatePanelComponent.n;
        List<C421110GWk> value = mutableLiveData.getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableLiveData.setValue(CollectionsKt___CollectionsKt.plus((Collection<? extends C421110GWk>) value, p0));
        aICreationCreatePanelComponent.setState(new ALambdaS893S0100000_9(p0, 314));
        String str2 = aICreationCreatePanelComponent.z0().LIZIZ;
        String str3 = aICreationCreatePanelComponent.z0().LIZJ;
        String str4 = p0.LIZIZ;
        C0GV4 c0gv4 = aICreationCreatePanelComponent.getState().LIZIZ;
        String effect_id = null;
        if ((c0gv4 instanceof C0GV3) && (c0gv3 = (C0GV3) c0gv4) != null && (effect = c0gv3.LIZ) != null) {
            effect_id = effect.getEffect_id();
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C0GV4>) aICreationCreatePanelComponent.getState().LIZ, aICreationCreatePanelComponent.getState().LIZIZ) + 1;
        if (p0.LIZ == AICreationArtStyleKeywordType.SERVER) {
            str = "recom_words";
        } else {
            str = "customize_words";
        }
        AIGCMobUtils.LJJIJL(str2, str3, "choose", str4, effect_id, str, Integer.valueOf(iIndexOf), null, null, null, "aigc_create_page", 896);
    }
}
