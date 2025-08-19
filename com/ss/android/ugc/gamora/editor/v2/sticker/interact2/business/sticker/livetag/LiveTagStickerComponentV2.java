package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.livetag;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C734710Sl8;
import X.C739560Ssx;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732900SiD;
import X.InterfaceC737570Spk;
import X.InterfaceC737880SqF;
import X.InterfaceC739580Ssz;
import Y.AObjectS287S0100000_17;
import android.content.Context;
import android.graphics.PointF;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class LiveTagStickerComponentV2 extends LogicComponent<InterfaceC737570Spk> implements InterfaceC737570Spk, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public boolean e;
    public C739560Ssx f;
    public final Lazy g;
    public final Lazy h;
    public final String i;
    public final LiveTagStickerComponentV2 j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC738860Srp
    public List<String> LLJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveTagStickerComponentV2.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveTagStickerComponentV2.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LiveTagStickerComponentV2.class, "editor", "getEditor()Lcom/ss/android/ugc/aweme/sticker/delegate/IASVEEditorDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public LiveTagStickerComponentV2(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.c = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC732900SiD.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1222));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1223));
        this.i = "LiveTagStickerComponent";
        this.j = this;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        InteractStickerStruct interactStickerStruct;
        ArrayList arrayListArrayListOf;
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        C739560Ssx c739560Ssx = this.f;
        if (c739560Ssx != null && (interactStickerStruct = c739560Ssx.LIZIZ) != null && (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(interactStickerStruct)) != null) {
            return arrayListArrayListOf;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC737570Spk
    public final void bd0(Context context, InteractStickerStruct interactStickerStruct) {
        InterfaceC739580Ssz interfaceC739580SszLIZJ;
        C689040Qtf<String> c689040QtfLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = k;
        this.f = new C739560Ssx(context, interactStickerStruct, (InterfaceC732900SiD) c680150QfK.getValue(this, kPropertyArr[2]), (IPreviewApiDelegate) this.b.getValue(this, kPropertyArr[0]), (InterfaceC739580Ssz) this.h.getValue());
        InterfaceC737880SqF interfaceC737880SqFLJIIL = ((IEditPageEventsDelegate) this.g.getValue()).LJIIL();
        if (interfaceC737880SqFLJIIL != null && (interfaceC739580SszLIZJ = interfaceC737880SqFLJIIL.LIZJ()) != null && (c689040QtfLIZ = interfaceC739580SszLIZJ.LIZ()) != null) {
            c689040QtfLIZ.observe(this, new AObjectS287S0100000_17(this, 187));
        }
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        return LLILLIZIL(sizeConfig, coordinateConfig);
    }
}
