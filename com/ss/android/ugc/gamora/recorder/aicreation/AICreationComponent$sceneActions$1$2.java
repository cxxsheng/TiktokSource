package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GDR;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCamera;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S0133100_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationComponent$sceneActions$1$2(Object obj) {
        super(0, obj, AICreationComponent.class, "fetchPanels", "fetchPanels()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EffectPlatform effectPlatform;
        final AICreationComponent aICreationComponent = (AICreationComponent) this.receiver;
        aICreationComponent.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        aICreationComponent.setState(AFLambdaS362S0000000_9.get$arr$(597));
        if (!((ArrayList) aICreationComponent.i).isEmpty()) {
            aICreationComponent.setState(new ALambdaS893S0100000_9(aICreationComponent, 1081));
            CreativeMonitorExperiment.LJII("ai_creation_network_tab", new ALambdaS0S0133100_9(true, System.currentTimeMillis() - jCurrentTimeMillis, false, 0, 0, true, 0, null, 2));
            return;
        }
        EffectManager effectManager = ((C0GDR) aICreationComponent.c.getValue(aICreationComponent, AICreationComponent.f13958m[1])).getEffectManager();
        if (effectManager == null || (effectPlatform = effectManager.getEffectPlatform()) == null) {
            return;
        }
        AICreationEffectDownloader.LIZ.getClass();
        effectPlatform.LJIIJJI(AICreationEffectDownloader.LIZIZ, AICreationEffectDownloader.LIZJ, 0, 0, 0, aICreationComponent.j, false, null, new IEffectPlatformBaseListener<PanelInfoModel>() { // from class: X.0GRJ
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                PanelInfoModel response = panelInfoModel;
                Intrinsics.checkNotNullParameter(response, "response");
                ArrayList arrayList = new ArrayList();
                if (AICreationAddEnable.LIZ()) {
                    arrayList.add(new AICategory.My());
                }
                if (AICreationSupportMainCamera.LIZ()) {
                    AICreationEffectDownloader.LIZ.getClass();
                    arrayList.add(new AICategory.Server("热门", AICreationEffectDownloader.LIZJ, "hot"));
                } else {
                    for (EffectCategoryModel effectCategoryModel : response.getCategory_list()) {
                        arrayList.add(new AICategory.Server(effectCategoryModel.getName(), effectCategoryModel.getKey(), effectCategoryModel.getKey()));
                    }
                }
                if (response.getCategory_list().isEmpty()) {
                    aICreationComponent.setState(new ALambdaS893S0100000_9((List) arrayList, 1082));
                } else {
                    aICreationComponent.setState(new ALambdaS893S0100000_9((List) arrayList, 1083));
                }
                CreativeMonitorExperiment.LJII("ai_creation_network_tab", new ALambdaS0S0133100_9(true, System.currentTimeMillis() - jCurrentTimeMillis, false, 0, 0, false, 0, null, 2));
                aICreationComponent.j = response.getVersion();
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(PanelInfoModel panelInfoModel, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                aICreationComponent.setState(AFLambdaS362S0000000_9.get$arr$(598));
                CreativeMonitorExperiment.LJII("ai_creation_network_tab", new ALambdaS0S0133100_9(false, System.currentTimeMillis() - jCurrentTimeMillis, false, 0, 0, false, 0, Integer.valueOf(exception.LIZ), 2));
            }
        });
    }
}
