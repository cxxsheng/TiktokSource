package com.ss.android.ugc.aweme.tools.infini.pixel.adapter;

import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC718610S0q;
import X.InterfaceC718620S0r;
import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CutoutTemplateResourceSlotAdapter implements InterfaceC718620S0r, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CutoutTemplateResourceSlotAdapter.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CutoutTemplateResourceSlotAdapter.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CutoutTemplateResourceSlotAdapter.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        c = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public CutoutTemplateResourceSlotAdapter(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.InterfaceC718620S0r
    public final void LL(String str) {
        InterfaceC730710Seg interfaceC730710Seg;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        if (str != null && (interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, c[1])) != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC718610S0q.class, new ALambdaS68S1000000_17(str, 10));
        }
    }
}
