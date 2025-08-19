package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C0GOD;
import X.C0SG4;
import X.C1385760m3X;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC756950Tfu;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes50.dex */
public final class NativeTextExitActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final InterfaceC756950Tfu c;
    public final C0SG4 d;
    public final InterfaceC730710Seg e;
    public final C680150QfK f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZJ() {
        return (CreationData) this.f.getValue(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NativeTextExitActionDescriptorProducer.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NativeTextExitActionDescriptorProducer.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        CreationData creationData = (CreationData) this.a.LJII(null, CreationData.class);
        if (!CreationReviewerExtKt.LJIIIIZZ(creationData)) {
            return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
        }
        if (CreationReviewerExtKt.LLLIIIIL(creationData) && !ExitActionDescriptorExtKt.LJFF()) {
            return LIZIZ(anchorView);
        }
        if (CreationReviewerExtKt.LLLIIII(creationData)) {
            return ExitActionDescriptorExtKt.LIZLLL("UploadExitActionDescriptorProducer", anchorView, new ALambdaS884S0100000_53(this, 106), new ALambdaS884S0100000_53(this, 107));
        }
        if (creationData.realFromDraft()) {
            return LIZIZ(anchorView);
        }
        return ExitActionDescriptorExtKt.LIZLLL("UploadExitActionDescriptorProducer", anchorView, new ALambdaS884S0100000_53(this, 111), new ALambdaS884S0100000_53(this, 112));
    }

    public final C1385760m3X LIZIZ(View view) {
        boolean z;
        if (!InfiniExitPageExtKt.LIZIZ(LIZJ()) && !CreationReviewerExtKt.LLLZZIL(LIZJ())) {
            z = false;
        } else {
            z = true;
        }
        if (!InfiniExitPageExtKt.LIZ(this.c, this.e, this.d, false, null, 24) && !z) {
            return ExitActionDescriptorExtKt.LJ("UploadExitActionDescriptorProducer", "FromDraftDirectExit", new ALambdaS884S0100000_53(this, 110));
        }
        return ExitActionDescriptorExtKt.LIZIZ("UploadExitActionDescriptorProducer", view, new ALambdaS884S0100000_53(this, 108), new ALambdaS884S0100000_53(this, 109), AFLambdaS351S0000000_53.get$arr$(368), z, CreationReviewerExtKt.Z(LIZJ()), false);
    }

    public NativeTextExitActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.d = (C0SG4) diContainer.LJII(null, C0SG4.class);
        this.e = (InterfaceC730710Seg) diContainer.LJIILIIL(null, InterfaceC730710Seg.class);
        C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
