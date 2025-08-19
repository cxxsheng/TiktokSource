package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C014P;
import X.C0GK7;
import X.C0GLT;
import X.C0S0Y;
import X.C1385760m3X;
import X.C418540GMn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC756060TeT;
import android.view.View;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class AICreationMobActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationMobActionDescriptorProducer.class, "aiCreationNewApi", "getAiCreationNewApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationMobActionDescriptorProducer.class, "aiCreationLoadingApi", "getAiCreationLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AICreationMobActionDescriptorProducer.class, "aiCreationRootApi", "getAiCreationRootApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/root/InfiniAigcEditRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AICreationMobActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public static final void LIZJ(AICreationMobActionDescriptorProducer aICreationMobActionDescriptorProducer) {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        List<InfiniPackData> packData = ((CreationData) aICreationMobActionDescriptorProducer.f.getValue(aICreationMobActionDescriptorProducer, g[3])).getEditorData().getPackData();
        if (packData != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            C418540GMn.LJJJJZI(editPageEffectData, AFLambdaS362S0000000_9.get$arr$(538));
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        AICreationSlotState aICreationSlotStateR0;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = g;
        if (c680160QfL.getValue(this, kPropertyArr[0]) == null && ObjectContainerExtensionsKt.LIZ(this.a, C0GLT.class) == null) {
            return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
        }
        C0GK7 c0gk7 = (C0GK7) this.d.getValue(this, kPropertyArr[1]);
        if (c0gk7 != null && c0gk7.gg()) {
            return LIZIZ(this.b, anchorView);
        }
        if (!((BaseShortVideoContext) this.f.getValue(this, kPropertyArr[3])).realFromDraft()) {
            InterfaceC756060TeT interfaceC756060TeT = (InterfaceC756060TeT) this.e.getValue(this, kPropertyArr[2]);
            if (interfaceC756060TeT != null) {
                aICreationSlotStateR0 = interfaceC756060TeT.r0();
            } else {
                aICreationSlotStateR0 = null;
            }
            if (aICreationSlotStateR0 == AICreationSlotState.LOADING) {
                return LIZIZ(this.b, anchorView);
            }
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public AICreationMobActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0GK7.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC756060TeT.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    public final C1385760m3X LIZIZ(InterfaceC2397861In7 interfaceC2397861In7, View view) {
        String strLIZ = C014P.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "text(...)");
        C0S0Y c0s0y = new C0S0Y(strLIZ, Integer.valueOf(R.drawable.__res_0x7f082595), true, null, new ALambdaS482S0200000_9(interfaceC2397861In7, this, 242), 8);
        FamiliarEditBegForStayWorker.j.getClass();
        return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AICreationActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(view, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(FamiliarEditBegForStayWorker.r, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS482S0200000_9(interfaceC2397861In7, this, 243), 12)})), 4);
    }
}
