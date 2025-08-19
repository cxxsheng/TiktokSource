package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.C0SPL;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC731710SgI;
import X.InterfaceC737880SqF;
import X.InterfaceC739580Ssz;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniOtherActionDelegate implements InterfaceC737880SqF, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737880SqF
    public final InterfaceC739580Ssz LIZJ() {
        return (InterfaceC739580Ssz) this.f.getValue();
    }

    @Override // X.InterfaceC737880SqF
    public final boolean LIZIZ() {
        InterfaceC729650Scy interfaceC729650Scy = (InterfaceC729650Scy) this.e.getValue(this, g[3]);
        if (interfaceC729650Scy != null) {
            return interfaceC729650Scy.KW();
        }
        return true;
    }

    @Override // X.InterfaceC737880SqF
    public final void LIZLLL() {
        C0SPL c0spl = (C0SPL) this.b.getValue(this, g[0]);
        if (c0spl != null) {
            c0spl.LJJLIIJ(null, false);
        }
    }

    @Override // X.InterfaceC737880SqF
    public final boolean LJ() {
        InterfaceC729650Scy interfaceC729650Scy = (InterfaceC729650Scy) this.e.getValue(this, g[3]);
        if (interfaceC729650Scy != null) {
            return interfaceC729650Scy.UI0();
        }
        return true;
    }

    @Override // X.InterfaceC737880SqF
    public final void LIZ() {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi;
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = g;
        CreationData creationData = (CreationData) c680160QfL.getValue(this, kPropertyArr[2]);
        if (creationData != null && CreationReviewerExtKt.LLIZLLLIL(creationData) && (infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.c.getValue(this, kPropertyArr[1])) != null) {
            infiniWindowsPreviewApi.uN0(infiniWindowsPreviewApi.r5(), "ai_creation");
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniOtherActionDelegate.class, "editStickerPanelApi", "getEditStickerPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/InfiniStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniOtherActionDelegate.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniOtherActionDelegate.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniOtherActionDelegate.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniOtherActionDelegate.class, "templateApi", "getTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public InfiniOtherActionDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0SPL.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC729650Scy.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 712));
    }
}
