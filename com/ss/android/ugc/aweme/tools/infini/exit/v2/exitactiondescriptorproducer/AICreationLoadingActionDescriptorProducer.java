package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0GLV;
import X.C1385760m3X;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC418200GLf;
import X.InterfaceC680210QfQ;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class AICreationLoadingActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationLoadingActionDescriptorProducer.class, "aiStickerGuideApi", "getAiStickerGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniEditAIStickerGuideApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationLoadingActionDescriptorProducer.class, "aiCreationQueueApi", "getAiCreationQueueApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/AICreationQueueApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AICreationLoadingActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        InterfaceC418200GLf interfaceC418200GLf;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = f;
        C0GLV c0glv = (C0GLV) c680160QfL.getValue(this, kPropertyArr[0]);
        if ((c0glv != null && c0glv.T20()) || ((interfaceC418200GLf = (InterfaceC418200GLf) this.d.getValue(this, kPropertyArr[1])) != null && interfaceC418200GLf.RH())) {
            return ExitActionDescriptorExtKt.LJ("AICreationLoadingActionDescriptorProducer", "aiCreationBeforeLoadingReturn", new ALambdaS860S0100000_29(this, 948));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public AICreationLoadingActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, C0GLV.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC418200GLf.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
