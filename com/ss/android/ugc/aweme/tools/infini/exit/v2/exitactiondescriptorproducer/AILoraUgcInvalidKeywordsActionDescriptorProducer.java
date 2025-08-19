package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C014P;
import X.C0S0Y;
import X.C0SG4;
import X.C1385760m3X;
import X.C19905012nd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes50.dex */
public final class AILoraUgcInvalidKeywordsActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final InterfaceC756950Tfu e;
    public final C0SG4 f;
    public final InterfaceC730710Seg g;
    public final C680160QfL h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZJ() {
        return (CreationData) this.d.getValue(this, i[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AILoraUgcInvalidKeywordsActionDescriptorProducer.class, "aiCreationNewApi", "getAiCreationNewApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AILoraUgcInvalidKeywordsActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AILoraUgcInvalidKeywordsActionDescriptorProducer.class, "aiRootApi", "getAiRootApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/root/InfiniAigcEditRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        InterfaceC756060TeT interfaceC756060TeT;
        boolean z;
        Integer numOo;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = i;
        InterfaceC418310GLq interfaceC418310GLq = (InterfaceC418310GLq) c680160QfL.getValue(this, kPropertyArr[0]);
        boolean z2 = true;
        if (interfaceC418310GLq != null && interfaceC418310GLq.Y0() && (interfaceC756060TeT = (InterfaceC756060TeT) this.h.getValue(this, kPropertyArr[2])) != null && interfaceC756060TeT.Y0()) {
            InterfaceC418310GLq interfaceC418310GLq2 = (InterfaceC418310GLq) this.c.getValue(this, kPropertyArr[0]);
            if (interfaceC418310GLq2 != null && (numOo = interfaceC418310GLq2.Oo()) != null && numOo.intValue() == 3002467) {
                z = true;
            } else {
                z = false;
            }
            if (z && !LIZJ().realFromDraft()) {
                return ExitActionDescriptorExtKt.LJ("AILoraUgcInvalidKeywordsActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 92));
            }
            if (LIZJ().realFromDraft()) {
                if (!InfiniExitPageExtKt.LIZIZ(LIZJ()) && !CreationReviewerExtKt.LLLZZIL(LIZJ())) {
                    z2 = false;
                }
                if (!InfiniExitPageExtKt.LIZ(this.e, this.g, this.f, false, null, 24) && !z2) {
                    return ExitActionDescriptorExtKt.LJ("AILoraUgcInvalidKeywordsActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS884S0100000_53(this, 90));
                }
                return ExitActionDescriptorExtKt.LIZIZ("AILoraUgcInvalidKeywordsActionDescriptorProducer", anchorView, new ALambdaS884S0100000_53(this, 88), new ALambdaS884S0100000_53(this, 89), AFLambdaS351S0000000_53.get$arr$(368), z2, CreationReviewerExtKt.Z(LIZJ()), false);
            }
            if (C19905012nd.LIZ(LIZJ().getEditorData().getTimeStamp().getActivityCreateStartTime(), true)) {
                return LIZIZ(this.b, anchorView);
            }
            if (InfiniExitPageExtKt.LIZ(this.e, this.g, this.f, false, null, 24)) {
                return LIZIZ(this.b, anchorView);
            }
            return ExitActionDescriptorExtKt.LJ("AILoraUgcInvalidKeywordsActionDescriptorProducer", "FromShootDirectExit", new ALambdaS884S0100000_53(this, 91));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public AILoraUgcInvalidKeywordsActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.f = (C0SG4) diContainer.LJII(null, C0SG4.class);
        this.g = (InterfaceC730710Seg) diContainer.LJIILIIL(null, InterfaceC730710Seg.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC756060TeT.class);
    }

    public final C1385760m3X LIZIZ(InterfaceC2397861In7 interfaceC2397861In7, View view) {
        String strLIZ = C014P.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "text(...)");
        C0S0Y c0s0y = new C0S0Y(strLIZ, Integer.valueOf(R.drawable.__res_0x7f082595), true, null, new ALambdaS937S0100000_53(interfaceC2397861In7, 133), 8);
        FamiliarEditBegForStayWorker.j.getClass();
        return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AILoraUgcInvalidKeywordsActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(view, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(FamiliarEditBegForStayWorker.r, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS893S0100000_9(interfaceC2397861In7, 928), 12)})), 4);
    }
}
